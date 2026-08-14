package com.taobao.android.dinamicx.monitor;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.SimplePipelineMonitorMap;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.template.DXTemplateStorageManager;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.thread.DXMonitorRunnable;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes6.dex */
public class DXAppMonitor {
    private static final String APM_VIEW_INVALID = "invalid_view";
    private static final String APM_VIEW_VALID = "valid_view";
    private static IDXAppMonitor dxAppMonitor;
    private static final int APM_VIEW_TOKEN = C19660R.id.apm_view_token;
    private static int monitorLevel = 0;

    public static void setDxAppMonitor(IDXAppMonitor iDXAppMonitor) {
        dxAppMonitor = iDXAppMonitor;
    }

    public static void setMonitorLevel(int i) {
        monitorLevel = i;
    }

    public static void setApmViewValid(View view) {
        setApmViewTag(view, APM_VIEW_VALID);
    }

    public static void setApmViewInvalid(View view) {
        setApmViewTag(view, APM_VIEW_INVALID);
    }

    private static void setApmViewTag(View view, Object obj) {
        if (view == null) {
            return;
        }
        view.setTag(APM_VIEW_TOKEN, obj);
    }

    public static void trackerPerform(int i, @NonNull String str, String str2, @NonNull String str3, DXTemplateItem dXTemplateItem, Map<String, String> map, double d, boolean z) {
        if (DXABGlobalManager.isLowPhoneOptimizeCloseAppMonitor()) {
            return;
        }
        trackerAppMonitorPerform(i, str, str2, str3, dXTemplateItem, map, d, z);
        if (!DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
            trackerUmSuccess(i, str, str2, str3, dXTemplateItem, map, d);
        }
        RuntimeProfilingInfoCollector.getInstance().collectPerformanceInfo(i, str, str2, str3, dXTemplateItem, d);
    }

    public static void trackerPerformWithRenderTemplate(int i, @NonNull String str, String str2, @NonNull String str3, DXTemplateItem dXTemplateItem, Map<String, String> map, double d, boolean z) {
        if (DXABGlobalManager.isLowPhoneCloseWithPerfMonitor()) {
            return;
        }
        trackerAppMonitorPerform(i, str, str2, str3, dXTemplateItem, map, d, z);
        if (!DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
            trackerUmSuccess(i, str, str2, str3, dXTemplateItem, map, d);
        }
        RuntimeProfilingInfoCollector.getInstance().collectPerformanceInfo(i, str, str2, str3, dXTemplateItem, d);
    }

    public static void trackerPerformForSimplePipeline(int i, @NonNull final String str, final String str2, @NonNull final String str3, final DXTemplateItem dXTemplateItem, final SimplePipelineMonitorMap simplePipelineMonitorMap, final double d, final boolean z) {
        if (DXABGlobalManager.isLowPhoneOptimizeCloseAppMonitor()) {
            return;
        }
        try {
            if (DXABGlobalManager.isLowPhoneOptimizeCloseAppMonitor()) {
                return;
            }
            if (monitorLevel != i && 2 != i) {
                return;
            } else {
                DXRunnableManager.runForMonitor(new DXMonitorRunnable() { // from class: com.taobao.android.dinamicx.monitor.DXAppMonitor.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (str3 == null) {
                            return;
                        }
                        DXLog.performLog(str2, "[" + str + "]：" + str2 + "性能埋点: " + str3 + ResponseProtocolType.COMMENT + (d / 1000000.0d) + "ms templateinfo: " + (dXTemplateItem == null ? "" : dXTemplateItem.name + "_:" + dXTemplateItem.version));
                        if (DXAppMonitor.dxAppMonitor == null) {
                            return;
                        }
                        HashMap map = new HashMap();
                        for (Map.Entry<String, Object> entry : simplePipelineMonitorMap.getExtraParamMap().entrySet()) {
                            map.put(entry.getKey(), String.valueOf(entry.getValue()));
                        }
                        Iterator<Map.Entry<String, Long>> it = simplePipelineMonitorMap.getConsumeTimeMap().entrySet().iterator();
                        while (it.hasNext()) {
                            map.put(it.next().getKey(), String.valueOf(r3.getValue().longValue() / 1000000.0f));
                        }
                        if (DXAppMonitor.getFailSampleResult(dXTemplateItem) && !DinamicXEngine.isDebug()) {
                            JSONObject jSONObjectCreateArg = DXAppMonitor.createArg(str, str2, str3, dXTemplateItem, map);
                            jSONObjectCreateArg.put(DXMonitorConstant.DX_MONITOR_CONSUMING_TIME, (Object) String.valueOf(d / 1000000.0d));
                            DXAppMonitor.dxAppMonitor.alarm_commitSuccess(DXMonitorConstant.DX_MONITOR_PAGE, "DinamicX", jSONObjectCreateArg.toString());
                            if (d > 0.0d) {
                                DXAppMonitor.dxAppMonitor.counter_commit(DXMonitorConstant.DX_MONITOR_PAGE, "DinamicX", jSONObjectCreateArg.toString(), d / 1000000.0d);
                            }
                        }
                        if (z) {
                            DXRemoteLog.remoteLogi("DinamicX", "DinamicX", DXAppMonitor.buildRemoteLogContent(str, str3, dXTemplateItem, map, ""));
                        }
                    }
                });
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
        if (!DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
            if (DXABGlobalManager.isLowPhoneOptimizeCloseAppMonitor()) {
                return;
            } else {
                DXUmbrellaUtil.commitSuccessForSimplePipeline(i, str, str2, str3, dXTemplateItem, simplePipelineMonitorMap);
            }
        }
        RuntimeProfilingInfoCollector.getInstance().collectPerformanceInfo(i, str, str2, str3, dXTemplateItem, d);
    }

