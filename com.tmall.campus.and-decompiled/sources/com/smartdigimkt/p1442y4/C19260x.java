package com.smartdigimkt.p1442y4;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.smartdigimkt.y4.x */
/* JADX INFO: loaded from: classes6.dex */
public final class C19260x {

    /* JADX INFO: renamed from: a */
    public final PackageManager f71041a;

    public C19260x(Context context) {
        this.f71041a = context.getPackageManager();
    }

    /* JADX INFO: renamed from: a */
    public final String m78361a() {
        byte[] bArrDigest;
        PackageInfo packageInfo;
        Signature[] signatureArr;
        try {
            packageInfo = this.f71041a.getPackageInfo("com.huawei.hwid", 64);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        byte[] byteArray = (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length <= 0) ? new byte[0] : signatureArr[0].toByteArray();
        if (byteArray == null || byteArray.length == 0) {
            return null;
        }
        try {
            bArrDigest = MessageDigest.getInstance("SHA-256").digest(byteArray);
        } catch (NoSuchAlgorithmException unused2) {
            bArrDigest = new byte[0];
        }
        char[] cArr = AbstractC19254r.f71022a;
        char[] cArr2 = new char[bArrDigest.length << 1];
        int i = 0;
        for (byte b : bArrDigest) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b & 240) >>> 4];
            i += 2;
            cArr2[i2] = cArr[b & 15];
        }
        return new String(cArr2);
    }
}
