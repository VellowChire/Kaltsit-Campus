package com.taobao.tao.remotebusiness;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.tao.remotebusiness.listener.MtopListenerProxyFactory;
import com.taobao.tao.stream.IMtopStreamListener;
import com.taobao.tao.stream.MtopStreamResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.ApiTypeEnum;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.IMTOPDataObject;
import mtopsdk.mtop.domain.JsonTypeEnum;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ProtocolEnum;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.intf.MtopPrefetch;
import mtopsdk.mtop.stat.IMtopMonitor;
import mtopsdk.mtop.stat.MtopMonitor;
import mtopsdk.mtop.util.MtopStatistics;

/* JADX INFO: loaded from: classes6.dex */
public class MtopBusiness extends MtopBuilder {
    public static final int MAX_RETRY_TIMES = 3;
    public static AtomicInteger seqGen = new AtomicInteger(0);
    public boolean allowParseJson;
    public ApiID apiID;
    public String authParam;
    public Class<?> clazz;
    public boolean isCached;
    public boolean isCancelled;
    public boolean isErrorNotifyAfterCache;
    public MtopListener listener;
    public boolean mForbidStreamExceptionCallback;
    public MtopResponse mtopResponse;
    public boolean needAuth;
    public long onBgFinishTime;
    public long onStreamFirstResReadyTime;
    public long reqStartTime;

