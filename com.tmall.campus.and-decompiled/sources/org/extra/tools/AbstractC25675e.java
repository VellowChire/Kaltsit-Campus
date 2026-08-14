package org.extra.tools;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.alibaba.fastjson.support.spring.FastJsonJsonView;
import com.kuaishou.weapon.p887p0.C12995g;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;
import org.libpag.PAG;

/* JADX INFO: renamed from: org.extra.tools.e */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC25675e {

    /* JADX INFO: renamed from: a */
    public static final AtomicReference f78526a = new AtomicReference(b.Unreported);

    /* JADX INFO: renamed from: org.extra.tools.e$a */
    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            AbstractC25675e.m86693d();
        }
    }

    /* JADX INFO: renamed from: org.extra.tools.e$b */
    public enum b {
        Unreported,
        Reporting,
        Reported
    }

    /* JADX INFO: renamed from: b */
    public static String m86690b() {
        return new SimpleDateFormat("yyyy-MM").format(new Date());
    }

    /* JADX INFO: renamed from: c */
    public static void m86692c() {
        ThreadPoolExecutor threadPoolExecutor;
        Throwable th;
        AtomicReference atomicReference = f78526a;
        if (atomicReference.get() != b.Unreported) {
            return;
        }
        atomicReference.set(b.Reporting);
        try {
            threadPoolExecutor = new ThreadPoolExecutor(2, 4, 1L, TimeUnit.SECONDS, new ArrayBlockingQueue(2));
        } catch (Throwable th2) {
            threadPoolExecutor = null;
            th = th2;
        }
        try {
            threadPoolExecutor.execute(new a());
        } catch (Throwable th3) {
            th = th3;
            try {
                th.printStackTrace();
            } finally {
                threadPoolExecutor.shutdown();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m86693d() {
        Context contextM86679a = AbstractC25671a.m86679a();
        if (contextM86679a == null) {
            f78526a.set(b.Unreported);
            return;
        }
        String strSDKVersion = PAG.SDKVersion();
        if (TextUtils.isEmpty(strSDKVersion)) {
            f78526a.set(b.Unreported);
            return;
        }
        SharedPreferences sharedPreferences = contextM86679a.getSharedPreferences("pag_reporter", 0);
        String string = "";
        String string2 = sharedPreferences.getString("last_pag_version", "");
        String string3 = sharedPreferences.getString("pag_report_time", "");
        String strM86690b = m86690b();
        if (strSDKVersion.equals(string2) && strM86690b.equals(string3)) {
            f78526a.set(b.Reported);
            return;
        }
        String packageName = contextM86679a.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            f78526a.set(b.Unreported);
            return;
        }
        PackageManager packageManager = contextM86679a.getPackageManager();
        try {
            string = packageManager.getPackageInfo(packageName, 0).applicationInfo.loadLabel(packageManager).toString();
        } catch (Throwable unused) {
        }
        if (packageManager.checkPermission(C12995g.f54640a, packageName) != 0) {
            f78526a.set(b.Unreported);
        } else {
            if (!m86689a(strSDKVersion, string, packageName, string2)) {
                f78526a.set(b.Unreported);
                return;
            }
            sharedPreferences.edit().putString("last_pag_version", strSDKVersion).apply();
            sharedPreferences.edit().putString("pag_report_time", strM86690b).apply();
            f78526a.set(b.Reported);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86689a(String str, String str2, String str3, String str4) {
        boolean z = false;
        try {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL("https://otheve.beacon.qq.com/analytics/v2_upload").openConnection();
            httpsURLConnection.setConnectTimeout(2000);
            httpsURLConnection.setReadTimeout(5000);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setRequestProperty("Content-Type", FastJsonJsonView.DEFAULT_CONTENT_TYPE);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpsURLConnection.getOutputStream(), "UTF-8");
            BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
            bufferedWriter.write(m86691b(str, str2, str3, str4));
            bufferedWriter.flush();
            bufferedWriter.close();
            outputStreamWriter.close();
            httpsURLConnection.connect();
            if (httpsURLConnection.getResponseCode() == 200) {
                StringBuilder sb = new StringBuilder();
                InputStreamReader inputStreamReader = new InputStreamReader(httpsURLConnection.getInputStream(), "UTF-8");
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                }
                bufferedReader.close();
                inputStreamReader.close();
                if (new JSONObject(sb.toString()).optInt("result") == 200) {
                    z = true;
                }
            }
            httpsURLConnection.disconnect();
        } catch (Throwable unused) {
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public static String m86691b(String str, String str2, String str3, String str4) {
        return "{\"appVersion\":\"\",\"sdkId\":\"\",\"sdkVersion\":\"" + str + "\",\"mainAppKey\":\"0DOU0K0WD05SLYU3\",\"platformId\":\"\",\"common\":{\"A2\":\"pag_sdk_report\"},\"events\":[{\"eventCode\":\"pag_sdk_report\",\"eventTime\":\"" + System.currentTimeMillis() + "\",\"mapValue\":{\"appName\":\"" + str2 + "\",\"appID\":\"" + str3 + "\",\"appPlatform\":\"Android\",\"previousSDKVersion\":\"" + str4 + "\"}}]}";
    }
}
