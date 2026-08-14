package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.alibaba.fastjson.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserIndexOfValues extends DXDataParserIndexOf {
    @Override // com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserIndexOf
    public int indexOf(JSONArray jSONArray, Object obj) {
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            if (jSONArray.get(i).equals(obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserIndexOf, com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "index_of_value";
    }
}
