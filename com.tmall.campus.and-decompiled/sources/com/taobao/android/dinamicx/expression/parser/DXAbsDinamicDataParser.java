package com.taobao.android.dinamicx.expression.parser;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserDxEventProp;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.expression.expr_v2.DXFunctionParams;
import com.taobao.android.dinamicx.expression.expr_v2.IDXFunction;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.IDXV4Function;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DXAbsDinamicDataParser implements IDXDataParser, IDXFunction, IDXV4Function {
    @Override // com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        return null;
    }

    public String getDxFunctionName() {
        return null;
    }

    @Override // com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public DXExprVar call(DXRuntimeContext dXRuntimeContext, DXExprVar dXExprVar, int i, DXExprVar[] dXExprVarArr, DXFunctionParams dXFunctionParams) throws DXExprFunctionError {
        Object objEvalWithArgs;
        Object objEvalWithArgs2;
        if (i >= 0) {
            Object[] objArr = new Object[i];
            for (int i2 = 0; i2 < i; i2++) {
                objArr[i2] = DXExprVar.toJava(dXExprVarArr[i2]);
            }
            if (this instanceof DXDataParserDxEventProp) {
                objEvalWithArgs2 = ((DXDataParserDxEventProp) this).evalWithEvent(dXFunctionParams.getEvent(), objArr, dXRuntimeContext);
            } else {
                objEvalWithArgs2 = evalWithArgs(objArr, dXRuntimeContext);
            }
            return DXExprVar.convertObjectToVar(objEvalWithArgs2);
        }
        if (this instanceof DXDataParserDxEventProp) {
            objEvalWithArgs = ((DXDataParserDxEventProp) this).evalWithEvent(dXFunctionParams.getEvent(), null, dXRuntimeContext);
        } else {
            objEvalWithArgs = evalWithArgs(null, dXRuntimeContext);
        }
        return DXExprVar.convertObjectToVar(objEvalWithArgs);
    }

    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        Object objEvalWithArgs;
        DXEvent dXEvent = null;
        Object[] objArr = null;
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr == null) {
                objArr = new Object[i];
            }
            objArr[i2] = DXExpressionVar.toJava(dXExpressionVarArr[i2]);
        }
        if (map != null) {
            Object obj = map.get(IDXV4Function.EXTRA_PARAMS_EVENT);
            if (obj instanceof DXEvent) {
                dXEvent = (DXEvent) obj;
            }
        }
        if (this instanceof DXDataParserDxEventProp) {
            objEvalWithArgs = ((DXDataParserDxEventProp) this).evalWithEvent(dXEvent, objArr, dXRuntimeContext);
        } else {
            objEvalWithArgs = evalWithArgs(objArr, dXRuntimeContext);
        }
        return DXExpressionVar.ofJavaObject(objEvalWithArgs);
    }
}
