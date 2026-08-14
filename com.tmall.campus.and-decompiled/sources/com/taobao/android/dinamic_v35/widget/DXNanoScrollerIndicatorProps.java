package com.taobao.android.dinamic_v35.widget;

import com.taobao.android.dinamic_v35.DXViewProps;
import com.taobao.android.dinamic_v35.IViewProps;

/* JADX INFO: loaded from: classes6.dex */
public class DXNanoScrollerIndicatorProps extends DXViewProps {
    public static final int DEFAULT_INDICATOR_COLOR = -35072;
    public static final double DEFAULT_INDICATOR_RATIO = 0.5d;
    public static final long DX_SCROLLER_INDICATOR_COLOR = -5151416374116397110L;
    public static final long DX_SCROLLER_INDICATOR_INDICATOR_RATIO = -5150348073123091510L;
    int indicatorColor = -35072;
    double indicatorRatio = 0.5d;

    @Override // com.taobao.android.dinamic_v35.DXViewProps, com.taobao.android.dinamic_v35.IViewProps
    public void updateIntValue(long j, int i) {
        if (j == -5151416374116397110L) {
            this.indicatorColor = i;
        } else {
            super.updateIntValue(j, i);
        }
    }

    @Override // com.taobao.android.dinamic_v35.DXViewProps, com.taobao.android.dinamic_v35.IViewProps
    public void updateDoubleValue(long j, double d) {
        if (j == -5150348073123091510L) {
            this.indicatorRatio = d > 0.0d ? Math.min(1.0d, d) : 0.5d;
        } else {
            super.updateDoubleValue(j, d);
        }
    }

    @Override // com.taobao.android.dinamic_v35.DXViewProps, com.taobao.android.dinamic_v35.IViewProps
    public void copyProperties(IViewProps iViewProps) {
        super.copyProperties(iViewProps);
        if (iViewProps instanceof DXNanoScrollerIndicatorProps) {
            DXNanoScrollerIndicatorProps dXNanoScrollerIndicatorProps = (DXNanoScrollerIndicatorProps) iViewProps;
            this.indicatorColor = dXNanoScrollerIndicatorProps.indicatorColor;
            this.indicatorRatio = dXNanoScrollerIndicatorProps.indicatorRatio;
        }
    }
}
