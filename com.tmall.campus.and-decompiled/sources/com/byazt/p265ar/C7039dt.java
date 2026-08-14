package com.byazt.p265ar;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ar.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1994, 71})
public class C7039dt {

    /* JADX INFO: renamed from: a */
    public String f28572a;

    /* JADX INFO: renamed from: dt */
    public String f28573dt;

    /* JADX INFO: renamed from: t */
    public String f28574t;

    /* JADX INFO: renamed from: vf */
    public List<vf> f28575vf;

    /* JADX INFO: renamed from: com.byazt.ar.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1994, 111})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public JSONObject f28576a;

        /* JADX INFO: renamed from: vf */
        public int f28577vf;
    }

    /* JADX INFO: renamed from: vf */
    public static C7039dt m27090vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7039dt c7039dt = new C7039dt();
        String strOptString = jSONObject.optString("custom_components");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(strOptString);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    vf vfVar = new vf();
                    vfVar.f28577vf = jSONObjectOptJSONObject.optInt("id");
                    vfVar.f28576a = new JSONObject(jSONObjectOptJSONObject.optString("componentLayout"));
                    arrayList.add(vfVar);
                }
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        c7039dt.f28575vf = arrayList;
        c7039dt.f28572a = jSONObject.optString("diff_data");
        c7039dt.f28574t = jSONObject.optString("style_diff");
        c7039dt.f28573dt = jSONObject.optString("tag_diff");
        return c7039dt;
    }
}
