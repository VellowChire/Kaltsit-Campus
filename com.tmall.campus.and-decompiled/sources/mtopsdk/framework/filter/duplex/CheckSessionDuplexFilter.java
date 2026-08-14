package mtopsdk.framework.filter.duplex;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.taobao.tao.remotebusiness.IInteractingListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import com.taobao.tao.remotebusiness.login.LoginContext;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IAfterFilter;
import mtopsdk.framework.filter.IBeforeFilter;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.util.MtopStatistics;

/* JADX INFO: loaded from: classes8.dex */
public class CheckSessionDuplexFilter implements IBeforeFilter, IAfterFilter {
    private static final String TAG = "mtopsdk.CheckSessionDuplexFilter";

    @Override // mtopsdk.framework.filter.IMtopFilter
    @NonNull
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.framework.filter.IBeforeFilter
    public String doBefore(MtopContext mtopContext) {
        String str;
        MtopBuilder mtopBuilder = mtopContext.mtopBuilder;
        if (!(mtopBuilder instanceof MtopBusiness)) {
            return FilterResult.CONTINUE;
        }
        MtopBusiness mtopBusiness = (MtopBusiness) mtopBuilder;
        MtopRequest mtopRequest = mtopContext.mtopRequest;
        Mtop mtop = mtopContext.mtopInstance;
        boolean zIsNeedEcode = mtopRequest.isNeedEcode();
        try {
            str = mtopBusiness.mtopProp.userInfo;
        } catch (Exception e) {
            TBSdkLog.m86612e(TAG, mtopContext.seqNo, " execute CheckSessionBeforeFilter error.", e);
        }
        if (zIsNeedEcode && !RemoteLogin.isSessionValid(mtop, str)) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m86611e(TAG, mtopContext.seqNo, "execute CheckSessionBeforeFilter.isSessionInvalid = false");
            }
            RequestPoolManager.getPool("SESSION").addToRequestPool(mtop, str, mtopBusiness);
            if (mtopBusiness.isShowLoginUI()) {
                MtopListener mtopListener = mtopBusiness.listener;
                if (mtopListener instanceof IInteractingListener) {
                    ((IInteractingListener) mtopListener).onInteract("login");
                }
            }
            RemoteLogin.login(mtop, str, mtopBusiness.isShowLoginUI(), mtopRequest);
            return "STOP";
        }
        if (zIsNeedEcode && StringUtils.isBlank(mtop.getMultiAccountSid(str))) {
            LoginContext loginContext = RemoteLogin.getLoginContext(mtop, str);
            if (loginContext != null && !StringUtils.isBlank(loginContext.sid)) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.m86611e(TAG, mtopContext.seqNo, "session in loginContext is valid but mtopInstance's sid is null");
                }
                mtop.registerMultiAccountSession(str, loginContext.sid, loginContext.userId);
            } else {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.m86611e(TAG, mtopContext.seqNo, "execute CheckSessionBeforeFilter.isSessionInvalid = true,getLoginContext = null");
                }
                RequestPoolManager.getPool("SESSION").addToRequestPool(mtop, str, mtopBusiness);
                if (mtopBusiness.isShowLoginUI()) {
                    MtopListener mtopListener2 = mtopBusiness.listener;
                    if (mtopListener2 instanceof IInteractingListener) {
                        ((IInteractingListener) mtopListener2).onInteract("login");
                    }
                }
                RemoteLogin.login(mtop, str, mtopBusiness.isShowLoginUI(), mtopRequest);
                return "STOP";
            }
        }
        return FilterResult.CONTINUE;
    }

    @Override // mtopsdk.framework.filter.IAfterFilter
    public String doAfter(MtopContext mtopContext) {
        MtopBuilder mtopBuilder = mtopContext.mtopBuilder;
        if (!(mtopBuilder instanceof MtopBusiness)) {
            return FilterResult.CONTINUE;
        }
        MtopBusiness mtopBusiness = (MtopBusiness) mtopBuilder;
        MtopRequest mtopRequest = mtopContext.mtopRequest;
        Mtop mtop = mtopContext.mtopInstance;
        MtopResponse mtopResponse = mtopContext.mtopResponse;
        if (mtop.getMtopConfig().notifySessionResult) {
            String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(mtopResponse.getHeaderFields(), HttpHeaderConstant.X_SESSION_RET);
            if (StringUtils.isNotBlank(singleHeaderFieldByKey)) {
                Bundle bundle = new Bundle();
                bundle.putString(HttpHeaderConstant.X_SESSION_RET, singleHeaderFieldByKey);
                bundle.putString("Date", HeaderHandlerUtil.getSingleHeaderFieldByKey(mtopResponse.getHeaderFields(), "Date"));
                RemoteLogin.setSessionInvalid(mtop, bundle);
            }
        }
        boolean z = mtopResponse.isSessionInvalid() || (SwitchConfig.getInstance().isUnitProtectEnable() && mtopResponse.isUnitProtect());
        if (SwitchConfig.getInstance().removePreLimitOfLogin() ? z : !(!z || !mtopRequest.isNeedEcode())) {
            if (mtopBusiness.getRetryTime() == 0) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.m86611e(TAG, mtopContext.seqNo, "execute CheckSessionAfterFilter.");
                }
                String str = mtopBusiness.mtopProp.userInfo;
                RequestPoolManager.getPool("SESSION").addToRequestPool(mtop, str, mtopBusiness);
                if (mtopBusiness.isShowLoginUI()) {
                    MtopListener mtopListener = mtopBusiness.listener;
                    if (mtopListener instanceof IInteractingListener) {
                        ((IInteractingListener) mtopListener).onInteract("login");
                    }
                }
                RemoteLogin.login(mtop, str, mtopBusiness.isShowLoginUI(), mtopResponse);
                MtopStatistics mtopStatistics = mtopContext.stats;
                if (mtopStatistics != null) {
                    mtopStatistics.isLoginRedo = true;
                    return "STOP";
                }
                return "STOP";
            }
        }
        return FilterResult.CONTINUE;
    }
}
