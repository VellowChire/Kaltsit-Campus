package com.taobao.android.dinamicx_v4.expr.fuction.animation;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprFunctionError;
import com.taobao.android.dinamicx.util.JSONUtils;
import com.taobao.android.dinamicx_v4.animation.util.DXAnimationSpecFactory;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.AbsDXV4Function;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXRepeatableFunction extends AbsDXV4Function {
    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public String getDxFunctionName() {
        return "repeatable";
    }

    @Override // com.taobao.android.dxv4common.v4protocol.AbsDXV4Function, com.taobao.android.dxv4common.v4protocol.IDXV4Function
    public DXExpressionVar execute(DXRuntimeContext dXRuntimeContext, DXExpressionVar dXExpressionVar, int i, DXExpressionVar[] dXExpressionVarArr, Map map) throws DXExprFunctionError {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("type", (Object) DXAnimationSpecFactory.TWEEN_SPEC);
        jSONObject.put("params", (Object) jSONObject2);
        if (dXExpressionVarArr == null || dXExpressionVarArr.length == 0) {
            return DXExpressionVar.ofJavaObject(jSONObject);
        }
        for (int i2 = 0; i2 < dXExpressionVarArr.length; i2 += 2) {
            int i3 = i2 + 1;
            if (i3 < dXExpressionVarArr.length) {
                String strConvertToString = dXExpressionVarArr[i2].convertToString();
                if ("animation".equals(strConvertToString) && dXExpressionVarArr[i3].isMap()) {
                    JSONObject map2 = dXExpressionVarArr[i3].getMap();
                    if (DXAnimationSpecFactory.TWEEN_SPEC.equals(JSONUtils.getString("type", map2, null))) {
                        jSONObject2.putAll(JSONUtils.getJSONObject("params", map2, null));
                    }
                } else {
                    jSONObject2.put(strConvertToString, dXExpressionVarArr[i3].getValue());
                }
            }
        }
        return DXExpressionVar.ofMap(jSONObject);
    }
}
