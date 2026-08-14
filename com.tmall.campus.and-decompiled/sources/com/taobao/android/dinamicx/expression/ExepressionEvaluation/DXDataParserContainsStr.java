package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserContainsStr extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_CONTAINSSTR = 2778723849224680611L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr == null || objArr.length < 2) {
            return Boolean.FALSE;
        }
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(((String) obj).contains((String) obj2));
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "containsStr";
    }
}
