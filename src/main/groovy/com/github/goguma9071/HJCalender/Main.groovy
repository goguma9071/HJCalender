package com.github.goguma9071.HJCalender

import com.github.goguma9071.HJCalender.ui.CalendarPane
import javafx.application.Application
import javafx.scene.Scene
import javafx.stage.Stage

class Main extends Application {

    @Override
    void start(Stage primaryStage) throws Exception {
        // 1. 달력 컴포넌트 생성
        def calendarPane = new CalendarPane()

        // 2. 윈도우(Scene)에 달력 컴포넌트를 담고 보여주기
        Scene scene = new Scene(calendarPane, 1200, 800)
        // CSS 파일 로드 및 Scene에 적용
        scene.getStylesheets().add(getClass().getResource("/com/github/goguma9071/HJCalender/ui/calendar.css").toExternalForm())
        primaryStage.title = 'HJCalender'
        primaryStage.scene = scene
        primaryStage.show()
    }

    static void main(String[] args) {
        Application.launch(Main.class, args)
    }
}