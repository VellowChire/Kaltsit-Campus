package com.taobao.themis.container.app.page;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSSinglePageContainer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0006\u0010\u000e\u001a\u00020\u000fJ\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0006H\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/TMSSinglePageContainer;", "Lcom/taobao/themis/kernel/container/ui/IPageContainer;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "mRenderView", "Landroid/view/View;", "mRootView", "Landroid/widget/FrameLayout;", "mSplashContainer", "attachPage", "", UTDataCollectorNodeColumn.PAGE, "Lcom/taobao/themis/kernel/page/ITMSPage;", "getSplashContainer", "Landroid/view/ViewGroup;", "getTitleBar", "Lcom/taobao/themis/kernel/container/ui/titlebar/ITitleBar;", "getView", "setBgColor", "color", "", "setRenderView", "view", "setTitleBarImmersive", "immersive", "", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSSinglePageContainer implements IPageContainer {

    @Nullable
    public View mRenderView;

    @NotNull
    public final FrameLayout mRootView;

    @NotNull
    public final FrameLayout mSplashContainer;

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void attachPage(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    @Nullable
    public ITitleBar getTitleBar() {
        return null;
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void setBgColor(@NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "color");
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void setTitleBarImmersive(boolean immersive) {
    }

    public TMSSinglePageContainer(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        this.mRootView = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.mSplashContainer = frameLayout2;
        frameLayout2.setVisibility(8);
        frameLayout.addView(frameLayout2, -1, -1);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void hideErrorView() {
        IPageContainer.DefaultImpls.hideErrorView(this);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void hideErrorWidget() {
        IPageContainer.DefaultImpls.hideErrorWidget(this);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void showErrorView(@NotNull TMSError tMSError) {
        IPageContainer.DefaultImpls.showErrorView(this, tMSError);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void showErrorWidget(@NotNull TMSError tMSError) {
        IPageContainer.DefaultImpls.showErrorWidget(this, tMSError);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void setRenderView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View view2 = this.mRenderView;
        if (view2 != null) {
            ViewParent parent = this.mRootView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view2);
            }
        }
        this.mRootView.addView(view, -1, -1);
        this.mRenderView = view;
        this.mSplashContainer.bringToFront();
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    @NotNull
    public View getView() {
        return this.mRootView;
    }

    @NotNull
    public final ViewGroup getSplashContainer() {
        return this.mSplashContainer;
    }
}
