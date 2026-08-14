package com.bytedance.sdk.openadsdk.mediation;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.AdSlot;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 1339})
public class MediationPreloadRequestInfo implements IMediationPreloadRequestInfo {

    /* JADX INFO: renamed from: a */
    private AdSlot f52268a;

    /* JADX INFO: renamed from: t */
    private List<String> f52269t;

    /* JADX INFO: renamed from: vf */
    private int f52270vf;

    public MediationPreloadRequestInfo(int i, AdSlot adSlot, List<String> list) {
        this.f52270vf = i;
        this.f52268a = adSlot;
        this.f52269t = list;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.IMediationPreloadRequestInfo
    public int getAdType() {
        return this.f52270vf;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.IMediationPreloadRequestInfo
    public AdSlot getAdSlot() {
        return this.f52268a;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.IMediationPreloadRequestInfo
    public List<String> getPrimeRitList() {
        return this.f52269t;
    }
}