    private static void trackerUmSuccess(int i, @NonNull String str, String str2, @NonNull String str3, DXTemplateItem dXTemplateItem, Map<String, String> map, double d) {
        if (DXABGlobalManager.isLowPhoneOptimizeCloseAppMonitor()) {
            return;
        }
        DXUmbrellaUtil.commitSuccess(i, str, str2, str3, dXTemplateItem, map, d);
    }

    private static void trackerAppMonitorPerform(int i, @NonNull final String str, final String str2, @NonNull final String str3, final DXTemplateItem dXTemplateItem, final Map<String, String> map, final double d, final boolean z) {
        try {
            if (monitorLevel == i || 2 == i) {
                DXRunnableManager.runForMonitor(new DXMonitorRunnable() { // from class: com.taobao.android.dinamicx.monitor.DXAppMonitor.2
                    @Override // java.lang.Runnable
                    public void run() {
                        String str4;
                        if (str3 == null) {
                            return;
                        }
                        if (dXTemplateItem == null) {
                            str4 = "";
                        } else {
                            str4 = dXTemplateItem.name + "_:" + dXTemplateItem.version;
                        }
                        if (DXMonitorConstant.DX_MONITOR_SERVICE_ID_DETAIL_RENDER_CREATE_VIEW_ONCE.equals(str3) || DXMonitorConstant.DX_MONITOR_SERVICE_ID_DETAIL_RENDER_RENDER_VIEW_ONCE.equals(str3)) {
                            Map map2 = map;
                            if (map2 != null && map2.containsKey(DXMonitorConstant.DX_MONITOR_SERVICE_ID_KEY_VIEW_SIMPLE_NAME)) {
                                DXLog.performLog(str2, "[" + str + "]：" + str2 + "性能埋点: " + str3 + ": [" + ((String) map.get(DXMonitorConstant.DX_MONITOR_SERVICE_ID_KEY_VIEW_SIMPLE_NAME)) + "]:" + (d / 1000000.0d) + "ms templateinfo: " + str4);
                            }
                        } else {
                            DXLog.performLog(str2, "[" + str + "]：" + str2 + "性能埋点: " + str3 + ResponseProtocolType.COMMENT + (d / 1000000.0d) + "ms templateinfo: " + str4);
                        }
                        if (DXAppMonitor.dxAppMonitor == null) {
                            return;
                        }
                        if (DXAppMonitor.getFailSampleResult(dXTemplateItem) && !DinamicXEngine.isDebug()) {
                            JSONObject jSONObjectCreateArg = DXAppMonitor.createArg(str, str2, str3, dXTemplateItem, map);
                            jSONObjectCreateArg.put(DXMonitorConstant.DX_MONITOR_CONSUMING_TIME, (Object) String.valueOf(d / 1000000.0d));
                            DXAppMonitor.dxAppMonitor.alarm_commitSuccess(DXMonitorConstant.DX_MONITOR_PAGE, "DinamicX", jSONObjectCreateArg.toString());
                            if (d > 0.0d) {
                                DXAppMonitor.dxAppMonitor.counter_commit(DXMonitorConstant.DX_MONITOR_PAGE, "DinamicX", jSONObjectCreateArg.toString(), d / 1000000.0d);
                            }
                        }
                        if (z) {
                            DXRemoteLog.remoteLogi("DinamicX", "DinamicX", DXAppMonitor.buildRemoteLogContent(str, str3, dXTemplateItem, map, ""));
                        }
                    }
                });
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void trackerAsyncRender(int i, @NonNull final String str, final String str2, @NonNull final String str3, final Map<String, String> map) {
        try {
            if (monitorLevel != i) {
                return;
            }
            DXRunnableManager.runForMonitor(new DXMonitorRunnable() { // from class: com.taobao.android.dinamicx.monitor.DXAppMonitor.3
                @Override // java.lang.Runnable
                public void run() {
                    if (!DXAppMonitor.getFailSampleResult(null) || DinamicXEngine.isDebug()) {
                        return;
                    }
                    DXAppMonitor.createArg(str, str2, str3, null, map);
                }
            });
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void trackerError(String str, DXTemplateItem dXTemplateItem, String str2, String str3, int i, String str4) {
        try {
            if (DXABGlobalManager.isLowPhoneOptimizeCloseAppMonitor()) {
                return;
            }
            DXError dXError = new DXError(str);
            dXError.dxTemplateItem = dXTemplateItem;
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(str2, str3, i);
            dXErrorInfo.reason = str4;
            dXError.dxErrorInfoList.add(dXErrorInfo);
            trackerError(dXError);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void trackerError(DXRuntimeContext dXRuntimeContext, String str, String str2, int i, String str3) {
        try {
            if (DXABGlobalManager.isLowPhoneOptimizeCloseAppMonitor()) {
                return;
            }
            DXError dXError = new DXError(dXRuntimeContext.getBizType());
            if (dXRuntimeContext.getDxError() != null) {
                dXError.setErrorId(dXRuntimeContext.getDxError().getErrorId());
            }
            dXError.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(str, str2, i);
            dXErrorInfo.reason = str3;
            dXError.dxErrorInfoList.add(dXErrorInfo);
            trackerError(dXError);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public static void trackerError(@NonNull DXError dXError) {
        if (DXABGlobalManager.isLowPhoneOptimizeCloseAppMonitor()) {
            return;
        }
        trackerError(dXError, false);
    }

    public static void trackerError(@NonNull DXError dXError, boolean z) {
        if (DXABGlobalManager.isLowPhoneOptimizeCloseAppMonitor()) {
            return;
        }
        trackerAppMonitorError(dXError, z);
        if (!DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
            trackerUmbrellaError(dXError, z);
        }
        RuntimeProfilingInfoCollector.getInstance().collectErrorInfo(dXError, z);
    }

    private static void trackerUmbrellaError(@NonNull DXError dXError, boolean z) {
        DXUmbrellaUtil.commitError(dXError, z);
    }

    private static void trackerAppMonitorError(@NonNull final DXError dXError, final boolean z) {
        List<DXError.DXErrorInfo> list;
        try {
            if (!DXABGlobalManager.isLowPhoneOptimizeCloseAppMonitor() && dxAppMonitor != null && dXError != null && dXError.biztype != null && (list = dXError.dxErrorInfoList) != null && list.size() > 0) {
                DXRunnableManager.runForMonitor(new DXMonitorRunnable() { // from class: com.taobao.android.dinamicx.monitor.DXAppMonitor.4
                    @Override // java.lang.Runnable
                    public void run() {
                        DXError dXError2 = dXError;
                        String str = dXError2.biztype;
                        List<DXError.DXErrorInfo> list2 = dXError2.dxErrorInfoList;
                        int size = list2.size();
                        for (int i = 0; i < size; i++) {
                            DXError.DXErrorInfo dXErrorInfo = list2.get(i);
                            if (dXErrorInfo != null && !TextUtils.isEmpty(dXErrorInfo.serviceId)) {
                                if (dXErrorInfo.extraParams == null) {
                                    dXErrorInfo.extraParams = new HashMap();
                                }
                                dXErrorInfo.extraParams.put("eventId", dXError.getErrorId());
                                if (z) {
                                    dXErrorInfo.featureType = DXMonitorConstant.DX_MONITOR_SIMPLE_PIPELINE + dXErrorInfo.featureType;
                                }
                                DXAppMonitor.trackerError(str, dXError.dxTemplateItem, dXErrorInfo.featureType, dXErrorInfo.serviceId, dXErrorInfo.extraParams, dXErrorInfo.code, dXErrorInfo.reason, dXErrorInfo.timeStamp, dXErrorInfo.needTLog);
                            }
                        }
                    }
                });
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void trackerError(@NonNull String str, DXTemplateItem dXTemplateItem, String str2, @NonNull String str3, Map<String, String> map, int i, String str4, long j, boolean z) {
        if (DXABGlobalManager.isLowPhoneOptimizeCloseAppMonitor()) {
            return;
        }
        JSONObject jSONObjectCreateArg = createArg(str, str2, str3, dXTemplateItem, map);
        if (jSONObjectCreateArg != null) {
            jSONObjectCreateArg.put("timeStamp", (Object) Long.valueOf(j));
            if (str4 != null) {
                jSONObjectCreateArg.put(MediationConstant.KEY_ERROR_MSG, (Object) str4);
            }
        }
        if (!DinamicXEngine.isDebug()) {
            dxAppMonitor.alarm_commitFail(DXMonitorConstant.DX_MONITOR_PAGE, "DinamicX", jSONObjectCreateArg.toJSONString(), i + "", str4);
        }
        String strBuildRemoteLogContent = buildRemoteLogContent(str, str3, dXTemplateItem, map, "errorCode:" + i + "_errorMsg:" + str4);
        if (z) {
            DXRemoteLog.remoteLoge("DinamicX", "DinamicX", strBuildRemoteLogContent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String buildRemoteLogContent(String str, String str2, DXTemplateItem dXTemplateItem, Map<String, String> map, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(str);
        sb.append("]:");
        sb.append(str2);
        sb.append("|");
        JSONObject jSONObject = new JSONObject();
        if (dXTemplateItem != null) {
            jSONObject.put("template", (Object) dXTemplateItem.name);
            jSONObject.put("version", (Object) Long.valueOf(dXTemplateItem.version));
        }
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), (Object) entry.getValue());
            }
        }
        if (str3 != null) {
            jSONObject.put("error", (Object) str3);
        }
        sb.append(jSONObject.toJSONString());
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject createArg(String str, String str2, @NonNull String str3, DXTemplateItem dXTemplateItem, Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ProtocolConst.KEY_BIZNAME, (Object) "DinamicX");
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("sceneName", (Object) str);
        }
        if (!TextUtils.isEmpty(str3)) {
            jSONObject.put(Constants.KEY_SERVICE_ID, (Object) str3);
        } else {
            jSONObject.put(Constants.KEY_SERVICE_ID, (Object) DXMonitorConstant.DX_DEFAULT_SERVICE_ID);
        }
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put("featureType", (Object) str2);
        }
        jSONObject.put("version", (Object) getVersion());
        jSONObject.put("samplingRate", (Object) "1.0");
        if (dXTemplateItem != null) {
            if (!TextUtils.isEmpty(dXTemplateItem.name)) {
                jSONObject.put(DXTemplateStorageManager.CONFIG_KEY_TEMPLATE_NAME, (Object) dXTemplateItem.name);
            }
            jSONObject.put("templateVersion", (Object) (dXTemplateItem.version + ""));
            if (!TextUtils.isEmpty(dXTemplateItem.templateUrl)) {
                jSONObject.put("templateUrl", (Object) dXTemplateItem.templateUrl);
            }
            jSONObject.put("templateType", (Object) Integer.valueOf(dXTemplateItem.getTemplateType()));
        }
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                    jSONObject.put(entry.getKey(), (Object) entry.getValue());
                }
            }
        }
        return jSONObject;
    }

    private static StringBuilder appendStr(StringBuilder sb, String str, String str2) {
        if (sb == null) {
            sb = new StringBuilder();
        }
        if (sb.length() > 0) {
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        sb.append(String.format("%s=%s", str, str2));
        return sb;
    }

    public static String getFeatureType(String str) {
        int iIndexOf;
        return (TextUtils.isEmpty(str) || !str.contains("_") || (iIndexOf = str.indexOf("_")) <= 0) ? "" : str.substring(0, iIndexOf);
    }

    private static String getVersion() {
        return DXMonitorConstant.DX_MONITOR_VERSION;
    }

    public static int getMonitorLevel() {
        return monitorLevel;
    }

    public static boolean getFailSampleResult(DXTemplateItem dXTemplateItem) {
        double dDoubleValue = DXConfigCenter.getDxAppMonitorSample().doubleValue();
        if (dXTemplateItem != null && DXConfigCenter.isTargetPerformanceTemplates(dXTemplateItem.name)) {
            dDoubleValue = DXConfigCenter.getTargetPerformanceTemplateSample().doubleValue();
        }
        return dDoubleValue > Math.random();
    }

    @NonNull
    public static Map<String, String> getConsumingTimeMap(float f) {
        return new HashMap<String, String>(f) { // from class: com.taobao.android.dinamicx.monitor.DXAppMonitor.5
            final /* synthetic */ float val$consumingTime;

            {
                this.val$consumingTime = f;
                put(DXMonitorConstant.DX_MONITOR_CONSUMING_TIME, String.valueOf(f / 1000000.0f));
            }
        };
    }
}
