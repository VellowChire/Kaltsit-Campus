package com.kwad.components.p890ad.feed.monitor;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.components.p890ad.feed.C13109c;
import com.kwad.components.p890ad.feed.monitor.FeedPageInfo;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15548ac;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.C15673a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.monitor.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13115b {
    /* JADX INFO: renamed from: M */
    public static void m59584M(int i) {
        m59591a(new FeedPageInfo().setStatus(1).setAdNum(i));
    }

    /* JADX INFO: renamed from: N */
    public static void m59585N(int i) {
        m59591a(new FeedPageInfo().setStatus(2).setAdNum(i));
    }

    /* JADX INFO: renamed from: a */
    public static void m59593a(AdTemplate adTemplate, int i, int i2, String str, String str2, long j) {
        if (i2 == 1 && adTemplate.mHasReportVideoLoad) {
            return;
        }
        if (i2 == 1) {
            adTemplate.mHasReportVideoLoad = true;
        }
        m59602c(new FeedPageInfo().setStatus(3).setType(adTemplate.type).setLoadStatus(i).setResourceLoadDuration(j).setMaterialType(i2).setMaterialUrl(str).setErrorMsg(str2).setAdTemplate(adTemplate), i == 2);
    }

    /* JADX INFO: renamed from: a */
    public static void m59592a(AdTemplate adTemplate, int i, int i2, long j, String str) {
        m59602c(new FeedPageInfo().setStatus(5).setType(adTemplate.type).setMaterialType(C15132a.m68881bk(C15136e.m69168eO(adTemplate))).setRenderType(i).setLoadType(adTemplate.loadType).setExpectedRenderType(i2).setErrorMsg(str).setRenderDuration(j).setAdTemplate(adTemplate), (i == 2 || i == 3) ? false : true);
    }

    /* JADX INFO: renamed from: a */
    public static void m59587a(int i, long j) {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "feedLoadOptimizeType", C14969e.m68134Jl());
        C15548ac.putValue(jSONObject, "feedLoadOptimizeExternalEnable", C14969e.m68137Jo());
        C15548ac.putValue(jSONObject, "isExternal", C15472o.m70427Gs().m70445Fu());
        m59591a(new FeedPageInfo().setStatus(6).setAdNum(i).setLoadDataDuration(j).setAbParams(jSONObject.toString()));
    }

    /* JADX INFO: renamed from: i */
    public static void m59608i(AdTemplate adTemplate, int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "feedLoadOptimizeType", C14969e.m68134Jl());
        C15548ac.putValue(jSONObject, "feedLoadOptimizeExternalEnable", C14969e.m68137Jo());
        C15548ac.putValue(jSONObject, "isExternal", C15472o.m70427Gs().m70445Fu());
        m59591a(new FeedPageInfo().setStatus(7).setType(adTemplate.type).setLoadType(adTemplate.loadType).setMaterialType(C15132a.m68881bk(C15136e.m69168eO(adTemplate))).setRenderType(i).setExpectedRenderType(i2).setAbParams(jSONObject.toString()).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m59594a(AdTemplate adTemplate, int i, long j) {
        m59591a(new FeedPageInfo().setStatus(8).setType(adTemplate.type).setMaterialType(C15132a.m68881bk(C15136e.m69168eO(adTemplate))).setRenderType(i).setConvertDuration(j).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: f */
    public static void m59605f(int i, String str) {
        m59602c(new FeedPageInfo().setStatus(9).setErrorCode(i).setErrorMsg(str), true);
    }

    /* JADX INFO: renamed from: g */
    public static void m59606g(int i, String str) {
        m59602c(new FeedPageInfo().setStatus(10).setLoadStatus(i).setErrorMsg(str), i == 2);
    }

    /* JADX INFO: renamed from: r */
    public static void m59609r(AdTemplate adTemplate) {
        m59591a(new FeedPageInfo().setStatus(11).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    private static void m59591a(AbstractC14472a abstractC14472a) {
        m59602c(abstractC14472a, false);
    }

    /* JADX INFO: renamed from: c */
    private static void m59602c(AbstractC14472a abstractC14472a, boolean z) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).m66892g(z ? 0.01d : 0.001d).m66886Q("ad_sdk_feed_load", "status").m66889b(BusinessType.AD_FEED).m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Exception e) {
            C14994c.m68249e("reportFeedPageLineLog", e.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m59600b(AbstractC14472a abstractC14472a) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.APM_LOG).m66892g(0.01d).m66886Q("ad_sdk_feed_callback", "callback_type").m66889b(BusinessType.AD_FEED).m66885A(abstractC14472a).m66888a(C15673a.buA));
        } catch (Exception e) {
            C14994c.m68249e("reportFeedCallback", e.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m59588a(int i, AdTemplate adTemplate, String str, int i2) {
        m59600b(new FeedPageInfo().setCallbackType(i).setMaterialType(C15132a.m68881bk(C15136e.m69168eO(adTemplate))).setMaterialUrl(str).setRenderType(i2).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m59590a(long j, List<KsFeedAd> list) {
        if (list == null || list.size() == 0 || !(list.get(0) instanceof C13109c)) {
            return;
        }
        m59600b(new FeedPageInfo().setCallbackType(1).setPosId(j).setMaterialInfoList(m59601c(list)).setAdTemplate(((C13109c) list.get(0)).getAdTemplate()));
    }

    /* JADX INFO: renamed from: a */
    private static void m59598a(String str, FeedErrorInfo feedErrorInfo, double d) {
        try {
            C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66889b(BusinessType.AD_FEED).m66886Q(str, "default").m66891dp(str).m66888a(C15673a.buA).m66885A(feedErrorInfo).m66892g(d));
        } catch (Exception e) {
            C14994c.m68247d("reportFeedError", e.toString());
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m59607h(int i, String str) {
        m59598a("ad_sdk_feed_request_monitor", (FeedErrorInfo) new FeedErrorInfo().setErrorCode(i).setErrorMsg(str), 1.0d);
    }

    /* JADX INFO: renamed from: cn */
    public static void m59603cn() {
        m59598a("ad_sdk_feed_adnum_monitor", new FeedErrorInfo(), 1.0E-4d);
    }

    /* JADX INFO: renamed from: b */
    public static void m59599b(int i, int i2, AdTemplate adTemplate) {
        m59598a("ad_sdk_feed_showType_monitor", (FeedErrorInfo) new FeedErrorInfo().setMaterialType(i).setFeedType(i2).setAdTemplate(adTemplate), 1.0d);
    }

    /* JADX INFO: renamed from: a */
    public static void m59589a(long j, int i, int i2, AdTemplate adTemplate) {
        m59598a("ad_sdk_feed_width_monitor", (FeedErrorInfo) new FeedErrorInfo().setWidth(j).setMaterialType(i).setFeedType(i2).setAdTemplate(adTemplate), 1.0d);
    }

    /* JADX INFO: renamed from: a */
    public static void m59586a(int i, int i2, AdTemplate adTemplate, int i3) {
        m59598a("ad_sdk_feed_h5_monitor", (FeedErrorInfo) new FeedErrorInfo().setMaterialType(i2).setErrorType(i3).setErrorCode(i).setAdTemplate(adTemplate), 1.0d);
    }

    /* JADX INFO: renamed from: s */
    public static void m59610s(AdTemplate adTemplate) {
        C14471c.m66807g(new FeedWebViewInfo().setEvent("ad_show").setSceneId("ad_feed").setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: co */
    public static void m59604co() {
        C14471c.m66807g(new FeedWebViewInfo().setEvent("webview_init").setSceneId("ad_feed"));
    }

    /* JADX INFO: renamed from: a */
    public static void m59595a(AdTemplate adTemplate, String str) {
        C14471c.m66807g(new FeedWebViewInfo().setEvent("webview_load_url").setSceneId("ad_feed").setUrl(str).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m59597a(AdTemplate adTemplate, String str, long j, int i) {
        C14471c.m66807g(new FeedWebViewInfo().setEvent("webview_timeout").setSceneId("ad_feed").setTimeType(i).setDurationMs(j).setUrl(str).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public static void m59596a(AdTemplate adTemplate, String str, long j) {
        C14471c.m66807g(new FeedWebViewInfo().setEvent("webview_load_finish").setSceneId("ad_feed").setDurationMs(j).setUrl(str).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: c */
    private static List<FeedPageInfo.C13113a> m59601c(List<KsFeedAd> list) {
        ArrayList arrayList = new ArrayList();
        for (KsFeedAd ksFeedAd : list) {
            if (ksFeedAd instanceof C13109c) {
                AdInfo adInfoM69168eO = C15136e.m69168eO(((C13109c) ksFeedAd).getAdTemplate());
                arrayList.add(new FeedPageInfo.C13113a().m59581l(C15132a.m68774L(adInfoM69168eO)).m59580O(C15132a.m68881bk(adInfoM69168eO)).m59582v(C15132a.m68878bh(adInfoM69168eO)));
            }
        }
        return arrayList;
    }
}
