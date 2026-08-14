package com.taobao.android.ultron.utils;

import android.util.Log;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.export.UmbrellaServiceFetcher;
import com.alibaba.android.umbrella.link.UMLinkLogInterface;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.android.umbrella.link.export.UMTagKey;
import com.alibaba.fastjson.JSON;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes6.dex */
public class UMLLUtils {
    public static final Map<UMDimKey, Object> CONTAINER_DIM_MAP;
    public static final Map<UMTagKey, String> CONTAINER_TAG_MAP;
    private static final String TAG = "UMLLUtils";
    private static final UMLinkLogInterface sUmbrella = UmbrellaServiceFetcher.getUmbrella();

    static {
        HashMap map = new HashMap(1);
        CONTAINER_TAG_MAP = map;
        HashMap map2 = new HashMap(1);
        CONTAINER_DIM_MAP = map2;
        map.put(UMTagKey.TAG_1, "ultron_container");
        map2.put(UMDimKey.TAG_1, "ultron_container");
    }

    public static void logMtopReq(@Nullable IDMContext iDMContext, @Nullable MtopRequest mtopRequest) {
        if (iDMContext == null || mtopRequest == null) {
            return;
        }
        try {
            sUmbrella.logMtopReq(iDMContext.getBizName(), iDMContext.getChildBizName(), null, mtopRequest.getApiName(), mtopRequest.getVersion(), toRequestParams(mtopRequest), CONTAINER_TAG_MAP, null);
        } catch (Throwable th) {
            UnifyLog.m78505e(TAG, "logMtopReq", th.getMessage());
        }
    }

    public static void logUltronCacheError(String str, String str2, Throwable th) {
        if (str == null || th == null) {
            return;
        }
        try {
            UMLinkLogInterface uMLinkLogInterface = sUmbrella;
            uMLinkLogInterface.commitFailure("ultronCacheError", str2, "1.0", str, "", null, "Ultron_Cache_10001", th.getMessage());
            uMLinkLogInterface.logError(str, "", "ultronCacheError", null, "Ultron_Cache_10001", Log.getStackTraceString(th), CONTAINER_DIM_MAP, null);
        } catch (Throwable th2) {
            UnifyLog.m78505e(TAG, "logError", th2.getMessage());
        }
    }

    public static void logMtopResponse(@Nullable IDMContext iDMContext, @Nullable MtopResponse mtopResponse, @Nullable MtopRequest mtopRequest, boolean z, Map<String, String> map) {
        String str;
        String apiName;
        String version;
        String apiName2;
        String version2;
        String str2;
        if (iDMContext == null || mtopResponse == null) {
            return;
        }
        try {
            sUmbrella.logMtopResponse(iDMContext.getBizName(), iDMContext.getChildBizName(), null, mtopResponse, toRequestParams(mtopRequest), CONTAINER_TAG_MAP, null);
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.putAll(map);
            }
            HashMap map3 = new HashMap();
            if (mtopRequest != null) {
                try {
                    map3.put("queryParam", mtopRequest.getData());
                    map2.put("apiName", mtopRequest.getApiName() + "$" + mtopRequest.getVersion());
                } catch (Throwable th) {
                    UnifyLog.m78505e(TAG, "logMtopResponse#args", th.getMessage());
                    str = "";
                }
            }
            map2.put("code", mtopResponse.getRetCode());
            map2.put("mappingCode", mtopResponse.getMappingCode());
            map2.put(MediationConstant.KEY_ERROR_MSG, mtopResponse.getRetMsg());
            map2.put("responseCode", String.valueOf(mtopResponse.getResponseCode()));
            map2.put("bizInfo", JSON.toJSONString(map3));
            if (!map2.containsKey("preBizName")) {
                str2 = "";
            } else {
                str2 = (String) map2.get("preBizName");
            }
            str = str2;
            if (z) {
                UMLinkLogInterface uMLinkLogInterface = sUmbrella;
                if (mtopRequest == null) {
                    apiName2 = "";
                } else {
                    apiName2 = mtopRequest.getApiName();
                }
                if (mtopRequest == null) {
                    version2 = "";
                } else {
                    version2 = mtopRequest.getVersion();
                }
                uMLinkLogInterface.commitSuccess(DMRequester.KEY_FEATURE_REQUEST_ERROR, apiName2, version2, iDMContext.getBizName(), str, map2);
                return;
            }
            UMLinkLogInterface uMLinkLogInterface2 = sUmbrella;
            if (mtopRequest == null) {
                apiName = "";
            } else {
                apiName = mtopRequest.getApiName();
            }
            if (mtopRequest == null) {
                version = "";
            } else {
                version = mtopRequest.getVersion();
            }
            uMLinkLogInterface2.commitFailure(DMRequester.KEY_FEATURE_REQUEST_ERROR, apiName, version, iDMContext.getBizName(), str, map2, mtopResponse.getRetCode(), mtopResponse.getRetMsg());
        } catch (Throwable th2) {
            UnifyLog.m78505e(TAG, "logMtopResponse", th2.getMessage());
        }
    }

    private static String toRequestParams(@Nullable MtopRequest mtopRequest) {
        Map<String, String> map;
        if (mtopRequest == null || (map = mtopRequest.dataParams) == null || map.isEmpty()) {
            return "";
        }
        return JSON.toJSONString(map);
    }

    public static void logInfoUltronParse(IDMContext iDMContext) {
        if (iDMContext == null) {
            return;
        }
        try {
            sUmbrella.logInfo(iDMContext.getBizName(), iDMContext.getChildBizName(), "ultron_parse", null, CONTAINER_DIM_MAP, null);
        } catch (Throwable th) {
            UnifyLog.m78505e(TAG, "logInfoUltronParse", th.getMessage());
        }
    }
}
