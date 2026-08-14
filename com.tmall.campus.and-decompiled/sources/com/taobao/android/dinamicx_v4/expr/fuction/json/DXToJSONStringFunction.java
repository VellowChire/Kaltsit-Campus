package com.taobao.android.dinamicx_v4.expr.fuction.json;

import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXToJSONStringFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "toJSONString";
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        if (dXExpressionVar != null && !dXExpressionVar.isNull()) {
            try {
                int type = dXExpressionVar.getType();
                if (type == 6) {
                    return DXExpressionVar.ofString(dXExpressionVar.getArray().toJSONString());
                }
                if (type == 7) {
                    return DXExpressionVar.ofString(dXExpressionVar.getMap().toJSONString());
                }
                throw new DXExprFunctionError("type has not toJSONString func type:" + type);
            } catch (Exception e) {
                throw new DXExprFunctionError(e);
            }
        }
        if (dXExpressionVarArr != null && dXExpressionVarArr.length != 0) {
            Object value = dXExpressionVarArr[0].getValue();
            if ((value instanceof Map) || (value instanceof List)) {
                return DXExpressionVar.ofString(JSON.toJSONString(value));
            }
        }
        return DXExpressionVar.ofNull();
    }
}
