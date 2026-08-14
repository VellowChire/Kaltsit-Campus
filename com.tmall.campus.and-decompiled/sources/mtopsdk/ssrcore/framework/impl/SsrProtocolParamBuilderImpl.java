package mtopsdk.ssrcore.framework.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.mtop.SsrRequest;
import com.taobao.schedule.ElasticScheduler;
import com.taobao.schedule.IElasticScheduleGrade;
import com.taobao.schedule.IElasticScheduler;
import com.taobao.tao.log.TLogConstant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.global.MtopConfig;
import mtopsdk.mtop.global.SDKUtils;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.FullTraceHelper;
import mtopsdk.security.ISign;
import mtopsdk.security.util.SignConstants;
import mtopsdk.ssrcore.MtopSsrStatistics;
import mtopsdk.ssrcore.SsrContext;
import mtopsdk.ssrcore.SsrFullTraceHelper;
import mtopsdk.ssrcore.framework.inter.ISsrProtocolParamBuilder;
import mtopsdk.ssrcore.util.DeviceLevelUtils;
import mtopsdk.ssrcore.util.SsrUnitRuleUtils;
import mtopsdk.xstate.XState;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes8.dex */
public class SsrProtocolParamBuilderImpl implements ISsrProtocolParamBuilder {
    private static final String TAG = "ssr.SsrProtocolParamBuilderImpl";
    private MtopConfig mtopConfig = null;

