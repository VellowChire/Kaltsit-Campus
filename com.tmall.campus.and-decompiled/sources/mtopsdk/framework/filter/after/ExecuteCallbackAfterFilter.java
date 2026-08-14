package mtopsdk.framework.filter.after;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IAfterFilter;
import mtopsdk.mtop.common.MtopCallback;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.stat.IMtopMonitor;
import mtopsdk.mtop.stat.MtopMonitor;
import mtopsdk.mtop.util.FullTraceHelper;
import mtopsdk.mtop.util.MtopStatistics;

/* JADX INFO: loaded from: classes8.dex */
public class ExecuteCallbackAfterFilter implements IAfterFilter {
    private static final String TAG = "mtopsdk.ExecuteCallbackAfterFilter";

    @Override // mtopsdk.framework.filter.IMtopFilter
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.framework.filter.IAfterFilter
    public String doAfter(MtopContext mtopContext) {
        MtopStatistics mtopStatistics = mtopContext.stats;
        MtopResponse mtopResponse = mtopContext.mtopResponse;
        FullTraceHelper.recordRspCbDispatch(mtopStatistics);
        String str = mtopContext.seqNo;
        MtopFinishEvent mtopFinishEvent = new MtopFinishEvent(mtopResponse);
        mtopFinishEvent.seqNo = str;
        mtopStatistics.serverTraceId = HeaderHandlerUtil.getSingleHeaderFieldByKey(mtopResponse.getHeaderFields(), HttpHeaderConstant.SERVER_TRACE_ID);
        mtopStatistics.eagleEyeTraceId = HeaderHandlerUtil.getSingleHeaderFieldByKey(mtopResponse.getHeaderFields(), HttpHeaderConstant.EAGLE_TRACE_ID);
        mtopStatistics.parseServerStat(mtopResponse.getHeaderFields());
        mtopStatistics.retCode = mtopResponse.getRetCode();
        mtopStatistics.statusCode = mtopResponse.getResponseCode();
        mtopStatistics.mappingCode = mtopResponse.getMappingCode();
        MtopListener mtopListener = mtopContext.mtopListener;
        try {
            boolean z = false;
            if (mtopContext.mtopBuilder instanceof MtopBusiness) {
                Handler handler = mtopContext.property.handler;
                if (handler != null) {
                    mtopStatistics.isMain = handler.getLooper().equals(Looper.getMainLooper());
                }
            } else {
                mtopStatistics.isMain = false;
                z = true;
            }
            mtopStatistics.onEndAndCommit();
            if (z) {
                FullTraceHelper.recordRspCbStart(mtopStatistics);
            }
            if (mtopListener instanceof MtopCallback.MtopFinishListener) {
                ((MtopCallback.MtopFinishListener) mtopListener).onFinished(mtopFinishEvent, mtopContext.property.reqContext);
            } else if (mtopListener instanceof MtopCallback.MtopStreamListener) {
                ((MtopCallback.MtopStreamListener) mtopListener).onFinish(mtopFinishEvent, mtopContext.property.reqContext);
            }
            if (MtopMonitor.getInstance() != null) {
                HashMap<String, String> map = new HashMap<>();
                map.put(IMtopMonitor.DATA_RESPONSE, mtopContext.mtopResponse.getResponseLog());
                map.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                MtopMonitor.getInstance().onCommit(IMtopMonitor.MtopMonitorType.TYPE_RESPONSE, map);
            }
            if (MtopMonitor.getHeaderMonitor() != null) {
                String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(mtopContext.mtopResponse.getHeaderFields(), HttpHeaderConstant.X_AB);
                if (!TextUtils.isEmpty(singleHeaderFieldByKey)) {
                    HashMap<String, String> map2 = new HashMap<>();
                    map2.put(HttpHeaderConstant.X_AB, singleHeaderFieldByKey);
                    map2.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                    MtopMonitor.getHeaderMonitor().onCommit(IMtopMonitor.MtopMonitorType.TYPE_RESPONSE, map2);
                }
            }
            if (SwitchConfig.getInstance().getEnableResponseHeader() && MtopMonitor.getResponseHeaderMonitors() != null) {
                for (Map.Entry<String, IMtopMonitor> entry : MtopMonitor.getResponseHeaderMonitors().entrySet()) {
                    String singleHeaderFieldByKey2 = HeaderHandlerUtil.getSingleHeaderFieldByKey(mtopContext.mtopResponse.getHeaderFields(), entry.getKey());
                    if (StringUtils.isNotBlank(singleHeaderFieldByKey2)) {
                        HashMap<String, String> map3 = new HashMap<>();
                        map3.put(entry.getKey(), singleHeaderFieldByKey2);
                        map3.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                        entry.getValue().onCommit(IMtopMonitor.MtopMonitorType.TYPE_RESPONSE, map3);
                    }
                }
            }
            if (z) {
                FullTraceHelper.recordRspCbEnd(mtopStatistics);
                mtopStatistics.commitFullTrace();
                return FilterResult.CONTINUE;
            }
            return FilterResult.CONTINUE;
        } catch (Throwable th) {
            TBSdkLog.m86612e(TAG, str, "call MtopFinishListener error,apiKey=" + mtopContext.mtopRequest.getKey(), th);
            return FilterResult.CONTINUE;
        }
    }
}
