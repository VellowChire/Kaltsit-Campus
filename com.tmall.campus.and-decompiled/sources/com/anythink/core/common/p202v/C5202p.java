package com.anythink.core.common.p202v;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.URLUtil;
import android.webkit.WebView;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4571u;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.v.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C5202p {

    /* JADX INFO: renamed from: a */
    public static final String f17777a = "CommonUtils";

    /* JADX INFO: renamed from: d */
    private static boolean f17780d;

    /* JADX INFO: renamed from: b */
    private static final AtomicBoolean f17778b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    private static final Object f17779c = new Object();

    /* JADX INFO: renamed from: e */
    private static char[] f17781e = {'a', 'n', 'd', 'r', 'o', 'i', 'd', 'c', 'o', 'n', 't', 'e', 'n', 't', 'p', 'm', 'g', 'e', 't', 'C', 'o', 'n', 't', 'e', 'x', 't'};

    /* JADX INFO: renamed from: f */
    private static char[] f17782f = {'A', 'p', 'p', 'l', 'i', 'c', 'a', 't', 'i', 'o', 'n', 'I', 'n', 'f', 'o'};

    /* JADX INFO: renamed from: g */
    private static char[] f17783g = {'.', 'X'};

    /* JADX INFO: renamed from: h */
    private static int f17784h = 0;

    /* JADX INFO: renamed from: i */
    private static int f17785i = 1;

    /* JADX INFO: renamed from: j */
    private static int f17786j = 2;

    /* JADX INFO: renamed from: k */
    private static int f17787k = 3;

    /* JADX INFO: renamed from: l */
    private static int f17788l = 0;

    /* JADX INFO: renamed from: m */
    private static int f17789m = 7;

    /* JADX INFO: renamed from: n */
    private static int f17790n = 14;

    /* JADX INFO: renamed from: o */
    private static int f17791o = 19;

    /* JADX INFO: renamed from: p */
    private static int f17792p = 16;

    /* JADX INFO: renamed from: q */
    private static int f17793q = 26;

    /* JADX INFO: renamed from: r */
    private static int f17794r = 8;

    /* JADX INFO: renamed from: s */
    private static int f17795s = 24;

    /* JADX INFO: renamed from: t */
    private static int f17796t = 38;

    /* JADX INFO: renamed from: u */
    private static int f17797u = 54;

    /* JADX INFO: renamed from: v */
    private static char[] f17798v = {'P', 'a', 'c', 'k', 'a', 'g', 'e', 'M', 'a', 'n', 'a', 'g', 'e', 'r'};

    /* JADX INFO: renamed from: w */
    private static char[] f17799w = {'C', 'l', 'i', 'p', 'D', 'a', 't', 'a', 'C', 'l', 'i', 'p', 'b', 'o', 'a', 'r', 'd', 'M', 'a', 'n', 'a', 'g', 'e', 'r', 's', 'e', 't', 'P', 'r', 'i', 'm', 'a', 'r', 'y', 'C', 'l', 'i', 'p', 'g', 'e', 't', 'S', 'y', 's', 't', 'e', 'm', 'S', 'e', 'r', 'v', 'i', 'c', 'e'};

    /* JADX INFO: renamed from: x */
    private static char[] f17800x = {'c', 'l', 'i', 'p', 'b', 'o', 'a', 'r', 'd'};

    /* JADX INFO: renamed from: y */
    private static char[] f17801y = {'n', 'e', 'w', 'P', 'l', 'a', 'i', 'n', 'T', 'e', 'x', 't'};

    /* JADX INFO: renamed from: z */
    private static final Pattern f17802z = Pattern.compile("(?i)((?:http|https|ftp|file)://|(?:inline|data|about|javascript):|(?:.*:.*@))(.*)");

    /* JADX INFO: renamed from: A */
    private static Boolean f17776A = null;

    /* JADX INFO: renamed from: a */
    public static <T extends String> boolean m14654a(T t) {
        return t == null || t.length() == 0;
    }

    /* JADX INFO: renamed from: b */
    public static <T extends String> boolean m14667b(T t) {
        return t != null && t.length() > 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14652a(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isAvailable()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static int m14640a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: b */
    public static int m14659b(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14655a(String str, Context context) {
        try {
            return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m14641a(Context context, String str, String str2) {
        if (context == null) {
            context = C4569s.m8182b().m8317g();
        }
        if (context == null) {
            return -1;
        }
        String strConcat = "anythink_".concat(String.valueOf(str));
        String strM8245W = C4569s.m8182b().m8245W();
        int identifier = TextUtils.isEmpty(strM8245W) ? -1 : context.getResources().getIdentifier(strConcat, str2, strM8245W);
        return identifier > 0 ? identifier : context.getResources().getIdentifier(strConcat, str2, context.getPackageName());
    }

    /* JADX INFO: renamed from: c */
    private static int[] m14671c(Context context, String str) {
        int i;
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        for (Field field : Class.forName(context.getPackageName() + ".R$styleable").getFields()) {
            if (field.getName().equals(str)) {
                return (int[]) field.get(null);
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static int m14660b(Context context, String str, String str2) {
        int i;
        String str3 = str + "_" + str2;
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        for (Class<?> cls : Class.forName(context.getPackageName() + ".R").getClasses()) {
            if (cls.getSimpleName().equals("styleable")) {
                for (Field field : cls.getFields()) {
                    if (field.getName().equals(str3)) {
                        return ((Integer) field.get(null)).intValue();
                    }
                    return 0;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static Map<String, Object> m14669c(String str) {
        HashMap map = new HashMap();
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.opt(next));
                }
            }
        } catch (Exception unused) {
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m14657a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            String[] strArr = new String[jSONArray.length()];
            for (int i = 0; i < jSONArray.length(); i++) {
                strArr[i] = jSONArray.optString(i);
            }
            return strArr;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m14664b(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (strOptString != null) {
                    arrayList.add(strOptString);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14648a(Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(4870);
            decorView.setOnSystemUiVisibilityChangeListener(new AnonymousClass1(decorView));
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.v.p$1, reason: invalid class name */
    public class AnonymousClass1 implements View.OnSystemUiVisibilityChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f17803a;

        public AnonymousClass1(View view) {
            this.f17803a = view;
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public final void onSystemUiVisibilityChange(int i) {
            if ((i & 2) == 0) {
                C5202p.m14650a(this.f17803a);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static View.OnSystemUiVisibilityChangeListener m14662b(View view) {
        return new AnonymousClass1(view);
    }

    /* JADX INFO: renamed from: a */
    public static void m14650a(View view) {
        view.setSystemUiVisibility(4870);
    }

    /* JADX INFO: renamed from: b */
    public static int m14658b(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
        return dimensionPixelSize == 0 ? m14640a(context, 32.0f) : dimensionPixelSize;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14651a() {
        boolean zIsCleartextTrafficPermitted;
        if (f17778b.get()) {
            return f17780d;
        }
        synchronized (f17779c) {
            try {
                zIsCleartextTrafficPermitted = NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
            } catch (Throwable unused) {
                zIsCleartextTrafficPermitted = false;
            }
            f17780d = zIsCleartextTrafficPermitted;
            f17778b.set(true);
        }
        return zIsCleartextTrafficPermitted;
    }

    /* JADX INFO: renamed from: a */
    public static String m14647a(Object[] objArr) {
        int length;
        if (objArr == null || objArr.length - 1 == -1) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            sb.append(String.valueOf(objArr[i]));
            if (i == length) {
                return sb.toString();
            }
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m14653a(Context context, String str) {
        boolean z;
        z = false;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (m14663b(str, context) != null) {
                        z = true;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    private static Object m14663b(String str, Context context) {
        try {
            return Class.forName(String.valueOf(m14656a(f17784h))).getMethod(String.valueOf(m14656a(f17786j)), String.class, Integer.TYPE).invoke(Class.forName(String.valueOf(m14656a(f17785i))).getMethod(String.valueOf(m14656a(f17787k)), new Class[0]).invoke(context, new Object[0]), str, 8192);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static final char[] m14656a(int i) {
        StringBuilder sb;
        switch (i) {
            case 0:
                sb = new StringBuilder();
                sb.append(String.valueOf(Arrays.copyOf(f17781e, f17789m)));
                sb.append(f17783g[f17788l]);
                sb.append(String.valueOf(Arrays.copyOfRange(f17781e, f17789m, f17790n)));
                sb.append(f17783g[f17788l]);
                sb.append(String.valueOf(Arrays.copyOfRange(f17781e, f17790n, f17792p)));
                sb.append(f17783g[f17788l]);
                sb.append(String.valueOf(f17798v));
                break;
            case 1:
                sb = new StringBuilder();
                sb.append(String.valueOf(Arrays.copyOf(f17781e, f17789m)));
                sb.append(f17783g[f17788l]);
                sb.append(String.valueOf(Arrays.copyOfRange(f17781e, f17789m, f17790n)));
                sb.append(f17783g[f17788l]);
                sb.append(String.valueOf(Arrays.copyOfRange(f17781e, f17791o, f17793q)));
                break;
            case 2:
                sb = new StringBuilder();
                sb.append(String.valueOf(Arrays.copyOfRange(f17781e, f17792p, f17791o)));
                sb.append(String.valueOf(f17782f));
                break;
            case 3:
                sb = new StringBuilder();
                sb.append(String.valueOf(Arrays.copyOfRange(f17781e, f17792p, f17791o)));
                sb.append(String.valueOf(f17798v));
                break;
            case 4:
                sb = new StringBuilder();
                sb.append(String.valueOf(Arrays.copyOf(f17781e, f17789m)));
                sb.append(f17783g[f17788l]);
                sb.append(String.valueOf(Arrays.copyOfRange(f17781e, f17789m, f17790n)));
                sb.append(f17783g[f17788l]);
                sb.append(String.valueOf(Arrays.copyOf(f17799w, f17794r)));
                break;
            case 5:
                sb = new StringBuilder();
                sb.append(String.valueOf(Arrays.copyOf(f17781e, f17789m)));
                sb.append(f17783g[f17788l]);
                sb.append(String.valueOf(Arrays.copyOfRange(f17781e, f17789m, f17790n)));
                sb.append(f17783g[f17788l]);
                sb.append(String.valueOf(Arrays.copyOfRange(f17799w, f17794r, f17795s)));
                break;
            case 6:
                sb = new StringBuilder();
                sb.append(String.valueOf(Arrays.copyOfRange(f17799w, f17795s, f17796t)));
                break;
            case 7:
                sb = new StringBuilder();
                sb.append(String.valueOf(f17801y));
                break;
            case 8:
                sb = new StringBuilder();
                sb.append(String.valueOf(f17800x));
                break;
            case 9:
                sb = new StringBuilder();
                sb.append(String.valueOf(Arrays.copyOfRange(f17799w, f17796t, f17797u)));
                break;
            default:
                sb = null;
                break;
        }
        return sb.toString().toCharArray();
    }

    /* JADX INFO: renamed from: c */
    private static boolean m14670c(Context context) {
        return context != null && context.getResources().getConfiguration().orientation == 2;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m14674d(String str) {
        return f17802z.matcher(str.toLowerCase()).matches();
    }

    /* JADX INFO: renamed from: d */
    private static boolean m14673d(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                if (activeNetworkInfo.getType() == 1) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m14666b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return context.getPackageManager().getPackageInfo(str, 256) != null;
    }

    /* JADX INFO: renamed from: a */
    public static String m14645a(Map<String, Object> map, String str) {
        return m14646a(map, str, "");
    }

    /* JADX INFO: renamed from: a */
    public static String m14646a(Map<String, Object> map, String str, String str2) {
        return (String) m14643a(map, str, str2);
    }

    /* JADX INFO: renamed from: c */
    private static int m14668c(Map<String, Object> map, String str) {
        return m14642a(map, str, 0);
    }

    /* JADX INFO: renamed from: a */
    public static int m14642a(Map<String, Object> map, String str, int i) {
        return ((Integer) m14643a(map, str, Integer.valueOf(i))).intValue();
    }

    /* JADX INFO: renamed from: d */
    private static long m14672d(Map<String, Object> map, String str) {
        return m14661b(map, str);
    }

    /* JADX INFO: renamed from: b */
    public static long m14661b(Map<String, Object> map, String str) {
        return ((Long) m14643a(map, str, 0L)).longValue();
    }

    /* JADX INFO: renamed from: f */
    private static double m14678f(Map<String, Object> map, String str) {
        return ((Double) m14643a(map, str, Double.valueOf(0.0d))).doubleValue();
    }

    /* JADX INFO: renamed from: h */
    private static boolean m14684h(Map<String, Object> map, String str) {
        return ((Boolean) m14643a(map, str, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.String] */
    /* JADX INFO: renamed from: a */
    public static <T> T m14643a(Map<String, Object> map, String str, T t) {
        T t2;
        try {
            if (TextUtils.isEmpty(str) || map == null || map.size() == 0 || (t2 = (T) map.get(str)) == null) {
                return t;
            }
            ?? r2 = (T) t2.toString();
            if (t instanceof String) {
                return r2;
            }
            if (t instanceof Integer) {
                return (T) Integer.valueOf(Integer.parseInt(r2));
            }
            if (t instanceof Long) {
                return (T) Long.valueOf(Long.parseLong(r2));
            }
            if (t instanceof Double) {
                return (T) Double.valueOf(Double.parseDouble(r2));
            }
            if (t instanceof Float) {
                return (T) Float.valueOf(Float.parseFloat(r2));
            }
            return t instanceof Boolean ? (T) Boolean.valueOf(Boolean.parseBoolean(r2)) : t2;
        } catch (Throwable unused) {
        }
        return t;
    }

    /* JADX INFO: renamed from: f */
    private static String m14680f(String str) {
        return TextUtils.isEmpty(str) ? str : str.replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("&amp;", "&").replaceAll("&quot;", "\"");
    }

    /* JADX INFO: renamed from: e */
    private static int m14676e(Context context) {
        if (C4569s.m8182b().m8303c("screen")) {
            return 0;
        }
        try {
            if (!C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b() || context == null) {
                return 0;
            }
            try {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                HashMap mapM14681g = m14681g(context);
                return mapM14681g.get("width") == null ? displayMetrics.widthPixels : ((Integer) mapM14681g.get("width")).intValue();
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    private static int m14679f(Context context) {
        if (C4569s.m8182b().m8303c("screen")) {
            return 0;
        }
        try {
            if (!C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b() || context == null) {
                return 0;
            }
            try {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                HashMap mapM14681g = m14681g(context);
                return mapM14681g.get("height") == null ? displayMetrics.heightPixels : ((Integer) mapM14681g.get("height")).intValue();
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    private static HashMap m14681g(Context context) {
        HashMap map = new HashMap();
        if (context == null) {
            return map;
        }
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            map.put("height", Integer.valueOf(displayMetrics.heightPixels));
            map.put("width", Integer.valueOf(displayMetrics.widthPixels));
        } catch (Exception unused) {
        }
        return map;
    }

    /* JADX INFO: renamed from: h */
    private static float m14683h(Context context) {
        if (context == null) {
            return 2.5f;
        }
        try {
            float f = context.getResources().getDisplayMetrics().density;
            if (f == 0.0f) {
                return 2.5f;
            }
            return f;
        } catch (Exception e) {
            e.printStackTrace();
            return 2.5f;
        }
    }

    /* JADX INFO: renamed from: i */
    private static float m14685i(Context context) {
        if (context == null) {
            return 0.0f;
        }
        try {
            PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
            if (currentWebViewPackage == null || TextUtils.isEmpty(currentWebViewPackage.versionName)) {
                return 1.5f;
            }
            return currentWebViewPackage.versionName.equals("77.0.3865.92") ? 5.0f : 1.5f;
        } catch (Exception unused) {
            return 1.5f;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14649a(Activity activity, int i) {
        try {
            Activity.class.getMethod(C5196j.m14472b("c2V0UmVxdWVzdGVkT3JpZW50YXRpb24="), Integer.TYPE).invoke(activity, Integer.valueOf(i));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m14677e(String str) {
        try {
            if (!TextUtils.isEmpty(str) && URLUtil.isValidUrl(str)) {
                return new URL(str).getHost();
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static String m14644a(String str, String str2) {
        try {
            String strM14677e = m14677e(str);
            return !TextUtils.isEmpty(strM14677e) ? str.replace(strM14677e, str2) : str;
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m14665b() {
        try {
            Boolean bool = f17776A;
            if (bool != null) {
                return bool.booleanValue();
            }
            boolean zEquals = Locale.getDefault().getLanguage().equals(new Locale("zh").getLanguage());
            f17776A = Boolean.valueOf(zEquals);
            return zEquals;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    private static double m14675e(Map<String, Object> map, String str) {
        return ((Double) m14643a(map, str, Double.valueOf(0.0d))).doubleValue();
    }

    /* JADX INFO: renamed from: g */
    private static boolean m14682g(Map<String, Object> map, String str) {
        return ((Boolean) m14643a(map, str, Boolean.FALSE)).booleanValue();
    }
}
