package p007cj.mobile.adsdk.lib.utils;

import android.content.ContentResolver;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import p007cj.mobile.C1522_f;
import p007cj.mobile._c7;
import p007cj.mobile._ca;
import p007cj.mobile._ib;
import p007cj.mobile._mw;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.utils._a */
/* JADX INFO: loaded from: classes.dex */
public final class C1973_a {

    /* JADX INFO: renamed from: _b */
    public static volatile String[] f2663_b;

    /* JADX INFO: renamed from: _c */
    public static volatile Integer f2664_c;

    /* JADX INFO: renamed from: _f */
    public static String f2667_f;

    /* JADX INFO: renamed from: _g */
    public static String f2668_g;

    /* JADX INFO: renamed from: _a */
    public static Random f2662_a = new Random();

    /* JADX INFO: renamed from: _d */
    public static final Random f2665_d = new Random();

    /* JADX INFO: renamed from: _e */
    public static long f2666_e = 0;

    /* JADX INFO: renamed from: _a */
    public static String m1212_a(String str) {
        return new String(Base64.decode(str, 2));
    }

    /* JADX INFO: renamed from: _a */
    public static String m1213_a(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        byte[] bytes = str2.getBytes("ASCII");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(bytes));
        return Base64.encodeToString(cipher.doFinal(str.getBytes("UTF-8")), 2);
    }

    /* JADX INFO: renamed from: _a */
    public static String m1214_a(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        byte[] bytes = str.getBytes("ASCII");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(bytes));
        return new String(cipher.doFinal(bArr), "UTF-8");
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m1215_a(C1522_f c1522_f, AtomicBoolean atomicBoolean) {
        if (c1522_f == null || atomicBoolean == null || atomicBoolean.get()) {
            return false;
        }
        if (c1522_f.f888_T == 1) {
            atomicBoolean.set(true);
            return true;
        }
        atomicBoolean.set(false);
        return false;
    }

    /* JADX INFO: renamed from: _b */
    public static int m1217_b() {
        if (ScreenUtils.GUBED) {
            return 11;
        }
        _ca.m500_f();
        if (_ca.f482_g) {
            return 12;
        }
        _ca.m500_f();
        if (_ca.f483_h) {
            return 13;
        }
        _ca.m500_f();
        return _ca.f484_i ? 14 : 10;
    }

    /* JADX INFO: renamed from: _b */
    public static String m1218_b(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLEncoder.encode(str, SymbolExpUtil.CHARSET_UTF8);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: _c */
    public static int m1219_c() {
        try {
            String str = Build.BRAND;
            String str2 = Build.MANUFACTURER;
            if ((str == null || !str.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR)) && (str2 == null || !str2.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR))) {
                return -1;
            }
            if (PtgAdSdk.getContext() == null) {
                return -1;
            }
            return ((Integer) Class.forName(new String(Base64.decode("YW5kcm9pZC5wcm92aWRlci5TZXR0aW5ncyRTeXN0ZW0=", 2))).getMethod("getInt", ContentResolver.class, String.class, Integer.TYPE).invoke(null, PtgAdSdk.getContext().getContentResolver(), new String(Base64.decode("YXBwbGljYXRpb25fYXV0b19qdW1wX3N3aXRjaA==", 2)), -1)).intValue();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: _c */
    public static String m1220_c(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(str.getBytes());
                str = new BigInteger(1, messageDigest.digest()).toString(16);
                while (str.length() < 32) {
                    str = "0" + str;
                }
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /* JADX INFO: renamed from: _d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m1221_d() {
        Integer num = f2664_c;
        if (num != null) {
            return num.intValue();
        }
        try {
        } catch (Throwable unused) {
            String property = System.getProperty("os.arch");
            if (property == null || !property.contains("64")) {
            }
        }
        int i = Process.is64Bit() ? 64 : 32;
        f2664_c = Integer.valueOf(i);
        return i;
    }

    /* JADX INFO: renamed from: _d */
    public static String m1222_d(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (Exception e) {
            StringBuilder sbM779_a = _ib.m779_a("urlEncode error: ");
            sbM779_a.append(e.getMessage());
            Logger.m1205e(sbM779_a.toString());
            return str;
        }
    }

    /* JADX INFO: renamed from: _e */
    public static boolean m1223_e() {
        ApplicationInfo applicationInfo;
        try {
            try {
                return WebView.getCurrentWebViewPackage() != null;
            } catch (Throwable unused) {
                PackageManager packageManager = PtgAdSdk.getContext().getPackageManager();
                if (packageManager == null) {
                    return false;
                }
                String[] strArr = {"com.google.android.webview", "com.android.webview", "com.android.chrome", "com.huawei.webview"};
                for (int i = 0; i < 4; i++) {
                    try {
                        applicationInfo = packageManager.getApplicationInfo(strArr[i], 0);
                    } catch (Throwable unused2) {
                    }
                    if (applicationInfo != null && applicationInfo.enabled) {
                        return true;
                    }
                }
                return false;
            }
        } catch (Throwable unused3) {
            return false;
        }
    }

    /* JADX INFO: renamed from: _f */
    public static boolean m1224_f() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = jCurrentTimeMillis - f2666_e <= 600;
        f2666_e = jCurrentTimeMillis;
        return z;
    }

    /* JADX INFO: renamed from: _g */
    public static boolean m1225_g() {
        return Build.VERSION.SDK_INT < PtgAdSdk.getConfig().getLessThanVc();
    }

    /* JADX INFO: renamed from: _h */
    public static boolean m1226_h() {
        return true;
    }

    /* JADX INFO: renamed from: _a */
    public static String m1211_a() {
        JSONArray jSONArray = new JSONArray();
        String[] strArr = f2663_b;
        if (strArr == null) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = Build.SUPPORTED_ABIS;
            if (strArr2 != null) {
                for (String str : strArr2) {
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(str);
                    }
                }
            }
            f2663_b = (String[]) arrayList.toArray(new String[0]);
            strArr = f2663_b;
        }
        for (String str2 : strArr) {
            jSONArray.put(str2);
        }
        return jSONArray.toString();
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m1216_a(List<String> list) {
        _c7 _c7Var;
        if (ScreenUtils.GUBED) {
            return true;
        }
        if (list != null && !list.isEmpty() && (_c7Var = _mw.f2030_a) != null && (list.contains(_c7Var.f449_a) || list.contains(_mw.f2030_a.f452_d))) {
            return true;
        }
        _ca.m500_f();
        if (!_ca.f482_g) {
            _ca.m500_f();
            if (!_ca.f483_h) {
                _ca.m500_f();
                if (!_ca.f484_i) {
                    return true;
                }
            }
        }
        return false;
    }
}
