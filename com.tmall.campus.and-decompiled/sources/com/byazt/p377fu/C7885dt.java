package com.byazt.p377fu;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p568on.C9322t;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fu.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 493, 71})
public class C7885dt {

    /* JADX INFO: renamed from: a */
    public String f33767a;

    /* JADX INFO: renamed from: dt */
    public C9322t f33768dt;

    /* JADX INFO: renamed from: t */
    public String f33769t;

    /* JADX INFO: renamed from: vf */
    public boolean f33770vf;

    /* JADX INFO: renamed from: vf */
    public static C7885dt m34863vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return m34864vf(new JSONObject(str));
        } catch (JSONException e) {
            C8826qa.m41121a("OncallUploadConfig", "parse failed:".concat(String.valueOf(e)));
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7885dt m34864vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7885dt c7885dt = new C7885dt();
        c7885dt.f33770vf = jSONObject.optBoolean("enable");
        c7885dt.f33767a = jSONObject.optString("upload_api");
        c7885dt.f33769t = jSONObject.optString("alert_text");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("filter_word");
        if (jSONObjectOptJSONObject != null) {
            C9322t fromJson = C9322t.parseFromJson(jSONObjectOptJSONObject);
            if (fromJson != null) {
                if (TextUtils.isEmpty(fromJson.getId())) {
                    fromJson.setId("99:1");
                }
                if (TextUtils.isEmpty(fromJson.getName())) {
                    fromJson.setName("素材反馈");
                }
                fromJson.setNewUi(false);
            }
            c7885dt.f33768dt = fromJson;
        }
        return c7885dt;
    }

    /* JADX INFO: renamed from: vf */
    public static C9322t m34865vf() {
        C7885dt c7885dtM52268fy = C9390c.m44357a().m52268fy();
        if (c7885dtM52268fy == null || TextUtils.isEmpty(c7885dtM52268fy.f33767a)) {
            return null;
        }
        if (C9390c.m44357a().m52231ci()) {
            C9322t c9322t = new C9322t();
            c9322t.setId("99:1");
            c9322t.setNewUi(true);
            c9322t.setName("其他问题");
            return c9322t;
        }
        return c7885dtM52268fy.m34868i();
    }

    /* JADX INFO: renamed from: a */
    public boolean m34866a() {
        return this.f33770vf;
    }

    /* JADX INFO: renamed from: t */
    public String m34869t() {
        return this.f33767a;
    }

    /* JADX INFO: renamed from: dt */
    public String m34867dt() {
        return this.f33769t;
    }

    /* JADX INFO: renamed from: i */
    public C9322t m34868i() {
        return this.f33768dt;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("enable", Boolean.valueOf(this.f33770vf));
            jSONObject.putOpt("upload_api", this.f33767a);
            jSONObject.putOpt("alert_text", this.f33769t);
            C9322t c9322t = this.f33768dt;
            if (c9322t != null) {
                jSONObject.putOpt("filter_word", c9322t.toJson());
            }
        } catch (JSONException e) {
            C8826qa.m41123a("OncallUploadConfig", e);
        }
        return jSONObject.toString();
    }
}
