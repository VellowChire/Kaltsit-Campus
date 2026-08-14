package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamic.BuildConfig;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserDXVersionGreaterThanOrEqualTo extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_DXVERSION_GREATERTHANOREQUALTO = 87712825513562832L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr == null || objArr.length != 1) {
            return Boolean.FALSE;
        }
        if (!(objArr[0] instanceof String)) {
            return Boolean.FALSE;
        }
        String[] strArrSplit = BuildConfig.DINAMICX_SDK_VERSION.split("\\.");
        String[] strArrSplit2 = ((String) objArr[0]).split("\\.");
        if (strArrSplit.length == 4 && strArrSplit2.length == 4) {
            for (int i = 0; i < 4; i++) {
                String str = strArrSplit[i];
                String str2 = strArrSplit2[i];
                if (i == 3) {
                    try {
                        if (str.contains("-")) {
                            str = str.split("-")[0];
                        }
                        if (str2.contains("-")) {
                            str2 = str2.split("-")[0];
                        }
                    } catch (Exception unused) {
                        return Boolean.FALSE;
                    }
                }
                int i2 = Integer.parseInt(str);
                int i3 = Integer.parseInt(str2);
                if (i3 > i2) {
                    return Boolean.TRUE;
                }
                if (i3 < i2) {
                    return Boolean.FALSE;
                }
                if (i == 3) {
                    return Boolean.TRUE;
                }
            }
        }
        return Boolean.FALSE;
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "DXVersion_GreaterThanOrEqualTo";
    }
}
