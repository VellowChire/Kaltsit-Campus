package com.taobao.android.dinamicx.expression.parser;

import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.util.JSONUtils;

/* JADX INFO: loaded from: classes6.dex */
public class DXEventChainEventDataDataParser extends DXExpressionParser {
    public static final long DX_PARSER_EVENTCHAINEVENTDATA = 5680234302234270868L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXExpressionParser, com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        Object objEvalWithArgs = super.evalWithArgs(objArr, dXRuntimeContext);
        if (objEvalWithArgs != null) {
            return objEvalWithArgs;
        }
        if (!DXConfigCenter.isEnableEventChainDataParserReflection() || dXRuntimeContext == null || dXRuntimeContext.getEventChainExpressionSourceContext() == null) {
            return null;
        }
        DXEvent event = dXRuntimeContext.getEventChainExpressionSourceContext().getEvent();
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            if ((obj instanceof String) && event != null) {
                return getExpressionValue((String) obj, parseEventPropToJson(event), dXRuntimeContext);
            }
        }
        return new JSONObject();
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXExpressionParser
    public Object getData(DXRuntimeContext dXRuntimeContext) {
        if (dXRuntimeContext == null || dXRuntimeContext.getEventChainExpressionSourceContext() == null) {
            return null;
        }
        return dXRuntimeContext.getEventChainExpressionSourceContext().getEventChainEventData();
    }

    public JSONObject parseEventPropToJson(@NonNull DXEvent dXEvent) {
        return JSONUtils.parseObjPropToJson(dXEvent, true, DXEvent.class);
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "eventChainEventData";
    }
}
