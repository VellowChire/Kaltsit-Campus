package com.byazt.p536na;

import com.byazt.p479kg.C8607vf;
import com.byazt.p600qa.C9552ju;
import com.byazt.p656sl.C9946a;
import com.byazt.p656sl.C9948vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.na.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 465, 15})
public class C9083t extends AbstractC9079a {
    public C9083t(C9080dt c9080dt) {
        super(c9080dt);
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: vf */
    public long mo42567vf() {
        return this.f40228vf.m42583t().m31120y() + 21600000;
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
        if (this.f40228vf.m42579dt().m31060l() == 0 || jSONObjectM31064vf == null || this.f40228vf.m42583t().m31120y() + 21600000 > System.currentTimeMillis()) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put(ProtocolConst.VAL_POSITION_HEADER, jSONObjectM31064vf);
        jSONObject.put("_gen_time", System.currentTimeMillis());
        JSONObject jSONObjectM48023a = C9948vf.m48023a(C9948vf.m48031vf(C9946a.m48017vf(this.f40228vf.getContext(), this.f40228vf.m42579dt().m31064vf(), this.f40228vf.m42582mj().m45837t(), true, C8607vf.m39832dt()), C9948vf.f44803t), jSONObject);
        C8607vf.m39838l().mo39829vf(!C9552ju.m45815vf(jSONObjectM48023a, this.f40228vf.m42583t().m31098mj()), jSONObjectM48023a);
        if (jSONObjectM48023a == null) {
            return false;
        }
        this.f40228vf.m42583t().m31115vf(jSONObjectM48023a);
        return true;
    }

    @Override // com.byazt.p536na.AbstractC9079a
    /* JADX INFO: renamed from: dt */
    public String mo42563dt() {
        return "c";
    }
}
