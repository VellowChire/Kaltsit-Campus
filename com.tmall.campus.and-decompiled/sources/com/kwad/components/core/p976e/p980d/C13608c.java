package com.kwad.components.core.p976e.p980d;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.AdWebViewVideoActivityProxy;
import com.kwad.components.p888a.p889a.InterfaceC13016a;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.download.C15003a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15550ae;
import com.kwad.sdk.utils.C15552ag;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15566au;
import com.kwad.sdk.utils.C15618f;
import com.kwad.sdk.utils.C15621i;

/* JADX INFO: renamed from: com.kwad.components.core.e.d.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13608c {
    /* JADX INFO: renamed from: q */
    public static int m63267q(C13606a.a aVar) {
        C13610e.m63334aD(false);
        Context context = aVar.getContext();
        AdTemplate adTemplate = aVar.getAdTemplate();
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (aVar.m63244pV()) {
            return m63264b(aVar);
        }
        int iM63327F = C13610e.m63327F(aVar);
        if (iM63327F == 1) {
            m63270t(aVar);
            return 13;
        }
        if (iM63327F == 2) {
            return 16;
        }
        int iM63269s = m63269s(aVar);
        if (iM63269s == 1) {
            return 12;
        }
        if (iM63269s == 2) {
            return 17;
        }
        if (!C15132a.m68802aL(adInfoM69168eO)) {
            if (adTemplate.isWebViewDownload) {
                int iM63262a = m63262a(aVar, adTemplate, adInfoM69168eO);
                m63270t(aVar);
                adTemplate.isWebViewDownload = false;
                return iM63262a;
            }
            if (m63266j(aVar)) {
                return 11;
            }
            m63270t(aVar);
            return m63261a(aVar, adTemplate, context);
        }
        if (aVar.m63256qh() == 2 || aVar.m63256qh() == 1) {
            aVar.m63224av(false);
            m63270t(aVar);
            return m63262a(aVar, adTemplate, adInfoM69168eO);
        }
        if (aVar.m63251qc() && C15132a.m68844b(adInfoM69168eO, C14969e.m68115JJ()) && !TextUtils.isEmpty(C15132a.m68815aY(adInfoM69168eO)) && !AdWebViewVideoActivityProxy.showingAdWebViewVideoActivity) {
            int iM63322u = aVar.m63235iv().m63322u(aVar);
            if (iM63322u == 0) {
                m63270t(aVar);
                return m63261a(aVar, adTemplate, context);
            }
            m63270t(aVar);
            C13606a.m63187f(adTemplate, iM63322u);
            return iM63322u;
        }
        m63270t(aVar);
        aVar.m63224av(true);
        return m63262a(aVar, adTemplate, adInfoM69168eO);
    }

    /* JADX INFO: renamed from: b */
    private static int m63264b(C13606a.a aVar) {
        Context context = aVar.getContext();
        AdTemplate adTemplate = aVar.getAdTemplate();
        AdWebViewActivityProxy.launch(context, new AdWebViewActivityProxy.C13832a.a().m64180aZ(C15133b.m69059dm(adTemplate)).m64178aY(adTemplate).m64176aR(true).m64184ua());
        C13606a.m63187f(adTemplate, 20);
        return 20;
    }

    /* JADX INFO: renamed from: a */
    private static int m63261a(C13606a.a aVar, AdTemplate adTemplate, Context context) {
        AdWebViewActivityProxy.launch(context, new AdWebViewActivityProxy.C13832a.a().m64180aZ(C15133b.m69059dm(adTemplate)).m64178aY(adTemplate).m64177aS(aVar.m63241pS()).m64182bv(1).m64184ua());
        C13606a.m63187f(adTemplate, 14);
        return 14;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m63266j(C13606a.a aVar) {
        AdTemplate adTemplate = aVar.getAdTemplate();
        boolean zM71338l = C15618f.m71338l(aVar.getContext(), adTemplate);
        if (zM71338l) {
            m63270t(aVar);
            C13606a.m63187f(adTemplate, 11);
        }
        return zM71338l;
    }

    /* JADX INFO: renamed from: a */
    private static int m63262a(C13606a.a aVar, AdTemplate adTemplate, AdInfo adInfo) {
        int iM63268r;
        C13609d c13609dM63235iv = aVar.m63235iv();
        c13609dM63235iv.m63316qs();
        switch (adInfo.status) {
            case 0:
            case 1:
            case 5:
            case 6:
            case 7:
                iM63268r = m63268r(aVar);
                break;
            case 2:
            case 3:
            case 10:
            default:
                iM63268r = 0;
                break;
            case 4:
                iM63268r = c13609dM63235iv.m63310qA();
                break;
            case 8:
            case 9:
            case 11:
                iM63268r = c13609dM63235iv.m63319qx();
                break;
            case 12:
                iM63268r = m63265d(adTemplate, adInfo);
                break;
        }
        C13606a.m63187f(aVar.getAdTemplate(), iM63268r);
        return iM63268r;
    }

    /* JADX INFO: renamed from: r */
    private static int m63268r(C13606a.a aVar) {
        Context context = aVar.getContext();
        AdTemplate adTemplate = aVar.getAdTemplate();
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (C15618f.m71336a(context, C15132a.m68964dd(adInfoM69168eO), adTemplate) || m63263a(aVar, adTemplate)) {
            return 11;
        }
        if (!C15562aq.isNetworkConnected(context)) {
            C15550ae.m70825V(context, C15552ag.m70837dl(context));
            return 2;
        }
        return m63260F(adInfoM69168eO);
    }

    /* JADX INFO: renamed from: d */
    private static int m63265d(final AdTemplate adTemplate, AdInfo adInfo) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.e.d.c.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14513d.m67002f(InterfaceC13016a.class);
            }
        });
        C15566au.m71038az(ServiceProvider.getContext(), C15132a.m68795aE(adInfo));
        return 6;
    }

    /* JADX INFO: renamed from: F */
    private static int m63260F(AdInfo adInfo) {
        C15003a.m68341K(adInfo);
        return 3;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m63263a(C13606a.a aVar, AdTemplate adTemplate) {
        return C15618f.m71338l(aVar.getContext(), adTemplate);
    }

    /* JADX INFO: renamed from: s */
    private static int m63269s(C13606a.a aVar) {
        Context context = aVar.getContext();
        AdTemplate adTemplate = aVar.getAdTemplate();
        int iM63355f = C13611f.m63355f(context, adTemplate);
        if (iM63355f == 1) {
            m63270t(aVar);
            C13606a.m63187f(adTemplate, 12);
        }
        return iM63355f;
    }

    /* JADX INFO: renamed from: t */
    private static void m63270t(C13606a.a aVar) {
        if (aVar.m63240pR() != null) {
            try {
                aVar.m63240pR().onAdClicked();
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }
}
