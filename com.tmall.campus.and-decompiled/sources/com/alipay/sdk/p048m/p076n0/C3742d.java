package com.alipay.sdk.p048m.p076n0;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p072l0.C3725b;
import com.alipay.sdk.p048m.p072l0.C3726c;
import com.alipay.sdk.p048m.p072l0.C3727d;
import com.alipay.sdk.p048m.p072l0.C3728e;
import com.alipay.sdk.p048m.p072l0.C3729f;
import com.alipay.sdk.p048m.p074m0.C3733a;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.alipay.sdk.m.n0.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3742d {

    /* JADX INFO: renamed from: j */
    public static C3742d f5376j;

    /* JADX INFO: renamed from: a */
    public Context f5378a;

    /* JADX INFO: renamed from: c */
    public C3743e f5380c;

    /* JADX INFO: renamed from: d */
    public String f5381d;

    /* JADX INFO: renamed from: e */
    public String f5382e;

    /* JADX INFO: renamed from: f */
    public C3733a f5383f;

    /* JADX INFO: renamed from: g */
    public C3733a f5384g;

    /* JADX INFO: renamed from: i */
    public static final Object f5375i = new Object();

    /* JADX INFO: renamed from: k */
    public static final String f5377k = ".UTSystemConfig" + File.separator + "Global";

    /* JADX INFO: renamed from: b */
    public String f5379b = null;

    /* JADX INFO: renamed from: h */
    public Pattern f5385h = Pattern.compile("[^0-9a-zA-Z=/+]+");

    public C3742d(Context context) {
        this.f5378a = null;
        this.f5380c = null;
        this.f5381d = "xx_utdid_key";
        this.f5382e = "xx_utdid_domain";
        this.f5383f = null;
        this.f5384g = null;
        this.f5378a = context;
        this.f5384g = new C3733a(context, f5377k, "Alvin2", false, true);
        this.f5383f = new C3733a(context, ".DataStorage", "ContextData", false, true);
        this.f5380c = new C3743e();
        this.f5381d = String.format("K_%d", Integer.valueOf(C3729f.m2672a(this.f5381d)));
        this.f5382e = String.format("D_%d", Integer.valueOf(C3729f.m2672a(this.f5382e)));
    }

    /* JADX INFO: renamed from: a */
    public static C3742d m2766a(Context context) {
        if (context != null && f5376j == null) {
            synchronized (f5375i) {
                try {
                    if (f5376j == null) {
                        C3742d c3742d = new C3742d(context);
                        f5376j = c3742d;
                        c3742d.m2771d();
                    }
                } finally {
                }
            }
        }
        return f5376j;
    }

    /* JADX INFO: renamed from: b */
    private void m2769b(String str) {
        C3733a c3733a;
        if (m2768a(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() != 24 || (c3733a = this.f5384g) == null) {
                return;
            }
            c3733a.m2730a("UTDID2", str);
            this.f5384g.m2731a();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m2770c(String str) {
        C3733a c3733a;
        if (str == null || (c3733a = this.f5383f) == null || str.equals(c3733a.m2729a(this.f5381d))) {
            return;
        }
        this.f5383f.m2730a(this.f5381d, str);
        this.f5383f.m2731a();
    }

    /* JADX INFO: renamed from: d */
    private void m2771d() {
        boolean z;
        C3733a c3733a = this.f5384g;
        if (c3733a != null) {
            if (C3729f.m2673a(c3733a.m2729a("UTDID2"))) {
                String strM2729a = this.f5384g.m2729a("UTDID");
                if (!C3729f.m2673a(strM2729a)) {
                    m2769b(strM2729a);
                }
            }
            boolean z2 = true;
            if (C3729f.m2673a(this.f5384g.m2729a("DID"))) {
                z = false;
            } else {
                this.f5384g.m2732b("DID");
                z = true;
            }
            if (C3729f.m2673a(this.f5384g.m2729a("EI"))) {
                z2 = z;
            } else {
                this.f5384g.m2732b("EI");
            }
            if (!C3729f.m2673a(this.f5384g.m2729a("SI"))) {
                this.f5384g.m2732b("SI");
            } else if (!z2) {
                return;
            }
            this.f5384g.m2731a();
        }
    }

    /* JADX INFO: renamed from: e */
    private byte[] m2772e() throws Exception {
        String strM2665a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNextInt = new Random().nextInt();
        byte[] bArrM2663a = C3726c.m2663a(iCurrentTimeMillis);
        byte[] bArrM2663a2 = C3726c.m2663a(iNextInt);
        byteArrayOutputStream.write(bArrM2663a, 0, 4);
        byteArrayOutputStream.write(bArrM2663a2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            strM2665a = C3727d.m2665a(this.f5378a);
        } catch (Exception unused) {
            strM2665a = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(C3726c.m2663a(C3729f.m2672a(strM2665a)), 0, 4);
        byteArrayOutputStream.write(C3726c.m2663a(C3729f.m2672a(m2767a(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: f */
    private String m2773f() {
        C3733a c3733a = this.f5384g;
        if (c3733a == null) {
            return null;
        }
        String strM2729a = c3733a.m2729a("UTDID2");
        if (C3729f.m2673a(strM2729a) || this.f5380c.m2777a(strM2729a) == null) {
            return null;
        }
        return strM2729a;
    }

    /* JADX INFO: renamed from: c */
    public synchronized String m2776c() {
        String strM2773f = m2773f();
        if (m2768a(strM2773f)) {
            m2770c(this.f5380c.m2777a(strM2773f));
            this.f5379b = strM2773f;
            return strM2773f;
        }
        String strM2729a = this.f5383f.m2729a(this.f5381d);
        if (!C3729f.m2673a(strM2729a)) {
            String strM2780a = new C3744f().m2780a(strM2729a);
            if (!m2768a(strM2780a)) {
                strM2780a = this.f5380c.m2779b(strM2729a);
            }
            if (m2768a(strM2780a) && !C3729f.m2673a(strM2780a)) {
                this.f5379b = strM2780a;
                m2769b(strM2780a);
                return this.f5379b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public synchronized String m2775b() {
        String str = this.f5379b;
        if (str != null) {
            return str;
        }
        return m2774a();
    }

    /* JADX INFO: renamed from: a */
    private boolean m2768a(String str) {
        if (str != null) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length() && !this.f5385h.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m2774a() {
        String strM2776c = m2776c();
        this.f5379b = strM2776c;
        if (!TextUtils.isEmpty(strM2776c)) {
            return this.f5379b;
        }
        try {
            byte[] bArrM2772e = m2772e();
            if (bArrM2772e != null) {
                String strM2660c = C3725b.m2660c(bArrM2772e, 2);
                this.f5379b = strM2660c;
                m2769b(strM2660c);
                String strM2778a = this.f5380c.m2778a(bArrM2772e);
                if (strM2778a != null) {
                    m2770c(strM2778a);
                }
                return this.f5379b;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m2767a(byte[] bArr) throws Exception {
        byte[] bArr2 = {69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, InterfaceC5106c.f17081b, 23, -95, -126, -82, -64, 113, 116, -16, -103, DXNanoExpressionOPCode.OP_LOAD, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, InterfaceC5106c.f17081b, -104, 74, -49, 106, 85, -38, -93};
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(C3728e.m2670a(bArr2), mac.getAlgorithm()));
        return C3725b.m2660c(mac.doFinal(bArr), 2);
    }
}
