package com.taobao.android.dinamicx.widget.recycler.manager;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DXWidgetNodeParser;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx_v4.parser.DXNodeParser;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.util.DXNodeParserUtil;
import com.taobao.android.dxv4common.v4protocol.IDXExpressionEngine;

/* JADX INFO: loaded from: classes6.dex */
public class DXRecyclerTemplateUtil {
    private static DXNodeParser nodeParserV4;
    private static DXWidgetNodeParser widgetNodeParser;

    public static DXTemplateWidgetNode getParentTemplateWidgetNode(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return null;
        }
        while (dXWidgetNode.getParentWidget() != null) {
            DXWidgetNode parentWidget = dXWidgetNode.getParentWidget();
            if ((dXWidgetNode instanceof DXTemplateWidgetNode) && (parentWidget instanceof DXRecyclerLayout)) {
                return (DXTemplateWidgetNode) dXWidgetNode;
            }
            dXWidgetNode = parentWidget;
        }
        return null;
    }

    public static boolean getIfValue(@NonNull DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext) {
        DXExpressionVar dXExpressionVar = null;
        Object objEvaluate = null;
        dXExpressionVar = null;
        if (dXWidgetNode.isV4Node()) {
            if (dXWidgetNode.getDxv4Properties().getDynamicPropertyMap() == null) {
                return ((DXTemplateWidgetNode) dXWidgetNode).getAttrIf() != 0;
            }
            if (dXWidgetNode.getDxv4Properties().getDynamicPropertyMap().get(754805L) == null) {
                return true;
            }
            try {
                IDXExpressionEngine.EngineResult engineResultExeExprWithIndex = DXNodeParserUtil.exeExprWithIndex(dXRuntimeContext, dXWidgetNode.getDxv4Properties().getDynamicPropertyMap().get(754805L).getExprIndex());
                if (engineResultExeExprWithIndex.success) {
                    dXExpressionVar = engineResultExeExprWithIndex.result;
                }
            } catch (Exception unused) {
            }
            if (dXExpressionVar != null) {
                return dXExpressionVar.convertToBool();
            }
            return false;
        }
        if (dXWidgetNode.getDataParsersExprNode() == null) {
            return ((DXTemplateWidgetNode) dXWidgetNode).getAttrIf() != 0;
        }
        if (dXWidgetNode.getDataParsersExprNode().get(795925L) == null) {
            return true;
        }
        try {
            objEvaluate = dXWidgetNode.getDataParsersExprNode().get(795925L).evaluate(null, dXRuntimeContext);
        } catch (Exception unused2) {
        }
        if (objEvaluate instanceof String) {
            return "true".equalsIgnoreCase((String) objEvaluate);
        }
        if (objEvaluate instanceof Boolean) {
            return ((Boolean) objEvaluate).booleanValue();
        }
        return false;
    }

    public static void processTemplateProperties(DXTemplateWidgetNode dXTemplateWidgetNode, int i) {
        if (DXConfigCenter.isOpenFixTmallTempScroll()) {
            if (dXTemplateWidgetNode.isV4Node()) {
                if (dXTemplateWidgetNode.getDxv4Properties().getDynamicPropertyMap() != null && (dXTemplateWidgetNode.getParentWidget() instanceof DXRecyclerLayout) && dXTemplateWidgetNode.getDxv4Properties().getDynamicPropertyMap().get(DXHashConstant.DX_VIEW_USERID) != null) {
                    try {
                        IDXExpressionEngine.EngineResult engineResultExeExprWithIndex = DXNodeParserUtil.exeExprWithIndex(dXTemplateWidgetNode, dXTemplateWidgetNode.getDxv4Properties().getDynamicPropertyMap().get(DXHashConstant.DX_VIEW_USERID).getExprIndex());
                        if (engineResultExeExprWithIndex.success) {
                            dXTemplateWidgetNode.setStringAttribute(DXHashConstant.DX_VIEW_USERID, engineResultExeExprWithIndex.result.convertToString());
                            if (!TextUtils.isEmpty(dXTemplateWidgetNode.getUserId())) {
                                ((DXRecyclerLayout) dXTemplateWidgetNode.getParentWidget()).getCellUserId2PositionMap().put(dXTemplateWidgetNode.getUserId(), Integer.valueOf(i));
                            }
                        }
                    } catch (Exception e) {
                        DXExceptionUtil.printStack(e);
                    }
                }
                dXTemplateWidgetNode.setDataIndex(i);
                parseTemplateWidgetNodeV4(dXTemplateWidgetNode);
                return;
            }
            if (dXTemplateWidgetNode.getDataParsersExprNode() != null && (dXTemplateWidgetNode.getParentWidget() instanceof DXRecyclerLayout) && dXTemplateWidgetNode.getDataParsersExprNode().get(DXHashConstant.DX_VIEW_USERID) != null) {
                try {
                    Object objEvaluate = dXTemplateWidgetNode.getDataParsersExprNode().get(DXHashConstant.DX_VIEW_USERID).evaluate(null, dXTemplateWidgetNode.getDXRuntimeContext());
                    if (objEvaluate instanceof String) {
                        dXTemplateWidgetNode.setStringAttribute(DXHashConstant.DX_VIEW_USERID, String.valueOf(objEvaluate));
                    }
                    if (!TextUtils.isEmpty(dXTemplateWidgetNode.getUserId())) {
                        ((DXRecyclerLayout) dXTemplateWidgetNode.getParentWidget()).getCellUserId2PositionMap().put(dXTemplateWidgetNode.getUserId(), Integer.valueOf(i));
                    }
                } catch (Exception unused) {
                }
            }
            dXTemplateWidgetNode.setDataIndex(i);
            parseTemplateWidgetNode(dXTemplateWidgetNode);
            return;
        }
        processNameVersion(dXTemplateWidgetNode);
    }

    public static void processNameVersion(DXTemplateWidgetNode dXTemplateWidgetNode) {
        if (!TextUtils.isEmpty(dXTemplateWidgetNode.getSlotId())) {
            dXTemplateWidgetNode.processContainsSlotIdTemplate();
            return;
        }
        if (dXTemplateWidgetNode.getDataParsersExprNode() == null) {
            return;
        }
        if (dXTemplateWidgetNode.getDataParsersExprNode().get(DXTemplateWidgetNode.DXTEMPLATE_NAME) != null) {
            try {
                Object objEvaluate = dXTemplateWidgetNode.getDataParsersExprNode().get(DXTemplateWidgetNode.DXTEMPLATE_NAME).evaluate(null, dXTemplateWidgetNode.getDXRuntimeContext());
                if (objEvaluate instanceof String) {
                    dXTemplateWidgetNode.setStringAttribute(DXTemplateWidgetNode.DXTEMPLATE_NAME, String.valueOf(objEvaluate));
                }
            } catch (Exception unused) {
            }
        }
        if (dXTemplateWidgetNode.getDataParsersExprNode().get(DXTemplateWidgetNode.DXTEMPLATE_VERSION) != null) {
            try {
                Object objEvaluate2 = dXTemplateWidgetNode.getDataParsersExprNode().get(DXTemplateWidgetNode.DXTEMPLATE_VERSION).evaluate(null, dXTemplateWidgetNode.getDXRuntimeContext());
                if (objEvaluate2 != null) {
                    dXTemplateWidgetNode.setStringAttribute(DXTemplateWidgetNode.DXTEMPLATE_VERSION, String.valueOf(objEvaluate2));
                }
            } catch (Exception unused2) {
            }
        }
    }

    private static void parseTemplateWidgetNode(DXTemplateWidgetNode dXTemplateWidgetNode) {
        if (widgetNodeParser == null) {
            widgetNodeParser = new DXWidgetNodeParser();
        }
        widgetNodeParser.parseWidgetNodeAttrOnly(dXTemplateWidgetNode, true);
        if (TextUtils.isEmpty(dXTemplateWidgetNode.getSlotId())) {
            return;
        }
        dXTemplateWidgetNode.processContainsSlotIdTemplate();
    }

    private static void parseTemplateWidgetNodeV4(DXTemplateWidgetNode dXTemplateWidgetNode) {
        if (nodeParserV4 == null) {
            nodeParserV4 = new DXNodeParser();
        }
        nodeParserV4.processProperties(dXTemplateWidgetNode);
        nodeParserV4.processFlag(dXTemplateWidgetNode, true);
        if (!TextUtils.isEmpty(dXTemplateWidgetNode.getSlotId())) {
            throw new RuntimeException("slot 相关的还未处理");
        }
    }
}
