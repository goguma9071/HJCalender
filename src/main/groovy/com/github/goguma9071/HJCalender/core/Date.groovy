package com.github.goguma9071.HJCalender.core

import groovy.transform.Immutable

@Immutable
class Date {

    int year
    int month
    int day
    String dayOfWeek

    @Override
    String toString() {
        return String.format("%04d-%02d-%02d", year, month, day)
    }
}

@Immutable
class DateInfo {

    String id
    Date date
    String name
    String description
    String type
    String category
    boolean isHoliday
    String source

}