package com.taobao.themis.kernel.solution;

import android.view.ViewGroup;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.container.ContainerModel;
import com.taobao.themis.kernel.container.p1474ui.splash.ISplashView;
import com.taobao.themis.kernel.extension.instance.IExtension;
import com.taobao.themis.kernel.launcher.TMSBaseLauncher;
import com.taobao.themis.kernel.launcher.launcher_ng.ITMSLauncherNG;
import com.taobao.themis.kernel.page.ITMSPageFactory;
import com.taobao.themis.kernel.page.TMSBasePageFactory;
import com.taobao.themis.kernel.render_factory.ITMSRenderFactory;
import com.taobao.themis.kernel.runtime.TMSRenderOptions;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSBaseSolution.kt */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TMSBaseSolution implements ITMSSolution, Serializable {

    @Nullable
    private ContainerModel mContainerModel;

    @JvmField
    @NotNull
    protected final TMSInstance mInstance;

    @NotNull
    private final Lazy mLaunchListener$delegate;

    @NotNull
    private final Lazy mLauncher$delegate;

    @NotNull
    private final Lazy mLauncherNG$delegate;

    @NotNull
    private final Lazy mPageFactory$delegate;

    @NotNull
    private final Lazy mRenderFactory$delegate;

    @JvmField
    @Nullable
    protected ISplashView mSplashView;

    @Nullable
    public abstract TMSInstance.ILaunchListener createLaunchListener();

    @NotNull
    public abstract TMSBaseLauncher createLauncher();

    @Nullable
    public ITMSLauncherNG createLauncherNG() {
        return null;
    }

    @Nullable
    public abstract ITMSRenderFactory createRenderFactory();

    @Nullable
    public abstract ContainerModel generateContainerModel();

    @Nullable
    public abstract ISplashView generateSplashView(@NotNull ViewGroup viewGroup);

    @Override // com.taobao.themis.kernel.solution.ITMSSolution
    @Nullable
    public List<IExtension> getInstanceExtension() {
        return null;
    }

    @Override // com.taobao.themis.kernel.solution.ITMSSolution
    @NotNull
    public abstract /* synthetic */ TMSSolutionType getSolutionType();

    @Override // com.taobao.themis.kernel.solution.ITMSSolution
    public boolean reload(@Nullable TMSRenderOptions tMSRenderOptions) {
        return false;
    }

    public TMSBaseSolution(@NotNull final TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.mInstance = instance;
        this.mLauncher$delegate = LazyKt__LazyJVMKt.lazy(new Function0<TMSBaseLauncher>() { // from class: com.taobao.themis.kernel.solution.TMSBaseSolution$mLauncher$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TMSBaseLauncher invoke() {
                return this.this$0.createLauncher();
            }
        });
        this.mLauncherNG$delegate = LazyKt__LazyJVMKt.lazy(new Function0<ITMSLauncherNG>() { // from class: com.taobao.themis.kernel.solution.TMSBaseSolution$mLauncherNG$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final ITMSLauncherNG invoke() {
                return this.this$0.createLauncherNG();
            }
        });
        this.mRenderFactory$delegate = LazyKt__LazyJVMKt.lazy(new Function0<ITMSRenderFactory>() { // from class: com.taobao.themis.kernel.solution.TMSBaseSolution$mRenderFactory$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final ITMSRenderFactory invoke() {
                return this.this$0.createRenderFactory();
            }
        });
        this.mLaunchListener$delegate = LazyKt__LazyJVMKt.lazy(new Function0<TMSInstance.ILaunchListener>() { // from class: com.taobao.themis.kernel.solution.TMSBaseSolution$mLaunchListener$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final TMSInstance.ILaunchListener invoke() {
                return this.this$0.createLaunchListener();
            }
        });
        this.mPageFactory$delegate = LazyKt__LazyJVMKt.lazy(new Function0<ITMSPageFactory>() { // from class: com.taobao.themis.kernel.solution.TMSBaseSolution$mPageFactory$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ITMSPageFactory invoke() {
                return this.this$0.createPageFactory(instance);
            }
        });
    }

    private final TMSBaseLauncher getMLauncher() {
        return (TMSBaseLauncher) this.mLauncher$delegate.getValue();
    }

    private final ITMSLauncherNG getMLauncherNG() {
        return (ITMSLauncherNG) this.mLauncherNG$delegate.getValue();
    }

    private final ITMSRenderFactory getMRenderFactory() {
        return (ITMSRenderFactory) this.mRenderFactory$delegate.getValue();
    }

    private final TMSInstance.ILaunchListener getMLaunchListener() {
        return (TMSInstance.ILaunchListener) this.mLaunchListener$delegate.getValue();
    }

    private final ITMSPageFactory getMPageFactory() {
        return (ITMSPageFactory) this.mPageFactory$delegate.getValue();
    }

    @Override // com.taobao.themis.kernel.solution.ITMSSolution
    @NotNull
    public TMSBaseLauncher getLauncher() {
        return getMLauncher();
    }

    @Override // com.taobao.themis.kernel.solution.ITMSSolution
    @Nullable
    public ITMSRenderFactory getRenderFactory() {
        return getMRenderFactory();
    }

    @Nullable
    public TMSInstance.ILaunchListener getLaunchListener() {
        return getMLaunchListener();
    }

    @Override // com.taobao.themis.kernel.solution.ITMSSolution
    @Nullable
    public ContainerModel getContainerModel() {
        ContainerModel containerModel = this.mContainerModel;
        if (containerModel != null) {
            return containerModel;
        }
        ContainerModel containerModelGenerateContainerModel = generateContainerModel();
        this.mContainerModel = containerModelGenerateContainerModel;
        return containerModelGenerateContainerModel;
    }

    @Nullable
    public ITMSLauncherNG getLauncherNG() {
        return getMLauncherNG();
    }

    @Override // com.taobao.themis.kernel.solution.ITMSSolution
    public void createSplashView(@NotNull ViewGroup splashViewContainer) {
        Intrinsics.checkNotNullParameter(splashViewContainer, "splashViewContainer");
        this.mSplashView = generateSplashView(splashViewContainer);
    }

    @NotNull
    public ITMSPageFactory createPageFactory(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        return new TMSBasePageFactory(instance);
    }

    @Override // com.taobao.themis.kernel.solution.ITMSSolution
    @NotNull
    public ITMSPageFactory getPageFactory() {
        return getMPageFactory();
    }

    @Override // com.taobao.themis.kernel.solution.ITMSSolution
    @Nullable
    public ISplashView getSplashView() {
        return this.mSplashView;
    }

    @Override // com.taobao.themis.kernel.solution.ITMSSolution
    public void destroy() {
        getMLauncher().destroy();
        ITMSRenderFactory mRenderFactory = getMRenderFactory();
        if (mRenderFactory != null) {
            mRenderFactory.onDestroy();
        }
        ISplashView iSplashView = this.mSplashView;
        if (iSplashView == null) {
            return;
        }
        iSplashView.exit();
    }
}
