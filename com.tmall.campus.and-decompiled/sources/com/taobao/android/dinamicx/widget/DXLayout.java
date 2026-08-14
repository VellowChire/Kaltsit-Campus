package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.collection.LongSparseArray;
import com.alibaba.fastjson.JSONArray;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DXTemplateParser;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.expression.DXExprNode;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.model.DXLayoutParamAttribute;
import com.taobao.android.dinamicx.model.DXScreenConfig;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx_smooth_butter.IButterLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXLayout extends DXWidgetNode implements IDXNodePropProvider, IButterLayout, IDXLayout {
    public static final long DXLAYOUT_MARKCONTAINER = 8182691489212564827L;
    boolean disableFlatten;
    Map<String, WeakReference<DXWidgetNode>> dxUserIdMap;
    JSONArray listData;
    protected List<DXWidgetNode> originItems;
    RecycledViewPool recycledPool;
    boolean markContainer = false;
    boolean dataSizeChange = false;
    boolean isLayoutFlat = true;
    int templateSize = 0;

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeginSetConstAttribute(Context context) {
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx_smooth_butter.IButterNode
    public void measureWithButter(int i, int i2) {
        if (getNativeView() != null) {
            getNativeView().measure(i, i2);
        } else {
            super.measureWithButter(i, i2);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx_smooth_butter.IButterNode
    public void layoutWithButter(int i, int i2, int i3, int i4) {
        if (getNativeView() != null) {
            getNativeView().layout(i, i2, i3, i4);
        } else {
            super.layoutWithButter(i, i2, i3, i4);
        }
    }

    public boolean isDisableFlatten() {
        return this.disableFlatten;
    }

    public void setDisableFlatten(boolean z) {
        this.disableFlatten = z;
    }

    @Override // com.taobao.android.dinamicx.widget.IDXLayout
    public boolean isLayoutFlat() {
        return this.isLayoutFlat;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onEndSetConstAttribute(Context context) {
        boolean zCheckLayoutFlat = checkLayoutFlat();
        this.isLayoutFlat = zCheckLayoutFlat;
        if (zCheckLayoutFlat) {
            return;
        }
        createNativeView(context);
    }

    public boolean checkLayoutFlat() {
        if (!DXABGlobalManager.isOpenFlat()) {
            return false;
        }
        boolean z = getDXRuntimeContext().getConfig().isDisabledFlatten() || isDisableFlatten() || hasCornerRadius() || getAccessibility() != -1 || getEnabled() == 0 || getAlpha() != 1.0f || getBackGroundColor() != 0 || (getBorderWidth() > 0 && getBorderColor() != 0) || hasEvent(this);
        if (z) {
            return false;
        }
        LongSparseArray<DXExprNode> dataParsersExprNode = getDataParsersExprNode();
        if (dataParsersExprNode != null && dataParsersExprNode.size() > 0) {
            z = dataParsersExprNode.indexOfKey(6313115730157071869L) >= 0 || dataParsersExprNode.indexOfKey(DXHashConstant.DX_VIEW_CORNERRADIUSLEFTTOP) >= 0 || dataParsersExprNode.indexOfKey(DXHashConstant.DX_VIEW_CORNERRADIUSRIGHTTOP) >= 0 || dataParsersExprNode.indexOfKey(DXHashConstant.DX_VIEW_CORNERRADIUSLEFTBOTTOM) >= 0 || dataParsersExprNode.indexOfKey(DXHashConstant.DX_VIEW_CORNERRADIUSRIGHTBOTTOM) >= 0 || dataParsersExprNode.indexOfKey(DXHashConstant.DX_VIEW_ALPHA) >= 0 || dataParsersExprNode.indexOfKey(DXHashConstant.DX_VIEW_BACKGROUNDCOLOR) >= 0 || dataParsersExprNode.indexOfKey(DXHashConstant.DX_VIEW_BORDERWIDTH) >= 0 || dataParsersExprNode.indexOfKey(DXHashConstant.DX_VIEW_BORDERCOLOR) >= 0 || dataParsersExprNode.indexOfKey(DXHashConstant.DX_VIEW_BACKGROUND_GRADIENT) >= 0 || dataParsersExprNode.indexOfKey(DXHashConstant.DX_VIEW_VISIBILITY) >= 0;
        }
        return !z;
    }

    public boolean hasEvent(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return false;
        }
        return dXWidgetNode.isV4Node() ? dXWidgetNode.getDxv4Properties().getEventPropertyMap() != null && dXWidgetNode.getDxv4Properties().getEventPropertyMap().size() > 0 : dXWidgetNode.getEventHandlersExprNode() != null && dXWidgetNode.getEventHandlersExprNode().size() > 0;
    }

    public void measureChildWithMargins(DXWidgetNode dXWidgetNode, int i, int i2, int i3, int i4) {
        dXWidgetNode.measure(getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + dXWidgetNode.getMarginLeft() + dXWidgetNode.getMarginRight() + i2, dXWidgetNode.layoutWidth), getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + dXWidgetNode.getMarginTop() + dXWidgetNode.getMarginBottom() + i4, dXWidgetNode.layoutHeight));
    }

    public boolean isLayoutRtl() {
        return getDirection() == 1;
    }

    public List<DXWidgetNode> getOriginItems() {
        return this.originItems;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == DXHashConstant.DX_LAYOUT_DISABLEFLATTEN) {
            this.disableFlatten = i == 1;
        } else if (j == DXLAYOUT_MARKCONTAINER) {
            this.markContainer = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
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

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getChildMeasureSpec(int i, int i2, int i3) {
        int mode = DXWidgetNode.DXMeasureSpec.getMode(i);
        int size = DXWidgetNode.DXMeasureSpec.getSize(i) - i2;
        int i4 = 0;
        int iMax = Math.max(0, size);
        if (mode == Integer.MIN_VALUE) {
            if (i3 < 0) {
                if (i3 != -1 && i3 != -2) {
                }
            }
            i4 = 1073741824;
        } else if (mode != 0) {
            if (mode == 1073741824) {
                if (i3 < 0) {
                    if (i3 == -1) {
                        i3 = iMax;
                    } else if (i3 == -2) {
                        i3 = iMax;
                        i4 = Integer.MIN_VALUE;
                    }
                }
                i4 = 1073741824;
            }
        } else if (i3 >= 0) {
            i4 = 1073741824;
        } else {
            i3 = (i3 == -1 || i3 == -2) ? iMax : 0;
        }
        return DXWidgetNode.DXMeasureSpec.makeMeasureSpec(i3, i4);
    }

    public ViewGroup.LayoutParams generateLayoutParams(@NonNull DXLayoutParamAttribute dXLayoutParamAttribute) {
        return new ViewGroup.LayoutParams(dXLayoutParamAttribute.widthAttr, dXLayoutParamAttribute.heightAttr);
    }

    public ViewGroup.LayoutParams generateLayoutParams(@NonNull DXLayoutParamAttribute dXLayoutParamAttribute, @NonNull ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = dXLayoutParamAttribute.widthAttr;
        layoutParams.height = dXLayoutParamAttribute.heightAttr;
        return layoutParams;
    }

    public ViewGroup.LayoutParams generateLayoutParamsWithButter(DXWidgetNode dXWidgetNode) {
        return new ViewGroup.LayoutParams(dXWidgetNode.getLayoutWidth(), dXWidgetNode.getLayoutHeight());
    }

    public boolean updateLayoutParamsWithButter(ViewGroup.LayoutParams layoutParams, DXWidgetNode dXWidgetNode) {
        if (layoutParams.width == dXWidgetNode.getLayoutWidth() && layoutParams.height == dXWidgetNode.getLayoutHeight()) {
            return false;
        }
        layoutParams.width = dXWidgetNode.getLayoutWidth();
        layoutParams.height = dXWidgetNode.getLayoutHeight();
        return true;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean isClipChildren() {
        DXNodeLowFrequencyProperty dXNodeLowFrequencyProperty = this.dxNodeLowFrequencyProperty;
        if (dXNodeLowFrequencyProperty == null) {
            return true;
        }
        return dXNodeLowFrequencyProperty.clipChildren;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void setClipChildren(boolean z) {
        if (this.dxNodeLowFrequencyProperty == null) {
            this.dxNodeLowFrequencyProperty = new DXNodeLowFrequencyProperty();
        }
        this.dxNodeLowFrequencyProperty.clipChildren = z;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXLayout) {
            DXLayout dXLayout = (DXLayout) dXWidgetNode;
            this.disableFlatten = dXLayout.disableFlatten;
            this.listData = dXLayout.listData;
            this.originItems = dXLayout.originItems;
            this.markContainer = dXLayout.markContainer;
            this.dataSizeChange = dXLayout.dataSizeChange;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        if (view == null) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getClipChildren() != isClipChildren()) {
                viewGroup.setClipChildren(isClipChildren());
            }
        }
        super.onRenderView(context, view);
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
        if ((jSONArray != null ? jSONArray.size() : 0) != (jSONArray != null ? jSONArray.size() : 0)) {
            this.dataSizeChange = true;
        }
        this.listData = jSONArray;
        this.propertyInitFlag |= 2;
    }

    @Override // com.taobao.android.dinamicx.widget.IDXLayout
    public boolean isHandleListData() {
        return (this.propertyInitFlag & 2) != 0;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildData() {
        boolean z;
        if ((this.propertyInitFlag & 2) == 0) {
            return;
        }
        if (DXABGlobalManager.isOpenOnBeforeDeepCloneOpt()) {
            onBeforeBindNew();
            return;
        }
        if (getChildren() != null && this.originItems == null) {
            this.originItems = new ArrayList();
            Iterator<DXWidgetNode> it = getChildren().iterator();
            while (it.hasNext()) {
                this.originItems.add(it.next().deepClone(getDXRuntimeContext()));
            }
        }
        JSONArray jSONArray = this.listData;
        if (jSONArray == null || jSONArray.isEmpty() || getChildren() == null) {
            removeAllChild();
            return;
        }
        if (this.originItems == null || getChildrenCount() == this.originItems.size() || DXScreenConfig.isPhone()) {
            z = true;
        } else {
            removeAllChild();
            Iterator<DXWidgetNode> it2 = this.originItems.iterator();
            while (it2.hasNext()) {
                addChild(it2.next().deepClone(getDXRuntimeContext()));
            }
            z = false;
        }
        new ArrayList();
        if (getDXRuntimeContext().isRefreshPart() && z) {
            removeAllChild();
            if (DXConfigCenter.fixSimpleParseBug()) {
                Iterator<DXWidgetNode> it3 = this.originItems.iterator();
                while (it3.hasNext()) {
                    addChild(it3.next().deepClone(getDXRuntimeContext()));
                }
            } else {
                boolean z2 = getDXRuntimeContext() != null && DXConfigCenter.enableFixPartRefresh(getDXRuntimeContext().getBizType());
                Iterator<DXWidgetNode> it4 = this.originItems.iterator();
                while (it4.hasNext()) {
                    DXWidgetNode dXWidgetNodeDeepClone = it4.next().deepClone(getDXRuntimeContext());
                    if (z2 && getStatInPrivateFlags(1)) {
                        dXWidgetNodeDeepClone.setStatFlag(1);
                    }
                    addChild(dXWidgetNodeDeepClone);
                }
            }
        }
        ArrayList<DXWidgetNode> arrayListGenerateWidgetNodeByData = generateWidgetNodeByData(0, getListData(), getChildren());
        for (int i = 0; i < arrayListGenerateWidgetNodeByData.size(); i++) {
            addChild(arrayListGenerateWidgetNodeByData.get(i), false);
        }
    }

    private void onBeforeBindNew() {
        if ((this.propertyInitFlag & 2) == 0) {
            return;
        }
        JSONArray jSONArray = this.listData;
        if (jSONArray == null || jSONArray.isEmpty() || getOriginNode() == null || getOriginNode().getChildren() == null) {
            removeAllChild();
            return;
        }
        new ArrayList();
        ArrayList<DXWidgetNode> arrayListGenerateWidgetNodeByDataNew = generateWidgetNodeByDataNew(0, getListData(), getOriginNode().getChildren());
        if (arrayListGenerateWidgetNodeByDataNew != null) {
            removeAllChild();
            for (int i = 0; i < arrayListGenerateWidgetNodeByDataNew.size(); i++) {
                addChild(arrayListGenerateWidgetNodeByDataNew.get(i), false);
            }
        }
    }

    public ArrayList<DXWidgetNode> generateWidgetNodeByData(int i, JSONArray jSONArray, List<DXWidgetNode> list) {
        ArrayList<DXWidgetNode> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < jSONArray.size(); i2++) {
            Object obj = jSONArray.get(i2);
            int i3 = i2 + i;
            DXV3VariableInfo dXV3VariableInfoDeepClone = getDxv3VariableInfo() != null ? getDxv3VariableInfo().deepClone() : null;
            if (i3 == 0) {
                Iterator<DXWidgetNode> it = list.iterator();
                while (it.hasNext()) {
                    bindContext(it.next(), obj, i3, dXV3VariableInfoDeepClone);
                }
            } else {
                for (DXWidgetNode dXWidgetNode : list) {
                    DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXWidgetNode.getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
                    dXRuntimeContextCloneWithWidgetNode.setSubData(obj);
                    dXRuntimeContextCloneWithWidgetNode.setSubdataIndex(i3);
                    if (getDxv3VariableInfo() != null) {
                        dXRuntimeContextCloneWithWidgetNode.setSubdataVariableInfo(dXV3VariableInfoDeepClone);
                    }
                    HashMap map = new HashMap();
                    dXRuntimeContextCloneWithWidgetNode.setEnv(map);
                    map.put("i", DXExprVar.ofInt(i3));
                    map.put("listData", DXExprVar.ofArray(jSONArray));
                    DXWidgetNode dXWidgetNodeDeepCopyChildNode = DXLayoutUtil.deepCopyChildNode(dXWidgetNode, dXRuntimeContextCloneWithWidgetNode);
                    dXWidgetNodeDeepCopyChildNode.setParentWidget(this);
                    arrayList.add(dXWidgetNodeDeepCopyChildNode);
                }
            }
        }
        return arrayList;
    }

    public ArrayList<DXWidgetNode> generateWidgetNodeByDataNew(int i, JSONArray jSONArray, List<DXWidgetNode> list) {
        ArrayList<DXWidgetNode> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < jSONArray.size(); i2++) {
            Object obj = jSONArray.get(i2);
            int i3 = i2 + i;
            DXV3VariableInfo dXV3VariableInfoDeepClone = getDxv3VariableInfo() != null ? getDxv3VariableInfo().deepClone() : null;
            for (DXWidgetNode dXWidgetNode : list) {
                DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
                dXRuntimeContextCloneWithWidgetNode.setSubData(obj);
                dXRuntimeContextCloneWithWidgetNode.setSubdataIndex(i3);
                dXRuntimeContextCloneWithWidgetNode.setSubdataVariableInfo(dXV3VariableInfoDeepClone);
                HashMap map = new HashMap();
                dXRuntimeContextCloneWithWidgetNode.setEnv(map);
                map.put("i", DXExprVar.ofInt(i3));
                map.put("listData", DXExprVar.ofArray(jSONArray));
                if (DXTemplateParser.getVisibility(dXWidgetNode, dXRuntimeContextCloneWithWidgetNode) == 0) {
                    DXWidgetNode dXWidgetNodeDeepCopyChildNode = DXLayoutUtil.deepCopyChildNode(dXWidgetNode, dXRuntimeContextCloneWithWidgetNode);
                    dXWidgetNodeDeepCopyChildNode.getDXRuntimeContext().setSubdataVariableInfo(dXV3VariableInfoDeepClone);
                    dXWidgetNodeDeepCopyChildNode.setParentWidget(this);
                    arrayList.add(dXWidgetNodeDeepCopyChildNode);
                }
            }
        }
        return arrayList;
    }

    public void bindContext(DXWidgetNode dXWidgetNode, Object obj, int i, DXV3VariableInfo dXV3VariableInfo) {
        dXWidgetNode.getDXRuntimeContext().setSubData(obj);
        dXWidgetNode.getDXRuntimeContext().setSubdataIndex(i);
        HashMap map = new HashMap();
        dXWidgetNode.getDXRuntimeContext().setEnv(map);
        map.put("i", DXExprVar.ofInt(i));
        map.put("listData", DXExprVar.ofArray(getListData()));
        if (dXV3VariableInfo != null) {
            dXWidgetNode.getDXRuntimeContext().setSubdataVariableInfo(dXV3VariableInfo);
        }
        if (dXWidgetNode.getSourceWidget() == null) {
            dXWidgetNode.setSourceWidget(dXWidgetNode);
        } else if (DXConfigCenter.fixGridLayoutPartRefresh() && dXWidgetNode.getDXRuntimeContext().isRefreshPart()) {
            dXWidgetNode.setSourceWidget(dXWidgetNode);
        }
        List<DXWidgetNode> children = dXWidgetNode.getChildren();
        if (children == null || children.size() == 0) {
            return;
        }
        Iterator<DXWidgetNode> it = children.iterator();
        while (it.hasNext()) {
            bindContext(it.next(), obj, i, dXV3VariableInfo);
        }
    }

    public boolean isMarkContainer() {
        return this.markContainer;
    }

    public void setMarkContainer(boolean z) {
        this.markContainer = z;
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

    public boolean isDataSizeChange() {
        return this.dataSizeChange;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildDataWithButter() {
        DXWidgetNode originNode;
        List<DXWidgetNode> children;
        DXV3VariableInfo dXV3VariableInfoDeepClone;
        DXWidgetNode dXWidgetNodeShallowButterClone;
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
                            if ((childAt instanceof IDXLayout) && ((IDXLayout) childAt).isLayoutFlat()) {
                                childAt.setVisibility(0);
                            } else {
                                childAt.setRealVisibility(0);
                            }
                        }
                        bindContextWithButter(childAt, obj, i3, dXV3VariableInfoDeepClone);
                    } else {
                        DXWidgetNode cacheView = getCacheView(i4);
                        if (cacheView == 0) {
                            DXWidgetNode dXWidgetNode = children.get(i4);
                            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
                            dXRuntimeContextCloneWithWidgetNode.setSubData(obj);
                            dXRuntimeContextCloneWithWidgetNode.setSubdataIndex(i3);
                            if (getDxv3VariableInfo() != null) {
                                dXRuntimeContextCloneWithWidgetNode.setSubdataVariableInfo(getDxv3VariableInfo().deepClone());
                            }
                            dXWidgetNodeShallowButterClone = dXWidgetNode.shallowButterClone(dXRuntimeContextCloneWithWidgetNode);
                        } else {
                            dXV3VariableInfoDeepClone = getDxv3VariableInfo() != null ? getDxv3VariableInfo().deepClone() : null;
                            if (cacheView.getVisibility() == 2) {
                                if ((cacheView instanceof IDXLayout) && ((IDXLayout) cacheView).isLayoutFlat()) {
                                    cacheView.setVisibility(0);
                                } else {
                                    cacheView.setRealVisibility(0);
                                }
                            }
                            bindContextWithButter(cacheView, obj, i3, dXV3VariableInfoDeepClone);
                            dXWidgetNodeShallowButterClone = cacheView;
                        }
                        addChild(dXWidgetNodeShallowButterClone, false);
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
        if (children == null || children.size() == 0) {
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
            addChild(children.get(i).shallowButterClone(dXRuntimeContext), false);
        }
    }

    public DXWidgetNode getCacheView(int i) {
        return this.recycledPool.getRecycledView(i);
    }

    @Override // com.taobao.android.dinamicx_smooth_butter.IButterLayout
    public void dispatchMeasure(int i, int i2) {
        onMeasure(i, i2);
    }

    @Override // com.taobao.android.dinamicx_smooth_butter.IButterLayout
    public void dispatchLayout(boolean z, int i, int i2, int i3, int i4) {
        onLayout(z, i, i2, i3, i4);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void changeVisibility() {
        int childrenCount;
        super.changeVisibility();
        if (getNativeView() == null && (childrenCount = getChildrenCount()) > 0) {
            for (int i = 0; i < childrenCount; i++) {
                getChildAt(i).changeVisibility();
            }
        }
    }
}
