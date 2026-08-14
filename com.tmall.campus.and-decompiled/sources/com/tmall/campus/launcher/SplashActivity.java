package com.tmall.campus.launcher;

import android.app.Activity;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.wireless.security.SecExceptionCode;
import com.didi.drouter.annotation.Router;
import com.mxchip.nordicscanner.ScanResult;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.launcher.track.LaunchTracker;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.manager.AdManager;
import com.tmall.campus.p1481ad.ubixad.splashad.manager.SplashAdManager;
import com.tmall.campus.p1481ad.ubixad.splashad.track.SplashTracker;
import com.tmall.campus.p1481ad.ubixad.splashad.utils.SplashAdUtil;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.NetworkUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SplashActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/main/splash")
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001aH\u0002J\b\u0010 \u001a\u00020\u001aH\u0016J\b\u0010!\u001a\u00020\u001aH\u0016J\b\u0010\"\u001a\u00020\u0006H\u0014J\b\u0010#\u001a\u00020\u001aH\u0014J\u001a\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010(\u001a\u00020\u001aH\u0014J\b\u0010)\u001a\u00020\u001aH\u0014J\b\u0010*\u001a\u00020\u001aH\u0002J\b\u0010+\u001a\u00020\u001aH\u0002J\b\u0010,\u001a\u00020\u001aH\u0002J\b\u0010-\u001a\u00020\u001aH\u0002J\u0010\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\u0006H\u0002J\b\u00100\u001a\u00020\u001aH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, m86443d2 = {"Lcom/tmall/campus/launcher/SplashActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "adsParent", "Landroid/widget/FrameLayout;", "countDownEnd", "", "countDownTimer", "Landroid/os/CountDownTimer;", "forceShutdownTimeout", "", "isClickAd", "isPause", "operateAdTimeout", "programAdTimeout", "splashToHomeTimeout", "splashToHomeTimer", "splashToHomeTimerEnd", "splashViewModel", "Lcom/tmall/campus/launcher/SplashViewModel;", "getSplashViewModel", "()Lcom/tmall/campus/launcher/SplashViewModel;", "splashViewModel$delegate", "Lkotlin/Lazy;", "timerStartTime", "enterHomePageAndResetAd", "", "getLayoutId", "", "getTrackPageName", "", "initCountDownTimer", WeexContainerFragment.KEY_INIT_DATA, "initView", "isStartExpoTrack", MessageID.onDestroy, "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", MessageID.onPause, "onResume", "openMainActivity", "setAdListener", "setOperateAdListener", "showProgramAd", "showSyncOperateAd", "adSwitch", "startWork", "Companion", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SplashActivity extends BaseActivity {
    public FrameLayout adsParent;
    public boolean countDownEnd;

    @Nullable
    public CountDownTimer countDownTimer;
    public boolean isClickAd;
    public boolean isPause;

    @Nullable
    public CountDownTimer splashToHomeTimer;
    public boolean splashToHomeTimerEnd;
    public long operateAdTimeout = 3500;
    public long programAdTimeout = 5000;
    public long forceShutdownTimeout = 6000;
    public long splashToHomeTimeout = 15000;

    /* JADX INFO: renamed from: splashViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy splashViewModel = LazyKt__LazyJVMKt.lazy(new Function0<SplashViewModel>() { // from class: com.tmall.campus.launcher.SplashActivity$splashViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SplashViewModel invoke() {
            return (SplashViewModel) new ViewModelProvider(this.this$0).get(SplashViewModel.class);
        }
    });
    public long timerStartTime = SystemClock.uptimeMillis();

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public boolean isStartExpoTrack() {
        return true;
    }

    public final SplashViewModel getSplashViewModel() {
        return (SplashViewModel) this.splashViewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_splash;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        this.operateAdTimeout = ConfigUtils.readLongConfig("campus_ad_splash_timeout", 3500L);
        this.forceShutdownTimeout = ConfigUtils.readLongConfig("splash_ad_force_shutdown", 6000L);
        this.splashToHomeTimeout = ConfigUtils.readLongConfig("splash_to_home_force_shutdown", 15000L);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        View viewFindViewById = findViewById(R$id.adsFl);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.adsParent = (FrameLayout) viewFindViewById;
        initCountDownTimer();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        if (!NetworkUtils.INSTANCE.isNetworkConnected()) {
            openMainActivity();
            return;
        }
        SplashAdUtil splashAdUtil = SplashAdUtil.INSTANCE;
        if (splashAdUtil.operateAdSwitch() && CampusAd.INSTANCE.checkPlayAd()) {
            showSyncOperateAd(splashAdUtil.takuAdSwitch());
            return;
        }
        AdManager.INSTANCE.init();
        if (splashAdUtil.takuAdSwitch()) {
            showProgramAd();
        } else {
            openMainActivity();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.launcher.SplashActivity$showSyncOperateAd$1 */
    /* JADX INFO: compiled from: SplashActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.launcher.SplashActivity$showSyncOperateAd$1", m86453f = "SplashActivity.kt", m86454i = {0, 0}, m86455l = {SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, ScanResult.TX_POWER_NOT_PRESENT}, m86456m = "invokeSuspend", m86457n = {"programJob", "startTime"}, m86458s = {"L$0", "J$0"})
    public static final class C223461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $adSwitch;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SplashActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C223461(boolean z, SplashActivity splashActivity, Continuation<? super C223461> continuation) {
            super(2, continuation);
            this.$adSwitch = z;
            this.this$0 = splashActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C223461 c223461 = new C223461(this.$adSwitch, this.this$0, continuation);
            c223461.L$0 = obj;
            return c223461;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223461) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00e6  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00f5  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00fb  */
        /* JADX WARN: Type inference failed for: r5v9, types: [T, kotlinx.coroutines.Deferred] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Ref.ObjectRef objectRef;
            long j;
            FrameLayout frameLayout;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            FrameLayout frameLayout2 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                objectRef = new Ref.ObjectRef();
                if (this.$adSwitch) {
                    SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
                    splashAdManager.initAdConfig(this.this$0, true, false);
                    this.this$0.setAdListener();
                    final SplashActivity splashActivity = this.this$0;
                    splashAdManager.setOnAdShowEndListener(new Function0<Unit>() { // from class: com.tmall.campus.launcher.SplashActivity.showSyncOperateAd.1.1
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
                            SplashAdManager splashAdManager2 = SplashAdManager.INSTANCE;
                            splashAdManager2.clearAdObserver(splashActivity);
                            splashAdManager2.unRegisterListener();
                            splashActivity.openMainActivity();
                        }
                    });
                    objectRef.element = BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new AnonymousClass2(this.this$0, null), 2, null);
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new SplashActivity$showSyncOperateAd$1$operateJob$1(this.this$0, null), 2, null);
                long j2 = this.this$0.operateAdTimeout;
                SplashActivity$showSyncOperateAd$1$operateAdData$1 splashActivity$showSyncOperateAd$1$operateAdData$1 = new SplashActivity$showSyncOperateAd$1$operateAdData$1(deferredAsync$default, null);
                this.L$0 = objectRef;
                this.J$0 = jUptimeMillis;
                this.label = 1;
                obj = TimeoutKt.withTimeoutOrNull(j2, splashActivity$showSyncOperateAd$1$operateAdData$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jUptimeMillis;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    if (!this.$adSwitch) {
                        this.this$0.setOperateAdListener();
                    }
                    SplashAdManager splashAdManager2 = SplashAdManager.INSTANCE;
                    SplashActivity splashActivity2 = this.this$0;
                    frameLayout = splashActivity2.adsParent;
                    if (frameLayout != null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adsParent");
                    } else {
                        frameLayout2 = frameLayout;
                    }
                    splashAdManager2.showHotSplashAd(splashActivity2, frameLayout2);
                    return Unit.INSTANCE;
                }
                j = this.J$0;
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            if (SystemClock.uptimeMillis() - j > this.this$0.operateAdTimeout) {
                SplashTracker.INSTANCE.operateAdTimeout(String.valueOf(SystemClock.uptimeMillis() - j));
            }
            if (str != null) {
                if (!SplashAdUtil.INSTANCE.splashResourceIsExit(str)) {
                    long j3 = this.this$0.programAdTimeout;
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(objectRef, null);
                    this.L$0 = null;
                    this.label = 2;
                    if (TimeoutKt.withTimeoutOrNull(j3, anonymousClass3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (!SplashAdManager.INSTANCE.loadCampusAd(str)) {
                    this.this$0.openMainActivity();
                }
            }
            if (!this.$adSwitch) {
            }
            SplashAdManager splashAdManager22 = SplashAdManager.INSTANCE;
            SplashActivity splashActivity22 = this.this$0;
            frameLayout = splashActivity22.adsParent;
            if (frameLayout != null) {
            }
            splashAdManager22.showHotSplashAd(splashActivity22, frameLayout2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.launcher.SplashActivity$showSyncOperateAd$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: SplashActivity.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.launcher.SplashActivity$showSyncOperateAd$1$2", m86453f = "SplashActivity.kt", m86454i = {}, m86455l = {110}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SplashActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(SplashActivity splashActivity, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = splashActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
                    SplashActivity splashActivity = this.this$0;
                    this.label = 1;
                    if (splashAdManager.loadAd(splashActivity, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.launcher.SplashActivity$showSyncOperateAd$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: SplashActivity.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.launcher.SplashActivity$showSyncOperateAd$1$3", m86453f = "SplashActivity.kt", m86454i = {}, m86455l = {128}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<Deferred<Unit>> $programJob;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(Ref.ObjectRef<Deferred<Unit>> objectRef, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$programJob = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass3(this.$programJob, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Deferred<Unit> deferred = this.$programJob.element;
                    if (deferred == null) {
                        return null;
                    }
                    this.label = 1;
                    if (deferred.await(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
    }

    public final void showSyncOperateAd(boolean adSwitch) {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C223461(adSwitch, this, null), 2, (Object) null);
    }

    public final void setOperateAdListener() {
        SplashAdManager.INSTANCE.setOnAdShowEndListener(new Function0<Unit>() { // from class: com.tmall.campus.launcher.SplashActivity.setOperateAdListener.1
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
                SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
                splashAdManager.clearAdObserver(SplashActivity.this);
                splashAdManager.unRegisterListener();
                SplashActivity.this.openMainActivity();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAdListener() {
        SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
        splashAdManager.setOnAdShowStartListener(new Function1<String, Unit>() { // from class: com.tmall.campus.launcher.SplashActivity.setAdListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull final String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                SplashAdManager.INSTANCE.unRegisterAdShowListener();
                SplashActivity splashActivity = SplashActivity.this;
                long j = splashActivity.forceShutdownTimeout;
                final SplashActivity splashActivity2 = SplashActivity.this;
                splashActivity.countDownTimer = new CountDownTimer(j) { // from class: com.tmall.campus.launcher.SplashActivity.setAdListener.1.1
                    @Override // android.os.CountDownTimer
                    public void onTick(long p0) {
                    }

                    @Override // android.os.CountDownTimer
                    public void onFinish() {
                        if (!splashActivity2.isPause) {
                            if (!splashActivity2.isClickAd) {
                                SplashTracker.INSTANCE.touchCutdownTime(it);
                            }
                            splashActivity2.enterHomePageAndResetAd();
                        }
                        splashActivity2.countDownEnd = true;
                    }
                };
                CountDownTimer countDownTimer = SplashActivity.this.countDownTimer;
                if (countDownTimer != null) {
                    countDownTimer.start();
                }
            }
        });
        splashAdManager.setOnSplashAdClickListener(new Function0<Unit>() { // from class: com.tmall.campus.launcher.SplashActivity.setAdListener.2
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
                SplashAdManager.INSTANCE.unRegisterAdClickListener();
                SplashActivity.this.isClickAd = true;
            }
        });
    }

    public final void showProgramAd() {
        SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
        splashAdManager.initAdConfig(this, false, false);
        splashAdManager.setOnAdShowEndListener(new Function0<Unit>() { // from class: com.tmall.campus.launcher.SplashActivity.showProgramAd.1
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
                SplashAdManager splashAdManager2 = SplashAdManager.INSTANCE;
                splashAdManager2.clearAdObserver(SplashActivity.this);
                splashAdManager2.unRegisterListener();
                SplashActivity.this.openMainActivity();
            }
        });
        setAdListener();
        FrameLayout frameLayout = this.adsParent;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adsParent");
            frameLayout = null;
        }
        splashAdManager.showColdSplashAd(this, frameLayout);
    }

    public final void initCountDownTimer() {
        this.timerStartTime = SystemClock.uptimeMillis();
        CountDownTimer countDownTimer = new CountDownTimer(this.splashToHomeTimeout) { // from class: com.tmall.campus.launcher.SplashActivity.initCountDownTimer.1
            @Override // android.os.CountDownTimer
            public void onTick(long p0) {
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (!SplashActivity.this.isPause && !SplashActivity.this.isClickAd) {
                    SplashTracker.INSTANCE.splashToHomeCutdownTime(String.valueOf(SystemClock.uptimeMillis() - SplashActivity.this.timerStartTime));
                }
                SplashActivity.this.splashToHomeTimerEnd = true;
            }
        };
        this.splashToHomeTimer = countDownTimer;
        countDownTimer.start();
    }

    public final void openMainActivity() {
        String f2EDebugUrl = AppInfo.INSTANCE.getF2EDebugUrl();
        if (f2EDebugUrl == null || f2EDebugUrl.length() == 0) {
            com.tmall.campus.route.Router.INSTANCE.navigation(this, "/main/page", new Pair[0]);
            overridePendingTransition(0, 0);
        } else {
            RouterExtensionsKt.openWebViewUrl((Activity) this, f2EDebugUrl);
        }
        finish();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_Splash";
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        LaunchTracker.INSTANCE.reachSplash();
        if (this.isPause && this.countDownEnd) {
            enterHomePageAndResetAd();
        }
        if (this.isPause && this.splashToHomeTimerEnd) {
            enterHomePageAndResetAd();
        }
        this.isPause = false;
    }

    public final void enterHomePageAndResetAd() {
        SplashAdManager.INSTANCE.reset();
        openMainActivity();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.isPause = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) {
        if (keyCode == 3 || keyCode == 4) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.countDownTimer = null;
        CountDownTimer countDownTimer2 = this.splashToHomeTimer;
        if (countDownTimer2 != null) {
            countDownTimer2.cancel();
        }
        this.splashToHomeTimer = null;
        SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
        splashAdManager.clearAdObserver(this);
        splashAdManager.unRegisterListener();
        splashAdManager.unRegisterAdShowListener();
        splashAdManager.unRegisterAdClickListener();
    }
}
