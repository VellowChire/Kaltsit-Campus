package com.taobao.android.dinamicx.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.FlattenHolder;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXFlattenNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import com.taobao.android.dinamicx_smooth_butter.INativeLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class DXNativeLinearLayout extends LinearLayout implements INativeLayout {
    private CLipRadiusHandler cLipRadiusHandler;
    private FlattenHolder flattenHolder;
    protected DXLayout layoutNode;

    public DXNativeLinearLayout(Context context) {
        super(context);
        this.flattenHolder = null;
    }

    public DXNativeLinearLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.flattenHolder = null;
    }

    public DXNativeLinearLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.flattenHolder = null;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        try {
            DXLayout dXLayout = this.layoutNode;
            if (dXLayout != null) {
                dXLayout.dispatchMeasure(i, i2);
                setMeasuredDimension(this.layoutNode.getMeasuredWidthAndState(), this.layoutNode.getMeasuredHeightAndState());
            } else {
                super.onMeasure(i, i2);
            }
        } catch (Throwable th) {
            if (this.layoutNode != null) {
                setMeasuredDimension(0, 0);
                DXRuntimeContext dXRuntimeContext = this.layoutNode.getDXRuntimeContext();
                if (dXRuntimeContext != null) {
                    DXError dXError = new DXError(dXRuntimeContext.getBizType());
                    DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo("native", DXMonitorConstant.NATIVE_CRASH, DXError.DX_NATIVE_ONMEASURE_CRASH);
                    if (dXError.dxErrorInfoList == null) {
                        dXError.dxErrorInfoList = new ArrayList();
                    }
                    dXError.dxErrorInfoList.add(dXErrorInfo);
                    dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
                    dXError.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
                    if (dXRuntimeContext.getDxError() != null) {
                        dXError.setErrorId(dXRuntimeContext.getDxError().getErrorId());
                    }
                    DXAppMonitor.trackerError(dXError);
                    return;
                }
            }
            DXError dXError2 = new DXError("DinamicX");
            DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo("native", DXMonitorConstant.NATIVE_CRASH, DXError.DX_NATIVE_ONMEASURE_CRASH_2);
            dXErrorInfo2.reason = DXExceptionUtil.getStackTrace(th);
            if (dXError2.dxErrorInfoList == null) {
                dXError2.dxErrorInfoList = new ArrayList();
            }
            dXError2.dxErrorInfoList.add(dXErrorInfo2);
            DXAppMonitor.trackerError(dXError2);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        DXLayout dXLayout = this.layoutNode;
        if (dXLayout != null) {
            dXLayout.dispatchLayout(z, 0, 0, i3 - i, i4 - i2);
        } else if (DinamicXEngine.isDebug()) {
            layoutForDX(z, i, i2, i3, i4);
        } else {
            try {
                layoutForDX(z, i, i2, i3, i4);
            } catch (Throwable unused) {
            }
        }
    }

    private void layoutForDX(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            IDXFlattenNode flattenNode = getFlattenNode(childAt);
            childAt.layout(flattenNode.getLeft(), flattenNode.getTop(), flattenNode.getLeft() + flattenNode.getMeasuredWidth(), flattenNode.getTop() + flattenNode.getMeasuredHeight());
        }
    }

    public IDXFlattenNode getFlattenNode(View view) {
        if (DXABGlobalManager.isOpenFlattenOpt()) {
            return DXUtils.getFlattenNodeFromView(view);
        }
        return DXUtils.getNodeFromTagWidgetNodeOnView(view);
    }

    public void setClipRadiusHandler(CLipRadiusHandler cLipRadiusHandler) {
        this.cLipRadiusHandler = cLipRadiusHandler;
    }

    public CLipRadiusHandler getCLipRadiusHandler() {
        return this.cLipRadiusHandler;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        try {
            CLipRadiusHandler cLipRadiusHandler = this.cLipRadiusHandler;
            if (cLipRadiusHandler == null) {
                super.dispatchDraw(canvas);
            } else {
                if (cLipRadiusHandler.isUseClipOutLine()) {
                    super.dispatchDraw(canvas);
                    return;
                }
                this.cLipRadiusHandler.beforeDispatchDraw(this, canvas);
                super.dispatchDraw(canvas);
                this.cLipRadiusHandler.afterDispatchDraw(this, canvas);
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    @Override // com.taobao.android.dinamicx_smooth_butter.INativeLayout
    public ViewGroup.LayoutParams generateLayoutParams(DXWidgetNode dXWidgetNode) {
        return this.layoutNode.generateLayoutParamsWithButter(dXWidgetNode);
    }

    @Override // com.taobao.android.dinamicx_smooth_butter.INativeLayout
    public boolean updateLayoutParams(ViewGroup.LayoutParams layoutParams, DXWidgetNode dXWidgetNode) {
        return this.layoutNode.updateLayoutParamsWithButter(layoutParams, dXWidgetNode);
    }

    @Override // com.taobao.android.dinamicx_smooth_butter.INativeLayout
    public void setWidgetNode(DXWidgetNode dXWidgetNode) {
        this.layoutNode = (DXLayout) dXWidgetNode;
    }

    @Override // com.taobao.android.dinamicx_smooth_butter.INativeLayout
    public DXWidgetNode getWidgetNode() {
        return this.layoutNode;
    }

    @Override // com.taobao.android.dinamicx_smooth_butter.INativeLayout
    public FlattenHolder getFlattenHolder() {
        if (this.flattenHolder == null) {
            this.flattenHolder = new FlattenHolder();
        }
        return this.flattenHolder;
    }
}
