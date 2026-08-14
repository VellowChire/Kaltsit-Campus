package com.tmall.ighw.wireless.task.runtime;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import dalvik.system.DexFile;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class TaskLoader implements ITaskLoader {
    private static final String LAST_TASK_LIST = "LAST_TASK_LIST";
    private static final String LAST_VERSION_CODE = "LAST_VERSION_CODE";
    private static final String LAST_VERSION_NAME = "LAST_VERSION_NAME";
    private static int NEW_VERSION_CODE = 0;
    private static String NEW_VERSION_NAME = null;
    private static final String PKG_NAME = "com.tmall.ighw.wireless.task.gen";
    private static final String TASK_CACHE_SP_FILE = "SP_BUNDLE_TASK_CACHE";
    private static volatile TaskLoader instance;
    private final Context context;
    private PackageInfo packageInfo;
    private SharedPreferences sharedPreferences;

    public static TaskLoader getInstance() {
        return instance;
    }

    public static TaskLoader init(Context context) {
        if (instance == null) {
            synchronized (TaskLoader.class) {
                try {
                    if (instance == null) {
                        instance = new TaskLoader(context);
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private TaskLoader(Context context) {
        this.context = context;
        this.sharedPreferences = context.getSharedPreferences(TASK_CACHE_SP_FILE, 0);
    }

    private void loadPackageInfo() {
        if (this.packageInfo != null) {
            return;
        }
        try {
            this.packageInfo = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private boolean isNewVersion() {
        loadPackageInfo();
        PackageInfo packageInfo = this.packageInfo;
        if (packageInfo == null) {
            return true;
        }
        String str = packageInfo.versionName;
        int i = packageInfo.versionCode;
        if (str.equals(this.sharedPreferences.getString(LAST_VERSION_NAME, null)) && i == this.sharedPreferences.getInt(LAST_VERSION_CODE, -1)) {
            return false;
        }
        NEW_VERSION_NAME = str;
        NEW_VERSION_CODE = i;
        return true;
    }

    private void updateVersion() {
        if (TextUtils.isEmpty(NEW_VERSION_NAME) || NEW_VERSION_CODE == 0) {
            return;
        }
        this.sharedPreferences.edit().putString(LAST_VERSION_NAME, NEW_VERSION_NAME).putInt(LAST_VERSION_CODE, NEW_VERSION_CODE).apply();
    }

    private Set<String> getTasks() {
        HashSet hashSet;
        DexFile dexFile;
        if (isNewVersion()) {
            DexFile dexFile2 = null;
            hashSet = null;
            HashSet hashSet2 = null;
            try {
                dexFile = new DexFile(this.context.getApplicationInfo().sourceDir);
            } catch (Throwable th) {
                th = th;
                hashSet = null;
            }
            try {
                Enumeration<String> enumerationEntries = dexFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    String strNextElement = enumerationEntries.nextElement();
                    if (strNextElement.startsWith(PKG_NAME)) {
                        if (hashSet2 == null) {
                            hashSet2 = new HashSet();
                        }
                        hashSet2.add(strNextElement);
                    }
                }
                this.sharedPreferences.edit().putStringSet(LAST_TASK_LIST, hashSet2).apply();
                updateVersion();
                try {
                    dexFile.close();
                    return hashSet2;
                } catch (Throwable unused) {
                    return hashSet2;
                }
            } catch (Throwable th2) {
                th = th2;
                hashSet = hashSet2;
                dexFile2 = dexFile;
                try {
                    th.printStackTrace();
                    if (dexFile2 != null) {
                        try {
                            dexFile2.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    return hashSet;
                } catch (Throwable th3) {
                    if (dexFile2 != null) {
                        try {
                            dexFile2.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    throw th3;
                }
            }
        }
        return new HashSet(this.sharedPreferences.getStringSet(LAST_TASK_LIST, new HashSet()));
    }

    @Override // com.tmall.ighw.wireless.task.runtime.ITaskLoader
    public void loadInto(List<Runnable> list) {
        Set<String> tasks;
        if (list == null || (tasks = getTasks()) == null || tasks.isEmpty()) {
            return;
        }
        Iterator<String> it = tasks.iterator();
        while (it.hasNext()) {
            try {
                ((ITaskLoader) Class.forName(it.next()).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(list);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
