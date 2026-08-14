package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.huawei.hms.hatool.w */
/* JADX INFO: loaded from: classes5.dex */
public class C12668w {
    /* JADX INFO: renamed from: a */
    public static Map<String, List<C12656q>> m57016a(Context context, String str) {
        if (context == null) {
            return null;
        }
        Map<String, ?> mapM56801a = C12630g0.m56801a(context, str);
        m57022b(mapM56801a);
        return m57018a(mapM56801a);
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, List<C12656q>> m57017a(Context context, String str, String str2) {
        Map<String, List<C12656q>> mapM57016a;
        Map<String, List<C12656q>> mapM57016a2;
        if ("alltype".equals(str2) || TextUtils.isEmpty(str)) {
            C12672y.m57055c("hmsSdk", "read all event records");
            mapM57016a = m57016a(context, "stat_v2_1");
            mapM57016a2 = m57016a(context, "cached_v2_1");
        } else {
            String strM56992a = AbstractC12661s0.m56992a(str, str2);
            mapM57016a = m57021b(context, "stat_v2_1", strM56992a);
            mapM57016a2 = m57021b(context, "cached_v2_1", strM56992a);
        }
        return m57019a(mapM57016a, mapM57016a2);
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, List<C12656q>> m57018a(Map<String, ?> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            String key = entry.getKey();
            if (entry.getValue() instanceof String) {
                m57020a(key, (String) entry.getValue(), map2);
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, List<C12656q>> m57019a(Map<String, List<C12656q>> map, Map<String, List<C12656q>> map2) {
        if (map.size() == 0 && map2.size() == 0) {
            return new HashMap();
        }
        if (map.size() == 0) {
            return map2;
        }
        if (map2.size() == 0) {
            return map;
        }
        HashMap map3 = new HashMap();
        for (Map.Entry<String, List<C12656q>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<C12656q> value = entry.getValue();
            List<C12656q> list = map2.get(key);
            if (list != null && list.size() > 0) {
                value.addAll(list);
            }
            map3.put(key, value);
        }
        return map3;
    }

    /* JADX INFO: renamed from: a */
    public static void m57020a(String str, String str2, Map<String, List<C12656q>> map) {
        ArrayList arrayList = new ArrayList();
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str2);
            if (jSONArray.length() == 0) {
                return;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                C12656q c12656q = new C12656q();
                try {
                    c12656q.m56963a(jSONArray.getJSONObject(i));
                    arrayList.add(c12656q);
                } catch (JSONException unused) {
                    C12672y.m57059e("hmsSdk", "JSON Exception happened when create data for report - readDataToRecord");
                }
            }
            map.put(str, arrayList);
        } catch (JSONException unused2) {
            C12672y.m57059e("hmsSdk", "When events turn to JSONArray,JSON Exception has happened");
        }
    }

    /* JADX INFO: renamed from: b */
    public static Map<String, List<C12656q>> m57021b(Context context, String str, String str2) {
        String strM56800a = C12630g0.m56800a(context, str, str2, "");
        HashMap map = new HashMap();
        m57020a(str2, strM56800a, map);
        return map;
    }

    /* JADX INFO: renamed from: b */
    public static void m57022b(Map<String, ?> map) {
        Iterator<Map.Entry<String, ?>> it = map.entrySet().iterator();
        Set<String> setM56994a = AbstractC12661s0.m56994a(AbstractC12614b.m56694a());
        while (it.hasNext()) {
            if (!setM56994a.contains(it.next().getKey())) {
                it.remove();
            }
        }
    }
}
