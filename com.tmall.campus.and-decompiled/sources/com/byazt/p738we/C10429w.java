package com.byazt.p738we;

import android.util.Pair;
import com.byazt.p291bw.C7303vf;
import com.byazt.p300cg.C7341a;
import com.byazt.p300cg.C7342t;
import com.byazt.p300cg.C7343vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p517md.C8909vf;
import com.byazt.p538nc.C9111g;
import com.byazt.p538nc.C9114ju;
import com.byazt.p622rc.C9709a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p738we.InterfaceC10428vf;
import com.byazt.p791yk.C10923w;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.we.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 692, 80})
public class C10429w implements InterfaceC10428vf {
    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: vf */
    public void mo50914vf(InterfaceC10428vf.vf vfVar) {
        C10127a c10127aMo50934vf = vfVar.mo50934vf();
        String strMo49178c = c10127aMo50934vf.m49378p().mo49178c();
        if (C8909vf.m41608vf().m41609a()) {
            C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(strMo49178c) + "请求过于频繁，触发了熔断机制");
            m50937vf(c10127aMo50934vf, 840043);
            c10127aMo50934vf.m49398vf(new C7343vf(840043, C7303vf.m30599vf(840043)));
            return;
        }
        C9709a c9709aM49381qa = c10127aMo50934vf.m49381qa();
        if (c9709aM49381qa != null && c9709aM49381qa.m46612ju()) {
            if (!C9114ju.m42779vf().m42798y(String.valueOf(strMo49178c))) {
                C8651a.m40000a("TMe", "广告位 请求触发次数拦截............");
                Pair<String, String> pairM42797w = C9114ju.m42779vf().m42797w(strMo49178c);
                C7341a c7341a = new C7341a(840041, C7303vf.m30599vf(840041), pairM42797w != null ? (String) pairM42797w.second : "", pairM42797w != null ? (String) pairM42797w.first : "");
                m50937vf(c10127aMo50934vf, c7341a.f30746vf);
                c10127aMo50934vf.m49398vf(c7341a);
                return;
            }
            if (!C9114ju.m42779vf().m42792t(String.valueOf(strMo49178c)) && !c10127aMo50934vf.m49408ww()) {
                C8651a.m40000a("TMe", "广告位 请求触发时间间隔拦截............");
                C9111g c9111gM42790i = C9114ju.m42779vf().m42790i(String.valueOf(strMo49178c));
                String strM30599vf = C7303vf.m30599vf(840042);
                StringBuilder sb = new StringBuilder();
                sb.append(C9114ju.m42779vf().m42793vf(strMo49178c));
                C7342t c7342t = new C7342t(840042, strM30599vf, sb.toString(), c9111gM42790i != null ? c9111gM42790i.m42758fo() : "");
                m50937vf(c10127aMo50934vf, c7342t.f30746vf);
                c10127aMo50934vf.m49398vf(c7342t);
                return;
            }
        }
        vfVar.mo50935vf(vfVar.mo50934vf());
    }

    /* JADX INFO: renamed from: vf */
    private void m50937vf(C10127a c10127a, int i) {
        C10923w.m53313vf(c10127a.m49378p(), (String) null, !c10127a.m49408ww(), c10127a.m49352ab().f43696vf, i, (Map<String, Object>) null);
    }

    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: a */
    public void mo50904a(InterfaceC10428vf.vf vfVar) {
        vfVar.mo50936vf((String) null);
    }
}
