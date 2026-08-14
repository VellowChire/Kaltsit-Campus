package com.tmall.campus.p1481ad.ubixad.feedad.util;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.enums.AdProgramType;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.p1481ad.ubixad.feedad.track.FeedAdTracker;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import com.ubixnow.adtype.nativead.api.UMNNativeAd;
import com.ubixnow.adtype.nativead.api.UMNNativeAdBean;
import com.ubixnow.adtype.nativead.api.UMNNativeEventListener;
import com.ubixnow.adtype.nativead.api.UMNNativeListener;
import com.ubixnow.adtype.nativead.api.UMNNativeMaterial;
import com.ubixnow.adtype.nativead.api.UMNNativeMediaListener;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.bean.UMNEcpmInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FeedAdUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J.\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\nR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/feedad/util/FeedAdUtils;", "", "", "type", "programNode", "position", "Lcom/ubixnow/adtype/nativead/api/UMNNativeAdBean;", "loadAd", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findFeedId", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/tmall/campus/ad/ubixad/feedad/track/FeedAdTracker;", "tracker", "nativeAd", "nodeId", "", "adLoadTrack", "(Lcom/tmall/campus/ad/ubixad/feedad/track/FeedAdTracker;Lcom/ubixnow/adtype/nativead/api/UMNNativeAdBean;Ljava/lang/String;)V", "getArg1Param", "Lcom/ubixnow/adtype/nativead/api/UMNNativeAd;", "umnNativeAd", "Lcom/ubixnow/adtype/nativead/api/UMNNativeAd;", "nativeAdBean", "Lcom/ubixnow/adtype/nativead/api/UMNNativeAdBean;", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFeedAdUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedAdUtils.kt\ncom/tmall/campus/ad/ubixad/feedad/util/FeedAdUtils\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n314#2,11:178\n1#3:189\n*S KotlinDebug\n*F\n+ 1 FeedAdUtils.kt\ncom/tmall/campus/ad/ubixad/feedad/util/FeedAdUtils\n*L\n55#1:178,11\n*E\n"})
public final class FeedAdUtils {

    @NotNull
    public static final FeedAdUtils INSTANCE = new FeedAdUtils();

    @Nullable
    public static UMNNativeAdBean nativeAdBean;

    @Nullable
    public static UMNNativeAd umnNativeAd;

    public static /* synthetic */ Object loadAd$default(FeedAdUtils feedAdUtils, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return feedAdUtils.loadAd(str, str2, str3, continuation);
    }

    public final String findFeedId(String type, String programNode) {
        if (Intrinsics.areEqual(type, AdProgramType.INLIST.getType())) {
            return ConfigUtils.readStringConfig("advertisement_ubix_feed_id_graphicsVideoType", "15031399");
        }
        int iHashCode = programNode.hashCode();
        if (iHashCode != -1491503911) {
            if (iHashCode != -645369982) {
                if (iHashCode == 378455834 && programNode.equals("index_girdle")) {
                    String programAdId = AdConfigManager.INSTANCE.getProgramAdId(programNode);
                    return programAdId == null ? "15031398" : programAdId;
                }
            } else if (programNode.equals("pay_success_page")) {
                String programAdId2 = AdConfigManager.INSTANCE.getProgramAdId(programNode);
                return programAdId2 == null ? "15031651" : programAdId2;
            }
        } else if (programNode.equals("wash_index_banner")) {
            String programAdId3 = AdConfigManager.INSTANCE.getProgramAdId(programNode);
            return programAdId3 == null ? "15031649" : programAdId3;
        }
        String programAdId4 = AdConfigManager.INSTANCE.getProgramAdId(programNode);
        return programAdId4 == null ? "0" : programAdId4;
    }

