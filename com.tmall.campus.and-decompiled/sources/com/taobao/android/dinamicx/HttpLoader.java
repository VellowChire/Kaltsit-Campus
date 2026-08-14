package com.taobao.android.dinamicx;

import anetwork.channel.Response;
import anetwork.channel.degrade.DegradableNetwork;
import anetwork.channel.entity.RequestImpl;
import com.taobao.android.AliMonitorInterface;
import com.taobao.android.AliMonitorServiceFetcher;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamic.tempate.manager.TemplateCache;

/* JADX INFO: loaded from: classes6.dex */
public class HttpLoader implements TemplateCache.HttpLoader {
    @Override // com.taobao.android.dinamic.tempate.manager.TemplateCache.HttpLoader
    public byte[] loadUrl(String str) {
        RequestImpl requestImpl = new RequestImpl(str);
        requestImpl.setExtProperty("CheckContentLength", "true");
        Response responseSyncSend = new DegradableNetwork(null).syncSend(requestImpl, null);
        if (responseSyncSend.getStatusCode() == 200 && responseSyncSend.getBytedata() != null && responseSyncSend.getBytedata().length > 0) {
            return responseSyncSend.getBytedata();
        }
        AliMonitorInterface monitorService = AliMonitorServiceFetcher.getMonitorService();
        if (monitorService != null) {
            monitorService.counter_commit(Dinamic.TAG, "DownloadTemplateError", "templateUrl=" + str + ",errorCode=" + responseSyncSend.getStatusCode(), 1.0d);
        }
        return null;
    }
}
