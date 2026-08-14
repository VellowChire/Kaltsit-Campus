package com.tmall.campus.p1481ad;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.alibaba.fastjson.JSON;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.orange.util.MD5Util;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1481ad.enums.AdModule;
import com.tmall.campus.p1481ad.manager.AdResourceManager;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.utils.FileUtils;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdSplashView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020&H\u0002J\u0018\u0010'\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010(\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0006\u0010)\u001a\u00020\u001bJ\u001c\u0010*\u001a\u00020\u001b2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019R\u000e\u0010\f\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/ad/AdSplashView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "data", "Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;", "resourceIndex", "", "(Landroid/content/Context;Landroid/view/ViewGroup;Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;I)V", "(Landroid/content/Context;)V", "clAdTag", "clSkip", "countDownTimer", "Landroid/os/CountDownTimer;", "isAdClick", "", "isAdInvoke", "isCountDownEnd", "ivSplash", "Landroid/widget/ImageView;", "observer", "Landroidx/lifecycle/LifecycleObserver;", "onAdClickListener", "Lkotlin/Function1;", "", "", "onAdSkipClickListener", "Lkotlin/Function0;", "getOnAdSkipClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnAdSkipClickListener", "(Lkotlin/jvm/functions/Function0;)V", "tvCountdown", "Landroid/widget/TextView;", "addLifecycleObserver", "owner", "Landroidx/lifecycle/LifecycleOwner;", WeexContainerFragment.KEY_INIT_DATA, "initView", "removeLifecycleOwner", "setOnSplashClickListener", "listener", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAdSplashView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdSplashView.kt\ncom/tmall/campus/ad/AdSplashView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
public final class AdSplashView extends ConstraintLayout {
    public ConstraintLayout clAdTag;
    public ConstraintLayout clSkip;

    @Nullable
    public CountDownTimer countDownTimer;
    public boolean isAdClick;
    public boolean isAdInvoke;
    public boolean isCountDownEnd;
    public ImageView ivSplash;

    @Nullable
    public LifecycleObserver observer;

    @Nullable
    public Function1<? super String, Unit> onAdClickListener;

    @Nullable
    public Function0<Unit> onAdSkipClickListener;
    public TextView tvCountdown;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSplashView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final Function0<Unit> getOnAdSkipClickListener() {
        return this.onAdSkipClickListener;
    }

    public final void setOnAdSkipClickListener(@Nullable Function0<Unit> function0) {
        this.onAdSkipClickListener = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdSplashView(@NotNull Context context, @NotNull ViewGroup parent, @NotNull AdResourceCode.AdResource data, int i) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(data, "data");
        initView(context, parent);
        initData(data, i);
        addLifecycleObserver((LifecycleOwner) context);
    }

