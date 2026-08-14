package com.taobao.android.dinamic_v35.widget;

import com.taobao.android.dinamic_v35.DXViewProps;
import com.taobao.android.dinamic_v35.IViewProps;

/* JADX INFO: loaded from: classes6.dex */
public class DXNanoScrollerLayoutProps extends DXViewProps {
    public static final long DXSCROLLERLAYOUT_ENABLESMOOTHSCROLL = 7492731803194590965L;
    public static final long DXSCROLLERLAYOUT_OPENSCROLLERANIMATION = -7123870390816445523L;
    public static final long DX_SCROLLER_LAYOUT_CONTENT_OFFSET = 1750803361827314031L;
    public static final long DX_SCROLL_LAYOUT_BASE_INDICATOR_ID = 7196296497982840181L;
    public static final long DX_SCROLL_LAYOUT_BASE_SHOW_INDICATOR = -3765027987112450965L;
    public static final long DX_SLIDER_LAYOUT_PAGE_INDEX = 7816489696776271262L;
    boolean enableSmoothScroll;
    String indicatorId;
    boolean openScrollerAnimation;
    int pageIndex;
    int contentOffset = -1;
    boolean showIndicator = true;

    @Override // com.taobao.android.dinamic_v35.DXViewProps, com.taobao.android.dinamic_v35.IViewProps
    public void updateIntValue(long j, int i) {
        if (j == -3765027987112450965L) {
            this.showIndicator = i != 0;
            return;
        }
        if (j == 1750803361827314031L) {
            this.contentOffset = i;
            return;
        }
        if (j == 7492731803194590965L) {
            this.enableSmoothScroll = i != 0;
            return;
        }
        if (j == -7123870390816445523L) {
            this.openScrollerAnimation = i != 0;
        } else if (j == 7816489696776271262L) {
            this.pageIndex = Math.max(0, i);
        } else {
            super.updateIntValue(j, i);
        }
    }

    @Override // com.taobao.android.dinamic_v35.DXViewProps, com.taobao.android.dinamic_v35.IViewProps
    public void updateStringValue(long j, String str) {
        if (j == 7196296497982840181L) {
            this.indicatorId = str;
        } else {
            super.updateStringValue(j, str);
        }
    }

    @Override // com.taobao.android.dinamic_v35.DXViewProps, com.taobao.android.dinamic_v35.IViewProps
    public void copyProperties(IViewProps iViewProps) {
        super.copyProperties(iViewProps);
        DXNanoScrollerLayoutProps dXNanoScrollerLayoutProps = (DXNanoScrollerLayoutProps) iViewProps;
        this.indicatorId = dXNanoScrollerLayoutProps.indicatorId;
        this.showIndicator = dXNanoScrollerLayoutProps.showIndicator;
        this.contentOffset = dXNanoScrollerLayoutProps.contentOffset;
        this.enableSmoothScroll = dXNanoScrollerLayoutProps.enableSmoothScroll;
        this.openScrollerAnimation = dXNanoScrollerLayoutProps.openScrollerAnimation;
        this.pageIndex = dXNanoScrollerLayoutProps.pageIndex;
    }
}
