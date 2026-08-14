package com.vivo.push.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.vivo.push.util.l */
/* JADX INFO: compiled from: JsonParserUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24074l {
    /* JADX INFO: renamed from: a */
    public static Map<String, String> m83617a(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.getString(next));
        }
        return map;
    }
}
