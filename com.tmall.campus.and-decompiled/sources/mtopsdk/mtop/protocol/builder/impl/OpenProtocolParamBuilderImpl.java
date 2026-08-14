package mtopsdk.mtop.protocol.builder.impl;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.features.MtopFeatureManager;
import mtopsdk.mtop.global.MtopConfig;
import mtopsdk.mtop.global.SDKUtils;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.protocol.builder.ProtocolParamBuilder;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.security.ISign;
import mtopsdk.security.util.SignConstants;
import mtopsdk.xstate.XState;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes8.dex */
public class OpenProtocolParamBuilderImpl implements ProtocolParamBuilder {
    private static final String TAG = "mtopsdk.OpenProtocolParamBuilderImpl";

    @Override // mtopsdk.mtop.protocol.builder.ProtocolParamBuilder
    public Map<String, String> buildParams(MtopContext mtopContext) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String instanceId = mtopContext.mtopInstance.getInstanceId();
        MtopConfig mtopConfig = mtopContext.mtopInstance.getMtopConfig();
        if (mtopConfig.sign == null) {
            TBSdkLog.m86611e(TAG, mtopContext.seqNo, instanceId + " [buildParams] ISign in mtopConfig of mtopInstance  is null");
            return null;
        }
        MtopRequest mtopRequest = mtopContext.mtopRequest;
        MtopNetworkProp mtopNetworkProp = mtopContext.property;
        Mtop mtop = mtopContext.mtopInstance;
        HashMap<String, String> map = new HashMap<>();
        String apiName = mtopRequest.getApiName();
        Locale locale = Locale.US;
        map.put("api", apiName.toLowerCase(locale));
        map.put("v", mtopRequest.getVersion().toLowerCase(locale));
        map.put("data", mtopRequest.getData());
        if (StringUtils.isBlank(mtopNetworkProp.reqAppKey)) {
            mtopNetworkProp.reqAppKey = mtopConfig.appKey;
            mtopNetworkProp.authCode = mtopConfig.authCode;
        }
        String str = mtopNetworkProp.reqAppKey;
        String str2 = mtopNetworkProp.authCode;
        map.put("appKey", str);
        map.put(XStateConstants.KEY_ACCESS_TOKEN, XState.getValue(StringUtils.concatStr(mtop.getInstanceId(), mtopNetworkProp.openAppKey), XStateConstants.KEY_ACCESS_TOKEN));
        map.put("t", String.valueOf(SDKUtils.getCorrectionTime()));
        map.put("utdid", mtopContext.mtopInstance.getUtdid());
        map.put(XStateConstants.KEY_PV, XStateConstants.VALUE_OPEN_PV);
        map.put("x-features", String.valueOf(MtopFeatureManager.getMtopTotalFeatures(mtop)));
        map.put("ttid", mtopNetworkProp.ttid);
        map.put("sid", mtop.getMultiAccountSid(mtopNetworkProp.userInfo));
        if (!TextUtils.isEmpty(mtopNetworkProp.openBiz)) {
            map.put(XStateConstants.KEY_OPEN_BIZ, mtopNetworkProp.openBiz);
            if (!TextUtils.isEmpty(mtopNetworkProp.miniAppKey)) {
                map.put(XStateConstants.KEY_MINI_APPKEY, mtopNetworkProp.miniAppKey);
            }
            if (!TextUtils.isEmpty(mtopNetworkProp.reqAppKey)) {
                map.put(XStateConstants.KEY_REQ_APPKEY, mtopNetworkProp.requestSourceAppKey);
            }
            if (!TextUtils.isEmpty(mtopNetworkProp.openBizData)) {
                map.put(XStateConstants.KEY_OPEN_BIZ_DATA, mtopNetworkProp.openBizData);
            }
            String value = XState.getValue(StringUtils.concatStr(mtop.getInstanceId(), mtopNetworkProp.miniAppKey), XStateConstants.KEY_ACCESS_TOKEN);
            mtopNetworkProp.accessToken = value;
            if (!TextUtils.isEmpty(value)) {
                map.put(XStateConstants.KEY_ACCESS_TOKEN, mtopNetworkProp.accessToken);
            }
        }
        ISign iSign = mtopConfig.sign;
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("pageId", TextUtils.isEmpty(mtopNetworkProp.pageUrl) ? "" : mtopNetworkProp.pageUrl);
        map2.put("pageName", TextUtils.isEmpty(mtopNetworkProp.pageName) ? "" : mtopNetworkProp.pageName);
        boolean z = mtopNetworkProp.wuaFlag >= 0 || mtopNetworkProp.wuaRetry;
        long jCurrentTimeMillis2 = mtopContext.stats.currentTimeMillis();
        HashMap<String, String> unifiedSign = iSign.getUnifiedSign(map, map2, str, str2, z, mtopContext.mtopBuilder.requestId);
        MtopStatistics mtopStatistics = mtopContext.stats;
        mtopStatistics.computeSignTime = mtopStatistics.currentTimeMillis() - jCurrentTimeMillis2;
        if (unifiedSign != null) {
            String str3 = unifiedSign.get("x-sign");
            if (StringUtils.isBlank(str3)) {
                TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[buildParams]get sign failed empty output , apiKey=" + mtopRequest.getKey() + ",authCode=" + str2);
                return map;
            }
            map.put("sign", str3);
            if (z) {
                String str4 = unifiedSign.get("wua");
                map.put("wua", str4);
                if (StringUtils.isBlank(str4)) {
                    TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[buildParams]get wua failed empty output , apiKey=" + mtopRequest.getKey() + ",authCode=" + str2);
                }
            }
            String str5 = unifiedSign.get(SignConstants.MIDDLE_OUTPUT_X_MINI_WUA);
            map.put(HttpHeaderConstant.X_MINI_WUA, str5);
            if (StringUtils.isBlank(str5)) {
                TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[buildParams]get mini wua failed empty output , apiKey=" + mtopRequest.getKey() + ",authCode=" + str2);
            }
            String str6 = unifiedSign.get("x-umt");
            map.put(XStateConstants.KEY_UMID_TOKEN, str6);
            if (StringUtils.isBlank(str6)) {
                TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[buildParams]get umt failed empty output , apiKey=" + mtopRequest.getKey() + ",authCode=" + str2);
            }
            String str7 = unifiedSign.get(SignConstants.MIDDLE_OUTPUT_X_SG_EXT);
            if (StringUtils.isNotBlank(str7)) {
                map.put(SignConstants.MIDDLE_OUTPUT_X_SG_EXT, str7);
            }
        }
        buildExtParams(mtopContext, map);
        mtopContext.stats.buildParamsTime = System.currentTimeMillis() - jCurrentTimeMillis;
        return map;
    }

    private void buildExtParams(MtopContext mtopContext, Map<String, String> map) {
        String str = mtopContext.mtopInstance.getMtopConfig().appVersion;
        if (StringUtils.isNotBlank(str)) {
            map.put(HttpHeaderConstant.X_APP_VER, str);
        }
        String value = XState.getValue("ua");
        if (value != null) {
            map.put("user-agent", value);
        }
        String value2 = XState.getValue("lat");
        if (StringUtils.isNotBlank(value2)) {
            String value3 = XState.getValue("lng");
            if (StringUtils.isNotBlank(value3)) {
                map.put("lat", value2);
                map.put("lng", value3);
            }
        }
    }
}
