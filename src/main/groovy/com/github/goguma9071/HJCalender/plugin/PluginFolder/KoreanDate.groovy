package com.github.goguma9071.HJCalender.plugin.PluginFolder

import com.github.goguma9071.HJCalender.core.CalendarDsl

def parsedData = CalendarDsl.make {

    dateData {

        Name("광복절") {

            info {
                Year = null
                Month = 8
                Day = 15
                Type = "national"
            }
        }

        Name("신정") {

            info {
                Year = null
                Month = 1
                Day = 1
                Type = "national"
            }
        }

        Name("구정") {

            info {

                Year = null
                Month = 1
                Day = 1
                Type = "national"
            }

            callplugin "Lunar"
        }
    }
}