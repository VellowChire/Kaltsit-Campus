package com.bytedance.android.metrics;

/* JADX INFO: loaded from: classes4.dex */
public enum ActionType {
    CLICK,
    DRAW;

    public String lowerName() {
        return name().toLowerCase();
    }
}
