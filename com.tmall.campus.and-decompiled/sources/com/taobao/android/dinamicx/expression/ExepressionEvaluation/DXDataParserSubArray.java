package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.alibaba.fastjson.JSONArray;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserSubArray extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_SUB_ARRAY = -6848818898485245999L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        int i;
        List<Object> listSubList;
        if (objArr != null && objArr.length == 3) {
            try {
                Object obj = objArr[0];
                if (!(obj instanceof JSONArray)) {
                    return null;
                }
                JSONArray jSONArray = (JSONArray) obj;
                try {
                    int i2 = Integer.parseInt(objArr[1].toString());
                    int i3 = Integer.parseInt(objArr[2].toString());
                    int size = jSONArray.size();
                    if (size > 0 && i2 <= size && i2 >= 0 && (i = i3 + i2) <= jSONArray.size() && (listSubList = jSONArray.subList(i2, i)) != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.addAll(listSubList);
                        return jSONArray2;
                    }
                } catch (NumberFormatException unused) {
                }
                return null;
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
            }
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "sub_array";
    }
}
