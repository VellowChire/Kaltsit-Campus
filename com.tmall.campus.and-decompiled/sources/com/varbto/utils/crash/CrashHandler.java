package com.varbto.utils.crash;

import android.content.Context;
import android.util.Log;
import com.varbto.internal.AbstractC23961e;
import java.io.File;
import java.lang.Thread;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes8.dex */
public class CrashHandler implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public final CrashAttributionService f75558a;

    /* JADX INFO: renamed from: b */
    public final CrashRecorder f75559b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f75560c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    public Thread.UncaughtExceptionHandler f75561d;

    public CrashHandler(Context context, CrashAttributionService crashAttributionService, CrashRecorder crashRecorder) {
        context.getApplicationContext();
        this.f75558a = crashAttributionService;
        this.f75559b = crashRecorder;
    }

    public int getCrashCountWithinDays(int i) {
        return this.f75559b.getCrashCountWithinDays(i);
    }

    public int getCrashFileCount() {
        return this.f75559b.getCrashFileCount();
    }

    public List<File> getCrashFileList() {
        return this.f75559b.getCrashFileList();
    }

    public JSONArray getCrashTimestampsWithinDays(int i) {
        return this.f75559b.getCrashTimestampsWithinDays(i);
    }

    public void install() {
        if (this.f75560c.getAndSet(true)) {
            if (AbstractC23961e.f75519a) {
                Log.d("CrashHandler", "Crash handler already installed");
            }
        } else {
            this.f75561d = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
            if (AbstractC23961e.f75519a) {
                Log.i("CrashHandler", "Crash handler installed");
            }
        }
    }

    public void markFileSent(String str, String str2) {
        this.f75559b.markFileSent(str, str2);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        try {
            if (AbstractC23961e.f75519a) {
                Log.d("CrashHandler", "Uncaught exception captured from thread: " + thread.getName());
            }
            CrashAttributionService crashAttributionService = this.f75558a;
            this.f75559b.recordCrash(crashAttributionService != null ? crashAttributionService.process(th) : null, th);
            uncaughtExceptionHandler = this.f75561d;
            if (uncaughtExceptionHandler == null) {
                throw new RuntimeException(th);
            }
        } catch (Throwable th2) {
            try {
                if (AbstractC23961e.f75519a) {
                    Log.e("CrashHandler", "Crash recording failed: " + th2.getMessage(), th2);
                }
                uncaughtExceptionHandler = this.f75561d;
                if (uncaughtExceptionHandler == null) {
                    throw new RuntimeException(th);
                }
            } catch (Throwable th3) {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f75561d;
                if (uncaughtExceptionHandler2 == null) {
                    throw new RuntimeException(th);
                }
                uncaughtExceptionHandler2.uncaughtException(thread, th);
                throw th3;
            }
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    public void uninstall() {
        if (this.f75560c.getAndSet(false)) {
            Thread.setDefaultUncaughtExceptionHandler(this.f75561d);
            if (AbstractC23961e.f75519a) {
                Log.i("CrashHandler", "Crash handler uninstalled");
            }
        }
    }

    public int getCrashCountWithinDays(String str, int i) {
        return this.f75559b.getCrashCountWithinDays(str, i);
    }

    public List<File> getCrashFileList(String str) {
        return this.f75559b.getCrashFileList(str);
    }

    public JSONArray getCrashTimestampsWithinDays(String str, int i) {
        return this.f75559b.getCrashTimestampsWithinDays(str, i);
    }

    public List<File> getCrashFileList(String str, String str2) {
        return this.f75559b.getCrashFileList(str, str2);
    }
}
