package com.byazt.p369fl;

import android.text.TextUtils;
import com.byazt.p357ew.C7716a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fl.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 705, 63})
public class C7789a {
    /* JADX INFO: renamed from: vf */
    public static void m34312vf(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                jSONObject2.put(next, jSONObject.opt(next));
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m34310vf(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONArray m34309vf(JSONObject jSONObject, String str, JSONArray jSONArray) {
        if (TextUtils.isEmpty(str)) {
            return jSONArray;
        }
        try {
            return new JSONArray(C7716a.m33684vf(str, jSONObject));
        } catch (JSONException unused) {
            return jSONArray;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONArray m34308vf(String str, JSONArray jSONArray) {
        return m34309vf(null, str, jSONArray);
    }

    /* JADX INFO: renamed from: vf */
    public static void m34311vf(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray2 == null || jSONArray2.length() <= 0) {
            return;
        }
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        for (int i = 0; i < jSONArray2.length(); i++) {
            Object objOpt = jSONArray2.opt(i);
            if (objOpt != null) {
                jSONArray.put(objOpt);
            }
        }
    }
}
