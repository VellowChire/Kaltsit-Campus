package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.model.DXLayoutParamAttribute;
import com.taobao.android.dinamicx.view.CLipRadiusHandler;
import com.taobao.android.dinamicx.view.DXNativeLinearLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXLinearLayoutWidgetNode extends DXLayout implements Cloneable {
    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;
    private int mOrientation;
    int mTotalLength;

    public int getChildrenSkipCount(DXWidgetNode dXWidgetNode, int i) {
        return 0;
    }

    public int getLocationOffset(DXWidgetNode dXWidgetNode) {
        return 0;
    }

    public int measureNullChild(int i) {
        return 0;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int reusePoolMaxSize() {
        return 10;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new DXLinearLayoutWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new DXLinearLayoutWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        if (this.mOrientation == 1) {
            measureVertical(i, i2);
        } else {
            measureHorizontal(i, i2);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXLinearLayoutWidgetNode) {
            this.mOrientation = ((DXLinearLayoutWidgetNode) dXWidgetNode).mOrientation;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void measureVertical(int i, int i2) {
        int i3;
        int i4;
        int iMax;
        int i5;
        int iMax2;
        int i6;
        int i7;
        float f;
        int i8;
        int i9;
        int i10;
        int i11;
        DXWidgetNode dXWidgetNode;
        int i12;
        boolean z;
        int iMax3;
        int childrenSkipCount;
        int mode = DXWidgetNode.DXMeasureSpec.getMode(i);
        int mode2 = DXWidgetNode.DXMeasureSpec.getMode(i2);
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i13 = 0;
        int iMax4 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        boolean z2 = false;
        boolean z3 = false;
        float f2 = 0.0f;
        boolean z4 = true;
        while (true) {
            i3 = 2;
            i4 = iMax4;
            if (i15 >= virtualChildCount) {
                break;
            }
            DXWidgetNode childAt = getChildAt(i15);
            if (childAt == null) {
                this.mTotalLength += measureNullChild(i15);
            }
            if (childAt.getVisibility() == 2) {
                childrenSkipCount = i15 + getChildrenSkipCount(childAt, i15);
                iMax4 = i4;
            } else {
                float weight = (float) (((double) f2) + childAt.getWeight());
                if (childAt.getWeight() > 0.0d) {
                    childAt.layoutHeight = 0;
                }
                boolean z5 = childAt.layoutHeight == 0 && childAt.getWeight() > 0.0d;
                if (mode2 == 1073741824 && z5) {
                    int i17 = this.mTotalLength;
                    this.mTotalLength = Math.max(i17, i17 + childAt.getMarginTop() + childAt.getMarginBottom());
                    f = weight;
                    i8 = i13;
                    dXWidgetNode = childAt;
                    i10 = i14;
                    i11 = i15;
                    z2 = true;
                    i9 = i4;
                } else {
                    if (z5) {
                        childAt.layoutHeight = -2;
                    }
                    f = weight;
                    i8 = i13;
                    i9 = i4;
                    i10 = i14;
                    i11 = i15;
                    measureChildBeforeLayout(childAt, i15, i, 0, i2, weight == 0.0f ? this.mTotalLength : 0);
                    int measuredHeight = childAt.getMeasuredHeight();
                    dXWidgetNode = childAt;
                    if (z5) {
                        dXWidgetNode.layoutHeight = 0;
                        i16 += measuredHeight;
                    }
                    int i18 = this.mTotalLength;
                    this.mTotalLength = Math.max(i18, measuredHeight + i18 + dXWidgetNode.getMarginTop() + dXWidgetNode.getMarginBottom());
                }
                if (mode != 1073741824) {
                    i12 = -1;
                    if (dXWidgetNode.layoutWidth == -1) {
                        z = true;
                        z3 = true;
                    }
                    int marginLeft = dXWidgetNode.getMarginLeft() + dXWidgetNode.getMarginRight();
                    int measuredWidth = dXWidgetNode.getMeasuredWidth() + marginLeft;
                    int iMax5 = Math.max(i8, measuredWidth);
                    z4 = !z4 && dXWidgetNode.layoutWidth == i12;
                    if (dXWidgetNode.getWeight() <= 0.0d) {
                        if (!z) {
                            marginLeft = measuredWidth;
                        }
                        iMax4 = Math.max(i9, marginLeft);
                        iMax3 = i10;
                    } else {
                        int i19 = i9;
                        if (!z) {
                            marginLeft = measuredWidth;
                        }
                        iMax3 = Math.max(i10, marginLeft);
                        iMax4 = i19;
                    }
                    int i20 = i11;
                    childrenSkipCount = i20 + getChildrenSkipCount(dXWidgetNode, i20);
                    i13 = iMax5;
                    i14 = iMax3;
                    f2 = f;
                } else {
                    i12 = -1;
                }
                z = false;
                int marginLeft2 = dXWidgetNode.getMarginLeft() + dXWidgetNode.getMarginRight();
                int measuredWidth2 = dXWidgetNode.getMeasuredWidth() + marginLeft2;
                int iMax52 = Math.max(i8, measuredWidth2);
                if (z4) {
                    if (dXWidgetNode.getWeight() <= 0.0d) {
                    }
                    int i202 = i11;
                    childrenSkipCount = i202 + getChildrenSkipCount(dXWidgetNode, i202);
                    i13 = iMax52;
                    i14 = iMax3;
                    f2 = f;
                }
            }
            i15 = childrenSkipCount + 1;
        }
        int i21 = i14;
        int i22 = i13;
        int i23 = paddingTop + paddingBottom;
        int i24 = this.mTotalLength + i23;
        this.mTotalLength = i24;
        int iResolveSizeAndState = DXWidgetNode.resolveSizeAndState(Math.max(i24, getSuggestedMinimumHeight()), i2, 0);
        int i25 = ((16777215 & iResolveSizeAndState) - this.mTotalLength) + i16;
        if (z2 || (i25 != 0 && f2 > 0.0f)) {
            this.mTotalLength = 0;
            iMax = i22;
            int i26 = i21;
            int i27 = 0;
            while (i27 < virtualChildCount) {
                DXWidgetNode virtualChildAt = getVirtualChildAt(i27);
                if (virtualChildAt.getVisibility() == i3) {
                    i6 = virtualChildCount;
                } else {
                    double weight2 = virtualChildAt.getWeight();
                    if (weight2 > 0.0d) {
                        i6 = virtualChildCount;
                        double d = f2;
                        int i28 = (int) ((((double) i25) * weight2) / d);
                        i25 -= i28;
                        virtualChildAt.measure(DXLayout.getChildMeasureSpec(i, paddingLeft + paddingRight + virtualChildAt.getMarginLeft() + virtualChildAt.getMarginRight(), virtualChildAt.layoutWidth), DXWidgetNode.DXMeasureSpec.makeMeasureSpec(Math.max(0, i28), 1073741824));
                        f2 = (float) (d - weight2);
                    } else {
                        i6 = virtualChildCount;
                    }
                    int marginLeft3 = virtualChildAt.getMarginLeft() + virtualChildAt.getMarginRight();
                    int measuredWidth3 = virtualChildAt.getMeasuredWidth() + marginLeft3;
                    iMax = Math.max(iMax, measuredWidth3);
                    if (mode != 1073741824) {
                        i7 = -1;
                        if (virtualChildAt.layoutWidth != -1) {
                        }
                        int iMax6 = Math.max(i26, marginLeft3);
                        boolean z6 = !z4 && virtualChildAt.layoutWidth == i7;
                        int i29 = this.mTotalLength;
                        this.mTotalLength = Math.max(i29, virtualChildAt.getMeasuredHeight() + i29 + virtualChildAt.getMarginTop() + virtualChildAt.getMarginBottom() + getNextLocationOffset(virtualChildAt));
                        i26 = iMax6;
                        z4 = z6;
                    } else {
                        i7 = -1;
                    }
                    marginLeft3 = measuredWidth3;
                    int iMax62 = Math.max(i26, marginLeft3);
                    if (z4) {
                        int i292 = this.mTotalLength;
                        this.mTotalLength = Math.max(i292, virtualChildAt.getMeasuredHeight() + i292 + virtualChildAt.getMarginTop() + virtualChildAt.getMarginBottom() + getNextLocationOffset(virtualChildAt));
                        i26 = iMax62;
                        z4 = z6;
                    }
                }
                i27++;
                virtualChildCount = i6;
                i3 = 2;
            }
            i5 = virtualChildCount;
            this.mTotalLength += i23;
            iMax2 = i26;
        } else {
            iMax2 = Math.max(i21, i4);
            iMax = i22;
            i5 = virtualChildCount;
        }
        if (z4 || mode == 1073741824) {
            iMax2 = iMax;
        }
        setMeasuredDimension(DXWidgetNode.resolveSizeAndState(Math.max(iMax2 + paddingLeft + paddingRight, getSuggestedMinimumWidth()), i, 0), iResolveSizeAndState);
        if (z3) {
            forceUniformWidth(i5, i2);
        }
    }

    public void forceUniformWidth(int i, int i2) {
        int iMakeMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            DXWidgetNode virtualChildAt = getVirtualChildAt(i3);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 2 && virtualChildAt.layoutWidth == -1) {
                int i4 = virtualChildAt.layoutHeight;
                virtualChildAt.layoutHeight = virtualChildAt.getMeasuredHeight();
                measureChildWithMargins(virtualChildAt, iMakeMeasureSpec, 0, i2, 0);
                virtualChildAt.layoutHeight = i4;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void measureHorizontal(int i, int i2) {
        int i3;
        int iMax;
        int i4;
        int iMax2;
        byte b;
        int i5;
        float f;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z;
        int i11;
        int iMax3;
        int i12;
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = DXWidgetNode.DXMeasureSpec.getMode(i);
        int mode2 = DXWidgetNode.DXMeasureSpec.getMode(i2);
        boolean z2 = mode == 1073741824;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int childrenSkipCount = 0;
        int i16 = 0;
        boolean z3 = false;
        boolean z4 = false;
        float f2 = 0.0f;
        boolean z5 = true;
        while (true) {
            i3 = 2;
            if (childrenSkipCount >= virtualChildCount) {
                break;
            }
            DXWidgetNode virtualChildAt = getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt == null) {
                this.mTotalLength += measureNullChild(childrenSkipCount);
            } else if (virtualChildAt.getVisibility() == 2) {
                childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
            } else {
                float weight = (float) (((double) f2) + virtualChildAt.getWeight());
                if (virtualChildAt.getWeight() > 0.0d) {
                    virtualChildAt.layoutWidth = 0;
                }
                boolean z6 = virtualChildAt.layoutWidth == 0 && virtualChildAt.getWeight() > 0.0d;
                if (mode == 1073741824 && z6) {
                    if (z2) {
                        this.mTotalLength += virtualChildAt.getMarginLeft() + virtualChildAt.getMarginRight();
                    } else {
                        int i17 = this.mTotalLength;
                        this.mTotalLength = Math.max(i17, virtualChildAt.getMarginLeft() + i17 + virtualChildAt.getMarginRight());
                    }
                    f = weight;
                    i6 = i13;
                    i7 = i14;
                    i8 = i15;
                    i9 = childrenSkipCount;
                    z3 = true;
                } else {
                    if (z6) {
                        virtualChildAt.layoutWidth = -2;
                    }
                    f = weight;
                    i6 = i13;
                    i7 = i14;
                    i8 = i15;
                    i9 = childrenSkipCount;
                    measureChildBeforeLayout(virtualChildAt, childrenSkipCount, i, weight == 0.0f ? this.mTotalLength : 0, i2, 0);
                    int measuredWidth = virtualChildAt.getMeasuredWidth();
                    if (z6) {
                        virtualChildAt.layoutWidth = 0;
                        i16 += measuredWidth;
                    }
                    if (z2) {
                        this.mTotalLength += measuredWidth + virtualChildAt.getMarginLeft() + virtualChildAt.getMarginRight() + getNextLocationOffset(virtualChildAt);
                    } else {
                        int i18 = this.mTotalLength;
                        this.mTotalLength = Math.max(i18, measuredWidth + i18 + virtualChildAt.getMarginLeft() + virtualChildAt.getMarginRight() + getNextLocationOffset(virtualChildAt));
                    }
                }
                if (mode2 != 1073741824) {
                    i10 = -1;
                    if (virtualChildAt.layoutHeight == -1) {
                        z = true;
                        z4 = true;
                    }
                    int marginTop = virtualChildAt.getMarginTop() + virtualChildAt.getMarginBottom();
                    int measuredHeight = virtualChildAt.getMeasuredHeight() + marginTop;
                    int iMax4 = Math.max(i6, measuredHeight);
                    z5 = !z5 && virtualChildAt.layoutHeight == i10;
                    if (virtualChildAt.layoutWidth <= 0) {
                        if (!z) {
                            marginTop = measuredHeight;
                        }
                        iMax3 = Math.max(i7, marginTop);
                        i15 = i8;
                        i11 = i9;
                    } else {
                        int i19 = i7;
                        if (!z) {
                            marginTop = measuredHeight;
                        }
                        int iMax5 = Math.max(i8, marginTop);
                        i11 = i9;
                        i15 = iMax5;
                        iMax3 = i19;
                    }
                    childrenSkipCount = i11 + getChildrenSkipCount(virtualChildAt, i11);
                    i13 = iMax4;
                    i12 = 1;
                    i14 = iMax3;
                    f2 = f;
                    childrenSkipCount += i12;
                } else {
                    i10 = -1;
                }
                z = false;
                int marginTop2 = virtualChildAt.getMarginTop() + virtualChildAt.getMarginBottom();
                int measuredHeight2 = virtualChildAt.getMeasuredHeight() + marginTop2;
                int iMax42 = Math.max(i6, measuredHeight2);
                if (z5) {
                    if (virtualChildAt.layoutWidth <= 0) {
                    }
                    childrenSkipCount = i11 + getChildrenSkipCount(virtualChildAt, i11);
                    i13 = iMax42;
                    i12 = 1;
                    i14 = iMax3;
                    f2 = f;
                }
                childrenSkipCount += i12;
            }
            i12 = 1;
            childrenSkipCount += i12;
        }
        byte b2 = -1;
        int i20 = i14;
        int i21 = i13;
        int i22 = i15;
        int i23 = paddingLeft + paddingRight;
        int i24 = this.mTotalLength + i23;
        this.mTotalLength = i24;
        int iResolveSizeAndState = DXWidgetNode.resolveSizeAndState(Math.max(i24, getSuggestedMinimumWidth()), i, 0);
        int i25 = ((16777215 & iResolveSizeAndState) - this.mTotalLength) + i16;
        if (z3 || (i25 != 0 && f2 > 0.0f)) {
            this.mTotalLength = 0;
            int i26 = i22;
            int i27 = 0;
            iMax = -1;
            while (i27 < virtualChildCount) {
                DXWidgetNode virtualChildAt2 = getVirtualChildAt(i27);
                if (virtualChildAt2 == null) {
                    b = b2;
                    i5 = virtualChildCount;
                } else if (virtualChildAt2.getVisibility() == i3) {
                    i5 = virtualChildCount;
                    b = -1;
                } else {
                    double weight2 = virtualChildAt2.getWeight();
                    if (weight2 > 0.0d) {
                        i5 = virtualChildCount;
                        double d = f2;
                        int i28 = (int) ((((double) i25) * weight2) / d);
                        i25 -= i28;
                        virtualChildAt2.measure(DXWidgetNode.DXMeasureSpec.makeMeasureSpec(Math.max(0, i28), 1073741824), DXLayout.getChildMeasureSpec(i2, paddingTop + paddingBottom + virtualChildAt2.getMarginTop() + virtualChildAt2.getMarginBottom(), virtualChildAt2.layoutHeight));
                        f2 = (float) (d - weight2);
                    } else {
                        i5 = virtualChildCount;
                    }
                    if (z2) {
                        this.mTotalLength += virtualChildAt2.getMeasuredWidth() + virtualChildAt2.getMarginLeft() + virtualChildAt2.getMarginRight() + getNextLocationOffset(virtualChildAt2);
                    } else {
                        int i29 = this.mTotalLength;
                        this.mTotalLength = Math.max(i29, virtualChildAt2.getMeasuredWidth() + i29 + virtualChildAt2.getMarginLeft() + virtualChildAt2.getMarginRight() + getNextLocationOffset(virtualChildAt2));
                    }
                    boolean z7 = mode2 != 1073741824 && virtualChildAt2.layoutHeight == -1;
                    int marginTop3 = virtualChildAt2.getMarginTop() + virtualChildAt2.getMarginBottom();
                    int measuredHeight3 = virtualChildAt2.getMeasuredHeight() + marginTop3;
                    iMax = Math.max(iMax, measuredHeight3);
                    if (!z7) {
                        marginTop3 = measuredHeight3;
                    }
                    int iMax6 = Math.max(i26, marginTop3);
                    if (z5) {
                        b = -1;
                        boolean z8 = virtualChildAt2.layoutHeight == -1;
                        i26 = iMax6;
                        z5 = z8;
                    } else {
                        b = -1;
                    }
                    i26 = iMax6;
                    z5 = z8;
                }
                i27++;
                b2 = b;
                virtualChildCount = i5;
                i3 = 2;
            }
            i4 = virtualChildCount;
            this.mTotalLength += i23;
            iMax2 = i26;
        } else {
            iMax2 = Math.max(i22, i20);
            iMax = i21;
            i4 = virtualChildCount;
        }
        if (z5 || mode2 == 1073741824) {
            iMax2 = iMax;
        }
        setMeasuredDimension(iResolveSizeAndState, DXWidgetNode.resolveSizeAndState(Math.max(iMax2 + paddingTop + paddingBottom, getSuggestedMinimumHeight()), i2, 0));
        if (z4) {
            forceUniformHeight(i4, i);
        }
    }

    public void forceUniformHeight(int i, int i2) {
        int iMakeMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            DXWidgetNode virtualChildAt = getVirtualChildAt(i3);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 2 && virtualChildAt.layoutHeight == -1) {
                int i4 = virtualChildAt.layoutWidth;
                virtualChildAt.layoutWidth = virtualChildAt.getMeasuredWidth();
                measureChildWithMargins(virtualChildAt, i2, 0, iMakeMeasureSpec, 0);
                virtualChildAt.layoutWidth = i4;
            }
        }
    }

    public void measureChildBeforeLayout(DXWidgetNode dXWidgetNode, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(dXWidgetNode, i2, i3, i4, i5);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.mOrientation == 1) {
            layoutVertical(i, i2, i3, i4);
        } else {
            layoutHorizontal(i, i2, i3, i4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void layoutVertical(int i, int i2, int i3, int i4) {
        int paddingTop;
        int paddingLeftWithDirection;
        int rightMarginWithDirection;
        int paddingLeftWithDirection2;
        int direction = getDirection();
        int i5 = i3 - i;
        int paddingRightWithDirection = i5 - getPaddingRightWithDirection();
        int paddingLeftWithDirection3 = (i5 - getPaddingLeftWithDirection()) - getPaddingRightWithDirection();
        int virtualChildCount = getVirtualChildCount();
        int childGravity = getChildGravity();
        if (childGravity == 1) {
            paddingTop = getPaddingTop() + (((i4 - i2) - this.mTotalLength) / 2);
        } else if (childGravity == 2) {
            paddingTop = ((getPaddingTop() + i4) - i2) - this.mTotalLength;
        } else if (childGravity != 4) {
            if (childGravity != 5) {
                if (childGravity != 7) {
                    if (childGravity != 8) {
                        paddingTop = getPaddingTop();
                    }
                }
            }
        }
        if (this.isEnableButter) {
            paddingTop += i2;
        }
        int childrenSkipCount = 0;
        while (childrenSkipCount < virtualChildCount) {
            DXWidgetNode virtualChildAt = getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt == null) {
                paddingTop += measureNullChild(childrenSkipCount);
            } else if (virtualChildAt.getVisibility() != 2) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight = virtualChildAt.getMeasuredHeight();
                int layoutGravity = virtualChildAt.getLayoutGravity();
                if ((virtualChildAt.propertyInitFlag & 1) == 0 && layoutGravity == 0) {
                    layoutGravity = getChildGravity();
                }
                switch (DXWidgetNode.getAbsoluteGravity(layoutGravity, direction)) {
                    case 3:
                    case 4:
                    case 5:
                        paddingLeftWithDirection = getPaddingLeftWithDirection() + ((paddingLeftWithDirection3 - measuredWidth) / 2) + virtualChildAt.getLeftMarginWithDirection();
                        rightMarginWithDirection = virtualChildAt.getRightMarginWithDirection();
                        paddingLeftWithDirection2 = paddingLeftWithDirection - rightMarginWithDirection;
                        break;
                    case 6:
                    case 7:
                    case 8:
                        paddingLeftWithDirection = paddingRightWithDirection - measuredWidth;
                        rightMarginWithDirection = virtualChildAt.getRightMarginWithDirection();
                        paddingLeftWithDirection2 = paddingLeftWithDirection - rightMarginWithDirection;
                        break;
                    default:
                        paddingLeftWithDirection2 = getPaddingLeftWithDirection() + virtualChildAt.getLeftMarginWithDirection();
                        break;
                }
                if (this.isEnableButter) {
                    paddingLeftWithDirection2 += i;
                }
                int marginTop = paddingTop + virtualChildAt.getMarginTop();
                setChildFrame(virtualChildAt, paddingLeftWithDirection2, marginTop + getLocationOffset(virtualChildAt), measuredWidth, measuredHeight);
                int marginBottom = marginTop + measuredHeight + virtualChildAt.getMarginBottom() + getNextLocationOffset(virtualChildAt);
                childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                paddingTop = marginBottom;
            }
            childrenSkipCount++;
        }
    }

    private void setChildFrame(DXWidgetNode dXWidgetNode, int i, int i2, int i3, int i4) {
        dXWidgetNode.layout(i, i2, i3 + i, i4 + i2);
    }

    public void layoutHorizontal(int i, int i2, int i3, int i4) {
        int paddingLeftWithDirection;
        int i5;
        int i6;
        int marginTop;
        int marginTop2;
        int marginBottom;
        boolean zIsLayoutRtl = isLayoutRtl();
        int paddingTop = getPaddingTop();
        int i7 = i4 - i2;
        int paddingBottom = i7 - getPaddingBottom();
        int paddingBottom2 = (i7 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i8 = 2;
        switch (DXWidgetNode.getAbsoluteGravity(getChildGravity(), getDirection())) {
            case 3:
            case 4:
            case 5:
                paddingLeftWithDirection = getPaddingLeftWithDirection() + (((i3 - i) - this.mTotalLength) / 2);
                break;
            case 6:
            case 7:
            case 8:
                paddingLeftWithDirection = ((getPaddingLeftWithDirection() + i3) - i) - this.mTotalLength;
                break;
            default:
                paddingLeftWithDirection = getPaddingLeftWithDirection();
                break;
        }
        if (this.isEnableButter) {
            paddingLeftWithDirection += i;
        }
        if (zIsLayoutRtl) {
            i5 = virtualChildCount - 1;
            i6 = -1;
        } else {
            i5 = 0;
            i6 = 1;
        }
        int childrenSkipCount = 0;
        while (childrenSkipCount < virtualChildCount) {
            int i9 = i5 + (i6 * childrenSkipCount);
            DXWidgetNode virtualChildAt = getVirtualChildAt(i9);
            if (virtualChildAt == null) {
                paddingLeftWithDirection += measureNullChild(i9);
            } else if (virtualChildAt.getVisibility() != i8) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight = virtualChildAt.getMeasuredHeight();
                int layoutGravity = virtualChildAt.getLayoutGravity();
                if ((virtualChildAt.propertyInitFlag & 1) == 0 && layoutGravity == 0) {
                    layoutGravity = getChildGravity();
                }
                switch (layoutGravity) {
                    case 0:
                    case 3:
                    case 6:
                        marginTop = virtualChildAt.getMarginTop() + paddingTop;
                        break;
                    case 1:
                    case 4:
                    case 7:
                        marginTop2 = ((paddingBottom2 - measuredHeight) / i8) + paddingTop + virtualChildAt.getMarginTop();
                        marginBottom = virtualChildAt.getMarginBottom();
                        marginTop = marginTop2 - marginBottom;
                        break;
                    case 2:
                    case 5:
                    case 8:
                        marginTop2 = paddingBottom - measuredHeight;
                        marginBottom = virtualChildAt.getMarginBottom();
                        marginTop = marginTop2 - marginBottom;
                        break;
                    default:
                        marginTop = paddingTop;
                        break;
                }
                if (this.isEnableButter) {
                    marginTop += i2;
                }
                int leftMarginWithDirection = paddingLeftWithDirection + virtualChildAt.getLeftMarginWithDirection();
                setChildFrame(virtualChildAt, leftMarginWithDirection + getLocationOffset(virtualChildAt), marginTop, measuredWidth, measuredHeight);
                int rightMarginWithDirection = leftMarginWithDirection + measuredWidth + virtualChildAt.getRightMarginWithDirection() + getNextLocationOffset(virtualChildAt);
                childrenSkipCount += getChildrenSkipCount(virtualChildAt, i9);
                paddingLeftWithDirection = rightMarginWithDirection;
            }
            childrenSkipCount++;
            i8 = 2;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (-7199229155167727177L == j) {
            this.mOrientation = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout
    public ViewGroup.LayoutParams generateLayoutParams(DXLayoutParamAttribute dXLayoutParamAttribute) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dXLayoutParamAttribute.widthAttr, dXLayoutParamAttribute.heightAttr);
        layoutParams.gravity = dXLayoutParamAttribute.layoutGravityAttr;
        return layoutParams;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout
    public ViewGroup.LayoutParams generateLayoutParams(@NonNull DXLayoutParamAttribute dXLayoutParamAttribute, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).gravity = dXLayoutParamAttribute.layoutGravityAttr;
        }
        layoutParams.width = dXLayoutParamAttribute.widthAttr;
        layoutParams.height = dXLayoutParamAttribute.heightAttr;
        return layoutParams;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout
    public ViewGroup.LayoutParams generateLayoutParamsWithButter(DXWidgetNode dXWidgetNode) {
        return new LinearLayout.LayoutParams(dXWidgetNode.getLayoutWidth(), dXWidgetNode.getLayoutHeight());
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        if (view != null && (view instanceof LinearLayout)) {
            ((LinearLayout) view).setOrientation(this.mOrientation);
        }
        super.onRenderView(context, view);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        return new DXNativeLinearLayout(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void setBackground(View view) {
        if (view instanceof DXNativeLinearLayout) {
            if (hasCornerRadius()) {
                DXNativeLinearLayout dXNativeLinearLayout = (DXNativeLinearLayout) view;
                CLipRadiusHandler cLipRadiusHandler = new CLipRadiusHandler();
                int cornerRadius = getCornerRadius();
                if (cornerRadius > 0) {
                    cLipRadiusHandler.setRadius(view, cornerRadius);
                } else {
                    cLipRadiusHandler.setRadius(view, getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom());
                }
                dXNativeLinearLayout.setClipRadiusHandler(cLipRadiusHandler);
            } else {
                CLipRadiusHandler cLipRadiusHandler2 = ((DXNativeLinearLayout) view).getCLipRadiusHandler();
                if (cLipRadiusHandler2 != null) {
                    cLipRadiusHandler2.setRadius(view, 0.0f);
                }
            }
        }
        super.setBackground(view);
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public void setOrientation(int i) {
        this.mOrientation = i;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean supportReuse() {
        return getClass() == DXLinearLayoutWidgetNode.class;
    }
}
