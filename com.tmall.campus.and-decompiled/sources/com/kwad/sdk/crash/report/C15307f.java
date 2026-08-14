package com.kwad.sdk.crash.report;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.handler.AbstractC15282b;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.model.message.JavaExceptionMessage;
import com.kwad.sdk.crash.model.message.MemoryInfo;
import com.kwad.sdk.crash.model.message.ThreadInfo;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.crash.utils.C15325g;
import com.kwad.sdk.utils.C15637y;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15307f extends AbstractC15305d {
    @Override // com.kwad.sdk.crash.report.AbstractC15305d
    /* JADX INFO: renamed from: a */
    public final ExceptionMessage mo69768a(@NonNull File file, File file2, File file3, File file4, File file5) {
        return null;
    }

    @Override // com.kwad.sdk.crash.report.AbstractC15305d
    /* JADX INFO: renamed from: D */
    public final void mo69778D(File file) {
        C14994c.m68247d("AnrAndNativeAdExceptionCollector", "reportException dir =" + file);
        File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.kwad.sdk.crash.report.f.1
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return file2.getName().endsWith(".dump");
            }
        });
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                mo69782a(file2, (CountDownLatch) null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private ExceptionMessage m69785a(@NonNull File file, File file2, String str) {
        String strM71454Y;
        JavaExceptionMessage javaExceptionMessage;
        Exception e;
        JavaExceptionMessage javaExceptionMessage2 = null;
        try {
            strM71454Y = C15637y.m71454Y(file);
        } catch (Exception e2) {
            this.mErrorMessage += e2 + "\n";
            strM71454Y = null;
        }
        if (strM71454Y != null) {
            try {
                javaExceptionMessage = new JavaExceptionMessage();
            } catch (Exception e3) {
                javaExceptionMessage = null;
                e = e3;
            }
            try {
                javaExceptionMessage.parseJson(new JSONObject(strM71454Y));
            } catch (Exception e4) {
                e = e4;
                this.mErrorMessage += e + "\n";
            }
            javaExceptionMessage2 = javaExceptionMessage;
        }
        if (javaExceptionMessage2 == null) {
            javaExceptionMessage2 = new JavaExceptionMessage();
            if (!TextUtils.isEmpty(strM71454Y)) {
                javaExceptionMessage2.mCrashDetail = strM71454Y;
                C14994c.m68256w("ExceptionJavaCrashReporter", "message.mCrashDetail:" + javaExceptionMessage2.mCrashDetail);
            }
        }
        try {
            javaExceptionMessage2.mLogUUID = C15325g.m69863gI(file.getName());
            javaExceptionMessage2.toString();
            m69786b(new File(str + ".jtrace"), javaExceptionMessage2);
            m69781a(file2, javaExceptionMessage2);
            C15325g.m69844a(file, javaExceptionMessage2.toString());
            C15325g.m69861d(file2, file);
            file.renameTo(file2);
            javaExceptionMessage2.mDumpsys = C15637y.m71454Y(new File(str + ".minfo"));
        } catch (Throwable th) {
            this.mErrorMessage += th + "\n";
            C14994c.printStackTraceOnly(th);
        }
        if (!TextUtils.isEmpty(this.mErrorMessage)) {
            javaExceptionMessage2.mErrorMessage += this.mErrorMessage;
        }
        return javaExceptionMessage2;
    }

    /* JADX INFO: renamed from: b */
    private static void m69786b(File file, ExceptionMessage exceptionMessage) throws Throwable {
        BufferedReader bufferedReader;
        ThreadInfo threadInfo;
        String line;
        String str;
        try {
            MemoryInfo memoryInfo = new MemoryInfo(exceptionMessage.mMemoryInfo);
            ArrayList arrayList = new ArrayList();
            BufferedReader bufferedReader2 = null;
            BufferedReader bufferedReader3 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader(file));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e) {
                e = e;
            }
            try {
                threadInfo = new ThreadInfo();
            } catch (IOException e2) {
                e = e2;
                bufferedReader3 = bufferedReader;
                C14994c.printStackTraceOnly(e);
                C15320b.closeQuietly(bufferedReader3);
                bufferedReader2 = bufferedReader3;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                C15320b.closeQuietly(bufferedReader2);
                throw th;
            }
            while (true) {
                line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.isEmpty()) {
                    arrayList.add(threadInfo);
                    threadInfo = new ThreadInfo();
                } else if (line.startsWith("at ") || line.startsWith("(no ")) {
                    if (threadInfo.mTrace == null) {
                        str = line;
                    } else {
                        str = threadInfo.mTrace + line;
                    }
                    threadInfo.mTrace = str;
                    threadInfo.mTrace += "#";
                } else {
                    threadInfo.mName = line;
                }
            }
            memoryInfo.mJavaThreads = arrayList;
            exceptionMessage.mMemoryInfo = memoryInfo.toJson().toString();
            C15320b.closeQuietly(bufferedReader);
            bufferedReader2 = line;
        } catch (Exception e3) {
            C14994c.printStackTraceOnly(e3);
        }
    }

    @Override // com.kwad.sdk.crash.report.AbstractC15305d
    /* JADX INFO: renamed from: a */
    public final void mo69782a(File file, @Nullable CountDownLatch countDownLatch) {
        String strM69863gI = C15325g.m69863gI(file.getPath());
        File file2 = new File(strM69863gI + ".msg");
        File file3 = new File(strM69863gI + ".log");
        File file4 = new File(strM69863gI + ".blog");
        File file5 = new File(strM69863gI + ".jtrace");
        File file6 = new File(strM69863gI + ".minfo");
        ArrayList arrayList = new ArrayList();
        try {
            ExceptionMessage exceptionMessageM69785a = m69785a(file, file3, strM69863gI);
            if (exceptionMessageM69785a == null) {
                try {
                    return;
                } catch (Throwable th) {
                    return;
                }
            }
            C14994c.m68247d("ExceptionJavaCrashReporter", "message.mCrashSource=" + exceptionMessageM69785a.mCrashSource);
            if (exceptionMessageM69785a.mCrashSource == 2) {
                try {
                    C15637y.delete(file.getPath());
                    C15637y.delete(file3.getPath());
                    C15637y.delete(file4.getPath());
                    C15637y.delete(file2.getPath());
                    C15637y.delete(file5.getPath());
                    C15637y.delete(file6.getPath());
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C15637y.delete(((File) it.next()).getPath());
                    }
                    C15325g.m69832G(AbstractC15282b.sBackupDir);
                    return;
                } catch (Throwable th2) {
                    C14994c.printStackTraceOnly(th2);
                    return;
                }
            }
            this.mUploader.mo69618a(exceptionMessageM69785a, countDownLatch);
            C14994c.m68247d("ExceptionJavaCrashReporter", " java crash 不上传文件");
            try {
                C15637y.delete(file.getPath());
                C15637y.delete(file3.getPath());
                C15637y.delete(file4.getPath());
                C15637y.delete(file2.getPath());
                C15637y.delete(file5.getPath());
                C15637y.delete(file6.getPath());
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C15637y.delete(((File) it2.next()).getPath());
                }
                C15325g.m69832G(AbstractC15282b.sBackupDir);
            } catch (Throwable th3) {
                C14994c.printStackTraceOnly(th3);
            }
        } catch (Throwable th4) {
            try {
                C14994c.printStackTraceOnly(th4);
                C15325g.m69868x(th4);
                try {
                    C15637y.delete(file.getPath());
                    C15637y.delete(file3.getPath());
                    C15637y.delete(file4.getPath());
                    C15637y.delete(file2.getPath());
                    C15637y.delete(file5.getPath());
                    C15637y.delete(file6.getPath());
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        C15637y.delete(((File) it3.next()).getPath());
                    }
                    C15325g.m69832G(AbstractC15282b.sBackupDir);
                } catch (Throwable th5) {
                    C14994c.printStackTraceOnly(th5);
                }
            } finally {
                try {
                    C15637y.delete(file.getPath());
                    C15637y.delete(file3.getPath());
                    C15637y.delete(file4.getPath());
                    C15637y.delete(file2.getPath());
                    C15637y.delete(file5.getPath());
                    C15637y.delete(file6.getPath());
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        C15637y.delete(((File) it4.next()).getPath());
                    }
                    C15325g.m69832G(AbstractC15282b.sBackupDir);
                } catch (Throwable th6) {
                    C14994c.printStackTraceOnly(th6);
                }
            }
        }
    }
}
