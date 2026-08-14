package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.xiaomi.push.bu */
/* JADX INFO: loaded from: classes8.dex */
public class C24211bu {

    /* JADX INFO: renamed from: a */
    public static volatile C24211bu f76171a;

    /* JADX INFO: renamed from: a */
    public Context f76172a;

    public C24211bu(Context context) {
        this.f76172a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C24211bu m84216a(Context context) {
        if (f76171a == null) {
            synchronized (C24211bu.class) {
                try {
                    if (f76171a == null) {
                        f76171a = new C24211bu(context);
                    }
                } finally {
                }
            }
        }
        return f76171a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized long m84217a(String str, String str2, long j) {
        try {
        } catch (Throwable unused) {
            return j;
        }
        return this.f76172a.getSharedPreferences(str, 4).getLong(str2, j);
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m84218a(String str, String str2, String str3) {
        try {
        } catch (Throwable unused) {
            return str3;
        }
        return this.f76172a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m84219a(String str, String str2, long j) {
        SharedPreferences.Editor editorEdit = this.f76172a.getSharedPreferences(str, 4).edit();
        editorEdit.putLong(str2, j);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m84220a(String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit = this.f76172a.getSharedPreferences(str, 4).edit();
        editorEdit.putString(str2, str3);
        editorEdit.commit();
    }
}
