package com.taobao.mtop.wvplugin;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.text.TextUtils;
import com.ali.user.mobile.rpc.ApiConstants;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.common.Constants;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.session.constants.SessionConstants;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.p1473js.MtopJSBridge;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopAccountSiteUtils;
import mtopsdk.mtop.stat.IUploadStats;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.network.domain.NetworkStats;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public class MtopBridge {
    public static AtomicBoolean registerFlag = new AtomicBoolean(false);
    public static ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1, new DefaultThreadFactory());
    public WeakReference<MtopWVPlugin> wvPluginRef;
    public String mRequestKey = "";
    public String mFalcoId = "";
    public Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.taobao.mtop.wvplugin.MtopBridge.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 500 && (message.obj instanceof MtopResult)) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m86607d("mtopsdk.MtopBridge", "call result, retString: " + ((MtopResult) message.obj).toString());
                }
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.m86610e("mtopsdk.MtopBridge", "call result, retString requestKey: " + MtopBridge.this.mRequestKey + ", falcoid: " + MtopBridge.this.mFalcoId);
                }
                MtopWVPlugin mtopWVPlugin = (MtopWVPlugin) MtopBridge.this.wvPluginRef.get();
                if (mtopWVPlugin != null) {
                    try {
                        mtopWVPlugin.wvCallback((MtopResult) message.obj);
                    } catch (Exception e) {
                        TBSdkLog.m86613e("mtopsdk.MtopBridge", "execute  plugin.wvCallback error.", e);
                    }
                }
            }
        }
    };

    public MtopBridge(MtopWVPlugin mtopWVPlugin) {
        this.wvPluginRef = null;
        this.wvPluginRef = new WeakReference<>(mtopWVPlugin);
    }

    public final void dispatchToMainThread(MtopResult mtopResult) {
        if (mtopResult == null) {
            return;
        }
        this.mHandler.obtainMessage(500, mtopResult).sendToTarget();
    }

    public boolean isSupportAccountSite(String str) {
        return MtopAccountSiteUtils.getInstanceId(str) != null;
    }

    public void sendRequest(final WVCallBackContext wVCallBackContext, final String str) {
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.m86607d("mtopsdk.MtopBridge", "MtopBridge JSParams: " + str);
        }
        final FrontEndParams frontEndParams = new FrontEndParams(str);
        MtopWVPlugin mtopWVPlugin = this.wvPluginRef.get();
        if (mtopWVPlugin != null) {
            frontEndParams.userAgent = mtopWVPlugin.getUserAgent();
            frontEndParams.pageUrl = mtopWVPlugin.getCurrentUrl();
        }
        scheduledExecutorService.submit(new Runnable() { // from class: com.taobao.mtop.wvplugin.MtopBridge.2
            @Override // java.lang.Runnable
            public void run() {
                Map jSParams;
                try {
                    jSParams = MtopBridge.this.parseJSParams(frontEndParams);
                    try {
                        if (jSParams == null) {
                            TBSdkLog.m86610e("mtopsdk.MtopBridge", "MtopBridge parseJSParams failed. params:" + str);
                            MtopBridge.this.commitMtopJSStat(null, null, "MtopBridge parseJSParams failed.", "HY_PARAM_ERR", null);
                            MtopResult mtopResult = new MtopResult(wVCallBackContext);
                            mtopResult.addData("ret", new JSONArray().put("HY_PARAM_ERR"));
                            mtopResult.addData("code", "MtopBridge parseJSParams failed.");
                            MtopBridge.this.dispatchToMainThread(mtopResult);
                            return;
                        }
                        MtopJSBridge.sendMtopRequest(jSParams, MtopBridge.this.new MtopBridgeListener(wVCallBackContext, jSParams));
                    } catch (Exception e) {
                        e = e;
                        TBSdkLog.m86613e("mtopsdk.MtopBridge", "MtopJSBridge sendMtopRequest failed.params:" + str, e);
                        MtopBridge.this.commitMtopJSStat(jSParams != null ? (String) jSParams.get("api") : null, jSParams != null ? (String) jSParams.get("v") : null, "MtopJSBridge sendMtopRequest failed.", "HY_FAILED", null);
                        MtopResult mtopResult2 = new MtopResult(wVCallBackContext);
                        mtopResult2.addData("ret", new JSONArray().put("HY_FAILED"));
                        mtopResult2.addData("code", "MtopJSBridge sendMtopRequest failed.");
                        MtopBridge.this.dispatchToMainThread(mtopResult2);
                    }
                } catch (Exception e2) {
                    e = e2;
                    jSParams = null;
                }
            }
        });
    }

    public class MtopBridgeListener implements IRemoteBaseListener {
        public Map<String, Object> jsParamMap;
        public WVCallBackContext wvCallBackContext;

        public MtopBridgeListener(WVCallBackContext wVCallBackContext, Map<String, Object> map) {
            this.wvCallBackContext = wVCallBackContext;
            this.jsParamMap = map;
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
        public void onSystemError(int i, MtopResponse mtopResponse, Object obj) {
            MtopBridge mtopBridge = MtopBridge.this;
            mtopBridge.dispatchToMainThread(mtopBridge.parseResult(this.wvCallBackContext, mtopResponse, this.jsParamMap));
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
            MtopBridge mtopBridge = MtopBridge.this;
            mtopBridge.dispatchToMainThread(mtopBridge.parseResult(this.wvCallBackContext, mtopResponse, this.jsParamMap));
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onError(int i, MtopResponse mtopResponse, Object obj) {
            MtopBridge mtopBridge = MtopBridge.this;
            mtopBridge.dispatchToMainThread(mtopBridge.parseResult(this.wvCallBackContext, mtopResponse, this.jsParamMap));
        }
    }

    public final Map<String, Object> parseJSParams(FrontEndParams frontEndParams) {
        JSONObject jSONObject;
        HashMap map;
        boolean zOptBoolean;
        String strOptString;
        int iOptInt;
        int iOptInt2;
        HashMap map2 = null;
        if (frontEndParams == null || StringUtils.isBlank(frontEndParams.jsParam)) {
            return null;
        }
        try {
            jSONObject = new JSONObject(frontEndParams.jsParam);
            map = new HashMap();
        } catch (Throwable th) {
            th = th;
        }
        try {
            map.put("api", jSONObject.getString("api"));
            map.put("v", jSONObject.optString("v", AtomString.ATOM__star_));
            map.put("data", jSONObject.optJSONObject(RemoteMessageConst.MessageBody.PARAM));
            map.put("accountSite", jSONObject.optString("accountSite", ""));
            if (!jSONObject.isNull("needLogin")) {
                zOptBoolean = jSONObject.optBoolean("needLogin");
            } else {
                zOptBoolean = jSONObject.optInt(SessionConstants.ECODE, 0) != 0;
            }
            String strOptString2 = jSONObject.optString("sessionOption");
            map.put("needLogin", Boolean.valueOf(zOptBoolean));
            map.put("sessionOption", strOptString2);
            String strOptString3 = "GET";
            if (!jSONObject.isNull("method")) {
                strOptString3 = jSONObject.optString("method");
            } else if (jSONObject.optInt(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST, 0) != 0) {
                strOptString3 = "POST";
            }
            map.put("method", strOptString3);
            if (!jSONObject.isNull("dataType")) {
                strOptString = jSONObject.optString("dataType");
            } else {
                strOptString = jSONObject.optString("type");
            }
            map.put("dataType", strOptString);
            if (!jSONObject.isNull("secType")) {
                iOptInt = jSONObject.optInt("secType");
            } else {
                iOptInt = jSONObject.optInt("isSec", 0);
            }
            map.put("secType", Integer.valueOf(iOptInt));
            int i = 20000;
            if (!jSONObject.isNull("timeout")) {
                iOptInt2 = jSONObject.optInt("timeout", 20000);
            } else {
                iOptInt2 = jSONObject.optInt("timer", 20000);
            }
            if (iOptInt2 >= 0) {
                i = 60000;
                if (iOptInt2 <= 60000) {
                    i = iOptInt2;
                }
            }
            map.put("timeout", Integer.valueOf(i));
            map.put("ext_headers", jSONObject.optJSONObject("ext_headers"));
            map.put("ignorePrefetch", jSONObject.optJSONObject("ignorePrefetch"));
            map.put("user-agent", frontEndParams.userAgent);
            map.put("ttid", jSONObject.optString("ttid"));
            String strOptString4 = jSONObject.optString("pageUrl");
            if (!TextUtils.isEmpty(strOptString4)) {
                map.put("pageUrl", strOptString4);
            } else {
                map.put("pageUrl", frontEndParams.pageUrl);
            }
            map.put("ext_querys", jSONObject.optJSONObject("ext_querys"));
            map.put("mpHost", jSONObject.optString("mpHost"));
            map.put(Constants.KEY_USER_ID, jSONObject.optString(Constants.KEY_USER_ID));
            map.put(HttpHeaderConstant.X_UA, frontEndParams.userAgent);
            map.put("retryForbidden", Boolean.valueOf(jSONObject.optBoolean("retryForbidden")));
            map.put("bizId", jSONObject.optString("bizId"));
            map.put("bizTopic", jSONObject.optString("bizTopic"));
            String strSubstring = frontEndParams.pageUrl;
            if (!TextUtils.isEmpty(strSubstring)) {
                try {
                    int iIndexOf = strSubstring.indexOf("?");
                    if (iIndexOf != -1) {
                        strSubstring = strSubstring.substring(0, iIndexOf);
                    } else {
                        int iIndexOf2 = strSubstring.indexOf("#");
                        if (iIndexOf2 != -1) {
                            strSubstring = strSubstring.substring(0, iIndexOf2);
                        }
                    }
                } catch (Throwable unused) {
                    if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                        TBSdkLog.m86607d("mtopsdk.MtopBridge", "MtopBridge JSParams: referer parse error");
                    }
                }
            }
            map.put("referer", strSubstring);
            if (jSONObject.isNull("allowSwitchToPOST")) {
                return map;
            }
            map.put("allowSwitchToPOST", jSONObject.opt("allowSwitchToPOST"));
            return map;
        } catch (Throwable th2) {
            th = th2;
            map2 = map;
            TBSdkLog.m86613e("mtopsdk.MtopBridge", "parseJSParams error.params =" + frontEndParams.jsParam, th);
            return map2;
        }
    }

    /* JADX WARN: Not initialized variable reg: 20, insn: 0x01dd: MOVE (r8 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:57:0x01dd */
    /* JADX WARN: Removed duplicated region for block: B:63:0x020c A[Catch: Exception -> 0x0211, TRY_LEAVE, TryCatch #6 {Exception -> 0x0211, blocks: (B:61:0x0206, B:63:0x020c, B:60:0x01f1), top: B:84:0x01f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0235  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MtopResult parseResult(WVCallBackContext wVCallBackContext, MtopResponse mtopResponse, Map<String, Object> map) {
        String str;
        long j;
        MtopResult mtopResult;
        MtopResult mtopResult2;
        MtopResult mtopResult3;
        String str2;
        String str3;
        MtopResult mtopResult4;
        MtopResult mtopResult5;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        long j2;
        boolean z;
        String str4;
        String str5;
        long j3;
        long j4;
        long j5;
        if (wVCallBackContext == null) {
            TBSdkLog.m86610e("mtopsdk.MtopBridge", "[parseResult]WVCallBackContext is null, webview may be destroyed , mtopJsParamsMap:" + map);
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str6 = map != null ? (String) map.get("api") : "";
        if (map == null) {
            str = "";
        } else {
            str = (String) map.get("v");
        }
        String strValueOf = map != null ? String.valueOf(map.get("timeout")) : null;
        MtopResult mtopResult6 = new MtopResult(wVCallBackContext);
        this.mRequestKey = str6 + str;
        if (mtopResponse == null) {
            TBSdkLog.m86610e("mtopsdk.MtopBridge", "[parseResult]MP_TIME_OUT. mtopJsParamsMap:" + map);
            commitMtopJSStat(str6, str, BiddingConst.ADN_ID.OTHER, "MP_TIME_OUT", null, strValueOf);
            mtopResult6.addData("code", BiddingConst.ADN_ID.OTHER);
            mtopResult6.addData("ret", new JSONArray().put("MP_TIME_OUT"));
            return mtopResult6;
        }
        String strValueOf2 = String.valueOf(mtopResponse.getResponseCode());
        mtopResult6.addData("code", strValueOf2);
        if (!mtopResponse.isSessionInvalid()) {
            mtopResult6.addData("ret", new JSONArray().put("HY_FAILED"));
            try {
                try {
                    if (mtopResponse.getBytedata() != null) {
                        JSONObject jSONObject3 = new JSONObject(new String(mtopResponse.getBytedata(), SymbolExpUtil.CHARSET_UTF8));
                        mtopResult6.setData(jSONObject3);
                        jSONObject3.put("code", strValueOf2);
                        jSONObject3.put("isFromCache", mtopResponse.getSource() != MtopResponse.ResponseSource.NETWORK_REQUEST ? "1" : "0");
                        try {
                            jSONObject = new JSONObject();
                            jSONObject2 = new JSONObject();
                            jSONObject3.put("stat", jSONObject);
                            jSONObject3.put(ApiConstants.ApiField.INFO, jSONObject2);
                            MtopStatistics mtopStat = mtopResponse.getMtopStat();
                            long j6 = 0;
                            if (mtopStat == null) {
                                j = jCurrentTimeMillis;
                                str4 = "";
                                mtopResult4 = mtopResult6;
                                j3 = 0;
                                j5 = 0;
                                z = false;
                                str5 = str4;
                                str2 = str;
                                str3 = strValueOf;
                                j4 = 0;
                            } else {
                                try {
                                    if (mtopStat.getNetworkStats() != null) {
                                        NetworkStats networkStats = mtopStat.getNetworkStats();
                                        j = jCurrentTimeMillis;
                                        try {
                                            j6 = networkStats.oneWayTime_ANet;
                                            j2 = networkStats.recvSize;
                                        } catch (Exception e) {
                                            e = e;
                                            str2 = str;
                                            str3 = strValueOf;
                                            mtopResult4 = mtopResult6;
                                            TBSdkLog.m86610e("mtopsdk.MtopBridge", "[parseResult] parse network stats error" + e.toString());
                                            mtopResult5 = mtopResult4;
                                            commitMtopJSStat(str6, str2, strValueOf2, mtopResponse.getRetCode(), mtopResponse.getRetCode(), str3);
                                            mtopResult = mtopResult5;
                                            mtopResult2 = mtopResult;
                                            if (mtopResponse.isApiSuccess()) {
                                            }
                                            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                                            }
                                            return mtopResult2;
                                        }
                                    } else {
                                        j = jCurrentTimeMillis;
                                        j2 = 0;
                                    }
                                    long j7 = mtopStat.totalTime;
                                    z = mtopStat.isPrefetch;
                                    str4 = mtopStat.eagleEyeTraceId;
                                    str5 = mtopStat.falcoId;
                                    this.mFalcoId = str5;
                                    j3 = j2;
                                    mtopResult4 = mtopResult6;
                                    long j8 = j6;
                                    str2 = str;
                                    str3 = strValueOf;
                                    j4 = j7;
                                    j5 = j8;
                                } catch (Exception e2) {
                                    e = e2;
                                    j = jCurrentTimeMillis;
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            str2 = str;
                            str3 = strValueOf;
                            j = jCurrentTimeMillis;
                        }
                        try {
                            jSONObject.put("oneWayTime", j5);
                            jSONObject.put("recDataSize", j3);
                            jSONObject.put("mTopTotalTime", j4);
                            jSONObject.put("isPrefetch", z);
                            jSONObject.put("falcoId", str5);
                            jSONObject2.put("eagleEyeTraceId", str4);
                            jSONObject2.put("falcoId", str5);
                            mtopResult5 = mtopResult4;
                        } catch (Exception e4) {
                            e = e4;
                            TBSdkLog.m86610e("mtopsdk.MtopBridge", "[parseResult] parse network stats error" + e.toString());
                            mtopResult5 = mtopResult4;
                        }
                        commitMtopJSStat(str6, str2, strValueOf2, mtopResponse.getRetCode(), mtopResponse.getRetCode(), str3);
                        mtopResult = mtopResult5;
                    } else {
                        String str7 = str;
                        j = jCurrentTimeMillis;
                        mtopResult = mtopResult6;
                        try {
                            mtopResult.addData("retCode", mtopResponse.getRetCode());
                            commitMtopJSStat(str6, str7, strValueOf2, "HY_FAILED", mtopResponse.getRetCode(), strValueOf);
                            mtopResult = mtopResult;
                        } catch (Exception unused) {
                            mtopResult2 = mtopResult;
                            if (TBSdkLog.isPrintLog()) {
                                TBSdkLog.m86610e("mtopsdk.MtopBridge", "[parseResult] mtop response parse fail, content: " + mtopResponse);
                                mtopResult2 = mtopResult;
                            }
                        }
                    }
                    mtopResult2 = mtopResult;
                    if (mtopResponse.isApiSuccess()) {
                        mtopResult.setSuccess(true);
                        mtopResult2 = mtopResult;
                    }
                } catch (Exception unused2) {
                    mtopResult = mtopResult3;
                }
            } catch (Exception unused3) {
                j = jCurrentTimeMillis;
                mtopResult = mtopResult6;
            }
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m86607d("mtopsdk.MtopBridge", "parseResult cost time(ms):" + (System.currentTimeMillis() - j));
            }
            return mtopResult2;
        }
        commitMtopJSStat(str6, str, strValueOf2, "ERR_SID_INVALID", mtopResponse.getRetCode(), strValueOf);
        mtopResult6.addData("ret", new JSONArray().put("ERR_SID_INVALID"));
        return mtopResult6;
    }

    public void commitMtopJSStat(String str, String str2, String str3, String str4, String str5) {
        commitMtopJSStat(str, str2, str3, str4, str5, "0");
    }

    public void commitMtopJSStat(String str, String str2, String str3, String str4, String str5, String str6) {
        try {
            IUploadStats iUploadStats = Mtop.instance(Mtop.InterfaceC25476Id.INNER, (Context) null).getMtopConfig().uploadStats;
            if (iUploadStats == null) {
                return;
            }
            if (registerFlag.compareAndSet(false, true)) {
                HashSet hashSet = new HashSet();
                hashSet.add("api");
                hashSet.add("v");
                hashSet.add("ret");
                hashSet.add("code");
                hashSet.add("retCode");
                iUploadStats.onRegister("mtopsdk", "jsStats", hashSet, null, false);
            }
            HashMap map = new HashMap();
            map.put("api", str);
            map.put("v", str2);
            map.put("ret", str4);
            map.put("code", str3);
            map.put("retCode", str5);
            map.put("timeout", str6);
            iUploadStats.onCommit("mtopsdk", "jsStats", map, null);
        } catch (Throwable th) {
            TBSdkLog.m86613e("mtopsdk.MtopBridge", "commitMtopJSStat error.", th);
        }
    }

    public static class DefaultThreadFactory implements ThreadFactory {
        public static final AtomicInteger poolNumber = new AtomicInteger(1);
        public final ThreadGroup group;
        public final String namePrefix;
        public final AtomicInteger threadNumber = new AtomicInteger(1);

        public DefaultThreadFactory() {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.group = threadGroup;
            this.namePrefix = "mtopPlugin pool-" + poolNumber.getAndIncrement() + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.group, runnable, this.namePrefix + this.threadNumber.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }
}
