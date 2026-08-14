package com.baidu.mobads.sdk.internal;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.kuaishou.weapon.p887p0.C13009t;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.m */
/* JADX INFO: loaded from: classes2.dex */
public class C5802m {
    /* JADX INFO: renamed from: a */
    public static JSONArray m18590a(double[] dArr) {
        JSONArray jSONArray = null;
        if (dArr == null) {
            return null;
        }
        try {
            JSONArray jSONArray2 = new JSONArray();
            for (double d : dArr) {
                try {
                    jSONArray2.put(d);
                } catch (Exception e) {
                    e = e;
                    jSONArray = jSONArray2;
                    C5743bv.m18291a().m18296a(e);
                    return jSONArray;
                }
            }
            return jSONArray2;
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m18589a(List<String[]> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            try {
                JSONArray jSONArray2 = new JSONArray();
                for (int i2 = 0; i2 < list.get(i).length; i2++) {
                    jSONArray2.put(list.get(i)[i2]);
                }
                jSONArray.put(jSONArray2);
            } catch (Exception e) {
                C5743bv.m18291a().m18296a(e);
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> m18588a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
        } catch (Exception unused) {
            C5743bv.m18291a().m18293a("json2HashMap error");
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m18591a(HashMap<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        try {
            return new JSONObject((Map<?, ?>) map);
        } catch (Exception unused) {
            C5743bv.m18291a().m18293a("hashMap2Json error");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m18592a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2 != null && jSONObject2.length() > 0) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.opt(next));
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static Object m18586a(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str)) {
            return "";
        }
        return jSONObject.opt(str);
    }

    @TargetApi(8)
    /* JADX INFO: renamed from: a */
    public static Bitmap m18585a(String str) {
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> m18587a(Map<String, String> map) {
        int length;
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    HashMap map2 = new HashMap(map);
                    HashMap<String, String> map3 = new HashMap<>();
                    int i = 0;
                    for (String str : ArticleInfo.PREDEFINED_KEYS) {
                        if (map2.containsKey(str)) {
                            String str2 = (String) map2.remove(str);
                            if (!TextUtils.isEmpty(str2) && (length = str2.length() + i) < 150) {
                                map3.put(str, str2);
                                i = length;
                            }
                        }
                    }
                    for (String str3 : ArticleInfo.PREDEFINED_KEYS_UNLIMITED) {
                        if (map2.containsKey(str3)) {
                            String str4 = (String) map2.remove(str3);
                            if (!TextUtils.isEmpty(str4)) {
                                map3.put(str3, str4);
                            }
                        }
                    }
                    if (!map2.isEmpty()) {
                        Set<String> setKeySet = map2.keySet();
                        JSONArray jSONArray = new JSONArray();
                        for (String str5 : setKeySet) {
                            if (!TextUtils.isEmpty(str5)) {
                                String str6 = (String) map2.get(str5);
                                if (!TextUtils.isEmpty(str6)) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put(C13009t.f54740a, str5);
                                    jSONObject.put("v", str6);
                                    jSONArray.put(jSONObject);
                                }
                            }
                        }
                        if (jSONArray.length() > 0) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("ext", jSONArray.toString());
                            if (jSONObject2.toString().length() < 3000) {
                                map3.put("ext", jSONObject2.toString());
                            }
                        }
                    }
                    return map3;
                }
            } catch (Throwable unused) {
                return new HashMap<>();
            }
        }
        return new HashMap<>();
    }
}