    public final void adLoadTrack(FeedAdTracker tracker, UMNNativeAdBean nativeAd, String nodeId) {
        UMNNativeMaterial material;
        UMNEcpmInfo ecpmInfo;
        String ecpm;
        try {
            String arg1Param$default = getArg1Param$default(this, nodeId, null, 2, null);
            HashMap<String, String> map = nativeAd.extraMap;
            UMNNativeAd uMNNativeAd = umnNativeAd;
            if (uMNNativeAd != null && (ecpmInfo = uMNNativeAd.getEcpmInfo()) != null && (ecpm = ecpmInfo.getEcpm()) != null) {
                Intrinsics.checkNotNull(map);
                map.put("ecpm", ecpm);
            }
            Intrinsics.checkNotNull(map);
            UMNNativeAd uMNNativeAd2 = umnNativeAd;
            map.put("isValid", uMNNativeAd2 != null ? Boolean.valueOf(uMNNativeAd2.isValid()).toString() : null);
            String string = map.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            if (nativeAd.isValid() && !nativeAd.isNativeExpress() && (material = nativeAd.getMaterial()) != null) {
                map2.put("title", material.getTitle());
                map2.put("Description", material.getDescriptionText());
                map2.put("AdType", material.getAdType());
                map2.put("IconImageUrl", material.getIconImageUrl());
                map2.put("InteractionType", String.valueOf(material.getNativeAdInteractionType()));
                map2.put("MainImageUrl", material.getMainImageUrl());
                List<String> imageUrlList = material.getImageUrlList();
                map2.put("ImageUrlList", imageUrlList != null ? imageUrlList.toString() : null);
                if (material.getNativeAdInteractionType() == 1) {
                    UMNNativeMaterial.DownloadAppinfo downloadAppinfo = material.getDownloadAppinfo();
                    map3.put("AppName", downloadAppinfo != null ? downloadAppinfo.getAppName() : null);
                    UMNNativeMaterial.DownloadAppinfo downloadAppinfo2 = material.getDownloadAppinfo();
                    map3.put("AppVersion", downloadAppinfo2 != null ? downloadAppinfo2.getAppVersionName() : null);
                    UMNNativeMaterial.DownloadAppinfo downloadAppinfo3 = material.getDownloadAppinfo();
                    map3.put("AppPublisher", downloadAppinfo3 != null ? downloadAppinfo3.getAppPublisher() : null);
                    UMNNativeMaterial.DownloadAppinfo downloadAppinfo4 = material.getDownloadAppinfo();
                    map3.put("PrivacyAgreementUrl", downloadAppinfo4 != null ? downloadAppinfo4.getPrivacyAgreementUrl() : null);
                    UMNNativeMaterial.DownloadAppinfo downloadAppinfo5 = material.getDownloadAppinfo();
                    map3.put("PermissionUrl", downloadAppinfo5 != null ? downloadAppinfo5.getPermissionUrl() : null);
                    UMNNativeMaterial.DownloadAppinfo downloadAppinfo6 = material.getDownloadAppinfo();
                    map3.put("FunctionUrl", downloadAppinfo6 != null ? downloadAppinfo6.getFunctionUrl() : null);
                    UMNNativeMaterial.DownloadAppinfo downloadAppinfo7 = material.getDownloadAppinfo();
                    map3.put("AppSize", downloadAppinfo7 != null ? Long.valueOf(downloadAppinfo7.getAppSize()).toString() : null);
                }
            }
            String string2 = map2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            String string3 = map3.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            tracker.loadAdSuccess(arg1Param$default, string, string2, string3);
        } catch (Exception e) {
            tracker.loadAdSuccess(getArg1Param$default(this, nodeId, null, 2, null), "Advertisement track log error: " + e);
        }
    }

    public static /* synthetic */ String getArg1Param$default(FeedAdUtils feedAdUtils, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return feedAdUtils.getArg1Param(str, str2);
    }

