package com.byazt.p314cw;

import com.byazt.p425hx.C8187vf;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cw.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 56, 88})
public class C7437fo implements InterfaceC7438g {
    @Override // com.byazt.p314cw.InterfaceC7438g
    /* JADX INFO: renamed from: vf */
    public boolean mo31361vf(C8782a c8782a, int i, InterfaceC7445y interfaceC7445y) {
        if (c8782a == null || !m31359a(c8782a.mo40693tn())) {
            return false;
        }
        if (System.currentTimeMillis() - c8782a.m40799em() > m31360vf(c8782a.mo40693tn())) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", "mistake_click");
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C8962vf.m41961vf().m41983vf("pause_optimise", jSONObject, c8782a);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private long m31360vf(int i) {
        return C8187vf.m37102vf(i).m37116vf("pause_optimise_mistake_click_interval", 300);
    }

    /* JADX INFO: renamed from: a */
    private boolean m31359a(int i) {
        return C8187vf.m37102vf(i).m37116vf("pause_optimise_mistake_click_interval_switch", 0) == 1;
    }
}
