package com.nlf.calendar;

/* JADX INFO: loaded from: classes6.dex */
public class TaoFestival {
    public final String name;
    public final String remark;

    public TaoFestival(String str, String str2) {
        this.name = str;
        this.remark = str2 == null ? "" : str2;
    }

    public TaoFestival(String str) {
        this(str, null);
    }

    public String toString() {
        return this.name;
    }
}
