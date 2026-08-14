package com.taobao.android.dinamicx_v4.expr.fuction.map;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXMutableMapOfFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "mutableMapOf";
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        JSONObject jSONObject = new JSONObject();
        if (dXExpressionVarArr != null) {
            try {
                if (dXExpressionVarArr.length % 2 == 0) {
                    for (int i2 = 0; i2 < dXExpressionVarArr.length; i2 += 2) {
                        jSONObject.put(dXExpressionVarArr[i2].getString(), dXExpressionVarArr[i2 + 1].getValue());
                    }
                }
            } catch (Exception e) {
                throw new DXExprFunctionError(e);
            }
        }
        return DXExpressionVar.ofMap(jSONObject);
    }
}
