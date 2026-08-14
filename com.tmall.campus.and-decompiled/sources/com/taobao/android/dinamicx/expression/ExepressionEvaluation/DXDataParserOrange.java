package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import android.text.TextUtils;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigProxy;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserOrange extends DXAbsDinamicDataParser {
    public static final long DX_DATA_PARSER_ORANGE = 2060908603279329344L;

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr == null || objArr.length < 2 || !(objArr[0] instanceof String) || !(objArr[1] instanceof String)) {
            return null;
        }
        DXConfigProxy dXConfigProxy = new DXConfigProxy();
        String str = (String) objArr[0];
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = (String) objArr[1];
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        Object obj = objArr.length >= 3 ? objArr[2] : null;
        return dXConfigProxy.getConfig(str, str2, obj != null ? obj.toString() : null);
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "dxOrange";
    }
}
