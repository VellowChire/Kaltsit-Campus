package com.taobao.android.dinamicx.expression.ExepressionEvaluation;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;

/* JADX INFO: loaded from: classes6.dex */
public class DXDataParserUnicode extends DXAbsDinamicDataParser {
    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        Object obj;
        if (objArr == null || objArr.length == 0 || (obj = objArr[0]) == null || !(obj instanceof String)) {
            return null;
        }
        return convertUnicodeEscape((String) obj);
    }

    private String convertUnicodeEscape(String str) {
        try {
            String[] strArrSplit = str.split("\\\\u");
            StringBuilder sb = new StringBuilder();
            for (int i = 1; i < strArrSplit.length; i++) {
                if (strArrSplit[i].length() != 4) {
                    return str;
                }
                sb.append(Character.toChars(Integer.parseInt(strArrSplit[i], 16)));
            }
            return sb.toString();
        } catch (Exception unused) {
            return str;
        }
    }
}
