package com.taobao.themis.web.solution;

import android.view.ViewGroup;
import com.taobao.themis.container.app.page.TMSSinglePageContainer;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.ITMSPageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSSinglePageContainerHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSSinglePageContainerHelper {

    @NotNull
    public static final TMSSinglePageContainerHelper INSTANCE = new TMSSinglePageContainerHelper();

    @Nullable
    public final ViewGroup getSplashView(@Nullable TMSInstance tMSInstance) {
        ITMSPageManager pageManager;
        ITMSPage topPage;
        PageContext pageContext;
        IPageContainer pageContainer;
        if (tMSInstance == null || (pageManager = tMSInstance.getPageManager()) == null || (topPage = pageManager.getTopPage()) == null || (pageContext = topPage.getPageContext()) == null || (pageContainer = pageContext.getPageContainer()) == null) {
            return null;
        }
        TMSSinglePageContainer tMSSinglePageContainer = pageContainer instanceof TMSSinglePageContainer ? (TMSSinglePageContainer) pageContainer : null;
        if (tMSSinglePageContainer == null) {
            return null;
        }
        return tMSSinglePageContainer.getSplashContainer();
    }
}
