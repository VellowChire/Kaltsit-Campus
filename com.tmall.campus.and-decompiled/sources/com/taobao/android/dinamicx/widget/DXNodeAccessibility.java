package com.taobao.android.dinamicx.widget;

/* JADX INFO: loaded from: classes6.dex */
public class DXNodeAccessibility {
    int accessibility = -1;
    String accessibilityRole;
    String accessibilityText;

    public DXNodeAccessibility deepClone() {
        DXNodeAccessibility dXNodeAccessibility = new DXNodeAccessibility();
        dXNodeAccessibility.accessibility = this.accessibility;
        dXNodeAccessibility.accessibilityText = this.accessibilityText;
        dXNodeAccessibility.accessibilityRole = this.accessibilityRole;
        return dXNodeAccessibility;
    }
}
