package com.p1574uc.webview.internal.setup.verify;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Base64;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.p1576io.C23700d;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.ByteBuffer;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.HashSet;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.verify.c */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23816c {

    /* JADX INFO: renamed from: a */
    private static final byte[] f74807a = Base64.decode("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", 2);

    /* JADX INFO: renamed from: a */
    public static boolean m82264a(Context context, String str) {
        StringBuilder sb;
        long jCurrentTimeMillis;
        Signature[] signatureArrM82268a;
        StringBuilder sb2;
        StringBuilder sb3;
        if (!new File(str).exists()) {
            return false;
        }
        Log.m81515d("Verifier.dex", "verify: file = ".concat(String.valueOf(str)));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
            signatureArrM82268a = a.m82268a(str);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                sb = new StringBuilder("Verify: total costs:");
            } catch (Throwable th2) {
                Log.m81515d("Verifier.dex", "Verify: total costs:" + (System.currentTimeMillis() - jCurrentTimeMillis2) + "ms");
                throw th2;
            }
        }
        if (signatureArrM82268a != null && signatureArrM82268a.length > 0) {
            PublicKey[] publicKeyArrM82270a = a.m82270a(signatureArrM82268a);
            if (!a.m82266a(publicKeyArrM82270a)) {
                Log.m81515d("Verifier.dex", "verify: step 0: get PublicKeys of archive ok. Costs " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms.");
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                if (m82265a(publicKeyArrM82270a, a.m82267a(context, context.getPackageName()))) {
                    Log.m81515d("Verifier.dex", "verify: step 1: get Signatures of app from current context and verify ok. Costs " + (System.currentTimeMillis() - jCurrentTimeMillis3) + "ms.");
                    sb3 = new StringBuilder("Verify: total costs:");
                } else {
                    Log.m81515d("Verifier.dex", "verify: step 1: get Signatures of app from current context and verify failed. Costs " + (System.currentTimeMillis() - jCurrentTimeMillis3) + "ms.");
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    try {
                        if (m82265a(publicKeyArrM82270a, a.m82269a(f74807a))) {
                            Log.m81515d("Verifier.dex", "verify: step 2: get Signatures of app from hardcode app and verify ok. Costs " + (System.currentTimeMillis() - jCurrentTimeMillis4) + "ms.");
                            sb3 = new StringBuilder("Verify: total costs:");
                        }
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                    Log.m81515d("Verifier.dex", "verify: step 2: get Signatures of app from hardcode app and verify failed. Costs " + (System.currentTimeMillis() - jCurrentTimeMillis4) + "ms.");
                    sb = new StringBuilder("Verify: total costs:");
                }
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                sb3.append("ms");
                Log.m81515d("Verifier.dex", sb3.toString());
                return true;
            }
            Log.m81515d("Verifier.dex", "verify: failed: PublicKeys of archive is empty. Costs " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms.");
            sb2 = new StringBuilder("Verify: total costs:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
            sb.append("ms");
            Log.m81515d("Verifier.dex", sb.toString());
            return false;
        }
        Log.m81515d("Verifier.dex", "verify: failed: Signatures of archive is empty. Costs " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms.");
        sb2 = new StringBuilder("Verify: total costs:");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
        sb2.append("ms");
        Log.m81515d("Verifier.dex", sb2.toString());
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static final boolean m82265a(PublicKey[] publicKeyArr, Signature[] signatureArr) {
        try {
            PublicKey[] publicKeyArrM82270a = a.m82270a(signatureArr);
            if (a.m82266a(publicKeyArrM82270a)) {
                Log.m81515d("Verifier.dex", "公钥校验错误：Implement.isEmpty(appPublicKeys) == true");
                return false;
            }
            if (publicKeyArrM82270a == null || publicKeyArr == null) {
                Log.m81517e("Verifier.dex", "Sign.equals: s1 == null || s2 == null");
            } else {
                HashSet hashSet = new HashSet();
                for (PublicKey publicKey : publicKeyArrM82270a) {
                    hashSet.add(publicKey);
                }
                HashSet hashSet2 = new HashSet();
                for (PublicKey publicKey2 : publicKeyArr) {
                    hashSet2.add(publicKey2);
                }
                if (hashSet.equals(hashSet2)) {
                    Log.m81515d("Verifier.dex", "公钥校验正确!");
                    return true;
                }
            }
            Log.m81515d("Verifier.dex", "公钥校验错误：Implement.equals(appPublicKeys, archiveKeys) == false");
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            Log.m81515d("Verifier.dex", "公钥校验错误：Implement.isEmpty(appPublicKeys) == true");
            return false;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.verify.c$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Signature[] m82267a(Context context, String str) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
                if (packageInfo == null) {
                    return null;
                }
                return packageInfo.signatures;
            } catch (Exception e) {
                e.printStackTrace();
                Log.m81517e("Verifier.dex", e.getMessage());
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        public static Signature[] m82268a(String str) {
            Signature[] signatureArrM82271b;
            Log.m81515d("Verifier.dex", String.format("getUninstalledAPKSignature(): archiveApkFilePath = %1s", str));
            Signature[] signatureArr = null;
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (C23700d.m81646b(new File(str)) && (C23814a.m82247a(str) || AbstractC23818e.m82289a(str))) {
                    Log.m81515d("Verifier.dex", "摘要校验V2!");
                    signatureArrM82271b = m82271b(str);
                } else {
                    signatureArrM82271b = null;
                }
                if (signatureArrM82271b != null && signatureArrM82271b.length > 0) {
                    try {
                        Log.m81515d("Verifier.dex", "摘要校验成功!");
                        signatureArr = signatureArrM82271b;
                    } catch (Throwable th) {
                        signatureArr = signatureArrM82271b;
                        th = th;
                        th.printStackTrace();
                        Log.m81517e("Verifier.dex", th.getMessage());
                    }
                } else {
                    Log.m81517e("Verifier.dex", "摘要校验失败");
                }
                Log.m81519i("Verifier.dex", "耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            } catch (Throwable th2) {
                th = th2;
            }
            return signatureArr;
        }

        /* JADX INFO: renamed from: b */
        private static Signature[] m82271b(String str) throws Exception {
            X509Certificate[][] x509CertificateArrM82255b = C23814a.m82255b(str);
            Signature[] signatureArr = new Signature[x509CertificateArrM82255b.length];
            for (int i = 0; i < x509CertificateArrM82255b.length; i++) {
                signatureArr[i] = new Signature(x509CertificateArrM82255b[i][0].getEncoded());
            }
            return signatureArr;
        }

        /* JADX INFO: renamed from: a */
        public static Signature[] m82269a(byte[] bArr) throws Exception {
            X509Certificate[][] x509CertificateArrM82250a = C23814a.m82250a(ByteBuffer.wrap(bArr));
            Signature[] signatureArr = new Signature[x509CertificateArrM82250a.length];
            for (int i = 0; i < x509CertificateArrM82250a.length; i++) {
                signatureArr[i] = new Signature(x509CertificateArrM82250a[i][0].getEncoded());
            }
            return signatureArr;
        }

        /* JADX INFO: renamed from: a */
        public static PublicKey[] m82270a(Signature[] signatureArr) {
            if (signatureArr != null) {
                try {
                    if (signatureArr.length != 0) {
                        int length = signatureArr.length;
                        PublicKey[] publicKeyArr = new PublicKey[length];
                        for (int i = 0; i < length; i++) {
                            publicKeyArr[i] = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[i].toByteArray()))).getPublicKey();
                        }
                        return publicKeyArr;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Log.m81517e("Verifier.dex", "获取公钥异常：\n" + e.getMessage());
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public static final boolean m82266a(PublicKey[] publicKeyArr) {
            return publicKeyArr == null || publicKeyArr.length <= 0;
        }
    }
}
