package com.kwad.sdk.crash.report;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.handler.AbstractC15282b;
import com.kwad.sdk.crash.message.Backtrace;
import com.kwad.sdk.crash.message.JavaBackTraceElement;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.report.upload.C15316d;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.crash.utils.C15325g;
import com.kwad.sdk.utils.C15630r;
import com.kwad.sdk.utils.C15637y;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15305d {
    protected InterfaceC15306e mUploader;
    protected String mErrorMessage = "";
    private final ConcurrentHashMap<String, Pattern> bfG = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public abstract ExceptionMessage mo69768a(@NonNull File file, File file2, File file3, File file4, File file5);

    /* JADX INFO: renamed from: a */
    public final void m69780a(InterfaceC15306e interfaceC15306e) {
        this.mUploader = interfaceC15306e;
    }

    /* JADX INFO: renamed from: gD */
    public final Pattern m69784gD(String str) {
        if (!this.bfG.containsKey(str)) {
            if (str.equals(".*at\\s+(.*)\\.(.*)\\(((.*):(-?\\d+)|Native method)\\)") || str.equals(".*(Mterp|ExecuteMterp|(art::|_ZN3art11)(interpreter|.*Invoke)|art_?interpreter|art_?quick|ZN3art9ArtMethod6Invoke|art::ArtMethod::Invoke).*")) {
                this.bfG.put(str, Pattern.compile(str, 66));
            } else {
                this.bfG.put(str, Pattern.compile(str));
            }
        }
        return this.bfG.get(str);
    }

    @SuppressLint({"CheckResult"})
    /* JADX INFO: renamed from: D */
    public void mo69778D(File file) {
        C14994c.m68247d("AnrAndNativeAdExceptionCollector", "reportException dir =" + file);
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.kwad.sdk.crash.report.d.1
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                C14994c.m68247d("AnrAndNativeAdExceptionCollector", "reportException file =" + file2.getName());
                return file2.isDirectory();
            }
        });
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                mo69782a(file2, (CountDownLatch) null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo69782a(File file, @Nullable CountDownLatch countDownLatch) {
        File[] fileArr;
        int i;
        C14994c.m68247d("AnrAndNativeAdExceptionCollector", "uploadExceptionEventAndLog dumpFile=" + file.getPath());
        File file2 = new File(file, "dump");
        File file3 = new File(file, "message");
        File file4 = new File(file, "log");
        File file5 = new File(file, "logcat");
        File file6 = new File(file, "logcat_backup");
        File file7 = new File(file, "message_parsed");
        ArrayList arrayList = new ArrayList();
        try {
            ExceptionMessage exceptionMessageMo69768a = mo69768a(file2, file3, file4, file5, file);
            if (exceptionMessageMo69768a == null) {
                try {
                    C15637y.delete(file2.getPath());
                    C15637y.delete(file4.getPath());
                    C15637y.delete(file6.getPath());
                    C15637y.delete(file3.getPath());
                    C15637y.delete(file7.getPath());
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C15637y.delete(((File) it.next()).getPath());
                    }
                    C15325g.m69832G(file);
                    C15637y.delete(file.getPath());
                    C15325g.m69832G(AbstractC15282b.sBackupDir);
                    return;
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                    return;
                }
            }
            File file8 = new File(file, "anr_happened");
            if (file.getPath().contains("anr_log") && Build.VERSION.SDK_INT > 33 && !file8.exists()) {
                C14994c.m68256w("AnrAndNativeAdExceptionCollector", "not real anr");
                try {
                    C15637y.delete(file2.getPath());
                    C15637y.delete(file4.getPath());
                    C15637y.delete(file6.getPath());
                    C15637y.delete(file3.getPath());
                    C15637y.delete(file7.getPath());
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C15637y.delete(((File) it2.next()).getPath());
                    }
                    C15325g.m69832G(file);
                    C15637y.delete(file.getPath());
                    C15325g.m69832G(AbstractC15282b.sBackupDir);
                    return;
                } catch (Throwable th2) {
                    C14994c.printStackTraceOnly(th2);
                    return;
                }
            }
            C14994c.m68247d("AnrAndNativeAdExceptionCollector", "message.mCrashSource=" + exceptionMessageMo69768a.mCrashSource);
            if (exceptionMessageMo69768a.mCrashSource == 2) {
                try {
                    C15637y.delete(file2.getPath());
                    C15637y.delete(file4.getPath());
                    C15637y.delete(file6.getPath());
                    C15637y.delete(file3.getPath());
                    C15637y.delete(file7.getPath());
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        C15637y.delete(((File) it3.next()).getPath());
                    }
                    C15325g.m69832G(file);
                    C15637y.delete(file.getPath());
                    C15325g.m69832G(AbstractC15282b.sBackupDir);
                    return;
                } catch (Throwable th3) {
                    C14994c.printStackTraceOnly(th3);
                    return;
                }
            }
            this.mUploader.mo69618a(exceptionMessageMo69768a, countDownLatch);
            if (this instanceof C15307f) {
                C14994c.m68247d("AnrAndNativeAdExceptionCollector", " java crash 不上传文件");
                try {
                    C15637y.delete(file2.getPath());
                    C15637y.delete(file4.getPath());
                    C15637y.delete(file6.getPath());
                    C15637y.delete(file3.getPath());
                    C15637y.delete(file7.getPath());
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        C15637y.delete(((File) it4.next()).getPath());
                    }
                    C15325g.m69832G(file);
                    C15637y.delete(file.getPath());
                    C15325g.m69832G(AbstractC15282b.sBackupDir);
                    return;
                } catch (Throwable th4) {
                    C14994c.printStackTraceOnly(th4);
                    return;
                }
            }
            C15325g.m69831F(file6);
            List<File> arrayList2 = new ArrayList<>();
            Collections.addAll(arrayList2, file4, file6);
            Iterator<File> it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                if (!it5.next().exists()) {
                    it5.remove();
                }
            }
            File file9 = new File(file2.getParentFile().getParent(), "custom");
            if (file9.exists()) {
                File[] fileArrListFiles = file9.listFiles();
                int length = fileArrListFiles.length;
                int i2 = 0;
                while (i2 < length) {
                    File file10 = fileArrListFiles[i2];
                    if (file10.isDirectory()) {
                        fileArr = fileArrListFiles;
                        i = length;
                    } else {
                        fileArr = fileArrListFiles;
                        i = length;
                        if (file10.getName().startsWith(exceptionMessageMo69768a.mLogUUID) || file10.getName().startsWith(m69777gE(exceptionMessageMo69768a.mLogUUID))) {
                            arrayList.add(file10);
                        }
                    }
                    i2++;
                    fileArrListFiles = fileArr;
                    length = i;
                }
                arrayList2.addAll(arrayList);
            }
            m69779a(exceptionMessageMo69768a, arrayList2, countDownLatch);
            try {
                C15637y.delete(file2.getPath());
                C15637y.delete(file4.getPath());
                C15637y.delete(file6.getPath());
                C15637y.delete(file3.getPath());
                C15637y.delete(file7.getPath());
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    C15637y.delete(((File) it6.next()).getPath());
                }
                C15325g.m69832G(file);
                C15637y.delete(file.getPath());
                C15325g.m69832G(AbstractC15282b.sBackupDir);
            } catch (Throwable th5) {
                C14994c.printStackTraceOnly(th5);
            }
        } catch (Throwable th6) {
            try {
                C14994c.m68249e("AnrAndNativeAdExceptionCollector", Log.getStackTraceString(th6));
                C14994c.printStackTraceOnly(th6);
                C15325g.m69868x(th6);
                try {
                    C15637y.delete(file2.getPath());
                    C15637y.delete(file4.getPath());
                    C15637y.delete(file6.getPath());
                    C15637y.delete(file3.getPath());
                    C15637y.delete(file7.getPath());
                    Iterator it7 = arrayList.iterator();
                    while (it7.hasNext()) {
                        C15637y.delete(((File) it7.next()).getPath());
                    }
                    C15325g.m69832G(file);
                    C15637y.delete(file.getPath());
                    C15325g.m69832G(AbstractC15282b.sBackupDir);
                } catch (Throwable th7) {
                    C14994c.printStackTraceOnly(th7);
                }
            } catch (Throwable th8) {
                try {
                    C15637y.delete(file2.getPath());
                    C15637y.delete(file4.getPath());
                    C15637y.delete(file6.getPath());
                    C15637y.delete(file3.getPath());
                    C15637y.delete(file7.getPath());
                    Iterator it8 = arrayList.iterator();
                    while (it8.hasNext()) {
                        C15637y.delete(((File) it8.next()).getPath());
                    }
                    C15325g.m69832G(file);
                    C15637y.delete(file.getPath());
                    C15325g.m69832G(AbstractC15282b.sBackupDir);
                    throw th8;
                } catch (Throwable th9) {
                    C14994c.printStackTraceOnly(th9);
                    throw th8;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m69779a(ExceptionMessage exceptionMessage, @NonNull List<File> list, @Nullable CountDownLatch countDownLatch) throws Throwable {
        C14994c.m68247d("AnrAndNativeAdExceptionCollector", "compressAndUpload");
        File fileMo69617PZ = this.mUploader.mo69617PZ();
        if (!fileMo69617PZ.exists()) {
            fileMo69617PZ.mkdir();
        }
        File file = new File(fileMo69617PZ, exceptionMessage.mLogUUID + ".zip");
        StringBuilder sb = new StringBuilder("compressAndUpload zipFile=");
        sb.append(file.getPath());
        C14994c.m68247d("AnrAndNativeAdExceptionCollector", sb.toString());
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
        }
        C15630r.m71413a((File[]) list.toArray(new File[0]), file.getPath());
        if (file.length() > 0) {
            HashMap map = new HashMap();
            map.put("mLogUUID", exceptionMessage.mLogUUID);
            new JSONObject((Map<?, ?>) map);
            m69776b(file, countDownLatch);
            return;
        }
        C15637y.m71452W(file);
    }

    @SuppressLint({"CheckResult"})
    /* JADX INFO: renamed from: b */
    private static void m69776b(File file, @Nullable CountDownLatch countDownLatch) {
        C15316d.m69814a(file, true, countDownLatch);
    }

    /* JADX INFO: renamed from: gE */
    public static String m69777gE(String str) {
        return (str == null || !str.contains("-")) ? str : str.substring(0, str.lastIndexOf(45));
    }

    /* JADX INFO: renamed from: a */
    public final void m69783a(String str, Backtrace backtrace, boolean z) {
        if (backtrace.getFrame() > 256) {
            return;
        }
        JavaBackTraceElement javaBackTraceElement = new JavaBackTraceElement(str, backtrace.getFrame());
        Matcher matcher = m69784gD(".*at\\s+(.*)\\.(.*)\\(((.*):(-?\\d+)|Native method)\\)").matcher(str);
        if (matcher.lookingAt()) {
            javaBackTraceElement.setDeclaringClass(matcher.group(1));
            javaBackTraceElement.setMethodName(matcher.group(2));
            if (matcher.groupCount() >= 5) {
                String strGroup = matcher.group(4);
                if (strGroup != null) {
                    javaBackTraceElement.setFileName(strGroup);
                } else {
                    javaBackTraceElement.setIsNative(true);
                }
                String strGroup2 = matcher.group(5);
                if (strGroup2 != null) {
                    try {
                        javaBackTraceElement.setLineNumber(Long.parseLong(strGroup2));
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                }
            }
        } else {
            backtrace.getFrame();
            if (str.startsWith("Caused by: ")) {
                javaBackTraceElement.setIsCausedBy(true);
            }
        }
        if (javaBackTraceElement.isTitle() || javaBackTraceElement.isCausedBy() || javaBackTraceElement.isNative()) {
            javaBackTraceElement.setNeedClustering(false);
        }
        backtrace.setFrame(backtrace.getFrame() + 1);
        backtrace.getBacktraces().add(javaBackTraceElement);
    }

    /* JADX INFO: renamed from: a */
    public final void m69781a(File file, ExceptionMessage exceptionMessage) throws Throwable {
        StringBuilder sb;
        StringBuilder sb2;
        String str;
        String str2;
        String str3;
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                boolean z = false;
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line != null) {
                            if (!z && line.contains("JNI DETECTED ERROR IN APPLICATION")) {
                                exceptionMessage.mJNIError = line.substring(line.indexOf("JNI DETECTED ERROR IN APPLICATION"));
                                z = true;
                            } else if (line.contains("Waiting for a blocking GC ") || line.contains("WaitForGcToComplete")) {
                                if (TextUtils.isEmpty(exceptionMessage.mGCInfo)) {
                                    sb = new StringBuilder();
                                    sb.append(line);
                                    sb.append("\n");
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(exceptionMessage.mGCInfo);
                                    sb.append(line);
                                    sb.append("\n");
                                }
                                exceptionMessage.mGCInfo = sb.toString();
                            } else if (line.contains("dvm_lock_sample")) {
                                if (TextUtils.isEmpty(exceptionMessage.mLockInfo)) {
                                    sb2 = new StringBuilder();
                                    sb2.append(line);
                                    sb2.append("\n");
                                } else {
                                    sb2 = new StringBuilder();
                                    sb2.append(exceptionMessage.mLockInfo);
                                    sb2.append(line);
                                    sb2.append("\n");
                                }
                                exceptionMessage.mLockInfo = sb2.toString();
                            } else if (line.contains("Long monitor")) {
                                if (TextUtils.isEmpty(exceptionMessage.mMonitorInfo)) {
                                    str = line + "\n";
                                } else {
                                    str = exceptionMessage.mMonitorInfo + line + "\n";
                                }
                                exceptionMessage.mMonitorInfo = str;
                            } else if (line.contains("Slow Looper")) {
                                if (TextUtils.isEmpty(exceptionMessage.mSlowLooper)) {
                                    str2 = line + "\n";
                                } else {
                                    str2 = exceptionMessage.mSlowLooper + line + "\n";
                                }
                                exceptionMessage.mSlowLooper = str2;
                            } else if (line.contains("Slow Operation")) {
                                if (TextUtils.isEmpty(exceptionMessage.mSlowOperation)) {
                                    str3 = line + "\n";
                                } else {
                                    str3 = exceptionMessage.mSlowOperation + line + "\n";
                                }
                                exceptionMessage.mSlowOperation = str3;
                            }
                        } else {
                            C15320b.closeQuietly(bufferedReader2);
                            return;
                        }
                    } catch (FileNotFoundException e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        this.mErrorMessage += e + "\n";
                        C15320b.closeQuietly(bufferedReader);
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        bufferedReader = bufferedReader2;
                        this.mErrorMessage += e + "\n";
                        C15320b.closeQuietly(bufferedReader);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        C15320b.closeQuietly(bufferedReader);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e3) {
            e = e3;
        } catch (IOException e4) {
            e = e4;
        }
    }
}
