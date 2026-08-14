package anet.channel.util;

import android.content.Context;
import com.taobao.android.ab.api.ABGlobal;
import com.taobao.android.ab.api.Variation;

/* JADX INFO: loaded from: classes.dex */
public class ABSwitchUtils {
    public static volatile boolean isValid = true;

    public static Boolean isABGlobalFeatureOpened(Context context, String str) {
        if (!isValid) {
            return null;
        }
        try {
            boolean zIsFeatureOpened = ABGlobal.isFeatureOpened(context, str);
            ALog.m356e("awcn.ABSwitchUtils", "[isABGlobalFeatureOpened]", null, "featureName", str, "status", Boolean.valueOf(zIsFeatureOpened));
            return Boolean.valueOf(zIsFeatureOpened);
        } catch (Throwable unused) {
            ALog.m356e("awcn.ABSwitchUtils", "ABGlobal get error", null, new Object[0]);
            isValid = false;
            return null;
        }
    }

    public static String getABGlobalFeatureValue(Context context, String str) {
        try {
        } catch (Throwable unused) {
            ALog.m356e("awcn.ABSwitchUtils", "ABGlobal get FeatureValue error", null, new Object[0]);
        }
        for (Variation variation : ABGlobal.getVariations(context)) {
            if (str.equals(variation.getName())) {
                return variation.getValue();
            }
            return null;
        }
        return null;
    }
}
