package com.taobao.phenix.request;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.loader.LocalSchemeHandler;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SchemeInfo {
    public String base64;
    public String baseName;
    public int blur;
    public String extension = "";
    public String fileName;
    public int handleIndex;
    public int height;
    public boolean isCdnSize;
    public String path;
    public int resId;
    public int thumbnailType;
    public final int type;
    public boolean useOriginIfThumbNotExist;
    public int width;

    public SchemeInfo(int i) {
        this.type = i;
    }

    public String toString() {
        return "type=" + this.type + ", baseName=" + this.baseName + ", extension=" + this.extension + ", width=" + this.width + ", height=" + this.height + ", cdnSize=" + this.isCdnSize + ", path=" + this.path + ", resId=" + this.resId + ", base64=" + this.base64;
    }

    public static String wrapRes(int i) {
        return "res://" + i;
    }

    public static SchemeInfo parse(@NonNull String str) {
        SchemeInfo localFile = parseLocalFile(str);
        return (localFile == null && (localFile = parseAssetFile(str)) == null && (localFile = parseResFile(str)) == null && (localFile = parseBase64(str)) == null && (localFile = parseLocalExtended(str)) == null) ? parseHttpUrl(str) : localFile;
    }

    public boolean isLocalUri() {
        return (this.type & 32) > 0;
    }

    public boolean isNetworkUri() {
        return (this.type & 32) == 0;
    }

    public static SchemeInfo parseLocalExtended(@NonNull String str) {
        List<LocalSchemeHandler> extendedSchemeHandlers = Phenix.instance().getExtendedSchemeHandlers();
        if (extendedSchemeHandlers == null) {
            return null;
        }
        Iterator<LocalSchemeHandler> it = extendedSchemeHandlers.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().isSupported(str)) {
                SchemeInfo schemeInfo = new SchemeInfo(48);
                schemeInfo.handleIndex = i;
                schemeInfo.baseName = str;
                return schemeInfo;
            }
            i++;
        }
        return null;
    }

    public static SchemeInfo parseLocalFile(@NonNull String str) {
        boolean zStartsWith = str.startsWith("file:///");
        if (zStartsWith || (str.length() > 1 && str.charAt(0) == '/' && str.charAt(1) != '/')) {
            SchemeInfo schemeInfo = new SchemeInfo(33);
            schemeInfo.extension = parseExtend(str);
            if (zStartsWith) {
                schemeInfo.path = str.substring(7);
            } else {
                schemeInfo.path = str;
            }
            schemeInfo.baseName = schemeInfo.path;
            return schemeInfo;
        }
        if (!str.startsWith("content://")) {
            return null;
        }
        SchemeInfo schemeInfo2 = new SchemeInfo(33);
        schemeInfo2.path = str;
        schemeInfo2.baseName = str;
        return schemeInfo2;
    }

    public static SchemeInfo parseAssetFile(@NonNull String str) {
        if (!str.startsWith("asset://")) {
            return null;
        }
        SchemeInfo schemeInfo = new SchemeInfo(34);
        schemeInfo.baseName = str;
        schemeInfo.path = str.substring(8);
        schemeInfo.extension = parseExtend(str);
        return schemeInfo;
    }

    public static SchemeInfo parseResFile(@NonNull String str) {
        if (!str.startsWith("res://")) {
            return null;
        }
        try {
            int i = Integer.parseInt(str.substring(6));
            SchemeInfo schemeInfo = new SchemeInfo(36);
            schemeInfo.resId = i;
            schemeInfo.baseName = str;
            return schemeInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    public static SchemeInfo parseBase64(@NonNull String str) {
        int iIndexOf;
        if (!str.startsWith("data:image/") || (iIndexOf = str.indexOf(";base64,", 11)) <= 0 || iIndexOf >= 17) {
            return null;
        }
        SchemeInfo schemeInfo = new SchemeInfo(40);
        int i = iIndexOf + 8;
        schemeInfo.base64 = str.substring(i);
        schemeInfo.baseName = str.substring(0, i) + "hash=" + Integer.toHexString(schemeInfo.base64.hashCode());
        StringBuilder sb = new StringBuilder();
        sb.append('.');
        sb.append(str.substring(11, iIndexOf));
        schemeInfo.extension = sb.toString();
        return schemeInfo;
    }

    public static String parseExtend(@NonNull String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            return str.substring(iLastIndexOf);
        }
        return "";
    }

    public static SchemeInfo parseHttpUrl(@NonNull String str) {
        int iIndexOf;
        SchemeInfo schemeInfo = new SchemeInfo(1);
        schemeInfo.baseName = str;
        int length = str.length();
        int iIndexOf2 = str.indexOf(63);
        if (iIndexOf2 < 0) {
            iIndexOf2 = length;
        }
        int iLastIndexOf = str.lastIndexOf(47, iIndexOf2 - 1);
        if (iLastIndexOf >= 0 && iLastIndexOf < length - 1) {
            String strSubstring = str.substring(iLastIndexOf + 1, iIndexOf2);
            schemeInfo.extension = parseExtend(strSubstring);
            if (!parseTfsRule(strSubstring, schemeInfo) && !parseOssRule(str, iLastIndexOf, strSubstring, schemeInfo) && (iIndexOf = str.indexOf("//gw.alicdn.com")) >= 0 && iIndexOf <= 6) {
                if (strSubstring.endsWith("_.webp")) {
                    schemeInfo.baseName = strSubstring.substring(0, strSubstring.length() - 6);
                } else {
                    schemeInfo.baseName = strSubstring;
                }
                schemeInfo.height = 10000;
                schemeInfo.width = 10000;
                schemeInfo.isCdnSize = true;
            }
            if (!TextUtils.isEmpty(schemeInfo.baseName)) {
                int iLastIndexOf2 = schemeInfo.baseName.lastIndexOf(47);
                if (iLastIndexOf2 > 0) {
                    schemeInfo.fileName = schemeInfo.baseName.substring(iLastIndexOf2 + 1);
                } else {
                    schemeInfo.fileName = schemeInfo.baseName;
                }
            }
        }
        return schemeInfo;
    }

    public static boolean parseTfsRule(String str, SchemeInfo schemeInfo) {
        int iIndexOf = str.indexOf(95);
        if (iIndexOf < 0) {
            return false;
        }
        int iIndexOf2 = str.indexOf(120, iIndexOf);
        int length = str.length();
        while (iIndexOf2 > iIndexOf) {
            schemeInfo.width = traverseValue(str, iIndexOf2, false, iIndexOf);
            int iTraverseValue = traverseValue(str, iIndexOf2, true, length);
            schemeInfo.height = iTraverseValue;
            if (schemeInfo.width > 0 && iTraverseValue == 0) {
                if (str.contains(schemeInfo.width + "x0")) {
                    schemeInfo.height = schemeInfo.width;
                }
            }
            boolean z = schemeInfo.width == 0 && schemeInfo.height == 0 && str.contains("0x0q0");
            int i = schemeInfo.width;
            if ((i > 0 && i == schemeInfo.height) || z) {
                int length2 = String.valueOf(schemeInfo.height).length();
                int i2 = iIndexOf2 + length2;
                int i3 = i2 + 2;
                if (i3 >= str.length() || str.charAt(i2 + 1) != 'x' || str.charAt(i3) != 'z') {
                    schemeInfo.isCdnSize = !z;
                    schemeInfo.blur = traverseValue(str, str.indexOf(98, i2 + 1), true, length);
                    int i4 = (iIndexOf2 - length2) - 1;
                    if (i4 > 0) {
                        schemeInfo.baseName = str.substring(0, i4);
                    }
                }
                return true;
            }
            if ((i > 0 && schemeInfo.height == 10000) || (schemeInfo.height > 0 && i == 10000)) {
                return true;
            }
            schemeInfo.height = 0;
            schemeInfo.width = 0;
            iIndexOf = iIndexOf2 + 1;
            iIndexOf2 = str.indexOf(120, iIndexOf);
        }
        return false;
    }

    public static boolean parseOssRule(String str, int i, String str2, SchemeInfo schemeInfo) {
        int iLastIndexOf = str2.lastIndexOf(64);
        int i2 = 0;
        if (iLastIndexOf >= 0 && str2.indexOf(45, iLastIndexOf) <= 0 && str2.indexOf(SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA, iLastIndexOf) <= 0 && str2.indexOf("_2e", iLastIndexOf) <= 0) {
            int iTraverseOssSize = traverseOssSize(str2, iLastIndexOf, 'w');
            schemeInfo.width = iTraverseOssSize;
            if (iTraverseOssSize != 0) {
                int iTraverseOssSize2 = traverseOssSize(str2, iLastIndexOf, 'h');
                schemeInfo.height = iTraverseOssSize2;
                if (iTraverseOssSize2 != 0 && schemeInfo.width == iTraverseOssSize2) {
                    schemeInfo.isCdnSize = true;
                    int iIndexOf = str.indexOf("//");
                    if (iIndexOf > 0 && str.charAt(iIndexOf - 1) == ':') {
                        i2 = iIndexOf;
                    }
                    schemeInfo.baseName = str.substring(i2, i + iLastIndexOf + 1);
                    return true;
                }
            }
        }
        return false;
    }

    public static int traverseOssSize(String str, int i, char c) {
        int iTraverseValue;
        int iIndexOf = str.indexOf(c, i);
        while (iIndexOf > i) {
            if (isMatchOssRule(str, iIndexOf) && (iTraverseValue = traverseValue(str, iIndexOf, false, i)) != 0) {
                return iTraverseValue;
            }
            i = iIndexOf + 1;
            iIndexOf = str.indexOf(c, i);
        }
        return 0;
    }

    public static boolean isMatchOssRule(String str, int i) {
        char cCharAt;
        int i2 = i + 1;
        return i2 >= str.length() || (cCharAt = str.charAt(i2)) == '.' || cCharAt == '_';
    }

    public static int traverseValue(String str, int i, boolean z, int i2) {
        int iCharAt;
        int i3 = 0;
        if (i < 0) {
            return 0;
        }
        if (!z) {
            int i4 = i - 1;
            int iPow = 0;
            while (i4 > i2) {
                int iCharAt2 = str.charAt(i4) - '0';
                if (iCharAt2 < 0 || iCharAt2 > 9) {
                    break;
                }
                iPow += iCharAt2 * ((int) Math.pow(10.0d, i3));
                i4--;
                i3++;
            }
            return iPow;
        }
        while (true) {
            i++;
            if (i >= i2 || str.charAt(i) - '0' < 0 || iCharAt > 9) {
                return i3;
            }
            i3 = (i3 * 10) + iCharAt;
        }
    }
}
