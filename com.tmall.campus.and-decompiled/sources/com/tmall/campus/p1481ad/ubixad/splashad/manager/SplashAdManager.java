package com.tmall.campus.p1481ad.ubixad.splashad.manager;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.alibaba.fastjson.JSON;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.AdError;
import com.anythink.splashad.api.ATSplashAd;
import com.anythink.splashad.api.ATSplashAdExtraInfo;
import com.anythink.splashad.api.ATSplashExListener;
import com.didi.drouter.api.DRouter;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.ILauncher;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdTakuBizType;
import com.tmall.campus.p1481ad.enums.AdType;
import com.tmall.campus.p1481ad.manager.AdConfigManager;
import com.tmall.campus.p1481ad.takuad.splashad.track.TakuSplashTracker;
import com.tmall.campus.p1481ad.ubixad.splashad.track.SplashTracker;
import com.tmall.campus.p1481ad.ubixad.splashad.utils.SplashAdHelper;
import com.tmall.campus.p1481ad.ubixad.splashad.utils.SplashAdUtil;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.StatusBarUtil;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SplashAdManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bd\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0011\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u0004J'\u0010\u001e\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b&\u0010\u0019J\u001d\u0010'\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b'\u0010%J\u0018\u0010(\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\n¢\u0006\u0004\b+\u0010,J0\u0010-\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0010\u001a\u00020\nH\u0086@¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u001b¢\u0006\u0004\b/\u00100J\u001b\u00103\u001a\u00020\u00022\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000201¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0002¢\u0006\u0004\b5\u0010\u0004J'\u00106\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b6\u0010\u0012J!\u00108\u001a\u00020\u00022\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000207¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0002¢\u0006\u0004\b:\u0010\u0004J\u001b\u0010;\u001a\u00020\u00022\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000201¢\u0006\u0004\b;\u00104J\r\u0010<\u001a\u00020\u0002¢\u0006\u0004\b<\u0010\u0004J\r\u0010=\u001a\u00020\u0002¢\u0006\u0004\b=\u0010\u0004J!\u0010@\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\n2\b\u0010?\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010IR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010IR\u0016\u0010J\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010IR\u0016\u0010K\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0016\u0010L\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010IR\u001e\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR$\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001e\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR2\u0010X\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0Vj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001d\u0010_\u001a\u0004\u0018\u00010Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010SR\u0018\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006e"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/splashad/manager/SplashAdManager;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "Landroidx/lifecycle/LifecycleObserver;", "observeLifecycle", "()Landroidx/lifecycle/LifecycleObserver;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "adid", "Landroid/view/ViewGroup;", "rootView", "showCampusAd", "(Landroid/content/Context;Ljava/lang/String;Landroid/view/ViewGroup;)V", "bizType", "loadTakuAd", "(Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/String;)V", "findSplashId", "(Ljava/lang/String;)Ljava/lang/String;", "adDisplayCountAdd", "(Ljava/lang/String;)V", "onAdDisplayEnd", "setBarScreen", "(Landroid/content/Context;)V", "init", "", "splitExecute", "isHotStart", "initAdConfig", "(Landroid/content/Context;ZZ)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "clearAdObserver", "(Landroidx/lifecycle/LifecycleOwner;)V", "showColdSplashAd", "(Landroid/content/Context;Landroid/view/ViewGroup;)V", "loadHotSplashAd", "showHotSplashAd", "loadAd", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adData", "loadCampusAd", "(Ljava/lang/String;)Z", "loadTakuAdSync", "(Landroid/content/Context;Landroid/view/ViewGroup;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adIsValid", "()Z", "Lkotlin/Function0;", "listener", "setOnAdShowEndListener", "(Lkotlin/jvm/functions/Function0;)V", "unRegisterListener", "showTakuAd", "Lkotlin/Function1;", "setOnAdShowStartListener", "(Lkotlin/jvm/functions/Function1;)V", "unRegisterAdShowListener", "setOnSplashAdClickListener", "unRegisterAdClickListener", DXBindingXConstant.RESET, WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "", "hotLaunchIntervel", "I", "getHotLaunchIntervel", "()I", "setHotLaunchIntervel", "(I)V", "Z", "mForceGoMain", "isTimerFinish", "hotAdLoadFailed", "onAdDisplayEndListener", "Lkotlin/jvm/functions/Function0;", "onAdShowListener", "Lkotlin/jvm/functions/Function1;", "onAdClickListener", "hotAdid", "Ljava/lang/String;", "adObserver", "Landroidx/lifecycle/LifecycleObserver;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "splashInfoMap", "Ljava/util/HashMap;", "Lcom/tmall/campus/ad/ILauncher;", "launcher$delegate", "Lkotlin/Lazy;", "getLauncher", "()Lcom/tmall/campus/ad/ILauncher;", "launcher", "ADVERTISEMENT_BLOCK_ID", "Lcom/anythink/splashad/api/ATSplashAd;", "takuSplashAd", "Lcom/anythink/splashad/api/ATSplashAd;", "<init>", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSplashAdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashAdManager.kt\ncom/tmall/campus/ad/ubixad/splashad/manager/SplashAdManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,527:1\n1#2:528\n314#3,11:529\n*S KotlinDebug\n*F\n+ 1 SplashAdManager.kt\ncom/tmall/campus/ad/ubixad/splashad/manager/SplashAdManager\n*L\n308#1:529,11\n*E\n"})
public final class SplashAdManager implements IConfigListener {

