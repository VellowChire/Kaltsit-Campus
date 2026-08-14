package mtopsdk.ssrcore.framework.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.mtop.SsrResponse;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.ssrcore.SsrContext;
import mtopsdk.ssrcore.framework.inter.ISsrAfterFilter;
import mtopsdk.ssrcore.util.SsrErrorConstant;

/* JADX INFO: loaded from: classes8.dex */
public class SsrErrorMappingAfterFilter implements ISsrAfterFilter {
    private static final String TAG = "ssr.SsrErrorMappingAfterFilter";

    @Override // mtopsdk.framework.filter.IMtopFilter
    @NonNull
    public String getName() {
        return TAG;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4  */
    @Override // mtopsdk.ssrcore.framework.inter.ISsrAfterFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String doAfter(SsrContext ssrContext) {
        boolean z;
        SsrResponse ssrResponse = ssrContext.ssrResponse;
        int i = ssrResponse.code;
        String str = ssrResponse.message;
        String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(ssrResponse.headers, HttpHeaderConstant.X_RETCODE);
        if (TextUtils.isEmpty(singleHeaderFieldByKey)) {
            if (i == 200) {
                return FilterResult.CONTINUE;
            }
            singleHeaderFieldByKey = SsrErrorConstant.SSRE_NETWORK_ERROR;
        }
        if (TextUtils.equals(singleHeaderFieldByKey, "SUCCESS")) {
            return FilterResult.CONTINUE;
        }
        if (i == -200) {
            singleHeaderFieldByKey = SsrErrorConstant.SSRE_NO_NETWORK;
            str = "无网络";
        } else if (i == -202) {
            singleHeaderFieldByKey = SsrErrorConstant.SSRE_NETWORK_TIMEOUT;
            str = SsrErrorConstant.MSG_SSRE_NETWORK_TIMEOUT;
        } else {
            z = false;
            if (i == 500) {
                singleHeaderFieldByKey = SsrErrorConstant.SSRE_MTOP_INTERNAL_ERROR;
                str = SsrErrorConstant.MSG_SSRE_MTOP_INTERNAL_ERROR;
            } else if (i == 502) {
                singleHeaderFieldByKey = SsrErrorConstant.SSRE_SERVICE_FAILED;
                str = SsrErrorConstant.MSG_SSRE_SERVICE_FAILED;
            } else if (TextUtils.equals(singleHeaderFieldByKey, SsrErrorConstant.SSRE_URL_BLOCKED)) {
                str = SsrErrorConstant.MSG_SSRE_URL_BLOCKED;
            } else if (TextUtils.equals(singleHeaderFieldByKey, SsrErrorConstant.SSRE_NETWORK_ERROR)) {
            }
            if (TextUtils.isEmpty(str)) {
                str = SsrErrorConstant.MSG_SSRE_NETWORK_ERROR;
            }
            if (i != 200) {
                TBSdkLog.m86611e(TAG, ssrContext.seqNo, "[doAfter].code=" + ssrResponse.code + ", retCode = " + singleHeaderFieldByKey + ", msg = " + str);
            }
            ssrContext.ssrResponse = new SsrResponse.Builder().code(!z ? 417 : ssrResponse.code).headers(ssrResponse.headers).retCode(singleHeaderFieldByKey).message(str).build();
            ssrContext.stats.retType = 1;
            return FilterResult.CONTINUE;
        }
        z = true;
        if (TextUtils.isEmpty(str)) {
        }
        if (i != 200) {
        }
        ssrContext.ssrResponse = new SsrResponse.Builder().code(!z ? 417 : ssrResponse.code).headers(ssrResponse.headers).retCode(singleHeaderFieldByKey).message(str).build();
        ssrContext.stats.retType = 1;
        return FilterResult.CONTINUE;
    }
}
