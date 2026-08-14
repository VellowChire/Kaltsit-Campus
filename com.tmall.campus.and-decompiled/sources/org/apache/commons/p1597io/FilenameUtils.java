package org.apache.commons.p1597io;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.util.ArrayList;
import java.util.Stack;

/* JADX INFO: loaded from: classes8.dex */
public class FilenameUtils {
    public static final char OTHER_SEPARATOR;
    public static final String EXTENSION_SEPARATOR_STR = Character.toString('.');
    public static final char SYSTEM_SEPARATOR = File.separatorChar;

    static {
        if (isSystemWindows()) {
            OTHER_SEPARATOR = DXTemplateNamePathUtil.DIR;
        } else {
            OTHER_SEPARATOR = DinamicTokenizer.TokenESC;
        }
    }

    public static boolean isSystemWindows() {
        return SYSTEM_SEPARATOR == '\\';
    }

    public static int indexOfLastSeparator(String str) {
        if (str == null) {
            return -1;
        }
        return Math.max(str.lastIndexOf(47), str.lastIndexOf(92));
    }

    public static int indexOfExtension(String str) {
        int iLastIndexOf;
        if (str != null && indexOfLastSeparator(str) <= (iLastIndexOf = str.lastIndexOf(46))) {
            return iLastIndexOf;
        }
        return -1;
    }

    public static String getExtension(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOfExtension = indexOfExtension(str);
        if (iIndexOfExtension == -1) {
            return "";
        }
        return str.substring(iIndexOfExtension + 1);
    }

    public static boolean wildcardMatch(String str, String str2) {
        return wildcardMatch(str, str2, IOCase.SENSITIVE);
    }

    public static boolean wildcardMatch(String str, String str2, IOCase iOCase) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str != null && str2 != null) {
            if (iOCase == null) {
                iOCase = IOCase.SENSITIVE;
            }
            String[] strArrSplitOnTokens = splitOnTokens(str2);
            Stack stack = new Stack();
            boolean z = false;
            int length = 0;
            int i = 0;
            do {
                if (stack.size() > 0) {
                    int[] iArr = (int[]) stack.pop();
                    i = iArr[0];
                    length = iArr[1];
                    z = true;
                }
                while (i < strArrSplitOnTokens.length) {
                    if (strArrSplitOnTokens[i].equals("?")) {
                        length++;
                        if (length > str.length()) {
                            break;
                        }
                        z = false;
                        i++;
                    } else if (strArrSplitOnTokens[i].equals(AtomString.ATOM__star_)) {
                        if (i == strArrSplitOnTokens.length - 1) {
                            length = str.length();
                        }
                        z = true;
                        i++;
                    } else {
                        if (z) {
                            length = iOCase.checkIndexOf(str, length, strArrSplitOnTokens[i]);
                            if (length == -1) {
                                break;
                            }
                            int iCheckIndexOf = iOCase.checkIndexOf(str, length + 1, strArrSplitOnTokens[i]);
                            if (iCheckIndexOf >= 0) {
                                stack.push(new int[]{i, iCheckIndexOf});
                            }
                            length += strArrSplitOnTokens[i].length();
                            z = false;
                        } else {
                            if (!iOCase.checkRegionMatches(str, length, strArrSplitOnTokens[i])) {
                                break;
                            }
                            length += strArrSplitOnTokens[i].length();
                            z = false;
                        }
                        i++;
                    }
                }
                if (i == strArrSplitOnTokens.length && length == str.length()) {
                    return true;
                }
            } while (stack.size() > 0);
        }
        return false;
    }

    public static String[] splitOnTokens(String str) {
        if (str.indexOf(63) == -1 && str.indexOf(42) == -1) {
            return new String[]{str};
        }
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = charArray.length;
        int i = 0;
        char c = 0;
        while (i < length) {
            char c2 = charArray[i];
            if (c2 == '?' || c2 == '*') {
                if (sb.length() != 0) {
                    arrayList.add(sb.toString());
                    sb.setLength(0);
                }
                if (c2 == '?') {
                    arrayList.add("?");
                } else if (c != '*') {
                    arrayList.add(AtomString.ATOM__star_);
                }
            } else {
                sb.append(c2);
            }
            i++;
            c = c2;
        }
        if (sb.length() != 0) {
            arrayList.add(sb.toString());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
