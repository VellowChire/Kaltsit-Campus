package com.byazt.p470jv;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.byakv.p250z.SoftDecTool;
import com.byazt.p338dy.C7586w;
import com.byazt.p545nl.C9151a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.byazt.jv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 901, 16})
public class C8578vf {

    /* JADX INFO: renamed from: vf */
    public static C8578vf f38003vf;

    /* JADX INFO: renamed from: a */
    public long f38004a = 0;

    /* JADX INFO: renamed from: vf */
    public static C8578vf m39671vf() {
        if (f38003vf == null) {
            synchronized (C8578vf.class) {
                try {
                    if (f38003vf == null) {
                        C8578vf c8578vf = new C8578vf();
                        f38003vf = c8578vf;
                        c8578vf.f38004a = 0L;
                    }
                } finally {
                }
            }
        }
        return f38003vf;
    }

    /* JADX INFO: renamed from: a */
    private boolean m39669a() {
        return new SecureRandom().nextInt(10) == 1;
    }

    @DungeonFlag
    /* JADX INFO: renamed from: t */
    private boolean m39670t() {
        SharedPreferences sharedPreferences = SoftDecTool.getSharedPreferences(SoftDecTool.SP_NAME);
        if (sharedPreferences == null) {
            return false;
        }
        this.f38004a = (System.currentTimeMillis() / 1000) - SoftDecTool.m26463fr();
        int i = sharedPreferences.getInt("hit_times", 0);
        if (i < 2 && this.f38004a >= 172800) {
            sharedPreferences.edit().putInt("hit_times", 2).apply();
            return m39669a();
        }
        if (i != 0 || this.f38004a < 21600) {
            return false;
        }
        sharedPreferences.edit().putInt("hit_times", 1).apply();
        return m39669a();
    }

    /* JADX INFO: renamed from: vf */
    public synchronized JSONObject m39675vf(Context context, String str) {
        String strM39668a;
        JSONObject jSONObject = new JSONObject();
        try {
            strM39668a = m39668a(context);
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(strM39668a) && m39670t()) {
            File file = new File(strM39668a);
            if (file.exists()) {
                jSONObject = m39674vf(file, context, str);
            }
            return jSONObject;
        }
        return null;
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    private JSONObject m39674vf(File file, Context context, String str) {
        JSONObject jSONObjectM32446vf = C7586w.m32446vf(file);
        File fileM42946vf = C9151a.m42946vf(context);
        if (fileM42946vf != null) {
            C7586w.m32449vf(jSONObjectM32446vf, "files", m39672vf(!TextUtils.isEmpty(str) ? C9151a.m42946vf(context).getParent() : C9151a.m42946vf(context).getPath()), false);
            File parentFile = fileM42946vf.getParentFile();
            if (parentFile != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(!TextUtils.isEmpty(str) ? parentFile.getParent() : parentFile.getPath());
                sb.append("/shared_prefs");
                List<String> listM39672vf = m39672vf(sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(!TextUtils.isEmpty(str) ? parentFile.getParent() : parentFile.getPath());
                sb2.append("/databases");
                List<String> listM39672vf2 = m39672vf(sb2.toString());
                C7586w.m32449vf(jSONObjectM32446vf, "prefs", listM39672vf, false);
                C7586w.m32449vf(jSONObjectM32446vf, "databases", listM39672vf2, false);
            }
        }
        try {
            JSONObject jSONObjectM39673vf = m39673vf(context);
            if (jSONObjectM39673vf != null && jSONObjectM39673vf.length() > 0) {
                jSONObjectM32446vf.put("manifest", jSONObjectM39673vf);
            }
            jSONObjectM32446vf.put("rt", this.f38004a);
            jSONObjectM32446vf.put(FileProvider.ATTR_PATH, str);
        } catch (JSONException unused) {
        }
        return jSONObjectM32446vf;
    }

    /* JADX INFO: renamed from: vf */
    private List<String> m39672vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && file2.exists()) {
                    arrayList.add(file2.getName());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m39673vf(Context context) {
        if (context == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            String packageName = context.getPackageName();
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 4239);
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (applicationInfo != null) {
                jSONObject.put("application_name", applicationInfo.name);
                jSONObject.put("label", packageManager.getApplicationLabel(applicationInfo));
            }
            if (packageInfo != null) {
                ActivityInfo[] activityInfoArr = packageInfo.activities;
                String[] strArr = packageInfo.requestedPermissions;
                ActivityInfo[] activityInfoArr2 = packageInfo.receivers;
                ServiceInfo[] serviceInfoArr = packageInfo.services;
                ProviderInfo[] providerInfoArr = packageInfo.providers;
                if (activityInfoArr != null) {
                    JSONArray jSONArray = new JSONArray();
                    for (ActivityInfo activityInfo : activityInfoArr) {
                        jSONArray.put(activityInfo.name);
                    }
                    jSONObject.put("activities", jSONArray);
                }
                if (strArr != null) {
                    JSONArray jSONArray2 = new JSONArray();
                    for (String str : strArr) {
                        jSONArray2.put(str);
                    }
                    jSONObject.put("permissions", jSONArray2);
                }
                if (activityInfoArr2 != null) {
                    JSONArray jSONArray3 = new JSONArray();
                    for (ActivityInfo activityInfo2 : activityInfoArr2) {
                        jSONArray3.put(activityInfo2.name);
                    }
                    jSONObject.put("receivers", jSONArray3);
                }
                if (serviceInfoArr != null) {
                    JSONArray jSONArray4 = new JSONArray();
                    for (ServiceInfo serviceInfo : serviceInfoArr) {
                        jSONArray4.put(serviceInfo.name);
                    }
                    jSONObject.put("services", jSONArray4);
                }
                if (providerInfoArr != null) {
                    JSONArray jSONArray5 = new JSONArray();
                    for (ProviderInfo providerInfo : providerInfoArr) {
                        jSONArray5.put(providerInfo.name);
                    }
                    jSONObject.put("providers", jSONArray5);
                }
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m39668a(Context context) {
        if (context == null) {
            return null;
        }
        String packageCodePath = context.getPackageCodePath();
        if (TextUtils.isEmpty(packageCodePath)) {
            return null;
        }
        File file = new File(packageCodePath);
        if (file.exists() && file.canRead()) {
            return packageCodePath;
        }
        return null;
    }
}
