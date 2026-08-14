package com.taobao.android.dinamicx_v4.expr.fuction.string;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXReplaceRangeFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "replaceRange";
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        if (dXExpressionVarArr == null || dXExpressionVarArr.length != 3 || dXExpressionVar == null) {
            return DXExpressionVar.ofNull();
        }
        try {
            String string = dXExpressionVar.toString();
            int i2 = dXExpressionVarArr[0].getInt();
            int i3 = dXExpressionVarArr[1].getInt();
            String string2 = dXExpressionVarArr[2].getString();
            if (i3 < i2) {
                throw new DXExprFunctionError("End index ($endIndex) is less than start index ($startIndex).");
            }
            return DXExpressionVar.ofString(string.substring(0, i2) + string2 + string.substring(i3));
        } catch (Exception e) {
            throw new DXExprFunctionError(e);
        }
    }
}
