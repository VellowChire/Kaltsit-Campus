package com.byazt.p271az;

import com.anythink.core.common.p119f.C4592q;
import com.byazt.p271az.C7125y;
import com.byazt.p364fe.C7762a;
import com.byazt.p417hp.AbstractC8146vf;
import com.byazt.p417hp.C8145t;
import com.byazt.p445ir.C8395a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.bp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 129})
public class C7062bp {

    /* JADX INFO: renamed from: a */
    public int f28812a;

    /* JADX INFO: renamed from: dt */
    public int f28813dt;

    /* JADX INFO: renamed from: fo */
    public int f28814fo = 0;

    /* JADX INFO: renamed from: g */
    public int f28815g;

    /* JADX INFO: renamed from: i */
    public int f28816i;

    /* JADX INFO: renamed from: mj */
    public long f28817mj;

    /* JADX INFO: renamed from: t */
    public int f28818t;

    /* JADX INFO: renamed from: vf */
    public C7088k f28819vf;

    /* JADX INFO: renamed from: w */
    public long f28820w;

    /* JADX INFO: renamed from: y */
    public long f28821y;

    public C7062bp(C7088k c7088k) {
        this.f28819vf = c7088k;
    }

    public C7062bp(C7088k c7088k, JSONObject jSONObject) {
        this.f28819vf = c7088k;
        if (jSONObject != null) {
            this.f28812a = jSONObject.optInt("req_type", 0);
            this.f28818t = jSONObject.optInt("load_type", 0);
            this.f28813dt = jSONObject.optInt("bidding_result", 0);
            this.f28816i = jSONObject.optInt("reuse_count", 0);
            this.f28820w = jSONObject.optLong("object_create_time", 0L);
            this.f28817mj = jSONObject.optLong(C4592q.a.f12179i, 0L);
            this.f28821y = jSONObject.optLong("final_ts", 0L);
            this.f28815g = jSONObject.optInt("final_status", 0);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m27618vf(JSONObject jSONObject, boolean z) {
        int iValueOf;
        int iValueOf2;
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("ca_send_ts", this.f28819vf.m28181ed());
            jSONObject.put("ca_bid_rst", this.f28813dt);
            jSONObject.put("ca_reuse_cnt", this.f28816i);
            jSONObject.put("ca_obj_ts", this.f28820w);
            jSONObject.put("ca_fnl_st", this.f28815g);
            jSONObject.put("ca_rpt_show_cnt", this.f28814fo);
            jSONObject.put("ca_libra_group", C7125y.m29028vf(C11136po.m54586z(this.f28819vf)).m29085ju());
            jSONObject.put("ca_ad_index", this.f28819vf.m28149cj());
            if (z) {
                String str = this.f28819vf.mo28151cp() + this.f28819vf.mo28171dt();
                Integer numRemove = AbstractC8146vf.m36787a().remove(str);
                if (numRemove == null) {
                    iValueOf = 1;
                } else {
                    iValueOf = Integer.valueOf(numRemove.intValue() + 1);
                }
                AbstractC8146vf.m36787a().put(str, iValueOf);
                jSONObject.put("meta_show_count", iValueOf);
                String str2 = C11136po.m54512ju(this.f28819vf) + this.f28819vf.mo28171dt();
                Integer numRemove2 = AbstractC8146vf.m36789t().remove(str2);
                if (numRemove2 == null) {
                    iValueOf2 = 1;
                } else {
                    iValueOf2 = Integer.valueOf(numRemove2.intValue() + 1);
                }
                AbstractC8146vf.m36789t().put(str2, iValueOf2);
                jSONObject.put("meta_origin_show_count", iValueOf2);
                C8145t.m36776vf(this.f28819vf);
                JSONObject jSONObjectM36774vf = C8145t.m36774vf(C11136po.m54586z(this.f28819vf), this.f28819vf.m28184el());
                if (jSONObjectM36774vf != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(jSONObjectM36774vf.toString());
                        int iM54586z = C11136po.m54586z(this.f28819vf);
                        C7125y.t tVarM29028vf = C7125y.m29028vf(iM54586z);
                        C7125y.i iVarM29079cz = tVarM29028vf != null ? tVarM29028vf.m29079cz() : null;
                        if (iVarM29079cz != null && iVarM29079cz.m29054a() && iVarM29079cz.m29071t() > 0) {
                            C7762a c7762aM28208fy = this.f28819vf.m28208fy();
                            long jM38455vf = C8395a.m38450vf().m38455vf(iM54586z, c7762aM28208fy != null ? c7762aM28208fy.mo28810dt() : null);
                            if (jM38455vf > 0) {
                                jSONObject2.put("dynamic_tmax", jM38455vf);
                            }
                            jSONObject2.put("dynamic_tmax_type", iVarM29079cz.m29062i());
                        }
                        jSONObjectM36774vf = jSONObject2;
                    } catch (Throwable unused) {
                    }
                    jSONObject.put("ca_interval_info", jSONObjectM36774vf);
                }
            }
        } catch (JSONException unused2) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m27616vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("req_type", this.f28812a);
            jSONObject.put("load_type", this.f28818t);
            jSONObject.put("bidding_result", this.f28813dt);
            jSONObject.put("reuse_count", this.f28816i);
            jSONObject.put("object_create_time", this.f28820w);
            jSONObject.put(C4592q.a.f12179i, this.f28817mj);
            jSONObject.put("final_ts", this.f28821y);
            jSONObject.put("final_status", this.f28815g);
            jSONObject.put("show_count", this.f28814fo);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public void m27617vf(int i) {
        this.f28812a = i;
    }

    /* JADX INFO: renamed from: a */
    public void m27612a(int i) {
        this.f28818t = i;
        if (i == 2) {
            this.f28816i++;
        }
    }

    /* JADX INFO: renamed from: t */
    public void m27615t(int i) {
        this.f28813dt = i;
    }

    /* JADX INFO: renamed from: a */
    public void m27611a() {
        this.f28820w = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: t */
    public void m27614t() {
        this.f28817mj = System.currentTimeMillis();
        this.f28814fo++;
        m27613dt(1);
    }

    /* JADX INFO: renamed from: dt */
    public void m27613dt(int i) {
        this.f28815g = i;
        this.f28821y = System.currentTimeMillis();
    }
}