    public final void addLifecycleObserver(LifecycleOwner owner) {
        LifecycleObserver lifecycleObserver = new LifecycleObserver() { // from class: com.tmall.campus.ad.AdSplashView.addLifecycleObserver.1
            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                if (AdSplashView.this.isAdClick || (AdSplashView.this.isAdInvoke && AdSplashView.this.isCountDownEnd)) {
                    TextView textView = AdSplashView.this.tvCountdown;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                        textView = null;
                    }
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format(Resource.getString(R$string.ad_countdown), Arrays.copyOf(new Object[]{"0"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                    Function0<Unit> onAdSkipClickListener = AdSplashView.this.getOnAdSkipClickListener();
                    if (onAdSkipClickListener != null) {
                        onAdSkipClickListener.invoke();
                    }
                }
                AdSplashView.this.isAdInvoke = false;
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                if (AdSplashView.this.isAdClick) {
                    CountDownTimer countDownTimer = AdSplashView.this.countDownTimer;
                    if (countDownTimer != null) {
                        countDownTimer.cancel();
                    }
                    AdSplashView.this.countDownTimer = null;
                }
                AdSplashView.this.isAdInvoke = true;
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                AdSplashView.this.isAdInvoke = true;
            }
        };
        this.observer = lifecycleObserver;
        owner.getLifecycle().addObserver(lifecycleObserver);
    }

    public final void initView(Context context, ViewGroup parent) {
        parent.removeAllViews();
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_ad_splash, parent, true);
        View viewFindViewById = viewInflate.findViewById(R$id.iv_splash);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivSplash = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.cl_ad_tag);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.clAdTag = (ConstraintLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.cl_skip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.clSkip = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_skip_countdown);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvCountdown = (TextView) viewFindViewById4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, com.tmall.campus.ad.bean.AdResourceCode$ResourceData, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void initData(AdResourceCode.AdResource data, int resourceIndex) {
        Integer intOrNull;
        final AdResourceCode.ResourceData resourceData;
        ImageView imageView;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List<AdResourceCode.ResourceData> resources = data.getResources();
        ConstraintLayout constraintLayout = null;
        if (resources != null && !resources.isEmpty()) {
            try {
                List<AdResourceCode.ResourceData> resources2 = data.getResources();
                if (resources2 != null && (resourceData = resources2.get(resourceIndex)) != 0) {
                    objectRef.element = resourceData;
                    String url = resourceData.getUrl();
                    if (url != null) {
                        FileUtils fileUtils = FileUtils.INSTANCE;
                        String ad_base_path = AdResourceManager.INSTANCE.getAD_BASE_PATH();
                        String strMd5 = MD5Util.md5(url);
                        Intrinsics.checkNotNullExpressionValue(strMd5, "md5(...)");
                        File fileFindFile = fileUtils.findFile(ad_base_path, strMd5);
                        if (fileFindFile != null) {
                            ImageView imageView2 = this.ivSplash;
                            if (imageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("ivSplash");
                                imageView = null;
                            } else {
                                imageView = imageView2;
                            }
                            ImageViewExtensionsKt.load(imageView, fileFindFile, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                        }
                    }
                    ImageView imageView3 = this.ivSplash;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivSplash");
                        imageView3 = null;
                    }
                    ViewExtensionsKt.setOnThrottleClickListener(imageView3, new Function0<Unit>() { // from class: com.tmall.campus.ad.AdSplashView$initData$1$1$2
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
                            String route = resourceData.getRoute();
                            if (route != null) {
                                AdSplashView adSplashView = this;
                                AdResourceCode.ResourceData resourceData2 = resourceData;
                                adSplashView.isAdClick = true;
                                Function1 function1 = adSplashView.onAdClickListener;
                                if (function1 != null) {
                                    function1.invoke(route);
                                }
                                Logger.INSTANCE.viewClick(AdModule.OPEN_SCREEN_ADS.getModule(), BlockEnum.OPEN_SCREEN_ADS_DETAIL.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, resourceData2));
                            }
                            String jSONString = JSON.toJSONString(resourceData);
                            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                            com.tmall.campus.p1481ad.miaozhen.ViewExtensionsKt.reportMiaoZhenClick(3301, jSONString, resourceData.getMiaozhenActivityId(), resourceData.getMiaozhenSpid(), resourceData.getMiaozhenStatistics());
                        }
                    });
                    Logger logger = Logger.INSTANCE;
                    ImageView imageView4 = this.ivSplash;
                    if (imageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivSplash");
                        imageView4 = null;
                    }
                    logger.bindExposureTag(imageView4, BlockEnum.OPEN_SCREEN_ADS.getBlock(), "0", BeanUtils.INSTANCE.beanToMap(resourceData));
                    String jSONString = JSON.toJSONString(resourceData);
                    Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                    com.tmall.campus.p1481ad.miaozhen.ViewExtensionsKt.reportMiaoZhenExposure(3300, jSONString, resourceData.getMiaozhenActivityId(), resourceData.getMiaozhenSpid(), resourceData.getMiaozhenStatistics());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        String strIsShowAdTag = data.isShowAdTag();
        if (strIsShowAdTag != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsShowAdTag), Boolean.TRUE)) {
            ConstraintLayout constraintLayout2 = this.clAdTag;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAdTag");
                constraintLayout2 = null;
            }
            ViewExtensionsKt.visible(constraintLayout2);
        } else {
            ConstraintLayout constraintLayout3 = this.clAdTag;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAdTag");
                constraintLayout3 = null;
            }
            ViewExtensionsKt.gone(constraintLayout3);
        }
        String duration = data.getDuration();
        CountDownTimer countDownTimer = new CountDownTimer(((duration == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(duration)) == null) ? 5000 : intOrNull.intValue()) + 1000) { // from class: com.tmall.campus.ad.AdSplashView.initData.2
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                long j = millisUntilFinished / ((long) 1000);
                TextView textView = AdSplashView.this.tvCountdown;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCountdown");
                    textView = null;
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Resource.getString(R$string.ad_countdown), Arrays.copyOf(new Object[]{String.valueOf(j)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                Function0<Unit> onAdSkipClickListener;
                AdSplashView.this.isCountDownEnd = true;
                if (!AdSplashView.this.isAdInvoke && (onAdSkipClickListener = AdSplashView.this.getOnAdSkipClickListener()) != null) {
                    onAdSkipClickListener.invoke();
                }
                AdSplashView.this.removeLifecycleOwner();
            }
        };
        this.countDownTimer = countDownTimer;
        countDownTimer.start();
        ConstraintLayout constraintLayout4 = this.clSkip;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSkip");
        } else {
            constraintLayout = constraintLayout4;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.ad.AdSplashView.initData.3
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
                CountDownTimer countDownTimer2 = AdSplashView.this.countDownTimer;
                if (countDownTimer2 != null) {
                    countDownTimer2.cancel();
                }
                AdSplashView.this.countDownTimer = null;
                Function0<Unit> onAdSkipClickListener = AdSplashView.this.getOnAdSkipClickListener();
                if (onAdSkipClickListener != null) {
                    onAdSkipClickListener.invoke();
                }
                Logger logger2 = Logger.INSTANCE;
                String module = AdModule.OPEN_SCREEN_ADS.getModule();
                String block = BlockEnum.OPEN_SCREEN_ADS_SKIP_BUTTON.getBlock();
                AdResourceCode.ResourceData resourceData2 = objectRef.element;
                logger2.viewClick(module, block, resourceData2 != null ? UTDataUtil.INSTANCE.getArgsData(null, resourceData2) : null);
                AdSplashView.this.removeLifecycleOwner();
            }
        });
    }

    public final void setOnSplashClickListener(@Nullable Function1<? super String, Unit> listener) {
        this.onAdClickListener = listener;
    }

    public final void removeLifecycleOwner() {
        Lifecycle lifecycle;
        LifecycleObserver lifecycleObserver = this.observer;
        if (lifecycleObserver != null) {
            Object context = getContext();
            LifecycleOwner lifecycleOwner = context instanceof LifecycleOwner ? (LifecycleOwner) context : null;
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(lifecycleObserver);
            }
        }
        this.observer = null;
    }
}
