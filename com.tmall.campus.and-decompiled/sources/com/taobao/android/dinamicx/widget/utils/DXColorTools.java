package com.taobao.android.dinamicx.widget.utils;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class DXColorTools {
    public static int parseColor(String str, int i) {
        if (str == null || str.length() <= 0) {
            return i;
        }
        String lowerCase = str.toLowerCase(Locale.SIMPLIFIED_CHINESE);
        StringBuilder sb = new StringBuilder("#");
        for (int i2 = 1; i2 < 9 && i2 < lowerCase.length(); i2++) {
            char cCharAt = lowerCase.charAt(i2);
            if ((cCharAt >= '0' && cCharAt <= '9') || (cCharAt >= 'a' && cCharAt <= 'f')) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        return (string.length() == 7 || string.length() == 9) ? Color.parseColor(string) : i;
    }

    public static GradientDrawable getGradientDrawable(List<String> list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        if (list.size() == 1) {
            list.add(list.get(0));
        }
        return getGradientDrawable((String[]) list.toArray(new String[list.size()]));
    }

    public static GradientDrawable getGradientDrawable(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            return null;
        }
        if (strArr.length == 1) {
            String str = strArr[0];
            strArr = new String[]{str, str};
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr) {
            if (!(str2 instanceof String)) {
                str2 = null;
            }
            arrayList.add(Integer.valueOf(parseColor(str2, 0)));
        }
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = ((Integer) arrayList.get(i)).intValue();
        }
        return new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArr);
    }
}
