package com.byazt.p271az;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 71})
public class C7071dt {

    /* JADX INFO: renamed from: a */
    public String f28911a;

    /* JADX INFO: renamed from: dt */
    public List<vf> f28912dt;

    /* JADX INFO: renamed from: fo */
    public String f28913fo;

    /* JADX INFO: renamed from: g */
    public String f28914g;

    /* JADX INFO: renamed from: i */
    public String f28915i;

    /* JADX INFO: renamed from: ju */
    public JSONObject f28916ju;

    /* JADX INFO: renamed from: l */
    public String f28917l;

    /* JADX INFO: renamed from: mj */
    public String f28918mj;

    /* JADX INFO: renamed from: t */
    public String f28919t;

    /* JADX INFO: renamed from: vf */
    public String f28920vf;

    /* JADX INFO: renamed from: w */
    public String f28921w;

    /* JADX INFO: renamed from: y */
    public float f28922y;

    /* JADX INFO: renamed from: z */
    public JSONArray f28923z;

    public C7071dt(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("package");
            this.f28920vf = jSONObjectOptJSONObject.optString("app_name");
            this.f28911a = jSONObjectOptJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME);
            this.f28919t = jSONObjectOptJSONObject.optString("developer_name");
            this.f28912dt = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("permissions");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.f28912dt.add(new vf(jSONArrayOptJSONArray.optJSONObject(i)));
                }
            }
            this.f28915i = jSONObjectOptJSONObject.optString("policy_url");
            String strOptString = jSONObjectOptJSONObject.optString("package");
            this.f28921w = strOptString;
            if (TextUtils.isEmpty(strOptString)) {
                this.f28921w = jSONObjectOptJSONObject.optString("package_name");
            }
            this.f28918mj = jSONObjectOptJSONObject.optString(C4582g.a.f12064p);
            this.f28914g = jSONObjectOptJSONObject.optString("desc_url");
            this.f28913fo = jSONObjectOptJSONObject.optString("reg_number");
            this.f28917l = jSONObjectOptJSONObject.optString("reg_url");
            this.f28916ju = jSONObjectOptJSONObject.optJSONObject("reg_info");
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m27774vf() {
        return this.f28920vf;
    }

    /* JADX INFO: renamed from: a */
    public String m27769a() {
        return this.f28911a;
    }

    /* JADX INFO: renamed from: t */
    public String m27773t() {
        return this.f28919t;
    }

    /* JADX INFO: renamed from: dt */
    public String m27770dt() {
        return this.f28918mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m27775vf(float f) {
        this.f28922y = f;
    }

    /* JADX INFO: renamed from: vf */
    public void m27776vf(JSONArray jSONArray) {
        this.f28923z = jSONArray;
    }

    /* JADX INFO: renamed from: i */
    public String m27771i() {
        return this.f28914g;
    }

    /* JADX INFO: renamed from: w */
    public String m27777w() {
        return this.f28917l;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m27772mj() {
        List<vf> list;
        return (TextUtils.isEmpty(this.f28920vf) || TextUtils.isEmpty(this.f28911a) || TextUtils.isEmpty(m27773t()) || (list = this.f28912dt) == null || list.size() == 0 || TextUtils.isEmpty(this.f28915i) || TextUtils.isEmpty(this.f28914g)) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    public String m27778y() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_name", this.f28920vf);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        try {
            jSONObject.put("app_version", this.f28911a);
        } catch (JSONException e2) {
            C8826qa.m41139vf(e2);
        }
        try {
            jSONObject.put("developer_name", this.f28919t);
        } catch (JSONException e3) {
            C8826qa.m41139vf(e3);
        }
        try {
            jSONObject.put("package_name", this.f28921w);
        } catch (JSONException e4) {
            C8826qa.m41139vf(e4);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<vf> it = this.f28912dt.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m27779vf());
        }
        try {
            jSONObject.put("permissions", jSONArray);
        } catch (JSONException e5) {
            C8826qa.m41139vf(e5);
        }
        try {
            jSONObject.put("privacy_policy_url", this.f28915i);
        } catch (JSONException e6) {
            C8826qa.m41139vf(e6);
        }
        try {
            jSONObject.put("score", this.f28922y);
        } catch (JSONException e7) {
            C8826qa.m41139vf(e7);
        }
        try {
            jSONObject.put("creative_tags", this.f28923z);
        } catch (JSONException e8) {
            C8826qa.m41139vf(e8);
        }
        try {
            jSONObject.put("desc_url", this.f28914g);
        } catch (JSONException e9) {
            C8826qa.m41139vf(e9);
        }
        try {
            jSONObject.put("reg_number", this.f28913fo);
        } catch (JSONException e10) {
            C8826qa.m41139vf(e10);
        }
        try {
            jSONObject.put(C4582g.a.f12064p, this.f28918mj);
        } catch (JSONException e11) {
            C8826qa.m41139vf(e11);
        }
        try {
            jSONObject.put("reg_url", this.f28917l);
        } catch (JSONException e12) {
            C8826qa.m41139vf(e12);
        }
        try {
            jSONObject.put("reg_info", this.f28916ju);
        } catch (JSONException e13) {
            C8826qa.m41139vf(e13);
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: com.byazt.az.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 111})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final String f28924a;

        /* JADX INFO: renamed from: vf */
        public final String f28925vf;

        public vf(JSONObject jSONObject) {
            this.f28925vf = jSONObject.optString("permission_name");
            this.f28924a = jSONObject.optString("permission_desc");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public JSONObject m27779vf() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("permission_desc", this.f28924a);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            try {
                jSONObject.put("permission_name", this.f28925vf);
            } catch (JSONException e2) {
                C8826qa.m41139vf(e2);
            }
            return jSONObject;
        }
    }
}
