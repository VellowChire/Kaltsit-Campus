package com.kwad.sdk.crash.utils;

import android.content.Context;
import android.os.Debug;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.system.Os;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.p828vk.component.ttvideo.utils.AVErrorInfo;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.C15266d;
import com.kwad.sdk.crash.C15267e;
import com.kwad.sdk.crash.InterfaceC15270h;
import com.kwad.sdk.crash.model.C15286b;
import com.kwad.sdk.crash.model.message.DiskInfo;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.model.message.JavaExceptionMessage;
import com.kwad.sdk.crash.model.message.MemoryInfo;
import com.kwad.sdk.crash.model.message.NativeExceptionMessage;
import com.kwad.sdk.crash.model.message.ThreadInfo;
import com.kwad.sdk.crash.report.InterfaceC15306e;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.AbiUtil;
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.utils.C15571az;
import com.kwad.sdk.utils.C15579be;
import com.kwad.sdk.utils.C15637y;
import com.kwad.sdk.utils.SystemUtil;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.crash.utils.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C15325g {
    private static final String TAG = "g";
    private static final File bgo = new File("/proc/self/fd");
    private static final File bgp = new File("/proc/self/task");

    private C15325g() {
    }

    /* JADX INFO: renamed from: F */
    public static void m69831F(File file) throws Throwable {
        String[] strArr;
        if (SystemUtil.m70678ge(21)) {
            strArr = new String[]{"logcat", "-v", "threadtime", "-b", "main", "-b", "system", "-b", "events", "-b", AVErrorInfo.CRASH, "-d", "-f", file.getPath()};
        } else {
            strArr = new String[]{"logcat", "-v", "threadtime", "-b", "main", "-b", "system", "-b", "events", "-d", "-f", file.getPath()};
        }
        try {
            C15322d.m69822a(strArr, 0);
        } catch (IOException e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    /* JADX INFO: renamed from: gI */
    public static String m69863gI(String str) {
        return str.contains(".") ? str.substring(0, str.lastIndexOf(46)) : str;
    }

    /* JADX INFO: renamed from: gJ */
    public static String m69864gJ(String str) {
        return (str.contains("(") && str.contains(")")) ? str.substring(str.lastIndexOf(40) + 1, str.lastIndexOf(41)) : str;
    }

    public static int getIndex(String str) {
        if (str.contains("-")) {
            return Integer.parseInt(str.substring(str.lastIndexOf(45)));
        }
        return -1;
    }

    /* JADX INFO: renamed from: G */
    public static void m69832G(File file) {
        if (file == null) {
            return;
        }
        try {
            C15637y.m71443N(file);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m69837a(ExceptionMessage exceptionMessage, int i) {
        InterfaceC15270h interfaceC15270hM69702Qj = C15267e.m69696Qd().m69702Qj();
        if (interfaceC15270hM69702Qj == null) {
            C14994c.m68247d("tag", "getter is null!");
        } else {
            exceptionMessage.mCustomMsg = interfaceC15270hM69702Qj.mo63086pr().toString();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m69856b(@Nullable Throwable th, @NonNull ExceptionMessage exceptionMessage, @Nullable Context context) throws Throwable {
        if (th != null) {
            m69855b(th, exceptionMessage);
        }
        m69838a(exceptionMessage, context);
        MemoryInfo memoryInfo = new MemoryInfo();
        m69841a(exceptionMessage, memoryInfo, context);
        m69839a(exceptionMessage, new DiskInfo());
        if (exceptionMessage instanceof NativeExceptionMessage) {
            m69840a(exceptionMessage, memoryInfo);
        } else if (exceptionMessage instanceof JavaExceptionMessage) {
            m69848a(th, exceptionMessage);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m69862e(@NonNull ExceptionMessage exceptionMessage) {
        exceptionMessage.mVirtualApp = C15267e.m69696Qd().m69699Qg();
        exceptionMessage.mVersionCode = C15267e.m69696Qd().getSdkVersion();
    }

    /* JADX INFO: renamed from: a */
    private static void m69838a(@NonNull ExceptionMessage exceptionMessage, @Nullable Context context) {
        if (exceptionMessage instanceof JavaExceptionMessage) {
            if ("Unknown".equals(exceptionMessage.mThreadName)) {
                exceptionMessage.mThreadName = Thread.currentThread().getName();
            }
            exceptionMessage.mTid = Process.myTid();
        }
        if (context != null) {
            String processName = SystemUtil.getProcessName(context);
            if (!TextUtils.isEmpty(processName)) {
                exceptionMessage.mProcessName = processName;
            }
        }
        exceptionMessage.mPid = Process.myPid();
        exceptionMessage.mCurrentTimeStamp = System.currentTimeMillis();
        exceptionMessage.mUsageTimeMills = C15267e.m69696Qd().m69703Qk();
        exceptionMessage.mAbi = AbiUtil.isArm64(context) ? "arm64" : "arm";
        exceptionMessage.mVersionConflict = TextUtils.equals(exceptionMessage.mVersionCode, ExceptionMessage.getSdkCrashVersionName("1.0", C15267e.m69696Qd().m69700Qh()));
        exceptionMessage.mBuildConfigInfo = m69860cz(context);
        m69862e(exceptionMessage);
        m69854b(exceptionMessage, context);
        exceptionMessage.mTaskId = m69859cy(context);
    }

    /* JADX INFO: renamed from: cy */
    private static String m69859cy(Context context) {
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getResources().getAssets().open("apk.json");
            return new JSONObject(C15326h.m69884d(inputStreamOpen)).getString("task_id");
        } catch (IOException e) {
            C14994c.printStackTraceOnly(e);
            return "";
        } catch (JSONException e2) {
            C14994c.printStackTraceOnly(e2);
            return "";
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return "";
        } finally {
            C15320b.closeQuietly(inputStreamOpen);
        }
    }

    /* JADX INFO: renamed from: cz */
    private static String m69860cz(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("BuildConfig Version Name: " + C15267e.m69696Qd().getSdkVersion() + "\n");
            sb.append("PackageInfo CodePath: " + context.getPackageCodePath() + "\n");
            sb.append("PackageInfo ResPath: " + context.getPackageResourcePath() + "\n");
            sb.append("DexPath: " + m69858cA(context) + "\n");
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: cA */
    private static String m69858cA(Context context) {
        StringBuilder sb = new StringBuilder();
        ClassLoader classLoader = context.getClassLoader();
        if (classLoader != null) {
            String string = classLoader.toString();
            StringBuilder sb2 = new StringBuilder("ClassLoader ");
            int i = 0;
            sb2.append(0);
            sb2.append(" : ");
            sb2.append(string);
            sb.append(sb2.toString());
            while (classLoader.getParent() != null) {
                classLoader = classLoader.getParent();
                i++;
                sb.append("\nClassLoader " + i + " : " + classLoader.toString());
            }
            if (string != null) {
                String[] strArrSplit = string.split("\"");
                if (strArrSplit.length >= 2) {
                    sb.append("\n====path: " + strArrSplit[1] + ", length: " + m69865gK(strArrSplit[1]));
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: gK */
    private static long m69865gK(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.length();
            }
            return -1L;
        } catch (Exception unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: w */
    private static boolean m69867w(@Nullable Throwable th) {
        if (th == null) {
            return false;
        }
        while (th.getCause() != null) {
            th = th.getCause();
        }
        return th instanceof OutOfMemoryError;
    }

    /* JADX INFO: renamed from: a */
    private static void m69848a(Throwable th, ExceptionMessage exceptionMessage) {
        if (m69867w(th) && exceptionMessage.mCrashType.equals(exceptionMessage.getTypeCommon())) {
            exceptionMessage.mCrashType = exceptionMessage.getTypeHeapOOM();
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m69855b(@NonNull Throwable th, @NonNull ExceptionMessage exceptionMessage) throws Throwable {
        String strM69868x = m69868x(th);
        if (th instanceof StackOverflowError) {
            strM69868x = m69866gL(strM69868x);
        }
        exceptionMessage.mCrashDetail = strM69868x.replaceAll("[\n\t]", "#");
    }

    /* JADX INFO: renamed from: x */
    public static String m69868x(Throwable th) throws Throwable {
        StringWriter stringWriter;
        String string = th.toString();
        Closeable closeable = null;
        StringWriter stringWriter2 = null;
        try {
            try {
                stringWriter = new StringWriter();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            PrintWriter printWriter = new PrintWriter(stringWriter);
            C15324f.m69829a(th, printWriter);
            string = stringWriter.toString();
            C15320b.closeQuietly(stringWriter);
            closeable = printWriter;
        } catch (Exception e2) {
            e = e2;
            stringWriter2 = stringWriter;
            C14994c.printStackTraceOnly(e);
            C15320b.closeQuietly(stringWriter2);
            closeable = stringWriter2;
        } catch (Throwable th3) {
            th = th3;
            closeable = stringWriter;
            C15320b.closeQuietly(closeable);
            throw th;
        }
        return string;
    }

    /* JADX INFO: renamed from: gL */
    private static String m69866gL(String str) {
        HashSet hashSet = new HashSet();
        for (String str2 : str.split("\n")) {
            hashSet.add(str2);
        }
        ArrayList arrayList = new ArrayList(hashSet);
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append("\n");
        }
        return sb.substring(0);
    }

    /* JADX INFO: renamed from: b */
    private static void m69854b(@NonNull ExceptionMessage exceptionMessage, @Nullable Context context) {
        String absolutePath;
        if (context == null) {
            return;
        }
        File parentFile = context.getCacheDir().getParentFile().getParentFile().getParentFile();
        try {
            absolutePath = parentFile.getCanonicalPath();
        } catch (IOException e) {
            C14994c.printStackTraceOnly(e);
            absolutePath = parentFile.getAbsolutePath();
        }
        if (C15266d.bea.matcher(absolutePath).matches() || C15266d.beb.matcher(absolutePath).matches()) {
            exceptionMessage.mVirtualApp = context.getPackageName();
            return;
        }
        Matcher matcher = C15266d.bec.matcher(absolutePath);
        Matcher matcher2 = C15266d.bed.matcher(absolutePath);
        if (matcher.matches()) {
            exceptionMessage.mVirtualApp = matcher.group(1);
        } else if (matcher2.matches()) {
            exceptionMessage.mVirtualApp = matcher2.group(1);
        } else {
            exceptionMessage.mVirtualApp = absolutePath;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m69841a(ExceptionMessage exceptionMessage, MemoryInfo memoryInfo, @Nullable Context context) throws Throwable {
        SystemUtil.C15536a c15536aM70671WF = SystemUtil.m70671WF();
        c15536aM70671WF.bqP = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        c15536aM70671WF.bqL = SystemUtil.m70670WE();
        long pss = Debug.getPss();
        c15536aM70671WF.bqO = pss;
        memoryInfo.mTotalMB = (int) (c15536aM70671WF.bqL / 1048576);
        memoryInfo.mJavaHeapLimitMB = (int) (C15266d.bdZ / 1048576.0d);
        memoryInfo.mJavaHeapMB = (int) (c15536aM70671WF.bqP / 1048576);
        memoryInfo.mVssMB = (int) (c15536aM70671WF.bqM / 1024);
        memoryInfo.mRssMB = (int) (c15536aM70671WF.bqN / 1024);
        memoryInfo.mPssMB = (int) (pss / 1024);
        memoryInfo.mThreadsCount = c15536aM70671WF.mThreadsCount;
        memoryInfo.mFdCount = m69835QN();
        if (context != null) {
            memoryInfo.mAvailableMB = (int) (SystemUtil.m70675ep(context) / 1048576);
        }
        exceptionMessage.mFdOverflow = "False";
        if (memoryInfo.mFdCount > 800) {
            exceptionMessage.mCrashType = exceptionMessage.getTypeFdOOM();
            exceptionMessage.mFdOverflow = "True";
            File[] fileArrListFiles = bgo.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileArrListFiles) {
                    try {
                        memoryInfo.mFds.add(Os.readlink(file.getPath()));
                    } catch (Exception e) {
                        C14994c.printStackTraceOnly(e);
                    }
                }
                Collections.sort(memoryInfo.mFds);
            }
        }
        exceptionMessage.mThreadOverflow = "False";
        if (c15536aM70671WF.mThreadsCount > 400) {
            exceptionMessage.mCrashType = exceptionMessage.getTypeThreadOOM();
            exceptionMessage.mThreadOverflow = "True";
            m69842a(memoryInfo);
            Collections.sort(memoryInfo.mAllThreads, new Comparator<ThreadInfo>() { // from class: com.kwad.sdk.crash.utils.g.1
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(ThreadInfo threadInfo, ThreadInfo threadInfo2) {
                    return m69869a(threadInfo, threadInfo2);
                }

                /* JADX INFO: renamed from: a */
                private static int m69869a(ThreadInfo threadInfo, ThreadInfo threadInfo2) {
                    return threadInfo.mName.compareTo(threadInfo2.mName);
                }
            });
        }
        exceptionMessage.mMemoryInfo = memoryInfo.toJson().toString();
    }

    /* JADX INFO: renamed from: a */
    private static void m69842a(MemoryInfo memoryInfo) {
        File[] fileArrListFiles = bgp.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            ThreadInfo threadInfo = new ThreadInfo();
            try {
                threadInfo.mName = C15326h.m69870J(new File(file, "comm"));
            } catch (IOException e) {
                C14994c.printStackTraceOnly(e);
            }
            if (!TextUtils.isEmpty(threadInfo.mName)) {
                threadInfo.mName = m69852am(threadInfo.mName, "\n");
                memoryInfo.mAllThreads.add(threadInfo);
            }
        }
    }

    /* JADX INFO: renamed from: am */
    private static String m69852am(@NonNull String str, String str2) {
        C15571az.m71064hY(str);
        return !str.endsWith(str2) ? str : str.substring(0, str.lastIndexOf(str2));
    }

    /* JADX INFO: renamed from: a */
    private static void m69840a(ExceptionMessage exceptionMessage, MemoryInfo memoryInfo) {
        if (memoryInfo.mPssMB * 2 > memoryInfo.mTotalMB || (!AbiUtil.isArm64(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext()) && memoryInfo.mVssMB > 3686.4d)) {
            exceptionMessage.mCrashType = exceptionMessage.getTypeHeapOOM();
        }
    }

    /* JADX INFO: renamed from: QN */
    private static int m69835QN() {
        File[] fileArrListFiles;
        File file = bgo;
        C15571az.checkNotNull(file);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            return fileArrListFiles.length;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private static void m69839a(ExceptionMessage exceptionMessage, DiskInfo diskInfo) {
        File externalStorageDirectory;
        try {
            String path = Environment.getDataDirectory().getPath();
            diskInfo.mDataTotalGB = m69851aS(C15326h.getTotalBytes(path));
            if (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(1024L)) {
                diskInfo.mDataAvailableGB = m69851aS(C15326h.getAvailableBytes(path));
            }
            if ("mounted".equals(Environment.getExternalStorageState()) && !C15579be.useStoragePermissionDisable() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
                diskInfo.mExternalStorageTotalGB = m69851aS(C15326h.getTotalBytes(externalStorageDirectory.getPath()));
                if (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(1024L)) {
                    diskInfo.mExternalStorageAvailableGB = m69851aS(C15326h.getAvailableBytes(externalStorageDirectory.getPath()));
                }
            }
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
        exceptionMessage.mDiskInfo = diskInfo.toJson().toString();
    }

    /* JADX INFO: renamed from: aS */
    private static double m69851aS(long j) {
        return BigDecimal.valueOf((j >> 20) / 1024.0f).setScale(2, 4).floatValue();
    }

    /* JADX INFO: renamed from: a */
    public static void m69843a(InterfaceC15306e interfaceC15306e, String str, File file) throws Throwable {
        String line;
        try {
            C15637y.m71449U(file);
            BufferedReader bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                    if (interfaceC15306e != null) {
                        do {
                            try {
                                line = bufferedReader2.readLine();
                                if (line == null) {
                                    break;
                                }
                            } catch (FileNotFoundException e) {
                                e = e;
                                bufferedReader = bufferedReader2;
                                C14994c.printStackTraceOnly(e);
                                C15320b.closeQuietly(bufferedReader);
                                return;
                            } catch (IOException e2) {
                                e = e2;
                                bufferedReader = bufferedReader2;
                                C14994c.printStackTraceOnly(e);
                                C15320b.closeQuietly(bufferedReader);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                                C15320b.closeQuietly(bufferedReader);
                                throw th;
                            }
                        } while (!line.isEmpty());
                    }
                    C15320b.closeQuietly(bufferedReader2);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (FileNotFoundException e3) {
                e = e3;
            } catch (IOException e4) {
                e = e4;
            }
        } catch (IOException e5) {
            C14994c.printStackTraceOnly(e5);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m69861d(File file, File file2) throws Throwable {
        BufferedReader bufferedReader;
        try {
            C15637y.m71449U(file);
            C15637y.m71449U(file2);
            BufferedWriter bufferedWriter = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader(file));
                    try {
                        BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file2, true));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                bufferedWriter2.write(line);
                                bufferedWriter2.newLine();
                            } catch (FileNotFoundException e) {
                                e = e;
                                bufferedWriter = bufferedWriter2;
                                C14994c.printStackTraceOnly(e);
                                C15320b.closeQuietly(bufferedWriter);
                            } catch (IOException e2) {
                                e = e2;
                                bufferedWriter = bufferedWriter2;
                                C14994c.printStackTraceOnly(e);
                                C15320b.closeQuietly(bufferedWriter);
                            } catch (Throwable th) {
                                th = th;
                                bufferedWriter = bufferedWriter2;
                                C15320b.closeQuietly(bufferedWriter);
                                C15320b.closeQuietly(bufferedReader);
                                throw th;
                            }
                        }
                        C15320b.closeQuietly(bufferedWriter2);
                    } catch (FileNotFoundException e3) {
                        e = e3;
                    } catch (IOException e4) {
                        e = e4;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (FileNotFoundException e5) {
                e = e5;
                bufferedReader = null;
            } catch (IOException e6) {
                e = e6;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
            C15320b.closeQuietly(bufferedReader);
        } catch (IOException e7) {
            C14994c.printStackTraceOnly(e7);
        }
    }

    /* JADX INFO: renamed from: H */
    public static void m69833H(File file) throws Throwable {
        BufferedWriter bufferedWriter;
        try {
            C15637y.m71449U(file);
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    bufferedWriter = new BufferedWriter(new FileWriter(file, true));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (FileNotFoundException e) {
                e = e;
            } catch (IOException e2) {
                e = e2;
            }
            try {
                for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                    String strM69853b = m69853b(entry.getValue());
                    if (strM69853b.isEmpty()) {
                        strM69853b = "(no managed stack frames)\n";
                    }
                    bufferedWriter.write(entry.getKey().getName());
                    bufferedWriter.newLine();
                    bufferedWriter.write(strM69853b);
                    bufferedWriter.newLine();
                }
                C15320b.closeQuietly(bufferedWriter);
            } catch (FileNotFoundException e3) {
                e = e3;
                bufferedWriter2 = bufferedWriter;
                C14994c.printStackTraceOnly(e);
                C15320b.closeQuietly(bufferedWriter2);
            } catch (IOException e4) {
                e = e4;
                bufferedWriter2 = bufferedWriter;
                C14994c.printStackTraceOnly(e);
                C15320b.closeQuietly(bufferedWriter2);
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                C15320b.closeQuietly(bufferedWriter2);
                throw th;
            }
        } catch (IOException e5) {
            C14994c.printStackTraceOnly(e5);
        }
    }

    /* JADX INFO: renamed from: I */
    public static void m69834I(File file) {
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            Object field = C15547ab.getField(C15547ab.m70795a("android.app.ActivityThread", "currentActivityThread", new Object[0]), "mAppThread");
            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, 1006632960);
            ParcelFileDescriptor fileDescriptor = parcelFileDescriptorOpen;
            if (!SystemUtil.m70678ge(26)) {
                fileDescriptor = parcelFileDescriptorOpen.getFileDescriptor();
            }
            if (SystemUtil.m70678ge(24)) {
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = Boolean.TRUE;
                C15547ab.callMethod(field, "dumpMemInfo", fileDescriptor, memoryInfo, bool, bool2, bool2, bool, bool, new String[0]);
            } else if (SystemUtil.m70678ge(23)) {
                Boolean bool3 = Boolean.FALSE;
                Boolean bool4 = Boolean.TRUE;
                C15547ab.callMethod(field, "dumpMemInfo", fileDescriptor, memoryInfo, bool3, bool4, bool4, bool3, new String[0]);
            } else if (SystemUtil.m70678ge(19)) {
                Boolean bool5 = Boolean.TRUE;
                C15547ab.callMethod(field, "dumpMemInfo", fileDescriptor, memoryInfo, Boolean.FALSE, bool5, bool5, new String[0]);
            }
            ParcelFileDescriptor parcelFileDescriptorOpen2 = ParcelFileDescriptor.open(file, 973078528);
            ParcelFileDescriptor fileDescriptor2 = parcelFileDescriptorOpen2;
            if (!SystemUtil.m70678ge(26)) {
                fileDescriptor2 = parcelFileDescriptorOpen2.getFileDescriptor();
            }
            C15547ab.callMethod(field, "dumpGfxInfo", fileDescriptor2, new String[]{SystemUtil.getProcessName(C15267e.m69696Qd().getContext())});
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m69844a(File file, CharSequence charSequence) {
        m69845a(file, charSequence, Charset.defaultCharset(), false);
    }

    /* JADX INFO: renamed from: a */
    public static void m69846a(File file, CharSequence charSequence, boolean z) {
        m69845a(file, charSequence, Charset.defaultCharset(), z);
    }

    /* JADX INFO: renamed from: a */
    private static void m69845a(File file, CharSequence charSequence, Charset charset, boolean z) {
        m69847a(file, charSequence == null ? null : charSequence.toString(), charset, z);
    }

    /* JADX INFO: renamed from: a */
    private static void m69847a(File file, String str, Charset charset, boolean z) {
        FileOutputStream fileOutputStreamM71456a = null;
        try {
            fileOutputStreamM71456a = C15637y.m71456a(file, z);
            C15326h.m69880a(str, fileOutputStreamM71456a, charset);
            m69850a(fileOutputStreamM71456a);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        } finally {
            C15320b.closeQuietly(fileOutputStreamM71456a);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m69850a(FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return true;
        }
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m69836a(StackTraceElement[] stackTraceElementArr, int i) {
        if (stackTraceElementArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb.append("at ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        return sb.substring(0);
    }

    /* JADX INFO: renamed from: b */
    private static String m69853b(StackTraceElement[] stackTraceElementArr) {
        return m69836a(stackTraceElementArr, 0);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m69849a(C15286b c15286b) {
        boolean z = (c15286b.beD & 1) != 0;
        C14994c.m68247d(TAG, "isAnrOpen:" + z);
        return z;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m69857b(C15286b c15286b) {
        boolean z = (c15286b.beD & 2) != 0;
        C14994c.m68247d(TAG, "isNativeOpen:" + z);
        return z;
    }
}
