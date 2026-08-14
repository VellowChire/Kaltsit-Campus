package com.alibaba.android.umbrella.link;

import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.util.UMConfigHelper;

/* JADX INFO: loaded from: classes2.dex */
public final class LinkLogSwitcher {
    public final UMConfigHelper configHelper = new UMConfigHelper("umbrella_trace2");

    public int getLinkCacheMaxSize() {
        Integer num = this.configHelper.getInt("maxLinkCount");
        if (num == null) {
            return 300;
        }
        return Math.max(30, num.intValue());
    }

    public boolean isSkipAllPoint(String str, String str2) {
        return matchAnyConfig(false, String.format("G_%S_%S", str, str2), String.format("G_%S_%S", str, "ANY"), "G_ANY_ANY");
    }

    public boolean isSkipLog(String str, String str2, String str3, String str4) {
        double dRandom = Math.random();
        String valueOrAny = getValueOrAny(str2);
        if (UMStringUtils.isNotEmpty(str4)) {
            return isRandomGreaterThanAnyConfig(dRandom, 0.0d, String.format("F_%s_%s_%s_%s", str, valueOrAny, str3, str4), String.format("F_%s_%s_%s_%s", str, "ANY", "ANY", "ANY"), "F_ANY_ANY_ANY_ANY");
        }
        return isRandomGreaterThanAnyConfig(dRandom, 0.0d, String.format("I_%s_%s_%s", str, valueOrAny, str3), String.format("I_%s_%s_%s", str, "ANY", "ANY"), "I_ANY_ANY_ANY");
    }

    public boolean isSkipCommit(String str, String str2, String str3, String str4) {
        double dRandom = Math.random();
        String valueOrAny = getValueOrAny(str2);
        if (UMStringUtils.isNotEmpty(str4)) {
            return isRandomGreaterThanAnyConfig(dRandom, 0.0d, String.format("CF_%s_%s_%s_%s", str, valueOrAny, str3, str4), String.format("CF_%s_%s_%s_%s", str, valueOrAny, str3, "ANY"), String.format("CF_%s_%s_%s_%s", str, valueOrAny, "ANY", "ANY"), String.format("CF_%s_%s_%s_%s", str, "ANY", str3, str4), String.format("CF_%s_%s_%s_%s", str, "ANY", "ANY", "ANY"), "CF_ANY_ANY_ANY_ANY");
        }
        if ("TSchedule".equals(str)) {
            return isRandomGreaterThanAnyConfig(dRandom, 0.0d, String.format("CS_%s_%s_%s", str, valueOrAny, str3), String.format("CS_%s_%s_%s", str, valueOrAny, "ANY"), String.format("CS_%s_%s_%s", str, "ANY", "ANY"), "CS_ANY_ANY_ANY");
        }
        return isRandomGreaterThanAnyConfig(dRandom, 0.0d, String.format("CS_%s_%s_%s", str, valueOrAny, str3), "CS_ANY_ANY_ANY");
    }

    public boolean isNeedDoubleCheckCommit(String str, String str2, String str3) {
        String valueOrAny = getValueOrAny(str2);
        return matchAnyConfig(false, String.format("DC_%s_%s_%s", str, valueOrAny, str3), String.format("DC_%s_%s_%s", str, valueOrAny, "ANY"), String.format("DC_%s_%s_%s", str, "ANY", "ANY"), "DC_ANY_ANY_ANY");
    }

    public final boolean matchAnyConfig(boolean z, String... strArr) {
        Boolean bool;
        if (strArr == null || strArr.length == 0) {
            return z;
        }
        for (String str : strArr) {
            if (!UMStringUtils.isEmpty(str) && (bool = this.configHelper.getBool(str)) != null) {
                return bool.booleanValue();
            }
        }
        return z;
    }

    public final boolean isRandomGreaterThanAnyConfig(double d, double d2, String... strArr) {
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                int iComputeRandomResult = computeRandomResult(d, str);
                if (2 != iComputeRandomResult) {
                    return 1 == iComputeRandomResult;
                }
            }
        }
        return d > d2;
    }

    public final int computeRandomResult(double d, String str) {
        double d2 = this.configHelper.getDouble(str, -1.0d);
        if (d2 == -1.0d) {
            return 2;
        }
        return d > d2 ? 1 : 0;
    }

    public static String getValueOrAny(@Nullable String str) {
        return UMStringUtils.isNotEmpty(str) ? str : "ANY";
    }
}
