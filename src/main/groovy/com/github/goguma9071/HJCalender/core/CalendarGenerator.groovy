package com.github.goguma9071.HJCalender.core

import java.time.LocalDate
import java.time.YearMonth

class CalendarGenerator {


    static List<Date> generateMonth(def year, def month) {

        List<Date> dates = []

        // 연도와 월 정보
        YearMonth yearMonth = YearMonth.of(year, month)
        //3. 해당 월 총 일수 합계
        def daysInMonth = yearMonth.lengthOfMonth()
        (1..daysInMonth).each { day ->
            LocalDate localDate = yearMonth.atDay(day)
            String dayOfWeek = localDate.getDayOfWeek().name()
            def date = new Date(year, month, day, dayOfWeek)
            dates.add(date)
        }

        return dates
    }



}