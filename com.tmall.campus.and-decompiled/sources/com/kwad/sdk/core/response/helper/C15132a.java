package com.kwad.sdk.core.response.helper;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.api.model.KSAdInfoData;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdCouponReceiveParam;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.C15142b;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15563ar;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.utils.C15600bz;
import com.taobao.android.weex_framework.MUSAppMonitor;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.response.helper.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15132a {
    /* JADX INFO: renamed from: L */
    public static long m68774L(@NonNull AdInfo adInfo) {
        return adInfo.adBaseInfo.creativeId;
    }

    /* JADX INFO: renamed from: M */
    public static String m68775M(@NonNull AdInfo adInfo) {
        return m68872bb(adInfo).materialUrl;
    }

    /* JADX INFO: renamed from: N */
    public static int m68776N(@NonNull AdInfo adInfo) {
        if (m68881bk(adInfo) == 2) {
            return m68871ba(adInfo).videoDuration;
        }
        return m68872bb(adInfo).videoDuration;
    }

    /* JADX INFO: renamed from: O */
    public static long m68778O(@NonNull AdInfo adInfo) {
        int i;
        if (m68881bk(adInfo) == 2) {
            i = m68871ba(adInfo).videoDuration;
        } else {
            i = m68872bb(adInfo).videoDuration;
        }
        return ((long) i) * 1000;
    }

    /* JADX INFO: renamed from: P */
    public static AdInfo.AdMaterialInfo.MaterialFeature m68779P(@NonNull AdInfo adInfo) {
        List<AdInfo.AdMaterialInfo.MaterialFeature> list = adInfo.adMaterialInfo.materialFeatureList;
        if (C15563ar.m71002Z(list)) {
            return list.get(0);
        }
        return new AdInfo.AdMaterialInfo.MaterialFeature();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /* JADX INFO: renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m68780Q(@NonNull AdInfo adInfo) {
        int iM68881bk = m68881bk(adInfo);
        if (iM68881bk == 1) {
            for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfo.adMaterialInfo.materialFeatureList) {
                if (materialFeature.featureType == 1 && !TextUtils.isEmpty(materialFeature.firstFrame)) {
                    return materialFeature.firstFrame;
                }
            }
        } else if (iM68881bk == 2 || iM68881bk == 3) {
            for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature2 : adInfo.adMaterialInfo.materialFeatureList) {
                if (materialFeature2.featureType == 2 && !TextUtils.isEmpty(materialFeature2.firstFrame)) {
                    return materialFeature2.firstFrame;
                }
            }
            while (r0.hasNext()) {
            }
        } else if (iM68881bk != 8) {
            return "";
        }
        for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature3 : adInfo.adMaterialInfo.materialFeatureList) {
            if (materialFeature3.featureType == 3 && !TextUtils.isEmpty(materialFeature3.firstFrame)) {
                return materialFeature3.firstFrame;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: R */
    public static boolean m68781R(@NonNull AdInfo adInfo) {
        return adInfo.adConversionInfo.supportThirdDownload == 1;
    }

    /* JADX INFO: renamed from: S */
    public static int m68782S(@NonNull AdInfo adInfo) {
        return m68872bb(adInfo).videoWidth;
    }

    /* JADX INFO: renamed from: T */
    public static int m68783T(@NonNull AdInfo adInfo) {
        return m68872bb(adInfo).videoHeight;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m68790a(AdInfo.SmallAppJumpInfo smallAppJumpInfo) {
        return (smallAppJumpInfo == null || TextUtils.isEmpty(smallAppJumpInfo.mediaSmallAppId) || TextUtils.isEmpty(smallAppJumpInfo.originId) || TextUtils.isEmpty(smallAppJumpInfo.smallAppJumpUrl)) ? false : true;
    }

    /* JADX INFO: renamed from: U */
    public static boolean m68784U(@NonNull AdInfo adInfo) {
        AdInfo.SmallAppJumpInfo smallAppJumpInfo = adInfo.adConversionInfo.smallAppJumpInfo;
        return smallAppJumpInfo == null || TextUtils.isEmpty(smallAppJumpInfo.mediaSmallAppId);
    }

    /* JADX INFO: renamed from: V */
    public static boolean m68785V(@NonNull AdInfo adInfo) {
        return adInfo.adConversionInfo.webUriSourceType == 2;
    }

    /* JADX INFO: renamed from: W */
    public static boolean m68786W(AdInfo adInfo) {
        return adInfo.adConversionInfo.appSecondConfirmationSwitch;
    }

    @Nullable
    /* JADX INFO: renamed from: X */
    public static List<Integer> m68787X(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.dynamicAdStyleInfo.slideInfo.angle;
    }

    /* JADX INFO: renamed from: Y */
    public static boolean m68788Y(AdInfo adInfo) {
        return adInfo.adConversionInfo.h5SecondConfirmationSwitch;
    }

    /* JADX INFO: renamed from: Z */
    public static boolean m68789Z(@NonNull AdInfo adInfo) {
        AdInfo.AdMaterialInfo.MaterialFeature materialFeatureM68872bb = m68872bb(adInfo);
        return materialFeatureM68872bb.videoWidth <= materialFeatureM68872bb.videoHeight;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    @Deprecated
    /* JADX INFO: renamed from: aa */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m68817aa(@NonNull AdInfo adInfo) {
        int iM68881bk = m68881bk(adInfo);
        if (iM68881bk == 1) {
            for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfo.adMaterialInfo.materialFeatureList) {
                if (materialFeature.featureType == 1 && !TextUtils.isEmpty(materialFeature.coverUrl)) {
                    return materialFeature.coverUrl;
                }
            }
        } else if (iM68881bk == 2 || iM68881bk == 3) {
            for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature2 : adInfo.adMaterialInfo.materialFeatureList) {
                if (materialFeature2.featureType == 2) {
                    if (!TextUtils.isEmpty(materialFeature2.materialUrl)) {
                        return materialFeature2.materialUrl;
                    }
                    if (!TextUtils.isEmpty(materialFeature2.coverUrl)) {
                        return materialFeature2.coverUrl;
                    }
                }
            }
            while (r0.hasNext()) {
            }
        } else if (iM68881bk != 8) {
            return "";
        }
        for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature3 : adInfo.adMaterialInfo.materialFeatureList) {
            if (materialFeature3.featureType == 3 && !TextUtils.isEmpty(materialFeature3.coverUrl)) {
                return materialFeature3.coverUrl;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: ab */
    public static String m68818ab(@NonNull AdInfo adInfo) {
        int iM68881bk = m68881bk(adInfo);
        if (iM68881bk != 1) {
            if (iM68881bk == 2 || iM68881bk == 3) {
                for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfo.adMaterialInfo.materialFeatureList) {
                    if (materialFeature.featureType == 2 && !TextUtils.isEmpty(materialFeature.blurBackgroundUrl)) {
                        return materialFeature.blurBackgroundUrl;
                    }
                }
            } else {
                return "";
            }
        }
        return m68874bd(adInfo).blurBackgroundUrl;
    }

    /* JADX INFO: renamed from: ac */
    private static int m68819ac(@NonNull AdInfo adInfo) {
        return m68872bb(adInfo).width;
    }

    /* JADX INFO: renamed from: ad */
    private static int m68820ad(@NonNull AdInfo adInfo) {
        return m68872bb(adInfo).height;
    }

    /* JADX INFO: renamed from: ae */
    public static long m68821ae(@NonNull AdInfo adInfo) {
        return m68872bb(adInfo).photoId;
    }

    /* JADX INFO: renamed from: y */
    public static String m68989y(int i, String str) {
        if (str == null) {
            str = "下载中  %s%%";
        }
        return String.format(str, Integer.valueOf(i));
    }

    @Deprecated
    /* JADX INFO: renamed from: eF */
    public static String m68987eF(int i) {
        return m68989y(i, "下载中  %s%%");
    }

    /* JADX INFO: renamed from: eG */
    public static String m68988eG(int i) {
        return "继续下载 " + i + "%";
    }

    /* JADX INFO: renamed from: Nx */
    public static String m68777Nx() {
        return "继续下载";
    }

    /* JADX INFO: renamed from: cK */
    public static String m68907cK(AdTemplate adTemplate) {
        SceneImpl sceneImpl;
        if (adTemplate != null && (sceneImpl = adTemplate.mAdScene) != null && sceneImpl.getAdStyle() == 2 && !m68924cX(C15136e.m69168eO(adTemplate)) && !m68925cY(C15136e.m69168eO(adTemplate))) {
            return "安装获取奖励";
        }
        if (adTemplate == null) {
            return "立即安装";
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (TextUtils.isEmpty(adInfoM69168eO.adBaseInfo.installAppLabel)) {
            return "立即安装";
        }
        return adInfoM69168eO.adBaseInfo.installAppLabel;
    }

    /* JADX INFO: renamed from: cL */
    public static boolean m68910cL(AdTemplate adTemplate) {
        return C15136e.m69168eO(adTemplate).adBaseInfo.apiExpParam.aggregateMiddlePageShowPathSwitch;
    }

    /* JADX INFO: renamed from: cM */
    public static String m68911cM(AdTemplate adTemplate) {
        return C15136e.m69168eO(adTemplate).adMatrixInfo.adDataV2.rewardWebTaskCloseInfo.templateId;
    }

    /* JADX INFO: renamed from: af */
    public static String m68822af(@Nullable AdInfo adInfo) {
        if (adInfo == null || TextUtils.isEmpty(adInfo.adBaseInfo.openAppLabel)) {
            return "立即打开";
        }
        return adInfo.adBaseInfo.openAppLabel;
    }

    /* JADX INFO: renamed from: ag */
    public static long m68823ag(@NonNull AdInfo adInfo) {
        return adInfo.adRewardInfo.rewardTime;
    }

    /* JADX INFO: renamed from: ah */
    public static long m68824ah(@NonNull AdInfo adInfo) {
        AdInfo.AdMaterialInfo.MaterialFeature materialFeature;
        int iMin = adInfo.adRewardInfo.rewardTime;
        if (adInfo.adMaterialInfo.materialFeatureList.size() > 0 && (materialFeature = adInfo.adMaterialInfo.materialFeatureList.get(0)) != null) {
            int i = materialFeature.videoDuration;
            long j = materialFeature.videoDurationMs;
            if (i > 0) {
                iMin = Math.min(iMin, i);
            } else if (j > 0) {
                iMin = Math.min(iMin, (int) (j / 1000));
            }
        }
        return iMin;
    }

    /* JADX INFO: renamed from: ai */
    public static int m68825ai(@NonNull AdInfo adInfo) {
        return adInfo.adRewardInfo.skipShowTime;
    }

    /* JADX INFO: renamed from: aj */
    public static long m68826aj(@NonNull AdInfo adInfo) {
        return ((long) adInfo.adRewardInfo.skipShowTime) * 1000;
    }

    /* JADX INFO: renamed from: ak */
    public static long m68827ak(@NonNull AdInfo adInfo) {
        return ((long) adInfo.adRewardInfo.rewardTime) * 1000;
    }

    /* JADX INFO: renamed from: al */
    private static int m68828al(@NonNull AdInfo adInfo) {
        AdInfo.AdStyleConfInfo adStyleConfInfo = adInfo.adStyleConfInfo;
        if (adStyleConfInfo != null) {
            return adStyleConfInfo.rewardSkipConfirmSwitch;
        }
        C14994c.m68256w("AdInfoHelper", "adInfo.adStyleConfInfo is null");
        return 1;
    }

    /* JADX INFO: renamed from: am */
    public static boolean m68829am(@NonNull AdInfo adInfo) {
        AdInfo.NativeAdShakeInfo nativeAdShakeInfo;
        AdInfo.NativeAdInfo nativeAdInfo = adInfo.adStyleConfInfo.nativeAdInfo;
        if (nativeAdInfo != null && (nativeAdShakeInfo = nativeAdInfo.shakeInfo) != null) {
            return nativeAdShakeInfo.enableShake;
        }
        C14994c.m68256w("AdInfoHelper", "adInfo.adStyleConfInfo.nativeAdInfo is null");
        return false;
    }

    /* JADX INFO: renamed from: an */
    public static int m68830an(@NonNull AdInfo adInfo) {
        AdInfo.NativeAdInfo nativeAdInfo = adInfo.adStyleConfInfo.nativeAdInfo;
        if (nativeAdInfo != null) {
            return nativeAdInfo.shakeInfo.acceleration;
        }
        C14994c.m68256w("AdInfoHelper", "adInfo.adStyleConfInfo.nativeAdInfo is null");
        return 2;
    }

    /* JADX INFO: renamed from: ao */
    public static boolean m68831ao(@NonNull AdInfo adInfo) {
        return m68828al(adInfo) != 0;
    }

    /* JADX INFO: renamed from: ap */
    public static long m68832ap(@NonNull AdInfo adInfo) {
        AdInfo.AdStyleConfInfo adStyleConfInfo = adInfo.adStyleConfInfo;
        if (adStyleConfInfo != null) {
            return ((long) adStyleConfInfo.fullScreenSkipShowTime) * 1000;
        }
        C14994c.m68256w("AdInfoHelper", "adInfo.adStyleConfInfo is null");
        return 5000L;
    }

    /* JADX INFO: renamed from: aq */
    public static long m68833aq(@NonNull AdInfo adInfo) {
        AdInfo.AdStyleConfInfo adStyleConfInfo = adInfo.adStyleConfInfo;
        if (adStyleConfInfo != null) {
            return adStyleConfInfo.closeDelaySeconds * 1000;
        }
        C14994c.m68256w("AdInfoHelper", "adInfo.adStyleConfInfo is null");
        return 0L;
    }

    /* JADX INFO: renamed from: ar */
    public static int m68834ar(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adStyleConfInfo.slideConvertInfo.convertDistance;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: as */
    public static String m68835as(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adStyleConfInfo.slideConvertInfo.convertSlideDirection;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return MUSAppMonitor.AvailErrorCode.TEMPLATE_ERROR;
        }
    }

    /* JADX INFO: renamed from: at */
    public static int m68836at(@NonNull AdInfo adInfo) {
        return adInfo.adStyleConfInfo.adShowVideoH5Info.showPageType;
    }

    /* JADX INFO: renamed from: au */
    public static boolean m68837au(@NonNull AdInfo adInfo) {
        return adInfo.adStyleConfInfo.adShowVideoH5Info.videoAutoLoopAtH5;
    }

    /* JADX INFO: renamed from: av */
    public static boolean m68838av(@NonNull AdInfo adInfo) {
        return adInfo.adStyleConfInfo.adShowVideoH5Info.videoMutedAtH5;
    }

    /* JADX INFO: renamed from: aw */
    public static boolean m68839aw(@NonNull AdInfo adInfo) {
        return adInfo.adStyleConfInfo.adShowVideoH5Info.videoClickAtH5;
    }

    /* JADX INFO: renamed from: ax */
    public static long m68840ax(@NonNull AdInfo adInfo) {
        AdInfo.AdStyleConfInfo adStyleConfInfo = adInfo.adStyleConfInfo;
        if (adStyleConfInfo != null) {
            return adStyleConfInfo.playableCloseSeconds * 1000;
        }
        C14994c.m68256w("AdInfoHelper", "adInfo.adStyleConfInfo is null");
        return 0L;
    }

    /* JADX INFO: renamed from: ay */
    public static boolean m68841ay(@NonNull AdInfo adInfo) {
        return !m68802aL(adInfo) && m68842az(adInfo);
    }

    /* JADX INFO: renamed from: az */
    public static boolean m68842az(@NonNull AdInfo adInfo) {
        if (adInfo.adRewardInfo.showLandingPage == 1) {
            return ((m68811aU(adInfo) && m68810aT(adInfo) == 1) || m68965de(adInfo)) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: aA */
    public static String m68791aA(@NonNull AdInfo adInfo) {
        return adInfo.adBaseInfo.adDescription;
    }

    /* JADX INFO: renamed from: aB */
    public static String m68792aB(@NonNull AdInfo adInfo) {
        return adInfo.adBaseInfo.appName;
    }

    /* JADX INFO: renamed from: aC */
    private static String m68793aC(@NonNull AdInfo adInfo) {
        return adInfo.adBaseInfo.realAppName;
    }

    /* JADX INFO: renamed from: aD */
    public static String m68794aD(@NonNull AdInfo adInfo) {
        return adInfo.adBaseInfo.productName;
    }

    /* JADX INFO: renamed from: aE */
    public static String m68795aE(AdInfo adInfo) {
        AdInfo.AdBaseInfo adBaseInfo;
        if (adInfo == null || (adBaseInfo = adInfo.adBaseInfo) == null) {
            return null;
        }
        return adBaseInfo.appPackageName;
    }

    /* JADX INFO: renamed from: aF */
    public static String m68796aF(@NonNull AdInfo adInfo) {
        return adInfo.adBaseInfo.appDownloadCountDesc;
    }

    /* JADX INFO: renamed from: aG */
    public static float m68797aG(@NonNull AdInfo adInfo) {
        int i = adInfo.adBaseInfo.appScore;
        if (i <= 0) {
            return 0.0f;
        }
        return i / 10.0f;
    }

    /* JADX INFO: renamed from: aH */
    public static boolean m68798aH(@NonNull AdInfo adInfo) {
        return adInfo.adBaseInfo.enableClientProofreadTime;
    }

    /* JADX INFO: renamed from: aI */
    public static float m68799aI(@NonNull AdInfo adInfo) {
        float f = adInfo.adBaseInfo.appScore;
        if (f < 30.0f) {
            return 3.0f;
        }
        if (f < 35.0f) {
            return 3.5f;
        }
        if (f < 40.0f) {
            return 4.0f;
        }
        return f < 45.0f ? 4.5f : 5.0f;
    }

    /* JADX INFO: renamed from: aJ */
    public static String m68800aJ(AdInfo adInfo) {
        if (C15592br.isNullString(adInfo.adBaseInfo.adSourceDescription)) {
            return "广告";
        }
        return adInfo.adBaseInfo.adSourceDescription;
    }

    /* JADX INFO: renamed from: aK */
    public static String m68801aK(@Nullable AdInfo adInfo) {
        if (adInfo == null) {
            return "立即下载";
        }
        String str = adInfo.adBaseInfo.adActionDescription;
        if (TextUtils.isEmpty(str)) {
            return m68802aL(adInfo) ? "立即下载" : "查看详情";
        }
        return str;
    }

    /* JADX INFO: renamed from: aL */
    public static boolean m68802aL(@NonNull AdInfo adInfo) {
        return m68813aW(adInfo) == 1;
    }

    /* JADX INFO: renamed from: aM */
    public static boolean m68803aM(@NonNull AdInfo adInfo) {
        return adInfo.adStyleConfInfo.rewardVideoInteractSwitch && !TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.rewardVideoInteractInfo.templateId);
    }

    /* JADX INFO: renamed from: aN */
    public static int m68804aN(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.rewardVideoInteractInfo.intervalShow;
    }

    /* JADX INFO: renamed from: aO */
    public static int m68805aO(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.rewardVideoInteractInfo.dayMaxLimit;
    }

    /* JADX INFO: renamed from: aP */
    public static int m68806aP(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.rewardVideoInteractInfo.showTime;
    }

    /* JADX INFO: renamed from: aQ */
    public static int m68807aQ(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.rewardVideoInteractInfo.rewardTime;
    }

    /* JADX INFO: renamed from: aR */
    public static int m68808aR(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.rewardVideoTaskInfo.showTime;
    }

    /* JADX INFO: renamed from: aS */
    public static int m68809aS(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.rewardVideoTaskInfo.thresholdTime;
    }

    /* JADX INFO: renamed from: aT */
    public static int m68810aT(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.rewardVideoTaskInfo.taskType;
    }

    /* JADX INFO: renamed from: aU */
    public static boolean m68811aU(@NonNull AdInfo adInfo) {
        return !TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.rewardVideoTaskInfo.templateId);
    }

    /* JADX INFO: renamed from: aV */
    public static boolean m68812aV(@NonNull AdInfo adInfo) {
        return adInfo.downloadSafeInfo.complianceInfo != null && m68802aL(adInfo) && adInfo.downloadSafeInfo.complianceInfo.titleBarTextSwitch == 1;
    }

    /* JADX INFO: renamed from: aW */
    public static int m68813aW(@NonNull AdInfo adInfo) {
        int i = adInfo.adBaseInfo.adOperationType;
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: aX */
    public static int m68814aX(@NonNull AdInfo adInfo) {
        return adInfo.adBaseInfo.ecpm;
    }

    /* JADX INFO: renamed from: aY */
    public static String m68815aY(@NonNull AdInfo adInfo) {
        InterfaceC15528f interfaceC15528f = (InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class);
        Context context = interfaceC15528f == null ? null : interfaceC15528f.getContext();
        if (TextUtils.isEmpty(adInfo.adConversionInfo.h5Url)) {
            return "";
        }
        return C15557al.m70963d(context, adInfo.adConversionInfo.h5Url, m68798aH(adInfo));
    }

    /* JADX INFO: renamed from: aZ */
    public static int m68816aZ(@NonNull AdInfo adInfo) {
        return adInfo.adConversionInfo.h5Type;
    }

    @NonNull
    /* JADX INFO: renamed from: ba */
    public static AdInfo.AdMaterialInfo.MaterialFeature m68871ba(@NonNull AdInfo adInfo) {
        for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfo.adMaterialInfo.materialFeatureList) {
            if (materialFeature != null && materialFeature.featureType == 2 && !TextUtils.isEmpty(materialFeature.materialUrl)) {
                return materialFeature;
            }
        }
        C14994c.m68256w("AdInfoHelper", "getImageMaterialFeature in null");
        return new AdInfo.AdMaterialInfo.MaterialFeature();
    }

    @NonNull
    /* JADX INFO: renamed from: bb */
    public static AdInfo.AdMaterialInfo.MaterialFeature m68872bb(@NonNull AdInfo adInfo) {
        for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfo.adMaterialInfo.materialFeatureList) {
            if (materialFeature != null && materialFeature.featureType == 1 && !TextUtils.isEmpty(materialFeature.materialUrl)) {
                return materialFeature;
            }
        }
        C14994c.m68256w("AdInfoHelper", "getVideoMaterialFeature in null");
        return new AdInfo.AdMaterialInfo.MaterialFeature();
    }

    /* JADX INFO: renamed from: bc */
    public static boolean m68873bc(AdInfo adInfo) {
        AdInfo.AdMaterialInfo.MaterialFeature materialFeatureM68871ba;
        if (m68879bi(adInfo)) {
            materialFeatureM68871ba = m68872bb(adInfo);
        } else {
            materialFeatureM68871ba = m68871ba(adInfo);
        }
        return materialFeatureM68871ba.height > materialFeatureM68871ba.width;
    }

    @NonNull
    /* JADX INFO: renamed from: bd */
    public static AdInfo.AdMaterialInfo.MaterialFeature m68874bd(@NonNull AdInfo adInfo) {
        List<AdInfo.AdMaterialInfo.MaterialFeature> list = adInfo.adMaterialInfo.materialFeatureList;
        AdInfo.AdMaterialInfo.MaterialFeature materialFeature = list.size() > 0 ? list.get(0) : null;
        return materialFeature == null ? new AdInfo.AdMaterialInfo.MaterialFeature() : materialFeature;
    }

    /* JADX INFO: renamed from: be */
    public static boolean m68875be(AdInfo adInfo) {
        AdInfo.AdMaterialInfo.MaterialFeature materialFeatureM68872bb = m68872bb(adInfo);
        return materialFeatureM68872bb.height > materialFeatureM68872bb.width;
    }

    /* JADX INFO: renamed from: bf */
    public static String m68876bf(AdInfo adInfo) {
        return adInfo.adPreloadInfo.preloadId;
    }

    @NonNull
    /* JADX INFO: renamed from: bg */
    public static List<String> m68877bg(@NonNull AdInfo adInfo) {
        ArrayList arrayList = new ArrayList();
        int iM68881bk = m68881bk(adInfo);
        if (iM68881bk != 2 && iM68881bk != 3) {
            return arrayList;
        }
        for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfo.adMaterialInfo.materialFeatureList) {
            if (materialFeature.featureType == 2 && !TextUtils.isEmpty(materialFeature.materialUrl)) {
                arrayList.add(materialFeature.materialUrl);
            }
        }
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: bh */
    public static String m68878bh(@NonNull AdInfo adInfo) {
        if (m68879bi(adInfo)) {
            return m68775M(adInfo);
        }
        List<String> listM68877bg = m68877bg(adInfo);
        if (listM68877bg.size() > 0) {
            return listM68877bg.get(0);
        }
        return "";
    }

    /* JADX INFO: renamed from: bi */
    public static boolean m68879bi(@NonNull AdInfo adInfo) {
        return m68881bk(adInfo) == 1;
    }

    /* JADX INFO: renamed from: bj */
    public static boolean m68880bj(@NonNull AdInfo adInfo) {
        return m68871ba(adInfo).featureType == 2;
    }

    /* JADX INFO: renamed from: bk */
    public static int m68881bk(AdInfo adInfo) {
        int i = adInfo.adMaterialInfo.materialType;
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                if (i != 5) {
                    return i != 8 ? 0 : 8;
                }
                return 3;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: bl */
    public static int m68882bl(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.actionBarInfo.cardType;
    }

    /* JADX INFO: renamed from: bm */
    public static int m68883bm(AdInfo adInfo) {
        AdInfo.AdLiveTypeInfo adLiveTypeInfo;
        AdInfo.AdDrawInfo adDrawInfo = adInfo.adDrawInfo;
        if (adDrawInfo == null || (adLiveTypeInfo = adDrawInfo.liveTypeInfo) == null) {
            return 7;
        }
        return adLiveTypeInfo.actionbarCardType;
    }

    /* JADX INFO: renamed from: bn */
    public static String m68884bn(AdInfo adInfo) {
        return adInfo.adBaseInfo.liveStreamId;
    }

    /* JADX INFO: renamed from: bo */
    public static boolean m68885bo(AdInfo adInfo) {
        return adInfo.adMaterialInfo.materialType == 1;
    }

    /* JADX INFO: renamed from: bp */
    public static boolean m68886bp(AdInfo adInfo) {
        return adInfo.adConversionInfo.needDeeplinkReplaceAdapta;
    }

    /* JADX INFO: renamed from: bq */
    public static boolean m68887bq(AdInfo adInfo) {
        return adInfo.adConversionInfo.interceptH5JumpAppMkt;
    }

    /* JADX INFO: renamed from: br */
    public static int m68888br(AdInfo adInfo) {
        return adInfo.adConversionInfo.interceptH5JumpTimeOut;
    }

    /* JADX INFO: renamed from: bs */
    public static boolean m68889bs(AdInfo adInfo) {
        return adInfo.adConversionInfo.isSupportKeepPlaying;
    }

    /* JADX INFO: renamed from: bt */
    public static long m68890bt(AdInfo adInfo) {
        return adInfo.adConversionInfo.keepPlayingBackOffTime;
    }

    /* JADX INFO: renamed from: bu */
    public static boolean m68891bu(AdInfo adInfo) {
        return new JSONObject(adInfo.adBaseInfo.videoPlayedNSConfig).length() != 0;
    }

    @Nullable
    /* JADX INFO: renamed from: bv */
    public static List<Integer> m68892bv(@NonNull AdInfo adInfo) {
        String str = adInfo.adBaseInfo.videoPlayedNS;
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            try {
                for (String str2 : str.split(SymbolExpUtil.SYMBOL_COMMA)) {
                    int i = Integer.parseInt(str2);
                    if (i > 0) {
                        arrayList.add(Integer.valueOf(i));
                    }
                }
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(3);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m68844b(@NonNull AdInfo adInfo, boolean z) {
        return ((z && m68802aL(adInfo)) || adInfo.adBaseInfo.mABParams.showVideoAtH5 == 0 || C15592br.isNullString(m68815aY(adInfo))) ? false : true;
    }

    @NonNull
    /* JADX INFO: renamed from: bw */
    private static int[] m68893bw(@NonNull AdInfo adInfo) {
        int[] iArr = {3, 3, 3};
        String str = adInfo.adBaseInfo.mABParams.drawActionBarTimes;
        if (TextUtils.isEmpty(str)) {
            return iArr;
        }
        try {
            String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
            if (strArrSplit.length < 3) {
                return iArr;
            }
            iArr[0] = Integer.parseInt(strArrSplit[0]);
            iArr[1] = Integer.parseInt(strArrSplit[1]);
            iArr[2] = Integer.parseInt(strArrSplit[2]);
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: bx */
    public static int m68894bx(@NonNull AdInfo adInfo) {
        int i = m68893bw(adInfo)[0];
        if (i > 0) {
            return i;
        }
        return 3;
    }

    /* JADX INFO: renamed from: by */
    public static int m68895by(@NonNull AdInfo adInfo) {
        int i = m68893bw(adInfo)[1];
        if (i <= 0) {
            i = 3;
        }
        return i + m68894bx(adInfo);
    }

    /* JADX INFO: renamed from: bz */
    public static int m68896bz(@NonNull AdInfo adInfo) {
        int i = m68893bw(adInfo)[2];
        if (i <= 0) {
            i = 3;
        }
        return i + m68895by(adInfo);
    }

    @NonNull
    /* JADX INFO: renamed from: bA */
    public static C15142b m68845bA(@NonNull AdInfo adInfo) {
        boolean z;
        String strM68780Q = m68780Q(adInfo);
        int iM68782S = m68782S(adInfo);
        int iM68783T = m68783T(adInfo);
        if (C15592br.isNullString(strM68780Q) || C15592br.m71211ig(strM68780Q) || iM68782S == 0 || iM68783T == 0) {
            strM68780Q = m68817aa(adInfo);
            iM68782S = m68819ac(adInfo);
            iM68783T = m68820ad(adInfo);
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        String str = strM68780Q;
        int i = iM68782S;
        int i2 = iM68783T;
        C14994c.m68247d("AdInfoHelper", "frameUrl=" + str + " useCover=" + z2 + " isAd=true");
        return new C15142b(str, i, i2, true, z2);
    }

    /* JADX INFO: renamed from: bB */
    public static String m68846bB(AdInfo adInfo) {
        String str = adInfo.downloadSafeInfo.webPageTipbarText;
        return !TextUtils.isEmpty(str) ? str : "您访问的网站由第三方提供";
    }

    /* JADX INFO: renamed from: bC */
    public static boolean m68847bC(AdInfo adInfo) {
        return adInfo.downloadSafeInfo.secWindowPopSwitch;
    }

    /* JADX INFO: renamed from: bD */
    public static boolean m68848bD(AdInfo adInfo) {
        return adInfo.downloadSafeInfo.secWindowPopNoWifiSwitch;
    }

    /* JADX INFO: renamed from: bE */
    public static int m68849bE(AdInfo adInfo) {
        if (m68802aL(adInfo)) {
            AdInfo.ComplianceInfo complianceInfo = adInfo.downloadSafeInfo.complianceInfo;
            if (complianceInfo == null) {
                return -1;
            }
            return complianceInfo.materialJumpType;
        }
        AdInfo.UnDownloadRegionConf unDownloadRegionConf = adInfo.unDownloadConf.unDownloadRegionConf;
        if (unDownloadRegionConf == null) {
            return -1;
        }
        return unDownloadRegionConf.materialJumpType;
    }

    /* JADX INFO: renamed from: bF */
    public static boolean m68850bF(AdInfo adInfo) {
        return adInfo.downloadSafeInfo.webPageTipbarSwitch;
    }

    /* JADX INFO: renamed from: bG */
    public static int m68851bG(AdInfo adInfo) {
        if (adInfo == null) {
            return 0;
        }
        int i = adInfo.status;
        if (i == 0) {
            return 1;
        }
        if (1 == i || 2 == i || 3 == i || 4 == i) {
            return 2;
        }
        return 8 == i ? 3 : 0;
    }

    /* JADX INFO: renamed from: bH */
    public static int m68852bH(AdInfo adInfo) {
        return adInfo.status;
    }

    @Nullable
    /* JADX INFO: renamed from: bI */
    public static String m68853bI(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.adBaseInfo.corporationName;
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: bJ */
    public static String m68854bJ(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.downloadSafeInfo.permissionInfo;
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: bK */
    public static String m68855bK(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.downloadSafeInfo.appPermissionInfoUrl;
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: bL */
    public static String m68856bL(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.downloadSafeInfo.introductionInfo;
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: bM */
    public static String m68857bM(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.downloadSafeInfo.introductionInfoUrl;
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: bN */
    public static String m68858bN(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.downloadSafeInfo.appPrivacyUrl;
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: bO */
    public static String m68859bO(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.adBaseInfo.appVersion;
        }
        return null;
    }

    /* JADX INFO: renamed from: bP */
    public static long m68860bP(AdInfo adInfo) {
        if (adInfo != null) {
            return adInfo.adBaseInfo.packageSize;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: bQ */
    public static boolean m68861bQ(AdInfo adInfo) {
        AdInfo.AdConversionInfo adConversionInfo;
        if (adInfo != null && (adConversionInfo = adInfo.adConversionInfo) != null) {
            String str = adConversionInfo.playableUrl;
            boolean z = (str == null || adConversionInfo.playableStyleInfo == null || TextUtils.isEmpty(str.trim())) ? false : true;
            if (m68865bU(adInfo) && z) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: bR */
    public static long m68862bR(AdInfo adInfo) {
        AdInfo.AdConversionInfo adConversionInfo;
        if (adInfo == null || (adConversionInfo = adInfo.adConversionInfo) == null) {
            return 0L;
        }
        return adConversionInfo.h5DeeplinkLimitedTimeMs;
    }

    /* JADX INFO: renamed from: bS */
    public static int m68863bS(AdInfo adInfo) {
        AdInfo.AdConversionInfo adConversionInfo;
        if (adInfo == null || (adConversionInfo = adInfo.adConversionInfo) == null) {
            return 0;
        }
        return adConversionInfo.h5DeeplinkLimitedTimeMs;
    }

    /* JADX INFO: renamed from: bT */
    public static long m68864bT(AdInfo adInfo) {
        AdInfo.AdConversionInfo adConversionInfo;
        if (adInfo == null || (adConversionInfo = adInfo.adConversionInfo) == null) {
            return 0L;
        }
        return adConversionInfo.playableDeeplinkLimitedTimeMs;
    }

    /* JADX INFO: renamed from: bU */
    public static boolean m68865bU(AdInfo adInfo) {
        if (C15564as.isOrientationPortrait()) {
            return m68867bW(adInfo);
        }
        return m68866bV(adInfo);
    }

    /* JADX INFO: renamed from: bV */
    private static boolean m68866bV(AdInfo adInfo) {
        AdInfo.AdConversionInfo adConversionInfo;
        AdInfo.PlayableStyleInfo playableStyleInfo;
        if (adInfo == null || (adConversionInfo = adInfo.adConversionInfo) == null || (playableStyleInfo = adConversionInfo.playableStyleInfo) == null) {
            return false;
        }
        int i = playableStyleInfo.playableOrientation;
        return i == 0 || i == 2;
    }

    /* JADX INFO: renamed from: bW */
    private static boolean m68867bW(AdInfo adInfo) {
        AdInfo.AdConversionInfo adConversionInfo;
        AdInfo.PlayableStyleInfo playableStyleInfo;
        if (adInfo == null || (adConversionInfo = adInfo.adConversionInfo) == null || (playableStyleInfo = adConversionInfo.playableStyleInfo) == null) {
            return false;
        }
        int i = playableStyleInfo.playableOrientation;
        return i == 0 || i == 1;
    }

    @Nullable
    /* JADX INFO: renamed from: bX */
    public static String m68868bX(AdInfo adInfo) {
        AdInfo.AdConversionInfo adConversionInfo;
        if (adInfo == null || (adConversionInfo = adInfo.adConversionInfo) == null) {
            return null;
        }
        return adConversionInfo.playableUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: bY */
    public static String m68869bY(AdInfo adInfo) {
        AdInfo.AdConversionInfo adConversionInfo;
        if (adInfo == null || (adConversionInfo = adInfo.adConversionInfo) == null) {
            return null;
        }
        return adConversionInfo.callbackUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: bZ */
    public static String m68870bZ(AdInfo adInfo) {
        AdInfo.AdConversionInfo adConversionInfo;
        if (adInfo == null || (adConversionInfo = adInfo.adConversionInfo) == null) {
            return null;
        }
        return adConversionInfo.callbackUrlInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: ca */
    public static String m68927ca(AdInfo adInfo) {
        String str;
        if (adInfo == null || (str = adInfo.serverExt) == null) {
            return null;
        }
        return str;
    }

    @Nullable
    /* JADX INFO: renamed from: cb */
    public static String m68928cb(AdInfo adInfo) {
        AdInfo.AdConversionInfo adConversionInfo;
        if (adInfo == null || (adConversionInfo = adInfo.adConversionInfo) == null) {
            return null;
        }
        return adConversionInfo.adExt;
    }

    /* JADX INFO: renamed from: cc */
    public static boolean m68929cc(AdInfo adInfo) {
        return adInfo.fullScreenVideoInfo.fullScreenEndCardSwitch;
    }

    /* JADX INFO: renamed from: cd */
    public static boolean m68930cd(AdInfo adInfo) {
        return adInfo.adRewardInfo.rewardVideoEndCardSwitch;
    }

    /* JADX INFO: renamed from: ce */
    public static boolean m68931ce(AdInfo adInfo) {
        AdInfo.AdBannerInfo adBannerInfo;
        return (adInfo == null || (adBannerInfo = adInfo.adBannerInfo) == null || adBannerInfo.videoSoundType != 2) ? false : true;
    }

    /* JADX INFO: renamed from: cf */
    public static boolean m68932cf(AdInfo adInfo) {
        AdInfo.AdBannerInfo adBannerInfo;
        if (adInfo == null || (adBannerInfo = adInfo.adBannerInfo) == null) {
            return false;
        }
        int i = adBannerInfo.videoAutoPlayType;
        return i == 1 || i == 0;
    }

    /* JADX INFO: renamed from: cg */
    public static boolean m68933cg(AdInfo adInfo) {
        AdInfo.AdBannerInfo adBannerInfo;
        return (adInfo == null || (adBannerInfo = adInfo.adBannerInfo) == null || adBannerInfo.videoAutoPlayType != 2) ? false : true;
    }

    /* JADX INFO: renamed from: ch */
    public static boolean m68934ch(AdInfo adInfo) {
        AdInfo.AdFeedInfo adFeedInfo;
        return (adInfo == null || (adFeedInfo = adInfo.adFeedInfo) == null || adFeedInfo.videoSoundType != 2) ? false : true;
    }

    /* JADX INFO: renamed from: ci */
    public static boolean m68935ci(AdInfo adInfo) {
        AdInfo.AdDrawInfo adDrawInfo;
        return (adInfo == null || (adDrawInfo = adInfo.adDrawInfo) == null || adDrawInfo.videoSoundType != 1) ? false : true;
    }

    /* JADX INFO: renamed from: cj */
    public static boolean m68936cj(AdInfo adInfo) {
        AdInfo.AdFeedInfo adFeedInfo;
        if (adInfo == null || (adFeedInfo = adInfo.adFeedInfo) == null) {
            return false;
        }
        int i = adFeedInfo.videoAutoPlayType;
        return i == 1 || i == 0;
    }

    /* JADX INFO: renamed from: ck */
    public static boolean m68937ck(AdInfo adInfo) {
        AdInfo.AdFeedInfo adFeedInfo;
        return (adInfo == null || (adFeedInfo = adInfo.adFeedInfo) == null || adFeedInfo.videoAutoPlayType != 2) ? false : true;
    }

    /* JADX INFO: renamed from: cl */
    public static boolean m68938cl(AdInfo adInfo) {
        AdInfo.AdFeedInfo adFeedInfo;
        return (adInfo == null || (adFeedInfo = adInfo.adFeedInfo) == null || adFeedInfo.videoAutoPlayType != 3) ? false : true;
    }

    /* JADX INFO: renamed from: cm */
    public static boolean m68939cm(AdInfo adInfo) {
        InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
        return (interfaceC15530h == null || !interfaceC15530h.mo70149Gb()) && !TextUtils.isEmpty(m68815aY(adInfo)) && adInfo.adStyleInfo.adBrowseInfo.enableAdBrowse == 1;
    }

    @NonNull
    /* JADX INFO: renamed from: cn */
    public static String m68940cn(@NonNull AdInfo adInfo) {
        String str = adInfo.adStyleInfo.adBrowseInfo.rewardDescription;
        return TextUtils.isEmpty(str) ? "浏览页面" : str;
    }

    /* JADX INFO: renamed from: co */
    public static int m68941co(AdInfo adInfo) {
        if (adInfo == null) {
            return 0;
        }
        return adInfo.adStyleConfInfo.actionBarType;
    }

    /* JADX INFO: renamed from: cp */
    public static int m68942cp(AdInfo adInfo) {
        if (adInfo == null) {
            return 0;
        }
        return adInfo.adStyleConfInfo.endCardType;
    }

    /* JADX INFO: renamed from: cq */
    public static int m68943cq(AdInfo adInfo) {
        if (adInfo == null) {
            return 0;
        }
        return adInfo.adStyleConfInfo.confirmCardType;
    }

    /* JADX INFO: renamed from: cr */
    public static boolean m68944cr(AdInfo adInfo) {
        AdInfo.AdBaseInfo adBaseInfo;
        AdInfo.H5Config h5Config;
        if (adInfo == null || (adBaseInfo = adInfo.adBaseInfo) == null || (h5Config = adBaseInfo.apiExpParam) == null) {
            return false;
        }
        return h5Config.deeplinkOptimizeSwitch;
    }

    @NonNull
    /* JADX INFO: renamed from: cs */
    public static String m68945cs(@NonNull AdInfo adInfo) {
        String strM68794aD;
        if (m68802aL(adInfo)) {
            strM68794aD = m68792aB(adInfo);
        } else {
            strM68794aD = m68794aD(adInfo);
        }
        if (TextUtils.isEmpty(strM68794aD)) {
            strM68794aD = adInfo.advertiserInfo.rawUserName;
        }
        return TextUtils.isEmpty(strM68794aD) ? "可爱的广告君" : strM68794aD;
    }

    @NonNull
    /* JADX INFO: renamed from: ct */
    public static String m68946ct(@NonNull AdInfo adInfo) {
        String strM68793aC = m68793aC(adInfo);
        return TextUtils.isEmpty(strM68793aC) ? "可爱的广告君" : strM68793aC;
    }

    @NonNull
    /* JADX INFO: renamed from: cu */
    public static String m68947cu(@NonNull AdInfo adInfo) {
        return adInfo.advertiserInfo.rawUserName;
    }

    /* JADX INFO: renamed from: cv */
    public static String m68948cv(@NonNull AdInfo adInfo) {
        String str = adInfo.adBaseInfo.appIconUrl;
        return (TextUtils.isEmpty(str) || !m68802aL(adInfo)) ? adInfo.advertiserInfo.portraitUrl : str;
    }

    /* JADX INFO: renamed from: cw */
    public static long m68949cw(@NonNull AdInfo adInfo) {
        return adInfo.advertiserInfo.userId;
    }

    /* JADX INFO: renamed from: cx */
    public static String m68950cx(@NonNull AdInfo adInfo) {
        return C15592br.isNullString(adInfo.adConversionInfo.liveServiceToken) ? "" : adInfo.adConversionInfo.liveServiceToken;
    }

    /* JADX INFO: renamed from: cy */
    public static long m68951cy(@NonNull AdInfo adInfo) {
        return adInfo.adConversionInfo.liveVisitorId;
    }

    @NonNull
    /* JADX INFO: renamed from: cz */
    public static String m68952cz(AdInfo adInfo) {
        AdInfo.AdSplashInfo adSplashInfo;
        String str;
        if (adInfo == null || (adSplashInfo = adInfo.adSplashInfo) == null || (str = adSplashInfo.skipTips) == null || TextUtils.isEmpty(str)) {
            return "跳过";
        }
        return adInfo.adSplashInfo.skipTips;
    }

    /* JADX INFO: renamed from: cA */
    public static AdInfo.CutRuleInfo m68897cA(AdInfo adInfo) {
        return adInfo.adSplashInfo.cutRuleInfo;
    }

    /* JADX INFO: renamed from: cB */
    public static int m68898cB(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashEndCardTKInfo.endCardShowSecond;
    }

    /* JADX INFO: renamed from: cC */
    public static boolean m68899cC(AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashEndCardTKInfo.endCardShowCountDown;
    }

    /* JADX INFO: renamed from: cD */
    public static int m68900cD(@NonNull AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.retainWindowBasedAdShowCount;
    }

    /* JADX INFO: renamed from: cE */
    public static int m68901cE(@NonNull AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.retainWindowDailyShowCount;
    }

    /* JADX INFO: renamed from: cF */
    public static int m68902cF(@NonNull AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.retainWindowStyle;
    }

    /* JADX INFO: renamed from: cG */
    public static String m68903cG(@NonNull AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.retainWindowText;
    }

    /* JADX INFO: renamed from: cH */
    public static int m68904cH(@NonNull AdInfo adInfo) {
        return adInfo.adInsertScreenInfo.cycleAggregateStyle;
    }

    /* JADX INFO: renamed from: cI */
    public static boolean m68905cI(@NonNull AdInfo adInfo) {
        int i = adInfo.adSplashInfo.skipType;
        return i == 2 || i == 3;
    }

    /* JADX INFO: renamed from: cJ */
    public static boolean m68906cJ(@Nullable AdInfo adInfo) {
        if (!m68908cK(adInfo)) {
            return false;
        }
        int i = adInfo.adSplashInfo.skipType;
        return i == 0 || i == 2;
    }

    /* JADX INFO: renamed from: cK */
    public static boolean m68908cK(@Nullable AdInfo adInfo) {
        return adInfo.adSplashInfo.skipSecond >= 0;
    }

    /* JADX INFO: renamed from: cL */
    public static boolean m68909cL(AdInfo adInfo) {
        AdInfo.AdSplashInfo adSplashInfo;
        return (adInfo == null || (adSplashInfo = adInfo.adSplashInfo) == null || adSplashInfo.countdownShow != 1) ? false : true;
    }

    /* JADX INFO: renamed from: cM */
    public static boolean m68912cM(@NonNull AdInfo adInfo) {
        return adInfo.adSplashInfo.impressionStatisticalChangeSwitch;
    }

    /* JADX INFO: renamed from: cN */
    public static int m68913cN(@NonNull AdInfo adInfo) {
        double d = adInfo.adSplashInfo.impressionLimitSize;
        if (d <= 0.0d || d > 1.0d) {
            d = 0.699999988079071d;
        }
        return ((int) d) * 100;
    }

    /* JADX INFO: renamed from: cO */
    public static boolean m68915cO(AdInfo adInfo) {
        AdInfo.DownloadSafeInfo downloadSafeInfo;
        if (adInfo == null || (downloadSafeInfo = adInfo.downloadSafeInfo) == null) {
            return false;
        }
        return downloadSafeInfo.downloadPauseEnable;
    }

    /* JADX INFO: renamed from: cP */
    public static String m68916cP(@NonNull AdInfo adInfo) {
        return adInfo.adBaseInfo.sdkExtraData;
    }

    @Deprecated
    /* JADX INFO: renamed from: cQ */
    public static boolean m68917cQ(@NonNull AdInfo adInfo) {
        return adInfo.adStyleConfInfo.innerAdType == 3;
    }

    /* JADX INFO: renamed from: cR */
    public static boolean m68918cR(@NonNull AdInfo adInfo) {
        return adInfo.advertiserInfo.followed;
    }

    @Deprecated
    /* JADX INFO: renamed from: cS */
    public static boolean m68919cS(@NonNull AdInfo adInfo) {
        return adInfo.adStyleConfInfo.innerAdType == 1;
    }

    @Nullable
    /* JADX INFO: renamed from: cT */
    public static String m68920cT(@NonNull AdInfo adInfo) {
        int i = adInfo.advertiserInfo.fansCount;
        if (i >= 200 && i < 10000) {
            return String.valueOf(i);
        }
        if (i < 10000) {
            return null;
        }
        double d = ((double) i) / 10000.0d;
        return new DecimalFormat("0.0").format(d) + "w";
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static SpannableString m68843b(AdInfo adInfo, @ColorInt int i) {
        String str;
        int iIndexOf;
        String strM68920cT = m68920cT(adInfo);
        if (strM68920cT == null || (iIndexOf = (str = String.format("已有%s粉丝关注了TA", strM68920cT)).indexOf(strM68920cT)) < 0) {
            return null;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(i), iIndexOf, strM68920cT.length() + iIndexOf, 18);
        return spannableString;
    }

    /* JADX INFO: renamed from: cU */
    public static String m68921cU(@NonNull AdInfo adInfo) {
        return adInfo.advertiserInfo.brief;
    }

    /* JADX INFO: renamed from: cV */
    public static String m68922cV(@NonNull AdInfo adInfo) {
        return adInfo.advertiserInfo.portraitUrl;
    }

    @Deprecated
    /* JADX INFO: renamed from: cW */
    public static boolean m68923cW(@NonNull AdInfo adInfo) {
        int i = adInfo.adStyleConfInfo.innerAdType;
        return i == 4 || i == 5;
    }

    @Deprecated
    /* JADX INFO: renamed from: cX */
    public static boolean m68924cX(@NonNull AdInfo adInfo) {
        return adInfo.adStyleConfInfo.innerAdType == 7;
    }

    /* JADX INFO: renamed from: cY */
    public static boolean m68925cY(@NonNull AdInfo adInfo) {
        return adInfo.adBaseInfo.universeLiveType == 1 && m68949cw(adInfo) != 0;
    }

    /* JADX INFO: renamed from: cZ */
    public static boolean m68926cZ(@NonNull AdInfo adInfo) {
        return m68925cY(adInfo) || m68924cX(adInfo);
    }

    /* JADX INFO: renamed from: da */
    public static String m68961da(@NonNull AdInfo adInfo) {
        InterfaceC15528f interfaceC15528f = (InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class);
        return C15557al.m70963d(interfaceC15528f == null ? null : interfaceC15528f.getContext(), adInfo.adConversionInfo.deeplinkUrl, m68798aH(adInfo));
    }

    /* JADX INFO: renamed from: db */
    public static String m68962db(@NonNull AdInfo adInfo) {
        return adInfo.adConversionInfo.appDownloadUrl;
    }

    /* JADX INFO: renamed from: dc */
    public static AdProductInfo m68963dc(AdInfo adInfo) {
        return adInfo.adProductInfo;
    }

    /* JADX INFO: renamed from: dd */
    public static String m68964dd(@NonNull AdInfo adInfo) {
        return adInfo.adConversionInfo.marketUrl;
    }

    @Deprecated
    /* JADX INFO: renamed from: cN */
    public static boolean m68914cN(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        AdMatrixInfo.MerchantLiveReservationInfo merchantLiveReservationInfoM69035dU = C15133b.m69035dU(adTemplate);
        return (merchantLiveReservationInfoM69035dU == null || merchantLiveReservationInfoM69035dU.isEmpty() || adInfoM69168eO.adStyleConfInfo.innerAdType != 2) ? false : true;
    }

    /* JADX INFO: renamed from: de */
    public static boolean m68965de(@NonNull AdInfo adInfo) {
        if (m68802aL(adInfo)) {
            return false;
        }
        return adInfo.adBaseInfo.extraClickReward;
    }

    /* JADX INFO: renamed from: df */
    public static boolean m68966df(@NonNull AdInfo adInfo) {
        return m68965de(adInfo) && m68827ak(adInfo) < m68778O(adInfo);
    }

    /* JADX INFO: renamed from: dg */
    public static boolean m68967dg(@NonNull AdInfo adInfo) {
        if (!TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.pushTKInfo.templateId)) {
            return true;
        }
        C14994c.m68247d("AdInfoHelper", "isPushAdEnable pushTK TemplateId is empty");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: dh */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m68968dh(@NonNull AdInfo adInfo) {
        boolean z = false;
        if (!adInfo.adStyleConfInfo.adPushSwitch) {
            return false;
        }
        long jM70884Vu = C15554ai.m70884Vu();
        if (jM70884Vu <= 0) {
            z = true;
        } else {
            long j = adInfo.adStyleConfInfo.adPushIntervalTime;
            if (j <= 0) {
                j = 900;
            }
            if (System.currentTimeMillis() - jM70884Vu > j * 1000) {
            }
        }
        C14994c.m68247d("AdInfoHelper", "isPushAdEnable intervalEnable: " + z);
        return z;
    }

    /* JADX INFO: renamed from: di */
    public static int m68969di(@NonNull AdInfo adInfo) {
        return adInfo.adStyleConfInfo.adPushShowAfterTime * 1000;
    }

    /* JADX INFO: renamed from: dj */
    public static boolean m68970dj(@NonNull AdInfo adInfo) {
        return (!m68925cY(adInfo) || TextUtils.isEmpty(C15133b.m69084eL(adInfo)) || m68971dk(adInfo)) ? false : true;
    }

    /* JADX INFO: renamed from: dk */
    private static boolean m68971dk(@NonNull AdInfo adInfo) {
        return adInfo.adStyleConfInfo.useNativeForOuterLiveAd;
    }

    /* JADX INFO: renamed from: dl */
    public static long m68972dl(@NonNull AdInfo adInfo) {
        return adInfo.adRewardInfo.callBackStrategyInfo.callBackAdvanceMs;
    }

    /* JADX INFO: renamed from: dm */
    public static boolean m68973dm(@NonNull AdInfo adInfo) {
        return adInfo.adRewardInfo.callBackStrategyInfo.serverCheckSwitch;
    }

    /* JADX INFO: renamed from: dn */
    public static boolean m68974dn(AdInfo adInfo) {
        return adInfo.adRewardInfo.callBackStrategyInfo.rewardAdvanceSwitch;
    }

    /* JADX INFO: renamed from: do */
    public static boolean m68975do(@NonNull AdInfo adInfo) {
        return adInfo.adRewardInfo.rewardFraudVerifyInfo.fraudVerifySwitch;
    }

    /* JADX INFO: renamed from: dp */
    public static boolean m68976dp(@NonNull AdInfo adInfo) {
        return adInfo.adRewardInfo.rewardRetryTaskInfo.rewardRetryTaskType == 1;
    }

    /* JADX INFO: renamed from: dq */
    public static long m68977dq(@NonNull AdInfo adInfo) {
        return adInfo.adRewardInfo.rewardFraudVerifyInfo.fraudVerifyAdvanceMs;
    }

    /* JADX INFO: renamed from: dr */
    public static KSAdInfoData m68978dr(AdInfo adInfo) {
        KSAdInfoData videoCoverImageUrl = KSAdInfoData.obtain().setAdDescription(m68791aA(adInfo)).setProductName(m68794aD(adInfo)).setAdSource(m68800aJ(adInfo)).setVideoUrl(m68775M(adInfo)).setMaterialType(m68881bk(adInfo)).setAppIconUrl(m68948cv(adInfo)).setAppName(m68792aB(adInfo)).setImageList(m68979ds(adInfo)).setVideoCoverImageUrl(m68980dt(adInfo));
        try {
            videoCoverImageUrl.setCreativeId(m68774L(adInfo));
            if (C15600bz.m71285aE(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion(), "4.9.20.1")) {
                videoCoverImageUrl.setConvertType(m68984dx(adInfo)).setInteractionType(m68813aW(adInfo));
            }
        } catch (Throwable unused) {
        }
        return videoCoverImageUrl;
    }

    /* JADX INFO: renamed from: ds */
    private static List<String> m68979ds(AdInfo adInfo) {
        ArrayList arrayList = new ArrayList();
        int iM68881bk = m68881bk(adInfo);
        if (iM68881bk == 2 || iM68881bk == 3) {
            for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : adInfo.adMaterialInfo.materialFeatureList) {
                if (materialFeature.featureType == 2 && !TextUtils.isEmpty(materialFeature.materialUrl)) {
                    arrayList.add(materialFeature.materialUrl);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: dt */
    private static String m68980dt(AdInfo adInfo) {
        AdInfo.AdMaterialInfo.MaterialFeature materialFeatureM68872bb = m68872bb(adInfo);
        if (TextUtils.isEmpty(materialFeatureM68872bb.coverUrl)) {
            return null;
        }
        return materialFeatureM68872bb.coverUrl;
    }

    /* JADX INFO: renamed from: J */
    public static String m68773J(AdInfo adInfo) {
        return adInfo.downloadFilePath;
    }

    /* JADX INFO: renamed from: du */
    public static String m68981du(AdInfo adInfo) {
        return adInfo.adConversionInfo.smallAppJumpInfo.mediaSmallAppId;
    }

    /* JADX INFO: renamed from: dv */
    public static boolean m68982dv(@NonNull AdInfo adInfo) {
        int i = adInfo.adMaterialInfo.derivativeMaterialType;
        return i == 6 || i == 2;
    }

    /* JADX INFO: renamed from: dw */
    public static int m68983dw(@NonNull AdInfo adInfo) {
        if (adInfo == null) {
            return 0;
        }
        return adInfo.adBaseInfo.campaignType;
    }

    /* JADX INFO: renamed from: dx */
    public static int m68984dx(@NonNull AdInfo adInfo) {
        if (adInfo == null) {
            return 0;
        }
        return adInfo.ocpcActionType;
    }

    /* JADX INFO: renamed from: dy */
    public static int m68985dy(@NonNull AdInfo adInfo) {
        if (adInfo == null) {
            return 0;
        }
        return adInfo.adBaseInfo.industryFirstLevelId;
    }

    /* JADX INFO: renamed from: dz */
    public static int m68986dz(@NonNull AdInfo adInfo) {
        if (adInfo == null) {
            return 0;
        }
        return adInfo.adConversionInfo.webUriSourceType;
    }

    /* JADX INFO: renamed from: dA */
    public static int m68953dA(AdInfo adInfo) {
        return adInfo.adBannerInfo.videoAutoPlayType;
    }

    /* JADX INFO: renamed from: dB */
    public static boolean m68954dB(AdInfo adInfo) {
        return adInfo.adBannerInfo.isSupportCarousel;
    }

    /* JADX INFO: renamed from: dC */
    public static boolean m68955dC(AdInfo adInfo) {
        try {
            AdMatrixInfo.StyleComponentInfo styleComponentInfo = adInfo.adMatrixInfo.adDataV2.styleComponentInfo;
            if (styleComponentInfo != null) {
                return styleComponentInfo.styleComponentFlag;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: dD */
    public static String m68956dD(AdInfo adInfo) {
        try {
            AdMatrixInfo.StyleComponentInfo styleComponentInfo = adInfo.adMatrixInfo.adDataV2.styleComponentInfo;
            if (styleComponentInfo != null) {
                AdMatrixInfo.ComponentTemplateInfo componentTemplateInfo = styleComponentInfo.playCardInfo;
                long j = componentTemplateInfo != null ? componentTemplateInfo.pageId : 0L;
                AdMatrixInfo.ComponentTemplateInfo componentTemplateInfo2 = styleComponentInfo.endCardInfo;
                return AdMatrixInfo.ComponentParam.obtain().setPageId(Long.valueOf(j)).setEndCardPageId(Long.valueOf(componentTemplateInfo2 != null ? componentTemplateInfo2.pageId : 0L)).toJson().toString();
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX INFO: renamed from: dE */
    public static boolean m68957dE(AdInfo adInfo) {
        return adInfo.ksUaPattern;
    }

    /* JADX INFO: renamed from: dF */
    public static boolean m68958dF(AdInfo adInfo) {
        return adInfo.unionMark;
    }

    /* JADX INFO: renamed from: dG */
    public static boolean m68959dG(AdInfo adInfo) {
        return adInfo.adBaseInfo.isClosure;
    }

    /* JADX INFO: renamed from: dH */
    public static boolean m68960dH(AdInfo adInfo) {
        AdCouponReceiveParam adCouponReceiveParam;
        return (adInfo == null || (adCouponReceiveParam = adInfo.adCouponReceiveParam) == null || adCouponReceiveParam.isEmpty()) ? false : true;
    }
}
