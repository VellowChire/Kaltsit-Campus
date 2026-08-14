package com.alibaba.wireless.security.framework;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.alibaba.wireless.security.framework.utils.C3502a;
import com.alibaba.wireless.security.framework.utils.C3506e;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.p1580ut.device.UTDevice;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamic.DinamicConstant;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SGApmMonitorManager {

    /* JADX INFO: renamed from: q */
    private static SGApmMonitorManager f4423q = null;

    /* JADX INFO: renamed from: r */
    private static int f4424r = 5000;

    /* JADX INFO: renamed from: s */
    private static ScheduledExecutorService f4425s;

    /* JADX INFO: renamed from: t */
    private static ScheduledExecutorService f4426t;

    /* JADX INFO: renamed from: u */
    private static JSONObject f4427u = new JSONObject();

    /* JADX INFO: renamed from: v */
    private static long f4428v;

    /* JADX INFO: renamed from: e */
    private C3501d f4433e;

    /* JADX INFO: renamed from: a */
    private ConcurrentHashMap<String, Number> f4429a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    private ConcurrentHashMap<String, Number> f4430b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    private volatile int f4431c = 0;

    /* JADX INFO: renamed from: d */
    private Context f4432d = null;

    /* JADX INFO: renamed from: f */
    private String f4434f = null;

    /* JADX INFO: renamed from: g */
    private volatile boolean f4435g = false;

    /* JADX INFO: renamed from: h */
    private boolean f4436h = false;

    /* JADX INFO: renamed from: i */
    private int f4437i = 0;

    /* JADX INFO: renamed from: j */
    private boolean f4438j = true;

    /* JADX INFO: renamed from: k */
    private long f4439k = 0;

    /* JADX INFO: renamed from: l */
    private long f4440l = 0;

    /* JADX INFO: renamed from: m */
    private long f4441m = 0;

    /* JADX INFO: renamed from: n */
    private long f4442n = 0;

    /* JADX INFO: renamed from: o */
    private boolean f4443o = false;

    /* JADX INFO: renamed from: p */
    private String f4444p = null;

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$a */
    public class C3489a implements Application.ActivityLifecycleCallbacks {
        public C3489a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            SGApmMonitorManager.m1963b(SGApmMonitorManager.this);
            if (SGApmMonitorManager.this.f4437i == 1) {
                SGApmMonitorManager.this.f4438j = true;
                if (SGApmMonitorManager.this.f4442n > 0) {
                    SGApmMonitorManager.this.f4441m += System.currentTimeMillis() - SGApmMonitorManager.this.f4442n;
                }
                SGApmMonitorManager.this.f4440l = System.currentTimeMillis();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            SGApmMonitorManager.m1968c(SGApmMonitorManager.this);
            if (SGApmMonitorManager.this.f4437i == 0) {
                SGApmMonitorManager.this.f4438j = false;
                if (SGApmMonitorManager.this.f4440l == 0) {
                    SGApmMonitorManager.this.f4440l = SGApmMonitorManager.f4428v;
                }
                SGApmMonitorManager.this.f4439k += System.currentTimeMillis() - SGApmMonitorManager.this.f4440l;
                SGApmMonitorManager.this.f4442n = System.currentTimeMillis();
            }
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$b */
    public class ThreadFactoryC3490b implements ThreadFactory {
        public ThreadFactoryC3490b(SGApmMonitorManager sGApmMonitorManager) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "SGApmMonitor-1");
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$c */
    public class ThreadFactoryC3491c implements ThreadFactory {
        public ThreadFactoryC3491c(SGApmMonitorManager sGApmMonitorManager) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "SGApmMonitor-2");
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$d */
    public class RunnableC3492d implements Runnable {
        public RunnableC3492d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SGApmMonitorManager.this.m1978f();
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$e */
    public class RunnableC3493e implements Runnable {
        public RunnableC3493e() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            SGApmMonitorManager.this.m1997p();
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$f */
    public class RunnableC3494f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f4448a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f4449b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f4450c;

        public RunnableC3494f(boolean z, String str, String str2) {
            this.f4448a = z;
            this.f4449b = str;
            this.f4450c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            UserTrackMethodJniBridge.addUtRecord("100171", 0, 1, SGApmMonitorManager.this.f4434f, 0L, null, SGApmMonitorManager.this.f4444p, "" + this.f4448a, this.f4449b, this.f4450c);
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$g */
    public class RunnableC3495g implements Runnable {

        /* JADX INFO: renamed from: a */
        private String f4452a;

        public RunnableC3495g(String str, int i) {
            this.f4452a = Base64.encodeToString(SGApmMonitorManager.this.m1955a(str, i).getBytes(), 2);
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            String str = this.f4452a;
            if (str == null) {
                return;
            }
            SGApmMonitorManager.this.m1959a(str);
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$h */
    public class RunnableC3496h implements Runnable {
        public RunnableC3496h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SGApmMonitorManager.this.f4436h) {
                SGApmMonitorManager.f4426t.submit(SGApmMonitorManager.this.new RunnableC3495g("always", 1));
            }
            if (SGApmMonitorManager.this.f4431c == 0 && SGApmMonitorManager.this.isAllPluginLoaded()) {
                SGApmMonitorManager.this.m1979g();
                SGApmMonitorManager.this.f4435g = false;
                JSONObject unused = SGApmMonitorManager.f4427u = null;
                SGApmMonitorManager.f4425s.shutdown();
                SGApmMonitorManager.f4426t.shutdown();
            }
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$i */
    public class RunnableC3497i implements Runnable {

        /* JADX INFO: renamed from: a */
        private String f4455a;

        /* JADX INFO: renamed from: b */
        private int f4456b;

        /* JADX INFO: renamed from: c */
        private int f4457c;

        /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.SGApmMonitorManager$i$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SGApmMonitorManager.this.m1982h();
            }
        }

        public RunnableC3497i(String str, int i, int i2) {
            this.f4455a = str;
            this.f4456b = i;
            this.f4457c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f4455a == null || !SGApmMonitorManager.this.f4435g || SGApmMonitorManager.f4427u == null || this.f4456b > 5) {
                return;
            }
            try {
                if (((Number) SGApmMonitorManager.this.f4430b.get(this.f4455a)) == null) {
                    SGApmMonitorManager.f4426t.submit(new a());
                    SGApmMonitorManager.f4426t.submit(SGApmMonitorManager.this.new RunnableC3495g(this.f4455a + "_f", this.f4456b));
                    SGApmMonitorManager.m1983i(SGApmMonitorManager.this);
                    SGApmMonitorManager.f4425s.schedule(SGApmMonitorManager.this.new RunnableC3497i(this.f4455a, this.f4456b + 1, this.f4457c), (long) this.f4457c, TimeUnit.MILLISECONDS);
                } else if (this.f4456b > 1) {
                    SGApmMonitorManager.f4426t.submit(SGApmMonitorManager.this.new RunnableC3495g(this.f4455a + "_s", this.f4456b));
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private String m1953a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m1955a(String str, int i) {
        String str2;
        String packageName = this.f4432d.getPackageName();
        try {
            str2 = this.f4432d.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("SGApmMonitor", "", e);
            str2 = "";
        }
        long jCurrentTimeMillis = this.f4439k;
        long jCurrentTimeMillis2 = this.f4441m;
        if (this.f4440l == 0) {
            this.f4440l = f4428v;
        }
        if (this.f4438j) {
            jCurrentTimeMillis += System.currentTimeMillis() - this.f4440l;
        } else if (this.f4442n > 0) {
            jCurrentTimeMillis2 += System.currentTimeMillis() - this.f4442n;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("utdid", m1986j());
            jSONObject.put("sysver", Build.VERSION.RELEASE);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("brand", Build.BRAND);
            jSONObject.put("reason", str);
            jSONObject.put("wsv", this.f4434f);
            jSONObject.put("wsd", m1987k());
            jSONObject.put("foreground", this.f4438j);
            jSONObject.put("foregroundtime", jCurrentTimeMillis);
            jSONObject.put("backgroundtime", jCurrentTimeMillis2);
            jSONObject.put("fulltrack", this.f4443o);
            jSONObject.put("sample", this.f4436h);
            jSONObject.put("tryround", i);
            jSONObject.put("initts", f4428v);
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("appver", str2);
            jSONObject.put("pkgname", packageName);
            jSONObject.put("pid", Process.myPid());
            jSONObject.put("process", m1953a(this.f4432d));
            jSONObject.put("tracklog", f4427u);
            jSONObject.put("costlog", m1956a(this.f4430b));
            jSONObject.put("nt", this.f4433e.getRouter().doCommand(11154, new Object[0]));
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m1956a(ConcurrentHashMap<String, Number> concurrentHashMap) {
        try {
            ArrayList<String> arrayList = new ArrayList(concurrentHashMap.keySet());
            Collections.sort(arrayList);
            JSONObject jSONObject = new JSONObject();
            for (String str : arrayList) {
                jSONObject.put(str, concurrentHashMap.get(str));
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1959a(String str) throws Throwable {
        Context context;
        String str2;
        if (str == null || (context = this.f4432d) == null) {
            return;
        }
        String packageName = context.getPackageName();
        try {
            str2 = this.f4432d.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "";
        }
        ?? r2 = "https://mum.alibabachengdun.com/repTd.json?e=2040&pn=" + packageName + "&os=0&pv=" + str2 + "&pt=1";
        BufferedReader bufferedReader = null;
        try {
            try {
                r2 = (HttpURLConnection) new URL(r2).openConnection();
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            r2 = 0;
        } catch (Throwable th2) {
            th = th2;
            r2 = 0;
        }
        if (r2 != 0) {
            try {
                r2.setConnectTimeout(20000);
                r2.setReadTimeout(20000);
                r2.setRequestMethod("POST");
                r2.setRequestProperty("Content-Type", "text/plain;charset=UTF-8");
                r2.setRequestProperty("Accept-Charset", "UTF-8");
                r2.setDoInput(true);
                r2.connect();
                OutputStream outputStream = r2.getOutputStream();
                outputStream.write(str.getBytes());
                outputStream.flush();
                if (r2.getResponseCode() != 200) {
                    r2.disconnect();
                    return;
                }
                InputStream inputStream = r2.getInputStream();
                if (inputStream == null) {
                    r2.disconnect();
                    return;
                }
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                do {
                    try {
                    } catch (Exception e2) {
                        e = e2;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                        }
                        if (r2 == 0) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        if (r2 == 0) {
                            throw th;
                        }
                        r2.disconnect();
                        throw th;
                    }
                } while (bufferedReader2.readLine() != null);
                bufferedReader = bufferedReader2;
            } catch (Exception e4) {
                e = e4;
            }
            e.printStackTrace();
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            if (r2 == 0) {
                return;
            }
            r2.disconnect();
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        }
        if (r2 == 0) {
            return;
        }
        r2.disconnect();
    }

    /* JADX INFO: renamed from: a */
    private void m1960a(String str, String str2) {
        try {
            if (TextUtils.equals(str2, "7L2OvtRdxzOJAe7ImU+4I2bAxvq1oDLyTCzRgSPGufNIb7ZY5FsHDFaEzD98Mn7K")) {
                boolean zDelete = new File(m1965b(this.f4432d), "init.config").delete();
                this.f4433e.m2057a(m1987k());
                f4426t.schedule(new RunnableC3494f(zDelete, str, str2), 5L, TimeUnit.SECONDS);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m1961a() {
        if (m1994n()) {
            return true;
        }
        File file = new File(m1965b(this.f4432d), "." + m1984i());
        return new Random().nextDouble() < (file.exists() ? Double.parseDouble(C3502a.m2067a(file)) : 0.001d);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m1963b(SGApmMonitorManager sGApmMonitorManager) {
        int i = sGApmMonitorManager.f4437i;
        sGApmMonitorManager.f4437i = i + 1;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private File m1965b(Context context) {
        String str;
        File dir;
        String str2;
        if (context == null) {
            return null;
        }
        try {
            str2 = context.getApplicationInfo().sourceDir;
        } catch (Throwable unused) {
        }
        if (str2 != null) {
            File file = new File(str2);
            if (file.exists()) {
                str = (file.lastModified() / 1000) + "";
            } else {
                str = null;
            }
        }
        if (str == null || (dir = context.getDir("SGLib", 0)) == null) {
            return null;
        }
        return new File(dir, "app_" + str);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m1968c(SGApmMonitorManager sGApmMonitorManager) {
        int i = sGApmMonitorManager.f4437i;
        sGApmMonitorManager.f4437i = i - 1;
        return i;
    }

    /* JADX INFO: renamed from: c */
    private void m1971c(Context context) {
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        ((Application) context).registerActivityLifecycleCallbacks(new C3489a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cb  */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1978f() {
        String str;
        String str2;
        Class<?> cls;
        Method method;
        String str3 = null;
        try {
            cls = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeListener");
            method = cls.getMethod("getOrangeConfig", String.class, String.class, String.class);
        } catch (Throwable unused) {
            str = null;
        }
        try {
            if (method != null) {
                str = (String) method.invoke(cls, "securityguard_orange_namespace", "128", "1");
                try {
                    str2 = (String) method.invoke(cls, "securityguard_orange_namespace", "129", "1");
                } catch (Throwable unused2) {
                    str2 = null;
                }
                str3 = str;
                Log.e("SGApmMonitor", "enable1: " + str3 + ", enable2: " + str2);
                File file = new File(m1965b(this.f4432d), ".pma_" + m1984i());
                boolean zExists = file.exists();
                if ("1".equals(str3)) {
                    if (!zExists) {
                        file.createNewFile();
                    }
                } else if (zExists) {
                    file.delete();
                }
                File file2 = new File(m1965b(this.f4432d), ".istbg_" + m1984i());
                boolean zExists2 = file2.exists();
                if ("1".equals(str2)) {
                    if (zExists2) {
                        return;
                    }
                    file2.createNewFile();
                    return;
                } else {
                    if (zExists2) {
                        file2.delete();
                        return;
                    }
                    return;
                }
            }
            str2 = null;
            Log.e("SGApmMonitor", "enable1: " + str3 + ", enable2: " + str2);
            File file3 = new File(m1965b(this.f4432d), ".pma_" + m1984i());
            boolean zExists3 = file3.exists();
            if ("1".equals(str3)) {
            }
            File file22 = new File(m1965b(this.f4432d), ".istbg_" + m1984i());
            boolean zExists22 = file22.exists();
            if ("1".equals(str2)) {
            }
            File file32 = new File(m1965b(this.f4432d), ".pma_" + m1984i());
            boolean zExists32 = file32.exists();
            if ("1".equals(str3)) {
            }
            File file222 = new File(m1965b(this.f4432d), ".istbg_" + m1984i());
            boolean zExists222 = file222.exists();
            if ("1".equals(str2)) {
            }
        } catch (Exception unused3) {
            return;
        }
        str2 = null;
        str3 = str;
        Log.e("SGApmMonitor", "enable1: " + str3 + ", enable2: " + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m1979g() {
        Context context = this.f4432d;
        if (context == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("sgloadfailed", 0);
            int i = sharedPreferences.getInt(Constants.KEY_TIMES, 0);
            if (i > 5) {
                File file = new File(this.f4432d.getDir("SGLib", 0), ".nt");
                if (file.exists()) {
                    file.delete();
                }
            } else {
                sharedPreferences.edit().putInt(Constants.KEY_TIMES, i + 1).commit();
            }
        } catch (Exception unused) {
        }
    }

    public static SGApmMonitorManager getInstance() {
        if (f4423q == null) {
            synchronized (SGApmMonitorManager.class) {
                try {
                    if (f4423q == null) {
                        f4423q = new SGApmMonitorManager();
                    }
                } finally {
                }
            }
        }
        return f4423q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m1982h() {
        Context context = this.f4432d;
        if (context == null) {
            return;
        }
        File file = new File(context.getDir("SGLib", 0), ".nt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        try {
            SharedPreferences sharedPreferences = this.f4432d.getSharedPreferences("sgloadfailed", 0);
            if (sharedPreferences.getInt(Constants.KEY_TIMES, 0) != 0) {
                sharedPreferences.edit().putInt(Constants.KEY_TIMES, 0).commit();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m1983i(SGApmMonitorManager sGApmMonitorManager) {
        int i = sGApmMonitorManager.f4431c;
        sGApmMonitorManager.f4431c = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: i */
    private String m1984i() {
        try {
            return this.f4432d.getPackageManager().getPackageInfo(this.f4432d.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    private String m1986j() {
        Context context = this.f4432d;
        try {
            String str = (String) UTDevice.class.getMethod("getUtdid", Context.class).invoke(null, context);
            if (str != null) {
                if (!str.isEmpty()) {
                    if (str.contains("?")) {
                    }
                    return str;
                }
            }
            String str2 = (String) com.p1450ta.utdid2.device.UTDevice.class.getMethod("getUtdid", Context.class).invoke(null, context);
            try {
                if (str2.contains("?")) {
                    return "";
                }
            } catch (Exception unused) {
            }
            return str2;
        } catch (Exception unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: k */
    private String m1987k() throws Throwable {
        if (this.f4444p == null) {
            try {
                this.f4444p = "" + C3499b.m2005a(new File(m1965b(this.f4432d), "init.config")).m2008b();
            } catch (Exception unused) {
            }
        }
        return this.f4444p;
    }

    /* JADX INFO: renamed from: l */
    private boolean m1990l() {
        File fileM1965b = m1965b(this.f4432d);
        StringBuilder sb = new StringBuilder();
        sb.append(".pma_");
        sb.append(m1984i());
        return new File(fileM1965b, sb.toString()).exists();
    }

    /* JADX INFO: renamed from: m */
    private boolean m1992m() {
        Context context = this.f4432d;
        if (context == null) {
            return false;
        }
        String packageName = context.getPackageName();
        return "com.taobao.taobao".equals(packageName) || "com.alibaba.android.rimet".equals(packageName) || "com.alibaba.wireless.securityguard".equals(packageName);
    }

    /* JADX INFO: renamed from: n */
    private boolean m1994n() {
        try {
            if (m1992m() && m1996o()) {
                return m1984i().split("\\.").length == 4;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    private boolean m1996o() {
        File fileM1965b = m1965b(this.f4432d);
        StringBuilder sb = new StringBuilder();
        sb.append(".istbg_");
        sb.append(m1984i());
        return new File(fileM1965b, sb.toString()).exists();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m1997p() throws Throwable {
        String str;
        HttpURLConnection httpURLConnection;
        Context context = this.f4432d;
        if (context == null) {
            return;
        }
        String packageName = context.getPackageName();
        try {
            str = this.f4432d.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (Exception unused) {
            str = "";
        }
        String strM1987k = m1987k();
        if (strM1987k == null) {
            return;
        }
        String str2 = "http://cdn-mum.alibabachengdun.com/sg7sX1/rYxU/pDDw/" + strM1987k + "?pn=" + packageName + "&pv=" + str;
        BufferedReader bufferedReader = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            try {
                httpURLConnection.setConnectTimeout(20000);
                httpURLConnection.setReadTimeout(20000);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoInput(true);
                httpURLConnection.setRequestProperty("Content-Type", "text/plain;charset=UTF-8");
                httpURLConnection.setRequestProperty("Accept-Charset", "UTF-8");
                if (httpURLConnection.getResponseCode() == 200) {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    try {
                        char[] cArr = new char[1100];
                        StringBuffer stringBuffer = new StringBuffer();
                        int i = bufferedReader2.read(cArr);
                        if (i < 1024) {
                            stringBuffer.append(cArr, 0, i);
                        }
                        m1960a(str2, stringBuffer.toString());
                        bufferedReader = bufferedReader2;
                    } catch (Exception unused2) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        if (httpURLConnection == null) {
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (httpURLConnection == null) {
                            throw th;
                        }
                        httpURLConnection.disconnect();
                        throw th;
                    }
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
            } catch (Exception unused3) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused4) {
            httpURLConnection = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
        httpURLConnection.disconnect();
    }

    public synchronized void addTrackInfo(String str) {
        JSONArray jSONArray;
        if (str != null) {
            try {
                if (this.f4435g) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(DinamicConstant.DINAMIC_PREFIX_AT);
                    sb.append(this.f4438j ? "1" : "0");
                    String string = sb.toString();
                    String str2 = "" + Process.myPid() + "_" + Process.myTid();
                    try {
                        jSONArray = (JSONArray) f4427u.get(str2);
                    } catch (Exception unused) {
                        jSONArray = new JSONArray();
                        try {
                            f4427u.put(str2, jSONArray);
                        } catch (Exception unused2) {
                        }
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("key", string);
                        jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, System.currentTimeMillis());
                        jSONArray.put(jSONObject);
                    } catch (Exception unused3) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void init(Context context) {
        this.f4432d = context;
        f4428v = System.currentTimeMillis();
        Context context2 = this.f4432d;
        if (context2 == null || !C3506e.m2091b(context2)) {
            return;
        }
        f4425s = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC3490b(this));
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC3491c(this));
        f4426t = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        if (f4425s == null || scheduledExecutorServiceNewSingleThreadScheduledExecutor == null) {
            return;
        }
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.schedule(new RunnableC3492d(), 5L, TimeUnit.SECONDS);
        boolean zM1990l = m1990l();
        this.f4436h = m1961a();
        Log.e("SGApmMonitor", "1 : " + zM1990l + ", 2 : " + this.f4436h);
        if (zM1990l) {
            this.f4435g = true;
            this.f4443o = isEnableFullTrackRecord();
            m1971c(this.f4432d);
            f4425s.schedule(new RunnableC3496h(), f4424r * 5, TimeUnit.MILLISECONDS);
            f4426t.submit(new RunnableC3493e());
        }
    }

    public boolean isAllPluginLoaded() {
        return this.f4430b.containsKey("getInstance") && this.f4430b.containsKey("securitybody") && this.f4430b.containsKey("middletier");
    }

    public boolean isEnableFullTrackRecord() {
        if (this.f4432d == null) {
            return false;
        }
        if (m1994n()) {
            return true;
        }
        return new File(this.f4432d.getDir("SGLib", 0), ".nt").exists();
    }

    public boolean isForeground() {
        return this.f4438j;
    }

    public void monitorEnd(String str) {
        if (str == null || !this.f4435g) {
            return;
        }
        addTrackInfo("j_" + str + "_e");
        Number number = this.f4429a.get(str);
        if (number != null && this.f4430b.get(str) == null) {
            this.f4430b.put(str, Long.valueOf(System.currentTimeMillis() - number.longValue()));
        }
    }

    public void monitorStart(String str) {
        monitorStartWithTimeout(str, f4424r);
    }

    public void monitorStartWithTimeout(String str, int i) {
        if (str == null || !this.f4435g) {
            return;
        }
        addTrackInfo("j_" + str + "_s");
        if (this.f4429a.get(str) != null) {
            return;
        }
        this.f4429a.put(str, Long.valueOf(System.currentTimeMillis()));
        f4425s.schedule(new RunnableC3497i(str, 1, i), i, TimeUnit.MILLISECONDS);
    }

    public void setMainPluginVersion(String str) {
        this.f4434f = str;
    }

    public void setSGPluginManager(C3501d c3501d) {
        this.f4433e = c3501d;
    }
}
