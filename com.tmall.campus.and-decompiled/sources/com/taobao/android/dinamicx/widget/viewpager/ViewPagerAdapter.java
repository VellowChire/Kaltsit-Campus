package com.taobao.android.dinamicx.widget.viewpager;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LruCache;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXLowMemoryComponentCallback;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DXSimpleRenderPipeline;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.util.IDXViewStateSavable;
import com.taobao.android.dinamicx.view.DXNativeFrameLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXViewPager;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class ViewPagerAdapter extends PagerAdapter implements DXLowMemoryComponentCallback.LowMemoryListener {
    protected List<DXWidgetNode> children;
    protected Context context;
    protected DXViewPager dxViewPager;
    protected ExistedPosition mExistedPositions;
    protected Set<Integer> mPageLimitKeepIndexes;
    protected int mPageLimitSize;
    protected DXSimpleRenderPipeline simpleRenderPipeline;
    protected LinkedHashMap<Integer, View> mViewSparseArray = new LinkedHashMap<>();
    protected LinkedHashMap<Integer, SparseArray<Parcelable>> mStates = new LinkedHashMap<>();
    private boolean fixVpNestError = DXConfigCenter.fixRefreshVpNestError();
    protected final LruCache<Integer, Integer> mLowMemoryKeepIndexes = new LruCache<>(DXConfigCenter.getViewPagerLowMemoryKeepSize());

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public ViewPagerAdapter(DXViewPager dXViewPager, List<DXWidgetNode> list, Context context) {
        this.dxViewPager = dXViewPager;
        this.children = list;
        this.simpleRenderPipeline = new DXSimpleRenderPipeline(dXViewPager.getDXRuntimeContext().getEngineContext(), 3, UUID.randomUUID().toString());
        this.context = context;
        reInitPageLimit();
        DinamicXEngine.registerLowMemoryListener(this);
    }

    public void setChildren(List<DXWidgetNode> list) {
        this.children = list;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<DXWidgetNode> list = this.children;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        DXRuntimeContext dXRuntimeContext;
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        if (obj instanceof ViewGroup) {
            saveViewState((View) obj, sparseArray);
        }
        this.mStates.put(Integer.valueOf(i), sparseArray);
        DXViewPager dXViewPager = this.dxViewPager;
        if (dXViewPager != null && this.fixVpNestError && (dXRuntimeContext = dXViewPager.getDXRuntimeContext()) != null && dXRuntimeContext.getRootView() != null && this.dxViewPager.getViewPager() != null && dXRuntimeContext.getRootView().getDxNestedScrollerViewMap() != null && this.dxViewPager.getViewPager().hashCode() == dXRuntimeContext.getVpHash()) {
            dXRuntimeContext.getRootView().getDxNestedScrollerViewMap().remove(Integer.valueOf(i));
        }
        viewGroup.removeView((View) obj);
        this.mViewSparseArray.remove(Integer.valueOf(i));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        if (this.children == null || this.simpleRenderPipeline == null) {
            return null;
        }
        DXNativeFrameLayout dXNativeFrameLayout = new DXNativeFrameLayout(this.context);
        onRenderView(i, dXNativeFrameLayout);
        try {
            addView(viewGroup, i, dXNativeFrameLayout);
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
        }
        SparseArray<Parcelable> sparseArray = this.mStates.get(Integer.valueOf(i));
        if (sparseArray != null) {
            restoreViewState(dXNativeFrameLayout, sparseArray);
        }
        return dXNativeFrameLayout;
    }

    public void addView(ViewGroup viewGroup, int i, View view) {
        if (i == viewGroup.getChildCount()) {
            viewGroup.addView(view, i, new ViewGroup.LayoutParams(-2, -2));
            return;
        }
        if (i < viewGroup.getChildCount()) {
            viewGroup.removeViewAt(i);
            viewGroup.addView(view, i, new ViewGroup.LayoutParams(-2, -2));
            return;
        }
        int childCount = i - viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            viewGroup.addView(new View(this.context), new ViewGroup.LayoutParams(-2, -2));
        }
        viewGroup.addView(view, i, new ViewGroup.LayoutParams(-2, -2));
    }

    public void notifyPager(DXViewPager dXViewPager) {
        this.dxViewPager = dXViewPager;
        getCount();
        reInitPageLimit();
        for (Map.Entry<Integer, View> entry : this.mViewSparseArray.entrySet()) {
            DXWidgetNode dXWidgetNode = this.children.get(entry.getKey().intValue());
            View value = entry.getValue();
            if (!(value instanceof ViewGroup) || ((ViewGroup) value).getChildCount() != 0) {
                DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXWidgetNode.getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
                int iMakeMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(this.dxViewPager.getMeasuredWidth(), 1073741824);
                int iMakeMeasureSpec2 = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(this.dxViewPager.getMeasuredHeight(), 1073741824);
                if (dXWidgetNode instanceof DXTemplateWidgetNode) {
                    dXWidgetNode.setLayoutWidth(-1);
                    dXWidgetNode.setLayoutHeight(-1);
                }
                this.simpleRenderPipeline.renderWidgetNode(dXWidgetNode, null, value, dXRuntimeContextCloneWithWidgetNode, 2, 9, iMakeMeasureSpec, iMakeMeasureSpec2, entry.getKey().intValue());
            }
        }
    }

    public View getCurrentView(int i) {
        return this.mViewSparseArray.get(Integer.valueOf(i));
    }

    public boolean isReachMaxPage() {
        return isEnablePageSizeLimit() && this.mExistedPositions.size() + this.mPageLimitKeepIndexes.size() == this.mPageLimitSize;
    }

    public void onRenderView(int i, View view) {
        if (isReachMaxPage()) {
            DXLog.m78477e("DXViewPageLimit", "instantiateItem maxPage at " + i + "; renderEmptyView");
            this.mViewSparseArray.put(Integer.valueOf(i), view);
            return;
        }
        renderItemView(i, view);
        afterRenderItemView(i);
    }

    public void renderItemView(int i, View view) {
        DXWidgetNode dXWidgetNode = this.children.get(i);
        DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXWidgetNode.getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
        DXError dXError = new DXError(dXRuntimeContextCloneWithWidgetNode.getBizType());
        dXError.dxTemplateItem = dXRuntimeContextCloneWithWidgetNode.getDxTemplateItem();
        dXRuntimeContextCloneWithWidgetNode.setDxError(dXError);
        int iMakeMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(this.dxViewPager.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(this.dxViewPager.getMeasuredHeight(), 1073741824);
        if (dXWidgetNode instanceof DXTemplateWidgetNode) {
            dXWidgetNode.setLayoutWidth(-1);
            dXWidgetNode.setLayoutHeight(-1);
        }
        this.simpleRenderPipeline.renderWidgetNode(dXWidgetNode, null, view, dXRuntimeContextCloneWithWidgetNode, 2, 9, iMakeMeasureSpec, iMakeMeasureSpec2, i);
        this.mViewSparseArray.put(Integer.valueOf(i), view);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
        renderItemViewIfEmpty(viewGroup, i);
        this.mLowMemoryKeepIndexes.put(Integer.valueOf(i), Integer.valueOf(i));
    }

    public void afterRenderItemView(int i) {
        if (!isEnablePageSizeLimit() || this.mPageLimitKeepIndexes.contains(Integer.valueOf(i))) {
            return;
        }
        this.mExistedPositions.put(Integer.valueOf(i), Integer.valueOf(i));
    }

    public void renderItemViewIfEmpty(@NonNull ViewGroup viewGroup, int i) {
        if (i < 0 || i >= getCount() || this.mPageLimitKeepIndexes.contains(Integer.valueOf(i))) {
            return;
        }
        View currentView = getCurrentView(i);
        if ((currentView instanceof ViewGroup) && ((ViewGroup) currentView).getChildCount() == 0) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXViewPageLimit", "renderItemViewIfEmpty at " + i);
            }
            View currentView2 = getCurrentView(i);
            renderItemView(i, currentView2);
            SparseArray<Parcelable> sparseArray = this.mStates.get(Integer.valueOf(i));
            if (sparseArray != null) {
                restoreViewState(currentView2, sparseArray);
            }
        }
        if (isEnablePageSizeLimit()) {
            putExistedPosWithPageLimit(viewGroup, i);
        }
    }

    public void putExistedPosWithPageLimit(@NonNull ViewGroup viewGroup, int i) {
        ExistedPosition existedPosition = this.mExistedPositions;
        existedPosition.mContainer = viewGroup;
        existedPosition.put(Integer.valueOf(i), Integer.valueOf(i));
        this.mExistedPositions.mContainer = null;
    }

    public void onViewRemovedByPageLimit(@Nullable ViewGroup viewGroup, @Nullable Integer num) {
        ViewPager viewPager;
        DXViewPager dXViewPager = this.dxViewPager;
        if (dXViewPager == null || (viewPager = dXViewPager.getViewPager()) == null || num == null || viewGroup == null || num.intValue() == viewPager.getCurrentItem()) {
            return;
        }
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXViewPageLimit", "renderItemViewIfEmpty maxPage previous " + num);
        }
        View childAt = viewGroup.getChildAt(num.intValue());
        if (childAt instanceof ViewGroup) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            saveViewState(childAt, sparseArray);
            this.mStates.put(num, sparseArray);
            DXUtils.setTagWidgetNodeOnView(childAt, null);
            ((ViewGroup) childAt).removeAllViews();
        }
    }

    public void reInitPageLimit() {
        DXViewPager dXViewPager = this.dxViewPager;
        if (dXViewPager == null) {
            this.mPageLimitKeepIndexes = new HashSet();
            this.mPageLimitSize = Integer.MAX_VALUE;
            this.mExistedPositions = new ExistedPosition(Integer.MAX_VALUE);
            return;
        }
        if (dXViewPager.getPageLimitKeepIndexes() != null) {
            this.mPageLimitKeepIndexes = new HashSet(this.dxViewPager.getPageLimitKeepIndexes());
        } else {
            this.mPageLimitKeepIndexes = new HashSet();
        }
        if (this.mPageLimitSize != this.dxViewPager.getPageLimitSize() || this.mExistedPositions == null) {
            int pageLimitSize = this.dxViewPager.getPageLimitSize();
            this.mPageLimitSize = pageLimitSize;
            int size = pageLimitSize - this.mPageLimitKeepIndexes.size();
            if (size <= 0) {
                size = this.mPageLimitSize;
            }
            ExistedPosition existedPosition = this.mExistedPositions;
            if (existedPosition == null) {
                this.mExistedPositions = new ExistedPosition(size);
                return;
            }
            existedPosition.mContainer = this.dxViewPager.getViewPager();
            this.mExistedPositions.resize(size);
            this.mExistedPositions.mContainer = null;
        }
    }

    public boolean isEnablePageSizeLimit() {
        return this.mPageLimitSize < getCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void saveViewState(@NonNull View view, @NonNull SparseArray<Parcelable> sparseArray) {
        if (view instanceof IDXViewStateSavable) {
            DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(view);
            if (nodeFromTagWidgetNodeOnView instanceof DXWidgetNode) {
                sparseArray.put(nodeFromTagWidgetNodeOnView.getAutoId(), ((IDXViewStateSavable) view).onSaveInstanceState());
                return;
            }
            return;
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            saveViewState(viewGroup.getChildAt(i), sparseArray);
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void restoreViewState(@NonNull View view, @NonNull SparseArray<Parcelable> sparseArray) {
        if (view instanceof IDXViewStateSavable) {
            DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(view);
            if (nodeFromTagWidgetNodeOnView instanceof DXWidgetNode) {
                ((IDXViewStateSavable) view).onRestoreInstanceState(sparseArray.get(nodeFromTagWidgetNodeOnView.getAutoId()));
                return;
            }
            return;
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return;
            }
            restoreViewState(viewGroup.getChildAt(i), sparseArray);
            i++;
        }
    }

    public class ExistedPosition extends LruCache<Integer, Integer> {
        ViewGroup mContainer;

        public ExistedPosition(int i) {
            super(i);
        }

        @Override // androidx.collection.LruCache
        public void entryRemoved(boolean z, Integer num, Integer num2, Integer num3) {
            ViewGroup viewGroup;
            if (!z || (viewGroup = this.mContainer) == null) {
                return;
            }
            ViewPagerAdapter.this.onViewRemovedByPageLimit(viewGroup, num);
        }
    }

    @Override // com.taobao.android.dinamicx.DXLowMemoryComponentCallback.LowMemoryListener
    public void onLowMemory() {
        ViewPager viewPager;
        DXViewPager dXViewPager = this.dxViewPager;
        if (dXViewPager == null || (viewPager = dXViewPager.getViewPager()) == null) {
            return;
        }
        for (int i = 0; i < getCount(); i++) {
            if (this.mLowMemoryKeepIndexes.get(Integer.valueOf(i)) == null && i != viewPager.getCurrentItem()) {
                onViewRemovedByPageLimit(viewPager, Integer.valueOf(i));
                this.mExistedPositions.remove(Integer.valueOf(i));
            }
        }
    }

    @Override // com.taobao.android.dinamicx.DXLowMemoryComponentCallback.LowMemoryListener
    @Nullable
    public String getMemoryInfo() {
        if (!DinamicXEngine.isDebug()) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < getCount(); i3++) {
            View currentView = getCurrentView(i3);
            if (currentView instanceof ViewGroup) {
                if (((ViewGroup) currentView).getChildCount() == 0) {
                    i2++;
                } else {
                    i++;
                }
            }
        }
        return "ViewPager itemViewSize: " + i + "; emptyViewSize: " + i2;
    }
}
