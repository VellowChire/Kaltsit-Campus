package mtopsdk.framework.util;

import android.os.Handler;
import com.taobao.tao.remotebusiness.MtopBusiness;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.after.ErrorCodeMappingAfterFilter;
import mtopsdk.framework.filter.duplex.PrefetchDuplexFilter;
import mtopsdk.framework.manager.FilterManager;
import mtopsdk.mtop.common.MtopCallback;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.ErrorConstant;
import mtopsdk.mtop.util.FullTraceHelper;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.mtop.util.MtopStatistics;

/* JADX INFO: loaded from: classes8.dex */
public final class FilterUtils {
    public static final ErrorCodeMappingAfterFilter errorCodeMappingAfterFilter = new ErrorCodeMappingAfterFilter();
    public static final PrefetchDuplexFilter prefetchDuplexFilter = new PrefetchDuplexFilter();

    public static void handleExceptionCallBack(final MtopContext mtopContext) throws Throwable {
        final MtopResponse mtopResponse = mtopContext.mtopResponse;
        if (mtopResponse != null) {
            MtopListener mtopListener = mtopContext.mtopListener;
            if ((mtopListener instanceof MtopCallback.MtopFinishListener) || (mtopListener instanceof MtopCallback.MtopStreamListener)) {
                mtopResponse.setMtopStat(mtopContext.stats);
                final MtopFinishEvent mtopFinishEvent = new MtopFinishEvent(mtopResponse);
                mtopFinishEvent.seqNo = mtopContext.seqNo;
                FullTraceHelper.recordRspCbDispatch(mtopContext.stats);
                prefetchDuplexFilter.doAfter(mtopContext);
                errorCodeMappingAfterFilter.doAfter(mtopContext);
                submitCallbackTask(mtopContext.property.handler, new Runnable() { // from class: mtopsdk.framework.util.FilterUtils.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            mtopContext.stats.serverTraceId = HeaderHandlerUtil.getSingleHeaderFieldByKey(mtopResponse.getHeaderFields(), HttpHeaderConstant.SERVER_TRACE_ID);
                            mtopContext.stats.eagleEyeTraceId = HeaderHandlerUtil.getSingleHeaderFieldByKey(mtopResponse.getHeaderFields(), HttpHeaderConstant.EAGLE_TRACE_ID);
                            mtopContext.stats.statusCode = mtopResponse.getResponseCode();
                            mtopContext.stats.retCode = mtopResponse.getRetCode();
                            mtopContext.stats.mappingCode = mtopResponse.getMappingCode();
                            if (mtopResponse.isApiSuccess()) {
                                MtopStatistics mtopStatistics = mtopContext.stats;
                                if (3 == mtopStatistics.cacheHitType) {
                                    mtopStatistics.statusCode = 304;
                                }
                            }
                            MtopContext mtopContext2 = mtopContext;
                            boolean z = !(mtopContext2.mtopBuilder instanceof MtopBusiness);
                            if (z) {
                                FullTraceHelper.recordRspCbStart(mtopContext2.stats);
                            }
                            MtopContext mtopContext3 = mtopContext;
                            MtopListener mtopListener2 = mtopContext3.mtopListener;
                            if (mtopListener2 instanceof MtopCallback.MtopFinishListener) {
                                ((MtopCallback.MtopFinishListener) mtopListener2).onFinished(mtopFinishEvent, mtopContext3.property.reqContext);
                            } else {
                                ((MtopCallback.MtopStreamListener) mtopListener2).onFinish(mtopFinishEvent, mtopContext3.property.reqContext);
                            }
                            mtopContext.stats.onEndAndCommit();
                            if (z) {
                                FullTraceHelper.recordRspCbEnd(mtopContext.stats);
                                mtopContext.stats.commitFullTrace();
                            }
                        } catch (Exception unused) {
                        }
                    }
                }, mtopContext.seqNo.hashCode());
            }
        }
    }

    public static void submitCallbackTask(Handler handler, Runnable runnable, int i) {
        if (handler != null) {
            handler.post(runnable);
        } else {
            MtopSDKThreadPoolExecutorFactory.submitCallbackTask(i, runnable);
        }
    }

    public static void submitStreamCallbackTask(Handler handler, Runnable runnable, int i) {
        if (handler != null) {
            handler.post(runnable);
        } else {
            MtopSDKThreadPoolExecutorFactory.submitStreamCallbackTask(i, runnable);
        }
    }

    public static void parseRetCodeFromHeader(MtopResponse mtopResponse) {
        if (mtopResponse == null) {
            return;
        }
        String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(mtopResponse.getHeaderFields(), HttpHeaderConstant.X_RETCODE);
        mtopResponse.mappingCodeSuffix = HeaderHandlerUtil.getSingleHeaderFieldByKey(mtopResponse.getHeaderFields(), HttpHeaderConstant.X_MAPPING_CODE);
        if (StringUtils.isNotBlank(singleHeaderFieldByKey)) {
            mtopResponse.setRetCode(singleHeaderFieldByKey);
        } else {
            mtopResponse.parseJsonByte();
        }
    }

    public static void checkFilterManager(FilterManager filterManager, MtopContext mtopContext) {
        if (filterManager == null) {
            MtopResponse mtopResponse = new MtopResponse(ErrorConstant.ERRCODE_MTOPSDK_INIT_ERROR, "MTOPSDK初始化失败");
            MtopRequest mtopRequest = mtopContext.mtopRequest;
            if (mtopRequest != null) {
                mtopResponse.setApi(mtopRequest.getApiName());
                mtopResponse.setV(mtopContext.mtopRequest.getVersion());
            }
            mtopContext.mtopResponse = mtopResponse;
            handleExceptionCallBack(mtopContext);
        }
    }
}
