package com.tmall.campus.p1481ad.ubixad.feedad.p1483ui;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1481ad.R$layout;
import com.tmall.campus.p1481ad.enums.AdProgramType;
import com.tmall.campus.p1481ad.ubixad.feedad.track.FeedAdTracker;
import com.tmall.campus.p1481ad.ubixad.feedad.util.RenderUtils;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.ubixnow.adtype.nativead.api.UMNNativeAd;
import com.ubixnow.adtype.nativead.api.UMNNativeAdBean;
import com.ubixnow.adtype.nativead.api.UMNNativeAdView;
import com.ubixnow.adtype.nativead.api.UMNNativeEventListener;
import com.ubixnow.adtype.nativead.api.UMNNativeListener;
import com.ubixnow.adtype.nativead.api.UMNNativeMaterial;
import com.ubixnow.adtype.nativead.api.UMNNativeMediaListener;
import com.ubixnow.adtype.nativead.api.UMNNativeParams;
import com.ubixnow.core.api.UMNError;
import com.ubixnow.core.bean.UMNEcpmInfo;
import com.ubixnow.core.bean.UMNNativeExtraInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdProgramView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 12\u00020\u0001:\u00011Bq\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\u0018\b\u0002\u0010\u0010\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0002\u0010\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u0011H\u0002J\u0010\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\nH\u0002J\b\u0010*\u001a\u00020\u0007H\u0002Ju\u0010+\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0016\u0010\u0010\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0002¢\u0006\u0002\u0010\u0012J\u0010\u0010,\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010-\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u000200H\u0002R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u0010\u0010 \u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/feedad/ui/AdProgramView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "adid", "", "listener", "Lkotlin/Function1;", "", "", "position", "", "isShowAdTag", "index", "nativeAdBean", "Lcom/ubixnow/adtype/nativead/api/UMNNativeAdBean;", "(Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/Integer;ZLjava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "(Landroid/content/Context;)V", "containerFl", "Ljava/lang/Integer;", "nativeAdView", "Lcom/ubixnow/adtype/nativead/api/UMNNativeAdView;", "nodeId", "onAdCloseListener", "onAdFailedListener", "getOnAdFailedListener", "()Lkotlin/jvm/functions/Function1;", "setOnAdFailedListener", "(Lkotlin/jvm/functions/Function1;)V", "onAdNativeBeanListener", "selfRenderView", "tracker", "Lcom/tmall/campus/ad/ubixad/feedad/track/FeedAdTracker;", "type", "umnNativeAd", "Lcom/ubixnow/adtype/nativead/api/UMNNativeAd;", "adLoadTrack", "nativeAd", "findFeedId", "isInlist", "getArg1Param", "initView", "loadAd", "observeLifecycle", "showAd", "mActivity", "Landroid/app/Activity;", "Companion", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAdProgramView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdProgramView.kt\ncom/tmall/campus/ad/ubixad/feedad/ui/AdProgramView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
public final class AdProgramView extends ConstraintLayout {

    @Nullable
    public ViewGroup containerFl;

    @Nullable
    public Integer index;
    public boolean isShowAdTag;

    @Nullable
    public UMNNativeAdBean nativeAdBean;

    @Nullable
    public UMNNativeAdView nativeAdView;

    @Nullable
    public String nodeId;

    @Nullable
    public Function1<? super Boolean, Unit> onAdCloseListener;

    @Nullable
    public Function1<? super Integer, Unit> onAdFailedListener;

    @Nullable
    public Function1<? super UMNNativeAdBean, Unit> onAdNativeBeanListener;

    @Nullable
    public Integer position;

    @Nullable
    public ViewGroup selfRenderView;

    @Nullable
    public FeedAdTracker tracker;

    @Nullable
    public String type;

