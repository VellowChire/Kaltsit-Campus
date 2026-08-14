package com.taobao.android.weex_framework.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex_framework.MUSValue;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MUSSizeUtil {
    public static void preloadClass() {
    }

    public static float attrIntRpxToPixel(int i) {
        return (i * MUSViewUtil.getScreenWidth(WeexEngineConfig.getApplication())) / 750.0f;
    }

    public static float attrIntRpxToPixel(Integer num) {
        if (num == null) {
            throw new IllegalArgumentException("Attr null");
        }
        return attrIntRpxToPixel(num.intValue());
    }

    public static float attrFloatRpxToPixel(float f) {
        return (f * MUSViewUtil.getScreenWidth(WeexEngineConfig.getApplication())) / 750.0f;
    }

    public static float attrFloatRpxToPixel(Float f) {
        if (f == null) {
            throw new IllegalArgumentException("Attr null");
        }
        return attrFloatRpxToPixel(f.floatValue());
    }

    public static float attrStringToPixel(@Nullable String str) {
        return attrStringToPixel(str, 1.0f);
    }

    public static float attrStringToPixel(@Nullable String str, float f) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("value is empty or null");
        }
        if (str.length() > 2) {
            char cCharAt = str.charAt(str.length() - 1);
            char cCharAt2 = str.charAt(str.length() - 2);
            if (cCharAt == 'x' && cCharAt2 == 'p') {
                if (str.length() > 3 && str.charAt(str.length() - 3) == 'r') {
                    return parseSimpleFloat(str.substring(0, str.length() - 3));
                }
                return Float.parseFloat(str.substring(0, str.length() - 2)) * MUSViewUtil.getScreenDensity(WeexEngineConfig.getApplication());
            }
            if (cCharAt == 'm' && cCharAt2 == 'e' && str.length() > 3) {
                return attrFloatRpxToPixel(getRemFromValue(str) * f);
            }
            return parseSimpleFloat(str);
        }
        return parseSimpleFloat(str);
    }

    public static float attrStringToRpx(@Nullable String str) {
        return attrStringToRpx(str, 1.0f);
    }

    public static float attrStringToRpx(@Nullable String str, float f) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("value is empty or null");
        }
        if (str.length() > 2) {
            char cCharAt = str.charAt(str.length() - 1);
            char cCharAt2 = str.charAt(str.length() - 2);
            if (cCharAt == 'x' && cCharAt2 == 'p') {
                if (str.length() > 3 && str.charAt(str.length() - 3) == 'r') {
                    return Float.parseFloat(str.substring(0, str.length() - 3));
                }
                return ((Float.parseFloat(str.substring(0, str.length() - 2)) * 750.0f) * MUSViewUtil.getScreenDensity(WeexEngineConfig.getApplication())) / MUSViewUtil.getScreenWidth(r6);
            }
            if (cCharAt == 'm' && cCharAt2 == 'e' && str.length() > 3) {
                return getRemFromValue(str) * f;
            }
            return Float.parseFloat(str);
        }
        return Float.parseFloat(str);
    }

    private static float getRemFromValue(String str) {
        return Float.parseFloat(str.substring(0, str.length() - 3));
    }

    @SuppressLint({"SwitchIntDef"})
    public static float attrMUSValueToPixel(@Nullable MUSValue mUSValue) {
        return attrMUSValueToPixel(mUSValue, 1.0f);
    }

    @SuppressLint({"SwitchIntDef"})
    public static float attrMUSValueToPixel(@Nullable MUSValue mUSValue, float f) {
        if (mUSValue == null) {
            throw new IllegalArgumentException("value is null");
        }
        int type = mUSValue.getType();
        if (type == 2 || type == 3) {
            return attrFloatRpxToPixel(mUSValue.convertToFloat());
        }
        if (type == 4) {
            return attrStringToPixel(mUSValue.getStringValue(), f);
        }
        throw new IllegalArgumentException("Float can't parse from attr value type: " + mUSValue.toString());
    }

    private static float parseSimpleFloat(@NonNull String str) {
        return attrFloatRpxToPixel(Float.parseFloat(str));
    }

    public static float px2dipf(Context context, int i) {
        return i / context.getResources().getDisplayMetrics().density;
    }

    public static float pxf2dipf(Context context, float f) {
        return f / context.getResources().getDisplayMetrics().density;
    }

    public static float dpToPX(Context context, float f) {
        return f * context.getResources().getDisplayMetrics().density;
    }

    public static float dpToRpx(Context context, float f) {
        return ((f * 750.0f) * MUSViewUtil.getScreenDensity(context)) / MUSViewUtil.getScreenWidth(context);
    }
}
