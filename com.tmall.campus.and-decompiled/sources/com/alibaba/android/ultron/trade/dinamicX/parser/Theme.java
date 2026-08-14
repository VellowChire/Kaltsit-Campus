package com.alibaba.android.ultron.trade.dinamicX.parser;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import com.alibaba.android.ultron.trade.presenter.BasePresenter;
import com.alibaba.android.ultron.trade.theme.ThemeManager;
import com.alibaba.android.ultron.trade.utils.ColorUtils;
import com.alibaba.android.ultron.trade.utils.DinamicUtils;
import com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser;
import com.taobao.android.dinamic.model.DinamicParams;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class Theme extends AbsDinamicDataParser {
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser, com.taobao.android.dinamic.expression.parser.DinamicDataParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object evalWithArgs(List list, DinamicParams dinamicParams) {
        ThemeManager themeManager;
        String str = null;
        if (list == null || list.size() < 3) {
            return null;
        }
        if (dinamicParams == null || !(dinamicParams.getDinamicContext() instanceof Map)) {
            themeManager = null;
        } else {
            Object obj = ((Map) dinamicParams.getDinamicContext()).get("dianmicContextKeyPresenter");
            if (obj instanceof BasePresenter) {
                themeManager = ((BasePresenter) obj).getThemeManager();
            }
        }
        String strValueOf = String.valueOf(list.get(0));
        String strValueOf2 = String.valueOf(list.get(1));
        String strValueOf3 = String.valueOf(list.get(2));
        List<String> themeValue = themeManager != null ? themeManager.getThemeValue(strValueOf2) : null;
        if ("gradient".equalsIgnoreCase(strValueOf)) {
            GradientDrawable gradientDrawable = ColorUtils.getGradientDrawable(themeValue);
            if (gradientDrawable != null) {
                return gradientDrawable;
            }
            if (TextUtils.isEmpty(strValueOf3)) {
                return null;
            }
            return ColorUtils.getGradientDrawable(strValueOf3.split(SymbolExpUtil.SYMBOL_VERTICALBAR));
        }
        if ("color".equalsIgnoreCase(strValueOf)) {
            if (themeValue != null && themeValue.size() > 0) {
                str = themeValue.get(0);
            }
            return ColorUtils.parseColor(str, -1) != -1 ? str : strValueOf3;
        }
        if ("size".equalsIgnoreCase(strValueOf)) {
            if (themeValue == null || themeValue.size() <= 0) {
                return strValueOf3;
            }
            String str2 = themeValue.get(0);
            return DinamicUtils.isDimension(str2) ? DinamicUtils.addSuffixNpWhenNeeded(str2) : strValueOf3;
        }
        if (!"string".equalsIgnoreCase(strValueOf) || themeValue == null || themeValue.size() <= 0) {
            return null;
        }
        return themeValue.get(0);
    }
}
