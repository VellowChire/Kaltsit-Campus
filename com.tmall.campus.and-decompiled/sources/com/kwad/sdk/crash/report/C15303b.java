package com.kwad.sdk.crash.report;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.C15267e;
import com.kwad.sdk.crash.model.message.AnrExceptionMessage;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.crash.utils.C15325g;
import com.kwad.sdk.utils.C15637y;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15303b extends AbstractC15305d {
    @Override // com.kwad.sdk.crash.report.AbstractC15305d
    /* JADX INFO: renamed from: a */
    public final ExceptionMessage mo69768a(@NonNull File file, File file2, File file3, File file4, File file5) throws Throwable {
        C14994c.m68247d("AnrReporter", "AnrReporter parseExceptionInfo basePath=" + file5.getPath());
        AnrExceptionMessage anrExceptionMessageM69765C = m69765C(file2);
        try {
            anrExceptionMessageM69765C.mReason = m69764B(file5);
            m69766a(anrExceptionMessageM69765C, file);
            m69781a(file4, anrExceptionMessageM69765C);
            C15325g.m69846a(file, (CharSequence) anrExceptionMessageM69765C.toString(), true);
            C15325g.m69861d(file3, file);
            file.renameTo(file3);
            anrExceptionMessageM69765C.toString();
            File file6 = new File(file5, "meminfo");
            if (file6.exists()) {
                anrExceptionMessageM69765C.mDumpsys = C15637y.m71454Y(file6);
            }
        } catch (Exception e) {
            C14994c.m68249e("AnrReporter", Log.getStackTraceString(e));
            this.mErrorMessage += e + "\n";
        }
        if (!TextUtils.isEmpty(this.mErrorMessage)) {
            anrExceptionMessageM69765C.mErrorMessage += this.mErrorMessage;
        }
        return anrExceptionMessageM69765C;
    }

    /* JADX INFO: renamed from: B */
    private String m69764B(File file) {
        File file2 = new File(file, "anr_reason");
        String strM71454Y = "";
        if (file2.exists()) {
            try {
                strM71454Y = C15637y.m71454Y(file2);
            } catch (IOException e) {
                this.mErrorMessage += e + "\n";
            }
            C15637y.m71452W(file2);
        }
        return strM71454Y;
    }

    /* JADX INFO: renamed from: C */
    private AnrExceptionMessage m69765C(File file) {
        String strM71454Y;
        try {
            strM71454Y = C15637y.m71454Y(file);
        } catch (IOException e) {
            this.mErrorMessage += e + "\n";
            strM71454Y = null;
        }
        AnrExceptionMessage anrExceptionMessage = new AnrExceptionMessage();
        if (strM71454Y != null) {
            try {
                anrExceptionMessage.parseJson(new JSONObject(strM71454Y));
            } catch (Exception e2) {
                this.mErrorMessage += e2 + "\n";
            }
        }
        C15637y.m71452W(file);
        return anrExceptionMessage;
    }

    /* JADX INFO: renamed from: a */
    private void m69766a(AnrExceptionMessage anrExceptionMessage, File file) throws Throwable {
        String strM69863gI = C15325g.m69863gI(file.getName());
        anrExceptionMessage.mLogUUID = strM69863gI;
        anrExceptionMessage.mIndex = C15325g.getIndex(strM69863gI);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                boolean z = false;
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        if (!z && line.startsWith("\"main\" prio")) {
                            sb2.append(line);
                            sb2.append('\n');
                            String[] strArrSplit = line.split("\\s+");
                            anrExceptionMessage.mThreadStatus = strArrSplit[strArrSplit.length - 1];
                            z = true;
                        } else if (!z) {
                            continue;
                        } else {
                            if (line.length() == 0) {
                                break;
                            }
                            if (line.startsWith("  |")) {
                                sb2.append(line);
                                sb2.append('\n');
                            } else {
                                sb.append(line);
                                sb.append('\n');
                            }
                        }
                    } catch (FileNotFoundException e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        this.mErrorMessage += e + "\n";
                        C15320b.closeQuietly(bufferedReader);
                    } catch (IOException e2) {
                        e = e2;
                        bufferedReader = bufferedReader2;
                        this.mErrorMessage += e + "\n";
                        C15320b.closeQuietly(bufferedReader);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        C15320b.closeQuietly(bufferedReader);
                        throw th;
                    }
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
        if (sb.length() > 1) {
            anrExceptionMessage.mCrashDetail = sb.substring(0, sb.length() - 1);
        }
        if (TextUtils.isEmpty(anrExceptionMessage.mCrashDetail)) {
            anrExceptionMessage.mCrashSource = 0;
        } else if (m69767gC(anrExceptionMessage.mCrashDetail)) {
            anrExceptionMessage.mCrashSource = 1;
        } else {
            anrExceptionMessage.mCrashSource = 2;
        }
        C14994c.m68247d("AnrReporter", " message.mCrashSource=" + anrExceptionMessage.mCrashSource + "message.mCrashDetail = " + anrExceptionMessage.mCrashDetail);
        if (sb2.length() > 1) {
            anrExceptionMessage.mThreadDetail = sb2.substring(0, sb2.length() - 1);
        }
    }

    /* JADX INFO: renamed from: gC */
    private static boolean m69767gC(@NonNull String str) {
        for (String str2 : C15267e.m69696Qd().m69697Qe()) {
            if (str.contains(str2)) {
                C14994c.m68247d("AnrReporter", " tag=" + str2);
                return true;
            }
        }
        return false;
    }
}
