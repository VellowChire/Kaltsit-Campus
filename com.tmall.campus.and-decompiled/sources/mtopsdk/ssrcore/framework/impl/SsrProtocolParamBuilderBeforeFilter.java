package mtopsdk.ssrcore.framework.impl;

import androidx.annotation.NonNull;
import com.taobao.mtop.SsrResponse;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.ssrcore.SsrContext;
import mtopsdk.ssrcore.framework.inter.ISsrBeforeFilter;
import mtopsdk.ssrcore.framework.inter.ISsrProtocolParamBuilder;
import mtopsdk.ssrcore.util.SsrErrorConstant;
import mtopsdk.ssrcore.util.SsrFilterUtils;

/* JADX INFO: loaded from: classes8.dex */
public class SsrProtocolParamBuilderBeforeFilter implements ISsrBeforeFilter {
    private static final String TAG = "ssr.SsrProtocolParamBuilderBeforeFilter";
    private ISsrProtocolParamBuilder paramBuilder;

    public SsrProtocolParamBuilderBeforeFilter(ISsrProtocolParamBuilder iSsrProtocolParamBuilder) {
        this.paramBuilder = iSsrProtocolParamBuilder;
    }

    @Override // mtopsdk.framework.filter.IMtopFilter
    @NonNull
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.ssrcore.framework.inter.ISsrBeforeFilter
    public String doBefore(SsrContext ssrContext) {
        Map<String, String> mapBuildParams;
        Throwable th;
        SsrResponse ssrResponseBuild = null;
        try {
            mapBuildParams = this.paramBuilder.buildParams(ssrContext);
            if (mapBuildParams != null) {
                try {
                    if (mapBuildParams.get("sign") == null) {
                        ssrResponseBuild = new SsrResponse.Builder().code(417).retCode(SsrErrorConstant.SSRE_SIGN_FAILED).message(SsrErrorConstant.MSG_SSRE_SIGN_FAILED).build();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    TBSdkLog.m86612e(TAG, ssrContext.seqNo, "[deBefore]execute ProtocolParamBuilder buildParams error.", th);
                    ssrResponseBuild = new SsrResponse.Builder().code(417).retCode(SsrErrorConstant.SSRE_SIGN_FAILED).message(SsrErrorConstant.MSG_SSRE_SIGN_FAILED).build();
                }
            } else {
                ssrResponseBuild = new SsrResponse.Builder().code(417).retCode(SsrErrorConstant.SSRE_SIGN_FAILED).message(SsrErrorConstant.MSG_SSRE_SIGN_FAILED).build();
            }
        } catch (Throwable th3) {
            mapBuildParams = null;
            th = th3;
        }
        if (ssrResponseBuild != null) {
            ssrContext.ssrResponse = ssrResponseBuild;
            SsrFilterUtils.handleExceptionCallBack(ssrContext);
            return "STOP";
        }
        ssrContext.protocolParams = mapBuildParams;
        return FilterResult.CONTINUE;
    }
}
