package com.taobao.android.dinamicx;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.DXButterWidgetNodeCacheManager;
import com.taobao.android.dinamicx.template.DXTemplateDBManager;
import com.taobao.android.dinamicx.template.DXTemplateDowngradeManager;
import com.taobao.android.dinamicx.template.DXTemplateInfoManager;
import com.taobao.android.dinamicx.template.DXTemplateStorageManager;
import com.taobao.android.dinamicx.template.DXWidgetNodeCacheManager;
import com.taobao.android.dinamicx.template.download.DXDownloadManager;
import com.taobao.android.dinamicx.template.download.DXIOUtils;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.download.DXTemplatePackageInfo;
import com.taobao.android.dinamicx.template.download.IDXUnzipCallback;
import com.taobao.android.dinamicx.template.loader.DXFileManager;
import com.taobao.android.dinamicx.template.loader.DXPackageManager;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.dinamicx.thread.DXDownLoadRunnable;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.util.DXttid;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXV3WrapperLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class DXTemplateManager extends DXBaseClass {
    private static Map<String, DXTemplateItem> downloadingRemoteTemplateMap = new ConcurrentHashMap();
    protected Context context;
    private DXTemplateDowngradeManager downgradeManager;
    private DXDownloadManager downloader;
    private long engineId;
    protected DXPackageManager loaderManager;

    public DXPackageManager getLoaderManager() {
        return this.loaderManager;
    }

    public DXTemplateManager(DXEngineContext dXEngineContext, final Context context) {
        super(dXEngineContext);
        this.context = context;
        this.engineId = getConfig().getEngineId();
        this.loaderManager = new DXPackageManager(getConfig().isEnableSmoothButter());
        this.downgradeManager = new DXTemplateDowngradeManager(getConfig().downgradeType);
        this.downloader = new DXDownloadManager(DXGlobalCenter.dxDownloader, dXEngineContext.getEngine().dxNotificationCenter, downloadingRemoteTemplateMap);
        final String bizType = getConfig().getBizType();
        DXRunnableManager.runOnWorkThread(new Runnable() { // from class: com.taobao.android.dinamicx.DXTemplateManager.1
            @Override // java.lang.Runnable
            public void run() {
                DXTemplateDBManager.getInstance().init(context, "dinamicx", bizType);
            }
        });
        DXFileManager.getInstance().initFilePath(context);
        loadPresetTemplateInfoList();
    }

    private void loadPresetTemplateInfoList() {
        if (DXTemplateInfoManager.getInstance().needLoadPresetTemplateInfo(this.bizType)) {
            JSONObject presetTemplateInfo = DXIOUtils.readPresetTemplateInfo(this.bizType, DXTemplateNamePathUtil.ASSET_PRESET_TEMPLATE_INFOLIST);
            if (DXttid.getInstance().isGp()) {
                JSONObject presetTemplateInfo2 = DXIOUtils.readPresetTemplateInfo(this.bizType, DXTemplateNamePathUtil.ASSET_SUB_PRESET_TEMPLATE_INFOLIST);
                if (presetTemplateInfo != null && presetTemplateInfo2 != null) {
                    presetTemplateInfo2.putAll(presetTemplateInfo);
                    DXTemplateInfoManager.getInstance().putPresetTemplateInfo(this.bizType, presetTemplateInfo2);
                    return;
                } else {
                    DXTemplateInfoManager.getInstance().putPresetTemplateInfo(this.bizType, presetTemplateInfo);
                    return;
                }
            }
            DXTemplateInfoManager.getInstance().putPresetTemplateInfo(this.bizType, presetTemplateInfo);
        }
    }

    public synchronized DXWidgetNode getTemplateWT(DXRuntimeContext dXRuntimeContext) {
        return getTemplateWT(dXRuntimeContext, true);
    }

    public synchronized DXWidgetNode getTemplateWT(DXRuntimeContext dXRuntimeContext, boolean z) {
        String str;
        DXWidgetNode cache;
        if (dXRuntimeContext == null) {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_RENDER, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_GET_TEMPLATE_WT, DXError.DX_LOAD_WT_ERROR_400014));
            DXRemoteLog.remoteLoge(" getTemplateWT DX_LOAD_WT_ERROR_400014  runtimeContext == null ");
            return null;
        }
        DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXRuntimeContext.cloneWithWidgetNode(null);
        DXError dXError = new DXError(this.bizType);
        dXRuntimeContextCloneWithWidgetNode.dxError = dXError;
        dXError.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
        DXRuntimeContextBase dXRuntimeContextBaseCloneContextBase = dXRuntimeContextCloneWithWidgetNode.runtimeContextBase.cloneContextBase();
        dXRuntimeContextCloneWithWidgetNode.runtimeContextBase = dXRuntimeContextBaseCloneContextBase;
        dXRuntimeContextBaseCloneContextBase.userContext = null;
        dXRuntimeContextBaseCloneContextBase.dxUserContext = null;
        DXTemplateItem dxTemplateItem = dXRuntimeContextCloneWithWidgetNode.getDxTemplateItem();
        if (dxTemplateItem == null) {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_RENDER, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_GET_TEMPLATE_WT, DXError.DX_LOAD_WT_ERROR_400016));
            DXRemoteLog.remoteLoge(" getTemplateWT DX_LOAD_WT_ERROR_400016");
            return null;
        }
        if (isTemplateExist(dxTemplateItem)) {
            DXTemplatePackageInfo dXTemplatePackageInfo = dxTemplateItem.packageInfo;
            if (dXTemplatePackageInfo == null || TextUtils.isEmpty(dXTemplatePackageInfo.mainFilePath)) {
                dxTemplateItem.packageInfo = DXTemplateInfoManager.getInstance().getPackageInfo(this.bizType, dxTemplateItem);
            }
            if (dxTemplateItem.packageInfo == null) {
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_RENDER, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_GET_TEMPLATE_WT, DXError.DX_GET_PACKAGEINFO_NULL));
                DXRemoteLog.remoteLoge("getTemplateWT templateItem.packageInfo == null 400011");
                return null;
            }
            boolean zIsEnableButter = dXRuntimeContext.isEnableButter(this.bizType);
            if (zIsEnableButter) {
                cache = DXButterWidgetNodeCacheManager.getInstance().getCache(this.bizType, dxTemplateItem, dXRuntimeContext.getEngine());
            } else {
                cache = DXWidgetNodeCacheManager.getInstance().getCache(this.bizType, dxTemplateItem, dXRuntimeContext.getEngine());
            }
            if (cache == null) {
                DXRemoteLog.remoteLoge(dxTemplateItem.getIdentifier() + " cache widgetTree == null");
                long jNanoTime = System.nanoTime();
                cache = this.loaderManager.load(dxTemplateItem, dXRuntimeContextCloneWithWidgetNode, this.context);
                if (cache == null) {
                    DXRemoteLog.remoteLoge(" load widgetTree == null 400012");
                    dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_RENDER, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_GET_TEMPLATE_WT, DXError.DX_LOAD_WT_NULL));
                }
                DXAppMonitor.trackerPerform(3, this.bizType, DXMonitorConstant.DX_MONITOR_TEMPLATE, "Pipeline_Stage_Load_Binary", dxTemplateItem, null, System.nanoTime() - jNanoTime, true);
                if (cache != null) {
                    dXRuntimeContext.putPerformTrackerData("loadBinaryUseFileCache", "true");
                    dXRuntimeContext.putPerformTrackerData("loadBinaryFromCache", "false");
                    cache.setStatFlag(1);
                    if (!cache.isV4Node() && zIsEnableButter) {
                        DXButterWidgetNodeCacheManager.getInstance().putCache(this.bizType, dxTemplateItem, cache);
                    } else {
                        DXWidgetNodeCacheManager.getInstance().putCache(this.bizType, dxTemplateItem, cache);
                    }
                }
            } else {
                dXRuntimeContext.putPerformTrackerData("loadBinaryUseFileCache", "false");
                dXRuntimeContext.putPerformTrackerData("loadBinaryFromCache", "true");
                DXLog.releaseLog("命中原型树缓存: " + dXRuntimeContext.getTemplateId());
            }
            DXWidgetNode dXWidgetNodeCheckRootLayoutWidgetNode = cache;
            if (dXWidgetNodeCheckRootLayoutWidgetNode == null && dXRuntimeContext.getDxError() != null && dXRuntimeContext.getDxError().dxErrorInfoList != null && dXRuntimeContextCloneWithWidgetNode.getDxError() != null && dXRuntimeContextCloneWithWidgetNode.getDxError().dxErrorInfoList != null) {
                dXRuntimeContext.getDxError().dxErrorInfoList.addAll(dXRuntimeContextCloneWithWidgetNode.getDxError().dxErrorInfoList);
            }
            if (z) {
                dXWidgetNodeCheckRootLayoutWidgetNode = checkRootLayoutWidgetNode(dXWidgetNodeCheckRootLayoutWidgetNode, dXRuntimeContext, dxTemplateItem, dXRuntimeContextCloneWithWidgetNode, zIsEnableButter);
            }
            return dXWidgetNodeCheckRootLayoutWidgetNode;
        }
        if (dxTemplateItem.packageInfo != null) {
            str = dxTemplateItem.getIdentifier() + dxTemplateItem.packageInfo.mainFilePath;
        } else {
            str = null;
        }
        DXRemoteLog.remoteLoge(" load widgetTree == null DX_LOAD_WT_ERROR_400015  isTemplateNotExist" + str);
        return null;
    }

    public boolean isTemplateExist(DXTemplateItem dXTemplateItem) {
        long jNanoTime = System.nanoTime();
        boolean zIsTemplateExist = DXTemplateInfoManager.getInstance().isTemplateExist(this.bizType, dXTemplateItem);
        trackerPerform(DXMonitorConstant.DX_MONITOR_TEMPLATE_EXIST, this.bizType, dXTemplateItem, System.nanoTime() - jNanoTime, null);
        return zIsTemplateExist;
    }

    public DXTemplateItem fetchPresetTemplate(DXTemplateItem dXTemplateItem) {
        long jNanoTime = System.nanoTime();
        DXTemplateItem dXTemplateItemFetchPresetTemplate = this.downgradeManager.fetchPresetTemplate(this.bizType, this.engineId, dXTemplateItem);
        trackerPerform(DXMonitorConstant.DX_MONITOR_TEMPLATE_FETCH, this.bizType, dXTemplateItem, System.nanoTime() - jNanoTime, dXTemplateItemFetchPresetTemplate);
        return dXTemplateItemFetchPresetTemplate;
    }

    public DXTemplateItem fetchTemplate(DXTemplateItem dXTemplateItem) {
        long jNanoTime = System.nanoTime();
        DXTemplateItem dXTemplateItemFetchTemplate = this.downgradeManager.fetchTemplate(this.bizType, this.engineId, dXTemplateItem);
        DXTemplateStorageManager.trackerTemplateDirty(this.bizType, this.engineId, dXTemplateItem);
        trackerPerform(DXMonitorConstant.DX_MONITOR_TEMPLATE_FETCH, this.bizType, dXTemplateItem, System.nanoTime() - jNanoTime, dXTemplateItemFetchTemplate);
        return dXTemplateItemFetchTemplate;
    }

    public void downgradeTemplate(DXTemplateItem dXTemplateItem) {
        this.downgradeManager.startStrategy(this.bizType, this.engineId, dXTemplateItem);
    }

    public void downloadTemplates(List<DXTemplateItem> list, String str) {
        if (DXConfigCenter.mergeDownload()) {
            downloadTemplates(list, str, null, true);
        } else {
            this.downloader.downloadTemplates(this.bizType, getTemplateDownloadTaskList(list, str).downloadTaskTemplates, new IDXUnzipCallback() { // from class: com.taobao.android.dinamicx.DXTemplateManager.2
                @Override // com.taobao.android.dinamicx.template.download.IDXUnzipCallback
                public boolean onUnzipFinished(final DXTemplateItem dXTemplateItem, Map<String, byte[]> map) {
                    if (map == null || map.size() <= 0) {
                        return false;
                    }
                    final int size = map.size();
                    final AtomicInteger atomicInteger = new AtomicInteger();
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    for (Map.Entry<String, byte[]> entry : map.entrySet()) {
                        final String key = entry.getKey();
                        final byte[] value = entry.getValue();
                        DXFileManager.getInstance().putFileCache(key, value);
                        if (DXConfigCenter.isBugfixForDownload()) {
                            DXTemplateManager.this.saveAndInsertTemplateDownloadResult(atomicInteger, key, size, dXTemplateItem, value, atomicBoolean);
                        } else {
                            DXRunnableManager.runForDownLoad(new DXDownLoadRunnable(2, new Runnable() { // from class: com.taobao.android.dinamicx.DXTemplateManager.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (DXFileManager.getInstance().save(key, value) && atomicInteger.incrementAndGet() == size) {
                                        DXTemplateDBManager.getInstance().insertTemplateItem(DXTemplateManager.this.bizType, dXTemplateItem);
                                    }
                                }
                            }));
                        }
                    }
                    if (DXConfigCenter.dinamicBugfixForDownloadFileWrite()) {
                        if (atomicBoolean.get()) {
                            DXTemplateInfoManager dXTemplateInfoManager = DXTemplateInfoManager.getInstance();
                            DXTemplateManager dXTemplateManager = DXTemplateManager.this;
                            dXTemplateInfoManager.updateTemplate(dXTemplateManager.bizType, dXTemplateManager.engineId, dXTemplateItem);
                            return true;
                        }
                        DXRemoteLog.remoteLoge("1 有文件写入失败 不在通知");
                        return false;
                    }
                    DXTemplateInfoManager dXTemplateInfoManager2 = DXTemplateInfoManager.getInstance();
                    DXTemplateManager dXTemplateManager2 = DXTemplateManager.this;
                    dXTemplateInfoManager2.updateTemplate(dXTemplateManager2.bizType, dXTemplateManager2.engineId, dXTemplateItem);
                    return true;
                }
            }, true);
        }
    }

    public void saveAndInsertTemplateDownloadResult(final AtomicInteger atomicInteger, final String str, final int i, final DXTemplateItem dXTemplateItem, final byte[] bArr, final AtomicBoolean atomicBoolean) {
        if (str != null && str.endsWith(".dex")) {
            if (DXFileManager.getInstance().save(str, bArr, false)) {
                if (atomicInteger.incrementAndGet() == i) {
                    DXTemplateDBManager.getInstance().insertTemplateItem(this.bizType, dXTemplateItem);
                    atomicBoolean.set(true);
                    return;
                }
                return;
            }
            atomicBoolean.set(false);
            return;
        }
        if (DXConfigCenter.dinamicBugfixForDownloadFileWrite()) {
            if (DXFileManager.getInstance().save(str, bArr) && atomicInteger.incrementAndGet() == i) {
                atomicBoolean.set(true);
                DXTemplateDBManager.getInstance().insertTemplateItem(this.bizType, dXTemplateItem);
                return;
            }
            return;
        }
        DXRunnableManager.runForDownLoad(new DXDownLoadRunnable(2, new Runnable() { // from class: com.taobao.android.dinamicx.DXTemplateManager.3
            @Override // java.lang.Runnable
            public void run() {
                if (DXFileManager.getInstance().save(str, bArr) && atomicInteger.incrementAndGet() == i) {
                    atomicBoolean.set(true);
                    DXTemplateDBManager.getInstance().insertTemplateItem(DXTemplateManager.this.bizType, dXTemplateItem);
                }
            }
        }));
    }

    public void setUpMaxDowngradeCount(int i) {
        this.downgradeManager.setUpMaxDowngradeCount(i);
    }

    public void resetDowngradeCount() {
        this.downgradeManager.resetDowngradeCount(this.engineId);
    }

    public void destroy() {
        this.downgradeManager.resetDowngradeCount(this.engineId);
        DXTemplateDBManager.getInstance().closeDatabase();
    }

    public void downloadTemplates(List<DXTemplateItem> list, String str, final IDXDownloadCallback iDXDownloadCallback, boolean z) {
        this.downloader.downloadTemplates(this.bizType, getTemplateDownloadTaskList(list, str).downloadTaskTemplates, new IDXUnzipCallback() { // from class: com.taobao.android.dinamicx.DXTemplateManager.4
            @Override // com.taobao.android.dinamicx.template.download.IDXUnzipCallback
            public boolean onUnzipFinished(final DXTemplateItem dXTemplateItem, Map<String, byte[]> map) {
                if (map == null || map.size() <= 0) {
                    return false;
                }
                final int size = map.size();
                final AtomicInteger atomicInteger = new AtomicInteger();
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                for (Map.Entry<String, byte[]> entry : map.entrySet()) {
                    final String key = entry.getKey();
                    final byte[] value = entry.getValue();
                    DXFileManager.getInstance().putFileCache(key, value);
                    if (DXConfigCenter.isBugfixForDownload()) {
                        DXTemplateManager.this.saveAndInsertTemplateDownloadResult(atomicInteger, key, size, dXTemplateItem, value, atomicBoolean);
                    } else {
                        DXRunnableManager.runForDownLoad(new DXDownLoadRunnable(2, new Runnable() { // from class: com.taobao.android.dinamicx.DXTemplateManager.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (DXFileManager.getInstance().save(key, value) && atomicInteger.incrementAndGet() == size) {
                                    DXTemplateDBManager.getInstance().insertTemplateItem(DXTemplateManager.this.bizType, dXTemplateItem);
                                }
                            }
                        }));
                    }
                }
                if (DXConfigCenter.dinamicBugfixForDownloadFileWrite()) {
                    if (atomicBoolean.get()) {
                        DXTemplateInfoManager dXTemplateInfoManager = DXTemplateInfoManager.getInstance();
                        DXTemplateManager dXTemplateManager = DXTemplateManager.this;
                        dXTemplateInfoManager.updateTemplate(dXTemplateManager.bizType, dXTemplateManager.engineId, dXTemplateItem);
                        IDXDownloadCallback iDXDownloadCallback2 = iDXDownloadCallback;
                        if (iDXDownloadCallback2 != null) {
                            iDXDownloadCallback2.callback(dXTemplateItem);
                        }
                        return true;
                    }
                    DXError dXError = new DXError("dinamicx");
                    dXError.dxTemplateItem = dXTemplateItem;
                    DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_V4_LOGIC, DXMonitorConstant.DX_MONITOR_V4_LOGIC_ERROR, iDXDownloadCallback != null ? DXError.DX_V4_LOGIC_4100003 : DXError.DX_V4_LOGIC_4100007);
                    String str2 = iDXDownloadCallback != null ? "remote  有文件写入失败 不在通知" : " engine 有文件写入失败 不在通知";
                    dXErrorInfo.reason = str2;
                    dXError.dxErrorInfoList.add(dXErrorInfo);
                    DXAppMonitor.trackerError(dXError);
                    DXRemoteLog.remoteLoge(str2);
                    return false;
                }
                DXTemplateInfoManager dXTemplateInfoManager2 = DXTemplateInfoManager.getInstance();
                DXTemplateManager dXTemplateManager2 = DXTemplateManager.this;
                dXTemplateInfoManager2.updateTemplate(dXTemplateManager2.bizType, dXTemplateManager2.engineId, dXTemplateItem);
                return true;
            }
        }, z);
    }

    private DownloadTemplatesTask getTemplateDownloadTaskList(List<DXTemplateItem> list, String str) {
        DownloadTemplatesTask downloadTemplatesTask = new DownloadTemplatesTask();
        if (list != null && !list.isEmpty()) {
            HashSet<DXTemplateItem> hashSet = new HashSet(list);
            if (hashSet.size() > 0) {
                for (DXTemplateItem dXTemplateItem : hashSet) {
                    if (DXTemplateNamePathUtil.isValid(dXTemplateItem) && !isTemplateExist(dXTemplateItem) && (!DXConfigCenter.isEnableRemoteDownloadDistinct() || !checkIsRemoteTemplateDownloading(dXTemplateItem, str))) {
                        downloadTemplatesTask.downloadTaskTemplates.add(dXTemplateItem);
                    }
                }
            }
        }
        return downloadTemplatesTask;
    }

    private boolean checkIsRemoteTemplateDownloading(DXTemplateItem dXTemplateItem, String str) {
        if (!DXConfigCenter.downloadOptimize() && dXTemplateItem.getTemplateType() == 0) {
            return false;
        }
        String key = getKey(str, dXTemplateItem);
        Iterator<Map.Entry<String, DXTemplateItem>> it = downloadingRemoteTemplateMap.entrySet().iterator();
        while (it.hasNext()) {
            if (key.equals(it.next().getKey())) {
                if (!DinamicXEngine.isDebug()) {
                    return true;
                }
                DXLog.m78472d("DXTemplateManager", key + " 已在下载队列中，无需下载 " + downloadingRemoteTemplateMap.size());
                return true;
            }
        }
        downloadingRemoteTemplateMap.put(key, dXTemplateItem);
        return false;
    }

    public static String getKey(String str, DXTemplateItem dXTemplateItem) {
        if (dXTemplateItem != null) {
            return str + dXTemplateItem.getIdentifier();
        }
        return str + "null";
    }

    private DXWidgetNode checkRootLayoutWidgetNode(DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, DXTemplateItem dXTemplateItem, DXRuntimeContext dXRuntimeContext2, boolean z) {
        try {
            if (!DXConfigCenter.isEnableReportRootNotLayout()) {
                return dXWidgetNode;
            }
            if (dXWidgetNode == null) {
                DXRemoteLog.remoteLoge("checkRootLayoutWidgetNode widgetNode == null");
                return null;
            }
            if (dXRuntimeContext == null) {
                DXRemoteLog.remoteLoge("checkRootLayoutWidgetNode runtimeContext == null");
                return dXWidgetNode;
            }
            if (dXRuntimeContext2 == null) {
                DXRemoteLog.remoteLoge("checkRootLayoutWidgetNode cloneRuntimeContext == null");
                return dXWidgetNode;
            }
            if (!(dXWidgetNode instanceof DXLayout) && !(dXWidgetNode instanceof DXV3WrapperLayout)) {
                DXError dXError = new DXError(this.bizType);
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE_DETAIL, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_GET_TEMPLATE_WT, DXError.DXERROR_PIPELINE_LOAD_WT_IS_NULL_OR_NOT_LAYOUT);
                dXErrorInfo.reason = "getTemplateWT !(widgetNode instanceof DXLayout)";
                dXError.dxErrorInfoList.add(dXErrorInfo);
                DXAppMonitor.trackerError(dXError);
                if (DXConfigCenter.isReloadTemplateOnRootNotLayout(dXRuntimeContext.getBizType())) {
                    boolean zIsReportWidgetMap = DXConfigCenter.isReportWidgetMap();
                    if (zIsReportWidgetMap) {
                        DXRemoteLog.remoteLoge("before reload widgetMap: " + dXRuntimeContext.getWidgetMapInfo() + "; cloneWidgetMap: " + dXRuntimeContext2.getWidgetMapInfo());
                    }
                    if (z) {
                        DXButterWidgetNodeCacheManager.getInstance().clearCache(dXRuntimeContext.getBizType(), dXRuntimeContext.getDxTemplateItem(), dXRuntimeContext.getEngine());
                    } else {
                        DXWidgetNodeCacheManager.getInstance().clearCache(dXRuntimeContext.getBizType(), dXRuntimeContext.getDxTemplateItem(), dXRuntimeContext.getEngine());
                    }
                    if (dXTemplateItem != null && dXTemplateItem.packageInfo != null) {
                        DXFileManager.getInstance().clearFileCache(dXTemplateItem.packageInfo.mainFilePath);
                    }
                    dXWidgetNode = getTemplateWT(dXRuntimeContext, false);
                    if (!(dXWidgetNode instanceof DXLayout) && !(dXWidgetNode instanceof DXV3WrapperLayout)) {
                        DXError dXError2 = new DXError(this.bizType);
                        DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE_DETAIL, DXMonitorConstant.DX_MONITOR_SERVICE_ID_PIPELINE_STAGE_GET_TEMPLATE_WT, DXError.DXERROR_PIPELINE_LOAD_WT_FROM_BINARY_IS_NULL_OR_NOT_LAYOUT);
                        dXErrorInfo2.reason = "getTemplateWTFromBinary ";
                        if (dXWidgetNode == null) {
                            dXErrorInfo2.reason += "reload widgetNode is null; ";
                        } else {
                            dXErrorInfo2.reason += "reload !(widgetNode instanceof DXLayout); ";
                        }
                        if (zIsReportWidgetMap) {
                            dXErrorInfo2.reason += "widgetMapInfo: " + dXRuntimeContext.getWidgetMapInfo() + "; cloneWidgetMap: " + dXRuntimeContext2.getWidgetMapInfo();
                        }
                        dXError2.dxErrorInfoList.add(dXErrorInfo2);
                        DXAppMonitor.trackerError(dXError2);
                    }
                }
            }
            return dXWidgetNode;
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            DXRemoteLog.remoteLoge(DXExceptionUtil.getStackTrace(th));
            return dXWidgetNode;
        }
    }

    public class DownloadTemplatesTask {
        List<DXTemplateItem> downloadTaskTemplates = new ArrayList();

        public DownloadTemplatesTask() {
        }
    }

    private void trackerPerform(String str, String str2, DXTemplateItem dXTemplateItem, long j, DXTemplateItem dXTemplateItem2) {
        HashMap map = new HashMap();
        if (dXTemplateItem2 != null && dXTemplateItem2.isPreset) {
            map.put("isPreset", "true");
            map.put("presetTempName", dXTemplateItem2.getName());
            map.put("presetTempVer", String.valueOf(dXTemplateItem2.getVersion()));
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXFetchTemplate", str2 + " 访问到了预置模版: " + dXTemplateItem2.getIdentifier());
            }
        }
        if (dXTemplateItem2 != null && dXTemplateItem2.isPreDownload) {
            map.put("predownload", "1");
        }
        DXAppMonitor.trackerPerform(2, str2, DXMonitorConstant.DX_MONITOR_TEMPLATE, str, dXTemplateItem, map, j, true);
    }

    public static DXTemplateManager _kernelCreateTemplateManager(DXEngineContext dXEngineContext, Context context) {
        return new DXTemplateManager(dXEngineContext, context);
    }
}
