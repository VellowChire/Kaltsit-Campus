package com.kwad.sdk.crash.handler;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.C15267e;
import com.kwad.sdk.crash.InterfaceC15268f;
import com.kwad.sdk.crash.report.InterfaceC15306e;
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.utils.C15637y;
import com.kwad.sdk.utils.SystemUtil;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.kwad.sdk.crash.handler.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15282b {
    private static final int REAL_TIME_UPLOAD_THRESHOLD = 2;
    public static final String TAG = "ANR_Native_ExceptionHandler";
    public static File sBackupDir;
    protected File mDumpDir;
    protected InterfaceC15268f mExceptionListener;
    protected AtomicInteger mIndex = new AtomicInteger();
    protected File mJavaTraceFile;
    protected File mLogDir;
    protected File mLogcatFile;
    protected File mMemoryInfoFile;
    protected File mMessageFile;
    protected InterfaceC15306e mUploader;
    public static final String FILE_NAME_BASE = getBaseDir();
    public static AtomicBoolean isExceptionHappened = new AtomicBoolean(false);
    public static String sCrashingPid = "#####";

    public abstract int getCrashType();

    public abstract void reportException(@NonNull File[] fileArr, @Nullable CountDownLatch countDownLatch);

    public void init(File file, InterfaceC15268f interfaceC15268f, InterfaceC15306e interfaceC15306e) {
        this.mLogDir = file;
        if (!file.exists()) {
            this.mLogDir.mkdirs();
        }
        File file2 = this.mLogDir;
        StringBuilder sb = new StringBuilder();
        String str = FILE_NAME_BASE;
        sb.append(str);
        sb.append("-");
        sb.append(this.mIndex);
        sb.append(".dump");
        this.mDumpDir = new File(file2, sb.toString());
        this.mLogcatFile = new File(this.mLogDir, str + "-" + this.mIndex + ".log");
        this.mJavaTraceFile = new File(this.mLogDir, str + "-" + this.mIndex + ".jtrace");
        this.mMemoryInfoFile = new File(this.mLogDir, str + "-" + this.mIndex + ".minfo");
        this.mExceptionListener = interfaceC15268f;
        this.mUploader = interfaceC15306e;
    }

    public static void initBackupDir(File file) {
        sBackupDir = file;
        if (file.exists()) {
            return;
        }
        sBackupDir.mkdirs();
    }

    public InterfaceC15268f getCrashListener() {
        return this.mExceptionListener;
    }

    public final InterfaceC15306e getUploader() {
        return this.mUploader;
    }

    public void uploadRemainingExceptions() {
        File[] fileArrListFiles = this.mLogDir.listFiles(new FileFilter() { // from class: com.kwad.sdk.crash.handler.b.1
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return file.getName().endsWith(".dump");
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length <= 2) {
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(fileArrListFiles.length);
        reportException(fileArrListFiles, countDownLatch);
        try {
            countDownLatch.await(5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    public void backupLogFiles(File file) throws Throwable {
        File file2 = sBackupDir;
        if (file2 == null) {
            return;
        }
        if (!file2.exists()) {
            sBackupDir.mkdirs();
        }
        try {
            C15637y.m71477i(file.getParentFile().getParentFile(), sBackupDir);
        } catch (IOException e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    private static String getBaseDir() {
        try {
            Context context = C15267e.m69696Qd().getContext();
            if (context == null) {
                C14994c.m68249e(TAG, "getBaseDir() but getInstance().getContext() is null");
                context = C15547ab.m70789HD();
            }
            if (context != null) {
                String processName = SystemUtil.getProcessName(context);
                if (TextUtils.isEmpty(processName) || SystemUtil.isInMainProcess(context)) {
                    processName = "main";
                } else if (processName != null) {
                    if (processName.startsWith(context.getPackageName() + SymbolExpUtil.SYMBOL_COLON)) {
                        processName = processName.substring(context.getPackageName().length() + 1);
                    }
                }
                return processName + "-" + Process.myPid() + "-" + UUID.randomUUID().toString();
            }
            C14994c.m68249e(TAG, "getBaseDir() but context is null");
            return UUID.randomUUID().toString();
        } catch (Throwable th) {
            C14994c.m68243W(TAG, Log.getStackTraceString(th));
            return UUID.randomUUID().toString();
        }
    }
}
