package com.alibaba.android.ultron.trade.dinamicX.tools;

import android.text.InputFilter;
import android.text.TextUtils;
import android.widget.EditText;
import com.alibaba.android.ultron.trade.utils.ColorUtils;

/* JADX INFO: loaded from: classes2.dex */
public class DinamicXEditTextTools {
    public static void setKeyBoardType(EditText editText, String str) {
        if (editText == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            editText.setInputType(1);
            return;
        }
        int iIntValue = Integer.valueOf(str).intValue();
        if (iIntValue == 0) {
            editText.setInputType(1);
            return;
        }
        if (iIntValue == 1) {
            editText.setInputType(2);
            return;
        }
        if (iIntValue == 2) {
            editText.setInputType(3);
        } else if (iIntValue == 3) {
            editText.setInputType(128);
        } else {
            editText.setInputType(1);
        }
    }

    public static void setMaxLength(EditText editText, String str) {
        if (editText == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Integer.MAX_VALUE)});
            return;
        }
        Integer numValueOf = Integer.valueOf(str);
        if (numValueOf.intValue() <= 0) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Integer.MAX_VALUE)});
        } else {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(numValueOf.intValue())});
        }
    }

    public static void setHint(EditText editText, String str) {
        if (editText == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        editText.setHint(str);
    }

    public static void setHintColor(EditText editText, String str) {
        if (editText == null) {
            return;
        }
        editText.setHintTextColor(ColorUtils.parseColor(str, -16777216));
    }

    public static void setText(EditText editText, String str) {
        if (editText == null) {
            return;
        }
        editText.setText(str);
    }
}
