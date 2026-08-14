package com.kwad.components.core.innerEc.logger;

import com.kwad.components.core.offline.p1016b.p1017a.C13804q;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.crash.C15262b;
import com.kwai.adclient.kscommerciallogger.model.C15676d;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.logger.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13753a {
    /* JADX INFO: renamed from: aP */
    public static void m63905aP(AdTemplate adTemplate) {
        try {
            m63913b(InnerEcEvent.createCommonEvent(adTemplate, 1));
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m63916d(AdTemplate adTemplate, boolean z) {
        try {
            InnerEcEvent innerEcEventCreateAdClickEvent = InnerEcEvent.createAdClickEvent(adTemplate);
            innerEcEventCreateAdClickEvent.clickUserNowCancel = z;
            m63913b(innerEcEventCreateAdClickEvent);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: aQ */
    public static void m63906aQ(AdTemplate adTemplate) {
        try {
            m63913b(InnerEcEvent.createCommonEvent(adTemplate, 4));
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: aR */
    public static void m63907aR(AdTemplate adTemplate) {
        try {
            m63913b(InnerEcEvent.createCommonEvent(adTemplate, 5));
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m63919h(AdTemplate adTemplate, String str) {
        try {
            InnerEcEvent innerEcEventCreateCommonEvent = InnerEcEvent.createCommonEvent(adTemplate, 5001);
            innerEcEventCreateCommonEvent.authType = str;
            m63913b(innerEcEventCreateCommonEvent);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m63920i(AdTemplate adTemplate, String str) {
        try {
            InnerEcEvent innerEcEventCreateCommonEvent = InnerEcEvent.createCommonEvent(adTemplate, 5002);
            innerEcEventCreateCommonEvent.authType = str;
            m63913b(innerEcEventCreateCommonEvent);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m63921j(AdTemplate adTemplate, String str) {
        try {
            InnerEcEvent innerEcEventCreateCommonEvent = InnerEcEvent.createCommonEvent(adTemplate, 6);
            innerEcEventCreateCommonEvent.authType = str;
            m63913b(innerEcEventCreateCommonEvent);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m63922k(AdTemplate adTemplate, String str) {
        try {
            InnerEcEvent innerEcEventCreateCommonEvent = InnerEcEvent.createCommonEvent(adTemplate, 7);
            innerEcEventCreateCommonEvent.authType = str;
            m63913b(innerEcEventCreateCommonEvent);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: aS */
    public static void m63908aS(AdTemplate adTemplate) {
        try {
            m63913b(InnerEcEvent.createCommonEvent(adTemplate, 8));
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: aT */
    public static void m63909aT(AdTemplate adTemplate) {
        try {
            m63913b(InnerEcEvent.createCommonEvent(adTemplate, 8001));
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: aU */
    public static void m63910aU(AdTemplate adTemplate) {
        try {
            m63913b(InnerEcEvent.createCommonEvent(adTemplate, 8002));
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: aV */
    public static void m63911aV(AdTemplate adTemplate) {
        try {
            m63913b(InnerEcEvent.createCommonEvent(adTemplate, 8003));
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: aW */
    public static void m63912aW(AdTemplate adTemplate) {
        try {
            m63913b(InnerEcEvent.createCommonEvent(adTemplate, 9));
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m63903a(InnerEcEvent innerEcEvent) {
        try {
            InnerEcEvent innerEcEventCopyFrom = InnerEcEvent.copyFrom(innerEcEvent);
            innerEcEventCopyFrom.status = 10;
            m63913b(innerEcEventCopyFrom);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m63904a(InnerEcEvent innerEcEvent, C13804q c13804q) {
        try {
            InnerEcEvent innerEcEventCopyFrom = InnerEcEvent.copyFrom(innerEcEvent);
            innerEcEventCopyFrom.status = 11;
            innerEcEventCopyFrom.payOrderNo = c13804q.acq;
            innerEcEventCopyFrom.payMerchantId = c13804q.acr;
            m63913b(innerEcEventCopyFrom);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m63914b(InnerEcEvent innerEcEvent, C13804q c13804q) {
        try {
            InnerEcEvent innerEcEventCopyFrom = InnerEcEvent.copyFrom(innerEcEvent);
            innerEcEventCopyFrom.status = 12;
            innerEcEventCopyFrom.payOrderNo = c13804q.acq;
            innerEcEventCopyFrom.payMerchantId = c13804q.acr;
            innerEcEventCopyFrom.payOriginalResultCode = c13804q.acs;
            innerEcEventCopyFrom.payExtData = c13804q.act;
            m63913b(innerEcEventCopyFrom);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m63915c(InnerEcEvent innerEcEvent, C13804q c13804q) {
        try {
            InnerEcEvent innerEcEventCopyFrom = InnerEcEvent.copyFrom(innerEcEvent);
            innerEcEventCopyFrom.status = 13;
            innerEcEventCopyFrom.payErrorMsg = c13804q.errorMsg;
            innerEcEventCopyFrom.payOrderNo = c13804q.acq;
            innerEcEventCopyFrom.payMerchantId = c13804q.acr;
            innerEcEventCopyFrom.payOriginalResultCode = c13804q.acs;
            innerEcEventCopyFrom.payExtData = c13804q.act;
            m63913b(innerEcEventCopyFrom);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m63918h(AdTemplate adTemplate, int i) {
        try {
            InnerEcError innerEcErrorCreateCommonError = InnerEcError.createCommonError(adTemplate, 1);
            innerEcErrorCreateCommonError.errorCode = i;
            m63901a(innerEcErrorCreateCommonError);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m63917f(AdTemplate adTemplate, int i, String str) {
        try {
            InnerEcError innerEcErrorCreateCommonError = InnerEcError.createCommonError(adTemplate, 2);
            innerEcErrorCreateCommonError.errorCode = i;
            innerEcErrorCreateCommonError.errorMsg = str;
            m63901a(innerEcErrorCreateCommonError);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m63923l(AdTemplate adTemplate, String str) {
        try {
            InnerEcError innerEcErrorCreateCommonError = InnerEcError.createCommonError(adTemplate, 3);
            innerEcErrorCreateCommonError.errorMsg = str;
            m63901a(innerEcErrorCreateCommonError);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m63902a(InnerEcError innerEcError, C13804q c13804q) {
        try {
            InnerEcError innerEcErrorCopyFrom = InnerEcError.copyFrom(innerEcError);
            innerEcErrorCopyFrom.status = 5;
            innerEcErrorCopyFrom.payErrorMsg = c13804q.errorMsg;
            innerEcErrorCopyFrom.payOrderNo = c13804q.acq;
            innerEcErrorCopyFrom.payMerchantId = c13804q.acr;
            innerEcErrorCopyFrom.payOriginalResultCode = c13804q.acs;
            innerEcErrorCopyFrom.payExtData = c13804q.act;
            m63901a(innerEcErrorCopyFrom);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m63924m(AdTemplate adTemplate, String str) {
        try {
            InnerEcError innerEcErrorCreateCommonError = InnerEcError.createCommonError(adTemplate, 1);
            innerEcErrorCreateCommonError.errorUrl = str;
            m63901a(innerEcErrorCreateCommonError);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m63913b(InnerEcEvent innerEcEvent) {
        try {
            C14994c.m68256w("InnerEcCLogger", "reportInnerEcEvent:" + innerEcEvent);
            C14471c.m66795b(false, (AbstractC14472a) innerEcEvent, C15676d.bvc);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m63901a(InnerEcError innerEcError) {
        try {
            C14994c.m68256w("InnerEcCLogger", "reportInnerEcError:" + innerEcError);
            C14471c.m66795b(true, (AbstractC14472a) innerEcError, C15676d.bvc);
        } catch (Throwable th) {
            C15262b.m69613u(th);
        }
    }
}
