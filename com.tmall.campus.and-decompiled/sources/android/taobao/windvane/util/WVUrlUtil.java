package android.taobao.windvane.util;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"DefaultLocale"})
public class WVUrlUtil {
    public static Map<String, String> mimeTypes = new HashMap();

    static {
        for (MimeTypeEnum mimeTypeEnum : MimeTypeEnum.values()) {
            mimeTypes.put(mimeTypeEnum.getSuffix(), mimeTypeEnum.getMimeType());
        }
    }

    public static String addParam(String str, String str2, String str3) {
        if (str != null && !TextUtils.isEmpty(str2)) {
            try {
                Uri uri = Uri.parse(str);
                if (!uri.isHierarchical() || uri.getQueryParameter(str2) != null) {
                    return str;
                }
                Uri.Builder builderBuildUpon = uri.buildUpon();
                builderBuildUpon.appendQueryParameter(str2, str3);
                return builderBuildUpon.toString();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return str;
    }

    public static String getParamVal(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        return Uri.parse(str).getQueryParameter(str2);
    }

    public static boolean isCommonUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().startsWith("http://") || str.toLowerCase().startsWith("https://");
    }

    public static String force2HttpUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replaceAll("^((?i)https:)?//", "http://");
    }

    public static String removeQueryParam(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int qureyIndex = getQureyIndex(str);
        if (qureyIndex != -1) {
            return str.substring(0, qureyIndex);
        }
        return str.indexOf("#") > 0 ? str.substring(0, str.indexOf("#")) : str;
    }

    public static String formatNoQueryUrl(String str) {
        return force2HttpUrl(removeQueryParam(str));
    }

    public static int getQureyIndex(String str) {
        int iIndexOf;
        int length = str.length();
        int i = 0;
        while (true) {
            iIndexOf = str.indexOf("?", i);
            if (iIndexOf == -1) {
                return -1;
            }
            int i2 = iIndexOf + 1;
            if (i2 >= length || str.charAt(i2) != '?') {
                break;
            }
            i = iIndexOf + 2;
        }
        return iIndexOf;
    }

    public static String removeScheme(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strReplace = str.startsWith("http:") ? str.replace("http:", "") : null;
        if (str.startsWith("https:")) {
            strReplace = str.replace("https:", "");
        }
        return TextUtils.isEmpty(strReplace) ? str : strReplace;
    }

    public static String removeHashCode(String str) {
        return (TextUtils.isEmpty(str) || str.indexOf("#") == -1) ? str : str.substring(0, str.indexOf("#"));
    }

    public static String getRemoveQueriesUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Uri uri = Uri.parse(str);
                if (uri.isHierarchical()) {
                    return new Uri.Builder().scheme(uri.getScheme()).authority(uri.getAuthority()).path(uri.getPath()).toString();
                }
            } catch (Throwable unused) {
            }
            int iIndexOf = str.indexOf("?");
            if (iIndexOf != -1) {
                str = str.substring(0, iIndexOf);
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }
}
