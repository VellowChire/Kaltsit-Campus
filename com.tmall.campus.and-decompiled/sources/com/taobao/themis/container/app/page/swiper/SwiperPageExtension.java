package com.taobao.themis.container.app.page.swiper;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.fastjson.JSONObject;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.themis.kernel.container.PageModel;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import com.taobao.themis.kernel.extension.instance.ISwiperListenerExtension;
import com.taobao.themis.kernel.extension.page.ITMSFirstPageExtension;
import com.taobao.themis.kernel.extension.page.ParentPageExtension;
import com.taobao.themis.kernel.extension.page.swiper.ISwiperPageExtension;
import com.taobao.themis.kernel.extension.page.swiper.ISwiperSwitchListener;
import com.taobao.themis.kernel.extension.page.tab.ITabItemPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.ITMSPageFactory;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import com.taobao.themis.utils.TMSScreenUtils;
import com.taobao.themis.utils.TMSUrlUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SwiperPageExtension.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b)\u0010*J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0006J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u001aR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010&\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001eR\u0016\u0010'\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/swiper/SwiperPageExtension;", "Lcom/taobao/themis/kernel/extension/page/swiper/ISwiperPageExtension;", "", "swiperIndex", "", "slideTo", "(I)Z", "enable", "", "setSwiperEnable", "(Z)V", "index", "", "pageId", "addSwiperItem", "(ILjava/lang/String;)Z", "removeSwiperItem", "headerPageId", "", "height", "showSwiperHeader", "(Ljava/lang/String;D)Z", "hideSwiperHeader", "()Z", "Lcom/taobao/themis/kernel/page/ITMSPage;", "getCurrentSubPage", "()Lcom/taobao/themis/kernel/page/ITMSPage;", "onUnRegister", "()V", UTDataCollectorNodeColumn.PAGE, "Lcom/taobao/themis/kernel/page/ITMSPage;", "getPage", "Lcom/taobao/themis/container/app/page/swiper/TMSSwiperPageContainer;", "mSwiperContainer", "Lcom/taobao/themis/container/app/page/swiper/TMSSwiperPageContainer;", "Lcom/taobao/themis/container/app/page/swiper/TMSViewPagerAdapter;", "mSwiperAdapter", "Lcom/taobao/themis/container/app/page/swiper/TMSViewPagerAdapter;", "mHeaderPage", "mIsDestroyed", "Z", "<init>", "(Lcom/taobao/themis/kernel/page/ITMSPage;)V", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class SwiperPageExtension implements ISwiperPageExtension {

    @Nullable
    public ITMSPage mHeaderPage;
    public boolean mIsDestroyed;

    @NotNull
    public final TMSViewPagerAdapter mSwiperAdapter;

    @NotNull
    public final TMSSwiperPageContainer mSwiperContainer;

    @NotNull
    public final ITMSPage page;

    public SwiperPageExtension(@NotNull ITMSPage page) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        Activity activity = page.getInstance().getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "page.getInstance().activity");
        TMSSwiperPageContainer tMSSwiperPageContainer = new TMSSwiperPageContainer(activity, page);
        this.mSwiperContainer = tMSSwiperPageContainer;
        TMSViewPagerAdapter tMSViewPagerAdapter = new TMSViewPagerAdapter(page, new SwiperAbility() { // from class: com.taobao.themis.container.app.page.swiper.SwiperPageExtension$mSwiperAdapter$1
            @Override // com.taobao.themis.container.app.page.swiper.SwiperAbility
            public void addOnPageChangeListener(@NotNull ViewPager.OnPageChangeListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.this$0.mSwiperContainer.getMTmsSwiperView().addOnPageChangeListener(listener);
            }

            @Override // com.taobao.themis.container.app.page.swiper.SwiperAbility
            public void setCurrentItem(int index) {
                this.this$0.mSwiperContainer.getMTmsSwiperView().setCurrentItem(index, false);
            }
        });
        this.mSwiperAdapter = tMSViewPagerAdapter;
        tMSSwiperPageContainer.getMTmsSwiperView().setAdapter(tMSViewPagerAdapter);
        tMSViewPagerAdapter.addSwiperSwitchListener(new ISwiperSwitchListener() { // from class: com.taobao.themis.container.app.page.swiper.SwiperPageExtension.1
            @Override // com.taobao.themis.kernel.extension.page.swiper.ISwiperSwitchListener
            public void onSwiperSwitch(int tabIndex, int swiperIndex) {
                PageContext pageContext;
                List<ISwiperSwitchListener> swiperListeners;
                ISwiperListenerExtension iSwiperListenerExtension = (ISwiperListenerExtension) SwiperPageExtension.this.getPage().getInstance().getExtension(ISwiperListenerExtension.class);
                if (iSwiperListenerExtension != null && (swiperListeners = iSwiperListenerExtension.getSwiperListeners()) != null) {
                    Iterator<T> it = swiperListeners.iterator();
                    while (it.hasNext()) {
                        ((ISwiperSwitchListener) it.next()).onSwiperSwitch(tabIndex, swiperIndex);
                    }
                }
                if (SwiperPageExtension.this.getCurrentSubPage() == null || (pageContext = SwiperPageExtension.this.getPage().getPageContext()) == null) {
                    return;
                }
                pageContext.getTitleBar();
            }
        });
        PageModel pageModel = page.getPageParams().getPageModel();
        ITMSFirstPageExtension iTMSFirstPageExtension = (ITMSFirstPageExtension) page.getExtension(ITMSFirstPageExtension.class);
        boolean zIsFirstPage = iTMSFirstPageExtension == null ? false : iTMSFirstPageExtension.isFirstPage();
        int defaultIndex = pageModel.getDefaultIndex();
        if (zIsFirstPage && TMSConfigUtils.enableSwiperSubPageQuery()) {
            String instanceUrl = page.getInstance().getUrl();
            List<String> children = pageModel.getChildren();
            if (children != null) {
                Intrinsics.checkNotNullExpressionValue(instanceUrl, "instanceUrl");
                if (StringsKt__StringsKt.contains$default((CharSequence) instanceUrl, (CharSequence) "uniapp_sub_page", false, 2, (Object) null) && (iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends String>) ((List<? extends Object>) children), Uri.parse(instanceUrl).getQueryParameter("uniapp_sub_page"))) >= 0 && iIndexOf < children.size()) {
                    defaultIndex = iIndexOf;
                }
            }
        }
        tMSSwiperPageContainer.getMTmsSwiperView().setCurrentItem(defaultIndex);
        page.addLifeCycleListener(new ITMSPage.LifeCycleListener() { // from class: com.taobao.themis.container.app.page.swiper.SwiperPageExtension.3
            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onStart(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                ITMSPage.LifeCycleListener.DefaultImpls.onStart(this, page2);
                ITMSPage currentSubPage = SwiperPageExtension.this.getCurrentSubPage();
                if (currentSubPage != null) {
                    currentSubPage.onStart();
                }
                ITMSPage iTMSPage = SwiperPageExtension.this.mHeaderPage;
                if (iTMSPage == null) {
                    return;
                }
                iTMSPage.onStart();
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onStop(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                ITMSPage.LifeCycleListener.DefaultImpls.onStop(this, page2);
                ITMSPage currentSubPage = SwiperPageExtension.this.getCurrentSubPage();
                if (currentSubPage != null) {
                    currentSubPage.onStop();
                }
                ITMSPage iTMSPage = SwiperPageExtension.this.mHeaderPage;
                if (iTMSPage == null) {
                    return;
                }
                iTMSPage.onStop();
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onResume(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                ITMSPage currentSubPage = SwiperPageExtension.this.getCurrentSubPage();
                if (currentSubPage != null) {
                    currentSubPage.onResume();
                }
                ITMSPage iTMSPage = SwiperPageExtension.this.mHeaderPage;
                if (iTMSPage == null) {
                    return;
                }
                iTMSPage.onResume();
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onPause(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                ITMSPage currentSubPage = SwiperPageExtension.this.getCurrentSubPage();
                if (currentSubPage != null) {
                    currentSubPage.onPause();
                }
                ITMSPage iTMSPage = SwiperPageExtension.this.mHeaderPage;
                if (iTMSPage == null) {
                    return;
                }
                iTMSPage.onPause();
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onViewAppear(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                ITMSPage.LifeCycleListener.DefaultImpls.onViewAppear(this, page2);
                ITMSPage currentSubPage = SwiperPageExtension.this.getCurrentSubPage();
                if (currentSubPage != null) {
                    currentSubPage.onViewAppear();
                }
                ITMSPage iTMSPage = SwiperPageExtension.this.mHeaderPage;
                if (iTMSPage == null) {
                    return;
                }
                iTMSPage.onViewAppear();
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
            public void onViewDisappear(@NotNull ITMSPage page2) {
                Intrinsics.checkNotNullParameter(page2, "page");
                ITMSPage.LifeCycleListener.DefaultImpls.onViewDisappear(this, page2);
                ITMSPage currentSubPage = SwiperPageExtension.this.getCurrentSubPage();
                if (currentSubPage != null) {
                    currentSubPage.onViewDisappear();
                }
                ITMSPage iTMSPage = SwiperPageExtension.this.mHeaderPage;
                if (iTMSPage == null) {
                    return;
                }
                iTMSPage.onViewDisappear();
            }
        });
    }

    @NotNull
    public final ITMSPage getPage() {
        return this.page;
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        ISwiperPageExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage iTMSPage) {
        ISwiperPageExtension.DefaultImpls.onRegister(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.extension.page.swiper.ISwiperPageExtension
    public boolean slideTo(int swiperIndex) {
        if (swiperIndex < 0 || swiperIndex >= this.mSwiperAdapter.getCount()) {
            return false;
        }
        this.mSwiperContainer.getMTmsSwiperView().setCurrentItem(swiperIndex);
        return true;
    }

    @Override // com.taobao.themis.kernel.extension.page.swiper.ISwiperPageExtension
    public void setSwiperEnable(boolean enable) {
        this.mSwiperContainer.getMTmsSwiperView().setAcceptTouchEvent(enable);
    }

    @Override // com.taobao.themis.kernel.extension.page.swiper.ISwiperPageExtension
    public boolean addSwiperItem(int index, @NotNull String pageId) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        return this.mSwiperAdapter.addSwiperItem(index, pageId);
    }

    @Override // com.taobao.themis.kernel.extension.page.swiper.ISwiperPageExtension
    public boolean removeSwiperItem(int index) {
        return this.mSwiperAdapter.removeSwiperItem(index);
    }

    @Override // com.taobao.themis.kernel.extension.page.swiper.ISwiperPageExtension
    public boolean showSwiperHeader(@NotNull String headerPageId, double height) {
        String url;
        String id;
        ITMSFirstPageExtension iTMSFirstPageExtension;
        Intrinsics.checkNotNullParameter(headerPageId, "headerPageId");
        if (height <= 0.0d) {
            return false;
        }
        ITMSPage iTMSPage = this.mHeaderPage;
        if (iTMSPage != null) {
            iTMSPage.destroy();
        }
        PageModel pageModelFromPages = TMSInstanceExtKt.getPageModelFromPages(this.page.getInstance(), headerPageId);
        if (pageModelFromPages == null || (url = pageModelFromPages.getUrl()) == null || (id = pageModelFromPages.getId()) == null) {
            return false;
        }
        String targetUrlWithQueryPass = TMSUniAppUtils.INSTANCE.getTargetUrlWithQueryPass(url, pageModelFromPages.getQueryPass(), TMSUrlUtils.parseUrl(this.page.getInstance().getUrl()).getEncodedQuery());
        ITMSPageFactory pageFactory = this.page.getInstance().getPageFactory();
        JSONObject jSONObject = new JSONObject();
        Boolean bool = Boolean.TRUE;
        jSONObject.put("isTabItemPage", bool);
        jSONObject.put("isHeaderPage", bool);
        Unit unit = Unit.INSTANCE;
        ITMSPage iTMSPageCreatePageById = pageFactory.createPageById(id, null, targetUrlWithQueryPass, jSONObject);
        this.mHeaderPage = iTMSPageCreatePageById;
        if (iTMSPageCreatePageById == null) {
            return false;
        }
        if (TMSConfigUtils.enableSkipAPMReport() && (iTMSFirstPageExtension = (ITMSFirstPageExtension) iTMSPageCreatePageById.getExtension(ITMSFirstPageExtension.class)) != null) {
            iTMSFirstPageExtension.setFirstPage(false);
        }
        iTMSPageCreatePageById.registerExtension(new ParentPageExtension(iTMSPageCreatePageById, getPage()));
        ITabItemPageExtension iTabItemPageExtension = (ITabItemPageExtension) getPage().getExtension(ITabItemPageExtension.class);
        if (iTabItemPageExtension != null) {
            iTMSPageCreatePageById.registerExtension(iTabItemPageExtension);
        }
        iTMSPageCreatePageById.render();
        iTMSPageCreatePageById.bindContext(new PageContext() { // from class: com.taobao.themis.container.app.page.swiper.SwiperPageExtension$showSwiperHeader$2$2
            @Override // com.taobao.themis.kernel.container.context.PageContext
            @Nullable
            public Fragment getCurrentFragment() {
                return null;
            }

            @Override // com.taobao.themis.kernel.container.context.PageContext
            @Nullable
            /* JADX INFO: renamed from: getPageContainer */
            public IPageContainer getMPageContainer() {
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
            /* JADX INFO: renamed from: getCurrentActivity */
            public Activity get$activity() {
                return this.this$0.getPage().getInstance().getActivity();
            }
        });
        View view = iTMSPageCreatePageById.getView();
        if (view == null) {
            return true;
        }
        view.setBackgroundColor(0);
        this.mSwiperContainer.setHeaderView(view, TMSScreenUtils.dip2px(getPage().getInstance().getActivity(), (float) height));
        return true;
    }

    @Override // com.taobao.themis.kernel.extension.page.swiper.ISwiperPageExtension
    public boolean hideSwiperHeader() {
        View view;
        ITMSPage iTMSPage = this.mHeaderPage;
        if (iTMSPage == null || (view = iTMSPage.getView()) == null) {
            return false;
        }
        view.setVisibility(8);
        return true;
    }

    @Override // com.taobao.themis.kernel.extension.page.IVirtualPageExtension
    @Nullable
    public ITMSPage getCurrentSubPage() {
        return this.mSwiperAdapter.getCurrentPage();
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        if (this.mIsDestroyed) {
            return;
        }
        this.mIsDestroyed = true;
        ITMSPage iTMSPage = this.mHeaderPage;
        if (iTMSPage != null) {
            iTMSPage.destroy();
        }
        this.mSwiperAdapter.destroy();
        this.mSwiperContainer.getMTmsSwiperView().removeAllViews();
    }
}
