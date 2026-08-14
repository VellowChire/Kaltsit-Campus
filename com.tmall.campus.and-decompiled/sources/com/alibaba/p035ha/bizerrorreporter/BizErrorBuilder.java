package com.alibaba.p035ha.bizerrorreporter;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.alibaba.motu.tbrest.SendService;
import com.alibaba.motu.tbrest.utils.AppUtils;
import com.alibaba.motu.tbrest.utils.Base64;
import com.alibaba.motu.tbrest.utils.GzipUtils;
import com.alibaba.motu.tbrest.utils.StringUtils;
import com.alibaba.p035ha.bizerrorreporter.module.BizErrorModule;
import com.alibaba.p035ha.bizerrorreporter.module.SendModule;
import com.alibaba.p035ha.bizerrorreporter.orange.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class BizErrorBuilder {
    public static final String _JAVA_VERSION = "";
    public static final String _MAGIC = "BizErrorReporterSDK";
    public static final String _NATIVE_VERSION = "160509105620";
    public static final String _TARGET = "beta";
    public static final String _VERSION = "1.0.0.0";

    public SendModule build(Context context, BizErrorModule bizErrorModule) {
        SendModule sendModule = new SendModule();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            sendModule.sendContent = Base64.encodeBase64String(GzipUtils.gzip(new JavaExceptionReportBuilder(bizErrorModule, context, buildReportName(SendService.getInstance().appKey, SendService.getInstance().appVersion, jCurrentTimeMillis, AtomString.ATOM_catch, "BUSINESS"), jCurrentTimeMillis, "BUSINESS").builder().getBytes()));
            sendModule.aggregationType = String.valueOf(bizErrorModule.aggregationType);
            sendModule.businessType = bizErrorModule.businessType;
            sendModule.eventId = BizErrorConstants.EVENTID_61005;
            sendModule.sendFlag = BizErrorConstants.SEND_FLAG;
            return sendModule;
        } catch (Exception e) {
            Log.e(BizErrorConstants.LOGTAG, "base64 and gzip err", e);
            return null;
        }
    }

    public abstract class ReportBuilder {
        Context mContext;
        Map<String, Object> mExtraInfo;
        long mFull;
        long mLimit;
        long mReject;
        String mReportName;
        String mReportType;
        long mTimestamp;
        long mWrite;

        public abstract String buildContent();

        public ReportBuilder() {
        }

        public String builder() {
            return buildBanner() + buildContent() + buildDone();
        }

        public String buildDone() {
            return String.format("Full: %d bytes, write: %d bytes, limit: %d bytes, reject: %d bytes.\n", Long.valueOf(this.mFull), Long.valueOf(this.mWrite), Long.valueOf(this.mLimit), Long.valueOf(this.mReject)) + String.format("log end: %s\n", BizErrorBuilder.getGMT8Time(System.currentTimeMillis()));
        }

        public String buildEnd() {
            return "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n";
        }

        public String buildBanner() {
            StringBuilder sb = new StringBuilder();
            sb.append("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n");
            sb.append(String.format("Basic Information: 'pid: %d/tid: %d/logver: 2/time: %s/cpu: %s/cpu hardware: %s'\n", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()), Long.valueOf(this.mTimestamp), Build.CPU_ABI, Build.HARDWARE));
            sb.append(String.format("Mobile Information: 'model: %s/version: %s/sdk: %d'\n", Build.MODEL, Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT)));
            sb.append(String.format("Build fingerprint: '" + Build.FINGERPRINT + "'\n", new Object[0]));
            sb.append(String.format("Runtime Information: 'start: %s/maxheap: %s'\n", BizErrorReporter.getInstance().reporterStartTime, Long.valueOf(Runtime.getRuntime().maxMemory())));
            sb.append(String.format("Application Information: 'version: %s/subversion: %s/buildseq: %s'\n", SendService.getInstance().appVersion, SendService.getInstance().appVersion, Build.ID));
            sb.append(String.format("%s Information: 'version: %s/nativeseq: %s/javaseq: %s/target: %s'\n", BizErrorBuilder._MAGIC, "1.0.0.0", BizErrorBuilder._NATIVE_VERSION, "", BizErrorBuilder._TARGET));
            sb.append("Report Name: " + this.mReportName + "\n");
            sb.append("UUID: " + UUID.randomUUID().toString().toLowerCase() + "\n");
            sb.append("Log Type: " + this.mReportType + "\n");
            sb.append(buildEnd());
            return sb.toString();
        }

        public String buildStatus() {
            StringBuilder sb = new StringBuilder();
            try {
                sb.append("meminfo:\n");
                sb.append(StringUtils.defaultString(AppUtils.getMeminfo(), "") + "\n");
                sb.append(buildEnd());
            } catch (Exception e) {
                Log.e(BizErrorConstants.LOGTAG, "write meminfo.", e);
            }
            try {
                sb.append("status:\n");
                sb.append(StringUtils.defaultString(AppUtils.getMyStatus(), "") + "\n");
                sb.append(buildEnd());
            } catch (Exception e2) {
                Log.e(BizErrorConstants.LOGTAG, "adapter write status.", e2);
            }
            try {
                sb.append("virtual machine:\nMaxMemory: " + Runtime.getRuntime().maxMemory() + " TotalMemory: " + Runtime.getRuntime().totalMemory() + " FreeMemory: " + Runtime.getRuntime().freeMemory() + "\n");
            } catch (Exception e3) {
                Log.e(BizErrorConstants.LOGTAG, "adapter write virtual machine info.", e3);
            }
            sb.append(buildEnd());
            return sb.toString();
        }

        public String buildStorageinfo() {
            return "storageinfo:\n" + AppUtils.dumpStorage(this.mContext) + buildEnd();
        }

        public String buildApplictionMeminfo() {
            return "appliction meminfo:\n" + AppUtils.dumpMeminfo(this.mContext) + buildEnd();
        }

        public String buildFileDescriptor() {
            StringBuilder sb = new StringBuilder();
            File[] fileArrListFiles = null;
            try {
                fileArrListFiles = new File("/proc/self/fd").listFiles();
                if (fileArrListFiles != null) {
                    sb.append(String.format("opened file count: %d, write limit: %d.\n", Integer.valueOf(fileArrListFiles.length), 1024));
                } else {
                    sb.append("[DEBUG] listFiles failed!\n");
                }
            } catch (Exception e) {
                Log.e(BizErrorConstants.LOGTAG, "print file descriptor.", e);
            }
            if (fileArrListFiles != null) {
                try {
                    if (fileArrListFiles.length >= 1024) {
                        sb.append("opened files:\n");
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            for (File file : fileArrListFiles) {
                                sb2.append(file.getName());
                                sb2.append(" -> ");
                                sb2.append(file.getCanonicalPath());
                                sb2.append("\n");
                            }
                        } catch (Exception e2) {
                            Log.e(BizErrorConstants.LOGTAG, "print file descriptor.", e2);
                        }
                        sb.append(sb2.toString());
                    }
                } catch (Exception e3) {
                    Log.e(BizErrorConstants.LOGTAG, "print file descriptor.", e3);
                }
            }
            sb.append(buildEnd());
            return sb.toString();
        }

        public String buildLogcat() {
            return buildLogcat(null, 100) + buildLogcat("events", 100);
        }

        private String buildLogcat(String str, int i) throws Throwable {
            Process processStart;
            BufferedReader bufferedReader;
            Throwable th;
            int i2;
            int i3;
            StringBuilder sb = new StringBuilder();
            int i4 = 0;
            try {
                if ("true".equals(this.mContext.getSharedPreferences(Constants.SP_NAME, 0).getString("closeLogcat", "true"))) {
                    i = -1;
                }
            } catch (Exception unused) {
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("logcat");
            arrayList.add("-d");
            if (StringUtils.isBlank(str)) {
                sb.append("logcat main: \n");
            } else {
                sb.append("logcat " + str + ": \n");
                arrayList.add("-b");
                arrayList.add(str);
            }
            arrayList.add("-v");
            arrayList.add("threadtime");
            if (i < 0) {
                sb.append("[DEBUG] custom java logcat lines count is 0!\n");
            } else {
                arrayList.add("-t");
                arrayList.add(String.valueOf(i));
                BufferedReader bufferedReader2 = null;
                try {
                    processStart = new ProcessBuilder(new String[0]).command(arrayList).redirectErrorStream(true).start();
                } catch (Exception e) {
                    Log.e(BizErrorConstants.LOGTAG, "exec logcat", e);
                    processStart = null;
                }
                if (processStart == null) {
                    sb.append("[DEBUG] exec logcat failed!\n");
                } else {
                    try {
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
                                        sb.append(line + "\n");
                                        i3++;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    i2 = i3;
                                    bufferedReader2 = bufferedReader;
                                    Log.e(BizErrorConstants.LOGTAG, "print log.", e);
                                    AppUtils.closeQuietly(bufferedReader2);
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
                        sb.append(String.format("[DEBUG] Read %d lines, wrote %d lines.\n", Integer.valueOf(i4), Integer.valueOf(i3)));
                    } catch (Throwable th3) {
                        bufferedReader = bufferedReader2;
                        th = th3;
                    }
                }
            }
            sb.append(buildEnd());
            return sb.toString();
        }

        public String buildExtraInfo() {
            StringBuilder sb = new StringBuilder();
            Map<String, Object> map = this.mExtraInfo;
            if (map != null && !map.isEmpty()) {
                try {
                    sb.append("extrainfo:\n");
                    for (String str : this.mExtraInfo.keySet()) {
                        sb.append(String.format("%s: %s\n", str, this.mExtraInfo.get(str)));
                    }
                } catch (Exception e) {
                    Log.e(BizErrorConstants.LOGTAG, "write extral info", e);
                }
                sb.append(buildEnd());
            }
            return sb.toString();
        }
    }

    public class SimpleJavaExceptionReportBuilder extends ReportBuilder {
        String mExceptionContent;
        BizErrorModule mExceptionModule;
        Thread mThread;
        Throwable mThrowable;

        public SimpleJavaExceptionReportBuilder(BizErrorModule bizErrorModule, Context context, String str, long j, String str2) {
            String str3;
            super();
            this.mExceptionModule = bizErrorModule;
            this.mThrowable = bizErrorModule.throwable;
            this.mThread = bizErrorModule.thread;
            this.mExceptionContent = bizErrorModule.exceptionDetail;
            if (this.mExtraInfo == null) {
                this.mExtraInfo = new HashMap();
            }
            String str4 = bizErrorModule.exceptionId;
            if (str4 != null) {
                this.mExtraInfo.put("exceptionId", str4);
            }
            String str5 = bizErrorModule.exceptionCode;
            if (str5 != null) {
                this.mExtraInfo.put(BizErrorConstants.exceptionCode, str5);
            }
            String str6 = bizErrorModule.exceptionVersion;
            if (str6 != null) {
                this.mExtraInfo.put(BizErrorConstants.exceptionVersion, str6);
            }
            String str7 = bizErrorModule.exceptionArg1;
            if (str7 != null) {
                this.mExtraInfo.put(BizErrorConstants.exceptionArg1, str7);
            }
            String str8 = bizErrorModule.exceptionArg2;
            if (str8 != null) {
                this.mExtraInfo.put(BizErrorConstants.exceptionArg2, str8);
            }
            String str9 = bizErrorModule.exceptionArg3;
            if (str9 != null) {
                this.mExtraInfo.put(BizErrorConstants.exceptionArg3, str9);
            }
            if (this.mThrowable != null && (str3 = this.mExceptionContent) != null) {
                this.mExtraInfo.put(BizErrorConstants.exceptionDetail, str3);
            }
            Map<String, Object> map = bizErrorModule.exceptionArgs;
            if (map != null && map.size() > 0) {
                this.mExtraInfo.putAll(map);
            }
            this.mContext = context;
            this.mReportName = str;
            this.mTimestamp = j;
            this.mReportType = str2;
        }

        @Override // com.alibaba.ha.bizerrorreporter.BizErrorBuilder.ReportBuilder
        public String buildContent() {
            return buildThrowable() + buildExtraInfo();
        }

        public String buildThrowable() throws Throwable {
            ByteArrayOutputStream byteArrayOutputStream;
            Throwable th;
            Exception e;
            StringBuilder sb = new StringBuilder();
            try {
                sb.append(String.format("Process Name: '%s' \n", BizErrorReporter.getInstance().getProcessName(this.mContext)));
                Thread thread = this.mThread;
                if (thread != null) {
                    sb.append(String.format("Thread Name: '%s' \n", thread.getName()));
                } else {
                    sb.append(String.format("Thread Name: '%s' \n", "adapter no thread name"));
                }
                sb.append("Back traces starts.\n");
                ByteArrayOutputStream byteArrayOutputStream2 = null;
                try {
                    if (this.mThrowable != null) {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            try {
                                this.mThrowable.printStackTrace(new PrintStream(byteArrayOutputStream));
                                sb.append(byteArrayOutputStream.toString());
                                byteArrayOutputStream2 = byteArrayOutputStream;
                            } catch (Exception e2) {
                                e = e2;
                                Log.e(BizErrorConstants.LOGTAG, "print throwable", e);
                                AppUtils.closeQuietly(byteArrayOutputStream);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            AppUtils.closeQuietly(byteArrayOutputStream);
                            throw th;
                        }
                    } else {
                        String str = this.mExceptionContent;
                        if (str != null) {
                            sb.append(str);
                            sb.append("\n");
                        } else {
                            sb.append("无内容");
                        }
                    }
                    AppUtils.closeQuietly(byteArrayOutputStream2);
                } catch (Exception e3) {
                    byteArrayOutputStream = null;
                    e = e3;
                } catch (Throwable th3) {
                    byteArrayOutputStream = null;
                    th = th3;
                    AppUtils.closeQuietly(byteArrayOutputStream);
                    throw th;
                }
                sb.append("Back traces end.\n");
                sb.append(buildEnd());
            } catch (Exception e4) {
                Log.e(BizErrorConstants.LOGTAG, "write throwable", e4);
            }
            Thread thread2 = this.mThread;
            if (thread2 != null) {
                try {
                    sb.append(buildThread(thread2));
                } catch (Exception e5) {
                    Log.e(BizErrorConstants.LOGTAG, "write thread", e5);
                }
            }
            sb.append(buildEnd());
            return sb.toString();
        }

        public String buildThread(Thread thread) {
            StringBuilder sb = new StringBuilder();
            try {
                sb.append(String.format("Thread Name: '%s'\n", thread.getName()));
                sb.append(String.format("\"%s\" prio=%d tid=%d %s\n", thread.getName(), Integer.valueOf(thread.getPriority()), Long.valueOf(thread.getId()), thread.getState()));
                for (StackTraceElement stackTraceElement : thread.getStackTrace()) {
                    sb.append(String.format("\tat %s\n", stackTraceElement.toString()));
                }
            } catch (Exception e) {
                Log.e(BizErrorConstants.LOGTAG, "dumpThread", e);
            }
            return sb.toString();
        }
    }

    public class JavaExceptionReportBuilder extends SimpleJavaExceptionReportBuilder {
        public JavaExceptionReportBuilder(BizErrorModule bizErrorModule, Context context, String str, long j, String str2) {
            super(bizErrorModule, context, str, j, str2);
        }

        @Override // com.alibaba.ha.bizerrorreporter.BizErrorBuilder.SimpleJavaExceptionReportBuilder, com.alibaba.ha.bizerrorreporter.BizErrorBuilder.ReportBuilder
        public String buildContent() {
            StringBuilder sb = new StringBuilder();
            sb.append(buildThrowable());
            sb.append(buildExtraInfo());
            sb.append(buildStatus());
            try {
                if (!"true".equals(this.mContext.getSharedPreferences(Constants.SP_NAME, 0).getString("closeStorage", "true"))) {
                    sb.append(buildStorageinfo());
                }
            } catch (Exception unused) {
            }
            sb.append(buildFileDescriptor());
            if (this.mThrowable instanceof OutOfMemoryError) {
                sb.append(buildApplictionMeminfo());
            }
            sb.append(buildLogcat());
            return sb.toString();
        }
    }

    public static String buildReportName(String str, String str2, long j, String str3, String str4) {
        return "BizErrorReporterSDK_1.0.0.0_df_df_df_df_" + str + "_" + replaceUnderscore(str2) + "_" + String.valueOf(j) + "_" + getGMT8Time(j) + "_" + StringUtils.defaultString(replaceUnderscore(str3), "df") + "_" + str4 + ".log";
    }

    public static String replaceUnderscore(String str) {
        return str != null ? str.replace("_", "&#95;") : "";
    }

    public static String getGMT8Time(long j) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
            return simpleDateFormat.format(new Date(j));
        } catch (Exception e) {
            Log.e(BizErrorConstants.LOGTAG, "getGMT8Time", e);
            return "";
        }
    }
}
