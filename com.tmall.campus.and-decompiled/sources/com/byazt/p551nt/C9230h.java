package com.byazt.p551nt;

import android.text.TextUtils;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nt.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 417})
public class C9230h {

    /* JADX INFO: renamed from: a */
    public static boolean f41027a = true;

    /* JADX INFO: renamed from: dt */
    public static boolean f41028dt = true;

    /* JADX INFO: renamed from: i */
    public static boolean f41029i = true;

    /* JADX INFO: renamed from: mj */
    public static final Map<Integer, Map<String, List<List<String>>>> f41030mj = new HashMap();

    /* JADX INFO: renamed from: t */
    public static boolean f41031t = true;

    /* JADX INFO: renamed from: vf */
    public static boolean f41032vf = true;

    /* JADX INFO: renamed from: w */
    public static boolean f41033w;

    /* JADX INFO: renamed from: vf */
    public static boolean m43522vf() {
        return f41033w;
    }

    /* JADX INFO: renamed from: vf */
    public static void m43521vf(boolean z) {
        f41033w = z;
    }

    /* JADX INFO: renamed from: vf */
    public static void m43520vf(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                                Integer numValueOf = Integer.valueOf(jSONObject2.optInt("rit_type"));
                                JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("adn_features");
                                if (jSONArrayOptJSONArray2 != null) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                        JSONArray jSONArray = jSONArrayOptJSONArray2.getJSONArray(i2);
                                        if (jSONArray != null) {
                                            ArrayList arrayList2 = new ArrayList();
                                            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                                                String string = jSONArray.getString(i3);
                                                if (!TextUtils.isEmpty(string)) {
                                                    arrayList2.add(string);
                                                }
                                            }
                                            arrayList.add(arrayList2);
                                        }
                                    }
                                    if (arrayList.size() > 0) {
                                        HashMap map = new HashMap();
                                        map.put(next, arrayList);
                                        f41030mj.put(numValueOf, map);
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                C8651a.m40009vf("TMe", "supervisorFeature error: " + e.toString());
                C8826qa.m41139vf(e);
                return;
            }
        }
        C8651a.m40009vf("TMe", "--==-- adn features:" + f41030mj);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m43524vf(Object obj, List<List<String>> list) {
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) obj;
        for (List<String> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                for (int i = 0; i < stackTraceElementArr.length; i++) {
                    StackTraceElement stackTraceElement = stackTraceElementArr[i];
                    if (stackTraceElement != null) {
                        String string = stackTraceElement.toString();
                        if (!TextUtils.isEmpty(string) && string.contains(list2.get(0)) && (list2.size() == 1 || m43523vf(stackTraceElementArr, i, list2))) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m43523vf(Object obj, int i, List<String> list) {
        int i2;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) obj;
        for (int i3 = 0; i3 < list.size(); i3++) {
            String str = list.get(i3);
            if (TextUtils.isEmpty(str) || (i2 = i + i3) >= stackTraceElementArr.length) {
                return false;
            }
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            if (stackTraceElement != null) {
                String string = stackTraceElement.toString();
                if (TextUtils.isEmpty(string) || !string.contains(str)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m43515a() {
        StackTraceElement[] stackTrace;
        Map<String, List<List<String>>> map;
        List<List<String>> list;
        try {
            stackTrace = Thread.currentThread().getStackTrace();
        } catch (Throwable unused) {
            stackTrace = null;
        }
        if (stackTrace == null || stackTrace.length == 0 || (map = f41030mj.get(7)) == null || (list = map.get(MediationConstant.ADN_PANGLE)) == null || list.size() <= 1) {
            return true;
        }
        return m43524vf(stackTrace, list);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m43519t() {
        StackTraceElement[] stackTrace;
        Map<String, List<List<String>>> map;
        List<List<String>> list;
        try {
            stackTrace = Thread.currentThread().getStackTrace();
        } catch (Throwable unused) {
            stackTrace = null;
        }
        if (stackTrace == null || stackTrace.length == 0 || (map = f41030mj.get(8)) == null || (list = map.get(MediationConstant.ADN_PANGLE)) == null || list.size() <= 1) {
            return true;
        }
        return m43524vf(stackTrace, list);
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m43516dt() {
        if (!f41032vf) {
            return false;
        }
        f41032vf = false;
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m43517i() {
        if (!f41027a) {
            return false;
        }
        f41027a = false;
        return true;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m43525w() {
        if (!f41031t) {
            return false;
        }
        f41031t = false;
        return true;
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m43518mj() {
        if (!f41028dt) {
            return false;
        }
        f41028dt = false;
        return true;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m43526y() {
        if (!f41029i) {
            return false;
        }
        f41029i = false;
        return true;
    }
}
