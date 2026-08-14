package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.DXNumberUtil;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.expression.parser.DXDataUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserGet extends DXAbsDinamicDataParser {
    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr != null && objArr.length == 2) {
            Object obj = objArr[0];
            if (obj instanceof JSONObject) {
                return ((JSONObject) obj).get(objArr[1]);
            }
            if (obj instanceof JSONArray) {
                Number objToNumber = DXNumberUtil.parseObjToNumber(objArr[1]);
                if (objToNumber == null) {
                    return null;
                }
                JSONArray jSONArray = (JSONArray) obj;
                int iIntValue = objToNumber.intValue();
                if (iIntValue < 0 || iIntValue >= jSONArray.size()) {
                    return null;
                }
                return jSONArray.get(iIntValue);
            }
            if (dXRuntimeContext.getDataProxy() != null) {
                return DXDataUtil.getValue(dXRuntimeContext, obj, objArr[1] + "");
            }
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "dict_get";
    }
}
