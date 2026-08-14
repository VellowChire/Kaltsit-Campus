package com.taobao.themis.container.app.page;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.themis.container.R$id;
import com.taobao.themis.container.splash.ISplashViewFactory;
import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSSwiperItemPageContainer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\u000bH\u0016J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0010H\u0016J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, m86443d2 = {"Lcom/taobao/themis/container/app/page/TMSSwiperItemPageContainer;", "Lcom/taobao/themis/kernel/container/ui/IPageContainer;", "mSwiperPage", "Lcom/taobao/themis/kernel/page/ITMSPage;", "mContext", "Landroid/content/Context;", "mPage", "(Lcom/taobao/themis/kernel/page/ITMSPage;Landroid/content/Context;Lcom/taobao/themis/kernel/page/ITMSPage;)V", "mRootView", "Landroid/widget/RelativeLayout;", "attachPage", "", UTDataCollectorNodeColumn.PAGE, "getTitleBar", "Lcom/taobao/themis/kernel/container/ui/titlebar/ITitleBar;", "getView", "Landroid/view/View;", "hideErrorView", "hideErrorWidget", "setBgColor", "color", "", "setRenderView", "view", "setTitleBarImmersive", "immersive", "", "showErrorView", "error", "Lcom/taobao/themis/kernel/TMSError;", "showErrorWidget", "Companion", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSSwiperItemPageContainer implements IPageContainer {

    @NotNull
    public final Context mContext;

    @NotNull
    public final ITMSPage mPage;

    @NotNull
    public final RelativeLayout mRootView;

    @NotNull
    public final ITMSPage mSwiperPage;

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void attachPage(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void setBgColor(@NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "color");
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void setRenderView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void setTitleBarImmersive(boolean immersive) {
    }

    public TMSSwiperItemPageContainer(@NotNull ITMSPage mSwiperPage, @NotNull Context mContext, @NotNull ITMSPage mPage) {
        Intrinsics.checkNotNullParameter(mSwiperPage, "mSwiperPage");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPage, "mPage");
        this.mSwiperPage = mSwiperPage;
        this.mContext = mContext;
        this.mPage = mPage;
        RelativeLayout relativeLayout = new RelativeLayout(mContext);
        this.mRootView = relativeLayout;
        View view = mPage.getView();
        if (view == null) {
            return;
        }
        relativeLayout.addView(view, -1, -1);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    @Nullable
    public ITitleBar getTitleBar() {
        PageContext pageContext = this.mSwiperPage.getPageContext();
        if (pageContext == null) {
            return null;
        }
        pageContext.getTitleBar();
        return null;
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void showErrorView(@NotNull TMSError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        IPageContainer.DefaultImpls.showErrorView(this, error);
        this.mRootView.removeAllViews();
        ((ISplashViewFactory) TMSAdapterManager.getNotNull(ISplashViewFactory.class)).createErrorPage(this.mPage.getInstance());
        TMSLogger.m78603e("TMSSwiperItemPageContainer", "create error page is null");
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void hideErrorView() {
        IPageContainer.DefaultImpls.hideErrorView(this);
        View viewFindViewById = this.mRootView.findViewById(R$id.tms_error_view);
        if (viewFindViewById == null) {
            return;
        }
        this.mRootView.removeView(viewFindViewById);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void showErrorWidget(@NotNull TMSError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        IPageContainer.DefaultImpls.showErrorWidget(this, error);
        ((ISplashViewFactory) TMSAdapterManager.getNotNull(ISplashViewFactory.class)).createErrorWidget(this.mPage.getInstance());
        TMSLogger.m78603e("TMSSwiperItemPageContainer", "create error page is null");
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void hideErrorWidget() {
        IPageContainer.DefaultImpls.hideErrorWidget(this);
        View viewFindViewById = this.mRootView.findViewById(R$id.tms_error_widget);
        if (viewFindViewById == null) {
            return;
        }
        this.mRootView.removeView(viewFindViewById);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    @NotNull
    public View getView() {
        return this.mRootView;
    }
}
