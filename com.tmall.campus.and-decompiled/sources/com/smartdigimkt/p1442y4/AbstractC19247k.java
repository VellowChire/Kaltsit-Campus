package com.smartdigimkt.p1442y4;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebView;
import com.smartdigimkt.p1318e3.C17796c;
import com.smartdigimkt.p1440y2.C19229g;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.y4.k */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19247k {

    /* JADX INFO: renamed from: a */
    public static final char[] f70998a = {'a', 'n', 'd', 'r', 'o', 'i', 'd', 'c', 'o', 'n', 't', 'e', 'n', 't', 'p', 'm', 'g', 'e', 't', 'C', 'o', 'n', 't', 'e', 'x', 't'};

    /* JADX INFO: renamed from: b */
    public static final char[] f70999b = {'A', 'p', 'p', 'l', 'i', 'c', 'a', 't', 'i', 'o', 'n', 'I', 'n', 'f', 'o'};

    /* JADX INFO: renamed from: c */
    public static final char[] f71000c = {'.', 'X'};

    /* JADX INFO: renamed from: d */
    public static final char[] f71001d = {'P', 'a', 'c', 'k', 'a', 'g', 'e', 'M', 'a', 'n', 'a', 'g', 'e', 'r'};

    /* JADX INFO: renamed from: e */
    public static final char[] f71002e = {'C', 'l', 'i', 'p', 'D', 'a', 't', 'a', 'C', 'l', 'i', 'p', 'b', 'o', 'a', 'r', 'd', 'M', 'a', 'n', 'a', 'g', 'e', 'r', 's', 'e', 't', 'P', 'r', 'i', 'm', 'a', 'r', 'y', 'C', 'l', 'i', 'p', 'g', 'e', 't', 'S', 'y', 's', 't', 'e', 'm', 'S', 'e', 'r', 'v', 'i', 'c', 'e'};

    /* JADX INFO: renamed from: f */
    public static final char[] f71003f = {'c', 'l', 'i', 'p', 'b', 'o', 'a', 'r', 'd'};

    /* JADX INFO: renamed from: g */
    public static final char[] f71004g = {'n', 'e', 'w', 'P', 'l', 'a', 'i', 'n', 'T', 'e', 'x', 't'};

    /* JADX INFO: renamed from: h */
    public static final Pattern f71005h = Pattern.compile("(?i)((?:http|https|ftp|file)://|(?:inline|data|about|javascript):|(?:.*:.*@))(.*)");

    /* JADX INFO: renamed from: i */
    public static Boolean f71006i = null;

    /* JADX INFO: renamed from: a */
    public static int m78321a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: b */
    public static int m78334b(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }

    /* JADX INFO: renamed from: c */
    public static int m78337c(Context context) {
        if (C19229g.m78213f().m78221a("screen")) {
            return 0;
        }
        try {
            if (!C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a() || context == null) {
                return 0;
            }
            try {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                HashMap mapM78338d = m78338d(context);
                return mapM78338d.get("width") == null ? displayMetrics.widthPixels : ((Integer) mapM78338d.get("width")).intValue();
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static HashMap m78338d(Context context) {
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
        } catch (Exception e) {
            e.getMessage();
        }
        return map;
    }

    /* JADX INFO: renamed from: e */
    public static int m78339e(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
        return dimensionPixelSize == 0 ? (int) ((context.getResources().getDisplayMetrics().density * 32.0f) + 0.5f) : dimensionPixelSize;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m78340f(Context context) {
        return context != null && context.getResources().getConfiguration().orientation == 2;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m78341g(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isAvailable();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m78322a(Context context, String str, String str2) {
        if (context == null) {
            context = C19229g.m78213f().m78225d();
        }
        if (context == null) {
            return -1;
        }
        String str3 = "sdm_" + str;
        int identifier = TextUtils.isEmpty("") ? -1 : context.getResources().getIdentifier(str3, str2, "");
        return identifier > 0 ? identifier : context.getResources().getIdentifier(str3, str2, context.getPackageName());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m78335b() {
        try {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized boolean m78336b(Context context, String str) {
        boolean z;
        z = false;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (m78323a(context, str) != null) {
                        z = true;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public static int m78333b(Context context) {
        if (C19229g.m78213f().m78221a("screen")) {
            return 0;
        }
        try {
            if (!C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a() || context == null) {
                return 0;
            }
            try {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                HashMap mapM78338d = m78338d(context);
                return mapM78338d.get("height") == null ? displayMetrics.heightPixels : ((Integer) mapM78338d.get("height")).intValue();
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static LinkedHashMap m78328a(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkedHashMap.put(next, jSONObject.opt(next));
                }
            }
        } catch (Exception unused) {
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m78332a(JSONArray jSONArray) {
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

    /* JADX INFO: renamed from: a */
    public static String m78327a(Object[] objArr) {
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
    public static final Object m78323a(Context context, String str) {
        try {
            return Class.forName(String.valueOf(m78331a(0))).getMethod(String.valueOf(m78331a(2)), String.class, Integer.TYPE).invoke(Class.forName(String.valueOf(m78331a(1))).getMethod(String.valueOf(m78331a(3)), null).invoke(context, null), str, 8192);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final char[] m78331a(int i) {
        StringBuilder sb;
        switch (i) {
            case 0:
                sb = new StringBuilder();
                char[] cArr = f70998a;
                sb.append(String.valueOf(Arrays.copyOf(cArr, 7)));
                char[] cArr2 = f71000c;
                sb.append(cArr2[0]);
                sb.append(String.valueOf(Arrays.copyOfRange(cArr, 7, 14)));
                sb.append(cArr2[0]);
                sb.append(String.valueOf(Arrays.copyOfRange(cArr, 14, 16)));
                sb.append(cArr2[0]);
                sb.append(String.valueOf(f71001d));
                break;
            case 1:
                sb = new StringBuilder();
                char[] cArr3 = f70998a;
                sb.append(String.valueOf(Arrays.copyOf(cArr3, 7)));
                char[] cArr4 = f71000c;
                sb.append(cArr4[0]);
                sb.append(String.valueOf(Arrays.copyOfRange(cArr3, 7, 14)));
                sb.append(cArr4[0]);
                sb.append(String.valueOf(Arrays.copyOfRange(cArr3, 19, 26)));
                break;
            case 2:
                sb = new StringBuilder();
                sb.append(String.valueOf(Arrays.copyOfRange(f70998a, 16, 19)));
                sb.append(String.valueOf(f70999b));
                break;
            case 3:
                sb = new StringBuilder();
                sb.append(String.valueOf(Arrays.copyOfRange(f70998a, 16, 19)));
                sb.append(String.valueOf(f71001d));
                break;
            case 4:
                sb = new StringBuilder();
                char[] cArr5 = f70998a;
                sb.append(String.valueOf(Arrays.copyOf(cArr5, 7)));
                char[] cArr6 = f71000c;
                sb.append(cArr6[0]);
                sb.append(String.valueOf(Arrays.copyOfRange(cArr5, 7, 14)));
                sb.append(cArr6[0]);
                sb.append(String.valueOf(Arrays.copyOf(f71002e, 8)));
                break;
            case 5:
                sb = new StringBuilder();
                char[] cArr7 = f70998a;
                sb.append(String.valueOf(Arrays.copyOf(cArr7, 7)));
                char[] cArr8 = f71000c;
                sb.append(cArr8[0]);
                sb.append(String.valueOf(Arrays.copyOfRange(cArr7, 7, 14)));
                sb.append(cArr8[0]);
                sb.append(String.valueOf(Arrays.copyOfRange(f71002e, 8, 24)));
                break;
            case 6:
                sb = new StringBuilder();
                sb.append(String.valueOf(Arrays.copyOfRange(f71002e, 24, 38)));
                break;
            case 7:
                sb = new StringBuilder();
                sb.append(String.valueOf(f71004g));
                break;
            case 8:
                sb = new StringBuilder();
                sb.append(String.valueOf(f71003f));
                break;
            case 9:
                sb = new StringBuilder();
                sb.append(String.valueOf(Arrays.copyOfRange(f71002e, 38, 54)));
                break;
            default:
                sb = null;
                break;
        }
        return sb.toString().toCharArray();
    }

    /* JADX INFO: renamed from: a */
    public static String m78326a(String str, Map map) {
        return (String) m78325a(map, str, "");
    }

    /* JADX INFO: renamed from: a */
    public static Object m78325a(Map map, String str, Object obj) {
        Object objValueOf;
        try {
            if (TextUtils.isEmpty(str) || map == null || map.size() == 0 || (objValueOf = map.get(str)) == null) {
                return obj;
            }
            String string = objValueOf.toString();
            if (obj instanceof String) {
                objValueOf = string;
            } else if (obj instanceof Integer) {
                objValueOf = Integer.valueOf(Integer.parseInt(string));
            } else if (obj instanceof Long) {
                objValueOf = Long.valueOf(Long.parseLong(string));
            } else if (obj instanceof Double) {
                objValueOf = Double.valueOf(Double.parseDouble(string));
            } else if (obj instanceof Float) {
                objValueOf = Float.valueOf(Float.parseFloat(string));
            } else if (obj instanceof Boolean) {
                objValueOf = Boolean.valueOf(Boolean.parseBoolean(string));
            }
            Objects.toString(objValueOf);
            Objects.toString(obj);
            return objValueOf;
        } catch (Throwable th) {
            th.getMessage();
            return obj;
        }
    }

    /* JADX INFO: renamed from: a */
    public static float m78320a(Context context) {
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
    public static void m78329a(int i, Activity activity) {
        try {
            Activity.class.getMethod(AbstractC19240d.m78247a("c2V0UmVxdWVzdGVkT3JpZW50YXRpb24="), Integer.TYPE).invoke(activity, Integer.valueOf(i));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78330a() {
        try {
            Boolean bool = f71006i;
            if (bool != null) {
                return bool.booleanValue();
            }
            boolean zEquals = Locale.getDefault().getLanguage().equals(new Locale("zh").getLanguage());
            f71006i = Boolean.valueOf(zEquals);
            return zEquals;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m78324a(Class cls, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Constructor declaredConstructor = Class.forName(str).asSubclass(cls).getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(null);
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }
}
