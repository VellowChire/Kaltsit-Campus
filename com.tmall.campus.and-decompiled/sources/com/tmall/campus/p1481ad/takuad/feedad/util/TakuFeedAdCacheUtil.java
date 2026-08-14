package com.tmall.campus.p1481ad.takuad.feedad.util;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.nativead.api.ATNative;
import com.anythink.nativead.api.ATNativeAdView;
import com.anythink.nativead.api.ATNativeMaterial;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.api.NativeAd;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1481ad.R$layout;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TakuFeedAdCacheUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002JN\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/feedad/util/TakuFeedAdCacheUtil;", "", "()V", "findFeedId", "", "programNode", "showAd", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "nativeAd", "Lcom/anythink/nativead/api/NativeAd;", "node", "isShowAdTag", "", "isBindAdView", "listener", "Lkotlin/Function0;", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTakuFeedAdCacheUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TakuFeedAdCacheUtil.kt\ncom/tmall/campus/ad/takuad/feedad/util/TakuFeedAdCacheUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
public final class TakuFeedAdCacheUtil {

    @NotNull
    public static final TakuFeedAdCacheUtil INSTANCE = new TakuFeedAdCacheUtil();

    public final void showAd(@NotNull Context context, @NotNull ViewGroup parent, @Nullable NativeAd nativeAd, @Nullable String node, boolean isShowAdTag, boolean isBindAdView, @Nullable final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        ATNativeAdView aTNativeAdView = new ATNativeAdView(context);
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_feed_horizontal, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        if (node != null) {
            ATNative.entryAdScenario(INSTANCE.findFeedId(node), null);
        }
        if (nativeAd == null || !nativeAd.isValid() || nativeAd.isNativeExpress()) {
            return;
        }
        ATNativePrepareInfo aTNativePrepareInfo = new ATNativePrepareInfo();
        TakuRenderUtils takuRenderUtils = TakuRenderUtils.INSTANCE;
        ATNativeMaterial adMaterial = nativeAd.getAdMaterial();
        Intrinsics.checkNotNullExpressionValue(adMaterial, "getAdMaterial(...)");
        takuRenderUtils.bindSelfRenderView(context, adMaterial, viewGroup, aTNativePrepareInfo, isShowAdTag, false);
        if (isBindAdView) {
            nativeAd.renderAdContainer(aTNativeAdView, viewGroup);
            nativeAd.prepare(aTNativeAdView, aTNativePrepareInfo);
            View closeView = aTNativePrepareInfo.getCloseView();
            if (closeView != null) {
                Intrinsics.checkNotNull(closeView);
                ViewExtensionsKt.setOnThrottleClickListener(closeView, new Function0<Unit>() { // from class: com.tmall.campus.ad.takuad.feedad.util.TakuFeedAdCacheUtil$showAd$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Function0<Unit> function0 = listener;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                });
            }
            parent.addView(aTNativeAdView);
            return;
        }
        parent.addView(viewGroup);
    }

    public final String findFeedId(String programNode) {
        String programAdId = AdConfigManager.INSTANCE.getProgramAdId(programNode);
        return programAdId == null ? "0" : programAdId;
    }
}
