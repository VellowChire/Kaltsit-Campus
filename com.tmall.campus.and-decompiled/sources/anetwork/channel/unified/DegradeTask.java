package anetwork.channel.unified;

import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.session.HttpConnector;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpHelper;
import anet.channel.util.StringUtils;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cookie.CookieManager;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DegradeTask implements IUnifiedTask {

    /* JADX INFO: renamed from: rc */
    public RequestContext f162rc;
    public Request request;
    public volatile boolean isCanceled = false;
    public volatile Cancelable cancelable = null;
    public int contentLength = 0;
    public int dataChunkIndex = 0;

    public static /* synthetic */ int access$208(DegradeTask degradeTask) {
        int i = degradeTask.dataChunkIndex;
        degradeTask.dataChunkIndex = i + 1;
        return i;
    }

    public DegradeTask(RequestContext requestContext) {
        this.f162rc = requestContext;
        this.request = requestContext.config.getAwcnRequest();
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        this.isCanceled = true;
        if (this.cancelable != null) {
            this.cancelable.cancel();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.isCanceled) {
            return;
        }
        if (this.f162rc.config.isRequestCookieEnabled()) {
            String cookie = CookieManager.getCookie(this.f162rc.config.getUrlString());
            if (!TextUtils.isEmpty(cookie)) {
                Request.Builder builderNewBuilder = this.request.newBuilder();
                String str = this.request.getHeaders().get("Cookie");
                if (!TextUtils.isEmpty(str)) {
                    cookie = StringUtils.concatString(str, "; ", cookie);
                }
                if (AwcnConfig.isHostInCookiePrintLogWhiteList(this.request.getHost())) {
                    RequestContext requestContext = this.f162rc;
                    CookieManager.printLog("DegradeTask", requestContext.seqNum, cookie, requestContext.config.getUrlString());
                }
                builderNewBuilder.addHeader("Cookie", cookie);
                this.request = builderNewBuilder.build();
            }
        }
        this.request.f126rs.degraded = 2;
        this.request.f126rs.sendBeforeTime = System.currentTimeMillis() - this.request.f126rs.reqStart;
        HttpConnector.connect(this.request, new RequestCb() { // from class: anetwork.channel.unified.DegradeTask.1
            @Override // anet.channel.RequestCb
            public void onResponseCode(int i, Map<String, List<String>> map) {
                if (DegradeTask.this.f162rc.isDone.get()) {
                    return;
                }
                DegradeTask.this.f162rc.cancelTimeoutTask();
                CookieManager.setCookie(DegradeTask.this.f162rc.config.getHost(), DegradeTask.this.f162rc.config.getUrlString(), map);
                DegradeTask.this.contentLength = HttpHelper.parseContentLength(map);
                if (DegradeTask.this.f162rc.callback != null) {
                    DegradeTask.this.f162rc.callback.onResponseCode(i, map);
                }
            }

            @Override // anet.channel.RequestCb
            public void onDataReceive(ByteArray byteArray, boolean z) {
                if (DegradeTask.this.f162rc.isDone.get()) {
                    return;
                }
                DegradeTask.access$208(DegradeTask.this);
                if (DegradeTask.this.f162rc.callback != null) {
                    DegradeTask.this.f162rc.callback.onDataReceiveSize(DegradeTask.this.dataChunkIndex, DegradeTask.this.contentLength, byteArray);
                }
            }

            @Override // anet.channel.RequestCb
            public void onFinish(int i, String str2, RequestStatistic requestStatistic) {
                if (DegradeTask.this.f162rc.isDone.getAndSet(true)) {
                    return;
                }
                if (ALog.isPrintLog(2)) {
                    ALog.m357i("anet.DegradeTask", "[onFinish]", DegradeTask.this.f162rc.seqNum, "code", Integer.valueOf(i), "msg", str2);
                }
                DegradeTask.this.f162rc.cancelTimeoutTask();
                requestStatistic.isDone.set(true);
                if (DegradeTask.this.f162rc.callback != null) {
                    DegradeTask.this.f162rc.callback.onFinish(new DefaultFinishEvent(i, str2, DegradeTask.this.request));
                }
            }
        });
    }
}
