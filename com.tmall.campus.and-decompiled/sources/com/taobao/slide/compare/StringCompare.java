package com.taobao.slide.compare;

/* JADX INFO: loaded from: classes6.dex */
public class StringCompare extends DefCompare {
    @Override // com.taobao.slide.compare.ICompare
    public boolean equals(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    @Override // com.taobao.slide.compare.DefCompare, com.taobao.slide.compare.ICompare
    public boolean equalsNot(String str, String str2) {
        if (str == null) {
            return str2 != null;
        }
        return !str.equals(str2);
    }

    @Override // com.taobao.slide.compare.DefCompare, com.taobao.slide.compare.ICompare
    public boolean fuzzy(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        return str.startsWith(str2);
    }

    @Override // com.taobao.slide.compare.DefCompare, com.taobao.slide.compare.ICompare
    public boolean fuzzyNot(String str, String str2) {
        if (str == null || str2 == null) {
            return true;
        }
        return !str.startsWith(str2);
    }
}
