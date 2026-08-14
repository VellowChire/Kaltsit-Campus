package com.taobao.android.weex.bridge;

import androidx.annotation.Keep;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.util.WeexAppMonitor;
import com.taobao.android.weex_framework.util.CalledByNative;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSThreadUtil;
import com.taobao.android.weex_framework.util.RunnableEx;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
@CalledByNative
@Keep
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexPlatformUserTrackBridge implements Serializable {
    @CalledByNative
    public static void AppMonitorCommitPerformance(final int i, final WeexValue weexValue, final WeexValue weexValue2) {
        try {
            MUSThreadUtil.postAsyncThread(new RunnableEx() { // from class: com.taobao.android.weex.bridge.WeexPlatformUserTrackBridge.1
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() throws Exception {
                    WeexAppMonitor.Performance.Point pointFromInt = WeexAppMonitor.Performance.Point.fromInt(i);
                    if (pointFromInt == null) {
                        return;
                    }
                    pointFromInt.commit(weexValue, weexValue2);
                }
            });
        } catch (Throwable th) {
            MUSLog.m78528e(th);
        }
    }

    @CalledByNative
    public static void AppMonitorCommitAvailableSuccess(final int i, final WeexValue weexValue) {
        try {
            MUSThreadUtil.postAsyncThread(new RunnableEx() { // from class: com.taobao.android.weex.bridge.WeexPlatformUserTrackBridge.2
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() throws Exception {
                    WeexAppMonitor.Avail.Point pointFromInt = WeexAppMonitor.Avail.Point.fromInt(i);
                    if (pointFromInt == null) {
                        return;
                    }
                    pointFromInt.commitSuccess(weexValue);
                }
            });
        } catch (Throwable th) {
            MUSLog.m78528e(th);
        }
    }

    @CalledByNative
    public static void AppMonitorCommitAvailableFail(final int i, final WeexValue weexValue, final String str, final String str2) {
        try {
            MUSThreadUtil.postAsyncThread(new RunnableEx() { // from class: com.taobao.android.weex.bridge.WeexPlatformUserTrackBridge.3
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() throws Exception {
                    WeexAppMonitor.Avail.Point pointFromInt = WeexAppMonitor.Avail.Point.fromInt(i);
                    if (pointFromInt == null) {
                        return;
                    }
                    pointFromInt.commitFail(weexValue, str, str2);
                }
            });
        } catch (Throwable th) {
            MUSLog.m78528e(th);
        }
    }
}
