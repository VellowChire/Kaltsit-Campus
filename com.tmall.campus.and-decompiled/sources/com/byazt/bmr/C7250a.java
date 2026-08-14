package com.byazt.bmr;

import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bmr.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 503, 63})
public class C7250a {

    /* JADX INFO: renamed from: a */
    public int f30435a;

    /* JADX INFO: renamed from: dt */
    public float f30436dt;

    /* JADX INFO: renamed from: i */
    public float f30437i;

    /* JADX INFO: renamed from: t */
    public long f30438t;

    /* JADX INFO: renamed from: vf */
    public int f30439vf;

    public C7250a(JSONObject jSONObject) {
        this.f30439vf = 0;
        this.f30435a = 0;
        this.f30438t = 0L;
        this.f30436dt = 0.1f;
        this.f30437i = 0.1f;
        if (jSONObject == null) {
            return;
        }
        this.f30439vf = jSONObject.optInt("time");
        this.f30435a = jSONObject.optInt("type");
        this.f30438t = jSONObject.optLong("duration");
        this.f30436dt = (float) jSONObject.optDouble("intensity");
        this.f30437i = (float) jSONObject.optDouble("density");
        if (this.f30435a == 1 || this.f30438t < 100) {
            m29977vf(100L);
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m29976vf() {
        return this.f30439vf;
    }

    public int getType() {
        return this.f30435a;
    }

    /* JADX INFO: renamed from: a */
    public long m29973a() {
        return this.f30438t;
    }

    /* JADX INFO: renamed from: vf */
    public void m29977vf(long j) {
        this.f30438t = j;
    }

    /* JADX INFO: renamed from: t */
    public float m29975t() {
        return this.f30436dt;
    }

    /* JADX INFO: renamed from: dt */
    public float m29974dt() {
        return this.f30437i;
    }
}
