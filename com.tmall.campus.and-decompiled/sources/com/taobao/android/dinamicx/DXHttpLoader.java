package com.taobao.android.dinamicx;

import android.text.TextUtils;
import anetwork.channel.Response;
import anetwork.channel.degrade.DegradableNetwork;
import anetwork.channel.entity.RequestImpl;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.download.IDXDownloader;

/* JADX INFO: loaded from: classes6.dex */
public class DXHttpLoader implements IDXDownloader {
    public static final int ERROR_REQUEST_FORBIDDEN_IN_BG = -205;

    @Override // com.taobao.android.dinamicx.template.download.IDXDownloader
    public byte[] download(String str) {
        RequestImpl requestImpl = new RequestImpl(str);
        requestImpl.setExtProperty("CheckContentLength", "true");
        Response responseSyncSend = new DegradableNetwork(null).syncSend(requestImpl, null);
        if (responseSyncSend.getStatusCode() == 200 && responseSyncSend.getBytedata() != null && responseSyncSend.getBytedata().length > 0) {
            return responseSyncSend.getBytedata();
        }
        try {
            DXError dXError = new DXError("DinamicX");
            if (responseSyncSend.getStatusCode() == -205) {
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_DOWNLOADER, DXMonitorConstant.DX_MONITOR_DOWNLOADER_DOWNLOAD, DXError.DX_TEMPLATE_DOWNLOAD_ERROR_60029);
                StringBuilder sb = new StringBuilder();
                sb.append("下载链接  " + str);
                sb.append("\n responseErrorCode: ");
                sb.append(responseSyncSend.getStatusCode());
                sb.append("\n trace: ");
                sb.append(DXExceptionUtil.getStackTrace(responseSyncSend.getError()));
                sb.append("desc");
                sb.append(responseSyncSend.getDesc());
                dXErrorInfo.reason = sb.toString();
                dXError.dxErrorInfoList.add(dXErrorInfo);
            } else if (TextUtils.isEmpty(str)) {
                DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_DOWNLOADER, DXMonitorConstant.DX_MONITOR_DOWNLOADER_DOWNLOAD, DXError.DX_TEMPLATE_DOWNLOAD_ERROR_60023);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("下载链接为空" + str);
                sb2.append("\n responseErrorCode: ");
                sb2.append(responseSyncSend.getStatusCode());
                sb2.append("\n trace: ");
                sb2.append(DXExceptionUtil.getStackTrace(responseSyncSend.getError()));
                dXErrorInfo2.reason = sb2.toString();
                dXError.dxErrorInfoList.add(dXErrorInfo2);
            } else {
                DXError.DXErrorInfo dXErrorInfo3 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_DOWNLOADER, DXMonitorConstant.DX_MONITOR_DOWNLOADER_DOWNLOAD, DXError.DX_TEMPLATE_DOWNLOAD_ERROR_60024);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("下载链接  " + str);
                sb3.append("\n responseErrorCode: ");
                sb3.append(responseSyncSend.getStatusCode());
                sb3.append("\n trace: ");
                sb3.append(DXExceptionUtil.getStackTrace(responseSyncSend.getError()));
                sb3.append("desc");
                sb3.append(responseSyncSend.getDesc());
                dXErrorInfo3.reason = sb3.toString();
                dXError.dxErrorInfoList.add(dXErrorInfo3);
            }
            DXAppMonitor.trackerError(dXError);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
        return null;
    }
}
