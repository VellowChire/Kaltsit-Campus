package com.varbto.utils.anr;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import com.varbto.internal.AbstractC23961e;
import com.varbto.internal.C23964h;
import com.varbto.internal.InterfaceC23965i;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes8.dex */
public class AnrHandler {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23965i f75523a;

    /* JADX INFO: renamed from: b */
    public final AnrRecorder f75524b;

    /* JADX INFO: renamed from: c */
    public final Context f75525c;

    /* JADX INFO: renamed from: f */
    public ScheduledFuture f75528f;

    /* JADX INFO: renamed from: g */
    public StackTraceElement[] f75529g;

    /* JADX INFO: renamed from: h */
    public boolean f75530h;

    /* JADX INFO: renamed from: j */
    public final long f75532j;

    /* JADX INFO: renamed from: k */
    public final boolean f75533k;

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f75531i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l */
    public final Runnable f75534l = new Runnable() { // from class: com.varbto.utils.anr.AnrHandler$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.m83334a();
        }
    };

    /* JADX INFO: renamed from: d */
    public final int f75526d = Process.myUid();

    /* JADX INFO: renamed from: e */
    public final ScheduledExecutorService f75527e = Executors.newSingleThreadScheduledExecutor();

    public AnrHandler(Context context, InterfaceC23965i interfaceC23965i, AnrRecorder anrRecorder, long j, boolean z) {
        this.f75525c = context.getApplicationContext();
        this.f75523a = interfaceC23965i;
        this.f75524b = anrRecorder;
        this.f75532j = j;
        this.f75533k = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m83334a() {
        ActivityManager.ProcessErrorStateInfo next;
        try {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = ((ActivityManager) this.f75525c.getSystemService("activity")).getProcessesInErrorState();
            if (processesInErrorState != null) {
                Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (next.uid == this.f75526d) {
                        break;
                    }
                }
            }
            next = null;
            if (next == null || next.condition != 2) {
                this.f75530h = false;
            } else {
                m83335a(next);
            }
        } catch (Exception e) {
            if (AbstractC23961e.f75519a) {
                Log.w("AnrHandler", "ANR detection exception", e);
            }
        }
    }

    public int getAnrCountWithinDays(int i) {
        return this.f75524b.getAnrCountWithinDays(i);
    }

    public int getAnrFileCount() {
        return this.f75524b.getAnrFileCount();
    }

    public List<File> getAnrFileList() {
        return this.f75524b.getAnrFileList();
    }

    public JSONArray getAnrTimestampsWithinDays(int i) {
        return this.f75524b.getAnrTimestampsWithinDays(i);
    }

    public void markFileSent(String str, String str2) {
        this.f75524b.markFileSent(str, str2);
    }

    public void startMonitoring() {
        if (this.f75531i.getAndSet(true)) {
            if (AbstractC23961e.f75519a) {
                Log.d("AnrHandler", "ANR monitoring is already started");
            }
        } else {
            if (AbstractC23961e.f75519a) {
                Log.i("AnrHandler", "Starting ANR monitoring system");
            }
            ScheduledExecutorService scheduledExecutorService = this.f75527e;
            Runnable runnable = this.f75534l;
            long j = this.f75532j;
            this.f75528f = scheduledExecutorService.scheduleWithFixedDelay(runnable, 0L, j < 5000 ? 5000L : j, TimeUnit.MILLISECONDS);
        }
    }

    public void stopMonitoring() {
        ScheduledFuture scheduledFuture = this.f75528f;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f75528f = null;
        }
        this.f75531i.set(false);
        if (AbstractC23961e.f75519a) {
            Log.i("AnrHandler", "ANR monitoring stopped");
        }
    }

    public List<File> getAnrFileList(String str) {
        return this.f75524b.getAnrFileList(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m83335a(ActivityManager.ProcessErrorStateInfo processErrorStateInfo) {
        String str;
        if (AbstractC23961e.f75519a) {
            Log.d("AnrHandler", "Starting to handle detected ANR event");
        }
        if (AbstractC23961e.f75519a) {
            Log.d("AnrHandler", "Stack trace saving configuration: ".concat(this.f75533k ? "Enabled" : "Disabled"));
        }
        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
        if (AbstractC23961e.f75519a) {
            Log.d("AnrHandler", "Main thread stack trace obtained, depth: " + stackTrace.length);
        }
        if (Arrays.equals(stackTrace, this.f75529g)) {
            if (AbstractC23961e.f75519a) {
                Log.w("AnrHandler", "Current stack trace is same as last recorded, skipping duplicate processing");
                return;
            }
            return;
        }
        if (AbstractC23961e.f75519a) {
            Log.d("AnrHandler", "Processing stack trace through error attribution service...");
        }
        ((C23964h) this.f75523a).getClass();
        String str2 = "ANR-" + System.currentTimeMillis();
        int length = stackTrace.length;
        int i = 0;
        while (true) {
            if (i < length) {
                StackTraceElement stackTraceElement = stackTrace[i];
                if (stackTraceElement.getClassName().contains("Network")) {
                    str = "NETWORK_ANR";
                    break;
                } else {
                    if (stackTraceElement.getClassName().contains("Database")) {
                        str = "DB_ANR";
                        break;
                    }
                    i++;
                }
            } else {
                str = "UNKNOWN_ANR";
                break;
            }
        }
        HashMap map = new HashMap();
        map.put("thread", "main");
        map.put("process", Process.myUid() + "");
        ProcessedError processedError = new ProcessedError(str2, str, map);
        this.f75529g = (StackTraceElement[]) Arrays.copyOf(stackTrace, stackTrace.length);
        if (AbstractC23961e.f75519a) {
            Log.d("AnrHandler", "Last stack trace information updated");
        }
        if (this.f75530h) {
            if (AbstractC23961e.f75519a) {
                Log.w("AnrHandler", "This ANR has already been reported, skipping duplicate recording");
                return;
            }
            return;
        }
        this.f75530h = true;
        if (AbstractC23961e.f75519a) {
            Log.i("AnrHandler", "Starting to record ANR information: " + processErrorStateInfo.shortMsg);
        }
        this.f75524b.recordAnr(processedError, processErrorStateInfo.shortMsg, stackTrace);
        int anrFileCount = this.f75524b.getAnrFileCount();
        if (AbstractC23961e.f75519a) {
            Log.i("AnrHandler", "Current ANR report file count: " + anrFileCount);
        }
        if (anrFileCount > 0) {
            List<File> anrFileList = this.f75524b.getAnrFileList();
            if (AbstractC23961e.f75519a) {
                Log.i("AnrHandler", "Latest ANR file: " + anrFileList.get(0).getName());
            }
        }
    }
}
