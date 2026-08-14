package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.expression.parser.DXEventChainEventDataDataParser;
import com.taobao.android.dinamicx.util.JSONUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserDxEventProp extends DXEventChainEventDataDataParser {
    public static final long DX_PARSER_DXEVENTPROP = -3357931786827536758L;

    public Object evalWithEvent(DXEvent dXEvent, Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        JSONObject objPropToJson;
        Object objEvalWithArgs = super.evalWithArgs(objArr, dXRuntimeContext);
        if (objEvalWithArgs != null) {
            return objEvalWithArgs;
        }
        if (objArr == null || objArr.length == 0 || !(objArr[0] instanceof String) || dXEvent == null) {
            return new JSONObject();
        }
        if (dXEvent.getArgs() != null && !dXEvent.getArgs().isEmpty()) {
            objPropToJson = new JSONObject();
            for (Map.Entry<String, DXExprVar> entry : dXEvent.getArgs().entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    objPropToJson.put(entry.getKey(), entry.getValue().getValue());
                }
            }
        } else {
            objPropToJson = JSONUtils.parseObjPropToJson(dXEvent, true, DXEvent.class);
        }
        return getExpressionValue((String) objArr[0], objPropToJson, dXRuntimeContext);
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXEventChainEventDataDataParser, com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "dxEventProp";
    }
}
