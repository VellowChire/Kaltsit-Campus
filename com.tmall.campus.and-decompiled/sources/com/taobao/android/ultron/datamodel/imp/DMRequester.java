package com.taobao.android.ultron.datamodel.imp;

import android.app.Activity;
import android.content.Context;
import android.os.AsyncTask;
import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.utils.TimeProfileUtil;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.AbsRequestCallback;
import com.taobao.android.ultron.datamodel.DMRequestBuilder;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.IDMRequester;
import com.taobao.android.ultron.datamodel.IRequestCallback;
import com.taobao.android.ultron.datamodel.cache.UltronTemplateManager;
import com.taobao.android.ultron.datamodel.util.TimeTrace;
import com.taobao.android.ultron.utils.UMLLUtils;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.IRemoteCacheListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes6.dex */
public class DMRequester implements IDMRequester {
    private static final int CACHE_REQUEST_TYPE = 10000;
    public static final String HEADER_FEATURE_KEY = "feature";
    public static final String HEADER_FEATURE_VAL = "{\"gzip\":\"true\"}";
    static final int INVALID_BIZID = -1;
    public static final String KEY_FEATURE_DATA_PARSE = "dataProcess";
    public static final String KEY_FEATURE_REQUEST_ERROR = "netRequest";
    public static final String KEY_FEATURE_VERSION = "1.0";
    public static final String KEY_IS_CACHE_DATA = "isCachaData";
    public static final String KEY_SP_FILE_NAME = "ultornSdkSpName";
    public static final String KEY_USER_ID = "userId";
    public static final String KEY_USER_NAME = "userName";
    private static final String TAG = "DMRequester";
    public static boolean uploadUltronData = false;
    String bizName;
    String childBizName;
    private boolean isFromPurchase;
    boolean mAsync;
    int mBizId;
    Context mContext;
    IDMContext mDMContext;
    String mDomain;
    boolean mGzip;
    Map<String, String> mParams;
    boolean mPostMethod;
    MtopRequest mRequest;
    Map<String, String> mRequestHeaders;
    Class<?> mResponseClazz;
    boolean mSubmit;
    IDMComponent mTriggerComponent;
    String mUnitStrategy;
    boolean mUseWua;
    private boolean pData;

