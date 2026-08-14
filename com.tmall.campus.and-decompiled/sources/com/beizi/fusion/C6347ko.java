package com.beizi.fusion;

import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.StrategyFilterModel;

/* JADX INFO: renamed from: com.beizi.fusion.ko */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6347ko {

    /* JADX INFO: renamed from: a */
    private long f24901a = 0;

    /* JADX INFO: renamed from: a */
    public void m22617a(long j) {
        this.f24901a = j;
    }

    /* JADX INFO: renamed from: a */
    public boolean m22618a(StrategyFilterModel strategyFilterModel) {
        return strategyFilterModel != null && ((long) strategyFilterModel.getMinTime()) > 0 && this.f24901a <= ((long) strategyFilterModel.getMinTime());
    }
}
