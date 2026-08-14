package mtopsdk.ssrcore.util;

import android.os.Handler;
import android.text.TextUtils;
import com.taobao.mtop.IssrRequestCallback;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.manager.IFilterManager;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.ssrcore.MtopSsrStatistics;
import mtopsdk.ssrcore.SsrContext;
import mtopsdk.ssrcore.SsrFullTraceHelper;
import mtopsdk.ssrcore.callback.SsrCallbackImpl;
import mtopsdk.ssrcore.callback.SsrFinishEvent;
import mtopsdk.ssrcore.handler.SsrHandlerMgr;

/* JADX INFO: loaded from: classes8.dex */
public class SsrFilterUtils {
    public static final int MAX_REDIRECT_TIMES = 10;
    private static final String TAG = "ssr.SsrFilterUtils";

    public static boolean checkRedirect(int i, int i2) {
        return i2 >= 300 && i2 < 400 && i2 != 304 && i < 10;
    }

    public static void handleExceptionCallBack(final SsrContext ssrContext) {
        try {
            final SsrResponse ssrResponse = ssrContext.ssrResponse;
            if (ssrResponse == null || !(ssrContext.listener instanceof SsrCallbackImpl)) {
                return;
            }
            final SsrFinishEvent ssrFinishEvent = new SsrFinishEvent(ssrResponse);
            ssrFinishEvent.statistics = ssrContext.stats;
            submitSsrCallbackTask(ssrContext.property.handler, new Runnable() { // from class: mtopsdk.ssrcore.util.SsrFilterUtils.1
                @Override // java.lang.Runnable
                public void run() {
                    SsrContext ssrContext2 = ssrContext;
                    ssrContext2.stats.serverTraceId = HeaderHandlerUtil.getSingleHeaderFieldByKey(ssrContext2.ssrResponse.headers, HttpHeaderConstant.SERVER_TRACE_ID);
                    SsrContext ssrContext3 = ssrContext;
                    ssrContext3.stats.eagleEyeTraceId = HeaderHandlerUtil.getSingleHeaderFieldByKey(ssrContext3.ssrResponse.headers, HttpHeaderConstant.EAGLE_TRACE_ID);
                    MtopSsrStatistics mtopSsrStatistics = ssrContext.stats;
                    SsrResponse ssrResponse2 = ssrResponse;
                    mtopSsrStatistics.statusCode = ssrResponse2.code;
                    if (TextUtils.isEmpty(ssrResponse2.retCode)) {
                        String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(ssrResponse.headers, SsrErrorConstant.X_SEC_REASON);
                        if (!TextUtils.isEmpty(singleHeaderFieldByKey)) {
                            ssrContext.stats.retCode = singleHeaderFieldByKey;
                        }
                    } else {
                        ssrContext.stats.retCode = ssrResponse.retCode;
                    }
                    SsrFullTraceHelper.recordRspCbDispatch(ssrContext.stats);
                    SsrContext ssrContext4 = ssrContext;
                    ssrContext4.stats.retType = 1;
                    ((SsrCallbackImpl) ssrContext4.listener).onFinish(ssrFinishEvent);
                    TBSdkLog.m86611e(SsrFilterUtils.TAG, ssrContext.seqNo, "[handleExceptionCallBack].code=" + ssrResponse.code + ", retCode = " + ssrResponse.retCode + ", msg = " + ssrResponse.message);
                    ssrContext.stats.onEndAndCommit();
                }
            }, ssrContext.seqNo.hashCode());
        } catch (Throwable th) {
            TBSdkLog.m86612e(TAG, ssrContext.seqNo, "[handleExceptionCallBack]", th);
        }
    }

    public static void submitSsrCallbackTask(Handler handler, Runnable runnable, int i) {
        if (handler != null) {
            handler.post(runnable);
        } else {
            MtopSDKThreadPoolExecutorFactory.submitSsrCallbackTask(i, runnable);
        }
    }

    public static void checkFilterManager(IFilterManager iFilterManager, SsrContext ssrContext) {
        if (iFilterManager == null) {
            ssrContext.ssrResponse = new SsrResponse.Builder().code(417).retCode(SsrErrorConstant.SSRE_MTOPSDK_INIT_ERROR).message("MTOPSDK初始化失败").build();
            handleExceptionCallBack(ssrContext);
        }
    }

    public static void commitTask(final SsrRequest ssrRequest, final IssrRequestCallback issrRequestCallback, Handler handler, final SsrResponse ssrResponse) {
        Runnable runnable = new Runnable() { // from class: mtopsdk.ssrcore.util.SsrFilterUtils.2
            @Override // java.lang.Runnable
            public void run() {
                IssrRequestCallback issrRequestCallback2 = issrRequestCallback;
                if (issrRequestCallback2 != null) {
                    issrRequestCallback2.onError(ssrRequest, ssrResponse);
                }
            }
        };
        if (handler != null) {
            handler.post(runnable);
        } else {
            SsrHandlerMgr.instance().post(runnable);
        }
    }
}