    @Deprecated
    public Object requestContext;
    public int requestType;
    public int retryTime;
    public long sendStartTime;
    public final String seqNo;
    public boolean showAuthUI;
    public boolean showLoginUI;
    public boolean syncRequestFlag;

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public /* bridge */ /* synthetic */ MtopBuilder addCacheKeyParamBlackList(List list) {
        return addCacheKeyParamBlackList((List<String>) list);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public /* bridge */ /* synthetic */ MtopBuilder headers(Map map) {
        return headers((Map<String, String>) map);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public /* bridge */ /* synthetic */ MtopBuilder prefetch(long j, List list, MtopPrefetch.IPrefetchCallback iPrefetchCallback) {
        return prefetch(j, (List<String>) list, iPrefetchCallback);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public /* bridge */ /* synthetic */ MtopBuilder setOpenTracingContext(Map map) {
        return setOpenTracingContext((Map<String, String>) map);
    }

    public MtopBusiness(@NonNull Mtop mtop, IMTOPDataObject iMTOPDataObject, String str) {
        super(mtop, iMTOPDataObject, str);
        this.isCancelled = false;
        this.retryTime = 0;
        this.requestType = 0;
        this.requestContext = null;
        this.showLoginUI = true;
        this.isErrorNotifyAfterCache = false;
        this.authParam = null;
        this.showAuthUI = true;
        this.needAuth = false;
        this.isCached = false;
        this.reqStartTime = 0L;
        this.onBgFinishTime = 0L;
        this.sendStartTime = 0L;
        this.onStreamFirstResReadyTime = 0L;
        this.mtopResponse = null;
        this.syncRequestFlag = false;
        this.allowParseJson = true;
        this.mForbidStreamExceptionCallback = false;
        this.seqNo = genSeqNo();
    }

    public MtopBusiness(@NonNull Mtop mtop, MtopRequest mtopRequest, String str) {
        super(mtop, mtopRequest, str);
        this.isCancelled = false;
        this.retryTime = 0;
        this.requestType = 0;
        this.requestContext = null;
        this.showLoginUI = true;
        this.isErrorNotifyAfterCache = false;
        this.authParam = null;
        this.showAuthUI = true;
        this.needAuth = false;
        this.isCached = false;
        this.reqStartTime = 0L;
        this.onBgFinishTime = 0L;
        this.sendStartTime = 0L;
        this.onStreamFirstResReadyTime = 0L;
        this.mtopResponse = null;
        this.syncRequestFlag = false;
        this.allowParseJson = true;
        this.mForbidStreamExceptionCallback = false;
        this.seqNo = genSeqNo();
    }

    public final String genSeqNo() {
        StringBuilder sb = new StringBuilder(16);
        sb.append("MB");
        sb.append(seqGen.incrementAndGet());
        sb.append('.');
        sb.append(this.stat.seqNo);
        return sb.toString();
    }

    public static MtopBusiness build(Mtop mtop, IMTOPDataObject iMTOPDataObject, String str) {
        return new MtopBusiness(mtop, iMTOPDataObject, str);
    }

    public static MtopBusiness build(Mtop mtop, IMTOPDataObject iMTOPDataObject) {
        return build(mtop, iMTOPDataObject, (String) null);
    }

    @Deprecated
    public static MtopBusiness build(IMTOPDataObject iMTOPDataObject, String str) {
        return build(Mtop.instance((Context) null, str), iMTOPDataObject, str);
    }

    @Deprecated
    public static MtopBusiness build(IMTOPDataObject iMTOPDataObject) {
        return build(Mtop.instance(null), iMTOPDataObject);
    }

    public static MtopBusiness build(Mtop mtop, MtopRequest mtopRequest, String str) {
        return new MtopBusiness(mtop, mtopRequest, str);
    }

    public static MtopBusiness build(Mtop mtop, MtopRequest mtopRequest) {
        return build(mtop, mtopRequest, (String) null);
    }

    @Deprecated
    public static MtopBusiness build(MtopRequest mtopRequest, String str) {
        return build(Mtop.instance((Context) null, str), mtopRequest, str);
    }

    @Deprecated
    public static MtopBusiness build(MtopRequest mtopRequest) {
        return build(Mtop.instance(null), mtopRequest, (String) null);
    }

    @Deprecated
    public MtopBusiness registerListener(MtopListener mtopListener) {
        this.listener = mtopListener;
        return this;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public MtopBusiness addListener(MtopListener mtopListener) {
        this.listener = mtopListener;
        return this;
    }

    public MtopBusiness registerListener(IRemoteListener iRemoteListener) {
        this.listener = iRemoteListener;
        return this;
    }

    public String getSeqNo() {
        return this.seqNo;
    }

    public void startRequest() {
        startRequest(0, null);
    }

    public void startRequest(Class<?> cls) {
        startRequest(0, cls);
    }

    public void startRequest(int i, Class<?> cls) {
        if (this.request == null) {
            TBSdkLog.m86611e("mtopsdk.MtopBusiness", this.seqNo, "MtopRequest is null!");
            return;
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86615i("mtopsdk.MtopBusiness", this.seqNo, "startRequest " + this.request);
        }
        boolean z = this.mtopProp.streamMode;
        if ((z && !(this.listener instanceof IMtopStreamListener)) || (!z && (this.listener instanceof IMtopStreamListener))) {
            TBSdkLog.m86611e("mtopsdk.MtopBusiness", this.seqNo, "listener not match streamMode");
            return;
        }
        this.reqStartTime = System.currentTimeMillis();
        this.isCancelled = false;
        this.isCached = false;
        this.clazz = cls;
        setClazz(cls);
        this.requestType = i;
        Object obj = this.requestContext;
        if (obj != null) {
            reqContext(obj);
        }
        MtopListener mtopListener = this.listener;
        if (mtopListener != null && !this.isCancelled) {
            super.addListener(MtopListenerProxyFactory.getMtopListenerProxy(this, mtopListener));
        }
        mtopCommitStatData(false);
        this.sendStartTime = System.currentTimeMillis();
        this.apiID = super.asyncRequest();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopResponse syncRequest() {
        if (this.mtopProp.streamMode) {
            TBSdkLog.m86611e("mtopsdk.MtopBusiness", this.seqNo, "Streaming requests do not support synchronous requests");
            return null;
        }
        MtopRequest mtopRequest = this.request;
        String key = mtopRequest != null ? mtopRequest.getKey() : "";
        if (MtopUtils.isMainThread()) {
            TBSdkLog.m86611e("mtopsdk.MtopBusiness", this.seqNo, "do syncRequest in UI main thread!");
        }
        this.syncRequestFlag = true;
        if (this.listener == null) {
            this.listener = new IRemoteBaseListener() { // from class: com.taobao.tao.remotebusiness.MtopBusiness.1
                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onError(int i, MtopResponse mtopResponse, Object obj) {
                }

                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                }

                @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
                public void onSystemError(int i, MtopResponse mtopResponse, Object obj) {
                }
            };
        }
        startRequest();
        synchronized (this.listener) {
            try {
            } catch (InterruptedException unused) {
                TBSdkLog.m86611e("mtopsdk.MtopBusiness", this.seqNo, "syncRequest InterruptedException. apiKey=" + key);
            } catch (Exception unused2) {
                TBSdkLog.m86611e("mtopsdk.MtopBusiness", this.seqNo, "syncRequest do wait Exception. apiKey=" + key);
            }
            if (this.mtopResponse == null) {
                this.listener.wait(60000L);
            }
        }
        if (this.mtopResponse == null) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m86618w("mtopsdk.MtopBusiness", this.seqNo, "syncRequest timeout. apiKey=" + key);
            }
            cancelRequest();
        }
        MtopResponse mtopResponse = this.mtopResponse;
        return mtopResponse != null ? mtopResponse : handleAsyncTimeoutException();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public ApiID asyncRequest() {
        startRequest();
        return this.apiID;
    }

    public int getRequestType() {
        return this.requestType;
    }

    public boolean isTaskCanceled() {
        return this.isCancelled;
    }

    public int getRetryTime() {
        return this.retryTime;
    }

    public void cancelRequest() {
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86615i("mtopsdk.MtopBusiness", this.seqNo, getRequestLogInfo("cancelRequest.", this));
        }
        this.isCancelled = true;
        ApiID apiID = this.apiID;
        if (apiID != null) {
            try {
                apiID.cancelApiCall();
            } catch (Throwable th) {
                TBSdkLog.m86619w("mtopsdk.MtopBusiness", this.seqNo, getRequestLogInfo("cancelRequest failed.", this), th);
            }
        }
    }

    public void retryRequest() {
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86615i("mtopsdk.MtopBusiness", this.seqNo, getRequestLogInfo("retryRequest.", this));
        }
        if (this.retryTime >= 3) {
            this.retryTime = 0;
            doFinish(this.mtopContext.mtopResponse, null);
        } else {
            cancelRequest();
            startRequest(this.requestType, this.clazz);
            this.retryTime++;
        }
    }

    public MtopBusiness showLoginUI(boolean z) {
        this.showLoginUI = z;
        return this;
    }

    public boolean isShowLoginUI() {
        return this.showLoginUI;
    }

    public MtopBusiness setNeedAuth(String str, boolean z) {
        this.authParam = str;
        this.showAuthUI = z;
        this.needAuth = true;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("[setNeedAuth] authParam=");
            sb.append(str);
            sb.append(", showAuthUI=");
            sb.append(z);
            sb.append(", needAuth=");
            sb.append(this.needAuth);
            TBSdkLog.m86608d("mtopsdk.MtopBusiness", this.seqNo, sb.toString());
        }
        return this;
    }

