package com.taobao.android.dinamic.expression.parser;

import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamicx.DXElderCenter;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicIsElderDataParser extends AbsDinamicDataParser {
    @Override // com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser, com.taobao.android.dinamic.expression.parser.DinamicDataParser
    public Object evalWithArgs(List list, DinamicParams dinamicParams) {
        return Boolean.valueOf(DXElderCenter.isElder());
    }
}
