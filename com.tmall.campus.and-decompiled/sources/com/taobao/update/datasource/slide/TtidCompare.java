package com.taobao.update.datasource.slide;

import android.text.TextUtils;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.slide.compare.StringCompare;

/* JADX INFO: loaded from: classes7.dex */
public class TtidCompare extends StringCompare {
    @Override // com.taobao.slide.compare.StringCompare, com.taobao.slide.compare.ICompare
    public boolean equals(String str, String str2) {
        if (!TextUtils.isEmpty(str) && str.indexOf(DinamicConstant.DINAMIC_PREFIX_AT) > 0 && !TextUtils.isEmpty(str2)) {
            return str.split(DinamicConstant.DINAMIC_PREFIX_AT)[0].equals(str2);
        }
        return super.equals(str, str2);
    }

    @Override // com.taobao.slide.compare.StringCompare, com.taobao.slide.compare.DefCompare, com.taobao.slide.compare.ICompare
    public boolean equalsNot(String str, String str2) {
        if (!TextUtils.isEmpty(str) && str.indexOf(DinamicConstant.DINAMIC_PREFIX_AT) > 0 && !TextUtils.isEmpty(str2)) {
            return !str.split(DinamicConstant.DINAMIC_PREFIX_AT)[0].equals(str2);
        }
        return super.equalsNot(str, str2);
    }

    @Override // com.taobao.slide.compare.StringCompare, com.taobao.slide.compare.DefCompare, com.taobao.slide.compare.ICompare
    public boolean fuzzy(String str, String str2) {
        return super.fuzzy(str, str2);
    }

    @Override // com.taobao.slide.compare.StringCompare, com.taobao.slide.compare.DefCompare, com.taobao.slide.compare.ICompare
    public boolean fuzzyNot(String str, String str2) {
        return super.fuzzyNot(str, str2);
    }
}
