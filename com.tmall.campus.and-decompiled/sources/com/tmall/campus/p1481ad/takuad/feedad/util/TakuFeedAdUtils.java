package com.tmall.campus.p1481ad.takuad.feedad.util;

import com.anythink.core.api.ATAdAppInfo;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.AdError;
import com.anythink.nativead.api.ATNative;
import com.anythink.nativead.api.ATNativeAdView;
import com.anythink.nativead.api.ATNativeEventListener;
import com.anythink.nativead.api.ATNativeMaterial;
import com.anythink.nativead.api.ATNativeNetworkListener;
import com.anythink.nativead.api.NativeAd;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.enums.AdProgramType;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.p1481ad.takuad.feedad.tracker.TakuFeedAdTracker;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TakuFeedAdUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\t¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/feedad/util/TakuFeedAdUtils;", "", "", "type", "programNode", "Lcom/anythink/nativead/api/NativeAd;", "loadTakuAd", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findFeedId", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/tmall/campus/ad/takuad/feedad/tracker/TakuFeedAdTracker;", "tracker", "nativeAd", "nodeId", "", "adLoadTrack", "(Lcom/tmall/campus/ad/takuad/feedad/tracker/TakuFeedAdTracker;Lcom/anythink/nativead/api/NativeAd;Ljava/lang/String;)V", "position", "getArg1Param", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTakuFeedAdUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TakuFeedAdUtils.kt\ncom/tmall/campus/ad/takuad/feedad/util/TakuFeedAdUtils\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,165:1\n314#2,11:166\n*S KotlinDebug\n*F\n+ 1 TakuFeedAdUtils.kt\ncom/tmall/campus/ad/takuad/feedad/util/TakuFeedAdUtils\n*L\n52#1:166,11\n*E\n"})
public final class TakuFeedAdUtils {

    @NotNull
    public static final TakuFeedAdUtils INSTANCE = new TakuFeedAdUtils();

    public final String findFeedId(String type, String programNode) {
        if (Intrinsics.areEqual(type, AdProgramType.INLIST.getType())) {
            return ConfigUtils.readStringConfig("taku_feed_id_graphicsVideoType", "b1ght20n6hi3es");
        }
        String programAdId = AdConfigManager.INSTANCE.getProgramAdId(programNode);
        return programAdId == null ? "0" : programAdId;
    }

    public final void adLoadTrack(TakuFeedAdTracker tracker, NativeAd nativeAd, String nodeId) {
        String string;
        ATNativeMaterial adMaterial;
        try {
            String arg1Param$default = getArg1Param$default(this, nodeId, null, 2, null);
            ATAdInfo adInfo = nativeAd.getAdInfo();
            if (adInfo == null || (string = adInfo.toString()) == null) {
                string = "";
            }
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            if (nativeAd.isValid() && !nativeAd.isNativeExpress() && (adMaterial = nativeAd.getAdMaterial()) != null) {
                map.put("title", adMaterial.getTitle());
                map.put("Description", adMaterial.getDescriptionText());
                map.put("AdType", adMaterial.getAdType());
                map.put("IconImageUrl", adMaterial.getIconImageUrl());
                map.put("InteractionType", String.valueOf(adMaterial.getNativeAdInteractionType()));
                map.put("MainImageUrl", adMaterial.getMainImageUrl());
                List<String> imageUrlList = adMaterial.getImageUrlList();
                map.put("ImageUrlList", imageUrlList != null ? imageUrlList.toString() : null);
                if (adMaterial.getNativeAdInteractionType() == 1) {
                    ATAdAppInfo adAppInfo = adMaterial.getAdAppInfo();
                    map2.put("AppName", adAppInfo != null ? adAppInfo.getAppName() : null);
                    ATAdAppInfo adAppInfo2 = adMaterial.getAdAppInfo();
                    map2.put("AppVersion", adAppInfo2 != null ? adAppInfo2.getAppVersion() : null);
                    ATAdAppInfo adAppInfo3 = adMaterial.getAdAppInfo();
                    map2.put("AppPublisher", adAppInfo3 != null ? adAppInfo3.getPublisher() : null);
                    ATAdAppInfo adAppInfo4 = adMaterial.getAdAppInfo();
                    map2.put("PrivacyAgreementUrl", adAppInfo4 != null ? adAppInfo4.getAppPrivacyUrl() : null);
                    ATAdAppInfo adAppInfo5 = adMaterial.getAdAppInfo();
                    map2.put("PermissionUrl", adAppInfo5 != null ? adAppInfo5.getAppPermissonUrl() : null);
                    ATAdAppInfo adAppInfo6 = adMaterial.getAdAppInfo();
                    map2.put("FunctionUrl", adAppInfo6 != null ? adAppInfo6.getFunctionUrl() : null);
                    ATAdAppInfo adAppInfo7 = adMaterial.getAdAppInfo();
                    map2.put("AppSize", adAppInfo7 != null ? Long.valueOf(adAppInfo7.getAppSize()).toString() : null);
                }
            }
            String string2 = map.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            String string3 = map2.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            tracker.loadAdSuccess(arg1Param$default, string, string2, string3);
        } catch (Exception e) {
            tracker.loadAdSuccess(getArg1Param$default(this, nodeId, null, 2, null), "Advertisement track log error: " + e);
        }
    }

