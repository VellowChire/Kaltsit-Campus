package com.taobao.slide.compare;

import android.text.TextUtils;
import com.taobao.slide.util.SLog;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DefCompare implements ICompare {
    @Override // com.taobao.slide.compare.ICompare
    public boolean equalsNot(String str, String str2) {
        return false;
    }

    @Override // com.taobao.slide.compare.ICompare
    public boolean fuzzy(String str, String str2) {
        return false;
    }

    @Override // com.taobao.slide.compare.ICompare
    public boolean fuzzyNot(String str, String str2) {
        return false;
    }

    @Override // com.taobao.slide.compare.ICompare
    public boolean greater(String str, String str2) {
        return false;
    }

    @Override // com.taobao.slide.compare.ICompare
    public boolean greaterEquals(String str, String str2) {
        return false;
    }

    @Override // com.taobao.slide.compare.ICompare
    public boolean less(String str, String str2) {
        return false;
    }

    @Override // com.taobao.slide.compare.ICompare
    public boolean lessEquals(String str, String str2) {
        return false;
    }

    @Override // com.taobao.slide.compare.ICompare
    /* JADX INFO: renamed from: in */
    public boolean mo78581in(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            SLog.m78584e("DefCompare", "IN extention null", "clientVal", str, "serverVal", str2);
            return false;
        }
        String[] strArrSplit = str2.split(SymbolExpUtil.SYMBOL_COMMA);
        if (strArrSplit == null && strArrSplit.length == 0) {
            SLog.m78584e("DefCompare", "IN extention invalid", new Object[0]);
            return false;
        }
        for (String str3 : strArrSplit) {
            if (str.equals(str3)) {
                SLog.m78585i("DefCompare", "IN matched", new Object[0]);
                return true;
            }
        }
        return false;
    }

    @Override // com.taobao.slide.compare.ICompare
    public boolean notIn(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            SLog.m78584e("DefCompare", "notIN extention null", "clientVal", str, "serverVal", str2);
            return false;
        }
        String[] strArrSplit = str2.split(SymbolExpUtil.SYMBOL_COMMA);
        if (strArrSplit == null && strArrSplit.length == 0) {
            SLog.m78584e("DefCompare", "notIN extention invalid", new Object[0]);
            return false;
        }
        for (String str3 : strArrSplit) {
            if (str.equals(str3)) {
                SLog.m78584e("DefCompare", "IN matched", new Object[0]);
                return false;
            }
        }
        return true;
    }
}
