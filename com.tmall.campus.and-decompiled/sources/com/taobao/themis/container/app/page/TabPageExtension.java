package com.taobao.themis.container.app.page;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.alibaba.fastjson.JSONObject;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.container.PageModel;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import com.taobao.themis.kernel.extension.instance.IPreRenderPoolExtension;
import com.taobao.themis.kernel.extension.page.IFromPageExtension;
import com.taobao.themis.kernel.extension.page.IMainDocumentExtension;
import com.taobao.themis.kernel.extension.page.ITMSFirstPageExtension;
import com.taobao.themis.kernel.extension.page.ParentPageExtension;
import com.taobao.themis.kernel.extension.page.tab.IScrollPageExtension;
import com.taobao.themis.kernel.extension.page.tab.ITabPageExtension;
import com.taobao.themis.kernel.extension.page.tab.TabItemClickListener;
import com.taobao.themis.kernel.extension.page.tab.TabItemPageExtension;
import com.taobao.themis.kernel.extension.page.tab.TabSwitchSource;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.metaInfo.manifest.QueryPass;
import com.taobao.themis.kernel.metaInfo.manifest.TabBar;
import com.taobao.themis.kernel.metaInfo.manifest.TabBarItem;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.ITMSPageFactory;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import com.taobao.themis.utils.TMSUrlUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TabPageExtension.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 a2\u00020\u0001:\u0001aB\u000f\u0012\u0006\u0010>\u001a\u00020\u0002¢\u0006\u0004\b`\u0010FJ1\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJM\u0010'\u001a\u00020\r2<\u0010&\u001a8\u0012\u0013\u0012\u00110\b¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\r0 j\u0002`%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\rH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010*J\u000f\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\b2\u0006\u00101\u001a\u00020\u0004H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\r2\u0006\u0010&\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010<\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\b2\u0006\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\b2\u0006\u0010>\u001a\u00020\u0002H\u0016¢\u0006\u0004\b?\u0010@J\u001f\u0010C\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020\u0015H\u0016¢\u0006\u0004\bC\u0010\u0018J\u0017\u0010D\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\bD\u00105J\u0017\u0010E\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u0002H\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\rH\u0016¢\u0006\u0004\bG\u0010*J\u000f\u0010H\u001a\u00020\rH\u0016¢\u0006\u0004\bH\u0010*R\u0017\u0010>\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010I\u001a\u0004\bJ\u00100R\u0016\u0010K\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001c\u0010O\u001a\b\u0012\u0004\u0012\u00020N0M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010LR\u0092\u0001\u0010T\u001a~\u0012:\u00128\u0012\u0013\u0012\u00110\b¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\r0 j\u0002`%0Rj>\u0012:\u00128\u0012\u0013\u0012\u00110\b¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\r0 j\u0002`%`S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010^\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006b"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/TabPageExtension;", "Lcom/taobao/themis/kernel/extension/page/tab/ITabPageExtension;", "Lcom/taobao/themis/kernel/page/ITMSPage;", "tabPage", "", "pageId", "", "isFirstPage", "", "tabItemIndex", "createTabItemPage", "(Lcom/taobao/themis/kernel/page/ITMSPage;Ljava/lang/String;ZI)Lcom/taobao/themis/kernel/page/ITMSPage;", "tabItemPage", "", "copyDocumentLoadInfo", "(Lcom/taobao/themis/kernel/page/ITMSPage;Lcom/taobao/themis/kernel/page/ITMSPage;)V", "Lcom/taobao/themis/kernel/metaInfo/manifest/TabBar;", "tabBar", "init", "(Lcom/taobao/themis/kernel/metaInfo/manifest/TabBar;)Z", "index", "Lcom/taobao/themis/kernel/metaInfo/manifest/TabBarItem;", "model", AtomString.ATOM_EXT_replace, "(ILcom/taobao/themis/kernel/metaInfo/manifest/TabBarItem;)Z", "Lcom/taobao/themis/kernel/extension/page/tab/TabSwitchSource;", "source", "switchTo", "(ILcom/taobao/themis/kernel/extension/page/tab/TabSwitchSource;)Z", Constants.KEY_MODE, "setTabBarMode", "(Ljava/lang/String;)Z", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "targetIndex", "fromUrl", "Lcom/taobao/themis/kernel/extension/page/tab/TabSwitchListener;", "listener", "addTabSwitchListener", "(Lkotlin/jvm/functions/Function2;)V", "removeAllTabSwitchListener", "()V", "showTabBar", "hideTabBar", "getTabBarHeight", "()I", "getCurrentSubPage", "()Lcom/taobao/themis/kernel/page/ITMSPage;", "text", "setTabBarBadge", "(ILjava/lang/String;)Z", "removeTabBarBadge", "(I)Z", "getTabItemPage", "(I)Lcom/taobao/themis/kernel/page/ITMSPage;", "Lcom/taobao/themis/kernel/extension/page/tab/TabItemClickListener;", "interceptTabBarClick", "(Lcom/taobao/themis/kernel/extension/page/tab/TabItemClickListener;)V", "originIndex", "swizzleTab", "(II)Z", UTDataCollectorNodeColumn.PAGE, "getTabItemIndex", "(Lcom/taobao/themis/kernel/page/ITMSPage;)I", "originalIndex", "tabBarItemModel", "addTabItem", "removeTabItem", "onRegister", "(Lcom/taobao/themis/kernel/page/ITMSPage;)V", "onBindContext", "onUnRegister", "Lcom/taobao/themis/kernel/page/ITMSPage;", "getPage", "currentIndex", "I", "", "Lcom/taobao/themis/container/app/page/TMSPageTabItem;", "tabItemList", "Ljava/util/List;", "mNeedReplaceIndex", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "tabSwitchListeners", "Ljava/util/ArrayList;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroid/view/View;", "mFirstPageView", "Landroid/view/View;", "mInterceptClickEvent", "Z", "mInterceptClickListener", "Lcom/taobao/themis/kernel/extension/page/tab/TabItemClickListener;", "<init>", "Companion", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TabPageExtension implements ITabPageExtension {
    public int currentIndex;

    @Nullable
    public View mFirstPageView;

    @NotNull
    public final AtomicBoolean mInitialized;
    public boolean mInterceptClickEvent;

    @Nullable
    public TabItemClickListener mInterceptClickListener;
    public int mNeedReplaceIndex;

    @NotNull
    public final ITMSPage page;

    @NotNull
    public List<TMSPageTabItem> tabItemList;

    @NotNull
    public ArrayList<Function2<Integer, String, Unit>> tabSwitchListeners;

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
    }

    public TabPageExtension(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.currentIndex = -1;
        this.tabItemList = new ArrayList();
        this.mNeedReplaceIndex = -1;
        this.tabSwitchListeners = new ArrayList<>();
        this.mInitialized = new AtomicBoolean(false);
        page.addLifeCycleListener(new ITMSPage.LifeCycleListener() { // from class: com.taobao.themis.container.app.page.TabPageExtension.1
            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onStart(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                ITMSPage.LifeCycleListener.DefaultImpls.onStart(this, page2);
                ITMSPage currentSubPage = TabPageExtension.this.getCurrentSubPage();
                if (currentSubPage == null) {
                    return;
                }
                currentSubPage.onStart();
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onResume(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                ITMSPage.LifeCycleListener.DefaultImpls.onResume(this, page2);
                ITMSPage currentSubPage = TabPageExtension.this.getCurrentSubPage();
                if (currentSubPage == null) {
                    return;
                }
                currentSubPage.onResume();
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onPause(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                ITMSPage.LifeCycleListener.DefaultImpls.onPause(this, page2);
                ITMSPage currentSubPage = TabPageExtension.this.getCurrentSubPage();
                if (currentSubPage == null) {
                    return;
                }
                currentSubPage.onPause();
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onStop(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                ITMSPage.LifeCycleListener.DefaultImpls.onStop(this, page2);
                ITMSPage currentSubPage = TabPageExtension.this.getCurrentSubPage();
                if (currentSubPage == null) {
                    return;
                }
                currentSubPage.onStop();
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onViewAppear(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                ITMSPage.LifeCycleListener.DefaultImpls.onViewAppear(this, page2);
                ITMSPage currentSubPage = TabPageExtension.this.getCurrentSubPage();
                if (currentSubPage == null) {
                    return;
                }
                currentSubPage.onViewAppear();
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onViewDisappear(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                ITMSPage.LifeCycleListener.DefaultImpls.onViewDisappear(this, page2);
                ITMSPage currentSubPage = TabPageExtension.this.getCurrentSubPage();
                if (currentSubPage == null) {
                    return;
                }
                currentSubPage.onViewDisappear();
            }
        });
    }

    @NotNull
    public final ITMSPage getPage() {
        return this.page;
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public boolean init(@NotNull TabBar tabBar) {
        IContainerViewFactory iContainerViewFactory;
        Intrinsics.checkNotNullParameter(tabBar, "tabBar");
        if (tabBar.getItems() != null && this.mInitialized.compareAndSet(false, true) && (iContainerViewFactory = (IContainerViewFactory) TMSAdapterManager.get(IContainerViewFactory.class)) != null) {
            Activity activity = this.page.getInstance().getActivity();
            Intrinsics.checkNotNullExpressionValue(activity, "page.getInstance().activity");
            iContainerViewFactory.createTabBar(activity, this.page);
        }
        return false;
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public boolean replace(int index, @NotNull TabBarItem model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (index < 0 || index >= this.tabItemList.size()) {
            return false;
        }
        TabBarItem model2 = this.tabItemList.get(index).getModel();
        TabBarItem tabBarItem = new TabBarItem();
        String pageId = model.getPageId();
        if (pageId == null) {
            pageId = model2 == null ? null : model2.getPageId();
        }
        tabBarItem.setPageId(pageId);
        String iconNormal = model.getIconNormal();
        if (iconNormal == null) {
            iconNormal = model2 == null ? null : model2.getIconNormal();
        }
        tabBarItem.setIconNormal(iconNormal);
        String iconSelected = model.getIconSelected();
        if (iconSelected == null) {
            iconSelected = model2 == null ? null : model2.getIconSelected();
        }
        tabBarItem.setIconSelected(iconSelected);
        QueryPass queryPass = model.getQueryPass();
        if (queryPass == null) {
            queryPass = model2 == null ? null : model2.getQueryPass();
        }
        tabBarItem.setQueryPass(queryPass);
        String label = model.getLabel();
        if (label == null) {
            label = model2 == null ? null : model2.getLabel();
        }
        tabBarItem.setLabel(label);
        Intrinsics.throwUninitializedPropertyAccessException("mTabBar");
        throw null;
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public boolean switchTo(int index, @Nullable TabSwitchSource source) {
        IPageContainer iPageContainer;
        final IPageContainer iPageContainerCreatePageContainer;
        ITMSPage page;
        IScrollPageExtension iScrollPageExtension;
        IPageContainer iPageContainer2;
        PageContext pageContext = this.page.getPageContext();
        if (pageContext != null && (iPageContainer2 = pageContext.get$tabItemPageContainer()) != null) {
            iPageContainer2.hideErrorWidget();
        }
        if (index < 0 || index >= this.tabItemList.size()) {
            return false;
        }
        if (index == this.currentIndex) {
            if (source == TabSwitchSource.USER_CLICK && (page = this.tabItemList.get(index).getPage()) != null && (iScrollPageExtension = (IScrollPageExtension) page.getExtension(IScrollPageExtension.class)) != null) {
                iScrollPageExtension.scrollToTop();
            }
            return false;
        }
        int i = this.mNeedReplaceIndex;
        if (index != i && i >= 0 && i < this.tabItemList.size()) {
            ITMSPage page2 = this.tabItemList.get(this.mNeedReplaceIndex).getPage();
            if (page2 != null) {
                page2.destroy();
            }
            this.tabItemList.get(this.mNeedReplaceIndex).setPage(null);
            this.mNeedReplaceIndex = -1;
        }
        int i2 = this.currentIndex;
        ITMSPage page3 = (i2 < 0 || i2 >= this.tabItemList.size()) ? null : this.tabItemList.get(this.currentIndex).getPage();
        boolean z = page3 == null;
        String pageUrl = page3 == null ? null : page3.getPageUrl();
        TMSPageTabItem tMSPageTabItem = this.tabItemList.get(index);
        ITMSPage page4 = tMSPageTabItem.getPage();
        if (page4 == null) {
            String pageId = tMSPageTabItem.getPageId();
            if (pageId == null) {
                return false;
            }
            page4 = createTabItemPage(this.page, pageId, z, index);
            if (page4 == null) {
                this.page.getInstance().showErrorView(TMSError.TMS_ERR_CAN_NOT_CREATE_PAGE);
                return false;
            }
            IFromPageExtension iFromPageExtension = (IFromPageExtension) page4.getExtension(IFromPageExtension.class);
            if (iFromPageExtension != null) {
                iFromPageExtension.setFromPageUrl(pageUrl);
            }
            IContainerViewFactory iContainerViewFactory = (IContainerViewFactory) TMSAdapterManager.get(IContainerViewFactory.class);
            if (iContainerViewFactory == null) {
                iPageContainerCreatePageContainer = null;
            } else {
                Activity activity = this.page.getInstance().getActivity();
                Intrinsics.checkNotNullExpressionValue(activity, "page.getInstance().activity");
                iPageContainerCreatePageContainer = iContainerViewFactory.createPageContainer(activity, page4);
            }
            if (iPageContainerCreatePageContainer == null) {
                return false;
            }
            page4.bindContext(new PageContext() { // from class: com.taobao.themis.container.app.page.TabPageExtension.switchTo.1
                @Override // com.taobao.themis.kernel.container.context.PageContext
                @Nullable
                public ITitleBar getTitleBar() {
                    PageContext.DefaultImpls.getTitleBar(this);
                    return null;
                }

                @Override // com.taobao.themis.kernel.container.context.PageContext
                @Nullable
                /* JADX INFO: renamed from: getCurrentActivity */
                public Activity get$activity() {
                    return TabPageExtension.this.getPage().getInstance().getActivity();
                }

                @Override // com.taobao.themis.kernel.container.context.PageContext
                @Nullable
                public Fragment getCurrentFragment() {
                    PageContext pageContext2;
                    if (!TabPageExtension.this.getPage().getInstance().getStartParams().isFragmentContainer() || (pageContext2 = TabPageExtension.this.getPage().getPageContext()) == null) {
                        return null;
                    }
                    return pageContext2.getCurrentFragment();
                }

                @Override // com.taobao.themis.kernel.container.context.PageContext
                @NotNull
                /* JADX INFO: renamed from: getPageContainer, reason: from getter */
                public IPageContainer get$tabItemPageContainer() {
                    return iPageContainerCreatePageContainer;
                }
            });
            if (page3 != null) {
                page3.onViewDisappear();
                page4.onViewAppear();
            }
            page4.render();
            this.tabItemList.get(index).setPage(page4);
        } else if (page3 != null) {
            page3.onViewDisappear();
            page4.onViewAppear();
        }
        this.currentIndex = index;
        PageContext pageContext2 = page4.getPageContext();
        View view = (pageContext2 == null || (iPageContainer = pageContext2.get$tabItemPageContainer()) == null) ? null : iPageContainer.getView();
        if (view == null) {
            return false;
        }
        PageContext pageContext3 = this.page.getPageContext();
        IPageContainer iPageContainer3 = pageContext3 == null ? null : pageContext3.get$tabItemPageContainer();
        if (iPageContainer3 == null) {
            this.mFirstPageView = view;
        } else {
            iPageContainer3.setRenderView(view);
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTabBar");
        throw null;
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public boolean setTabBarMode(@NotNull String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.throwUninitializedPropertyAccessException("mTabBar");
        throw null;
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public void addTabSwitchListener(@NotNull Function2<? super Integer, ? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.tabSwitchListeners.add(listener);
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public void removeAllTabSwitchListener() {
        this.tabSwitchListeners.clear();
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public void showTabBar() {
        Intrinsics.throwUninitializedPropertyAccessException("mTabBar");
        throw null;
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public void hideTabBar() {
        Intrinsics.throwUninitializedPropertyAccessException("mTabBar");
        throw null;
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public int getTabBarHeight() {
        Intrinsics.throwUninitializedPropertyAccessException("mTabBar");
        throw null;
    }

    @Override // com.taobao.themis.kernel.extension.page.IVirtualPageExtension
    @Nullable
    public ITMSPage getCurrentSubPage() {
        int i = this.currentIndex;
        if (i < 0 || i >= this.tabItemList.size()) {
            return null;
        }
        return this.tabItemList.get(this.currentIndex).getPage();
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public boolean setTabBarBadge(int index, @NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.throwUninitializedPropertyAccessException("mTabBar");
        throw null;
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public boolean removeTabBarBadge(int index) {
        Intrinsics.throwUninitializedPropertyAccessException("mTabBar");
        throw null;
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    @Nullable
    public ITMSPage getTabItemPage(int index) {
        if (index < 0 || index >= this.tabItemList.size()) {
            return null;
        }
        return this.tabItemList.get(index).getPage();
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public void interceptTabBarClick(@NotNull TabItemClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mInterceptClickEvent = true;
        this.mInterceptClickListener = listener;
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public boolean swizzleTab(int originIndex, int targetIndex) {
        if (originIndex < 0 || originIndex >= this.tabItemList.size() || targetIndex < 0 || targetIndex >= this.tabItemList.size()) {
            return false;
        }
        if (originIndex == targetIndex) {
            return true;
        }
        TMSPageTabItem tMSPageTabItem = this.tabItemList.get(originIndex);
        this.tabItemList.set(originIndex, this.tabItemList.get(targetIndex));
        this.tabItemList.set(targetIndex, tMSPageTabItem);
        int i = this.currentIndex;
        if (i == originIndex) {
            this.currentIndex = targetIndex;
        } else if (i == targetIndex) {
            this.currentIndex = originIndex;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTabBar");
        throw null;
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public int getTabItemIndex(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        Iterator<TMSPageTabItem> it = this.tabItemList.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getPage(), page)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public boolean addTabItem(int originalIndex, @NotNull TabBarItem tabBarItemModel) {
        Intrinsics.checkNotNullParameter(tabBarItemModel, "tabBarItemModel");
        if (!TMSConfigUtils.enableTabBarNumberChange() || originalIndex < -1 || originalIndex > this.tabItemList.size()) {
            return false;
        }
        if (originalIndex == -1) {
            this.tabItemList.size();
        }
        String pageId = tabBarItemModel.getPageId();
        if ((pageId == null ? null : TMSInstanceExtKt.getPageModelFromPages(getPage().getInstance(), pageId)) == null) {
            return false;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTabBar");
        throw null;
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.ITabPageExtension
    public boolean removeTabItem(int index) {
        if (!TMSConfigUtils.enableTabBarNumberChange() || index < 0 || index >= this.tabItemList.size() || index == this.currentIndex) {
            return false;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTabBar");
        throw null;
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        PageContext pageContext;
        IPageContainer iPageContainer;
        View view = this.mFirstPageView;
        if (view == null || (pageContext = getPage().getPageContext()) == null || (iPageContainer = pageContext.get$tabItemPageContainer()) == null) {
            return;
        }
        iPageContainer.setRenderView(view);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        Iterator<T> it = this.tabItemList.iterator();
        while (it.hasNext()) {
            ITMSPage page = ((TMSPageTabItem) it.next()).getPage();
            if (page != null) {
                page.destroy();
            }
        }
        this.tabItemList.clear();
    }

    public final ITMSPage createTabItemPage(ITMSPage tabPage, String pageId, boolean isFirstPage, int tabItemIndex) {
        Object next;
        String url;
        ITMSPage andRemovePreRenderSubPage;
        PageModel pageModelFromPages = TMSInstanceExtKt.getPageModelFromPages(tabPage.getInstance(), pageId);
        if (pageModelFromPages == null) {
            return null;
        }
        Iterator<T> it = this.tabItemList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((TMSPageTabItem) next).getPageId(), pageId)) {
                break;
            }
        }
        TMSPageTabItem tMSPageTabItem = (TMSPageTabItem) next;
        TabBarItem model = tMSPageTabItem == null ? null : tMSPageTabItem.getModel();
        if (model == null) {
            return null;
        }
        if (!pageModelFromPages.isSwiperModel()) {
            String url2 = pageModelFromPages.getUrl();
            if (url2 == null) {
                return null;
            }
            QueryPass queryPass = pageModelFromPages.getQueryPass();
            if (queryPass == null) {
                queryPass = model.getQueryPass();
            }
            if (isFirstPage) {
                url = TMSUniAppUtils.completeQueries$default(url2, TMSUrlUtils.parseUrl(tabPage.getInstance().getUrl()).getEncodedQuery(), null, null, 12, null);
            } else {
                url = TMSUniAppUtils.INSTANCE.getTargetUrlWithQueryPass(url2, queryPass, TMSUrlUtils.parseUrl(tabPage.getInstance().getUrl()).getEncodedQuery());
            }
            if (url == null) {
                return null;
            }
        } else {
            url = pageModelFromPages.getUrl();
        }
        IPreRenderPoolExtension iPreRenderPoolExtension = (IPreRenderPoolExtension) tabPage.getInstance().getExtension(IPreRenderPoolExtension.class);
        if (url == null || iPreRenderPoolExtension == null || (andRemovePreRenderSubPage = iPreRenderPoolExtension.getAndRemovePreRenderSubPage(url)) == null) {
            andRemovePreRenderSubPage = null;
        } else {
            JSONObject extraParams = andRemovePreRenderSubPage.getPageParams().getExtraParams();
            Boolean bool = Boolean.TRUE;
            extraParams.put("isTabItemPage", bool);
            andRemovePreRenderSubPage.getPageParams().getExtraParams().put("isHomePage", bool);
        }
        if (andRemovePreRenderSubPage == null) {
            ITMSPageFactory pageFactory = this.page.getInstance().getPageFactory();
            JSONObject jSONObject = new JSONObject();
            Boolean bool2 = Boolean.TRUE;
            jSONObject.put("isTabItemPage", bool2);
            jSONObject.put("isHomePage", bool2);
            Unit unit = Unit.INSTANCE;
            andRemovePreRenderSubPage = pageFactory.createPageById(pageId, null, url, jSONObject);
            if (andRemovePreRenderSubPage == null) {
                return null;
            }
        }
        ITMSFirstPageExtension iTMSFirstPageExtension = (ITMSFirstPageExtension) andRemovePreRenderSubPage.getExtension(ITMSFirstPageExtension.class);
        if (iTMSFirstPageExtension != null) {
            iTMSFirstPageExtension.setFirstPage(isFirstPage);
        }
        andRemovePreRenderSubPage.registerExtension(new TabItemPageExtension(andRemovePreRenderSubPage, this.page));
        andRemovePreRenderSubPage.registerExtension(new ParentPageExtension(andRemovePreRenderSubPage, tabPage));
        if (!isFirstPage) {
            IMainDocumentExtension iMainDocumentExtension = (IMainDocumentExtension) andRemovePreRenderSubPage.getExtension(IMainDocumentExtension.class);
            if (iMainDocumentExtension != null) {
                IMainDocumentExtension.DefaultImpls.request$default(iMainDocumentExtension, null, null, null, null, null, null, 63, null);
            }
        } else {
            copyDocumentLoadInfo(andRemovePreRenderSubPage, tabPage);
        }
        return andRemovePreRenderSubPage;
    }

    public final void copyDocumentLoadInfo(ITMSPage tabItemPage, ITMSPage tabPage) {
        IMainDocumentExtension iMainDocumentExtension = (IMainDocumentExtension) tabPage.getExtension(IMainDocumentExtension.class);
        if (iMainDocumentExtension == null) {
            return;
        }
        tabItemPage.registerExtension(iMainDocumentExtension);
    }
}
