package com.taobao.tao.remotebusiness.listener;

import com.taobao.tao.remotebusiness.IRemoteParserListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.handler.HandlerMgr;
import com.taobao.tao.remotebusiness.handler.HandlerParam;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCallback;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.util.FullTraceHelper;
import mtopsdk.mtop.util.MtopConvert;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.network.domain.NetworkStats;

/* JADX INFO: loaded from: classes6.dex */
public class MtopFinishListenerImpl extends MtopBaseListener implements MtopCallback.MtopFinishListener {
    public MtopFinishListenerImpl(MtopBusiness mtopBusiness, MtopListener mtopListener) {
        super(mtopBusiness, mtopListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
    @Override // mtopsdk.mtop.common.MtopCallback.MtopFinishListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFinished(MtopFinishEvent mtopFinishEvent, Object obj) {
        long jCurrentTimeMillis;
        long j;
        HandlerParam handlerParam;
        String str;
        String str2;
        MtopStatistics.RbStatisticData rbStatData;
        String str3;
        String str4;
        NetworkStats networkStats;
        String seqNo = this.mtopBusiness.getSeqNo();
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86615i("mtopsdk.MtopFinishListenerImpl", seqNo, "Mtop onFinished event received.");
        }
        if (this.listener == null) {
            TBSdkLog.m86611e("mtopsdk.MtopFinishListenerImpl", seqNo, "The listener of MtopBusiness is null.");
            return;
        }
        if (mtopFinishEvent == null) {
            TBSdkLog.m86611e("mtopsdk.MtopFinishListenerImpl", seqNo, "MtopFinishEvent is null.");
            return;
        }
        MtopResponse mtopResponse = mtopFinishEvent.getMtopResponse();
        if (mtopResponse == null) {
            TBSdkLog.m86611e("mtopsdk.MtopFinishListenerImpl", seqNo, "The MtopResponse of MtopFinishEvent is null.");
            return;
        }
        MtopStatistics mtopStat = mtopResponse.getMtopStat();
        if (mtopStat != null) {
            MtopNetworkProp mtopNetworkProp = this.mtopBusiness.mtopProp;
            mtopStat.h5LoginTimeout = mtopNetworkProp.isLoginTimeout;
            mtopStat.h5LoginTime = mtopNetworkProp.loginTime;
        }
        if (this.mtopBusiness.isTaskCanceled()) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m86611e("mtopsdk.MtopFinishListenerImpl", seqNo, "The request of MtopBusiness is canceled.");
            }
            commitFullTrace(mtopFinishEvent, seqNo);
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        MtopListener mtopListener = this.listener;
        if (mtopListener instanceof IRemoteParserListener) {
            try {
                ((IRemoteParserListener) mtopListener).parseResponse(mtopResponse);
            } catch (Exception e) {
                TBSdkLog.m86612e("mtopsdk.MtopFinishListenerImpl", seqNo, "listener parseResponse callback error.", e);
            }
        }
        HandlerParam handlerMsg = HandlerMgr.getHandlerMsg(this.listener, mtopFinishEvent, this.mtopBusiness);
        handlerMsg.mtopResponse = mtopResponse;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (mtopResponse.isApiSuccess()) {
            MtopBusiness mtopBusiness = this.mtopBusiness;
            if (mtopBusiness.clazz == null) {
                jCurrentTimeMillis = jCurrentTimeMillis3;
                j = 0;
            } else if (mtopBusiness.getMtopContext().networkResponse != null && this.mtopBusiness.getMtopContext().networkResponse.baseOutDo != null) {
                handlerMsg.pojo = this.mtopBusiness.getMtopContext().networkResponse.baseOutDo;
                if (mtopStat != null && (networkStats = mtopStat.netStats) != null) {
                    j = networkStats.streamParseTime;
                    jCurrentTimeMillis = jCurrentTimeMillis3;
                }
            } else {
                FullTraceHelper.beginSection("mtop_parseJson", seqNo);
                handlerMsg.pojo = MtopConvert.mtopResponseToOutputDO(mtopResponse, this.mtopBusiness.clazz);
                jCurrentTimeMillis = System.currentTimeMillis();
                FullTraceHelper.endSection();
                j = jCurrentTimeMillis - jCurrentTimeMillis3;
            }
        }
        this.mtopBusiness.onBgFinishTime = jCurrentTimeMillis;
        if (mtopStat != null) {
            rbStatData = mtopStat.getRbStatData();
            MtopBusiness mtopBusiness2 = this.mtopBusiness;
            long j2 = mtopBusiness2.sendStartTime;
            str = seqNo;
            str2 = "mtopsdk.MtopFinishListenerImpl";
            long j3 = mtopBusiness2.reqStartTime;
            handlerParam = handlerMsg;
            rbStatData.beforeReqTime = j2 - j3;
            rbStatData.mtopReqTime = jCurrentTimeMillis2 - j2;
            long j4 = mtopBusiness2.onBgFinishTime;
            rbStatData.afterReqTime = j4 - jCurrentTimeMillis2;
            rbStatData.parseTime = jCurrentTimeMillis3 - jCurrentTimeMillis2;
            rbStatData.jsonParseTime = j;
            rbStatData.jsonTime = j;
            long j5 = j4 - j3;
            rbStatData.rbReqTime = j5;
            rbStatData.totalTime = j5;
            rbStatData.mtopDispatchTime = mtopStat.currentTimeMillis() - mtopStat.startCallbackTime;
        } else {
            handlerParam = handlerMsg;
            str = seqNo;
            str2 = "mtopsdk.MtopFinishListenerImpl";
            rbStatData = null;
        }
        MtopBusiness mtopBusiness3 = this.mtopBusiness;
        if (mtopBusiness3.mtopProp.handler != null || (mtopBusiness3.isSycnRequest() && SwitchConfig.getInstance().waitMainThread)) {
            HandlerParam handlerParam2 = handlerParam;
            TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
            if (TBSdkLog.isLogEnable(logEnable)) {
                str3 = str;
                str4 = str2;
                TBSdkLog.m86615i(str4, str3, "onReceive: ON_FINISHED in self-defined handler.");
            } else {
                str3 = str;
                str4 = str2;
            }
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            if (mtopStat != null) {
                FullTraceHelper.recordRspCbStart(mtopStat);
            }
            handlerParam2.mtopBusiness.doFinish(handlerParam2.mtopResponse, handlerParam2.pojo);
            if (mtopStat != null) {
                FullTraceHelper.recordRspCbEnd(mtopStat);
                mtopStat.commitFullTrace();
            }
            if (TBSdkLog.isLogEnable(logEnable)) {
                long length = handlerParam2.mtopResponse.getBytedata() != null ? handlerParam2.mtopResponse.getBytedata().length : 0L;
                StringBuilder sb = new StringBuilder(128);
                sb.append("onReceive: ON_FINISHED in self-defined handler.");
                sb.append("doFinishTime=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis4);
                sb.append(", dataSize=");
                sb.append(length);
                sb.append("; ");
                if (rbStatData != null) {
                    sb.append(rbStatData.toString());
                }
                TBSdkLog.m86615i(str4, str3, sb.toString());
            }
            if (mtopStat != null) {
                mtopStat.commitStatData(true);
                return;
            }
            return;
        }
        if (mtopStat != null) {
            FullTraceHelper.recordRspCbDispatch(mtopStat);
        }
        HandlerMgr.instance().obtainMessage(3, handlerParam).sendToTarget();
    }

    public final void commitFullTrace(MtopFinishEvent mtopFinishEvent, String str) {
        MtopStatistics mtopStat;
        if (mtopFinishEvent != null) {
            try {
                MtopResponse mtopResponse = mtopFinishEvent.getMtopResponse();
                if (mtopResponse == null || (mtopStat = mtopResponse.getMtopStat()) == null) {
                    return;
                }
                mtopStat.cancelRequest = true;
                FullTraceHelper.recordRspCbStart(mtopStat);
                FullTraceHelper.recordRspCbEnd(mtopStat);
                mtopStat.commitFullTrace();
            } catch (Throwable th) {
                TBSdkLog.m86612e("mtopsdk.MtopFinishListenerImpl", str, "commitFullTrace error.", th);
            }
        }
    }
}
