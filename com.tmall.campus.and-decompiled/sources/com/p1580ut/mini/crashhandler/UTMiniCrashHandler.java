package com.p1580ut.mini.crashhandler;

import android.content.Context;
import android.os.Process;
import com.alibaba.analytics.utils.Logger;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTTracker;
import com.p1580ut.mini.crashhandler.UTExceptionParser;
import com.p1580ut.mini.internal.UTOriginalCustomHitBuilder;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class UTMiniCrashHandler implements Thread.UncaughtExceptionHandler {
    private static final String TAG = "UTCrashHandler";
    private static UTMiniCrashHandler s_instance = new UTMiniCrashHandler();
    private static volatile boolean mCrashing = false;
    private Thread.UncaughtExceptionHandler mDefaultHandler = null;
    private IUTCrashCaughtListner mListener = null;
    private Context mContext = null;
    private boolean mIsTurnOff = true;

    private UTMiniCrashHandler() {
    }

    public static UTMiniCrashHandler getInstance() {
        return s_instance;
    }

    public boolean isTurnOff() {
        return this.mIsTurnOff;
    }

    public void turnOff() {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.mDefaultHandler;
        if (uncaughtExceptionHandler != null) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
            this.mDefaultHandler = null;
        }
        this.mIsTurnOff = true;
    }

    public void turnOn(Context context) {
        _initialize();
    }

    public void setCrashCaughtListener(IUTCrashCaughtListner iUTCrashCaughtListner) {
        this.mListener = iUTCrashCaughtListner;
    }

    private void _initialize() {
        if (this.mIsTurnOff) {
            this.mDefaultHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
            this.mIsTurnOff = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a2, code lost:
    
        if (r1 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a8, code lost:
    
        android.os.Process.killProcess(android.os.Process.myPid());
        java.lang.System.exit(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b8, code lost:
    
        if (r1 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0053 A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:3:0x0002, B:11:0x001a, B:13:0x001f, B:16:0x002d, B:18:0x0033, B:20:0x0037, B:22:0x003d, B:24:0x0043, B:32:0x0053, B:33:0x0058, B:35:0x008d, B:36:0x0095, B:29:0x004d, B:26:0x0047), top: B:52:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008d A[Catch: all -> 0x002a, TryCatch #0 {all -> 0x002a, blocks: (B:3:0x0002, B:11:0x001a, B:13:0x001f, B:16:0x002d, B:18:0x0033, B:20:0x0037, B:22:0x003d, B:24:0x0043, B:32:0x0053, B:33:0x0058, B:35:0x008d, B:36:0x0095, B:29:0x004d, B:26:0x0047), top: B:52:0x0002, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #0 {all -> 0x002a, blocks: (B:3:0x0002, B:11:0x001a, B:13:0x001f, B:16:0x002d, B:18:0x0033, B:20:0x0037, B:22:0x003d, B:24:0x0043, B:32:0x0053, B:33:0x0058, B:35:0x008d, B:36:0x0095, B:29:0x004d, B:26:0x0047), top: B:52:0x0002, inners: #2 }] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        Map<String, String> mapOnCrashCaught;
        UTTracker defaultTracker;
        try {
            if (!mCrashing) {
                mCrashing = true;
                if (th != null) {
                    Logger.m1868e("Caught Exception By UTCrashHandler.Please see log as follows!", new Object[0]);
                    th.printStackTrace();
                }
                UTExceptionParser.UTExceptionItem uTExceptionItem = UTExceptionParser.parse(th);
                if (uTExceptionItem != null && uTExceptionItem.mCrashDetail != null && uTExceptionItem.getExpName() != null && uTExceptionItem.getMd5() != null) {
                    IUTCrashCaughtListner iUTCrashCaughtListner = this.mListener;
                    if (iUTCrashCaughtListner != null) {
                        try {
                            mapOnCrashCaught = iUTCrashCaughtListner.onCrashCaught(thread, th);
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            mapOnCrashCaught = null;
                        }
                        if (mapOnCrashCaught == null) {
                            mapOnCrashCaught = new HashMap<>();
                        }
                        Map<String, String> map = mapOnCrashCaught;
                        map.put("StackTrace", uTExceptionItem.getCrashDetail());
                        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder("UT", 1, uTExceptionItem.getMd5(), uTExceptionItem.getExpName(), null, map);
                        uTOriginalCustomHitBuilder.setProperty("_priority", "5");
                        uTOriginalCustomHitBuilder.setProperty("_sls", BQCCameraParam.VALUE_YES);
                        defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
                        if (defaultTracker == null) {
                            defaultTracker.send(uTOriginalCustomHitBuilder.build());
                        } else {
                            Logger.m1868e("Record crash stacktrace error", "Fatal Error,must call setRequestAuthentication method first.");
                        }
                    }
                    mapOnCrashCaught = null;
                    if (mapOnCrashCaught == null) {
                    }
                    Map<String, String> map2 = mapOnCrashCaught;
                    map2.put("StackTrace", uTExceptionItem.getCrashDetail());
                    UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder2 = new UTOriginalCustomHitBuilder("UT", 1, uTExceptionItem.getMd5(), uTExceptionItem.getExpName(), null, map2);
                    uTOriginalCustomHitBuilder2.setProperty("_priority", "5");
                    uTOriginalCustomHitBuilder2.setProperty("_sls", BQCCameraParam.VALUE_YES);
                    defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
                    if (defaultTracker == null) {
                    }
                }
                uncaughtExceptionHandler = this.mDefaultHandler;
            } else {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.mDefaultHandler;
                if (uncaughtExceptionHandler2 != null) {
                    uncaughtExceptionHandler2.uncaughtException(thread, th);
                    return;
                } else {
                    Process.killProcess(Process.myPid());
                    System.exit(10);
                    return;
                }
            }
        } catch (Throwable th3) {
            try {
                th3.printStackTrace();
                uncaughtExceptionHandler = this.mDefaultHandler;
            } catch (Throwable th4) {
                if (this.mDefaultHandler != null) {
                    this.mDefaultHandler.uncaughtException(thread, th);
                } else {
                    Process.killProcess(Process.myPid());
                    System.exit(10);
                }
                throw th4;
            }
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
