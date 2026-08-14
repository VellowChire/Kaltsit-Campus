package com.taobao.android.dinamicx.pipeline.opt;

import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.pipeline.DXPipelineFlattenAbs;
import com.taobao.android.dinamicx.widget.DXFlattenNode;
import com.taobao.android.dinamicx.widget.DXFlattenRootWidget;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXFlattenNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXOptPipelineFlatten extends DXPipelineFlattenAbs {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    @Override // com.taobao.android.dinamicx.pipeline.DXPipelineFlattenAbs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public IDXFlattenNode performFlatten(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, boolean z) {
        DXFlattenRootWidget dXFlattenRootWidget;
        DXFlattenNode dXFlattenNode;
        DXFlattenNode dXFlattenNode2 = null;
        if (dXWidgetNode == null) {
            return null;
        }
        try {
            dXFlattenRootWidget = new DXFlattenRootWidget();
            dXFlattenNode = new DXFlattenNode(dXFlattenRootWidget);
        } catch (Exception e) {
            e = e;
        }
        try {
            dXFlattenRootWidget.setFlattenNode(dXFlattenNode);
            dXFlattenRootWidget.setDXRuntimeContext(dXRuntimeContext.cloneWithWidgetNode(dXFlattenRootWidget));
        } catch (Exception e2) {
            e = e2;
            dXFlattenNode2 = dXFlattenNode;
            if (DinamicXEngine.isDebug()) {
            }
            if (dXRuntimeContext != null) {
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE_DETAIL, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PERFORM_FLATTEN, 80004);
                dXErrorInfo.reason = "DXLayoutManager#performFlatten " + DXExceptionUtil.getStackTrace(e);
                dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo);
            }
        }
        if (dXWidgetNode.getVisibility() != 0) {
            dXFlattenRootWidget.setMeasuredDimension(0, 0);
            return dXFlattenNode;
        }
        dXFlattenRootWidget.setLayoutWidth(dXWidgetNode.getLayoutWidth());
        dXFlattenRootWidget.setLayoutHeight(dXWidgetNode.getLayoutHeight());
        dXFlattenRootWidget.setClipChildren(dXWidgetNode.isClipChildren());
        dXFlattenRootWidget.setMeasuredDimension(dXWidgetNode.getMeasuredWidthAndState(), dXWidgetNode.getMeasuredHeightAndState());
        dXFlattenRootWidget.setStatFlag(256);
        dXFlattenNode2 = dXFlattenNode;
        doFlatten(dXWidgetNode, 0, 0, dXWidgetNode.getMeasuredWidth(), dXWidgetNode.getMeasuredHeight(), dXFlattenNode, dXFlattenNode, false, false, z, 1, 1.0f, false);
        return dXFlattenNode2;
        if (DinamicXEngine.isDebug()) {
            e.printStackTrace();
        }
        if (dXRuntimeContext != null && dXRuntimeContext.getDxError() != null && dXRuntimeContext.getDxError().dxErrorInfoList != null) {
            DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE_DETAIL, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PERFORM_FLATTEN, 80004);
            dXErrorInfo2.reason = "DXLayoutManager#performFlatten " + DXExceptionUtil.getStackTrace(e);
            dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo2);
        }
        return dXFlattenNode2;
    }

    private void doFlatten(DXWidgetNode dXWidgetNode, int i, int i2, int i3, int i4, DXFlattenNode dXFlattenNode, DXFlattenNode dXFlattenNode2, boolean z, boolean z2, boolean z3, int i5, float f, boolean z4) {
        boolean z5;
        int left;
        int top2;
        int i6;
        int i7;
        DXFlattenNode dXFlattenNode3;
        int i8;
        int i9;
        DXFlattenNode dXFlattenNode4 = null;
        if (dXWidgetNode == null || dXWidgetNode.getVisibility() != 0) {
            dXWidgetNode.setReferenceNode(null);
            return;
        }
        boolean zHasCornerRadius = dXWidgetNode.hasCornerRadius();
        int accessibility = dXWidgetNode.getAccessibility();
        boolean zHasAccessibilityOn = dXWidgetNode.hasAccessibilityOn();
        int i10 = 0;
        boolean z6 = dXWidgetNode.getChildrenCount() > 0;
        if (z3 || !z6) {
            z5 = z3;
        } else {
            z5 = zHasCornerRadius || ((DXLayout) dXWidgetNode).isDisableFlatten() || ((dXWidgetNode instanceof DXTemplateWidgetNode) && ((DXTemplateWidgetNode) dXWidgetNode).isSticky());
            if (!z5) {
                int measuredWidth = dXWidgetNode.getMeasuredWidth();
                int measuredHeight = dXWidgetNode.getMeasuredHeight();
                for (DXWidgetNode dXWidgetNode2 : dXWidgetNode.getChildren()) {
                    if (dXWidgetNode2.getLeft() < 0 || dXWidgetNode2.getTop() < 0 || dXWidgetNode2.getLeft() + dXWidgetNode2.getMeasuredWidth() > measuredWidth || dXWidgetNode2.getTop() + dXWidgetNode2.getMeasuredHeight() > measuredHeight) {
                        z5 = true;
                        break;
                    }
                }
            }
        }
        boolean z7 = !z6 || z5 || zHasAccessibilityOn || dXWidgetNode.getBackGroundColor() != 0 || (dXWidgetNode.getBorderWidth() > 0 && dXWidgetNode.getBorderColor() != 0) || DXPipelineFlattenAbs.hasEvent(dXWidgetNode) || dXWidgetNode.getBackgroundGradient() != null;
        if (z7) {
            int left2 = i + dXWidgetNode.getLeft();
            int top3 = i2 + dXWidgetNode.getTop();
            int measuredWidth2 = dXWidgetNode.getMeasuredWidth() + left2;
            int measuredHeight2 = dXWidgetNode.getMeasuredHeight() + top3;
            DXFlattenNode dXFlattenNode5 = !z4 ? new DXFlattenNode(dXWidgetNode) : dXFlattenNode;
            dXFlattenNode5.setFrameValue(left2, top3, measuredWidth2, measuredHeight2);
            dXWidgetNode.setFlattenNode(dXFlattenNode5);
            i6 = measuredWidth2;
            i7 = measuredHeight2;
            top2 = top3;
            left = left2;
            dXFlattenNode4 = dXFlattenNode5;
        } else {
            left = i + dXWidgetNode.getLeft();
            top2 = i2 + dXWidgetNode.getTop();
            int measuredWidth3 = dXWidgetNode.getMeasuredWidth() + left;
            int measuredHeight3 = dXWidgetNode.getMeasuredHeight() + top2;
            dXWidgetNode.setReferenceNode(null);
            i6 = measuredWidth3;
            i7 = measuredHeight3;
        }
        int enabled = i5 & dXWidgetNode.getEnabled();
        float alpha = dXWidgetNode.getAlpha() * f;
        if (z7) {
            dXFlattenNode3 = dXFlattenNode2;
            if (!z4) {
                dXFlattenNode3.addChild(dXFlattenNode4);
            }
            dXFlattenNode4.setEnabled(enabled);
            dXFlattenNode4.setAlpha(alpha);
            dXFlattenNode4.setDxNodeAnimation(dXWidgetNode.getDxNodeAnimation());
            if (z) {
                dXFlattenNode4.setAccessibility(2);
            } else if (!z2) {
                dXFlattenNode4.setAccessibility(dXWidgetNode.getAccessibility());
            } else if (accessibility == -1) {
                dXFlattenNode4.setAccessibility(3);
            }
        } else {
            dXFlattenNode3 = dXFlattenNode2;
        }
        boolean z8 = (accessibility == 2 || zHasAccessibilityOn) ? true : z;
        boolean z9 = accessibility == 3 ? true : z2;
        if (z9) {
            dXFlattenNode.setAccessibility(3);
        }
        if (z5) {
            alpha = 1.0f;
            i8 = 0;
            i9 = 0;
        } else {
            dXFlattenNode4 = dXFlattenNode3;
            i8 = left;
            i9 = top2;
        }
        float f2 = alpha;
        if (z6) {
            boolean zIsDisableDarkMode = dXWidgetNode.isDisableDarkMode();
            while (i10 < dXWidgetNode.getChildrenCount()) {
                DXWidgetNode childAt = dXWidgetNode.getChildAt(i10);
                if (zIsDisableDarkMode) {
                    childAt.setDisableDarkMode(true);
                }
                int i11 = enabled;
                doFlatten(childAt, i8, i9, i6, i7, dXFlattenNode, dXFlattenNode4, z8, z9, z3, i11, f2, false);
                i10++;
                enabled = i11;
            }
        }
    }
}
