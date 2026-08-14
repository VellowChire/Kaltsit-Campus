package com.taobao.android.weex_ability.mtop;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import anetwork.channel.statist.StatisticData;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.android.weex.WeexErrorType;
import com.taobao.android.weex.bridge.WeexPlatformCommonBridge;
import com.taobao.android.weex_ability.mtop.MUSMtopModule;
import com.taobao.android.weex_ability.utils.NamedThreadFactory;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.android.weex_framework.bridge.MUSCallback;
import com.taobao.android.weex_framework.common.MUSRequest;
import com.taobao.android.weex_framework.devtool.NetworkResourceType;
import com.taobao.android.weex_framework.devtool.NetworkTracker;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.login4android.session.constants.SessionConstants;
import com.taobao.tao.remotebusiness.IRemoteCacheListener;
import com.taobao.tao.remotebusiness.IRemoteListener;
import com.taobao.tao.remotebusiness.RemoteBusiness;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.JsonTypeEnum;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ProtocolEnum;
import mtopsdk.mtop.global.SDKConfig;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.network.impl.ResponseProtocolType;
import org.json.JSONArray;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public class MUSMtopRequest {
    private static final String AUTO_LOGIN_ONLY = "AutoLoginOnly";
    private static final String AUTO_LOGIN_WITH_MANUAL = "AutoLoginAndManualLogin";
    public static final String MSG_FAILED = "MS_FAILED";
    public static final String MSG_PARAM_ERR = "MSG_PARAM_ERR";
    public static final String MSG_SUCCESS = "MS_SUCCESS";
    private static final int NOTIFY_RESULT = 500;
    private static final String TAG = "MUSMtopRequest";
    private static final ScheduledThreadPoolExecutor scheduledExecutorService;
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.taobao.android.weex_ability.mtop.MUSMtopRequest.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            MUSCallback failureCallback;
            if (message.what == 500 && (message.obj instanceof MtopResult)) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m86607d(MUSMtopRequest.TAG, "call result, retString: " + ((MtopResult) message.obj).toString());
                }
                try {
                    MtopResult mtopResult = (MtopResult) message.obj;
                    if (mtopResult.getCallback() == null || mtopResult.getResult() == null) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    if (MUSMtopRequest.this.version == MUSMtopModule.MTOP_VERSION.V1) {
                        jSONObject.put("result", (Object) (mtopResult.isSuccess() ? MUSMtopRequest.MSG_SUCCESS : MUSMtopRequest.MSG_FAILED));
                        if (mtopResult.getFastResult() != null) {
                            jSONObject.put("data", (Object) mtopResult.getFastResult());
                        } else {
                            jSONObject.put("data", (Object) JSON.parseObject(mtopResult.toString()));
                        }
                        failureCallback = mtopResult.getCallback();
                        if (!mtopResult.isSuccess()) {
                            reportErrorException(mtopResult);
                        }
                    } else {
                        if (mtopResult.getFastResult() != null) {
                            jSONObject = mtopResult.getFastResult();
                        } else {
                            jSONObject = JSON.parseObject(mtopResult.toString());
                        }
                        if (mtopResult.isSuccess()) {
                            failureCallback = mtopResult.getCallback();
                        } else {
                            if (!jSONObject.containsKey("result")) {
                                jSONObject.put("result", (Object) mtopResult.getRetCode());
                            }
                            failureCallback = mtopResult.getFailureCallback();
                            reportErrorException(mtopResult);
                        }
                    }
                    if (failureCallback != null) {
                        failureCallback.invoke(jSONObject);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }

        private void reportErrorException(MtopResult mtopResult) {
            try {
                String string = mtopResult.getResult() != null ? mtopResult.getResult().getString("code") : "";
                WeexPlatformCommonBridge.reportExceptionInnerInfo(mtopResult.getInstanceId(), WeexErrorType.MTOP_ERROR.errCode, "MTOP_" + string, mtopResult.getRetCode() + "|" + mtopResult.callApi);
            } catch (Exception unused) {
                MUSLog.m78524e("mtop report exception");
            }
        }
    };
    private MUSMtopModule.MTOP_VERSION version;

    static {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory(TAG));
        scheduledExecutorService = scheduledThreadPoolExecutor;
        try {
            scheduledThreadPoolExecutor.setKeepAliveTime(3L, TimeUnit.SECONDS);
            scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            Log.e(TAG, "", th);
        }
    }

    public MUSMtopRequest(MUSMtopModule.MTOP_VERSION mtop_version) {
        this.version = mtop_version;
    }

    public void send(MUSInstance mUSInstance, final String str, final MUSCallback mUSCallback, final MUSCallback mUSCallback2) {
        final int instanceId = mUSInstance.getInstanceId();
        final NetworkTracker networkTracker = new NetworkTracker();
        scheduledExecutorService.submit(new Runnable() { // from class: com.taobao.android.weex_ability.mtop.MUSMtopRequest.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    org.json.JSONObject jSONObject = new org.json.JSONObject(str);
                    MtopServerParams params = MUSMtopRequest.this.parseParams(jSONObject);
                    if (params == null) {
                        MtopResult mtopResult = new MtopResult(mUSCallback, mUSCallback2);
                        mtopResult.addData("ret", new JSONArray().put("HY_PARAM_ERR"));
                        MUSMtopRequest.this.dispatchToMainThread(mtopResult);
                        return;
                    }
                    NetworkTracker networkTracker2 = networkTracker;
                    if (networkTracker2 != null) {
                        networkTracker2.willBeSent(MUSMtopRequest.this.buildTrackRequest(instanceId, params));
                    }
                    MtopRequest mtopRequestBuildRequest = MUSMtopRequest.this.buildRequest(params);
                    String strOptString = jSONObject.optString("userAgent");
                    if (TextUtils.isEmpty(strOptString)) {
                        strOptString = MUSEnvironment.getConfig("system", "userAgent");
                    }
                    RemoteBusiness remoteBusinessBuildRemoteBusiness = MUSMtopRequest.this.buildRemoteBusiness(mtopRequestBuildRequest, params, strOptString);
                    RbListener rbListener = MUSMtopRequest.this.new RbListener(mUSCallback, mUSCallback2, remoteBusinessBuildRemoteBusiness, params.timer, instanceId, networkTracker);
                    rbListener.requestAi = mtopRequestBuildRequest.getApiName();
                    remoteBusinessBuildRemoteBusiness.registeListener((IRemoteListener) rbListener);
                    remoteBusinessBuildRemoteBusiness.startRequest();
                } catch (Exception e) {
                    TBSdkLog.m86610e(MUSMtopRequest.TAG, "send Request failed" + e);
                    MtopResult mtopResult2 = new MtopResult(mUSCallback, mUSCallback2);
                    mtopResult2.addData("ret", new JSONArray().put("HY_FAILED"));
                    MUSMtopRequest.this.dispatchToMainThread(mtopResult2);
                }
            }
        });
    }

    public void request(MUSInstance mUSInstance, JSONObject jSONObject, MUSCallback mUSCallback, MUSCallback mUSCallback2) {
        send(mUSInstance, jSONObject.toString(), mUSCallback, mUSCallback2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchToMainThread(MtopResult mtopResult) {
        this.mHandler.obtainMessage(500, mtopResult).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MUSRequest buildTrackRequest(int i, MtopServerParams mtopServerParams) {
        MUSRequest mUSRequest = new MUSRequest();
        mUSRequest.method = mtopServerParams.post ? "POST" : "GET";
        mUSRequest.url = String.format("mtop://%s/%s?v=%s", this.version == MUSMtopModule.MTOP_VERSION.V1 ? "send" : "request", mtopServerParams.api, mtopServerParams.f71274v);
        if (mtopServerParams.post) {
            mUSRequest.body = mtopServerParams.dataString;
        } else {
            mUSRequest.url += String.format("&data=%s", mtopServerParams.dataString);
        }
        Map<String, String> headers = mtopServerParams.getHeaders();
        if (headers != null) {
            mUSRequest.params.putAll(headers);
        }
        mUSRequest.requestContext = new MUSRequest.RequestContext(NetworkResourceType.Fetch, i);
        return mUSRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MtopRequest buildRequest(MtopServerParams mtopServerParams) {
        MtopRequest mtopRequest = new MtopRequest();
        mtopRequest.setApiName(mtopServerParams.api);
        mtopRequest.setVersion(mtopServerParams.f71274v);
        mtopRequest.setNeedEcode(mtopServerParams.ecode);
        mtopRequest.setNeedSession(true);
        if (!TextUtils.isEmpty(mtopServerParams.dataString)) {
            mtopRequest.setData(mtopServerParams.dataString);
        }
        mtopRequest.dataParams = mtopServerParams.getDataMap();
        return mtopRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RemoteBusiness buildRemoteBusiness(MtopRequest mtopRequest, MtopServerParams mtopServerParams, String str) {
        RemoteBusiness remoteBusinessBuild = RemoteBusiness.build(mtopRequest, StringUtils.isBlank(mtopServerParams.ttid) ? SDKConfig.getInstance().getGlobalTtid() : mtopServerParams.ttid);
        remoteBusinessBuild.showLoginUI(!mtopServerParams.sessionOption.equals(AUTO_LOGIN_ONLY));
        if (mtopServerParams.isHttps) {
            remoteBusinessBuild.protocol(ProtocolEnum.HTTPSECURE);
        } else {
            remoteBusinessBuild.protocol(ProtocolEnum.HTTP);
        }
        if (!TextUtils.isEmpty(mtopServerParams.mpHost)) {
            remoteBusinessBuild.setCustomDomain(mtopServerParams.mpHost);
        }
        if (mtopServerParams.wuaFlag > 0) {
            remoteBusinessBuild.useWua();
        }
        remoteBusinessBuild.reqMethod(mtopServerParams.post ? MethodEnum.POST : MethodEnum.GET);
        if (mtopServerParams.getHeaders() != null) {
            remoteBusinessBuild.headers(mtopServerParams.getHeaders());
        }
        if (StringUtils.isNotBlank(str)) {
            HashMap map = new HashMap();
            map.put(HttpHeaderConstant.X_UA, str);
            remoteBusinessBuild.headers((Map<String, String>) map);
        }
        if (!StringUtils.isBlank(mtopServerParams.type) && ("json".equals(mtopServerParams.type) || "originaljson".equals(mtopServerParams.type))) {
            remoteBusinessBuild.setJsonType(JsonTypeEnum.valueOf(mtopServerParams.type.toUpperCase()));
        }
        if (!TextUtils.isEmpty(mtopServerParams.bizTopic)) {
            remoteBusinessBuild.setBizTopic(mtopServerParams.bizTopic);
        }
        return remoteBusinessBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MtopServerParams parseParams(org.json.JSONObject jSONObject) {
        boolean zOptBoolean;
        try {
            MtopServerParams mtopServerParams = new MtopServerParams();
            mtopServerParams.api = jSONObject.getString("api");
            mtopServerParams.f71274v = jSONObject.optString("v", AtomString.ATOM__star_);
            String strOptString = jSONObject.optString("type");
            boolean z = true;
            if ("GET".equalsIgnoreCase(strOptString) || "POST".equalsIgnoreCase(strOptString)) {
                mtopServerParams.post = "POST".equalsIgnoreCase(jSONObject.optString("type", "GET"));
            } else {
                Object objOpt = jSONObject.opt(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST);
                if (objOpt instanceof Boolean) {
                    mtopServerParams.post = ((Boolean) objOpt).booleanValue();
                } else {
                    mtopServerParams.post = jSONObject.optInt(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST, 0) != 0;
                }
            }
            mtopServerParams.type = jSONObject.optString("dataType", "originaljson");
            mtopServerParams.isHttps = !"0".equals(jSONObject.optString("isHttps"));
            if (jSONObject.has("needLogin")) {
                zOptBoolean = jSONObject.optBoolean("needLogin", false);
            } else if (jSONObject.has("loginRequest")) {
                zOptBoolean = jSONObject.optBoolean("loginRequest", false);
            } else {
                if (jSONObject.optInt(SessionConstants.ECODE, 0) == 0) {
                    z = false;
                }
                zOptBoolean = z;
            }
            mtopServerParams.ecode = zOptBoolean;
            mtopServerParams.wuaFlag = jSONObject.optInt(jSONObject.has("secType") ? "secType" : "isSec", 0);
            mtopServerParams.ttid = jSONObject.optString("ttid");
            mtopServerParams.timer = !jSONObject.has("timeout") ? jSONObject.optInt("timer", 500) : jSONObject.optInt("timeout", 20000);
            mtopServerParams.sessionOption = jSONObject.optString("sessionOption", AUTO_LOGIN_WITH_MANUAL);
            mtopServerParams.mpHost = jSONObject.optString("mpHost");
            mtopServerParams.bizTopic = jSONObject.optString("bizTopic");
            org.json.JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(jSONObject.optJSONObject("data") == null ? RemoteMessageConst.MessageBody.PARAM : "data");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObjectOptJSONObject.get(next);
                    mtopServerParams.addData(next, obj.toString());
                    if (!(obj instanceof JSONArray) && !(obj instanceof org.json.JSONObject)) {
                        jSONObjectOptJSONObject.put(next, obj.toString());
                    }
                }
                mtopServerParams.dataString = jSONObjectOptJSONObject.toString();
            }
            org.json.JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ext_headers");
            if (jSONObjectOptJSONObject2 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    String string = jSONObjectOptJSONObject2.getString(next2);
                    if (!TextUtils.isEmpty(next2) && !TextUtils.isEmpty(string)) {
                        mtopServerParams.addHeader(next2, string);
                    }
                }
            }
            return mtopServerParams;
        } catch (org.json.JSONException unused) {
            TBSdkLog.m86610e(TAG, "parseParams error, param=" + jSONObject.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MtopResult parseResult(MUSCallback mUSCallback, MUSCallback mUSCallback2, MtopResponse mtopResponse) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        MtopResult mtopResult = new MtopResult(mUSCallback, mUSCallback2);
        if (mtopResponse != null) {
            mtopResult.callApi = mtopResponse.getApi();
        }
        mtopResult.addData("ret", new JSONArray().put("HY_FAILED"));
        if (mtopResponse == null) {
            mtopResult.addData("code", BiddingConst.ADN_ID.OTHER);
            TBSdkLog.m86607d(TAG, "parseResult: time out");
            return mtopResult;
        }
        mtopResult.addData("code", String.valueOf(mtopResponse.getResponseCode()));
        if (mtopResponse.isSessionInvalid()) {
            mtopResult.addData("ret", new JSONArray().put("ERR_SID_INVALID"));
            return mtopResult;
        }
        try {
            if (mtopResponse.getBytedata() != null) {
                org.json.JSONObject jSONObject = new org.json.JSONObject(new String(mtopResponse.getBytedata(), SymbolExpUtil.CHARSET_UTF8));
                jSONObject.put("code", String.valueOf(mtopResponse.getResponseCode()));
                org.json.JSONObject jSONObject2 = new org.json.JSONObject();
                if (mtopResponse.getMtopStat() != null && mtopResponse.getMtopStat().getNetStat() != null) {
                    MtopStatistics mtopStat = mtopResponse.getMtopStat();
                    StatisticData netStat = mtopResponse.getMtopStat().getNetStat();
                    jSONObject2.put("oneWayTime", netStat.oneWayTime_AEngine);
                    jSONObject2.put("recDataSize", netStat.totalSize);
                    jSONObject2.put("eagleEyeTraceId", mtopStat.eagleEyeTraceId);
                    jSONObject2.put("falcoId", mtopStat.falcoId);
                } else {
                    jSONObject2.put("oneWayTime", 0);
                    jSONObject2.put("recDataSize", 0);
                }
                jSONObject.put("stat", jSONObject2);
                mtopResult.setData(jSONObject);
            }
            if (mtopResponse.isApiSuccess()) {
                mtopResult.setSuccess(true);
            } else {
                mtopResult.setRetCode(mtopResponse.getRetCode());
            }
        } catch (Exception unused) {
            if (TBSdkLog.isPrintLog()) {
                TBSdkLog.m86610e(TAG, "parseResult mtop response parse fail, content: " + mtopResponse.toString());
            }
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.m86607d(TAG, "parseResult cost time(ms):" + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
        return mtopResult;
    }

    public class RbListener implements IRemoteListener, IRemoteCacheListener {
        private MtopResponse cachedResponse;
        private MUSCallback callback;
        private MUSCallback failure;

        /* JADX INFO: renamed from: id */
        public String f71273id;
        public int instanceId;
        private WeakReference<RemoteBusiness> rbWeakRef;
        public String requestAi;
        private long timer;
        private final NetworkTracker tracker;
        private boolean isTimeout = false;
        private boolean isFinish = false;

        public RbListener(MUSCallback mUSCallback, MUSCallback mUSCallback2, RemoteBusiness remoteBusiness, long j, int i, NetworkTracker networkTracker) {
            this.callback = mUSCallback;
            this.failure = mUSCallback2;
            this.timer = j;
            this.rbWeakRef = new WeakReference<>(remoteBusiness);
            this.instanceId = i;
            this.tracker = networkTracker;
        }

        public synchronized void onTimeOut() {
            try {
                if (this.isFinish) {
                    return;
                }
                NetworkTracker networkTracker = this.tracker;
                if (networkTracker != null) {
                    networkTracker.loadingFailed(400, "request timeout");
                }
                this.isTimeout = true;
                RemoteBusiness remoteBusiness = this.rbWeakRef.get();
                if (remoteBusiness != null) {
                    remoteBusiness.cancelRequest();
                }
                MUSMtopRequest mUSMtopRequest = MUSMtopRequest.this;
                mUSMtopRequest.dispatchToMainThread(mUSMtopRequest.parseResult(this.callback, this.failure, this.cachedResponse));
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public synchronized void onSuccess(int i, final MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
            if (mtopResponse != null) {
                try {
                    if (!this.isTimeout) {
                        NetworkTracker networkTracker = this.tracker;
                        if (networkTracker != null) {
                            networkTracker.responseReceived(mtopResponse.getResponseCode(), false, mtopResponse.getHeaderFields());
                            this.tracker.dataReceived(mtopResponse.getBytedata());
                            this.tracker.loadingFinished();
                        }
                        this.isFinish = true;
                        MUSMtopRequest.scheduledExecutorService.submit(new Runnable() { // from class: com.taobao.android.weex_ability.mtop.MUSMtopRequest.RbListener.1
                            @Override // java.lang.Runnable
                            public void run() {
                                RbListener rbListener = RbListener.this;
                                MtopResult result = MUSMtopRequest.this.parseResult(rbListener.callback, RbListener.this.failure, mtopResponse);
                                if (result != null) {
                                    try {
                                        result.setFastResult(JSON.parseObject(result.toString()));
                                    } catch (Exception unused) {
                                    }
                                }
                                MUSMtopRequest.this.dispatchToMainThread(result);
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public synchronized void onError(int i, final MtopResponse mtopResponse, Object obj) {
            if (mtopResponse != null) {
                try {
                    if (!this.isTimeout) {
                        NetworkTracker networkTracker = this.tracker;
                        if (networkTracker != null) {
                            networkTracker.responseReceived(mtopResponse.getResponseCode(), false, mtopResponse.getHeaderFields());
                            this.tracker.dataReceived(mtopResponse.getBytedata());
                            this.tracker.loadingFailed(404, mtopResponse.getRetCode() + ResponseProtocolType.COMMENT + mtopResponse.getRetMsg());
                        }
                        this.isFinish = true;
                        MUSMtopRequest.scheduledExecutorService.submit(new Runnable() { // from class: com.taobao.android.weex_ability.mtop.MUSMtopRequest.RbListener.2
                            @Override // java.lang.Runnable
                            public void run() {
                                RbListener rbListener = RbListener.this;
                                MtopResult result = MUSMtopRequest.this.parseResult(rbListener.callback, RbListener.this.failure, mtopResponse);
                                result.setInstanceId(RbListener.this.instanceId);
                                MUSMtopRequest.this.dispatchToMainThread(result);
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteCacheListener
        public synchronized void onCached(MtopCacheEvent mtopCacheEvent, BaseOutDo baseOutDo, Object obj) {
            if (mtopCacheEvent != null) {
                try {
                    MtopResponse mtopResponse = mtopCacheEvent.getMtopResponse();
                    this.cachedResponse = mtopResponse;
                    NetworkTracker networkTracker = this.tracker;
                    if (networkTracker != null) {
                        networkTracker.responseReceived(mtopResponse.getResponseCode(), true, this.cachedResponse.getHeaderFields());
                        this.tracker.dataReceived(this.cachedResponse.getBytedata());
                        this.tracker.loadingFinished();
                    }
                    MUSMtopRequest.scheduledExecutorService.schedule(new Runnable() { // from class: com.taobao.android.weex_ability.mtop.MUSMtopRequest.RbListener.3
                        @Override // java.lang.Runnable
                        public void run() {
                            RbListener.this.onTimeOut();
                        }
                    }, this.timer, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
