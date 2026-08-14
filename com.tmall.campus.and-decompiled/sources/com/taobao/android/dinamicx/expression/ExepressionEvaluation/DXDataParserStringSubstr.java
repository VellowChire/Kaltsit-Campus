package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.DXNumberUtil;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserStringSubstr extends DXAbsDinamicDataParser {
    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        if (objArr == null || objArr.length > 3 || objArr.length < 2) {
            return null;
        }
        Object obj = objArr[0];
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        Object obj2 = objArr[1];
        if (!(obj2 instanceof String)) {
            return null;
        }
        int i = DXNumberUtil.parseInt((String) obj2);
        if (objArr.length == 3) {
            Number objToNumber = DXNumberUtil.parseObjToNumber(objArr[2]);
            if (objToNumber == null) {
                return null;
            }
            int iIntValue = objToNumber.intValue();
            if (iIntValue < 0 || i + 1 > str.length()) {
                return "";
            }
            int i2 = i >= 0 ? i : 0;
            int i3 = iIntValue + i2;
            return i3 + (-1) < str.length() ? str.substring(i2, i3) : i3 > str.length() ? str.substring(i2) : null;
        }
        if (i + 1 > str.length()) {
            return "";
        }
        return str.substring(i >= 0 ? i : 0);
    }

    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.expr_v2.IDXFunction
    public String getDxFunctionName() {
        return "substr";
    }
}
