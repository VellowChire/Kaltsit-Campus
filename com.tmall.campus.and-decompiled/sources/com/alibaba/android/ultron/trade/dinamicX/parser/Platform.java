package com.alibaba.android.ultron.trade.dinamicX.parser;

import android.text.TextUtils;
import com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Platform extends AbsDinamicDataParser {
    @Override // com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser, com.taobao.android.dinamic.expression.parser.DinamicDataParser
    public Object evalWithArgs(List list, DinamicParams dinamicParams) {
        if (list == null || list.size() < 1) {
            return Boolean.FALSE;
        }
        String strValueOf = String.valueOf(list.get(0));
        if (TextUtils.isEmpty(strValueOf)) {
            return Boolean.FALSE;
        }
        if (MUSConfig.ANDROID.equalsIgnoreCase(strValueOf)) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
