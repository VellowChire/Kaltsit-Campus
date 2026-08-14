package com.taobao.android.dinamic.expressionv2.ExepressionEvaluation;

import com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser;
import com.taobao.android.dinamic.model.DinamicParams;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class StringConcat extends AbsDinamicDataParser {
    @Override // com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser, com.taobao.android.dinamic.expression.parser.DinamicDataParser
    public Object evalWithArgs(List list, DinamicParams dinamicParams) {
        if (list != null) {
            if (list.size() > 1) {
                int size = list.size();
                Object objConcat = list.get(0);
                if (objConcat != null && (objConcat instanceof String)) {
                    for (int i = 1; i < size; i++) {
                        Object obj = list.get(i);
                        if (obj != null && (obj instanceof String)) {
                            objConcat = objConcat.toString().concat(obj.toString());
                        }
                    }
                    return objConcat.toString();
                }
            }
        }
        return null;
    }
}