    public static /* synthetic */ String getArg1Param$default(TakuFeedAdUtils takuFeedAdUtils, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return takuFeedAdUtils.getArg1Param(str, str2);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, com.anythink.nativead.api.ATNative] */
    @Nullable
    public final Object loadTakuAd(@NotNull String str, @NotNull final String str2, @NotNull Continuation<? super NativeAd> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final TakuFeedAdTracker takuFeedAdTracker = new TakuFeedAdTracker();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ATNative(AppInfo.INSTANCE.getApplication(), INSTANCE.findFeedId(str, str2), new ATNativeNetworkListener() { // from class: com.tmall.campus.ad.takuad.feedad.util.TakuFeedAdUtils$loadTakuAd$2$1
            @Override // com.anythink.nativead.api.ATNativeNetworkListener
            public void onNativeAdLoaded() {
                ATNativeMaterial adMaterial;
                ATNativeMaterial adMaterial2;
                ATNative aTNative = objectRef.element;
                NativeAd nativeAd = aTNative != null ? aTNative.getNativeAd() : null;
                if (nativeAd != null) {
                    TakuFeedAdUtils.INSTANCE.adLoadTrack(takuFeedAdTracker, nativeAd, str2);
                    Logger.e$default(Logger.INSTANCE, "TakuFeedAdUtils", "Taku onNativeAdLoaded：" + nativeAd.getAdMaterial().getTitle() + (char) 12289 + nativeAd.getAdMaterial().getDescriptionText(), null, 4, null);
                }
                if (nativeAd != null) {
                    final TakuFeedAdTracker takuFeedAdTracker2 = takuFeedAdTracker;
                    final String str3 = str2;
                    nativeAd.setNativeEventListener(new ATNativeEventListener() { // from class: com.tmall.campus.ad.takuad.feedad.util.TakuFeedAdUtils$loadTakuAd$2$1$onNativeAdLoaded$2
                        @Override // com.anythink.nativead.api.ATNativeEventListener
                        public void onAdVideoProgress(@NotNull ATNativeAdView view, int progress) {
                            Intrinsics.checkNotNullParameter(view, "view");
                        }

                        @Override // com.anythink.nativead.api.ATNativeEventListener
                        public void onAdImpressed(@NotNull ATNativeAdView view, @NotNull ATAdInfo atAdInfo) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                            takuFeedAdTracker2.exposureAdSuccess(TakuFeedAdUtils.getArg1Param$default(TakuFeedAdUtils.INSTANCE, str3, null, 2, null), "Taku onAdImpressed：" + atAdInfo);
                        }

                        @Override // com.anythink.nativead.api.ATNativeEventListener
                        public void onAdClicked(@NotNull ATNativeAdView view, @NotNull ATAdInfo atAdInfo) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(atAdInfo, "atAdInfo");
                            takuFeedAdTracker2.clickAd(TakuFeedAdUtils.getArg1Param$default(TakuFeedAdUtils.INSTANCE, str3, null, 2, null), "Taku onAdClicked：" + atAdInfo);
                        }

                        @Override // com.anythink.nativead.api.ATNativeEventListener
                        public void onAdVideoStart(@NotNull ATNativeAdView view) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            takuFeedAdTracker2.videoAdStart("Taku onAdVideoStart");
                        }

                        @Override // com.anythink.nativead.api.ATNativeEventListener
                        public void onAdVideoEnd(@NotNull ATNativeAdView view) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            takuFeedAdTracker2.videoAdEnd("Taku onAdVideoEnd");
                        }
                    });
                }
                String title = (nativeAd == null || (adMaterial2 = nativeAd.getAdMaterial()) == null) ? null : adMaterial2.getTitle();
                if (title == null || StringsKt__StringsJVMKt.isBlank(title)) {
                    String descriptionText = (nativeAd == null || (adMaterial = nativeAd.getAdMaterial()) == null) ? null : adMaterial.getDescriptionText();
                    if (descriptionText == null || StringsKt__StringsJVMKt.isBlank(descriptionText)) {
                        ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
                        return;
                    }
                }
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, nativeAd, null, 2, null);
            }

            @Override // com.anythink.nativead.api.ATNativeNetworkListener
            public void onNativeAdLoadFail(@NotNull AdError adError) {
                Intrinsics.checkNotNullParameter(adError, "adError");
                Logger.e$default(Logger.INSTANCE, "TakuFeedAdUtils", "Taku onNativeAdLoadFail:" + adError.getFullErrorInfo(), null, 4, null);
                takuFeedAdTracker.loadAdFailed(TakuFeedAdUtils.getArg1Param$default(TakuFeedAdUtils.INSTANCE, str2, null, 2, null), "Taku onNativeAdLoadFail: " + adError.getFullErrorInfo());
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
            }
        });
        HashMap map = new HashMap();
        AdProgramType adProgramType = AdProgramType.INLIST;
        map.put(ATAdConst.KEY.AD_WIDTH, Boxing.boxInt(Intrinsics.areEqual(str, adProgramType.getType()) ? MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO : 316));
        map.put(ATAdConst.KEY.AD_HEIGHT, Boxing.boxInt(Intrinsics.areEqual(str, adProgramType.getType()) ? MediaPlayer.MEDIA_PLAYER_OPTION_FILE_SIZE : 176));
        ((ATNative) objectRef.element).setLocalExtra(map);
        ((ATNative) objectRef.element).makeAdRequest();
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
