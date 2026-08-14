package com.bytedance.android.metrics;

/* JADX INFO: loaded from: classes4.dex */
public enum EnterMethod {
    NO_VALUE,
    VIDEO_CELL,
    VIDEO_HEAD,
    LIVE_CELL,
    LIVE_CARD;

    public String lowerName() {
        return name().toLowerCase();
    }
}
