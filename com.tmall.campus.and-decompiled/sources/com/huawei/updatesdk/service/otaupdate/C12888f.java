package com.huawei.updatesdk.service.otaupdate;

import android.text.TextUtils;
import com.huawei.hms.common.PackageConstants;

/* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.f */
/* JADX INFO: loaded from: classes5.dex */
public class C12888f {

    /* JADX INFO: renamed from: e */
    private static C12888f f54153e = new C12888f();

    /* JADX INFO: renamed from: a */
    private String f54154a;

    /* JADX INFO: renamed from: b */
    private String f54155b;

    /* JADX INFO: renamed from: c */
    private String f54156c = PackageConstants.SERVICES_PACKAGE_APPMARKET;

    /* JADX INFO: renamed from: d */
    private String f54157d;

    private C12888f() {
    }

    /* JADX INFO: renamed from: f */
    public static C12888f m58015f() {
        return f54153e;
    }

    /* JADX INFO: renamed from: a */
    public String m58016a() {
        return !TextUtils.isEmpty(this.f54154a) ? this.f54154a : this.f54155b;
    }

    /* JADX INFO: renamed from: a */
    public void m58017a(String str) {
        this.f54155b = str;
    }

    /* JADX INFO: renamed from: b */
    public String m58018b() {
        return this.f54154a;
    }

    /* JADX INFO: renamed from: b */
    public void m58019b(String str) {
        this.f54154a = str;
    }

    /* JADX INFO: renamed from: c */
    public String m58020c() {
        return this.f54156c;
    }

    /* JADX INFO: renamed from: c */
    public void m58021c(String str) {
        this.f54157d = str;
    }

    /* JADX INFO: renamed from: d */
    public void m58022d(String str) {
        this.f54156c = str;
    }

    /* JADX INFO: renamed from: d */
    public boolean m58023d() {
        String str = this.f54154a;
        if (str != null) {
            return str.equals(this.f54155b);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m58024e() {
        return TextUtils.equals(this.f54157d, "AppTouch");
    }
}
