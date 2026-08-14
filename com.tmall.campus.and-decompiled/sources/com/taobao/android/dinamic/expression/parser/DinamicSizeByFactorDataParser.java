package com.taobao.android.dinamic.expression.parser;

import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamicx.DXElderCenter;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.monitor.DXFontSize;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicSizeByFactorDataParser extends AbsDinamicDataParser {
    @Override // com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser, com.taobao.android.dinamic.expression.parser.DinamicDataParser
    public Object evalWithArgs(List list, DinamicParams dinamicParams) {
        if (list != null && list.size() != 0) {
            if (DXElderCenter.isElder() && list.size() == 1 && list.get(0) != null) {
                return String.valueOf(DXScreenTool.px2ap(DinamicXEngine.getApplicationContext(), DXElderCenter.elderConvertTextSize(DXScreenTool.getPx(DinamicXEngine.getApplicationContext(), String.valueOf(list.get(0)), 0))));
            }
            DXFontSize dXFontSize = DXFontSize.getInstance();
            if (list.size() == 1 && (list.get(0) instanceof Number)) {
                return dXFontSize.sizeByFactor((Double) list.get(0));
            }
            if (list.size() == 2 && (list.get(0) instanceof Number) && (list.get(1) instanceof Number)) {
                return dXFontSize.sizeByFactor((Double) list.get(0), (Double) list.get(1));
            }
            if (list.size() == 5 && (list.get(0) instanceof Number) && (list.get(1) instanceof Number) && (list.get(2) instanceof Number) && (list.get(3) instanceof Number) && (list.get(4) instanceof Number)) {
                return dXFontSize.sizeByFactor((Double) list.get(0), (Double) list.get(1), (Double) list.get(2), (Double) list.get(3), (Double) list.get(4));
            }
            if (list.size() == 1 && list.get(0) != null) {
                return dXFontSize.sizeByFactor(String.valueOf(list.get(0)));
            }
            if (list.size() == 2 && list.get(0) != null && list.get(1) != null) {
                return dXFontSize.sizeByFactor(String.valueOf(list.get(0)), String.valueOf(list.get(1)));
            }
            if (list.size() == 5) {
                return dXFontSize.sizeByFactor(String.valueOf(list.get(0)), String.valueOf(list.get(1)), String.valueOf(list.get(2)), String.valueOf(list.get(3)), String.valueOf(list.get(4)));
            }
        }
        return null;
    }
}
