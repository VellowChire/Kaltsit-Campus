package com.kwad.sdk.commercial.p1096i;

import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.commercial.p1095h.C14491a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14960c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.C15548ac;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.i.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14492a {
    private static a aKG;

    /* JADX INFO: renamed from: com.kwad.sdk.commercial.i.a$a */
    @KsJson
    public static class a extends C15131a {
        public List<String> aKH;
    }

    /* JADX INFO: renamed from: a */
    private static void m66957a(AdTemplate adTemplate, C14493b c14493b) {
        m66959a(adTemplate, false, c14493b);
    }

    /* JADX INFO: renamed from: a */
    private static void m66959a(AdTemplate adTemplate, boolean z, C14493b c14493b) {
        if (m66960dK(c14493b.aKA)) {
            return;
        }
        C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 1.0d : 0.001d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_sdk_track_performance", "status").m66885A(c14493b));
    }

    /* JADX INFO: renamed from: o */
    public static void m66961o(AdTemplate adTemplate, int i, String str) {
        try {
            m66957a(adTemplate, C14493b.m66965IB().m66967dF(4).m66968dG(i).m66971dL(str).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66958a(AdTemplate adTemplate, String str, String str2, String str3, String str4) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_sdk_macro_check_performance", "error_name").m66885A(C14491a.m66948Ix().m66950dD(str).m66952dF(str2).m66953dG(str3).m66951dE(str4).setAdTemplate(adTemplate)));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m66962p(AdTemplate adTemplate, int i, String str) {
        try {
            m66957a(adTemplate, C14493b.m66965IB().m66967dF(1).m66968dG(i).m66971dL(str).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66955a(AdTemplate adTemplate, int i, String str, int i2, int i3) {
        try {
            m66957a(adTemplate, C14493b.m66965IB().m66967dF(2).m66968dG(i).m66971dL(str).m66969dH(i3).setErrorCode(i2).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66956a(AdTemplate adTemplate, int i, String str, String str2, int i2, String str3, int i3) {
        try {
            m66959a(adTemplate, true, C14493b.m66965IB().m66967dF(3).m66968dG(i).m66971dL(str).m66972dM(str2).setErrorCode(i2).setErrorMsg(str3).m66969dH(i3).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: dK */
    private static boolean m66960dK(String str) {
        a aVarM66954Iy;
        List<String> list;
        if (TextUtils.isEmpty(str) || (aVarM66954Iy = m66954Iy()) == null || (list = aVarM66954Iy.aKH) == null) {
            return false;
        }
        for (String str2 : list) {
            if (!TextUtils.isEmpty(str2) && str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Iy */
    private static a m66954Iy() {
        String strMo70150Gc = ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70150Gc();
        if (!TextUtils.isEmpty(strMo70150Gc)) {
            aKG = (a) C15548ac.m70818b(strMo70150Gc, new InterfaceC14960c<a>() { // from class: com.kwad.sdk.commercial.i.a.1
                @Override // com.kwad.sdk.core.InterfaceC14960c
                /* JADX INFO: renamed from: IA */
                public final /* synthetic */ InterfaceC14555b mo66964IA() {
                    return m66963Iz();
                }

                /* JADX INFO: renamed from: Iz */
                private static a m66963Iz() {
                    return new a();
                }
            });
        }
        return aKG;
    }
}
