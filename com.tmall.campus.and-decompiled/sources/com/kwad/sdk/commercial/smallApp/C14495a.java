package com.kwad.sdk.commercial.smallApp;

import androidx.annotation.Nullable;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.smallApp.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14495a {
    /* JADX INFO: renamed from: a */
    private static void m66974a(AdTemplate adTemplate, AbstractC14472a abstractC14472a) {
        m66978a(adTemplate, false, abstractC14472a);
    }

    /* JADX INFO: renamed from: a */
    private static void m66978a(AdTemplate adTemplate, boolean z, AbstractC14472a abstractC14472a) {
        String str;
        abstractC14472a.setAdTemplate(adTemplate);
        C14480d c14480dM66884In = C14480d.m66884In();
        if (z) {
            str = ILoggerReporter.Category.ERROR_LOG;
        } else {
            str = ILoggerReporter.Category.APM_LOG;
        }
        C14471c.m66800d(c14480dM66884In.m66890do(str).m66892g(z ? 1.0d : 0.01d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_sdk_small_app_performance", "status").m66885A(abstractC14472a));
    }

    /* JADX INFO: renamed from: a */
    public static void m66975a(AdTemplate adTemplate, JumpFrom jumpFrom, AdInfo.SmallAppJumpInfo smallAppJumpInfo) {
        if (adTemplate == null || smallAppJumpInfo == null) {
            return;
        }
        try {
            m66974a(adTemplate, C14496b.m66980a(jumpFrom).m66981dE(1).m66984dJ(smallAppJumpInfo.mediaSmallAppId).m66983dI(smallAppJumpInfo.originId).m66982dH(smallAppJumpInfo.smallAppJumpUrl));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m66979b(AdTemplate adTemplate, JumpFrom jumpFrom, AdInfo.SmallAppJumpInfo smallAppJumpInfo) {
        if (adTemplate == null || smallAppJumpInfo == null) {
            return;
        }
        try {
            m66974a(adTemplate, C14496b.m66980a(jumpFrom).m66981dE(2).m66984dJ(smallAppJumpInfo.mediaSmallAppId).m66983dI(smallAppJumpInfo.originId).m66982dH(smallAppJumpInfo.smallAppJumpUrl));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66977a(AdTemplate adTemplate, JumpFrom jumpFrom, String str, String str2, String str3) {
        try {
            m66974a(adTemplate, C14496b.m66980a(jumpFrom).m66981dE(3).m66984dJ(str).m66983dI(str2).m66982dH(str3));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66976a(AdTemplate adTemplate, JumpFrom jumpFrom, @Nullable AdInfo.SmallAppJumpInfo smallAppJumpInfo, String str) {
        String str2;
        if (adTemplate == null) {
            return;
        }
        try {
            String str3 = "";
            C14496b c14496bM66984dJ = C14496b.m66980a(jumpFrom).m66981dE(4).m66984dJ(smallAppJumpInfo == null ? "" : smallAppJumpInfo.mediaSmallAppId);
            if (smallAppJumpInfo == null) {
                str2 = "";
            } else {
                str2 = smallAppJumpInfo.originId;
            }
            C14496b c14496bM66983dI = c14496bM66984dJ.m66983dI(str2);
            if (smallAppJumpInfo != null) {
                str3 = smallAppJumpInfo.smallAppJumpUrl;
            }
            m66978a(adTemplate, true, c14496bM66983dI.m66982dH(str3).setErrorCode(100008).setErrorMsg(str));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
