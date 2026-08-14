package com.taobao.android.dinamicx.bindingx;

import android.text.TextUtils;
import android.view.View;
import com.alibaba.android.bindingx.plugin.android.NativeViewFinder;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXPublicConstant;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.widget.DXFlattenNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;

/* JADX INFO: loaded from: classes6.dex */
public class DXBindingXNativeViewFinder implements NativeViewFinder {
    @Override // com.alibaba.android.bindingx.plugin.android.NativeViewFinder
    public View findViewBy(View view, String str) {
        if (view == null || TextUtils.isEmpty(str)) {
            if (DinamicXEngine.isDebug()) {
                DXLog.logeBindingX("未找到" + str + "对应的view  原因为：  view == null || TextUtils.isEmpty(ref)");
            }
            return null;
        }
        DXWidgetNode flattenWidget = getFlattenWidget(view);
        if ((flattenWidget == null || !flattenWidget.isEnableButter()) && DXABGlobalManager.isOpenFlattenOpt()) {
            return findViewByOpt(view, str);
        }
        if (flattenWidget == null || flattenWidget.getReferenceNode() == null) {
            if (DinamicXEngine.isDebug()) {
                DXLog.logeBindingX("未找到" + str + "对应的view  原因为： 拍平节点是空或者其对应的展开节点是空flattenWidget == null || flattenWidget.getReferenceNode() == null");
            }
            return null;
        }
        DXWidgetNode referenceNode = flattenWidget.getReferenceNode();
        if (referenceNode != view.getTag(DXPublicConstant.TAG_ANIMATION_EXPANDED_WIDGET_ON_VIEW)) {
            if (DinamicXEngine.isDebug()) {
                DXLog.logeBindingX("未找到" + str + "对应的view  原因为： expandWidget != view.getTag(DXPublicConstant.TAG_ANIMATION_EXPANDED_WIDGET_ON_VIEW)");
            }
            return null;
        }
        if (DXBindingXUtil.checkRootViewIsReuse(referenceNode)) {
            if (DinamicXEngine.isDebug()) {
                DXLog.logeBindingX("未找到" + str + "对应的view  原因为： 当前rootview已经被复用");
            }
            return null;
        }
        String strSplitElement = DXBindingXManager.splitElement(str);
        if ("this".equalsIgnoreCase(strSplitElement)) {
            if (referenceNode.getReferenceNode() == null || referenceNode.getReferenceNode().getWRView() == null) {
                if (DinamicXEngine.isDebug()) {
                    DXLog.logeBindingX("未找到" + str + "对应的view  原因为： 对应的节点上面的view已经不存在");
                }
                return null;
            }
            return referenceNode.getReferenceNode().getWRView().get();
        }
        DXWidgetNode dXWidgetNodeQueryWTByUserId = !DXConfigCenter.useNewQueryNodeByIdBiztype(referenceNode.getDXRuntimeContext()) ? referenceNode.queryWTByUserId(strSplitElement) : null;
        if (dXWidgetNodeQueryWTByUserId == null || dXWidgetNodeQueryWTByUserId.getReferenceNode() == null) {
            dXWidgetNodeQueryWTByUserId = referenceNode.queryWidgetNodeByUserId(strSplitElement);
        }
        if (dXWidgetNodeQueryWTByUserId == null || dXWidgetNodeQueryWTByUserId.getReferenceNode() == null || dXWidgetNodeQueryWTByUserId.getReferenceNode().getWRView() == null) {
            if (DinamicXEngine.isDebug()) {
                DXLog.logeBindingX("未找到" + str + "对应的view  原因为： 找不到对应的节点，或者对应节点的view不存，请检查模版bindingX.json是否书写正确");
            }
            return null;
        }
        return dXWidgetNodeQueryWTByUserId.getReferenceNode().getWRView().get();
    }

    public View findViewByOpt(View view, String str) {
        DXFlattenNode flattenNodeFromView = DXUtils.getFlattenNodeFromView(view);
        if (flattenNodeFromView == null) {
            if (DinamicXEngine.isDebug()) {
                DXLog.logeBindingX("未找到" + str + "对应的view  原因为： 拍平节点是空flattenNode == null ");
            }
            return null;
        }
        DXWidgetNode widget = flattenNodeFromView.getWidget();
        if (widget != view.getTag(DXPublicConstant.TAG_ANIMATION_EXPANDED_WIDGET_ON_VIEW)) {
            if (DinamicXEngine.isDebug()) {
                DXLog.logeBindingX("未找到" + str + "对应的view  原因为： expandWidget != view.getTag(DXPublicConstant.TAG_ANIMATION_EXPANDED_WIDGET_ON_VIEW)");
            }
            return null;
        }
        if (DXBindingXUtil.checkRootViewIsReuse(widget)) {
            if (DinamicXEngine.isDebug()) {
                DXLog.logeBindingX("未找到" + str + "对应的view  原因为： 当前rootview已经被复用");
            }
            return null;
        }
        String strSplitElement = DXBindingXManager.splitElement(str);
        if ("this".equalsIgnoreCase(strSplitElement)) {
            if (widget.getReferenceNode() == null || widget.getReferenceNode().getWRView() == null) {
                if (DinamicXEngine.isDebug()) {
                    DXLog.logeBindingX("未找到" + str + "对应的view  原因为： 对应的节点上面的view已经不存在");
                }
                return null;
            }
            return flattenNodeFromView.getView();
        }
        DXWidgetNode dXWidgetNodeQueryWTByUserId = !DXConfigCenter.useNewQueryNodeByIdBiztype(widget.getDXRuntimeContext()) ? widget.queryWTByUserId(strSplitElement) : null;
        if (dXWidgetNodeQueryWTByUserId == null || dXWidgetNodeQueryWTByUserId.getFlattenNode() == null) {
            dXWidgetNodeQueryWTByUserId = widget.queryWidgetNodeByUserId(strSplitElement);
        }
        if (dXWidgetNodeQueryWTByUserId == null || dXWidgetNodeQueryWTByUserId.getFlattenNode() == null || dXWidgetNodeQueryWTByUserId.getFlattenNode().getView() == null) {
            if (DinamicXEngine.isDebug()) {
                DXLog.logeBindingX("未找到" + str + "对应的view  原因为： 找不到对应的节点，或者对应节点的view不存，请检查模版bindingX.json是否书写正确");
            }
            return null;
        }
        return dXWidgetNodeQueryWTByUserId.getFlattenNode().getView();
    }

    private DXWidgetNode getFlattenWidget(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof DXRootView) {
            return ((DXRootView) view).getFlattenWidgetNode();
        }
        DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(view);
        if (nodeFromTagWidgetNodeOnView instanceof DXWidgetNode) {
            return nodeFromTagWidgetNodeOnView;
        }
        return null;
    }

    private DXRootView getDXRootView(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof DXRootView) {
            return (DXRootView) view;
        }
        while (view.getParent() != null && !(view instanceof DXRootView)) {
            view = (View) view.getParent();
        }
        if (view instanceof DXRootView) {
            return (DXRootView) view;
        }
        return null;
    }
}
