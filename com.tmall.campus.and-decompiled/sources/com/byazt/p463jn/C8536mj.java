package com.byazt.p463jn;

import android.content.Context;
import com.byazt.p291bw.C7303vf;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.jn.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 76, 120})
public class C8536mj extends AbstractC8530a {
    public static final String TAG = "PangleInterstitialAdapter";
    public static final String VERSION_00 = "0.0";

    public C8536mj(InterfaceC8867a interfaceC8867a) {
        super(interfaceC8867a);
    }

    @Override // com.byazt.p332dr.AbstractC7546a
    public void startLoad(Context context, C9885a c9885a, C10105a c10105a, Map<String, Object> map) {
        notifyLoadFail(new C7303vf(81004, C7303vf.m30599vf(81004)));
    }
}
