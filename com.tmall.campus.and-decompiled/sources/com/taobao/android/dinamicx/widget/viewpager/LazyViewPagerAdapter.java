package com.taobao.android.dinamicx.widget.viewpager;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.view.DXNativeFrameLayout;
import com.taobao.android.dinamicx.widget.DXViewPager;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class LazyViewPagerAdapter extends ViewPagerAdapter {
    protected SparseArray<View> mLazyItems;

    @Override // com.taobao.android.dinamicx.widget.viewpager.ViewPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public LazyViewPagerAdapter(DXViewPager dXViewPager, List<DXWidgetNode> list, Context context) {
        super(dXViewPager, list, context);
        this.mLazyItems = new SparseArray<>();
    }

    @Override // com.taobao.android.dinamicx.widget.viewpager.ViewPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View viewPreCreateView = preCreateView(i);
        this.mLazyItems.put(i, viewPreCreateView);
        return viewPreCreateView;
    }

    @Override // com.taobao.android.dinamicx.widget.viewpager.ViewPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        super.destroyItem(viewGroup, i, obj);
    }

    private String makeTag(int i) {
        return "LazyViewPagerAdapter:" + i;
    }

    public View renderView(ViewGroup viewGroup, int i) {
        View viewFindViewWithTag = viewGroup.findViewWithTag(makeTag(i));
        if (viewFindViewWithTag == null) {
            viewFindViewWithTag = this.mLazyItems.get(i);
            renderItemView(i, viewFindViewWithTag);
            try {
                addView(viewGroup, i, viewFindViewWithTag);
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
            }
            viewFindViewWithTag.setTag(makeTag(i));
            this.mLazyItems.remove(i);
            SparseArray<Parcelable> sparseArray = this.mStates.get(Integer.valueOf(i));
            if (sparseArray != null) {
                restoreViewState(viewFindViewWithTag, sparseArray);
            }
        }
        return viewFindViewWithTag;
    }

    public boolean isLazyItem(int i) {
        return this.mLazyItems.get(i) != null;
    }

    public View preCreateView(int i) {
        List<DXWidgetNode> list = this.children;
        if (list == null || this.simpleRenderPipeline == null) {
            return null;
        }
        DXWidgetNode dXWidgetNode = list.get(i);
        DXNativeFrameLayout dXNativeFrameLayout = new DXNativeFrameLayout(this.context);
        DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXWidgetNode.getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
        DXError dXError = new DXError(dXRuntimeContextCloneWithWidgetNode.getBizType());
        dXError.dxTemplateItem = dXRuntimeContextCloneWithWidgetNode.getDxTemplateItem();
        dXRuntimeContextCloneWithWidgetNode.setDxError(dXError);
        return dXNativeFrameLayout;
    }

    @Override // com.taobao.android.dinamicx.widget.viewpager.ViewPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
        renderView(viewGroup, i);
        super.setPrimaryItem(viewGroup, i, obj);
    }
}
