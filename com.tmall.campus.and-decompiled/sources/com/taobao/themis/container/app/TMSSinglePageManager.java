package com.taobao.themis.container.app;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.container.app.page.TMSPageContainer;
import com.taobao.themis.container.app.page.TMSSinglePageContainer;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import com.taobao.themis.kernel.extension.instance.HomeViewLifeCycleExtension;
import com.taobao.themis.kernel.extension.instance.IAppLifeCycleExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.ITMSPageManager;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSSinglePageManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b(\u0010)J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, m86443d2 = {"Lcom/taobao/themis/container/app/TMSSinglePageManager;", "Lcom/taobao/themis/kernel/page/ITMSPageManager;", "Lcom/taobao/themis/kernel/page/ITMSPage;", UTDataCollectorNodeColumn.PAGE, "", "pushPage", "(Lcom/taobao/themis/kernel/page/ITMSPage;)Z", "autoExit", "popPage", "(Z)Z", "", "index", "popTo", "(I)Z", AtomString.ATOM_EXT_replace, "resetTo", "", "exitAllPage", "()V", "getPageIndex", "(Lcom/taobao/themis/kernel/page/ITMSPage;)I", "getTopPage", "()Lcom/taobao/themis/kernel/page/ITMSPage;", "getAlivePageCount", "()I", "destroy", "getPageByIndex", "(I)Lcom/taobao/themis/kernel/page/ITMSPage;", "Landroid/app/Activity;", "mActivity", "Landroid/app/Activity;", "getMActivity", "()Landroid/app/Activity;", "Lcom/taobao/themis/kernel/TMSInstance;", "mInstance", "Lcom/taobao/themis/kernel/TMSInstance;", "getMInstance", "()Lcom/taobao/themis/kernel/TMSInstance;", "mPageInstance", "Lcom/taobao/themis/kernel/page/ITMSPage;", "<init>", "(Landroid/app/Activity;Lcom/taobao/themis/kernel/TMSInstance;)V", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSSinglePageManager implements ITMSPageManager {

    @NotNull
    public final Activity mActivity;

    @NotNull
    public final TMSInstance mInstance;

    @Nullable
    public ITMSPage mPageInstance;

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public int getAlivePageCount() {
        return 1;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public int getPageIndex(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return 0;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public boolean popTo(int index) {
        return false;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public boolean replace(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return false;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public boolean resetTo(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return false;
    }

    public TMSSinglePageManager(@NotNull Activity mActivity, @NotNull TMSInstance mInstance) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mInstance, "mInstance");
        this.mActivity = mActivity;
        this.mInstance = mInstance;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public boolean pushPage(@NotNull ITMSPage page) {
        final IPageContainer tMSSinglePageContainer;
        Intrinsics.checkNotNullParameter(page, "page");
        page.getPageParams().getExtraParams().put("isHomePage", Boolean.TRUE);
        final Activity activity = this.mInstance.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "mInstance.activity");
        page.render();
        if (TMSConfigUtils.enableH5UseDefaultTitleBar()) {
            tMSSinglePageContainer = new TMSPageContainer(this.mActivity, page);
        } else {
            tMSSinglePageContainer = TMSConfigUtils.enableThemisH5LegacyErrorView() ? new TMSSinglePageContainer(this.mActivity) : null;
        }
        if (!TMSConfigUtils.enableOptLifeCycleSticky()) {
            Object extension = this.mInstance.getExtension(IAppLifeCycleExtension.class);
            HomeViewLifeCycleExtension homeViewLifeCycleExtension = extension instanceof HomeViewLifeCycleExtension ? (HomeViewLifeCycleExtension) extension : null;
            if (homeViewLifeCycleExtension != null) {
                homeViewLifeCycleExtension.handleHomePageStickyLifeCycle(page);
            }
        }
        page.bindContext(new PageContext() { // from class: com.taobao.themis.container.app.TMSSinglePageManager.pushPage.1
            @Override // com.taobao.themis.kernel.container.context.PageContext
            @Nullable
            public Fragment getCurrentFragment() {
                return null;
            }

            @Override // com.taobao.themis.kernel.container.context.PageContext
            @Nullable
            public ITitleBar getTitleBar() {
                PageContext.DefaultImpls.getTitleBar(this);
                return null;
            }

            @Override // com.taobao.themis.kernel.container.context.PageContext
            @Nullable
            /* JADX INFO: renamed from: getCurrentActivity, reason: from getter */
            public Activity get$activity() {
                return activity;
            }

            @Override // com.taobao.themis.kernel.container.context.PageContext
            @Nullable
            /* JADX INFO: renamed from: getPageContainer, reason: from getter */
            public IPageContainer get$pageContainer() {
                return tMSSinglePageContainer;
            }
        });
        if (tMSSinglePageContainer != null) {
            View view = page.getView();
            if (view != null) {
                tMSSinglePageContainer.setRenderView(view);
            }
            this.mActivity.setContentView(tMSSinglePageContainer.getView());
        } else {
            this.mActivity.setContentView(page.getView());
        }
        this.mPageInstance = page;
        return true;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public boolean popPage(boolean autoExit) {
        if (!autoExit) {
            return false;
        }
        this.mActivity.finish();
        return true;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public void exitAllPage() {
        this.mActivity.finish();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    @Nullable
    /* JADX INFO: renamed from: getTopPage, reason: from getter */
    public ITMSPage getMPageInstance() {
        return this.mPageInstance;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public void destroy() {
        ITMSPage iTMSPage = this.mPageInstance;
        if (iTMSPage == null) {
            return;
        }
        iTMSPage.destroy();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    @Nullable
    public ITMSPage getPageByIndex(int index) {
        return this.mPageInstance;
    }
}
