package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import com.ali.user.mobile.rpc.ApiConstants;
import com.amap.api.col.p0933l.C3956fr;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.hb */
/* JADX INFO: compiled from: SDKSPUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3994hb {

    /* JADX INFO: renamed from: a */
    public C3956fr f7188a;

    public C3994hb(String str) {
        this.f7188a = null;
        try {
            this.f7188a = new C3956fr.a(str, "1.0", "1.0.0").m4520a(new String[]{ApiConstants.ApiField.INFO}).m4521a();
        } catch (C3944ff unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4862a(Context context, C3956fr c3956fr) {
        JSONArray jSONArray;
        if (c3956fr == null) {
            return;
        }
        ArrayList<C3956fr> arrayList = new ArrayList();
        arrayList.add(c3956fr);
        if (arrayList.size() == 0) {
            jSONArray = new JSONArray();
        } else {
            jSONArray = new JSONArray();
            for (C3956fr c3956fr2 : arrayList) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("a", c3956fr2.m4505a());
                    jSONObject.put("b", c3956fr2.m4507b());
                    jSONObject.put("c", c3956fr2.m4508c());
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i = 0; c3956fr2.m4511f() != null && i < c3956fr2.m4511f().length; i++) {
                        jSONArray2.put(c3956fr2.m4511f()[i]);
                    }
                    jSONObject.put("d", jSONArray2);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jSONArray.put(jSONObject);
            }
        }
        String string = jSONArray.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        C3993ha.m4859a(context, this.f7188a, "rbck", string);
    }

    /* JADX INFO: renamed from: a */
    public final List<C3956fr> m4861a(Context context) {
        C3956fr c3956frM4860a;
        try {
            JSONArray jSONArray = new JSONArray(C3993ha.m4858a(context, this.f7188a, "rbck"));
            if (jSONArray.length() == 0) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    c3956frM4860a = m4860a(jSONArray.getJSONObject(i));
                } catch (JSONException unused) {
                    c3956frM4860a = null;
                }
                if (c3956frM4860a != null) {
                    arrayList.add(c3956frM4860a);
                }
            }
            return arrayList;
        } catch (JSONException unused2) {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3956fr m4860a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            String strOptString = jSONObject.optString("a");
            String strOptString2 = jSONObject.optString("b");
            String strOptString3 = jSONObject.optString("c");
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("d");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(jSONArrayOptJSONArray.getString(i));
            }
            return new C3956fr.a(strOptString, strOptString2, strOptString).m4519a(strOptString3).m4520a((String[]) arrayList.toArray(new String[0])).m4521a();
        } catch (Throwable unused) {
            return null;
        }
    }
}
