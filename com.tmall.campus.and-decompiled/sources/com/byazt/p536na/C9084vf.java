package com.byazt.p536na;

import com.byazt.p479kg.C8607vf;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9552ju;
import com.byazt.p656sl.C9946a;
import com.byazt.p656sl.C9948vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.na.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 465, 16})
public class C9084vf extends AbstractC9079a {

    /* JADX INFO: renamed from: a */
    public long f40263a;

    public C9084vf(C9080dt c9080dt) {
        super(c9080dt);
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: vf */
    public long mo42567vf() {
        long jM31091jq = this.f40228vf.m42583t().m31091jq();
        if (jM31091jq < 600000) {
            jM31091jq = 600000;
        }
        return this.f40263a + jM31091jq;
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: a */
    public long[] mo42562a() {
        return C9081i.f40246t;
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: t */
    public boolean mo42566t() throws JSONException {
        JSONObject jSONObjectM31064vf = this.f40228vf.m42579dt().m31064vf();
        if (this.f40228vf.m42579dt().m31060l() == 0 || jSONObjectM31064vf == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ProtocolConst.VAL_POSITION_HEADER, this.f40228vf.m42579dt().m31064vf());
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put("_gen_time", jCurrentTimeMillis);
        JSONObject jSONObjectM48025t = C9948vf.m48025t(C9948vf.m48031vf(C9946a.m48017vf(this.f40228vf.getContext(), this.f40228vf.m42579dt().m31064vf(), this.f40228vf.m42582mj().m45836dt(), true, C8607vf.m39832dt()), C9948vf.f44803t), jSONObject);
        if (jSONObjectM48025t == null) {
            return false;
        }
        C8607vf.m39838l().mo39826a(!C9552ju.m45815vf(C8607vf.m39852w(), jSONObjectM48025t), jSONObjectM48025t);
        if (C9549fo.f42876a) {
            C9549fo.m45787vf("getAbConfig ".concat(String.valueOf(jSONObjectM48025t)), null);
        }
        this.f40228vf.m42579dt().m31066vf(jSONObjectM48025t);
        this.f40263a = jCurrentTimeMillis;
        return true;
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: dt */
    public String mo42563dt() {
        return "ab";
    }
}
