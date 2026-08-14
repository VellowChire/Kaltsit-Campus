package com.taobao.tao.remotebusiness.listener;

import com.taobao.tao.remotebusiness.IRemoteCacheListener;
import com.taobao.tao.remotebusiness.IRemoteListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.handler.HandlerMgr;
import com.taobao.tao.remotebusiness.handler.HandlerParam;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopCallback;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.MtopConvert;
import mtopsdk.mtop.util.MtopStatistics;

/* JADX INFO: loaded from: classes6.dex */
public class MtopCacheListenerImpl extends MtopBaseListener implements MtopCallback.MtopCacheListener {
    public MtopCacheListenerImpl(MtopBusiness mtopBusiness, MtopListener mtopListener) {
        super(mtopBusiness, mtopListener);
    }

    @Override // mtopsdk.mtop.common.MtopCallback.MtopCacheListener
    public void onCached(MtopCacheEvent mtopCacheEvent, Object obj) {
        MtopStatistics.RbStatisticData rbStatData;
        Class<?> cls;
        String seqNo = this.mtopBusiness.getSeqNo();
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.isLogEnable(logEnable)) {
            TBSdkLog.m86615i("mtopsdk.MtopCacheListenerImpl", seqNo, "Mtop onCached event received. apiKey=" + this.mtopBusiness.request.getKey());
        }
        if (this.mtopBusiness.isTaskCanceled()) {
            if (TBSdkLog.isLogEnable(logEnable)) {
                TBSdkLog.m86615i("mtopsdk.MtopCacheListenerImpl", seqNo, "The request of MtopBusiness is cancelled.");
                return;
            }
            return;
        }
        if (this.listener == null) {
            TBSdkLog.m86611e("mtopsdk.MtopCacheListenerImpl", seqNo, "The listener of MtopBusiness is null.");
            return;
        }
        if (mtopCacheEvent == null) {
            TBSdkLog.m86611e("mtopsdk.MtopCacheListenerImpl", seqNo, "MtopCacheEvent is null.");
            return;
        }
        MtopResponse mtopResponse = mtopCacheEvent.getMtopResponse();
        if (mtopResponse == null) {
            TBSdkLog.m86611e("mtopsdk.MtopCacheListenerImpl", seqNo, "The MtopResponse of MtopCacheEvent is null.");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        BaseOutDo baseOutDoMtopResponseToOutputDO = (!mtopResponse.isApiSuccess() || (cls = this.mtopBusiness.clazz) == null) ? null : MtopConvert.mtopResponseToOutputDO(mtopResponse, cls);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        this.mtopBusiness.onBgFinishTime = jCurrentTimeMillis3;
        MtopStatistics mtopStat = mtopResponse.getMtopStat();
        if (mtopStat != null) {
            rbStatData = mtopStat.getRbStatData();
            long j = jCurrentTimeMillis3 - jCurrentTimeMillis2;
            rbStatData.jsonParseTime = j;
            rbStatData.jsonTime = j;
            rbStatData.isCache = 1;
            MtopBusiness mtopBusiness = this.mtopBusiness;
            rbStatData.mtopReqTime = jCurrentTimeMillis - mtopBusiness.sendStartTime;
            long j2 = mtopBusiness.onBgFinishTime - mtopBusiness.reqStartTime;
            rbStatData.rbReqTime = j2;
            rbStatData.totalTime = j2;
        } else {
            rbStatData = null;
        }
        HandlerParam handlerMsg = HandlerMgr.getHandlerMsg(this.listener, mtopCacheEvent, this.mtopBusiness);
        handlerMsg.pojo = baseOutDoMtopResponseToOutputDO;
        handlerMsg.mtopResponse = mtopResponse;
        MtopBusiness mtopBusiness2 = this.mtopBusiness;
        mtopBusiness2.isCached = true;
        if (mtopBusiness2.mtopProp.handler != null) {
            if (TBSdkLog.isLogEnable(logEnable)) {
                TBSdkLog.m86615i("mtopsdk.MtopCacheListenerImpl", seqNo, "onReceive: ON_CACHED in self-defined handler.");
            }
            if (mtopStat != null) {
                if (rbStatData != null && TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m86608d("mtopsdk.MtopCacheListenerImpl", seqNo, rbStatData.toString());
                }
                mtopStat.commitStatData(true);
            }
            try {
                if (handlerMsg.listener instanceof IRemoteCacheListener) {
                    TBSdkLog.m86615i("mtopsdk.MtopCacheListenerImpl", seqNo, "listener onCached callback");
                    ((IRemoteCacheListener) handlerMsg.listener).onCached(mtopCacheEvent, handlerMsg.pojo, obj);
                    return;
                } else {
                    TBSdkLog.m86615i("mtopsdk.MtopCacheListenerImpl", seqNo, "listener onCached transfer to onSuccess callback");
                    ((IRemoteListener) handlerMsg.listener).onSuccess(handlerMsg.mtopBusiness.getRequestType(), handlerMsg.mtopResponse, handlerMsg.pojo, obj);
                    return;
                }
            } catch (Throwable th) {
                TBSdkLog.m86612e("mtopsdk.MtopCacheListenerImpl", seqNo, "listener onCached callback error in self-defined handler.", th);
                return;
            }
        }
        HandlerMgr.instance().obtainMessage(4, handlerMsg).sendToTarget();
    }
}
