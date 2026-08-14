package com.byazt.p551nt;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p573ou.C9371vf;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p668sz.C10076a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11120fo;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.ByteArrayOutputStream;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nt.n */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 48})
public class C9238n {

    /* JADX INFO: renamed from: a */
    public static String f41038a = null;

    /* JADX INFO: renamed from: dt */
    public static String f41039dt = "ToolUtils";

    /* JADX INFO: renamed from: t */
    public static String f41040t;

    /* JADX INFO: renamed from: vf */
    public static String f41041vf;

    /* JADX INFO: renamed from: vf */
    public static synchronized String m43555vf() {
        try {
            if (TextUtils.isEmpty(f41041vf) && C8155a.getContext() != null) {
                try {
                    f41041vf = C8155a.getContext().getPackageName();
                } catch (Throwable th) {
                    C8651a.m40003dt(f41039dt, "ToolUtils getPackageName throws exception :" + th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f41041vf;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m43548a() {
        try {
            if (TextUtils.isEmpty(f41038a) && C8155a.getContext() != null) {
                try {
                    PackageInfo packageInfo = C8155a.getContext().getPackageManager().getPackageInfo(m43555vf(), 0);
                    f41038a = String.valueOf(packageInfo.versionCode);
                    f41040t = packageInfo.versionName;
                } catch (Throwable th) {
                    C8651a.m40003dt(f41039dt, "ToolUtils getVersionCode throws exception :" + th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f41038a;
    }

    /* JADX INFO: renamed from: t */
    public static synchronized String m43553t() {
        try {
            if (TextUtils.isEmpty(f41040t) && C8155a.getContext() != null) {
                try {
                    PackageInfo packageInfo = C8155a.getContext().getPackageManager().getPackageInfo(m43555vf(), 0);
                    f41038a = String.valueOf(packageInfo.versionCode);
                    f41040t = packageInfo.versionName;
                } catch (Throwable th) {
                    C8651a.m40003dt(f41039dt, "ToolUtils getVersionName throws exception :" + th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f41040t;
    }

    /* JADX INFO: renamed from: dt */
    public static String m43550dt() {
        String strConcat;
        try {
            strConcat = System.getProperty("http.agent");
        } catch (Exception unused) {
            strConcat = "unKnow";
        }
        StringBuilder sb = new StringBuilder();
        if (strConcat == null) {
            return "";
        }
        int iLastIndexOf = strConcat.lastIndexOf(";");
        if (iLastIndexOf != -1 && strConcat.length() > iLastIndexOf) {
            int i = iLastIndexOf + 1;
            String strSubstring = strConcat.substring(0, i);
            strConcat = strSubstring.concat(TextNode.PADDING_TEXT + Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry() + ";").concat(strConcat.substring(i));
        }
        int length = strConcat.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strConcat.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static String m43556vf(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 17) {
            return str;
        }
        return C9246vf.m43606a(str.substring(17), m43554t(str.substring(1, 17)));
    }

    /* JADX INFO: renamed from: t */
    private static String m43554t(String str) {
        String strM43608vf = C9246vf.m43608vf(str);
        if (str != null) {
            return strM43608vf;
        }
        String strM43480vf = C9221a.m43480vf();
        return strM43480vf.concat(strM43480vf).substring(8, 24);
    }

    /* JADX INFO: renamed from: i */
    public static String m43552i() {
        try {
            byte[] bArr = new byte[8];
            new SecureRandom().nextBytes(bArr);
            return C9251z.m43642vf(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43560vf(C11065a c11065a) {
        if (c11065a == null || !C9371vf.m44283vf(c11065a.m53975dt())) {
            return (c11065a == null || c11065a.m53978i() == null || c11065a.m53978i().startsWith("{") || c11065a.m53978i().endsWith(C3781i.f5608d)) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static String m43557vf(byte[] bArr) {
        InterfaceC9809i interfaceC9809iM43561w;
        if (bArr != null) {
            try {
                if (bArr.length == 0 || (interfaceC9809iM43561w = m43561w()) == null) {
                    return null;
                }
                String strM54347a = C11120fo.m54347a(interfaceC9809iM43561w.decrypt(bArr));
                if (TextUtils.isEmpty(strM54347a)) {
                    return null;
                }
                return strM54347a;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m43549a(String str) {
        InterfaceC9809i interfaceC9809iM43561w = m43561w();
        if (interfaceC9809iM43561w == null) {
            return null;
        }
        return interfaceC9809iM43561w.encrypt(m43551dt(str));
    }

    /* JADX INFO: renamed from: dt */
    private static byte[] m43551dt(String str) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            C8826qa.m41139vf(e2);
        }
        try {
            gZIPOutputStream.write(str.getBytes());
            gZIPOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream2 = gZIPOutputStream;
            C8826qa.m41139vf(e);
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                try {
                    gZIPOutputStream2.close();
                } catch (Exception e4) {
                    C8826qa.m41139vf(e4);
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m43558vf(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String strM43607vf = C9246vf.m43607vf();
                String str = "2" + strM43607vf + C9246vf.m43609vf(jSONObject.toString(), C9246vf.m43608vf(strM43607vf));
                if (!TextUtils.isEmpty(str)) {
                    jSONObject2.put("message", str);
                    jSONObject2.put("cypher", 2);
                } else {
                    jSONObject2.put("message", jSONObject.toString());
                    jSONObject2.put("cypher", 0);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            jSONObject2.put("message", jSONObject.toString());
            jSONObject2.put("cypher", 0);
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: w */
    public static InterfaceC9809i m43561w() {
        return (InterfaceC9809i) C9619dt.getService("armor_service");
    }

    /* JADX INFO: renamed from: vf */
    public static void m43559vf(String str, Object obj, boolean z) {
        if (C9420y.m44864qa().m44931sh()) {
            C10076a.getInstance().reportRequestResult(str, obj, z);
        }
    }
}
