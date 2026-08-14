package mtopsdk.mtop.protocol.builder.impl;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.ApiTypeEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.features.MtopFeatureManager;
import mtopsdk.mtop.global.MtopConfig;
import mtopsdk.mtop.global.SDKUtils;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.network.NetParam;
import mtopsdk.mtop.protocol.builder.ProtocolParamBuilder;
import mtopsdk.mtop.util.FullTraceHelper;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.security.ISign;
import mtopsdk.security.LocalInnerSignImpl;
import mtopsdk.security.util.SignConstants;
import mtopsdk.security.util.SignDegradedUtils;
import mtopsdk.xstate.XState;
import mtopsdk.xstate.network.NetworkStateReceiver;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class InnerProtocolParamBuilderImpl implements ProtocolParamBuilder {
    private static final String TAG = "mtopsdk.InnerProtocolParamBuilderImpl";
    private MtopConfig mtopConfig = null;

    /* JADX WARN: Removed duplicated region for block: B:108:0x037e  */
    @Override // mtopsdk.mtop.protocol.builder.ProtocolParamBuilder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, String> buildParams(MtopContext mtopContext) {
        Object obj;
        String str;
        HashMap<String, String> map;
        String str2;
        MtopNetworkProp mtopNetworkProp;
        Object obj2;
        Object obj3;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        InnerProtocolParamBuilderImpl innerProtocolParamBuilderImpl;
        int i;
        String str8;
        String str9;
        Object obj4;
        String str10;
        HashMap<String, String> unifiedSign;
        HashMap<String, String> map2;
        String str11;
        MtopStatistics mtopStatistics = mtopContext.stats;
        mtopStatistics.buildParamsStartTime = mtopStatistics.currentTimeMillis();
        Mtop mtop = mtopContext.mtopInstance;
        MtopConfig mtopConfig = mtop.getMtopConfig();
        this.mtopConfig = mtopConfig;
        ISign iSign = mtopConfig.sign;
        if (iSign == null && !SignDegradedUtils.isSignDegraded(mtopContext)) {
            TBSdkLog.m86611e(TAG, mtopContext.seqNo, "ISign of mtopConfig in mtopInstance is null");
            return null;
        }
        MtopRequest mtopRequest = mtopContext.mtopRequest;
        MtopNetworkProp mtopNetworkProp2 = mtopContext.property;
        HashMap<String, String> map3 = new HashMap<>(64);
        map3.put("utdid", mtop.getUtdid());
        map3.put("uid", StringUtils.isNotBlank(mtopNetworkProp2.reqUserId) ? mtopNetworkProp2.reqUserId : mtop.getMultiAccountUserId(mtopNetworkProp2.userInfo));
        if (StringUtils.isNotBlank(mtopNetworkProp2.reqBizExt)) {
            map3.put(XStateConstants.KEY_REQBIZ_EXT, mtopNetworkProp2.reqBizExt);
        }
        if (StringUtils.isBlank(mtopNetworkProp2.reqAppKey)) {
            MtopConfig mtopConfig2 = this.mtopConfig;
            mtopNetworkProp2.reqAppKey = mtopConfig2.appKey;
            mtopNetworkProp2.authCode = mtopConfig2.authCode;
        }
        String str12 = mtopNetworkProp2.reqAppKey;
        String str13 = mtopNetworkProp2.authCode;
        if (StringUtils.isNotBlank(this.mtopConfig.routerId)) {
            map3.put(XStateConstants.KEY_ROUTER_ID, this.mtopConfig.routerId);
        }
        if (StringUtils.isNotBlank(mtopNetworkProp2.routerId)) {
            map3.put(XStateConstants.KEY_ROUTER_ID, mtopNetworkProp2.routerId);
        }
        if (StringUtils.isNotBlank(this.mtopConfig.placeId)) {
            map3.put(XStateConstants.KEY_PLACE_ID, this.mtopConfig.placeId);
        }
        if (StringUtils.isNotBlank(mtopNetworkProp2.placeId)) {
            map3.put(XStateConstants.KEY_PLACE_ID, mtopNetworkProp2.placeId);
        }
        map3.put("appKey", str12);
        String data = mtopRequest.getData();
        if (mtopNetworkProp2.priorityFlag && mtopNetworkProp2.priorityData != null) {
            try {
                JSONObject jSONObject = new JSONObject(data);
                jSONObject.putOpt(HttpHeaderConstant.X_PRIORITY_DATA, JSON.toJSONString(mtopNetworkProp2.priorityData));
                data = jSONObject.toString();
            } catch (Exception e) {
                TBSdkLog.m86612e(TAG, mtopContext.seqNo, "set api priority data error, priorityData:" + mtopNetworkProp2.priorityData, e);
            }
        }
        map3.put("data", data);
        String strValueOf = String.valueOf(SDKUtils.getCorrectionTime());
        map3.put("t", strValueOf);
        String apiName = mtopRequest.getApiName();
        Locale locale = Locale.US;
        map3.put("api", apiName.toLowerCase(locale));
        map3.put("v", mtopRequest.getVersion().toLowerCase(locale));
        map3.put("sid", mtop.getMultiAccountSid(mtopNetworkProp2.userInfo));
        map3.put("ttid", mtopNetworkProp2.ttid);
        map3.put("deviceId", mtop.getDeviceId());
        String value = XState.getValue("lat");
        if (StringUtils.isNotBlank(value)) {
            String value2 = XState.getValue("lng");
            if (StringUtils.isNotBlank(value2)) {
                map3.put("lat", value);
                map3.put("lng", value2);
            }
        }
        long mtopTotalFeatures = MtopFeatureManager.getMtopTotalFeatures(mtop);
        if (mtopNetworkProp2.reqSource == 1) {
            mtopTotalFeatures |= MtopFeatureManager.getMtopFeatureValue(11);
        }
        if (mtopNetworkProp2.priorityFlag) {
            mtopTotalFeatures |= MtopFeatureManager.getMtopFeatureValue(12);
        }
        map3.put("x-features", String.valueOf(mtopTotalFeatures));
        if (mtopNetworkProp2.streamMode) {
            map3.put(HttpHeaderConstant.X_ACCEPT_STREAM, Boolean.TRUE.toString());
        }
        if (SwitchConfig.getInstance().getEnableExtDataAlignIos() && (SwitchConfig.getInstance().getUseSecurityAdapter() & 4) == 4) {
            ApiTypeEnum apiTypeEnum = mtopNetworkProp2.apiType;
            if (apiTypeEnum != null) {
                map3.put(HttpHeaderConstant.KEY_EXTTYPE, apiTypeEnum.getApiType());
            }
            if (mtopNetworkProp2.isInnerOpen) {
                mtopNetworkProp2.accessToken = XState.getValue(StringUtils.concatStr(mtop.getInstanceId(), mtopNetworkProp2.openAppKey), XStateConstants.KEY_ACCESS_TOKEN);
            }
            StringBuilder sb = new StringBuilder(64);
            boolean zIsNotBlank = StringUtils.isNotBlank(mtopNetworkProp2.openAppKey);
            obj = HttpHeaderConstant.KEY_EXTTYPE;
            if (zIsNotBlank) {
                sb.append(HttpHeaderConstant.KEY_EXTDATA_OPENAPPKEY);
                sb.append("=");
                sb.append(mtopNetworkProp2.openAppKey);
            }
            if (StringUtils.isNotBlank(mtopNetworkProp2.accessToken)) {
                sb.append(";");
                sb.append(HttpHeaderConstant.KEY_EXTDATA_ACCESSTOKEN);
                sb.append("=");
                sb.append(mtopNetworkProp2.accessToken);
            }
            map3.put("extdata", sb.toString());
        } else {
            obj = HttpHeaderConstant.KEY_EXTTYPE;
            setOldTopProtocolParams(mtop, mtopNetworkProp2, map3);
        }
        if (!TextUtils.isEmpty(mtopNetworkProp2.openBiz)) {
            map3.put(XStateConstants.KEY_OPEN_BIZ, mtopNetworkProp2.openBiz);
            if (!TextUtils.isEmpty(mtopNetworkProp2.miniAppKey)) {
                map3.put(XStateConstants.KEY_MINI_APPKEY, mtopNetworkProp2.miniAppKey);
            }
            if (!TextUtils.isEmpty(mtopNetworkProp2.reqAppKey)) {
                map3.put(XStateConstants.KEY_REQ_APPKEY, mtopNetworkProp2.requestSourceAppKey);
            }
            if (!TextUtils.isEmpty(mtopNetworkProp2.openBizData)) {
                map3.put(XStateConstants.KEY_OPEN_BIZ_DATA, mtopNetworkProp2.openBizData);
            }
            String value3 = XState.getValue(StringUtils.concatStr(mtop.getInstanceId(), mtopNetworkProp2.miniAppKey), XStateConstants.KEY_ACCESS_TOKEN);
            mtopNetworkProp2.accessToken = value3;
            if (!TextUtils.isEmpty(value3)) {
                map3.put(XStateConstants.KEY_ACCESS_TOKEN, mtopNetworkProp2.accessToken);
            }
        }
        HashMap<String, String> map4 = new HashMap<>();
        map4.put("pageId", TextUtils.isEmpty(mtopNetworkProp2.pageUrl) ? "" : mtopNetworkProp2.pageUrl);
        map4.put("pageName", TextUtils.isEmpty(mtopNetworkProp2.pageName) ? "" : mtopNetworkProp2.pageName);
        TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[buildParams]request sign start , apiKey=" + mtopRequest.getKey());
        FullTraceHelper.recordReqSignStart(mtopContext.stats);
        if ((SwitchConfig.getInstance().getUseSecurityAdapter() & 4) == 4) {
            boolean z = mtopNetworkProp2.wuaFlag >= 0 || mtopNetworkProp2.wuaRetry;
            long jCurrentTimeMillis = mtopContext.stats.currentTimeMillis();
            String str14 = mtopContext.mtopBuilder.requestId;
            HashMap<String, String> map5 = new HashMap<>();
            FullTraceHelper.beginSection("mtop_sign", mtopContext.seqNo);
            if (SignDegradedUtils.isSignDegraded(mtopContext)) {
                mtopNetworkProp = mtopNetworkProp2;
                map5.put("x-sign", UUID.randomUUID().toString().replaceAll("-", ""));
                map3.put(HttpHeaderConstant.X_SIGN_CONTROL, "1");
                mtopContext.stats.isSignDegraded = true;
                if (SignDegradedUtils.cookieDisable(this.mtopConfig.context, mtopRequest.getKey())) {
                    mtopContext.cookieDisable = true;
                    mtopContext.stats.cookieDisable = true;
                    String value4 = XState.getValue("SgCookie");
                    if (TextUtils.isEmpty(value4)) {
                        map2 = map5;
                        str11 = "";
                    } else {
                        String str15 = mtopContext.seqNo;
                        map2 = map5;
                        StringBuilder sb2 = new StringBuilder();
                        str11 = "";
                        sb2.append("[buildParams]add sgcookie header , apiKey=");
                        sb2.append(mtopRequest.getKey());
                        sb2.append(", sgcookie=");
                        sb2.append(value4);
                        TBSdkLog.m86611e(TAG, str15, sb2.toString());
                        map3.put(HttpHeaderConstant.X_SG_COOKIE, value4);
                    }
                    str10 = "wua";
                    map = map4;
                    str7 = str13;
                    str2 = str12;
                    obj2 = obj;
                    obj3 = "extdata";
                    str3 = "sign";
                    str8 = XStateConstants.KEY_PV;
                    unifiedSign = map2;
                    str6 = str11;
                    str9 = HttpHeaderConstant.X_MINI_WUA;
                    obj4 = "x-sign";
                }
                FullTraceHelper.recordReqSignFinish(mtopContext.stats);
                TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[buildParams]request sign finish.");
                innerProtocolParamBuilderImpl.buildExtParams(mtopContext, map3);
                MtopStatistics mtopStatistics2 = mtopContext.stats;
                mtopStatistics2.buildParamsEndTime = mtopStatistics2.currentTimeMillis();
                MtopStatistics mtopStatistics3 = mtopContext.stats;
                mtopStatistics3.buildParamsTime = mtopStatistics3.buildParamsEndTime - mtopStatistics3.buildParamsStartTime;
                return map3;
            }
            mtopNetworkProp = mtopNetworkProp2;
            map3.put(XStateConstants.KEY_MTOP_BUSINESS_TAG, String.valueOf(mtopContext.mtopBuilder instanceof MtopBusiness));
            str3 = "sign";
            obj2 = obj;
            str6 = "";
            obj3 = "extdata";
            str8 = XStateConstants.KEY_PV;
            str9 = HttpHeaderConstant.X_MINI_WUA;
            obj4 = "x-sign";
            map = map4;
            str10 = "wua";
            str7 = str13;
            str2 = str12;
            unifiedSign = iSign.getUnifiedSign(map3, map4, str12, str13, z, str14);
            map3.remove(XStateConstants.KEY_MTOP_BUSINESS_TAG);
            MtopStatistics mtopStatistics4 = mtopContext.stats;
            mtopStatistics4.computeSignTime = mtopStatistics4.currentTimeMillis() - jCurrentTimeMillis;
            FullTraceHelper.endSection();
            if (unifiedSign != null) {
                String str16 = unifiedSign.get(obj4);
                if (StringUtils.isBlank(str16)) {
                    TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[buildParams]get sign failed empty output , apiKey=" + mtopRequest.getKey() + ",authCode=" + str7);
                    return map3;
                }
                map3.put(str3, str16);
                if (!(iSign instanceof LocalInnerSignImpl)) {
                    if (z) {
                        String str17 = str10;
                        String str18 = unifiedSign.get(str17);
                        map3.put(str17, str18);
                        if (StringUtils.isBlank(str18)) {
                            TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[buildParams]get wua failed empty output , apiKey=" + mtopRequest.getKey() + ",authCode=" + str7);
                        }
                    }
                    String str19 = str9;
                    String str20 = unifiedSign.get(str19);
                    map3.put(str19, str20);
                    if (StringUtils.isBlank(str20)) {
                        TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[buildParams]get mini wua failed empty output , apiKey=" + mtopRequest.getKey() + ",authCode=" + str7);
                    }
                }
                String str21 = unifiedSign.get("x-umt");
                map3.put(XStateConstants.KEY_UMID_TOKEN, str21);
                if (StringUtils.isBlank(str21)) {
                    TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[buildParams]get umt failed empty output , apiKey=" + mtopRequest.getKey() + ",authCode=" + str7);
                }
                String str22 = unifiedSign.get(SignConstants.MIDDLE_OUTPUT_X_SG_EXT);
                if (StringUtils.isNotBlank(str22)) {
                    map3.put(SignConstants.MIDDLE_OUTPUT_X_SG_EXT, str22);
                }
                if (SwitchConfig.getInstance().isSecPipuHeaderEnable()) {
                    String str23 = unifiedSign.get(SignConstants.MIDDLE_OUTPUT_X_PIPU1);
                    if (StringUtils.isNotBlank(str23)) {
                        map3.put(SignConstants.MIDDLE_OUTPUT_X_PIPU1, str23);
                    }
                }
                map3.put(str8, XStateConstants.VALUE_INNER_PV);
                innerProtocolParamBuilderImpl = this;
                FullTraceHelper.recordReqSignFinish(mtopContext.stats);
                TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[buildParams]request sign finish.");
                innerProtocolParamBuilderImpl.buildExtParams(mtopContext, map3);
                MtopStatistics mtopStatistics22 = mtopContext.stats;
                mtopStatistics22.buildParamsEndTime = mtopStatistics22.currentTimeMillis();
                MtopStatistics mtopStatistics32 = mtopContext.stats;
                mtopStatistics32.buildParamsTime = mtopStatistics32.buildParamsEndTime - mtopStatistics32.buildParamsStartTime;
                return map3;
            }
            str5 = str10;
            str4 = str9;
            str = str8;
        } else {
            str = XStateConstants.KEY_PV;
            map = map4;
            str2 = str12;
            mtopNetworkProp = mtopNetworkProp2;
            obj2 = obj;
            obj3 = "extdata";
            str3 = "sign";
            str4 = HttpHeaderConstant.X_MINI_WUA;
            str5 = "wua";
            str6 = "";
            str7 = str13;
        }
        map3.remove(obj2);
        map3.remove(obj3);
        innerProtocolParamBuilderImpl = this;
        MtopNetworkProp mtopNetworkProp3 = mtopNetworkProp;
        innerProtocolParamBuilderImpl.setOldTopProtocolParams(mtop, mtopNetworkProp3, map3);
        map3.put(str, "6.2");
        long jCurrentTimeMillis2 = mtopContext.stats.currentTimeMillis();
        String str24 = str2;
        String mtopApiSign = iSign.getMtopApiSign(map3, str24, str7);
        MtopStatistics mtopStatistics5 = mtopContext.stats;
        mtopStatistics5.computeSignTime = mtopStatistics5.currentTimeMillis() - jCurrentTimeMillis2;
        if (StringUtils.isBlank(mtopApiSign)) {
            StringBuilder sb3 = new StringBuilder(128);
            sb3.append("apiKey=");
            sb3.append(mtopRequest.getKey());
            sb3.append(" call getMtopApiSign failed.[appKey=");
            sb3.append(str24);
            sb3.append(", authCode=");
            sb3.append(str7);
            sb3.append("]");
            TBSdkLog.m86611e(TAG, mtopContext.seqNo, sb3.toString());
            return map3;
        }
        map3.put(str3, mtopApiSign);
        if (!(iSign instanceof LocalInnerSignImpl)) {
            if (mtopNetworkProp3.wuaFlag >= 0 || mtopNetworkProp3.wuaRetry) {
                long jCurrentTimeMillis3 = mtopContext.stats.currentTimeMillis();
                i = 1;
                String wua = (SwitchConfig.getInstance().getUseSecurityAdapter() & 1) == 1 ? iSign.getWua(map3, str24) : str6;
                if (StringUtils.isBlank(wua)) {
                    wua = iSign.getAvmpSign(mtopApiSign, str7, mtopNetworkProp3.wuaFlag);
                }
                MtopStatistics mtopStatistics6 = mtopContext.stats;
                mtopStatistics6.computeWuaTime = mtopStatistics6.currentTimeMillis() - jCurrentTimeMillis3;
                if (!StringUtils.isBlank(wua)) {
                    map3.put(str5, wua);
                } else {
                    TBSdkLog.m86611e(TAG, mtopContext.seqNo, mtopRequest.getKey() + " call getAvmpSign for wua fail.");
                }
            } else {
                i = 1;
            }
            long jCurrentTimeMillis4 = mtopContext.stats.currentTimeMillis();
            HashMap<String, String> map6 = map;
            String miniWua = (SwitchConfig.getInstance().getUseSecurityAdapter() & i) == i ? iSign.getMiniWua(map3, map6) : str6;
            if (StringUtils.isBlank(miniWua)) {
                miniWua = iSign.getSecBodyDataEx(strValueOf, str24, str7, map6, 8);
            }
            MtopStatistics mtopStatistics7 = mtopContext.stats;
            mtopStatistics7.computeMiniWuaTime = mtopStatistics7.currentTimeMillis() - jCurrentTimeMillis4;
            map3.put(str4, miniWua);
            if (StringUtils.isBlank(miniWua)) {
                TBSdkLog.m86611e(TAG, mtopContext.seqNo, mtopRequest.getKey() + " call getSecurityBodyDataEx for mini_wua failed.");
            }
        }
        FullTraceHelper.recordReqSignFinish(mtopContext.stats);
        TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[buildParams]request sign finish.");
        innerProtocolParamBuilderImpl.buildExtParams(mtopContext, map3);
        MtopStatistics mtopStatistics222 = mtopContext.stats;
        mtopStatistics222.buildParamsEndTime = mtopStatistics222.currentTimeMillis();
        MtopStatistics mtopStatistics322 = mtopContext.stats;
        mtopStatistics322.buildParamsTime = mtopStatistics322.buildParamsEndTime - mtopStatistics322.buildParamsStartTime;
        return map3;
    }

    private void setOldTopProtocolParams(Mtop mtop, MtopNetworkProp mtopNetworkProp, HashMap<String, String> map) {
        if (mtopNetworkProp.apiType != null) {
            if (mtopNetworkProp.isInnerOpen) {
                mtopNetworkProp.accessToken = XState.getValue(StringUtils.concatStr(mtop.getInstanceId(), mtopNetworkProp.openAppKey), XStateConstants.KEY_ACCESS_TOKEN);
            }
            map.put(HttpHeaderConstant.KEY_EXTTYPE, mtopNetworkProp.apiType.getApiType());
            StringBuilder sb = new StringBuilder(64);
            if (StringUtils.isNotBlank(mtopNetworkProp.openAppKey)) {
                sb.append(HttpHeaderConstant.KEY_EXTDATA_OPENAPPKEY);
                sb.append("=");
                sb.append(mtopNetworkProp.openAppKey);
            }
            if (StringUtils.isNotBlank(mtopNetworkProp.accessToken)) {
                sb.append(";");
                sb.append(HttpHeaderConstant.KEY_EXTDATA_ACCESSTOKEN);
                sb.append("=");
                sb.append(mtopNetworkProp.accessToken);
            }
            map.put("extdata", sb.toString());
        }
    }

    private void buildExtParams(MtopContext mtopContext, Map<String, String> map) {
        MtopNetworkProp mtopNetworkProp = mtopContext.property;
        map.put(XStateConstants.KEY_NETTYPE, XState.getValue(XStateConstants.KEY_NETTYPE));
        map.put(XStateConstants.KEY_NQ, XState.getValue(XStateConstants.KEY_NQ));
        if (map.get(XStateConstants.KEY_UMID_TOKEN) == null) {
            map.put(XStateConstants.KEY_UMID_TOKEN, XState.getValue(mtopContext.mtopInstance.getInstanceId(), XStateConstants.KEY_UMID_TOKEN));
        }
        String str = this.mtopConfig.appVersion;
        if (StringUtils.isNotBlank(str)) {
            map.put(HttpHeaderConstant.X_APP_VER, str);
        }
        String str2 = this.mtopConfig.xOrangeQ;
        if (StringUtils.isNotBlank(str2)) {
            map.put(HttpHeaderConstant.X_ORANGE_Q, str2);
        }
        map.put(HttpHeaderConstant.X_APP_CONF_V, String.valueOf(this.mtopConfig.xAppConfigVersion));
        String value = XState.getValue("ua");
        if (value != null) {
            map.put("user-agent", value);
        }
        map.put(HttpHeaderConstant.CLIENT_TRACE_ID, mtopNetworkProp.clientTraceId);
        if (SwitchConfig.getInstance().getEnableFalcoId()) {
            map.put(HttpHeaderConstant.CLIENT_FALCO_ID, mtopNetworkProp.falcoId);
        }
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
        String str5 = mtopNetworkProp.pageName;
        if (str5 != null) {
            map.put(HttpHeaderConstant.X_PAGE_NAME, str5);
        }
        String str6 = mtopNetworkProp.pageUrl;
        if (str6 != null) {
            map.put(HttpHeaderConstant.X_PAGE_URL, str6);
            String str7 = this.mtopConfig.mtopGlobalABTestParams.get(mtopNetworkProp.pageUrl);
            if (str7 != null) {
                map.put(HttpHeaderConstant.X_PAGE_MAB, str7);
            }
        }
    }
}
