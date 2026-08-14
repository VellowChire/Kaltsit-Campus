package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXDarkModeCenter;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.log.DXLog;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserTransformedDesignToken extends DXAbsDinamicDataParser {
    public static final long DX_PARSER_TRANSFORMEDDESIGNTOKEN = -3169321930677834474L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        int length;
        if (objArr != null && (length = objArr.length) >= 1 && Integer.parseInt(String.valueOf(objArr[0])) >= 1) {
            if (length >= 3) {
                if (DXDarkModeCenter.isDark(dXRuntimeContext)) {
                    return objArr[2];
                }
                return objArr[1];
            }
            DXLog.m78473e("dxDesignToken  传入的token不合法，解析不出来对应的值");
        }
        return null;
    }
}
