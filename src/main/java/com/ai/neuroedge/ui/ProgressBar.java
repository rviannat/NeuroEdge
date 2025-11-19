package com.ai.neuroedge.ui;

public class ProgressBar {
    public static void showProgress(double progress) {
        int width = 40;
        int pos = (int) (width * progress);
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < width; i++) {
            if (i < pos) bar.append("=");
            else if (i == pos) bar.append(">");
            else bar.append(" ");
        }
        bar.append("] ").append(String.format("%.1f%%", progress * 100));
        System.out.print("\r" + bar);
        if (progress >= 1.0) System.out.println();
    }
}
