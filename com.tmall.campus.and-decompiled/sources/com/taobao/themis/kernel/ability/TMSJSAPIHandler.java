package com.taobao.themis.kernel.ability;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.ability.base.ApiContext;
import com.taobao.themis.kernel.ability.callback.AbilityCallback;
import com.taobao.themis.kernel.ability.callback.AbilityResponse;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.executor.ExecutorType;
import com.taobao.themis.kernel.executor.IExecutorService;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.logger.TMSRemoteLoggerKt;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.monitor.TMSMonitorUtils;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.utils.JSONExt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* JADX INFO: loaded from: classes7.dex */
public class TMSJSAPIHandler implements Serializable {
    public static final String DOMAIN_KEY = "__canalDomain";
    public static final String DOMAIN_WIDGET_FRAMEWORK = "widgetFramework";
    private static final String TAG = "TMSAbilityHandler";
    private volatile boolean mActive = true;
    private ITMSPage mPage;
    private static List<String> ARRAY_BUFFER_API_LIST = new ArrayList();
    public static final Map<String, Long> API_CALL_TIME_MAP = new ConcurrentHashMap();

    public interface CallTMSAbilityCallback {
        void onCallBack(JSONObject jSONObject);
    }

    static {
        ARRAY_BUFFER_API_LIST.add("readFile");
    }

    public TMSJSAPIHandler(ITMSPage iTMSPage) {
        this.mPage = iTMSPage;
    }

    public void callTMSAbilityAsync(String str, @NonNull JSONObject jSONObject, CallTMSAbilityCallback callTMSAbilityCallback) {
        try {
            if (this.mActive && this.mPage != null) {
                if (TextUtils.equals("internalAPI", str)) {
                    str = jSONObject.getString("method");
                    jSONObject = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.PARAM);
                }
                if (TextUtils.isEmpty(str)) {
                    TMSLogger.m78603e(TAG, "invalid param, api name is null");
                    return;
                }
                TMSLogger.m78602d(TAG, "api name: " + str);
                String strGenerateSubTraceId = TMSRemoteLogger.generateSubTraceId(TMSRemoteLoggerKt.getLogTraceId(this.mPage));
                onInvoke(strGenerateSubTraceId, str, false, jSONObject);
                TMSAbilityManager.getInstance().callAsync(this.mPage, str, jSONObject, new ApiContext.Builder().setTraceId(strGenerateSubTraceId).setNeedPermission(!TextUtils.equals("internalAPI", str)).setActivity(this.mPage.getInstance().getActivity()).setInvokePage(this.mPage).setSource(isCallFromFramework(jSONObject) ? ApiContext.Source.FRAMEWORK : ApiContext.Source.INSTANCE).build(), new AbilityCallback(strGenerateSubTraceId, str, jSONObject, callTMSAbilityCallback) { // from class: com.taobao.themis.kernel.ability.TMSJSAPIHandler.1
                    public final /* synthetic */ String val$callbackId;
                    public final /* synthetic */ String val$finalApiName;
                    public final /* synthetic */ JSONObject val$finalParams;

                    @Override // com.taobao.themis.kernel.ability.callback.AbilityCallback
                    public void onCallback(AbilityResponse abilityResponse, boolean z) {
                        ITMSPage iTMSPage = TMSJSAPIHandler.this.mPage;
                        if (!TMSJSAPIHandler.this.mActive || iTMSPage == null || abilityResponse == null) {
                            return;
                        }
                        TMSJSAPIHandler.this.onCallback(this.val$callbackId, this.val$finalApiName, abilityResponse);
                        JSONObject data = abilityResponse.getData();
                        String string = this.val$finalParams.getString("action");
                        if (data != null && string != null && TMSJSAPIHandler.ARRAY_BUFFER_API_LIST.contains(string) && data.containsKey("dataType") && data.containsKey("data") && TextUtils.equals(AtomString.ATOM_ArrayBuffer.toLowerCase(), data.getString("dataType").toLowerCase()) && TMSInstanceExtKt.isMiniGame(iTMSPage.getInstance())) {
                            data.getBytes("data");
                            data.remove("data");
                            throw null;
                        }
                        throw null;
                    }
                });
            }
        } catch (Throwable unused) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", (Object) Boolean.FALSE);
            try {
                callTMSAbilityCallback.onCallBack(jSONObject2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    private boolean isCallFromFramework(JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.containsKey(DOMAIN_KEY)) {
            return false;
        }
        return DOMAIN_WIDGET_FRAMEWORK.equals(jSONObject.getString(DOMAIN_KEY));
    }

    public JSONObject callTMSAbilitySync(String str, @NonNull JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (this.mActive && this.mPage != null) {
            if (TextUtils.equals("internalAPI", str)) {
                str = jSONObject.getString("method");
                jSONObject = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.PARAM);
            }
            JSONObject jSONObject3 = jSONObject;
            String strGenerateSubTraceId = TMSRemoteLogger.generateSubTraceId(TMSRemoteLoggerKt.getLogTraceId(this.mPage));
            if (TextUtils.isEmpty(str)) {
                TMSLogger.m78603e(TAG, "invalid param, api name is null");
                return jSONObject2;
            }
            TMSLogger.m78602d(TAG, "api name: " + str);
            onInvoke(strGenerateSubTraceId, str, true, jSONObject3);
            ApiContext.Builder source = new ApiContext.Builder().setTraceId(strGenerateSubTraceId).setActivity(this.mPage.getInstance().getActivity()).setInvokePage(this.mPage).setSource(isCallFromFramework(jSONObject3) ? ApiContext.Source.FRAMEWORK : ApiContext.Source.INSTANCE);
            if (TMSConfigUtils.enableOptGMSyncAPI()) {
                source.setNeedSync(true);
            }
            AbilityResponse abilityResponseCallSync = TMSAbilityManager.getInstance().callSync(this.mPage, str, jSONObject3, source.build(), C3774b.f5560a);
            jSONObject2.putAll(abilityResponseCallSync.getData());
            onCallback(strGenerateSubTraceId, str, abilityResponseCallSync);
        }
        return jSONObject2;
    }

