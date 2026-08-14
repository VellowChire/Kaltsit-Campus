package com.octopus.p1218ad.p1221c.p1226e;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.octopus.ad.c.e.e */
/* JADX INFO: compiled from: SupportInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17117e {

    /* JADX INFO: renamed from: a */
    String f62882a;

    /* JADX INFO: renamed from: b */
    Boolean f62883b;

    /* JADX INFO: renamed from: a */
    public boolean m74190a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TextUtils.equals(this.f62882a, str);
    }

    /* JADX INFO: renamed from: b */
    public void m74191b(String str) {
        this.f62882a = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m74189a() {
        return this.f62883b != null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m74192b() {
        Boolean bool = this.f62883b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m74188a(boolean z) {
        this.f62883b = Boolean.valueOf(z);
    }
}
