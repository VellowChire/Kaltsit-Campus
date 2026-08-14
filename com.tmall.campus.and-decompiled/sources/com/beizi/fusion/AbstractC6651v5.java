package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.StrategyFilterModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.complain.ComplainModel;

/* JADX INFO: renamed from: com.beizi.fusion.v5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6651v5 {
    /* JADX INFO: renamed from: a */
    public static boolean m24954a(Context context, AbstractC6138da abstractC6138da, StrategyFilterModel strategyFilterModel) {
        if (abstractC6138da != null && strategyFilterModel != null) {
            String strM20687g = abstractC6138da.m20687g();
            if (!TextUtils.isEmpty(strM20687g)) {
                long jM23553a = AbstractC6479p0.m23553a(context, m24951a(AbstractC6379m0.m22877a()), m24952a("c_ts_%s", strM20687g), 0L);
                if (jM23553a != 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - jM23553a;
                    ComplainModel complainModel = strategyFilterModel.getComplainModel();
                    if (complainModel != null && complainModel.getDuration() > jCurrentTimeMillis) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m24953a(Context context, AbstractC6138da abstractC6138da, long j) {
        if (abstractC6138da != null) {
            String strM20687g = abstractC6138da.m20687g();
            if (j != 0) {
                AbstractC6479p0.m23561b(context, m24951a(AbstractC6379m0.m22877a()), m24952a("c_ts_%s", strM20687g), j);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m24951a(String str) {
        return String.format("ansp_complain_%s", str);
    }

    /* JADX INFO: renamed from: a */
    private static String m24952a(String str, String str2) {
        return String.format(str, str2);
    }
}
