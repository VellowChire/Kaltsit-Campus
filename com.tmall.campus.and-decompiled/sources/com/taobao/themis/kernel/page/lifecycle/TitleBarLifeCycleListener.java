package com.taobao.themis.kernel.page.lifecycle;

import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TitleBarLifeCycleListener.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TitleBarLifeCycleListener implements ITMSPage.LifeCycleListener {
    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onStart(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onStart(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onStop(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onStop(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onViewAppear(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onViewAppear(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onViewDisappear(@NotNull ITMSPage iTMSPage) {
        ITMSPage.LifeCycleListener.DefaultImpls.onViewDisappear(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onResume(@NotNull ITMSPage page) {
        IPageContainer pageContainer;
        Intrinsics.checkNotNullParameter(page, "page");
        PageContext pageContext = page.getPageContext();
        if (pageContext == null || (pageContainer = pageContext.getPageContainer()) == null) {
            return;
        }
        pageContainer.getTitleBar();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
    public void onPause(@NotNull ITMSPage page) {
        IPageContainer pageContainer;
        Intrinsics.checkNotNullParameter(page, "page");
        PageContext pageContext = page.getPageContext();
        if (pageContext == null || (pageContainer = pageContext.getPageContainer()) == null) {
            return;
        }
        pageContainer.getTitleBar();
    }
}
