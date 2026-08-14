package com.taobao.android.ultron.expr;

import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class Expression {
    private static final String DELIMITER = " ${.[]}";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5 */
    public static Object getValue(Object obj, String str) {
        if (obj != null && str != 0) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, DELIMITER, true);
            boolean z = false;
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                if (strNextToken.length() == 1) {
                    char cCharAt = strNextToken.charAt(0);
                    if ('$' != cCharAt) {
                        if (' ' != cCharAt && '[' != cCharAt && ']' != cCharAt && '{' != cCharAt && '.' != cCharAt) {
                            if ('}' == cCharAt) {
                                break;
                            }
                        }
                    } else {
                        str = obj;
                        z = true;
                    }
                }
                if (z) {
                    str = ValueResolverFactory.getValue(str, strNextToken);
                }
            }
        }
        return str;
    }
}
