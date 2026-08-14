package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.model.DXLayoutParamAttribute;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.view.CLipRadiusHandler;
import com.taobao.android.dinamicx.view.DXNativeFrameLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class DXFrameLayoutWidgetNode extends DXLayout {
    private static final int DEFAULT_CHILD_GRAVITY = 0;
    private final ArrayList<DXWidgetNode> matchParentChildren = new ArrayList<>(1);
    boolean measureAllChildren = false;

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int reusePoolMaxSize() {
        return 10;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new DXFrameLayoutWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new DXFrameLayoutWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        int childMeasureSpec;
        int childMeasureSpec2;
        int virtualChildCount = getVirtualChildCount();
        boolean z = (DXWidgetNode.DXMeasureSpec.getMode(i) == 1073741824 && DXWidgetNode.DXMeasureSpec.getMode(i2) == 1073741824) ? false : true;
        this.matchParentChildren.clear();
        int iCombineMeasuredStates = 0;
        int iMax = 0;
        int iMax2 = 0;
        for (int i3 = 0; i3 < virtualChildCount; i3++) {
            DXWidgetNode childAt = getChildAt(i3);
            if (this.measureAllChildren || childAt.getVisibility() != 2) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
                iMax2 = Math.max(iMax2, childAt.getMeasuredWidth() + childAt.getMarginLeft() + childAt.getMarginRight());
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + childAt.getMarginTop() + childAt.getMarginBottom());
                iCombineMeasuredStates = DXWidgetNode.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                if (z && (childAt.layoutWidth == -1 || childAt.layoutHeight == -1)) {
                    this.matchParentChildren.add(childAt);
                }
            }
        }
        int i4 = iCombineMeasuredStates;
        setMeasuredDimension(DXWidgetNode.resolveSizeAndState(Math.max(iMax2 + getPaddingLeftForMeasure() + getPaddingRightForMeasure(), getSuggestedMinimumWidth()), i, i4), DXWidgetNode.resolveSizeAndState(Math.max(iMax + getPaddingTopForMeasure() + getPaddingBottomForMeasure(), getSuggestedMinimumHeight()), i2, i4 << 16));
        int size = this.matchParentChildren.size();
        if (size > 1) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            for (int i5 = 0; i5 < size; i5++) {
                DXWidgetNode dXWidgetNode = this.matchParentChildren.get(i5);
                if (dXWidgetNode.layoutWidth == -1) {
                    childMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(Math.max(0, (((getMeasuredWidth() - paddingLeft) - paddingRight) - dXWidgetNode.getMarginLeft()) - dXWidgetNode.getMarginRight()), 1073741824);
                } else {
                    childMeasureSpec = DXLayout.getChildMeasureSpec(i, paddingLeft + paddingRight + dXWidgetNode.getMarginLeft() + dXWidgetNode.getMarginRight(), dXWidgetNode.layoutWidth);
                }
                if (dXWidgetNode.layoutHeight == -1) {
                    childMeasureSpec2 = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(Math.max(0, (((getMeasuredHeight() - paddingTop) - paddingBottom) - dXWidgetNode.getMarginTop()) - dXWidgetNode.getMarginBottom()), 1073741824);
                } else {
                    childMeasureSpec2 = DXLayout.getChildMeasureSpec(i2, paddingTop + paddingBottom + dXWidgetNode.getMarginTop() + dXWidgetNode.getMarginBottom(), dXWidgetNode.layoutHeight);
                }
                dXWidgetNode.measure(childMeasureSpec, childMeasureSpec2);
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        layoutChildren(i, i2, i3, i4, false);
    }

    public int getPaddingLeftForMeasure() {
        int paddingLeftWithDirection = getPaddingLeftWithDirection();
        if (paddingLeftWithDirection > 0) {
            return paddingLeftWithDirection;
        }
        return 0;
    }

    public int getPaddingRightForMeasure() {
        int paddingRightWithDirection = getPaddingRightWithDirection();
        if (paddingRightWithDirection > 0) {
            return paddingRightWithDirection;
        }
        return 0;
    }

    public int getPaddingTopForMeasure() {
        if (getPaddingTop() > 0) {
            return getPaddingTop();
        }
        return 0;
    }

    public int getPaddingBottomForMeasure() {
        if (getPaddingBottom() > 0) {
            return getPaddingBottom();
        }
        return 0;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (DXHashConstant.DX_VIEW_HEIGHT == j) {
            setLayoutHeight(i);
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void layoutChildren(int i, int i2, int i3, int i4, boolean z) {
        int leftMarginWithDirection;
        int leftMarginWithDirection2;
        int rightMarginWithDirection;
        int marginTop;
        int marginTop2;
        int virtualChildCount = getVirtualChildCount();
        int direction = getDirection();
        int paddingLeftForMeasure = this.isEnableButter ? i + getPaddingLeftForMeasure() : getPaddingLeftForMeasure();
        int paddingRightForMeasure = this.isEnableButter ? i3 - getPaddingRightForMeasure() : (i3 - i) - getPaddingRightForMeasure();
        int paddingTopForMeasure = this.isEnableButter ? i2 + getPaddingTopForMeasure() : getPaddingTopForMeasure();
        int paddingBottomForMeasure = this.isEnableButter ? i4 - getPaddingBottomForMeasure() : (i4 - i2) - getPaddingBottomForMeasure();
        for (int i5 = 0; i5 < virtualChildCount; i5++) {
            DXWidgetNode childAt = getChildAt(i5);
            if (childAt.getVisibility() != 2) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int layoutGravity = childAt.getLayoutGravity();
                if (layoutGravity == 0 && (childAt.propertyInitFlag & 1) == 0) {
                    layoutGravity = 0;
                }
                int absoluteGravity = DXWidgetNode.getAbsoluteGravity(layoutGravity, direction);
                switch (absoluteGravity) {
                    case 3:
                    case 4:
                    case 5:
                        leftMarginWithDirection2 = (((paddingRightForMeasure - paddingLeftForMeasure) - measuredWidth) / 2) + paddingLeftForMeasure + childAt.getLeftMarginWithDirection();
                        rightMarginWithDirection = childAt.getRightMarginWithDirection();
                        leftMarginWithDirection = leftMarginWithDirection2 - rightMarginWithDirection;
                        break;
                    case 6:
                    case 7:
                    case 8:
                        if (!z) {
                            leftMarginWithDirection2 = paddingRightForMeasure - measuredWidth;
                            rightMarginWithDirection = childAt.getRightMarginWithDirection();
                            leftMarginWithDirection = leftMarginWithDirection2 - rightMarginWithDirection;
                            break;
                        }
                    default:
                        leftMarginWithDirection = childAt.getLeftMarginWithDirection() + paddingLeftForMeasure;
                        break;
                }
                switch (absoluteGravity) {
                    case 0:
                    case 3:
                    case 6:
                        marginTop = childAt.getMarginTop();
                        marginTop2 = marginTop + paddingTopForMeasure;
                        break;
                    case 1:
                    case 4:
                    case 7:
                        marginTop2 = (((((paddingBottomForMeasure - paddingTopForMeasure) - measuredHeight) / 2) + paddingTopForMeasure) + childAt.getMarginTop()) - childAt.getMarginBottom();
                        break;
                    case 2:
                    case 5:
                    case 8:
                        marginTop2 = (paddingBottomForMeasure - measuredHeight) - childAt.getMarginBottom();
                        break;
                    default:
                        marginTop = childAt.getMarginTop();
                        marginTop2 = marginTop + paddingTopForMeasure;
                        break;
                }
                childAt.layout(leftMarginWithDirection, marginTop2, measuredWidth + leftMarginWithDirection, measuredHeight + marginTop2);
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout
    public ViewGroup.LayoutParams generateLayoutParams(DXLayoutParamAttribute dXLayoutParamAttribute) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dXLayoutParamAttribute.widthAttr, dXLayoutParamAttribute.heightAttr);
        layoutParams.gravity = dXLayoutParamAttribute.layoutGravityAttr;
        return layoutParams;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout
    public ViewGroup.LayoutParams generateLayoutParams(@NonNull DXLayoutParamAttribute dXLayoutParamAttribute, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = dXLayoutParamAttribute.layoutGravityAttr;
        }
        layoutParams.width = dXLayoutParamAttribute.widthAttr;
        layoutParams.height = dXLayoutParamAttribute.heightAttr;
        return layoutParams;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout
    public ViewGroup.LayoutParams generateLayoutParamsWithButter(DXWidgetNode dXWidgetNode) {
        return new FrameLayout.LayoutParams(dXWidgetNode.getLayoutWidth(), dXWidgetNode.getLayoutHeight());
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        return new DXNativeFrameLayout(context);
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void setBackground(View view) {
        if (hasCornerRadius()) {
            DXNativeFrameLayout dXNativeFrameLayout = (DXNativeFrameLayout) view;
            CLipRadiusHandler cLipRadiusHandler = new CLipRadiusHandler();
            if (getCornerRadius() > 0) {
                cLipRadiusHandler.setRadius(view, getCornerRadius());
            } else {
                cLipRadiusHandler.setRadius(view, getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom());
            }
            dXNativeFrameLayout.setClipRadiusHandler(cLipRadiusHandler);
        } else {
            CLipRadiusHandler cLipRadiusHandler2 = ((DXNativeFrameLayout) view).getCLipRadiusHandler();
            if (cLipRadiusHandler2 != null) {
                cLipRadiusHandler2.setRadius(view, 0.0f);
            }
        }
        super.setBackground(view);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean supportReuse() {
        return getClass() == DXFrameLayoutWidgetNode.class;
    }
}
