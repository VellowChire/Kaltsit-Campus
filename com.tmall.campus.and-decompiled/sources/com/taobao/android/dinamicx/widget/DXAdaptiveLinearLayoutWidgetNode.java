package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.view.DXNativeAdaptiveLinearLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx_smooth_butter.DXConstAttribute;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXAdaptiveLinearLayoutWidgetNode extends DXLinearLayoutWidgetNode {
    public static final long DXADAPTIVELINEARLAYOUT_ALWAYSSHOWINDICATOR = 2031908517150824674L;
    public static final long DXADAPTIVELINEARLAYOUT_IGNOREPARENTMEASURE = 7254937418530680787L;
    public static final long DXADAPTIVELINEARLAYOUT_MOREINDICATORUSERID = -205834946367932241L;
    public static final long DXADAPTIVELINEARLAYOUT_USENEWMEASURESPEC_ANDROID = 3254316919567709453L;
    private boolean ignoreParentMeasure;
    private DXWidgetNode indicatorWidgetNode;
    private String moreIndicatorUserId;
    private DXWidgetNode originIndicator;
    private boolean useNewMeasureSpec_Android = false;
    private boolean alwaysShowIndicator = false;

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXAdaptiveLinearLayoutWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXAdaptiveLinearLayoutWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode == null || !(dXWidgetNode instanceof DXAdaptiveLinearLayoutWidgetNode)) {
            return;
        }
        super.onClone(dXWidgetNode, z);
        DXAdaptiveLinearLayoutWidgetNode dXAdaptiveLinearLayoutWidgetNode = (DXAdaptiveLinearLayoutWidgetNode) dXWidgetNode;
        this.alwaysShowIndicator = dXAdaptiveLinearLayoutWidgetNode.alwaysShowIndicator;
        this.moreIndicatorUserId = dXAdaptiveLinearLayoutWidgetNode.moreIndicatorUserId;
        this.useNewMeasureSpec_Android = dXAdaptiveLinearLayoutWidgetNode.useNewMeasureSpec_Android;
        this.ignoreParentMeasure = dXAdaptiveLinearLayoutWidgetNode.ignoreParentMeasure;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (j == DXADAPTIVELINEARLAYOUT_MOREINDICATORUSERID) {
            this.moreIndicatorUserId = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == DXADAPTIVELINEARLAYOUT_ALWAYSSHOWINDICATOR) {
            this.alwaysShowIndicator = i != 0;
            return;
        }
        if (j == DXADAPTIVELINEARLAYOUT_USENEWMEASURESPEC_ANDROID) {
            this.useNewMeasureSpec_Android = i == 1;
        } else if (j == DXADAPTIVELINEARLAYOUT_IGNOREPARENTMEASURE) {
            this.ignoreParentMeasure = i == 1;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == DXADAPTIVELINEARLAYOUT_ALWAYSSHOWINDICATOR) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        return new DXNativeAdaptiveLinearLayout(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode
    public void measureVertical(int i, int i2) {
        int i3;
        DXWidgetNode dXWidgetNode;
        int i4;
        int i5;
        int i6;
        boolean z;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int iMakeMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);
        int iMax = 0;
        int i7 = 0;
        int i8 = 0;
        boolean z2 = false;
        boolean z3 = true;
        while (i8 < virtualChildCount) {
            DXWidgetNode virtualChildAt = getVirtualChildAt(i8);
            if (virtualChildAt == null || virtualChildAt.getVisibility() == 2) {
                i3 = i8;
                i7 = i7;
                iMax = iMax;
            } else {
                if (this.useNewMeasureSpec_Android) {
                    dXWidgetNode = virtualChildAt;
                    i6 = 1073741824;
                    i4 = iMax;
                    i5 = i7;
                    i3 = i8;
                    measureChildWithMargins(virtualChildAt, i, 0, iMakeMeasureSpec, 0);
                } else {
                    dXWidgetNode = virtualChildAt;
                    i4 = iMax;
                    i5 = i7;
                    i3 = i8;
                    i6 = 1073741824;
                    measureChildWithMargins(virtualChildAt, i, 0, i2, 0);
                }
                int measuredHeight = dXWidgetNode.getMeasuredHeight();
                int i9 = this.mTotalLength;
                this.mTotalLength = Math.max(i9, i9 + measuredHeight + dXWidgetNode.getMarginTop() + dXWidgetNode.getMarginBottom());
                DXWidgetNode dXWidgetNode2 = dXWidgetNode;
                if (mode == i6 || dXWidgetNode2.layoutWidth != -1) {
                    z = false;
                } else {
                    z = true;
                    z2 = true;
                }
                int marginLeft = dXWidgetNode2.getMarginLeft() + dXWidgetNode2.getMarginRight();
                int iMax2 = Math.max(i5, dXWidgetNode2.getMeasuredWidth() + marginLeft);
                z3 = z3 && dXWidgetNode2.layoutHeight == -1;
                if (z) {
                    measuredHeight = marginLeft;
                }
                iMax = Math.max(i4, measuredHeight);
                i7 = iMax2;
            }
            i8 = i3 + 1;
        }
        int i10 = iMax;
        int paddingTop = this.mTotalLength + getPaddingTop() + getPaddingBottom();
        this.mTotalLength = paddingTop;
        int iMax3 = Math.max(paddingTop, getSuggestedMinimumHeight());
        if (iMax3 > size) {
            for (int i11 = virtualChildCount - 1; i11 >= 0; i11--) {
                DXWidgetNode virtualChildAt2 = getVirtualChildAt(i11);
                iMax3 = ((iMax3 - virtualChildAt2.getMeasuredHeight()) - virtualChildAt2.getMarginTop()) - virtualChildAt2.getMarginBottom();
                virtualChildAt2.setVisibility(2);
                if (iMax3 <= size) {
                    break;
                }
            }
        }
        if (!z3 && mode2 != 1073741824) {
            i7 = i10;
        }
        int iMax4 = Math.max(i7 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth());
        if (this.ignoreParentMeasure) {
            setMeasuredDimension(DXWidgetNode.resolveSize(iMax4, i), iMax3);
        } else {
            setMeasuredDimension(DXWidgetNode.resolveSize(iMax4, i), DXWidgetNode.resolveSize(iMax3, i2));
        }
        this.mTotalLength = iMax3;
        if (z2) {
            forceUniformWidth(virtualChildCount, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void measureHorizontal(int i, int i2) {
        DXWidgetNode dXWidgetNodeQueryWTByUserId;
        int measuredWidth;
        boolean z;
        int iMax;
        DXWidgetNode dXWidgetNode;
        int i3;
        int i4;
        int i5;
        boolean z2;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i2);
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int iMakeMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);
        int iMax2 = 0;
        int iMax3 = 0;
        boolean z3 = false;
        boolean z4 = true;
        for (int i6 = 0; i6 < virtualChildCount; i6++) {
            DXWidgetNode virtualChildAt = getVirtualChildAt(i6);
            if (virtualChildAt == null || virtualChildAt.getVisibility() == 2) {
                iMax2 = iMax2;
            } else {
                if (this.useNewMeasureSpec_Android) {
                    dXWidgetNode = virtualChildAt;
                    i3 = 1073741824;
                    i4 = iMax2;
                    i5 = iMax3;
                    measureChildWithMargins(virtualChildAt, iMakeMeasureSpec, 0, i2, 0);
                } else {
                    dXWidgetNode = virtualChildAt;
                    i3 = 1073741824;
                    i4 = iMax2;
                    i5 = iMax3;
                    measureChildWithMargins(dXWidgetNode, i, 0, i2, 0);
                }
                int measuredWidth2 = dXWidgetNode.getMeasuredWidth();
                int i7 = this.mTotalLength;
                this.mTotalLength = Math.max(i7, measuredWidth2 + i7 + dXWidgetNode.getMarginLeft() + dXWidgetNode.getMarginRight());
                DXWidgetNode dXWidgetNode2 = dXWidgetNode;
                if (mode == i3 || dXWidgetNode2.layoutHeight != -1) {
                    z2 = false;
                } else {
                    z2 = true;
                    z3 = true;
                }
                int marginTop = dXWidgetNode2.getMarginTop() + dXWidgetNode2.getMarginBottom();
                int measuredHeight = dXWidgetNode2.getMeasuredHeight() + marginTop;
                iMax3 = Math.max(i5, measuredHeight);
                z4 = z4 && dXWidgetNode2.layoutHeight == -1;
                if (!z2) {
                    marginTop = measuredHeight;
                }
                iMax2 = Math.max(i4, marginTop);
            }
        }
        int i8 = iMax2;
        this.mTotalLength += getPaddingLeft() + getPaddingRight();
        String str = this.moreIndicatorUserId;
        if (str != null) {
            dXWidgetNodeQueryWTByUserId = queryWTByUserId(str);
            if (dXWidgetNodeQueryWTByUserId != null && dXWidgetNodeQueryWTByUserId.getVisibility() != 2) {
                measuredWidth = dXWidgetNodeQueryWTByUserId.getMeasuredWidth() + dXWidgetNodeQueryWTByUserId.getMarginLeft() + dXWidgetNodeQueryWTByUserId.getMarginRight();
                z = true;
            }
            if (z && !this.alwaysShowIndicator) {
                this.mTotalLength -= measuredWidth;
            }
            iMax = Math.max(this.mTotalLength, getSuggestedMinimumWidth());
            if (iMax <= size) {
                if (z && !this.alwaysShowIndicator) {
                    iMax = this.mTotalLength + measuredWidth;
                    this.mTotalLength = iMax;
                }
                for (int i9 = virtualChildCount - 1; i9 >= 0; i9--) {
                    DXWidgetNode virtualChildAt2 = getVirtualChildAt(i9);
                    if (virtualChildAt2.getVisibility() != 2 && (virtualChildAt2 != dXWidgetNodeQueryWTByUserId || !z)) {
                        iMax = ((iMax - virtualChildAt2.getMeasuredWidth()) - virtualChildAt2.getMarginLeft()) - virtualChildAt2.getMarginRight();
                        virtualChildAt2.setVisibility(2);
                        if (iMax <= size) {
                            break;
                        }
                    }
                }
            } else if (z && !this.alwaysShowIndicator) {
                dXWidgetNodeQueryWTByUserId.setVisibility(2);
            }
            if (!z4 && mode != 1073741824) {
                iMax3 = i8;
            }
            int iMax4 = Math.max(iMax3 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight());
            if (!this.ignoreParentMeasure) {
                setMeasuredDimension(iMax, DXWidgetNode.resolveSize(iMax4, i2));
            } else {
                setMeasuredDimension(DXWidgetNode.resolveSize(iMax, i), DXWidgetNode.resolveSize(iMax4, i2));
            }
            this.mTotalLength = iMax;
            if (z3) {
                return;
            }
            forceUniformHeight(virtualChildCount, i);
            return;
        }
        dXWidgetNodeQueryWTByUserId = null;
        measuredWidth = 0;
        z = false;
        if (z) {
            this.mTotalLength -= measuredWidth;
        }
        iMax = Math.max(this.mTotalLength, getSuggestedMinimumWidth());
        if (iMax <= size) {
        }
        if (!z4) {
            iMax3 = i8;
        }
        int iMax42 = Math.max(iMax3 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight());
        if (!this.ignoreParentMeasure) {
        }
        this.mTotalLength = iMax;
        if (z3) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db A[LOOP:3: B:50:0x00d5->B:52:0x00db, LOOP_END] */
    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBeforeBindChildData() {
        DXWidgetNode dXWidgetNodeQueryWTByUserId;
        boolean z;
        ArrayList<DXWidgetNode> arrayList;
        int i;
        if ((this.propertyInitFlag & 2) == 0) {
            return;
        }
        if (getListData() == null || getListData().isEmpty() || getChildren() == null) {
            removeAllChild();
            return;
        }
        String str = this.moreIndicatorUserId;
        if (str != null) {
            dXWidgetNodeQueryWTByUserId = queryWTByUserId(str);
            if (dXWidgetNodeQueryWTByUserId != null) {
                removeChildWithAutoId(dXWidgetNodeQueryWTByUserId.getAutoId());
                z = true;
            }
            arrayList = new ArrayList<>();
            if (DXABGlobalManager.isOpenOnBeforeDeepCloneOpt()) {
                ArrayList<DXWidgetNode> arrayList2 = (ArrayList) getChildren();
                for (int i2 = 0; i2 < getListData().size(); i2++) {
                    Object obj = getListData().get(i2);
                    DXV3VariableInfo dXV3VariableInfoDeepClone = getDxv3VariableInfo() != null ? getDxv3VariableInfo().deepClone() : null;
                    if (i2 == 0) {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            bindContext((DXWidgetNode) it.next(), obj, i2, dXV3VariableInfoDeepClone);
                        }
                    } else {
                        for (DXWidgetNode dXWidgetNode : arrayList2) {
                            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXWidgetNode.getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
                            dXRuntimeContextCloneWithWidgetNode.setSubData(obj);
                            dXRuntimeContextCloneWithWidgetNode.setSubdataIndex(i2);
                            if (getDxv3VariableInfo() != null) {
                                dXRuntimeContextCloneWithWidgetNode.setSubdataVariableInfo(dXV3VariableInfoDeepClone);
                            }
                            arrayList.add(DXLayoutUtil.deepCopyChildNode(dXWidgetNode, dXRuntimeContextCloneWithWidgetNode));
                        }
                    }
                }
            } else {
                List<DXWidgetNode> children = getOriginNode() != null ? getOriginNode().getChildren() : null;
                if (children != null) {
                    arrayList = generateWidgetNodeByDataNew(0, getListData(), children);
                }
                removeAllChild();
            }
            if (z) {
                arrayList.add(dXWidgetNodeQueryWTByUserId);
            }
            for (i = 0; i < arrayList.size(); i++) {
                addChild(arrayList.get(i), false);
            }
        }
        dXWidgetNodeQueryWTByUserId = null;
        z = false;
        arrayList = new ArrayList<>();
        if (DXABGlobalManager.isOpenOnBeforeDeepCloneOpt()) {
        }
        if (z) {
        }
        while (i < arrayList.size()) {
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildDataWithButter() {
        DXWidgetNode dXWidgetNodeFindIndicatorFromOriginNode;
        boolean z;
        if ((this.propertyInitFlag & 2) == 0) {
            return;
        }
        if (this.moreIndicatorUserId != null) {
            DXAdaptiveLinearLayoutWidgetNode dXAdaptiveLinearLayoutWidgetNode = (DXAdaptiveLinearLayoutWidgetNode) getOriginNode();
            dXWidgetNodeFindIndicatorFromOriginNode = dXAdaptiveLinearLayoutWidgetNode.originIndicator;
            z = true;
            if (dXWidgetNodeFindIndicatorFromOriginNode == null) {
                dXWidgetNodeFindIndicatorFromOriginNode = dXAdaptiveLinearLayoutWidgetNode.findIndicatorFromOriginNode(this.moreIndicatorUserId);
                if (dXWidgetNodeFindIndicatorFromOriginNode != null) {
                    dXAdaptiveLinearLayoutWidgetNode.originIndicator = dXWidgetNodeFindIndicatorFromOriginNode;
                    dXAdaptiveLinearLayoutWidgetNode.removeChildWithAutoId(dXWidgetNodeFindIndicatorFromOriginNode.getAutoId());
                } else {
                    z = false;
                }
            }
            int iIndexOf = indexOf(queryWTByUserId(this.moreIndicatorUserId));
            if (iIndexOf > 0) {
                saveIndicator(iIndexOf);
            }
        } else {
            dXWidgetNodeFindIndicatorFromOriginNode = null;
            z = false;
        }
        super.onBeforeBindChildDataWithButter();
        if (z) {
            DXWidgetNode dXWidgetNodeShallowButterClone = this.indicatorWidgetNode;
            if (dXWidgetNodeShallowButterClone == null) {
                dXWidgetNodeShallowButterClone = dXWidgetNodeFindIndicatorFromOriginNode.shallowButterClone(getDXRuntimeContext());
            }
            dXWidgetNodeShallowButterClone.setVisibility(0);
            addChild(dXWidgetNodeShallowButterClone, false);
        }
    }

    private DXWidgetNode findIndicatorFromOriginNode(String str) {
        List<DXWidgetNode> children = getOriginNode().getChildren();
        if (children == null) {
            return null;
        }
        for (int i = 0; i < children.size(); i++) {
            DXWidgetNode dXWidgetNode = children.get(i);
            DXConstAttribute dXConstAttribute = dXWidgetNode.getConstAttributeMap().get(DXHashConstant.DX_VIEW_USERID);
            if (dXConstAttribute != null && str.equals(dXConstAttribute.stringValue)) {
                return dXWidgetNode;
            }
        }
        return null;
    }

    public void saveIndicator(int i) {
        DXWidgetNode childAt = getChildAt(i);
        removeChildAt(i);
        ViewGroup viewContainer = childAt.getViewContainer();
        View nativeView = childAt.getNativeView();
        if (viewContainer != null && nativeView != null) {
            viewContainer.removeView(nativeView);
        }
        this.indicatorWidgetNode = childAt;
    }
}
