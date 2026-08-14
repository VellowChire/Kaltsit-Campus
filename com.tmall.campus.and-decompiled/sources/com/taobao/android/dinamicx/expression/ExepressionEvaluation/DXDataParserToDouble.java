package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserToDouble extends DXAbsDinamicDataParser {
    private static final double DEFAULT_VALUE = 0.0d;
    public static final long DX_PARSER_TODOUBLE = 6762231815649095238L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr != null) {
            try {
                if (objArr.length == 1) {
                    Object obj = objArr[0];
                    if (obj instanceof Number) {
                        return Double.valueOf(((Number) obj).doubleValue());
                    }
                    if (obj instanceof String) {
                        try {
                            return Double.valueOf(Double.parseDouble((String) obj));
                        } catch (Throwable unused) {
                            return Double.valueOf(DEFAULT_VALUE);
                        }
                    }
                    return Double.valueOf(DEFAULT_VALUE);
                }
            } catch (Exception unused2) {
                return Double.valueOf(DEFAULT_VALUE);
            }
        }
        return Double.valueOf(DEFAULT_VALUE);
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "toDouble";
    }
}
