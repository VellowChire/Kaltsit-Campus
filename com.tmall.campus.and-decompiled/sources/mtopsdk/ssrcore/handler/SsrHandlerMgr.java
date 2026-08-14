package mtopsdk.ssrcore.handler;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.taobao.mtop.SsrRequest;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopEvent;
import mtopsdk.ssrcore.MtopSsrStatistics;
import mtopsdk.ssrcore.SsrBusiness;
import mtopsdk.ssrcore.SsrFullTraceHelper;
import mtopsdk.ssrcore.callback.SsrFinishEvent;

/* JADX INFO: loaded from: classes8.dex */
public class SsrHandlerMgr extends Handler {
    public static final int ON_FINISHED = 2;
    public static final int ON_RECEIVE_DATA = 1;
    public static final int ON_RESPONSE = 0;
    private static final String TAG = "ssr.SsrHandlerMgr";
    private static volatile Handler mHandler;

    private SsrHandlerMgr(Looper looper) {
        super(looper);
    }

    public static Handler instance() {
        if (mHandler == null) {
            synchronized (SsrHandlerMgr.class) {
                try {
                    if (mHandler == null) {
                        mHandler = new SsrHandlerMgr(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return mHandler;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        MtopSsrStatistics mtopSsrStatistics;
        MtopSsrStatistics.RbStatisticData rbStatData;
        long jCurrentTimeMillis;
        SsrBusiness ssrBusiness;
        SsrBusiness ssrBusiness2;
        SsrHandlerParam ssrHandlerParam = (SsrHandlerParam) message.obj;
        String seqNo = "";
        if (ssrHandlerParam == null) {
            TBSdkLog.m86611e(TAG, "", "SsrHandlerMgr is null");
            return;
        }
        SsrBusiness ssrBusiness3 = ssrHandlerParam.ssrBusiness;
        if (ssrBusiness3 != null) {
            seqNo = ssrBusiness3.getSeqNo();
            if (ssrHandlerParam.ssrBusiness.isTaskCanceled()) {
                TBSdkLog.m86615i(TAG, seqNo, "The request of SsrBusiness is cancelled.");
                return;
            }
        }
        int i = message.what;
        if (i == 0 && (ssrBusiness2 = ssrHandlerParam.ssrBusiness) != null) {
            ssrBusiness2.doResponse(ssrHandlerParam.request, ssrHandlerParam.code, ssrHandlerParam.headers);
            message.obj = null;
            return;
        }
        if (i == 1 && (ssrBusiness = ssrHandlerParam.ssrBusiness) != null) {
            ssrBusiness.doReceiveData(ssrHandlerParam.request, ssrHandlerParam.data);
            message.obj = null;
            return;
        }
        if (i == 2) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86615i(TAG, seqNo, "onReceive: ON_FINISHED.");
            }
            MtopEvent mtopEvent = ssrHandlerParam.event;
            if (mtopEvent instanceof SsrFinishEvent) {
                mtopSsrStatistics = ((SsrFinishEvent) mtopEvent).statistics;
                rbStatData = mtopSsrStatistics != null ? mtopSsrStatistics.getRbStatData() : null;
            } else {
                mtopSsrStatistics = null;
                rbStatData = null;
            }
            if (rbStatData != null) {
                jCurrentTimeMillis = mtopSsrStatistics.currentTimeMillis();
                SsrFullTraceHelper.recordRspCbStart(mtopSsrStatistics);
            } else {
                jCurrentTimeMillis = 0;
            }
            ssrHandlerParam.ssrBusiness.doFinish(ssrHandlerParam.ssrResponse);
            if (rbStatData != null) {
                rbStatData.bizCallbackTime = mtopSsrStatistics.currentTimeMillis() - jCurrentTimeMillis;
                SsrFullTraceHelper.recordRspCbEnd(mtopSsrStatistics);
            }
            if (mtopSsrStatistics != null) {
                mtopSsrStatistics.commitStatData(true);
                mtopSsrStatistics.commitFullTrace();
            }
        }
        message.obj = null;
    }

    public static SsrHandlerParam getHandlerMsg(MtopEvent mtopEvent, SsrBusiness ssrBusiness) {
        return new SsrHandlerParam(mtopEvent, ssrBusiness);
    }

    public static SsrHandlerParam getHandlerMsg(SsrBusiness ssrBusiness, SsrRequest ssrRequest, int i, Map<String, List<String>> map) {
        return new SsrHandlerParam(ssrBusiness, ssrRequest, i, map);
    }

    public static SsrHandlerParam getHandlerMsg(SsrBusiness ssrBusiness, SsrRequest ssrRequest, byte[] bArr) {
        return new SsrHandlerParam(ssrBusiness, ssrRequest, bArr);
    }
}
