package com.kwad.sdk.utils;

import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.sdk.utils.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C15624l {
    /* JADX INFO: renamed from: s */
    public static void m71395s(String str, int i) {
        C14994c.m68247d("audioVideoLog", str + "_type_" + i + "_time_" + System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: at */
    public static void m71393at(String str, String str2) {
        C14994c.m68247d("callbackLog", str + str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m71394b(String str, String str2, String str3, String str4) {
        m71393at(str, str2 + "_" + str3 + "_" + str4);
    }
}
