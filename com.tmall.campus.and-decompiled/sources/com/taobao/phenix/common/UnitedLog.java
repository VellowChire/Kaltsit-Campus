package com.taobao.phenix.common;

import android.text.TextUtils;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.tcommon.log.FLog;

/* JADX INFO: loaded from: classes6.dex */
public class UnitedLog extends FLog {
    public static void completeHttpPrefix(StringBuilder sb, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z && str.startsWith("//")) {
            sb.append("http:");
            sb.append(str.replace("%", "%%"));
            sb.append("?complete=prefix");
            return;
        }
        sb.append(str.replace("%", "%%"));
    }

    public static String standardizing(String str, String str2) {
        return standardizing(str, -1, null, null, str2, false);
    }

    public static String standardizing(String str, ImageRequest imageRequest, String str2, boolean z) {
        if (imageRequest != null) {
            return standardizing(str, imageRequest.getId(), imageRequest.getModuleName(), imageRequest.getPath(), str2, z);
        }
        return standardizing(str, -1, null, null, str2, false);
    }

    public static int predictOutputSize(String str, int i, String str2, String str3, String str4, boolean z) {
        int length = str != null ? 5 + str.length() : 5;
        if (str4 != null) {
            length += str4.length() + 2;
        }
        if (i > 0) {
            length += 11;
        }
        if (str2 != null) {
            length += str2.length() + 8;
        }
        if (str3 == null) {
            return length;
        }
        int length2 = length + str3.length() + 7;
        return z ? length2 + 21 : length2;
    }

    public static String standardizing(String str, int i, String str2, String str3, String str4, boolean z) {
        StringBuilder sb = new StringBuilder(predictOutputSize(str, i, str2, str3, str4, z));
        sb.append('[');
        sb.append(str4);
        sb.append(']');
        if (i > 0) {
            sb.append(" ID=");
            sb.append(i);
        }
        if (str2 != null) {
            sb.append(" MODULE=");
            sb.append(str2);
        }
        if (i > 0 || str2 != null) {
            sb.append(", ");
        } else {
            sb.append(' ');
        }
        sb.append(str);
        if (str3 != null) {
            sb.append(", PATH=");
            completeHttpPrefix(sb, str3, z);
        }
        return sb.substring(0);
    }

    public static String standardizing(String str, String str2, String str3, boolean z) {
        return standardizing(str2, -1, null, str3, str, z);
    }

    /* JADX INFO: renamed from: dp */
    public static void m78569dp(String str, String str2, String str3, Object... objArr) {
        if (FLog.isLoggable(3)) {
            FLog.m78597d("RxPhenix", standardizing(str, str3, str2, true), objArr);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m78567d(String str, ImageRequest imageRequest, String str2, Object... objArr) {
        if (FLog.isLoggable(3)) {
            FLog.m78597d("RxPhenix", standardizing(str2, imageRequest, str, true), objArr);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m78568d(String str, String str2, Object... objArr) {
        if (FLog.isLoggable(3)) {
            FLog.m78597d("RxPhenix", standardizing(str2, str), objArr);
        }
    }

    /* JADX INFO: renamed from: ip */
    public static void m78577ip(String str, String str2, String str3, Object... objArr) {
        if (FLog.isLoggable(4)) {
            FLog.m78600i("RxPhenix", standardizing(str, str3, str2, true), objArr);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m78575i(String str, ImageRequest imageRequest, String str2, Object... objArr) {
        if (FLog.isLoggable(4)) {
            FLog.m78600i("RxPhenix", standardizing(str2, imageRequest, str, true), objArr);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m78576i(String str, String str2, Object... objArr) {
        if (FLog.isLoggable(4)) {
            FLog.m78600i("RxPhenix", standardizing(str2, str), objArr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78578w(String str, ImageRequest imageRequest, String str2, Object... objArr) {
        if (FLog.isLoggable(5)) {
            FLog.m78601w("RxPhenix", standardizing(str2, imageRequest, str, false), objArr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78579w(String str, String str2, Object... objArr) {
        if (FLog.isLoggable(5)) {
            FLog.m78601w("RxPhenix", standardizing(str2, str), objArr);
        }
    }

    /* JADX INFO: renamed from: ep */
    public static void m78574ep(String str, String str2, String str3, Object... objArr) {
        if (FLog.isLoggable(6)) {
            FLog.m78599e("RxPhenix", standardizing(str, str3, str2, false), objArr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78570e(String str, ImageRequest imageRequest, String str2, Object... objArr) {
        if (FLog.isLoggable(6)) {
            FLog.m78599e("RxPhenix", standardizing(str2, imageRequest, str, false), objArr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78573e(String str, String str2, Object... objArr) {
        if (FLog.isLoggable(6)) {
            FLog.m78599e("RxPhenix", standardizing(str2, str), objArr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78571e(String str, String str2, ImageRequest imageRequest) {
        m78572e(str, str2, imageRequest, false);
    }

    /* JADX INFO: renamed from: e */
    public static void m78572e(String str, String str2, ImageRequest imageRequest, boolean z) {
        if (FLog.isLoggable(6)) {
            StringBuilder sb = new StringBuilder();
            sb.append("[falcoId:");
            sb.append(imageRequest.getStatistics().mFullTraceId);
            sb.append("] | ");
            sb.append("[requestId:");
            sb.append(imageRequest.getId());
            sb.append("] |");
            sb.append(str2);
            if (z) {
                sb.append("| ");
                sb.append(imageRequest.getPath());
            }
            FLog.m78598e(6, str, sb.toString());
        }
    }
}
