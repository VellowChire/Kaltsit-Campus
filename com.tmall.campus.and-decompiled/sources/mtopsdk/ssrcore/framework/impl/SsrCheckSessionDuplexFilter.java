package mtopsdk.ssrcore.framework.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.mtop.SsrResponse;
import com.taobao.tao.remotebusiness.login.LoginContext;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.ErrorConstant;
import mtopsdk.ssrcore.SsrContext;
import mtopsdk.ssrcore.framework.inter.ISsrAfterFilter;
import mtopsdk.ssrcore.framework.inter.ISsrBeforeFilter;
import mtopsdk.ssrcore.requestpool.SsrRequestPoolManager;
import mtopsdk.ssrcore.util.SsrErrorConstant;
import mtopsdk.ssrcore.util.SsrFilterUtils;
import mtopsdk.ssrcore.util.SsrLoginOption;

/* JADX INFO: loaded from: classes8.dex */
public class SsrCheckSessionDuplexFilter implements ISsrBeforeFilter, ISsrAfterFilter {
    private static final String TAG = "ssr.SsrCheckSessionDuplexFilter";

    @Override // mtopsdk.framework.filter.IMtopFilter
    @NonNull
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.ssrcore.framework.inter.ISsrBeforeFilter
    public String doBefore(SsrContext ssrContext) {
        LoginContext loginContext;
        try {
            if (!TextUtils.equals(ssrContext.business.getLoginOption(), "none")) {
                Mtop mtop = ssrContext.mtopInstance;
                String str = ssrContext.business.mtopProp.userInfo;
                if (StringUtils.isBlank(mtop.getMultiAccountSid(str)) && (loginContext = RemoteLogin.getLoginContext(mtop, str)) != null && !StringUtils.isBlank(loginContext.sid)) {
                    mtop.registerMultiAccountSession(str, loginContext.sid, loginContext.userId);
                    return FilterResult.CONTINUE;
                }
                return FilterResult.CONTINUE;
            }
            return FilterResult.CONTINUE;
        } catch (Throwable unused) {
            return FilterResult.CONTINUE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    @Override // mtopsdk.ssrcore.framework.inter.ISsrAfterFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String doAfter(SsrContext ssrContext) {
        byte b;
        SsrResponse ssrResponse = ssrContext.ssrResponse;
        String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(ssrResponse.headers, HttpHeaderConstant.X_RETCODE);
        String singleHeaderFieldByKey2 = HeaderHandlerUtil.getSingleHeaderFieldByKey(ssrResponse.headers, SsrErrorConstant.X_SEC_REASON);
        if (ErrorConstant.isSessionInvalid(singleHeaderFieldByKey) || ErrorConstant.isSessionInvalid(singleHeaderFieldByKey2)) {
            if (ssrContext.business.getRetryTime() == 0) {
                String loginOption = ssrContext.business.getLoginOption();
                int iHashCode = loginOption.hashCode();
                if (iHashCode != -902327211) {
                    if (iHashCode != 3387192) {
                        b = (iHashCode == 970409740 && loginOption.equals(SsrLoginOption.SILENT_UI)) ? (byte) 2 : (byte) -1;
                    } else if (loginOption.equals("none")) {
                        b = 1;
                    }
                } else if (loginOption.equals("silent")) {
                    b = 0;
                }
                if (b == 0) {
                    SsrRequestPoolManager.getPool().addRequestPool(ssrContext.mtopInstance, ssrContext.business);
                    RemoteLogin.login(ssrContext.mtopInstance, null, false, null);
                    return "STOP";
                }
                if (b != 1) {
                    SsrRequestPoolManager.getPool().addRequestPool(ssrContext.mtopInstance, ssrContext.business);
                    RemoteLogin.login(ssrContext.mtopInstance, null, true, null);
                    return "STOP";
                }
                return FilterResult.CONTINUE;
            }
            ssrContext.ssrResponse = new SsrResponse.Builder().code(ssrResponse.code).headers(ssrResponse.headers).retCode(SsrErrorConstant.SSRE_SESSION_EXPIRED).message(SsrErrorConstant.MSG_SSRE_SESSION_EXPIRED).build();
            SsrFilterUtils.handleExceptionCallBack(ssrContext);
            return "STOP";
        }
        return FilterResult.CONTINUE;
    }
}
