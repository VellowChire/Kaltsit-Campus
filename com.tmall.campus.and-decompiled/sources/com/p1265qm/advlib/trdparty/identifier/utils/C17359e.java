package com.p1265qm.advlib.trdparty.identifier.utils;

import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.e */
/* JADX INFO: loaded from: classes6.dex */
public class C17359e {
    /* JADX INFO: renamed from: a */
    public static Map<String, Object> m75978a(String str) {
        try {
            return m75979a(new JSONObject(str.replace("\\", "^%^%174%^%^")));
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Object m75976a(Object obj) {
        if (obj != null) {
            if (obj instanceof JSONArray) {
                return m75977a((JSONArray) obj);
            }
            if (obj instanceof JSONObject) {
                return m75979a((JSONObject) obj);
            }
            if ((obj instanceof Boolean) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Double)) {
                return obj;
            }
            if (obj instanceof String) {
                return ((String) obj).replace("^%^%174%^%^", "\\");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static Collection<Object> m75977a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj != null) {
                arrayList.add(m75976a(obj));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static Map<String, Object> m75979a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap(16);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt != null) {
                map.put(next, m75976a(objOpt));
            }
        }
        return map;
    }
}
