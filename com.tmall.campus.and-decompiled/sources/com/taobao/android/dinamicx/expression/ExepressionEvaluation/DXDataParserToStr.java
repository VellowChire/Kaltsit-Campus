package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserToStr extends DXAbsDinamicDataParser {
    private static final String DEFAULT_VALUE = "";
    public static final long DX_PARSER_TOSTR = 19624365692481L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        long jLongValue;
        if (objArr != null) {
            try {
                if (objArr.length != 0 && objArr.length <= 2) {
                    Object obj = objArr[0];
                    if (obj instanceof String) {
                        return obj;
                    }
                    if (objArr.length != 1 && !(obj instanceof Integer) && !(obj instanceof Long)) {
                        if (!(obj instanceof Number)) {
                            return "";
                        }
                        Object obj2 = objArr[1];
                        if (obj2 instanceof Number) {
                            jLongValue = ((Number) obj2).longValue();
                        } else {
                            try {
                                jLongValue = Double.valueOf(obj2.toString()).longValue();
                            } catch (Throwable th) {
                                DXExceptionUtil.printStack(th);
                                jLongValue = 0;
                            }
                        }
                        if (jLongValue >= 0) {
                            return String.format("%." + jLongValue + "f", Double.valueOf(((Number) obj).doubleValue()));
                        }
                        return obj.toString();
                    }
                    if (obj == null) {
                        return "";
                    }
                    return obj.toString();
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "toStr";
    }
}
