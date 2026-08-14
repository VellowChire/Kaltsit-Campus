package com.huawei.hms.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.device.C12554a;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.PackageManagerHelper;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class HMSPackageManager {

    /* JADX INFO: renamed from: f */
    public static HMSPackageManager f53694f;

    /* JADX INFO: renamed from: g */
    public static final Object f53695g = new Object();

    /* JADX INFO: renamed from: h */
    public static final Object f53696h = new Object();

    /* JADX INFO: renamed from: a */
    public final Context f53697a;

    /* JADX INFO: renamed from: b */
    public final PackageManagerHelper f53698b;

    /* JADX INFO: renamed from: c */
    public String f53699c;

    /* JADX INFO: renamed from: d */
    public String f53700d;

    /* JADX INFO: renamed from: e */
    public int f53701e;

    public HMSPackageManager(Context context) {
        this.f53697a = context;
        this.f53698b = new PackageManagerHelper(context);
    }

    public static HMSPackageManager getInstance(Context context) {
        synchronized (f53695g) {
            try {
                if (f53694f == null) {
                    if (context.getApplicationContext() != null) {
                        f53694f = new HMSPackageManager(context.getApplicationContext());
                    } else {
                        f53694f = new HMSPackageManager(context);
                    }
                    f53694f.m57371b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f53694f;
    }

    /* JADX INFO: renamed from: a */
    public final Pair<String, String> m57369a() {
        List<ResolveInfo> listQueryIntentServices = this.f53697a.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), 128);
        if (listQueryIntentServices.size() == 0) {
            return null;
        }
        Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().serviceInfo;
            String str = serviceInfo.applicationInfo.packageName;
            Bundle bundle = serviceInfo.metaData;
            if (bundle == null) {
                HMSLog.m57337e("HMSPackageManager", "skip package " + str + " for metadata is null");
            } else if (!bundle.containsKey("hms_app_signer")) {
                HMSLog.m57337e("HMSPackageManager", "skip package " + str + " for no signer");
            } else if (bundle.containsKey("hms_app_cert_chain")) {
                String packageSignature = this.f53698b.getPackageSignature(str);
                if (m57370a(str + "&" + packageSignature, bundle.getString("hms_app_signer"), bundle.getString("hms_app_cert_chain"))) {
                    return new Pair<>(str, packageSignature);
                }
                HMSLog.m57337e("HMSPackageManager", "checkSinger failed");
            } else {
                HMSLog.m57337e("HMSPackageManager", "skip package " + str + " for no cert chain");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m57371b() {
        synchronized (f53696h) {
            try {
                Pair<String, String> pairM57369a = m57369a();
                if (pairM57369a == null) {
                    HMSLog.m57337e("HMSPackageManager", "Failed to find HMS apk");
                    this.f53699c = null;
                    this.f53700d = null;
                    this.f53701e = 0;
                    return;
                }
                this.f53699c = (String) pairM57369a.first;
                this.f53700d = (String) pairM57369a.second;
                this.f53701e = this.f53698b.getPackageVersionCode(getHMSPackageName());
                HMSLog.m57339i("HMSPackageManager", "Succeed to find HMS apk: " + this.f53699c + " version: " + this.f53701e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m57372c() {
        Bundle bundle;
        PackageManager packageManager = this.f53697a.getPackageManager();
        if (packageManager == null) {
            HMSLog.m57337e("HMSPackageManager", "In isMinApkVersionEffective, Failed to get 'PackageManager' instance.");
            return true;
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(getHMSPackageName(), 128).applicationInfo;
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("com.huawei.hms.kit.api_level:hmscore") && (getHmsVersionCode() >= 50000000 || getHmsVersionCode() <= 19999999)) {
                HMSLog.m57339i("HMSPackageManager", "MinApkVersion is disabled.");
                return false;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m57337e("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.");
        }
        return true;
    }

    public String getHMSFingerprint() {
        String str = this.f53700d;
        return str == null ? "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05" : str;
    }

    public String getHMSPackageName() {
        refresh();
        String str = this.f53699c;
        if (str != null) {
            if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.f53698b.getPackageStates(str))) {
                HMSLog.m57339i("HMSPackageManager", "The package name is not installed and needs to be refreshed again");
                m57371b();
            }
            String str2 = this.f53699c;
            if (str2 != null) {
                return str2;
            }
        }
        if (!PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.f53698b.getPackageStates("com.huawei.hwid"))) {
            this.f53698b.getPackageSignature("com.huawei.hwid").equalsIgnoreCase("B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05");
        }
        return "com.huawei.hwid";
    }

    public PackageManagerHelper.PackageStates getHMSPackageStates() {
        if (TextUtils.isEmpty(this.f53699c) || TextUtils.isEmpty(this.f53700d)) {
            m57371b();
            return this.f53698b.getPackageStates(this.f53699c);
        }
        PackageManagerHelper.PackageStates packageStates = this.f53698b.getPackageStates(this.f53699c);
        return (packageStates != PackageManagerHelper.PackageStates.ENABLED || this.f53700d.equals(this.f53698b.getPackageSignature(this.f53699c))) ? packageStates : PackageManagerHelper.PackageStates.NOT_INSTALLED;
    }

    public int getHmsVersionCode() {
        return this.f53698b.getPackageVersionCode(getHMSPackageName());
    }

    public boolean hmsVerHigherThan(int i) {
        if (this.f53701e >= i || !m57372c()) {
            return true;
        }
        int packageVersionCode = this.f53698b.getPackageVersionCode(getHMSPackageName());
        this.f53701e = packageVersionCode;
        return packageVersionCode >= i;
    }

    public boolean isApkUpdateNecessary(int i) {
        int hmsVersionCode = getHmsVersionCode();
        HMSLog.m57339i("HMSPackageManager", "current versionCode:" + hmsVersionCode + ", minimum version requirements: " + i);
        return m57372c() && hmsVersionCode < i;
    }

    public void refresh() {
        if (TextUtils.isEmpty(this.f53699c) || TextUtils.isEmpty(this.f53700d)) {
            m57371b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m57370a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            List<X509Certificate> listM56440b = C12554a.m56440b(str3);
            if (listM56440b.size() == 0) {
                HMSLog.m57337e("HMSPackageManager", "certChain is empty");
                return false;
            }
            if (!C12554a.m56437a(C12554a.m56430a(this.f53697a), listM56440b)) {
                HMSLog.m57337e("HMSPackageManager", "failed to verify cert chain");
                return false;
            }
            X509Certificate x509Certificate = listM56440b.get(listM56440b.size() - 1);
            if (!C12554a.m56435a(x509Certificate, "Huawei CBG HMS")) {
                HMSLog.m57337e("HMSPackageManager", "CN is invalid");
                return false;
            }
            if (!C12554a.m56442b(x509Certificate, "Huawei CBG Cloud Security Signer")) {
                HMSLog.m57337e("HMSPackageManager", "OU is invalid");
                return false;
            }
            if (C12554a.m56436a(x509Certificate, str, str2)) {
                return true;
            }
            HMSLog.m57337e("HMSPackageManager", "signature is invalid: " + str);
            return false;
        }
        HMSLog.m57337e("HMSPackageManager", "args is invalid");
        return false;
    }
}
