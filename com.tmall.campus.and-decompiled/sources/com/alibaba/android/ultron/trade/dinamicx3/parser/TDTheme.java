package com.alibaba.android.ultron.trade.dinamicx3.parser;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import com.alibaba.android.ultron.trade.presenter.BasePresenter;
import com.alibaba.android.ultron.trade.theme.ThemeManager;
import com.alibaba.android.ultron.trade.utils.ColorUtils;
import com.alibaba.android.ultron.trade.utils.DinamicUtils;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.ultron.common.utils.UnifyLog;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class TDTheme extends DXAbsDinamicDataParser {
    @Override // com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser, com.taobao.android.dinamicx.expression.parser.IDXDataParser
    public Object evalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) {
        try {
            return delegateEvalWithArgs(objArr, dXRuntimeContext);
        } catch (Exception e) {
            UnifyLog.m78505e("theme", String.valueOf(objArr), e.toString(), String.valueOf(dXRuntimeContext));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Object delegateEvalWithArgs(Object[] objArr, DXRuntimeContext dXRuntimeContext) throws Exception {
        ThemeManager themeManager;
        String strValueOf;
        String str = null;
        if (objArr != null && objArr.length >= 3) {
            if (dXRuntimeContext != null && (dXRuntimeContext.getDxUserContext() instanceof Map)) {
                Object obj = ((Map) dXRuntimeContext.getDxUserContext()).get("dianmicContextKeyPresenter");
                if (obj instanceof BasePresenter) {
                    themeManager = ((BasePresenter) obj).getThemeManager();
                }
                strValueOf = String.valueOf(objArr[0]);
                String strValueOf2 = String.valueOf(objArr[1]);
                String strValueOf3 = String.valueOf(objArr[2]);
                if (themeManager == null) {
                }
                if (!"gradient".equalsIgnoreCase(strValueOf)) {
                }
            } else {
                themeManager = null;
                strValueOf = String.valueOf(objArr[0]);
                String strValueOf22 = String.valueOf(objArr[1]);
                String strValueOf32 = String.valueOf(objArr[2]);
                List<String> themeValue = themeManager == null ? themeManager.getThemeValue(strValueOf22) : null;
                if (!"gradient".equalsIgnoreCase(strValueOf)) {
                    GradientDrawable gradientDrawable = ColorUtils.getGradientDrawable(themeValue);
                    if (gradientDrawable != null) {
                        return gradientDrawable;
                    }
                    if (!TextUtils.isEmpty(strValueOf32)) {
                        return ColorUtils.getGradientDrawable(strValueOf32.split(SymbolExpUtil.SYMBOL_VERTICALBAR));
                    }
                } else {
                    if ("color".equalsIgnoreCase(strValueOf)) {
                        if (themeValue != null && themeValue.size() > 0) {
                            str = themeValue.get(0);
                        }
                        return ColorUtils.parseColor(str, -1) != -1 ? str : strValueOf32;
                    }
                    if ("size".equalsIgnoreCase(strValueOf)) {
                        if (themeValue == null || themeValue.size() <= 0) {
                            return strValueOf32;
                        }
                        String str2 = themeValue.get(0);
                        return DinamicUtils.isDimension(str2) ? DinamicUtils.addSuffixNpWhenNeeded(str2) : strValueOf32;
                    }
                    if ("string".equalsIgnoreCase(strValueOf)) {
                        if (themeValue != null && themeValue.size() > 0) {
                            str = themeValue.get(0);
                        }
                        return TextUtils.isEmpty(str) ? strValueOf32 : str;
                    }
                }
            }
        }
        return null;
    }
}
