package com.alipay.sdk.p048m.p087u;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.p048m.p063h.C3698a;
import com.alipay.sdk.p048m.p063h.C3701d;
import com.alipay.sdk.p048m.p063h.C3703f;
import com.alipay.sdk.p048m.p067j.C3712a;
import com.alipay.sdk.p048m.p067j.C3713b;
import com.alipay.sdk.p048m.p067j.EnumC3714c;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.alipay.sdk.p048m.p073m.C3731a;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p085s.C3771b;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.net.URL;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.u.n */
/* JADX INFO: loaded from: classes2.dex */
public class C3786n {

    /* JADX INFO: renamed from: a */
    public static final String f5620a = "com.alipay.android.app";

    /* JADX INFO: renamed from: b */
    public static final String f5621b = "com.eg.android.AlipayGphone";

    /* JADX INFO: renamed from: c */
    public static final String f5622c = "hk.alipay.wallet";

    /* JADX INFO: renamed from: d */
    public static final String f5623d = "hk.alipay.walletRC";

    /* JADX INFO: renamed from: e */
    public static final String f5624e = "com.eg.android.AlipayGphoneRC";

    /* JADX INFO: renamed from: f */
    public static final int f5625f = 99;

    /* JADX INFO: renamed from: h */
    public static final int f5627h = 125;

    /* JADX INFO: renamed from: i */
    public static final int f5628i = 460;

    /* JADX INFO: renamed from: g */
    public static final String[] f5626g = {"10.1.5.1013151", "10.1.5.1013148"};

