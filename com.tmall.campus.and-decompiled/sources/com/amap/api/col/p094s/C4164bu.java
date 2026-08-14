package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.s.bu */
/* JADX INFO: compiled from: ClientInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4164bu {
    /* JADX INFO: renamed from: a */
    public static String m5993a(Context context, String str, String str2) {
        try {
            return C4169bz.m6091a(C4161br.m5924e(context) + SymbolExpUtil.SYMBOL_COLON + str.substring(0, str.length() - 3) + SymbolExpUtil.SYMBOL_COLON + str2);
        } catch (Throwable th) {
            C4194cx.m6297a(th, "CI", "Sco");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m5991a() {
        try {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String str = "1";
            if (!C4161br.m5919a()) {
                str = "0";
            }
            int length = strValueOf.length();
            return strValueOf.substring(0, length - 2) + str + strValueOf.substring(length - 1);
        } catch (Throwable th) {
            C4194cx.m6297a(th, "CI", "TS");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m5997a(byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException, NullPointerException {
        return C4166bw.m6067a(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m5996a(Context context, boolean z) {
        try {
            return m6000b(m5998b(context, z));
        } catch (Throwable th) {
            C4194cx.m6297a(th, "CI", "gz");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m5992a(Context context) {
        return m5999b(context);
    }

    /* JADX INFO: renamed from: b */
    public static String m5999b(Context context) {
        try {
            return m5994a(m5998b(context, false));
        } catch (Throwable th) {
            C4194cx.m6297a(th, "CI", "gCXi");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m6001b(byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException, NullPointerException {
        PublicKey publicKeyM6170d = C4174cd.m6170d();
        if (bArr.length > 117) {
            byte[] bArr2 = new byte[SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET];
            System.arraycopy(bArr, 0, bArr2, 0, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
            byte[] bArrM6068a = C4166bw.m6068a(bArr2, publicKeyM6170d);
            byte[] bArr3 = new byte[bArr.length + 11];
            System.arraycopy(bArrM6068a, 0, bArr3, 0, 128);
            System.arraycopy(bArr, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, bArr3, 128, bArr.length - SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
            return bArr3;
        }
        return C4166bw.m6068a(bArr, publicKeyM6170d);
    }

    /* JADX INFO: renamed from: a */
    public static String m5994a(a aVar) {
        return C4166bw.m6071b(m6000b(aVar));
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m6000b(a aVar) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                m5995a(byteArrayOutputStream, aVar.f8397a);
                m5995a(byteArrayOutputStream, aVar.f8398b);
                m5995a(byteArrayOutputStream, aVar.f8399c);
                m5995a(byteArrayOutputStream, aVar.f8400d);
                m5995a(byteArrayOutputStream, aVar.f8401e);
                m5995a(byteArrayOutputStream, aVar.f8402f);
                m5995a(byteArrayOutputStream, aVar.f8403g);
                m5995a(byteArrayOutputStream, aVar.f8404h);
                m5995a(byteArrayOutputStream, aVar.f8405i);
                m5995a(byteArrayOutputStream, aVar.f8406j);
                m5995a(byteArrayOutputStream, aVar.f8407k);
                m5995a(byteArrayOutputStream, aVar.f8408l);
                m5995a(byteArrayOutputStream, aVar.f8409m);
                m5995a(byteArrayOutputStream, aVar.f8410n);
                m5995a(byteArrayOutputStream, aVar.f8411o);
                m5995a(byteArrayOutputStream, aVar.f8412p);
                m5995a(byteArrayOutputStream, aVar.f8413q);
                m5995a(byteArrayOutputStream, aVar.f8414r);
                m5995a(byteArrayOutputStream, aVar.f8415s);
                m5995a(byteArrayOutputStream, aVar.f8416t);
                m5995a(byteArrayOutputStream, aVar.f8417u);
                m5995a(byteArrayOutputStream, aVar.f8418v);
                m5995a(byteArrayOutputStream, aVar.f8419w);
                m5995a(byteArrayOutputStream, aVar.f8420x);
                m5995a(byteArrayOutputStream, aVar.f8421y);
                m5995a(byteArrayOutputStream, aVar.f8422z);
                m5995a(byteArrayOutputStream, aVar.f8396A);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                new String(byteArray);
                byte[] bArrM6001b = m6001b(C4174cd.m6166b(byteArray));
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                return bArrM6001b;
            } catch (Throwable th2) {
                th = th2;
                try {
                    C4194cx.m6297a(th, "CI", "gzx");
                    return null;
                } finally {
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5995a(ByteArrayOutputStream byteArrayOutputStream, String str) {
        if (!TextUtils.isEmpty(str)) {
            C4174cd.m6157a(byteArrayOutputStream, str.getBytes().length > 255 ? (byte) -1 : (byte) str.getBytes().length, C4174cd.m6162a(str));
        } else {
            C4174cd.m6157a(byteArrayOutputStream, (byte) 0, new byte[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static a m5998b(Context context, boolean z) {
        a aVar = new a((byte) 0);
        aVar.f8397a = C4165bv.m6034g();
        aVar.f8398b = C4165bv.m6029d();
        String strM6037h = C4165bv.m6037h(context);
        if (strM6037h == null) {
            strM6037h = "";
        }
        aVar.f8399c = strM6037h;
        aVar.f8400d = C4161br.m5922c(context);
        aVar.f8401e = Build.MODEL;
        aVar.f8402f = Build.MANUFACTURER;
        aVar.f8403g = Build.DEVICE;
        aVar.f8404h = C4161br.m5920b(context);
        aVar.f8405i = C4161br.m5923d(context);
        aVar.f8406j = String.valueOf(Build.VERSION.SDK_INT);
        aVar.f8407k = C4165bv.m6050r(context);
        aVar.f8408l = C4165bv.m6046n(context);
        StringBuilder sb = new StringBuilder();
        sb.append(C4165bv.m6045m(context));
        aVar.f8409m = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C4165bv.m6044l(context));
        aVar.f8410n = sb2.toString();
        aVar.f8411o = C4165bv.m6052t(context);
        aVar.f8412p = C4165bv.m6042k(context);
        aVar.f8413q = "";
        aVar.f8414r = "";
        String[] strArrM6031e = C4165bv.m6031e();
        aVar.f8415s = strArrM6031e[0];
        aVar.f8416t = strArrM6031e[1];
        aVar.f8419w = C4165bv.m6016a();
        String strM6017a = C4165bv.m6017a(context);
        if (!TextUtils.isEmpty(strM6017a)) {
            aVar.f8420x = strM6017a;
        } else {
            aVar.f8420x = "";
        }
        aVar.f8421y = "aid=" + C4165bv.m6040j(context);
        if ((z && C4183cm.f8602d) || C4183cm.f8603e) {
            String strM6035g = C4165bv.m6035g(context);
            if (!TextUtils.isEmpty(strM6035g)) {
                aVar.f8421y += "|oaid=" + strM6035g;
            }
        }
        String strM6032f = C4165bv.m6032f();
        if (!TextUtils.isEmpty(strM6032f)) {
            aVar.f8421y += "|multiImeis=" + strM6032f;
        }
        String strM6049q = C4165bv.m6049q(context);
        if (!TextUtils.isEmpty(strM6049q)) {
            aVar.f8421y += "|meid=" + strM6049q;
        }
        aVar.f8421y += "|serial=" + C4165bv.m6039i(context);
        String strM6023b = C4165bv.m6023b();
        if (!TextUtils.isEmpty(strM6023b)) {
            aVar.f8421y += "|adiuExtras=" + strM6023b;
        }
        aVar.f8421y += "|storage=" + C4165bv.m6036h() + "|ram=" + C4165bv.m6051s(context) + "|arch=" + C4165bv.m6038i();
        String strM6277b = C4193cw.m6279a().m6277b();
        if (!TextUtils.isEmpty(strM6277b)) {
            aVar.f8422z = strM6277b;
        } else {
            aVar.f8422z = "";
        }
        return aVar;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.bu$a */
    /* JADX INFO: compiled from: ClientInfo.java */
    public static class a {

        /* JADX INFO: renamed from: A */
        public String f8396A;

        /* JADX INFO: renamed from: a */
        public String f8397a;

        /* JADX INFO: renamed from: b */
        public String f8398b;

        /* JADX INFO: renamed from: c */
        public String f8399c;

        /* JADX INFO: renamed from: d */
        public String f8400d;

        /* JADX INFO: renamed from: e */
        public String f8401e;

        /* JADX INFO: renamed from: f */
        public String f8402f;

        /* JADX INFO: renamed from: g */
        public String f8403g;

        /* JADX INFO: renamed from: h */
        public String f8404h;

        /* JADX INFO: renamed from: i */
        public String f8405i;

        /* JADX INFO: renamed from: j */
        public String f8406j;

        /* JADX INFO: renamed from: k */
        public String f8407k;

        /* JADX INFO: renamed from: l */
        public String f8408l;

        /* JADX INFO: renamed from: m */
        public String f8409m;

        /* JADX INFO: renamed from: n */
        public String f8410n;

        /* JADX INFO: renamed from: o */
        public String f8411o;

        /* JADX INFO: renamed from: p */
        public String f8412p;

        /* JADX INFO: renamed from: q */
        public String f8413q;

        /* JADX INFO: renamed from: r */
        public String f8414r;

        /* JADX INFO: renamed from: s */
        public String f8415s;

        /* JADX INFO: renamed from: t */
        public String f8416t;

        /* JADX INFO: renamed from: u */
        public String f8417u;

        /* JADX INFO: renamed from: v */
        public String f8418v;

        /* JADX INFO: renamed from: w */
        public String f8419w;

        /* JADX INFO: renamed from: x */
        public String f8420x;

        /* JADX INFO: renamed from: y */
        public String f8421y;

        /* JADX INFO: renamed from: z */
        public String f8422z;

        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }
}
