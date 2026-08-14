package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.StrategyFilterModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.frequency.StrategyFrequencyModel;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.lo */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6375lo {

    /* JADX INFO: renamed from: a */
    private final Context f25078a;

    /* JADX INFO: renamed from: b */
    private final String f25079b;

    public C6375lo(Context context, String str) {
        this.f25078a = context;
        this.f25079b = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m22872a(StrategyFilterModel strategyFilterModel) {
        List<StrategyFrequencyModel> frequencyModels;
        if (strategyFilterModel == null || (frequencyModels = strategyFilterModel.getFrequencyModels()) == null || frequencyModels.isEmpty()) {
            return false;
        }
        for (StrategyFrequencyModel strategyFrequencyModel : frequencyModels) {
            LinkedList linkedListM23840b = ((C6507q0) C6534r0.m24054a().m25701b(this.f25078a)).m23840b(this.f25079b, strategyFrequencyModel.getEventCode());
            long relativeTime = strategyFrequencyModel.getRelativeTime();
            long[] absoluteTime = strategyFrequencyModel.getAbsoluteTime();
            int count = strategyFrequencyModel.getCount();
            if (linkedListM23840b != null && linkedListM23840b.size() >= count) {
                if (m22869a(relativeTime, linkedListM23840b, count)) {
                    return true;
                }
                return m22871a(absoluteTime, linkedListM23840b);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m22871a(long[] jArr, LinkedList linkedList) {
        return jArr != null && jArr.length > 1 && m22870a(jArr) && ((StrategyEventDBModel) linkedList.getLast()).getEventTime() > jArr[0];
    }

    /* JADX INFO: renamed from: a */
    private boolean m22869a(long j, LinkedList linkedList, int i) {
        return j > 0 && ((StrategyEventDBModel) linkedList.get(linkedList.size() - i)).getEventTime() + j > System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    private boolean m22870a(long[] jArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return jArr[0] <= jCurrentTimeMillis && jCurrentTimeMillis <= jArr[1];
    }
}
