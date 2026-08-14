package com.taobao.android.dinamicx.template.download;

import android.text.TextUtils;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXResult;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.DXTemplateInfoManager;
import com.taobao.android.dinamicx.template.loader.DXFileManager;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.dinamicx.util.DXttid;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXPreDownloadManager {
    private static final String SPLIT = "._dxv4";
    private static IDXDownloader dxDownloader = new HttpDownloader();

    public interface IDXDownloadCallback {
        void onFailed(DXResult<DXTemplateItem> dXResult);

        void onFinished(DXTemplateItem dXTemplateItem);
    }

    public static void downloadTemplates(final String str, List<DXTemplateItem> list, IDXUnzipCallback iDXUnzipCallback, boolean z) {
        if (list != null) {
            boolean z2 = false;
            for (DXTemplateItem dXTemplateItem : list) {
                if (!DXTemplateInfoManager.getInstance().isTemplateExist(str, dXTemplateItem)) {
                    if (!z2) {
                        trackerDownloadPerform(DXMonitorConstant.DX_MONITOR_PRE_DOWNLOADER_DOWNLOAD, str, null, 0L);
                        z2 = true;
                    }
                    final long jNanoTime = System.nanoTime();
                    final DXDownloadResult dXDownloadResult = new DXDownloadResult();
                    DXRemoteLog.remoteLoge("开始预下载模板" + dXTemplateItem.toString());
                    dXTemplateItem.isPreDownload = true;
                    downloadItem(str, dXTemplateItem, iDXUnzipCallback, new IDXDownloadCallback() { // from class: com.taobao.android.dinamicx.template.download.DXPreDownloadManager.1
                        @Override // com.taobao.android.dinamicx.template.download.DXPreDownloadManager.IDXDownloadCallback
                        public void onFinished(DXTemplateItem dXTemplateItem2) {
                            DXDownloadResult dXDownloadResult2 = dXDownloadResult;
                            dXDownloadResult2.isSuccess = true;
                            dXDownloadResult2.item = dXTemplateItem2;
                            DXRemoteLog.remoteLoge("模板预下载完成" + dXTemplateItem2.toString());
                            DXPreDownloadManager.trackerDownloadPerform(DXMonitorConstant.DX_MONITOR_PRE_DOWNLOADER_DOWNLOAD_COUNT, str, dXTemplateItem2, System.nanoTime() - jNanoTime);
                        }

                        @Override // com.taobao.android.dinamicx.template.download.DXPreDownloadManager.IDXDownloadCallback
                        public void onFailed(DXResult<DXTemplateItem> dXResult) {
                            DXDownloadResult dXDownloadResult2 = dXDownloadResult;
                            dXDownloadResult2.isSuccess = false;
                            DXTemplateItem dXTemplateItem2 = dXResult.result;
                            dXDownloadResult2.item = dXTemplateItem2;
                            if (dXTemplateItem2 != null && !TextUtils.isEmpty(dXTemplateItem2.templateUrl)) {
                                DXError dXError = new DXError(str);
                                dXError.dxErrorInfoList = new ArrayList();
                                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PRE_DOWNLOADER, DXMonitorConstant.DX_MONITOR_PRE_DOWNLOADER_DOWNLOAD_COUNT, DXError.DX_TEMPLATE_PRE_DOWNLOAD_COUNT);
                                dXError.dxTemplateItem = dXResult.result;
                                dXError.dxErrorInfoList.add(dXErrorInfo);
                                DXPreDownloadManager.trackerError(dXError);
                            }
                            DXPreDownloadManager.trackerError(dXResult.getDxError());
                            if (dXDownloadResult.item != null) {
                                DXRemoteLog.remoteLoge("模板预下载失败" + dXDownloadResult.item.toString());
                                return;
                            }
                            DXRemoteLog.remoteLoge("模板预下载失败 result.item ==null");
                        }
                    });
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void downloadItem(String str, DXTemplateItem dXTemplateItem, IDXUnzipCallback iDXUnzipCallback, IDXDownloadCallback iDXDownloadCallback) {
        byte[] bArrDownload;
        DXResult<DXTemplateItem> dXResult = new DXResult<>();
        DXError dXError = new DXError(str);
        String strUrlParser = urlParser(dXTemplateItem.templateUrl);
        if (!TextUtils.isEmpty(strUrlParser)) {
            IDXDownloader iDXDownloader = dxDownloader;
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
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PRE_DOWNLOADER, DXMonitorConstant.DX_MONITOR_PRE_DOWNLOADER_DOWNLOAD, TextUtils.isEmpty(strUrlParser) ? DXError.DX_DB_OPEN_ERROR_38 : DXError.DX_TEMPLATE_PRE_DOWNLOAD_EMPTY_ERROR);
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

    private static String urlParser(String str) {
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
    public static void trackerDownloadPerform(String str, String str2, DXTemplateItem dXTemplateItem, long j) {
        DXAppMonitor.trackerPerform(2, str2, DXMonitorConstant.DX_MONITOR_PRE_DOWNLOADER, str, dXTemplateItem, null, j, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void trackerError(DXError dXError) {
        DXAppMonitor.trackerError(dXError);
    }
}
