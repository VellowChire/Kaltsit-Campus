package mtopsdk.framework.filter.after;

import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IAfterFilter;
import mtopsdk.framework.util.FilterUtils;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.util.ErrorConstant;
import mtopsdk.network.AbstractCallImpl;

/* JADX INFO: loaded from: classes8.dex */
public class NetworkErrorAfterFilter implements IAfterFilter {
    private static final String TAG = "mtopsdk.NetworkErrorAfterFilter";

    @Override // mtopsdk.framework.filter.IMtopFilter
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.framework.filter.IAfterFilter
    public String doAfter(MtopContext mtopContext) throws Throwable {
        MtopResponse mtopResponse = mtopContext.mtopResponse;
        if (mtopResponse.getResponseCode() < 0) {
            ApiID apiID = mtopContext.apiId;
            if (apiID != null && apiID.getCall() != null && (mtopContext.apiId.getCall() instanceof AbstractCallImpl) && ((AbstractCallImpl) mtopContext.apiId.getCall()).isNoNetworkError(mtopResponse.getResponseCode())) {
                mtopResponse.setRetCode(ErrorConstant.ERRCODE_NO_NETWORK);
                mtopResponse.setRetMsg("无网络");
            } else if (mtopResponse.getResponseCode() == -9) {
                mtopResponse.setRetCode(ErrorConstant.ERRCODE_SYS_STREAM_BODY_TIMEOUT);
                mtopResponse.setRetMsg(ErrorConstant.ERRMSG_SYS_STREAM_BODY_TIMEOUT);
            } else {
                mtopResponse.setRetCode(ErrorConstant.ERRCODE_NETWORK_ERROR);
                mtopResponse.setRetMsg("网络错误");
            }
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                StringBuilder sb = new StringBuilder(128);
                sb.append("api=");
                sb.append(mtopResponse.getApi());
                sb.append(",v=");
                sb.append(mtopResponse.getV());
                sb.append(",retCode =");
                sb.append(mtopResponse.getRetCode());
                sb.append(",responseCode =");
                sb.append(mtopResponse.getResponseCode());
                sb.append(",responseHeader=");
                sb.append(mtopResponse.getHeaderFields());
                TBSdkLog.m86611e(TAG, mtopContext.seqNo, sb.toString());
            }
            FilterUtils.handleExceptionCallBack(mtopContext);
            return "STOP";
        }
        int responseCode = mtopResponse.getResponseCode();
        if (!SwitchConfig.getInstance().isEnableLongParamOptimize()) {
            return FilterResult.CONTINUE;
        }
        if ((responseCode == 400 || responseCode == 414 || responseCode == 431 || responseCode == 500) && mtopContext.requestTotalLength > 8192) {
            mtopResponse.setRetCode(ErrorConstant.ERRCODE_SYS_PARAM_TOO_LONG);
            mtopResponse.setRetMsg(ErrorConstant.ERRMSG_SYS_PARAM_TOO_LONG);
            FilterUtils.handleExceptionCallBack(mtopContext);
            return "STOP";
        }
        return FilterResult.CONTINUE;
    }
}
