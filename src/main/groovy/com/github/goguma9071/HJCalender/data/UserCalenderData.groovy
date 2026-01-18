package com.github.goguma9071.HJCalender.data

import com.github.goguma9071.HJCalender.core.CalendarDsl

/*
 * 사용자 달력 데이터 정의 파일
 * 실행 시(Run) 정의된 데이터를 콘솔에 출력합니다.
 */

// 1. DSL 엔진을 통해 데이터 정의 시작
def parsedData = CalendarDsl.make {
    
    UserData {
        
        // 님이 원하셨던 스타일!
        Name("내 생일") {
            
            info {
                Year = 2009
                Month = 8
                Day = 16
                Type = "celebrate"
            }
            
            // 데이터가 직접 플러그인을 호출
            callPlugin "Lunar"
        }

        Name("크리스마스") {
            info {
                Year = 2026
                Month = 12
                Day = 25
                Type = "holiday"
            }
            // 양력이므로 Lunar 호출 안 함
        }
    }
}

// 2. 결과 확인 (콘솔 출력)
println "=== 파싱된 달력 데이터 ==="
parsedData.each { date ->
    println date
}