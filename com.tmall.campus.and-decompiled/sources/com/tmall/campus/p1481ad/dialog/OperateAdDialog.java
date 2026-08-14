package com.tmall.campus.p1481ad.dialog;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.os.BundleKt;
import androidx.lifecycle.LifecycleOwner;
import com.ali.user.mobile.app.constant.UTConstant;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.R$id;
import com.tmall.campus.p1481ad.R$layout;
import com.tmall.campus.p1481ad.adapter.AdDialogAdapter;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.banner.Banner;
import com.tmall.campus.p1499ui.widget.banner.BannerConfig;
import com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback;
import com.tmall.campus.p1499ui.widget.banner.indicator.BaseIndicator;
import com.tmall.campus.p1499ui.widget.banner.indicator.CircleIndicator;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OperateAdDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 N2\u00020\u0001:\u0001NB\u0007¢\u0006\u0004\bM\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0004J#\u0010\u0010\u001a\u00020\u00022\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u0004R\u001e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00104R0\u00105\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00104\u001a\u0004\b6\u00107\"\u0004\b8\u0010\u0011R\u0018\u00109\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010CR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010H\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006O"}, m86443d2 = {"Lcom/tmall/campus/ad/dialog/OperateAdDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "", "initListener", "()V", "removeIndicator", "", "getDialogLayoutId", "()I", "", "isFullScreen", "()Z", WeexContainerFragment.KEY_INIT_DATA, "initView", "Lkotlin/Function1;", "listener", "setCloseListener", "(Lkotlin/jvm/functions/Function1;)V", "onDestroyView", "onResume", MessageID.onPause, "totalTime", "startCountDown", "(I)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "initIndicator", "(Landroid/content/Context;)V", "initIndicatorAttr", "Lcom/tmall/campus/ui/widget/banner/Banner;", "Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", "banner", "Lcom/tmall/campus/ui/widget/banner/Banner;", "Landroid/widget/ImageView;", "ivCloseAd", "Landroid/widget/ImageView;", "Landroid/widget/FrameLayout;", "flIndicator", "Landroid/widget/FrameLayout;", "Landroid/widget/TextView;", "tvTip", "Landroid/widget/TextView;", "tvCountDown", "Lcom/tmall/campus/ui/widget/banner/indicator/BaseIndicator;", "mIndicator", "Lcom/tmall/campus/ui/widget/banner/indicator/BaseIndicator;", "Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;", "adData", "Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;", "", "nodeId", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "onItemClickListener", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "realCount", "Ljava/lang/Integer;", "Lcom/tmall/campus/ad/adapter/AdDialogAdapter;", "bannerAdapter$delegate", "Lkotlin/Lazy;", "getBannerAdapter", "()Lcom/tmall/campus/ad/adapter/AdDialogAdapter;", "bannerAdapter", "", "margin4", UTConstant.Args.UT_SUCCESS_F, "margin8", "Landroid/os/CountDownTimer;", "countDownTimer", "Landroid/os/CountDownTimer;", "remainTime", "I", "", "showStartTime", "J", "<init>", "Companion", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOperateAdDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperateAdDialog.kt\ncom/tmall/campus/ad/dialog/OperateAdDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,211:1\n1#2:212\n*E\n"})
public final class OperateAdDialog extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public AdResourceCode.AdResource adData;
    public Banner<AdResourceCode.ResourceData> banner;

    @Nullable
    public CountDownTimer countDownTimer;
    public FrameLayout flIndicator;
    public ImageView ivCloseAd;

    @Nullable
    public Function1<? super Boolean, Unit> listener;

    @Nullable
    public BaseIndicator mIndicator;

    @Nullable
    public String nodeId;

    @Nullable
    public Function1<? super String, Unit> onItemClickListener;

    @Nullable
    public Integer realCount;
    public int remainTime;
    public long showStartTime;
    public TextView tvCountDown;
    public TextView tvTip;

    /* JADX INFO: renamed from: bannerAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy bannerAdapter = LazyKt__LazyJVMKt.lazy(new Function0<AdDialogAdapter>() { // from class: com.tmall.campus.ad.dialog.OperateAdDialog$bannerAdapter$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AdDialogAdapter invoke() {
            return new AdDialogAdapter();
        }
    });
    public final float margin4 = Resource.getDimens(R$dimen.dp_4);
    public final float margin8 = Resource.getDimens(R$dimen.dp_8);

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public boolean isFullScreen() {
        return false;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onItemClickListener = function1;
    }

    public final AdDialogAdapter getBannerAdapter() {
        return (AdDialogAdapter) this.bannerAdapter.getValue();
    }

    /* JADX INFO: compiled from: OperateAdDialog.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/ad/dialog/OperateAdDialog$Companion;", "", "()V", "KEY_AD_NODEID", "", "KEY_AD_RESOURCE", AtomString.ATOM_EXT_create, "Lcom/tmall/campus/ad/dialog/OperateAdDialog;", "data", "Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;", "nodeId", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final OperateAdDialog create(@NotNull AdResourceCode.AdResource data, @NotNull String nodeId) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(nodeId, "nodeId");
            OperateAdDialog operateAdDialog = new OperateAdDialog();
            operateAdDialog.setArguments(BundleKt.bundleOf(TuplesKt.m86450to("resource", data), TuplesKt.m86450to("nodeId", nodeId)));
            return operateAdDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.view_operate_ad_dialog;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("resource") : null;
        this.adData = serializable instanceof AdResourceCode.AdResource ? (AdResourceCode.AdResource) serializable : null;
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable("nodeId") : null;
        this.nodeId = serializable2 instanceof String ? (String) serializable2 : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        AdResourceCode.AdResource adResource;
        List<AdResourceCode.ResourceData> resources;
        List<AdResourceCode.ResourceData> resources2;
        String duration;
        String strIsCarousel;
        Boolean booleanStrictOrNull;
        View viewFindViewById = getRootView().findViewById(R$id.banner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.banner = (Banner) viewFindViewById;
        View viewFindViewById2 = getRootView().findViewById(R$id.iv_close_ad);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivCloseAd = (ImageView) viewFindViewById2;
        View viewFindViewById3 = getRootView().findViewById(R$id.fl_indicator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.flIndicator = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = getRootView().findViewById(R$id.tv_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvTip = (TextView) viewFindViewById4;
        View viewFindViewById5 = getRootView().findViewById(R$id.tv_count_down);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvCountDown = (TextView) viewFindViewById5;
        AdResourceCode.AdResource adResource2 = this.adData;
        int iIntValue = 0;
        boolean zBooleanValue = (adResource2 == null || (strIsCarousel = adResource2.isCarousel()) == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(strIsCarousel)) == null) ? false : booleanStrictOrNull.booleanValue();
        Banner<AdResourceCode.ResourceData> banner = this.banner;
        TextView textView = null;
        if (banner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            banner = null;
        }
        getBannerAdapter().setAdNode(this.nodeId);
        getBannerAdapter().setOnItemClickListener(this.onItemClickListener);
        Object objRequireContext = requireContext();
        Intrinsics.checkNotNull(objRequireContext, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        banner.addLifeCycleObserver((LifecycleOwner) objRequireContext);
        banner.setAdapter(getBannerAdapter());
        banner.setAutoLoop(zBooleanValue);
        AdResourceCode.AdResource adResource3 = this.adData;
        if (adResource3 != null && (duration = adResource3.getDuration()) != null) {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(duration);
            banner.setLoopInterval(intOrNull != null ? intOrNull.intValue() : 5000);
        }
        AdResourceCode.AdResource adResource4 = this.adData;
        if (adResource4 != null && (resources2 = adResource4.getResources()) != null) {
            Banner<AdResourceCode.ResourceData> banner2 = this.banner;
            if (banner2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("banner");
                banner2 = null;
            }
            banner2.setData(resources2);
            this.realCount = Integer.valueOf(resources2.size());
        }
        Context context = getContext();
        if (context != null && (adResource = this.adData) != null && (resources = adResource.getResources()) != null && resources.size() > 1) {
            initIndicator(context);
        }
        AdResourceCode.AdResource adResource5 = this.adData;
        if (adResource5 != null && adResource5.getExt() != null) {
            String str = this.nodeId;
            String extension = str != null ? CampusAd.INSTANCE.getExtension(str, "popTips") : null;
            if (extension != null && !StringsKt__StringsJVMKt.isBlank(extension)) {
                TextView textView2 = this.tvTip;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTip");
                    textView2 = null;
                }
                ViewExtensionsKt.visible(textView2);
                TextView textView3 = this.tvTip;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTip");
                    textView3 = null;
                }
                textView3.setText(extension);
            } else {
                TextView textView4 = this.tvTip;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTip");
                    textView4 = null;
                }
                ViewExtensionsKt.gone(textView4);
            }
            String str2 = this.nodeId;
            if (str2 != null) {
                String extension2 = CampusAd.INSTANCE.getExtension(str2, "countDown");
                Integer intOrNull2 = extension2 != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(extension2) : null;
                if (intOrNull2 != null) {
                    iIntValue = intOrNull2.intValue();
                }
            }
            if (iIntValue > 0) {
                TextView textView5 = this.tvCountDown;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCountDown");
                } else {
                    textView = textView5;
                }
                ViewExtensionsKt.visible(textView);
                startCountDown(iIntValue);
            } else {
                TextView textView6 = this.tvCountDown;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCountDown");
                } else {
                    textView = textView6;
                }
                ViewExtensionsKt.gone(textView);
            }
        }
        initListener();
    }

    @SuppressLint({"SetTextI18n"})
    public final void startCountDown(int totalTime) {
        int i = totalTime + 1;
        this.remainTime = i;
        TextView textView = this.tvCountDown;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCountDown");
            textView = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.remainTime);
        sb.append('s');
        textView.setText(sb.toString());
        this.countDownTimer = new CountDownTimer(((long) i) * 1000) { // from class: com.tmall.campus.ad.dialog.OperateAdDialog.startCountDown.1
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                OperateAdDialog.this.remainTime = (int) (millisUntilFinished / ((long) 1000));
                TextView textView2 = OperateAdDialog.this.tvCountDown;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCountDown");
                    textView2 = null;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(OperateAdDialog.this.remainTime);
                sb2.append('s');
                textView2.setText(sb2.toString());
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                Function1 function1 = OperateAdDialog.this.listener;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                OperateAdDialog.this.dismiss();
            }
        }.start();
    }

    public final void initIndicator(Context context) {
        removeIndicator();
        this.mIndicator = new CircleIndicator(context);
        initIndicatorAttr();
        FrameLayout frameLayout = this.flIndicator;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flIndicator");
            frameLayout = null;
        }
        BaseIndicator baseIndicator = this.mIndicator;
        frameLayout.addView(baseIndicator != null ? baseIndicator.getIndicatorView() : null);
    }

    private final void initListener() {
        Banner<AdResourceCode.ResourceData> banner = this.banner;
        ImageView imageView = null;
        if (banner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("banner");
            banner = null;
        }
        banner.setOnBackgroundChangeListener(new OnBackgroundChangeCallback<AdResourceCode.ResourceData>() { // from class: com.tmall.campus.ad.dialog.OperateAdDialog.initListener.1
            @Override // com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback
            public void onPageScrolledFinish() {
            }

            @Override // com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback
            public void onPageSelected(int realPosition, @NotNull List<? extends AdResourceCode.ResourceData> pageResList) {
                Intrinsics.checkNotNullParameter(pageResList, "pageResList");
                BaseIndicator baseIndicator = OperateAdDialog.this.mIndicator;
                if (baseIndicator != null) {
                    baseIndicator.onPageSelected(realPosition);
                }
            }

            @Override // com.tmall.campus.p1499ui.widget.banner.OnBackgroundChangeCallback
            public void onPageScrolled(int realPosition, float positionOffset, int positionOffsetPixels) {
                BaseIndicator baseIndicator = OperateAdDialog.this.mIndicator;
                if (baseIndicator != null) {
                    baseIndicator.onPageScrolled(realPosition, positionOffset, positionOffsetPixels);
                }
            }
        });
        ImageView imageView2 = this.ivCloseAd;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCloseAd");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ad.dialog.OperateAdDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OperateAdDialog.initListener$lambda$7(this.f$0, view);
            }
        });
    }

    public static final void initListener$lambda$7(OperateAdDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CountDownTimer countDownTimer = this$0.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this$0.countDownTimer = null;
        Function1<? super Boolean, Unit> function1 = this$0.listener;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        this$0.dismiss();
    }

    private final void removeIndicator() {
        BaseIndicator baseIndicator = this.mIndicator;
        if ((baseIndicator != null ? baseIndicator.getIndicatorView() : null) != null) {
            FrameLayout frameLayout = this.flIndicator;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flIndicator");
                frameLayout = null;
            }
            BaseIndicator baseIndicator2 = this.mIndicator;
            frameLayout.removeView(baseIndicator2 != null ? baseIndicator2.getIndicatorView() : null);
        }
    }

    public final void initIndicatorAttr() {
        BannerConfig config;
        BaseIndicator baseIndicator = this.mIndicator;
        if (baseIndicator != null && (config = baseIndicator.getConfig()) != null) {
            config.setIndicatorWidth(this.margin4);
            config.setIndicatorHeight(this.margin4);
            config.setIndicatorRadius(this.margin4);
            config.setIndicatorSpan(this.margin8);
            config.setCornerRadius(this.margin8);
            Resource resource = Resource.INSTANCE;
            config.setNormalColor(resource.getColor(R$color.indicator_unselect_color));
            config.setSelectedColor(resource.getColor(R$color.indicator_selected_color));
        }
        Integer num = this.realCount;
        if (num != null) {
            int iIntValue = num.intValue();
            BaseIndicator baseIndicator2 = this.mIndicator;
            if (baseIndicator2 != null) {
                baseIndicator2.onPageChange(iIntValue);
            }
            BaseIndicator baseIndicator3 = this.mIndicator;
            if (baseIndicator3 != null) {
                baseIndicator3.requestLayout();
            }
        }
    }

    public final void setCloseListener(@Nullable Function1<? super Boolean, Unit> listener) {
        this.listener = listener;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.listener = null;
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.countDownTimer = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.showStartTime = SystemClock.uptimeMillis();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("duration", String.valueOf(SystemClock.uptimeMillis() - this.showStartTime)));
        Logger.INSTANCE.customExposure("page_operate_ad", BlockEnum.OPERATE_AD_POP_OPEN.getBlock() + '_' + this.nodeId, "0", mapMapOf);
    }
}
