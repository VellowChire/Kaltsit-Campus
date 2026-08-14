package com.taobao.android.dinamic.expressionv2.ExepressionEvaluation;

import com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser;
import com.taobao.android.dinamic.model.DinamicParams;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class Find extends AbsDinamicDataParser {
    @Override // com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser, com.taobao.android.dinamic.expression.parser.DinamicDataParser
    public Object evalWithArgs(List list, DinamicParams dinamicParams) {
        Object[] array;
        if (list != null && list.size() == 2) {
            Object obj = list.get(0);
            Object obj2 = list.get(1);
            try {
                if (obj instanceof List) {
                    array = ((List) obj).toArray();
                } else {
                    array = (Object[]) obj;
                }
                for (int i = 0; i < array.length; i++) {
                    if (array[i].equals(obj2)) {
                        return array[i];
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
