package com.anythink.core.common.p202v;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.anythink.core.common.v.ab */
/* JADX INFO: loaded from: classes2.dex */
final class C5171ab {

    /* JADX INFO: renamed from: a */
    private final PackageManager f17558a;

    public C5171ab(Context context) {
        this.f17558a = context.getPackageManager();
    }

    /* JADX INFO: renamed from: a */
    public final a m14290a(String str) {
        if (TextUtils.isEmpty(str)) {
            return a.NOT_INSTALLED;
        }
        try {
            return this.f17558a.getApplicationInfo(str, 0).enabled ? a.ENABLED : a.DISABLED;
        } catch (PackageManager.NameNotFoundException unused) {
            return a.NOT_INSTALLED;
        }
    }

    /* JADX INFO: renamed from: c */
    private int m14287c(String str) {
        try {
            PackageInfo packageInfo = this.f17558a.getPackageInfo(str, 16);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    private String m14288d(String str) {
        try {
            PackageInfo packageInfo = this.f17558a.getPackageInfo(str, 16);
            if (packageInfo != null) {
                String str2 = packageInfo.versionName;
                if (str2 != null) {
                    return str2;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public final String m14291b(String str) {
        byte[] bArrM14289e = m14289e(str);
        if (bArrM14289e == null || bArrM14289e.length == 0) {
            return null;
        }
        return C5209w.m14751a(m14286a(bArrM14289e));
    }

    /* JADX INFO: renamed from: e */
    private byte[] m14289e(String str) {
        Signature[] signatureArr;
        try {
            PackageInfo packageInfo = this.f17558a.getPackageInfo(str, 64);
            if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length > 0) {
                return signatureArr[0].toByteArray();
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return new byte[0];
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m14286a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA-256").digest(bArr);
        } catch (NoSuchAlgorithmException unused) {
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.v.ab$a */
    public enum a {
        ENABLED,
        DISABLED,
        NOT_INSTALLED;

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ a[] m14292a() {
            return new a[]{ENABLED, DISABLED, NOT_INSTALLED};
        }
    }
}
