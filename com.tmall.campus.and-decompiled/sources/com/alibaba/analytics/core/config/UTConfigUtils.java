package com.alibaba.analytics.core.config;

import com.alibaba.analytics.utils.StringUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class UTConfigUtils {
    public static final Map<String, String> convertJsonConfToOrange(JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject.getString(next);
                if (next != null && string != null) {
                    map.put(next, string);
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x000c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List<UTDBConfigEntity> convertOnlineJsonConfToUTDBConfigEntities(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        long j;
        if (jSONObject == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next.startsWith("B02N")) {
                try {
                    jSONObject2 = jSONObject.getJSONObject(next);
                } catch (JSONException e) {
                    e.printStackTrace();
                    jSONObject2 = null;
                }
                if (next.length() > 5) {
                    next = next.substring(5);
                }
                if (jSONObject2 != null) {
                    String strOptString = jSONObject2.optString("content");
                    if (strOptString != null && strOptString.equals("gc_304")) {
                        UTDBConfigEntity uTDBConfigEntity = new UTDBConfigEntity();
                        uTDBConfigEntity.setGroupname(next);
                        uTDBConfigEntity.set304Flag();
                        linkedList.add(uTDBConfigEntity);
                    } else {
                        try {
                            jSONObject3 = jSONObject2.getJSONObject("content");
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                            jSONObject3 = null;
                        }
                        if (jSONObject2.has("t")) {
                            try {
                                j = jSONObject2.getLong("t");
                            } catch (JSONException e3) {
                                e3.printStackTrace();
                                j = 0;
                            }
                            if (jSONObject3 == null) {
                                linkedList.add(convertKVToDBConfigEntity(next, convertJsonConfToOrange(jSONObject3), j));
                            }
                        } else {
                            j = 0;
                            if (jSONObject3 == null) {
                            }
                        }
                    }
                }
            }
        }
        return linkedList;
    }

    public static final UTDBConfigEntity convertKVToDBConfigEntity(String str, Map<String, String> map, long j) {
        UTDBConfigEntity uTDBConfigEntity = new UTDBConfigEntity();
        uTDBConfigEntity.setConfContent(StringUtils.transMapToString(map));
        uTDBConfigEntity.setGroupname(str);
        uTDBConfigEntity.setConfTimestamp(j);
        return uTDBConfigEntity;
    }
}
