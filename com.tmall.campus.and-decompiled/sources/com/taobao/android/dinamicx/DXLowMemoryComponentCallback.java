package com.taobao.android.dinamicx;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXLowMemoryComponentCallback implements ComponentCallbacks2 {
    private final boolean mIsEnableUploadInfo;
    private final List<WeakReference<LowMemoryListener>> mLowMemoryListenerRefs = new ArrayList();

    public interface LowMemoryListener {
        @Nullable
        String getMemoryInfo();

        void onLowMemory();
    }

    public DXLowMemoryComponentCallback(boolean z) {
        this.mIsEnableUploadInfo = z;
        if (DinamicXEngine.isDebug()) {
            if (z) {
                DXLog.m78477e("DXConfigCenter", "全局 LowMemory 上报开");
            } else {
                DXLog.m78477e("DXConfigCenter", "全局 LowMemory 上报关");
            }
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        expungeStaleLowMemoryListener();
        if (i == 80) {
            uploadMemoryInfo("TRIM_MEMORY_COMPLETE");
            onLowMemoryInternal();
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        expungeStaleLowMemoryListener();
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        uploadMemoryInfo("LOW_MEMORY");
        onLowMemoryInternal();
    }

    public void registerLowMemoryListener(LowMemoryListener lowMemoryListener) {
        if (lowMemoryListener == null) {
            return;
        }
        synchronized (this.mLowMemoryListenerRefs) {
            try {
                if (!this.mLowMemoryListenerRefs.isEmpty()) {
                    for (WeakReference<LowMemoryListener> weakReference : this.mLowMemoryListenerRefs) {
                        if (weakReference != null && weakReference.get() == lowMemoryListener) {
                            return;
                        }
                    }
                }
                this.mLowMemoryListenerRefs.add(new WeakReference<>(lowMemoryListener));
                expungeStaleLowMemoryListener();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregisterLowMemoryListener(LowMemoryListener lowMemoryListener) {
        DinamicXEngine engine;
        if (lowMemoryListener == null) {
            return;
        }
        synchronized (this.mLowMemoryListenerRefs) {
            try {
                Iterator<WeakReference<LowMemoryListener>> it = this.mLowMemoryListenerRefs.iterator();
                while (it.hasNext()) {
                    WeakReference<LowMemoryListener> next = it.next();
                    if (next != null) {
                        Object obj = (LowMemoryListener) next.get();
                        if (obj == null || obj == lowMemoryListener) {
                            it.remove();
                        } else if ((lowMemoryListener instanceof DinamicXEngine) && (obj instanceof DXWidgetNode)) {
                            DXWidgetNode dXWidgetNode = (DXWidgetNode) obj;
                            if (dXWidgetNode.getDXRuntimeContext() != null && ((engine = dXWidgetNode.getDXRuntimeContext().getEngineContext().getEngine()) == null || engine == lowMemoryListener)) {
                                it.remove();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void expungeStaleLowMemoryListener() {
        synchronized (this.mLowMemoryListenerRefs) {
            expungeStaleEntry(this.mLowMemoryListenerRefs);
        }
    }

    public void onLowMemoryInternal() {
        trackerMemoryInfoBeforeLowMemory();
        synchronized (this.mLowMemoryListenerRefs) {
            try {
                Iterator<WeakReference<LowMemoryListener>> it = this.mLowMemoryListenerRefs.iterator();
                while (it.hasNext()) {
                    WeakReference<LowMemoryListener> next = it.next();
                    if (next == null) {
                        it.remove();
                    } else {
                        LowMemoryListener lowMemoryListener = next.get();
                        if (lowMemoryListener == null) {
                            it.remove();
                        } else {
                            lowMemoryListener.onLowMemory();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        trackerMemoryInfoAfterLowMemory();
    }

    public <T> void expungeStaleEntry(List<WeakReference<T>> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<WeakReference<T>> it = list.iterator();
        while (it.hasNext()) {
            WeakReference<T> next = it.next();
            if (next == null || next.get() == null) {
                it.remove();
            }
        }
    }

    public void trackerMemoryInfoBeforeLowMemory() {
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXLowMemory", "Before onLowMemory: \n" + getMemoryInfo());
        }
    }

    public void trackerMemoryInfoAfterLowMemory() {
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXLowMemory", "After onLowMemory: \n" + getMemoryInfo());
        }
    }

    public void uploadMemoryInfo(@NonNull String str) {
        Context applicationContext = DinamicXEngine.getApplicationContext();
        if (applicationContext == null || !this.mIsEnableUploadInfo) {
            return;
        }
        HashMap map = new HashMap();
        map.put(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, str);
        ActivityManager activityManager = (ActivityManager) applicationContext.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("availMem", (Object) ((((memoryInfo.availMem * 1.0f) / 1024.0f) / 1024.0f) + "M"));
        jSONObject.put("totalMem", (Object) ((((((float) memoryInfo.totalMem) * 1.0f) / 1024.0f) / 1024.0f) + "M"));
        jSONObject.put("threshold", (Object) ((((((float) memoryInfo.threshold) * 1.0f) / 1024.0f) / 1024.0f) + "M"));
        map.put("pss", jSONObject.toJSONString());
        Runtime runtime = Runtime.getRuntime();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("totalMemory", (Object) ((((runtime.totalMemory() * 1.0f) / 1024.0f) / 1024.0f) + "M"));
        jSONObject2.put("freeMemory", (Object) ((((((float) runtime.freeMemory()) * 1.0f) / 1024.0f) / 1024.0f) + "M"));
        jSONObject2.put("maxMemory", (Object) ((((((float) runtime.maxMemory()) * 1.0f) / 1024.0f) / 1024.0f) + "M"));
        jSONObject2.put("availableProcessors", (Object) Integer.valueOf(runtime.availableProcessors()));
        map.put("jvmHeap", jSONObject2.toJSONString());
        DXError dXError = new DXError("dinamicx");
        dXError.dxErrorInfoList = new ArrayList();
        DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo("DX_LowMemory", "DX_LowMemory", DXError.DX_LOW_MEMORY_MONITOR);
        dXError.dxErrorInfoList.add(dXErrorInfo);
        dXErrorInfo.reason = "dx_low_memory";
        dXErrorInfo.extraParams = map;
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXLowMemoryUpload", JSON.toJSONString(dXErrorInfo.extraParams));
        }
        DXAppMonitor.trackerError(dXError);
    }

    public String getMemoryInfo() {
        StringBuilder sb = new StringBuilder();
        for (WeakReference<LowMemoryListener> weakReference : this.mLowMemoryListenerRefs) {
            if (weakReference != null && weakReference.get() != null) {
                String memoryInfo = weakReference.get().getMemoryInfo();
                if (!TextUtils.isEmpty(memoryInfo)) {
                    sb.append(memoryInfo);
                    sb.append("\n");
                }
            }
        }
        return sb.toString();
    }
}
