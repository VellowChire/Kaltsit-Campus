package com.taobao.themis.container.splash;

import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.container.splash.error.IErrorPage;
import com.taobao.themis.container.splash.error.IErrorPageWidget;
import com.taobao.themis.container.splash.loading.ILoadingPage;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.basic.TMSAdapter;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ISplashViewFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\f"}, m86443d2 = {"Lcom/taobao/themis/container/splash/ISplashViewFactory;", "Lcom/taobao/themis/kernel/basic/TMSAdapter;", "createErrorPage", "Lcom/taobao/themis/container/splash/error/IErrorPage;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "createErrorWidget", "Lcom/taobao/themis/container/splash/error/IErrorPageWidget;", "createLoadingPage", "Lcom/taobao/themis/container/splash/loading/ILoadingPage;", "createTitleBar", "Lcom/taobao/themis/kernel/container/ui/titlebar/ITitleBar;", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public interface ISplashViewFactory extends TMSAdapter {
    @Nullable
    IErrorPage createErrorPage(@NotNull TMSInstance instance);

    @Nullable
    IErrorPageWidget createErrorWidget(@NotNull TMSInstance instance);

    @Nullable
    ILoadingPage createLoadingPage(@NotNull TMSInstance instance);

    @Nullable
    ITitleBar createTitleBar(@NotNull TMSInstance instance);
}
