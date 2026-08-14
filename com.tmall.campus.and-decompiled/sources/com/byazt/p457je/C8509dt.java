package com.byazt.p457je;

import android.text.TextUtils;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.hpr.C8149vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p472jy.C8581vf;
import com.byazt.p483kk.C8653i;
import com.byazt.p551nt.C9236mg;
import com.byazt.p575oy.C9420y;
import com.byazt.p622rc.C9713i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p786yd.C10885vf;
import com.byazt.p791yk.C10923w;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.je.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 936, 71})
public class C8509dt {

    /* JADX INFO: renamed from: vf */
    public static Map<String, List<C9713i>> f37487vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static Map<String, String> f37486a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static PluginValueSet m38989vf(String str, C7762a.vf vfVar, int i) {
        long jCurrentTimeMillis;
        String strM38987t;
        int i2;
        if (TextUtils.isEmpty(str)) {
            return C10885vf.m53101vf(vfVar.m34141vf());
        }
        if (C8149vf.m36815vf().m36828vf(str)) {
            return C10885vf.m53101vf(vfVar.m34141vf());
        }
        String strM38985a = m38985a(str);
        if (TextUtils.isEmpty(strM38985a)) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            strM38987t = m38987t(str);
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            i2 = !TextUtils.isEmpty(strM38987t) ? 2 : 3;
        } else {
            jCurrentTimeMillis = 0;
            strM38987t = strM38985a;
            i2 = 1;
        }
        C10923w.m53293vf(i, i2, jCurrentTimeMillis, str, strM38987t);
        if (TextUtils.isEmpty(strM38987t)) {
            return C10885vf.m53101vf(vfVar.m34141vf());
        }
        vfVar.m34123dt(strM38987t);
        return C10885vf.m53102vf(vfVar.m34141vf(), str, i2 == 2);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m38992vf(String str) {
        return C9420y.m44864qa().m44929r() && !TextUtils.isEmpty(m38985a(str));
    }

    /* JADX INFO: renamed from: vf */
    public static void m38991vf(final JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        double dDoubleValue;
        if (jSONObject == null) {
            return;
        }
        f37487vf.clear();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next) && (jSONArrayOptJSONArray = jSONObject.optJSONArray(next)) != null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                        String strOptString = jSONObject2.optString(C5255e.a.f18114h);
                        long jOptLong = jSONObject2.optLong("csj_code_id");
                        try {
                            dDoubleValue = Double.valueOf(strOptString).doubleValue();
                        } catch (Throwable unused) {
                            dDoubleValue = 0.0d;
                        }
                        copyOnWriteArrayList.add(new C9713i(String.valueOf(jOptLong), dDoubleValue, 0, 0));
                    }
                    f37487vf.put(next, copyOnWriteArrayList);
                }
            }
        } catch (Throwable unused2) {
        }
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.je.dt.1
            @Override // java.lang.Runnable
            public void run() {
                C8581vf.m39681t().put("mediation_csj_map", jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m38990vf() {
        if (f37486a.size() == 0) {
            return;
        }
        final JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : f37486a.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.je.dt.2
            @Override // java.lang.Runnable
            public void run() {
                C8581vf.m39681t().put("mediation_adn_map", jSONObject.toString());
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m38993vf(String str, String str2) {
        List<C9713i> list;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (list = f37487vf.get(str)) == null || list.size() == 0) {
            return true;
        }
        C9236mg.m43544vf(list);
        return str2.equals(list.get(0).m46744vf());
    }

    /* JADX INFO: renamed from: a */
    private static String m38985a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f37487vf.size() == 0) {
            m38986a();
        }
        for (String str2 : f37487vf.keySet()) {
            List<C9713i> list = f37487vf.get(str2);
            if (list != null) {
                Iterator<C9713i> it = list.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next().m46744vf())) {
                        return str2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    private static String m38987t(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (f37486a.size() == 0) {
            m38988t();
        }
        return f37486a.get(str);
    }

    /* JADX INFO: renamed from: a */
    private static void m38986a() {
        String string = C8581vf.m39681t().getString("mediation_csj_map", null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArray = jSONObject.getJSONArray(next);
                    if (jSONArray.length() > 0) {
                        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            String strOptString = jSONObjectOptJSONObject.optString("csj_code_id");
                            if (TextUtils.isEmpty(strOptString)) {
                                strOptString = jSONObjectOptJSONObject.optString("csj_rit_id");
                            }
                            double dOptDouble = jSONObjectOptJSONObject.optDouble(C5255e.a.f18114h);
                            if (dOptDouble <= 0.0d) {
                                dOptDouble = jSONObjectOptJSONObject.optDouble("ecpm");
                            }
                            copyOnWriteArrayList.add(new C9713i(strOptString, dOptDouble, jSONObjectOptJSONObject.optInt("load_sort"), jSONObjectOptJSONObject.optInt("show_sort")));
                        }
                        f37487vf.put(next, copyOnWriteArrayList);
                    }
                }
            }
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: t */
    private static void m38988t() {
        String string = C8581vf.m39681t().getString("mediation_adn_map", null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string2 = jSONObject.getString(next);
                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string2)) {
                        f37486a.put(next, string2);
                    }
                }
            }
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
