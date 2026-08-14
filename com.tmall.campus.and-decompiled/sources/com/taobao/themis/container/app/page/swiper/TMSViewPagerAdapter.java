package com.taobao.themis.container.app.page.swiper;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.fastjson.JSONObject;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.container.app.page.TMSSwiperItemPageContainer;
import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.PageModel;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import com.taobao.themis.kernel.extension.instance.IPreRenderPoolExtension;
import com.taobao.themis.kernel.extension.page.IMainDocumentExtension;
import com.taobao.themis.kernel.extension.page.ITMSFirstPageExtension;
import com.taobao.themis.kernel.extension.page.ParentPageExtension;
import com.taobao.themis.kernel.extension.page.swiper.ISwiperSwitchListener;
import com.taobao.themis.kernel.extension.page.tab.ITabItemPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.ITMSPageFactory;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import com.taobao.themis.utils.TMSUrlUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSViewPagerAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001,B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000fJ\u0018\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003H\u0002J\u0006\u0010\u001c\u001a\u00020\u0017J$\u0010\u001d\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010#\u001a\u00020\fH\u0016J\b\u0010$\u001a\u0004\u0018\u00010\u0003J\u0012\u0010%\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u001a\u0010&\u001a\u00020\"2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\fH\u0016J\u001c\u0010'\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u000e\u0010*\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\fJ\u0010\u0010+\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\fH\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/swiper/TMSViewPagerAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "mSwiperPage", "Lcom/taobao/themis/kernel/page/ITMSPage;", "swiperAbility", "Lcom/taobao/themis/container/app/page/swiper/SwiperAbility;", "(Lcom/taobao/themis/kernel/page/ITMSPage;Lcom/taobao/themis/container/app/page/swiper/SwiperAbility;)V", "mCurrentSelectedItem", "Lcom/taobao/themis/container/app/page/swiper/TMSViewPagerAdapter$ViewPagerItemData;", "mFirstSwiperItemRendered", "", "mSelectedIndex", "", "mSwiperSwitchListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/taobao/themis/kernel/extension/page/swiper/ISwiperSwitchListener;", "mViewPagerItems", "", "addSwiperItem", "index", "pageId", "", "addSwiperSwitchListener", "", "listener", "copyDocumentLoadInfo", "from", "to", "destroy", "destroyItem", "container", "Landroid/view/ViewGroup;", "position", AtomString.ATOM_object, "", "getCount", "getCurrentPage", "getItemPosition", "instantiateItem", "isViewFromObject", "view", "Landroid/view/View;", "removeSwiperItem", "renderSubPage", "ViewPagerItemData", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSViewPagerAdapter extends PagerAdapter {

    @Nullable
    public ViewPagerItemData mCurrentSelectedItem;
    public boolean mFirstSwiperItemRendered;
    public int mSelectedIndex;

    @NotNull
    public final ITMSPage mSwiperPage;

    @NotNull
    public CopyOnWriteArrayList<ISwiperSwitchListener> mSwiperSwitchListeners;

    @NotNull
    public List<ViewPagerItemData> mViewPagerItems;

    @NotNull
    public final SwiperAbility swiperAbility;

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@Nullable ViewGroup container, int position, @Nullable Object object) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@Nullable Object object) {
        return -2;
    }

    public TMSViewPagerAdapter(@NotNull ITMSPage mSwiperPage, @NotNull SwiperAbility swiperAbility) {
        Intrinsics.checkNotNullParameter(mSwiperPage, "mSwiperPage");
        Intrinsics.checkNotNullParameter(swiperAbility, "swiperAbility");
        this.mSwiperPage = mSwiperPage;
        this.swiperAbility = swiperAbility;
        this.mSwiperSwitchListeners = new CopyOnWriteArrayList<>();
        PageModel pageModel = mSwiperPage.getPageParams().getPageModel();
        List<String> children = pageModel.getChildren();
        if (!pageModel.isSwiperModel()) {
            TMSLogger.m78603e("TMSViewPagerAdapter", "pageModel is not swiper");
            this.mViewPagerItems = new ArrayList(0);
        } else {
            Intrinsics.checkNotNull(children);
            this.mViewPagerItems = new ArrayList(children.size());
            List<String> children2 = pageModel.getChildren();
            if (children2 != null) {
                Iterator<T> it = children2.iterator();
                while (it.hasNext()) {
                    this.mViewPagerItems.add(new ViewPagerItemData(null, null, (String) it.next()));
                }
            }
            this.mCurrentSelectedItem = this.mViewPagerItems.get(this.mSelectedIndex);
        }
        double doubleConfig = TMSConfigUtils.getDoubleConfig("themis_common_config", "renderNextPageThreshold", 0.5d);
        if (TMSConfigUtils.getBooleanConfigLocal("themis_common_config", "enableSwiperThreshold", Boolean.FALSE)) {
            this.swiperAbility.addOnPageChangeListener(new ThresholdPageListener((float) doubleConfig) { // from class: com.taobao.themis.container.app.page.swiper.TMSViewPagerAdapter.2
                @Override // com.taobao.themis.container.app.page.swiper.ThresholdPageListener
                public void onPageScrollThreshold(int position) {
                    TMSViewPagerAdapter.this.renderSubPage(position);
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int position) {
                    if (TMSConfigUtils.enableFixSwiperLifecycle()) {
                        ViewPagerItemData viewPagerItemData = (position < 0 || position >= TMSViewPagerAdapter.this.mViewPagerItems.size()) ? null : (ViewPagerItemData) TMSViewPagerAdapter.this.mViewPagerItems.get(position);
                        if (!Intrinsics.areEqual(TMSViewPagerAdapter.this.mCurrentSelectedItem, viewPagerItemData)) {
                            TMSViewPagerAdapter.this.mCurrentSelectedItem = viewPagerItemData;
                        } else {
                            TMSLogger.m78606i("TMSViewPagerAdapter", Intrinsics.stringPlus("onPageSelected: currentSelectedItem is the same as targetItem, position: ", Integer.valueOf(position)));
                            return;
                        }
                    }
                    ITabItemPageExtension iTabItemPageExtension = (ITabItemPageExtension) TMSViewPagerAdapter.this.mSwiperPage.getExtension(ITabItemPageExtension.class);
                    int tabItemIndex = iTabItemPageExtension == null ? 0 : iTabItemPageExtension.getTabItemIndex();
                    TMSLogger.m78606i("TMSViewPagerAdapter", "onPageSelected with tabIndex=" + tabItemIndex + ", swiperIndex=" + position);
                    ITMSPage page = ((ViewPagerItemData) TMSViewPagerAdapter.this.mViewPagerItems.get(TMSViewPagerAdapter.this.mSelectedIndex)).getPage();
                    if (page != null) {
                        page.onViewDisappear();
                    }
                    TMSViewPagerAdapter.this.renderSubPage(position);
                    ITMSPage page2 = ((ViewPagerItemData) TMSViewPagerAdapter.this.mViewPagerItems.get(position)).getPage();
                    if (page2 != null) {
                        page2.onViewAppear();
                    }
                    TMSViewPagerAdapter.this.mSelectedIndex = position;
                    Iterator it2 = TMSViewPagerAdapter.this.mSwiperSwitchListeners.iterator();
                    while (it2.hasNext()) {
                        ((ISwiperSwitchListener) it2.next()).onSwiperSwitch(tabItemIndex, position);
                    }
                }
            });
        } else {
            this.swiperAbility.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.taobao.themis.container.app.page.swiper.TMSViewPagerAdapter.3
                public int mCurrentState;

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                    if (this.mCurrentState == 1) {
                        if (positionOffset > 0.5f) {
                            TMSViewPagerAdapter.this.renderSubPage(position + 1);
                        } else {
                            TMSViewPagerAdapter.this.renderSubPage(position);
                        }
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int position) {
                    if (TMSConfigUtils.enableFixSwiperLifecycle()) {
                        ViewPagerItemData viewPagerItemData = (position < 0 || position >= TMSViewPagerAdapter.this.mViewPagerItems.size()) ? null : (ViewPagerItemData) TMSViewPagerAdapter.this.mViewPagerItems.get(position);
                        if (!Intrinsics.areEqual(TMSViewPagerAdapter.this.mCurrentSelectedItem, viewPagerItemData)) {
                            TMSViewPagerAdapter.this.mCurrentSelectedItem = viewPagerItemData;
                        } else {
                            TMSLogger.m78606i("TMSViewPagerAdapter", Intrinsics.stringPlus("onPageSelected: currentSelectedItem is the same as targetItem, position: ", Integer.valueOf(position)));
                            return;
                        }
                    }
                    ITabItemPageExtension iTabItemPageExtension = (ITabItemPageExtension) TMSViewPagerAdapter.this.mSwiperPage.getExtension(ITabItemPageExtension.class);
                    int tabItemIndex = iTabItemPageExtension == null ? 0 : iTabItemPageExtension.getTabItemIndex();
                    TMSLogger.m78606i("TMSViewPagerAdapter", "onPageSelected with tabIndex=" + tabItemIndex + ", swiperIndex=" + position);
                    ITMSPage page = ((ViewPagerItemData) TMSViewPagerAdapter.this.mViewPagerItems.get(TMSViewPagerAdapter.this.mSelectedIndex)).getPage();
                    if (page != null) {
                        page.onViewDisappear();
                    }
                    TMSViewPagerAdapter.this.renderSubPage(position);
                    ITMSPage page2 = ((ViewPagerItemData) TMSViewPagerAdapter.this.mViewPagerItems.get(position)).getPage();
                    if (page2 != null) {
                        page2.onViewAppear();
                    }
                    TMSViewPagerAdapter.this.mSelectedIndex = position;
                    Iterator it2 = TMSViewPagerAdapter.this.mSwiperSwitchListeners.iterator();
                    while (it2.hasNext()) {
                        ((ISwiperSwitchListener) it2.next()).onSwiperSwitch(tabItemIndex, position);
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int state) {
                    this.mCurrentState = state;
                }
            });
        }
    }

    /* JADX INFO: compiled from: TMSViewPagerAdapter.kt */
    @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0004\"\u0004\b\u001d\u0010\u001e¨\u0006!"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/swiper/TMSViewPagerAdapter$ViewPagerItemData;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/taobao/themis/kernel/page/ITMSPage;", UTDataCollectorNodeColumn.PAGE, "Lcom/taobao/themis/kernel/page/ITMSPage;", "getPage", "()Lcom/taobao/themis/kernel/page/ITMSPage;", "setPage", "(Lcom/taobao/themis/kernel/page/ITMSPage;)V", "Landroid/widget/FrameLayout;", "containerView", "Landroid/widget/FrameLayout;", "getContainerView", "()Landroid/widget/FrameLayout;", "setContainerView", "(Landroid/widget/FrameLayout;)V", "pageId", "Ljava/lang/String;", "getPageId", "setPageId", "(Ljava/lang/String;)V", "<init>", "(Lcom/taobao/themis/kernel/page/ITMSPage;Landroid/widget/FrameLayout;Ljava/lang/String;)V", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
    public static final /* data */ class ViewPagerItemData {

        @Nullable
        public FrameLayout containerView;

        @Nullable
        public ITMSPage page;

        @Nullable
        public String pageId;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewPagerItemData)) {
                return false;
            }
            ViewPagerItemData viewPagerItemData = (ViewPagerItemData) other;
            return Intrinsics.areEqual(this.page, viewPagerItemData.page) && Intrinsics.areEqual(this.containerView, viewPagerItemData.containerView) && Intrinsics.areEqual(this.pageId, viewPagerItemData.pageId);
        }

        public int hashCode() {
            ITMSPage iTMSPage = this.page;
            int iHashCode = (iTMSPage == null ? 0 : iTMSPage.hashCode()) * 31;
            FrameLayout frameLayout = this.containerView;
            int iHashCode2 = (iHashCode + (frameLayout == null ? 0 : frameLayout.hashCode())) * 31;
            String str = this.pageId;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ViewPagerItemData(page=" + this.page + ", containerView=" + this.containerView + ", pageId=" + ((Object) this.pageId) + DinamicTokenizer.TokenRPR;
        }

        public ViewPagerItemData(@Nullable ITMSPage iTMSPage, @Nullable FrameLayout frameLayout, @Nullable String str) {
            this.page = iTMSPage;
            this.containerView = frameLayout;
            this.pageId = str;
        }

        @Nullable
        public final ITMSPage getPage() {
            return this.page;
        }

        public final void setPage(@Nullable ITMSPage iTMSPage) {
            this.page = iTMSPage;
        }

        @Nullable
        public final FrameLayout getContainerView() {
            return this.containerView;
        }

        public final void setContainerView(@Nullable FrameLayout frameLayout) {
            this.containerView = frameLayout;
        }

        @Nullable
        public final String getPageId() {
            return this.pageId;
        }
    }

    @Nullable
    public final ITMSPage getCurrentPage() {
        return this.mViewPagerItems.get(this.mSelectedIndex).getPage();
    }

    public final void destroy() {
        Iterator<T> it = this.mViewPagerItems.iterator();
        while (it.hasNext()) {
            ITMSPage page = ((ViewPagerItemData) it.next()).getPage();
            if (page != null) {
                page.destroy();
            }
        }
    }

    public final void addSwiperSwitchListener(@NotNull ISwiperSwitchListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mSwiperSwitchListeners.add(listener);
    }

    public final boolean addSwiperItem(int index, @NotNull String pageId) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        boolean z = false;
        if (index >= -1 && index <= this.mViewPagerItems.size()) {
            int size = index == -1 ? this.mViewPagerItems.size() : index;
            PageModel pageModelFromPages = TMSInstanceExtKt.getPageModelFromPages(this.mSwiperPage.getInstance(), pageId);
            if (pageModelFromPages == null) {
                return false;
            }
            this.mViewPagerItems.add(size, new ViewPagerItemData(null, null, pageId));
            int i = this.mSelectedIndex;
            z = true;
            if (i >= size) {
                this.mSelectedIndex = i + 1;
            }
            notifyDataSetChanged();
            int i2 = this.mSelectedIndex;
            if (i2 >= size) {
                this.swiperAbility.setCurrentItem(i2 + 1);
            }
            TMSLogger.m78606i("TMSViewPagerAdapter", "addSwiperItem with index=" + index + ", url=" + ((Object) pageModelFromPages.getUrl()) + " and id=" + ((Object) pageModelFromPages.getId()));
        }
        return z;
    }

    public final boolean removeSwiperItem(int index) {
        if (index < 0 || index >= this.mViewPagerItems.size() || index == this.mSelectedIndex || this.mViewPagerItems.size() == 1) {
            return false;
        }
        TMSLogger.m78606i("TMSViewPagerAdapter", Intrinsics.stringPlus("removeSwiperItem with index=", Integer.valueOf(index)));
        int i = this.mSelectedIndex;
        if (i > index) {
            this.swiperAbility.setCurrentItem(i - 1);
        }
        ITMSPage page = this.mViewPagerItems.remove(index).getPage();
        if (page != null) {
            page.destroy();
        }
        notifyDataSetChanged();
        return true;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.mViewPagerItems.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@Nullable View view, @Nullable Object object) {
        return Intrinsics.areEqual(view, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@Nullable ViewGroup container, int position) {
        ViewPagerItemData viewPagerItemData = this.mViewPagerItems.get(position);
        FrameLayout containerView = viewPagerItemData.getContainerView();
        if (containerView == null) {
            containerView = new FrameLayout(this.mSwiperPage.getInstance().getActivity());
            viewPagerItemData.setContainerView(containerView);
            if (position == this.mSelectedIndex) {
                renderSubPage(position);
            }
        }
        ViewParent parent = containerView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(containerView);
        }
        if (container != null) {
            container.addView(containerView);
        }
        return containerView;
    }

    public final void copyDocumentLoadInfo(ITMSPage from, ITMSPage to) {
        IMainDocumentExtension iMainDocumentExtension;
        IMainDocumentExtension iMainDocumentExtension2 = (IMainDocumentExtension) from.getExtension(IMainDocumentExtension.class);
        if (iMainDocumentExtension2 == null) {
            return;
        }
        if (!TMSConfigUtils.enableFixUniAppDocumentNotHit() && (iMainDocumentExtension = (IMainDocumentExtension) to.getExtension(IMainDocumentExtension.class)) != null) {
            to.unregisterExtension(iMainDocumentExtension);
        }
        to.registerExtension(iMainDocumentExtension2);
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [T, com.taobao.themis.container.app.page.TMSSwiperItemPageContainer] */
    public final void renderSubPage(int position) {
        FrameLayout containerView;
        String id;
        boolean z;
        Object obj;
        String targetUrlWithQueryPass;
        ITMSPage andRemovePreRenderSubPage;
        ITMSFirstPageExtension iTMSFirstPageExtension;
        if (position < 0 || position >= this.mViewPagerItems.size()) {
            return;
        }
        ViewPagerItemData viewPagerItemData = this.mViewPagerItems.get(position);
        if (viewPagerItemData.getPage() == null && (containerView = viewPagerItemData.getContainerView()) != null) {
            String pageId = viewPagerItemData.getPageId();
            PageModel pageModelFromPages = pageId == null ? null : TMSInstanceExtKt.getPageModelFromPages(this.mSwiperPage.getInstance(), pageId);
            if (pageModelFromPages == null) {
                this.mSwiperPage.getInstance().showErrorView(TMSError.TMS_ERR_CAN_NOT_CREATE_PAGE);
                return;
            }
            String url = pageModelFromPages.getUrl();
            if (url == null || (id = pageModelFromPages.getId()) == null) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("renderSubPage with index=");
            sb.append(position);
            sb.append(", url=");
            sb.append(url);
            sb.append(", firstPage=");
            sb.append(!this.mFirstSwiperItemRendered);
            sb.append(" and id=");
            sb.append(id);
            TMSLogger.m78606i("TMSViewPagerAdapter", sb.toString());
            boolean z2 = !this.mFirstSwiperItemRendered;
            ITMSFirstPageExtension iTMSFirstPageExtension2 = (ITMSFirstPageExtension) this.mSwiperPage.getExtension(ITMSFirstPageExtension.class);
            boolean z3 = iTMSFirstPageExtension2 != null && iTMSFirstPageExtension2.isFirstPage() && z2;
            boolean isHomePage = this.mSwiperPage.getPageParams().getIsHomePage();
            this.mFirstSwiperItemRendered = true;
            if (z3) {
                z = z3;
                targetUrlWithQueryPass = TMSUniAppUtils.completeQueries$default(url, TMSUrlUtils.parseUrl(this.mSwiperPage.getInstance().getUrl()).getEncodedQuery(), null, null, 12, null);
                obj = ITMSFirstPageExtension.class;
            } else {
                z = z3;
                obj = ITMSFirstPageExtension.class;
                targetUrlWithQueryPass = TMSUniAppUtils.INSTANCE.getTargetUrlWithQueryPass(url, pageModelFromPages.getQueryPass(), TMSUrlUtils.parseUrl(this.mSwiperPage.getInstance().getUrl()).getEncodedQuery());
            }
            if (targetUrlWithQueryPass == null) {
                return;
            }
            TMSLogger.m78606i("TMSViewPagerAdapter", "renderSubPage with index=" + position + ", targetUrl=" + targetUrlWithQueryPass + " and id=" + id);
            IPreRenderPoolExtension iPreRenderPoolExtension = (IPreRenderPoolExtension) this.mSwiperPage.getInstance().getExtension(IPreRenderPoolExtension.class);
            if (iPreRenderPoolExtension == null || (andRemovePreRenderSubPage = iPreRenderPoolExtension.getAndRemovePreRenderSubPage(targetUrlWithQueryPass)) == null) {
                andRemovePreRenderSubPage = null;
            } else {
                andRemovePreRenderSubPage.getPageParams().getExtraParams().put("isTabItemPage", Boolean.TRUE);
                if (TMSConfigUtils.enableAddUniAppPoints()) {
                    andRemovePreRenderSubPage.getPageParams().getExtraParams().put("isHomePage", Boolean.valueOf(isHomePage));
                }
            }
            if (andRemovePreRenderSubPage == null) {
                ITMSPageFactory pageFactory = this.mSwiperPage.getInstance().getPageFactory();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isTabItemPage", Boolean.TRUE);
                if (TMSConfigUtils.enableAddUniAppPoints()) {
                    jSONObject.put("isHomePage", Boolean.valueOf(isHomePage));
                }
                Unit unit = Unit.INSTANCE;
                andRemovePreRenderSubPage = pageFactory.createPageById(id, null, targetUrlWithQueryPass, jSONObject);
            }
            if (andRemovePreRenderSubPage == null) {
                TMSLogger.m78603e("TMSViewPagerAdapter", "childPage with id=" + id + " is null");
                return;
            }
            ITabItemPageExtension iTabItemPageExtension = (ITabItemPageExtension) this.mSwiperPage.getExtension(ITabItemPageExtension.class);
            if (iTabItemPageExtension != null) {
                andRemovePreRenderSubPage.registerExtension(iTabItemPageExtension);
            }
            boolean z4 = z;
            if (z4 && TMSConfigUtils.fixSwiperDocumentPreload()) {
                copyDocumentLoadInfo(this.mSwiperPage, andRemovePreRenderSubPage);
            }
            andRemovePreRenderSubPage.registerExtension(new ParentPageExtension(andRemovePreRenderSubPage, this.mSwiperPage));
            if (TMSConfigUtils.enableSkipAPMReport() && (iTMSFirstPageExtension = (ITMSFirstPageExtension) andRemovePreRenderSubPage.getExtension(obj)) != null) {
                iTMSFirstPageExtension.setFirstPage(z4);
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            View view = andRemovePreRenderSubPage.getView();
            if (TMSConfigUtils.enableShowError()) {
                ITMSPage iTMSPage = this.mSwiperPage;
                Activity activity = iTMSPage.getInstance().getActivity();
                Intrinsics.checkNotNullExpressionValue(activity, "mSwiperPage.getInstance().activity");
                ?? tMSSwiperItemPageContainer = new TMSSwiperItemPageContainer(iTMSPage, activity, andRemovePreRenderSubPage);
                objectRef.element = tMSSwiperItemPageContainer;
                view = tMSSwiperItemPageContainer.getView();
            }
            andRemovePreRenderSubPage.bindContext(new PageContext() { // from class: com.taobao.themis.container.app.page.swiper.TMSViewPagerAdapter.renderSubPage.2
                @Override // com.taobao.themis.kernel.container.context.PageContext
                @Nullable
                /* JADX INFO: renamed from: getCurrentActivity */
                public Activity get$activity() {
                    return TMSViewPagerAdapter.this.mSwiperPage.getInstance().getActivity();
                }

                @Override // com.taobao.themis.kernel.container.context.PageContext
                @Nullable
                public Fragment getCurrentFragment() {
                    PageContext pageContext;
                    if (!TMSViewPagerAdapter.this.mSwiperPage.getInstance().getStartParams().isFragmentContainer() || (pageContext = TMSViewPagerAdapter.this.mSwiperPage.getPageContext()) == null) {
                        return null;
                    }
                    return pageContext.getCurrentFragment();
                }

                @Override // com.taobao.themis.kernel.container.context.PageContext
                @Nullable
                /* JADX INFO: renamed from: getPageContainer */
                public IPageContainer getMPageContainer() {
                    if (!TMSConfigUtils.enableShowError()) {
                        PageContext pageContext = TMSViewPagerAdapter.this.mSwiperPage.getPageContext();
                        if (pageContext == null) {
                            return null;
                        }
                        return pageContext.getMPageContainer();
                    }
                    return objectRef.element;
                }

                @Override // com.taobao.themis.kernel.container.context.PageContext
                @Nullable
                public ITitleBar getTitleBar() {
                    if (!TMSConfigUtils.enableShowError()) {
                        PageContext pageContext = TMSViewPagerAdapter.this.mSwiperPage.getPageContext();
                        if (pageContext != null) {
                            pageContext.getTitleBar();
                        }
                        return null;
                    }
                    TMSSwiperItemPageContainer tMSSwiperItemPageContainer2 = objectRef.element;
                    if (tMSSwiperItemPageContainer2 != null) {
                        tMSSwiperItemPageContainer2.getTitleBar();
                    }
                    return null;
                }
            });
            andRemovePreRenderSubPage.render();
            if (z2) {
                andRemovePreRenderSubPage.onStart();
                andRemovePreRenderSubPage.onResume();
                PageContext pageContext = this.mSwiperPage.getPageContext();
                if (pageContext != null) {
                    pageContext.getTitleBar();
                }
            }
            containerView.removeAllViews();
            containerView.addView(view, new FrameLayout.LayoutParams(-1, -1));
            viewPagerItemData.setPage(andRemovePreRenderSubPage);
        }
    }
}