    public DMRequester(DMRequestBuilder dMRequestBuilder) {
        this.mPostMethod = true;
        this.mAsync = false;
        this.mSubmit = false;
        this.mGzip = true;
        this.mBizId = -1;
        this.mUseWua = false;
        this.bizName = "default";
        this.isFromPurchase = false;
        this.pData = false;
        if (dMRequestBuilder == null) {
            return;
        }
        this.mGzip = dMRequestBuilder.isGzip();
        if (dMRequestBuilder.getDMContext() != null) {
            this.mDMContext = dMRequestBuilder.getDMContext();
        } else {
            this.mDMContext = new DMContext(this.mGzip);
        }
        this.mRequestHeaders = dMRequestBuilder.getHeaders();
        this.mDomain = dMRequestBuilder.getDomain();
        this.mUnitStrategy = dMRequestBuilder.getUnitStrategy();
        this.mAsync = dMRequestBuilder.isAsync();
        this.mSubmit = dMRequestBuilder.isSubmit();
        this.mUseWua = dMRequestBuilder.isUseWua();
        this.mPostMethod = dMRequestBuilder.isPostMethod();
        this.mBizId = dMRequestBuilder.getBizId();
        this.mTriggerComponent = dMRequestBuilder.getTriggerComponent();
        this.mParams = dMRequestBuilder.getParams();
        this.mResponseClazz = dMRequestBuilder.getResponseClazz();
        this.bizName = dMRequestBuilder.getBizName();
        this.childBizName = dMRequestBuilder.getChildBizName();
        this.pData = dMRequestBuilder.pData();
        this.isFromPurchase = dMRequestBuilder.isFromPurchase();
        MtopRequest mtopRequest = new MtopRequest();
        this.mRequest = mtopRequest;
        mtopRequest.setApiName(dMRequestBuilder.getApi());
        this.mRequest.setVersion(dMRequestBuilder.getVersion());
        this.mRequest.setNeedSession(dMRequestBuilder.isNeedSession());
        this.mRequest.setNeedEcode(dMRequestBuilder.isNeedEcode());
        this.mContext = dMRequestBuilder.getContext();
        this.mDMContext.setBizName(this.bizName);
        this.mDMContext.setChildBizName(this.childBizName);
        ((DMContext) this.mDMContext).setContext(dMRequestBuilder.getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadDataForTest(MtopBusiness mtopBusiness) {
        if (uploadUltronData) {
            try {
                doRealUpload(mtopBusiness);
            } catch (Throwable th) {
                UnifyLog.trace(this.bizName, TAG, "uploadDataForTest exception: " + th.getMessage(), new String[0]);
            }
        }
    }

    private void doRealUpload(MtopBusiness mtopBusiness) {
        String str;
        if (mtopBusiness == null || mtopBusiness.getMtopContext() == null) {
            return;
        }
        MtopRequest mtopRequest = mtopBusiness.getMtopContext().mtopRequest;
        MtopResponse mtopResponse = mtopBusiness.getMtopContext().mtopResponse;
        if (mtopBusiness.getMtopContext().property == null) {
            str = "default_ttid";
        } else {
            str = mtopBusiness.getMtopContext().property.ttid;
        }
        if (mtopRequest == null || mtopResponse == null) {
            return;
        }
        Map<String, List<String>> headerFields = mtopResponse.getHeaderFields();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("userId", (Object) getSpUserId(this.mContext));
        jSONObject.put("userNick", (Object) getSpUserName(this.mContext));
        jSONObject.put("api", (Object) mtopRequest.getApiName());
        jSONObject.put("request", (Object) mtopRequest.getData());
        jSONObject.put("response", (Object) new String(mtopResponse.getBytedata()));
        jSONObject.put("ttid", (Object) str);
        if (headerFields != null) {
            jSONObject.put("responseHeaders", (Object) JSON.toJSON(headerFields).toString());
        }
        Map<String, String> map = this.mRequestHeaders;
        if (map != null) {
            jSONObject.put("requestHeaders", (Object) JSON.toJSON(map).toString());
        }
        MtopRequest mtopRequest2 = new MtopRequest();
        mtopRequest2.setApiName("mtop.taobao.ultron.upload");
        mtopRequest2.setVersion("1.0");
        mtopRequest2.setData(jSONObject.toJSONString());
        MtopBusiness mtopBusinessBuild = MtopBusiness.build(mtopRequest2);
        mtopBusinessBuild.useWua().reqMethod(MethodEnum.POST).addListener((MtopListener) new IRemoteBaseListener() { // from class: com.taobao.android.ultron.datamodel.imp.DMRequester.1
            @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
            public void onSystemError(int i, MtopResponse mtopResponse2, Object obj) {
                if (mtopResponse2 != null) {
                    UnifyLog.trace(DMRequester.this.bizName, DMRequester.TAG, "uploadDataForTest onSystemError", mtopResponse2.getRetCode(), mtopResponse2.getRetMsg(), UnifyLog.EventType.ERROR, new String[0]);
                }
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onSuccess(int i, MtopResponse mtopResponse2, BaseOutDo baseOutDo, Object obj) {
                if (mtopResponse2 != null) {
                    UnifyLog.trace(DMRequester.this.bizName, DMRequester.TAG, "uploadDataForTest onSuccess", mtopResponse2.getRetCode(), mtopResponse2.getRetMsg(), UnifyLog.EventType.NET_RESPONSE, new String[0]);
                }
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onError(int i, MtopResponse mtopResponse2, Object obj) {
                if (mtopResponse2 != null) {
                    UnifyLog.trace(DMRequester.this.bizName, DMRequester.TAG, "uploadDataForTest onError", mtopResponse2.getRetCode(), mtopResponse2.getRetMsg(), UnifyLog.EventType.ERROR, new String[0]);
                }
            }
        });
        mtopBusinessBuild.startRequest();
    }

    private String getSpUserName(Context context) {
        return context.getApplicationContext().getSharedPreferences(KEY_SP_FILE_NAME, 0).getString(KEY_USER_NAME, "");
    }

    private String getSpUserId(Context context) {
        return context.getApplicationContext().getSharedPreferences(KEY_SP_FILE_NAME, 0).getString("userId", "");
    }

    public static void updateSpUserInfo(Context context, String str, String str2) {
        if (context == null || str2 == null || str == null) {
            return;
        }
        context.getApplicationContext().getSharedPreferences(KEY_SP_FILE_NAME, 0).edit().putString(KEY_USER_NAME, str).putString("userId", str2).apply();
    }

    public class Response implements IRemoteBaseListener, IRemoteCacheListener {
        DMContext mDMContext;
        MtopBusiness mMtopBusiness;
        AbsRequestCallback mOuterCallback;

        public Response(AbsRequestCallback absRequestCallback, DMContext dMContext, MtopBusiness mtopBusiness) {
            this.mDMContext = dMContext;
            this.mOuterCallback = absRequestCallback;
            this.mMtopBusiness = mtopBusiness;
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onSuccess(int i, final MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
            if (DMRequester.this.isFromPurchase) {
                TimeTrace.endSection(TimeTrace.STAGE_NETWORK);
                TimeTrace.beginSection("dataParseTime");
            }
            DMRequester.this.uploadDataForTest(this.mMtopBusiness);
            if (DMRequester.this.pData) {
                new AsyncTask() { // from class: com.taobao.android.ultron.datamodel.imp.DMRequester.Response.1
                    @Override // android.os.AsyncTask
                    public Object doInBackground(Object[] objArr) {
                        String bizName = Response.this.mDMContext.getBizName();
                        UnifyLog.EventType eventType = UnifyLog.EventType.NET;
                        UnifyLog.trace(bizName, DMRequester.TAG, "onSuccess", "", "", eventType, "request: " + DMRequester.this.mRequest.toString());
                        if (mtopResponse == null) {
                            return null;
                        }
                        UnifyLog.trace(Response.this.mDMContext.getBizName(), DMRequester.TAG, "onSuccess", "", "", eventType, "response: " + mtopResponse.getDataJsonObject());
                        return null;
                    }
                }.execute(new Object[0]);
            } else {
                String bizName = this.mDMContext.getBizName();
                UnifyLog.EventType eventType = UnifyLog.EventType.NET;
                UnifyLog.trace(bizName, DMRequester.TAG, "onSuccess", "", "", eventType, "request: " + DMRequester.this.mRequest.toString());
                if (mtopResponse != null) {
                    UnifyLog.trace(this.mDMContext.getBizName(), DMRequester.TAG, "onSuccess", "", "", eventType, "response: " + mtopResponse.getDataJsonObject());
                }
            }
            TimeProfileUtil.end("DMRequester-" + DMRequester.this.mRequest.getApiName(), "DMRequester onSuccess: " + DMRequester.this.mRequest.getApiName());
            TimeProfileUtil.stage(TimeProfileUtil.KEY_ULTRON_PROFILE, "onSucess: " + DMRequester.this.mRequest.getApiName());
            if (this.mDMContext.isCacheData()) {
                this.mDMContext.reset();
                this.mDMContext.setCacheData(false);
            }
            try {
                try {
                    if (this.mOuterCallback.isDealDataOuter(i, mtopResponse, obj)) {
                        return;
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
            }
            TimeProfileUtil.stage(TimeProfileUtil.KEY_ULTRON_PROFILE, "isDealDataOuter");
            DMRequester dMRequester = DMRequester.this;
            if (!dMRequester.mSubmit) {
                if (dMRequester.isFromPurchase) {
                    TimeTrace.beginSection(TimeTrace.STAGE_PROCESS_DATA_ULTRON);
                }
                ParseResponseHelper parseResponseHelper = new ParseResponseHelper(this.mDMContext);
                JSONObject jSONObject = (JSONObject) JSON.parseObject(mtopResponse.getBytedata(), JSONObject.class, new Feature[0]);
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                parseResponseHelper.parseProtocolFeatures(jSONObject2);
                if (parseResponseHelper.hasFeature(ProtocolFeatures.FEATURE_CONTAINER_CACHE)) {
                    DMRequester dMRequester2 = DMRequester.this;
                    parseResponseHelper.processCache(dMRequester2.mContext, dMRequester2.bizName, jSONObject2, true, true);
                }
                parseResponseHelper.parseResponse(jSONObject);
                if (DMRequester.this.isFromPurchase) {
                    TimeTrace.endSection(TimeTrace.STAGE_PROCESS_DATA_ULTRON);
                }
                TimeProfileUtil.stage(TimeProfileUtil.KEY_ULTRON_PROFILE, "parse complete");
                try {
                } catch (Throwable th) {
                    UnifyLog.trace(DMRequester.this.bizName, DMRequester.TAG, "submit onSuccess callback error", th.getMessage());
                }
                if (parseResponseHelper.isSuccess()) {
                    this.mOuterCallback.onSuccess(i, mtopResponse, obj, this.mDMContext, parseResponseHelper.getExtraData());
                    DMContext dMContext = this.mDMContext;
                    DMRequester dMRequester3 = DMRequester.this;
                    UMLLUtils.logMtopResponse(dMContext, mtopResponse, dMRequester3.mRequest, true, dMRequester3.getBizParams());
                } else {
                    this.mOuterCallback.onError(i, mtopResponse, obj, true, parseResponseHelper.getExtraData());
                    Map<String, Object> extraData = parseResponseHelper.getExtraData();
                    if (extraData == null) {
                        return;
                    }
                    if (!(extraData.get(ProtocolConst.KEY_PROTOCOL_VERSION) instanceof String)) {
                        return;
                    }
                    try {
                        if (Float.parseFloat((String) r2) > 2.1d) {
                            UmbrellaTracker.commitFailureStability(DMRequester.KEY_FEATURE_DATA_PARSE, DMRequester.this.mRequest.getApiName(), DMRequester.this.mRequest.getVersion(), DMRequester.this.bizName, null, null, "parse response error", "error msg");
                            DMContext dMContext2 = this.mDMContext;
                            DMRequester dMRequester4 = DMRequester.this;
                            UMLLUtils.logMtopResponse(dMContext2, mtopResponse, dMRequester4.mRequest, false, dMRequester4.getBizParams());
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    TimeProfileUtil.stage(TimeProfileUtil.KEY_ULTRON_PROFILE, "callback complete");
                    return;
                }
                TimeProfileUtil.stage(TimeProfileUtil.KEY_ULTRON_PROFILE, "callback complete");
                return;
            }
            try {
                this.mOuterCallback.onSuccess(i, mtopResponse, obj, this.mDMContext, null);
            } catch (Throwable th2) {
                UnifyLog.trace(DMRequester.this.bizName, DMRequester.TAG, "submit onSuccess callback error", th2.getMessage());
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
        public void onSystemError(int i, MtopResponse mtopResponse, Object obj) {
            DMRequester.this.uploadDataForTest(this.mMtopBusiness);
            String bizName = this.mDMContext.getBizName();
            UnifyLog.EventType eventType = UnifyLog.EventType.ERROR;
            UnifyLog.trace(bizName, DMRequester.TAG, "onSystemError", "", "", eventType, "request: " + DMRequester.this.mRequest.toString());
            UnifyLog.trace(this.mDMContext.getBizName(), DMRequester.TAG, "onSystemError", "", "", eventType, "errorCode:" + mtopResponse.getRetCode() + ",errorMsg:" + mtopResponse.getRetMsg() + ",request: " + DMRequester.this.mRequest.toString());
            StringBuilder sb = new StringBuilder();
            sb.append("DMRequester-");
            sb.append(DMRequester.this.mRequest.getApiName());
            TimeProfileUtil.end(sb.toString(), "onSystemError: " + DMRequester.this.mRequest.getApiName());
            this.mDMContext.setCacheData(false);
            try {
                AbsRequestCallback absRequestCallback = this.mOuterCallback;
                if (absRequestCallback != null && !absRequestCallback.isDealDataOuter(i, mtopResponse, obj)) {
                    this.mOuterCallback.onError(i, mtopResponse, obj, false, null);
                }
            } catch (Exception e) {
                UnifyLog.trace(this.mDMContext.getBizName(), DMRequester.TAG, "onSystemError 节点onError回调处理错误出错", "", "", UnifyLog.EventType.ERROR, e.getMessage());
            }
            UmbrellaTracker.commitFailureStability(DMRequester.KEY_FEATURE_REQUEST_ERROR, DMRequester.this.mRequest.getApiName(), DMRequester.this.mRequest.getVersion(), DMRequester.this.bizName, null, null, mtopResponse.getRetCode(), mtopResponse.getRetMsg());
            DMContext dMContext = this.mDMContext;
            DMRequester dMRequester = DMRequester.this;
            UMLLUtils.logMtopResponse(dMContext, mtopResponse, dMRequester.mRequest, false, dMRequester.getBizParams());
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onError(int i, MtopResponse mtopResponse, Object obj) {
            DMRequester.this.uploadDataForTest(this.mMtopBusiness);
            String bizName = this.mDMContext.getBizName();
            UnifyLog.EventType eventType = UnifyLog.EventType.ERROR;
            UnifyLog.trace(bizName, DMRequester.TAG, MessageID.onError, "", "", eventType, "request: " + DMRequester.this.mRequest.toString());
            UnifyLog.trace(this.mDMContext.getBizName(), DMRequester.TAG, MessageID.onError, "", "", eventType, "errorCode:" + mtopResponse.getRetCode() + ",errorMsg:" + mtopResponse.getRetMsg() + ",request: " + DMRequester.this.mRequest.toString());
            StringBuilder sb = new StringBuilder();
            sb.append("DMRequester-");
            sb.append(DMRequester.this.mRequest.getApiName());
            TimeProfileUtil.end(sb.toString(), "onError: " + DMRequester.this.mRequest.getApiName());
            this.mDMContext.setCacheData(false);
            try {
                AbsRequestCallback absRequestCallback = this.mOuterCallback;
                if (absRequestCallback != null && !absRequestCallback.isDealDataOuter(i, mtopResponse, obj)) {
                    this.mOuterCallback.onError(i, mtopResponse, obj, false, null);
                }
            } catch (Exception e) {
                UnifyLog.trace(this.mDMContext.getBizName(), DMRequester.TAG, "onError 节点onError回调处理错误出错", e.getMessage());
            }
            UmbrellaTracker.commitFailureStability(DMRequester.KEY_FEATURE_REQUEST_ERROR, DMRequester.this.mRequest.getApiName(), DMRequester.this.mRequest.getVersion(), DMRequester.this.bizName, null, null, mtopResponse.getRetCode(), mtopResponse.getRetMsg());
            DMContext dMContext = this.mDMContext;
            DMRequester dMRequester = DMRequester.this;
            UMLLUtils.logMtopResponse(dMContext, mtopResponse, dMRequester.mRequest, false, dMRequester.getBizParams());
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteCacheListener
        public void onCached(MtopCacheEvent mtopCacheEvent, BaseOutDo baseOutDo, Object obj) {
            UnifyLog.trace(this.mDMContext.getBizName(), DMRequester.TAG, "onCached", "", "", UnifyLog.EventType.ERROR, "request: " + DMRequester.this.mRequest.toString());
            if (mtopCacheEvent.getMtopResponse() != null) {
                UnifyLog.trace(this.mDMContext.getBizName(), DMRequester.TAG, "onCached", "response: " + mtopCacheEvent.getMtopResponse().getDataJsonObject());
            }
            TimeProfileUtil.stageFromStart("DMRequester-" + DMRequester.this.mRequest.getApiName(), "onCached: " + DMRequester.this.mRequest.getApiName());
            this.mDMContext.setCacheData(true);
            MtopResponse mtopResponse = mtopCacheEvent.getMtopResponse();
            try {
                if (this.mOuterCallback.isDealDataOuter(10000, mtopResponse, obj)) {
                    return;
                }
            } catch (Throwable unused) {
            }
            if (DMRequester.this.mSubmit) {
                try {
                    this.mOuterCallback.onSuccess(10000, mtopResponse, obj, this.mDMContext, null);
                    UMLLUtils.logMtopResponse(this.mDMContext, mtopResponse, null, true, DMRequester.this.getBizParams());
                    return;
                } catch (Throwable th) {
                    UnifyLog.trace(this.mDMContext.getBizName(), DMRequester.TAG, "submit onSuccess callback error", th.getMessage());
                    return;
                }
            }
            ParseResponseHelper parseResponseHelper = new ParseResponseHelper(this.mDMContext);
            parseResponseHelper.parseResponse(mtopResponse);
            try {
                if (parseResponseHelper.isSuccess()) {
                    this.mOuterCallback.onSuccess(10000, mtopResponse, obj, this.mDMContext, parseResponseHelper.getExtraData());
                    UMLLUtils.logMtopResponse(this.mDMContext, mtopResponse, null, true, DMRequester.this.getBizParams());
                } else {
                    parseResponseHelper.addExtraData(DMRequester.KEY_IS_CACHE_DATA, "true");
                    this.mOuterCallback.onError(10000, mtopResponse, obj, true, parseResponseHelper.getExtraData());
                    UMLLUtils.logMtopResponse(this.mDMContext, mtopResponse, null, false, DMRequester.this.getBizParams());
                }
            } catch (Throwable th2) {
                UnifyLog.trace(this.mDMContext.getBizName(), DMRequester.TAG, "submit onSuccess callback error", th2.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getBizParams() {
        if (!(this.mContext instanceof Activity)) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            String[] strArr = {"preBizName"};
            for (int i = 0; i < 1; i++) {
                String str = strArr[i];
                String queryParameter = ((Activity) this.mContext).getIntent().getData().getQueryParameter(str);
                if (queryParameter != null) {
                    map.put(str, queryParameter);
                }
            }
        } catch (Exception unused) {
        }
        return map;
    }

    public class DelegateIRequestCallback extends AbsRequestCallback {
        private IRequestCallback mCallback;

        public DelegateIRequestCallback(IRequestCallback iRequestCallback) {
            this.mCallback = iRequestCallback;
        }

        @Override // com.taobao.android.ultron.datamodel.IRequestCallback
        public void onError(int i, MtopResponse mtopResponse, Object obj, boolean z, Map<String, ?> map) {
            IRequestCallback iRequestCallback = this.mCallback;
            if (iRequestCallback != null) {
                iRequestCallback.onError(i, mtopResponse, obj, false, map);
            }
        }

        @Override // com.taobao.android.ultron.datamodel.IRequestCallback
        public void onSuccess(int i, MtopResponse mtopResponse, Object obj, IDMContext iDMContext, Map<String, ?> map) {
            IRequestCallback iRequestCallback = this.mCallback;
            if (iRequestCallback != null) {
                iRequestCallback.onSuccess(i, mtopResponse, obj, iDMContext, map);
            }
        }
    }

    @Override // com.taobao.android.ultron.datamodel.IDMRequester
    public boolean execute(AbsRequestCallback absRequestCallback) {
        return doExecute(null, absRequestCallback);
    }

    @Override // com.taobao.android.ultron.datamodel.IDMRequester
    public boolean execute(Object obj, AbsRequestCallback absRequestCallback) {
        return doExecute(obj, absRequestCallback);
    }

    @Override // com.taobao.android.ultron.datamodel.IDMRequester
    public boolean execute(IRequestCallback iRequestCallback) {
        return doExecute(null, new DelegateIRequestCallback(iRequestCallback));
    }

    public String getFeature() {
        if (this.mGzip) {
            return HEADER_FEATURE_VAL;
        }
        return "";
    }

    public String getAsyncData() {
        IDMContext iDMContext = this.mDMContext;
        if (iDMContext instanceof DMContext) {
            DMContext dMContext = (DMContext) iDMContext;
            return dMContext.getEngine().asyncRequestData(dMContext, this.mTriggerComponent);
        }
        return "";
    }

    public String getAsyncData(IDMComponent iDMComponent) {
        IDMContext iDMContext = this.mDMContext;
        if (iDMContext instanceof DMContext) {
            DMContext dMContext = (DMContext) iDMContext;
            return dMContext.getEngine().asyncRequestData(dMContext, iDMComponent);
        }
        return "";
    }

    public String getSubmitData() {
        IDMContext iDMContext = this.mDMContext;
        if (iDMContext instanceof DMContext) {
            DMContext dMContext = (DMContext) iDMContext;
            return dMContext.getEngine().submitRequestData(dMContext);
        }
        return "";
    }

    private void updateUltronUploadParams() {
        modifyExParams(this.mParams);
    }

    public static void modifyExParams(Map<String, String> map) {
        BigInteger bigIntegerRemoveFeature;
        JSONObject object = JSON.parseObject(map.get("exParams"));
        if (object == null) {
            object = new JSONObject();
        }
        object.put("ultron_data_record", (Object) "true");
        if (object.containsKey("tradeProtocolFeatures")) {
            try {
                bigIntegerRemoveFeature = new BigInteger(object.getString("tradeProtocolFeatures"));
            } catch (Exception unused) {
                bigIntegerRemoveFeature = null;
            }
            BigInteger bigInteger = ProtocolFeatures.FEATURE_CONTAINER_CACHE;
            if (ProtocolFeatures.hasFeature(bigIntegerRemoveFeature, bigInteger)) {
                bigIntegerRemoveFeature = ProtocolFeatures.removeFeature(bigIntegerRemoveFeature, bigInteger);
            }
            object.put("tradeProtocolFeatures", (Object) bigIntegerRemoveFeature.toString());
        }
        map.put("exParams", object.toJSONString());
    }

    private boolean doExecute(Object obj, AbsRequestCallback absRequestCallback) {
        String str = this.bizName;
        if (str != null && UltronTemplateManager.getNullableInstance(str) == null) {
            new AsyncTask<Void, Void, Void>() { // from class: com.taobao.android.ultron.datamodel.imp.DMRequester.2
                @Override // android.os.AsyncTask
                public Void doInBackground(Void... voidArr) {
                    try {
                        DMRequester dMRequester = DMRequester.this;
                        UltronTemplateManager.getInstance(dMRequester.mContext, dMRequester.bizName);
                        return null;
                    } catch (Throwable th) {
                        UnifyLog.trace(DMRequester.this.mDMContext.getBizName(), DMRequester.TAG, "getInstance", th.getMessage());
                        return null;
                    }
                }
            }.execute(new Void[0]);
        }
        IDMContext iDMContext = this.mDMContext;
        if (!(iDMContext instanceof DMContext)) {
            return false;
        }
        DMContext dMContext = (DMContext) iDMContext;
        if (this.mParams == null) {
            this.mParams = new HashMap();
        }
        if (uploadUltronData) {
            try {
                updateUltronUploadParams();
            } catch (Throwable th) {
                UnifyLog.trace(this.mDMContext.getBizName(), TAG, "doExecute ultron params error", th.getMessage());
            }
        }
        if (this.mAsync) {
            if (this.mGzip) {
                this.mParams.put(HEADER_FEATURE_KEY, HEADER_FEATURE_VAL);
            }
            this.mParams.put("params", dMContext.getEngine().asyncRequestData(dMContext, this.mTriggerComponent));
            JSONObject jSONObject = new JSONObject();
            jSONObject.putAll(this.mParams);
            this.mRequest.setData(jSONObject.toJSONString());
            setRequestDataParams(this.mRequest, this.mParams);
        } else if (this.mSubmit) {
            if (this.mGzip) {
                this.mParams.put(HEADER_FEATURE_KEY, HEADER_FEATURE_VAL);
            }
            this.mParams.put("params", dMContext.getEngine().submitRequestData(dMContext));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putAll(this.mParams);
            this.mRequest.setData(jSONObject2.toJSONString());
            setRequestDataParams(this.mRequest, this.mParams);
        } else {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putAll(this.mParams);
            this.mRequest.setData(jSONObject3.toJSONString());
            setRequestDataParams(this.mRequest, this.mParams);
        }
        MtopBusiness mtopBusinessBuild = MtopBusiness.build(this.mRequest);
        if (this.mUseWua) {
            mtopBusinessBuild.useWua();
        }
        if (this.mPostMethod) {
            mtopBusinessBuild.reqMethod(MethodEnum.POST);
        }
        String str2 = this.mDomain;
        if (str2 != null) {
            mtopBusinessBuild.setCustomDomain(str2);
        }
        int i = this.mBizId;
        if (-1 != i) {
            mtopBusinessBuild.setBizId(i);
        }
        String str3 = this.mUnitStrategy;
        if (str3 != null) {
            mtopBusinessBuild.setUnitStrategy(str3);
        }
        Map<String, String> map = this.mRequestHeaders;
        if (map != null) {
            mtopBusinessBuild.mtopProp.setRequestHeaders(map);
        }
        if (obj != null) {
            mtopBusinessBuild.reqContext(obj);
        }
        mtopBusinessBuild.setErrorNotifyAfterCache(true);
        Response response = new Response(absRequestCallback, dMContext, mtopBusinessBuild);
        if (this.mResponseClazz == null) {
            mtopBusinessBuild.addListener((MtopListener) response).startRequest();
        } else {
            mtopBusinessBuild.addListener((MtopListener) response).startRequest(this.mResponseClazz);
        }
        TimeProfileUtil.start("DMRequester-" + this.mRequest.getApiName(), "begin request: " + this.mRequest.getApiName());
        UMLLUtils.logMtopReq(this.mDMContext, this.mRequest);
        if (this.isFromPurchase) {
            TimeTrace.endSection(TimeTrace.STAGE_BEFORE_NETWORK);
            TimeTrace.beginSection(TimeTrace.STAGE_NETWORK);
        }
        return true;
    }

    private void setRequestDataParams(MtopRequest mtopRequest, Map<String, String> map) {
        if (mtopRequest != null) {
            mtopRequest.dataParams = map;
        }
    }
}
