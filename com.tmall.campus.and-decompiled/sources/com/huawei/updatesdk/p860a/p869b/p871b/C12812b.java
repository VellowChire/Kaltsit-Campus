package com.huawei.updatesdk.p860a.p869b.p871b;

import android.content.Intent;
import android.os.Bundle;
import com.huawei.updatesdk.p860a.p861a.C12793a;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.b.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C12812b {

    /* JADX INFO: renamed from: a */
    private Intent f54000a;

    private C12812b(Intent intent) {
        this.f54000a = intent;
    }

    /* JADX INFO: renamed from: a */
    public static C12812b m57721a(Intent intent) {
        return new C12812b(intent);
    }

    /* JADX INFO: renamed from: a */
    public int m57722a(String str, int i) {
        if (m57729d()) {
            try {
                return this.f54000a.getIntExtra(str, i);
            } catch (Exception unused) {
                C12793a.m57626a("SecureIntent", "getIntExtra exception!");
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public String m57723a() {
        String action;
        return (!m57729d() || (action = this.f54000a.getAction()) == null) ? "" : action;
    }

    /* JADX INFO: renamed from: a */
    public String m57724a(String str) {
        if (!m57729d()) {
            return "";
        }
        try {
            return this.f54000a.getStringExtra(str);
        } catch (Exception unused) {
            C12793a.m57626a("SecureIntent", "getStringExtra exception!");
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m57725a(String str, boolean z) {
        if (m57729d()) {
            try {
                return this.f54000a.getBooleanExtra(str, z);
            } catch (Exception unused) {
                C12793a.m57626a("SecureIntent", "getBooleanExtra exception!");
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public long m57726b(String str, int i) {
        if (m57729d()) {
            try {
                return this.f54000a.getLongExtra(str, i);
            } catch (Exception unused) {
                C12793a.m57626a("SecureIntent", "getIntExtra exception!");
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: b */
    public Bundle m57727b() {
        if (m57729d()) {
            return this.f54000a.getExtras();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public Intent m57728c() {
        return this.f54000a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m57729d() {
        return this.f54000a != null;
    }
}
