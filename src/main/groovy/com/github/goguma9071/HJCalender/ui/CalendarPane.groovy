package com.github.goguma9071.HJCalender.ui

import com.github.goguma9071.HJCalender.core.CalendarGenerator
import javafx.geometry.HPos
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.layout.BorderPane
import javafx.scene.layout.GridPane
import javafx.scene.layout.HBox
import java.time.LocalDate

// BorderPane 자체를 상속받아 하나의 완성된 '달력 컴포넌트'로 만듭니다.
class CalendarPane extends BorderPane {

    // 이 컴포넌트가 자신의 상태(현재 연/월)를 직접 관리합니다.
    private int currentYear
    private int currentMonth

    private Label monthLabel
    private GridPane calendarGrid

    // 생성자
    CalendarPane() {
        // --- 0. 현재 연/월 초기화 ---
        def now = LocalDate.now()
        currentYear = now.getYear()
        currentMonth = now.getMonthValue()

        // --- 1. 상단 네비게이션 UI 생성 ---
        def prevMonthButton = new Button("이전")
        monthLabel = new Label() // 라벨은 updateCalendarDisplay에서 텍스트 설정
        def nextMonthButton = new Button("다음")

        def topNavigation = new HBox(10, prevMonthButton, monthLabel, nextMonthButton)
        topNavigation.alignment = Pos.CENTER

        // --- 2. 중앙 달력 그리드 UI 생성 ---
        calendarGrid = new GridPane()
        calendarGrid.getStyleClass().add("calendar-grid") // 스타일 클래스 추가
        calendarGrid.alignment = Pos.CENTER
        calendarGrid.hgap = 5
        calendarGrid.vgap = 5

        // --- 3. 생성된 UI 컴포넌트들을 BorderPane(this)에 배치 ---
        this.top = topNavigation
        this.center = calendarGrid

        // --- 4. 달력 초기화 및 표시 ---
        updateCalendarDisplay()

        // --- 5. 버튼 이벤트 처리 ---
        prevMonthButton.onAction = {
            currentMonth--
            if (currentMonth < 1) {
                currentMonth = 12
                currentYear--
            }
            updateCalendarDisplay()
        }

        nextMonthButton.onAction = {
            currentMonth++
            if (currentMonth > 12) {
                currentMonth = 1
                currentYear++
            }
            updateCalendarDisplay()
        }
    }

    // 달력 그리드를 업데이트하는 메소드 (Main.groovy에 있던 것과 동일)
    private void updateCalendarDisplay() {
        monthLabel.text = "${currentYear}년 ${currentMonth}월"
        calendarGrid.children.clear()

        def daysOfWeek = ["일", "월", "화", "수", "목", "금", "토"]
        daysOfWeek.eachWithIndex { day, index ->
            def dayLabel = new Label(day)
            dayLabel.getStyleClass().add("day-header-label") // 스타일 클래스 추가
            dayLabel.style = "-fx-font-weight: bold;" // 스타일 클래스로 이동 가능
            calendarGrid.add(dayLabel, index, 0)
            GridPane.setHalignment(dayLabel, HPos.CENTER)
        }

        def monthDates = CalendarGenerator.generateMonth(currentYear, currentMonth)

        int startColumn = 0
        switch (monthDates[0].dayOfWeek) {
            case 'SUNDAY': startColumn = 0; break;
            case 'MONDAY': startColumn = 1; break;
            case 'TUESDAY': startColumn = 2; break;
            case 'WEDNESDAY': startColumn = 3; break;
            case 'THURSDAY': startColumn = 4; break;
            case 'FRIDAY': startColumn = 5; break;
            case 'SATURDAY': startColumn = 6; break;
        }

        int currentRow = 1
        int currentColumn = startColumn

        monthDates.each { date ->
            def dayNumberLabel = new Label(date.day.toString())
            dayNumberLabel.getStyleClass().add("day-cell")
            if (date.dayOfWeek == 'SUNDAY') {
                dayNumberLabel.getStyleClass().add("sunday")
            } else if (date.dayOfWeek == 'SATURDAY') {
                dayNumberLabel.getStyleClass().add("saturday")
            }
            calendarGrid.add(dayNumberLabel, currentColumn, currentRow)
            GridPane.setHalignment(dayNumberLabel, HPos.CENTER)

            currentColumn++
            if (currentColumn > 6) {
                currentColumn = 0
                currentRow++
            }
        }
    }
}
