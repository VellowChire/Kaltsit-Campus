package com.huawei.secure.android.common.anonymization;

/* JADX INFO: renamed from: com.huawei.secure.android.common.anonymization.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12757a {
    /* JADX INFO: renamed from: a */
    public static String[] m57387a(String[] strArr, String[] strArr2) {
        if (strArr.length <= 0) {
            return strArr2.length <= 0 ? new String[0] : strArr2;
        }
        if (strArr2.length <= 0) {
            return strArr;
        }
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m57385a(String str, String[] strArr) {
        return m57387a(new String[]{str}, strArr);
    }

    /* JADX INFO: renamed from: a */
    public static String[] m57386a(String[] strArr, String str) {
        return m57387a(strArr, new String[]{str});
    }

    /* JADX INFO: renamed from: a */
    public static String[] m57382a(String str, int i, int i2) {
        String[] strArrSplit = split(str, i);
        return m57385a(m57380a(strArrSplit, 0), split(m57380a(strArrSplit, 1), i2 - i));
    }

    /* JADX INFO: renamed from: a */
    public static String[] m57383a(String str, int i, int i2, int i3) {
        String[] strArrSplit = split(str, i);
        return m57385a(m57380a(strArrSplit, 0), m57382a(m57380a(strArrSplit, 1), i2 - i, i3 - i));
    }

    /* JADX INFO: renamed from: a */
    public static String[] m57384a(String str, int... iArr) {
        if (str == null) {
            return new String[]{""};
        }
        if (str.length() <= 1 || iArr.length <= 0) {
            return new String[]{str};
        }
        if (iArr.length <= 1) {
            return split(str, iArr[0]);
        }
        int i = iArr[0];
        int length = iArr.length - 1;
        int[] iArr2 = new int[length];
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            iArr2[i2] = iArr[i3] - i;
            i2 = i3;
        }
        String[] strArrSplit = split(str, i);
        return m57385a(m57380a(strArrSplit, 0), m57384a(m57380a(strArrSplit, 1), iArr2));
    }

    public static String[] split(String str, int i) {
        if (str == null) {
            return new String[]{"", ""};
        }
        if (i < 0 || i > str.length()) {
            return new String[]{str, ""};
        }
        return new String[]{str.substring(0, i), str.substring(i)};
    }

    /* JADX INFO: renamed from: a */
    public static String[] m57381a(String str, char c) {
        if (str == null) {
            return new String[0];
        }
        if (str.length() <= 0) {
            return new String[]{str};
        }
        int i = 1;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == c) {
                i++;
            }
        }
        if (i <= 1) {
            return new String[]{str};
        }
        String[] strArr = new String[i];
        StringBuilder sb = new StringBuilder(str.length());
        int i3 = 0;
        for (int i4 = 0; i4 < str.length() && i3 < i; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == c) {
                strArr[i3] = sb.toString();
                sb.setLength(0);
                i3++;
            } else {
                sb.append(cCharAt);
            }
        }
        strArr[i3] = sb.toString();
        return strArr;
    }

    /* JADX INFO: renamed from: b */
    public static String m57389b(String str, String... strArr) {
        if (strArr == null || strArr.length <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(strArr[0]);
        for (int i = 1; i < strArr.length; i++) {
            if (strArr[i] != null) {
                sb.append(str);
                sb.append(strArr[i]);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m57379a(String str, String str2, String str3) {
        if (str == null || str.length() <= 0 || str2.length() <= 0 || str3.length() <= 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        char[] cArr = new char[str.length()];
        char cCharAt = str3.charAt(str3.length() - 1);
        for (int i = 0; i < charArray.length; i++) {
            char c = charArray[i];
            int iLastIndexOf = str2.lastIndexOf(c);
            if (iLastIndexOf < 0) {
                cArr[i] = c;
            } else {
                cArr[i] = iLastIndexOf >= str3.length() ? cCharAt : str3.charAt(iLastIndexOf);
            }
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: a */
    public static String m57380a(String[] strArr, int i) {
        if (strArr == null || strArr.length <= 0 || i < 0 || i >= strArr.length) {
            return "";
        }
        return strArr[i];
    }

    /* JADX INFO: renamed from: b */
    public static String m57388b(String str, char c) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        int length = str.length();
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = c;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: a */
    public static int m57378a(String str, char c, int i) {
        int length = str.length() - 1;
        while (length >= 0 && (str.charAt(length) != c || i - 1 > 0)) {
            length--;
        }
        return length;
    }
}
