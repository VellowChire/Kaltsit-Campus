package com.alibaba.android.ultron.trade.dinamicx3.tools;

import android.text.InputFilter;
import android.text.TextUtils;
import android.widget.EditText;

/* JADX INFO: loaded from: classes2.dex */
public class DinamicX3ETTools {
    public static void setKeyBoardType(EditText editText, int i) {
        if (editText == null) {
            return;
        }
        if (i == 0) {
            editText.setInputType(1);
            return;
        }
        if (i == 1) {
            editText.setInputType(2);
            return;
        }
        if (i == 2) {
            editText.setInputType(3);
        } else if (i == 3) {
            editText.setInputType(128);
        } else {
            editText.setInputType(1);
        }
    }

    public static void setMaxLength(EditText editText, int i) {
        if (editText == null) {
            return;
        }
        if (i <= 0) {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Integer.MAX_VALUE)});
        } else {
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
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

    public static void setHintColor(EditText editText, int i) {
        if (editText == null) {
            return;
        }
        editText.setHintTextColor(i);
    }

    public static void setText(EditText editText, String str) {
        if (editText == null) {
            return;
        }
        editText.setText(str);
    }
}
