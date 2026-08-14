package com.taobao.android.dinamic.expressionv2.ExepressionEvaluation;

import com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser;
import com.taobao.android.dinamic.expressionv2.NumberUtil;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.model.DinamicParams;
import java.util.List;

/* JADX INFO: renamed from: com.taobao.android.dinamic.expressionv2.ExepressionEvaluation.Or */
/* JADX INFO: loaded from: classes6.dex */
public class C19667Or extends AbsDinamicDataParser {
    @Override // com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser, com.taobao.android.dinamic.expression.parser.DinamicDataParser
    public Object evalWithArgs(List list, DinamicParams dinamicParams) {
        DinamicLog.print("OrEvaluation");
        if (list != null && list.size() > 1) {
            int size = list.size();
            try {
                boolean z = NumberUtil.parseBoolean(list.get(0).toString());
                for (int i = 1; i < size; i++) {
                    z = z || NumberUtil.parseBoolean(list.get(i).toString());
                }
                return Boolean.valueOf(z);
            } catch (ClassCastException unused) {
                DinamicLog.print("boolean cast error!");
            }
        }
        return null;
    }
}
