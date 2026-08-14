package com.byazt.p559ob;

import com.anythink.core.common.p119f.C4576a;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ob.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 103, 15})
public class C9273t {
    /* JADX INFO: renamed from: vf */
    public static void m43812vf(AbstractC10288t abstractC10288t, C10105a c10105a, Map<String, Object> map) {
        if (C8155a.m36855a().m41542yq()) {
            String strMo49178c = c10105a != null ? c10105a.mo49178c() : null;
            C9270a c9270aM41485if = C8155a.m36855a().m41485if();
            if (c9270aM41485if != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("lt_days", Integer.valueOf(c9270aM41485if.m43804vf()));
                    jSONObject.putOpt(C4576a.a.f12003o, c9270aM41485if.m43802t(strMo49178c));
                } catch (Exception e) {
                    C8651a.m40003dt("AdLoadEventManager", "put 元素 异常：" + e.getMessage());
                }
                try {
                    jSONObject.putOpt("score", Float.valueOf(C8157vf.m36867l().m36912vf(strMo49178c)));
                } catch (Exception e2) {
                    C8651a.m40003dt("AdLoadEventManager", "put 元素异常：" + e2.getMessage());
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt("dis_c", Integer.valueOf(C9274vf.m43814a(strMo49178c)));
                    jSONObject2.putOpt("ins_d", Integer.valueOf(C9274vf.m43819i()));
                    jSONObject2.putOpt("act_d", Integer.valueOf(C9274vf.m43813a()));
                    jSONObject2.putOpt("act_times", Integer.valueOf(C9274vf.m43816dt()));
                    jSONObject.putOpt("active_target", jSONObject2);
                } catch (Exception e3) {
                    C8651a.m40003dt("AdLoadEventManager", "put 元素异常：" + e3.getMessage());
                }
                if (c10105a != null && c10105a.mo49233xj() != null) {
                    Map<String, Object> mapMo49233xj = c10105a.mo49233xj();
                    if (mapMo49233xj.containsKey(MediationConstant.KEY_USE_POLICY)) {
                        try {
                            jSONObject.putOpt("user_enter", mapMo49233xj.get(MediationConstant.KEY_USE_POLICY));
                        } catch (Exception e4) {
                            C8651a.m40003dt("AdLoadEventManager", "put 元素异常：" + e4.getMessage());
                        }
                    }
                }
                map.put("dynamic_policy", jSONObject);
            }
        }
    }
}
