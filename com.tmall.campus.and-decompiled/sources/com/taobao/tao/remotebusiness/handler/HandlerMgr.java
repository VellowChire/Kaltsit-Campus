package com.taobao.tao.remotebusiness.handler;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.taobao.tao.remotebusiness.IRemoteCacheListener;
import com.taobao.tao.remotebusiness.IRemoteListener;
import com.taobao.tao.remotebusiness.IRemoteProcessListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopEvent;
import mtopsdk.mtop.common.MtopHeaderEvent;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.common.MtopProgressEvent;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.FullTraceHelper;
import mtopsdk.mtop.util.MtopStatistics;

/* JADX INFO: loaded from: classes6.dex */
public class HandlerMgr extends Handler {
    public static volatile Handler mHandler;

    public HandlerMgr(Looper looper) {
        super(looper);
    }

    public static Handler instance() {
        if (mHandler == null) {
            synchronized (HandlerMgr.class) {
                try {
                    if (mHandler == null) {
                        mHandler = new HandlerMgr(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return mHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x01e5 -> B:148:0x004f). Please report as a decompilation issue!!! */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) {
        Message message2;
        long length;
        MtopStatistics mtopStat;
        MtopStatistics.RbStatisticData rbStatData;
        long jCurrentTimeMillis;
        MtopStatistics mtopStat2;
        MtopStatistics mtopStat3;
        MtopStatistics.RbStatisticData rbStatData2;
        MtopStatistics mtopStat4;
        MtopStatistics.RbStatisticData rbStatData3;
        long j;
        final HandlerParam handlerParam = (HandlerParam) message.obj;
        String seqNo = "";
        if (handlerParam == null) {
            TBSdkLog.m86611e("mtopsdk.HandlerMgr", "", "HandlerMsg is null.");
            return;
        }
        MtopBusiness mtopBusiness = handlerParam.mtopBusiness;
        if (mtopBusiness != null) {
            seqNo = mtopBusiness.getSeqNo();
            if (handlerParam.mtopBusiness.isTaskCanceled()) {
                TBSdkLog.m86615i("mtopsdk.HandlerMgr", seqNo, "The request of MtopBusiness is cancelled.");
                return;
            }
        }
        Object reqContext = handlerParam.mtopBusiness.getReqContext();
        int i = message.what;
        if (i == 1) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86615i("mtopsdk.HandlerMgr", seqNo, "onReceive: ON_DATA_RECEIVED.");
            }
            try {
                ((IRemoteProcessListener) handlerParam.listener).onDataReceived((MtopProgressEvent) handlerParam.event, reqContext);
            } catch (Throwable th) {
                TBSdkLog.m86612e("mtopsdk.HandlerMgr", seqNo, "listener onDataReceived callback error.", th);
            }
        } else if (i == 2) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86615i("mtopsdk.HandlerMgr", seqNo, "onReceive: ON_HEADER.");
            }
            try {
                ((IRemoteProcessListener) handlerParam.listener).onHeader((MtopHeaderEvent) handlerParam.event, reqContext);
            } catch (Throwable th2) {
                TBSdkLog.m86612e("mtopsdk.HandlerMgr", seqNo, "listener onHeader callback error.", th2);
            }
        } else if (i == 3) {
            TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.InfoEnable;
            if (TBSdkLog.isLogEnable(logEnable)) {
                TBSdkLog.m86615i("mtopsdk.HandlerMgr", seqNo, "onReceive: ON_FINISHED.");
            }
            FullTraceHelper.beginSection("mtop_doFinish", seqNo);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            MtopResponse mtopResponse = handlerParam.mtopResponse;
            if (mtopResponse != null) {
                mtopStat = mtopResponse.getMtopStat();
                if (mtopStat != null) {
                    rbStatData = mtopStat.getRbStatData();
                    rbStatData.toMainThTime = jCurrentTimeMillis2 - handlerParam.mtopBusiness.onBgFinishTime;
                    length = handlerParam.mtopResponse.getBytedata() != null ? handlerParam.mtopResponse.getBytedata().length : 0L;
                    if (handlerParam.mtopBusiness.mtopProp.handler == null) {
                        if (mtopStat != null) {
                            FullTraceHelper.recordRspCbStart(mtopStat);
                            FullTraceHelper.recordRspCbEnd(mtopStat);
                        }
                        handlerParam.mtopBusiness.mtopProp.handler.post(new Runnable() { // from class: com.taobao.tao.remotebusiness.handler.HandlerMgr.1
                            @Override // java.lang.Runnable
                            public void run() {
                                HandlerParam handlerParam2 = handlerParam;
                                handlerParam2.mtopBusiness.doFinish(handlerParam2.mtopResponse, handlerParam2.pojo);
                            }
                        });
                    } else {
                        if (rbStatData != null) {
                            jCurrentTimeMillis = mtopStat.currentTimeMillis();
                            FullTraceHelper.recordRspCbStart(mtopStat);
                        } else {
                            jCurrentTimeMillis = 0;
                        }
                        handlerParam.mtopBusiness.doFinish(handlerParam.mtopResponse, handlerParam.pojo);
                        if (rbStatData != null) {
                            rbStatData.bizCallbackTime = mtopStat.currentTimeMillis() - jCurrentTimeMillis;
                            FullTraceHelper.recordRspCbEnd(mtopStat);
                        }
                    }
                    if (TBSdkLog.isLogEnable(logEnable)) {
                        StringBuilder sb = new StringBuilder(128);
                        sb.append("onReceive: ON_FINISHED. ");
                        sb.append("doFinishTime=");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                        sb.append("; dataSize=");
                        sb.append(length);
                        sb.append("; ");
                        if (rbStatData != null) {
                            sb.append(rbStatData.toString());
                        }
                        TBSdkLog.m86615i("mtopsdk.HandlerMgr", seqNo, sb.toString());
                    }
                    if (mtopStat != null) {
                        mtopStat.commitStatData(true);
                        mtopStat.commitFullTrace();
                    }
                    FullTraceHelper.endSection();
                } else {
                    length = 0;
                }
            } else {
                length = 0;
                mtopStat = null;
            }
            rbStatData = null;
            if (handlerParam.mtopBusiness.mtopProp.handler == null) {
            }
            if (TBSdkLog.isLogEnable(logEnable)) {
            }
            if (mtopStat != null) {
            }
            FullTraceHelper.endSection();
        } else {
            if (i == 4) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86615i("mtopsdk.HandlerMgr", seqNo, "onReceive: ON_CACHED");
                }
                MtopCacheEvent mtopCacheEvent = (MtopCacheEvent) handlerParam.event;
                if (mtopCacheEvent == null) {
                    TBSdkLog.m86611e("mtopsdk.HandlerMgr", seqNo, "HandlerMsg.event is null.");
                    return;
                }
                if (mtopCacheEvent.getMtopResponse() != null && (mtopStat2 = mtopCacheEvent.getMtopResponse().getMtopStat()) != null) {
                    MtopStatistics.RbStatisticData rbStatData4 = mtopStat2.getRbStatData();
                    rbStatData4.toMainThTime = System.currentTimeMillis() - handlerParam.mtopBusiness.onBgFinishTime;
                    if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                        TBSdkLog.m86608d("mtopsdk.HandlerMgr", seqNo, rbStatData4.toString());
                    }
                    mtopStat2.commitStatData(true);
                }
                try {
                    if (handlerParam.listener instanceof IRemoteCacheListener) {
                        TBSdkLog.m86615i("mtopsdk.HandlerMgr", seqNo, "listener onCached callback");
                        ((IRemoteCacheListener) handlerParam.listener).onCached(mtopCacheEvent, handlerParam.pojo, reqContext);
                    } else {
                        TBSdkLog.m86615i("mtopsdk.HandlerMgr", handlerParam.mtopBusiness.getSeqNo(), "listener onCached transfer to onSuccess callback");
                        ((IRemoteListener) handlerParam.listener).onSuccess(handlerParam.mtopBusiness.getRequestType(), handlerParam.mtopResponse, handlerParam.pojo, reqContext);
                    }
                } catch (Throwable th3) {
                    TBSdkLog.m86612e("mtopsdk.HandlerMgr", seqNo, "listener onCached callback error.", th3);
                }
            } else if (i == 10) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86615i("mtopsdk.HandlerMgr", seqNo, "onReceive: ON_STREAM_RECEIVE_DATA.");
                }
                MtopResponse mtopResponse2 = handlerParam.mtopResponse;
                if (mtopResponse2 != null && (mtopStat3 = mtopResponse2.getMtopStat()) != null && (rbStatData2 = mtopStat3.getRbStatData()) != null && rbStatData2.streamFirstResToMainThTime <= 0) {
                    rbStatData2.streamFirstResToMainThTime = System.currentTimeMillis() - handlerParam.mtopBusiness.onStreamFirstResReadyTime;
                }
                MtopBusiness mtopBusiness2 = handlerParam.mtopBusiness;
                Handler handler = mtopBusiness2.mtopProp.handler;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.taobao.tao.remotebusiness.handler.HandlerMgr.2
                        @Override // java.lang.Runnable
                        public void run() {
                            HandlerParam handlerParam2 = handlerParam;
                            handlerParam2.mtopBusiness.doStreamReceiveData(handlerParam2.mtopResponse, handlerParam2.pojo);
                        }
                    });
                } else {
                    mtopBusiness2.doStreamReceiveData(handlerParam.mtopResponse, handlerParam.pojo);
                }
            } else if (i == 11) {
                TBSdkLog.LogEnable logEnable2 = TBSdkLog.LogEnable.InfoEnable;
                if (TBSdkLog.isLogEnable(logEnable2)) {
                    TBSdkLog.m86615i("mtopsdk.HandlerMgr", seqNo, "onReceive: ON_STREAM_FINISHED.");
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                MtopResponse mtopResponse3 = handlerParam.mtopResponse;
                if (mtopResponse3 != null) {
                    mtopStat4 = mtopResponse3.getMtopStat();
                    if (mtopStat4 != null) {
                        rbStatData3 = mtopStat4.getRbStatData();
                        rbStatData3.toMainThTime = jCurrentTimeMillis3 - handlerParam.mtopBusiness.onBgFinishTime;
                        long length2 = handlerParam.mtopResponse.getBytedata() != null ? handlerParam.mtopResponse.getBytedata().length : 0L;
                        if (handlerParam.mtopBusiness.mtopProp.handler != null) {
                            if (mtopStat4 != null) {
                                FullTraceHelper.recordRspCbStart(mtopStat4);
                                FullTraceHelper.recordRspCbEnd(mtopStat4);
                            }
                            handlerParam.mtopBusiness.mtopProp.handler.post(new Runnable() { // from class: com.taobao.tao.remotebusiness.handler.HandlerMgr.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    HandlerParam handlerParam2 = handlerParam;
                                    handlerParam2.mtopBusiness.doStreamFinish(handlerParam2.mtopResponse, handlerParam2.pojo);
                                }
                            });
                        } else {
                            if (mtopStat4 != null) {
                                long jCurrentTimeMillis4 = mtopStat4.currentTimeMillis();
                                FullTraceHelper.recordRspCbStart(mtopStat4);
                                j = jCurrentTimeMillis4;
                            } else {
                                j = 0;
                            }
                            handlerParam.mtopBusiness.doStreamFinish(handlerParam.mtopResponse, handlerParam.pojo);
                            if (rbStatData3 != null) {
                                rbStatData3.bizCallbackTime = mtopStat4.currentTimeMillis() - j;
                                FullTraceHelper.recordRspCbEnd(mtopStat4);
                            }
                        }
                        if (TBSdkLog.isLogEnable(logEnable2)) {
                            StringBuilder sb2 = new StringBuilder(128);
                            sb2.append("onReceive: ON_STREAM_FINISHED. ");
                            sb2.append("doFinishTime=");
                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis3);
                            sb2.append("; dataSize=");
                            sb2.append(length2);
                            sb2.append("; ");
                            if (rbStatData3 != null) {
                                sb2.append(rbStatData3.toString());
                            }
                            TBSdkLog.m86615i("mtopsdk.HandlerMgr", seqNo, sb2.toString());
                        }
                        if (mtopStat4 != null) {
                            mtopStat4.commitStatData(true);
                            mtopStat4.commitFullTrace();
                        }
                    }
                    if (handlerParam.mtopBusiness.mtopProp.handler != null) {
                    }
                    if (TBSdkLog.isLogEnable(logEnable2)) {
                    }
                    if (mtopStat4 != null) {
                    }
                } else {
                    mtopStat4 = null;
                }
                rbStatData3 = null;
                if (handlerParam.mtopBusiness.mtopProp.handler != null) {
                }
                if (TBSdkLog.isLogEnable(logEnable2)) {
                }
                if (mtopStat4 != null) {
                }
            }
            message2 = message;
            message2.obj = null;
        }
        message2 = message;
        message2.obj = null;
    }

    public static HandlerParam getHandlerMsg(MtopListener mtopListener, MtopEvent mtopEvent, MtopBusiness mtopBusiness) {
        return new HandlerParam(mtopListener, mtopEvent, mtopBusiness);
    }
}
