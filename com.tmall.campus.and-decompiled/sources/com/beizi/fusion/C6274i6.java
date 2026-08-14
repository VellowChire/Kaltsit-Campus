package com.beizi.fusion;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.beizi.fusion.model.ResponseInfo;
import com.mobile.auth.gatewayauth.Constant;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.HTTP;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.i6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6274i6 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: c */
    private static C6274i6 f24543c = new C6274i6();

    /* JADX INFO: renamed from: a */
    private Thread.UncaughtExceptionHandler f24544a;

    /* JADX INFO: renamed from: b */
    private Context f24545b;

    /* JADX INFO: renamed from: com.beizi.fusion.i6$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Throwable f24546a;

        public a(Throwable th) {
            this.f24546a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            C6274i6.this.m22069b(this.f24546a);
            Looper.loop();
        }
    }

    private C6274i6() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m22069b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
            cause.printStackTrace(printWriter);
        }
        printWriter.close();
        String string = stringWriter.toString();
        m22066a(string);
        m22068b(string);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            m22067a(th);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f24544a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            Process.killProcess(Process.myPid());
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6274i6 m22064a() {
        return f24543c;
    }

    /* JADX INFO: renamed from: a */
    public void m22070a(Context context) {
        this.f24544a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.f24545b = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    private void m22066a(String str) {
        String strM21597a;
        String strM23494a;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("appId", C6508q1.m23854i().m23867c());
            jSONObject.put("packageName", this.f24545b.getPackageName());
            jSONObject.put("versionName", AbstractC6670vo.m25118l(this.f24545b));
            jSONObject.put("versionCode", String.valueOf(AbstractC6670vo.m25117k(this.f24545b)));
            jSONObject.put("sdkVersion", "5.5.0.3");
            jSONObject2.put("osVersion", Build.VERSION.RELEASE + "_" + Build.VERSION.SDK_INT);
            jSONObject2.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, Build.MANUFACTURER);
            jSONObject2.put("model", Build.MODEL);
            jSONObject.put("device", jSONObject2);
            jSONObject.put("crashMessage", str);
            if (!TextUtils.isEmpty(ResponseInfo.getInstance(this.f24545b).getCrashUrl()) && ResponseInfo.getInstance(this.f24545b).getCrashUrl().startsWith("http")) {
                strM21597a = ResponseInfo.getInstance(this.f24545b).getCrashUrl();
            } else {
                strM21597a = AbstractC6243h3.m21597a(BeiZis.getTransferProtocol() ? "aHR0cHM6Ly9hcGktaHRwLmJlaXppLmJpei9tYi9zZGsvY3Jhc2gvdjE=" : "aHR0cDovL2FwaS5odHAuYWQtc2NvcGUuY29tLmNuOjQ1NjAwL21iL3Nkay9jcmFzaC92MQ==");
                if (TextUtils.isEmpty(strM21597a)) {
                    return;
                }
            }
            if (TextUtils.isEmpty(strM21597a) || (strM23494a = AbstractC6460o9.m23494a(strM21597a, jSONObject.toString().getBytes())) == null) {
                return;
            }
            AbstractC6396mh.m23008a("lance", "post:" + strM23494a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m22068b(String str) {
        try {
            Context context = this.f24545b;
            if (context == null) {
                return;
            }
            File fileM22525b = AbstractC6327k4.m22525b(context);
            AbstractC6396mh.m23008a("BeiZis", "CrashHandler storagePath == " + fileM22525b);
            if (fileM22525b != null) {
                String str2 = fileM22525b.getPath() + "/Beizi/log/";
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
        } catch (Exception unused) {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        AbstractC6396mh.m23008a("lance", "writeLog ok");
    }

    /* JADX INFO: renamed from: a */
    private boolean m22067a(Throwable th) {
        if (th == null) {
            return false;
        }
        new Thread(new a(th)).start();
        try {
            Thread.sleep(1000L);
            return true;
        } catch (InterruptedException e) {
            e.printStackTrace();
            return true;
        }
    }
}
