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
import mtopsdk.mtop.network.NetParam;
import mtopsdk.mtop.protocol.builder.ProtocolParamBuilder;
import mtopsdk.security.ISign;
import mtopsdk.xstate.XState;
import mtopsdk.xstate.network.NetworkStateReceiver;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class ProductProtocolParamBuilderImpl implements ProtocolParamBuilder {
    private static final String TAG = "mtopsdk.ProductProtocolParamBuilderImpl";
    private MtopConfig mtopConfig = null;

    @Override // mtopsdk.mtop.protocol.builder.ProtocolParamBuilder
    public Map<String, String> buildParams(MtopContext mtopContext) {
        String str;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Mtop mtop = mtopContext.mtopInstance;
        String instanceId = mtop.getInstanceId();
        MtopConfig mtopConfig = mtop.getMtopConfig();
        this.mtopConfig = mtopConfig;
        ISign iSign = mtopConfig.sign;
        if (iSign == null) {
            TBSdkLog.m86611e(TAG, mtopContext.seqNo, instanceId + " ISign of mtopConfig in mtopInstance is null");
            return null;
        }
        MtopRequest mtopRequest = mtopContext.mtopRequest;
        MtopNetworkProp mtopNetworkProp = mtopContext.property;
        HashMap<String, String> map = new HashMap<>();
        map.put("data", mtopRequest.getData());
        if (StringUtils.isNotBlank(mtopNetworkProp.reqBizExt)) {
            map.put(XStateConstants.KEY_REQBIZ_EXT, mtopNetworkProp.reqBizExt);
        }
        long mtopTotalFeatures = MtopFeatureManager.getMtopTotalFeatures(mtop);
        if (mtopNetworkProp.reqSource == 1) {
            mtopTotalFeatures |= MtopFeatureManager.getMtopFeatureValue(11);
        }
        map.put("x-features", String.valueOf(mtopTotalFeatures));
        String value = XState.getValue("lat");
        if (StringUtils.isNotBlank(value)) {
            String value2 = XState.getValue("lng");
            if (StringUtils.isNotBlank(value2)) {
                map.put("lat", value);
                map.put("lng", value2);
            }
        }
        map.put(XStateConstants.KEY_PV, "1.0");
        map.put("utdid", mtop.getUtdid());
        map.put("uid", StringUtils.isNotBlank(mtopNetworkProp.reqUserId) ? mtopNetworkProp.reqUserId : mtop.getMultiAccountUserId(mtopNetworkProp.userInfo));
        if (StringUtils.isBlank(mtopNetworkProp.reqAppKey)) {
            MtopConfig mtopConfig2 = this.mtopConfig;
            mtopNetworkProp.reqAppKey = mtopConfig2.appKey;
            mtopNetworkProp.authCode = mtopConfig2.authCode;
        }
        String str3 = mtopNetworkProp.reqAppKey;
        String str4 = mtopNetworkProp.authCode;
        map.put("appKey", str3);
        String strValueOf = String.valueOf(SDKUtils.getCorrectionTime());
        map.put("t", strValueOf);
        String apiName = mtopRequest.getApiName();
        Locale locale = Locale.US;
        map.put("api", apiName.toLowerCase(locale));
        map.put("v", mtopRequest.getVersion().toLowerCase(locale));
        map.put("sid", mtop.getMultiAccountSid(mtopNetworkProp.userInfo));
        map.put("ttid", mtopNetworkProp.ttid);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String mtopApiSign = iSign.getMtopApiSign(map, str3, str4);
        mtopContext.stats.computeSignTime = System.currentTimeMillis() - jCurrentTimeMillis2;
        if (StringUtils.isBlank(mtopApiSign)) {
            StringBuilder sb = new StringBuilder(128);
            sb.append("apiKey=");
            sb.append(mtopRequest.getKey());
            sb.append(" call getMtopApiSign failed.[appKey=");
            sb.append(str3);
            sb.append(", authCode=");
            sb.append(str4);
            sb.append("]");
            TBSdkLog.m86611e(TAG, mtopContext.seqNo, sb.toString());
            return map;
        }
        map.put("sign", mtopApiSign);
        if (mtopNetworkProp.wuaFlag >= 0) {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            str = strValueOf;
            str2 = str4;
            String secBodyDataEx = iSign.getSecBodyDataEx(strValueOf, str3, str4, null, mtopNetworkProp.wuaFlag);
            mtopContext.stats.computeWuaTime = System.currentTimeMillis() - jCurrentTimeMillis3;
            map.put("wua", secBodyDataEx);
            if (StringUtils.isBlank(secBodyDataEx) && TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m86611e(TAG, mtopContext.seqNo, mtopRequest.getKey() + " call getSecurityBodyDataEx for wua failed.");
            }
        } else {
            str = strValueOf;
            str2 = str4;
        }
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        String secBodyDataEx2 = iSign.getSecBodyDataEx(str, str3, str2, null, 8);
        mtopContext.stats.computeMiniWuaTime = System.currentTimeMillis() - jCurrentTimeMillis4;
        map.put(HttpHeaderConstant.X_MINI_WUA, secBodyDataEx2);
        if (StringUtils.isBlank(secBodyDataEx2)) {
            TBSdkLog.m86611e(TAG, mtopContext.seqNo, mtopRequest.getKey() + " call getSecurityBodyDataEx for mini_wua failed.");
        }
        buildExtParams(mtopContext, map);
        mtopContext.stats.buildParamsTime = System.currentTimeMillis() - jCurrentTimeMillis;
        return map;
    }

    private void buildExtParams(MtopContext mtopContext, Map<String, String> map) {
        MtopNetworkProp mtopNetworkProp = mtopContext.property;
        map.put(XStateConstants.KEY_NETTYPE, XState.getValue(XStateConstants.KEY_NETTYPE));
        map.put(XStateConstants.KEY_NQ, XState.getValue(XStateConstants.KEY_NQ));
        map.put(XStateConstants.KEY_UMID_TOKEN, XState.getValue(mtopContext.mtopInstance.getInstanceId(), XStateConstants.KEY_UMID_TOKEN));
        String str = this.mtopConfig.appVersion;
        if (StringUtils.isNotBlank(str)) {
            map.put(HttpHeaderConstant.X_APP_VER, str);
        }
        String str2 = this.mtopConfig.xOrangeQ;
        if (StringUtils.isNotBlank(str2)) {
            map.put(HttpHeaderConstant.X_ORANGE_Q, str2);
        }
        String value = XState.getValue("ua");
        if (value != null) {
            map.put("user-agent", value);
        }
        map.put(HttpHeaderConstant.CLIENT_TRACE_ID, mtopNetworkProp.clientTraceId);
        map.put(HttpHeaderConstant.F_REFER, "mtop");
        if (mtopNetworkProp.netParam > 0) {
            JSONObject jSONObject = new JSONObject();
            if ((mtopNetworkProp.netParam & 1) != 0) {
                String str3 = NetworkStateReceiver.ssid;
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        jSONObject.put(NetParam.NetParamKey.SSID, str3);
                    } catch (JSONException e) {
                        TBSdkLog.m86620w(TAG, "set wifi ssid error.", e);
                    }
                }
            }
            if ((mtopNetworkProp.netParam & 2) != 0) {
                String str4 = NetworkStateReceiver.bssid;
                if (!TextUtils.isEmpty(str4)) {
                    try {
                        jSONObject.put(NetParam.NetParamKey.BSSID, str4);
                    } catch (JSONException e2) {
                        TBSdkLog.m86620w(TAG, "set wifi bssid error.", e2);
                    }
                }
            }
            if (jSONObject.length() > 0) {
                map.put(HttpHeaderConstant.X_NETINFO, jSONObject.toString());
            }
        }
    }
}