    /* JADX INFO: renamed from: j */
    public static final char[] f5629j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '+', DXTemplateNamePathUtil.DIR};

    /* JADX INFO: renamed from: com.alipay.sdk.m.u.n$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Activity f5630a;

        public a(Activity activity) {
            this.f5630a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5630a.finish();
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.u.n$b */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f5631a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ConditionVariable f5632b;

        public b(Runnable runnable, ConditionVariable conditionVariable) {
            this.f5631a = runnable;
            this.f5632b = conditionVariable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5631a.run();
            } finally {
                this.f5632b.open();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m3011a(String str, String str2, String str3) {
        try {
            int iIndexOf = str3.indexOf(str) + str.length();
            if (iIndexOf <= str.length()) {
                return "";
            }
            int iIndexOf2 = !TextUtils.isEmpty(str2) ? str3.indexOf(str2, iIndexOf) : 0;
            return iIndexOf2 < 1 ? str3.substring(iIndexOf) : str3.substring(iIndexOf, iIndexOf2);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m3025b() {
        if (EnvUtils.isSandBox()) {
            return TextUtils.equals("hk.alipay.wallet", C3712a.f5053d.get(0).f5340a) ? f5623d : f5624e;
        }
        try {
            return C3712a.f5053d.get(0).f5340a;
        } catch (Throwable unused) {
            return f5621b;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m3026b(Context context) {
        return "-1;-1";
    }

    /* JADX INFO: renamed from: c */
    public static String m3035c(String str) {
        return (EnvUtils.isSandBox() && TextUtils.equals(str, f5624e)) ? "com.eg.android.AlipayGphoneRC.IAlixPay" : "com.eg.android.AlipayGphone.IAlixPay";
    }

    /* JADX INFO: renamed from: d */
    public static int m3036d(String str) {
        for (int i = 0; i < 64; i++) {
            if (str.equals(String.valueOf(f5629j[i]))) {
                return i;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public static String m3043e(C3770a c3770a, String str) {
        try {
            return URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8);
        } catch (UnsupportedEncodingException e) {
            C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5091B, e);
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m3044f() {
        return "Android " + Build.VERSION.RELEASE;
    }

    /* JADX INFO: renamed from: g */
    public static String m3048g(Context context) {
        return " (" + m3044f() + ";" + m3041e() + ";" + m3033c(context) + ";;" + m3045f(context) + ")(sdk android)";
    }

    /* JADX INFO: renamed from: h */
    public static JSONObject m3050h(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m3053i(String str) {
        try {
            Uri uri = Uri.parse(str);
            return String.format("%s%s", uri.getAuthority(), uri.getPath());
        } catch (Throwable th) {
            C3777e.m2955a(th);
            return "-";
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m3045f(Context context) {
        DisplayMetrics displayMetricsM3037d = m3037d(context);
        return displayMetricsM3037d.widthPixels + AtomString.ATOM__star_ + displayMetricsM3037d.heightPixels;
    }

    /* JADX INFO: renamed from: c */
    public static String m3033c(Context context) {
        return context.getResources().getConfiguration().locale.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m3038d() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/version"), 256);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                Matcher matcher = Pattern.compile("\\w+\\s+\\w+\\s+([^\\s]+)\\s+\\(([^\\s@]+(?:@[^\\s.]+)?)[^)]*\\)\\s+\\((?:[^(]*\\([^)]*\\))?[^)]*\\)\\s+([^\\s]+)\\s+(?:PREEMPT\\s+)?(.+)").matcher(line);
                if (!matcher.matches() || matcher.groupCount() < 4) {
                    return "Unavailable";
                }
                return matcher.group(1) + "\n" + matcher.group(2) + TextNode.PADDING_TEXT + matcher.group(3) + "\n" + matcher.group(4);
            } catch (Throwable th) {
                bufferedReader.close();
                throw th;
            }
        } catch (IOException unused) {
            return "Unavailable";
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m3041e() {
        String strM3038d = m3038d();
        int iIndexOf = strM3038d.indexOf("-");
        if (iIndexOf != -1) {
            strM3038d = strM3038d.substring(0, iIndexOf);
        }
        int iIndexOf2 = strM3038d.indexOf("\n");
        if (iIndexOf2 != -1) {
            strM3038d = strM3038d.substring(0, iIndexOf2);
        }
        return "Linux " + strM3038d;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m3052h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(f5620a, 128) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m3051h() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    /* JADX INFO: renamed from: c */
    public static String m3034c(C3770a c3770a, String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e) {
            C3718a.m2606b(c3770a, C3719b.f5131l, "rflex", e.getClass().getSimpleName());
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m3046f(String str) {
        return Pattern.compile("^http(s)?://([a-z0-9_\\-]+\\.)*(alipaydev|alipay|taobao)\\.(com|net)(:\\d+)?(/.*)?$").matcher(str).matches();
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.u.n$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final PackageInfo f5633a;

        /* JADX INFO: renamed from: b */
        public final int f5634b;

        /* JADX INFO: renamed from: c */
        public final String f5635c;

        public c(PackageInfo packageInfo, int i, String str) {
            this.f5633a = packageInfo;
            this.f5634b = i;
            this.f5635c = str;
        }

        /* JADX INFO: renamed from: a */
        public boolean m3055a(C3770a c3770a) {
            Signature[] signatureArr = this.f5633a.signatures;
            if (signatureArr == null || signatureArr.length == 0) {
                return false;
            }
            for (Signature signature : signatureArr) {
                String strM3009a = C3786n.m3009a(c3770a, signature.toByteArray());
                if (strM3009a != null && !TextUtils.equals(strM3009a, this.f5635c)) {
                    C3718a.m2606b(c3770a, C3719b.f5131l, C3719b.f5095D, String.format("Got %s, expected %s", strM3009a, this.f5635c));
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        public boolean m3054a() {
            return this.f5633a.versionCode < this.f5634b;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Map<String, String> m3030b(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            int iIndexOf = str2.indexOf("=", 1);
            if (-1 != iIndexOf) {
                map.put(str2.substring(0, iIndexOf), URLDecoder.decode(str2.substring(iIndexOf + 1)));
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: c */
    public static int m3032c() {
        try {
            String lowerCase = Build.BRAND.toLowerCase();
            String lowerCase2 = Build.MANUFACTURER.toLowerCase();
            if (m3023a(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI, lowerCase, lowerCase2)) {
                return 1;
            }
            if (m3023a("oppo", lowerCase, lowerCase2)) {
                return 2;
            }
            if (m3023a("vivo", lowerCase, lowerCase2)) {
                return 4;
            }
            if (m3023a("lenovo", lowerCase, lowerCase2)) {
                return 8;
            }
            if (m3023a("xiaomi", lowerCase, lowerCase2)) {
                return 16;
            }
            return m3023a("oneplus", lowerCase, lowerCase2) ? 32 : 0;
        } catch (Exception unused) {
            return 61440;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m3009a(C3770a c3770a, byte[] bArr) {
        BigInteger modulus;
        try {
            PublicKey publicKey = ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr))).getPublicKey();
            if (!(publicKey instanceof RSAPublicKey) || (modulus = ((RSAPublicKey) publicKey).getModulus()) == null) {
                return null;
            }
            return modulus.toString(16);
        } catch (Exception e) {
            C3718a.m2602a(c3770a, "auth", C3719b.f5155x, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m3042e(Context context) {
        String strM2995b = C3785m.m2995b(context);
        return strM2995b.substring(0, strM2995b.indexOf("://"));
    }

    /* JADX INFO: renamed from: e */
    public static int m3040e(String str) {
        try {
            String strM2694h = C3731a.m2683z().m2694h();
            if (TextUtils.isEmpty(strM2694h)) {
                return 0;
            }
            return (m3028b(strM2694h, "").contains(str) ? 2 : 0) | 1;
        } catch (Throwable unused) {
            return 61440;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m3049g(String str) {
        return m3012a(str, true);
    }

    /* JADX INFO: renamed from: g */
    public static int m3047g() {
        try {
            return Process.myUid();
        } catch (Throwable th) {
            C3777e.m2955a(th);
            return -200;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Map<String, String> m3029b(C3770a c3770a, String str) {
        HashMap map = new HashMap(4);
        int iIndexOf = str.indexOf(63);
        if (iIndexOf != -1 && iIndexOf < str.length() - 1) {
            for (String str2 : str.substring(iIndexOf + 1).split("&")) {
                int iIndexOf2 = str2.indexOf(61, 1);
                if (iIndexOf2 != -1 && iIndexOf2 < str2.length() - 1) {
                    map.put(str2.substring(0, iIndexOf2), m3043e(c3770a, str2.substring(iIndexOf2 + 1)));
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static c m3003a(C3770a c3770a, Context context, List<C3731a.b> list) {
        c cVarM3002a;
        if (list == null) {
            return null;
        }
        for (C3731a.b bVar : list) {
            if (bVar != null && (cVarM3002a = m3002a(c3770a, context, bVar.f5340a, bVar.f5341b, bVar.f5342c)) != null && !cVarM3002a.m3055a(c3770a) && !cVarM3002a.m3054a()) {
                return cVarM3002a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static c m3002a(C3770a c3770a, Context context, String str, int i, String str2) {
        PackageInfo packageInfoM3000a;
        if (EnvUtils.isSandBox()) {
            if (f5621b.equals(str)) {
                str = f5624e;
            } else if ("hk.alipay.wallet".equals(str)) {
                str = f5623d;
            }
        }
        try {
            packageInfoM3000a = m3000a(context, str);
        } catch (Throwable th) {
            C3718a.m2606b(c3770a, "auth", C3719b.f5151v, th.getMessage());
            packageInfoM3000a = null;
        }
        if (m3020a(c3770a, packageInfoM3000a)) {
            return m3001a(packageInfoM3000a, i, str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static DisplayMetrics m3037d(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3039d(C3770a c3770a, String str) {
        try {
            int iM3040e = m3040e(str);
            C3718a.m2601a(c3770a, C3719b.f5131l, "bindExt", "" + iM3040e);
            return C3731a.m2683z().m2699m() && (iM3040e & 2) == 2;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m3027b(C3770a c3770a, Context context) {
        return m3008a(c3770a, context, context.getPackageName());
    }

    /* JADX INFO: renamed from: b */
    public static int m3024b(int i) {
        return i / 100000;
    }

    /* JADX INFO: renamed from: b */
    public static String m3028b(String str, String str2) {
        String string = Settings.Secure.getString(((Application) C3771b.m2902d().m2906b()).getContentResolver(), str);
        return string != null ? string : str2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3031b(C3770a c3770a) {
        if (c3770a == null || TextUtils.isEmpty(c3770a.f5531g)) {
            return false;
        }
        return c3770a.f5531g.toLowerCase().contains("auth");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3020a(C3770a c3770a, PackageInfo packageInfo) {
        String str = "";
        boolean z = false;
        if (packageInfo == null) {
            str = "info == null";
        } else {
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr == null) {
                str = "info.signatures == null";
            } else if (signatureArr.length <= 0) {
                str = "info.signatures.length <= 0";
            } else {
                z = true;
            }
        }
        if (!z) {
            C3718a.m2606b(c3770a, "auth", C3719b.f5153w, str);
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public static PackageInfo m3000a(Context context, String str) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(str, 192);
    }

    /* JADX INFO: renamed from: a */
    public static c m3001a(PackageInfo packageInfo, int i, String str) {
        if (packageInfo == null) {
            return null;
        }
        return new c(packageInfo, i, str);
    }

    /* JADX INFO: renamed from: a */
    public static long m2997a(String str) {
        return m2998a(str, 6);
    }

    /* JADX INFO: renamed from: a */
    public static long m2998a(String str, int i) {
        int iPow = (int) Math.pow(2.0d, i);
        int length = str.length();
        long j = 0;
        int i2 = 0;
        int i3 = length;
        while (i2 < length) {
            int i4 = i2 + 1;
            j += ((long) Integer.parseInt(String.valueOf(m3036d(str.substring(i2, i4))))) * ((long) Math.pow(iPow, i3 - 1));
            i3--;
            i2 = i4;
        }
        return j;
    }

    /* JADX INFO: renamed from: a */
    public static int m2996a() {
        String strM2907c = C3771b.m2902d().m2907c();
        if (TextUtils.isEmpty(strM2907c)) {
            return -1;
        }
        String strReplaceAll = strM2907c.replaceAll("=", "");
        if (strReplaceAll.length() >= 5) {
            strReplaceAll = strReplaceAll.substring(0, 5);
        }
        int iM2997a = (int) (m2997a(strReplaceAll) % 10000);
        return iM2997a < 0 ? iM2997a * (-1) : iM2997a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3019a(C3770a c3770a, Context context, List<C3731a.b> list, boolean z) {
        try {
            for (C3731a.b bVar : list) {
                if (bVar != null) {
                    String str = bVar.f5340a;
                    if (EnvUtils.isSandBox()) {
                        if (f5621b.equals(str)) {
                            str = f5624e;
                        } else if ("hk.alipay.wallet".equals(str)) {
                            str = f5623d;
                        }
                    }
                    try {
                        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 128);
                        if (packageInfo != null) {
                            if (!z) {
                                return true;
                            }
                            C3718a.m2601a(c3770a, C3719b.f5131l, C3719b.f5116X, packageInfo.packageName + "|" + packageInfo.versionName);
                            return true;
                        }
                        continue;
                    } catch (PackageManager.NameNotFoundException unused) {
                        continue;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5126h0, th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3018a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        try {
            String str = packageInfo.versionName;
            String[] strArr = f5626g;
            if (!TextUtils.equals(str, strArr[0])) {
                if (!TextUtils.equals(str, strArr[1])) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m3005a(int i) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            int iNextInt = random.nextInt(3);
            if (iNextInt == 0) {
                sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 65.0d)));
            } else if (iNextInt == 1) {
                sb.append(String.valueOf((char) Math.round((Math.random() * 25.0d) + 97.0d)));
            } else if (iNextInt == 2) {
                sb.append(String.valueOf(new Random().nextInt(10)));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3022a(C3770a c3770a, String str, Activity activity) {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (activity == null) {
            return false;
        }
        if (!str.toLowerCase().startsWith(C3721a.f5192n.toLowerCase()) && !str.toLowerCase().startsWith(C3721a.f5193o.toLowerCase())) {
            if (!TextUtils.equals(str, C3721a.f5195q) && !TextUtils.equals(str, m3010a("http", C3721a.f5197s))) {
                if (!str.startsWith(C3721a.f5194p)) {
                    return false;
                }
                try {
                    String strSubstring2 = str.substring(str.indexOf(C3721a.f5194p) + 24);
                    int i = Integer.parseInt(strSubstring2.substring(strSubstring2.lastIndexOf(C3721a.f5198t) + 10));
                    if (i != EnumC3714c.SUCCEEDED.m2587b() && i != EnumC3714c.PAY_WAITTING.m2587b()) {
                        EnumC3714c enumC3714cM2583b = EnumC3714c.m2583b(EnumC3714c.FAILED.m2587b());
                        C3713b.m2577a(C3713b.m2576a(enumC3714cM2583b.m2587b(), enumC3714cM2583b.m2584a(), ""));
                    } else {
                        if (C3721a.f5202x) {
                            StringBuilder sb = new StringBuilder();
                            String strDecode = URLDecoder.decode(str);
                            String strDecode2 = URLDecoder.decode(strDecode);
                            String str2 = strDecode2.substring(strDecode2.indexOf(C3721a.f5194p) + 24, strDecode2.lastIndexOf(C3721a.f5198t)).split(C3721a.f5200v)[0];
                            int iIndexOf = strDecode.indexOf(C3721a.f5200v) + 12;
                            sb.append(str2);
                            sb.append(C3721a.f5200v);
                            sb.append(strDecode.substring(iIndexOf, strDecode.indexOf("&", iIndexOf)));
                            sb.append(strDecode.substring(strDecode.indexOf("&", iIndexOf)));
                            strSubstring = sb.toString();
                        } else {
                            String strDecode3 = URLDecoder.decode(str);
                            strSubstring = strDecode3.substring(strDecode3.indexOf(C3721a.f5194p) + 24, strDecode3.lastIndexOf(C3721a.f5198t));
                        }
                        EnumC3714c enumC3714cM2583b2 = EnumC3714c.m2583b(i);
                        C3713b.m2577a(C3713b.m2576a(enumC3714cM2583b2.m2587b(), enumC3714cM2583b2.m2584a(), strSubstring));
                    }
                } catch (Exception unused) {
                    C3713b.m2577a(C3713b.m2582e());
                }
                activity.runOnUiThread(new a(activity));
                return true;
            }
            C3713b.m2577a(C3713b.m2575a());
            activity.finish();
            return true;
        }
        try {
            c cVarM3003a = m3003a(c3770a, activity, C3712a.f5053d);
            if (cVarM3003a != null && !cVarM3003a.m3054a() && !cVarM3003a.m3055a(c3770a)) {
                if (str.startsWith("intent://platformapi/startapp")) {
                    str = str.replaceFirst("intent://platformapi/startapp\\?", C3721a.f5192n);
                }
                activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            }
        } catch (Throwable unused2) {
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static String m3008a(C3770a c3770a, Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128).versionName;
        } catch (Throwable th) {
            C3718a.m2602a(c3770a, C3719b.f5131l, C3719b.f5151v, th);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m3012a(String str, boolean z) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            if (z && bArrDigest.length > 16) {
                byte[] bArr = new byte[16];
                System.arraycopy(bArrDigest, 0, bArr, 0, 16);
                return m3013a(bArr);
            }
            return m3013a(bArrDigest);
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m3013a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            sb.append(Character.forDigit((b2 & 240) >> 4, 16));
            sb.append(Character.forDigit(b2 & 15, 16));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static ActivityInfo m2999a(Context context) {
        try {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                for (ActivityInfo activityInfo : context.getPackageManager().getPackageInfo(context.getPackageName(), 1).activities) {
                    if (TextUtils.equals(activityInfo.name, activity.getClass().getName())) {
                        return activityInfo;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            C3777e.m2955a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m3006a(C3770a c3770a) {
        return m3034c(c3770a, "ro.build.fingerprint");
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m3004a(WeakReference<T> weakReference) {
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3021a(C3770a c3770a, String str) {
        try {
            String host = new URL(str).getHost();
            if (host.endsWith(C3721a.f5177B)) {
                return true;
            }
            return host.endsWith(C3721a.f5178C);
        } catch (Throwable th) {
            C3718a.m2602a(c3770a, C3719b.f5131l, "ckUrlErr", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m3015a(Intent intent) {
        Bundle extras;
        JSONObject jSONObject = new JSONObject();
        if (intent != null && (extras = intent.getExtras()) != null) {
            for (String str : extras.keySet()) {
                try {
                    jSONObject.put(str, String.valueOf(extras.get(str)));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, String> m3014a(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject == null) {
            return map;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                map.put(next, jSONObject.optString(next));
            } catch (Throwable th) {
                C3777e.m2955a(th);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3023a(Object obj, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return obj == null;
        }
        for (Object obj2 : objArr) {
            if ((obj == null && obj2 == null) || (obj != null && obj.equals(obj2))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3017a(long j, Runnable runnable, String str) {
        if (runnable == null) {
            return false;
        }
        ConditionVariable conditionVariable = new ConditionVariable();
        Thread thread = new Thread(new b(runnable, conditionVariable));
        if (!TextUtils.isEmpty(str)) {
            thread.setName(str);
        }
        thread.start();
        if (j <= 0) {
            conditionVariable.block();
            return true;
        }
        return conditionVariable.block(j);
    }

    /* JADX INFO: renamed from: a */
    public static String m3010a(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: a */
    public static String m3007a(C3770a c3770a, Context context) {
        try {
            String strM2982a = C3782j.m2982a(c3770a, context, "alipay_cashier_ap_fi", "");
            if (!TextUtils.isEmpty(strM2982a)) {
                return strM2982a;
            }
            try {
                C3782j.m2985b(c3770a, context, "alipay_cashier_ap_fi", C3698a.m2535a("FU", System.currentTimeMillis(), new C3701d(), (short) 0, new C3703f()).m2519a());
                String strM2982a2 = C3782j.m2982a(c3770a, context, "alipay_cashier_ap_fi", "");
                if (!TextUtils.isEmpty(strM2982a2)) {
                    return strM2982a2;
                }
                C3718a.m2606b(c3770a, C3719b.f5131l, "e_regen_empty", "");
                return "";
            } catch (Exception e) {
                C3718a.m2606b(c3770a, C3719b.f5131l, "e_gen", e.getClass().getSimpleName());
                return "";
            }
        } catch (Exception e2) {
            C3718a.m2602a(c3770a, C3719b.f5131l, "e_gen_err", e2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3016a(String str, String str2, Context context, C3770a c3770a) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || m3031b(c3770a) || !C3731a.m2683z().m2705s()) {
            return;
        }
        try {
            Intent intent = new Intent(C3722b.f5216l);
            intent.putExtra("bizType", str);
            intent.putExtra("exName", str2);
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent);
            C3718a.m2601a(c3770a, C3719b.f5131l, "AppNotify", str + "|" + str2);
        } catch (Exception unused) {
        }
    }
}
