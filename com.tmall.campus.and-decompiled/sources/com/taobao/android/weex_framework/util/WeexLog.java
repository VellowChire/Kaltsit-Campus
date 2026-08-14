package com.taobao.android.weex_framework.util;

import androidx.annotation.RestrictTo;
import com.taobao.android.riverlogger.RVLBuilder;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.weex.inspector.WeexInspector;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexLog {
    public static final int LEVEL_ERROR = 1;
    public static final int LEVEL_INFO = 3;

    /* JADX INFO: renamed from: i */
    public static RVLBuilder m78539i(int i, String str, String str2) {
        return log(RVLLevel.Info, i, str, str2, null);
    }

    /* JADX INFO: renamed from: i */
    public static RVLBuilder m78540i(int i, String str, String str2, String str3) {
        return log(RVLLevel.Info, i, str, str2, str3);
    }

    /* JADX INFO: renamed from: w */
    public static RVLBuilder m78543w(int i, String str, String str2) {
        return log(RVLLevel.Warn, i, str, str2, null);
    }

    /* JADX INFO: renamed from: w */
    public static RVLBuilder m78544w(int i, String str, String str2, String str3) {
        return log(RVLLevel.Warn, i, str, str2, str3);
    }

    /* JADX INFO: renamed from: e */
    public static RVLBuilder m78537e(int i, String str, String str2) {
        return log(RVLLevel.Error, i, str, str2, null);
    }

    /* JADX INFO: renamed from: e */
    public static RVLBuilder m78538e(int i, String str, String str2, String str3) {
        return log(RVLLevel.Error, i, str, str2, str3);
    }

    /* JADX INFO: renamed from: v */
    public static RVLBuilder m78541v(int i, String str, String str2) {
        return log(RVLLevel.Verbose, i, str, str2, null);
    }

    /* JADX INFO: renamed from: v */
    public static RVLBuilder m78542v(int i, String str, String str2, String str3) {
        return log(RVLLevel.Verbose, i, str, str2, str3);
    }

    public static RVLBuilder log(RVLLevel rVLLevel, int i, String str, String str2, String str3) {
        RVLBuilder rVLBuilderBuild = RVLLog.build(rVLLevel, "Weex/" + str);
        if ("Page".contentEquals(str)) {
            rVLBuilderBuild.event(str2, WeexInspector.getSessionId(i));
        } else {
            rVLBuilderBuild.event(str2, str3);
            rVLBuilderBuild.parentId(WeexInspector.getSessionId(i));
        }
        return rVLBuilderBuild;
    }
}
