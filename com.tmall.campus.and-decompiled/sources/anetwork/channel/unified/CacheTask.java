package anetwork.channel.unified;

import anet.channel.bytes.ByteArray;
import anet.channel.fulltrace.AnalysisFactory;
import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import anetwork.channel.entity.RequestConfig;
import anetwork.channel.interceptor.Callback;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes.dex */
public class CacheTask implements IUnifiedTask {
    public Cache cache;
    public volatile boolean isCanceled = false;

    /* JADX INFO: renamed from: rc */
    public RequestContext f161rc;

    public CacheTask(RequestContext requestContext, Cache cache) {
        this.f161rc = null;
        this.cache = null;
        this.f161rc = requestContext;
        this.cache = cache;
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        this.isCanceled = true;
        this.f161rc.config.f160rs.ret = 2;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zEquals;
        Cache.Entry entry;
        if (this.isCanceled) {
            return;
        }
        RequestConfig requestConfig = this.f161rc.config;
        RequestStatistic requestStatistic = requestConfig.f160rs;
        if (this.cache != null) {
            String urlString = requestConfig.getUrlString();
            Request awcnRequest = this.f161rc.config.getAwcnRequest();
            String str = awcnRequest.getHeaders().get("Cache-Control");
            boolean zEquals2 = "no-store".equals(str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (zEquals2) {
                this.cache.remove(urlString);
                zEquals = false;
                entry = null;
            } else {
                zEquals = HttpHeaderConstant.NO_CACHE.equals(str);
                entry = this.cache.get(urlString);
                if (ALog.isPrintLog(2)) {
                    String str2 = this.f161rc.seqNum;
                    Object[] objArr = new Object[8];
                    objArr[0] = "hit";
                    objArr[1] = Boolean.valueOf(entry != null);
                    objArr[2] = "cost";
                    objArr[3] = Long.valueOf(requestStatistic.cacheTime);
                    objArr[4] = "length";
                    objArr[5] = Integer.valueOf(entry != null ? entry.data.length : 0);
                    objArr[6] = "key";
                    objArr[7] = urlString;
                    ALog.m357i("anet.CacheTask", "read cache", str2, objArr);
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            requestStatistic.cacheTime = jCurrentTimeMillis2 - jCurrentTimeMillis;
            if (entry != null && !zEquals && entry.isFresh()) {
                if (this.f161rc.isDone.compareAndSet(false, true)) {
                    this.f161rc.cancelTimeoutTask();
                    requestStatistic.ret = 1;
                    requestStatistic.statusCode = 200;
                    requestStatistic.msg = "SUCCESS";
                    requestStatistic.protocolType = "cache";
                    requestStatistic.rspEnd = jCurrentTimeMillis2;
                    AnalysisFactory.getV3Instance().log(requestStatistic.span, "netRspRecvEnd", null);
                    requestStatistic.processTime = jCurrentTimeMillis2 - requestStatistic.start;
                    if (ALog.isPrintLog(2)) {
                        RequestContext requestContext = this.f161rc;
                        ALog.m357i("anet.CacheTask", "hit fresh cache", requestContext.seqNum, MonitorItemConstants.KEY_URL, requestContext.config.getHttpUrl().urlString());
                    }
                    Map<String, List<String>> map = entry.responseHeaders;
                    if (map != null) {
                        map.put("x-protocol", Arrays.asList(requestStatistic.protocolType));
                    }
                    this.f161rc.callback.onResponseCode(200, entry.responseHeaders);
                    Callback callback = this.f161rc.callback;
                    byte[] bArr = entry.data;
                    callback.onDataReceiveSize(1, bArr.length, ByteArray.wrap(bArr));
                    this.f161rc.callback.onFinish(new DefaultFinishEvent(200, "SUCCESS", awcnRequest));
                    return;
                }
                return;
            }
            if (this.isCanceled) {
                return;
            }
            NetworkTask networkTask = new NetworkTask(this.f161rc, zEquals2 ? null : this.cache, entry);
            this.f161rc.runningTask = networkTask;
            networkTask.run();
        }
    }
}
