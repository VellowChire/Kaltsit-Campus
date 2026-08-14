package com.tmall.campus.launcher;

import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.didi.drouter.annotation.Router;
import com.p1574uc.webview.export.media.MessageID;
import com.tmall.campus.launcher.track.LaunchTracker;
import com.tmall.campus.p1481ad.ubixad.splashad.manager.SplashAdManager;
import com.tmall.campus.p1481ad.ubixad.splashad.track.SplashTracker;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.base.BaseActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HotSplashActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/main/hotSplash")
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0014J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0012H\u0014J\b\u0010\u0016\u001a\u00020\u0012H\u0014J\b\u0010\u0017\u001a\u00020\u0012H\u0014J\b\u0010\u0018\u001a\u00020\u0012H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/launcher/HotSplashActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "adsParent", "Landroid/widget/FrameLayout;", "countDownEnd", "", "countDownTimer", "Landroid/os/CountDownTimer;", "forceShutdownTimeout", "", "isClickAd", "isPause", "getLayoutId", "", "getTrackPageName", "", "initView", "", "isStartExpoTrack", "onBackPressed", MessageID.onDestroy, MessageID.onPause, "onResume", "setAdListener", "Companion", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class HotSplashActivity extends BaseActivity {
    public FrameLayout adsParent;
    public boolean countDownEnd;

    @Nullable
    public CountDownTimer countDownTimer;
    public long forceShutdownTimeout = 6000;
    public boolean isClickAd;
    public boolean isPause;

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public boolean isStartExpoTrack() {
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_splash;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        View viewFindViewById = findViewById(R$id.adsFl);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.adsParent = (FrameLayout) viewFindViewById;
        SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
        splashAdManager.initAdConfig(this, true, true);
        setAdListener();
        splashAdManager.setOnAdShowEndListener(new Function0<Unit>() { // from class: com.tmall.campus.launcher.HotSplashActivity.initView.1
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
                splashAdManager2.clearAdObserver(HotSplashActivity.this);
                splashAdManager2.unRegisterListener();
                HotSplashActivity.this.finish();
            }
        });
        FrameLayout frameLayout = this.adsParent;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adsParent");
            frameLayout = null;
        }
        frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tmall.campus.launcher.HotSplashActivity.initView.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                FrameLayout frameLayout2 = HotSplashActivity.this.adsParent;
                FrameLayout frameLayout3 = null;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adsParent");
                    frameLayout2 = null;
                }
                frameLayout2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                SplashAdManager splashAdManager2 = SplashAdManager.INSTANCE;
                HotSplashActivity hotSplashActivity = HotSplashActivity.this;
                FrameLayout frameLayout4 = hotSplashActivity.adsParent;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adsParent");
                } else {
                    frameLayout3 = frameLayout4;
                }
                splashAdManager2.showHotSplashAd(hotSplashActivity, frameLayout3);
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_Hot_Splash";
    }

    public final void setAdListener() {
        SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
        splashAdManager.setOnAdShowStartListener(new Function1<String, Unit>() { // from class: com.tmall.campus.launcher.HotSplashActivity.setAdListener.1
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
                HotSplashActivity hotSplashActivity = HotSplashActivity.this;
                long j = hotSplashActivity.forceShutdownTimeout;
                final HotSplashActivity hotSplashActivity2 = HotSplashActivity.this;
                hotSplashActivity.countDownTimer = new CountDownTimer(j) { // from class: com.tmall.campus.launcher.HotSplashActivity.setAdListener.1.1
                    @Override // android.os.CountDownTimer
                    public void onTick(long p0) {
                    }

                    @Override // android.os.CountDownTimer
                    public void onFinish() {
                        if (!hotSplashActivity2.isPause) {
                            if (!hotSplashActivity2.isClickAd) {
                                SplashTracker.INSTANCE.touchCutdownTime(it);
                            }
                            SplashAdManager.INSTANCE.reset();
                            hotSplashActivity2.finish();
                        }
                        hotSplashActivity2.countDownEnd = true;
                    }
                };
                CountDownTimer countDownTimer = HotSplashActivity.this.countDownTimer;
                if (countDownTimer != null) {
                    countDownTimer.start();
                }
            }
        });
        splashAdManager.setOnSplashAdClickListener(new Function0<Unit>() { // from class: com.tmall.campus.launcher.HotSplashActivity.setAdListener.2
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
                HotSplashActivity.this.isClickAd = true;
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, InstantiationException {
        super.onResume();
        LaunchTracker.INSTANCE.reachSplash();
        if (this.isPause && this.countDownEnd) {
            SplashAdManager.INSTANCE.reset();
            finish();
        }
        this.isPause = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.isPause = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.countDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.countDownTimer = null;
        SplashAdManager splashAdManager = SplashAdManager.INSTANCE;
        splashAdManager.clearAdObserver(this);
        splashAdManager.unRegisterListener();
        splashAdManager.unRegisterAdShowListener();
        splashAdManager.unRegisterAdClickListener();
    }
}
