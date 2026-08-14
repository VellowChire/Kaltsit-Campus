package com.kwad.sdk.commercial.p1091d;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.anythink.core.common.p119f.C4594s;
import com.anythink.network.p221ks.KSATConst;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.C14484e;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.sdk.commercial.d.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14481a {
    /* JADX INFO: renamed from: c */
    private static void m66899c(AdTemplate adTemplate, String str, String str2) {
        C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(0.01d).m66889b(C14484e.m66910bA(adTemplate)).m66886Q("ad_sdk_ad_data_performance", "error_name").m66885A(C14482b.m66902Ir().m66904dw(str).m66905dx(str2).setAdTemplate(adTemplate)));
    }

    /* JADX INFO: renamed from: a */
    public static void m66896a(int i, AdTemplate adTemplate, String str, String str2) {
        C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(0.01d).m66889b(C14484e.m66912ds(i)).m66886Q("ad_sdk_ad_data_performance", "error_name").m66885A(C14482b.m66902Ir().m66904dw(str).m66905dx(str2).setAdTemplate(adTemplate)));
    }

    /* JADX INFO: renamed from: a */
    public static void m66897a(@Nullable SceneImpl sceneImpl, long j, String str) {
        if (sceneImpl == null) {
            return;
        }
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(0.01d).m66889b(C14484e.m66912ds(sceneImpl.getAdStyle())).m66886Q("ad_sdk_ad_parse_performance", "default").m66885A(C14483c.m66906Is().m66907dy(str).setPosId(sceneImpl.posId).setLlsid(j)));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66898a(@Nullable SceneImpl sceneImpl, long j, String str, String str2) {
        if (sceneImpl == null) {
            return;
        }
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(0.01d).m66889b(C14484e.m66912ds(sceneImpl.getAdStyle())).m66886Q("ad_sdk_ad_parse_performance", "default").m66885A(C14483c.m66906Is().m66907dy(str).m66908dz(str2).setErrorCode(100013).setPosId(sceneImpl.posId).setLlsid(j)));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: ci */
    public static void m66900ci(@NonNull AdTemplate adTemplate) {
        try {
            if (adTemplate.llsid == 0) {
                m66899c(adTemplate, KSATConst.KS_LLS_ID, "");
            }
            if (C15136e.m69178eY(adTemplate) == 0) {
                m66899c(adTemplate, "create_id", "");
            }
            AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
            int i = adInfoM69168eO.adBaseInfo.adOperationType;
            if (i == 1) {
                String strM68962db = C15132a.m68962db(adInfoM69168eO);
                if (C15599by.m71281ir(strM68962db)) {
                    m66899c(adTemplate, "download_url", strM68962db);
                }
            } else if (i == 2) {
                String strM68815aY = C15132a.m68815aY(adInfoM69168eO);
                if (C15599by.m71281ir(strM68815aY)) {
                    m66899c(adTemplate, "h5_url", strM68815aY);
                }
            }
            AdInfo.AdMaterialInfo.MaterialFeature materialFeatureM68779P = C15132a.m68779P(adInfoM69168eO);
            int i2 = materialFeatureM68779P.featureType;
            String str = materialFeatureM68779P.materialUrl;
            if (i2 == 1) {
                if (C15599by.m71281ir(str)) {
                    m66899c(adTemplate, C4594s.a.f12185b, str);
                    return;
                }
                return;
            }
            if (i2 == 2) {
                if (C15599by.m71281ir(str)) {
                    m66899c(adTemplate, "image_url", str);
                }
            } else if (i2 == 3) {
                long jM68949cw = C15132a.m68949cw(adInfoM69168eO);
                String strM68884bn = C15132a.m68884bn(adInfoM69168eO);
                if (jM68949cw == 0) {
                    m66899c(adTemplate, "live_author_id", "");
                } else if (TextUtils.isEmpty(strM68884bn)) {
                    m66899c(adTemplate, "live_stream_id", strM68884bn);
                }
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m66901n(AdTemplate adTemplate, String str) {
        m66899c(adTemplate, "tk_template_id", str);
    }
}
