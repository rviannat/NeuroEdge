package com.ai.neuroedge.ui;

public class UILogger {

    public static void info(String msg) {
        System.out.println("\u001B[36m[INFO]\u001B[0m " + msg);
    }

    public static void success(String msg) {
        System.out.println("\u001B[32m[SUCCESS]\u001B[0m " + msg);
    }

    public static void warn(String msg) {
        System.out.println("\u001B[33m[WARN]\u001B[0m " + msg);
    }

    public static void error(String msg) {
        System.err.println("\u001B[31m[ERROR]\u001B[0m " + msg);
    }
}
