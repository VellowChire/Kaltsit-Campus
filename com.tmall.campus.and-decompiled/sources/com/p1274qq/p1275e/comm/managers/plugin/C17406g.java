package com.p1274qq.p1275e.comm.managers.plugin;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: renamed from: com.qq.e.comm.managers.plugin.g */
/* JADX INFO: loaded from: classes6.dex */
class C17406g {

    /* JADX INFO: renamed from: a */
    public final File f64839a;

    /* JADX INFO: renamed from: b */
    public final File f64840b;

    /* JADX INFO: renamed from: c */
    public String f64841c;

    /* JADX INFO: renamed from: d */
    public int f64842d;

    /* JADX INFO: renamed from: e */
    public String f64843e;

    public C17406g(File file, File file2) {
        this.f64839a = file;
        this.f64840b = file2;
    }

    /* JADX INFO: renamed from: a */
    public boolean m76257a(Context context, boolean z) {
        try {
            if (this.f64840b.exists() && this.f64839a.exists()) {
                String strM76262a = C17407h.m76262a(this.f64840b);
                this.f64843e = strM76262a;
                if (TextUtils.isEmpty(strM76262a)) {
                    return false;
                }
                String[] strArrSplit = this.f64843e.split("#####");
                if (strArrSplit.length == 2) {
                    String str = strArrSplit[1];
                    int iM76255a = m76255a(strArrSplit[0], 0);
                    if (C17402c.m76246a().m76248a(str, this.f64839a)) {
                        this.f64841c = str;
                        this.f64842d = iM76255a;
                        if (Build.VERSION.SDK_INT < 34 || context == null || context.getApplicationInfo() == null || context.getApplicationInfo().targetSdkVersion < 34 || !z) {
                            return true;
                        }
                        if (!this.f64839a.canWrite() && !this.f64839a.canExecute()) {
                            return this.f64839a.canRead();
                        }
                        return this.f64839a.setReadOnly();
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public int m76259b() {
        return this.f64842d;
    }

    /* JADX INFO: renamed from: c */
    public String m76260c() {
        return this.f64843e;
    }

    /* JADX INFO: renamed from: a */
    public String m76256a() {
        return this.f64841c;
    }

    /* JADX INFO: renamed from: a */
    public boolean m76258a(File file, File file2, Context context) {
        if (file == null || file2 == null) {
            return false;
        }
        if (file.equals(this.f64839a) || C17407h.m76268a(this.f64839a, file, context, true)) {
            return file2.equals(this.f64840b) || C17407h.m76268a(this.f64840b, file2, context, false);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final int m76255a(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return i;
        }
    }
}
