package com.taobao.android.dinamicx_v4.expr.fuction.math;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXRoundFFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "roundf";
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        if (dXExpressionVarArr == null || dXExpressionVarArr.length != 2 || dXExpressionVar == null) {
            return DXExpressionVar.ofDouble(0.0d);
        }
        try {
            double dConvertToDouble = dXExpressionVarArr[0].convertToDouble();
            int i2 = dXExpressionVarArr[1].getInt();
            if (i2 <= 0) {
                throw new DXExprFunctionError("roundf arg[1] must > 0");
            }
            return DXExpressionVar.ofDouble(new BigDecimal(dConvertToDouble).setScale(i2, RoundingMode.HALF_UP).doubleValue());
        } catch (Exception e) {
            throw new DXExprFunctionError(e);
        }
    }
}
