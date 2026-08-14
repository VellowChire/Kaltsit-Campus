package com.byazt.p271az;

import com.anythink.core.common.p119f.C4576a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.gt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 2356})
public class C7080gt {

    /* JADX INFO: renamed from: a */
    public String f29095a;

    /* JADX INFO: renamed from: dt */
    public String f29096dt;

    /* JADX INFO: renamed from: i */
    public JSONObject f29097i;

    /* JADX INFO: renamed from: mj */
    public String f29098mj;

    /* JADX INFO: renamed from: t */
    public String f29099t;

    /* JADX INFO: renamed from: vf */
    public String f29100vf;

    /* JADX INFO: renamed from: w */
    public int f29101w;

    /* JADX INFO: renamed from: y */
    public String f29102y;

    /* JADX INFO: renamed from: vf */
    public String m27997vf() {
        return this.f29100vf;
    }

    /* JADX INFO: renamed from: a */
    public String m27991a() {
        return this.f29095a;
    }

    /* JADX INFO: renamed from: t */
    public String m27996t() {
        return this.f29099t;
    }

    /* JADX INFO: renamed from: dt */
    public String m27992dt() {
        return this.f29096dt;
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m27994i() {
        return this.f29097i;
    }

    /* JADX INFO: renamed from: w */
    public String m27998w() {
        return this.f29098mj;
    }

    /* JADX INFO: renamed from: mj */
    public int m27995mj() {
        return this.f29101w;
    }

    /* JADX INFO: renamed from: y */
    public String m27999y() {
        return this.f29102y;
    }

    /* JADX INFO: renamed from: vf */
    public static C7080gt m27990vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7080gt c7080gt = new C7080gt();
        c7080gt.f29100vf = jSONObject.optString("id");
        c7080gt.f29096dt = jSONObject.optString("data");
        c7080gt.f29099t = jSONObject.optString("url");
        c7080gt.f29095a = jSONObject.optString("md5");
        c7080gt.f29098mj = jSONObject.optString("express_gesture_priority");
        c7080gt.f29101w = jSONObject.optInt("material_type");
        c7080gt.f29097i = jSONObject.optJSONObject("custom_components");
        c7080gt.f29102y = jSONObject.optString(C4576a.a.f12003o);
        return c7080gt;
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m27993g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f29100vf);
            jSONObject.put("md5", this.f29095a);
            jSONObject.put("url", this.f29099t);
            jSONObject.put("data", this.f29096dt);
            jSONObject.put("material_type", this.f29101w);
            jSONObject.put("custom_components", this.f29097i);
            jSONObject.put("express_gesture_priority", this.f29098mj);
            jSONObject.put(C4576a.a.f12003o, this.f29102y);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }
}
