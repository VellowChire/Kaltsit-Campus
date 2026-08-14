package com.octopus.p1217a;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.mobile.auth.gatewayauth.Constant;
import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.p1232d.p1256b.C17175d;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.p1232d.p1256b.C17179h;
import com.octopus.p1218ad.p1232d.p1256b.C17180i;
import com.p1574uc.crashsdk.export.LogType;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.HTTP;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.octopus.a.a */
/* JADX INFO: compiled from: CrashHandler.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17072a implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    private static C17072a f62249a;

    /* JADX INFO: renamed from: b */
    private Thread.UncaughtExceptionHandler f62250b;

    /* JADX INFO: renamed from: c */
    private Context f62251c;

    private C17072a() {
    }

    /* JADX INFO: renamed from: a */
    public static C17072a m73404a() {
        if (f62249a == null) {
            f62249a = new C17072a();
        }
        return f62249a;
    }

    /* JADX INFO: renamed from: a */
    public void m73412a(Context context) {
        this.f62251c = context.getApplicationContext();
        this.f62250b = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th) {
        try {
            m73409a(th);
            Thread.sleep(1000L);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f62250b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            Process.killProcess(Process.myPid());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m73408a(String str, boolean z) {
        String str2;
        try {
            if (this.f62251c == null) {
                this.f62251c = C17306q.m75560a().m75598l();
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("appId", C17306q.m75560a().m75596j());
            jSONObject.put("packageName", this.f62251c.getPackageName());
            jSONObject.put("versionName", C17180i.m74480e(this.f62251c));
            jSONObject.put("versionCode", C17180i.m74485h(this.f62251c) + "");
            jSONObject.put("sdkVersion", "2.6.5.7");
            jSONObject.put("sdkTag", "OctopusAd");
            jSONObject2.put("oaid", Octopus.getOaid(this.f62251c));
            jSONObject2.put("osVersion", Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT);
            jSONObject2.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, Build.MANUFACTURER);
            jSONObject2.put("model", Build.MODEL);
            jSONObject2.put("cpu", Build.CPU_ABI);
            jSONObject.put("device", jSONObject2);
            jSONObject.put("crashType", z ? "native" : LogType.JAVA_TYPE);
            jSONObject.put("crashMessage", str);
            String strM75601o = C17306q.m75560a().m75601o();
            if (z) {
                str2 = strM75601o + "/sdk/soCrashReport";
            } else {
                str2 = strM75601o + "/sdk/crashReport";
            }
            C17175d.m74447a(str2, jSONObject.toString().getBytes());
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m73409a(Throwable th) {
        if (th == null) {
            return;
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
            cause.printStackTrace(printWriter);
        }
        printWriter.close();
        m73410b(stringWriter.toString(), false);
    }

    /* JADX INFO: renamed from: b */
    private void m73410b(final String str, final boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        new Thread(new Runnable() { // from class: com.octopus.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C17072a.this.m73411c(str, z);
                } catch (Throwable th) {
                    C17177f.m74450a("CrashHandler", "A Throwable Caught", th);
                }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m73411c(String str, boolean z) {
        if (str.contains("com.octopus.ad")) {
            m73408a(str, z);
            if (z) {
                return;
            }
            m73407a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m73407a(String str) {
        try {
            if (!Environment.getExternalStorageState().equals("mounted")) {
                Log.e("CrashHandler", "sdcard unmounted,skip dump exception");
                return;
            }
            Context context = this.f62251c;
            if (context == null) {
                return;
            }
            File fileM74460a = C17179h.m74460a(context);
            C17177f.m74449a("OctopusAd", "CrashHandler storagePath == " + fileM74460a);
            if (fileM74460a != null) {
                String str2 = fileM74460a.getPath() + "/Octopus/log/";
                File file = new File(str2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                String str3 = new SimpleDateFormat("yyyy-MM-dd HH:MM:SS").format(new Date(System.currentTimeMillis()));
                File file2 = new File(str2 + "crash_" + str3 + ".trace");
                file2.createNewFile();
                FileWriter fileWriter = new FileWriter(file2, true);
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                bufferedWriter.write(str3);
                bufferedWriter.write(HTTP.CRLF);
                bufferedWriter.write("------------------crash----------------------");
                bufferedWriter.write(HTTP.CRLF);
                bufferedWriter.write(str);
                bufferedWriter.write(HTTP.CRLF);
                bufferedWriter.write("-------------------end-----------------------");
                bufferedWriter.newLine();
                bufferedWriter.close();
                fileWriter.close();
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m73413b() {
        try {
            if (this.f62251c == null) {
                this.f62251c = C17306q.m75560a().m75598l();
            }
            File filesDir = this.f62251c.getFilesDir();
            if (filesDir != null) {
                File[] fileArrListFiles = new File(filesDir.getPath() + "/octopus-crash/").listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (file.exists()) {
                            m73410b(m73405a(file), true);
                            file.delete();
                        }
                    }
                }
            }
        } catch (Exception e) {
            C17177f.m74453d("OctopusAd", "Catch An Exception: " + e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a A[Catch: Exception -> 0x0086, TryCatch #7 {Exception -> 0x0086, blocks: (B:34:0x0082, B:38:0x008a, B:40:0x008f), top: B:61:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008f A[Catch: Exception -> 0x0086, TRY_LEAVE, TryCatch #7 {Exception -> 0x0086, blocks: (B:34:0x0082, B:38:0x008a, B:40:0x008f), top: B:61:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a8 A[Catch: Exception -> 0x00a4, TryCatch #9 {Exception -> 0x00a4, blocks: (B:46:0x00a0, B:50:0x00a8, B:52:0x00ad), top: B:63:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ad A[Catch: Exception -> 0x00a4, TRY_LEAVE, TryCatch #9 {Exception -> 0x00a4, blocks: (B:46:0x00a0, B:50:0x00a8, B:52:0x00ad), top: B:63:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m73405a(File file) throws Throwable {
        ?? r8;
        BufferedReader bufferedReader;
        FileInputStream fileInputStream;
        Exception e;
        ?? inputStreamReader;
        StringBuilder sb;
        StringBuilder sb2 = new StringBuilder();
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
            r8 = 0;
            bufferedReader = null;
            if (fileInputStream2 != null) {
            }
            if (r8 != 0) {
            }
            if (bufferedReader != null) {
            }
            throw th;
        }
        try {
            inputStreamReader = new InputStreamReader(fileInputStream);
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                sb2.append(line);
                                sb2.append(HTTP.CRLF);
                            } else {
                                try {
                                    break;
                                } catch (Exception e3) {
                                    e = e3;
                                    sb = new StringBuilder();
                                    sb.append("Catch An Exception: ");
                                    sb.append(e.getMessage());
                                    C17177f.m74453d("OctopusAd", sb.toString());
                                }
                            }
                        } catch (Exception e4) {
                            e = e4;
                            C17177f.m74453d("OctopusAd", "Catch An Exception: " + e.getMessage());
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception e5) {
                                    e = e5;
                                    sb = new StringBuilder();
                                    sb.append("Catch An Exception: ");
                                    sb.append(e.getMessage());
                                    C17177f.m74453d("OctopusAd", sb.toString());
                                }
                            }
                            if (inputStreamReader != 0) {
                                inputStreamReader.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream;
                        r8 = inputStreamReader;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e6) {
                                C17177f.m74453d("OctopusAd", "Catch An Exception: " + e6.getMessage());
                                throw th;
                            }
                        }
                        if (r8 != 0) {
                            r8.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                }
                fileInputStream.close();
                inputStreamReader.close();
                bufferedReader.close();
            } catch (Exception e7) {
                bufferedReader = null;
                e = e7;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
                fileInputStream2 = fileInputStream;
                r8 = inputStreamReader;
                if (fileInputStream2 != null) {
                }
                if (r8 != 0) {
                }
                if (bufferedReader != null) {
                }
                throw th;
            }
        } catch (Exception e8) {
            e = e8;
            bufferedReader = null;
            e = e;
            inputStreamReader = bufferedReader;
            C17177f.m74453d("OctopusAd", "Catch An Exception: " + e.getMessage());
            if (fileInputStream != null) {
            }
            if (inputStreamReader != 0) {
            }
            if (bufferedReader != null) {
            }
            return sb2.toString();
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = 0;
            bufferedReader = null;
        }
        return sb2.toString();
    }
}
