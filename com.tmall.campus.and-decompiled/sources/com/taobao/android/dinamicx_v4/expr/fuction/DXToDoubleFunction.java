package com.taobao.android.dinamicx_v4.expr.fuction;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXToDoubleFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "toDouble";
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        if (dXExpressionVar == null) {
            return DXExpressionVar.ofDouble(0.0d);
        }
        if (dXExpressionVar.isString() && dXExpressionVar.getValue() != null) {
            try {
                return DXExpressionVar.ofDouble(dXExpressionVar.convertToDouble());
            } catch (Exception e) {
                throw new DXExprFunctionError(e);
            }
        }
        if (dXExpressionVar.isInt()) {
            return DXExpressionVar.ofDouble(dXExpressionVar.getInt());
        }
        return dXExpressionVar.isDouble() ? dXExpressionVar : DXExpressionVar.ofDouble(0.0d);
    }
}
