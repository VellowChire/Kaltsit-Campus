package com.amap.api.col.p0933l;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.amap.api.col.3l.cv */
/* JADX INFO: compiled from: EngineStyleKeyItem.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3880cv {

    /* JADX INFO: renamed from: a */
    public int f6174a;

    /* JADX INFO: renamed from: b */
    public int[] f6175b;

    /* JADX INFO: renamed from: c */
    public int f6176c;

    /* JADX INFO: renamed from: d */
    public int f6177d;

    /* JADX INFO: renamed from: e */
    public String f6178e;

    /* JADX INFO: renamed from: f */
    public String f6179f;

    /* JADX INFO: renamed from: g */
    public String f6180g;

    public C3880cv(int i, int[] iArr, String str, String str2, String str3) {
        this.f6174a = i;
        this.f6175b = iArr;
        this.f6178e = str;
        this.f6179f = str2;
        this.f6180g = str3;
        str = TextUtils.isEmpty(str) ? str2 : str;
        this.f6176c = -1000;
        if ("regions".equals(str)) {
            this.f6176c = 1001;
        } else if ("water".equals(str)) {
            this.f6176c = 1002;
        } else if ("buildings".equals(str)) {
            this.f6176c = 1003;
        } else if ("roads".equals(str)) {
            this.f6176c = 1004;
        } else if ("labels".equals(str)) {
            this.f6176c = 1005;
        } else if ("borders".equals(str)) {
            this.f6176c = 1006;
        }
        this.f6177d = (i * 1000) + iArr.hashCode();
    }
}
