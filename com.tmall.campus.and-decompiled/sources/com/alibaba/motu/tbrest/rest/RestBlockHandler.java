package com.alibaba.motu.tbrest.rest;

import android.content.Context;
import com.alibaba.motu.tbrest.SendService;
import com.alibaba.motu.tbrest.data.RestData;
import com.alibaba.motu.tbrest.data.RestDataBlocks;
import com.alibaba.motu.tbrest.data.RestDataQueue;
import com.alibaba.motu.tbrest.data.RestOrangeConfigure;
import com.alibaba.motu.tbrest.logger.LoggerAdapter;
import com.alibaba.motu.tbrest.request.BizRequest;
import com.alibaba.motu.tbrest.rest.RestSender;
import com.alibaba.motu.tbrest.utils.RandomUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class RestBlockHandler {
    public static final Executor dataThread = Executors.newSingleThreadExecutor();
    public final RestOrangeConfigure configure = RestOrangeConfigure.instance();
    public final RestDataBlocks dataBlocks = new RestDataBlocks();
    public final RestSender restSender = new RestSender();
    public final RestDataQueue<RestData> retryDataQueue = new RestDataQueue<>(100);
    public int succeedCount = 0;
    public int failedCount = 0;

    public boolean sendAsyncInfo(final int i, final String str, final Context context, final String str2, final String str3) {
        if (!isNeedUpdate(i)) {
            return false;
        }
        dataThread.execute(new Runnable() { // from class: com.alibaba.motu.tbrest.rest.RestBlockHandler.1
            @Override // java.lang.Runnable
            public void run() {
                RestDataBlocks.RestDataBlock restDataBlockCreateBlockIfNotExist = RestBlockHandler.this.dataBlocks.createBlockIfNotExist(str, str2);
                restDataBlockCreateBlockIfNotExist.appendData(String.valueOf(i), str3);
                if (restDataBlockCreateBlockIfNotExist.dataSize() >= RestBlockHandler.this.configure.getDataSize() || restDataBlockCreateBlockIfNotExist.getContextCount() >= RestBlockHandler.this.configure.getMessageCount()) {
                    RestBlockHandler.this.sendDataBlock(restDataBlockCreateBlockIfNotExist, context);
                    RestBlockHandler.this.dataBlocks.removeBlockIfExist(str, str2);
                }
            }
        });
        return true;
    }

    public final boolean isNeedUpdate(int i) {
        return RandomUtils.nextFloat() < this.configure.getSampleByEventID(String.valueOf(i));
    }

    public final void sendDataBlock(RestDataBlocks.RestDataBlock restDataBlock, Context context) {
        byte[] bArrPackageRequest = packageRequest(restDataBlock.getAppKey(), context, restDataBlock.data());
        if (bArrPackageRequest != null) {
            this.restSender.sendRestDataAsync(new RestData(restDataBlock.getAppKey(), restDataBlock.getUrl(), restDataBlock.getContextCount(), bArrPackageRequest), new RestSender.Callback() { // from class: com.alibaba.motu.tbrest.rest.RestBlockHandler.2
                @Override // com.alibaba.motu.tbrest.rest.RestSender.Callback
                public void onSuccess(RestData restData) {
                    RestBlockHandler.this.onSendSucceed(restData);
                }

                @Override // com.alibaba.motu.tbrest.rest.RestSender.Callback
                public void onFailed(RestData restData) {
                    RestBlockHandler.this.onSendFailed(restData);
                }
            });
        }
    }

    public final byte[] packageRequest(String str, Context context, Map<String, String> map) {
        try {
            return BizRequest.getPackRequest(str, context, map);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void onSendFailed(final RestData restData) {
        dataThread.execute(new Runnable() { // from class: com.alibaba.motu.tbrest.rest.RestBlockHandler.3
            @Override // java.lang.Runnable
            public void run() {
                RestData restData2 = (RestData) RestBlockHandler.this.retryDataQueue.push(restData);
                if (restData2 != null) {
                    int count = restData2.getCount();
                    RestBlockHandler.this.failedCount += count;
                    LoggerAdapter.log("fail", "totalCount", Integer.valueOf(RestBlockHandler.this.failedCount), "currentCount", Integer.valueOf(count));
                }
            }
        });
    }

    public final void onSendSucceed(final RestData restData) {
        dataThread.execute(new Runnable() { // from class: com.alibaba.motu.tbrest.rest.RestBlockHandler.4
            @Override // java.lang.Runnable
            public void run() {
                int count = restData.getCount();
                RestBlockHandler.this.succeedCount += count;
                LoggerAdapter.log("success", "totalCount", Integer.valueOf(RestBlockHandler.this.succeedCount), "currentCount", Integer.valueOf(count));
                RestData restData2 = (RestData) RestBlockHandler.this.retryDataQueue.poll();
                if (restData2 != null) {
                    RestBlockHandler.this.restSender.sendRestDataAsync(restData2, new RestSender.Callback() { // from class: com.alibaba.motu.tbrest.rest.RestBlockHandler.4.1
                        @Override // com.alibaba.motu.tbrest.rest.RestSender.Callback
                        public void onSuccess(RestData restData3) {
                            RestBlockHandler.this.onSendSucceed(restData3);
                        }

                        @Override // com.alibaba.motu.tbrest.rest.RestSender.Callback
                        public void onFailed(RestData restData3) {
                            RestBlockHandler.this.onSendFailed(restData3);
                        }
                    });
                }
            }
        });
    }

    public void sendAllCacheData() {
        dataThread.execute(new Runnable() { // from class: com.alibaba.motu.tbrest.rest.RestBlockHandler.5
            @Override // java.lang.Runnable
            public void run() {
                Iterator<RestDataBlocks.RestDataBlock> it = RestBlockHandler.this.dataBlocks.getAll().values().iterator();
                while (it.hasNext()) {
                    RestBlockHandler.this.sendDataBlock(it.next(), SendService.getInstance().context);
                }
                RestBlockHandler.this.dataBlocks.clear();
            }
        });
    }
}
