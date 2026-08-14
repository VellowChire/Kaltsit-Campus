package com.taobao.android.dinamic.expressionv2.ExepressionEvaluation;

import com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.model.DinamicParams;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class Trim extends AbsDinamicDataParser {
    @Override // com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser, com.taobao.android.dinamic.expression.parser.DinamicDataParser
    public Object evalWithArgs(List list, DinamicParams dinamicParams) {
        DinamicLog.print("TrimEvaluation");
        if (list == null || list.size() != 1) {
            return null;
        }
        try {
            String strValueOf = String.valueOf(list.get(0));
            if (strValueOf.length() != 0) {
                return strValueOf.trim();
            }
            return null;
        } catch (ClassCastException unused) {
            DinamicLog.print("String cast error!");
            return null;
        }
    }
}
