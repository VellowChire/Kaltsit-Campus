package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.StrategyFilterModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.unite.UniteControlModel;

/* JADX INFO: renamed from: com.beizi.fusion.mo */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6403mo {

    /* JADX INFO: renamed from: c */
    private final Context f25314c;

    /* JADX INFO: renamed from: d */
    private long f25315d;

    /* JADX INFO: renamed from: a */
    private final String f25312a = "asnp_ad_%s_common";

    /* JADX INFO: renamed from: b */
    private final String f25313b = "%s_unite";

    /* JADX INFO: renamed from: e */
    private final String f25316e = AbstractC6379m0.m22877a();

    public C6403mo(Context context) {
        this.f25314c = context;
    }

    /* JADX INFO: renamed from: a */
    public boolean m23140a(StrategyFilterModel strategyFilterModel) {
        UniteControlModel uniteControlModel = strategyFilterModel.getUniteControlModel();
        if (uniteControlModel != null) {
            int random = uniteControlModel.getRandom();
            long duration = uniteControlModel.getDuration();
            long jM23138a = m23138a();
            long jCurrentTimeMillis = System.currentTimeMillis() - jM23138a;
            if (jM23138a > 0 && duration > 0 && jCurrentTimeMillis < duration && random < this.f25315d && random != 100) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m23141b(long j) {
        this.f25315d = j;
    }

    /* JADX INFO: renamed from: a */
    public void m23139a(long j) {
        AbstractC6479p0.m23561b(this.f25314c, String.format("asnp_ad_%s_common", this.f25316e), String.format("%s_unite", this.f25316e), j);
    }

    /* JADX INFO: renamed from: a */
    private long m23138a() {
        return AbstractC6479p0.m23553a(this.f25314c, String.format("asnp_ad_%s_common", this.f25316e), String.format("%s_unite", this.f25316e), 0L);
    }
}
