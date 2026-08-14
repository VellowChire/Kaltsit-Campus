package com.nlf.calendar;

/* JADX INFO: loaded from: classes6.dex */
public class FotoFestival {
    public final boolean everyMonth;
    public final String name;
    public final String remark;
    public final String result;

    public FotoFestival(String str, String str2, boolean z, String str3) {
        this.name = str;
        this.result = str2 == null ? "" : str2;
        this.everyMonth = z;
        this.remark = str3 == null ? "" : str3;
    }

    public FotoFestival(String str) {
        this(str, null);
    }

    public FotoFestival(String str, String str2) {
        this(str, str2, false);
    }

    public FotoFestival(String str, String str2, boolean z) {
        this(str, str2, z, null);
    }

    public String toString() {
        return this.name;
    }
}
