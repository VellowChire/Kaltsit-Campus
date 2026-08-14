package p007cj.mobile.p013jt.common.oaid.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.huawei.hms.common.PackageConstants;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2187b;
import p007cj.mobile.p013jt.common.utils.C2355w0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2223l implements InterfaceC2187b {

    /* JADX INFO: renamed from: a */
    public final Context f3139a;

    /* JADX INFO: renamed from: b */
    public String f3140b;

    public C2223l(Context context) {
        this.f3139a = context;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final boolean mo1369a() {
        Context context = this.f3139a;
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                this.f3140b = "com.huawei.hwid";
            } else if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) != null) {
                this.f3140b = "com.huawei.hwid.tv";
            } else {
                this.f3140b = PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
                if (packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) == null) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final void mo1368a(C2355w0 c2355w0) {
        Context context = this.f3139a;
        if (context != null) {
            try {
                String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid");
                if (!TextUtils.isEmpty(string)) {
                    c2355w0.mo1367a(string);
                    return;
                }
            } catch (Exception unused) {
            }
            if (TextUtils.isEmpty(this.f3140b) && !mo1369a()) {
                c2355w0.mo1366a(new C2188c("Huawei Advertising ID not available"));
                return;
            }
            Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
            intent.setPackage(this.f3140b);
            ServiceConnectionC2232u.m1398a(this.f3139a, intent, c2355w0, new C2222k());
        }
    }
}
