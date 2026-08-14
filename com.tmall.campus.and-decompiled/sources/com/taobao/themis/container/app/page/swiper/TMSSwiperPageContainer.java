package com.taobao.themis.container.app.page.swiper;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.themis.container.R$id;
import com.taobao.themis.container.app.page.IContainerViewFactory;
import com.taobao.themis.container.splash.ISplashViewFactory;
import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.PageExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSSwiperPageContainer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 82\u00020\u0001:\u00018B\u0017\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020\u0012¢\u0006\u0004\b6\u00107J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00102\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/swiper/TMSSwiperPageContainer;", "Lcom/taobao/themis/kernel/container/ui/IPageContainer;", "Lcom/taobao/themis/kernel/TMSError;", "error", "", "showErrorWidget", "(Lcom/taobao/themis/kernel/TMSError;)V", "hideErrorWidget", "()V", "Lcom/taobao/themis/container/app/page/swiper/TMSViewPager;", "getViewPager", "()Lcom/taobao/themis/container/app/page/swiper/TMSViewPager;", "Landroid/view/View;", "view", "", "height", "setHeaderView", "(Landroid/view/View;I)V", "Lcom/taobao/themis/kernel/page/ITMSPage;", UTDataCollectorNodeColumn.PAGE, "attachPage", "(Lcom/taobao/themis/kernel/page/ITMSPage;)V", "Lcom/taobao/themis/kernel/container/ui/titlebar/ITitleBar;", "getTitleBar", "()Lcom/taobao/themis/kernel/container/ui/titlebar/ITitleBar;", "setRenderView", "(Landroid/view/View;)V", "", "immersive", "setTitleBarImmersive", "(Z)V", "", "color", "setBgColor", "(Ljava/lang/String;)V", "getView", "()Landroid/view/View;", "Landroid/content/Context;", "mContext", "Landroid/content/Context;", "mPage", "Lcom/taobao/themis/kernel/page/ITMSPage;", "Landroid/widget/RelativeLayout;", "mRootView", "Landroid/widget/RelativeLayout;", "Landroid/widget/FrameLayout;", "mContentView", "Landroid/widget/FrameLayout;", "mHeaderView", "Landroid/view/View;", "mTmsSwiperView", "Lcom/taobao/themis/container/app/page/swiper/TMSViewPager;", "mImmersive", "Z", "<init>", "(Landroid/content/Context;Lcom/taobao/themis/kernel/page/ITMSPage;)V", "Companion", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSSwiperPageContainer implements IPageContainer {

    @NotNull
    public final FrameLayout mContentView;

    @NotNull
    public final Context mContext;

    @Nullable
    public View mHeaderView;
    public boolean mImmersive;

    @NotNull
    public final ITMSPage mPage;

    @NotNull
    public final RelativeLayout mRootView;

    @NotNull
    public final TMSViewPager mTmsSwiperView;

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    @Nullable
    public ITitleBar getTitleBar() {
        return null;
    }

    public TMSSwiperPageContainer(@NotNull Context mContext, @NotNull ITMSPage mPage) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPage, "mPage");
        this.mContext = mContext;
        this.mPage = mPage;
        RelativeLayout relativeLayout = new RelativeLayout(mContext);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.mRootView = relativeLayout;
        FrameLayout frameLayout = new FrameLayout(mContext);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.mContentView = frameLayout;
        IContainerViewFactory iContainerViewFactory = (IContainerViewFactory) TMSAdapterManager.get(IContainerViewFactory.class);
        if (iContainerViewFactory != null) {
            iContainerViewFactory.createTitleBar(mContext, mPage);
        }
        TMSViewPager tMSViewPager = new TMSViewPager(mContext);
        tMSViewPager.setOffscreenPageLimit(1);
        if (!mPage.getPageParams().getPageModel().isSwiperEnabled()) {
            tMSViewPager.setAcceptTouchEvent(false);
        }
        this.mTmsSwiperView = tMSViewPager;
        frameLayout.addView(tMSViewPager, new FrameLayout.LayoutParams(-1, -1));
        relativeLayout.addView(frameLayout, new RelativeLayout.LayoutParams(-1, -1));
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void hideErrorView() {
        IPageContainer.DefaultImpls.hideErrorView(this);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void showErrorView(@NotNull TMSError tMSError) {
        IPageContainer.DefaultImpls.showErrorView(this, tMSError);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void showErrorWidget(@NotNull TMSError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        IPageContainer.DefaultImpls.showErrorWidget(this, error);
        ((ISplashViewFactory) TMSAdapterManager.getNotNull(ISplashViewFactory.class)).createErrorWidget(this.mPage.getInstance());
        TMSLogger.m78603e("TMSSwiperPageContainer", "create error page is null");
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

    @NotNull
    /* JADX INFO: renamed from: getViewPager, reason: from getter */
    public final TMSViewPager getMTmsSwiperView() {
        return this.mTmsSwiperView;
    }

    public final void setHeaderView(@NotNull View view, int height) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mContentView.addView(view, new FrameLayout.LayoutParams(-1, height));
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void attachPage(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (Intrinsics.areEqual(page, this.mPage)) {
            Integer pageBgColor = PageExtKt.getPageBgColor(page);
            if (pageBgColor != null) {
                this.mRootView.setBackgroundColor(pageBgColor.intValue());
            }
            setTitleBarImmersive(PageExtKt.getNavBarImmersive(page));
        }
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void setRenderView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View view2 = this.mHeaderView;
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view2);
            }
        }
        View viewFindViewById = this.mContentView.findViewById(R$id.tms_error_widget);
        if (viewFindViewById != null) {
            this.mContentView.removeView(viewFindViewById);
        }
        this.mHeaderView = view;
        this.mTmsSwiperView.addView(view);
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void setTitleBarImmersive(boolean immersive) {
        this.mImmersive = immersive;
        if (immersive) {
            FrameLayout frameLayout = this.mContentView;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(10);
            frameLayout.setLayoutParams(layoutParams);
        }
        this.mRootView.invalidate();
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    public void setBgColor(@NotNull String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.mRootView.setBackgroundColor(Color.parseColor(color));
    }

    @Override // com.taobao.themis.kernel.container.p1474ui.IPageContainer
    @NotNull
    public View getView() {
        return this.mRootView;
    }
}
