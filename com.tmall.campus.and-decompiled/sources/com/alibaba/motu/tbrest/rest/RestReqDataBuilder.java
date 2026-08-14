package com.alibaba.motu.tbrest.rest;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.motu.tbrest.SendService;
import com.alibaba.motu.tbrest.utils.DeviceUtils;
import com.alibaba.motu.tbrest.utils.LogUtil;
import com.alibaba.motu.tbrest.utils.StringUtils;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class RestReqDataBuilder {
    public static long s_session_start_timestamp = System.currentTimeMillis();

    public static String _fixVariableValue(String str) {
        if (StringUtils.isBlank(str)) {
            return "-";
        }
        if (str == null || "".equals(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (char c : str.toCharArray()) {
            if (c != '\n' && c != '\r' && c != '\t' && c != '|') {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static String buildRequestData(String str, long j, String str2, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        String str_fixVariableValue;
        String str3 = null;
        if (i == 0) {
            return null;
        }
        try {
            String utdid = DeviceUtils.getUtdid(SendService.getInstance().context);
            if (utdid == null) {
                LogUtil.m1945e("get utdid failure, so build report failure, now return");
                return null;
            }
            String[] networkType = DeviceUtils.getNetworkType(SendService.getInstance().context);
            String str4 = networkType[0];
            if (networkType.length > 1 && str4 != null && !"Wi-Fi".equals(str4)) {
                str3 = networkType[1];
            }
            String str5 = "" + (j > 0 ? j : System.currentTimeMillis());
            String str_fixVariableValue2 = _fixVariableValue(str2);
            String str_fixVariableValue3 = _fixVariableValue(String.valueOf(i));
            String str_fixVariableValue4 = _fixVariableValue(StringUtils.convertObjectToString(obj));
            String str_fixVariableValue5 = _fixVariableValue(StringUtils.convertObjectToString(obj2));
            String str_fixVariableValue6 = _fixVariableValue(StringUtils.convertObjectToString(obj3));
            String str_fixVariableValue7 = _fixVariableValue(StringUtils.convertMapToString(map));
            String str_fixVariableValue8 = _fixVariableValue(DeviceUtils.getImei(SendService.getInstance().context));
            String str_fixVariableValue9 = _fixVariableValue(DeviceUtils.getImsi(SendService.getInstance().context));
            String str_fixVariableValue10 = _fixVariableValue(Build.BRAND);
            _fixVariableValue(DeviceUtils.getCpuName());
            _fixVariableValue(str_fixVariableValue8);
            String str_fixVariableValue11 = _fixVariableValue(Build.MODEL);
            String str_fixVariableValue12 = _fixVariableValue(DeviceUtils.getResolution());
            String str_fixVariableValue13 = _fixVariableValue(DeviceUtils.getCarrier(SendService.getInstance().context));
            String str_fixVariableValue14 = _fixVariableValue(str4);
            String str_fixVariableValue15 = _fixVariableValue(str3);
            String str_fixVariableValue16 = _fixVariableValue(str);
            String str_fixVariableValue17 = _fixVariableValue(SendService.getInstance().appVersion);
            String str_fixVariableValue18 = _fixVariableValue(SendService.getInstance().channel);
            String str_fixVariableValue19 = _fixVariableValue(SendService.getInstance().userNick);
            String str_fixVariableValue20 = _fixVariableValue(SendService.getInstance().userNick);
            if (TextUtils.isEmpty(SendService.getInstance().country)) {
                str_fixVariableValue = _fixVariableValue(DeviceUtils.getCountry());
            } else {
                str_fixVariableValue = SendService.getInstance().country;
            }
            String str_fixVariableValue21 = _fixVariableValue(DeviceUtils.getLanguage());
            String str6 = SendService.getInstance().appId;
            String str7 = "a";
            String str_fixVariableValue22 = _fixVariableValue(Build.VERSION.RELEASE);
            String str_fixVariableValue23 = _fixVariableValue(utdid);
            String str_fixVariableValue24 = _fixVariableValue("_app_build_id=" + SendService.getInstance().buildId);
            String str_fixVariableValue25 = _fixVariableValue(_fixVariableValue("country=" + str_fixVariableValue) + SymbolExpUtil.SYMBOL_COMMA + str_fixVariableValue24);
            StringUtils.isBlank("");
            if (str6 != null && str6.contains("aliyunos")) {
                str7 = "y";
            }
            HashMap map2 = new HashMap();
            map2.put(RestFieldsScheme.IMEI.toString(), str_fixVariableValue8);
            map2.put(RestFieldsScheme.IMSI.toString(), str_fixVariableValue9);
            map2.put(RestFieldsScheme.BRAND.toString(), str_fixVariableValue10);
            map2.put(RestFieldsScheme.DEVICE_MODEL.toString(), str_fixVariableValue11);
            map2.put(RestFieldsScheme.RESOLUTION.toString(), str_fixVariableValue12);
            map2.put(RestFieldsScheme.CARRIER.toString(), str_fixVariableValue13);
            map2.put(RestFieldsScheme.ACCESS.toString(), str_fixVariableValue14);
            map2.put(RestFieldsScheme.ACCESS_SUBTYPE.toString(), str_fixVariableValue15);
            map2.put(RestFieldsScheme.CHANNEL.toString(), str_fixVariableValue18);
            map2.put(RestFieldsScheme.APPKEY.toString(), str_fixVariableValue16);
            map2.put(RestFieldsScheme.APPVERSION.toString(), str_fixVariableValue17);
            map2.put(RestFieldsScheme.LL_USERNICK.toString(), str_fixVariableValue19);
            map2.put(RestFieldsScheme.USERNICK.toString(), str_fixVariableValue20);
            map2.put(RestFieldsScheme.LL_USERID.toString(), "-");
            map2.put(RestFieldsScheme.USERID.toString(), "-");
            map2.put(RestFieldsScheme.LANGUAGE.toString(), str_fixVariableValue21);
            map2.put(RestFieldsScheme.OS.toString(), str7);
            map2.put(RestFieldsScheme.OSVERSION.toString(), str_fixVariableValue22);
            map2.put(RestFieldsScheme.SDKVERSION.toString(), "1.0");
            map2.put(RestFieldsScheme.START_SESSION_TIMESTAMP.toString(), "" + s_session_start_timestamp);
            map2.put(RestFieldsScheme.UTDID.toString(), str_fixVariableValue23);
            map2.put(RestFieldsScheme.SDKTYPE.toString(), "mini");
            map2.put(RestFieldsScheme.RESERVE2.toString(), str_fixVariableValue23);
            map2.put(RestFieldsScheme.RESERVE3.toString(), "-");
            map2.put(RestFieldsScheme.RESERVE4.toString(), "-");
            map2.put(RestFieldsScheme.RESERVE5.toString(), "-");
            map2.put(RestFieldsScheme.RESERVES.toString(), str_fixVariableValue25);
            map2.put(RestFieldsScheme.RECORD_TIMESTAMP.toString(), str5);
            map2.put(RestFieldsScheme.PAGE.toString(), str_fixVariableValue2);
            map2.put(RestFieldsScheme.EVENTID.toString(), str_fixVariableValue3);
            map2.put(RestFieldsScheme.ARG1.toString(), str_fixVariableValue4);
            map2.put(RestFieldsScheme.ARG2.toString(), str_fixVariableValue5);
            map2.put(RestFieldsScheme.ARG3.toString(), str_fixVariableValue6);
            map2.put(RestFieldsScheme.ARGS.toString(), str_fixVariableValue7);
            return assembleWithFullFields(map2);
        } catch (Exception e) {
            LogUtil.m1946e("UTRestAPI buildTracePostReqDataObj catch!", e);
            return "";
        }
    }

    public static String assembleWithFullFields(Map<String, String> map) {
        boolean z;
        RestFieldsScheme restFieldsScheme;
        StringBuffer stringBuffer = new StringBuffer();
        RestFieldsScheme[] restFieldsSchemeArrValues = RestFieldsScheme.values();
        int length = restFieldsSchemeArrValues.length;
        int i = 0;
        while (true) {
            String strConvertObjectToString = null;
            if (i >= length || (restFieldsScheme = restFieldsSchemeArrValues[i]) == RestFieldsScheme.ARGS) {
                break;
            }
            if (map.containsKey(restFieldsScheme.toString())) {
                strConvertObjectToString = StringUtils.convertObjectToString(map.get(restFieldsScheme.toString()));
                map.remove(restFieldsScheme.toString());
            }
            stringBuffer.append(_fixVariableValue(strConvertObjectToString));
            stringBuffer.append("||");
            i++;
        }
        RestFieldsScheme restFieldsScheme2 = RestFieldsScheme.ARGS;
        if (map.containsKey(restFieldsScheme2.toString())) {
            stringBuffer.append(_fixVariableValue(StringUtils.convertObjectToString(map.get(restFieldsScheme2.toString()))));
            map.remove(restFieldsScheme2.toString());
            z = false;
        } else {
            z = true;
        }
        for (String str : map.keySet()) {
            String strConvertObjectToString2 = map.containsKey(str) ? StringUtils.convertObjectToString(map.get(str)) : null;
            if (z) {
                if ("StackTrace".equals(str)) {
                    stringBuffer.append("StackTrace=====>");
                    stringBuffer.append(strConvertObjectToString2);
                } else {
                    stringBuffer.append(_fixVariableValue(str));
                    stringBuffer.append("=");
                    stringBuffer.append(strConvertObjectToString2);
                }
                z = false;
            } else if ("StackTrace".equals(str)) {
                stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
                stringBuffer.append("StackTrace=====>");
                stringBuffer.append(strConvertObjectToString2);
            } else {
                stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
                stringBuffer.append(_fixVariableValue(str));
                stringBuffer.append("=");
                stringBuffer.append(strConvertObjectToString2);
            }
        }
        String string = stringBuffer.toString();
        if (StringUtils.isEmpty(string) || !string.endsWith("||")) {
            return string;
        }
        return string + "-";
    }

    public static RestReqDataBuildResult buildMonkeyPostReqDataObj(String str, String str2, Context context, long j, String str3, int i, Object obj, Object obj2, Object obj3, Map<String, String> map) {
        String str4 = "aliyunos";
        if (i == 0) {
            return null;
        }
        try {
            String utdid = DeviceUtils.getUtdid(SendService.getInstance().context);
            if (utdid == null) {
                LogUtil.m1945e("get utdid failure, so build report failure, now return");
                return null;
            }
            String[] networkType = DeviceUtils.getNetworkType(SendService.getInstance().context);
            String str5 = networkType[0];
            String str6 = (networkType.length <= 1 || str5 == null || "Wi-Fi".equals(str5)) ? null : networkType[1];
            long jCurrentTimeMillis = j > 0 ? j : System.currentTimeMillis();
            String str7 = "" + jCurrentTimeMillis;
            String str8 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(jCurrentTimeMillis));
            String str_fixVariableValue = _fixVariableValue(str3);
            String str_fixVariableValue2 = _fixVariableValue(String.valueOf(i));
            String str_fixVariableValue3 = _fixVariableValue(StringUtils.convertObjectToString(obj));
            String str_fixVariableValue4 = _fixVariableValue(StringUtils.convertObjectToString(obj2));
            String str_fixVariableValue5 = _fixVariableValue(StringUtils.convertObjectToString(obj3));
            String str_fixVariableValue6 = _fixVariableValue(StringUtils.convertMapToString(map));
            String str_fixVariableValue7 = _fixVariableValue(DeviceUtils.getImei(SendService.getInstance().context));
            String str_fixVariableValue8 = _fixVariableValue(DeviceUtils.getImsi(SendService.getInstance().context));
            String str_fixVariableValue9 = _fixVariableValue(Build.BRAND);
            String str_fixVariableValue10 = _fixVariableValue(DeviceUtils.getCpuName());
            String str_fixVariableValue11 = _fixVariableValue(str_fixVariableValue7);
            String str_fixVariableValue12 = _fixVariableValue(Build.MODEL);
            String str_fixVariableValue13 = _fixVariableValue(DeviceUtils.getResolution());
            String str_fixVariableValue14 = _fixVariableValue(DeviceUtils.getCarrier(SendService.getInstance().context));
            String str_fixVariableValue15 = _fixVariableValue(str5);
            String str_fixVariableValue16 = _fixVariableValue(str6);
            String str_fixVariableValue17 = _fixVariableValue(str);
            String str_fixVariableValue18 = _fixVariableValue(SendService.getInstance().appVersion);
            String str_fixVariableValue19 = _fixVariableValue(SendService.getInstance().channel);
            String str_fixVariableValue20 = _fixVariableValue(SendService.getInstance().userNick);
            String str_fixVariableValue21 = _fixVariableValue(SendService.getInstance().userNick);
            String str_fixVariableValue22 = _fixVariableValue(DeviceUtils.getCountry());
            String str_fixVariableValue23 = _fixVariableValue(DeviceUtils.getLanguage());
            String str9 = SendService.getInstance().appId;
            if (str9 == null || !str9.contains("aliyunos")) {
                str4 = MUSConfig.ANDROID;
            }
            String str_fixVariableValue24 = _fixVariableValue(Build.VERSION.RELEASE);
            String str10 = "" + s_session_start_timestamp;
            String str_fixVariableValue25 = _fixVariableValue(utdid);
            StringUtils.isBlank("");
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("5.0.1");
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue7);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue8);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue9);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue10);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue11);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue12);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue13);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue14);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue15);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue16);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue19);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue17);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue18);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue20);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue21);
            stringBuffer.append("||");
            stringBuffer.append("-");
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue22);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue23);
            stringBuffer.append("||");
            stringBuffer.append(str4);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue24);
            stringBuffer.append("||");
            stringBuffer.append("mini");
            stringBuffer.append("||");
            stringBuffer.append("1.0");
            stringBuffer.append("||");
            stringBuffer.append(str10);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue25);
            stringBuffer.append("||");
            stringBuffer.append("-");
            stringBuffer.append("||");
            stringBuffer.append("-");
            stringBuffer.append("||");
            stringBuffer.append("-");
            stringBuffer.append("||");
            stringBuffer.append("-");
            stringBuffer.append("||");
            stringBuffer.append(str8);
            stringBuffer.append("||");
            stringBuffer.append(str7);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue2);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue3);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue4);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue5);
            stringBuffer.append("||");
            stringBuffer.append(str_fixVariableValue6);
            String string = stringBuffer.toString();
            HashMap map2 = new HashMap();
            map2.put("stm_x", string.getBytes());
            RestReqDataBuildResult restReqDataBuildResult = new RestReqDataBuildResult();
            restReqDataBuildResult.setReqUrl(RestUrlWrapper.getSignedTransferUrl(str2, null, map2, context, str_fixVariableValue17, str_fixVariableValue19, str_fixVariableValue18, str4, "", str_fixVariableValue25));
            restReqDataBuildResult.setPostReqData(map2);
            return restReqDataBuildResult;
        } catch (Exception e) {
            LogUtil.m1946e("UTRestAPI buildTracePostReqDataObj catch!", e);
            return null;
        }
    }
}
