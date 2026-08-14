package com.taobao.android.weex_framework.util;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import android.widget.Toast;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.jni.MUSCommonNativeBridge;
import java.io.File;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexTracing {
    private static final String START_TRACING_ACTION = "com.taobao.android.weex2.tracing.start";
    private static final String STOP_TRACING_ACTION = "com.taobao.android.weex2.tracing.stop";
    private static final String STOP_TRACING_PERMISSION = "com.taobao.android.weex2.tracing.permission";
    private static boolean sReleaseTracing = initSwitch();

    public static void asyncBegin(String str, long j) {
    }

    public static void asyncBegin(String str, long j, String str2, String str3) {
    }

    public static void asyncEnd(String str, long j) {
    }

    public static void asyncEnd(String str, long j, String str2, String str3) {
    }

    public static void begin(String str) {
    }

    public static void begin(String str, String str2, String str3) {
    }

    public static void begin(String str, String str2, String str3, String str4, String str5) {
    }

    public static void end(String str) {
    }

    public static void flowBegin(String str, long j) {
    }

    public static void flowEnd(String str, long j) {
    }

    public static void flowStep(String str, long j) {
    }

    public static boolean hasPermission(Application application, String str) {
        return false;
    }

    public static void instant(String str, String str2, String str3) {
    }

    public static void registerBroadcastReceiver(Application application) {
    }

    public static long tracingID() {
        return 0L;
    }

    private static boolean initSwitch() {
        try {
            return new File("/data/local/tmp/.trace_weex2").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    @SuppressLint({"UnclosedTrace"})
    public static void releaseTraceBegin(String str) {
        if (sReleaseTracing) {
            Trace.beginSection(str);
        }
    }

    @SuppressLint({"UnclosedTrace"})
    public static void releaseTraceBegin(String str, String str2) {
        if (sReleaseTracing) {
            Trace.beginSection(str + SymbolExpUtil.SYMBOL_COLON + str2);
        }
    }

    @SuppressLint({"UnclosedTrace"})
    public static void releaseTraceBegin(String str, String str2, String str3) {
        if (sReleaseTracing) {
            Trace.beginSection(str + SymbolExpUtil.SYMBOL_COLON + str2 + SymbolExpUtil.SYMBOL_COLON + str3);
        }
    }

    @SuppressLint({"UnclosedTrace"})
    public static void releaseTraceEnd() {
        if (sReleaseTracing) {
            Trace.endSection();
        }
    }

    @SuppressLint({"UnclosedTrace"})
    public static void sysTraceBegin(String str) {
        Trace.beginSection(str);
    }

    @SuppressLint({"UnclosedTrace"})
    public static void sysTraceEnd() {
        Trace.endSection();
    }

    /* JADX INFO: renamed from: com.taobao.android.weex_framework.util.WeexTracing$1 */
    public static class C204921 extends RunnableEx {
        final /* synthetic */ Application val$application;

        public C204921(Application application) {
            this.val$application = application;
        }

        @Override // com.taobao.android.weex_framework.util.RunnableEx
        public void safeRun() throws Exception {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(WeexTracing.START_TRACING_ACTION);
            intentFilter.addAction(WeexTracing.STOP_TRACING_ACTION);
            intentFilter.addAction(WeexTracing.STOP_TRACING_PERMISSION);
            MUSLog.m78524e("[Timeline] register android broadcast receiver");
            this.val$application.registerReceiver(new BroadcastReceiver() { // from class: com.taobao.android.weex_framework.util.WeexTracing.1.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    String action = intent.getAction();
                    MUSLog.m78524e("[Timeline] android broadcast receiver got: " + action);
                    if (WeexTracing.START_TRACING_ACTION.equals(action)) {
                        MUSCommonNativeBridge.nativeWx_Trace_startRecord();
                        return;
                    }
                    if (WeexTracing.STOP_TRACING_ACTION.equals(action)) {
                        MUSCommonNativeBridge.nativeWx_Trace_stopRecord();
                        return;
                    }
                    if (WeexTracing.STOP_TRACING_PERMISSION.equals(action)) {
                        MUSLog.makeToast("Weex Timeline请求文件权限中, 授予后请重启App");
                        Intent intent2 = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", Uri.parse("package:" + C204921.this.val$application.getPackageName()));
                        intent2.addFlags(268435456);
                        C204921.this.val$application.startActivity(intent2);
                        return;
                    }
                    Toast.makeText(C204921.this.val$application, "Not valid tracing action: " + action, 0).show();
                }
            }, intentFilter);
            MUSThreadUtil.postMainThread(new RunnableEx() { // from class: com.taobao.android.weex_framework.util.WeexTracing.1.2
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() throws Exception {
                    if (Build.VERSION.SDK_INT < 30 || MUSEnvironment.isDebuggable() || WeexTracing.hasPermission(C204921.this.val$application, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                        return;
                    }
                    MUSLog.makeToast("Weex Timeline 在高版本Android需要 MANAGE_EXTERNAL_STORAGE权限, 请参考最新./test.sh profiling_android的提示");
                }
            });
        }
    }
}
