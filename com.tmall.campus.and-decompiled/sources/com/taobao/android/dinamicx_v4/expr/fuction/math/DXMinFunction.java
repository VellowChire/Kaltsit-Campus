package com.taobao.android.dinamicx_v4.expr.fuction.math;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXMinFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "min";
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        if (dXExpressionVarArr == null || dXExpressionVarArr.length != 2 || dXExpressionVar == null) {
            return DXExpressionVar.ofInt(0L);
        }
        try {
            DXExpressionVar dXExpressionVar2 = dXExpressionVarArr[0];
            DXExpressionVar dXExpressionVar3 = dXExpressionVarArr[1];
            if (dXExpressionVar2.isDouble() && dXExpressionVar3.isDouble()) {
                return DXExpressionVar.ofDouble(Math.min(dXExpressionVar2.getDouble(), dXExpressionVar3.getDouble()));
            }
            if (dXExpressionVar2.isDouble()) {
                return DXExpressionVar.ofDouble(Math.min(dXExpressionVar2.getDouble(), dXExpressionVar3.getInt()));
            }
            if (dXExpressionVar3.isDouble()) {
                return DXExpressionVar.ofDouble(Math.min(dXExpressionVar2.getInt(), dXExpressionVar3.getDouble()));
            }
            return DXExpressionVar.ofInt(Math.min(dXExpressionVar2.getInt(), dXExpressionVar3.getInt()));
        } catch (Exception e) {
            throw new DXExprFunctionError(e);
        }
    }
}
