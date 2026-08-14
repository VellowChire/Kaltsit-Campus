package com.taobao.themis.container.app;

import android.app.Activity;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.container.R$id;
import com.taobao.themis.container.app.page.IContainerViewFactory;
import com.taobao.themis.container.app.page.TMSBaseFragment;
import com.taobao.themis.container.app.page.TMSFragmentManager;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import com.taobao.themis.kernel.extension.instance.HomeViewLifeCycleExtension;
import com.taobao.themis.kernel.extension.instance.IAppLifeCycleExtension;
import com.taobao.themis.kernel.extension.page.IFromPageExtension;
import com.taobao.themis.kernel.extension.page.IWillBePoppedExtension;
import com.taobao.themis.kernel.extension.page.tab.ITabPageExtension;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.monitor.TMSMonitorUtils;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.ITMSPageManager;
import com.taobao.themis.kernel.page.PageExtKt;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSMultiPageManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0018\u001a\u00020\u0016H\u0016J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0011H\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0016J\u0010\u0010!\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u0016H\u0016J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0011H\u0016J\b\u0010#\u001a\u00020\u0013H\u0002J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0011H\u0016J\u0010\u0010%\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, m86443d2 = {"Lcom/taobao/themis/container/app/TMSMultiPageManager;", "Lcom/taobao/themis/kernel/page/ITMSPageManager;", "mActivity", "Landroidx/fragment/app/FragmentActivity;", "mInstance", "Lcom/taobao/themis/kernel/TMSInstance;", "mPageStackStatusCallback", "Lcom/taobao/themis/kernel/page/ITMSPageManager$PageStackStatusCallback;", "(Landroid/support/v4/app/FragmentActivity;Lcom/taobao/themis/kernel/TMSInstance;Lcom/taobao/themis/kernel/page/ITMSPageManager$PageStackStatusCallback;)V", "mFragmentManager", "Lcom/taobao/themis/container/app/page/TMSFragmentManager;", "getMFragmentManager", "()Lcom/taobao/themis/container/app/page/TMSFragmentManager;", "mFragmentManager$delegate", "Lkotlin/Lazy;", "mPageStack", "Ljava/util/Deque;", "Lcom/taobao/themis/kernel/page/ITMSPage;", "destroy", "", "exitAllPage", "getAlivePageCount", "", "getPageByIndex", "index", "getPageIndex", UTDataCollectorNodeColumn.PAGE, "getTopPage", "innerPopPage", "", "withExitAnim", "popPage", "autoExit", "popTo", "pushPage", "removeAllFragmentView", AtomString.ATOM_EXT_replace, "resetTo", "Companion", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSMultiPageManager implements ITMSPageManager {

    @NotNull
    public final FragmentActivity mActivity;

    /* JADX INFO: renamed from: mFragmentManager$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mFragmentManager;

    @NotNull
    public final TMSInstance mInstance;

    @NotNull
    public final Deque<ITMSPage> mPageStack;

    @NotNull
    public final ITMSPageManager.PageStackStatusCallback mPageStackStatusCallback;

    public TMSMultiPageManager(@NotNull FragmentActivity mActivity, @NotNull TMSInstance mInstance, @NotNull ITMSPageManager.PageStackStatusCallback mPageStackStatusCallback) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mInstance, "mInstance");
        Intrinsics.checkNotNullParameter(mPageStackStatusCallback, "mPageStackStatusCallback");
        this.mActivity = mActivity;
        this.mInstance = mInstance;
        this.mPageStackStatusCallback = mPageStackStatusCallback;
        this.mFragmentManager = LazyKt__LazyJVMKt.lazy(new Function0<TMSFragmentManager>() { // from class: com.taobao.themis.container.app.TMSMultiPageManager$mFragmentManager$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TMSFragmentManager invoke() {
                return new TMSFragmentManager(this.this$0.mActivity, 0, null, 6, null);
            }
        });
        this.mPageStack = new ArrayDeque();
    }

    public final TMSFragmentManager getMFragmentManager() {
        return (TMSFragmentManager) this.mFragmentManager.getValue();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public boolean pushPage(@NotNull ITMSPage page) {
        boolean z;
        Intrinsics.checkNotNullParameter(page, "page");
        if (this.mPageStack.isEmpty()) {
            page.getPageParams().getExtraParams().put("isHomePage", Boolean.TRUE);
            z = true;
        } else {
            z = false;
        }
        ITMSPage topPage = getTopPage();
        IFromPageExtension iFromPageExtension = (IFromPageExtension) page.getExtension(IFromPageExtension.class);
        if (iFromPageExtension != null) {
            iFromPageExtension.setFromPageUrl(topPage == null ? null : topPage.getPageUrl());
        }
        this.mPageStack.push(page);
        if (z) {
            View viewFindViewById = this.mActivity.findViewById(R$id.tms_fragment_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "mActivity.findViewById(R…d.tms_fragment_container)");
            RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
            IContainerViewFactory iContainerViewFactory = (IContainerViewFactory) TMSAdapterManager.get(IContainerViewFactory.class);
            final IPageContainer iPageContainerCreatePageContainer = iContainerViewFactory == null ? null : iContainerViewFactory.createPageContainer(this.mActivity, page);
            if (!TMSConfigUtils.enableOptLifeCycleSticky()) {
                Object extension = this.mInstance.getExtension(IAppLifeCycleExtension.class);
                HomeViewLifeCycleExtension homeViewLifeCycleExtension = extension instanceof HomeViewLifeCycleExtension ? (HomeViewLifeCycleExtension) extension : null;
                if (homeViewLifeCycleExtension != null) {
                    homeViewLifeCycleExtension.handleHomePageStickyLifeCycle(page);
                }
            }
            page.bindContext(new PageContext() { // from class: com.taobao.themis.container.app.TMSMultiPageManager.pushPage.1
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
                public Activity getCurrentActivity() {
                    return TMSMultiPageManager.this.mActivity;
                }

                @Override // com.taobao.themis.kernel.container.context.PageContext
                @Nullable
                /* JADX INFO: renamed from: getPageContainer, reason: from getter */
                public IPageContainer get$pageContainer() {
                    return iPageContainerCreatePageContainer;
                }
            });
            page.render();
            View view = iPageContainerCreatePageContainer != null ? iPageContainerCreatePageContainer.getView() : null;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            if (view != null) {
                view.setLayoutParams(layoutParams);
            }
            relativeLayout.addView(view);
        } else {
            if (topPage != null && PageExtKt.isHomePage(topPage)) {
                topPage.onPause();
                topPage.onStop();
            }
            TMSBaseFragment readyFragment = getMFragmentManager().getReadyFragment();
            readyFragment.setPage(page);
            getMFragmentManager().pushPage(page, readyFragment, true);
        }
        return true;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public boolean popPage(boolean autoExit) {
        if (this.mPageStack.size() > 1) {
            return innerPopPage(true);
        }
        if (!autoExit) {
            return false;
        }
        this.mPageStackStatusCallback.onPageStackEmpty();
        return false;
    }

    public final boolean innerPopPage(boolean withExitAnim) {
        ITMSPage iTMSPagePeek = this.mPageStack.peek();
        boolean z = false;
        if (iTMSPagePeek == null) {
            return false;
        }
        IWillBePoppedExtension iWillBePoppedExtension = (IWillBePoppedExtension) iTMSPagePeek.getExtension(IWillBePoppedExtension.class);
        if (iWillBePoppedExtension != null) {
            iWillBePoppedExtension.setWillBePopped();
        }
        if (PageExtKt.isHomePage(iTMSPagePeek)) {
            iTMSPagePeek.destroy();
        } else {
            try {
                getMFragmentManager().exitPage(iTMSPagePeek, withExitAnim);
            } catch (Exception e) {
                TMSLogger.m78603e("TMSPageManager", Intrinsics.stringPlus("innerPopPage failed, exception: ", e.getMessage()));
            }
        }
        z = true;
        if (!z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pageUrl", iTMSPagePeek.getPageUrl());
            jSONObject.put("pageStackIndex", Integer.valueOf(this.mPageStack.size()));
            jSONObject.put("isHomePage", Boolean.valueOf(PageExtKt.isHomePage(iTMSPagePeek)));
            jSONObject.put("extraParams", iTMSPagePeek.getPageParams().getExtraParams());
            TMSMonitorUtils.commitErrorMonitor(this.mInstance, "popPage", "failed to popup", jSONObject);
            TMSLogger.m78603e("TMSPageManager", Intrinsics.stringPlus("innerPopPage failed, args: ", jSONObject.toJSONString()));
        }
        this.mPageStack.poll();
        if (getAlivePageCount() == 0) {
            this.mPageStackStatusCallback.onPageStackEmpty();
        }
        return z;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public boolean popTo(int index) {
        if (index < 0) {
            TMSLogger.m78603e("TMSPageManager", "popTo, index must be greater than 0");
            return false;
        }
        if (this.mPageStack.size() - 1 == index) {
            TMSLogger.m78603e("TMSPageManager", "popTo, index must be less than page stack size");
            return false;
        }
        innerPopPage(true);
        while (this.mPageStack.size() - 1 > index) {
            innerPopPage(false);
        }
        return true;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public boolean replace(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        final ITMSPage iTMSPagePeek = this.mPageStack.peek();
        if (iTMSPagePeek == null) {
            return false;
        }
        if (PageExtKt.isHomePage(iTMSPagePeek)) {
            ITabPageExtension iTabPageExtension = (ITabPageExtension) iTMSPagePeek.getExtension(ITabPageExtension.class);
            ITMSPage currentSubPage = iTabPageExtension == null ? null : iTabPageExtension.getCurrentSubPage();
            if (currentSubPage != null) {
                currentSubPage.onPause();
                currentSubPage.onStop();
            } else {
                iTMSPagePeek.onPause();
                iTMSPagePeek.onStop();
            }
        }
        IFromPageExtension iFromPageExtension = (IFromPageExtension) page.getExtension(IFromPageExtension.class);
        if (iFromPageExtension != null) {
            iFromPageExtension.setFromPageUrl(iTMSPagePeek.getPageUrl());
        }
        this.mPageStack.push(page);
        TMSBaseFragment readyFragment = getMFragmentManager().getReadyFragment();
        readyFragment.setPage(page);
        getMFragmentManager().pushPage(page, readyFragment, true);
        IWillBePoppedExtension iWillBePoppedExtension = (IWillBePoppedExtension) iTMSPagePeek.getExtension(IWillBePoppedExtension.class);
        if (iWillBePoppedExtension != null) {
            iWillBePoppedExtension.setWillBePopped();
        }
        if (PageExtKt.isHomePage(iTMSPagePeek)) {
            CommonExtKt.runInMainThreadDelay(new Function0<Unit>() { // from class: com.taobao.themis.container.app.TMSMultiPageManager.replace.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    IPageContainer iPageContainer;
                    PageContext pageContext = iTMSPagePeek.getPageContext();
                    View view = null;
                    if (pageContext != null && (iPageContainer = pageContext.get$pageContainer()) != null) {
                        view = iPageContainer.getView();
                    }
                    iTMSPagePeek.destroy();
                    View viewFindViewById = this.mActivity.findViewById(R$id.tms_fragment_container);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "mActivity.findViewById(R…d.tms_fragment_container)");
                    ((RelativeLayout) viewFindViewById).removeView(view);
                }
            }, 300L);
        } else {
            getMFragmentManager().exitPage(iTMSPagePeek, false);
        }
        this.mPageStack.remove(iTMSPagePeek);
        return true;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public boolean resetTo(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        ITMSPage iTMSPagePeek = this.mPageStack.peek();
        if (iTMSPagePeek == null) {
            return false;
        }
        if (PageExtKt.isHomePage(iTMSPagePeek)) {
            ITabPageExtension iTabPageExtension = (ITabPageExtension) iTMSPagePeek.getExtension(ITabPageExtension.class);
            ITMSPage currentSubPage = iTabPageExtension == null ? null : iTabPageExtension.getCurrentSubPage();
            if (currentSubPage != null) {
                currentSubPage.onPause();
                currentSubPage.onStop();
            } else {
                iTMSPagePeek.onPause();
                iTMSPagePeek.onStop();
            }
        }
        List<ITMSPage> list = CollectionsKt___CollectionsKt.toList(this.mPageStack);
        if (list.isEmpty()) {
            return false;
        }
        if (PageExtKt.isHomePage(iTMSPagePeek)) {
            iTMSPagePeek.onPause();
            iTMSPagePeek.onStop();
        }
        IFromPageExtension iFromPageExtension = (IFromPageExtension) page.getExtension(IFromPageExtension.class);
        if (iFromPageExtension != null) {
            iFromPageExtension.setFromPageUrl(iTMSPagePeek.getPageUrl());
        }
        this.mPageStack.push(page);
        TMSBaseFragment readyFragment = getMFragmentManager().getReadyFragment();
        readyFragment.setPage(page);
        getMFragmentManager().pushPage(page, readyFragment, true);
        for (final ITMSPage iTMSPage : list) {
            CommonExtKt.runInMainThreadDelay(new Function0<Unit>() { // from class: com.taobao.themis.container.app.TMSMultiPageManager.resetTo.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    IPageContainer iPageContainer;
                    ITMSPage needPopPage = iTMSPage;
                    Intrinsics.checkNotNullExpressionValue(needPopPage, "needPopPage");
                    if (!PageExtKt.isHomePage(needPopPage)) {
                        TMSFragmentManager mFragmentManager = this.getMFragmentManager();
                        ITMSPage needPopPage2 = iTMSPage;
                        Intrinsics.checkNotNullExpressionValue(needPopPage2, "needPopPage");
                        mFragmentManager.exitPage(needPopPage2, false);
                        return;
                    }
                    iTMSPage.destroy();
                    View viewFindViewById = this.mActivity.findViewById(R$id.tms_fragment_container);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "mActivity.findViewById(R…d.tms_fragment_container)");
                    RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
                    PageContext pageContext = iTMSPage.getPageContext();
                    View view = null;
                    if (pageContext != null && (iPageContainer = pageContext.get$pageContainer()) != null) {
                        view = iPageContainer.getView();
                    }
                    relativeLayout.removeView(view);
                }
            }, 300L);
            this.mPageStack.remove(iTMSPage);
        }
        return true;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public void exitAllPage() {
        this.mPageStackStatusCallback.onPageStackEmpty();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public int getPageIndex(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return CollectionsKt___CollectionsKt.indexOf(this.mPageStack, page);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    @Nullable
    public ITMSPage getTopPage() {
        ITMSPage iTMSPagePeek = this.mPageStack.peek();
        if (iTMSPagePeek == null) {
            return null;
        }
        ITabPageExtension iTabPageExtension = (ITabPageExtension) iTMSPagePeek.getExtension(ITabPageExtension.class);
        return iTabPageExtension != null ? iTabPageExtension.getCurrentSubPage() : iTMSPagePeek;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public int getAlivePageCount() {
        return this.mPageStack.size();
    }

    public final void removeAllFragmentView() {
        View viewFindViewById = this.mActivity.findViewById(R$id.tms_fragment_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "mActivity.findViewById(R…d.tms_fragment_container)");
        ((RelativeLayout) viewFindViewById).removeAllViews();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    public void destroy() {
        exitAllPage();
        if (TMSConfigUtils.enableFragmentDestroyView()) {
            removeAllFragmentView();
        }
        Iterator<ITMSPage> it = this.mPageStack.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        this.mPageStack.clear();
        TMSFragmentManager mFragmentManager = getMFragmentManager();
        if (mFragmentManager == null) {
            return;
        }
        mFragmentManager.release();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageManager
    @Nullable
    public ITMSPage getPageByIndex(int index) {
        if (index >= 0 && index < this.mPageStack.size()) {
            Iterator<ITMSPage> itDescendingIterator = this.mPageStack.descendingIterator();
            int i = 0;
            while (itDescendingIterator.hasNext()) {
                ITMSPage next = itDescendingIterator.next();
                if (i == index) {
                    return next;
                }
                i++;
            }
        }
        return null;
    }
}
