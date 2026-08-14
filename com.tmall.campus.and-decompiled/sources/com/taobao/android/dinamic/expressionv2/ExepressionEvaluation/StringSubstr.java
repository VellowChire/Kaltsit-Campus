package com.taobao.android.dinamic.expressionv2.ExepressionEvaluation;

import com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser;
import com.taobao.android.dinamic.expressionv2.NumberUtil;
import com.taobao.android.dinamic.model.DinamicParams;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class StringSubstr extends AbsDinamicDataParser {
    @Override // com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser, com.taobao.android.dinamic.expression.parser.DinamicDataParser
    public Object evalWithArgs(List list, DinamicParams dinamicParams) {
        if (list == null) {
            return null;
        }
        if (list.size() == 3) {
            Object obj = list.get(0);
            int integer = NumberUtil.toInteger(list.get(1));
            int integer2 = NumberUtil.toInteger(list.get(2));
            String strValueOf = String.valueOf(obj);
            if (integer2 < 0 || integer + 1 > strValueOf.length()) {
                return "";
            }
            int i = integer >= 0 ? integer : 0;
            int i2 = integer2 + i;
            return i2 + (-1) < obj.toString().length() ? ((String) obj).substring(i, i2) : i2 > obj.toString().length() ? strValueOf.substring(i) : null;
        }
        if (list.size() != 2) {
            return null;
        }
        Object obj2 = list.get(0);
        int integer3 = NumberUtil.toInteger(list.get(1));
        String strValueOf2 = String.valueOf(obj2);
        if (integer3 + 1 > strValueOf2.length()) {
            return "";
        }
        return strValueOf2.substring(integer3 >= 0 ? integer3 : 0);
    }
}
