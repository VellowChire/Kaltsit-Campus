package com.kwad.sdk.core.response.helper;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.FeedSlideConf;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.utils.C15592br;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.response.helper.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15133b {
    private static Random aXC = new Random();

    @NonNull
    /* JADX INFO: renamed from: cO */
    public static AdMatrixInfo m68991cO(@NonNull AdTemplate adTemplate) {
        if (C15136e.m69160eG(adTemplate)) {
            return C15136e.m69168eO(adTemplate).adMatrixInfo;
        }
        return new AdMatrixInfo();
    }

    /* JADX INFO: renamed from: cP */
    public static List<AdMatrixInfo.MatrixTemplate> m68992cP(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).styles.templateList;
    }

    @NonNull
    /* JADX INFO: renamed from: cQ */
    public static AdMatrixInfo.AdDataV2 m68993cQ(@NonNull AdTemplate adTemplate) {
        return C15136e.m69168eO(adTemplate).adMatrixInfo.adDataV2;
    }

    @Nullable
    /* JADX INFO: renamed from: t */
    public static AdMatrixInfo.MatrixTemplate m69139t(@NonNull AdTemplate adTemplate, String str) {
        for (AdMatrixInfo.MatrixTemplate matrixTemplate : m68991cO(adTemplate).styles.templateList) {
            if (C15592br.isEquals(str, matrixTemplate.templateId)) {
                return matrixTemplate;
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: u */
    private static AdMatrixInfo.TemplateData m69140u(@NonNull AdTemplate adTemplate, String str) {
        for (AdMatrixInfo.TemplateData templateData : m68991cO(adTemplate).adDataV2.templateDataList) {
            if (C15592br.isEquals(str, templateData.templateId)) {
                return templateData;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    private static long m69141v(@NonNull AdTemplate adTemplate, String str) {
        AdMatrixInfo.TemplateData templateDataM69140u = m69140u(adTemplate, str);
        if (templateDataM69140u != null) {
            return templateDataM69140u.templateDelayTime;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: cR */
    public static FeedSlideConf m68994cR(@NonNull AdTemplate adTemplate) {
        String str;
        JSONArray jSONArrayOptJSONArray;
        AdMatrixInfo.TemplateData templateDataM69140u = m69140u(adTemplate, m69061do(adTemplate).templateId);
        if (templateDataM69140u == null) {
            str = "";
        } else {
            str = templateDataM69140u.data;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("slideInfo");
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("angle")) != null && jSONArrayOptJSONArray.length() > 1) {
                FeedSlideConf feedSlideConf = new FeedSlideConf();
                feedSlideConf.minRange = ((Integer) jSONArrayOptJSONArray.get(0)).intValue();
                feedSlideConf.maxRange = ((Integer) jSONArrayOptJSONArray.get(1)).intValue();
                return feedSlideConf;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: cS */
    public static AdMatrixInfo.InterstitialCardInfo m68995cS(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.interstitialCardInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: cT */
    public static String m68996cT(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = m69139t(adTemplate, m68991cO(adTemplate).adDataV2.splashActionBarInfo.templateId);
        if (matrixTemplateM69139t != null) {
            return matrixTemplateM69139t.templateUrl;
        }
        return "";
    }

    @NonNull
    /* JADX INFO: renamed from: cU */
    private static AdMatrixInfo.ActionBarInfoNew m68997cU(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.actionBarInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: cV */
    public static String m68998cV(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        boolean z = C15136e.m69188fi(adTemplate) || C15136e.m69162eI(adTemplate) == 2;
        if (C15132a.m68925cY(adInfoM69168eO)) {
            return "";
        }
        if (z && C15132a.m68914cN(adTemplate)) {
            AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = m69139t(adTemplate, m69035dU(adTemplate).templateId);
            return matrixTemplateM69139t != null ? matrixTemplateM69139t.templateUrl : "";
        }
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t2 = m69139t(adTemplate, m68997cU(adTemplate).templateId);
        return matrixTemplateM69139t2 != null ? matrixTemplateM69139t2.templateUrl : "";
    }

    /* JADX INFO: renamed from: fm */
    public static boolean m69137fm(String str) {
        try {
            return ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70163cP(str);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: cW */
    public static long m68999cW(@NonNull AdTemplate adTemplate) {
        return m68997cU(adTemplate).maxTimeOut;
    }

    /* JADX INFO: renamed from: cX */
    public static boolean m69000cX(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(m68998cV(adTemplate));
    }

    @NonNull
    /* JADX INFO: renamed from: cY */
    private static AdMatrixInfo.AggregationCardInfo m69001cY(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.aggregationCardInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: cZ */
    public static String m69002cZ(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = m69139t(adTemplate, m69001cY(adTemplate).templateId);
        return matrixTemplateM69139t != null ? matrixTemplateM69139t.templateUrl : "";
    }

    /* JADX INFO: renamed from: da */
    public static long m69047da(@NonNull AdTemplate adTemplate) {
        return m69141v(adTemplate, m69001cY(adTemplate).templateId);
    }

    /* JADX INFO: renamed from: db */
    public static long m69048db(@NonNull AdTemplate adTemplate) {
        return ((long) m69001cY(adTemplate).changeTime) * 1000;
    }

    /* JADX INFO: renamed from: dc */
    public static int m69049dc(@NonNull AdTemplate adTemplate) {
        return m69001cY(adTemplate).maxTimesPerDay;
    }

    /* JADX INFO: renamed from: dd */
    public static long m69050dd(@NonNull AdTemplate adTemplate) {
        return m69001cY(adTemplate).intervalTime;
    }

    /* JADX INFO: renamed from: de */
    public static boolean m69051de(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        return !C15132a.m68802aL(adInfoM69168eO) && C15132a.m68842az(adInfoM69168eO);
    }

    /* JADX INFO: renamed from: df */
    public static boolean m69052df(@NonNull AdTemplate adTemplate) {
        if (!TextUtils.isEmpty(m69002cZ(adTemplate)) && m69047da(adTemplate) > 0) {
            return C15564as.isOrientationPortrait();
        }
        return false;
    }

    @NonNull
    /* JADX INFO: renamed from: dg */
    private static AdMatrixInfo.BaseMatrixTemplate m69053dg(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.halfCardInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: dh */
    public static String m69054dh(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = m69139t(adTemplate, m69053dg(adTemplate).templateId);
        return matrixTemplateM69139t != null ? matrixTemplateM69139t.templateUrl : "";
    }

    @NonNull
    /* JADX INFO: renamed from: di */
    private static AdMatrixInfo.EndCardInfo m69055di(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.endCardInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: dj */
    public static String m69056dj(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = m69139t(adTemplate, m69055di(adTemplate).templateId);
        return matrixTemplateM69139t != null ? matrixTemplateM69139t.templateUrl : "";
    }

    /* JADX INFO: renamed from: dk */
    public static boolean m69057dk(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(m69056dj(adTemplate));
    }

    @Nullable
    /* JADX INFO: renamed from: dl */
    private static String m69058dl(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = m69139t(adTemplate, C15136e.m69168eO(adTemplate).adMatrixInfo.adDataV2.activityMiddlePageInfo.templateId);
        if (matrixTemplateM69139t != null) {
            return matrixTemplateM69139t.templateUrl;
        }
        return "";
    }

    /* JADX INFO: renamed from: dm */
    public static String m69059dm(@NonNull AdTemplate adTemplate) {
        if (m69060dn(adTemplate)) {
            return m69058dl(adTemplate);
        }
        return C15132a.m68815aY(C15136e.m69168eO(adTemplate));
    }

    /* JADX INFO: renamed from: dn */
    private static boolean m69060dn(@NonNull AdTemplate adTemplate) {
        return (adTemplate.mIsForceJumpLandingPage || C15132a.m68910cL(adTemplate) || !m69027dQ(C15136e.m69168eO(adTemplate))) ? false : true;
    }

    @NonNull
    /* JADX INFO: renamed from: do */
    private static AdMatrixInfo.FeedInfo m69061do(@NonNull AdTemplate adTemplate) {
        if (m69063dq(adTemplate)) {
            return m68991cO(adTemplate).adDataV2.adUnionFeedLiveTemplateInfo;
        }
        return m68991cO(adTemplate).adDataV2.feedInfo;
    }

    @NonNull
    /* JADX INFO: renamed from: dp */
    private static AdMatrixInfo.NativeMatrixAdInfo m69062dp(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.nativeAdInfo;
    }

    /* JADX INFO: renamed from: dq */
    private static boolean m69063dq(@NonNull AdTemplate adTemplate) {
        return C15132a.m68925cY(C15136e.m69168eO(adTemplate));
    }

    @NonNull
    /* JADX INFO: renamed from: dr */
    private static AdMatrixInfo.FeedInfo m69064dr(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.adUnionFeedLiveMediaInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: ds */
    public static String m69065ds(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = m69139t(adTemplate, m69061do(adTemplate).templateId);
        return matrixTemplateM69139t != null ? matrixTemplateM69139t.templateUrl : "";
    }

    /* JADX INFO: renamed from: dt */
    private static AdMatrixInfo.FeedTKInfo m69066dt(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.feedTKCardInfo;
    }

    /* JADX INFO: renamed from: du */
    public static AdMatrixInfo.NativeTKInfo m69067du(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.nativeTKCardInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: dv */
    public static String m69068dv(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = m69139t(adTemplate, m69064dr(adTemplate).templateId);
        return matrixTemplateM69139t != null ? matrixTemplateM69139t.templateUrl : "";
    }

    @Nullable
    /* JADX INFO: renamed from: dw */
    public static boolean m69069dw(@NonNull AdTemplate adTemplate) {
        return m69061do(adTemplate).interactionInfo.interactiveStyle == 2;
    }

    @Nullable
    /* JADX INFO: renamed from: dx */
    public static boolean m69070dx(@NonNull AdTemplate adTemplate) {
        return m69061do(adTemplate).interactionInfo.shakeInfo.clickDisabled;
    }

    @Nullable
    /* JADX INFO: renamed from: dy */
    public static int m69071dy(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.ShakeInfo shakeInfo;
        AdMatrixInfo.AdInteractionInfo adInteractionInfo = m69061do(adTemplate).interactionInfo;
        if (adInteractionInfo == null || (shakeInfo = adInteractionInfo.shakeInfo) == null) {
            return 0;
        }
        return shakeInfo.acceleration;
    }

    /* JADX INFO: renamed from: dI */
    public static boolean m69012dI(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.feedInfo.interactionInfo.shakeInfo.enable;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: dJ */
    public static boolean m69013dJ(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.feedInfo.interactionInfo.shakeInfo.bidirectionalSwitch;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: dz */
    public static boolean m69072dz(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.ShakeInfo shakeInfo;
        AdMatrixInfo.AdInteractionInfo adInteractionInfo = m69062dp(adTemplate).interactionInfo;
        if (adInteractionInfo == null || (shakeInfo = adInteractionInfo.shakeInfo) == null) {
            return false;
        }
        return shakeInfo.enable;
    }

    @Nullable
    /* JADX INFO: renamed from: dA */
    public static int m69003dA(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.ShakeInfo shakeInfo;
        AdMatrixInfo.AdInteractionInfo adInteractionInfo = m69062dp(adTemplate).interactionInfo;
        if (adInteractionInfo == null || (shakeInfo = adInteractionInfo.shakeInfo) == null) {
            return 0;
        }
        return shakeInfo.acceleration;
    }

    /* JADX INFO: renamed from: dK */
    public static boolean m69016dK(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.nativeAdInfo.interactionInfo.shakeInfo.bidirectionalSwitch;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            try {
                return adInfo.adStyleConfInfo.nativeAdInfo.shakeInfo.bidirectionalSwitch;
            } catch (Exception e2) {
                C14994c.printStackTraceOnly(e2);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: dB */
    public static double m69004dB(@NonNull AdTemplate adTemplate) {
        return C15136e.m69168eO(adTemplate).adStyleInfo.feedAdInfo.heightRatio;
    }

    /* JADX INFO: renamed from: dL */
    public static boolean m69018dL(@NonNull AdInfo adInfo) {
        return !TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.splashEndCardTKInfo.templateId);
    }

    /* JADX INFO: renamed from: dM */
    public static boolean m69020dM(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashEndCardTKInfo.endCardFullScreenClick;
    }

    /* JADX INFO: renamed from: dN */
    public static boolean m69022dN(@NonNull AdInfo adInfo) {
        return !TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.topFloorTKInfo.templateId);
    }

    /* JADX INFO: renamed from: dO */
    public static boolean m69024dO(@NonNull AdInfo adInfo) {
        return !TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.splashPlayCardTKInfo.templateId);
    }

    /* JADX INFO: renamed from: dP */
    public static boolean m69026dP(@NonNull AdInfo adInfo) {
        if (m69027dQ(adInfo)) {
            return adInfo.adMatrixInfo.adDataV2.activityMiddlePageInfo.showHeaderBar;
        }
        return true;
    }

    /* JADX INFO: renamed from: dQ */
    public static boolean m69027dQ(@NonNull AdInfo adInfo) {
        return !TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.activityMiddlePageInfo.templateId);
    }

    /* JADX INFO: renamed from: dR */
    public static String m69030dR(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.rotateInfo.title;
    }

    /* JADX INFO: renamed from: dS */
    public static String m69031dS(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.shakeInfo.subtitle;
        } catch (Exception unused) {
            return "摇一摇";
        }
    }

    /* JADX INFO: renamed from: dT */
    public static long m69033dT(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.tkDefaultTimeout;
    }

    /* JADX INFO: renamed from: dU */
    public static String m69036dU(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.rotateInfo.subTitle;
    }

    /* JADX INFO: renamed from: dV */
    public static String m69038dV(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.splashActionBarInfo.title;
    }

    /* JADX INFO: renamed from: dC */
    public static boolean m69005dC(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(m69065ds(adTemplate));
    }

    /* JADX INFO: renamed from: dD */
    public static boolean m69006dD(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(m69066dt(adTemplate).templateId);
    }

    /* JADX INFO: renamed from: dE */
    public static boolean m69007dE(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.NativeTKInfo nativeTKInfoM69067du = m69067du(adTemplate);
        return (nativeTKInfoM69067du == null || TextUtils.isEmpty(nativeTKInfoM69067du.templateId) || nativeTKInfoM69067du.renderType != 1) ? false : true;
    }

    /* JADX INFO: renamed from: dF */
    public static boolean m69008dF(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(m69132ex(adTemplate));
    }

    /* JADX INFO: renamed from: dG */
    public static String m69009dG(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.FeedTKInfo feedTKInfoM69066dt = m69066dt(adTemplate);
        return TextUtils.isEmpty(feedTKInfoM69066dt.templateId) ? "ksad-feed-card" : feedTKInfoM69066dt.templateId;
    }

    /* JADX INFO: renamed from: dH */
    public static boolean m69010dH(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(m69068dv(adTemplate));
    }

    /* JADX INFO: renamed from: dW */
    public static boolean m69040dW(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.interstitialCardInfo.interactionInfo.interactiveStyle == 2;
    }

    /* JADX INFO: renamed from: dI */
    public static float m69011dI(@NonNull AdTemplate adTemplate) {
        int i;
        try {
            i = C15136e.m69168eO(adTemplate).adMatrixInfo.adDataV2.interstitialCardInfo.interactionInfo.shakeInfo.acceleration;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            i = 7;
        }
        if (i > 0) {
            return i;
        }
        return 7.0f;
    }

    /* JADX INFO: renamed from: dX */
    public static boolean m69042dX(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.interstitialCardInfo.interactionInfo.shakeInfo.enable;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: dY */
    public static boolean m69044dY(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.interstitialCardInfo.interactionInfo.shakeInfo.bidirectionalSwitch;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: dJ */
    public static boolean m69014dJ(@NonNull AdTemplate adTemplate) {
        try {
            return C15136e.m69168eO(adTemplate).adMatrixInfo.adDataV2.interstitialCardInfo.renderType == 1;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: dK */
    public static float m69015dK(@NonNull AdTemplate adTemplate) {
        int i;
        try {
            i = C15136e.m69168eO(adTemplate).adMatrixInfo.adDataV2.splashInfo.interactionInfo.shakeInfo.acceleration;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            i = 7;
        }
        return i;
    }

    /* JADX INFO: renamed from: dZ */
    public static boolean m69046dZ(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.shakeInfo.enable;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: ea */
    public static boolean m69086ea(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.shakeInfo.bidirectionalSwitch;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: dL */
    public static AdMatrixInfo.RotateInfo m69017dL(@NonNull AdTemplate adTemplate) {
        try {
            return C15136e.m69168eO(adTemplate).adMatrixInfo.adDataV2.splashInfo.interactionInfo.rotateInfo;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: dM */
    public static AdMatrixInfo.RotateInfo m69019dM(@NonNull AdTemplate adTemplate) {
        try {
            AdMatrixInfo.AdInteractionInfo adInteractionInfo = m69061do(adTemplate).interactionInfo;
            if (adInteractionInfo != null) {
                return adInteractionInfo.rotateInfo;
            }
            return null;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: dN */
    public static AdMatrixInfo.RotateInfo m69021dN(@NonNull AdTemplate adTemplate) {
        try {
            AdMatrixInfo.AdInteractionInfo adInteractionInfo = m69062dp(adTemplate).interactionInfo;
            if (adInteractionInfo != null) {
                return adInteractionInfo.rotateInfo;
            }
            return null;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: eb */
    public static int m69088eb(@NonNull AdInfo adInfo) {
        try {
            int i = adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.shakeInfo.componentIndex;
            if (i != 2) {
                return 1;
            }
            return i;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return 1;
        }
    }

    /* JADX INFO: renamed from: ec */
    public static boolean m69091ec(@NonNull AdInfo adInfo) {
        AdMatrixInfo.AdInteractionInfo adInteractionInfo = adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo;
        return adInteractionInfo.isMediaDisable && adInteractionInfo.interactiveStyle == 4;
    }

    /* JADX INFO: renamed from: ed */
    public static boolean m69092ed(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle == 2;
    }

    /* JADX INFO: renamed from: ee */
    public static int m69094ee(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle;
    }

    /* JADX INFO: renamed from: ef */
    public static int m69096ef(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle;
    }

    /* JADX INFO: renamed from: eg */
    public static boolean m69099eg(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle == 2;
    }

    /* JADX INFO: renamed from: eh */
    public static boolean m69101eh(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle == 1;
    }

    /* JADX INFO: renamed from: ei */
    public static boolean m69103ei(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle == 1;
    }

    /* JADX INFO: renamed from: ej */
    public static boolean m69105ej(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle == 3;
    }

    /* JADX INFO: renamed from: ek */
    public static boolean m69107ek(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle == 10;
    }

    /* JADX INFO: renamed from: el */
    public static boolean m69109el(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle == 3;
    }

    /* JADX INFO: renamed from: em */
    public static boolean m69111em(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle == 10;
    }

    /* JADX INFO: renamed from: en */
    public static boolean m69113en(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle == 9;
    }

    /* JADX INFO: renamed from: eo */
    public static boolean m69115eo(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle == 12;
    }

    /* JADX INFO: renamed from: ep */
    public static boolean m69117ep(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle == 14;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: eq */
    public static boolean m69119eq(@NonNull AdInfo adInfo) {
        try {
            int i = adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle;
            return i == 4 || i == 9;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: er */
    public static boolean m69121er(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle == 4;
    }

    /* JADX INFO: renamed from: es */
    public static boolean m69123es(@NonNull AdInfo adInfo) {
        return !adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.shakeInfo.clickDisabled;
    }

    /* JADX INFO: renamed from: et */
    public static long m69124et(@NonNull AdInfo adInfo) {
        try {
            long j = adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.switchDefaultTime;
            if (j <= 0) {
                return 1500L;
            }
            return j;
        } catch (Exception unused) {
            return 1500L;
        }
    }

    /* JADX INFO: renamed from: eu */
    public static boolean m69127eu(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.shakeInfo.enable;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ev */
    public static boolean m69129ev(@NonNull AdInfo adInfo) {
        return !adInfo.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.shakeInfo.clickDisabled;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m69138g(@NonNull AdInfo adInfo) {
        return (!adInfo.adRewardInfo.recommendAggregateSwitch || C15132a.m68965de(adInfo) || C15132a.m68861bQ(adInfo)) ? false : true;
    }

    @NonNull
    /* JADX INFO: renamed from: dO */
    private static AdMatrixInfo.BaseMatrixTemplate m69023dO(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.complianceCardInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: dP */
    public static String m69025dP(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = m69139t(adTemplate, m69023dO(adTemplate).templateId);
        return matrixTemplateM69139t != null ? matrixTemplateM69139t.templateUrl : "";
    }

    /* JADX INFO: renamed from: dQ */
    public static boolean m69028dQ(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(m69025dP(adTemplate));
    }

    @NonNull
    /* JADX INFO: renamed from: dR */
    private static AdMatrixInfo.BaseMatrixTemplate m69029dR(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.downloadConfirmCardInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: dS */
    public static String m69032dS(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = m69139t(adTemplate, m69029dR(adTemplate).templateId);
        return matrixTemplateM69139t != null ? matrixTemplateM69139t.templateUrl : "";
    }

    /* JADX INFO: renamed from: dT */
    public static boolean m69034dT(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(m69032dS(adTemplate));
    }

    /* JADX INFO: renamed from: dU */
    public static AdMatrixInfo.MerchantLiveReservationInfo m69035dU(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.merchantLiveReservationInfo;
    }

    /* JADX INFO: renamed from: dV */
    public static AdMatrixInfo.FullScreenInfo m69037dV(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.fullScreenInfo;
    }

    /* JADX INFO: renamed from: dW */
    public static AdMatrixInfo.SplashPlayCardTKInfo m69039dW(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.splashPlayCardTKInfo;
    }

    /* JADX INFO: renamed from: dX */
    public static long m69041dX(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.splashPlayCardTKInfo.tkTimeout;
    }

    /* JADX INFO: renamed from: dY */
    public static int m69043dY(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.splashPlayCardTKInfo.renderType;
    }

    /* JADX INFO: renamed from: dZ */
    public static AdMatrixInfo.AdBannerTKInfo m69045dZ(@NonNull AdTemplate adTemplate) {
        return m68991cO(adTemplate).adDataV2.bannerTKInfo;
    }

    /* JADX INFO: renamed from: ea */
    public static boolean m69087ea(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        return (m69138g(adInfoM69168eO) || C15136e.m69180fa(adTemplate) || m68997cU(adTemplate).cardType == 4 || C15136e.m69168eO(adTemplate).adStyleInfo2.playDetailInfo.detailCommonInfo.rewardInteractionType > 0 || adInfoM69168eO.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.interactiveStyle != 2) ? false : true;
    }

    /* JADX INFO: renamed from: eb */
    public static boolean m69089eb(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        return (m69138g(adInfoM69168eO) || C15136e.m69180fa(adTemplate) || m68997cU(adTemplate).cardType == 4 || C15136e.m69168eO(adTemplate).adStyleInfo2.playDetailInfo.detailWebCardInfo.cardType == 4 || adInfoM69168eO.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.interactiveStyle != 2) ? false : true;
    }

    /* JADX INFO: renamed from: ew */
    public static float m69130ew(@NonNull AdInfo adInfo) {
        int i;
        try {
            i = adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.shakeInfo.acceleration;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            i = 7;
        }
        return i;
    }

    /* JADX INFO: renamed from: ex */
    public static boolean m69133ex(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.shakeInfo.enable;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: ey */
    public static boolean m69135ey(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.shakeInfo.bidirectionalSwitch;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: ez */
    public static float m69136ez(@NonNull AdInfo adInfo) {
        int i;
        try {
            i = adInfo.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.shakeInfo.acceleration;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            i = 7;
        }
        return i;
    }

    /* JADX INFO: renamed from: eA */
    public static boolean m69073eA(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.shakeInfo.bidirectionalSwitch;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: eB */
    public static String m69074eB(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.shakeInfo.title;
    }

    /* JADX INFO: renamed from: eC */
    public static String m69075eC(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.shakeInfo.title;
    }

    /* JADX INFO: renamed from: eD */
    public static String m69076eD(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.shakeInfo.subtitle;
    }

    /* JADX INFO: renamed from: eE */
    public static String m69077eE(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.shakeInfo.subtitle;
    }

    /* JADX INFO: renamed from: eF */
    public static AdMatrixInfo.DownloadTexts m69078eF(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.splashActionBarInfo.downloadTexts;
    }

    /* JADX INFO: renamed from: eG */
    public static AdMatrixInfo.DownloadTexts m69079eG(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.splashActionBarInfo.downloadTexts;
    }

    /* JADX INFO: renamed from: eH */
    public static boolean m69080eH(@NonNull AdInfo adInfo) {
        for (AdMatrixInfo.MatrixTag matrixTag : adInfo.adMatrixInfo.tag) {
            if ("playEndClose".equals(matrixTag.type)) {
                return matrixTag.isHide;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: eI */
    public static boolean m69081eI(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.neoTKInfo.renderType == 1;
    }

    /* JADX INFO: renamed from: a */
    public static int m68990a(boolean z, @NonNull AdInfo adInfo) {
        if (z) {
            return adInfo.adMatrixInfo.adDataV2.neoTKInfo.renderType;
        }
        return adInfo.adMatrixInfo.adDataV2.fullScreenInfo.renderType;
    }

    /* JADX INFO: renamed from: eJ */
    public static boolean m69082eJ(@NonNull AdInfo adInfo) {
        return (C15132a.m68861bQ(adInfo) || TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.preLandingPageTKInfo.templateId)) ? false : true;
    }

    /* JADX INFO: renamed from: eK */
    public static int m69083eK(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.preLandingPageTKInfo.preLandingPageShowType;
    }

    /* JADX INFO: renamed from: eL */
    public static String m69084eL(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.videoLiveTKInfo.templateId;
    }

    @Nullable
    /* JADX INFO: renamed from: ec */
    public static AdMatrixInfo.PreLandingPageTKInfo m69090ec(@NonNull AdTemplate adTemplate) {
        return C15136e.m69168eO(adTemplate).adMatrixInfo.adDataV2.preLandingPageTKInfo;
    }

    /* JADX INFO: renamed from: ed */
    public static boolean m69093ed(@NonNull AdTemplate adTemplate) {
        return m68993cQ(adTemplate).installedActivateInfo.cardSwitch;
    }

    /* JADX INFO: renamed from: ee */
    public static long m69095ee(@NonNull AdTemplate adTemplate) {
        long j = m68993cQ(adTemplate).installedActivateInfo.showTime;
        if (j > 0) {
            return j;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: eM */
    public static boolean m69085eM(@NonNull AdInfo adInfo) {
        return C15132a.m68880bj(adInfo) && !TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.videoImageTKInfo.templateId);
    }

    /* JADX INFO: renamed from: ef */
    public static String m69097ef(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).topFloorTKInfo.templateId;
    }

    /* JADX INFO: renamed from: eg */
    public static String m69098eg(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).neoTKInfo.templateId;
    }

    /* JADX INFO: renamed from: eh */
    public static String m69100eh(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).videoLiveTKInfo.templateId;
    }

    /* JADX INFO: renamed from: ei */
    public static String m69102ei(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).innerEcLiveTKInfo.templateId;
    }

    /* JADX INFO: renamed from: ej */
    public static String m69104ej(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).videoImageTKInfo.templateId;
    }

    /* JADX INFO: renamed from: ek */
    public static String m69106ek(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).fullScreenInfo.templateId;
    }

    /* JADX INFO: renamed from: el */
    public static String m69108el(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).rewardVideoTaskInfo.templateId;
    }

    /* JADX INFO: renamed from: em */
    public static String m69110em(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).splashPlayCardTKInfo.templateId;
    }

    /* JADX INFO: renamed from: en */
    public static String m69112en(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).splashEndCardTKInfo.templateId;
    }

    /* JADX INFO: renamed from: eo */
    public static String m69114eo(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).bannerTKInfo.templateId;
    }

    /* JADX INFO: renamed from: ep */
    public static String m69116ep(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).interstitialCardInfo.templateId;
    }

    /* JADX INFO: renamed from: eq */
    public static String m69118eq(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).confirmTKInfo.templateId;
    }

    /* JADX INFO: renamed from: er */
    public static String m69120er(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).activityTKInfo.templateId;
    }

    /* JADX INFO: renamed from: es */
    public static String m69122es(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).rewardWebTaskCloseInfo.templateId;
    }

    /* JADX INFO: renamed from: et */
    public static String m69125et(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).rewardVideoInteractInfo.templateId;
    }

    /* JADX INFO: renamed from: eu */
    public static String m69126eu(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).pushTKInfo.templateId;
    }

    /* JADX INFO: renamed from: ev */
    public static String m69128ev(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).preLandingPageTKInfo.templateId;
    }

    /* JADX INFO: renamed from: ew */
    public static String m69131ew(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).feedTKCardInfo.templateId;
    }

    /* JADX INFO: renamed from: ex */
    public static String m69132ex(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).drawTKCardInfo.templateId;
    }

    /* JADX INFO: renamed from: ey */
    public static int m69134ey(AdTemplate adTemplate) {
        return m68993cQ(adTemplate).innerEcAuthInfo.cancelClosureAuthTime;
    }
}
