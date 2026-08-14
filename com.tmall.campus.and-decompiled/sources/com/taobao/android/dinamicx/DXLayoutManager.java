package com.taobao.android.dinamicx;

import android.view.View;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.pipeline.DXPipelineFlattenAbs;
import com.taobao.android.dinamicx.widget.DXFlattenNode;
import com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;

/* JADX INFO: loaded from: classes6.dex */
public class DXLayoutManager {
    public void performMeasure(DXWidgetNode dXWidgetNode, int i, int i2, DXRuntimeContext dXRuntimeContext) {
        if (dXWidgetNode != null) {
            try {
                if (dXWidgetNode instanceof DXLayout) {
                    if (sizeIsNull(i)) {
                        i = DXScreenTool.getDefaultWidthSpec();
                    }
                    if (sizeIsNull(i2)) {
                        i2 = DXScreenTool.getDefaultHeightSpec();
                    }
                    int childMeasureSpec = DXLayout.getChildMeasureSpec(i, 0, dXWidgetNode.getLayoutWidth());
                    int childMeasureSpec2 = DXLayout.getChildMeasureSpec(i2, 0, dXWidgetNode.getLayoutHeight());
                    if (dXWidgetNode.getVisibility() == 0) {
                        dXWidgetNode.measure(childMeasureSpec, childMeasureSpec2);
                        return;
                    }
                    return;
                }
            } catch (Exception e) {
                if (DinamicXEngine.isDebug()) {
                    e.printStackTrace();
                }
                if (dXRuntimeContext == null || dXRuntimeContext.getDxError() == null || dXRuntimeContext.getDxError().dxErrorInfoList == null) {
                    return;
                }
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE_DETAIL, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PERFORM_MEASURE, 80002);
                dXErrorInfo.reason = "DXLayoutManager#performMeasure" + DXExceptionUtil.getStackTrace(e);
                dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo);
                return;
            }
        }
        DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE_DETAIL, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PERFORM_MEASURE, 80001);
        dXErrorInfo2.reason = "DXLayoutManager#performMeasure widgetNode == null || !(widgetNode instanceof DXLayout)";
        dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo2);
    }

    private boolean sizeIsNull(int i) {
        return View.MeasureSpec.getMode(i) == 0 && View.MeasureSpec.getSize(i) == 0;
    }

    public void performLayout(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext) {
        if (dXWidgetNode == null) {
            return;
        }
        try {
            if (dXWidgetNode.getVisibility() == 0) {
                dXWidgetNode.layout(0, 0, dXWidgetNode.getMeasuredWidth(), dXWidgetNode.getMeasuredHeight());
            }
        } catch (Exception e) {
            if (DinamicXEngine.isDebug()) {
                e.printStackTrace();
            }
            if (dXRuntimeContext == null || dXRuntimeContext.getDxError() == null || dXRuntimeContext.getDxError().dxErrorInfoList == null) {
                return;
            }
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE_DETAIL, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PERFORM_LAYOUT, 80003);
            dXErrorInfo.reason = "DXLayoutManager#performLayout " + DXExceptionUtil.getStackTrace(e);
            dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode] */
    /* JADX WARN: Type inference failed for: r15v1, types: [com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode] */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.taobao.android.dinamicx.DXLayoutManager] */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.taobao.android.dinamicx.DXRuntimeContext] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    public DXFrameLayoutWidgetNode performFlatten(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, boolean z) {
        ?? dXFrameLayoutWidgetNode;
        ?? r2 = 0;
        if (dXWidgetNode == null) {
            return null;
        }
        try {
            dXFrameLayoutWidgetNode = new DXFrameLayoutWidgetNode();
        } catch (Exception e) {
            e = e;
        }
        try {
            dXFrameLayoutWidgetNode.setFlatten(true);
            dXFrameLayoutWidgetNode.setReferenceNode(dXFrameLayoutWidgetNode);
            dXFrameLayoutWidgetNode.setDXRuntimeContext(dXRuntimeContext.cloneWithWidgetNode(dXFrameLayoutWidgetNode));
            if (dXWidgetNode.getVisibility() != 0) {
                dXFrameLayoutWidgetNode.setMeasuredDimension(0, 0);
                return dXFrameLayoutWidgetNode;
            }
            dXFrameLayoutWidgetNode.setLayoutWidth(dXWidgetNode.getLayoutWidth());
            dXFrameLayoutWidgetNode.setLayoutHeight(dXWidgetNode.getLayoutHeight());
            dXFrameLayoutWidgetNode.setClipChildren(dXWidgetNode.isClipChildren());
            dXFrameLayoutWidgetNode.setMeasuredDimension(dXWidgetNode.getMeasuredWidthAndState(), dXWidgetNode.getMeasuredHeightAndState());
            dXFrameLayoutWidgetNode.setStatFlag(256);
            new DXFlattenNode(dXFrameLayoutWidgetNode);
            doFlatten(dXWidgetNode, 0, 0, dXWidgetNode.getMeasuredWidth(), dXWidgetNode.getMeasuredHeight(), dXFrameLayoutWidgetNode, false, false, z, 1, 1.0f);
            return dXFrameLayoutWidgetNode;
        } catch (Exception e2) {
            e = e2;
            r2 = dXFrameLayoutWidgetNode;
            if (DinamicXEngine.isDebug()) {
                e.printStackTrace();
            }
            if (dXRuntimeContext != 0 && dXRuntimeContext.getDxError() != null && dXRuntimeContext.getDxError().dxErrorInfoList != null) {
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE_DETAIL, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PERFORM_FLATTEN, 80004);
                dXErrorInfo.reason = "DXLayoutManager#performFlatten " + DXExceptionUtil.getStackTrace(e);
                dXRuntimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo);
            }
            return r2;
        }
    }

    private void doFlatten(DXWidgetNode dXWidgetNode, int i, int i2, int i3, int i4, DXWidgetNode dXWidgetNode2, boolean z, boolean z2, boolean z3, int i5, float f) {
        boolean z4;
        int left;
        int top2;
        int i6;
        int i7;
        DXWidgetNode dXWidgetNode3;
        int i8;
        int i9;
        DXWidgetNode dXWidgetNode4 = null;
        if (dXWidgetNode == null || dXWidgetNode.getVisibility() != 0) {
            dXWidgetNode.setReferenceNode(null);
            return;
        }
        boolean zHasCornerRadius = dXWidgetNode.hasCornerRadius();
        int accessibility = dXWidgetNode.getAccessibility();
        boolean zHasAccessibilityOn = dXWidgetNode.hasAccessibilityOn();
        int i10 = 0;
        boolean z5 = dXWidgetNode.getChildrenCount() > 0;
        if (z3 || !z5) {
            z4 = z3;
        } else {
            z4 = zHasCornerRadius || ((DXLayout) dXWidgetNode).isDisableFlatten() || ((dXWidgetNode instanceof DXTemplateWidgetNode) && ((DXTemplateWidgetNode) dXWidgetNode).isSticky());
            if (!z4) {
                int measuredWidth = dXWidgetNode.getMeasuredWidth();
                int measuredHeight = dXWidgetNode.getMeasuredHeight();
                for (DXWidgetNode dXWidgetNode5 : dXWidgetNode.getChildren()) {
                    if (dXWidgetNode5.getLeft() < 0 || dXWidgetNode5.getTop() < 0 || dXWidgetNode5.getLeft() + dXWidgetNode5.getMeasuredWidth() > measuredWidth || dXWidgetNode5.getTop() + dXWidgetNode5.getMeasuredHeight() > measuredHeight) {
                        z4 = true;
                        break;
                    }
                }
            }
        }
        boolean z6 = !z5 || z4 || zHasAccessibilityOn || dXWidgetNode.getBackGroundColor() != 0 || (dXWidgetNode.getBorderWidth() > 0 && dXWidgetNode.getBorderColor() != 0) || hasEvent(dXWidgetNode) || dXWidgetNode.getBackgroundGradient() != null;
        if (z6) {
            int left2 = i + dXWidgetNode.getLeft();
            int top3 = i2 + dXWidgetNode.getTop();
            int measuredWidth2 = dXWidgetNode.getMeasuredWidth() + left2;
            int measuredHeight2 = dXWidgetNode.getMeasuredHeight() + top3;
            DXWidgetNode dXWidgetNode6 = (DXWidgetNode) dXWidgetNode.shallowClone(dXWidgetNode.getDXRuntimeContext(), false);
            dXWidgetNode.setReferenceNode(dXWidgetNode6);
            dXWidgetNode6.setReferenceNode(dXWidgetNode);
            dXWidgetNode6.setLeft(left2);
            dXWidgetNode6.setTop(top3);
            dXWidgetNode6.setRight(measuredWidth2);
            dXWidgetNode6.setBottom(measuredHeight2);
            i6 = measuredWidth2;
            i7 = measuredHeight2;
            top2 = top3;
            left = left2;
            dXWidgetNode4 = dXWidgetNode6;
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
        if (z6) {
            dXWidgetNode4.setFlatten(true);
            dXWidgetNode3 = dXWidgetNode2;
            dXWidgetNode3.addChild(dXWidgetNode4, false);
            dXWidgetNode4.setEnabled(enabled);
            dXWidgetNode4.setAlpha(alpha);
            if (z) {
                dXWidgetNode4.setAccessibility(2);
            } else if (z2 && accessibility == -1) {
                dXWidgetNode4.setAccessibility(3);
            }
        } else {
            dXWidgetNode3 = dXWidgetNode2;
        }
        boolean z7 = (accessibility == 2 || zHasAccessibilityOn) ? true : z;
        boolean z8 = accessibility == 3 ? true : z2;
        if (z8) {
            dXWidgetNode2.queryRootWidgetNode().setAccessibility(3);
        }
        if (z4) {
            alpha = 1.0f;
            i8 = 0;
            i9 = 0;
        } else {
            dXWidgetNode4 = dXWidgetNode3;
            i8 = left;
            i9 = top2;
        }
        float f2 = alpha;
        if (z5) {
            boolean zIsDisableDarkMode = dXWidgetNode.isDisableDarkMode();
            while (i10 < dXWidgetNode.getChildrenCount()) {
                DXWidgetNode childAt = dXWidgetNode.getChildAt(i10);
                if (zIsDisableDarkMode) {
                    childAt.setDisableDarkMode(true);
                }
                int i11 = enabled;
                doFlatten(childAt, i8, i9, i6, i7, dXWidgetNode4, z7, z8, z3, i11, f2);
                i10++;
                enabled = i11;
            }
        }
    }

    public boolean hasEvent(DXWidgetNode dXWidgetNode) {
        return DXPipelineFlattenAbs.hasEvent(dXWidgetNode);
    }
}
