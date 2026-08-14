package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.DXExprNode;
import com.taobao.android.dinamicx.expression.parser.DXExpressionParser;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserTemplateDataOld extends DXExpressionParser {
    public static final long DX_PARSER_TEMPLATEDATA = -1464634009013122078L;
    public static final int TYPE_CONSTANT = 0;
    public static final int TYPE_EXPR = 1;

    @Override // com.taobao.android.dinamicx.expression.parser.DXExpressionParser, com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        return super.evalWithArgs(objArr, dXRuntimeContext);
    }

    private JSONObject getTemplateData(DXRuntimeContext dXRuntimeContext) {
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
        if (parsedTemplateData != null && !parsedTemplateData.isEmpty()) {
            return parsedTemplateData;
        }
        JSONObject jSONObject = dXTemplateWidgetNode.get_templateData();
        if (jSONObject == null) {
            return null;
        }
        JSONObject data = parseData(jSONObject, parentWidget.getDXRuntimeContext());
        ((DXTemplateWidgetNode) parentWidget).setParsedTemplateData(data);
        return data;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXExpressionParser
    public Object getData(DXRuntimeContext dXRuntimeContext) {
        return getTemplateData(dXRuntimeContext);
    }

    private JSONObject parseData(JSONObject jSONObject, DXRuntimeContext dXRuntimeContext) {
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof JSONObject) {
                JSONObject jSONObject3 = (JSONObject) value;
                if (1 != jSONObject3.getInteger("t").intValue()) {
                    jSONObject2.put(entry.getKey(), jSONObject3.get("v"));
                } else {
                    long longValue = jSONObject3.getLongValue("v");
                    DXLongSparseArray<DXExprNode> recentRootCodeMap = getRecentRootCodeMap(dXRuntimeContext.getWidgetNode());
                    String key = entry.getKey();
                    if (recentRootCodeMap == null) {
                        DXLog.m78473e("key " + key + " mCodeMap 是null");
                    } else {
                        DXExprNode dXExprNode = recentRootCodeMap.get(longValue);
                        if (dXExprNode == null) {
                            DXLog.m78473e("key " + key + " exprNode 是null");
                        } else {
                            jSONObject2.put(entry.getKey(), dXExprNode.evaluate(null, dXRuntimeContext));
                        }
                    }
                }
            }
        }
        return jSONObject2;
    }

    public static DXLongSparseArray<DXExprNode> getRecentRootCodeMap(DXWidgetNode dXWidgetNode) {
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
}
