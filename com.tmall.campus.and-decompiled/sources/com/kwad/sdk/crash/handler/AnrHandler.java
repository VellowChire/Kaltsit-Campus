package com.kwad.sdk.crash.handler;

import android.app.ActivityManager;
import android.os.Build;
import android.os.FileObserver;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Process;
import android.util.Log;
import android.util.Printer;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.C15262b;
import com.kwad.sdk.crash.C15267e;
import com.kwad.sdk.crash.InterfaceC15268f;
import com.kwad.sdk.crash.model.message.AnrExceptionMessage;
import com.kwad.sdk.crash.model.message.AnrReason;
import com.kwad.sdk.crash.report.C15303b;
import com.kwad.sdk.crash.report.InterfaceC15306e;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.crash.utils.C15325g;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.C15637y;
import com.kwad.sdk.utils.SystemUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class AnrHandler extends AbstractC15282b {
    private static final String ANR_HAPPENED_BEGIN = "------ ANR Happened Begin ------\n";
    private static final String DEFAULT_TRACE_ROOT = "/data/anr/";
    private static final long GET_REASON_INTERVAL = 500;
    private static final long PARSE_TRACE_INTERVAL = 10000;
    private static final String TAG = "AnrHandler";
    private static final long TRY_TIMES = 20;
    private static long sLastTime;
    private FileObserver mTraceFileObserver;
    private static final int MY_PID = Process.myPid();
    private static final Pattern PID_PATTERN = Pattern.compile("-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}");
    private static final boolean DUMP_FROM_SIG_QUIT = SystemUtil.m70678ge(21);

    public static native boolean getStackTraceCrashOccured();

    public static native void install(String str, int i);

    public static native void notifyJavaDumpDone();

    @Keep
    public static void onCallFromNative(int i) {
    }

    @Override // com.kwad.sdk.crash.handler.AbstractC15282b
    public final int getCrashType() {
        return 3;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.crash.handler.AnrHandler$a */
    public static class C15277a {
        private static final AnrHandler bet = new AnrHandler();
    }

    private AnrHandler() {
    }

    public static AnrHandler getInstance() {
        return C15277a.bet;
    }

    @Override // com.kwad.sdk.crash.handler.AbstractC15282b
    public final void init(File file, InterfaceC15268f interfaceC15268f, InterfaceC15306e interfaceC15306e) {
        super.init(file, interfaceC15268f, interfaceC15306e);
        if (C15262b.m69597PO()) {
            C14994c.m68247d(TAG, "ANR init ");
            this.mLogDir = file;
            if (!file.exists()) {
                this.mLogDir.mkdirs();
            }
            File file2 = this.mLogDir;
            StringBuilder sb = new StringBuilder();
            String str = AbstractC15282b.FILE_NAME_BASE;
            sb.append(str);
            sb.append("-anr");
            this.mDumpDir = new File(file2, sb.toString());
            new File(this.mLogDir, str);
            if (!DUMP_FROM_SIG_QUIT) {
                watchTraceFile();
                return;
            }
            try {
                Looper.getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.kwad.sdk.crash.handler.AnrHandler.1
                    @Override // android.os.MessageQueue.IdleHandler
                    public final boolean queueIdle() {
                        C14994c.m68249e(AnrHandler.TAG, "install in Idle");
                        AnrHandler.install(AnrHandler.this.mDumpDir.getPath(), Build.VERSION.SDK_INT);
                        return false;
                    }
                });
            } catch (Throwable unused) {
                getUploader();
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.crash.handler.AnrHandler$2 */
    public class RunnableC152722 implements Runnable {
        public RunnableC152722() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C14994c.m68249e(AnrHandler.TAG, "install in main:");
            AnrHandler.install(AnrHandler.this.mDumpDir.getPath(), Build.VERSION.SDK_INT);
        }
    }

    private void watchTraceFile() {
        C14994c.m68247d(TAG, "ANR watchTraceFile");
        FileObserver fileObserver = new FileObserver(DEFAULT_TRACE_ROOT, 8) { // from class: com.kwad.sdk.crash.handler.AnrHandler.3
            @Override // android.os.FileObserver
            public final void onEvent(int i, @Nullable String str) {
                if (str != null) {
                    AnrHandler.this.onTraceFileWritten(AnrHandler.DEFAULT_TRACE_ROOT + str);
                }
            }
        };
        this.mTraceFileObserver = fileObserver;
        try {
            fileObserver.startWatching();
        } catch (Throwable unused) {
            getInstance().getUploader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTraceFileWritten(String str) {
        C14994c.m68247d(TAG, "ANR onTraceFileWritten");
        if (parseTraceFile(str)) {
            C15621i.execute(new Runnable() { // from class: com.kwad.sdk.crash.handler.AnrHandler.4
                @Override // java.lang.Runnable
                public final void run() {
                    AnrHandler.getInstance().dumpAnr(null, AnrHandler.this.mIndex.getAndIncrement());
                }
            });
        }
    }

    private boolean parseTraceFile(String str) throws Throwable {
        int i;
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(str));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            i = -1;
                            break;
                        }
                        if (PID_PATTERN.matcher(line).matches()) {
                            i = Integer.parseInt(line.split("\\s")[2]);
                            break;
                        }
                    } catch (FileNotFoundException unused) {
                        bufferedReader = bufferedReader2;
                        getUploader();
                        C15320b.closeQuietly(bufferedReader);
                        return false;
                    } catch (IOException unused2) {
                        bufferedReader = bufferedReader2;
                        getUploader();
                        C15320b.closeQuietly(bufferedReader);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        C15320b.closeQuietly(bufferedReader);
                        throw th;
                    }
                }
                boolean z = i == MY_PID;
                C15320b.closeQuietly(bufferedReader2);
                return z;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException unused3) {
        } catch (IOException unused4) {
        }
    }

    @Keep
    public static synchronized String getMainThreadStackTrace() {
        StringBuilder sb;
        try {
            sb = new StringBuilder();
            for (StackTraceElement stackTraceElement : Looper.getMainLooper().getThread().getStackTrace()) {
                sb.append("  at ");
                sb.append(stackTraceElement);
                sb.append("\n");
            }
            sb.append("\n");
        } catch (Throwable th) {
            C14994c.m68249e(TAG, Log.getStackTraceString(th));
            return "";
        }
        return sb.toString();
    }

    @Keep
    public static boolean isRealNotResponding(final int i) {
        C14994c.m68247d(TAG, "judge isRealNotResponding");
        try {
            AbstractC15282b.isExceptionHappened.set(true);
            AbstractC15282b.sCrashingPid = String.valueOf(Process.myPid());
            C15621i.execute(new Runnable() { // from class: com.kwad.sdk.crash.handler.AnrHandler.5
                @Override // java.lang.Runnable
                public final void run() {
                    AnrHandler.getInstance().dumpAnr(null, i);
                }
            });
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    private static boolean checkErrorState() {
        try {
            C14994c.m68254i(TAG, "[checkErrorState] start");
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = ((ActivityManager) C14962b.m68046LW().getApplication().getSystemService("activity")).getProcessesInErrorState();
            if (processesInErrorState == null) {
                C14994c.m68254i(TAG, "[checkErrorState] procs == null");
                return false;
            }
            for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                if (processErrorStateInfo.uid != Process.myUid() && processErrorStateInfo.condition == 2) {
                    C14994c.m68254i(TAG, "maybe received other apps ANR signal");
                    return false;
                }
                if (processErrorStateInfo.pid == Process.myPid() && processErrorStateInfo.condition == 2) {
                    C14994c.m68254i(TAG, "error sate longMsg = " + processErrorStateInfo.longMsg);
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            C14994c.m68249e(TAG, "[checkErrorState] error : " + th.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void dumpAnr(@Nullable String str, int i) {
        boolean z;
        C14994c.m68247d(TAG, "ANR dumpAnr tracePath=" + str + " index=" + i);
        AnrExceptionMessage anrExceptionMessage = new AnrExceptionMessage();
        File file = new File(this.mDumpDir.toString() + "-" + i);
        File file2 = getInstance().mLogDir;
        try {
            if (file2.exists() || file2.mkdirs()) {
                z = true;
            } else {
                C14994c.m68247d(TAG, "ANR dumpAnr create dir failed.");
                anrExceptionMessage.mErrorMessage += "create " + file2.getPath() + " failed!\n";
                z = false;
            }
            if (!file.exists() && !file.mkdirs()) {
                C14994c.m68247d(TAG, "ANR dumpAnr create dir failed.");
                anrExceptionMessage.mErrorMessage += "create " + this.mDumpDir.getPath() + " failed!\n";
                z = false;
            }
            C15325g.m69856b(null, anrExceptionMessage, C15267e.m69696Qd().getContext());
            C15325g.m69837a(anrExceptionMessage, 3);
            File file3 = new File(file, "dump");
            if (str != null && z) {
                C15637y.m71471h(new File(str), file3);
            }
            C15325g.m69831F(new File(file, "logcat"));
            try {
                final StringBuilder sb = new StringBuilder();
                Looper.getMainLooper().dump(new Printer() { // from class: com.kwad.sdk.crash.handler.AnrHandler.6
                    @Override // android.util.Printer
                    public final void println(String str2) {
                        StringBuilder sb2 = sb;
                        sb2.append(str2);
                        sb2.append("\n");
                    }
                }, "");
                anrExceptionMessage.mMessageQueueDetail = sb.substring(0, sb.length() - 1);
            } catch (Exception e) {
                anrExceptionMessage.mErrorMessage += Log.getStackTraceString(e) + "\n";
            }
            try {
                anrExceptionMessage.mLogUUID = C15325g.m69863gI(file3.getName());
                C15325g.m69844a(new File(file, "message"), anrExceptionMessage.toJson().toString());
                getInstance().backupLogFiles(file2);
                InterfaceC15306e uploader = getInstance().getUploader();
                if (uploader != null) {
                    anrExceptionMessage.toString();
                }
                C15325g.m69843a(uploader, TAG, file3);
                C15325g.m69834I(new File(file, "meminfo"));
            } catch (Throwable unused) {
            }
            if (getInstance().mExceptionListener != null) {
                getInstance().mExceptionListener.mo63085a(getInstance().getCrashType(), anrExceptionMessage);
            }
            getInstance().uploadRemainingExceptions();
            notifyJavaDumpDone();
            getAnrReason(str, file);
        } catch (Throwable th) {
            anrExceptionMessage.mErrorMessage += th;
            C14994c.printStackTraceOnly(th);
        }
    }

    private static void getAnrReason(@Nullable String str, File file) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        C14994c.m68247d(TAG, "ANR getAnrReasonInner");
        getInstance().getUploader();
        if (str != null) {
            try {
                long jLastModified = new File(str).lastModified();
                if (Math.abs(jLastModified - sLastTime) < 10000) {
                    return;
                } else {
                    sLastTime = jLastModified;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        ActivityManager activityManager = (ActivityManager) C15267e.m69696Qd().getContext().getSystemService("activity");
        if (activityManager == null) {
            return;
        }
        ActivityManager.ProcessErrorStateInfo processErrorStateInfo = null;
        boolean z = false;
        for (int i = 0; i < TRY_TIMES; i++) {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityManager.ProcessErrorStateInfo next = it.next();
                    if (next.condition == 2) {
                        processErrorStateInfo = next;
                        break;
                    }
                }
            }
            if (Build.VERSION.SDK_INT > 33 && !z && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                Iterator<ActivityManager.RunningAppProcessInfo> it2 = runningAppProcesses.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (it2.next().pid == Process.myPid()) {
                            break;
                        }
                    } else {
                        C14994c.m68254i(TAG, "anr did happen on android14");
                        C15325g.m69846a(new File(file, "anr_happened"), (CharSequence) "anr did happen", false);
                        z = true;
                        break;
                    }
                }
            }
            if (processErrorStateInfo != null) {
                break;
            }
            Thread.sleep(500L);
        }
        if (processErrorStateInfo != null && processErrorStateInfo.pid == MY_PID) {
            AnrReason anrReason = new AnrReason();
            anrReason.mTag = processErrorStateInfo.tag;
            anrReason.mShortMsg = processErrorStateInfo.shortMsg;
            anrReason.mLongMsg = processErrorStateInfo.longMsg;
            File file2 = new File(file, "anr_reason");
            C14994c.m68254i(TAG, "anr reason: " + anrReason.toJson().toString());
            C15325g.m69844a(file2, anrReason.toJson().toString());
        }
    }

    @Override // com.kwad.sdk.crash.handler.AbstractC15282b
    public final void reportException(@NonNull File[] fileArr, @Nullable CountDownLatch countDownLatch) {
        C15303b c15303b = new C15303b();
        c15303b.m69780a(getUploader());
        for (File file : fileArr) {
            c15303b.mo69782a(file, countDownLatch);
        }
    }
}
