package com.taobao.android.dinamicx_v4.expr.fuction.string;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXCompareToFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "compareTo";
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        if (dXExpressionVarArr == null || dXExpressionVarArr.length != 1 || dXExpressionVar == null) {
            return DXExpressionVar.ofInt(0L);
        }
        try {
            if (dXExpressionVar.isDouble()) {
                return DXExpressionVar.ofInt(doubleCompare(dXExpressionVar.getDouble(), dXExpressionVarArr[0].convertToDouble()));
            }
            return DXExpressionVar.ofInt(dXExpressionVar.toString().compareTo(dXExpressionVarArr[0].toString()));
        } catch (Exception e) {
            throw new DXExprFunctionError(e);
        }
    }

    public static int doubleCompare(double d, double d2) {
        double d3 = d - d2;
        if (Math.abs(d3) <= 1.0E-9d) {
            return 0;
        }
        return d3 > 1.0E-9d ? 1 : -1;
    }
}
