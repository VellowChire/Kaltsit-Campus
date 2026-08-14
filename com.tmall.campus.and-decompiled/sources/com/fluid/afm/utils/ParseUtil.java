package com.fluid.afm.utils;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import com.fluid.afm.ContextHolder;
import io.noties.markwon.image.ImageSizeResolverDef;

/* JADX INFO: loaded from: classes4.dex */
public class ParseUtil {
    public static Integer parseColor(String str) {
        return parseColor(str, 0);
    }

    public static Integer parseColor(String str, Integer num) {
        try {
            return TextUtils.isEmpty(str) ? num : Integer.valueOf(Color.parseColor(str));
        } catch (Throwable unused) {
            MDLogger.m55713e("ColorParseUtil", "parseColor failed:color=" + str);
            return num;
        }
    }

    public static float parseFloat(String str, float f) {
        try {
            return Float.parseFloat(str);
        } catch (Throwable unused) {
            MDLogger.m55713e("ColorParseUtil", "parseFloat failed:str=" + str);
            return f;
        }
    }

    public static int parseInt(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            MDLogger.m55713e("ColorParseUtil", "parseInt failed:str=" + str);
            return i;
        }
    }

    public static int parseDp(String str) {
        return parseDp(ContextHolder.getContext(), str, 0);
    }

    public static int parseDp(String str, int i) {
        return parseDp(ContextHolder.getContext(), str, i);
    }

    public static int parseDp(Context context, String str, int i) {
        if (str == null) {
            return i;
        }
        if (!TextUtils.isDigitsOnly(str)) {
            if (str.endsWith(ImageSizeResolverDef.UNIT_RPX)) {
                try {
                    return (int) Utils.rpxToPx(Float.parseFloat(str.substring(0, str.length() - 3)), context);
                } catch (Throwable unused) {
                    MDLogger.m55713e("ColorParseUtil", "parseDp failed:str=" + str);
                    return i;
                }
            }
            if (str.endsWith(ImageSizeResolverDef.UNIT_PX)) {
                str = str.substring(0, str.length() - 2);
            }
        }
        return Utils.dpToPx(context, parseFloat(str, i));
    }

    public static float parsePercent(String str, float f) {
        try {
            return parseFloat(str.substring(0, str.length() - 1), f) / 100.0f;
        } catch (Throwable unused) {
            MDLogger.m55713e("ColorParseUtil", "parsePercent failed:str=" + str);
            return f;
        }
    }

    public static int parseColorWithRGBA(String str) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("#")) {
            String strReplace = lowerCase.replace("#", "");
            if (strReplace.length() != 3 && strReplace.length() != 6 && strReplace.length() != 8) {
                return 0;
            }
            String strSubstring4 = "ff";
            if (strReplace.length() == 3) {
                String str2 = "" + strReplace.substring(0, 1);
                strSubstring = str2 + str2;
                String str3 = "" + strReplace.substring(1, 2);
                strSubstring3 = str3 + str3;
                String str4 = "" + strReplace.substring(2, 3);
                strSubstring2 = str4 + str4;
            } else if (strReplace.length() == 6) {
                strSubstring = strReplace.substring(0, 2);
                strSubstring3 = strReplace.substring(2, 4);
                strSubstring2 = strReplace.substring(4, 6);
            } else {
                strSubstring = strReplace.substring(0, 2);
                String strSubstring5 = strReplace.substring(2, 4);
                String strSubstring6 = strReplace.substring(4, 6);
                strSubstring4 = strReplace.substring(6, 8);
                strSubstring2 = strSubstring6;
                strSubstring3 = strSubstring5;
            }
            return Color.argb(Integer.parseInt(strSubstring4, 16), Integer.parseInt(strSubstring, 16), Integer.parseInt(strSubstring3, 16), Integer.parseInt(strSubstring2, 16));
        }
        return parseColor(lowerCase).intValue();
    }
}
