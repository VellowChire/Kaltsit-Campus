package com.bykv.p828vk.component.ttvideo.log;

import com.byazt.p505ln.C8826qa;
import com.bykv.p828vk.component.ttvideo.player.Keep;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public final class MyLog {
    private static final boolean DEBUG = false;
    private static final boolean INFO = true;

    /* JADX INFO: renamed from: d */
    public static void m55241d(String str, String str2) {
    }

    private MyLog() {
    }

    /* JADX INFO: renamed from: i */
    public static void m55243i(String str, String str2) {
        C8826qa.m41121a(str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m55245w(String str, String str2) {
        C8826qa.m41121a(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m55242e(String str, String str2) {
        C8826qa.m41125dt(str, str2);
    }

    /* JADX INFO: renamed from: t */
    public static void m55244t(String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return;
        }
        if (str2.length() > 3072) {
            while (str2.length() > 3072) {
                String strSubstring = str2.substring(0, 3072);
                str2 = str2.replace(strSubstring, "");
                C8826qa.m41125dt(str, strSubstring);
            }
        }
        C8826qa.m41125dt(str, str2);
    }
}
