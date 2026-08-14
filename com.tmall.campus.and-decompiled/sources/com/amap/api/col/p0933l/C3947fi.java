package com.amap.api.col.p0933l;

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

/* JADX INFO: renamed from: com.amap.api.col.3l.fi */
/* JADX INFO: compiled from: ClientInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3947fi {
    /* JADX INFO: renamed from: a */
    public static String m4361a(Context context, String str, String str2) {
        try {
            return C3952fn.m4467b(C3945fg.m4292e(context) + SymbolExpUtil.SYMBOL_COLON + str.substring(0, str.length() - 3) + SymbolExpUtil.SYMBOL_COLON + str2);
        } catch (Throwable th) {
            C3984gs.m4765a(th, "CI", "Sco");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m4359a() {
        try {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String str = "1";
            if (!C3945fg.m4287a()) {
                str = "0";
            }
            int length = strValueOf.length();
            return strValueOf.substring(0, length - 2) + str + strValueOf.substring(length - 1);
        } catch (Throwable th) {
            C3984gs.m4765a(th, "CI", "TS");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m4360a(Context context) {
        try {
            a aVar = new a((byte) 0);
            aVar.f6760d = C3945fg.m4290c(context);
            aVar.f6765i = C3945fg.m4291d(context);
            return m4362a(aVar);
        } catch (Throwable th) {
            C3984gs.m4765a(th, "CI", "IX");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m4365a(byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException, NullPointerException {
        return C3949fk.m4442a(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m4364a(Context context, boolean z, boolean z2) {
        try {
            return m4368b(m4366b(context, z, z2));
        } catch (Throwable th) {
            C3984gs.m4765a(th, "CI", "gz");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m4367b(Context context) {
        return m4370c(context);
    }

    /* JADX INFO: renamed from: c */
    public static String m4370c(Context context) {
        try {
            return m4362a(m4366b(context, false, false));
        } catch (Throwable th) {
            C3984gs.m4765a(th, "CI", "gCXi");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m4369b(byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException, NullPointerException {
        PublicKey publicKeyM4546d = C3957fs.m4546d();
        if (bArr.length > 117) {
            byte[] bArr2 = new byte[SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET];
            System.arraycopy(bArr, 0, bArr2, 0, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
            byte[] bArrM4443a = C3949fk.m4443a(bArr2, publicKeyM4546d);
            byte[] bArr3 = new byte[bArr.length + 11];
            System.arraycopy(bArrM4443a, 0, bArr3, 0, 128);
            System.arraycopy(bArr, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, bArr3, 128, bArr.length - SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
            return bArr3;
        }
        return C3949fk.m4443a(bArr, publicKeyM4546d);
    }

    /* JADX INFO: renamed from: a */
    public static String m4362a(a aVar) {
        return C3949fk.m4446b(m4368b(aVar));
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m4368b(a aVar) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                m4363a(byteArrayOutputStream, aVar.f6757a);
                m4363a(byteArrayOutputStream, aVar.f6758b);
                m4363a(byteArrayOutputStream, aVar.f6759c);
                m4363a(byteArrayOutputStream, aVar.f6760d);
                m4363a(byteArrayOutputStream, aVar.f6761e);
                m4363a(byteArrayOutputStream, aVar.f6762f);
                m4363a(byteArrayOutputStream, aVar.f6763g);
                m4363a(byteArrayOutputStream, aVar.f6764h);
                m4363a(byteArrayOutputStream, aVar.f6765i);
                m4363a(byteArrayOutputStream, aVar.f6766j);
                m4363a(byteArrayOutputStream, aVar.f6767k);
                m4363a(byteArrayOutputStream, aVar.f6768l);
                m4363a(byteArrayOutputStream, aVar.f6769m);
                m4363a(byteArrayOutputStream, aVar.f6770n);
                m4363a(byteArrayOutputStream, aVar.f6771o);
                m4363a(byteArrayOutputStream, aVar.f6772p);
                m4363a(byteArrayOutputStream, aVar.f6773q);
                m4363a(byteArrayOutputStream, aVar.f6774r);
                m4363a(byteArrayOutputStream, aVar.f6775s);
                m4363a(byteArrayOutputStream, aVar.f6776t);
                m4363a(byteArrayOutputStream, aVar.f6777u);
                m4363a(byteArrayOutputStream, aVar.f6778v);
                m4363a(byteArrayOutputStream, aVar.f6779w);
                m4363a(byteArrayOutputStream, aVar.f6780x);
                m4363a(byteArrayOutputStream, aVar.f6781y);
                m4363a(byteArrayOutputStream, aVar.f6782z);
                m4363a(byteArrayOutputStream, aVar.f6756A);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                new String(byteArray);
                byte[] bArrM4369b = m4369b(C3957fs.m4542b(byteArray));
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                return bArrM4369b;
            } catch (Throwable th2) {
                th = th2;
                try {
                    C3984gs.m4765a(th, "CI", "gzx");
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
    public static void m4363a(ByteArrayOutputStream byteArrayOutputStream, String str) {
        if (!TextUtils.isEmpty(str)) {
            C3957fs.m4532a(byteArrayOutputStream, str.getBytes().length > 255 ? (byte) -1 : (byte) str.getBytes().length, C3957fs.m4537a(str));
        } else {
            C3957fs.m4532a(byteArrayOutputStream, (byte) 0, new byte[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static a m4366b(Context context, boolean z, boolean z2) {
        a aVar = new a((byte) 0);
        aVar.f6757a = C3948fj.m4409g();
        aVar.f6758b = C3948fj.m4404d();
        String strM4411h = C3948fj.m4411h(context);
        if (strM4411h == null) {
            strM4411h = "";
        }
        aVar.f6759c = strM4411h;
        aVar.f6760d = C3945fg.m4290c(context);
        aVar.f6761e = Build.MODEL;
        aVar.f6762f = Build.MANUFACTURER;
        aVar.f6763g = Build.DEVICE;
        aVar.f6764h = C3945fg.m4288b(context);
        aVar.f6765i = C3945fg.m4291d(context);
        aVar.f6766j = String.valueOf(Build.VERSION.SDK_INT);
        aVar.f6767k = C3948fj.m4430w(context);
        aVar.f6768l = C3948fj.m4424q(context);
        StringBuilder sb = new StringBuilder();
        sb.append(C3948fj.m4422n(context));
        aVar.f6769m = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C3948fj.m4421m(context));
        aVar.f6770n = sb2.toString();
        aVar.f6771o = C3948fj.m4432y(context);
        aVar.f6772p = C3948fj.m4419l(context);
        aVar.f6773q = "";
        aVar.f6774r = "";
        if (z) {
            aVar.f6775s = "";
            aVar.f6776t = "";
        } else {
            String[] strArrM4406e = C3948fj.m4406e();
            aVar.f6775s = strArrM4406e[0];
            aVar.f6776t = strArrM4406e[1];
        }
        aVar.f6779w = C3948fj.m4390a();
        String strM4391a = C3948fj.m4391a(context);
        if (!TextUtils.isEmpty(strM4391a)) {
            aVar.f6780x = strM4391a;
        } else {
            aVar.f6780x = "";
        }
        aVar.f6781y = "aid=" + C3948fj.m4416j(context);
        if ((z2 && C3972gg.f7028d) || C3972gg.f7029e) {
            String strM4410g = C3948fj.m4410g(context);
            if (!TextUtils.isEmpty(strM4410g)) {
                aVar.f6781y += "|oaid=" + strM4410g;
            }
        }
        String strM4407f = C3948fj.m4407f();
        if (!TextUtils.isEmpty(strM4407f)) {
            aVar.f6781y += "|multiImeis=" + strM4407f;
        }
        String strM4429v = C3948fj.m4429v(context);
        if (!TextUtils.isEmpty(strM4429v)) {
            aVar.f6781y += "|meid=" + strM4429v;
        }
        aVar.f6781y += "|serial=" + C3948fj.m4414i(context);
        String strM4397b = C3948fj.m4397b();
        if (!TextUtils.isEmpty(strM4397b)) {
            aVar.f6781y += "|adiuExtras=" + strM4397b;
        }
        aVar.f6781y += "|storage=" + C3948fj.m4413i() + "|ram=" + C3948fj.m4431x(context) + "|arch=" + C3948fj.m4415j();
        String strM4745b = C3983gr.m4747a().m4745b();
        if (!TextUtils.isEmpty(strM4745b)) {
            aVar.f6782z = strM4745b;
        } else {
            aVar.f6782z = "";
        }
        if (z) {
            String strM4603a = C3962fx.m4598a(context).m4603a();
            if (!TextUtils.isEmpty(strM4603a)) {
                aVar.f6756A = strM4603a;
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fi$a */
    /* JADX INFO: compiled from: ClientInfo.java */
    public static class a {

        /* JADX INFO: renamed from: A */
        public String f6756A;

        /* JADX INFO: renamed from: a */
        public String f6757a;

        /* JADX INFO: renamed from: b */
        public String f6758b;

        /* JADX INFO: renamed from: c */
        public String f6759c;

        /* JADX INFO: renamed from: d */
        public String f6760d;

        /* JADX INFO: renamed from: e */
        public String f6761e;

        /* JADX INFO: renamed from: f */
        public String f6762f;

        /* JADX INFO: renamed from: g */
        public String f6763g;

        /* JADX INFO: renamed from: h */
        public String f6764h;

        /* JADX INFO: renamed from: i */
        public String f6765i;

        /* JADX INFO: renamed from: j */
        public String f6766j;

        /* JADX INFO: renamed from: k */
        public String f6767k;

        /* JADX INFO: renamed from: l */
        public String f6768l;

        /* JADX INFO: renamed from: m */
        public String f6769m;

        /* JADX INFO: renamed from: n */
        public String f6770n;

        /* JADX INFO: renamed from: o */
        public String f6771o;

        /* JADX INFO: renamed from: p */
        public String f6772p;

        /* JADX INFO: renamed from: q */
        public String f6773q;

        /* JADX INFO: renamed from: r */
        public String f6774r;

        /* JADX INFO: renamed from: s */
        public String f6775s;

        /* JADX INFO: renamed from: t */
        public String f6776t;

        /* JADX INFO: renamed from: u */
        public String f6777u;

        /* JADX INFO: renamed from: v */
        public String f6778v;

        /* JADX INFO: renamed from: w */
        public String f6779w;

        /* JADX INFO: renamed from: x */
        public String f6780x;

        /* JADX INFO: renamed from: y */
        public String f6781y;

        /* JADX INFO: renamed from: z */
        public String f6782z;

        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }
}
