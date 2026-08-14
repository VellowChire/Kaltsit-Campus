package com.taobao.android.dinamicx_v4.expr.fuction;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import com.taobao.android.megautils.KeyPathUtils;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class DXGetFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "get";
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        if (dXExpressionVarArr == null || dXExpressionVarArr.length != 1 || dXExpressionVar == null) {
            return DXExpressionVar.ofNull();
        }
        StringTokenizer stringTokenizer = new StringTokenizer(dXExpressionVarArr[0].toString(), KeyPathUtils.DELIMITER, false);
        Object value = dXExpressionVar.getValue();
        while (stringTokenizer.hasMoreElements()) {
            try {
                String strNextToken = stringTokenizer.nextToken();
                if (value instanceof Map) {
                    value = ((Map) value).get(strNextToken);
                } else if (value instanceof List) {
                    value = ((List) value).get(Integer.parseInt(strNextToken));
                }
            } catch (Exception e) {
                throw new DXExprFunctionError(e);
            }
        }
        if (value == null) {
            return DXExpressionVar.ofNull();
        }
        return DXExpressionVar.ofJavaObject(value);
    }
}
