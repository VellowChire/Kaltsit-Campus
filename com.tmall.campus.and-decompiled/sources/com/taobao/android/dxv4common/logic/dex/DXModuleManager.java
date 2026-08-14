package com.taobao.android.dxv4common.logic.dex;

import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.download.DXIOUtils;
import com.taobao.android.dinamicx.template.download.HttpDownloader;
import com.taobao.android.dinamicx.template.download.IDXDownloader;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.util.DXttid;
import com.taobao.android.dxv4common.logic.dex.bridge.DXNativeLogicLoader;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class DXModuleManager {
    private static final String ASSET_DEPENDENCIES_DIR = "dinamicx/native_logic_dependencies/dependencies.json";
    private static final String ROOT_DIR = "dinamicx_logic/native_logic_dependencies";
    private static final String SEPARATOR = "/";
    private IDXDownloader dxDownloader;
    private File fileRoorPath;
    private Map<String, Map<String, DXNativeLogicLoader>> logicMaps;
    private Map<String, Map<String, DXNativeLogicLoader>> moduleDependenciesMap;

    public interface IDXModuleLoadCallback {
        void onFail(String str);

        void onFinish(List<DXNativeLogicLoader> list);
    }

    public interface IModuleDownloadCallback {
        void onFail(JSONArray jSONArray);

        void onFinish();
    }

    public /* synthetic */ DXModuleManager(RunnableC200331 runnableC200331) {
        this();
    }

    private DXModuleManager() {
        this.moduleDependenciesMap = new ConcurrentHashMap();
        this.logicMaps = new ConcurrentHashMap();
        if (this.dxDownloader == null) {
            this.dxDownloader = new HttpDownloader();
        } else {
            this.dxDownloader = DXGlobalCenter.getDxDownloader();
        }
        File file = new File(DinamicXEngine.getApplicationContext().getFilesDir(), ROOT_DIR);
        this.fileRoorPath = file;
        if (file.exists()) {
            return;
        }
        this.fileRoorPath.mkdirs();
    }

    public static DXModuleManager getInstance() {
        return DXModuleManagerHolder.INSTANCE;
    }

    public static class DXModuleManagerHolder {
        private static final DXModuleManager INSTANCE = new DXModuleManager(null);

        private DXModuleManagerHolder() {
        }
    }

    public void load(String str, IDXModuleLoadCallback iDXModuleLoadCallback) {
        JSONArray array = JSON.parseArray(str);
        if (array == null || array.size() == 0) {
            iDXModuleLoadCallback.onFinish(null);
            return;
        }
        long jNanoTime = System.nanoTime();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            DXRunnableManager.runOnWorkThread(new RunnableC200331(array, iDXModuleLoadCallback, jNanoTime));
            return;
        }
        download(array, null);
        List<DXNativeLogicLoader> listAfterDownload = afterDownload(array);
        if (iDXModuleLoadCallback != null) {
            iDXModuleLoadCallback.onFinish(listAfterDownload);
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.dxv4common.logic.dex.DXModuleManager$1 */
    public class RunnableC200331 implements Runnable {
        final /* synthetic */ IDXModuleLoadCallback val$callback;
        final /* synthetic */ long val$downloadId;
        final /* synthetic */ JSONArray val$moduleArray;

        public RunnableC200331(JSONArray jSONArray, IDXModuleLoadCallback iDXModuleLoadCallback, long j) {
            this.val$moduleArray = jSONArray;
            this.val$callback = iDXModuleLoadCallback;
            this.val$downloadId = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            DXModuleManager.this.download(this.val$moduleArray, new IModuleDownloadCallback() { // from class: com.taobao.android.dxv4common.logic.dex.DXModuleManager.1.1
                @Override // com.taobao.android.dxv4common.logic.dex.DXModuleManager.IModuleDownloadCallback
                public void onFinish() {
                    RunnableC200331 runnableC200331 = RunnableC200331.this;
                    List<DXNativeLogicLoader> listAfterDownload = DXModuleManager.this.afterDownload(runnableC200331.val$moduleArray);
                    IDXModuleLoadCallback iDXModuleLoadCallback = RunnableC200331.this.val$callback;
                    if (iDXModuleLoadCallback != null) {
                        iDXModuleLoadCallback.onFinish(listAfterDownload);
                    }
                }

                @Override // com.taobao.android.dxv4common.logic.dex.DXModuleManager.IModuleDownloadCallback
                public void onFail(JSONArray jSONArray) {
                    String str = RunnableC200331.this.val$downloadId + " first download fail , retry " + JSON.toJSONString(jSONArray);
                    DXRemoteLog.remoteLoge(str);
                    DXError dXError = new DXError("dinamicx");
                    DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_V4_LOGIC, DXMonitorConstant.DX_MONITOR_V4_LOGIC_ERROR, DXError.DX_V4_LOGIC_4100005);
                    dXErrorInfo.reason = str;
                    dXError.dxErrorInfoList.add(dXErrorInfo);
                    DXAppMonitor.trackerError(dXError);
                    DXModuleManager.this.download(jSONArray, new IModuleDownloadCallback() { // from class: com.taobao.android.dxv4common.logic.dex.DXModuleManager.1.1.1
                        @Override // com.taobao.android.dxv4common.logic.dex.DXModuleManager.IModuleDownloadCallback
                        public void onFinish() {
                            RunnableC200331 runnableC200331 = RunnableC200331.this;
                            List<DXNativeLogicLoader> listAfterDownload = DXModuleManager.this.afterDownload(runnableC200331.val$moduleArray);
                            IDXModuleLoadCallback iDXModuleLoadCallback = RunnableC200331.this.val$callback;
                            if (iDXModuleLoadCallback != null) {
                                iDXModuleLoadCallback.onFinish(listAfterDownload);
                            }
                        }

                        @Override // com.taobao.android.dxv4common.logic.dex.DXModuleManager.IModuleDownloadCallback
                        public void onFail(JSONArray jSONArray2) {
                            String str2 = RunnableC200331.this.val$downloadId + " second download failed " + JSON.toJSONString(jSONArray2);
                            IDXModuleLoadCallback iDXModuleLoadCallback = RunnableC200331.this.val$callback;
                            if (iDXModuleLoadCallback != null) {
                                iDXModuleLoadCallback.onFail(str2);
                            }
                            DXRemoteLog.remoteLoge(str2);
                            DXError dXError2 = new DXError("dinamicx");
                            DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_V4_LOGIC, DXMonitorConstant.DX_MONITOR_V4_LOGIC_ERROR, DXError.DX_V4_LOGIC_4100006);
                            dXErrorInfo2.reason = str2;
                            dXError2.dxErrorInfoList.add(dXErrorInfo2);
                            DXAppMonitor.trackerError(dXError2);
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized List<DXNativeLogicLoader> afterDownload(JSONArray jSONArray) {
        String string;
        String string2;
        String str;
        String str2;
        DXNativeLogicLoader dXNativeLogicLoader;
        String str3 = null;
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            if (DXttid.getInstance().isGp()) {
                return arrayList;
            }
            int size = jSONArray.size();
            String string3 = "baseMain";
            String string4 = "1";
            String string5 = null;
            String string6 = null;
            int i = 0;
            while (i < size) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    string2 = jSONObject.getString("name");
                    string = jSONObject.getString("version");
                } else {
                    string = str3;
                    string2 = string;
                }
                int i2 = i - 1;
                if (i2 >= 0 && i2 < size) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                    if (jSONObject2 != null) {
                        string3 = jSONObject2.getString("name");
                        string4 = jSONObject2.getString("version");
                    }
                } else {
                    string3 = "baseMain";
                    string4 = "1";
                }
                String str4 = string3;
                String str5 = string4;
                int i3 = i + 1;
                if (i3 >= 0 && i3 < size) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                    if (jSONObject3 != null) {
                        string5 = jSONObject3.getString("name");
                        string6 = jSONObject3.getString("version");
                    }
                    str = string5;
                    str2 = string6;
                } else {
                    str = "null";
                    str2 = "null";
                }
                String str6 = string;
                String strGeneratorKey = generatorKey(str4, str5, string2, string, str, str2);
                String string7 = jSONObject.getString("type");
                Map<String, DXNativeLogicLoader> concurrentHashMap = this.logicMaps.get(string2);
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap<>();
                    this.logicMaps.put(string2, concurrentHashMap);
                }
                DXNativeLogicLoader dXNativeLogicLoader2 = concurrentHashMap.get(strGeneratorKey);
                if (dXNativeLogicLoader2 != null) {
                    if (DinamicXEngine.isDebug()) {
                        DXLog.m78473e("获取到logicLoader  直接跳出  " + strGeneratorKey);
                    }
                    if (DXABGlobalManager.isOpenReleaseLog()) {
                        DXLog.releaseLog("获取到logicLoader memoryCacheVersion " + strGeneratorKey + "  loader  " + dXNativeLogicLoader2.hashCode() + " thread " + Thread.currentThread().getName());
                    }
                    arrayList.add(dXNativeLogicLoader2);
                } else {
                    String str7 = this.fileRoorPath.getAbsolutePath() + SEPARATOR + string2 + SEPARATOR + str6 + SEPARATOR + string2 + "." + string7;
                    if (i == 0) {
                        dXNativeLogicLoader = new DXNativeLogicLoader(str7, true);
                    } else {
                        DXNativeLogicLoader dXNativeLogicLoader3 = (DXNativeLogicLoader) arrayList.get(arrayList.size() - 1);
                        String name = dXNativeLogicLoader3.getName();
                        String version = dXNativeLogicLoader3.getVersion();
                        str4 = name;
                        str5 = version;
                        dXNativeLogicLoader = new DXNativeLogicLoader(str7, false, null, null, dXNativeLogicLoader3, name, version, str, str2, string2, str6);
                    }
                    if (DXABGlobalManager.isOpenReleaseLog()) {
                        DXLog.releaseLog("put memoryCacheVersion " + strGeneratorKey + "  loader  " + dXNativeLogicLoader.hashCode() + " thread " + Thread.currentThread().getName());
                    }
                    concurrentHashMap.put(strGeneratorKey, dXNativeLogicLoader);
                    arrayList.add(dXNativeLogicLoader);
                }
                string3 = str4;
                string4 = str5;
                string5 = str;
                string6 = str2;
                i = i3;
                str3 = null;
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
        return arrayList;
    }

    private String generatorKey(String str, String str2, String str3, String str4, String str5, String str6) {
        return str + "-" + str2 + "-" + str3 + "-" + str4 + '-' + str5 + "-" + str6;
    }

    public void init() {
        DXRunnableManager.runOnWorkThread(new Runnable() { // from class: com.taobao.android.dxv4common.logic.dex.DXModuleManager.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    DXModuleManager.this.download(JSON.parseArray(new String(DXIOUtils.readFromAssetsPath(DXModuleManager.ASSET_DEPENDENCIES_DIR))), null);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void download(JSONArray jSONArray, IModuleDownloadCallback iModuleDownloadCallback) {
        if (jSONArray == null || jSONArray.size() == 0) {
            if (iModuleDownloadCallback != null) {
                iModuleDownloadCallback.onFinish();
                return;
            }
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.size(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String string = jSONObject.getString("name");
            String string2 = jSONObject.getString("version");
            String string3 = jSONObject.getString("type");
            String string4 = jSONObject.getString("url");
            String str = this.fileRoorPath.getAbsolutePath() + SEPARATOR + string + SEPARATOR + string2 + SEPARATOR + string + "." + string3;
            if (!new File(str).exists()) {
                byte[] bArrDownLoad = downLoad(string4);
                if (bArrDownLoad == null || bArrDownLoad.length == 0) {
                    jSONArray2.add(jSONObject);
                } else if (!DXIOUtils.writeTemplateToFile(str, bArrDownLoad, false)) {
                    jSONArray2.add(jSONObject);
                }
            }
        }
        if (!DXConfigCenter.downloadOptimize()) {
            if (iModuleDownloadCallback != null) {
                iModuleDownloadCallback.onFinish();
            }
        } else if (iModuleDownloadCallback != null) {
            if (jSONArray2.size() == 0) {
                iModuleDownloadCallback.onFinish();
            } else {
                iModuleDownloadCallback.onFail(jSONArray2);
            }
        }
    }

    private byte[] downLoad(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.dxDownloader.download(str);
    }

    public void clearMemoryCache() {
        Map<String, Map<String, DXNativeLogicLoader>> map = this.logicMaps;
        if (map != null) {
            map.clear();
        }
    }

    public void clearDiskCache() {
        deleteOldFile("atomicfu-jvm-0.21.0");
        deleteOldFile("stdlibV1-megability-release");
    }

    private boolean deleteOldFile(String str) {
        File file = new File(this.fileRoorPath.getAbsolutePath() + SEPARATOR + str);
        if (!file.exists()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        long jLastModified = fileArrListFiles[0].lastModified();
        for (File file2 : fileArrListFiles) {
            if (file2.lastModified() < jLastModified) {
                deleteDir(file2);
            }
        }
        return true;
    }

    private boolean deleteDir(File file) {
        String[] list;
        if (file != null && file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!deleteDir(new File(file, str))) {
                    return false;
                }
            }
        }
        if (file != null) {
            DXLog.m78477e("DXModuleManager", " dir " + file.getAbsoluteFile());
        }
        return file != null && file.delete();
    }
}
