package com.taobao.themis.container.splash;

import android.view.ViewGroup;
import androidx.annotation.UiThread;
import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.p1474ui.splash.ISplashView;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.utils.CommonExtKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DefaultSplashView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0004J/\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bH\u0017¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, m86443d2 = {"Lcom/taobao/themis/container/splash/DefaultSplashView;", "Lcom/taobao/themis/kernel/container/ui/splash/ISplashView;", "", "showLaunch", "()V", "exit", "Lcom/taobao/themis/kernel/TMSError;", "error", "", "", "extras", "onLaunchError", "(Lcom/taobao/themis/kernel/TMSError;Ljava/util/Map;)V", "Lcom/taobao/themis/kernel/TMSInstance;", "mInstance", "Lcom/taobao/themis/kernel/TMSInstance;", "Landroid/view/ViewGroup;", "mSplashView", "Landroid/view/ViewGroup;", "Lcom/taobao/themis/kernel/container/ui/splash/ISplashView$Status;", "mStatus", "Lcom/taobao/themis/kernel/container/ui/splash/ISplashView$Status;", "<init>", "(Lcom/taobao/themis/kernel/TMSInstance;Landroid/view/ViewGroup;)V", "Companion", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class DefaultSplashView implements ISplashView {

    @NotNull
    public final TMSInstance mInstance;

    @NotNull
    public final ViewGroup mSplashView;

    @NotNull
    public ISplashView.Status mStatus;

    @Override // com.taobao.themis.kernel.container.p1474ui.splash.ISplashView
    @UiThread
    public void showLaunch() {
    }

    public DefaultSplashView(@NotNull TMSInstance mInstance, @NotNull ViewGroup mSplashView) {
        Intrinsics.checkNotNullParameter(mInstance, "mInstance");
        Intrinsics.checkNotNullParameter(mSplashView, "mSplashView");
        this.mInstance = mInstance;
        this.mSplashView = mSplashView;
        this.mStatus = ISplashView.Status.LAUNCH;
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.splash.ISplashView
    @UiThread
    public void exit() {
        CommonExtKt.runInMainThread(new Function0<Unit>() { // from class: com.taobao.themis.container.splash.DefaultSplashView.exit.1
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
                DefaultSplashView.this.mSplashView.setVisibility(8);
                DefaultSplashView.this.mStatus = ISplashView.Status.EXIT;
            }
        });
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.splash.ISplashView
    @UiThread
    public void onLaunchError(@NotNull final TMSError error, @Nullable Map<String, String> extras) {
        Intrinsics.checkNotNullParameter(error, "error");
        CommonExtKt.runInMainThread(new Function0<Unit>() { // from class: com.taobao.themis.container.splash.DefaultSplashView.onLaunchError.1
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
                ISplashView.Status status = DefaultSplashView.this.mStatus;
                ISplashView.Status status2 = ISplashView.Status.ERROR;
                if (status == status2) {
                    return;
                }
                DefaultSplashView.this.mStatus = status2;
                DefaultSplashView.this.mSplashView.removeAllViews();
                DefaultSplashView.this.mSplashView.setVisibility(0);
                ((ISplashViewFactory) TMSAdapterManager.getNotNull(ISplashViewFactory.class)).createErrorPage(DefaultSplashView.this.mInstance);
                TMSLogger.m78603e("DefaultSplashView", "create error page is null");
            }
        });
    }
}
