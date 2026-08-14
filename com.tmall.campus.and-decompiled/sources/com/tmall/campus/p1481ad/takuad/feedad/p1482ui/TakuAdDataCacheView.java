package com.tmall.campus.p1481ad.takuad.feedad.p1482ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.anythink.nativead.api.ATNative;
import com.anythink.nativead.api.ATNativeAdView;
import com.anythink.nativead.api.ATNativeMaterial;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.api.NativeAd;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1481ad.R$layout;
import com.tmall.campus.p1481ad.takuad.feedad.util.TakuRenderUtils;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TakuAdDataCacheView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B?\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0002\u0010\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J@\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/feedad/ui/TakuAdDataCacheView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "adid", "", "nativeAdBean", "Lcom/anythink/nativead/api/NativeAd;", "listener", "Lkotlin/Function1;", "", "", "(Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/String;Lcom/anythink/nativead/api/NativeAd;Lkotlin/jvm/functions/Function1;)V", "(Landroid/content/Context;)V", "containerFl", "nativeAd", "nodeId", "onAdCloseListener", "type", "findFeedId", "programNode", "initView", "showAd", "Companion", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTakuAdDataCacheView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TakuAdDataCacheView.kt\ncom/tmall/campus/ad/takuad/feedad/ui/TakuAdDataCacheView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
public final class TakuAdDataCacheView extends ConstraintLayout {

    @Nullable
    public ViewGroup containerFl;

    @Nullable
    public NativeAd nativeAd;

    @Nullable
    public String nodeId;

    @Nullable
    public Function1<? super Boolean, Unit> onAdCloseListener;

    @Nullable
    public String type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakuAdDataCacheView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TakuAdDataCacheView(@NotNull Context context, @NotNull ViewGroup parent, @NotNull String adid, @Nullable NativeAd nativeAd, @Nullable Function1<? super Boolean, Unit> function1) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(adid, "adid");
        initView(context, parent, adid, nativeAd, function1);
    }

    public final void initView(Context context, ViewGroup parent, String adid, NativeAd nativeAdBean, Function1<? super Boolean, Unit> listener) {
        parent.removeAllViews();
        this.nativeAd = nativeAdBean;
        this.containerFl = parent;
        this.onAdCloseListener = listener;
        try {
            this.nodeId = StringsKt__StringsKt.substringBeforeLast$default(adid, "_", (String) null, 2, (Object) null);
            this.type = StringsKt__StringsKt.substringAfterLast$default(adid, "_", (String) null, 2, (Object) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        showAd(context);
    }

    public final void showAd(Context context) {
        ATNativeAdView aTNativeAdView = new ATNativeAdView(context);
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_feed_vertical, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        String str = this.nodeId;
        if (str != null) {
            ATNative.entryAdScenario(findFeedId(str), null);
        }
        NativeAd nativeAd = this.nativeAd;
        if (nativeAd == null || !nativeAd.isValid() || nativeAd.isNativeExpress()) {
            return;
        }
        ATNativePrepareInfo aTNativePrepareInfo = new ATNativePrepareInfo();
        TakuRenderUtils takuRenderUtils = TakuRenderUtils.INSTANCE;
        ATNativeMaterial adMaterial = nativeAd.getAdMaterial();
        Intrinsics.checkNotNullExpressionValue(adMaterial, "getAdMaterial(...)");
        TakuRenderUtils.bindSelfRenderView$default(takuRenderUtils, context, adMaterial, viewGroup, aTNativePrepareInfo, false, false, 48, null);
        nativeAd.renderAdContainer(aTNativeAdView, viewGroup);
        nativeAd.prepare(aTNativeAdView, aTNativePrepareInfo);
        View closeView = aTNativePrepareInfo.getCloseView();
        if (closeView != null) {
            Intrinsics.checkNotNull(closeView);
            ViewExtensionsKt.setOnThrottleClickListener(closeView, new Function0<Unit>() { // from class: com.tmall.campus.ad.takuad.feedad.ui.TakuAdDataCacheView$showAd$2$1$1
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
                    Function1 function1 = this.this$0.onAdCloseListener;
                    if (function1 != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                }
            });
        }
        ViewGroup viewGroup2 = this.containerFl;
        if (viewGroup2 != null) {
            viewGroup2.addView(aTNativeAdView);
        }
    }

    public final String findFeedId(String programNode) {
        return ConfigUtils.readStringConfig("taku_feed_id_graphicsVideoType", "b1ght20n6hi3es");
    }
}
