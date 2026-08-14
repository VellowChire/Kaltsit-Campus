package com.kwad.sdk.utils;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14960c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.utils.ac */
/* JADX INFO: loaded from: classes5.dex */
public class C15548ac {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX INFO: renamed from: hL */
    public static <T> List<T> m70820hL(String str) {
        return C15549ad.m70823hL(str);
    }

    /* JADX INFO: renamed from: h */
    public static <T> List<T> m70819h(JSONArray jSONArray) {
        return C15549ad.m70822h(jSONArray);
    }

    public static void putValue(JSONObject jSONObject, String str, String str2) {
        if (jSONObject == null) {
            return;
        }
        C15549ad.putValue(jSONObject, str, str2);
    }

    public static void putValue(JSONObject jSONObject, String str, double d) {
        if (jSONObject == null) {
            return;
        }
        C15549ad.putValue(jSONObject, str, d);
    }

    public static void putValue(JSONObject jSONObject, String str, int i) {
        if (jSONObject == null) {
            return;
        }
        C15549ad.putValue(jSONObject, str, i);
    }

    public static void putValue(JSONObject jSONObject, String str, float f) {
        if (jSONObject == null) {
            return;
        }
        C15549ad.putValue(jSONObject, str, f);
    }

    public static void putValue(JSONObject jSONObject, String str, byte b) {
        if (jSONObject == null) {
            return;
        }
        C15549ad.putValue(jSONObject, str, b);
    }

    public static void putValue(JSONObject jSONObject, String str, long j) {
        if (jSONObject == null) {
            return;
        }
        C15549ad.putValue(jSONObject, str, j);
    }

    public static void putValue(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject == null) {
            return;
        }
        C15549ad.putValue(jSONObject, str, z);
    }

    public static void putValue(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return;
        }
        C15549ad.putValue(jSONObject, str, jSONObject2);
    }

    public static void putValue(JSONObject jSONObject, String str, JSONArray jSONArray) {
        if (jSONObject == null) {
            return;
        }
        C15549ad.putValue(jSONObject, str, jSONArray);
    }

    /* JADX INFO: renamed from: a */
    public static void m70816a(JSONObject jSONObject, String str, InterfaceC14555b interfaceC14555b) {
        if (jSONObject == null || interfaceC14555b == null) {
            return;
        }
        try {
            jSONObject.put(str, interfaceC14555b.toJson());
        } catch (JSONException unused) {
        }
    }

    public static void putValue(JSONObject jSONObject, String str, List<?> list) {
        if (jSONObject == null || list == null) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            boolean z = false;
            for (Object obj : list) {
                if (obj instanceof InterfaceC14555b) {
                    m70814a(jSONArray, ((InterfaceC14555b) obj).toJson());
                } else if ((obj instanceof String) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof JSONObject) || (obj instanceof JSONArray) || (obj instanceof Double) || (obj instanceof Boolean)) {
                    jSONArray.put(obj);
                } else if (!(obj instanceof Float)) {
                    break;
                } else {
                    try {
                        jSONArray.put(((Float) obj).floatValue());
                    } catch (JSONException unused) {
                    }
                }
                z = true;
            }
            if (z) {
                putValue(jSONObject, str, jSONArray);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m70814a(JSONArray jSONArray, JSONObject jSONObject) {
        try {
            jSONArray.put(jSONObject);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return jSONArray;
    }

    public static JSONArray toJsonArray(@NonNull List<String> list) {
        return C15549ad.toJsonArray(list);
    }

    /* JADX INFO: renamed from: Y */
    public static <T> JSONArray m70812Y(List<T> list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    for (T t : list) {
                        if (t != null) {
                            if (t instanceof JSONObject) {
                                jSONArray.put(t);
                            } else if (t instanceof InterfaceC14555b) {
                                jSONArray.put(((InterfaceC14555b) t).toJson());
                            } else if (t instanceof String) {
                                jSONArray.put(t);
                            } else {
                                throw new IllegalArgumentException("<T> now suppprt type: " + t.getClass().getName());
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: a */
    public static void m70817a(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        try {
            C15549ad.m70821a(jSONObject, jSONObject2, z);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static Map<String, String> parseJSON2MapString(String str) {
        return C15549ad.parseJSON2MapString(str);
    }

    public static JSONObject parseMap2JSON(Map<String, String> map) {
        return C15549ad.parseMap2JSON(map);
    }

    /* JADX INFO: renamed from: a */
    public static <T extends InterfaceC14555b> List<T> m70813a(String str, @NonNull InterfaceC14960c<T> interfaceC14960c) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                InterfaceC14555b interfaceC14555bMo66964IA = interfaceC14960c.mo66964IA();
                interfaceC14555bMo66964IA.parseJson(jSONObject);
                arrayList.add(interfaceC14555bMo66964IA);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC14555b> T m70818b(@Nullable String str, @NonNull InterfaceC14960c<T> interfaceC14960c) {
        T t = (T) interfaceC14960c.mo66964IA();
        try {
            if (TextUtils.isEmpty(str)) {
                return t;
            }
            try {
                t.parseJson(new JSONObject(str));
            } catch (Throwable th) {
                C14994c.printStackTrace(th);
            }
        } catch (Throwable th2) {
            ServiceProvider.reportSdkCaughtException(th2);
        }
        return t;
    }

    /* JADX INFO: renamed from: a */
    public static void m70815a(InterfaceC14555b interfaceC14555b, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            interfaceC14555b.parseJson(new JSONObject(str));
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
    }
}
