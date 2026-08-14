package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.model.Manager;
import com.beizi.fusion.model.RequestInfo;
import com.beizi.fusion.model.ResponseInfo;

/* JADX INFO: renamed from: com.beizi.fusion.dl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6149dl {
    /* JADX INFO: renamed from: a */
    public static void m20766a(boolean z) {
        try {
            if (z) {
                try {
                    AbstractC6593t3.m24557a(false);
                } catch (Throwable unused) {
                }
                BeiZis.setLimitPersonalAds(false);
                return;
            }
            try {
                AbstractC6593t3.m24557a(true);
            } catch (Throwable unused2) {
            }
            BeiZis.setLimitPersonalAds(true);
            if (C6508q1.m23854i().m23874n() == null || !m20768c()) {
                return;
            }
            if (RequestInfo.getInstance(C6508q1.m23854i().m23874n()).getDevInfo() != null && !TextUtils.isEmpty(RequestInfo.getInstance(C6508q1.m23854i().m23874n()).getDevInfo().getOaid())) {
                RequestInfo.getInstance(C6508q1.m23854i().m23874n()).getDevInfo().setOaid("");
            }
            if (RequestInfo.getInstance(C6508q1.m23854i().m23874n()).getDevInfo() == null || TextUtils.isEmpty(RequestInfo.getInstance(C6508q1.m23854i().m23874n()).getDevInfo().getHonorOaid())) {
                return;
            }
            RequestInfo.getInstance(C6508q1.m23854i().m23874n()).getDevInfo().setHonorOaid("");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m20767b() {
        int iM20765a = m20765a();
        boolean zIsLimitPersonalAds = BeiZis.isLimitPersonalAds();
        if (iM20765a == 0 || iM20765a == 2) {
            return zIsLimitPersonalAds;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m20768c() {
        int iM20765a = m20765a();
        return iM20765a == 0 || iM20765a == 2;
    }

    /* JADX INFO: renamed from: a */
    private static int m20765a() {
        Context contextM23874n = C6508q1.m23854i().m23874n();
        if (contextM23874n == null) {
            return 0;
        }
        if (!ResponseInfo.getInstance(contextM23874n).isInit()) {
            ResponseInfo.getInstance(contextM23874n).init();
        }
        Manager manager = ResponseInfo.getInstance(contextM23874n).getManager();
        if (manager != null) {
            return manager.getPersonalRecommend();
        }
        return 0;
    }
}