    public final String getArg1Param(String nodeId, String position) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(nodeId);
        if (position == null) {
            str = "";
        } else {
            str = '_' + position;
        }
        sb.append(str);
        return sb.toString();
    }

    @Nullable
    public final Object loadAd(@NotNull String str, @NotNull final String str2, @Nullable String str3, @NotNull Continuation<? super UMNNativeAdBean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final FeedAdTracker feedAdTracker = new FeedAdTracker(str);
        AdProgramType adProgramType = AdProgramType.INLIST;
        int i = Intrinsics.areEqual(str, adProgramType.getType()) ? MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO : 316;
        int i2 = Intrinsics.areEqual(str, adProgramType.getType()) ? MediaPlayer.MEDIA_PLAYER_OPTION_FILE_SIZE : 176;
        Logger.e$default(Logger.INSTANCE, "FeedAdUtils", "广告请求尺寸参数:width " + i + " height " + i2, null, 4, null);
        umnNativeAd = new UMNNativeAd(AppInfo.getAppContext(), new UMNNativeParams.Builder().setWidth(i).setHeight(i2).setSlotId(INSTANCE.findFeedId(str, str2)).setAdStyle(1).build(), new UMNNativeListener() { // from class: com.tmall.campus.ad.ubixad.feedad.util.FeedAdUtils$loadAd$2$1
            @Override // com.ubixnow.adtype.nativead.api.UMNNativeListener
            public void onLoaded(@NotNull UMNNativeAdBean nativeAd) {
                Intrinsics.checkNotNullParameter(nativeAd, "nativeAd");
                FeedAdUtils.nativeAdBean = nativeAd;
                if (FeedAdUtils.nativeAdBean != null) {
                    FeedAdUtils.INSTANCE.adLoadTrack(feedAdTracker, nativeAd, str2);
                    Logger.e$default(Logger.INSTANCE, "FeedAdUtils", "onLoaded", null, 4, null);
                }
                final FeedAdTracker feedAdTracker2 = feedAdTracker;
                final String str4 = str2;
                nativeAd.setNativeEventListener(new UMNNativeEventListener() { // from class: com.tmall.campus.ad.ubixad.feedad.util.FeedAdUtils$loadAd$2$1$onLoaded$2
                    @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                    public void onAdExposure() {
                        Logger.e$default(Logger.INSTANCE, "FeedAdUtils", "onAdExposure", null, 4, null);
                        feedAdTracker2.exposureAdSuccess(FeedAdUtils.getArg1Param$default(FeedAdUtils.INSTANCE, str4, null, 2, null), "onAdExposure");
                    }

                    @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                    public void onAdClicked() {
                        feedAdTracker2.clickAd(FeedAdUtils.getArg1Param$default(FeedAdUtils.INSTANCE, str4, null, 2, null), "onAdClicked");
                    }

                    @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                    public void onAdClose() {
                        feedAdTracker2.closeAd(FeedAdUtils.getArg1Param$default(FeedAdUtils.INSTANCE, str4, null, 2, null), "onAdClose");
                    }
                });
                final FeedAdTracker feedAdTracker3 = feedAdTracker;
                nativeAd.setNativeMediaListener(new UMNNativeMediaListener() { // from class: com.tmall.campus.ad.ubixad.feedad.util.FeedAdUtils$loadAd$2$1$onLoaded$3
                    @Override // com.ubixnow.adtype.nativead.api.UMNNativeMediaListener
                    public void onVideoStart() {
                        feedAdTracker3.videoAdStart("onVideoStart");
                    }

                    @Override // com.ubixnow.adtype.nativead.api.UMNNativeMediaListener
                    public void onVideoEnd() {
                        feedAdTracker3.videoAdEnd("onVideoEnd");
                    }

                    @Override // com.ubixnow.adtype.nativead.api.UMNNativeMediaListener
                    public void onVideoError() {
                        feedAdTracker3.videoAdError("onVideoError");
                    }
                });
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, nativeAd, null, 2, null);
                Logger logger = Logger.INSTANCE;
                Logger.e$default(logger, "FeedAdUtils", "广告valid：" + nativeAd.isValid(), null, 4, null);
                Logger.e$default(logger, "FeedAdUtils", "广告来源：" + nativeAd.extraMap.get("platform_name"), null, 4, null);
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeListener
            public void onError(@NotNull UMNError errorInfo) {
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                Logger.e$default(Logger.INSTANCE, "FeedAdUtils", "onError: code:" + errorInfo.code + " msg:" + errorInfo.msg, null, 4, null);
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
                feedAdTracker.loadAdFailed(FeedAdUtils.getArg1Param$default(FeedAdUtils.INSTANCE, str2, null, 2, null), "Advertisement load failed: " + errorInfo);
            }
        });
        UMNNativeAd uMNNativeAd = umnNativeAd;
        if (uMNNativeAd != null) {
            uMNNativeAd.loadAd();
        }
        cancellableContinuationImpl.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.tmall.campus.ad.ubixad.feedad.util.FeedAdUtils$loadAd$2$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th) {
                UMNNativeAd uMNNativeAd2 = FeedAdUtils.umnNativeAd;
                if (uMNNativeAd2 != null) {
                    uMNNativeAd2.destroy();
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
