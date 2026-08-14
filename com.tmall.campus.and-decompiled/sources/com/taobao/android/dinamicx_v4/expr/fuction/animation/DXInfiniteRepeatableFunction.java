package com.taobao.android.dinamicx_v4.expr.fuction.animation;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx_v4.animation.util.DXAnimationSpecFactory;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXInfiniteRepeatableFunction extends DXRepeatableFunction {
    @Override // com.taobao.android.dinamicx_v4.expr.fuction.animation.DXRepeatableFunction, com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "infiniteRepeatable";
    }

    @Override // com.taobao.android.dinamicx_v4.expr.fuction.animation.DXRepeatableFunction, com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        JSONObject jSONObject;
        DXExpressionVar dXExpressionVarExecute = super.execute(dXRuntimeContext, dXExpressionVar, i, dXExpressionVarArr, map);
        if (dXExpressionVarExecute != null && dXExpressionVarExecute.isMap() && (jSONObject = dXExpressionVarExecute.getMap().getJSONObject("params")) != null) {
            jSONObject.put(DXAnimationSpecFactory.ITERATIONS, (Object) (-1));
        }
        return dXExpressionVarExecute;
    }
}
