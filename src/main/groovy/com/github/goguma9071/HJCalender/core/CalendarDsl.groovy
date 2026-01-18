package com.github.goguma9071.HJCalender.core

import com.github.goguma9071.HJCalender.model.DateInfo

class CalendarDsl {
    // 파싱된 결과가 저장될 리스트
    List<DateInfo> dateList = []

    // --- DSL 진입점 ---
    static List<DateInfo> make(@DelegatesTo(CalendarDsl) Closure closure) {
        def dsl = new CalendarDsl()
        closure.delegate = dsl
        closure.resolveStrategy = Closure.DELEGATE_FIRST
        closure()
        return dsl.dateList
    }

    // 1. UserData { ... } 블록
    void UserData(Closure closure) {
        closure.delegate = this
        closure.resolveStrategy = Closure.DELEGATE_FIRST
        closure()
    }

    void dateData(Closure closure) {
        closure.delegate = this
        closure.resolveStrategy = Closure.DELEGATE_FIRST
        closure()
    }

    // 2. Name("이름") { ... } 함수
    void Name(String name, Closure closure) {
        def info = new DateInfo(name: name)
        def handler = new DateInfoHandler(info)

        closure.delegate = handler
        closure.resolveStrategy = Closure.DELEGATE_FIRST
        closure()

        dateList.add(info)
    }

    // --- 내부 핸들러 클래스들 ---

    // Name 블록 내부를 처리 (info, call 지원)
    class DateInfoHandler {
        DateInfo info
        
        DateInfoHandler(DateInfo info) { this.info = info }

        // info { ... } 블록
        void info(Closure cls) {
            def builder = new InfoPropertyBuilder(info)
            cls.delegate = builder
            cls.resolveStrategy = Closure.DELEGATE_FIRST
            cls()
        }

        // call "PluginName" 함수
        void callPlugin(String pluginName) {
            info.activePlugins.add(pluginName)
            
            // "Lunar"는 특수하게 플래그 처리 (나중에 플러그인 로더가 처리 가능)
            if (pluginName == "Lunar" || pluginName == "LunarCalculator") {
                info.isLunar = true
            }
        }
    }

    // info 블록 내부를 처리 (Year = 2009 지원)
    class InfoPropertyBuilder {
        DateInfo info
        
        InfoPropertyBuilder(DateInfo info) { this.info = info }

        // Groovy에서 "Year = 2009"는 setYear(2009)를 호출함
        void setYear(int v) { info.year = v }
        void setMonth(int v) { info.month = v }
        void setDay(int v) { info.day = v }
        void setType(String v) { info.type = v }
        
        // 혹시 "Year(2009)" 함수 스타일도 쓰고 싶다면 이것도 가능
        void Year(int v) { info.year = v }
        void Month(int v) { info.month = v }
        void Day(int v) { info.day = v }
        void Type(String v) { info.type = v }
    }
}
