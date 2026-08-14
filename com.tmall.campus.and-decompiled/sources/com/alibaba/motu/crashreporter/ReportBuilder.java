package com.alibaba.motu.crashreporter;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.alibaba.motu.crashreporter.CatcherManager;
import com.alibaba.motu.tbrest.utils.AppUtils;
import com.alibaba.motu.tbrest.utils.StringUtils;
import com.alibaba.p035ha.bizerrorreporter.BizErrorBuilder;
import com.p1574uc.crashsdk.export.LogType;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.session.SessionManager;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class ReportBuilder {
    public Configuration mConfiguration;
    public Context mContext;
    public ReporterContext mReporterContext;
    public StorageManager mStorageManager;

    public ReportBuilder(Context context, ReporterContext reporterContext, Configuration configuration, StorageManager storageManager) {
        this.mContext = context;
        this.mReporterContext = reporterContext;
        this.mConfiguration = configuration;
        this.mStorageManager = storageManager;
    }

    public CrashReport buildUncaughtExceptionReport(Throwable th, Thread thread, Map<String, Object> map) {
        String str;
        clearCrashRepoterFile();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!"true".equals(map.get("REPORT_IGNORE"))) {
            str = AtomString.ATOM_catch;
        } else {
            str = "ignore";
        }
        String strBuildReportName = CrashReport.buildReportName(this.mReporterContext.getPropertyAndSet("UTDID"), this.mReporterContext.getProperty("APP_KEY"), this.mReporterContext.getProperty("APP_VERSION"), jCurrentTimeMillis, str, LogType.JAVA_TYPE);
        File processTombstoneFile = this.mStorageManager.getProcessTombstoneFile(strBuildReportName);
        new UncaughtExceptionReportPrintWrite(this.mContext, this.mReporterContext, this.mConfiguration, strBuildReportName, jCurrentTimeMillis, processTombstoneFile, th, thread, map).print();
        return CrashReport.buildCrashReport(this.mContext, processTombstoneFile, this.mReporterContext, true);
    }

    public CrashReport buildNativeExceptionReport(File file, Map<String, String> map) {
        clearCrashRepoterFile();
        File processTombstoneFile = this.mStorageManager.getProcessTombstoneFile(CrashReport.buildReportName(this.mReporterContext.getPropertyAndSet("UTDID"), this.mReporterContext.getProperty("APP_KEY"), this.mReporterContext.getProperty("APP_VERSION"), System.currentTimeMillis(), "scan", "native"));
        file.renameTo(processTombstoneFile);
        return CrashReport.buildCrashReport(this.mContext, processTombstoneFile, this.mReporterContext, false);
    }

    public CrashReport buildANRReport(CatcherManager.ANRCatcher.TracesFinder tracesFinder, Map<String, String> map) {
        clearCrashRepoterFile();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strBuildReportName = CrashReport.buildReportName(this.mReporterContext.getPropertyAndSet("UTDID"), this.mReporterContext.getProperty("APP_KEY"), this.mReporterContext.getProperty("APP_VERSION"), jCurrentTimeMillis, "scan", LogType.ANR_TYPE);
        File processTombstoneFile = this.mStorageManager.getProcessTombstoneFile(strBuildReportName);
        new ANRReportPrintWrite(this.mContext, this.mReporterContext, this.mConfiguration, strBuildReportName, jCurrentTimeMillis, processTombstoneFile, tracesFinder).print();
        return CrashReport.buildCrashReport(this.mContext, processTombstoneFile, this.mReporterContext, false);
    }

    public CrashReport buildSigQuitANRReport(CatcherManager.ANRCatcher.TracesFinder tracesFinder) {
        clearCrashRepoterFile();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strBuildReportName = CrashReport.buildReportName(this.mReporterContext.getPropertyAndSet("UTDID"), this.mReporterContext.getProperty("APP_KEY"), this.mReporterContext.getProperty("APP_VERSION"), jCurrentTimeMillis, "scan", LogType.ANR_TYPE);
        File processTombstoneFile = this.mStorageManager.getProcessTombstoneFile(strBuildReportName);
        ANRReportPrintWrite aNRReportPrintWrite = new ANRReportPrintWrite(this.mContext, this.mReporterContext, this.mConfiguration, strBuildReportName, jCurrentTimeMillis, processTombstoneFile, tracesFinder);
        aNRReportPrintWrite.needBanner = false;
        aNRReportPrintWrite.print();
        return CrashReport.buildCrashReport(this.mContext, processTombstoneFile, this.mReporterContext, false);
    }

    public CrashReport[] listProcessCrashReport() {
        File[] fileArrListProcessCrashReportFile = listProcessCrashReportFile();
        if (fileArrListProcessCrashReportFile == null || fileArrListProcessCrashReportFile.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListProcessCrashReportFile) {
            arrayList.add(CrashReport.buildCrashReport(this.mContext, file, this.mReporterContext, false));
        }
        return (CrashReport[]) arrayList.toArray(new CrashReport[0]);
    }

    public final File[] listProcessCrashReportFile() {
        return this.mStorageManager.listProcessTombstoneFiles(new FileFilter() { // from class: com.alibaba.motu.crashreporter.ReportBuilder.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file.getName().endsWith("java.log") || file.getName().endsWith("native.log") || file.getName().endsWith("anr.log");
            }
        });
    }

    public void clearCrashRepoterFile() {
        try {
            File[] fileArrListProcessCrashReportFile = listProcessCrashReportFile();
            if (fileArrListProcessCrashReportFile == null || fileArrListProcessCrashReportFile.length <= 20) {
                return;
            }
            List<File> listAsList = Arrays.asList(fileArrListProcessCrashReportFile);
            Collections.sort(listAsList, new Comparator<File>() { // from class: com.alibaba.motu.crashreporter.ReportBuilder.2
                @Override // java.util.Comparator
                public int compare(File file, File file2) {
                    if (file.lastModified() > file2.lastModified()) {
                        return -1;
                    }
                    return file.lastModified() == file2.lastModified() ? 0 : 1;
                }
            });
            for (File file : listAsList) {
            }
        } catch (Exception e) {
            LogUtil.m1941e("clear crashReport file", e);
        }
    }

    public abstract class ReportPrintWrite {
        public Configuration mConfiguration;
        public Context mContext;
        public Map<String, Object> mExtraInfo;
        public long mFull;
        public long mLimit;
        public OutputStream mOutputStream;
        public long mReject;
        public String mReportName;
        public String mReportType;
        public ReporterContext mReporterContext;
        public long mTimestamp;
        public long mWrite;
        public boolean needBanner = true;

        public abstract void printContent();

        public ReportPrintWrite() {
        }

        public void print() {
            if (this.needBanner) {
                printBanner();
            }
            printContent();
            printDone();
        }

        public void write(String str) {
            byte[] bytes = new byte[0];
            try {
                bytes = str.getBytes("UTF-8");
            } catch (Exception e) {
                LogUtil.m1941e("write.", e);
            }
            this.mFull += (long) bytes.length;
            try {
                LogUtil.m1942i(str);
            } catch (Exception unused) {
            }
            try {
                this.mOutputStream.write(str.getBytes("UTF-8"));
                this.mWrite += (long) bytes.length;
                this.mOutputStream.flush();
            } catch (Exception e2) {
                LogUtil.m1941e("write.", e2);
            }
        }

        public void printDone() {
            write(String.format("Full: %d bytes, write: %d bytes, limit: %d bytes, reject: %d bytes.\n", Long.valueOf(this.mFull), Long.valueOf(this.mWrite), Long.valueOf(this.mLimit), Long.valueOf(this.mReject)));
            write(String.format("log end: %s\n", AppUtils.getGMT8Time(System.currentTimeMillis())));
        }

        public void printEnd() {
            write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
        }

        public void printBanner() {
            write("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n");
            write(String.format("Basic Information: 'pid: %d/tid: %d/logver: 2/time: %s/cpu: %s/cpu hardware: %s'\n", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()), Long.valueOf(this.mTimestamp), Build.CPU_ABI, Build.HARDWARE));
            write(String.format("Mobile Information: 'model: %s/version: %s/sdk: %d'\n", Build.MODEL, Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT)));
            write(String.format("Build fingerprint: '" + Build.FINGERPRINT + "'\n", new Object[0]));
            write(String.format("Runtime Information: 'start: %s/maxheap: %s'\n", this.mReporterContext.getProperty("STARTUP_TIME"), Long.valueOf(Runtime.getRuntime().maxMemory())));
            write(String.format("Application Information: 'version: %s/subversion: %s/buildseq: %s'\n", this.mReporterContext.getProperty("APP_VERSION"), this.mReporterContext.getProperty("APP_SUBVERSION"), this.mReporterContext.getProperty("APP_BUILD")));
            write(String.format("%s Information: 'version: %s/nativeseq: %s/javaseq: %s/target: %s'\n", "CrashSDK", "1.0.0.0", BizErrorBuilder._NATIVE_VERSION, "", BizErrorBuilder._TARGET));
            write("Report Name: " + this.mReportName + "\n");
            write("UUID: " + UUID.randomUUID().toString().toLowerCase() + "\n");
            write("Log Type: " + this.mReportType + "\n");
            printEnd();
        }

        public void printStatus() {
            try {
                write("meminfo:\n");
                write(StringUtils.defaultString(AppUtils.getMeminfo(), "") + "\n");
                printEnd();
            } catch (Exception e) {
                LogUtil.m1941e("write meminfo.", e);
            }
            try {
                write("status:\n");
                write(StringUtils.defaultString(AppUtils.getMyStatus(), "") + "\n");
                printEnd();
            } catch (Exception e2) {
                LogUtil.m1941e("write status.", e2);
            }
            try {
                write("virtual machine:\nMaxMemory: " + Runtime.getRuntime().maxMemory() + " TotalMemory: " + Runtime.getRuntime().totalMemory() + " FreeMemory: " + Runtime.getRuntime().freeMemory() + "\n");
            } catch (Exception e3) {
                LogUtil.m1941e("write virtual machine info.", e3);
            }
            printEnd();
        }

        public void printStorageinfo() {
            write("storageinfo:\n");
            write(AppUtils.dumpStorage(this.mContext));
            printEnd();
        }

        public void printApplictionMeminfo() {
            write("appliction meminfo:\n");
            write(AppUtils.dumpMeminfo(this.mContext));
            printEnd();
        }

        public void printFileDescriptor() {
            int i = this.mConfiguration.getInt("Configuration.fileDescriptorLimit", 900);
            File[] fileArrListFiles = null;
            try {
                fileArrListFiles = new File("/proc/self/fd").listFiles();
                if (fileArrListFiles != null) {
                    write(String.format("opened file count: %d, write limit: %d.\n", Integer.valueOf(fileArrListFiles.length), Integer.valueOf(i)));
                } else {
                    write("[DEBUG] listFiles failed!\n");
                }
            } catch (Exception e) {
                LogUtil.m1941e("print file descriptor.", e);
            }
            if (fileArrListFiles != null) {
                try {
                    if (fileArrListFiles.length >= i) {
                        write("opened files:\n");
                        StringBuilder sb = new StringBuilder();
                        try {
                            for (File file : fileArrListFiles) {
                                sb.append(file.getName());
                                sb.append(" -> ");
                                sb.append(file.getCanonicalPath());
                                sb.append("\n");
                            }
                        } catch (Exception e2) {
                            LogUtil.m1941e("print file descriptor.", e2);
                        }
                        write(sb.toString());
                    }
                } catch (Exception e3) {
                    LogUtil.m1941e("print file descriptor.", e3);
                }
            }
            printEnd();
        }

        public void printLogcat() throws Throwable {
            int i = this.mConfiguration.getInt("Configuration.mainLogLineLimit", 2000);
            int i2 = this.mConfiguration.getInt("Configuration.eventsLogLineLimit", 200);
            printLogcat(null, i);
            printLogcat("events", i2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r2v6, types: [java.io.BufferedReader, java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r5v18 */
        /* JADX WARN: Type inference failed for: r5v21 */
        /* JADX WARN: Type inference failed for: r5v9, types: [java.io.Closeable] */
        public final void printLogcat(String str, int i) throws Throwable {
            Process processStart;
            ?? bufferedReader;
            Throwable th;
            int i2;
            int i3;
            ArrayList arrayList = new ArrayList();
            arrayList.add("logcat");
            arrayList.add("-d");
            if (StringUtils.isBlank(str)) {
                write("logcat main: \n");
            } else {
                write("logcat " + str + ": \n");
                arrayList.add("-b");
                arrayList.add(str);
            }
            arrayList.add("-v");
            arrayList.add("threadtime");
            if (i < 0) {
                write("[DEBUG] custom java logcat lines count is 0!\n");
            } else {
                arrayList.add("-t");
                arrayList.add(String.valueOf(i));
                String str2 = null;
                ?? r5 = 0;
                int i4 = 0;
                try {
                    processStart = new ProcessBuilder(new String[0]).command(arrayList).redirectErrorStream(true).start();
                } catch (Exception e) {
                    LogUtil.m1941e("exec logcat", e);
                    processStart = null;
                }
                try {
                    if (processStart == null) {
                        write("[DEBUG] exec logcat failed!\n");
                    } else {
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream()), 8192);
                            i3 = 0;
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    i4++;
                                    if (i3 < i) {
                                        write(line + "\n");
                                        i3++;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    i2 = i3;
                                    r5 = bufferedReader;
                                    LogUtil.m1941e("print log.", e);
                                    AppUtils.closeQuietly(r5);
                                    i3 = i2;
                                } catch (Throwable th2) {
                                    th = th2;
                                    AppUtils.closeQuietly(bufferedReader);
                                    throw th;
                                }
                            }
                            AppUtils.closeQuietly(bufferedReader);
                        } catch (Exception e3) {
                            e = e3;
                            i2 = 0;
                        }
                        str2 = String.format("[DEBUG] Read %d lines, wrote %d lines.\n", Integer.valueOf(i4), Integer.valueOf(i3));
                        write(str2);
                    }
                } catch (Throwable th3) {
                    bufferedReader = str2;
                    th = th3;
                }
            }
            printEnd();
        }

        public void printExtraInfo() {
            Map<String, Object> map = this.mExtraInfo;
            if (map == null || map.isEmpty()) {
                return;
            }
            try {
                write("extrainfo:\n");
                for (String str : this.mExtraInfo.keySet()) {
                    write(String.format("%s: %s\n", str, this.mExtraInfo.get(str)));
                }
            } catch (Exception e) {
                LogUtil.m1941e("write extral info", e);
            }
            printEnd();
        }
    }

    public abstract class FileReportPrintWrite extends ReportPrintWrite {
        public File mReportFile;

        public FileReportPrintWrite(Context context, ReporterContext reporterContext, Configuration configuration, String str, String str2, long j, File file, Map<String, Object> map) {
            super();
            this.mContext = context;
            this.mReporterContext = reporterContext;
            this.mConfiguration = configuration;
            this.mReportName = str;
            this.mReportType = str2;
            this.mTimestamp = j;
            this.mReportFile = file;
            this.mExtraInfo = map;
            if (file.exists()) {
                file.delete();
            }
            try {
                this.mOutputStream = new FileOutputStream(file);
            } catch (FileNotFoundException e) {
                LogUtil.m1941e("create fileOutputStream.", e);
            }
        }
    }

    public final class UncaughtExceptionReportPrintWrite extends FileReportPrintWrite {
        public Thread mThread;
        public Throwable mThrowable;

        public UncaughtExceptionReportPrintWrite(Context context, ReporterContext reporterContext, Configuration configuration, String str, long j, File file, Throwable th, Thread thread, Map<String, Object> map) {
            super(context, reporterContext, configuration, str, LogType.JAVA_TYPE, j, file, map);
            this.mThrowable = th;
            this.mThread = thread;
        }

        @Override // com.alibaba.motu.crashreporter.ReportBuilder.ReportPrintWrite
        public void printContent() throws Throwable {
            printThrowable();
            printExtraInfo();
            printStatus();
            printStorageinfo();
            printFileDescriptor();
            if (this.mThrowable instanceof OutOfMemoryError) {
                printApplictionMeminfo();
            }
            printLogcat();
        }

        public final void printThrowable() throws Throwable {
            ByteArrayOutputStream byteArrayOutputStream;
            Throwable th;
            Exception e;
            try {
                write(String.format("Process Name: '%s' \n", this.mReporterContext.getProperty(SessionManager.CURRENT_PROCESS)));
                write(String.format("Thread Name: '%s' \n", this.mThread.getName()));
                write("Back traces starts.\n");
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            this.mThrowable.printStackTrace(new PrintStream(byteArrayOutputStream));
                            write(byteArrayOutputStream.toString());
                        } catch (Exception e2) {
                            e = e2;
                            LogUtil.m1941e("print throwable", e);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        AppUtils.closeQuietly(byteArrayOutputStream);
                        throw th;
                    }
                } catch (Exception e3) {
                    byteArrayOutputStream = null;
                    e = e3;
                } catch (Throwable th3) {
                    byteArrayOutputStream = null;
                    th = th3;
                    AppUtils.closeQuietly(byteArrayOutputStream);
                    throw th;
                }
                AppUtils.closeQuietly(byteArrayOutputStream);
                write("Back traces end.\n");
                printEnd();
            } catch (Exception e4) {
                LogUtil.m1941e("write throwable", e4);
            }
            try {
                write(AppUtils.dumpThread(this.mThread));
            } catch (Exception e5) {
                LogUtil.m1941e("write thread", e5);
            }
            printEnd();
        }
    }

    public final class ANRReportPrintWrite extends FileReportPrintWrite {
        public CatcherManager.ANRCatcher.TracesFinder mTracesFinder;

        public ANRReportPrintWrite(Context context, ReporterContext reporterContext, Configuration configuration, String str, long j, File file, CatcherManager.ANRCatcher.TracesFinder tracesFinder) {
            super(context, reporterContext, configuration, str, LogType.ANR_TYPE, j, file, null);
            this.mTracesFinder = tracesFinder;
        }

        @Override // com.alibaba.motu.crashreporter.ReportBuilder.ReportPrintWrite
        public void printContent() throws Throwable {
            printTraces();
        }

        public final void printTraces() throws Throwable {
            Throwable th;
            BufferedReader bufferedReader;
            IOException e;
            try {
                if (this.needBanner) {
                    write("traces starts.\n");
                }
                try {
                    try {
                        File file = this.mTracesFinder.mSystemTraceFile;
                        boolean zEndsWith = file.getName().endsWith("anr.log");
                        bufferedReader = new BufferedReader(new FileReader(file));
                        int i = 0;
                        boolean z = false;
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                i++;
                                if (!this.mTracesFinder.strStartFlag.equals(line)) {
                                    z = true;
                                }
                                if (z) {
                                    write(line + "\n");
                                } else if (i > 5) {
                                    break;
                                }
                                if (this.mTracesFinder.strEndFlag.equals(line) && !zEndsWith) {
                                    break;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                LogUtil.m1941e("read anr file.", e);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        AppUtils.closeQuietly(null);
                        throw th;
                    }
                } catch (IOException e3) {
                    bufferedReader = null;
                    e = e3;
                } catch (Throwable th3) {
                    th = th3;
                    AppUtils.closeQuietly(null);
                    throw th;
                }
                AppUtils.closeQuietly(bufferedReader);
                write("traces end.\n");
            } catch (Exception e4) {
                LogUtil.m1941e("write traces.", e4);
            }
            printEnd();
        }
    }
}