    @NotNull
    public static final String ADVERTISEMENT_BLOCK_ID;

    @NotNull
    public static final SplashAdManager INSTANCE;

    @Nullable
    public static LifecycleObserver adObserver;
    public static boolean hotAdLoadFailed;

    @Nullable
    public static String hotAdid;
    public static int hotLaunchIntervel;
    public static boolean isHotStart;
    public static boolean isTimerFinish;

    /* JADX INFO: renamed from: launcher$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy launcher;
    public static boolean mForceGoMain;

    @Nullable
    public static Function0<Unit> onAdClickListener;

    @Nullable
    public static Function0<Unit> onAdDisplayEndListener;

    @Nullable
    public static Function1<? super String, Unit> onAdShowListener;

    @NotNull
    public static HashMap<String, String> splashInfoMap;
    public static boolean splitExecute;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    public static ATSplashAd takuSplashAd;

    public final int getHotLaunchIntervel() {
        return hotLaunchIntervel;
    }

    static {
        SplashAdManager splashAdManager = new SplashAdManager();
        INSTANCE = splashAdManager;
        splashInfoMap = new HashMap<>();
        launcher = LazyKt__LazyJVMKt.lazy(new Function0<ILauncher>() { // from class: com.tmall.campus.ad.ubixad.splashad.manager.SplashAdManager$launcher$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ILauncher invoke() {
                return (ILauncher) DRouter.build(ILauncher.class).getService(new Object[0]);
            }
        });
        ADVERTISEMENT_BLOCK_ID = AppInfo.INSTANCE.getEnv() == 0 ? "15001225" : "15001182";
        splashAdManager.init();
    }

    public final ILauncher getLauncher() {
        return (ILauncher) launcher.getValue();
    }

    public final void init() {
        initData();
    }

    private final void initData() {
        hotLaunchIntervel = ConfigUtils.readIntConfig("advertisement_splash_hotLaunching_interval", 60);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initAdConfig(@Nullable Context context, boolean splitExecute2, boolean isHotStart2) {
        if (context != 0 && adObserver == null) {
            LifecycleObserver lifecycleObserverObserveLifecycle = INSTANCE.observeLifecycle();
            adObserver = lifecycleObserverObserveLifecycle;
            if (lifecycleObserverObserveLifecycle != null) {
                ((LifecycleOwner) context).getLifecycle().addObserver(lifecycleObserverObserveLifecycle);
            }
        }
        splitExecute = splitExecute2;
        isHotStart = isHotStart2;
    }

    public final LifecycleObserver observeLifecycle() {
        return new LifecycleObserver() { // from class: com.tmall.campus.ad.ubixad.splashad.manager.SplashAdManager.observeLifecycle.1
            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                if (SplashAdManager.mForceGoMain && SplashAdManager.isTimerFinish) {
                    SplashAdManager.INSTANCE.onAdDisplayEnd();
                }
                SplashAdManager.mForceGoMain = false;
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                SplashAdManager.mForceGoMain = true;
            }
        };
    }

    public final void clearAdObserver(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        LifecycleObserver lifecycleObserver = adObserver;
        if (lifecycleObserver != null) {
            owner.getLifecycle().removeObserver(lifecycleObserver);
            adObserver = null;
        }
    }

    public final void showColdSplashAd(@NotNull Context context, @NotNull ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        String adid$default = CampusAd.getAdid$default(AdType.SPLASH.getType(), null, null, null, 14, null);
        if (adid$default != null && !StringsKt__StringsJVMKt.isBlank(adid$default)) {
            showCampusAd(context, adid$default, rootView);
            return;
        }
        SplashAdHelper splashAdHelper = SplashAdHelper.INSTANCE;
        if (splashAdHelper.checkZMColdAd()) {
            loadTakuAd(context, rootView, AdTakuBizType.f71399ZM.getType());
            return;
        }
        if (splashAdHelper.checkVocColdAd()) {
            loadTakuAd(context, rootView, AdTakuBizType.VOC.getType());
        } else if (splashAdHelper.checkTakuColdAd()) {
            loadTakuAd(context, rootView, AdTakuBizType.CAMPUS.getType());
        } else {
            onAdDisplayEnd();
        }
    }

    public final void loadHotSplashAd(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String adid$default = CampusAd.getAdid$default(AdType.SPLASH.getType(), null, null, null, 14, null);
        hotAdid = adid$default;
        if (adid$default == null || StringsKt__StringsJVMKt.isBlank(adid$default)) {
            SplashAdHelper splashAdHelper = SplashAdHelper.INSTANCE;
            if (splashAdHelper.checkZMHotAd()) {
                loadTakuAd$default(this, context, null, AdTakuBizType.f71399ZM.getType(), 2, null);
                return;
            }
            if (splashAdHelper.checkVocHotAd()) {
                loadTakuAd$default(this, context, null, AdTakuBizType.VOC.getType(), 2, null);
            } else if (splashAdHelper.checkTakuHotAd()) {
                loadTakuAd$default(this, context, null, AdTakuBizType.CAMPUS.getType(), 2, null);
            } else {
                onAdDisplayEnd();
                hotAdLoadFailed = true;
            }
        }
    }

    public final void showHotSplashAd(@NotNull Context context, @NotNull ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        String str = hotAdid;
        if (str != null && !StringsKt__StringsJVMKt.isBlank(str)) {
            SplashTracker.INSTANCE.showOperateAd(new String[0]);
            String str2 = hotAdid;
            Intrinsics.checkNotNull(str2);
            showCampusAd(context, str2, rootView);
            return;
        }
        SplashTracker.INSTANCE.showProgramAd(new String[0]);
        if (SplashAdUtil.INSTANCE.takuAdSwitch()) {
            SplashAdHelper splashAdHelper = SplashAdHelper.INSTANCE;
            if (splashAdHelper.checkZMHotAd()) {
                showTakuAd(context, rootView, AdTakuBizType.f71399ZM.getType());
                return;
            }
            if (splashAdHelper.checkVocHotAd()) {
                showTakuAd(context, rootView, AdTakuBizType.VOC.getType());
                return;
            } else if (splashAdHelper.checkTakuHotAd()) {
                showTakuAd(context, rootView, AdTakuBizType.CAMPUS.getType());
                return;
            } else {
                onAdDisplayEnd();
                return;
            }
        }
        onAdDisplayEnd();
    }

    @Nullable
    public final Object loadAd(@NotNull Context context, @NotNull Continuation<? super Unit> continuation) {
        SplashAdHelper splashAdHelper = SplashAdHelper.INSTANCE;
        if (splashAdHelper.checkZMHotAd()) {
            return loadTakuAdSync$default(this, context, null, AdTakuBizType.f71399ZM.getType(), continuation, 2, null);
        }
        if (splashAdHelper.checkVocHotAd()) {
            return loadTakuAdSync$default(this, context, null, AdTakuBizType.VOC.getType(), continuation, 2, null);
        }
        if (splashAdHelper.checkTakuColdAd()) {
            return loadTakuAdSync$default(this, context, null, AdTakuBizType.CAMPUS.getType(), continuation, 2, null);
        }
        return Unit.INSTANCE;
    }

    public final boolean loadCampusAd(@NotNull String adData) {
        Intrinsics.checkNotNullParameter(adData, "adData");
        String adid$default = CampusAd.getAdid$default(AdType.SPLASH.getType(), null, adData, null, 10, null);
        hotAdid = adid$default;
        return !(adid$default == null || StringsKt__StringsJVMKt.isBlank(adid$default));
    }

    public final void showCampusAd(Context context, String adid, ViewGroup rootView) {
        setBarScreen(context);
        CampusAd campusAd = CampusAd.INSTANCE;
        campusAd.setOnAdSkipListener(new Function0<Unit>() { // from class: com.tmall.campus.ad.ubixad.splashad.manager.SplashAdManager.showCampusAd.1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Function0 function0 = SplashAdManager.onAdClickListener;
                if (function0 != null) {
                    function0.invoke();
                }
                SplashAdManager.INSTANCE.onAdDisplayEnd();
            }
        });
        campusAd.show(context, rootView, adid, (32 & 8) != 0 ? null : null, (32 & 16) != 0 ? null : null, (32 & 32) != 0 ? null : null, (32 & 64) != 0 ? null : null);
        Function1<? super String, Unit> function1 = onAdShowListener;
        if (function1 != null) {
            function1.invoke(adid);
        }
    }

    public static /* synthetic */ void loadTakuAd$default(SplashAdManager splashAdManager, Context context, ViewGroup viewGroup, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            viewGroup = null;
        }
        if ((i & 4) != 0) {
            str = AdTakuBizType.CAMPUS.getType();
        }
        splashAdManager.loadTakuAd(context, viewGroup, str);
    }

    public final void loadTakuAd(final Context context, final ViewGroup rootView, final String bizType) {
        if (SplashAdUtil.INSTANCE.takuAdSwitch()) {
            if (takuSplashAd != null) {
                if (isHotStart || rootView == null) {
                    return;
                }
                mForceGoMain = false;
                isTimerFinish = false;
                showTakuAd$default(INSTANCE, context, rootView, null, 4, null);
                return;
            }
            TakuSplashTracker.INSTANCE.setTrackerModule(isHotStart);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ATSplashAd aTSplashAd = new ATSplashAd(AppInfo.INSTANCE.getApplication(), findSplashId(bizType), new ATSplashExListener() { // from class: com.tmall.campus.ad.ubixad.splashad.manager.SplashAdManager$loadTakuAd$listener$1
                @Override // com.anythink.splashad.api.ATSplashExListener
                public void onDeeplinkCallback(@Nullable ATAdInfo p0, boolean p1) {
                }

                @Override // com.anythink.splashad.api.ATSplashExListener
                public void onDownloadConfirm(@Nullable Context p0, @Nullable ATAdInfo p1, @Nullable ATNetworkConfirmInfo p2) {
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdLoaded(boolean isTimeout) {
                    ViewGroup viewGroup;
                    if (!isTimeout) {
                        SplashAdManager.hotAdLoadFailed = false;
                        TakuSplashTracker takuSplashTracker = TakuSplashTracker.INSTANCE;
                        String[] strArr = new String[3];
                        strArr[0] = "Taku Advertisement load success";
                        String strEncryptUserId = DecryptUtil.INSTANCE.encryptUserId(AppInfo.INSTANCE.getUtdid());
                        if (strEncryptUserId == null) {
                            strEncryptUserId = "";
                        }
                        strArr[1] = strEncryptUserId;
                        SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
                        strArr[2] = splashAdManager.findSplashId(bizType);
                        takuSplashTracker.loadAdSuccess(strArr);
                        Log.e("AdManager", "Taku AdManager duration：" + (System.currentTimeMillis() - jCurrentTimeMillis));
                        if (SplashAdManager.splitExecute || (viewGroup = rootView) == null) {
                            return;
                        }
                        SplashAdManager.showTakuAd$default(splashAdManager, context, viewGroup, null, 4, null);
                        return;
                    }
                    SplashAdManager.INSTANCE.onAdDisplayEnd();
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdLoadTimeout() {
                    SplashAdManager.INSTANCE.onAdDisplayEnd();
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onNoAdError(@NotNull AdError adError) {
                    Intrinsics.checkNotNullParameter(adError, "adError");
                    SplashAdManager.hotAdLoadFailed = true;
                    SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
                    TakuSplashTracker.INSTANCE.loadAdFailed("Taku Advertisement load failed: " + adError, splashAdManager.findSplashId(bizType));
                    Logger.e$default(Logger.INSTANCE, "AdManager", "Taku onError：" + adError.getFullErrorInfo(), null, 4, null);
                    if (SplashAdManager.isHotStart) {
                        return;
                    }
                    splashAdManager.onAdDisplayEnd();
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdShow(@NotNull ATAdInfo entity) {
                    ILauncher launcher2;
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    if (!SplashAdManager.isHotStart && (launcher2 = SplashAdManager.INSTANCE.getLauncher()) != null) {
                        launcher2.launchTracker();
                    }
                    TakuSplashTracker.INSTANCE.showAdSuccess("Taku Advertisement show success：" + entity, SplashAdManager.INSTANCE.findSplashId(bizType));
                    Logger.e$default(Logger.INSTANCE, "AdManager", "Taku onAdShow success：" + entity, null, 4, null);
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdClick(@Nullable ATAdInfo p0) {
                    TakuSplashTracker.INSTANCE.clickAd("Taku Advertisement click", SplashAdManager.INSTANCE.findSplashId(bizType));
                    SplashAdManager.isTimerFinish = true;
                    Function0 function0 = SplashAdManager.onAdClickListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdDismiss(@NotNull ATAdInfo entity, @NotNull ATSplashAdExtraInfo splashAdExtraInfo) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    Intrinsics.checkNotNullParameter(splashAdExtraInfo, "splashAdExtraInfo");
                    if (splashAdExtraInfo.getDismissType() == 99) {
                        SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
                        TakuSplashTracker.INSTANCE.showAdFailed("Taku Advertisement show failed：" + splashAdExtraInfo, splashAdManager.findSplashId(bizType));
                        Logger.e$default(Logger.INSTANCE, "AdManager", "Taku show failed：" + splashAdExtraInfo, null, 4, null);
                        splashAdManager.onAdDisplayEnd();
                    }
                    if (splashAdExtraInfo.getDismissType() == 2) {
                        TakuSplashTracker.INSTANCE.skipAd("Taku Advertisement skip", SplashAdManager.INSTANCE.findSplashId(bizType));
                    } else {
                        TakuSplashTracker.INSTANCE.closeAd("Taku Advertisement dismiss", SplashAdManager.INSTANCE.findSplashId(bizType));
                    }
                    SplashAdManager.isTimerFinish = true;
                    if (SplashAdManager.mForceGoMain) {
                        return;
                    }
                    SplashAdManager.INSTANCE.onAdDisplayEnd();
                }
            });
            takuSplashAd = aTSplashAd;
            aTSplashAd.loadAd();
        }
    }

    public static /* synthetic */ Object loadTakuAdSync$default(SplashAdManager splashAdManager, Context context, ViewGroup viewGroup, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            viewGroup = null;
        }
        if ((i & 4) != 0) {
            str = AdTakuBizType.CAMPUS.getType();
        }
        return splashAdManager.loadTakuAdSync(context, viewGroup, str, continuation);
    }

    @Nullable
    public final Object loadTakuAdSync(@NotNull final Context context, @Nullable final ViewGroup viewGroup, @NotNull final String str, @NotNull Continuation<? super Unit> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (SplashAdUtil.INSTANCE.takuAdSwitch()) {
            TakuSplashTracker.INSTANCE.setTrackerModule(isHotStart);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            takuSplashAd = new ATSplashAd(AppInfo.INSTANCE.getApplication(), INSTANCE.findSplashId(str), new ATSplashExListener() { // from class: com.tmall.campus.ad.ubixad.splashad.manager.SplashAdManager$loadTakuAdSync$2$listener$1
                @Override // com.anythink.splashad.api.ATSplashExListener
                public void onDeeplinkCallback(@Nullable ATAdInfo p0, boolean p1) {
                }

                @Override // com.anythink.splashad.api.ATSplashExListener
                public void onDownloadConfirm(@Nullable Context p0, @Nullable ATAdInfo p1, @Nullable ATNetworkConfirmInfo p2) {
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdLoaded(boolean isTimeout) {
                    ViewGroup viewGroup2;
                    if (isTimeout) {
                        SplashAdManager.INSTANCE.onAdDisplayEnd();
                        return;
                    }
                    TakuSplashTracker takuSplashTracker = TakuSplashTracker.INSTANCE;
                    String[] strArr = new String[3];
                    strArr[0] = "Taku Advertisement load success";
                    String strEncryptUserId = DecryptUtil.INSTANCE.encryptUserId(AppInfo.INSTANCE.getUtdid());
                    if (strEncryptUserId == null) {
                        strEncryptUserId = "";
                    }
                    strArr[1] = strEncryptUserId;
                    SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
                    strArr[2] = splashAdManager.findSplashId(str);
                    takuSplashTracker.loadAdSuccess(strArr);
                    Log.e("AdManager", "Taku AdManager duration：" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    if (!SplashAdManager.splitExecute && (viewGroup2 = viewGroup) != null) {
                        SplashAdManager.showTakuAd$default(splashAdManager, context, viewGroup2, null, 4, null);
                    }
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Unit.INSTANCE, null, 2, null);
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdLoadTimeout() {
                    SplashAdManager.INSTANCE.onAdDisplayEnd();
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onNoAdError(@NotNull AdError adError) {
                    Intrinsics.checkNotNullParameter(adError, "adError");
                    SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
                    TakuSplashTracker.INSTANCE.loadAdFailed("Taku Advertisement load failed: " + adError, splashAdManager.findSplashId(str));
                    Logger.e$default(Logger.INSTANCE, "AdManager", "Taku onError：" + adError.getFullErrorInfo(), null, 4, null);
                    if (!SplashAdManager.isHotStart) {
                        splashAdManager.onAdDisplayEnd();
                    }
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdShow(@NotNull ATAdInfo entity) {
                    ILauncher launcher2;
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    if (!SplashAdManager.isHotStart && (launcher2 = SplashAdManager.INSTANCE.getLauncher()) != null) {
                        launcher2.launchTracker();
                    }
                    TakuSplashTracker.INSTANCE.showAdSuccess("Taku Advertisement show success：" + entity, SplashAdManager.INSTANCE.findSplashId(str));
                    Logger.e$default(Logger.INSTANCE, "AdManager", "Taku onAdShow success：" + entity, null, 4, null);
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdClick(@Nullable ATAdInfo p0) {
                    TakuSplashTracker.INSTANCE.clickAd("Taku Advertisement click", SplashAdManager.INSTANCE.findSplashId(str));
                    SplashAdManager.isTimerFinish = true;
                    Function0 function0 = SplashAdManager.onAdClickListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // com.anythink.splashad.api.ATSplashAdListener
                public void onAdDismiss(@NotNull ATAdInfo entity, @NotNull ATSplashAdExtraInfo splashAdExtraInfo) {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    Intrinsics.checkNotNullParameter(splashAdExtraInfo, "splashAdExtraInfo");
                    if (splashAdExtraInfo.getDismissType() == 99) {
                        SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
                        TakuSplashTracker.INSTANCE.showAdFailed("Taku Advertisement show failed：" + splashAdExtraInfo, splashAdManager.findSplashId(str));
                        Log.e("AdManager", "Taku show failed：" + splashAdExtraInfo);
                        splashAdManager.onAdDisplayEnd();
                    }
                    if (splashAdExtraInfo.getDismissType() == 2) {
                        TakuSplashTracker.INSTANCE.skipAd("Taku Advertisement skip", SplashAdManager.INSTANCE.findSplashId(str));
                    } else {
                        TakuSplashTracker.INSTANCE.closeAd("Taku Advertisement dismiss", SplashAdManager.INSTANCE.findSplashId(str));
                    }
                    SplashAdManager.isTimerFinish = true;
                    if (SplashAdManager.mForceGoMain) {
                        return;
                    }
                    SplashAdManager.INSTANCE.onAdDisplayEnd();
                }
            });
            ATSplashAd aTSplashAd = takuSplashAd;
            if (aTSplashAd != null) {
                aTSplashAd.loadAd();
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final String findSplashId(String bizType) {
        String programAdId;
        if (isHotStart) {
            if (Intrinsics.areEqual(bizType, AdTakuBizType.f71399ZM.getType())) {
                programAdId = AdConfigManager.INSTANCE.getProgramAdId(AdConfigNode.ZM_TAKU_HOTSPLASH.getProgramNode());
                if (programAdId == null) {
                    return "b673d7914f3a74";
                }
            } else {
                if (Intrinsics.areEqual(bizType, AdTakuBizType.VOC.getType())) {
                    String programAdId2 = AdConfigManager.INSTANCE.getProgramAdId(AdConfigNode.VOC_HOT_SPLASH.getProgramNode());
                    return programAdId2 == null ? "b1gm69tss34c5u" : programAdId2;
                }
                String programAdId3 = AdConfigManager.INSTANCE.getProgramAdId(AdConfigNode.CF_HOT_SPLASH.getProgramNode());
                return programAdId3 == null ? "b1gilipj0loho9" : programAdId3;
            }
        } else if (Intrinsics.areEqual(bizType, AdTakuBizType.f71399ZM.getType())) {
            programAdId = AdConfigManager.INSTANCE.getProgramAdId(AdConfigNode.ZM_TAKU_POP.getProgramNode());
            if (programAdId == null) {
                return "b673d7914f3a74";
            }
        } else {
            if (Intrinsics.areEqual(bizType, AdTakuBizType.VOC.getType())) {
                String programAdId4 = AdConfigManager.INSTANCE.getProgramAdId(AdConfigNode.VOC_COLD_SPLASH.getProgramNode());
                return programAdId4 == null ? "b1gm69tb4miv9p" : programAdId4;
            }
            String programAdId5 = AdConfigManager.INSTANCE.getProgramAdId(AdConfigNode.CF_COLD_SPLASH.getProgramNode());
            return programAdId5 == null ? "b1giliouoctjio" : programAdId5;
        }
        return programAdId;
    }

    public final boolean adIsValid() {
        String str;
        ATSplashAd aTSplashAd = takuSplashAd;
        boolean z = true;
        if ((aTSplashAd == null || !aTSplashAd.isAdReady() || hotAdLoadFailed) && ((str = hotAdid) == null || StringsKt__StringsJVMKt.isBlank(str))) {
            z = false;
        }
        if (!z) {
            reset();
        }
        return z;
    }

    public final void setOnAdShowEndListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        onAdDisplayEndListener = listener;
    }

    public final void unRegisterListener() {
        onAdDisplayEndListener = null;
    }

    public static /* synthetic */ void showTakuAd$default(SplashAdManager splashAdManager, Context context, ViewGroup viewGroup, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = AdTakuBizType.CAMPUS.getType();
        }
        splashAdManager.showTakuAd(context, viewGroup, str);
    }

    public final void showTakuAd(@NotNull Context context, @NotNull ViewGroup rootView, @NotNull String bizType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        setBarScreen(context);
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("takuSplashAd?.get()?.isAdReady = ");
        ATSplashAd aTSplashAd = takuSplashAd;
        Unit unit = null;
        sb.append(aTSplashAd != null ? Boolean.valueOf(aTSplashAd.isAdReady()) : null);
        Logger.e$default(logger, "AdManager", sb.toString(), null, 4, null);
        ATSplashAd aTSplashAd2 = takuSplashAd;
        if (aTSplashAd2 == null || !aTSplashAd2.isAdReady()) {
            onAdDisplayEnd();
            return;
        }
        ATSplashAd.entryAdScenario(findSplashId(bizType), null);
        ATSplashAd aTSplashAd3 = takuSplashAd;
        if (aTSplashAd3 != null) {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                aTSplashAd3.show(activity, rootView);
                Function1<? super String, Unit> function1 = onAdShowListener;
                if (function1 != null) {
                    String jSONString = JSON.toJSONString(splashInfoMap);
                    Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                    function1.invoke(jSONString);
                }
                INSTANCE.adDisplayCountAdd(bizType);
                unit = Unit.INSTANCE;
            }
        }
        if (unit == null) {
            onAdDisplayEnd();
        }
    }

    public final void adDisplayCountAdd(String bizType) {
        if (isHotStart) {
            if (Intrinsics.areEqual(bizType, AdTakuBizType.f71399ZM.getType())) {
                ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, AdConfigNode.ZM_TAKU_HOTSPLASH.getProgramNode(), null, 2, null);
                return;
            } else if (Intrinsics.areEqual(bizType, AdTakuBizType.VOC.getType())) {
                ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, AdConfigNode.VOC_HOT_SPLASH.getProgramNode(), null, 2, null);
                return;
            } else {
                ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, AdConfigNode.CF_HOT_SPLASH.getProgramNode(), null, 2, null);
                return;
            }
        }
        if (Intrinsics.areEqual(bizType, AdTakuBizType.f71399ZM.getType())) {
            ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, AdConfigNode.ZM_TAKU_POP.getProgramNode(), null, 2, null);
        } else if (Intrinsics.areEqual(bizType, AdTakuBizType.VOC.getType())) {
            ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, AdConfigNode.VOC_COLD_SPLASH.getProgramNode(), null, 2, null);
        } else {
            ProgramConfigUtils.updatePlayCounts$default(ProgramConfigUtils.INSTANCE, AdConfigNode.CF_COLD_SPLASH.getProgramNode(), null, 2, null);
        }
    }

    public final void setOnAdShowStartListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        onAdShowListener = listener;
    }

    public final void unRegisterAdShowListener() {
        onAdShowListener = null;
    }

    public final void setOnSplashAdClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        onAdClickListener = listener;
    }

    public final void unRegisterAdClickListener() {
        onAdClickListener = null;
    }

    public final void onAdDisplayEnd() {
        SplashTracker splashTracker = SplashTracker.INSTANCE;
        String[] strArr = new String[1];
        strArr[0] = String.valueOf(onAdDisplayEndListener != null);
        splashTracker.adDisplayEndCallback(strArr);
        reset();
        Function0<Unit> function0 = onAdDisplayEndListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void reset() {
        mForceGoMain = false;
        isTimerFinish = false;
        hotAdLoadFailed = false;
        takuSplashAd = null;
        hotAdid = null;
    }

    public final void setBarScreen(Context context) {
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        StatusBarUtil.setTranslucentStatus(activity);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(activity, false);
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "advertisement_splash_hotLaunching_interval")) {
            hotLaunchIntervel = (value == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(value)) == null) ? 60 : intOrNull.intValue();
            Log.e("AdManager", "hotLaunchIntervel：" + hotLaunchIntervel);
        }
    }
}
