package com.tmall.campus.launcher.mtop;

import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.utils.AppInfo;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopUnitStrategy;

/* JADX INFO: loaded from: classes7.dex */
public class CashierRequestRedirect {
    public static boolean useTaobaoRequest = true;

    public static void process(MtopContext mtopContext) {
        if (mtopContext.mtopRequest.getApiName().startsWith("mtop.cashierplatform")) {
            if (useTaobaoRequest) {
                mtopContext.mtopInstance = Mtop.getInstance("taobao");
            } else {
                mtopContext.mtopBuilder.setCustomDomain(getCashierDomain());
            }
        }
    }

    public static String getCashierDomain() {
        if (AppInfo.INSTANCE.getEnv() == 0) {
            return ConfigUtils.readStringConfig("mtop_campus_domain", MtopUnitStrategy.CENTER_ONLINE_DOMAIN);
        }
        return ConfigUtils.readStringConfig("mtop_campus_domain_pre", MtopUnitStrategy.CENTER_PRE_DOMAIN);
    }

    public static void redirectToTaoBao(boolean z) {
        useTaobaoRequest = z;
    }
}
