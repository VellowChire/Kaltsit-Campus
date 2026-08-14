package com.huawei.appgallery.serviceverifykit.p844b;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.huawei.appgallery.serviceverifykit.p844b.p845d.C12463b;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.huawei.appgallery.serviceverifykit.b.c */
/* JADX INFO: loaded from: classes4.dex */
public class C12461c {
    /* JADX INFO: renamed from: a */
    private static String m56148a(String str, String str2) {
        int iIndexOf = str.toUpperCase(Locale.getDefault()).indexOf(str2 + "=");
        if (iIndexOf == -1) {
            return null;
        }
        int iIndexOf2 = str.indexOf(SymbolExpUtil.SYMBOL_COMMA, iIndexOf);
        int length = iIndexOf + str2.length() + 1;
        return iIndexOf2 != -1 ? str.substring(length, iIndexOf2) : str.substring(length);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x003a A[EXC_TOP_SPLITTER, PHI: r6
  0x003a: PHI (r6v11 java.io.InputStream) = (r6v23 java.io.InputStream), (r6v24 java.io.InputStream), (r6v25 java.io.InputStream) binds: [B:16:0x0038, B:22:0x0048, B:25:0x0051] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static X509Certificate m56149a(Context context) throws Throwable {
        Throwable th;
        InputStream inputStreamOpen;
        InputStream inputStream;
        X509Certificate x509Certificate = null;
        try {
            try {
                inputStreamOpen = context.getResources().getAssets().open("ag_sdk_cbg_root.cer");
                try {
                    X509Certificate x509Certificate2 = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(inputStreamOpen);
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused) {
                            x509Certificate = x509Certificate2;
                            C12463b.f52841b.m56162a("X509CertUtil", "close stream failed");
                        }
                    }
                    x509Certificate = x509Certificate2;
                    context = inputStreamOpen;
                } catch (Resources.NotFoundException unused2) {
                    C12463b.f52841b.m56162a("X509CertUtil", "can not found cbg root cer");
                    context = inputStreamOpen;
                    inputStream = inputStreamOpen;
                    if (inputStreamOpen != null) {
                        try {
                            inputStream.close();
                            context = inputStream;
                        } catch (IOException unused3) {
                            C12463b.f52841b.m56162a("X509CertUtil", "close stream failed");
                        }
                    }
                } catch (IOException unused4) {
                    C12463b.f52841b.m56162a("X509CertUtil", "can not open cbg root cer");
                    context = inputStreamOpen;
                    if (inputStreamOpen != null) {
                        inputStream = inputStreamOpen;
                        inputStream.close();
                        context = inputStream;
                    }
                } catch (CertificateException unused5) {
                    C12463b.f52841b.m56162a("X509CertUtil", "CertificateException");
                    context = inputStreamOpen;
                    inputStream = inputStreamOpen;
                    if (inputStreamOpen != null) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (context != 0) {
                    try {
                        context.close();
                    } catch (IOException unused6) {
                        C12463b.f52841b.m56162a("X509CertUtil", "close stream failed");
                    }
                }
                throw th;
            }
        } catch (Resources.NotFoundException unused7) {
            inputStreamOpen = null;
        } catch (IOException unused8) {
            inputStreamOpen = null;
        } catch (CertificateException unused9) {
            inputStreamOpen = null;
        } catch (Throwable th3) {
            th = th3;
            context = 0;
            if (context != 0) {
            }
            throw th;
        }
        return x509Certificate;
    }

    /* JADX INFO: renamed from: a */
    private static X509Certificate m56150a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m56151a(C12459a.m56143a(str));
    }

    /* JADX INFO: renamed from: a */
    private static X509Certificate m56151a(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr));
                if (certificateGenerateCertificate instanceof X509Certificate) {
                    return (X509Certificate) certificateGenerateCertificate;
                }
            } catch (CertificateException e) {
                C12463b.f52841b.m56162a("X509CertUtil", "Failed to get cert: " + e.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m56152a(X509Certificate x509Certificate) {
        if (x509Certificate == null || x509Certificate.getBasicConstraints() == -1) {
            return false;
        }
        return x509Certificate.getKeyUsage()[5];
    }

    /* JADX INFO: renamed from: a */
    public static boolean m56153a(X509Certificate x509Certificate, String str) {
        return m56154a(x509Certificate, "CN", str);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m56154a(X509Certificate x509Certificate, String str, String str2) {
        if (x509Certificate == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return str2.equals(m56148a(x509Certificate.getSubjectDN().getName(), str));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m56155a(X509Certificate x509Certificate, List<X509Certificate> list) {
        if (list != null && list.size() != 0) {
            if (x509Certificate == null) {
                C12463b.f52841b.m56162a("X509CertUtil", "rootCert is null,verify failed ");
                return false;
            }
            try {
                x509Certificate.checkValidity();
                PublicKey publicKey = x509Certificate.getPublicKey();
                for (int size = list.size() - 1; size >= 0; size--) {
                    X509Certificate x509Certificate2 = list.get(size);
                    if (x509Certificate2 != null) {
                        try {
                            x509Certificate2.verify(publicKey);
                            x509Certificate2.checkValidity();
                            publicKey = x509Certificate2.getPublicKey();
                        } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | SignatureException | CertificateException e) {
                            C12463b.f52841b.m56162a("X509CertUtil", "verify failed " + e.getMessage());
                        }
                    }
                    return false;
                }
                return m56157a(list);
            } catch (CertificateExpiredException | CertificateNotYetValidException e2) {
                C12463b.f52841b.m56162a("X509CertUtil", "verifyCertChain Exception:" + e2.getMessage());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m56156a(X509Certificate x509Certificate, byte[] bArr, byte[] bArr2) {
        if (x509Certificate == null || bArr == null || bArr2 == null || bArr2.length == 0) {
            C12463b.f52841b.m56164b("X509CertUtil", "checkSignature parameter is null");
            return false;
        }
        try {
            Signature signature = Signature.getInstance(x509Certificate.getSigAlgName());
            signature.initVerify(x509Certificate.getPublicKey());
            signature.update(bArr);
            return signature.verify(bArr2);
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e) {
            C12463b.f52841b.m56163a("X509CertUtil", "failed checkSignature,Exception:", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m56157a(List<X509Certificate> list) {
        for (int i = 1; i < list.size(); i++) {
            if (!m56152a(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static List<X509Certificate> m56158b(String str) {
        return m56159b(m56161c(str));
    }

    /* JADX INFO: renamed from: b */
    private static List<X509Certificate> m56159b(List<String> list) {
        if (list == null) {
            C12463b.f52841b.m56164b("X509CertUtil", "base64 CertChain is null.");
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            X509Certificate x509CertificateM56150a = m56150a(it.next());
            if (x509CertificateM56150a == null) {
                C12463b.f52841b.m56162a("X509CertUtil", "Failed to get cert from CertChain");
            } else {
                arrayList.add(x509CertificateM56150a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m56160b(X509Certificate x509Certificate, String str) {
        return m56154a(x509Certificate, "OU", str);
    }

    /* JADX INFO: renamed from: c */
    private static List<String> m56161c(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 1) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
            return arrayList;
        } catch (JSONException e) {
            C12463b.f52841b.m56162a("X509CertUtil", "Failed to getCertChain: " + e.getMessage());
            return Collections.emptyList();
        }
    }
}
