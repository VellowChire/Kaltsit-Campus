package com.kwad.sdk.crash.report;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.message.Backtrace;
import com.kwad.sdk.crash.message.NativeBackTraceElement;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.model.message.NativeExceptionMessage;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.crash.utils.C15325g;
import com.kwad.sdk.utils.C15637y;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C15308g extends AbstractC15305d {
    public static final Pattern bfJ = Pattern.compile("(.*)\\s\\(tid=(\\d+), index=(\\d+)*");
    public static final Pattern bfK = Pattern.compile("\\sd+\\spc");

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        r0 = r5.group(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r0 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        r4.setSignal(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        r0 = r5.group(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r0 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        r4.setCode(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        r0 = r5.group(5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r0 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        r4.setFaultAddr(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        if (r0.equals("--------") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        r0 = java.lang.Boolean.TRUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        r0 = java.lang.Boolean.FALSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        r4.setManuallyKill(r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        r0 = r5.group(7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        if (r0 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        r4.setThreadName(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006f, code lost:
    
        r5 = r5.group(6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
    
        if (r5 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        r4.setTid(java.lang.Integer.parseInt(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m69788a(NativeExceptionMessage nativeExceptionMessage, File file) {
        if (!file.exists()) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return;
                }
                Matcher matcher = m69784gD("Fatal signal (\\d+) \\((\\w+)\\), code (-*\\d+) \\((\\w+)\\), fault addr (-*\\w*) in tid (\\d+) \\((.*)\\), pid (\\d+).*").matcher(line);
                if (matcher.lookingAt() && matcher.groupCount() >= 8) {
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            this.mErrorMessage += e.getMessage() + "\n";
        }
    }

    @Override // com.kwad.sdk.crash.report.AbstractC15305d
    /* JADX INFO: renamed from: a */
    public final ExceptionMessage mo69768a(@NonNull File file, File file2, File file3, File file4, File file5) {
        File file6 = new File(file5, "java_backtrace");
        new File(file5, "all_java_backtrace");
        File file7 = new File(file5, "maps");
        NativeExceptionMessage nativeExceptionMessageM69787E = m69787E(file2);
        try {
            m69789a(nativeExceptionMessageM69787E, file, file6, file7, false);
            if (nativeExceptionMessageM69787E.mTid == 0) {
                m69788a(nativeExceptionMessageM69787E, new File(file5, "debug"));
            }
            File file8 = new File(file5, ".minfo");
            if (file8.exists()) {
                nativeExceptionMessageM69787E.mDumpsys = C15637y.m71454Y(file8);
            } else {
                C14994c.m68256w("NativeCrashReporter", "memory file not exist:" + file8.getName());
            }
        } catch (Exception e) {
            C14994c.m68256w("NativeCrashReporter", Log.getStackTraceString(e));
            C14994c.printStackTraceOnly(e);
            this.mErrorMessage += e + "\n";
        }
        TextUtils.isEmpty(this.mErrorMessage);
        return nativeExceptionMessageM69787E;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m69789a(NativeExceptionMessage nativeExceptionMessage, File file, File file2, File file3, boolean z) {
        int i;
        nativeExceptionMessage.mLogUUID = C15325g.m69863gI(file.getParentFile().getName());
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        Backtrace backtrace = new Backtrace();
        Backtrace backtrace2 = new Backtrace();
        C14994c.m68249e("NativeCrashReporter", "parseDumpFile: " + file.getPath());
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        loop0: while (true) {
            boolean z5 = false;
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break loop0;
                        }
                        if (!TextUtils.isEmpty(line)) {
                            if (z2) {
                                try {
                                    if (line.startsWith("--------- log ")) {
                                        m69791a(bufferedReader, nativeExceptionMessage);
                                        break loop0;
                                    }
                                } catch (Exception e) {
                                    C14994c.m68256w("NativeCrashReporter", Log.getStackTraceString(e));
                                }
                            }
                            if (z3) {
                                try {
                                    if (line.startsWith("memory map")) {
                                        try {
                                            m69792a(bufferedReader, file3);
                                            z2 = true;
                                            z3 = false;
                                            break;
                                        } catch (Exception e2) {
                                            e = e2;
                                            C14994c.m68256w("NativeCrashReporter", Log.getStackTraceString(e));
                                            if (z4) {
                                            }
                                            if (line.startsWith("other threads")) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            }
                            if (z4 || !line.startsWith("backtrace:")) {
                                if (line.startsWith("other threads")) {
                                    z5 = false;
                                }
                                if (!z5) {
                                    if (line.trim().isEmpty()) {
                                        continue;
                                    } else {
                                        try {
                                        } catch (Exception e4) {
                                            C14994c.m68256w("NativeCrashReporter", Log.getStackTraceString(e4));
                                        }
                                        if (line.contains("allocated by")) {
                                            m69794a(line, bufferedReader, nativeExceptionMessage);
                                        } else {
                                            if (line.length() < 16 || line.startsWith("###### ending of java stack trace ######")) {
                                                break;
                                            }
                                            try {
                                                m69793a(line, backtrace);
                                            } catch (Exception e5) {
                                                C14994c.m68256w("NativeCrashReporter", Log.getStackTraceString(e5));
                                            }
                                            sb.append(line);
                                            sb.append('\n');
                                        }
                                    }
                                } else if (!z4 && line.startsWith("*** ***")) {
                                    m69790a(nativeExceptionMessage, line, sb2);
                                    z4 = true;
                                }
                            } else {
                                z4 = false;
                                z5 = true;
                            }
                        }
                    } catch (IOException e6) {
                        this.mErrorMessage += e6 + "\n";
                    }
                } finally {
                    C15320b.closeQuietly(bufferedReader);
                }
            }
            z3 = true;
        }
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file2));
            while (true) {
                String line2 = bufferedReader2.readLine();
                if (line2 == null) {
                    break;
                }
                if (!line2.trim().isEmpty()) {
                    sb.append("    ");
                    sb.append(line2);
                    sb.append('\n');
                    m69783a(line2, backtrace2, false);
                }
            }
        } catch (Exception e7) {
            C14994c.m68256w("NativeCrashReporter", Log.getStackTraceString(e7));
            this.mErrorMessage += "$e\n";
        }
        nativeExceptionMessage.mJavaBacktrace = backtrace2.toJson().toString();
        nativeExceptionMessage.mNativeBacktrace = backtrace.toJson().toString();
        if (sb.length() > 1) {
            i = 0;
            nativeExceptionMessage.mCrashDetail = sb.substring(0, sb.length() - 1);
        } else {
            i = 0;
        }
        if (sb2.length() > 1) {
            nativeExceptionMessage.mRegister = sb2.substring(i, sb2.length() - 1);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m69794a(String str, BufferedReader bufferedReader, NativeExceptionMessage nativeExceptionMessage) throws IOException {
        StringBuilder sb = new StringBuilder();
        Backtrace backtrace = new Backtrace();
        StringBuilder sb2 = new StringBuilder();
        Backtrace backtrace2 = new Backtrace();
        boolean zStartsWith = str.startsWith("de");
        if (zStartsWith) {
            sb2.append(str);
            sb2.append("\n");
        } else {
            sb.append(str);
            sb.append("\n");
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null || TextUtils.isEmpty(line)) {
                break;
            } else {
                m69793a(line, zStartsWith ? backtrace2 : backtrace);
            }
        }
        if (zStartsWith) {
            nativeExceptionMessage.setGwpAsanDeallocationThread(sb2.toString());
            nativeExceptionMessage.setGwpAsanDeallocationBacktrace(backtrace2.toJson().toString());
        } else {
            nativeExceptionMessage.setGwpAsanAllocationThread(sb.toString());
            nativeExceptionMessage.setGwpAsanAllocationBacktrace(backtrace.toJson().toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m69793a(String str, Backtrace backtrace) {
        String strGroup;
        if (backtrace.mFrame > 256) {
            return;
        }
        NativeBackTraceElement nativeBackTraceElement = new NativeBackTraceElement(str, backtrace.mFrame);
        Matcher matcher = m69784gD(".*#\\d+\\s+pc\\s+(\\w+)\\s+.*?([^/]+\\.so)(?:\\s+\\(offset\\s+\\w+\\))?(?:\\s+\\((.*?)\\+\\d+\\))?(\\s+\\(BuildId:\\s+(\\b\\w+)\\))?").matcher(str);
        Matcher matcher2 = m69784gD(".*#\\d+\\s+pc\\s+(\\w+)\\s+.*?([^/]+)\\s+\\((.*?)\\+\\d+\\)\\s+\\(BuildId:\\s+(\\b\\w+)\\)").matcher(str);
        Matcher matcher3 = m69784gD(".*#\\d+\\s+pc\\s+(\\w+)\\s+.*-cache.*\\(offset\\s+\\w+\\)\\s+\\((.*?)\\+\\d+\\)").matcher(str);
        if (matcher.lookingAt() && matcher.groupCount() >= 5) {
            nativeBackTraceElement.setPc(matcher.group(1));
            nativeBackTraceElement.setFileName(matcher.group(2));
            String strGroup2 = matcher.group(3);
            if (!TextUtils.isEmpty(strGroup2)) {
                if (m69784gD(".*(Mterp|ExecuteMterp|(art::|_ZN3art11)(interpreter|.*Invoke)|art_?interpreter|art_?quick|ZN3art9ArtMethod6Invoke|art::ArtMethod::Invoke).*").matcher(strGroup2).lookingAt()) {
                    nativeBackTraceElement.setNeedClustering(false);
                    return;
                }
                Matcher matcher4 = m69784gD("[^\\[(<\\]]+").matcher(strGroup2);
                if (matcher4.lookingAt()) {
                    Matcher matcher5 = m69784gD(".*(\\b\\w+)").matcher(matcher4.group());
                    if (matcher5.lookingAt() && matcher.groupCount() > 0 && (strGroup = matcher5.group(1)) != null) {
                        nativeBackTraceElement.setMethodName(strGroup);
                    }
                }
                if (nativeBackTraceElement.getMethodName() == null) {
                    nativeBackTraceElement.setMethodName(strGroup2);
                }
            }
            String strGroup3 = matcher.group(5);
            if (strGroup3 != null) {
                nativeBackTraceElement.setBuildId(strGroup3);
            }
        } else if (matcher2.lookingAt() && matcher2.groupCount() >= 4) {
            nativeBackTraceElement.setPc(matcher2.group(1));
            nativeBackTraceElement.setFileName(matcher2.group(2));
            String strGroup4 = matcher2.group(3);
            if (strGroup4 != null) {
                nativeBackTraceElement.setMethodName(strGroup4);
            }
            String strGroup5 = matcher2.group(4);
            if (strGroup5 != null) {
                nativeBackTraceElement.setBuildId(strGroup5);
            }
        } else {
            if (!matcher3.lookingAt() || matcher3.groupCount() < 2) {
                return;
            }
            nativeBackTraceElement.setPc(matcher3.group(1));
            nativeBackTraceElement.setFileName("jit-code-cache");
            String strGroup6 = matcher3.group(2);
            if (strGroup6 != null) {
                nativeBackTraceElement.setMethodName(strGroup6);
            }
        }
        backtrace.setFrame(backtrace.getFrame() + 1);
        backtrace.getBacktraces().add(nativeBackTraceElement);
    }

    /* JADX INFO: renamed from: a */
    private static void m69792a(BufferedReader bufferedReader, File file) throws IOException {
        boolean zExists = file.exists();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null || line.startsWith("---")) {
                return;
            }
            if (!zExists) {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, true));
                bufferedWriter.write(line);
                bufferedWriter.newLine();
                bufferedWriter.close();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m69791a(BufferedReader bufferedReader, ExceptionMessage exceptionMessage) throws IOException {
        boolean z = false;
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return;
            }
            if (!z && line.contains("JNI DETECTED ERROR IN APPLICATION")) {
                exceptionMessage.mJNIError = line.substring(line.indexOf("JNI DETECTED ERROR IN APPLICATION"));
                z = true;
            } else if (line.contains("Waiting for a blocking GC ") || line.contains("WaitForGcToComplete")) {
                if (TextUtils.isEmpty(exceptionMessage.mGCInfo)) {
                    exceptionMessage.mGCInfo = line + "\n";
                } else {
                    exceptionMessage.mGCInfo += line + "\n";
                }
            } else if (line.contains("dvm_lock_sample")) {
                if (TextUtils.isEmpty(exceptionMessage.mLockInfo)) {
                    exceptionMessage.mLockInfo = line + "\n";
                } else {
                    exceptionMessage.mLockInfo += line + "\n";
                }
            } else if (line.contains("Long monitor")) {
                if (TextUtils.isEmpty(exceptionMessage.mMonitorInfo)) {
                    exceptionMessage.mMonitorInfo = line + "\n";
                } else {
                    exceptionMessage.mMonitorInfo += line + "\n";
                }
            } else if (line.contains("Slow Looper")) {
                if (TextUtils.isEmpty(exceptionMessage.mSlowLooper)) {
                    exceptionMessage.mSlowLooper = line + "\n";
                } else {
                    exceptionMessage.mSlowLooper += line + "\n";
                }
            } else if (line.contains("Slow Operation")) {
                if (TextUtils.isEmpty(exceptionMessage.mSlowOperation)) {
                    exceptionMessage.mSlowOperation = line + "\n";
                } else {
                    exceptionMessage.mSlowOperation += line + "\n";
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m69790a(NativeExceptionMessage nativeExceptionMessage, String str, StringBuilder sb) {
        if (str.startsWith("Build fingerprint: ")) {
            nativeExceptionMessage.mFingerprint = str.substring(19);
            return;
        }
        if (str.startsWith("Revision: ")) {
            nativeExceptionMessage.mRevision = str.substring(10);
            return;
        }
        if (str.startsWith("ABI: ")) {
            nativeExceptionMessage.mAbi = str.substring(5);
            return;
        }
        if (str.startsWith("Current UTC: ")) {
            nativeExceptionMessage.mCurrentTimeStamp = Long.parseLong(str.substring(13));
            return;
        }
        if (str.startsWith("Abort message: ")) {
            nativeExceptionMessage.mAbortMsg = str.substring(15);
            return;
        }
        if (str.startsWith("    r") || str.startsWith("    ip") || str.startsWith("    x") || str.startsWith("    sp")) {
            sb.append(str);
            sb.append('\n');
            return;
        }
        if (str.startsWith("pid: ")) {
            String[] strArrSplit = str.split("\\s+");
            if (strArrSplit.length < 9) {
                return;
            }
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < strArrSplit.length; i4++) {
                if ("name:".equals(strArrSplit[i4])) {
                    i = i4;
                } else if (">>>".equals(strArrSplit[i4])) {
                    i2 = i4;
                } else if ("<<<".equals(strArrSplit[i4])) {
                    i3 = i4;
                }
            }
            StringBuilder sb2 = new StringBuilder();
            int i5 = i + 1;
            sb2.append(strArrSplit[i5]);
            while (true) {
                i5++;
                if (i5 >= i2) {
                    break;
                }
                sb2.append(TextNode.PADDING_TEXT);
                sb2.append(strArrSplit[i5]);
            }
            nativeExceptionMessage.mThreadName = sb2.toString();
            sb2.setLength(0);
            int i6 = i2 + 1;
            sb2.append(strArrSplit[i6]);
            while (true) {
                i6++;
                if (i6 < i3) {
                    sb2.append(TextNode.PADDING_TEXT);
                    sb2.append(strArrSplit[i6]);
                } else {
                    nativeExceptionMessage.mProcessName = sb2.toString();
                    return;
                }
            }
        } else if (str.startsWith("signal ")) {
            String[] strArrSplit2 = str.split("\\s+");
            if (strArrSplit2.length >= 9) {
                nativeExceptionMessage.mSignal = C15325g.m69864gJ(strArrSplit2[2]);
                nativeExceptionMessage.mCode = C15325g.m69864gJ(strArrSplit2[5]);
                nativeExceptionMessage.mFaultAddr = strArrSplit2[strArrSplit2.length - 1];
                nativeExceptionMessage.mManuallyKill = "--------".equals(strArrSplit2[strArrSplit2.length + (-1)]) ? "True" : "False";
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private NativeExceptionMessage m69787E(File file) {
        String strM71454Y;
        try {
            strM71454Y = C15637y.m71454Y(file);
        } catch (IOException e) {
            this.mErrorMessage += e + "\n";
            strM71454Y = null;
        }
        NativeExceptionMessage nativeExceptionMessage = new NativeExceptionMessage();
        if (strM71454Y != null) {
            try {
                nativeExceptionMessage.parseJson(new JSONObject(strM71454Y));
            } catch (Exception e2) {
                this.mErrorMessage += e2 + "\n";
            }
        }
        C15637y.m71452W(file);
        return nativeExceptionMessage;
    }
}
