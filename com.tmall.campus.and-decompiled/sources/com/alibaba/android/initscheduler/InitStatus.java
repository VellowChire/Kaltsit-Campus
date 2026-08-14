package com.alibaba.android.initscheduler;

/* JADX INFO: loaded from: classes2.dex */
public enum InitStatus {
    NONE("NONE"),
    UNSTART("UNSTART"),
    INITING("INITING"),
    INITED("INITED");

    private String status;

    InitStatus(String str) {
        this.status = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.status;
    }
}
