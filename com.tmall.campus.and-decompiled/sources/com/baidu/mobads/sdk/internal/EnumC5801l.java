package com.baidu.mobads.sdk.internal;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.l */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC5801l {
    NEWS("news", 0),
    IMAGE("image", 1),
    VIDEO("video", 2),
    TOPIC("topic", 3),
    AD("ad", 4),
    HOTDOC("hotkey", 5),
    SMALLVIDEO("smallvideo", 6),
    RECALLNEWS("recallNews", 8),
    POLICETASK("policetask", 9);


    /* JADX INFO: renamed from: j */
    String f21670j;

    /* JADX INFO: renamed from: k */
    int f21671k;

    EnumC5801l(String str, int i) {
        this.f21670j = str;
        this.f21671k = i;
    }

    /* JADX INFO: renamed from: b */
    public String m18583b() {
        return this.f21670j;
    }

    /* JADX INFO: renamed from: c */
    public int m18584c() {
        return this.f21671k;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC5801l m18582b(String str) {
        for (EnumC5801l enumC5801l : values()) {
            if (enumC5801l != null && TextUtils.isEmpty(enumC5801l.f21670j) && enumC5801l.f21670j.equals(str)) {
                return enumC5801l;
            }
        }
        return null;
    }
}
