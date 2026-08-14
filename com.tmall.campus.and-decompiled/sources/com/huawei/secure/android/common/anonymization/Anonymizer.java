package com.huawei.secure.android.common.anonymization;

import android.text.TextUtils;
import android.util.Log;
import com.taobao.android.weex_framework.util.AtomString;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes5.dex */
public class Anonymizer {
    private static final String TAG = "Anonymizer";

    public static String maskName(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        if (str.length() <= 1) {
            return AtomString.ATOM__star_;
        }
        return maskCommonString(str, 1, 0);
    }

    public static String maskBirthday(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        if (str.length() <= 4) {
            return C12757a.m57388b(str, '*');
        }
        String[] strArrSplit = C12757a.split(str, 4);
        return C12757a.m57389b("", C12757a.m57380a(strArrSplit, 0), C12757a.m57379a(C12757a.m57380a(strArrSplit, 1), "0123456789", AtomString.ATOM__star_));
    }

    public static String maskBankAccount(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        if (str.length() <= 2) {
            return C12757a.m57388b(str, '*');
        }
        if (str.length() >= 11 && str.length() < 20) {
            return maskCommonString(str, 4, 4);
        }
        return maskCommonString(str, 6, 4);
    }

    public static String maskEmail(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        if (str.length() <= 1) {
            return AtomString.ATOM__star_;
        }
        int iIndexOf = str.indexOf(64);
        if (iIndexOf < 0) {
            String[] strArrSplit = C12757a.split(str, 1);
            return C12757a.m57389b("", C12757a.m57380a(strArrSplit, 0), C12757a.m57388b(C12757a.m57380a(strArrSplit, 1), '*'));
        }
        String[] strArrM57383a = C12757a.m57383a(str, iIndexOf, iIndexOf + 1, str.lastIndexOf(46));
        return C12757a.m57389b("", C12757a.m57388b(C12757a.m57380a(strArrM57383a, 0), '*'), C12757a.m57380a(strArrM57383a, 1), C12757a.m57388b(C12757a.m57380a(strArrM57383a, 2), '*'), C12757a.m57380a(strArrM57383a, 3));
    }

    public static String maskPhone(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        if (str.length() <= 2) {
            return C12757a.m57388b(str, '*');
        }
        if (str.length() >= 8 && str.length() < 11) {
            return maskCommonString(str, 2, 2);
        }
        return maskCommonString(str, 3, 4);
    }

    public static String maskIpV4(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return C12757a.m57388b(str, '*');
        }
        String[] strArrSplit = C12757a.split(str, iLastIndexOf + 1);
        return C12757a.m57389b("", C12757a.m57380a(strArrSplit, 0), C12757a.m57388b(C12757a.m57380a(strArrSplit, 1), '*'));
    }

    public static String maskIpV6(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        String[] strArrM57381a = C12757a.m57381a(str, ':');
        if (strArrM57381a.length <= 1) {
            return C12757a.m57388b(str, '*');
        }
        if (strArrM57381a.length != 8) {
            String[] strArrSplit = C12757a.split(str, str.indexOf(58) + 1);
            return C12757a.m57389b("", C12757a.m57380a(strArrSplit, 0), C12757a.m57379a(C12757a.m57380a(strArrSplit, 1), "0123456789ABCDEFabcdef", AtomString.ATOM__star_));
        }
        strArrM57381a[2] = maskLower8Bit(strArrM57381a[2]);
        for (int i = 3; i < strArrM57381a.length; i++) {
            strArrM57381a[i] = C12757a.m57388b(strArrM57381a[i], '*');
        }
        return C12757a.m57389b(SymbolExpUtil.SYMBOL_COLON, strArrM57381a);
    }

    public static String maskLower8Bit(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e(TAG, "maskLower8Bit: s is null");
            return "";
        }
        if (str.length() <= 2) {
            return C12757a.m57388b(str, '*');
        }
        String[] strArrSplit = C12757a.split(str, str.length() - 2);
        return C12757a.m57389b("", C12757a.m57380a(strArrSplit, 0), C12757a.m57388b(C12757a.m57380a(strArrSplit, 1), '*'));
    }

    public static String maskId(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        return maskCommonString(str, str.length() - 12, 0);
    }

    public static String maskMac(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        int iM57378a = C12757a.m57378a(str, '-', 2);
        if (iM57378a < 0) {
            return C12757a.m57379a(str, "0123456789ABCDEFabcdef", AtomString.ATOM__star_);
        }
        String[] strArrSplit = C12757a.split(str, iM57378a);
        return C12757a.m57389b("", C12757a.m57380a(strArrSplit, 0), C12757a.m57379a(C12757a.m57380a(strArrSplit, 1), "0123456789ABCDEFabcdef", AtomString.ATOM__star_));
    }

    public static String maskImeiImsi(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        return maskCommonString(str, str.length() - 4, 0);
    }

    public static String maskAccountId(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        if (str.length() <= 1) {
            return AtomString.ATOM__star_;
        }
        if (str.length() < 8) {
            return maskCommonString(str, 0, 1);
        }
        return maskCommonString(str, 0, 4);
    }

    public static String maskCommonString(String str, int i, int i2) {
        int length;
        if (str == null || str.length() <= 0) {
            return "";
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (str.length() <= i + i2) {
            length = str.length() - 1;
            i = 1;
        } else {
            length = str.length() - i2;
        }
        String[] strArrM57382a = C12757a.m57382a(str, i, length);
        return C12757a.m57389b("", C12757a.m57380a(strArrM57382a, 0), C12757a.m57388b(C12757a.m57380a(strArrM57382a, 1), '*'), C12757a.m57380a(strArrM57382a, 2));
    }
}