    private void onInvoke(String str, String str2, boolean z, JSONObject jSONObject) {
        ITMSPage iTMSPage = this.mPage;
        API_CALL_TIME_MAP.put(str, Long.valueOf(System.currentTimeMillis()));
        if (iTMSPage != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("action", (Object) jSONObject.getString("action"));
                jSONObject2.put("name", (Object) str2);
                jSONObject2.put("sync", (Object) Boolean.valueOf(z));
                jSONObject2.put("params", (Object) jSONObject);
                JSONObject jSONObject3 = new JSONObject();
                if (jSONObject.getString("api") != null) {
                    jSONObject3.put("api", (Object) jSONObject.getString("api"));
                }
                if (jSONObject.getString("url") != null) {
                    jSONObject3.put("url", (Object) jSONObject.getString("url"));
                }
                jSONObject2.put("extra", (Object) jSONObject3);
                TMSRemoteLogger.m78617i("Themis/JSBridge", "ON_INVOKE", TMSRemoteLoggerKt.getLogTraceId(iTMSPage), str, jSONObject2);
            } catch (Throwable th) {
                TMSLogger.m78604e(TAG, "", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCallback(String str, final String str2, final AbilityResponse abilityResponse) {
        final ITMSPage iTMSPage = this.mPage;
        if (iTMSPage == null || abilityResponse == null) {
            return;
        }
        if ("fsManage".equals(str2)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", (Object) Boolean.valueOf(abilityResponse.isSuccess()));
            jSONObject.put("errorCode", (Object) abilityResponse.getErrorCode());
            jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) abilityResponse.getErrorMsg());
            TMSRemoteLogger.m78617i("Themis/JSBridge", "ON_CALLBACK", TMSRemoteLoggerKt.getLogTraceId(iTMSPage), str, JSONExt.buildJSONObject(new Pair("response", jSONObject)));
        } else {
            TMSRemoteLogger.m78617i("Themis/JSBridge", "ON_CALLBACK", TMSRemoteLoggerKt.getLogTraceId(iTMSPage), str, JSONExt.buildJSONObject(new Pair("response", abilityResponse.getData())));
        }
        Long l = API_CALL_TIME_MAP.get(str);
        if (l == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
        ((IExecutorService) TMSAdapterManager.getNotNull(IExecutorService.class)).getExecutor(ExecutorType.IDLE).execute(new Runnable() { // from class: com.taobao.themis.kernel.ability.TMSJSAPIHandler.2
            @Override // java.lang.Runnable
            public void run() {
                TMSMonitorUtils.commitAPIMonitor(iTMSPage.getInstance(), str2, abilityResponse.isSuccess(), jCurrentTimeMillis, abilityResponse.getErrorCode(), abilityResponse.getErrorMsg());
            }
        });
    }

    public void terminal() {
        this.mActive = false;
        this.mPage = null;
        API_CALL_TIME_MAP.clear();
    }
}
