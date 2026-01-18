package com.github.goguma9071.HJCalender.model

trait DateFeature {
    String name
    Integer year, month, day
    String type
}

trait PluginFeature {
    List<String> activePlugins = []
    boolean isLunar = false

    void callPlugin(String pluginName) {
        activePlugins.add(pluginName)
    }

    boolean hasPlugin(String name) {
        return activePlugins.contains(name)
    }
}