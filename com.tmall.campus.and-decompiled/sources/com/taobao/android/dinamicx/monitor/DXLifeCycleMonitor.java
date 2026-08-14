package com.taobao.android.dinamicx.monitor;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.thread.DXMonitorRunnable;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXLifeCycleMonitor {
    public static final String LOCAL_CACHE_DATA_KEY = "dxLifeCycleInfo";
    public static final String LOCAL_CACHE_PF_NAME = "dxLifeCycle";
    public static final int UPLOAD_DELAY = 5000;
    public static final int UPLOAD_INFO_TYPE_ENGINE_LIFE_CYCLE = 0;
    private static volatile boolean isUploading;
    private static SharedPreferences preferences;
    private static final Map<String, List<WeakReference<DinamicXEngine>>> engineRefs = new HashMap();
    private static final Map<String, int[]> lifeCycleInfo = new HashMap();

    public static void init(Context context) {
        if (context == null || isInitialized()) {
            return;
        }
        if (!DXConfigCenter.isEnableEngineLifeCycleMonitor()) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXConfigCenter", "Engine LifeCycle 上报关");
            }
        } else {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXConfigCenter", "全局 LowMemory 监听开");
            }
            preferences = context.getSharedPreferences(LOCAL_CACHE_PF_NAME, 0);
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXLifeCycleMonitor", "init DXLifeCycleMonitor Success");
            }
        }
    }

    public static void addEngine(DinamicXEngine dinamicXEngine) {
        if (isInitialized()) {
            String bizType = dinamicXEngine.getBizType();
            if (TextUtils.isEmpty(bizType)) {
                return;
            }
            synchronized (engineRefs) {
                try {
                    getEngineRefs(bizType).add(new WeakReference<>(dinamicXEngine));
                    int[] lifeCycleInfo2 = getLifeCycleInfo(bizType);
                    lifeCycleInfo2[0] = lifeCycleInfo2[0] + 1;
                    if (DinamicXEngine.isDebug()) {
                        DXLog.m78477e("DXLifeCycleMonitor", "addEngine create: " + bizType);
                    }
                    save();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void addEngineOnResumeCount(String str) {
        if (isInitialized() && !TextUtils.isEmpty(str)) {
            synchronized (engineRefs) {
                try {
                    int[] lifeCycleInfo2 = getLifeCycleInfo(str);
                    lifeCycleInfo2[2] = lifeCycleInfo2[2] + 1;
                    if (DinamicXEngine.isDebug()) {
                        DXLog.m78477e("DXLifeCycleMonitor", "addEngine resume: " + str);
                    }
                    save();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void addEngineOnStopCount(String str) {
        if (isInitialized() && !TextUtils.isEmpty(str)) {
            synchronized (engineRefs) {
                try {
                    int[] lifeCycleInfo2 = getLifeCycleInfo(str);
                    lifeCycleInfo2[3] = lifeCycleInfo2[3] + 1;
                    if (DinamicXEngine.isDebug()) {
                        DXLog.m78477e("DXLifeCycleMonitor", "addEngine stop: " + str);
                    }
                    save();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void addEngineOnDestroyCount(String str) {
        if (isInitialized() && !TextUtils.isEmpty(str)) {
            synchronized (engineRefs) {
                try {
                    int[] lifeCycleInfo2 = getLifeCycleInfo(str);
                    lifeCycleInfo2[4] = lifeCycleInfo2[4] + 1;
                    if (DinamicXEngine.isDebug()) {
                        DXLog.m78477e("DXLifeCycleMonitor", "addEngine destroy: " + str);
                    }
                    save();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static Map<String, String> toCrashInfo() {
        if (!isInitialized()) {
            return null;
        }
        HashMap map = new HashMap();
        Map<String, List<WeakReference<DinamicXEngine>>> map2 = engineRefs;
        synchronized (map2) {
            try {
                Iterator<Map.Entry<String, List<WeakReference<DinamicXEngine>>>> it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    String crashInfo = toCrashInfo(key);
                    if (!TextUtils.isEmpty(crashInfo)) {
                        map.put(parseCrashInfoKey(key), crashInfo);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    public static void uploadToAppMonitor() {
        if (isInitialized()) {
            isUploading = true;
            new Thread(new Runnable() { // from class: com.taobao.android.dinamicx.monitor.DXLifeCycleMonitor.1
                @Override // java.lang.Runnable
                public void run() {
                    final DXError dXError = new DXError("dinamicx");
                    dXError.dxErrorInfoList = new ArrayList();
                    DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo("DX_LifeCycle", "DX_LifeCycle", DXError.DX_LIFECYCLE_MONITOR);
                    final Map<String, Object> crashInfoFromCache = DXLifeCycleMonitor.getCrashInfoFromCache();
                    if (crashInfoFromCache != null) {
                        dXErrorInfo.extraParams = new HashMap();
                        for (Map.Entry<String, Object> entry : crashInfoFromCache.entrySet()) {
                            dXErrorInfo.extraParams.put(entry.getKey(), entry.getValue().toString());
                        }
                    }
                    dXError.dxErrorInfoList.add(dXErrorInfo);
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.taobao.android.dinamicx.monitor.DXLifeCycleMonitor.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DXAppMonitor.trackerError(dXError);
                            if (DinamicXEngine.isDebug()) {
                                DXLog.m78477e("DXLifeCycleMonitor", "uploadToAppMonitor: " + JSON.toJSONString(crashInfoFromCache));
                            }
                        }
                    }, 5000L);
                    boolean unused = DXLifeCycleMonitor.isUploading = false;
                    DXLifeCycleMonitor.clearSavedInfo();
                }
            }, "DXLifeCycleMonitor").start();
        }
    }

    public static boolean isInitialized() {
        return preferences != null;
    }

    @Nullable
    public static String toCrashInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<WeakReference<DinamicXEngine>> engineRefs2 = getEngineRefs(str);
        int[] lifeCycleInfo2 = getLifeCycleInfo(str);
        Iterator<WeakReference<DinamicXEngine>> it = engineRefs2.iterator();
        int i = 0;
        while (it.hasNext()) {
            WeakReference<DinamicXEngine> next = it.next();
            if (next != null) {
                if (next.get() != null) {
                    i++;
                } else {
                    it.remove();
                }
            } else {
                it.remove();
            }
        }
        lifeCycleInfo2[1] = i;
        return parseLifeCycleInfo(lifeCycleInfo2);
    }

    public static Map<String, Object> getCrashInfoFromCache() {
        String string = preferences.getString(LOCAL_CACHE_DATA_KEY, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return JSON.parseObject(string).getInnerMap();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void clearSavedInfo() {
        if (isInitialized()) {
            SharedPreferences.Editor editorEdit = preferences.edit();
            editorEdit.clear();
            editorEdit.apply();
        }
    }

    public static synchronized void save() {
        if (isInitialized() && !isUploading) {
            saveInternal();
        }
    }

    public static void saveInternal() {
        final Map<String, String> crashInfo = toCrashInfo();
        DXRunnableManager.runForMonitor(new DXMonitorRunnable() { // from class: com.taobao.android.dinamicx.monitor.DXLifeCycleMonitor.2
            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor editorEdit = DXLifeCycleMonitor.preferences.edit();
                String jSONString = JSON.toJSONString(crashInfo);
                editorEdit.putString(DXLifeCycleMonitor.LOCAL_CACHE_DATA_KEY, jSONString);
                if (DinamicXEngine.isDebug()) {
                    DXLog.m78477e("DXLifeCycleMonitor", "saveToSp: " + jSONString);
                }
                editorEdit.apply();
            }
        });
    }

    public static String parseLifeCycleInfo(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iArr.length; i++) {
            if (i != 0) {
                sb.append(DinamicTokenizer.TokenCMA);
            }
            sb.append(iArr[i]);
        }
        return sb.toString();
    }

    public static String parseCrashInfoKey(String str) {
        return "dx-0-" + str;
    }

    @NonNull
    private static int[] getLifeCycleInfo(@NonNull String str) {
        Map<String, int[]> map = lifeCycleInfo;
        int[] iArr = map.get(str);
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[5];
        map.put(str, iArr2);
        return iArr2;
    }

    @NonNull
    private static List<WeakReference<DinamicXEngine>> getEngineRefs(@NonNull String str) {
        Map<String, List<WeakReference<DinamicXEngine>>> map = engineRefs;
        List<WeakReference<DinamicXEngine>> list = map.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        map.put(str, arrayList);
        return arrayList;
    }
}
