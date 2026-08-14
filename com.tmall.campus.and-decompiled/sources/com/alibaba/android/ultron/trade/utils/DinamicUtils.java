package com.alibaba.android.ultron.trade.utils;

import android.text.TextUtils;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;

/* JADX INFO: loaded from: classes2.dex */
public class DinamicUtils {
    public static boolean isDimension(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (str.contains("ap")) {
                Float.parseFloat(str.replace("ap", ""));
                return true;
            }
            if (str.contains(DXBindingXConstant.f71227NP)) {
                Float.parseFloat(str.replace(DXBindingXConstant.f71227NP, ""));
                return true;
            }
            Float.parseFloat(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String addSuffixNpWhenNeeded(String str) {
        if (TextUtils.isEmpty(str) || str.contains("ap") || str.contains(DXBindingXConstant.f71227NP)) {
            return str;
        }
        return str + DXBindingXConstant.f71227NP;
    }
}
