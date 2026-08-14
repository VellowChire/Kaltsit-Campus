package com.taobao.android.dinamicx.monitor;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.SimplePipelineMonitorMap;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.template.DXTemplateStorageManager;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.thread.DXMonitorRunnable;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXUmbrellaUtil {
    private static final String FEATURE_END = "_umbrella2";
    private static DXAbsUmbrella umbrellaImpl;

    public static void setUmbrellaImpl(DXAbsUmbrella dXAbsUmbrella) {
        umbrellaImpl = dXAbsUmbrella;
    }

    public static void commitSuccess(int i, @NonNull final String str, final String str2, @NonNull final String str3, final DXTemplateItem dXTemplateItem, final Map<String, String> map, double d) {
        if (umbrellaImpl == null) {
            return;
        }
        DXRunnableManager.runForMonitor(new DXMonitorRunnable() { // from class: com.taobao.android.dinamicx.monitor.DXUmbrellaUtil.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String strBuildFeatureType = DXUmbrellaUtil.buildFeatureType(str2);
                    String str4 = str3;
                    String version = DXUmbrellaUtil.getVersion();
                    String str5 = str;
                    DXUmbrellaUtil.umbrellaImpl.commitSuccess(str2, str4, version, "DinamicX", str5, DXUmbrellaUtil.createArg(str5, strBuildFeatureType, str3, dXTemplateItem, map));
                } catch (Throwable th) {
                    DXExceptionUtil.printStack(th);
                }
            }
        });
    }

    public static void commitSuccessForSimplePipeline(int i, @NonNull final String str, final String str2, @NonNull final String str3, final DXTemplateItem dXTemplateItem, final SimplePipelineMonitorMap simplePipelineMonitorMap) {
        if (umbrellaImpl == null) {
            return;
        }
        DXRunnableManager.runForMonitor(new DXMonitorRunnable() { // from class: com.taobao.android.dinamicx.monitor.DXUmbrellaUtil.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String strBuildFeatureType = DXUmbrellaUtil.buildFeatureType(str2);
                    String str4 = str3;
                    String version = DXUmbrellaUtil.getVersion();
                    String str5 = str;
                    HashMap map = new HashMap();
                    for (Map.Entry<String, Object> entry : simplePipelineMonitorMap.getExtraParamMap().entrySet()) {
                        map.put(entry.getKey(), String.valueOf(entry.getValue()));
                    }
                    Iterator<Map.Entry<String, Long>> it = simplePipelineMonitorMap.getConsumeTimeMap().entrySet().iterator();
                    while (it.hasNext()) {
                        map.put(it.next().getKey(), String.valueOf(r7.getValue().longValue() / 1000000.0f));
                    }
                    DXUmbrellaUtil.umbrellaImpl.commitSuccess(str2, str4, version, "DinamicX", str5, DXUmbrellaUtil.createArg(str, strBuildFeatureType, str3, dXTemplateItem, map));
                } catch (Throwable th) {
                    DXExceptionUtil.printStack(th);
                }
            }
        });
    }

    public static void commitError(final DXError dXError, final boolean z) {
        if (umbrellaImpl == null) {
            return;
        }
        DXRunnableManager.runForMonitor(new DXMonitorRunnable() { // from class: com.taobao.android.dinamicx.monitor.DXUmbrellaUtil.3
            @Override // java.lang.Runnable
            public void run() {
                List<DXError.DXErrorInfo> list;
                try {
                    DXError dXError2 = dXError;
                    if (dXError2 != null && (list = dXError2.dxErrorInfoList) != null && !list.isEmpty()) {
                        int size = dXError.dxErrorInfoList.size();
                        int i = size - 1;
                        for (int i2 = 0; i2 < size; i2++) {
                            DXError.DXErrorInfo dXErrorInfo = dXError.dxErrorInfoList.get(i2);
                            if (dXErrorInfo != null) {
                                if (z) {
                                    dXErrorInfo.featureType = DXMonitorConstant.DX_MONITOR_SIMPLE_PIPELINE + dXErrorInfo.featureType;
                                }
                                if (i2 == i) {
                                    DXError dXError3 = dXError;
                                    DXUmbrellaUtil.logError(dXError3.biztype, dXError3.dxTemplateItem, dXErrorInfo);
                                    DXError dXError4 = dXError;
                                    DXUmbrellaUtil.commitFail(dXError4.biztype, dXError4.dxTemplateItem, dXErrorInfo);
                                    return;
                                }
                                DXError dXError5 = dXError;
                                DXUmbrellaUtil.logError(dXError5.biztype, dXError5.dxTemplateItem, dXErrorInfo);
                            }
                        }
                    }
                } catch (Throwable th) {
                    DXExceptionUtil.printStack(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void commitFail(String str, DXTemplateItem dXTemplateItem, DXError.DXErrorInfo dXErrorInfo) {
        if (dXErrorInfo == null) {
            return;
        }
        String strBuildFeatureType = buildFeatureType(dXErrorInfo.featureType);
        String str2 = dXErrorInfo.serviceId;
        String version = getVersion();
        Map<String, String> mapCreateArg = createArg(str, strBuildFeatureType, dXErrorInfo.serviceId, dXTemplateItem, dXErrorInfo.extraParams);
        String str3 = "" + dXErrorInfo.code;
        String str4 = dXErrorInfo.reason;
        if (mapCreateArg != null) {
            mapCreateArg.put(MediationConstant.KEY_ERROR_MSG, str4);
            mapCreateArg.put("errorCode", str3);
        }
        umbrellaImpl.commitFailure(strBuildFeatureType, str2, version, "DinamicX", str, mapCreateArg, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logError(String str, DXTemplateItem dXTemplateItem, DXError.DXErrorInfo dXErrorInfo) {
        if (dXErrorInfo == null) {
            return;
        }
        String strBuildFeatureType = buildFeatureType(dXErrorInfo.featureType);
        String str2 = "" + dXErrorInfo.code;
        String str3 = dXErrorInfo.reason;
        Map<String, Object> mapBuildUmDimMap = buildUmDimMap(dXTemplateItem, dXErrorInfo);
        HashMap map = new HashMap();
        Map<String, String> mapCreateArg = createArg(str, strBuildFeatureType, dXErrorInfo.serviceId, dXTemplateItem, dXErrorInfo.extraParams);
        if (mapCreateArg != null) {
            mapCreateArg.put(MediationConstant.KEY_ERROR_MSG, str3);
            mapCreateArg.put("errorCode", str2);
        }
        map.put("args", mapCreateArg);
        umbrellaImpl.logError("DinamicX", str, strBuildFeatureType, null, str2, str3, mapBuildUmDimMap, map);
    }

    private static Map<String, Object> buildUmDimMap(DXTemplateItem dXTemplateItem, DXError.DXErrorInfo dXErrorInfo) {
        HashMap map = new HashMap();
        if (dXTemplateItem != null) {
            map.put(DXUmDimKeyConstant.UMB_21, dXTemplateItem.name);
            map.put(DXUmDimKeyConstant.UMB_22, Long.valueOf(dXTemplateItem.version));
            map.put(DXUmDimKeyConstant.UMB_23, dXTemplateItem.templateUrl);
        }
        if (dXErrorInfo != null) {
            map.put(DXUmDimKeyConstant.UMB_24, dXErrorInfo.serviceId);
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String buildFeatureType(String str) {
        return str + FEATURE_END;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, String> createArg(String str, String str2, @NonNull String str3, DXTemplateItem dXTemplateItem, Map<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put(ProtocolConst.KEY_BIZNAME, "DinamicX");
        if (!TextUtils.isEmpty(str)) {
            map2.put("sceneName", str);
        }
        if (!TextUtils.isEmpty(str3)) {
            map2.put(Constants.KEY_SERVICE_ID, str3);
        } else {
            map2.put(Constants.KEY_SERVICE_ID, DXMonitorConstant.DX_DEFAULT_SERVICE_ID);
        }
        if (!TextUtils.isEmpty(str2)) {
            map2.put("featureType", str2);
        }
        map2.put("version", getVersion());
        map2.put("samplingRate", "1.0");
        if (dXTemplateItem != null) {
            if (!TextUtils.isEmpty(dXTemplateItem.name)) {
                map2.put(DXTemplateStorageManager.CONFIG_KEY_TEMPLATE_NAME, dXTemplateItem.name);
            }
            map2.put("templateVersion", dXTemplateItem.version + "");
            if (!TextUtils.isEmpty(dXTemplateItem.templateUrl)) {
                map2.put("templateUrl", dXTemplateItem.templateUrl);
            }
        }
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getVersion() {
        return DXMonitorConstant.DX_MONITOR_VERSION;
    }
}
