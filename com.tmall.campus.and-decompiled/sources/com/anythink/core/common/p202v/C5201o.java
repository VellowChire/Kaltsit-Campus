package com.anythink.core.common.p202v;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.anythink.core.api.ATShowConfig;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4639bk;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4644bp;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p144k.InterfaceC4819f;
import com.anythink.core.p102a.C4439a;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.v.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C5201o {

    /* JADX INFO: renamed from: a */
    static Random f17773a = new Random();

    /* JADX INFO: renamed from: b */
    private static final String f17774b = "CommonSDKUtil";

    /* JADX INFO: renamed from: com.anythink.core.common.v.o$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f17775a = "com.android.vending";
    }

    /* JADX INFO: renamed from: b */
    public static boolean m14624b(int i) {
        return i == 2 || i == 7 || i == 9 || i == 12;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m14630c(int i) {
        return i == 3 || i == 4 || i == 5 || i == 8 || i == 11 || i == 13;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m14636d(int i) {
        return i == 1 || i == 6 || i == 10;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14617a(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e("anythink", "Channel Error: The channel cannot be null or empty.");
        }
        return !TextUtils.isEmpty(str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m14626b(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e("anythink", "SubChannel Error: The subChannel cannot be null or empty.");
        }
        return !TextUtils.isEmpty(str);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m14632c(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.length() > 50) {
                Log.e("anythink", "Invalid ScenarioId(" + str + "):The length of ScenarioId must be between 1-50.");
            } else {
                if (!Pattern.matches(".*[\\u4E00-\\u9FFF\\s]+.*", str)) {
                    return true;
                }
                Log.e("anythink", "Invalid ScenarioId(" + str + "):ScenarioId cannot contain spaces or chinese characters.");
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static String m14635d(String str) {
        return (!TextUtils.isEmpty(str) && m14632c(str)) ? str : "";
    }

    /* JADX INFO: renamed from: e */
    public static ATShowConfig m14638e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new ATShowConfig.Builder().scenarioId(str).build();
    }

    /* JADX INFO: renamed from: a */
    public static String m14609a(String str, String str2, long j) {
        return str + "_" + str2 + "_" + j;
    }

    /* JADX INFO: renamed from: b */
    public static String m14622b(String str, String str2, long j) {
        return m14609a(str, str2, j) + "_refresh";
    }

    /* JADX INFO: renamed from: f */
    public static String m14639f(String str) {
        str.hashCode();
        switch (str) {
            case "0":
                return "Native";
            case "1":
                return C4559i.o.f11461b;
            case "2":
                return C4559i.o.f11462c;
            case "3":
                return "Interstitial";
            case "4":
                return "Splash";
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m14611a(Context context, String str, String str2, int i, int i2) {
        int[] iArrM7314a = C4439a.m7307a(context).m7314a(i);
        int i3 = iArrM7314a[0];
        int i4 = iArrM7314a[1];
        C4644bp c4644bpM7312a = C4439a.m7307a(context).m7312a(str2, i);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sr", "tp");
            jSONObject.put("rid", str);
            jSONObject.put("ads", i3);
            jSONObject.put("ahs", i4);
            jSONObject.put("pds", c4644bpM7312a != null ? c4644bpM7312a.f12852c : 0);
            jSONObject.put("phs", c4644bpM7312a != null ? c4644bpM7312a.f12853d : 0);
            jSONObject.put("ap", i2);
            jSONObject.put(AtomString.ATOM_EXT_tpl, str2);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static String m14607a(Context context) {
        String strM8227D = C4569s.m8182b().m8227D();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(C5198l.m14527d(context));
        stringBuffer.append("&");
        stringBuffer.append(C5198l.m14534f());
        stringBuffer.append("&");
        stringBuffer.append(strM8227D);
        stringBuffer.append("&");
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append("&");
        stringBuffer.append(new Random().nextInt(10000));
        return C5200n.m14597a(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: a */
    public static void m14615a(List<C4652bx> list, C4652bx c4652bx) {
        if (list == null) {
            return;
        }
        int size = list.size();
        if (size == 0) {
            list.add(c4652bx);
            return;
        }
        int i = size - 1;
        for (int i2 = 0; i2 < size; i2++) {
            if (C5197k.m14479a(c4652bx, list.get(i2)) <= 0) {
                list.add(i2, c4652bx);
                return;
            } else {
                if (i2 == i) {
                    list.add(c4652bx);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m14618a(List<C4652bx> list, C4652bx c4652bx, C4652bx c4652bx2, int i, int i2, boolean z) {
        if (z && c4652bx.m9787l() == -1) {
            list.add(i, c4652bx2);
            return true;
        }
        if (C5197k.m14479a(c4652bx2, c4652bx) <= 0) {
            list.add(i, c4652bx2);
            return true;
        }
        if (i != i2) {
            return false;
        }
        list.add(c4652bx2);
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static String m14634d(Context context) {
        String strM8227D = C4569s.m8182b().m8227D();
        if (TextUtils.isEmpty(strM8227D)) {
            strM8227D = C5198l.m14527d(context) + C5198l.m14534f();
        }
        return C5200n.m14597a(strM8227D + UUID.randomUUID().toString());
    }

    /* JADX INFO: renamed from: a */
    public static void m14613a(WebView webView) {
        if (webView == null) {
            return;
        }
        webView.removeJavascriptInterface("searchBoxjavaBridge_");
        webView.removeJavascriptInterface("accessibility");
        webView.removeJavascriptInterface("accessibilityTraversal");
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setAllowFileAccessFromFileURLs(false);
        webView.getSettings().setAllowUniversalAccessFromFileURLs(false);
        webView.getSettings().setSavePassword(false);
    }

    /* JADX INFO: renamed from: a */
    public static double m14603a(C4652bx c4652bx) {
        if (c4652bx != null) {
            return c4652bx.m9636aB();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: b */
    public static double m14620b(C4652bx c4652bx) {
        if (c4652bx != null) {
            return c4652bx.m9778j();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: c */
    public static double m14628c(C4652bx c4652bx) {
        if (c4652bx == null) {
            return 0.0d;
        }
        double dM9636aB = c4652bx.m9636aB();
        if (dM9636aB <= 0.0d) {
            return dM9636aB;
        }
        try {
            if (!c4652bx.m9827w()) {
                return dM9636aB;
            }
            double dM9736bx = c4652bx.m9736bx();
            return dM9736bx > 0.0d ? dM9636aB * dM9736bx : dM9636aB;
        } catch (Throwable unused) {
            return dM9636aB;
        }
    }

    /* JADX INFO: renamed from: d */
    private static double m14633d(C4652bx c4652bx) {
        if (c4652bx != null) {
            return c4652bx.m9736bx();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: a */
    private static void m14614a(String str, List<C4652bx> list) {
        if (list != null) {
            try {
                StringBuilder sb = new StringBuilder();
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    C4652bx c4652bx = list.get(i);
                    sb.append("\n");
                    sb.append(i);
                    sb.append(" --> adSourceId: ");
                    sb.append(c4652bx.m9576G());
                    sb.append(", ");
                    sb.append(c4652bx.m9799o());
                    sb.append(", real: ");
                    sb.append(c4652bx.m9584K());
                    sb.append(", sort: ");
                    sb.append(m14603a(c4652bx));
                    String strM9588M = c4652bx.m9588M();
                    if (!TextUtils.isEmpty(strM9588M)) {
                        sb.append(", errorMsg: ");
                        sb.append(strM9588M);
                    }
                }
                Log.e(str, sb.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m14605a() {
        if (!TextUtils.isEmpty("UA_6.5.73")) {
            return "UA_6.5.73";
        }
        return "UA_0.0.0";
    }

    /* JADX INFO: renamed from: a */
    private static String m14608a(AbstractC4681w abstractC4681w) {
        String packageName;
        AbstractC4683y abstractC4683yM10490g;
        String str = abstractC4681w.m10525t() + abstractC4681w.m10495i();
        if ((abstractC4681w instanceof AbstractC4639bk) && (abstractC4683yM10490g = abstractC4681w.m10490g()) != null) {
            if (abstractC4683yM10490g.m10634B() != 2) {
                str = m14621b(abstractC4681w) + abstractC4681w.m10525t() + abstractC4681w.m10495i();
            } else {
                str = m14621b(abstractC4681w) + abstractC4681w.m10525t();
            }
        }
        if (C4569s.m8182b().m8317g() == null) {
            packageName = "";
        } else {
            packageName = C4569s.m8182b().m8317g().getPackageName();
        }
        return C5200n.m14597a(str + packageName);
    }

    /* JADX INFO: renamed from: b */
    private static String m14621b(AbstractC4681w abstractC4681w) {
        if (abstractC4681w instanceof AbstractC4639bk) {
            return ((AbstractC4639bk) abstractC4681w).m9272Q();
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public static boolean m14623b() {
        try {
            Map<String, Object> mapM8329m = C4569s.m8182b().m8329m();
            if (mapM8329m == null || !mapM8329m.containsKey("age")) {
                return false;
            }
            return Integer.parseInt(mapM8329m.get("age").toString()) <= 13;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14616a(Map<String, Object> map, C4672n c4672n) {
        if (c4672n == null || c4672n.m10173Y() >= 100000) {
            return;
        }
        map.put("anythink_tracking_info", c4672n);
        map.put("anythink_placement_id", c4672n.m9532aO());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m14625b(Context context) {
        return C5174ae.m14319a().m14320a(context);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m14631c(Context context) {
        return C5174ae.m14319a().m14322b(context);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m14629c() {
        return C5174ae.m14319a().m14321b();
    }

    /* JADX INFO: renamed from: a */
    private static int m14604a(int i, int[] iArr, int i2) {
        if (iArr == null) {
            return i2;
        }
        for (int i3 : iArr) {
            if (i == i3) {
                return i;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: a */
    public static List<C4652bx> m14610a(List<C4652bx> list, InterfaceC4819f interfaceC4819f) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map = new HashMap(3);
        ArrayList arrayList = new ArrayList();
        for (C4652bx c4652bx : list) {
            double dM14603a = m14603a(c4652bx);
            List arrayList2 = (List) linkedHashMap.get(String.valueOf(dM14603a));
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(String.valueOf(dM14603a), arrayList2);
            }
            Integer num = (Integer) map.get(String.valueOf(dM14603a));
            if (num == null) {
                num = 0;
            }
            map.put(String.valueOf(dM14603a), Integer.valueOf(num.intValue() + c4652bx.m9673ag()));
            arrayList2.add(c4652bx);
        }
        int i = 0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            List list2 = (List) entry.getValue();
            int iIntValue = ((Integer) map.get(entry.getKey())).intValue();
            int i2 = -1;
            while (true) {
                if (list2.size() <= 0) {
                    break;
                }
                if (list2.size() == 1) {
                    C4652bx c4652bx2 = (C4652bx) list2.get(0);
                    arrayList.add(c4652bx2);
                    list2.remove(0);
                    if (interfaceC4819f != null) {
                        interfaceC4819f.mo11423a(c4652bx2, i, i2);
                    }
                    i++;
                } else {
                    int iNextInt = f17773a.nextInt(iIntValue) + 1;
                    Iterator it = list2.iterator();
                    int iM9673ag = 0;
                    while (true) {
                        if (it.hasNext()) {
                            C4652bx c4652bx3 = (C4652bx) it.next();
                            if (c4652bx3.m9673ag() + iM9673ag >= iNextInt) {
                                arrayList.add(c4652bx3);
                                list2.remove(c4652bx3);
                                iIntValue -= c4652bx3.m9673ag();
                                if (i2 == -1) {
                                    i2 = 0;
                                }
                                if (interfaceC4819f != null) {
                                    interfaceC4819f.mo11423a(c4652bx3, i, i2);
                                }
                                i2++;
                                i++;
                            } else {
                                iM9673ag += c4652bx3.m9673ag();
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static String m14606a(int i) {
        switch (i) {
            case 2:
                return "c2s";
            case 3:
                return "s2s";
            case 4:
                return "adx";
            case 5:
                return "adx open";
            case 6:
            case 10:
            default:
                return "";
            case 7:
                return "fb in-house";
            case 8:
                return "directly";
            case 9:
                return "dynamic";
            case 11:
                return "custom in-house";
            case 12:
                return "dynamic c2s";
            case 13:
                return "dynamic s2s";
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m14612a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                JSONArray jSONArray2 = new JSONArray();
                for (int i = 0; i < stackTraceElementArr.length; i++) {
                    String className = stackTraceElementArr[i].getClassName();
                    if (!className.startsWith("com.anythink")) {
                        jSONArray.put(stackTraceElementArr[i].toString());
                        try {
                            jSONArray2.put(Class.forName(className).getSuperclass().getName());
                        } catch (Throwable unused) {
                            jSONArray2.put("fail");
                        }
                        if (jSONArray.length() >= 5) {
                            break;
                        }
                    }
                }
                jSONObject.put("stacks", jSONArray);
                jSONObject.put("classes", jSONArray2);
            } catch (Throwable unused2) {
            }
            return jSONObject;
        } catch (Throwable unused3) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14619a(List<String> list, String str) {
        return list == null || list.size() <= 0 || list.contains(str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m14627b(List<String> list, String str) {
        return list != null && list.size() > 0 && list.contains(str);
    }

    /* JADX INFO: renamed from: e */
    public static int m14637e(int i) {
        if (m14630c(i)) {
            return 1;
        }
        return m14624b(i) ? 2 : 0;
    }
}
