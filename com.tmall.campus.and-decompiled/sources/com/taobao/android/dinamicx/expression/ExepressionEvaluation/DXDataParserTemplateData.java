package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.expression.DXExprNode;
import com.taobao.android.dinamicx.expression.parser.DXExpressionParser;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dxv4common.util.DXNodeParserUtil;
import com.taobao.android.dxv4common.v4protocol.IDXExpressionEngine;
import com.taobao.android.megautils.KeyPathUtils;
import java.util.List;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserTemplateData extends DXExpressionParser {
    public static final long DX_PARSER_TEMPLATEDATA = -1464634009013122078L;
    private static final int DataTypeConstantOfNonString = 2;
    private static final int DataTypeConstantOfString = 1;
    private static final int DataTypeExpr = 0;
    public static final int TYPE_CONSTANT = 0;
    public static final int TYPE_EXPR = 1;
    DXDataParserTemplateDataOld dataParserTemplateDataOld = new DXDataParserTemplateDataOld();

    @Override // com.taobao.android.dinamicx.expression.parser.DXExpressionParser, com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (!DXConfigCenter.optimiseTemplateData()) {
            return this.dataParserTemplateDataOld.evalWithArgs(objArr, dXRuntimeContext);
        }
        if (objArr == null || objArr.length == 0) {
            return getTemplateData(dXRuntimeContext, null);
        }
        if (objArr.length > 1) {
            return null;
        }
        Object obj = objArr[0];
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        StringTokenizer stringTokenizer = new StringTokenizer(str, KeyPathUtils.DELIMITER, false);
        return getExpressionValue(str, stringTokenizer.hasMoreTokens() ? getTemplateData(dXRuntimeContext, stringTokenizer.nextToken()) : null, dXRuntimeContext);
    }

    private JSONObject getTemplateData(DXRuntimeContext dXRuntimeContext, String str) {
        JSONObject data;
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = dXRuntimeContext.getWidgetNode().queryRootWidgetNode();
        if (dXWidgetNodeQueryRootWidgetNode == null) {
            return null;
        }
        DXWidgetNode parentWidget = dXWidgetNodeQueryRootWidgetNode.getParentWidget();
        if (!(parentWidget instanceof DXTemplateWidgetNode)) {
            return null;
        }
        DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) parentWidget;
        JSONObject parsedTemplateData = dXTemplateWidgetNode.getParsedTemplateData();
        List<String> parsedKey = dXTemplateWidgetNode.getParsedKey();
        if (parsedTemplateData != null && !parsedTemplateData.isEmpty() && parsedTemplateData.containsKey(str)) {
            return parsedTemplateData;
        }
        if (parsedKey == null || !parsedKey.contains(str)) {
            JSONObject jSONObject = dXTemplateWidgetNode.get_templateData();
            if (jSONObject == null) {
                return null;
            }
            if (parentWidget.isV4Node()) {
                data = parseDataV4(jSONObject, parentWidget, parentWidget.getDXRuntimeContext(), str);
            } else {
                data = parseData(jSONObject, parentWidget.getDXRuntimeContext(), str);
            }
            if (data != null) {
                if (parsedTemplateData == null) {
                    parsedTemplateData = new JSONObject();
                }
                parsedTemplateData.putAll(data);
            }
            ((DXTemplateWidgetNode) parentWidget).setParsedTemplateData(parsedTemplateData);
        }
        return parsedTemplateData;
    }

    private JSONObject parseDataV4(JSONObject jSONObject, DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, String str) {
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        Object obj = jSONObject.get(str);
        if (!(obj instanceof JSONObject)) {
            return null;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        int iIntValue = jSONObject2.getInteger("t").intValue();
        if (iIntValue == 0) {
            Object objEvaluateWithHashAndNode = evaluateWithHashAndNode(dXRuntimeContext.getWidgetNode(), jSONObject2.getInteger("v").intValue(), str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(str, objEvaluateWithHashAndNode);
            return jSONObject3;
        }
        if (1 == iIntValue) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(str, dXWidgetNode.getDxv4Properties().getConstantContent().get(jSONObject2.getInteger("v").intValue()));
            return jSONObject4;
        }
        if (2 != iIntValue) {
            return null;
        }
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put(str, jSONObject2.get("v"));
        return jSONObject5;
    }

    private JSONObject parseData(JSONObject jSONObject, DXRuntimeContext dXRuntimeContext, String str) {
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        Object obj = jSONObject.get(str);
        if (!(obj instanceof JSONObject)) {
            return null;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (1 == jSONObject2.getInteger("t").intValue()) {
            Object objEvaluateWithHashAndNode = evaluateWithHashAndNode(dXRuntimeContext.getWidgetNode(), jSONObject2.getLongValue("v"), str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(str, objEvaluateWithHashAndNode);
            return jSONObject3;
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put(str, jSONObject2.get("v"));
        return jSONObject4;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    private static DXLongSparseArray<DXExprNode> getRecentRootCodeMap(DXWidgetNode dXWidgetNode) {
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = dXWidgetNode.queryRootWidgetNode();
        if (dXWidgetNodeQueryRootWidgetNode == null) {
            return null;
        }
        if (dXWidgetNodeQueryRootWidgetNode.getCodeMap() != null) {
            DXWidgetNode parentWidget = dXWidgetNodeQueryRootWidgetNode.getParentWidget();
            if (parentWidget instanceof DXTemplateWidgetNode) {
                DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) parentWidget;
                if (!dXTemplateWidgetNode.getHasSlot() && TextUtils.isEmpty(dXTemplateWidgetNode.getSlotId())) {
                    return dXWidgetNodeQueryRootWidgetNode.getCodeMap();
                }
            } else {
                return dXWidgetNodeQueryRootWidgetNode.getCodeMap();
            }
        }
        if (dXWidgetNodeQueryRootWidgetNode.getParentWidget() instanceof DXTemplateWidgetNode) {
            return getRecentRootCodeMap(dXWidgetNodeQueryRootWidgetNode.getParentWidget());
        }
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Object evaluateWithHashAndNode(DXWidgetNode dXWidgetNode, long j, String str) {
        IDXExpressionEngine.EngineResult engineResultExeExprWithIndex;
        DXWidgetNode recentCodeMapNew = getRecentCodeMapNew(dXWidgetNode, j);
        if (recentCodeMapNew == null) {
            DXLog.m78473e("key " + str + " root 是null");
            return null;
        }
        if (!recentCodeMapNew.isV4Node()) {
            DXLongSparseArray<DXExprNode> codeMap = recentCodeMapNew.getCodeMap();
            if (codeMap == null) {
                DXLog.m78473e("key " + str + " mCodeMap 是null");
                return null;
            }
            DXExprNode dXExprNode = codeMap.get(j);
            if (dXExprNode == null) {
                DXLog.m78473e("key " + str + " exprNode 是null");
                return null;
            }
            return dXExprNode.evaluate(null, dXWidgetNode.getDXRuntimeContext());
        }
        if (recentCodeMapNew.isV4Node() && (engineResultExeExprWithIndex = DXNodeParserUtil.exeExprWithIndex(dXWidgetNode, (int) j)) != null && engineResultExeExprWithIndex.success) {
            return engineResultExeExprWithIndex.result.getValue();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        if (r3.getCodeMap().get(r4) != null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DXWidgetNode getRecentCodeMapNew(DXWidgetNode dXWidgetNode, long j) {
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = dXWidgetNode.queryRootWidgetNode();
        if (dXWidgetNodeQueryRootWidgetNode == null) {
            return null;
        }
        if (!dXWidgetNodeQueryRootWidgetNode.isV4Node() && dXWidgetNodeQueryRootWidgetNode.getCodeMap() != null) {
            DXWidgetNode parentWidget = dXWidgetNodeQueryRootWidgetNode.getParentWidget();
            if (parentWidget instanceof DXTemplateWidgetNode) {
                DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) parentWidget;
                if (!dXTemplateWidgetNode.getHasSlot() && TextUtils.isEmpty(dXTemplateWidgetNode.getSlotId())) {
                    return dXWidgetNodeQueryRootWidgetNode;
                }
                if (dXWidgetNodeQueryRootWidgetNode.getCodeMap() != null) {
                }
            }
            return dXWidgetNodeQueryRootWidgetNode;
        }
        if (dXWidgetNodeQueryRootWidgetNode.isV4Node() && dXWidgetNodeQueryRootWidgetNode.getDxv4Properties().getExprGroupArray() != null) {
            DXWidgetNode parentWidget2 = dXWidgetNodeQueryRootWidgetNode.getParentWidget();
            if (parentWidget2 instanceof DXTemplateWidgetNode) {
                DXTemplateWidgetNode dXTemplateWidgetNode2 = (DXTemplateWidgetNode) parentWidget2;
                if (!dXTemplateWidgetNode2.getHasSlot() && TextUtils.isEmpty(dXTemplateWidgetNode2.getSlotId())) {
                    return dXWidgetNodeQueryRootWidgetNode;
                }
            } else if (dXWidgetNodeQueryRootWidgetNode.getParentWidget() == null) {
                return dXWidgetNodeQueryRootWidgetNode;
            }
        }
        if (dXWidgetNodeQueryRootWidgetNode.getParentWidget() instanceof DXTemplateWidgetNode) {
            return getRecentCodeMapNew(dXWidgetNodeQueryRootWidgetNode.getParentWidget(), j);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        if (android.text.TextUtils.isEmpty(r1.getSlotId()) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DXWidgetNode getRecentRoot(DXWidgetNode dXWidgetNode) {
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = dXWidgetNode.queryRootWidgetNode();
        if (dXWidgetNodeQueryRootWidgetNode == null) {
            return null;
        }
        if (!dXWidgetNodeQueryRootWidgetNode.isV4Node() && dXWidgetNodeQueryRootWidgetNode.getCodeMap() != null) {
            DXWidgetNode parentWidget = dXWidgetNodeQueryRootWidgetNode.getParentWidget();
            if (parentWidget instanceof DXTemplateWidgetNode) {
                DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) parentWidget;
                if (!dXTemplateWidgetNode.getHasSlot()) {
                }
            }
            return dXWidgetNodeQueryRootWidgetNode;
        }
        if (dXWidgetNodeQueryRootWidgetNode.isV4Node() && dXWidgetNodeQueryRootWidgetNode.getDxv4Properties().getExprGroupArray() != null) {
            DXWidgetNode parentWidget2 = dXWidgetNodeQueryRootWidgetNode.getParentWidget();
            if (parentWidget2 instanceof DXTemplateWidgetNode) {
                DXTemplateWidgetNode dXTemplateWidgetNode2 = (DXTemplateWidgetNode) parentWidget2;
                if (!dXTemplateWidgetNode2.getHasSlot() && TextUtils.isEmpty(dXTemplateWidgetNode2.getSlotId())) {
                    return dXWidgetNodeQueryRootWidgetNode;
                }
            } else if (dXWidgetNodeQueryRootWidgetNode.getParentWidget() == null) {
                return dXWidgetNodeQueryRootWidgetNode;
            }
        }
        if (dXWidgetNodeQueryRootWidgetNode.getParentWidget() instanceof DXTemplateWidgetNode) {
            return getRecentRoot(dXWidgetNodeQueryRootWidgetNode.getParentWidget());
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "templateData";
    }
}
