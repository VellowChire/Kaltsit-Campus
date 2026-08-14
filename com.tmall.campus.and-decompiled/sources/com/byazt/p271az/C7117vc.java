package com.byazt.p271az;

import com.byazt.p326dk.C7521vf;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.vc */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 1778})
public class C7117vc {

    /* JADX INFO: renamed from: a */
    public int f29620a;

    /* JADX INFO: renamed from: dt */
    public String f29621dt;

    /* JADX INFO: renamed from: i */
    public boolean f29622i;

    /* JADX INFO: renamed from: t */
    public String f29623t;

    /* JADX INFO: renamed from: vf */
    public JSONObject f29624vf;

    public C7117vc(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f29624vf = jSONObject;
            this.f29620a = jSONObject.optInt("dialog_type");
            this.f29623t = jSONObject.optString("template_url");
            this.f29621dt = jSONObject.optString("template_md5");
        }
        C7521vf c7521vf = new C7521vf();
        c7521vf.m32184a(m28909i());
        c7521vf.m32187t(m28908dt());
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m28911vf() {
        return this.f29624vf;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m28907a() {
        return this.f29624vf;
    }

    /* JADX INFO: renamed from: t */
    public int m28910t() {
        return this.f29620a;
    }

    /* JADX INFO: renamed from: dt */
    public String m28908dt() {
        return this.f29623t;
    }

    /* JADX INFO: renamed from: i */
    public String m28909i() {
        return this.f29621dt;
    }

    /* JADX INFO: renamed from: w */
    public boolean m28913w() {
        return this.f29622i;
    }

    /* JADX INFO: renamed from: vf */
    public void m28912vf(boolean z) {
        this.f29622i = z;
    }
}
