package com.taobao.tao.remotebusiness.listener;

import android.text.TextUtils;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.handler.HandlerMgr;
import com.taobao.tao.remotebusiness.handler.HandlerParam;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCallback;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.FullTraceHelper;
import mtopsdk.mtop.util.MtopConvert;
import mtopsdk.mtop.util.MtopStatistics;

/* JADX INFO: loaded from: classes6.dex */
public class MtopStreamListenerImpl extends MtopBaseListener implements MtopCallback.MtopStreamListener {
    public MtopStreamListenerImpl(MtopBusiness mtopBusiness, MtopListener mtopListener) {
        super(mtopBusiness, mtopListener);
    }

    @Override // mtopsdk.mtop.common.MtopCallback.MtopStreamListener
    public void onReceiveData(MtopFinishEvent mtopFinishEvent, Object obj) {
        String seqNo = this.mtopBusiness.getSeqNo();
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.isLogEnable(logEnable)) {
            TBSdkLog.m86615i("mtopsdk.MtopStreamListenerImpl", seqNo, "Mtop onReceiveData");
        }
        MtopResponse mtopResponseAbnormalSituation = abnormalSituation(mtopFinishEvent);
        if (mtopResponseAbnormalSituation == null) {
            TBSdkLog.m86611e("mtopsdk.MtopStreamListenerImpl", seqNo, "The MtopResponse of MtopFinishEvent is null.");
            return;
        }
        MtopBusiness mtopBusiness = this.mtopBusiness;
        if (mtopBusiness.onStreamFirstResReadyTime <= 0) {
            mtopBusiness.onStreamFirstResReadyTime = System.currentTimeMillis();
        }
        HandlerParam handlerMsg = HandlerMgr.getHandlerMsg(this.listener, mtopFinishEvent, this.mtopBusiness);
        handlerMsg.mtopResponse = mtopResponseAbnormalSituation;
        if (this.mtopBusiness.clazz != null) {
            if (TextUtils.isEmpty(mtopResponseAbnormalSituation.getRetCode())) {
                mtopResponseAbnormalSituation.parseJsonByte();
            }
            if (mtopResponseAbnormalSituation.isApiSuccess()) {
                handlerMsg.pojo = MtopConvert.mtopResponseToOutputDO(mtopResponseAbnormalSituation, this.mtopBusiness.clazz);
            }
        }
        if (this.mtopBusiness.mtopProp.handler != null) {
            if (TBSdkLog.isLogEnable(logEnable)) {
                TBSdkLog.m86615i("mtopsdk.MtopStreamListenerImpl", seqNo, "onReceive: ON_FINISHED in self-defined handler.");
            }
            handlerMsg.mtopBusiness.doStreamReceiveData(handlerMsg.mtopResponse, handlerMsg.pojo);
            return;
        }
        HandlerMgr.instance().obtainMessage(10, handlerMsg).sendToTarget();
    }

    @Override // mtopsdk.mtop.common.MtopCallback.MtopStreamListener
    public void onFinish(MtopFinishEvent mtopFinishEvent, Object obj) {
        long jCurrentTimeMillis;
        String str;
        TBSdkLog.LogEnable logEnable;
        String str2;
        MtopStatistics.RbStatisticData rbStatData;
        String str3;
        String str4;
        String seqNo = this.mtopBusiness.getSeqNo();
        TBSdkLog.LogEnable logEnable2 = TBSdkLog.LogEnable.InfoEnable;
        if (TBSdkLog.isLogEnable(logEnable2)) {
            TBSdkLog.m86615i("mtopsdk.MtopStreamListenerImpl", seqNo, "Mtop onFinished event received.");
        }
        MtopResponse mtopResponseAbnormalSituation = abnormalSituation(mtopFinishEvent);
        if (mtopResponseAbnormalSituation == null) {
            TBSdkLog.m86611e("mtopsdk.MtopStreamListenerImpl", seqNo, "The MtopResponse of MtopFinishEvent is null.");
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        HandlerParam handlerMsg = HandlerMgr.getHandlerMsg(this.listener, mtopFinishEvent, this.mtopBusiness);
        handlerMsg.mtopResponse = mtopResponseAbnormalSituation;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        if (mtopResponseAbnormalSituation.isApiSuccess() && this.mtopBusiness.clazz != null && mtopResponseAbnormalSituation.getStreamModeData() == null) {
            handlerMsg.pojo = MtopConvert.mtopResponseToOutputDO(mtopResponseAbnormalSituation, this.mtopBusiness.clazz);
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = jCurrentTimeMillis3;
        }
        this.mtopBusiness.onBgFinishTime = jCurrentTimeMillis;
        MtopStatistics mtopStat = mtopResponseAbnormalSituation.getMtopStat();
        if (mtopStat != null) {
            rbStatData = mtopStat.getRbStatData();
            MtopBusiness mtopBusiness = this.mtopBusiness;
            long j = mtopBusiness.sendStartTime;
            str = seqNo;
            logEnable = logEnable2;
            long j2 = mtopBusiness.reqStartTime;
            str2 = "mtopsdk.MtopStreamListenerImpl";
            rbStatData.beforeReqTime = j - j2;
            rbStatData.mtopReqTime = jCurrentTimeMillis2 - j;
            long j3 = mtopBusiness.onBgFinishTime;
            rbStatData.afterReqTime = j3 - jCurrentTimeMillis2;
            rbStatData.parseTime = jCurrentTimeMillis3 - jCurrentTimeMillis2;
            long j4 = jCurrentTimeMillis - jCurrentTimeMillis3;
            rbStatData.jsonParseTime = j4;
            rbStatData.jsonTime = j4;
            long j5 = j3 - j2;
            rbStatData.rbReqTime = j5;
            rbStatData.totalTime = j5;
            long jCurrentTimeMillis4 = mtopStat.currentTimeMillis();
            mtopStat = mtopStat;
            rbStatData.mtopDispatchTime = jCurrentTimeMillis4 - mtopStat.startCallbackTime;
        } else {
            str = seqNo;
            logEnable = logEnable2;
            str2 = "mtopsdk.MtopStreamListenerImpl";
            rbStatData = null;
        }
        if (this.mtopBusiness.mtopProp.handler != null) {
            if (TBSdkLog.isLogEnable(logEnable)) {
                str3 = str;
                str4 = str2;
                TBSdkLog.m86615i(str4, str3, "onReceive: ON_FINISHED in self-defined handler.");
            } else {
                str3 = str;
                str4 = str2;
            }
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            if (mtopStat != null) {
                FullTraceHelper.recordRspCbStart(mtopStat);
            }
            handlerMsg.mtopBusiness.doStreamFinish(handlerMsg.mtopResponse, handlerMsg.pojo);
            if (mtopStat != null) {
                FullTraceHelper.recordRspCbEnd(mtopStat);
                mtopStat.commitFullTrace();
            }
            if (TBSdkLog.isLogEnable(logEnable)) {
                long length = handlerMsg.mtopResponse.getBytedata() != null ? handlerMsg.mtopResponse.getBytedata().length : 0L;
                StringBuilder sb = new StringBuilder(128);
                sb.append("onReceive: ON_FINISHED in self-defined handler.");
                sb.append("doFinishTime=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis5);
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
        HandlerMgr.instance().obtainMessage(11, handlerMsg).sendToTarget();
    }

    private void commitFullTrace(MtopFinishEvent mtopFinishEvent, String str) {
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
                TBSdkLog.m86612e("mtopsdk.MtopStreamListenerImpl", str, "commitFullTrace error.", th);
            }
        }
    }

    public final MtopResponse abnormalSituation(MtopFinishEvent mtopFinishEvent) {
        String seqNo = this.mtopBusiness.getSeqNo();
        if (this.mtopBusiness.isTaskCanceled()) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m86611e("mtopsdk.MtopStreamListenerImpl", seqNo, "The request of MtopBusiness is canceled.");
            }
            commitFullTrace(mtopFinishEvent, seqNo);
            return null;
        }
        if (this.listener == null) {
            TBSdkLog.m86611e("mtopsdk.MtopStreamListenerImpl", seqNo, "The listener of MtopBusiness is null.");
            return null;
        }
        if (mtopFinishEvent == null) {
            TBSdkLog.m86611e("mtopsdk.MtopStreamListenerImpl", seqNo, "MtopFinishEvent is null.");
            return null;
        }
        return mtopFinishEvent.getMtopResponse();
    }
}
