package com.p1265qm.advlib.trdparty.identifier.utils;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17350a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1273t.C17375a;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.g */
/* JADX INFO: loaded from: classes6.dex */
@TargetApi(14)
public final class C17361g {

    /* JADX INFO: renamed from: a */
    private static final String[] f64512a = {"/dev/socket/genyd", "/dev/socket/baseband_genyd"};

    /* JADX INFO: renamed from: b */
    private static final String[] f64513b = {"/dev/socket/qemud", "/dev/qemu_pipe"};

    /* JADX INFO: renamed from: c */
    private static final String[] f64514c = {"ueventd.android_x86.rc", "x86.prop", "ueventd.ttVM_x86.rc", "init.ttVM_x86.rc", "fstab.ttVM_x86", "fstab.vbox86", "init.vbox86.rc", "ueventd.vbox86.rc"};

    /* JADX INFO: renamed from: d */
    private static final String[] f64515d = {"fstab.andy", "ueventd.andy.rc"};

    /* JADX INFO: renamed from: e */
    private static final String[] f64516e = {"fstab.nox", "init.nox.rc", "ueventd.nox.rc"};

    /* JADX INFO: renamed from: f */
    @SuppressLint({"StaticFieldLeak"})
    private static C17361g f64517f;

    /* JADX INFO: renamed from: g */
    private final Context f64518g;

    /* JADX INFO: renamed from: h */
    private boolean f64519h = false;

    /* JADX INFO: renamed from: i */
    private boolean f64520i = true;

    /* JADX INFO: renamed from: j */
    private List<String> f64521j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private String f64522k;

    private C17361g(Context context) {
        this.f64518g = context;
        this.f64521j.addAll(Arrays.asList(C17350a.m75833w().split(SymbolExpUtil.SYMBOL_COMMA)));
    }

    /* JADX INFO: renamed from: a */
    public static C17361g m75983a(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null.");
        }
        if (f64517f == null) {
            f64517f = new C17361g(context);
        }
        return f64517f;
    }

    /* JADX INFO: renamed from: d */
    public static String m75986d() {
        return "Build.PRODUCT: " + Build.PRODUCT + "\nBuild.MANUFACTURER: " + Build.MANUFACTURER + "\nBuild.BRAND: " + Build.BRAND + "\nBuild.DEVICE: " + Build.DEVICE + "\nBuild.MODEL: " + Build.MODEL + "\nBuild.HARDWARE: " + Build.HARDWARE + "\nBuild.FINGERPRINT: " + Build.FINGERPRINT;
    }

    /* JADX INFO: renamed from: b */
    public boolean m75988b() {
        try {
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        if (this.f64520i && !this.f64521j.isEmpty()) {
            if (!TextUtils.isEmpty(this.f64522k)) {
                return true;
            }
            PackageManager packageManager = this.f64518g.getPackageManager();
            for (String str : this.f64521j) {
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
                if (launchIntentForPackage != null && !packageManager.queryIntentActivities(launchIntentForPackage, 65536).isEmpty()) {
                    this.f64522k = str;
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean m75989c() {
        m75984a(m75986d());
        boolean zM76097a = C17375a.m76096o().m76097a(this.f64518g, null);
        if (zM76097a) {
            return zM76097a;
        }
        boolean zM75987a = m75987a();
        m75984a("Check Advanced " + zM75987a);
        return zM75987a;
    }

    /* JADX INFO: renamed from: e */
    public String m75990e() {
        return (TextUtils.isEmpty(this.f64522k) && m75988b()) ? this.f64522k : "";
    }

    /* JADX INFO: renamed from: a */
    public boolean m75987a() {
        try {
            if (!m75985a(f64512a, "Geny") && !m75985a(f64515d, "Andy") && !m75985a(f64516e, "Nox")) {
                if (!m75985a(f64513b, "Pipes")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m75985a(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (new File(str2).exists()) {
                m75984a("Check " + str + " is detected");
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m75984a(String str) {
        if (this.f64519h) {
            Log.d(C17361g.class.getName(), str);
        }
    }
}
