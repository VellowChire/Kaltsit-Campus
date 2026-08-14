package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.view.View;
import com.alibaba.fastjson.JSONArray;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.model.DXScreenConfig;
import com.taobao.android.dinamicx.view.DXNativeGridLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXGridLayoutWidgetNode extends DXFrameLayoutWidgetNode {
    public static final long DXGRIDLAYOUT_MAXCOLCOUNT = -7092152831124183944L;
    public static final long DXGRIDLAYOUT_MAXROWCOUNT = -8743048525866445678L;
    public static final long DXGRIDLAYOUT_MINCOLCOUNT = -787266499800216458L;
    public static final long DXGRIDLAYOUT_MINROWCOUNT = -2438162194542478192L;
    public static final long DXGRIDLAYOUT_ORIENTATION = -7199229155167727177L;
    public static final int DXGRIDLAYOUT_ORIENTATION_HORIZONTAL = 0;
    public static final int DXGRIDLAYOUT_ORIENTATION_VERTICAL = 1;
    public static final long DX_GRID_LAYOUT = 7789579202915247118L;
    public static final long DX_GRID_LAYOUT_COLUMN_COUNT = 4480460401770252962L;
    public static final long DX_GRID_LAYOUT_COLUMN_SPACING = -7076735627431451296L;
    public static final long DX_GRID_LAYOUT_ITEM_HEIGHT = -889779179579457774L;
    public static final long DX_GRID_LAYOUT_ITEM_WIDTH = -5480582194049152328L;
    public static final long DX_GRID_LAYOUT_LINE_COLOR = -1442755333969665872L;
    public static final long DX_GRID_LAYOUT_LINE_WIDTH = -1442710627541559887L;
    public static final long DX_GRID_LAYOUT_NEED_SEPARATOR = -7975214338005072550L;
    public static final long DX_GRID_LAYOUT_ROW_COUNT = 6173497815537313897L;
    public static final long DX_GRID_LAYOUT_ROW_SPACING = -5965488911581852121L;
    private int columnSpacing;
    private int itemHeight;
    private int itemWidth;
    private float[] linePts;
    private int rowSpacing;
    private int columnCount = 0;
    private int lineColor = -8421505;
    private int lineWidth = DXScreenTool.getPx(getEngine(), DinamicXEngine.getApplicationContext(), "0.5np", 0);
    private boolean needSeparator = false;
    private int rowCount = 0;
    private int measuredRowCount = 0;
    private int measuredColumnCount = 0;
    private int orientation = 0;
    private int maxColCount = -1;
    private int maxRowCount = -1;
    private int minColCount = -1;
    private int minRowCount = -1;

    private int getColSpan(int i) {
        return i == 1 ? 2 : 1;
    }

    @Override // com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public int reusePoolMaxSize() {
        return 3;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXGridLayoutWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXGridLayoutWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        return new DXNativeGridLayout(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout
    public boolean checkLayoutFlat() {
        return this.needSeparator || super.checkLayoutFlat();
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode == null || !(dXWidgetNode instanceof DXGridLayoutWidgetNode)) {
            return;
        }
        super.onClone(dXWidgetNode, z);
        DXGridLayoutWidgetNode dXGridLayoutWidgetNode = (DXGridLayoutWidgetNode) dXWidgetNode;
        this.columnCount = dXGridLayoutWidgetNode.columnCount;
        this.columnSpacing = dXGridLayoutWidgetNode.columnSpacing;
        this.itemHeight = dXGridLayoutWidgetNode.itemHeight;
        this.itemWidth = dXGridLayoutWidgetNode.itemWidth;
        this.lineColor = dXGridLayoutWidgetNode.lineColor;
        this.lineWidth = dXGridLayoutWidgetNode.lineWidth;
        this.needSeparator = dXGridLayoutWidgetNode.needSeparator;
        this.rowCount = dXGridLayoutWidgetNode.rowCount;
        this.rowSpacing = dXGridLayoutWidgetNode.rowSpacing;
        this.linePts = dXGridLayoutWidgetNode.linePts;
        this.measuredRowCount = dXGridLayoutWidgetNode.measuredRowCount;
        this.orientation = dXGridLayoutWidgetNode.orientation;
        this.maxColCount = dXGridLayoutWidgetNode.maxColCount;
        this.minColCount = dXGridLayoutWidgetNode.minColCount;
        this.maxRowCount = dXGridLayoutWidgetNode.maxRowCount;
        this.minRowCount = dXGridLayoutWidgetNode.minRowCount;
    }

    @Override // com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        if (this.orientation == 1) {
            measureVertical(i, i2);
        } else {
            measureHorizontal(i, i2);
        }
    }

    public void measureVertical(int i, int i2) {
        int size;
        int size2;
        int i3;
        int virtualChildCount = getVirtualChildCount();
        int iMakeMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(this.itemWidth, 1073741824);
        DXWidgetNode.DXMeasureSpec.makeMeasureSpec(this.itemHeight, 1073741824);
        int i4 = 0;
        for (int i5 = 0; i5 < virtualChildCount; i5++) {
            DXWidgetNode childAt = getChildAt(i5);
            int rowSpan = getRowSpan(childAt);
            measureChildWithMargins(childAt, iMakeMeasureSpec, 0, DXWidgetNode.DXMeasureSpec.makeMeasureSpec((this.itemHeight * rowSpan) + ((rowSpan - 1) * this.rowSpacing), 1073741824), 0);
        }
        int mode = DXWidgetNode.DXMeasureSpec.getMode(i);
        int mode2 = DXWidgetNode.DXMeasureSpec.getMode(i2);
        boolean z = mode != 1073741824;
        boolean z2 = mode2 != 1073741824;
        if (this.rowCount > 0 && (i4 = this.columnCount) <= 0) {
            int iCalculateColumnCount = calculateColumnCount();
            int i6 = this.rowCount;
            if (iCalculateColumnCount % i6 == 0) {
                i3 = iCalculateColumnCount / i6;
            } else {
                i3 = (iCalculateColumnCount / i6) + 1;
            }
            i4 = i3;
            int i7 = this.maxColCount;
            if (i7 <= 0 || i7 <= this.minColCount || i4 <= i7) {
                int i8 = this.minColCount;
                if (i8 > 0 && ((i7 < 0 || i7 > i8) && i4 < i8)) {
                    i4 = i8;
                }
            } else {
                i4 = i7;
            }
        }
        this.measuredColumnCount = i4;
        if (z || z2) {
            if (!z) {
                size = DXWidgetNode.DXMeasureSpec.getSize(i);
            } else if (i4 > 0) {
                size = (this.itemWidth * i4) + (this.columnSpacing * (i4 - 1)) + getPaddingLeft() + getPaddingRight();
            } else {
                size = getPaddingLeft() + getPaddingRight();
            }
            if (z2) {
                int i9 = this.rowCount;
                if (i9 > 0) {
                    size2 = getPaddingTop() + getPaddingBottom() + (this.itemHeight * i9) + (this.rowSpacing * (i9 - 1));
                } else {
                    size2 = getPaddingTop() + getPaddingBottom();
                }
            } else {
                size2 = DXWidgetNode.DXMeasureSpec.getSize(i2);
            }
        } else {
            size = DXWidgetNode.DXMeasureSpec.getSize(i);
            size2 = DXWidgetNode.DXMeasureSpec.getSize(i2);
        }
        setMeasuredDimension(DXWidgetNode.resolveSize(size, i), DXWidgetNode.resolveSize(size2, i2));
    }

    public void measureHorizontal(int i, int i2) {
        int size;
        int size2;
        int i3;
        int virtualChildCount = getVirtualChildCount();
        DXWidgetNode.DXMeasureSpec.makeMeasureSpec(this.itemWidth, 1073741824);
        int iMakeMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(this.itemHeight, 1073741824);
        int i4 = 0;
        for (int i5 = 0; i5 < virtualChildCount; i5++) {
            DXWidgetNode childAt = getChildAt(i5);
            int colSpan = getColSpan(childAt);
            measureChildWithMargins(childAt, DXWidgetNode.DXMeasureSpec.makeMeasureSpec((this.itemWidth * colSpan) + ((colSpan - 1) * this.columnSpacing), 1073741824), 0, iMakeMeasureSpec, 0);
        }
        int mode = DXWidgetNode.DXMeasureSpec.getMode(i);
        int mode2 = DXWidgetNode.DXMeasureSpec.getMode(i2);
        boolean z = mode != 1073741824;
        boolean z2 = mode2 != 1073741824;
        if (this.columnCount > 0 && (i4 = this.rowCount) <= 0) {
            int iCalculateRowCount = calculateRowCount();
            int i6 = this.columnCount;
            if (iCalculateRowCount % i6 == 0) {
                i3 = iCalculateRowCount / i6;
            } else {
                i3 = (iCalculateRowCount / i6) + 1;
            }
            i4 = i3;
            int i7 = this.maxRowCount;
            int i8 = this.minRowCount;
            if (i8 > 0 && ((i7 < 0 || i7 > i8) && i4 < i8)) {
                i4 = i8;
            }
        }
        this.measuredRowCount = i4;
        if (z || z2) {
            if (z) {
                int i9 = this.columnCount;
                if (i9 > 0) {
                    size = (this.itemWidth * i9) + (this.columnSpacing * (i9 - 1)) + getPaddingLeft() + getPaddingRight();
                } else {
                    size = getPaddingLeft() + getPaddingRight();
                }
            } else {
                size = DXWidgetNode.DXMeasureSpec.getSize(i);
            }
            if (!z2) {
                size2 = DXWidgetNode.DXMeasureSpec.getSize(i2);
            } else if (i4 > 0) {
                size2 = (this.itemHeight * i4) + (this.rowSpacing * (i4 - 1)) + getPaddingTop() + getPaddingBottom();
            } else {
                size2 = getPaddingTop() + getPaddingBottom();
            }
        } else {
            size = DXWidgetNode.DXMeasureSpec.getSize(i);
            size2 = DXWidgetNode.DXMeasureSpec.getSize(i2);
        }
        setMeasuredDimension(DXWidgetNode.resolveSize(size, i), DXWidgetNode.resolveSize(size2, i2));
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout
    public void measureChildWithMargins(DXWidgetNode dXWidgetNode, int i, int i2, int i3, int i4) {
        dXWidgetNode.measure(DXLayout.getChildMeasureSpec(i, dXWidgetNode.getMarginLeft() + dXWidgetNode.getMarginRight() + i2, dXWidgetNode.layoutWidth), DXLayout.getChildMeasureSpec(i3, dXWidgetNode.getMarginTop() + dXWidgetNode.getMarginBottom() + i4, dXWidgetNode.layoutHeight));
    }

    @Override // com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.orientation == 1) {
            layoutVertical(z, i, i2, i3, i4);
        } else {
            layoutHorizontal(z, i, i2, i3, i4);
        }
        processLine();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void layoutHorizontal(boolean z, int i, int i2, int i3, int i4) {
        int leftMarginWithDirection;
        int rightMarginWithDirection;
        int leftMarginWithDirection2;
        int marginTop;
        int marginBottom;
        int marginTop2;
        if (this.columnCount <= 0 || this.itemWidth <= 0 || this.itemHeight <= 0) {
            this.linePts = null;
            return;
        }
        int virtualChildCount = getVirtualChildCount();
        int colSpan = 0;
        for (int i5 = 0; i5 < virtualChildCount; i5++) {
            DXWidgetNode virtualChildAt = getVirtualChildAt(i5);
            int i6 = this.columnCount;
            int i7 = colSpan / i6;
            int i8 = colSpan % i6;
            if (i8 > 0) {
                int colSpan2 = getColSpan(virtualChildAt) + i8;
                int i9 = this.columnCount;
                if (colSpan2 > i9) {
                    colSpan += i9 - i8;
                    i7++;
                    if (i7 > this.measuredRowCount) {
                        return;
                    } else {
                        i8 = 0;
                    }
                }
            }
            colSpan += getColSpan(virtualChildAt);
            int paddingTop = (this.itemHeight * i7) + (i7 * this.rowSpacing) + getPaddingTop();
            int paddingLeft = (this.itemWidth * i8) + (i8 * this.columnSpacing) + getPaddingLeft();
            int colSpan3 = getColSpan(virtualChildAt);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 2) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight = virtualChildAt.getMeasuredHeight();
                int layoutGravity = virtualChildAt.getLayoutGravity();
                if (layoutGravity == 0 && (virtualChildAt.propertyInitFlag & 1) == 0) {
                    layoutGravity = getChildGravity();
                }
                int absoluteGravity = DXWidgetNode.getAbsoluteGravity(layoutGravity, getDirection());
                switch (absoluteGravity) {
                    case 3:
                    case 4:
                    case 5:
                        leftMarginWithDirection = ((((this.itemWidth * colSpan3) + ((colSpan3 - 1) * this.columnSpacing)) - measuredWidth) / 2) + virtualChildAt.getLeftMarginWithDirection();
                        rightMarginWithDirection = virtualChildAt.getRightMarginWithDirection();
                        leftMarginWithDirection2 = paddingLeft + (leftMarginWithDirection - rightMarginWithDirection);
                        break;
                    case 6:
                    case 7:
                    case 8:
                        leftMarginWithDirection = ((this.itemWidth * colSpan3) + ((colSpan3 - 1) * this.columnSpacing)) - measuredWidth;
                        rightMarginWithDirection = virtualChildAt.getRightMarginWithDirection();
                        leftMarginWithDirection2 = paddingLeft + (leftMarginWithDirection - rightMarginWithDirection);
                        break;
                    default:
                        leftMarginWithDirection2 = paddingLeft + virtualChildAt.getLeftMarginWithDirection();
                        break;
                }
                if (absoluteGravity == 1) {
                    marginTop = ((this.itemHeight - measuredHeight) / 2) + virtualChildAt.getMarginTop();
                    marginBottom = virtualChildAt.getMarginBottom();
                    marginTop2 = marginTop - marginBottom;
                    int i10 = paddingTop + marginTop2;
                    if (this.isEnableButter) {
                        leftMarginWithDirection2 += i;
                        i10 += i2;
                    }
                    virtualChildAt.layout(leftMarginWithDirection2, i10, measuredWidth + leftMarginWithDirection2, measuredHeight + i10);
                } else {
                    if (absoluteGravity != 2) {
                        if (absoluteGravity != 4) {
                            if (absoluteGravity != 5) {
                                if (absoluteGravity != 7) {
                                    if (absoluteGravity != 8) {
                                        marginTop2 = virtualChildAt.getMarginTop();
                                        int i102 = paddingTop + marginTop2;
                                        if (this.isEnableButter) {
                                        }
                                        virtualChildAt.layout(leftMarginWithDirection2, i102, measuredWidth + leftMarginWithDirection2, measuredHeight + i102);
                                    }
                                }
                            }
                        }
                        marginTop = ((this.itemHeight - measuredHeight) / 2) + virtualChildAt.getMarginTop();
                        marginBottom = virtualChildAt.getMarginBottom();
                        marginTop2 = marginTop - marginBottom;
                        int i1022 = paddingTop + marginTop2;
                        if (this.isEnableButter) {
                        }
                        virtualChildAt.layout(leftMarginWithDirection2, i1022, measuredWidth + leftMarginWithDirection2, measuredHeight + i1022);
                    }
                    marginTop = this.itemHeight - measuredHeight;
                    marginBottom = virtualChildAt.getMarginBottom();
                    marginTop2 = marginTop - marginBottom;
                    int i10222 = paddingTop + marginTop2;
                    if (this.isEnableButter) {
                    }
                    virtualChildAt.layout(leftMarginWithDirection2, i10222, measuredWidth + leftMarginWithDirection2, measuredHeight + i10222);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void layoutVertical(boolean z, int i, int i2, int i3, int i4) {
        int marginTop;
        int marginBottom;
        int rightMarginWithDirection;
        int marginLeft;
        if (this.rowCount <= 0 || this.itemWidth <= 0 || this.itemHeight <= 0) {
            this.linePts = null;
            return;
        }
        int virtualChildCount = getVirtualChildCount();
        int rowSpan = 0;
        for (int i5 = 0; i5 < virtualChildCount; i5++) {
            DXWidgetNode virtualChildAt = getVirtualChildAt(i5);
            int i6 = this.rowCount;
            int i7 = rowSpan / i6;
            int i8 = rowSpan % i6;
            if (i8 > 0) {
                int rowSpan2 = getRowSpan(virtualChildAt) + i8;
                int i9 = this.rowCount;
                if (rowSpan2 > i9) {
                    rowSpan += i9 - i8;
                    i7++;
                    if (i7 > this.measuredColumnCount) {
                        return;
                    } else {
                        i8 = 0;
                    }
                }
            }
            rowSpan += getRowSpan(virtualChildAt);
            int paddingTop = (this.itemHeight * i8) + (i8 * this.rowSpacing) + getPaddingTop();
            int paddingLeft = (this.itemWidth * i7) + (i7 * this.columnSpacing) + getPaddingLeft();
            int rowSpan3 = getRowSpan(virtualChildAt);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 2) {
                int measuredWidth = virtualChildAt.getMeasuredWidth();
                int measuredHeight = virtualChildAt.getMeasuredHeight();
                int layoutGravity = virtualChildAt.getLayoutGravity();
                if (layoutGravity == 0 && (virtualChildAt.propertyInitFlag & 1) == 0) {
                    layoutGravity = getChildGravity();
                }
                int absoluteGravity = DXWidgetNode.getAbsoluteGravity(layoutGravity, getDirection());
                if (absoluteGravity == 1) {
                    marginTop = (((this.itemHeight * rowSpan3) + ((rowSpan3 - 1) * this.rowSpacing)) / 2) + virtualChildAt.getMarginTop();
                    marginBottom = virtualChildAt.getMarginBottom();
                    rightMarginWithDirection = paddingTop + (marginTop - marginBottom);
                    switch (absoluteGravity) {
                        case 3:
                        case 4:
                        case 5:
                            marginLeft = (((this.itemWidth - measuredWidth) / 2) + virtualChildAt.getMarginLeft()) - virtualChildAt.getMarginRight();
                            paddingLeft += marginLeft;
                            break;
                        case 6:
                        case 7:
                        case 8:
                            rightMarginWithDirection += (this.itemWidth - measuredWidth) - virtualChildAt.getRightMarginWithDirection();
                            break;
                        default:
                            marginLeft = virtualChildAt.getLeftMarginWithDirection();
                            paddingLeft += marginLeft;
                            break;
                    }
                    if (this.isEnableButter) {
                        paddingLeft += i;
                        rightMarginWithDirection += i2;
                    }
                    virtualChildAt.layout(paddingLeft, rightMarginWithDirection, measuredWidth + paddingLeft, measuredHeight + rightMarginWithDirection);
                } else {
                    if (absoluteGravity != 2) {
                        if (absoluteGravity != 4) {
                            if (absoluteGravity != 5) {
                                if (absoluteGravity != 7) {
                                    if (absoluteGravity != 8) {
                                        rightMarginWithDirection = paddingTop + virtualChildAt.getMarginTop();
                                        switch (absoluteGravity) {
                                        }
                                        if (this.isEnableButter) {
                                        }
                                        virtualChildAt.layout(paddingLeft, rightMarginWithDirection, measuredWidth + paddingLeft, measuredHeight + rightMarginWithDirection);
                                    }
                                }
                            }
                        }
                        marginTop = (((this.itemHeight * rowSpan3) + ((rowSpan3 - 1) * this.rowSpacing)) / 2) + virtualChildAt.getMarginTop();
                        marginBottom = virtualChildAt.getMarginBottom();
                        rightMarginWithDirection = paddingTop + (marginTop - marginBottom);
                        switch (absoluteGravity) {
                        }
                        if (this.isEnableButter) {
                        }
                        virtualChildAt.layout(paddingLeft, rightMarginWithDirection, measuredWidth + paddingLeft, measuredHeight + rightMarginWithDirection);
                    }
                    marginTop = (this.itemHeight * rowSpan3) + ((rowSpan3 - 1) * this.rowSpacing);
                    marginBottom = virtualChildAt.getMarginBottom();
                    rightMarginWithDirection = paddingTop + (marginTop - marginBottom);
                    switch (absoluteGravity) {
                    }
                    if (this.isEnableButter) {
                    }
                    virtualChildAt.layout(paddingLeft, rightMarginWithDirection, measuredWidth + paddingLeft, measuredHeight + rightMarginWithDirection);
                }
            }
        }
    }

    public void processLine() {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        if (this.needSeparator) {
            int i = this.columnCount - 1;
            int i2 = this.measuredRowCount;
            int i3 = i + (i2 - 1);
            int i4 = this.orientation;
            if (i4 == 1) {
                i3 = (this.rowCount - 1) + (this.measuredColumnCount - 1);
            }
            float[] fArr = new float[i3 * 4];
            int i5 = i2 - 1;
            if (i4 == 1) {
                i5 = this.rowCount - 1;
            }
            int i6 = 0;
            int i7 = 0;
            while (i6 < i5) {
                fArr[i7] = paddingLeft;
                int i8 = i6 + 1;
                int i9 = this.itemHeight * i8;
                int i10 = this.rowSpacing;
                fArr[i7 + 1] = i9 + (i6 * i10) + (i10 / 2) + paddingTop;
                int i11 = i7 + 3;
                fArr[i7 + 2] = getMeasuredWidth() - paddingRight;
                i7 += 4;
                int i12 = this.itemHeight * i8;
                int i13 = this.rowSpacing;
                fArr[i11] = i12 + (i6 * i13) + (i13 / 2) + paddingTop;
                i6 = i8;
            }
            int i14 = this.columnCount - 1;
            if (this.orientation == 1) {
                i14 = this.measuredColumnCount - 1;
            }
            for (int i15 = 0; i15 < i14; i15++) {
                int i16 = this.itemWidth;
                int i17 = this.columnSpacing;
                fArr[i7] = (r9 * i16) + (i15 * i17) + (i17 / 2) + paddingLeft;
                fArr[i7 + 1] = paddingTop;
                int i18 = i7 + 3;
                fArr[i7 + 2] = (i16 * r9) + (i15 * i17) + (i17 / 2) + paddingLeft;
                i7 += 4;
                fArr[i18] = getMeasuredHeight() - paddingBottom;
            }
            this.linePts = fArr;
            int iMin = Math.min(this.columnSpacing, this.rowSpacing);
            if (this.lineWidth > iMin) {
                this.lineWidth = iMin;
            }
            setDisableFlatten(true);
            return;
        }
        this.linePts = null;
    }

    @Override // com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == 4480460401770252962L) {
            this.columnCount = i;
            return;
        }
        if (j == DX_GRID_LAYOUT_COLUMN_SPACING) {
            this.columnSpacing = i;
            return;
        }
        if (j == DX_GRID_LAYOUT_ITEM_HEIGHT) {
            this.itemHeight = i;
            return;
        }
        if (j == -5480582194049152328L) {
            this.itemWidth = i;
            return;
        }
        if (j == DX_GRID_LAYOUT_LINE_COLOR) {
            this.lineColor = i;
            return;
        }
        if (j == DX_GRID_LAYOUT_LINE_WIDTH) {
            this.lineWidth = i;
            return;
        }
        if (j == DX_GRID_LAYOUT_NEED_SEPARATOR) {
            this.needSeparator = i != 0;
            return;
        }
        if (j == DX_GRID_LAYOUT_ROW_COUNT) {
            this.rowCount = i;
            return;
        }
        if (j == DX_GRID_LAYOUT_ROW_SPACING) {
            this.rowSpacing = i;
            return;
        }
        if (j == -7199229155167727177L) {
            this.orientation = i;
            return;
        }
        if (j == DXGRIDLAYOUT_MAXCOLCOUNT) {
            this.maxColCount = i;
            return;
        }
        if (j == DXGRIDLAYOUT_MAXROWCOUNT) {
            this.maxRowCount = i;
            return;
        }
        if (j == DXGRIDLAYOUT_MINCOLCOUNT) {
            this.minColCount = i;
        } else if (j == DXGRIDLAYOUT_MINROWCOUNT) {
            this.minRowCount = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == 4480460401770252962L) {
            return 0;
        }
        if (j == DX_GRID_LAYOUT_LINE_COLOR) {
            return -8421505;
        }
        if (j == DX_GRID_LAYOUT_NEED_SEPARATOR || j == DX_GRID_LAYOUT_ROW_COUNT) {
            return 0;
        }
        if (j == DXGRIDLAYOUT_MAXCOLCOUNT || j == DXGRIDLAYOUT_MAXROWCOUNT || j == DXGRIDLAYOUT_MINCOLCOUNT || j == DXGRIDLAYOUT_MINROWCOUNT) {
            return -1;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        super.onRenderView(context, view);
        ((DXNativeGridLayout) view).setLines(this.needSeparator, this.lineColor, this.lineWidth, this.linePts);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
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
        int size = listData.size();
        int i2 = this.rowCount * this.columnCount;
        if (i2 > 0) {
            size = Math.min(i2, size);
        }
        int i3 = this.templateSize * size;
        if (childrenCount > i3) {
            for (int i4 = childrenCount - 1; i4 >= i3; i4--) {
                recycleView(i4);
            }
        }
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = listData.get(i5);
            int i6 = 0;
            while (true) {
                int i7 = this.templateSize;
                if (i6 < i7) {
                    int i8 = (i7 * i5) + i6;
                    if (i8 < getChildrenCount()) {
                        DXWidgetNode childAt = getChildAt(i8);
                        dXV3VariableInfoDeepClone = getDxv3VariableInfo() != null ? getDxv3VariableInfo().deepClone() : null;
                        if (childAt.getVisibility() == 2) {
                            if ((childAt instanceof IDXLayout) && ((IDXLayout) childAt).isLayoutFlat()) {
                                childAt.setVisibility(0);
                            } else {
                                childAt.setRealVisibility(0);
                            }
                        }
                        bindContextWithButter(childAt, obj, i5, dXV3VariableInfoDeepClone);
                    } else {
                        DXWidgetNode cacheView = getCacheView(i6);
                        if (cacheView == 0) {
                            DXWidgetNode dXWidgetNode = children.get(i6);
                            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
                            dXRuntimeContextCloneWithWidgetNode.setSubData(obj);
                            dXRuntimeContextCloneWithWidgetNode.setSubdataIndex(i5);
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
                            bindContextWithButter(cacheView, obj, i5, dXV3VariableInfoDeepClone);
                            dXWidgetNodeShallowButterClone = cacheView;
                        }
                        addChild(dXWidgetNodeShallowButterClone, false);
                    }
                    i6++;
                }
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildData() {
        boolean z;
        if ((this.propertyInitFlag & 2) == 0) {
            return;
        }
        if (DXABGlobalManager.isOpenOnBeforeDeepCloneOpt()) {
            onBeforeBindDataNew();
            return;
        }
        if (getChildren() != null && this.originItems == null) {
            this.originItems = new ArrayList();
            Iterator<DXWidgetNode> it = getChildren().iterator();
            while (it.hasNext()) {
                this.originItems.add(it.next().deepClone(getDXRuntimeContext()));
            }
        }
        JSONArray listData = getListData();
        if (listData == null || listData.isEmpty() || getChildren() == null) {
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
        if (DXConfigCenter.fixGridLayoutPartRefresh()) {
            if (getDXRuntimeContext().isRefreshPart() && z) {
                removeAllChild();
                Iterator<DXWidgetNode> it3 = this.originItems.iterator();
                while (it3.hasNext()) {
                    addChild(it3.next().deepClone(getDXRuntimeContext()));
                }
            }
        } else if (z) {
            removeAllChild();
            Iterator<DXWidgetNode> it4 = this.originItems.iterator();
            while (it4.hasNext()) {
                addChild(it4.next().deepClone(getDXRuntimeContext()));
            }
        }
        ArrayList<DXWidgetNode> arrayList = (ArrayList) getChildren();
        ArrayList arrayList2 = new ArrayList();
        int size = listData.size();
        int i = this.rowCount * this.columnCount;
        if (i > 0) {
            size = Math.min(i, size);
        }
        for (int i2 = 0; i2 < size; i2++) {
            DXV3VariableInfo dXV3VariableInfoDeepClone = getDxv3VariableInfo() != null ? getDxv3VariableInfo().deepClone() : null;
            Object obj = listData.get(i2);
            if (i2 == 0) {
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    bindContext((DXWidgetNode) it5.next(), obj, i2, dXV3VariableInfoDeepClone);
                }
            } else {
                for (DXWidgetNode dXWidgetNode : arrayList) {
                    DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXWidgetNode.getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
                    dXRuntimeContextCloneWithWidgetNode.setSubData(obj);
                    dXRuntimeContextCloneWithWidgetNode.setSubdataIndex(i2);
                    if (getDxv3VariableInfo() != null) {
                        dXRuntimeContextCloneWithWidgetNode.setSubdataVariableInfo(dXV3VariableInfoDeepClone);
                    }
                    arrayList2.add(DXLayoutUtil.deepCopyChildNode(dXWidgetNode, dXRuntimeContextCloneWithWidgetNode));
                }
            }
        }
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            addChild((DXWidgetNode) arrayList2.get(i3), false);
        }
    }

    private void onBeforeBindDataNew() {
        ArrayList<DXWidgetNode> arrayListGenerateWidgetNodeByDataNew;
        int iMin;
        JSONArray listData = getListData();
        JSONArray jSONArray = this.listData;
        if (jSONArray == null || jSONArray.isEmpty() || getOriginNode() == null || getOriginNode().getChildren() == null) {
            removeAllChild();
            return;
        }
        List<DXWidgetNode> children = getOriginNode().getChildren();
        new ArrayList();
        int size = listData.size();
        int i = this.rowCount * this.columnCount;
        if (i > 0 && (iMin = Math.min(i, size)) != size) {
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < iMin; i2++) {
                jSONArray2.add(listData.get(i2));
            }
            arrayListGenerateWidgetNodeByDataNew = generateWidgetNodeByDataNew(0, jSONArray2, children);
        } else {
            arrayListGenerateWidgetNodeByDataNew = generateWidgetNodeByDataNew(0, listData, children);
        }
        if (arrayListGenerateWidgetNodeByDataNew != null) {
            removeAllChild();
            for (int i3 = 0; i3 < arrayListGenerateWidgetNodeByDataNew.size(); i3++) {
                addChild(arrayListGenerateWidgetNodeByDataNew.get(i3), false);
            }
        }
    }

    public int getColumnCount() {
        return this.columnCount;
    }

    public int getRowCount() {
        return this.rowCount;
    }

    private int getColSpan(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode instanceof DXGridItemWidgetNode) {
            return ((DXGridItemWidgetNode) dXWidgetNode).getColspan();
        }
        return 1;
    }

    private int getRowSpan(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode instanceof DXGridItemWidgetNode) {
            return ((DXGridItemWidgetNode) dXWidgetNode).getRowspan();
        }
        return 1;
    }

    private int calculateRowCount() {
        int colSpan = 0;
        for (int i = 0; i < getVirtualChildCount(); i++) {
            colSpan += getColSpan(getVirtualChildAt(i));
        }
        return colSpan;
    }

    private int calculateColumnCount() {
        int rowSpan = 0;
        for (int i = 0; i < getVirtualChildCount(); i++) {
            rowSpan += getRowSpan(getVirtualChildAt(i));
        }
        return rowSpan;
    }

    @Override // com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean supportReuse() {
        return getClass() == DXGridLayoutWidgetNode.class;
    }
}
