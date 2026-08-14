package com.taobao.android.dinamicx;

import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.expression.expr_v2.DXFunctionParams;
import com.taobao.android.dinamicx.expression.expr_v2.IDXFunction;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DXAbsEventHandler implements IDXEventHandler, IDXFunction {
    @Override // com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return null;
    }

    @Override // com.taobao.android.dinamicx.IDXEventHandler
    public abstract void handleEvent(DXEvent dXEvent, Object[] objArr, DXRuntimeContext dXRuntimeContext);

    @Override // com.taobao.android.dinamicx.IDXEventHandler
    public void prepareBindEventWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
    }

    @Override // com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public DXExprVar call(DXRuntimeContext dXRuntimeContext, DXExprVar dXExprVar, int i, DXExprVar[] dXExprVarArr, DXFunctionParams dXFunctionParams) throws DXExprFunctionError {
        if (i >= 0) {
            Object[] objArr = new Object[i];
            for (int i2 = 0; i2 < i; i2++) {
                objArr[i2] = DXExprVar.toJava(dXExprVarArr[i2]);
            }
            if (dXFunctionParams.getEvent() != null && dXFunctionParams.getEvent().isPrepareBind()) {
                prepareBindEventWithArgs(objArr, dXRuntimeContext);
            } else {
                handleEvent(dXFunctionParams.getEvent(), objArr, dXRuntimeContext);
            }
            return DXExprVar.convertObjectToVar(null);
        }
        if (dXFunctionParams.getEvent() != null && dXFunctionParams.getEvent().isPrepareBind()) {
            prepareBindEventWithArgs(null, dXRuntimeContext);
        } else {
            handleEvent(dXFunctionParams.getEvent(), null, dXRuntimeContext);
        }
        return DXExprVar.ofNull();
    }
}