    /* JADX WARN: Removed duplicated region for block: B:39:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0337  */
    @Override // mtopsdk.ssrcore.framework.inter.ISsrProtocolParamBuilder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, String> buildParams(SsrContext ssrContext) {
        HashMap<String, String> map;
        boolean z;
        Mtop mtop;
        String str;
        Object obj;
        Object obj2;
        String str2;
        String str3;
        HashMap<String, String> map2;
        String str4;
        String serviceDomain;
        String serviceIps;
        String serviceUnit;
        MtopSsrStatistics mtopSsrStatistics = ssrContext.stats;
        mtopSsrStatistics.buildParamsStartTime = mtopSsrStatistics.currentTimeMillis();
        Mtop mtop2 = ssrContext.mtopInstance;
        MtopConfig mtopConfig = mtop2.getMtopConfig();
        this.mtopConfig = mtopConfig;
        ISign iSign = mtopConfig.sign;
        if (iSign == null) {
            TBSdkLog.m86611e(TAG, ssrContext.seqNo, "ISign of mtopConfig in mtopInstance is null");
            return null;
        }
        SsrRequest ssrRequest = ssrContext.ssrRequest;
        MtopNetworkProp mtopNetworkProp = ssrContext.property;
        HashMap<String, String> map3 = new HashMap<>();
        map3.put("utdid", mtop2.getUtdid());
        map3.put("uid", mtop2.getMultiAccountUserId(mtopNetworkProp.userInfo));
        if (FullTraceHelper.isLowBuyer()) {
            map3.put("x-lowbuyer", "1");
        }
        if (StringUtils.isBlank(mtopNetworkProp.reqAppKey)) {
            MtopConfig mtopConfig2 = this.mtopConfig;
            mtopNetworkProp.reqAppKey = mtopConfig2.appKey;
            mtopNetworkProp.authCode = mtopConfig2.authCode;
        }
        String str5 = mtopNetworkProp.reqAppKey;
        String str6 = mtopNetworkProp.authCode;
        map3.put("appKey", str5);
        String strValueOf = String.valueOf(SDKUtils.getCorrectionTime());
        map3.put("t", strValueOf);
        map3.put("sid", mtop2.getMultiAccountSid(mtopNetworkProp.userInfo));
        map3.put("ttid", mtopNetworkProp.ttid);
        String value = XState.getValue("ua");
        if (value != null) {
            map3.put("user-agent", value);
        }
        if (SwitchConfig.getInstance().getEnableFalcoId()) {
            map3.put(HttpHeaderConstant.CLIENT_FALCO_ID, mtopNetworkProp.falcoId);
        }
        String value2 = XState.getValue("lat");
        if (StringUtils.isNotBlank(value2)) {
            String value3 = XState.getValue("lng");
            if (StringUtils.isNotBlank(value3)) {
                map3.put("lat", value2);
                map3.put("lng", value3);
            }
        }
        SsrFullTraceHelper.recordReqSignStart(ssrContext.stats);
        HashMap<String, String> map4 = new HashMap<>();
        boolean z2 = mtopNetworkProp.wuaFlag >= 0 || mtopNetworkProp.wuaRetry;
        MtopSsrStatistics mtopSsrStatistics2 = ssrContext.stats;
        mtopSsrStatistics2.signStartTime = mtopSsrStatistics2.currentTimeMillis();
        TBSdkLog.m86611e(TAG, ssrContext.seqNo, "[buildParams]request sign start");
        Uri uri = Uri.parse(ssrRequest.url);
        if (uri != null) {
            map = map3;
            map.put("api", uri.getHost() + uri.getPath());
            map.put("data", uri.getQuery());
            z = TLogConstant.TLOG_MODULE_OFF.equals(uri.getQueryParameter("_ssrs"));
            map.put("bizId", "3");
            map.put(XStateConstants.KEY_SSR_PV, XStateConstants.VALUE_SSR_PV);
            if (!z) {
                mtop = mtop2;
                str = str5;
                obj = "bizId";
                obj2 = "data";
                str2 = strValueOf;
                str3 = "x-sign";
                map2 = new HashMap<>();
                map2.put(str3, UUID.randomUUID().toString().replaceAll("-", ""));
                map.put(HttpHeaderConstant.X_SIGN_CONTROL, "1");
                z2 = false;
            } else {
                str2 = strValueOf;
                str3 = "x-sign";
                mtop = mtop2;
                obj = "bizId";
                str = str5;
                obj2 = "data";
                map2 = iSign.getUnifiedSign(map, map4, str5, str6, z2, "");
            }
            map.remove(obj);
            map.remove(obj2);
            ssrContext.stats.domain = uri.getHost();
            MtopSsrStatistics mtopSsrStatistics3 = ssrContext.stats;
            mtopSsrStatistics3.signEndTime = mtopSsrStatistics3.currentTimeMillis();
            MtopSsrStatistics mtopSsrStatistics4 = ssrContext.stats;
            mtopSsrStatistics4.computeSignTime = mtopSsrStatistics4.signEndTime - mtopSsrStatistics4.signStartTime;
            if (map2 != null) {
                String str7 = map2.get(str3);
                if (StringUtils.isBlank(str7)) {
                    TBSdkLog.m86611e(TAG, ssrContext.seqNo, "[buildParams]get sign failed empty output , apiKey=" + ssrContext.ssrRequest.url + ",authCode=" + str6);
                    return map;
                }
                map.put("sign", str7);
                if (z2) {
                    String str8 = map2.get("wua");
                    map.put("wua", str8);
                    if (StringUtils.isBlank(str8)) {
                        TBSdkLog.m86611e(TAG, ssrContext.seqNo, "[buildParams]get wua failed empty output , apiKey=" + ssrContext.ssrRequest.url + ",authCode=" + str6);
                    }
                }
                String str9 = map2.get(HttpHeaderConstant.X_MINI_WUA);
                map.put(HttpHeaderConstant.X_MINI_WUA, str9);
                if (StringUtils.isBlank(str9)) {
                    TBSdkLog.m86611e(TAG, ssrContext.seqNo, "[buildParams]get mini wua failed empty output , apiKey=" + ssrContext.ssrRequest.url + ",authCode=" + str6);
                }
                String str10 = map2.get("x-umt");
                map.put(XStateConstants.KEY_UMID_TOKEN, str10);
                if (StringUtils.isBlank(str10)) {
                    TBSdkLog.m86611e(TAG, ssrContext.seqNo, "[buildParams]get umt failed empty output , apiKey=" + ssrContext.ssrRequest.url + ",authCode=" + str6);
                }
                String str11 = map2.get(SignConstants.MIDDLE_OUTPUT_X_SG_EXT);
                if (StringUtils.isNotBlank(str11)) {
                    map.put(SignConstants.MIDDLE_OUTPUT_X_SG_EXT, str11);
                }
            }
            SsrFullTraceHelper.recordReqSignFinish(ssrContext.stats);
            TBSdkLog.m86611e(TAG, ssrContext.seqNo, "[buildParams]request sign finish.");
            str4 = this.mtopConfig.appVersion;
            if (StringUtils.isNotBlank(str4)) {
                map.put(HttpHeaderConstant.X_APP_VER, str4);
            }
            serviceDomain = SsrUnitRuleUtils.getServiceDomain(this.mtopConfig.context, uri.getHost());
            serviceIps = SsrUnitRuleUtils.getServiceIps(serviceDomain);
            serviceUnit = SsrUnitRuleUtils.getServiceUnit(serviceDomain);
            if (!TextUtils.isEmpty(serviceDomain) && !TextUtils.isEmpty(serviceIps)) {
                map.put(HttpHeaderConstant.X_SERVICE_DOMAIN, serviceDomain);
                map.put(HttpHeaderConstant.X_SERVICE_IPS, serviceIps);
                if (!TextUtils.isEmpty(serviceUnit)) {
                    map.put(HttpHeaderConstant.X_SERVICE_UNIT, serviceUnit);
                }
                HashMap map5 = new HashMap();
                map5.put(HttpHeaderConstant.X_APPKEY, str);
                map5.put(HttpHeaderConstant.X_APP_VER, str4);
                map5.put(HttpHeaderConstant.X_UTDID, mtop.getUtdid());
                map5.put(HttpHeaderConstant.X_T, str2);
                map5.put(HttpHeaderConstant.X_SERVICE_DOMAIN, serviceDomain);
                map5.put(HttpHeaderConstant.X_SERVICE_IPS, serviceIps);
                map5.put(HttpHeaderConstant.X_SERVICE_UNIT, serviceUnit);
                map.put(HttpHeaderConstant.X_SERVICE_TOKEN, SsrUnitRuleUtils.getServiceToken(map5));
            }
            String deviceLevelStr = DeviceLevelUtils.getDeviceLevelStr(SceneIdentifier.getDeviceLevel());
            map.put(HttpHeaderConstant.X_DEVICE_LEVEL, deviceLevelStr);
            if (!TextUtils.isEmpty(getEnv())) {
                map.put(HttpHeaderConstant.X_DEVICE_ENV, getEnv());
            }
            MtopSsrStatistics mtopSsrStatistics5 = ssrContext.stats;
            mtopSsrStatistics5.serviceDomain = serviceDomain;
            mtopSsrStatistics5.serviceIps = serviceIps;
            mtopSsrStatistics5.serviceUnit = serviceUnit;
            mtopSsrStatistics5.deviceLevel = deviceLevelStr;
            mtopSsrStatistics5.buildParamsEndTime = mtopSsrStatistics5.currentTimeMillis();
            MtopSsrStatistics mtopSsrStatistics6 = ssrContext.stats;
            mtopSsrStatistics6.buildParamsTime = mtopSsrStatistics6.buildParamsEndTime - mtopSsrStatistics6.buildParamsStartTime;
            return map;
        }
        map = map3;
        map.put("bizId", "3");
        map.put(XStateConstants.KEY_SSR_PV, XStateConstants.VALUE_SSR_PV);
        if (!z) {
        }
        map.remove(obj);
        map.remove(obj2);
        ssrContext.stats.domain = uri.getHost();
        MtopSsrStatistics mtopSsrStatistics32 = ssrContext.stats;
        mtopSsrStatistics32.signEndTime = mtopSsrStatistics32.currentTimeMillis();
        MtopSsrStatistics mtopSsrStatistics42 = ssrContext.stats;
        mtopSsrStatistics42.computeSignTime = mtopSsrStatistics42.signEndTime - mtopSsrStatistics42.signStartTime;
        if (map2 != null) {
        }
        SsrFullTraceHelper.recordReqSignFinish(ssrContext.stats);
        TBSdkLog.m86611e(TAG, ssrContext.seqNo, "[buildParams]request sign finish.");
        str4 = this.mtopConfig.appVersion;
        if (StringUtils.isNotBlank(str4)) {
        }
        serviceDomain = SsrUnitRuleUtils.getServiceDomain(this.mtopConfig.context, uri.getHost());
        serviceIps = SsrUnitRuleUtils.getServiceIps(serviceDomain);
        serviceUnit = SsrUnitRuleUtils.getServiceUnit(serviceDomain);
        if (!TextUtils.isEmpty(serviceDomain)) {
            map.put(HttpHeaderConstant.X_SERVICE_DOMAIN, serviceDomain);
            map.put(HttpHeaderConstant.X_SERVICE_IPS, serviceIps);
            if (!TextUtils.isEmpty(serviceUnit)) {
            }
            HashMap map52 = new HashMap();
            map52.put(HttpHeaderConstant.X_APPKEY, str);
            map52.put(HttpHeaderConstant.X_APP_VER, str4);
            map52.put(HttpHeaderConstant.X_UTDID, mtop.getUtdid());
            map52.put(HttpHeaderConstant.X_T, str2);
            map52.put(HttpHeaderConstant.X_SERVICE_DOMAIN, serviceDomain);
            map52.put(HttpHeaderConstant.X_SERVICE_IPS, serviceIps);
            map52.put(HttpHeaderConstant.X_SERVICE_UNIT, serviceUnit);
            map.put(HttpHeaderConstant.X_SERVICE_TOKEN, SsrUnitRuleUtils.getServiceToken(map52));
        }
        String deviceLevelStr2 = DeviceLevelUtils.getDeviceLevelStr(SceneIdentifier.getDeviceLevel());
        map.put(HttpHeaderConstant.X_DEVICE_LEVEL, deviceLevelStr2);
        if (!TextUtils.isEmpty(getEnv())) {
        }
        MtopSsrStatistics mtopSsrStatistics52 = ssrContext.stats;
        mtopSsrStatistics52.serviceDomain = serviceDomain;
        mtopSsrStatistics52.serviceIps = serviceIps;
        mtopSsrStatistics52.serviceUnit = serviceUnit;
        mtopSsrStatistics52.deviceLevel = deviceLevelStr2;
        mtopSsrStatistics52.buildParamsEndTime = mtopSsrStatistics52.currentTimeMillis();
        MtopSsrStatistics mtopSsrStatistics62 = ssrContext.stats;
        mtopSsrStatistics62.buildParamsTime = mtopSsrStatistics62.buildParamsEndTime - mtopSsrStatistics62.buildParamsStartTime;
        return map;
    }

    private String getEnv() {
        IElasticScheduleGrade grade;
        Map l2Environment;
        IElasticScheduler scheduler = ElasticScheduler.getScheduler();
        if (scheduler == null || (grade = scheduler.getGrade()) == null || (l2Environment = grade.getL2Environment()) == null || l2Environment.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : l2Environment.entrySet()) {
            if (sb.length() > 0) {
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            sb.append((String) entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
        }
        return sb.toString();
    }
}
