package com.taobao.themis.container.app.page;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.themis.container.R$id;
import com.taobao.themis.container.splash.ISplashViewFactory;
import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.PageExtKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.utils.TMSScreenUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSPageContainer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 72\u00020\u0001:\u00017B\u0017\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020\u0002¢\u0006\u0004\b5\u00106J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00068"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/TMSPageContainer;", "Lcom/taobao/themis/kernel/container/ui/IPageContainer;", "Lcom/taobao/themis/kernel/page/ITMSPage;", UTDataCollectorNodeColumn.PAGE, "", "attachPage", "(Lcom/taobao/themis/kernel/page/ITMSPage;)V", "Lcom/taobao/themis/kernel/container/ui/titlebar/ITitleBar;", "getTitleBar", "()Lcom/taobao/themis/kernel/container/ui/titlebar/ITitleBar;", "Landroid/view/View;", "view", "setRenderView", "(Landroid/view/View;)V", "", "immersive", "setTitleBarImmersive", "(Z)V", "", "color", "setBgColor", "(Ljava/lang/String;)V", "Lcom/taobao/themis/kernel/TMSError;", "error", "showErrorView", "(Lcom/taobao/themis/kernel/TMSError;)V", "hideErrorView", "()V", "showErrorWidget", "hideErrorWidget", "getView", "()Landroid/view/View;", "enableForceWindowRatio", "(Lcom/taobao/themis/kernel/page/ITMSPage;)Z", "Landroid/view/ViewGroup$LayoutParams;", "generateLayoutParam", "(Lcom/taobao/themis/kernel/page/ITMSPage;)Landroid/view/ViewGroup$LayoutParams;", "Landroid/content/Context;", "mContext", "Landroid/content/Context;", "mPage", "Lcom/taobao/themis/kernel/page/ITMSPage;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mRootView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/RelativeLayout;", "mContentView", "Landroid/widget/RelativeLayout;", "Lcom/taobao/themis/container/app/page/TMSPageRootView;", "mRenderView", "Lcom/taobao/themis/container/app/page/TMSPageRootView;", "mImmersive", "Z", "<init>", "(Landroid/content/Context;Lcom/taobao/themis/kernel/page/ITMSPage;)V", "Companion", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSPageContainer implements IPageContainer {

    @NotNull
    public final RelativeLayout mContentView;

    @NotNull
    public final Context mContext;
    public boolean mImmersive;

    @NotNull
    public final ITMSPage mPage;

    @NotNull
    public final TMSPageRootView mRenderView;

    @NotNull
    public final ConstraintLayout mRootView;

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    @Nullable
    public ITitleBar getTitleBar() {
        return null;
    }

    public TMSPageContainer(@NotNull Context mContext, @NotNull ITMSPage mPage) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPage, "mPage");
        this.mContext = mContext;
        this.mPage = mPage;
        ConstraintLayout constraintLayout = new ConstraintLayout(mContext);
        constraintLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        constraintLayout.setBackgroundColor(0);
        this.mRootView = constraintLayout;
        RelativeLayout relativeLayout = new RelativeLayout(mContext);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.mContentView = relativeLayout;
        IContainerViewFactory iContainerViewFactory = (IContainerViewFactory) TMSAdapterManager.get(IContainerViewFactory.class);
        if (iContainerViewFactory != null) {
            iContainerViewFactory.createTitleBar(mContext, mPage);
        }
        TMSPageRootView tMSPageRootView = new TMSPageRootView(mContext);
        this.mRenderView = tMSPageRootView;
        constraintLayout.addView(relativeLayout, 0, generateLayoutParam(mPage));
        relativeLayout.addView(tMSPageRootView, new ViewGroup.LayoutParams(-1, -1));
        View view = mPage.getView();
        if (view == null) {
            return;
        }
        tMSPageRootView.addView(view, -1, -1);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void attachPage(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        Integer pageBgColor = PageExtKt.getPageBgColor(page);
        if (pageBgColor != null) {
            this.mContentView.setBackgroundColor(pageBgColor.intValue());
        }
        setTitleBarImmersive(PageExtKt.getNavBarImmersive(page));
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void setRenderView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
            ViewParent parent = view.getParent();
            if (parent == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) parent).removeView(view);
        }
        this.mRenderView.addView(view, new ViewGroup.LayoutParams(-1, -1));
        if (this.mRenderView.getParent() != null) {
            ViewParent parent2 = this.mRenderView.getParent();
            if (parent2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) parent2).removeView(this.mRenderView);
        }
        this.mContentView.addView(this.mRenderView, 0, new ViewGroup.LayoutParams(-1, -1));
        setTitleBarImmersive(this.mImmersive);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void setTitleBarImmersive(boolean immersive) {
        this.mImmersive = immersive;
        if (immersive) {
            TMSPageRootView tMSPageRootView = this.mRenderView;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(10);
            tMSPageRootView.setLayoutParams(layoutParams);
        }
        this.mRootView.invalidate();
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void setBgColor(@NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.mContentView.setBackgroundColor(Color.parseColor(color));
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void showErrorView(@NotNull TMSError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        IPageContainer.DefaultImpls.showErrorView(this, error);
        ((ISplashViewFactory) TMSAdapterManager.getNotNull(ISplashViewFactory.class)).createErrorPage(this.mPage.getInstance());
        TMSLogger.m78603e("TMSPageContainer", "create error page is null");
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
        TMSLogger.m78603e("TMSPageContainer", "create error page is null");
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void hideErrorWidget() {
        IPageContainer.DefaultImpls.hideErrorWidget(this);
        View viewFindViewById = this.mContentView.findViewById(R$id.tms_error_widget);
        if (viewFindViewById == null) {
            return;
        }
        this.mContentView.removeView(viewFindViewById);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    @NotNull
    public View getView() {
        return this.mRootView;
    }

    public final boolean enableForceWindowRatio(ITMSPage page) {
        return PageExtKt.isForceWindowRatio(page) && TMSConfigUtils.enableAspectFixRatio();
    }

    public final ViewGroup.LayoutParams generateLayoutParam(ITMSPage page) {
        int iMin;
        int iMax;
        String str;
        double d;
        int i;
        int i2 = -1;
        if (!enableForceWindowRatio(page)) {
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
            layoutParams.topToTop = 0;
            layoutParams.startToStart = 0;
            layoutParams.endToEnd = 0;
            layoutParams.bottomToBottom = 0;
            return layoutParams;
        }
        int screenWidth = TMSScreenUtils.getScreenWidth(this.mContext);
        int screenHeight = TMSScreenUtils.getScreenHeight(this.mContext);
        if (PageExtKt.getOrientation(page) == Window.Orientation.LANDSCAPE) {
            iMin = Math.max(screenWidth, screenHeight);
            iMax = Math.min(screenWidth, screenHeight);
            str = "16:9";
            d = 1.7777777777777777d;
        } else {
            iMin = Math.min(screenWidth, screenHeight);
            iMax = Math.max(screenWidth, screenHeight);
            str = "9:16";
            d = 0.5625d;
        }
        if (TMSConfigUtils.enableFixForceWindowRatio()) {
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(0, 0);
            layoutParams2.topToTop = 0;
            layoutParams2.startToStart = 0;
            layoutParams2.endToEnd = 0;
            layoutParams2.bottomToBottom = 0;
            layoutParams2.dimensionRatio = str;
            return layoutParams2;
        }
        if ((((double) iMin) * 1.0d) / ((double) iMax) > d) {
            i = -1;
            i2 = 0;
        } else {
            i = 0;
        }
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(i2, i);
        layoutParams3.topToTop = 0;
        layoutParams3.startToStart = 0;
        layoutParams3.endToEnd = 0;
        layoutParams3.bottomToBottom = 0;
        layoutParams3.dimensionRatio = str;
        return layoutParams3;
    }
}
