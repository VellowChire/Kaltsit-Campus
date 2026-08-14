package mtopsdk.framework.filter.duplex;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.middletier.p036fc.FCAction;
import com.alibaba.wireless.security.open.middletier.p036fc.IFCActionCallback;
import com.alibaba.wireless.security.open.middletier.p036fc.IFCComponent;
import com.taobao.tao.remotebusiness.IInteractingListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.RequestPool;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IAfterFilter;
import mtopsdk.framework.filter.IBeforeFilter;
import mtopsdk.framework.filter.after.AntiAttackAfterFilter;
import mtopsdk.framework.util.FilterUtils;
import mtopsdk.mtop.antiattack.ApiLockHelper;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.global.SDKUtils;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.util.ErrorConstant;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.security.util.SignConstants;

/* JADX INFO: loaded from: classes8.dex */
public class FCDuplexFilter implements IBeforeFilter, IAfterFilter {
    private static final String TAG = "mtopsdk.FCDuplexFilter";
    private FlowLimitDuplexFilter flowLimitDuplexFilter = new FlowLimitDuplexFilter();
    private AntiAttackAfterFilter antiAttackAfterFilter = new AntiAttackAfterFilter();

    @Override // mtopsdk.framework.filter.IAfterFilter
    public String doAfter(final MtopContext mtopContext) {
        if ((SwitchConfig.getInstance().getUseSecurityAdapter() & 2) != 2) {
            mtopContext.stats.oldFCType = 1;
            return doOldFCAndAntiFilter(mtopContext);
        }
        final MtopResponse mtopResponse = mtopContext.mtopResponse;
        int responseCode = mtopResponse.getResponseCode();
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, " [doAfter]response code " + responseCode);
        }
        MtopStatistics mtopStatistics = mtopContext.stats;
        if (mtopStatistics.isSignDegraded) {
            if (mtopContext.cookieDisable) {
                TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[doAfter]skip fc filter, code=" + responseCode);
                return FilterResult.CONTINUE;
            }
            if (!mtopStatistics.isSignDegradedRetry && responseCode != 419 && responseCode != 420) {
                return FilterResult.CONTINUE;
            }
        }
        Map<String, List<String>> headerFields = mtopResponse.getHeaderFields();
        String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(headerFields, SignConstants.BX_USE_SG);
        if (StringUtils.isNotBlank(singleHeaderFieldByKey) && !Boolean.parseBoolean(singleHeaderFieldByKey)) {
            mtopContext.stats.oldFCType = 2;
            return doOldFCAndAntiFilter(mtopContext);
        }
        if (!(mtopContext.mtopBuilder instanceof MtopBusiness)) {
            mtopContext.stats.oldFCType = 3;
            return doOldFCAndAntiFilter(mtopContext);
        }
        if (headerFields != null) {
            try {
                HashMap map = new HashMap(headerFields);
                map.put(SignConstants.MIDDLE_PARAM_REQUEST_ID, Arrays.asList(mtopContext.mtopBuilder.requestId));
                IFCComponent iFCComponent = (IFCComponent) SecurityGuardManager.getInstance(mtopContext.mtopInstance.getMtopConfig().context).getInterface(IFCComponent.class);
                MtopStatistics mtopStatistics2 = mtopContext.stats;
                mtopStatistics2.fcProcessCheckStartTime = mtopStatistics2.currentTimeMillis();
                if (iFCComponent != null) {
                    IFCComponent.ResponseHeaderType responseHeaderType = IFCComponent.ResponseHeaderType.KVL;
                    if (iFCComponent.needFCProcessOrNot(responseCode, map, responseHeaderType)) {
                        MtopStatistics mtopStatistics3 = mtopContext.stats;
                        mtopStatistics3.fcProcessCheckEndTime = mtopStatistics3.currentTimeMillis();
                        final MtopBuilder mtopBuilder = mtopContext.mtopBuilder;
                        final Mtop mtop = mtopContext.mtopInstance;
                        RequestPoolManager.getPool("ANTI").addToRequestPool(mtop, "", (MtopBusiness) mtopBuilder);
                        IFCActionCallback iFCActionCallback = new IFCActionCallback() { // from class: mtopsdk.framework.filter.duplex.FCDuplexFilter.1
                            @Override // com.alibaba.wireless.security.open.middletier.p036fc.IFCActionCallback
                            public void onPreAction(long j, boolean z) {
                                mtopContext.stats.bxSessionId = String.valueOf(j);
                                mtopContext.stats.bxUI = z;
                            }

                            @Override // com.alibaba.wireless.security.open.middletier.p036fc.IFCActionCallback
                            public void onAction(final long j, final FCAction.FCMainAction fCMainAction, final long j2, final HashMap map2) {
                                String str = mtopContext.seqNo;
                                MtopSDKThreadPoolExecutorFactory.submitCallbackTask(str != null ? str.hashCode() : hashCode(), new Runnable() { // from class: mtopsdk.framework.filter.duplex.FCDuplexFilter.1.1
                                    @Override // java.lang.Runnable
                                    public void run() throws Throwable {
                                        TBSdkLog.m86610e(FCDuplexFilter.TAG, " [IFCActionCallback] onAction: " + ("--->###sessionId = " + j + ", MainAction = " + fCMainAction + ", subAction = " + j2 + ", extraInfo = " + map2.toString() + "### ") + mtopContext.seqNo);
                                        MtopStatistics mtopStatistics4 = mtopContext.stats;
                                        mtopStatistics4.fcProcessCallbackTime = mtopStatistics4.currentTimeMillis();
                                        mtopContext.stats.bxMainAction = fCMainAction.ordinal();
                                        MtopStatistics mtopStatistics5 = mtopContext.stats;
                                        long j3 = j2;
                                        mtopStatistics5.bxSubAction = j3;
                                        FCAction.FCMainAction fCMainAction2 = fCMainAction;
                                        if (fCMainAction2 == FCAction.FCMainAction.RETRY) {
                                            mtopStatistics5.bxRetry = 1;
                                            String str2 = (String) map2.get(SignConstants.BX_RESEND);
                                            if (StringUtils.isNotBlank(str2)) {
                                                HashMap map3 = new HashMap();
                                                try {
                                                    map3.put(SignConstants.BX_RESEND, URLEncoder.encode(str2, SymbolExpUtil.CHARSET_UTF8));
                                                    mtopBuilder.headers(map3);
                                                } catch (UnsupportedEncodingException unused) {
                                                    TBSdkLog.m86610e(FCDuplexFilter.TAG, "[IFCActionCallback]urlEncode x-bx-resend=" + str2 + "error");
                                                }
                                            }
                                            if ((j2 & FCAction.FCSubAction.LOGIN.getValue()) <= 0) {
                                                if ((j2 & FCAction.FCSubAction.WUA.getValue()) > 0) {
                                                    mtopContext.property.wuaRetry = true;
                                                    RequestPool pool = RequestPoolManager.getPool("ANTI");
                                                    C254591 c254591 = C254591.this;
                                                    pool.retryRequest(mtop, "", (MtopBusiness) mtopBuilder);
                                                    return;
                                                }
                                                RequestPool pool2 = RequestPoolManager.getPool("ANTI");
                                                C254591 c2545912 = C254591.this;
                                                pool2.retryRequest(mtop, "", (MtopBusiness) mtopBuilder);
                                                return;
                                            }
                                            RequestPool pool3 = RequestPoolManager.getPool("ANTI");
                                            C254591 c2545913 = C254591.this;
                                            pool3.removeRequest(mtop, "", (MtopBusiness) mtopBuilder);
                                            String str3 = mtopBuilder.mtopProp.userInfo;
                                            RequestPool pool4 = RequestPoolManager.getPool("SESSION");
                                            C254591 c2545914 = C254591.this;
                                            pool4.addToRequestPool(mtop, str3, (MtopBusiness) mtopBuilder);
                                            MtopBuilder mtopBuilder2 = mtopBuilder;
                                            if (mtopBuilder2 instanceof MtopBusiness) {
                                                MtopListener mtopListener = ((MtopBusiness) mtopBuilder2).listener;
                                                if (mtopListener instanceof IInteractingListener) {
                                                    ((IInteractingListener) mtopListener).onInteract("login");
                                                }
                                            }
                                            C254591 c2545915 = C254591.this;
                                            RemoteLogin.login(mtop, str3, true, mtopBuilder);
                                            return;
                                        }
                                        if (fCMainAction2 != FCAction.FCMainAction.FAIL) {
                                            RequestPool pool5 = RequestPoolManager.getPool("ANTI");
                                            C254591 c2545916 = C254591.this;
                                            pool5.removeRequest(mtop, "", (MtopBusiness) mtopBuilder);
                                            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.WarnEnable)) {
                                                TBSdkLog.m86618w(FCDuplexFilter.TAG, mtopContext.seqNo, "[IFCActionCallback][SUCCESS/CANCEL/TIMEOUT] execute FCDuplexFilter apiKey=" + mtopContext.mtopRequest.getKey());
                                            }
                                            mtopContext.mtopResponse.setRetCode(ErrorConstant.ERRCODE_API_41X_ANTI_ATTACK);
                                            mtopContext.mtopResponse.setRetMsg(ErrorConstant.ERRMSG_API_41X_ANTI_ATTACK);
                                            FilterUtils.handleExceptionCallBack(mtopContext);
                                            return;
                                        }
                                        if ((j3 & FCAction.FCSubAction.LOGIN.getValue()) > 0) {
                                            MtopBuilder mtopBuilder3 = mtopBuilder;
                                            String str4 = mtopBuilder3.mtopProp.userInfo;
                                            if (mtopBuilder3 instanceof MtopBusiness) {
                                                MtopListener mtopListener2 = ((MtopBusiness) mtopBuilder3).listener;
                                                if (mtopListener2 instanceof IInteractingListener) {
                                                    ((IInteractingListener) mtopListener2).onInteract("login");
                                                }
                                            }
                                            C254591 c2545917 = C254591.this;
                                            RemoteLogin.login(mtop, str4, true, mtopBuilder);
                                            RequestPool pool6 = RequestPoolManager.getPool("ANTI");
                                            C254591 c2545918 = C254591.this;
                                            pool6.removeRequest(mtop, "", (MtopBusiness) mtopBuilder);
                                            mtopResponse.setRetCode(ErrorConstant.ERRCODE_API_41X_ANTI_ATTACK);
                                            mtopResponse.setRetMsg(ErrorConstant.ERRMSG_API_41X_ANTI_ATTACK);
                                            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.WarnEnable)) {
                                                TBSdkLog.m86618w(FCDuplexFilter.TAG, mtopContext.seqNo, "[IFCActionCallback] execute FCDuplexFilter apiKey=" + mtopContext.mtopRequest.getKey());
                                            }
                                            FilterUtils.handleExceptionCallBack(mtopContext);
                                            return;
                                        }
                                        if ((j2 & FCAction.FCSubAction.FL.getValue()) > 0) {
                                            RequestPool pool7 = RequestPoolManager.getPool("ANTI");
                                            C254591 c2545919 = C254591.this;
                                            pool7.removeRequest(mtop, "", (MtopBusiness) mtopBuilder);
                                            String key = mtopContext.mtopRequest.getKey();
                                            Object obj = map2.get("bx-sleep");
                                            if (obj != null) {
                                                long jLongValue = ((Long) obj).longValue();
                                                if (jLongValue > 0) {
                                                    ApiLockHelper.lock(key, SDKUtils.getCorrectionTime(), jLongValue);
                                                }
                                                mtopContext.stats.bxSleep = jLongValue;
                                            }
                                            FilterUtils.parseRetCodeFromHeader(mtopResponse);
                                            if (StringUtils.isBlank(mtopResponse.getRetCode())) {
                                                mtopContext.mtopResponse.setRetCode(ErrorConstant.ERRCODE_API_FLOW_LIMIT_LOCKED);
                                                mtopContext.mtopResponse.setRetMsg(ErrorConstant.ERRMSG_API_FLOW_LIMIT_LOCKED);
                                            }
                                            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.WarnEnable)) {
                                                TBSdkLog.m86618w(FCDuplexFilter.TAG, mtopContext.seqNo, "[IFCActionCallback] doAfter execute FlowLimitDuplexFilter apiKey=" + key + " ,retCode=" + mtopResponse.getRetCode());
                                            }
                                            FilterUtils.handleExceptionCallBack(mtopContext);
                                            return;
                                        }
                                        RequestPool pool8 = RequestPoolManager.getPool("ANTI");
                                        C254591 c25459110 = C254591.this;
                                        pool8.removeRequest(mtop, "", (MtopBusiness) mtopBuilder);
                                        mtopContext.mtopResponse.setRetCode(ErrorConstant.ERRCODE_API_41X_ANTI_ATTACK);
                                        mtopContext.mtopResponse.setRetMsg(ErrorConstant.ERRMSG_API_41X_ANTI_ATTACK);
                                        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.WarnEnable)) {
                                            TBSdkLog.m86618w(FCDuplexFilter.TAG, mtopContext.seqNo, "[IFCActionCallback][FAIL] execute FCDuplexFilter apiKey=" + mtopContext.mtopRequest.getKey());
                                        }
                                        FilterUtils.handleExceptionCallBack(mtopContext);
                                    }
                                });
                            }
                        };
                        MtopStatistics mtopStatistics4 = mtopContext.stats;
                        mtopStatistics4.fcProcessStartTime = mtopStatistics4.currentTimeMillis();
                        TBSdkLog.m86611e(TAG, "[IFCActionCallback]start process fc ", mtopContext.seqNo);
                        iFCComponent.processFCContent(responseCode, map, iFCActionCallback, responseHeaderType);
                        return "STOP";
                    }
                }
                MtopStatistics mtopStatistics5 = mtopContext.stats;
                mtopStatistics5.fcProcessCheckEndTime = mtopStatistics5.currentTimeMillis();
            } catch (SecException e) {
                TBSdkLog.m86610e(TAG, "[IFCActionCallback] fc component exception , err code = " + e.getErrorCode());
            } catch (Throwable th) {
                TBSdkLog.m86610e(TAG, "[IFCActionCallback] fc component exception , msg = " + th.getMessage());
            }
        }
        return FilterResult.CONTINUE;
    }

    private String doOldFCAndAntiFilter(MtopContext mtopContext) {
        if (this.flowLimitDuplexFilter == null || this.antiAttackAfterFilter == null) {
            TBSdkLog.m86614i(TAG, " [doAfter]flowLimitDuplexFilter or antiAttackAfterFilter create fail ");
            return "STOP";
        }
        MtopResponse mtopResponse = mtopContext.mtopResponse;
        if (mtopResponse != null) {
            Map<String, List<String>> headerFields = mtopResponse.getHeaderFields();
            String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(headerFields, HttpHeaderConstant.BX_ACTION);
            String singleHeaderFieldByKey2 = HeaderHandlerUtil.getSingleHeaderFieldByKey(headerFields, "location");
            if (!TextUtils.isEmpty(singleHeaderFieldByKey)) {
                mtopContext.stats.bxAction = singleHeaderFieldByKey;
            }
            if (!TextUtils.isEmpty(singleHeaderFieldByKey2)) {
                mtopContext.stats.location = singleHeaderFieldByKey2;
            }
        }
        TBSdkLog.m86610e(TAG, " [doOldFCAndAntiFilter] use old to do flow control, " + mtopContext.seqNo);
        String strDoAfter = this.antiAttackAfterFilter.doAfter(mtopContext);
        return (strDoAfter == null || "STOP".equals(strDoAfter)) ? strDoAfter : this.flowLimitDuplexFilter.doAfter(mtopContext);
    }

    @Override // mtopsdk.framework.filter.IBeforeFilter
    public String doBefore(MtopContext mtopContext) {
        FlowLimitDuplexFilter flowLimitDuplexFilter = this.flowLimitDuplexFilter;
        if (flowLimitDuplexFilter != null) {
            return flowLimitDuplexFilter.doBefore(mtopContext);
        }
        return FilterResult.CONTINUE;
    }

    @Override // mtopsdk.framework.filter.IMtopFilter
    @NonNull
    public String getName() {
        return TAG;
    }
}
