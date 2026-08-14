package com.taobao.android.dinamicx.template.download;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.anythink.core.p212d.p214b.C5255e;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXResult;
import com.taobao.android.dinamicx.DXTemplateManager;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.notification.DXNotificationCenter;
import com.taobao.android.dinamicx.template.DXTemplateDBManager;
import com.taobao.android.dinamicx.template.DXTemplateInfoManager;
import com.taobao.android.dinamicx.template.DXTemplateStorageManager;
import com.taobao.android.dinamicx.template.loader.DXFileManager;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.dinamicx.thread.DXDownLoadRunnable;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.util.DXttid;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class DXDownloadManager {
    private static final String SPLIT = "._dxv4";
    private WeakReference<DXNotificationCenter> centerWeakReference;
    private Map<String, DXTemplateItem> downloadingRemoteTemplateMap;
    private IDXDownloader dxDownloader;

    public interface IDXDownloadCallback {
        void onFailed(DXResult<DXTemplateItem> dXResult);

        void onFinished(DXTemplateItem dXTemplateItem);
    }

    public DXDownloadManager(IDXDownloader iDXDownloader, DXNotificationCenter dXNotificationCenter, Map<String, DXTemplateItem> map) {
        if (iDXDownloader == null) {
            this.dxDownloader = new HttpDownloader();
        } else {
            this.dxDownloader = iDXDownloader;
        }
        this.centerWeakReference = new WeakReference<>(dXNotificationCenter);
        this.downloadingRemoteTemplateMap = map;
    }

    public void downloadTemplates(final String str, final List<DXTemplateItem> list, final IDXUnzipCallback iDXUnzipCallback, final boolean z) {
        if (list == null || list.size() <= 0) {
            return;
        }
        DXDownLoadRunnable dXDownLoadRunnable = new DXDownLoadRunnable(0, new Runnable() { // from class: com.taobao.android.dinamicx.template.download.DXDownloadManager.1
            @Override // java.lang.Runnable
            public void run() {
                for (DXTemplateItem dXTemplateItem : list) {
                    final long jNanoTime = System.nanoTime();
                    final DXDownloadResult dXDownloadResult = new DXDownloadResult();
                    DXRemoteLog.remoteLoge("开始下载模板" + dXTemplateItem.toString());
                    DXDownloadManager.this.downloadItem(str, dXTemplateItem, iDXUnzipCallback, new IDXDownloadCallback() { // from class: com.taobao.android.dinamicx.template.download.DXDownloadManager.1.1
                        @Override // com.taobao.android.dinamicx.template.download.DXDownloadManager.IDXDownloadCallback
                        public void onFinished(DXTemplateItem dXTemplateItem2) {
                            if (DXConfigCenter.isEnableRemoteDownloadDistinct()) {
                                RunnableC197821 runnableC197821 = RunnableC197821.this;
                                DXDownloadManager.this.removeRemoteTemplate(str, dXTemplateItem2);
                            }
                            DXDownloadResult dXDownloadResult2 = dXDownloadResult;
                            dXDownloadResult2.isSuccess = true;
                            dXDownloadResult2.item = dXTemplateItem2;
                            DXNotificationCenter dXNotificationCenter = (DXNotificationCenter) DXDownloadManager.this.centerWeakReference.get();
                            if (dXNotificationCenter != null && z) {
                                DXRemoteLog.remoteLoge("模板下载通知");
                                dXNotificationCenter.postNotification(dXDownloadResult);
                            }
                            DXRemoteLog.remoteLoge("模板下载完成" + dXTemplateItem2.toString());
                            RunnableC197821 runnableC1978212 = RunnableC197821.this;
                            DXDownloadManager.this.trackerDownloadPerform(DXMonitorConstant.DX_MONITOR_DOWNLOADER_DOWNLOAD_COUNT, str, dXTemplateItem2, System.nanoTime() - jNanoTime);
                        }

                        @Override // com.taobao.android.dinamicx.template.download.DXDownloadManager.IDXDownloadCallback
                        public void onFailed(DXResult<DXTemplateItem> dXResult) {
                            if (DXConfigCenter.isEnableRemoteDownloadDistinct()) {
                                RunnableC197821 runnableC197821 = RunnableC197821.this;
                                DXDownloadManager.this.removeRemoteTemplate(str, dXResult.result);
                            }
                            DXDownloadResult dXDownloadResult2 = dXDownloadResult;
                            dXDownloadResult2.isSuccess = false;
                            dXDownloadResult2.item = dXResult.result;
                            DXNotificationCenter dXNotificationCenter = (DXNotificationCenter) DXDownloadManager.this.centerWeakReference.get();
                            if (dXNotificationCenter != null && z) {
                                dXNotificationCenter.postNotification(dXDownloadResult);
                            }
                            DXTemplateItem dXTemplateItem2 = dXResult.result;
                            if (dXTemplateItem2 != null && !TextUtils.isEmpty(dXTemplateItem2.templateUrl)) {
                                DXError dXError = new DXError(str);
                                dXError.dxErrorInfoList = new ArrayList();
                                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_DOWNLOADER, DXMonitorConstant.DX_MONITOR_DOWNLOADER_DOWNLOAD_COUNT, DXError.DX_TEMPLATE_DOWNLOAD_COUNT);
                                dXError.dxTemplateItem = dXResult.result;
                                dXError.dxErrorInfoList.add(dXErrorInfo);
                                DXDownloadManager.this.trackerError(dXError);
                            }
                            DXDownloadManager.this.trackerError(dXResult.getDxError());
                            if (dXDownloadResult.item != null) {
                                DXRemoteLog.remoteLoge("模板下载失败" + dXDownloadResult.item.toString());
                                return;
                            }
                            DXRemoteLog.remoteLoge("模板下载失败 result.item ==null");
                        }
                    });
                }
            }
        });
        if (z) {
            DXRunnableManager.runForDownLoad(dXDownLoadRunnable);
        } else {
            dXDownLoadRunnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void downloadItem(String str, DXTemplateItem dXTemplateItem, IDXUnzipCallback iDXUnzipCallback, IDXDownloadCallback iDXDownloadCallback) {
        byte[] bArrDownload;
        DXResult<DXTemplateItem> dXResult = new DXResult<>();
        DXError dXError = new DXError(str);
        String strUrlParser = urlParser(dXTemplateItem.templateUrl);
        if (!TextUtils.isEmpty(strUrlParser)) {
            IDXDownloader iDXDownloader = this.dxDownloader;
            if (iDXDownloader instanceof HttpDownloader) {
                bArrDownload = ((HttpDownloader) iDXDownloader).download(strUrlParser, str, dXTemplateItem);
            } else {
                bArrDownload = iDXDownloader.download(strUrlParser);
            }
        } else {
            DXRemoteLog.remoteLoge(str + "传入的url是空 " + dXTemplateItem.getIdentifier());
            bArrDownload = null;
        }
        if (bArrDownload == null) {
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_DOWNLOADER, DXMonitorConstant.DX_MONITOR_DOWNLOADER_DOWNLOAD, TextUtils.isEmpty(strUrlParser) ? DXError.DX_DB_OPEN_ERROR_38 : 60000);
            dXResult.result = dXTemplateItem;
            dXError.dxTemplateItem = dXTemplateItem;
            dXError.dxErrorInfoList.add(dXErrorInfo);
            dXResult.setDxError(dXError);
            iDXDownloadCallback.onFailed(dXResult);
            return;
        }
        if (DXIOUtils.unzip(dXTemplateItem, bArrDownload, DXFileManager.getInstance().getFilePath() + DXTemplateNamePathUtil.DIR + str + DXTemplateNamePathUtil.DIR + dXTemplateItem.name + DXTemplateNamePathUtil.DIR + dXTemplateItem.version + DXTemplateNamePathUtil.DIR, iDXUnzipCallback, dXError)) {
            iDXDownloadCallback.onFinished(dXTemplateItem);
            return;
        }
        dXResult.result = dXTemplateItem;
        dXResult.setDxError(dXError);
        iDXDownloadCallback.onFailed(dXResult);
    }

    private String urlParser(String str) {
        if (TextUtils.isEmpty(str) || str.indexOf(SPLIT) < 0) {
            return str;
        }
        String str2 = str.split(SPLIT)[0];
        if (DXttid.getInstance().isGp()) {
            return str2 + "_js.zip";
        }
        return str2 + "_android.zip";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackerDownloadPerform(String str, String str2, DXTemplateItem dXTemplateItem, long j) {
        DXAppMonitor.trackerPerform(2, str2, DXMonitorConstant.DX_MONITOR_DOWNLOADER, str, dXTemplateItem, null, j, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackerError(DXError dXError) {
        DXAppMonitor.trackerError(dXError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean removeRemoteTemplate(String str, DXTemplateItem dXTemplateItem) {
        Map<String, DXTemplateItem> map;
        if (dXTemplateItem != null && (map = this.downloadingRemoteTemplateMap) != null && !map.isEmpty()) {
            String key = DXTemplateManager.getKey(str, dXTemplateItem);
            for (Map.Entry<String, DXTemplateItem> entry : this.downloadingRemoteTemplateMap.entrySet()) {
                if (key.equals(entry.getKey())) {
                    this.downloadingRemoteTemplateMap.remove(entry.getKey());
                    if (!DinamicXEngine.isDebug()) {
                        return true;
                    }
                    DXLog.m78472d("DXDownloadManager", key + " 已在下载完成，从队列移除 " + this.downloadingRemoteTemplateMap.size());
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean preDownloadTemplate(Map<String, Object> map) {
        if (!DXConfigCenter.preDownloadOpen() || map == null || map.isEmpty()) {
            return false;
        }
        HashMap map2 = new HashMap();
        map2.put("content", map.toString());
        DXAppMonitor.trackerPerform(2, "Predownload_trigger", DXMonitorConstant.DX_MONITOR_PRE_DOWNLOADER, "Predownload_trigger", null, map2, 0.0d, true);
        JSONObject jSONObject = (JSONObject) map.get("ext");
        final String str = jSONObject == null ? null : (String) jSONObject.get("androidEngineId");
        JSONObject jSONObject2 = (JSONObject) map.get("templates");
        JSONArray jSONArray = jSONObject2 != null ? (JSONArray) jSONObject2.get(C5255e.a.f18114h) : null;
        if (jSONArray == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.size(); i++) {
            JSONObject jSONObject3 = (JSONObject) jSONArray.get(i);
            if (jSONObject3 == null) {
                return false;
            }
            DXTemplateItem dXTemplateItem = new DXTemplateItem();
            dXTemplateItem.name = (String) jSONObject3.get(DXTemplateStorageManager.CONFIG_KEY_TEMPLATE_NAME);
            dXTemplateItem.version = Long.parseLong((String) jSONObject3.get("version"));
            dXTemplateItem.templateUrl = (String) jSONObject3.get("url");
            arrayList.add(dXTemplateItem);
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        DXPreDownloadManager.downloadTemplates(str, arrayList, new IDXUnzipCallback() { // from class: com.taobao.android.dinamicx.template.download.DXDownloadManager.2
            @Override // com.taobao.android.dinamicx.template.download.IDXUnzipCallback
            public boolean onUnzipFinished(DXTemplateItem dXTemplateItem2, Map<String, byte[]> map3) {
                if (map3 == null || map3.size() <= 0) {
                    return false;
                }
                int size = map3.size();
                AtomicInteger atomicInteger = new AtomicInteger();
                for (Map.Entry<String, byte[]> entry : map3.entrySet()) {
                    if (DXFileManager.getInstance().save(entry.getKey(), entry.getValue()) && atomicInteger.incrementAndGet() == size) {
                        DXTemplateDBManager.getInstance().insertTemplateItem(str, dXTemplateItem2);
                    }
                }
                DXTemplateInfoManager.getInstance().updateTemplate(str, 1L, dXTemplateItem2);
                return true;
            }
        }, true);
        return true;
    }
}
