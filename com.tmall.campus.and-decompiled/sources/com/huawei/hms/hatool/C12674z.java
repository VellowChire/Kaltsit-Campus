package com.huawei.hms.hatool;

import android.util.Log;

/* JADX INFO: renamed from: com.huawei.hms.hatool.z */
/* JADX INFO: loaded from: classes5.dex */
public class C12674z {

    /* JADX INFO: renamed from: a */
    public boolean f53446a = false;

    /* JADX INFO: renamed from: b */
    public int f53447b = 4;

    /* JADX INFO: renamed from: a */
    public static String m57068a() {
        return "HiAnalyticsSDK_2.2.0.308" + C12637i1.m56840a();
    }

    /* JADX INFO: renamed from: a */
    public void m57069a(int i) {
        Log.i("HiAnalyticsSDK", "\n=======================================\n " + m57068a() + "\n=======================================");
        this.f53447b = i;
        this.f53446a = true;
    }

    /* JADX INFO: renamed from: a */
    public void m57070a(int i, String str, String str2) {
        if (i == 3) {
            Log.d(str, str2);
            return;
        }
        if (i == 5) {
            Log.w(str, str2);
        } else if (i != 6) {
            Log.i(str, str2);
        } else {
            Log.e(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m57071b(int i, String str, String str2) {
        m57070a(i, "HiAnalyticsSDK", str + "=> " + str2);
    }

    /* JADX INFO: renamed from: b */
    public boolean m57072b(int i) {
        return this.f53446a && i >= this.f53447b;
    }
}
