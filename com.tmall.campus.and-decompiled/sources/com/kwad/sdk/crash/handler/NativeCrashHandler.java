package com.kwad.sdk.crash.handler;

import android.os.Build;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Process;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.C15262b;
import com.kwad.sdk.crash.C15267e;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.model.message.NativeExceptionMessage;
import com.kwad.sdk.crash.report.AbstractC15304c;
import com.kwad.sdk.crash.report.C15308g;
import com.kwad.sdk.crash.report.InterfaceC15306e;
import com.kwad.sdk.crash.utils.C15325g;
import java.io.File;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class NativeCrashHandler extends AbstractC15282b {
    private static final String NATIVE_CRASH_HAPPENED_BEGIN = "------ Native Crash Happened Begin ------\n";
    private static final String TAG = "NativeCrashHandler";
    private static ExceptionMessage mMessage = new NativeExceptionMessage();
    private File mMessageFile;

    public static native void doCrash();

    public static native void doFakeCrash();

    public static native void doMemoryCorruption();

    public static native void doNativeFdOverLimitCrash();

    public static native void install(@NonNull String str, @NonNull String str2, int i);

    @Override // com.kwad.sdk.crash.handler.AbstractC15282b
    public final int getCrashType() {
        return 4;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.crash.handler.NativeCrashHandler$a */
    public static class C15280a {
        private static final NativeCrashHandler bey = new NativeCrashHandler();
    }

    public static NativeCrashHandler getInstance() {
        return C15280a.bey;
    }

    private NativeCrashHandler() {
    }

    public final void init(@NonNull File file, boolean z, @NonNull final String str, AbstractC15304c abstractC15304c) {
        super.init(file, null, abstractC15304c);
        if (C15262b.m69597PO()) {
            this.mLogDir = file;
            if (!file.exists()) {
                this.mLogDir.mkdirs();
            }
            this.mDumpDir = new File(file, AbstractC15282b.FILE_NAME_BASE + "-native-0");
            this.mLogcatFile = new File(this.mDumpDir, "logcat");
            this.mMessageFile = new File(this.mDumpDir, "message");
            this.mJavaTraceFile = new File(this.mDumpDir, "all_java_backtrace");
            this.mMemoryInfoFile = new File(this.mDumpDir, "meminfo");
            try {
                Looper.getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.kwad.sdk.crash.handler.NativeCrashHandler.1
                    @Override // android.os.MessageQueue.IdleHandler
                    public final boolean queueIdle() {
                        C14994c.m68247d(NativeCrashHandler.TAG, "native install in idle" + NativeCrashHandler.this.mDumpDir.getPath());
                        NativeCrashHandler.install(NativeCrashHandler.this.mDumpDir.getPath(), str, Build.VERSION.SDK_INT);
                        return false;
                    }
                });
            } catch (Throwable unused) {
                getUploader();
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.crash.handler.NativeCrashHandler$2 */
    public class RunnableC152792 implements Runnable {
        final /* synthetic */ String bew;

        public RunnableC152792(String str) {
            this.bew = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C14994c.m68249e(NativeCrashHandler.TAG, "native install in main:" + NativeCrashHandler.this.mDumpDir.getPath());
            NativeCrashHandler.install(NativeCrashHandler.this.mDumpDir.getPath(), this.bew, Build.VERSION.SDK_INT);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0220 A[Catch: all -> 0x01f4, TRY_LEAVE, TryCatch #0 {all -> 0x01f4, blocks: (B:48:0x01c9, B:51:0x01f6, B:53:0x0220), top: B:76:0x01c9, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    @Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void onCallFromNative(long j) {
        C14994c.m68249e(TAG, "onCallFromNative");
        AbstractC15282b.isExceptionHappened.set(true);
        AbstractC15282b.sCrashingPid = String.valueOf(Process.myPid());
        File file = getInstance().mLogDir;
        File file2 = getInstance().mLogcatFile;
        File file3 = getInstance().mMessageFile;
        File file4 = getInstance().mJavaTraceFile;
        File file5 = getInstance().mMemoryInfoFile;
        InterfaceC15306e uploader = getInstance().getUploader();
        try {
            if (!file.exists() && !file.mkdirs()) {
                StringBuilder sb = new StringBuilder();
                ExceptionMessage exceptionMessage = mMessage;
                sb.append(exceptionMessage.mErrorMessage);
                sb.append("create ");
                sb.append(file.getPath());
                sb.append(" failed!\n");
                exceptionMessage.mErrorMessage = sb.toString();
                if (uploader != null) {
                    mMessage.toJson();
                }
            }
            if (!getInstance().mDumpDir.exists() && !getInstance().mDumpDir.mkdirs()) {
                StringBuilder sb2 = new StringBuilder();
                ExceptionMessage exceptionMessage2 = mMessage;
                sb2.append(exceptionMessage2.mErrorMessage);
                sb2.append("create ");
                sb2.append(getInstance().mDumpDir.getPath());
                sb2.append(" failed!\n");
                exceptionMessage2.mErrorMessage = sb2.toString();
                if (uploader != null) {
                    mMessage.toJson();
                }
            }
            if (file2 == null) {
                file2 = new File(getInstance().mDumpDir, "logcat");
            }
            if (file3 == null) {
                file3 = new File(getInstance().mDumpDir, "message");
            }
            if (file4 == null) {
                file4 = new File(getInstance().mDumpDir, "all_java_backtrace");
            }
            if (file5 == null) {
                file5 = new File(getInstance().mDumpDir, "meminfo");
            }
            C15325g.m69856b(null, mMessage, C15267e.m69696Qd().getContext());
            C15325g.m69837a(mMessage, getInstance().getCrashType());
            mMessage.mLogUUID = C15325g.m69863gI(getInstance().mDumpDir.getName());
            try {
                C14994c.m68249e(TAG, "onCallFromNative write message " + mMessage.toJson().toString());
                C15325g.m69844a(file3, mMessage.toJson().toString());
                C15325g.m69833H(file4);
                getInstance().backupLogFiles(file);
                C15325g.m69843a(uploader, TAG, getInstance().mDumpDir);
                getInstance().uploadRemainingExceptions();
                C15325g.m69834I(file5);
                C15325g.m69831F(file2);
                if (getInstance().mExceptionListener != null) {
                    getInstance().mExceptionListener.mo63085a(getInstance().getCrashType(), mMessage);
                }
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
                if (uploader != null) {
                    C15325g.m69868x(th);
                }
            }
        } catch (Throwable th2) {
            try {
                StringBuilder sb3 = new StringBuilder();
                ExceptionMessage exceptionMessage3 = mMessage;
                sb3.append(exceptionMessage3.mErrorMessage);
                sb3.append(th2);
                exceptionMessage3.mErrorMessage = sb3.toString();
                C14994c.m68247d("AnrAndNativeAdExceptionCollector", Log.getStackTraceString(th2));
                if (file3 != null) {
                    try {
                        C14994c.m68249e(TAG, "onCallFromNative write message " + mMessage.toJson().toString());
                        C15325g.m69844a(file3, mMessage.toJson().toString());
                        C15325g.m69833H(file4);
                        getInstance().backupLogFiles(file);
                        C15325g.m69843a(uploader, TAG, getInstance().mDumpDir);
                        getInstance().uploadRemainingExceptions();
                        C15325g.m69834I(file5);
                        C15325g.m69831F(file2);
                        if (getInstance().mExceptionListener == null) {
                            getInstance().mExceptionListener.mo63085a(getInstance().getCrashType(), mMessage);
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        C14994c.printStackTraceOnly(th3);
                        if (uploader != null) {
                            C15325g.m69868x(th3);
                            return;
                        }
                        return;
                    }
                }
                C15325g.m69833H(file4);
                getInstance().backupLogFiles(file);
                C15325g.m69843a(uploader, TAG, getInstance().mDumpDir);
                getInstance().uploadRemainingExceptions();
                C15325g.m69834I(file5);
                C15325g.m69831F(file2);
                if (getInstance().mExceptionListener == null) {
                }
            } finally {
                if (file3 != null) {
                    try {
                    } catch (Throwable th4) {
                    }
                }
            }
        }
    }

    @Override // com.kwad.sdk.crash.handler.AbstractC15282b
    public final void reportException(@NonNull File[] fileArr, @Nullable CountDownLatch countDownLatch) {
        C15308g c15308g = new C15308g();
        c15308g.m69780a(getUploader());
        for (File file : fileArr) {
            c15308g.mo69782a(file, countDownLatch);
        }
    }
}
