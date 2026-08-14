package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.fastjson.JSONArray;
import com.taobao.android.dinamic_v35.AbsComponentDescription;
import com.taobao.android.dinamic_v35.DXViewProps;
import com.taobao.android.dinamic_v35.IViewProps;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.FlattenHolder;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXV3WrapperLayout<K extends View, T extends IViewProps> extends DXV3WrapperWidgetNode<K, T> implements IDXNodePropProvider, IDXLayout {
    boolean disableFlatten;
    Map<String, WeakReference<DXWidgetNode>> dxUserIdMap;
    private FlattenHolder flattenHolder;
    JSONArray listData;
    RecycledViewPool recycledPool;
    int templateSize;

    public boolean isDisableFlatten() {
        return true;
    }

    @Override // com.taobao.android.dinamicx.widget.IDXLayout
    public boolean isLayoutFlat() {
        return false;
    }

    public DXV3WrapperLayout(AbsComponentDescription<K, T> absComponentDescription) {
        super(absComponentDescription);
        this.flattenHolder = null;
        this.templateSize = 0;
    }

    @Override // com.taobao.android.dinamicx.widget.DXV3WrapperWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetListAttribute(long j, JSONArray jSONArray) {
        if (4399723831998020670L == j) {
            setListData(jSONArray);
            this.propertyInitFlag |= 2;
        } else {
            super.onSetListAttribute(j, jSONArray);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetUserDefinedListAttribute(long j, List<Object> list) {
        if (4399723831998020670L == j) {
            if (list != null && !list.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<Object> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.add(it.next());
                }
                onSetListAttribute(j, jSONArray);
            }
            this.propertyInitFlag |= 2;
            return;
        }
        super.onSetUserDefinedListAttribute(j, list);
    }

    public ViewGroup.LayoutParams generateLayoutParams(DXWidgetNode dXWidgetNode) {
        return this.description.generateLayoutParams(dXWidgetNode);
    }

    public boolean updateLayoutParams(ViewGroup.LayoutParams layoutParams, DXWidgetNode dXWidgetNode) {
        return this.description.updateLayoutParams(layoutParams, dXWidgetNode);
    }

    public FlattenHolder getFlattenHolder() {
        if (this.flattenHolder == null) {
            this.flattenHolder = new FlattenHolder();
        }
        return this.flattenHolder;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void setClipChildren(boolean z) {
        if (this.dxNodeLowFrequencyProperty == null) {
            this.dxNodeLowFrequencyProperty = new DXNodeLowFrequencyProperty();
        }
        this.dxNodeLowFrequencyProperty.clipChildren = z;
    }

    @Override // com.taobao.android.dinamicx.widget.DXV3WrapperWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        super.onRenderView(context, view);
        if (view != null && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getClipChildren() != isClipChildren()) {
                viewGroup.setClipChildren(isClipChildren());
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void bindAccessibilityToView(View view, int i) {
        String accessibilityText = getAccessibilityText();
        if (i == -1) {
            return;
        }
        if (i == 3) {
            view.setImportantForAccessibility(1);
            view.setContentDescription(null);
            return;
        }
        if (accessibilityText != null) {
            view.setContentDescription(accessibilityText);
        }
        if (i == 1) {
            view.setImportantForAccessibility(1);
            view.setFocusable(true);
        } else if (i == 2) {
            view.setImportantForAccessibility(4);
        } else {
            view.setImportantForAccessibility(2);
        }
    }

    public JSONArray getListData() {
        return this.listData;
    }

    public void setListData(JSONArray jSONArray) {
        this.listData = jSONArray;
    }

    @Override // com.taobao.android.dinamicx.widget.IDXLayout
    public boolean isHandleListData() {
        return (this.propertyInitFlag & 2) != 0;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public Map<String, WeakReference<DXWidgetNode>> getDxUserIdMap() {
        if (this.dxUserIdMap == null) {
            this.dxUserIdMap = new HashMap();
        }
        return this.dxUserIdMap;
    }

    @Override // com.taobao.android.dinamicx.widget.IDXNodePropProvider
    public Object getNodePropByKey(String str) {
        if ("listData".equals(str)) {
            return this.listData;
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildDataWithButter() {
        DXWidgetNode originNode;
        List<DXWidgetNode> children;
        DXV3VariableInfo dXV3VariableInfoDeepClone;
        if (!isHandleListData() || (originNode = getOriginNode()) == null || (children = originNode.getChildren()) == null) {
            return;
        }
        if (this.recycledPool == null) {
            this.recycledPool = new RecycledViewPool();
            this.templateSize = originNode.getChildrenCount();
        }
        int childrenCount = getChildrenCount();
        JSONArray listData = getListData();
        if (listData == null || listData.isEmpty()) {
            for (int i = childrenCount - 1; i >= 0; i--) {
                recycleView(i);
            }
            return;
        }
        int size = listData.size() * this.templateSize;
        if (childrenCount > size) {
            for (int i2 = childrenCount - 1; i2 >= size; i2--) {
                recycleView(i2);
            }
        }
        for (int i3 = 0; i3 < listData.size(); i3++) {
            Object obj = listData.get(i3);
            int i4 = 0;
            while (true) {
                int i5 = this.templateSize;
                if (i4 < i5) {
                    int i6 = (i5 * i3) + i4;
                    if (i6 < getChildrenCount()) {
                        DXWidgetNode childAt = getChildAt(i6);
                        dXV3VariableInfoDeepClone = getDxv3VariableInfo() != null ? getDxv3VariableInfo().deepClone() : null;
                        if (childAt.getVisibility() == 2) {
                            childAt.setVisibility(0);
                        }
                        bindContextWithButter(childAt, obj, i3, dXV3VariableInfoDeepClone);
                    } else {
                        DXWidgetNode cacheView = getCacheView(i4);
                        if (cacheView == null) {
                            DXWidgetNode dXWidgetNode = children.get(i4);
                            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
                            dXRuntimeContextCloneWithWidgetNode.setSubData(obj);
                            dXRuntimeContextCloneWithWidgetNode.setSubdataIndex(i3);
                            if (getDxv3VariableInfo() != null) {
                                dXRuntimeContextCloneWithWidgetNode.setSubdataVariableInfo(getDxv3VariableInfo().deepClone());
                            }
                            cacheView = dXWidgetNode.shallowButterClone(dXRuntimeContextCloneWithWidgetNode);
                        } else {
                            dXV3VariableInfoDeepClone = getDxv3VariableInfo() != null ? getDxv3VariableInfo().deepClone() : null;
                            if (cacheView.getVisibility() == 2) {
                                cacheView.setVisibility(0);
                            }
                            bindContextWithButter(cacheView, obj, i3, dXV3VariableInfoDeepClone);
                        }
                        addChild(cacheView, false);
                    }
                    i4++;
                }
            }
        }
    }

    public void bindContextWithButter(DXWidgetNode dXWidgetNode, Object obj, int i, DXV3VariableInfo dXV3VariableInfo) {
        dXWidgetNode.getDXRuntimeContext().setSubData(obj);
        dXWidgetNode.getDXRuntimeContext().setSubdataIndex(i);
        if (dXV3VariableInfo != null) {
            dXWidgetNode.getDXRuntimeContext().setSubdataVariableInfo(dXV3VariableInfo);
        }
        dXWidgetNode.setSourceWidget(dXWidgetNode);
        List<DXWidgetNode> children = dXWidgetNode.getChildren();
        if (children == null || children.isEmpty()) {
            return;
        }
        Iterator<DXWidgetNode> it = children.iterator();
        while (it.hasNext()) {
            bindContextWithButter(it.next(), obj, i, dXV3VariableInfo);
        }
    }

    public void recycleView(int i) {
        DXWidgetNode childAt = getChildAt(i);
        removeChildAt(i);
        ViewGroup viewContainer = childAt.getViewContainer();
        if (viewContainer != null) {
            removeNativeView(viewContainer, childAt);
        }
        this.recycledPool.putRecycledView(i % this.templateSize, childAt);
    }

    public void removeNativeView(ViewGroup viewGroup, DXWidgetNode dXWidgetNode) {
        View nativeView = dXWidgetNode.getNativeView();
        if (nativeView != null) {
            viewGroup.removeView(nativeView);
        } else if (dXWidgetNode.getChildrenCount() > 0) {
            Iterator<DXWidgetNode> it = dXWidgetNode.getChildren().iterator();
            while (it.hasNext()) {
                removeNativeView(viewGroup, it.next());
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.IDXLayout
    public void cloneChildNode(DXRuntimeContext dXRuntimeContext) {
        List<DXWidgetNode> children;
        DXWidgetNode originNode = getOriginNode();
        if (originNode == null || (children = originNode.getChildren()) == null) {
            return;
        }
        for (int i = 0; i < children.size(); i++) {
            DXWidgetNode dXWidgetNodeShallowButterClone = children.get(i).shallowButterClone(dXRuntimeContext);
            if (dXWidgetNodeShallowButterClone instanceof DXLayout) {
                ((DXLayout) dXWidgetNodeShallowButterClone).setDisableFlatten(true);
            }
            addChild(dXWidgetNodeShallowButterClone, false);
        }
    }

    public DXWidgetNode getCacheView(int i) {
        return this.recycledPool.getRecycledView(i);
    }

    public static class Builder<K extends View, T extends DXViewProps> implements IDXBuilderWidgetNode {
        private final AbsComponentDescription<K, T> description;

        public Builder(AbsComponentDescription<K, T> absComponentDescription) {
            this.description = absComponentDescription;
        }

        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXV3WrapperLayout(this.description);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXV3WrapperWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXV3WrapperLayout(this.description);
    }
}
