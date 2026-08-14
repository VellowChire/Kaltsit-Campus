package com.taobao.tao.remotebusiness;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.tao.remotebusiness.handler.HandlerMgr;
import com.taobao.tao.remotebusiness.handler.HandlerParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.util.FilterUtils;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.network.StreamModeData;

/* JADX INFO: loaded from: classes6.dex */
public class RequestPool {
    public Map<String, List<MtopBusiness>> requestPool = new HashMap();
    public Lock lock = new ReentrantLock();

    public void addToRequestPool(@NonNull Mtop mtop, @Nullable String str, MtopBusiness mtopBusiness) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> arrayList = this.requestPool.get(requestPoolKey);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(mtopBusiness);
            this.requestPool.put(requestPoolKey, arrayList);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                StringBuilder sb = new StringBuilder(64);
                sb.append(requestPoolKey);
                sb.append(" [addToRequestPool] add mtopBuilder to RequestPool.");
                TBSdkLog.m86611e("mtopsdk.RequestPool", mtopBusiness.getMtopContext() != null ? mtopBusiness.getMtopContext().seqNo : null, sb.toString());
            }
            this.lock.unlock();
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public void retryAllRequest(@NonNull Mtop mtop, @Nullable String str) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> listRemove = this.requestPool.remove(requestPoolKey);
            if (listRemove != null && !listRemove.isEmpty()) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                    StringBuilder sb = new StringBuilder(64);
                    sb.append(requestPoolKey);
                    sb.append(" [retryAllRequest] retry all request,current size=");
                    sb.append(listRemove.size());
                    TBSdkLog.m86610e("mtopsdk.RequestPool", sb.toString());
                }
                for (MtopBusiness mtopBusiness : listRemove) {
                    MtopListener mtopListener = mtopBusiness.listener;
                    if (mtopListener instanceof IInteractingListener) {
                        ((IInteractingListener) mtopListener).onInteract("interact_finish");
                    }
                    if (!mtopBusiness.isTaskCanceled()) {
                        mtopBusiness.retryRequest();
                    }
                }
                this.lock.unlock();
            }
        } finally {
            this.lock.unlock();
        }
    }

    public void retryRequest(@NonNull Mtop mtop, @Nullable String str, MtopBusiness mtopBusiness) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> list = this.requestPool.get(requestPoolKey);
            if (list != null && !list.isEmpty()) {
                StringBuilder sb = new StringBuilder(64);
                sb.append(requestPoolKey);
                sb.append(" [retrySingleRequest] retry single request.");
                TBSdkLog.m86611e("mtopsdk.RequestPool", mtopBusiness.getMtopContext() != null ? mtopBusiness.getMtopContext().seqNo : null, sb.toString());
                if (!mtopBusiness.isTaskCanceled() && list.contains(mtopBusiness)) {
                    mtopBusiness.retryRequest();
                    list.remove(mtopBusiness);
                }
                this.lock.unlock();
            }
        } finally {
            this.lock.unlock();
        }
    }

    public void removeRequest(@NonNull Mtop mtop, @Nullable String str, MtopBusiness mtopBusiness) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> list = this.requestPool.get(requestPoolKey);
            if (list != null && !list.isEmpty()) {
                StringBuilder sb = new StringBuilder(64);
                sb.append(requestPoolKey);
                sb.append(" [removeRequest] remove single request.");
                TBSdkLog.m86611e("mtopsdk.RequestPool", mtopBusiness.getMtopContext() != null ? mtopBusiness.getMtopContext().seqNo : null, sb.toString());
                list.remove(mtopBusiness);
                this.lock.unlock();
            }
        } finally {
            this.lock.unlock();
        }
    }

    public void failAllRequest(@NonNull Mtop mtop, @Nullable String str, String str2, String str3) {
        MtopResponse mtopResponse;
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> listRemove = this.requestPool.remove(requestPoolKey);
            if (listRemove != null && !listRemove.isEmpty()) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                    StringBuilder sb = new StringBuilder(64);
                    sb.append(requestPoolKey);
                    sb.append(" [failAllRequest]fail all request,current size=");
                    sb.append(listRemove.size());
                    TBSdkLog.m86610e("mtopsdk.RequestPool", sb.toString());
                }
                for (MtopBusiness mtopBusiness : listRemove) {
                    MtopRequest mtopRequest = mtopBusiness.request;
                    if (mtopRequest != null) {
                        mtopResponse = new MtopResponse(mtopRequest.getApiName(), mtopBusiness.request.getVersion(), str2, str3);
                    } else {
                        mtopResponse = new MtopResponse(str2, str3);
                    }
                    MtopContext mtopContext = mtopBusiness.getMtopContext();
                    if (mtopContext == null) {
                        mtopContext = mtopBusiness.createMtopContext(mtopBusiness.listener);
                    }
                    mtopContext.mtopResponse = mtopResponse;
                    try {
                        FilterUtils.prefetchDuplexFilter.doAfter(mtopContext);
                        FilterUtils.errorCodeMappingAfterFilter.doAfter(mtopContext);
                    } catch (Exception e) {
                        TBSdkLog.m86613e("mtopsdk.RequestPool", "[failAllRequest] do ErrorCode Mapping error.apiKey=" + mtopResponse.getFullKey(), e);
                    }
                    HandlerParam handlerMsg = HandlerMgr.getHandlerMsg(null, null, mtopBusiness);
                    handlerMsg.mtopResponse = mtopResponse;
                    MtopNetworkProp mtopNetworkProp = mtopBusiness.mtopProp;
                    if (mtopNetworkProp != null && mtopNetworkProp.streamMode) {
                        if (mtopResponse.getStreamModeData() == null) {
                            StreamModeData streamModeData = new StreamModeData();
                            streamModeData.validCount = 0;
                            streamModeData.receivedCount = 0;
                            handlerMsg.mtopResponse.setStreamModeData(streamModeData);
                        }
                        HandlerMgr.instance().obtainMessage(11, handlerMsg).sendToTarget();
                    } else {
                        HandlerMgr.instance().obtainMessage(3, handlerMsg).sendToTarget();
                    }
                }
                this.lock.unlock();
            }
        } finally {
            this.lock.unlock();
        }
    }

    public final String getRequestPoolKey(@NonNull Mtop mtop, @Nullable String str) {
        if (StringUtils.isBlank(str)) {
            str = "DEFAULT";
        }
        return StringUtils.concatStr(mtop.getInstanceId(), str);
    }
}
