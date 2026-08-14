package com.byazt.p463jn;

import android.content.Context;
import com.byazt.p284bn.C7253a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p483kk.C8651a;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p575oy.C9404mg;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.jn.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 76, 88})
public class C8532fo extends AbstractC8530a {

    /* JADX INFO: renamed from: a */
    public C10105a f37568a;

    /* JADX INFO: renamed from: t */
    public C9885a f37569t;

    public C8532fo(InterfaceC8867a interfaceC8867a) {
        super(interfaceC8867a);
    }

    @Override // com.byazt.p332dr.AbstractC7546a
    public void startLoad(Context context, C9885a c9885a, C10105a c10105a, Map<String, Object> map) {
        C9404mg pluginCSJLoader;
        this.f37568a = c10105a;
        this.f37569t = c9885a;
        if (c10105a == null) {
            notifyLoadFail(new C7303vf("load ad fail adSlot is null"));
            return;
        }
        if (map == null || (pluginCSJLoader = getPluginCSJLoader(context.getApplicationContext())) == null) {
            return;
        }
        C7762a.vf vfVarM30004vf = C7253a.m30004vf(this.f37568a, this.f37569t, false);
        int iMo49179cp = this.f37568a.mo49179cp();
        int iMo49210p = this.f37568a.mo49210p();
        if (iMo49179cp > 0 && iMo49210p > 0) {
            vfVarM30004vf.m34135vf(iMo49179cp).m34119a(iMo49210p);
        }
        Object obj = map.get("tt_ad_origin_type");
        if (obj != null) {
            int iIntValue = ((Integer) obj).intValue();
            if (iIntValue == 1) {
                m39150vf(pluginCSJLoader, vfVarM30004vf);
            } else if (iIntValue == 2) {
                m39149a(pluginCSJLoader, vfVarM30004vf);
            } else if (iIntValue == 3) {
                notifyLoadFail(new C7303vf("渲染类型错误"));
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m39150vf(C9404mg c9404mg, C7762a.vf vfVar) {
        if (this.f37568a.mo49191h() > 0.0f) {
            vfVar.m34134vf(this.f37568a.mo49197ju()).m34118a(this.f37568a.mo49191h());
        } else {
            vfVar.m34134vf(this.f37568a.mo49197ju()).m34118a(0.0f);
        }
        new C8533g().m39152vf(this.f37569t.mo47786vf(), c9404mg, vfVar.m34141vf(), this);
    }

    /* JADX INFO: renamed from: a */
    private void m39149a(C9404mg c9404mg, C7762a.vf vfVar) {
        C8651a.m40000a(MediationConstant.TAG, "PangleNativeLoader_loadNativeAd_renderControl:" + this.f37568a.mo49200lg());
        vfVar.m34133t(this.f37568a.mo49200lg());
        new C8540y().m39313vf(this.f37569t.mo47786vf(), c9404mg, vfVar.m34141vf(), this);
    }
}
