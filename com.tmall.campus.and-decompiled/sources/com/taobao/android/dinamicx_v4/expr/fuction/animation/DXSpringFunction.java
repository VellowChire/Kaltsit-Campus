package com.taobao.android.dinamicx_v4.expr.fuction.animation;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx_v4.animation.util.DXAnimationSpecFactory;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXSpringFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return DXAnimationSpecFactory.SPRING_SPEC;
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("type", (Object) DXAnimationSpecFactory.SPRING_SPEC);
        jSONObject.put("params", (Object) jSONObject2);
        if (dXExpressionVarArr == null || dXExpressionVarArr.length == 0) {
            return DXExpressionVar.ofMap(jSONObject);
        }
        for (int i2 = 0; i2 < dXExpressionVarArr.length; i2 += 2) {
            int i3 = i2 + 1;
            if (i3 < dXExpressionVarArr.length) {
                jSONObject2.put(dXExpressionVarArr[i2].convertToString(), dXExpressionVarArr[i3].getValue());
            }
        }
        return DXExpressionVar.ofMap(jSONObject);
    }
}
