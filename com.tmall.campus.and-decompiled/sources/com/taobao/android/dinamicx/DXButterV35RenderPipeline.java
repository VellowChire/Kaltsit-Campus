package com.taobao.android.dinamicx;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.collection.LongSparseArray;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.asyncrender.DXViewPoolManager;
import com.taobao.android.dinamicx.bindingx.DXBindingXManager;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.DXExprNode;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.DXTraceContant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.notification.DXNotificationCenter;
import com.taobao.android.dinamicx.notification.DXTemplateUpdateRequest;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.dinamicx.widget.DXButterCheckBoxWidgetNode;
import com.taobao.android.dinamicx.widget.DXButterFastTextWidgetNode;
import com.taobao.android.dinamicx.widget.DXButterImageWidgetNode;
import com.taobao.android.dinamicx.widget.DXButterSwitchWidgetNode;
import com.taobao.android.dinamicx.widget.DXButterTextWidgetNode;
import com.taobao.android.dinamicx.widget.DXV3WrapperLayout;
import com.taobao.android.dinamicx.widget.DXV3WrapperWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.IDXLayout;
import com.taobao.android.dinamicx.widget.IDXWidgetNodeStrategy;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.dinamicx_smooth_butter.DXButterStrategyManager;
import com.taobao.android.dinamicx_smooth_butter.DXConstAttribute;
import com.taobao.android.dinamicx_smooth_butter.INativeLayout;
import com.taobao.android.dinamicx_smooth_butter.node.DXWrapperBuilder;
import com.taobao.android.dxv4common.dispatcher.DXParserDispatcher;
import com.taobao.android.dxv4common.v4protocol.IDXNodeParser;
import com.taobao.android.preview.DXExprRecorder;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXButterV35RenderPipeline extends DXBaseClass {
    DXButterStrategyManager butterStrategyManager;
    DXParserDispatcher dxParserDispatcher;
    DXRenderManager dxRenderManager;
    DXTemplateManager dxTemplateManager;
    DXTemplateParser dxTemplateParser;

    public DXButterV35RenderPipeline(@NonNull DXEngineContext dXEngineContext, DXTemplateManager dXTemplateManager) {
        super(dXEngineContext);
        this.dxTemplateParser = new DXTemplateParser();
        this.dxRenderManager = new DXRenderManager();
        this.dxTemplateManager = dXTemplateManager;
        this.butterStrategyManager = new DXButterStrategyManager();
        this.dxParserDispatcher = new DXParserDispatcher((IDXNodeParser) null, this.dxTemplateParser);
    }

    public DXResult<DXRootView> createRootView(Context context, DXTemplateItem dXTemplateItem) {
        DXButterRootView dXButterRootView = new DXButterRootView(context);
        dXButterRootView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        dXButterRootView.setDxTemplateItem(dXTemplateItem);
        dXButterRootView.setBindingXManagerWeakReference(this.engineContext.getEngine().bindingXManager);
        return new DXResult<>(dXButterRootView);
    }

    public DXResult<DXRootView> renderInRootView(DXButterRootView dXButterRootView, DXRuntimeContext dXRuntimeContext, int i, DXRenderOptions dXRenderOptions) throws Throwable {
        DXResult<DXRootView> preRenderHitResult;
        if (dXButterRootView == null) {
            return null;
        }
        DXRemoteLog.remoteLoge("butter 开始渲染 tpl: " + dXRuntimeContext.getTemplateId() + " renderType: " + dXRenderOptions.getRenderType() + " isControlEvent: " + dXRenderOptions.isControlEvent());
        resetBindingXAnimation(dXButterRootView);
        dXButterRootView.data = dXRuntimeContext.getData();
        dXButterRootView.setPosition(i);
        dXButterRootView.parentWidthSpec = dXRenderOptions.getWidthSpec();
        dXButterRootView.parentHeightSpec = dXRenderOptions.getHeightSpec();
        dXButterRootView.useSysMeasureSpec = dXRuntimeContext.getConfig().isUseSysMeasureSpec();
        dXButterRootView.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
        if (dXRenderOptions.isUsePreRenderXCache() && dXButterRootView.getChildCount() == 0 && dXRenderOptions.getRenderType() == 0 && (preRenderHitResult = getPreRenderHitResult(dXButterRootView, dXRuntimeContext, i)) != null) {
            if (DinamicXEngine.isDebug() || DXABGlobalManager.isOpenReleaseLog()) {
                Log.e("DinamicX", "命中 preRenderX" + dXRuntimeContext.getDxTemplateItem());
            }
            preRenderHitResult.setHitStatus(2);
            return preRenderHitResult;
        }
        View viewRenderWidget = renderWidget(dXButterRootView, dXRuntimeContext, dXRenderOptions);
        DXResult<DXRootView> dXResult = new DXResult<>();
        if (viewRenderWidget instanceof DXRootView) {
            dXResult.setResult((DXRootView) viewRenderWidget);
        }
        dXResult.setDxError(dXRuntimeContext.getDxError());
        return dXResult;
    }

    private View renderWidget(DXButterRootView dXButterRootView, DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions) throws Throwable {
        String str;
        String str2;
        Object obj;
        String str3;
        int i;
        String str4;
        DXWidgetNode dXWidgetNodeLoadNode;
        try {
            dXWidgetNodeLoadNode = loadNode(dXRuntimeContext, dXButterRootView);
        } catch (Throwable th) {
            th = th;
        }
        if (dXWidgetNodeLoadNode == null) {
            if (dXButterRootView.isV3()) {
                if (dXRenderOptions.getRenderType() != 0) {
                    DXRemoteLog.remoteLoge("其他线程渲染结束 renderType" + dXRenderOptions.getRenderType() + TextNode.PADDING_TEXT + dXButterRootView + "  tpl " + dXRuntimeContext.getTemplateId());
                } else if (dXButterRootView.getChildCount() == 0 && dXRuntimeContext.hasError() && !dXButterRootView.isV3()) {
                    DXError dXError = new DXError(this.bizType);
                    dXError.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
                    DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_CHOREOGRAPHER, DXMonitorConstant.DX_MONITOR_SERVICE_ID_CHOREOGRAPHER_DOWNGRADE, DXError.DXERROR_RENDER_DOWNGRADE);
                    dXErrorInfo.reason = dXRuntimeContext.getDxError().toString();
                    dXError.dxErrorInfoList.add(dXErrorInfo);
                    DXAppMonitor.trackerError(dXError);
                    executeDowngrade(dXRuntimeContext);
                } else {
                    DXRemoteLog.remoteLoge("渲染结束 rootView" + Integer.valueOf(dXButterRootView.getChildCount()) + "hasError" + dXRuntimeContext.hasError() + " tpl " + dXRuntimeContext.getTemplateId());
                }
                if (dXRuntimeContext.hasError()) {
                    DXAppMonitor.trackerError(dXRuntimeContext.getDxError());
                }
                return dXButterRootView;
            }
            if (dXRenderOptions.getRenderType() != 0) {
                DXRemoteLog.remoteLoge("其他线程渲染结束 renderType" + dXRenderOptions.getRenderType() + TextNode.PADDING_TEXT + dXButterRootView + "  tpl " + dXRuntimeContext.getTemplateId());
            } else if (dXButterRootView.getChildCount() == 0 && dXRuntimeContext.hasError() && !dXButterRootView.isV3()) {
                DXError dXError2 = new DXError(this.bizType);
                dXError2.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
                DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_CHOREOGRAPHER, DXMonitorConstant.DX_MONITOR_SERVICE_ID_CHOREOGRAPHER_DOWNGRADE, DXError.DXERROR_RENDER_DOWNGRADE);
                dXErrorInfo2.reason = dXRuntimeContext.getDxError().toString();
                dXError2.dxErrorInfoList.add(dXErrorInfo2);
                DXAppMonitor.trackerError(dXError2);
                executeDowngrade(dXRuntimeContext);
            } else {
                DXRemoteLog.remoteLoge("渲染结束 rootView" + Integer.valueOf(dXButterRootView.getChildCount()) + "hasError" + dXRuntimeContext.hasError() + " tpl " + dXRuntimeContext.getTemplateId());
            }
            if (!dXRuntimeContext.hasError()) {
                return null;
            }
            DXAppMonitor.trackerError(dXRuntimeContext.getDxError());
            return null;
        }
        dXRuntimeContext.putPerformTrackerData("renderType", String.valueOf(dXRenderOptions.getRenderType()));
        try {
            startRender(dXWidgetNodeLoadNode, dXButterRootView, dXRenderOptions);
            updateRootViewLayoutParams(dXButterRootView, dXWidgetNodeLoadNode);
            if (dXRenderOptions.getRenderType() != 0) {
                DXRemoteLog.remoteLoge("其他线程渲染结束 renderType" + dXRenderOptions.getRenderType() + TextNode.PADDING_TEXT + dXButterRootView + "  tpl " + dXRuntimeContext.getTemplateId());
            } else if (dXButterRootView == null || dXButterRootView.getChildCount() != 0 || !dXRuntimeContext.hasError() || dXButterRootView.isV3()) {
                StringBuilder sb = new StringBuilder();
                sb.append("渲染结束 rootView");
                sb.append(dXButterRootView != null ? Integer.valueOf(dXButterRootView.getChildCount()) : "null");
                sb.append("hasError");
                sb.append(dXRuntimeContext.hasError());
                sb.append(" tpl ");
                sb.append(dXRuntimeContext.getTemplateId());
                DXRemoteLog.remoteLoge(sb.toString());
            } else {
                DXError dXError3 = new DXError(this.bizType);
                dXError3.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
                DXError.DXErrorInfo dXErrorInfo3 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_CHOREOGRAPHER, DXMonitorConstant.DX_MONITOR_SERVICE_ID_CHOREOGRAPHER_DOWNGRADE, DXError.DXERROR_RENDER_DOWNGRADE);
                dXErrorInfo3.reason = dXRuntimeContext.getDxError().toString();
                dXError3.dxErrorInfoList.add(dXErrorInfo3);
                DXAppMonitor.trackerError(dXError3);
                executeDowngrade(dXRuntimeContext);
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                DXExceptionUtil.printStack(th);
                obj = "null";
                str3 = "hasError";
                try {
                    trackerError(dXRuntimeContext.getDxError(), DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_RENDER, DXError.DXERROR_PIPELINE_CATCH, DXExceptionUtil.getStackTrace(th), null, false);
                    DXTraceUtil.endSection();
                    if (dXRenderOptions.getRenderType() != 0) {
                        DXRemoteLog.remoteLoge("其他线程渲染结束 renderType" + dXRenderOptions.getRenderType() + TextNode.PADDING_TEXT + dXButterRootView + "  tpl " + dXRuntimeContext.getTemplateId());
                    } else if (dXButterRootView == null || dXButterRootView.getChildCount() != 0 || !dXRuntimeContext.hasError() || dXButterRootView.isV3()) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("渲染结束 rootView");
                        sb2.append(dXButterRootView == null ? obj : Integer.valueOf(dXButterRootView.getChildCount()));
                        sb2.append(str3);
                        sb2.append(dXRuntimeContext.hasError());
                        sb2.append(" tpl ");
                        sb2.append(dXRuntimeContext.getTemplateId());
                        DXRemoteLog.remoteLoge(sb2.toString());
                    } else {
                        DXError dXError4 = new DXError(this.bizType);
                        dXError4.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
                        DXError.DXErrorInfo dXErrorInfo4 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_CHOREOGRAPHER, DXMonitorConstant.DX_MONITOR_SERVICE_ID_CHOREOGRAPHER_DOWNGRADE, DXError.DXERROR_RENDER_DOWNGRADE);
                        dXErrorInfo4.reason = dXRuntimeContext.getDxError().toString();
                        dXError4.dxErrorInfoList.add(dXErrorInfo4);
                        DXAppMonitor.trackerError(dXError4);
                        executeDowngrade(dXRuntimeContext);
                    }
                    if (dXRuntimeContext.hasError()) {
                    }
                    return dXButterRootView;
                } catch (Throwable th3) {
                    th = th3;
                    str4 = DXMonitorConstant.DX_MONITOR_CHOREOGRAPHER;
                    str = DXMonitorConstant.DX_MONITOR_SERVICE_ID_CHOREOGRAPHER_DOWNGRADE;
                    str2 = "渲染结束 rootView";
                    i = DXError.DXERROR_RENDER_DOWNGRADE;
                    if (dXRenderOptions.getRenderType() != 0) {
                        DXRemoteLog.remoteLoge("其他线程渲染结束 renderType" + dXRenderOptions.getRenderType() + TextNode.PADDING_TEXT + dXButterRootView + "  tpl " + dXRuntimeContext.getTemplateId());
                    } else if (dXButterRootView == null || dXButterRootView.getChildCount() != 0 || !dXRuntimeContext.hasError() || dXButterRootView.isV3()) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(str2);
                        sb3.append(dXButterRootView == null ? obj : Integer.valueOf(dXButterRootView.getChildCount()));
                        sb3.append(str3);
                        sb3.append(dXRuntimeContext.hasError());
                        sb3.append(" tpl ");
                        sb3.append(dXRuntimeContext.getTemplateId());
                        DXRemoteLog.remoteLoge(sb3.toString());
                    } else {
                        DXError dXError5 = new DXError(this.bizType);
                        dXError5.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
                        DXError.DXErrorInfo dXErrorInfo5 = new DXError.DXErrorInfo(str4, str, i);
                        dXErrorInfo5.reason = dXRuntimeContext.getDxError().toString();
                        dXError5.dxErrorInfoList.add(dXErrorInfo5);
                        DXAppMonitor.trackerError(dXError5);
                        executeDowngrade(dXRuntimeContext);
                    }
                    if (dXRuntimeContext.hasError()) {
                        DXAppMonitor.trackerError(dXRuntimeContext.getDxError());
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                str = DXMonitorConstant.DX_MONITOR_SERVICE_ID_CHOREOGRAPHER_DOWNGRADE;
                str2 = "渲染结束 rootView";
                obj = "null";
                str3 = "hasError";
                i = 90004;
                str4 = DXMonitorConstant.DX_MONITOR_CHOREOGRAPHER;
            }
        }
        if (dXRuntimeContext.hasError()) {
            DXAppMonitor.trackerError(dXRuntimeContext.getDxError());
        }
        return dXButterRootView;
    }

    private void updateRootViewLayoutParams(DXButterRootView dXButterRootView, DXWidgetNode dXWidgetNode) {
        ViewGroup.LayoutParams layoutParams = dXButterRootView.getLayoutParams();
        if (layoutParams == null) {
            dXButterRootView.setLayoutParams(new ViewGroup.LayoutParams(dXWidgetNode.getLayoutWidth(), dXWidgetNode.getLayoutHeight()));
        } else {
            layoutParams.width = dXWidgetNode.getLayoutWidth();
            layoutParams.height = dXWidgetNode.getLayoutHeight();
        }
    }

    private DXWidgetNode loadNode(DXRuntimeContext dXRuntimeContext, DXButterRootView dXButterRootView) {
        DXWidgetNode expandWidgetNode = dXButterRootView.getExpandWidgetNode();
        if (expandWidgetNode != null) {
            return expandWidgetNode;
        }
        DXTraceUtil.beginSection(DXTraceContant.DX_CHOREOGRAPHER_BINARY_LOADER);
        DXWidgetNode templateWT = this.dxTemplateManager.getTemplateWT(dXRuntimeContext);
        if (isDowngradeV3(dXRuntimeContext)) {
            dXButterRootView.setV3(true);
            DXRemoteLog.remoteLoge("降级到V3");
            return null;
        }
        if (templateWT == null) {
            trackerError(dXRuntimeContext.getDxError(), DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_RENDER, DXError.DXERROR_GET_ORIGIN_TREE_FAIL, "获取原型树失败", null, false);
            DXRemoteLog.remoteLoge("40002获取原型树失败");
            return null;
        }
        DXWidgetNode dXWidgetNodeShallowButterClone = templateWT.shallowButterClone(dXRuntimeContext);
        dXButterRootView.setWidgetNode(dXWidgetNodeShallowButterClone);
        DXTraceUtil.endSection();
        return dXWidgetNodeShallowButterClone;
    }

    private boolean isDowngradeV3(DXRuntimeContext dXRuntimeContext) {
        DXError dxError;
        List<DXError.DXErrorInfo> list;
        if (dXRuntimeContext.hasError() && (dxError = dXRuntimeContext.getDxError()) != null && (list = dxError.dxErrorInfoList) != null && list.size() > 0) {
            Iterator<DXError.DXErrorInfo> it = dxError.dxErrorInfoList.iterator();
            while (it.hasNext()) {
                if (it.next().code == 70044) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startRender(DXWidgetNode dXWidgetNode, ViewGroup viewGroup, DXRenderOptions dXRenderOptions) {
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.beginSection("DX-Choreographer-PROGRESSIVE-RENDER name=" + dXWidgetNode.getDXRuntimeContext().getDxTemplateItem().name);
        }
        if (viewGroup instanceof INativeLayout) {
            ((INativeLayout) viewGroup).getFlattenHolder().resetCursorIndex();
        }
        progressiveRenderNode(dXWidgetNode, viewGroup, dXRenderOptions);
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.endSection();
        }
    }

    public void startRender(DXWidgetNode dXWidgetNode, ViewGroup viewGroup) {
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.beginSection("DX-Choreographer-PROGRESSIVE-RENDER name=" + dXWidgetNode.getDXRuntimeContext().getDxTemplateItem().name);
        }
        getFlattenHolder(viewGroup).resetCursorIndex();
        progressiveRenderNode(dXWidgetNode, viewGroup, DXRenderOptions.DEFAULT_RENDER_OPTIONS);
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.endSection();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlattenHolder getFlattenHolder(View view) {
        if (view instanceof INativeLayout) {
            return ((INativeLayout) view).getFlattenHolder();
        }
        Object tag = view.getTag(DXWidgetNode.TAG_WIDGET_NODE);
        if (tag instanceof DXV3WrapperLayout) {
            return ((DXV3WrapperLayout) tag).getFlattenHolder();
        }
        throw new RuntimeException("getFlattenHolder error ViewGroup is incompatible");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void progressiveRenderNode(DXWidgetNode dXWidgetNode, ViewGroup viewGroup, DXRenderOptions dXRenderOptions) {
        int i = 0;
        boolean z = dXWidgetNode.getDataParsersExprNode() != null;
        DXRuntimeContext dXRuntimeContext = dXWidgetNode.getDXRuntimeContext();
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.beginSection(dXWidgetNode.getClass().getSimpleName() + "handleNodeStatus");
        }
        if (handleNodeStatus(dXWidgetNode, viewGroup, z, dXRuntimeContext, dXRenderOptions)) {
            if (DXTraceUtil.isTraceEnableSwitch()) {
                DXTraceUtil.endSection();
                return;
            }
            return;
        }
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.endSection();
        }
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.beginSection(dXWidgetNode.getClass().getSimpleName() + "parser");
        }
        dXWidgetNode.beginParser(z);
        if (z) {
            this.dxTemplateParser.parseWidgetNode(dXWidgetNode, dXRuntimeContext);
        }
        if (dXWidgetNode.needParseAP()) {
            dXWidgetNode.parseAp();
        }
        dXWidgetNode.beforeBindChildData();
        dXWidgetNode.endParser(z);
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.endSection();
        }
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.beginSection(dXWidgetNode.getClass().getSimpleName() + "render");
        }
        dXWidgetNode.setViewContainer(viewGroup);
        dXWidgetNode.setRealViewLayoutParamWithButter(viewGroup);
        dXWidgetNode.bindEventWithButter(viewGroup.getContext());
        dXWidgetNode.renderViewWithButter(viewGroup.getContext());
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.endSection();
        }
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.beginSection(dXWidgetNode.getClass().getSimpleName() + "addView + recursiveChild");
        }
        if (dXWidgetNode instanceof IDXLayout) {
            IDXLayout iDXLayout = (IDXLayout) dXWidgetNode;
            if (iDXLayout.isLayoutFlat()) {
                if (dXWidgetNode.getChildrenCount() == 0 && !iDXLayout.isHandleListData()) {
                    iDXLayout.cloneChildNode(dXRuntimeContext);
                }
                List<DXWidgetNode> children = dXWidgetNode.getChildren();
                boolean zIsDisableDarkMode = dXWidgetNode.isDisableDarkMode();
                if (children != null) {
                    int size = children.size();
                    while (i < size) {
                        DXWidgetNode dXWidgetNode2 = children.get(i);
                        if (zIsDisableDarkMode) {
                            dXWidgetNode2.setDisableDarkMode(true);
                        }
                        progressiveRenderNode(dXWidgetNode2, viewGroup, dXRenderOptions);
                        i++;
                    }
                }
            } else {
                View nativeView = dXWidgetNode.getNativeView();
                addChildViewToParent(viewGroup, nativeView);
                if (nativeView instanceof INativeLayout) {
                    ((INativeLayout) nativeView).setWidgetNode(dXWidgetNode);
                }
                if (dXWidgetNode.getChildrenCount() == 0 && !iDXLayout.isHandleListData()) {
                    iDXLayout.cloneChildNode(dXRuntimeContext);
                }
                getFlattenHolder(nativeView).resetCursorIndex();
                List<DXWidgetNode> children2 = dXWidgetNode.getChildren();
                boolean zIsDisableDarkMode2 = dXWidgetNode.isDisableDarkMode();
                if (children2 != null) {
                    int size2 = children2.size();
                    while (i < size2) {
                        DXWidgetNode dXWidgetNode3 = children2.get(i);
                        if (zIsDisableDarkMode2) {
                            dXWidgetNode3.setDisableDarkMode(true);
                        }
                        progressiveRenderNode(dXWidgetNode3, (ViewGroup) nativeView, dXRenderOptions);
                        i++;
                    }
                }
            }
        } else {
            View nativeView2 = dXWidgetNode.getNativeView();
            if (nativeView2 != null) {
                addChildViewToParent(viewGroup, nativeView2);
            }
        }
        if (DXTraceUtil.isTraceEnableSwitch()) {
            DXTraceUtil.endSection();
        }
    }

    private boolean handleNodeStatus(DXWidgetNode dXWidgetNode, ViewGroup viewGroup, boolean z, DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions) {
        int nodeVisibleValue = dXRenderOptions.getRenderType() != 2 ? getNodeVisibleValue(dXWidgetNode, z, dXRuntimeContext) : 0;
        int status = dXWidgetNode.getStatus();
        if (status != -1) {
            if (status == 1 || status == 2) {
            }
        }
        if (nodeVisibleValue == 2) {
            dXWidgetNode.setIntAttribute(DXHashConstant.DX_VIEW_VISIBILITY, nodeVisibleValue);
            return true;
        }
        dXWidgetNode.beginSetConstAttribute(viewGroup.getContext());
        setConstAttribute(dXWidgetNode);
        dXWidgetNode.endSetConstAttribute(viewGroup.getContext());
        dXWidgetNode.updateStatus(1);
        if (dXWidgetNode.isViewStub()) {
            dXWidgetNode.setIntAttribute(DXHashConstant.DX_VIEW_VISIBILITY, nodeVisibleValue);
        }
        return nodeVisibleValue == 2;
    }

    private int getNodeVisibleValue(DXWidgetNode dXWidgetNode, boolean z, DXRuntimeContext dXRuntimeContext) {
        Object objEvaluate;
        int defaultValueForIntAttr;
        if (z && dXWidgetNode.isViewStub()) {
            DXExprNode viewStubExprNode = dXWidgetNode.getViewStubExprNode();
            Object obj = null;
            try {
                DXExprRecorder.getInstance().doBeforeExecuteASTWithEventAndContext(viewStubExprNode, null, dXRuntimeContext);
                objEvaluate = viewStubExprNode.evaluate(null, dXWidgetNode.getDXRuntimeContext());
            } catch (Exception e) {
                e = e;
            }
            try {
                DXExprRecorder.getInstance().doAfterExecuteASTWithEventAndContext(viewStubExprNode, null, dXRuntimeContext);
            } catch (Exception e2) {
                e = e2;
                obj = objEvaluate;
                if (DinamicXEngine.isDebug()) {
                    e.printStackTrace();
                }
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_EVALUEATE_EXCEPTION));
                objEvaluate = obj;
            }
            try {
                if (objEvaluate instanceof String) {
                    Integer num = dXWidgetNode.getEnumMap().get(DXHashConstant.DX_VIEW_VISIBILITY).get(String.valueOf(objEvaluate));
                    if (num == null) {
                        defaultValueForIntAttr = dXWidgetNode.getDefaultValueForIntAttr(DXHashConstant.DX_VIEW_VISIBILITY);
                    } else {
                        defaultValueForIntAttr = num.intValue();
                    }
                } else {
                    defaultValueForIntAttr = dXWidgetNode.getDefaultValueForIntAttr(DXHashConstant.DX_VIEW_VISIBILITY);
                }
                return defaultValueForIntAttr;
            } catch (Exception e3) {
                if (DinamicXEngine.isDebug()) {
                    e3.printStackTrace();
                }
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_PARSE_WT_EXPR_SET_VALUE));
            }
        }
        return 0;
    }

    private void trackerError(DXError dXError, String str, int i, String str2, Map<String, String> map, boolean z) {
        if (dXError == null || dXError.dxErrorInfoList == null) {
            return;
        }
        DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, str, i);
        dXErrorInfo.reason = str2;
        dXErrorInfo.extraParams = map;
        dXError.dxErrorInfoList.add(dXErrorInfo);
        if (z) {
            DXAppMonitor.trackerError(dXError);
        }
    }

    private void executeDowngrade(DXRuntimeContext dXRuntimeContext) {
        if (dXRuntimeContext == null) {
            return;
        }
        try {
            DXTemplateItem dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
            DXEngineConfig config = getConfig();
            if (config == null || config.isDisabledDownGrade() || getTemplateManager() == null || dxTemplateItem == null) {
                return;
            }
            getTemplateManager().downgradeTemplate(dxTemplateItem);
            postNotify(dXRuntimeContext, 1000);
        } catch (Exception e) {
            if (DinamicXEngine.isDebug()) {
                e.printStackTrace();
            }
        }
    }

    public DXTemplateManager getTemplateManager() {
        return this.dxTemplateManager;
    }

    private void postNotify(DXRuntimeContext dXRuntimeContext, int i) {
        DXNotificationCenter dXNotificationCenter;
        if (getEngineContext().getEngine() == null || (dXNotificationCenter = getEngineContext().getEngine().dxNotificationCenter) == null || dXRuntimeContext == null) {
            return;
        }
        DXTemplateUpdateRequest dXTemplateUpdateRequest = new DXTemplateUpdateRequest();
        dXTemplateUpdateRequest.item = dXRuntimeContext.getDxTemplateItem();
        dXTemplateUpdateRequest.dxUserContext = dXRuntimeContext.getDxUserContext();
        dXTemplateUpdateRequest.data = dXRuntimeContext.getData();
        dXTemplateUpdateRequest.reason = i;
        dXNotificationCenter.postNotification(dXTemplateUpdateRequest);
    }

    private void addChildViewToParent(ViewGroup viewGroup, View view) {
        FlattenHolder flattenHolder = getFlattenHolder(viewGroup);
        if (viewGroup instanceof INativeLayout) {
            if (view.getParent() == null) {
                viewGroup.addView(view, flattenHolder.getCurrentIndexCursor());
            }
            flattenHolder.incrementCursorIndex();
        } else {
            if (viewGroup.getTag(DXWidgetNode.TAG_WIDGET_NODE) instanceof DXV3WrapperLayout) {
                if (view.getParent() == null) {
                    viewGroup.addView(view, flattenHolder.getCurrentIndexCursor());
                }
                flattenHolder.incrementCursorIndex();
                return;
            }
            throw new RuntimeException("ViewGroup is incompatible");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setConstAttribute(@NonNull DXWidgetNode dXWidgetNode) {
        LongSparseArray<DXConstAttribute> constAttributeMap = dXWidgetNode.getConstAttributeMap();
        if (constAttributeMap == null) {
            return;
        }
        int size = constAttributeMap.size();
        for (int i = 0; i < size; i++) {
            DXConstAttribute dXConstAttributeValueAt = constAttributeMap.valueAt(i);
            short s = dXConstAttributeValueAt.type;
            if (s == 1) {
                dXWidgetNode.setIntAttribute(dXConstAttributeValueAt.key, dXConstAttributeValueAt.intValue);
            } else if (s == 2) {
                dXWidgetNode.setLongAttribute(dXConstAttributeValueAt.key, dXConstAttributeValueAt.longValue);
            } else if (s == 4) {
                dXWidgetNode.setDoubleAttribute(dXConstAttributeValueAt.key, Double.longBitsToDouble(dXConstAttributeValueAt.longValue));
            } else if (s == 8) {
                String str = dXConstAttributeValueAt.stringValue;
                if (TextUtils.isEmpty(str)) {
                    dXWidgetNode.getDXRuntimeContext().getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_STRING_ERROR, "className" + dXWidgetNode.getClass().getName() + " key " + dXConstAttributeValueAt.key + " value " + dXConstAttributeValueAt.longValue));
                    DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70018");
                    return;
                }
                dXWidgetNode.setStringAttribute(dXConstAttributeValueAt.key, str);
            } else if (s != 16) {
                if (s == 32) {
                    double dLongBitsToDouble = Double.longBitsToDouble(dXConstAttributeValueAt.longValue);
                    dXWidgetNode.setIntAttribute(dXConstAttributeValueAt.key, DXScreenTool.ap2px(dXWidgetNode.getDXRuntimeContext().getEngine(), dXWidgetNode.getDXRuntimeContext().getContext(), (float) dLongBitsToDouble));
                    dXWidgetNode.initScreenAttrNodeArray(size);
                    if (dXWidgetNode.getScreenAttrNodeArray() != null) {
                        dXWidgetNode.getScreenAttrNodeArray().put(dXConstAttributeValueAt.key, Double.valueOf(dLongBitsToDouble));
                    }
                } else if (s != 64) {
                    JSONObject object = null;
                    array = null;
                    JSONArray array = null;
                    object = null;
                    if (s == 128) {
                        try {
                            array = JSON.parseArray(dXConstAttributeValueAt.stringValue);
                        } catch (Exception e) {
                            if (DinamicXEngine.isDebug()) {
                                e.printStackTrace();
                            }
                        }
                        if (array == null) {
                            dXWidgetNode.getDXRuntimeContext().getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_LIST_ERROR, "className" + dXWidgetNode.getClass().getName()));
                            DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70019");
                            return;
                        }
                        dXWidgetNode.setListAttribute(dXConstAttributeValueAt.key, array);
                    } else if (s == 256) {
                        try {
                            object = JSON.parseObject(dXConstAttributeValueAt.stringValue);
                        } catch (Exception e2) {
                            if (DinamicXEngine.isDebug()) {
                                e2.printStackTrace();
                            }
                        }
                        if (object == null) {
                            dXWidgetNode.getDXRuntimeContext().getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", 70020, "className" + dXWidgetNode.getClass().getName() + " key " + dXConstAttributeValueAt.key + " value " + dXConstAttributeValueAt.longValue));
                            DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70020");
                            return;
                        }
                        dXWidgetNode.setMapAttribute(dXConstAttributeValueAt.key, object);
                    } else if (s != 512) {
                        if (s != 2048) {
                            continue;
                        } else {
                            String str2 = dXConstAttributeValueAt.stringValue;
                            if (TextUtils.isEmpty(str2)) {
                                dXWidgetNode.getDXRuntimeContext().getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_WIDGET_ERROR_70043, "className" + dXWidgetNode.getClass().getName() + " key " + dXConstAttributeValueAt.key + " value " + dXConstAttributeValueAt.longValue));
                                DXRemoteLog.remoteLoge(" DXBinaryLoader createWidgetTree error 70043");
                                return;
                            }
                            dXWidgetNode.setStringAttribute(dXConstAttributeValueAt.key, str2);
                        }
                    }
                } else {
                    dXWidgetNode.setIntAttribute(dXConstAttributeValueAt.key, DXScreenTool.dip2px(dXWidgetNode.getDXRuntimeContext().getContext(), (float) Double.longBitsToDouble(dXConstAttributeValueAt.longValue)));
                }
            }
        }
        if (dXWidgetNode.getScreenAttrNodeArray() != null) {
            dXWidgetNode.setStatFlag(2097152);
        }
    }

    private void resetBindingXAnimation(DXRootView dXRootView) {
        try {
            DXBindingXManager bindingXManager = dXRootView.getBindingXManager();
            if (bindingXManager != null) {
                bindingXManager.resetAnimationOnRootView(dXRootView);
            }
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
            DXError dXError = new DXError(getBizType());
            dXError.dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_RESET_BINDINGX, DXError.RESET_ANIMATION_CRASH, DXExceptionUtil.getStackTrace(e)));
            DXAppMonitor.trackerError(dXError);
        }
    }

    public DXLongSparseArray<IDXBuilderWidgetNode> wrapKernelWidgetNodes(DXLongSparseArray<IDXBuilderWidgetNode> dXLongSparseArray) {
        if (dXLongSparseArray == null) {
            return null;
        }
        DXLongSparseArray<IDXBuilderWidgetNode> dXLongSparseArray2 = new DXLongSparseArray<>(50);
        for (int i = 0; i < dXLongSparseArray.size(); i++) {
            long jKeyAt = dXLongSparseArray.keyAt(i);
            IDXBuilderWidgetNode iDXBuilderWidgetNodeValueAt = dXLongSparseArray.valueAt(i);
            if (jKeyAt == DXHashConstant.DX_WIDGET_TEXTVIEW) {
                dXLongSparseArray2.put(jKeyAt, new DXWrapperBuilder(new DXButterTextWidgetNode.Builder(), this.butterStrategyManager.getStrategy(jKeyAt)));
            } else if (jKeyAt == DXHashConstant.DX_WIDGET_FASTTEXTVIEW) {
                dXLongSparseArray2.put(jKeyAt, new DXWrapperBuilder(new DXButterFastTextWidgetNode.Builder(), this.butterStrategyManager.getStrategy(jKeyAt)));
            } else if (jKeyAt == DXHashConstant.DX_WIDGET_CHECKBOX) {
                dXLongSparseArray2.put(jKeyAt, new DXWrapperBuilder(new DXButterCheckBoxWidgetNode.Builder(), this.butterStrategyManager.getStrategy(jKeyAt)));
            } else if (jKeyAt == DXHashConstant.DX_WIDGET_SWITCH) {
                dXLongSparseArray2.put(jKeyAt, new DXWrapperBuilder(new DXButterSwitchWidgetNode.Builder(), this.butterStrategyManager.getStrategy(jKeyAt)));
            } else if (jKeyAt == DXHashConstant.DX_WIDGET_IMAGEVIEW) {
                dXLongSparseArray2.put(jKeyAt, new DXWrapperBuilder(new DXButterImageWidgetNode.Builder(), this.butterStrategyManager.getStrategy(jKeyAt)));
            } else if (jKeyAt == DXHashConstant.DXIMAGEGIFVIEW_IMAGEGIFVIEW) {
                dXLongSparseArray2.put(jKeyAt, new DXWrapperBuilder(new DXButterImageWidgetNode.Builder(), this.butterStrategyManager.getStrategy(jKeyAt)));
            } else if (this.butterStrategyManager.getStrategy(jKeyAt) != null) {
                dXLongSparseArray2.put(jKeyAt, new DXWrapperBuilder(iDXBuilderWidgetNodeValueAt, this.butterStrategyManager.getStrategy(jKeyAt)));
            }
        }
        if (DXGlobalCenter.getGlobalButterWidgetNodeMap() != null) {
            DXLongSparseArray<IDXBuilderWidgetNode> globalButterWidgetNodeMap = DXGlobalCenter.getGlobalButterWidgetNodeMap();
            for (int i2 = 0; i2 < globalButterWidgetNodeMap.size(); i2++) {
                long jKeyAt2 = globalButterWidgetNodeMap.keyAt(i2);
                IDXBuilderWidgetNode iDXBuilderWidgetNodeValueAt2 = globalButterWidgetNodeMap.valueAt(i2);
                if (!(iDXBuilderWidgetNodeValueAt2 instanceof DXV3WrapperWidgetNode.Builder) && !(iDXBuilderWidgetNodeValueAt2 instanceof DXV3WrapperLayout.Builder)) {
                    dXLongSparseArray2.put(jKeyAt2, new DXWrapperBuilder(iDXBuilderWidgetNodeValueAt2, this.butterStrategyManager.getStrategy(jKeyAt2)));
                } else {
                    dXLongSparseArray2.put(jKeyAt2, iDXBuilderWidgetNodeValueAt2);
                }
            }
        }
        return dXLongSparseArray2;
    }

    public IDXBuilderWidgetNode wrapWidgetNode(long j, IDXBuilderWidgetNode iDXBuilderWidgetNode) {
        if (iDXBuilderWidgetNode == null) {
            return null;
        }
        IDXWidgetNodeStrategy strategy = this.butterStrategyManager.getStrategy(j);
        if (strategy != null) {
            return new DXWrapperBuilder(iDXBuilderWidgetNode, strategy);
        }
        return new DXWrapperBuilder(iDXBuilderWidgetNode, this.butterStrategyManager.getCompatibleStrategy());
    }

    public DXResult<DXRootView> getPreRenderHitResult(DXButterRootView dXButterRootView, DXRuntimeContext dXRuntimeContext, int i) {
        DXRootView cacheView = DXViewPoolManager.getInstance().getCacheView(dXRuntimeContext.getContext(), dXRuntimeContext.getBizType(), dXRuntimeContext.getIdentify());
        if (cacheView == null || cacheView.getWidgetNode() == null) {
            return null;
        }
        dXButterRootView.cloneWithCacheView(cacheView);
        DXRuntimeContext dXRuntimeContext2 = cacheView.getWidgetNode().getDXRuntimeContext();
        dXRuntimeContext2.runtimeContextBase.rootViewWeakReference = new WeakReference<>(dXButterRootView);
        dXRuntimeContext2.runtimeContextBase.dxButterV35RenderPipelineWeakReference = new WeakReference<>(this);
        dXRuntimeContext2.dxButterContext.templateItem = dXRuntimeContext.getDxTemplateItem();
        dXRuntimeContext2.dxButterContext.dxError = dXRuntimeContext.getDxError();
        dXRuntimeContext2.dxButterContext.data = dXRuntimeContext.getData();
        dXRuntimeContext2.runtimeContextBase.dxUserContext = dXRuntimeContext.getDxUserContext();
        dXRuntimeContext2.runtimeContextBase.userContext = dXRuntimeContext.getUserContext();
        dXRuntimeContext2.runtimeContextBase.renderType = dXRuntimeContext.getRenderType();
        dXRuntimeContext2.runtimeContextBase.rootWidthSpec = dXRuntimeContext.getRootWidthSpec();
        dXRuntimeContext2.runtimeContextBase.rootHeightSpec = dXRuntimeContext.getRootHeightSpec();
        return new DXResult<>(dXButterRootView);
    }
}
