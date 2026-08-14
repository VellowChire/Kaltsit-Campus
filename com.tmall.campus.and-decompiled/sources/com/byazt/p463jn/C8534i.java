package com.byazt.p463jn;

import android.content.Context;
import com.byazt.p284bn.C7253a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p575oy.C9404mg;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.jn.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 76, 73})
public class C8534i extends AbstractC8530a {

    /* JADX INFO: renamed from: a */
    public C10105a f37581a;

    /* JADX INFO: renamed from: t */
    public C9885a f37582t;

    public C8534i(InterfaceC8867a interfaceC8867a) {
        super(interfaceC8867a);
    }

    @Override // com.byazt.p332dr.AbstractC7546a
    public void startLoad(Context context, C9885a c9885a, C10105a c10105a, Map<String, Object> map) {
        C9404mg pluginCSJLoader;
        this.f37582t = c9885a;
        this.f37581a = c10105a;
        if (c10105a == null) {
            notifyLoadFail(new C7303vf("load ad fail adSlot is null"));
            return;
        }
        if (map == null || (pluginCSJLoader = getPluginCSJLoader(context.getApplicationContext())) == null) {
            return;
        }
        C7762a.vf vfVarM30004vf = C7253a.m30004vf(this.f37581a, this.f37582t, false);
        int iMo49179cp = this.f37581a.mo49179cp();
        int iMo49210p = this.f37581a.mo49210p();
        if (iMo49179cp > 0 && iMo49210p > 0) {
            vfVarM30004vf.m34135vf(iMo49179cp).m34119a(iMo49210p);
        }
        Object obj = map.get("tt_ad_origin_type");
        if (obj != null) {
            int iIntValue = ((Integer) obj).intValue();
            if (iIntValue == 1) {
                m39176vf(pluginCSJLoader, vfVarM30004vf);
                return;
            } else if (iIntValue == 2) {
                m39175a(pluginCSJLoader, vfVarM30004vf);
                return;
            } else {
                notifyLoadFail(new C7303vf("渲染类型错误"));
                return;
            }
        }
        notifyLoadFail(new C7303vf("渲染类型错误"));
    }

    /* JADX INFO: renamed from: vf */
    private void m39176vf(C9404mg c9404mg, C7762a.vf vfVar) {
        if (this.f37581a.mo49191h() > 0.0f) {
            vfVar.m34134vf(this.f37581a.mo49197ju()).m34118a(this.f37581a.mo49191h());
        } else {
            vfVar.m34134vf(this.f37581a.mo49197ju()).m34118a(0.0f);
        }
        new C8531dt().m39117vf(this.f37582t.mo47786vf(), c9404mg, vfVar.m34141vf(), this);
    }

    /* JADX INFO: renamed from: a */
    private void m39175a(C9404mg c9404mg, C7762a.vf vfVar) {
        new C8537t().m39223vf(this.f37582t.mo47786vf(), c9404mg, vfVar.m34141vf(), this);
    }
}
