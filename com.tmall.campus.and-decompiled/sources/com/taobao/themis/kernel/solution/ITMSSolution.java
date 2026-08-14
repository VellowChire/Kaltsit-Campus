package com.taobao.themis.kernel.solution;

import android.view.ViewGroup;
import com.taobao.themis.kernel.container.ContainerModel;
import com.taobao.themis.kernel.container.p1474ui.splash.ISplashView;
import com.taobao.themis.kernel.extension.instance.IExtension;
import com.taobao.themis.kernel.launcher.TMSBaseLauncher;
import com.taobao.themis.kernel.page.ITMSPageFactory;
import com.taobao.themis.kernel.render_factory.ITMSRenderFactory;
import com.taobao.themis.kernel.runtime.TMSRenderOptions;
import java.util.List;
import kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ITMSSolution.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ITMSSolution {
    void createSplashView(@NotNull ViewGroup viewGroup);

    void destroy();

    @Nullable
    ContainerModel getContainerModel();

    @Nullable
    List<IExtension> getInstanceExtension();

    @Deprecated(message = "instead of LaunchNG")
    @NotNull
    TMSBaseLauncher getLauncher();

    @NotNull
    ITMSPageFactory getPageFactory();

    @Nullable
    ITMSRenderFactory getRenderFactory();

    @NotNull
    TMSSolutionType getSolutionType();

    @Nullable
    ISplashView getSplashView();

    boolean reload(@Nullable TMSRenderOptions tMSRenderOptions);
}