    @Nullable
    public UMNNativeAd umnNativeAd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdProgramView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isShowAdTag = true;
    }

    @Nullable
    public final Function1<Integer, Unit> getOnAdFailedListener() {
        return this.onAdFailedListener;
    }

    public final void setOnAdFailedListener(@Nullable Function1<? super Integer, Unit> function1) {
        this.onAdFailedListener = function1;
    }

    public /* synthetic */ AdProgramView(Context context, ViewGroup viewGroup, String str, Function1 function1, Integer num, boolean z, Integer num2, Function1 function12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, viewGroup, str, function1, (i & 16) != 0 ? null : num, (i & 32) != 0 ? true : z, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : function12);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdProgramView(@NotNull Context context, @NotNull ViewGroup parent, @NotNull String adid, @Nullable Function1<? super Boolean, Unit> function1, @Nullable Integer num, boolean z, @Nullable Integer num2, @Nullable Function1<? super UMNNativeAdBean, Unit> function12) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(adid, "adid");
        initView(context, parent, adid, function1, num, z, num2, function12);
    }

    public final void initView(Context context, ViewGroup parent, String adid, Function1<? super Boolean, Unit> listener, Integer position, boolean isShowAdTag, Integer index, Function1<? super UMNNativeAdBean, Unit> nativeAdBean) {
        parent.removeAllViews();
        this.containerFl = parent;
        this.onAdCloseListener = listener;
        this.onAdNativeBeanListener = nativeAdBean;
        this.position = position;
        this.isShowAdTag = isShowAdTag;
        this.index = index;
        try {
            this.nodeId = StringsKt__StringsKt.substringBeforeLast$default(adid, "_", (String) null, 2, (Object) null);
            this.type = StringsKt__StringsKt.substringAfterLast$default(adid, "_", (String) null, 2, (Object) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        observeLifecycle(context);
        loadAd(context);
    }

    public final void loadAd(Context context) {
        String str = this.type;
        this.tracker = str != null ? new FeedAdTracker(str) : null;
        final boolean zAreEqual = Intrinsics.areEqual(this.type, AdProgramType.INLIST.getType());
        int i = zAreEqual ? MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO : 316;
        int i2 = zAreEqual ? MediaPlayer.MEDIA_PLAYER_OPTION_FILE_SIZE : 176;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        final Activity activity = (Activity) context;
        Log.e("AdProgramView", "广告请求尺寸参数:width " + i + " height " + i2);
        UMNNativeParams uMNNativeParamsBuild = new UMNNativeParams.Builder().setWidth(i).setHeight(i2).setSlotId(findFeedId(zAreEqual)).setAdStyle(1).build();
        this.nativeAdView = new UMNNativeAdView(activity);
        UMNNativeAd uMNNativeAd = new UMNNativeAd(activity, uMNNativeParamsBuild, new UMNNativeListener() { // from class: com.tmall.campus.ad.ubixad.feedad.ui.AdProgramView.loadAd.2
            @Override // com.ubixnow.adtype.nativead.api.UMNNativeListener
            public void onLoaded(@NotNull UMNNativeAdBean nativeAd) {
                Intrinsics.checkNotNullParameter(nativeAd, "nativeAd");
                AdProgramView.this.nativeAdBean = nativeAd;
                Function1 function1 = AdProgramView.this.onAdNativeBeanListener;
                if (function1 != null) {
                    function1.invoke(nativeAd);
                }
                if (AdProgramView.this.nativeAdBean != null) {
                    AdProgramView.this.adLoadTrack(nativeAd);
                    Log.e("AdProgramView", "onLoaded");
                }
                final AdProgramView adProgramView = AdProgramView.this;
                nativeAd.setNativeEventListener(new UMNNativeEventListener() { // from class: com.tmall.campus.ad.ubixad.feedad.ui.AdProgramView$loadAd$2$onLoaded$2
                    @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                    public void onAdExposure() {
                        Log.e("AdProgramView", "onAdExposure");
                        FeedAdTracker feedAdTracker = adProgramView.tracker;
                        if (feedAdTracker != null) {
                            feedAdTracker.exposureAdSuccess(adProgramView.getArg1Param(), "onAdExposure");
                        }
                    }

                    @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                    public void onAdClicked() {
                        FeedAdTracker feedAdTracker = adProgramView.tracker;
                        if (feedAdTracker != null) {
                            feedAdTracker.clickAd(adProgramView.getArg1Param(), "onAdClicked");
                        }
                    }

                    @Override // com.ubixnow.adtype.nativead.api.UMNNativeEventListener
                    public void onAdClose() {
                        ViewGroup viewGroup = adProgramView.containerFl;
                        if (viewGroup != null) {
                            viewGroup.removeAllViews();
                        }
                        Function1 function12 = adProgramView.onAdCloseListener;
                        if (function12 != null) {
                            function12.invoke(Boolean.TRUE);
                        }
                        FeedAdTracker feedAdTracker = adProgramView.tracker;
                        if (feedAdTracker != null) {
                            feedAdTracker.closeAd(adProgramView.getArg1Param(), "onAdClose");
                        }
                    }
                });
                final AdProgramView adProgramView2 = AdProgramView.this;
                nativeAd.setNativeMediaListener(new UMNNativeMediaListener() { // from class: com.tmall.campus.ad.ubixad.feedad.ui.AdProgramView$loadAd$2$onLoaded$3
                    @Override // com.ubixnow.adtype.nativead.api.UMNNativeMediaListener
                    public void onVideoStart() {
                        FeedAdTracker feedAdTracker = adProgramView2.tracker;
                        if (feedAdTracker != null) {
                            feedAdTracker.videoAdStart("onVideoStart");
                        }
                    }

                    @Override // com.ubixnow.adtype.nativead.api.UMNNativeMediaListener
                    public void onVideoEnd() {
                        FeedAdTracker feedAdTracker = adProgramView2.tracker;
                        if (feedAdTracker != null) {
                            feedAdTracker.videoAdEnd("onVideoEnd");
                        }
                    }

                    @Override // com.ubixnow.adtype.nativead.api.UMNNativeMediaListener
                    public void onVideoError() {
                        FeedAdTracker feedAdTracker = adProgramView2.tracker;
                        if (feedAdTracker != null) {
                            feedAdTracker.videoAdError("onVideoError");
                        }
                    }
                });
                ViewGroup viewGroup = AdProgramView.this.containerFl;
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                AdProgramView adProgramView3 = AdProgramView.this;
                View viewInflate = LayoutInflater.from(activity).inflate(zAreEqual ? R$layout.item_feed_vertical : R$layout.item_feed_horizontal, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                adProgramView3.selfRenderView = (ViewGroup) viewInflate;
                AdProgramView.this.showAd(activity);
                Log.e("AdProgramView", "广告valid：" + nativeAd.isValid());
                Log.e("AdProgramView", "广告来源：" + nativeAd.extraMap.get("platform_name") + ",广告信息" + nativeAd.getMaterial().getTitle() + ", " + nativeAd.getMaterial().getDescriptionText());
            }

            @Override // com.ubixnow.adtype.nativead.api.UMNNativeListener
            public void onError(@NotNull UMNError errorInfo) {
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                Function1 function1 = AdProgramView.this.onAdCloseListener;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
                Function1 function12 = AdProgramView.this.onAdNativeBeanListener;
                if (function12 != null) {
                    function12.invoke(null);
                }
                Integer num = AdProgramView.this.index;
                if (num != null) {
                    AdProgramView adProgramView = AdProgramView.this;
                    int iIntValue = num.intValue();
                    Function1<Integer, Unit> onAdFailedListener = adProgramView.getOnAdFailedListener();
                    if (onAdFailedListener != null) {
                        onAdFailedListener.invoke(Integer.valueOf(iIntValue));
                    }
                }
                Log.e("AdProgramView", "onError：" + errorInfo);
                FeedAdTracker feedAdTracker = AdProgramView.this.tracker;
                if (feedAdTracker != null) {
                    feedAdTracker.loadAdFailed(AdProgramView.this.getArg1Param(), "Advertisement load failed: " + errorInfo);
                }
            }
        });
        this.umnNativeAd = uMNNativeAd;
        uMNNativeAd.loadAd();
    }

    public final void showAd(Activity mActivity) {
        UMNNativeAdBean uMNNativeAdBean = this.nativeAdBean;
        if (uMNNativeAdBean != null) {
            UMNNativeExtraInfo uMNNativeExtraInfo = new UMNNativeExtraInfo();
            uMNNativeExtraInfo.setChoiceViewLayoutParams(new FrameLayout.LayoutParams(0, 0));
            ViewGroup viewGroup = this.selfRenderView;
            if (viewGroup != null) {
                RenderUtils renderUtils = RenderUtils.INSTANCE;
                UMNNativeMaterial material = uMNNativeAdBean.getMaterial();
                Intrinsics.checkNotNullExpressionValue(material, "getMaterial(...)");
                renderUtils.renderNativeView(mActivity, material, viewGroup, uMNNativeExtraInfo, this.isShowAdTag);
                uMNNativeAdBean.renderView(this.nativeAdView, this.selfRenderView);
                uMNNativeAdBean.register(this.nativeAdView, uMNNativeExtraInfo);
                ViewGroup viewGroup2 = this.containerFl;
                if (viewGroup2 != null) {
                    viewGroup2.addView(this.nativeAdView);
                }
                String str = this.nodeId;
                if (str != null) {
                    ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, str, null, 2, null);
                }
            }
        }
    }

    public final void adLoadTrack(UMNNativeAdBean nativeAd) {
        UMNNativeMaterial material;
        UMNEcpmInfo ecpmInfo;
        String ecpm;
        try {
            String arg1Param = getArg1Param();
            HashMap<String, String> map = nativeAd.extraMap;
            UMNNativeAd uMNNativeAd = this.umnNativeAd;
            if (uMNNativeAd != null && (ecpmInfo = uMNNativeAd.getEcpmInfo()) != null && (ecpm = ecpmInfo.getEcpm()) != null) {
                Intrinsics.checkNotNull(map);
                map.put("ecpm", ecpm);
            }
            Intrinsics.checkNotNull(map);
            UMNNativeAd uMNNativeAd2 = this.umnNativeAd;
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
            FeedAdTracker feedAdTracker = this.tracker;
            if (feedAdTracker != null) {
                feedAdTracker.loadAdSuccess(arg1Param, string, string2, string3);
            }
        } catch (Exception e) {
            FeedAdTracker feedAdTracker2 = this.tracker;
            if (feedAdTracker2 != null) {
                feedAdTracker2.loadAdSuccess(getArg1Param(), "Advertisement track log error: " + e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void observeLifecycle(Context context) {
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        ((LifecycleOwner) context).getLifecycle().addObserver(new LifecycleObserver() { // from class: com.tmall.campus.ad.ubixad.feedad.ui.AdProgramView.observeLifecycle.1
            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                UMNNativeAd uMNNativeAd = AdProgramView.this.umnNativeAd;
                if (uMNNativeAd != null) {
                    uMNNativeAd.destroy();
                }
            }
        });
    }

    public final String findFeedId(boolean isInlist) {
        if (isInlist) {
            return ConfigUtils.readStringConfig("advertisement_ubix_feed_id_graphicsVideoType", "15031399");
        }
        String str = this.nodeId;
        return Intrinsics.areEqual(str, "wash_index_banner") ? ConfigUtils.readStringConfig("advertisement_ubix_feed_id_washHome", "15031649") : Intrinsics.areEqual(str, "pay_success_page") ? ConfigUtils.readStringConfig("advertisement_ubix_feed_id_paySuccess", "15031651") : ConfigUtils.readStringConfig("advertisement_ubix_feed_id_graphicsType", "15031398");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getArg1Param() {
        StringBuilder sb = new StringBuilder();
        String str = this.nodeId;
        String string = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        if (this.position != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('_');
            sb2.append(this.position);
            string = sb2.toString();
        }
        sb.append(string);
        return sb.toString();
    }
}
