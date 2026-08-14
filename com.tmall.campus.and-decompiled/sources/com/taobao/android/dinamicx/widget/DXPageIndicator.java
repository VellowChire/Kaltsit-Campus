package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.view.View;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.DXPageChangeEvent;
import com.taobao.android.dinamicx.view.DXNativeBouncePageIndicator;
import com.taobao.android.dinamicx.view.DXNativePageIndicator;
import com.taobao.android.dinamicx.view.DXNativeProgressIndicator;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;

/* JADX INFO: loaded from: classes6.dex */
public class DXPageIndicator extends DXWidgetNode {
    public static final int DEFAULT_OFF_COLOR = 14606046;
    public static final int DEFAULT_ON_COLOR = 16742144;
    public static final long DXPAGEINDICATOR_DISPLAYTYPE = 8838583655093142947L;
    public static final int DXPAGEINDICATOR_DISPLAYTYPE_CIRCLE = 0;
    public static final int DXPAGEINDICATOR_DISPLAYTYPE_LINE = 1;
    public static final int DXPAGEINDICATOR_DISPLAYTYPE_PROGRESS = 2;
    public static final long DXPAGEINDICATOR_ITEMMARGIN = -884050990290307049L;
    public static final long DXPAGEINDICATOR_ITEMROUNDDIAMETER = -8559743205145630989L;
    public static final long DXPAGEINDICATOR_ITEMSELECTEDBORDERCOLOR = 956057309702335052L;
    public static final long DXPAGEINDICATOR_ITEMSELECTEDBORDERWIDTH = 1687099697943502157L;
    public static final long DXPAGEINDICATOR_ITEMUNSELECTEDBORDERCOLOR = -2071489811568019695L;
    public static final long DXPAGEINDICATOR_ITEMUNSELECTEDBORDERWIDTH = 852679479955548690L;
    public static final long DXPAGEINDICATOR_MAXDISPLAYCOUNT = -3284462966979738828L;
    public static final long DX_PAGE_INDICATOR = -4649639459667590873L;
    public static final long DX_PAGE_INDICATOR_HIDES_FOR_SINGLE_PAGE = 5486881853309576485L;
    public static final long DX_PAGE_INDICATOR_OFF_COLOR = 5279668588453924930L;
    public static final long DX_PAGE_INDICATOR_ON_COLOR = 5176469557014791523L;
    public static final long DX_PAGE_INDICATOR_PAGE_COUNT = 7816476278377541039L;
    private boolean hidesForSinglePage;
    private int itemSelectedBorderColor;
    private int itemSelectedBorderWidth;
    private int itemUnSelectedBorderColor;
    private int itemUnSelectedBorderWidth;
    private int maxDisplayCount;
    private int pageCount;
    private int pageIndex;
    private int displayType = 0;
    private int onColor = DEFAULT_ON_COLOR;
    private int offColor = DEFAULT_OFF_COLOR;
    private int sectionProgressInterval = 3000;
    private int itemRoundDiameter = DXScreenTool.getPx(DinamicXEngine.getApplicationContext(), "8ap", 16);
    private int itemMargin = DXScreenTool.getPx(DinamicXEngine.getApplicationContext(), "3ap", 9);

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXPageIndicator();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXPageIndicator();
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        if (!isLineDisplayType() && getDefaultValueForIntAttr(DXPAGEINDICATOR_MAXDISPLAYCOUNT) == 1 && this.maxDisplayCount != 0) {
            return new DXNativeBouncePageIndicator(context);
        }
        if (this.displayType == 2) {
            return new DXNativeProgressIndicator(context);
        }
        return new DXNativePageIndicator(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        int i;
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXPageIndicator) {
            DXPageIndicator dXPageIndicator = (DXPageIndicator) dXWidgetNode;
            this.displayType = dXPageIndicator.displayType;
            this.hidesForSinglePage = dXPageIndicator.hidesForSinglePage;
            this.pageCount = dXPageIndicator.pageCount;
            this.pageIndex = dXPageIndicator.pageIndex;
            this.offColor = dXPageIndicator.offColor;
            this.onColor = dXPageIndicator.onColor;
            this.itemMargin = dXPageIndicator.itemMargin;
            this.itemRoundDiameter = dXPageIndicator.itemRoundDiameter;
            this.itemSelectedBorderColor = dXPageIndicator.itemSelectedBorderColor;
            this.itemSelectedBorderWidth = dXPageIndicator.itemSelectedBorderWidth;
            this.itemUnSelectedBorderColor = dXPageIndicator.itemUnSelectedBorderColor;
            this.itemUnSelectedBorderWidth = dXPageIndicator.itemUnSelectedBorderWidth;
            this.sectionProgressInterval = dXPageIndicator.sectionProgressInterval;
            if (getDefaultValueForIntAttr(DXPAGEINDICATOR_MAXDISPLAYCOUNT) != 1 || (i = dXPageIndicator.maxDisplayCount) == 0) {
                return;
            }
            this.maxDisplayCount = i;
        }
    }

    public void setSectionProgressInterval(int i) {
        this.sectionProgressInterval = i;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        int i;
        int i2;
        super.onRenderView(context, view);
        DXPageIndicator dXPageIndicator = (DXPageIndicator) getDXRuntimeContext().getWidgetNode();
        if (!isLineDisplayType() && getDefaultValueForIntAttr(DXPAGEINDICATOR_MAXDISPLAYCOUNT) == 1 && this.maxDisplayCount != 0) {
            DXNativeBouncePageIndicator dXNativeBouncePageIndicator = (DXNativeBouncePageIndicator) view;
            dXNativeBouncePageIndicator.setItemRoundDiameter(dXPageIndicator.itemRoundDiameter);
            dXNativeBouncePageIndicator.setItemMargin(dXPageIndicator.itemMargin);
            dXNativeBouncePageIndicator.setItemSelectedBorderWidth(dXPageIndicator.itemSelectedBorderWidth);
            dXNativeBouncePageIndicator.setItemSelectedBorderColor(dXPageIndicator.itemSelectedBorderColor);
            dXNativeBouncePageIndicator.setItemUnSelectedBorderWidth(dXPageIndicator.itemUnSelectedBorderWidth);
            dXNativeBouncePageIndicator.setItemUnSelectedBorderColor(dXPageIndicator.itemUnSelectedBorderColor);
            int iTryFetchDarkModeColor = tryFetchDarkModeColor("onColor", 1, dXPageIndicator.onColor);
            int iTryFetchDarkModeColor2 = tryFetchDarkModeColor("offColor", 1, dXPageIndicator.offColor);
            dXNativeBouncePageIndicator.setSelectedDrawable(iTryFetchDarkModeColor);
            dXNativeBouncePageIndicator.setUnselectedDrawable(iTryFetchDarkModeColor2);
            dXNativeBouncePageIndicator.setMaxDisplayCount(dXPageIndicator.maxDisplayCount);
            if ((dXPageIndicator.hidesForSinglePage && dXPageIndicator.pageCount == 1) || (i2 = dXPageIndicator.pageCount) <= 0) {
                dXNativeBouncePageIndicator.addChildViews(0, 0);
                return;
            } else {
                this.pageIndex = dXPageIndicator.pageIndex;
                dXNativeBouncePageIndicator.addChildViews(i2, dXPageIndicator.pageIndex);
                return;
            }
        }
        if (view instanceof DXNativeProgressIndicator) {
            this.pageIndex = dXPageIndicator.pageIndex;
            DXNativeProgressIndicator dXNativeProgressIndicator = (DXNativeProgressIndicator) view;
            dXNativeProgressIndicator.setSectionDuration(this.sectionProgressInterval);
            dXNativeProgressIndicator.setSectionCount(dXPageIndicator.pageCount);
            int iTryFetchDarkModeColor3 = tryFetchDarkModeColor("onColor", 1, dXPageIndicator.onColor);
            int iTryFetchDarkModeColor4 = tryFetchDarkModeColor("offColor", 1, dXPageIndicator.offColor);
            dXNativeProgressIndicator.setIndicatorColor(iTryFetchDarkModeColor3);
            dXNativeProgressIndicator.setItemMargin(this.itemMargin);
            dXNativeProgressIndicator.setBackgroundColor(iTryFetchDarkModeColor4);
            dXNativeProgressIndicator.prepare();
            dXNativeProgressIndicator.initIndex(this.pageIndex);
            return;
        }
        DXNativePageIndicator dXNativePageIndicator = (DXNativePageIndicator) view;
        dXNativePageIndicator.setItemRoundDiameter(dXPageIndicator.itemRoundDiameter);
        dXNativePageIndicator.setItemMargin(dXPageIndicator.itemMargin);
        dXNativePageIndicator.setItemSelectedBorderWidth(dXPageIndicator.itemSelectedBorderWidth);
        dXNativePageIndicator.setItemSelectedBorderColor(dXPageIndicator.itemSelectedBorderColor);
        dXNativePageIndicator.setItemUnSelectedBorderWidth(dXPageIndicator.itemUnSelectedBorderWidth);
        dXNativePageIndicator.setItemUnSelectedBorderColor(dXPageIndicator.itemUnSelectedBorderColor);
        dXNativePageIndicator.setLineDisplayType(isLineDisplayType());
        dXNativePageIndicator.setItemLineDisplayTypeSize(dXPageIndicator.pageCount, dXPageIndicator.getMeasuredWidth(), dXPageIndicator.getMeasuredHeight());
        int iTryFetchDarkModeColor5 = tryFetchDarkModeColor("onColor", 1, dXPageIndicator.onColor);
        int iTryFetchDarkModeColor6 = tryFetchDarkModeColor("offColor", 1, dXPageIndicator.offColor);
        dXNativePageIndicator.setSelectedDrawable(iTryFetchDarkModeColor5);
        dXNativePageIndicator.setUnselectedDrawable(iTryFetchDarkModeColor6);
        if ((dXPageIndicator.hidesForSinglePage && dXPageIndicator.pageCount == 1) || (i = dXPageIndicator.pageCount) <= 0) {
            dXNativePageIndicator.addChildViews(0, 0);
        } else {
            this.pageIndex = dXPageIndicator.pageIndex;
            dXNativePageIndicator.addChildViews(i, dXPageIndicator.pageIndex);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        int size;
        int iMin;
        int i3;
        int mode = DXWidgetNode.DXMeasureSpec.getMode(i);
        int mode2 = DXWidgetNode.DXMeasureSpec.getMode(i2);
        int size2 = 0;
        boolean z = mode != 1073741824;
        boolean z2 = mode2 != 1073741824;
        if (z || z2) {
            if (isLineDisplayType()) {
                size = 0;
            } else {
                if (z) {
                    if (getDefaultValueForIntAttr(DXPAGEINDICATOR_MAXDISPLAYCOUNT) == 1 && (i3 = this.maxDisplayCount) != 0) {
                        iMin = Math.min(i3, this.pageCount);
                    } else {
                        iMin = this.pageCount;
                    }
                    if (iMin > 0) {
                        int i4 = 0;
                        while (size2 < iMin) {
                            i4 += this.itemRoundDiameter;
                            if (size2 != iMin - 1) {
                                i4 += this.itemMargin;
                            }
                            size2++;
                        }
                        size2 = i4;
                    }
                } else {
                    size2 = DXWidgetNode.DXMeasureSpec.getSize(i);
                }
                if (z2) {
                    size = this.itemRoundDiameter;
                } else {
                    size = DXWidgetNode.DXMeasureSpec.getSize(i2);
                }
            }
        } else {
            size2 = DXWidgetNode.DXMeasureSpec.getSize(i);
            size = DXWidgetNode.DXMeasureSpec.getSize(i2);
        }
        setMeasuredDimension(DXWidgetNode.resolveSize(size2, i), DXWidgetNode.resolveSize(size, i2));
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean onEvent(DXEvent dXEvent) {
        if (super.onEvent(dXEvent)) {
            return true;
        }
        if (dXEvent.getEventId() != -8975195222378757716L) {
            return false;
        }
        if (this.pageCount <= 0) {
            return true;
        }
        DXPageChangeEvent dXPageChangeEvent = (DXPageChangeEvent) dXEvent;
        if (getDefaultValueForIntAttr(DXPAGEINDICATOR_MAXDISPLAYCOUNT) == 1 && this.maxDisplayCount != 0) {
            DXNativeBouncePageIndicator dXNativeBouncePageIndicator = (DXNativeBouncePageIndicator) getDXRuntimeContext().getNativeView();
            if (dXNativeBouncePageIndicator != null) {
                dXNativeBouncePageIndicator.setSelectedView(dXPageChangeEvent.pageIndex);
            }
        } else if (getDXRuntimeContext().getNativeView() instanceof DXNativeProgressIndicator) {
            DXNativeProgressIndicator dXNativeProgressIndicator = (DXNativeProgressIndicator) getDXRuntimeContext().getNativeView();
            if (dXPageChangeEvent.isTouched) {
                dXNativeProgressIndicator.setIndex(dXPageChangeEvent.pageIndex + 1);
            } else {
                dXNativeProgressIndicator.setIndexWithAnimation(dXPageChangeEvent.pageIndex);
            }
        } else {
            DXNativePageIndicator dXNativePageIndicator = (DXNativePageIndicator) getDXRuntimeContext().getNativeView();
            if (dXNativePageIndicator != null) {
                dXNativePageIndicator.setSelectedView(dXPageChangeEvent.pageIndex);
            }
        }
        this.pageIndex = dXPageChangeEvent.pageIndex;
        return true;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == DXPAGEINDICATOR_DISPLAYTYPE) {
            return 0;
        }
        if (j == 5176469557014791523L) {
            return DEFAULT_ON_COLOR;
        }
        if (j == 5279668588453924930L) {
            return DEFAULT_OFF_COLOR;
        }
        if (j == DXPAGEINDICATOR_ITEMUNSELECTEDBORDERWIDTH || DXPAGEINDICATOR_ITEMSELECTEDBORDERCOLOR == j || DXPAGEINDICATOR_ITEMSELECTEDBORDERWIDTH == j || DXPAGEINDICATOR_ITEMUNSELECTEDBORDERCOLOR == j) {
            return 0;
        }
        if (j == DXPAGEINDICATOR_ITEMMARGIN) {
            return DXScreenTool.getPx(getEngine(), DinamicXEngine.getApplicationContext(), "3ap", 9);
        }
        if (j == DXPAGEINDICATOR_ITEMROUNDDIAMETER) {
            return DXScreenTool.getPx(getEngine(), DinamicXEngine.getApplicationContext(), "8ap", 16);
        }
        if (j == DXPAGEINDICATOR_MAXDISPLAYCOUNT) {
            return 1;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == DXPAGEINDICATOR_DISPLAYTYPE) {
            this.displayType = i;
            return;
        }
        if (j == 5176469557014791523L) {
            this.onColor = i;
            return;
        }
        if (j == 5279668588453924930L) {
            this.offColor = i;
            return;
        }
        if (j == DX_PAGE_INDICATOR_PAGE_COUNT) {
            this.pageCount = i;
            return;
        }
        if (j == DX_PAGE_INDICATOR_HIDES_FOR_SINGLE_PAGE) {
            this.hidesForSinglePage = i != 0;
            return;
        }
        if (j == DXPAGEINDICATOR_ITEMMARGIN) {
            this.itemMargin = i;
            return;
        }
        if (j == DXPAGEINDICATOR_ITEMROUNDDIAMETER) {
            this.itemRoundDiameter = i;
            return;
        }
        if (j == DXPAGEINDICATOR_ITEMSELECTEDBORDERCOLOR) {
            this.itemSelectedBorderColor = i;
            return;
        }
        if (j == DXPAGEINDICATOR_ITEMSELECTEDBORDERWIDTH) {
            this.itemSelectedBorderWidth = i;
            return;
        }
        if (j == DXPAGEINDICATOR_ITEMUNSELECTEDBORDERCOLOR) {
            this.itemUnSelectedBorderColor = i;
            return;
        }
        if (j == DXPAGEINDICATOR_ITEMUNSELECTEDBORDERWIDTH) {
            this.itemUnSelectedBorderWidth = i;
        } else if (j == DXPAGEINDICATOR_MAXDISPLAYCOUNT) {
            this.maxDisplayCount = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public int getOnColor() {
        return this.onColor;
    }

    public void setOnColor(int i) {
        this.onColor = i;
    }

    public int getOffColor() {
        return this.offColor;
    }

    public void setOffColor(int i) {
        this.offColor = i;
    }

    public int getPageIndex() {
        return this.pageIndex;
    }

    public void setPageIndex(int i) {
        this.pageIndex = i;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public void setPageCount(int i) {
        this.pageCount = i;
    }

    public boolean isHidesForSinglePage() {
        return this.hidesForSinglePage;
    }

    public void setHidesForSinglePage(boolean z) {
        this.hidesForSinglePage = z;
    }

    public int getItemRoundDiameter() {
        return this.itemRoundDiameter;
    }

    public void setItemRoundDiameter(int i) {
        this.itemRoundDiameter = i;
    }

    public int getItemMargin() {
        return this.itemMargin;
    }

    public void setItemMargin(int i) {
        this.itemMargin = i;
    }

    public int getMaxDisplayCount() {
        return this.maxDisplayCount;
    }

    public void setMaxDisplayCount(int i) {
        this.maxDisplayCount = i;
    }

    public boolean isLineDisplayType() {
        return this.displayType == 1;
    }
}
