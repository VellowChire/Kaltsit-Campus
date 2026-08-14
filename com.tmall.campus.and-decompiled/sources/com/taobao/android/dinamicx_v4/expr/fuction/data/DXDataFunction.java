package com.taobao.android.dinamicx_v4.expr.fuction.data;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import com.taobao.android.megautils.KeyPathUtils;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "data";
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        Object originData = getOriginData(dXRuntimeContext);
        if (i != 1 && originData != null) {
            return DXExpressionVar.ofJavaObject(originData);
        }
        StringTokenizer stringTokenizer = new StringTokenizer(String.valueOf(dXExpressionVarArr[0]), KeyPathUtils.DELIMITER, false);
        while (stringTokenizer.hasMoreElements()) {
            try {
                String strNextToken = stringTokenizer.nextToken();
                if (originData instanceof Map) {
                    originData = ((Map) originData).get(strNextToken);
                } else if (originData instanceof List) {
                    originData = ((List) originData).get(Integer.parseInt(strNextToken));
                }
            } catch (Exception e) {
                throw new DXExprFunctionError(e);
            }
        }
        if (originData == null) {
            return DXExpressionVar.ofNull();
        }
        return DXExpressionVar.ofJavaObject(originData);
    }

    public Object getOriginData(DXRuntimeContext dXRuntimeContext) {
        return dXRuntimeContext.getData();
    }
}
