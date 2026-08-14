package com.alibaba.analytics.core.logbuilder;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.analytics.AnalyticsImp;
import com.alibaba.analytics.core.Constants;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.UTGlobalPropConfigListener;
import com.alibaba.analytics.core.config.UTSampleConfBiz;
import com.alibaba.analytics.core.device.Device;
import com.alibaba.analytics.core.device.DeviceInfo;
import com.alibaba.analytics.core.logbuilder.GoogleAdvertisingIdClient;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.model.UTMCLogFields;
import com.alibaba.analytics.core.network.NetworkUtil;
import com.alibaba.analytics.core.store.LogStoreMgr;
import com.alibaba.analytics.utils.AppInfoUtil;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.MapUtils;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.analytics.utils.UTMCDevice;
import com.alibaba.analytics.version.UTBuildInfo;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class LogAssemble {
    public static String checkField(String str) {
        return StringUtils.isEmpty(str) ? "-" : str;
    }

    public static void copyIfLogMapDoesNotExist(String str, Map<String, String> map, Map<String, String> map2) {
        if (map.containsKey(str) || map2.get(str) == null) {
            return;
        }
        map.put(str, map2.get(str));
    }

    public static void mergeLogMapAndDeviceInfoMap(Map<String, String> map, Map<String, String> map2) {
        LogField logField = LogField.BRAND;
        map.put(logField.toString(), map2.get(logField.toString()));
        LogField logField2 = LogField.DEVICE_MODEL;
        map.put(logField2.toString(), map2.get(logField2.toString()));
        LogField logField3 = LogField.RESOLUTION;
        map.put(logField3.toString(), map2.get(logField3.toString()));
        LogField logField4 = LogField.OS;
        map.put(logField4.toString(), map2.get(logField4.toString()));
        LogField logField5 = LogField.OSVERSION;
        map.put(logField5.toString(), map2.get(logField5.toString()));
        LogField logField6 = LogField.UTDID;
        map.put(logField6.toString(), map2.get(logField6.toString()));
        copyIfLogMapDoesNotExist(LogField.IMEI.toString(), map, map2);
        copyIfLogMapDoesNotExist(LogField.IMSI.toString(), map, map2);
        copyIfLogMapDoesNotExist(LogField.APPVERSION.toString(), map, map2);
        copyIfLogMapDoesNotExist(UTMCLogFields.DEVICE_ID.toString(), map, map2);
        copyIfLogMapDoesNotExist(LogField.LANGUAGE.toString(), map, map2);
        copyIfLogMapDoesNotExist(LogField.ACCESS.toString(), map, map2);
        copyIfLogMapDoesNotExist(LogField.ACCESS_SUBTYPE.toString(), map, map2);
        copyIfLogMapDoesNotExist(LogField.CARRIER.toString(), map, map2);
    }

    public static String assemble(Map<String, String> map) {
        String imsi;
        String imei;
        StringBuilder sb;
        if (map != null && map.size() > 0) {
            Context context = Variables.getInstance().getContext();
            if (context == null && AnalyticsImp.getApplication() != null) {
                context = AnalyticsImp.getApplication().getApplicationContext();
            }
            if (context == null) {
                return null;
            }
            DeviceInfo device = Device.getDevice(context);
            if (device != null) {
                imei = device.getImei();
                imsi = device.getImsi();
            } else {
                imsi = null;
                imei = null;
            }
            if (imei != null && imsi != null) {
                LogField logField = LogField.IMEI;
                if (map.get(logField.toString()) == null) {
                    LogField logField2 = LogField.IMSI;
                    if (map.get(logField2.toString()) == null) {
                        map.put(logField.toString(), imei);
                        map.put(logField2.toString(), imsi);
                    }
                }
            }
            if (!StringUtils.isEmpty(Variables.getInstance().getUsernick())) {
                map.put(LogField.USERNICK.toString(), Variables.getInstance().getUsernick());
            }
            if (!StringUtils.isEmpty(Variables.getInstance().getLongLoginUsernick())) {
                map.put(LogField.LL_USERNICK.toString(), Variables.getInstance().getLongLoginUsernick());
            }
            if (!StringUtils.isEmpty(Variables.getInstance().getUserid())) {
                map.put(LogField.USERID.toString(), Variables.getInstance().getUserid());
            }
            if (!StringUtils.isEmpty(Variables.getInstance().getLongLoingUserid())) {
                map.put(LogField.LL_USERID.toString(), Variables.getInstance().getLongLoingUserid());
            }
            LogField logField3 = LogField.SDKVERSION;
            if (!map.containsKey(logField3.toString())) {
                map.put(logField3.toString(), UTBuildInfo.getInstance().getFullSDKVersion());
            }
            LogField logField4 = LogField.APPKEY;
            if (!map.containsKey(logField4.toString())) {
                map.put(logField4.toString(), Variables.getInstance().getAppkey());
            }
            if (!StringUtils.isEmpty(Variables.getInstance().getChannel())) {
                map.put(LogField.CHANNEL.toString(), Variables.getInstance().getChannel());
            }
            if (!StringUtils.isEmpty(Variables.getInstance().getAppVersion())) {
                map.put(LogField.APPVERSION.toString(), Variables.getInstance().getAppVersion());
            }
            LogField logField5 = LogField.RECORD_TIMESTAMP;
            if (map.containsKey(logField5.toString())) {
                String str = map.get(logField5.toString());
                map.put(logField5.toString(), "" + TimeStampAdjustMgr.getInstance().getCurrentMils(str));
            } else {
                map.put(logField5.toString(), "" + TimeStampAdjustMgr.getInstance().getCurrentMils());
            }
            LogField logField6 = LogField.START_SESSION_TIMESTAMP;
            if (!map.containsKey(logField6.toString())) {
                map.put(logField6.toString(), "" + SessionTimeAndIndexMgr.getInstance().getSessionTimestamp());
            }
            LogField logField7 = LogField.SDKTYPE;
            if (!map.containsKey(logField7.toString())) {
                map.put(logField7.toString(), Constants.getSdkType());
            }
            map.put(LogField.RESERVE5.toString(), Reserve5Helper.getReserve(context));
            Map<String, String> deviceInfo = UTMCDevice.getDeviceInfo(context);
            if (deviceInfo != null) {
                mergeLogMapAndDeviceInfoMap(map, deviceInfo);
                if (map.containsKey(UTMCLogFields.ALIYUN_PLATFORM_FLAG.toString())) {
                    map.put(LogField.OS.toString(), "y");
                }
                LogField logField8 = LogField.RESERVES;
                String str2 = map.get(logField8.toString());
                if (!StringUtils.isEmpty(str2)) {
                    sb = new StringBuilder(str2);
                } else {
                    sb = new StringBuilder(100);
                }
                if (NetworkUtil.isDevice5GSupported(context)) {
                    if (sb.length() > 0) {
                        sb.append(",_spt5g=1");
                    } else {
                        sb.append("_spt5g=1");
                    }
                } else if (sb.length() > 0) {
                    sb.append(",_spt5g=0");
                } else {
                    sb.append("_spt5g=0");
                }
                GoogleAdvertisingIdClient.AdInfo adInfo = GoogleAdvertisingIdClient.getAdInfo();
                if (adInfo != null) {
                    if (adInfo.isLimitAdTrackingEnabled()) {
                        if (sb.length() > 0) {
                            sb.append(",_glat=1");
                        } else {
                            sb.append("_glat=1");
                        }
                    } else {
                        if (sb.length() > 0) {
                            sb.append(",_glat=0");
                        } else {
                            sb.append("_glat=0");
                        }
                        String id = adInfo.getId();
                        if (!TextUtils.isEmpty(id)) {
                            if (sb.length() > 0) {
                                sb.append(",gps_adid=");
                                sb.append(id);
                            } else {
                                sb.append("gps_adid=");
                                sb.append(id);
                            }
                        }
                    }
                }
                UTMCLogFields uTMCLogFields = UTMCLogFields.DEVICE_ID;
                String str3 = map.get(uTMCLogFields.toString());
                if (str3 != null) {
                    if (sb.length() > 0) {
                        sb.append(",_did=");
                        sb.append(str3);
                    } else {
                        sb.append("_did=");
                        sb.append(str3);
                    }
                    map.remove(uTMCLogFields.toString());
                }
                String securityToken = LogAssembleHelper.getSecurityToken(context);
                if (securityToken != null) {
                    LogField logField9 = LogField.UTDID;
                    if (map.containsKey(logField9.toString()) && securityToken.equals(map.get(logField9.toString()))) {
                        securityToken = "utdid";
                    }
                    if (sb.length() > 0) {
                        sb.append(",_umid=");
                        sb.append(securityToken);
                    } else {
                        sb.append("_umid=");
                        sb.append(securityToken);
                    }
                }
                if (Variables.getInstance().isDebugPackage()) {
                    String packageBuildId = Variables.getInstance().getPackageBuildId();
                    if (!TextUtils.isEmpty(packageBuildId)) {
                        if (sb.length() > 0) {
                            sb.append(",_buildid=");
                            sb.append(packageBuildId);
                        } else {
                            sb.append("_buildid=");
                            sb.append(packageBuildId);
                        }
                    }
                }
                if (sb.length() > 0) {
                    sb.append(",_timeAdjust=");
                    sb.append(TimeStampAdjustMgr.getInstance().getAdjustFlag() ? "1" : "0");
                } else {
                    sb.append("_timeAdjust=");
                    sb.append(TimeStampAdjustMgr.getInstance().getAdjustFlag() ? "1" : "0");
                }
                String str4 = map.get(logField4.toString());
                String appkey = Variables.getInstance().getAppkey();
                if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(appkey) && !appkey.equalsIgnoreCase(str4)) {
                    if (sb.length() > 0) {
                        sb.append(",_mak=");
                        sb.append(appkey);
                    } else {
                        sb.append("_mak=");
                        sb.append(appkey);
                    }
                }
                String str5 = UTMCDevice.isPad(Variables.getInstance().getContext()) ? "1" : "0";
                if (sb.length() > 0) {
                    sb.append(",_pad=");
                    sb.append(str5);
                } else {
                    sb.append("_pad=");
                    sb.append(str5);
                }
                String channle2ForPreLoadApk = AppInfoUtil.getChannle2ForPreLoadApk(context);
                Logger.m1871sd("LogAssemble", "channel2", channle2ForPreLoadApk);
                if (!TextUtils.isEmpty(channle2ForPreLoadApk)) {
                    if (sb.length() > 0) {
                        sb.append(",_channel2=");
                        sb.append(channle2ForPreLoadApk);
                    } else {
                        sb.append("_channel2=");
                        sb.append(channle2ForPreLoadApk);
                    }
                }
                String openid = Variables.getInstance().getOpenid();
                if (!StringUtils.isEmpty(openid)) {
                    if (sb.length() > 0) {
                        sb.append(",_openid=");
                        sb.append(openid);
                    } else {
                        sb.append("_openid=");
                        sb.append(openid);
                    }
                }
                String str6 = map.get("UTPVID_T");
                if (!TextUtils.isEmpty(str6)) {
                    if (sb.length() > 0) {
                        sb.append(",_t=");
                        sb.append(str6);
                    } else {
                        sb.append("_t=");
                        sb.append(str6);
                    }
                    map.remove("UTPVID_T");
                }
                String userSite = Variables.getInstance().getUserSite();
                if (!TextUtils.isEmpty(userSite)) {
                    if (sb.length() > 0) {
                        sb.append(",_ut_site=");
                        sb.append(userSite);
                    } else {
                        sb.append("_ut_site=");
                        sb.append(userSite);
                    }
                }
                String longLoginUsersite = Variables.getInstance().getLongLoginUsersite();
                if (!TextUtils.isEmpty(longLoginUsersite)) {
                    if (sb.length() > 0) {
                        sb.append(",_ut_lsite=");
                        sb.append(longLoginUsersite);
                    } else {
                        sb.append("_ut_lsite=");
                        sb.append(longLoginUsersite);
                    }
                }
                Map<String, String> sessionProperties = Variables.getInstance().getSessionProperties();
                if (sessionProperties != null && sessionProperties.size() > 0) {
                    String strConvertMapToStringWithUrlEncoder = StringUtils.convertMapToStringWithUrlEncoder(sessionProperties);
                    if (!StringUtils.isEmpty(strConvertMapToStringWithUrlEncoder)) {
                        if (sb.length() > 0) {
                            sb.append(SymbolExpUtil.SYMBOL_COMMA);
                            sb.append(strConvertMapToStringWithUrlEncoder);
                        } else {
                            sb.append(strConvertMapToStringWithUrlEncoder);
                        }
                    }
                }
                map.put(logField8.toString(), sb.toString());
                removeGlobalProp(map);
                return assembleWithFullFields(map);
            }
        }
        return null;
    }

    public static void removeGlobalProp(Map<String, String> map) {
        try {
            List<String> blackGlobalPropList = UTGlobalPropConfigListener.getInstance().getBlackGlobalPropList(map.get(LogField.EVENTID.toString()));
            if (blackGlobalPropList != null) {
                Iterator<String> it = blackGlobalPropList.iterator();
                while (it.hasNext()) {
                    map.remove(it.next());
                }
            }
        } catch (Exception unused) {
        }
    }

    public static String assembleWithFullFields(Map<String, String> map) {
        boolean z;
        String string;
        LogField logField;
        Map<String, String> mapCheckMapFields = FieldCheck.checkMapFields(map);
        boolean z2 = true;
        boolean z3 = truncLog(mapCheckMapFields, LogField.ARG3.toString()) || (truncLog(mapCheckMapFields, LogField.ARG2.toString()) || truncLog(mapCheckMapFields, LogField.ARG1.toString()));
        StringBuffer stringBuffer = new StringBuffer();
        LogField[] logFieldArrValues = LogField.values();
        int length = logFieldArrValues.length;
        int i = 0;
        while (true) {
            String strConvertObjectToString = null;
            if (i >= length || (logField = logFieldArrValues[i]) == LogField.ARGS) {
                break;
            }
            if (mapCheckMapFields.containsKey(logField.toString())) {
                strConvertObjectToString = StringUtils.convertObjectToString(mapCheckMapFields.get(logField.toString()));
                mapCheckMapFields.remove(logField.toString());
            }
            stringBuffer.append(checkField(strConvertObjectToString));
            stringBuffer.append("||");
            i++;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        if (mapCheckMapFields.containsKey("__UT_GLOBAL_ARGS__")) {
            stringBuffer2.append(mapCheckMapFields.remove("__UT_GLOBAL_ARGS__"));
            z = false;
        } else {
            z = true;
        }
        String strRemove = mapCheckMapFields.remove("__UT_TMP_ARGS__");
        LogField logField2 = LogField.ARGS;
        if (mapCheckMapFields.containsKey(logField2.toString())) {
            String strConvertObjectToString2 = StringUtils.convertObjectToString(mapCheckMapFields.get(logField2.toString()));
            if (z) {
                stringBuffer2.append(checkField(strConvertObjectToString2));
            } else {
                stringBuffer2.append(SymbolExpUtil.SYMBOL_COMMA);
                stringBuffer2.append(checkField(strConvertObjectToString2));
            }
            mapCheckMapFields.remove(logField2.toString());
            z = false;
        }
        for (String str : mapCheckMapFields.keySet()) {
            String strConvertObjectToString3 = mapCheckMapFields.containsKey(str) ? StringUtils.convertObjectToString(mapCheckMapFields.get(str)) : null;
            if (z) {
                if ("StackTrace".equals(str)) {
                    stringBuffer2.append("StackTrace=====>");
                    stringBuffer2.append(strConvertObjectToString3);
                } else {
                    stringBuffer2.append(checkField(str));
                    stringBuffer2.append("=");
                    stringBuffer2.append(strConvertObjectToString3);
                }
                z = false;
            } else if ("StackTrace".equals(str)) {
                stringBuffer2.append(SymbolExpUtil.SYMBOL_COMMA);
                stringBuffer2.append("StackTrace=====>");
                stringBuffer2.append(strConvertObjectToString3);
            } else {
                stringBuffer2.append(SymbolExpUtil.SYMBOL_COMMA);
                stringBuffer2.append(checkField(str));
                stringBuffer2.append("=");
                stringBuffer2.append(strConvertObjectToString3);
            }
        }
        if (!StringUtils.isEmpty(strRemove)) {
            if (z) {
                stringBuffer2.append("_ut_tmp=1");
                stringBuffer2.append(SymbolExpUtil.SYMBOL_COMMA);
                stringBuffer2.append(strRemove);
            } else {
                stringBuffer2.append(SymbolExpUtil.SYMBOL_COMMA);
                stringBuffer2.append("_ut_tmp=1");
                stringBuffer2.append(SymbolExpUtil.SYMBOL_COMMA);
                stringBuffer2.append(strRemove);
            }
        }
        int length2 = stringBuffer2.length();
        if (length2 < 1) {
            string = "-";
        } else if (length2 > 40960) {
            String str2 = map.get(LogField.EVENTID.toString());
            if (!isAppMonitor(str2)) {
                if (!is19998(str2)) {
                    Logger.m1868e("LogAssemble", "truncLog field", LogField.ARGS.toString(), "length", Integer.valueOf(length2));
                    string = stringBuffer2.substring(0, 40960);
                } else if (length2 > 245760) {
                    Logger.m1868e("LogAssemble", "truncLog field", LogField.ARGS.toString(), "length", Integer.valueOf(length2));
                    string = stringBuffer2.substring(0, 245760);
                } else {
                    string = stringBuffer2.toString();
                    z2 = z3;
                }
                z3 = z2;
            } else if (length2 > 409600) {
                Logger.m1868e("LogAssemble", "truncLog field", LogField.ARGS.toString(), "length", Integer.valueOf(length2));
                string = stringBuffer2.substring(0, 409600);
                z3 = z2;
            } else {
                string = stringBuffer2.toString();
                z2 = z3;
                z3 = z2;
            }
        } else {
            string = stringBuffer2.toString();
        }
        stringBuffer.append(string);
        String string2 = stringBuffer.toString();
        if (z3) {
            sendTruncLogEvent(string2);
        }
        return string2;
    }

    public static boolean isAppMonitor(String str) {
        return "65501".equalsIgnoreCase(str) || "65502".equalsIgnoreCase(str) || "65503".equalsIgnoreCase(str);
    }

    public static boolean is19998(String str) {
        return "19998".equalsIgnoreCase(str);
    }

    public static Map<String, String> disassemble(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        HashMap map = new HashMap();
        String[] lSplitResult = getLSplitResult(str, 34);
        if (lSplitResult != null && lSplitResult.length > 0) {
            int i = 0;
            for (LogField logField : LogField.values()) {
                if (i < lSplitResult.length && lSplitResult[i] != null) {
                    map.put(logField.toString(), lSplitResult[i]);
                }
                i++;
            }
        }
        return map;
    }

    public static String[] getLSplitResult(String str, int i) {
        int i2;
        String[] strArr = new String[i];
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i2 = i - 1;
            if (i3 >= i2) {
                break;
            }
            int iIndexOf = str.indexOf("||", i4);
            if (iIndexOf == -1) {
                strArr[i3] = str.substring(i4);
                break;
            }
            strArr[i3] = str.substring(i4, iIndexOf);
            i4 = iIndexOf + 2;
            i3++;
        }
        strArr[i2] = str.substring(i4);
        return strArr;
    }

    public static boolean truncLog(Map<String, String> map, String str) {
        String str2 = map.get(str);
        if (TextUtils.isEmpty(str2) || str2.length() <= 40960) {
            return false;
        }
        Logger.m1868e("LogAssemble truncLog", "field", str, "length", Integer.valueOf(str2.length()));
        map.put(str, str2.substring(0, 40960));
        return true;
    }

    public static void sendTruncLogEvent(String str) {
        if (!UTSampleConfBiz.getInstance().isSampleSuccess(UTMini.EVENTID_AGOO, "TRUNC_LOG")) {
            Logger.m1865d("sendTruncLogEvent", "TRUNC_LOG is discarded!");
            return;
        }
        Map<String, String> mapDisassemble = disassemble(str);
        if (mapDisassemble == null) {
            return;
        }
        String str2 = mapDisassemble.get(LogField.PAGE.toString());
        String str3 = mapDisassemble.get(LogField.EVENTID.toString());
        String str4 = mapDisassemble.get(LogField.ARG1.toString());
        String str5 = mapDisassemble.get(LogField.ARG2.toString());
        String str6 = mapDisassemble.get(LogField.ARG3.toString());
        String str7 = mapDisassemble.get(LogField.ARGS.toString());
        String str8 = mapDisassemble.get(LogField.RESERVE3.toString());
        HashMap map = new HashMap();
        map.put("PN", str2);
        map.put("EID", str3);
        map.put("A1", getSubString(str4));
        map.put("A2", getSubString(str5));
        map.put("A3", getSubString(str6));
        map.put("AS", getSubString(str7));
        map.put("R3", str8);
        LogStoreMgr.getInstance().add(new Log("UT_ANALYTICS", "19999", "TRUNC_LOG", "", "", MapUtils.convertToUrlEncodedMap(map)));
    }

    public static String getSubString(String str) {
        return (TextUtils.isEmpty(str) || str.length() <= 1024) ? str : str.substring(0, 1024);
    }
}
