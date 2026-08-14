package com.alibaba.android.ultron.trade.dinamicX.parser;

import com.alibaba.android.ultron.trade.utils.ColorUtils;
import com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser;
import com.taobao.android.dinamic.model.DinamicParams;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GradientColor extends AbsDinamicDataParser {
    @Override // com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser, com.taobao.android.dinamic.expression.parser.DinamicDataParser
    public Object evalWithArgs(List list, DinamicParams dinamicParams) {
        return ColorUtils.getGradientDrawable((List<String>) list);
    }
}