    public MtopBusiness setNeedAuth(@NonNull String str, String str2, boolean z) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        mtopNetworkProp.apiType = ApiTypeEnum.ISV_OPEN_API;
        mtopNetworkProp.isInnerOpen = true;
        if (StringUtils.isNotBlank(str)) {
            this.mtopProp.openAppKey = str;
        }
        this.authParam = str2;
        this.showAuthUI = z;
        this.needAuth = true;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("[setNeedAuth] openAppKey=");
            sb.append(str);
            sb.append(", bizParam=");
            sb.append(str2);
            sb.append(", showAuthUI=");
            sb.append(z);
            sb.append(", needAuth=");
            sb.append(this.needAuth);
            sb.append(", isInnerOpen=true");
            TBSdkLog.m86608d("mtopsdk.MtopBusiness", this.seqNo, sb.toString());
        }
        return this;
    }

    public boolean isNeedAuth() {
        return this.needAuth || this.authParam != null;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness addOpenApiParams(String str, String str2) {
        return (MtopBusiness) super.addOpenApiParams(str, str2);
    }

    public MtopBusiness setErrorNotifyAfterCache(boolean z) {
        this.isErrorNotifyAfterCache = z;
        return this;
    }

    @Deprecated
    public void setErrorNotifyNeedAfterCache(boolean z) {
        setErrorNotifyAfterCache(z);
    }

    public void doFinish(MtopResponse mtopResponse, BaseOutDo baseOutDo) {
        if (this.syncRequestFlag) {
            this.mtopResponse = mtopResponse;
            synchronized (this.listener) {
                try {
                    this.listener.notify();
                } catch (Exception e) {
                    String str = this.seqNo;
                    StringBuilder sb = new StringBuilder();
                    sb.append("[doFinish]syncRequest do notify Exception. apiKey=");
                    sb.append(mtopResponse != null ? mtopResponse.getFullKey() : "");
                    TBSdkLog.m86612e("mtopsdk.MtopBusiness", str, sb.toString(), e);
                }
            }
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append("doFinish request=");
            sb2.append(this.request);
            if (mtopResponse != null) {
                sb2.append(", retCode=");
                sb2.append(mtopResponse.getRetCode());
            }
            TBSdkLog.m86615i("mtopsdk.MtopBusiness", this.seqNo, sb2.toString());
        }
        if (this.isCancelled) {
            TBSdkLog.m86618w("mtopsdk.MtopBusiness", this.seqNo, "request is cancelled,don't callback listener.");
            return;
        }
        MtopListener mtopListener = this.listener;
        if (!(mtopListener instanceof IRemoteListener)) {
            String str2 = this.seqNo;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("listener did't implement IRemoteBaseListener.apiKey=");
            sb3.append(mtopResponse != null ? mtopResponse.getFullKey() : "");
            TBSdkLog.m86611e("mtopsdk.MtopBusiness", str2, sb3.toString());
            return;
        }
        IRemoteListener iRemoteListener = (IRemoteListener) mtopListener;
        if (mtopResponse != null && mtopResponse.isApiSuccess()) {
            long jCurrentTimeMillis = this.stat.currentTimeMillis();
            MtopStatistics mtopStatistics = this.stat;
            mtopStatistics.callbackPocTime = jCurrentTimeMillis - mtopStatistics.netSendEndTime;
            mtopStatistics.allTime = jCurrentTimeMillis - mtopStatistics.startTime;
            mtopStatistics.handler = this.mtopContext.property.handler != null;
            try {
                iRemoteListener.onSuccess(this.requestType, mtopResponse, baseOutDo, getReqContext());
                if (MtopMonitor.getInstance() != null) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put(IMtopMonitor.DATA_RESPONSE, mtopResponse.getApi());
                    MtopMonitor.getInstance().onCommit(IMtopMonitor.MtopMonitorType.TYPE_CALLBACK, map);
                }
            } catch (Throwable th) {
                TBSdkLog.m86612e("mtopsdk.MtopBusiness", this.seqNo, "listener onSuccess callback error", th);
            }
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86615i("mtopsdk.MtopBusiness", this.seqNo, "listener onSuccess callback.");
                return;
            }
            return;
        }
        if (this.isCached && !this.isErrorNotifyAfterCache) {
            TBSdkLog.m86615i("mtopsdk.MtopBusiness", this.seqNo, "listener onCached callback,doNothing in doFinish()");
        } else {
            doErrorCallback(mtopResponse, iRemoteListener);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0094 A[Catch: all -> 0x0092, TryCatch #0 {all -> 0x0092, blocks: (B:22:0x0082, B:24:0x0086, B:28:0x009d, B:30:0x00a3, B:32:0x00ac, B:34:0x00b4, B:27:0x0094), top: B:45:0x0082 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void doErrorCallback(MtopResponse mtopResponse, IRemoteListener iRemoteListener) {
        boolean z = true;
        if (mtopResponse == null) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m86615i("mtopsdk.MtopBusiness", this.seqNo, "mtopResponse is null." + this.request);
            }
        } else if (mtopResponse.isSessionInvalid()) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86615i("mtopsdk.MtopBusiness", this.seqNo, "session invalid error." + this.request);
            }
        } else if (!mtopResponse.isMtopServerError() && !mtopResponse.isMtopSdkError()) {
            z = false;
        } else if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86615i("mtopsdk.MtopBusiness", this.seqNo, "mtopServerError or mtopSdkError." + this.request);
        }
        if (z) {
            try {
                if (iRemoteListener instanceof IRemoteBaseListener) {
                    ((IRemoteBaseListener) iRemoteListener).onSystemError(this.requestType, mtopResponse, getReqContext());
                } else {
                    iRemoteListener.onError(this.requestType, mtopResponse, getReqContext());
                }
                if (MtopMonitor.getInstance() != null) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put(IMtopMonitor.DATA_RESPONSE, mtopResponse != null ? mtopResponse.getApi() : "response null");
                    MtopMonitor.getInstance().onCommit(IMtopMonitor.MtopMonitorType.TYPE_ERROR_CALLBACK, map);
                }
            } catch (Throwable th) {
                TBSdkLog.m86612e("mtopsdk.MtopBusiness", this.seqNo, "listener onError callback error", th);
            }
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            String str = this.seqNo;
            StringBuilder sb = new StringBuilder();
            sb.append("listener onError callback, ");
            sb.append(z ? "sys error" : "biz error");
            TBSdkLog.m86615i("mtopsdk.MtopBusiness", str, sb.toString());
        }
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public MtopBusiness setBizId(int i) {
        return (MtopBusiness) super.setBizId(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setBizId(String str) {
        return (MtopBusiness) super.setBizId(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setPageIndex(int i) {
        return (MtopBusiness) super.setPageIndex(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setBizTopic(String str) {
        return (MtopBusiness) super.setBizTopic(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setPTraceId(String str) {
        return (MtopBusiness) super.setPTraceId(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setTraceId(String str) {
        return (MtopBusiness) super.setTraceId(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setOpenTracingContext(Map<String, String> map) {
        return (MtopBusiness) super.setOpenTracingContext(map);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness ttid(String str) {
        return (MtopBusiness) super.ttid(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness useCache() {
        return (MtopBusiness) super.useCache();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness useWua() {
        return (MtopBusiness) super.useWua();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public MtopBusiness useWua(int i) {
        return (MtopBusiness) super.useWua(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness addHttpQueryParameter(String str, String str2) {
        return (MtopBusiness) super.addHttpQueryParameter(str, str2);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness addCacheKeyParamBlackList(List<String> list) {
        return (MtopBusiness) super.addCacheKeyParamBlackList(list);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness addMteeUa(String str) {
        return (MtopBusiness) super.addMteeUa(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness enableProgressListener() {
        return (MtopBusiness) super.enableProgressListener();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness forceRefreshCache() {
        return (MtopBusiness) super.forceRefreshCache();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness handler(Handler handler) {
        return (MtopBusiness) super.handler(handler);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness headers(Map<String, String> map) {
        return (MtopBusiness) super.headers(map);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness protocol(ProtocolEnum protocolEnum) {
        return (MtopBusiness) super.protocol(protocolEnum);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness reqContext(Object obj) {
        return (MtopBusiness) super.reqContext(obj);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness reqMethod(MethodEnum methodEnum) {
        return (MtopBusiness) super.reqMethod(methodEnum);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness retryTime(int i) {
        return (MtopBusiness) super.retryTime(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setCacheControlNoCache() {
        return (MtopBusiness) super.setCacheControlNoCache();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setConnectionTimeoutMilliSecond(int i) {
        return (MtopBusiness) super.setConnectionTimeoutMilliSecond(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setCustomDomain(String str) {
        return (MtopBusiness) super.setCustomDomain(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness allowSwitchToPOST(boolean z) {
        return (MtopBusiness) super.allowSwitchToPOST(z);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness securitySignDegraded(boolean z) {
        return (MtopBusiness) super.securitySignDegraded(z);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setCustomDomain(String str, String str2, String str3) {
        return (MtopBusiness) super.setCustomDomain(str, str2, str3);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setUnitStrategy(String str) {
        return (MtopBusiness) super.setUnitStrategy(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setJsonType(JsonTypeEnum jsonTypeEnum) {
        return (MtopBusiness) super.setJsonType(jsonTypeEnum);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setNetInfo(int i) {
        return (MtopBusiness) super.setNetInfo(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setPageUrl(String str) {
        return (MtopBusiness) super.setPageUrl(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setPageName(String str) {
        return (MtopBusiness) super.setPageName(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setReqAppKey(String str, String str2) {
        return (MtopBusiness) super.setReqAppKey(str, str2);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setReqBizExt(String str) {
        return (MtopBusiness) super.setReqBizExt(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setReqSource(int i) {
        return (MtopBusiness) super.setReqSource(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setReqUserId(String str) {
        return (MtopBusiness) super.setReqUserId(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setSocketTimeoutMilliSecond(int i) {
        return (MtopBusiness) super.setSocketTimeoutMilliSecond(i);
    }

    public MtopBusiness setPriorityFlag(boolean z) {
        this.mtopProp.priorityFlag = z;
        return this;
    }

    public MtopBusiness setPriorityData(Map<String, String> map) {
        this.mtopProp.priorityData = map;
        return this;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setUserInfo(@Nullable String str) {
        return (MtopBusiness) super.setUserInfo(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness supportStreamJson(boolean z) {
        return (MtopBusiness) super.supportStreamJson(z);
    }

    public final String getRequestLogInfo(String str, MtopBusiness mtopBusiness) {
        StringBuilder sb = new StringBuilder(32);
        sb.append(str);
        sb.append(" [");
        if (mtopBusiness != null) {
            sb.append("apiName=");
            sb.append(mtopBusiness.request.getApiName());
            sb.append(";version=");
            sb.append(mtopBusiness.request.getVersion());
            sb.append(";requestType=");
            sb.append(mtopBusiness.getRequestType());
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness prefetchMode(int i) {
        return (MtopBusiness) super.prefetchMode(i);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness prefetchComparator(MtopPrefetch.IPrefetchComparator iPrefetchComparator) {
        return (MtopBusiness) super.prefetchComparator(iPrefetchComparator);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness prefetch(long j, List<String> list, MtopPrefetch.IPrefetchCallback iPrefetchCallback) {
        return (MtopBusiness) super.prefetch(j, list, iPrefetchCallback);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness prefetch(long j, MtopPrefetch.IPrefetchCallback iPrefetchCallback) {
        return (MtopBusiness) super.prefetch(j, iPrefetchCallback);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness prefetch() {
        return (MtopBusiness) super.prefetch(0L, (MtopPrefetch.IPrefetchCallback) null);
    }

    public MtopBusiness streamMode(boolean z) {
        this.mtopProp.streamMode = z;
        return this;
    }

    public MtopBusiness allowParseJson(boolean z) {
        this.allowParseJson = z;
        return this;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness upstreamCompress(boolean z) {
        return (MtopBusiness) super.upstreamCompress(z);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness supportZstdDictionary(boolean z) {
        return (MtopBusiness) super.supportZstdDictionary(z);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness forceCellular(boolean z) {
        return (MtopBusiness) super.forceCellular(z);
    }

    public MtopBusiness setSocketTimeoutMilliSecond(int i, int i2) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        mtopNetworkProp.streamFirstStageReadTimeMills = i;
        mtopNetworkProp.streamSubStageReadTimeMills = i2;
        return this;
    }

    public MtopBusiness registerListener(IMtopStreamListener iMtopStreamListener) {
        this.listener = iMtopStreamListener;
        return this;
    }

    public void doStreamFinish(MtopResponse mtopResponse, BaseOutDo baseOutDo) {
        ApiID apiID;
        ApiID apiID2;
        ApiID apiID3;
        ApiID apiID4;
        if (this.isCancelled) {
            TBSdkLog.m86618w("mtopsdk.MtopBusiness", this.seqNo, "request is cancelled,don't callback listener.");
            return;
        }
        if (!(this.listener instanceof IMtopStreamListener)) {
            String str = this.seqNo;
            StringBuilder sb = new StringBuilder();
            sb.append("listener did't implement IMtopStreamListener.apiKey=");
            sb.append(mtopResponse != null ? mtopResponse.getFullKey() : "");
            TBSdkLog.m86611e("mtopsdk.MtopBusiness", str, sb.toString());
            return;
        }
        TBSdkLog.m86608d("mtopsdk.MtopBusiness", this.mtopContext.seqNo, "[doStreamFinish] callback");
        IMtopStreamListener iMtopStreamListener = (IMtopStreamListener) this.listener;
        try {
            if (mtopResponse != null) {
                try {
                    mtopResponse.setAllowParseJson(this.allowParseJson);
                } catch (Throwable th) {
                    try {
                        TBSdkLog.m86612e("mtopsdk.MtopBusiness", this.seqNo, "doStreamFinish listener callback error", th);
                        MtopResponse mtopResponse2 = this.mtopResponse;
                        if (mtopResponse2 == null || mtopResponse2.getResponseCode() != -9 || (apiID2 = this.mtopContext.apiId) == null || apiID2.getCall() == null) {
                            return;
                        }
                        this.mtopContext.apiId.getCall().cancel();
                        return;
                    } catch (Throwable th2) {
                        try {
                            MtopResponse mtopResponse3 = this.mtopResponse;
                            if (mtopResponse3 != null && mtopResponse3.getResponseCode() == -9 && (apiID = this.mtopContext.apiId) != null && apiID.getCall() != null) {
                                this.mtopContext.apiId.getCall().cancel();
                            }
                        } catch (Throwable th3) {
                            TBSdkLog.m86612e("mtopsdk.MtopBusiness", this.seqNo, "doStreamFinish listener cancel error", th3);
                        }
                        throw th2;
                    }
                }
            }
            if (mtopResponse == null || !mtopResponse.isApiSuccess()) {
                if (!this.mForbidStreamExceptionCallback && mtopResponse != null && mtopResponse.getStreamModeData() == null) {
                    TBSdkLog.m86611e("mtopsdk.MtopBusiness", this.seqNo, "stream listener degraded onReceiveData error callback.");
                    iMtopStreamListener.onReceiveData(StreamResponseConvert.convertStreamResponse(mtopResponse), baseOutDo, this.requestType, getReqContext());
                }
                iMtopStreamListener.onError(StreamResponseConvert.convertStreamErrorEvent(mtopResponse), this.requestType, getReqContext());
                MtopResponse mtopResponse4 = this.mtopResponse;
                if (mtopResponse4 == null || mtopResponse4.getResponseCode() != -9 || (apiID3 = this.mtopContext.apiId) == null || apiID3.getCall() == null) {
                    return;
                }
                this.mtopContext.apiId.getCall().cancel();
                return;
            }
            long jCurrentTimeMillis = this.stat.currentTimeMillis();
            MtopStatistics mtopStatistics = this.stat;
            mtopStatistics.callbackPocTime = jCurrentTimeMillis - mtopStatistics.netSendEndTime;
            mtopStatistics.allTime = jCurrentTimeMillis - mtopStatistics.startTime;
            mtopStatistics.handler = this.mtopContext.property.handler != null;
            try {
                if (mtopResponse.getStreamModeData() == null) {
                    iMtopStreamListener.onReceiveData(StreamResponseConvert.convertStreamResponse(mtopResponse), baseOutDo, this.requestType, getReqContext());
                    TBSdkLog.m86611e("mtopsdk.MtopBusiness", this.seqNo, "stream listener degraded onReceiveData success callback.");
                }
                iMtopStreamListener.onFinish(StreamResponseConvert.convertStreamFinishEvent(mtopResponse), this.requestType, getReqContext());
            } catch (Throwable th4) {
                TBSdkLog.m86612e("mtopsdk.MtopBusiness", this.seqNo, "listener onSuccess callback error", th4);
            }
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86615i("mtopsdk.MtopBusiness", this.seqNo, "listener onSuccess callback.");
            }
            try {
                MtopResponse mtopResponse5 = this.mtopResponse;
                if (mtopResponse5 == null || mtopResponse5.getResponseCode() != -9 || (apiID4 = this.mtopContext.apiId) == null || apiID4.getCall() == null) {
                    return;
                }
                this.mtopContext.apiId.getCall().cancel();
            } catch (Throwable th5) {
                TBSdkLog.m86612e("mtopsdk.MtopBusiness", this.seqNo, "doStreamFinish listener cancel error", th5);
            }
        } catch (Throwable th6) {
            TBSdkLog.m86612e("mtopsdk.MtopBusiness", this.seqNo, "doStreamFinish listener cancel error", th6);
        }
    }

    public void doStreamReceiveData(MtopResponse mtopResponse, BaseOutDo baseOutDo) {
        if (this.isCancelled) {
            TBSdkLog.m86618w("mtopsdk.MtopBusiness", this.seqNo, "request is cancelled,don't callback listener.");
            return;
        }
        try {
            if (!(this.listener instanceof IMtopStreamListener)) {
                String str = this.seqNo;
                StringBuilder sb = new StringBuilder();
                sb.append("listener did't implement IMtopStreamListener.apiKey=");
                sb.append(mtopResponse != null ? mtopResponse.getFullKey() : "");
                TBSdkLog.m86611e("mtopsdk.MtopBusiness", str, sb.toString());
                return;
            }
            if (mtopResponse != null) {
                mtopResponse.setAllowParseJson(this.allowParseJson);
            }
            IMtopStreamListener iMtopStreamListener = (IMtopStreamListener) this.listener;
            TBSdkLog.m86608d("mtopsdk.MtopBusiness", this.mtopContext.seqNo, "[doStreamReceiveData] callback");
            long jCurrentTimeMillis = System.currentTimeMillis();
            MtopStreamResponse mtopStreamResponseConvertStreamResponse = StreamResponseConvert.convertStreamResponse(mtopResponse);
            MtopStatistics mtopStatistics = this.stat;
            if (mtopStatistics != null && mtopStatistics.streamFirstResCallbackDuration <= 0) {
                mtopStatistics.streamFirstResCallbackDuration = mtopStatistics.currentTimeMillis() - this.stat.startTime;
            }
            TBSdkLog.m86608d("mtopsdk.MtopBusiness", this.mtopContext.seqNo, "[doStreamReceiveData] convertStreamResponse: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            iMtopStreamListener.onReceiveData(mtopStreamResponseConvertStreamResponse, baseOutDo, this.requestType, getReqContext());
        } catch (Throwable th) {
            TBSdkLog.m86612e("mtopsdk.MtopBusiness", this.seqNo, "doStreamReceiveData listener callback error", th);
        }
    }

    public boolean isSycnRequest() {
        return this.syncRequestFlag;
    }

    public void forbidStreamExceptionCallback(boolean z) {
        this.mForbidStreamExceptionCallback = z;
    }
}
