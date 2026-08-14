package com.didi.drouter.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class RouterLogger {
    public static boolean enable = false;
    public final String tag;
    public static ILogPrinter printer = new InnerLogPrinter();
    public static final RouterLogger coreLogger = new RouterLogger("DRouterCore");

    public interface ILogPrinter {
        /* JADX INFO: renamed from: d */
        void mo55699d(String TAG, String content);

        /* JADX INFO: renamed from: e */
        void mo55700e(String TAG, String content);

        /* JADX INFO: renamed from: w */
        void mo55701w(String TAG, String content);
    }

    public RouterLogger(String tag) {
        this.tag = tag;
    }

    public static RouterLogger getCoreLogger() {
        return coreLogger;
    }

    /* JADX INFO: renamed from: d */
    public void m55696d(String content, Object... args) {
        if (content == null || !isPrint()) {
            return;
        }
        printer.mo55699d(this.tag, format(content, args));
    }

    /* JADX INFO: renamed from: w */
    public void m55698w(String content, Object... args) {
        if (content == null || !isPrint()) {
            return;
        }
        printer.mo55701w(this.tag, format(content, args));
    }

    /* JADX INFO: renamed from: e */
    public void m55697e(String content, Object... args) {
        if (content == null || !isPrint()) {
            return;
        }
        printer.mo55700e(this.tag, format(content, args));
    }

    public static String format(String s, Object... args) {
        if (args == null) {
            return s;
        }
        for (int i = 0; i < args.length; i++) {
            Object obj = args[i];
            if (obj instanceof Throwable) {
                args[i] = Log.getStackTraceString((Throwable) obj);
            }
        }
        return String.format(s, args);
    }

    public static boolean isPrint() {
        return (SystemUtil.isDebug || enable) && printer != null;
    }

    public static class InnerLogPrinter implements ILogPrinter {
        public InnerLogPrinter() {
        }

        @Override // com.didi.drouter.utils.RouterLogger.ILogPrinter
        /* JADX INFO: renamed from: d */
        public void mo55699d(String tag, String content) {
            Log.d(tag, content);
        }

        @Override // com.didi.drouter.utils.RouterLogger.ILogPrinter
        /* JADX INFO: renamed from: w */
        public void mo55701w(String tag, String content) {
            Log.w(tag, content);
        }

        @Override // com.didi.drouter.utils.RouterLogger.ILogPrinter
        /* JADX INFO: renamed from: e */
        public void mo55700e(String tag, String content) {
            Log.e(tag, content);
        }
    }
}
