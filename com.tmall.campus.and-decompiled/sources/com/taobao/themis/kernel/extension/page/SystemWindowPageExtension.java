package com.taobao.themis.kernel.extension.page;

import android.os.Build;
import android.view.WindowManager;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.p1574uc.crashsdk.export.LogType;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.extension.page.tab.ITabPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.PageExtKt;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SystemWindowPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class SystemWindowPageExtension implements ISystemWindowPageExtension {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public final Lazy mHomeIndicatorColor$delegate;
    public boolean mHomeIndicatorHide;

    @NotNull
    public final AtomicBoolean mInitialized;

    @NotNull
    public final SystemWindowPageExtension$mPageLifeCycleListener$1 mPageLifeCycleListener;

    @NotNull
    public final Lazy mStatusBarColor$delegate;
    public boolean mStatusBarDarkFont;
    public boolean mStatusBarHide;
    public final boolean mStatusBarImmersive;

    @NotNull
    public final Lazy mWindow$delegate;

    @NotNull
    public final ITMSPage page;

    /* JADX WARN: Type inference failed for: r4v9, types: [com.taobao.themis.kernel.extension.page.SystemWindowPageExtension$mPageLifeCycleListener$1] */
    public SystemWindowPageExtension(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.mStatusBarHide = PageExtKt.getStatusBarHide(page);
        this.mStatusBarImmersive = page.getPageParams().getStatusBarImmersiveEnable();
        this.mStatusBarDarkFont = PageExtKt.getNavBarTheme(page) == Window.Theme.LIGHT;
        this.mHomeIndicatorHide = PageExtKt.getHideHomeIndicator(page);
        this.mWindow$delegate = LazyKt__LazyJVMKt.lazy(new Function0<android.view.Window>() { // from class: com.taobao.themis.kernel.extension.page.SystemWindowPageExtension$mWindow$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final android.view.Window invoke() {
                return this.this$0.getPage().getInstance().getActivity().getWindow();
            }
        });
        this.mStatusBarColor$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.taobao.themis.kernel.extension.page.SystemWindowPageExtension$mStatusBarColor$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(this.this$0.getMWindow().getStatusBarColor());
            }
        });
        this.mHomeIndicatorColor$delegate = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.taobao.themis.kernel.extension.page.SystemWindowPageExtension$mHomeIndicatorColor$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(this.this$0.getMWindow().getNavigationBarColor());
            }
        });
        this.mInitialized = new AtomicBoolean(false);
        this.mPageLifeCycleListener = new ITMSPage.LifeCycleListener() { // from class: com.taobao.themis.kernel.extension.page.SystemWindowPageExtension$mPageLifeCycleListener$1
            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onPause(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onStart(@NotNull ITMSPage iTMSPage) {
                ITMSPage.LifeCycleListener.DefaultImpls.onStart(this, iTMSPage);
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onStop(@NotNull ITMSPage iTMSPage) {
                ITMSPage.LifeCycleListener.DefaultImpls.onStop(this, iTMSPage);
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onViewDisappear(@NotNull ITMSPage iTMSPage) {
                ITMSPage.LifeCycleListener.DefaultImpls.onViewDisappear(this, iTMSPage);
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onResume(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                if (TMSConfigUtils.disableSinglePageModifyWindowOnResume() && (page2.getInstance().getSolutionType() == TMSSolutionType.WEB_SINGLE_PAGE || page2.getInstance().getSolutionType() == TMSSolutionType.WEEX)) {
                    return;
                }
                this.this$0.setWindow();
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onViewAppear(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                onResume(page2);
            }
        };
    }

    @NotNull
    public final ITMSPage getPage() {
        return this.page;
    }

    public final android.view.Window getMWindow() {
        Object value = this.mWindow$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mWindow>(...)");
        return (android.view.Window) value;
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page.addLifeCycleListener(this.mPageLifeCycleListener);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        if (this.page.getExtension(ITabPageExtension.class) != null) {
            return;
        }
        setWindow();
    }

    @Override // com.taobao.themis.kernel.extension.page.ISystemWindowPageExtension
    public void setStatusBarHide(boolean z) {
        if (!this.mStatusBarImmersive) {
            this.mStatusBarDarkFont = false;
            setWindow();
        } else {
            this.mStatusBarHide = z;
            setWindow();
        }
    }

    @Override // com.taobao.themis.kernel.extension.page.ISystemWindowPageExtension
    public void setStatusBarDarkFont(boolean z) {
        if (!this.mStatusBarImmersive) {
            this.mStatusBarDarkFont = false;
            setWindow();
        } else {
            this.mStatusBarDarkFont = z;
            setWindow();
        }
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        this.page.removeLifeCycleListener(this.mPageLifeCycleListener);
    }

    public final synchronized void setWindow() {
        int i;
        try {
            fitsNotchScreen();
            if (this.mStatusBarImmersive) {
                getMWindow().setStatusBarColor(0);
                i = LogType.UNEXP_ANR;
            } else {
                i = 256;
            }
            getMWindow().clearFlags(TTAdConstant.KEY_CLICK_AREA);
            getMWindow().getDecorView().setSystemUiVisibility(hideStatusAndHomeIndicator(setStatusBarDarkFont(i)));
            this.mInitialized.set(true);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final int setStatusBarDarkFont(int i) {
        return this.mStatusBarDarkFont ? i | 8192 : i;
    }

    public final void fitsNotchScreen() {
        if (Build.VERSION.SDK_INT >= 28 && !this.mInitialized.get()) {
            try {
                WindowManager.LayoutParams attributes = getMWindow().getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                getMWindow().setAttributes(attributes);
            } catch (Throwable th) {
                TMSLogger.m78604e("SystemWindowPageExtension", Intrinsics.stringPlus("fitsNotchScreen error: ", th.getMessage()), th);
            }
        }
    }

    public final int hideStatusAndHomeIndicator(int i) {
        boolean z = this.mStatusBarHide;
        if (z && this.mHomeIndicatorHide) {
            i |= MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS;
        } else if (z && !this.mHomeIndicatorHide) {
            i |= 1028;
        } else if (!z && this.mHomeIndicatorHide) {
            i |= MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE;
        }
        return i | 4096;
    }

    /* JADX INFO: compiled from: SystemWindowPageExtension.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
