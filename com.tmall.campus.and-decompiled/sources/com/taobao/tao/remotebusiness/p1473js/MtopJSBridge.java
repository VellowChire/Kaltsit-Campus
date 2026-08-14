package com.taobao.tao.remotebusiness.p1473js;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.anythink.core.p215e.C5263b;
import com.mobile.auth.BuildConfig;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.remotebusiness.IInteractingListener;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.IRemoteCacheListener;
import com.taobao.tao.remotebusiness.IRemoteListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.login.IRemoteLogin;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.instanceconfigs.InstanceConfigsManager;
import mtopsdk.instanceconfigs.MtopExternalInstanceConfigsData;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.JsonTypeEnum;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.global.MtopConfig;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.IWVRequestInterceptor;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopAccountSiteUtils;
import mtopsdk.mtop.intf.MtopSetting;
import mtopsdk.mtop.util.ErrorConstant;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.security.util.SignConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class MtopJSBridge {
    public static ConcurrentHashMap<String, CopyOnWriteArrayList<JsParams>> sJsParamsMap = new ConcurrentHashMap<>();
    public static volatile ScheduledExecutorService scheduledExecutorService;

    public static void sendMtopRequest(Map<String, Object> map, @NonNull IRemoteBaseListener iRemoteBaseListener) {
        if (iRemoteBaseListener == null) {
            TBSdkLog.m86610e("mtopsdk.MtopJSBridge", "illegal param listener.");
            return;
        }
        if (map == null || map.isEmpty()) {
            TBSdkLog.m86610e("mtopsdk.MtopJSBridge", "illegal param jsParamMap.");
            iRemoteBaseListener.onSystemError(0, new MtopResponse(ErrorConstant.ERRCODE_ILLEGAL_JSPARAM_ERROR, ErrorConstant.ERRMSG_ILLEGAL_JSPARAM_ERROR), null);
            return;
        }
        int i = 20000;
        try {
            int iIntValue = ((Integer) map.get("timeout")).intValue();
            if (iIntValue >= 0) {
                i = 60000;
                if (iIntValue <= 60000) {
                    i = iIntValue;
                }
            }
        } catch (Exception unused) {
            TBSdkLog.m86610e("mtopsdk.MtopJSBridge", "parse timeout (jsParam field) error.");
        }
        if (mtopInstanceNotExist(map, iRemoteBaseListener, i)) {
            return;
        }
        executeRequest(map, iRemoteBaseListener, i);
    }

    public static void executeRequest(Map<String, Object> map, @NonNull IRemoteBaseListener iRemoteBaseListener, int i) {
        MtopBusiness mtopBusinessBuildMtopBusiness = buildMtopBusiness(map);
        if (mtopBusinessBuildMtopBusiness == null) {
            iRemoteBaseListener.onSystemError(0, new MtopResponse(ErrorConstant.ERRCODE_PARSE_JSPARAM_ERROR, ErrorConstant.ERRMSG_PARSE_JSPARAM_ERROR), null);
            return;
        }
        TBSdkLog.m86611e("mtopsdk.MtopJSBridge", mtopBusinessBuildMtopBusiness.getSeqNo(), "jsparam jsParamMap." + map);
        if (SwitchConfig.getInstance().isEnableJsBridgeTimeout() && SwitchConfig.getInstance().jsBridgeTimeoutApiSet != null && SwitchConfig.getInstance().jsBridgeTimeoutApiSet.contains(mtopBusinessBuildMtopBusiness.request.getKey()) && i > 3000) {
            int i2 = i / 2;
            mtopBusinessBuildMtopBusiness.setSocketTimeoutMilliSecond(i2);
            MtopNetworkProp mtopNetworkProp = mtopBusinessBuildMtopBusiness.mtopProp;
            if (mtopNetworkProp != null) {
                mtopNetworkProp.isTimeoutEnable = true;
            }
            TBSdkLog.m86611e("mtopsdk.MtopJSBridge", mtopBusinessBuildMtopBusiness.getSeqNo(), "[setSocketTimeoutMilliSecond]before=" + i + ", after=" + i2);
        }
        final MtopJSListener mtopJSListener = new MtopJSListener(mtopBusinessBuildMtopBusiness, iRemoteBaseListener, i);
        mtopBusinessBuildMtopBusiness.registerListener((IRemoteListener) mtopJSListener);
        mtopBusinessBuildMtopBusiness.startRequest();
        getScheduledExecutorService().schedule(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.1
            @Override // java.lang.Runnable
            public void run() {
                mtopJSListener.onTimeOut();
            }
        }, i, TimeUnit.MILLISECONDS);
    }

    public static boolean mtopInstanceNotExist(Map<String, Object> map, IRemoteBaseListener iRemoteBaseListener, final int i) {
        IWVRequestInterceptor iWVRequestInterceptor;
        HashMap<String, String> mapIntercept;
        if (SwitchConfig.getInstance().dynamicInjectMtopInstance()) {
            try {
                JSONObject jSONObject = new JSONObject((Map<?, ?>) map);
                String string = jSONObject.getString("api");
                String strOptString = jSONObject.optString("v", AtomString.ATOM__star_);
                String strOptString2 = jSONObject.optString("pageUrl");
                final String strOptString3 = jSONObject.optString("accountSite", "");
                if (TextUtils.isEmpty(strOptString3) && (iWVRequestInterceptor = MtopSetting.sWVRequestInterceptor) != null && (mapIntercept = iWVRequestInterceptor.intercept(string, strOptString, strOptString2)) != null && mapIntercept.size() > 0) {
                    strOptString3 = mapIntercept.get("accountSite");
                }
                if (StringUtils.isNotBlank(strOptString3) && StringUtils.isBlank(MtopAccountSiteUtils.getInstanceId(strOptString3))) {
                    final Mtop mtop = Mtop.getInstance(Mtop.InterfaceC25476Id.INNER);
                    if (getMtopFromAccountSite(mtop, strOptString3, -1L, true) != null) {
                        return false;
                    }
                    CopyOnWriteArrayList<JsParams> copyOnWriteArrayList = sJsParamsMap.get(strOptString3);
                    if (copyOnWriteArrayList != null) {
                        copyOnWriteArrayList.add(new JsParams(map, iRemoteBaseListener, i));
                        return true;
                    }
                    CopyOnWriteArrayList<JsParams> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                    copyOnWriteArrayList2.add(new JsParams(map, iRemoteBaseListener, i));
                    sJsParamsMap.put(strOptString3, copyOnWriteArrayList2);
                    MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.2
                        @Override // java.lang.Runnable
                        public void run() {
                            MtopJSBridge.getMtopFromAccountSite(mtop, strOptString3, i, false);
                            CopyOnWriteArrayList<JsParams> copyOnWriteArrayList3 = (CopyOnWriteArrayList) MtopJSBridge.sJsParamsMap.get(strOptString3);
                            for (JsParams jsParams : copyOnWriteArrayList3) {
                                MtopJSBridge.executeRequest(jsParams.mJsParamMap, jsParams.mListener, jsParams.mTimeout);
                            }
                            copyOnWriteArrayList3.clear();
                            MtopJSBridge.sJsParamsMap.remove(strOptString3);
                        }
                    });
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0132 A[PHI: r10
  0x0132: PHI (r10v8 java.lang.String) = (r10v3 java.lang.String), (r10v3 java.lang.String), (r10v3 java.lang.String), (r10v10 java.lang.String) binds: [B:26:0x00d5, B:28:0x00db, B:30:0x00e1, B:32:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0159 A[Catch: Exception -> 0x007a, TRY_ENTER, TryCatch #4 {Exception -> 0x007a, blocks: (B:6:0x0042, B:7:0x004b, B:9:0x0051, B:11:0x006e, B:13:0x0072, B:18:0x0087, B:25:0x00d3, B:27:0x00d7, B:29:0x00dd, B:31:0x00e3, B:33:0x00f0, B:37:0x00fb, B:39:0x0109, B:41:0x0112, B:43:0x011a, B:45:0x0123, B:47:0x0129, B:64:0x0159, B:66:0x015f, B:160:0x0348), top: B:187:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MtopBusiness buildMtopBusiness(Map<String, Object> map) {
        String str;
        MtopBusiness mtopBusiness;
        JSONObject jSONObject;
        String string;
        String strOptString;
        String str2;
        String str3;
        String str4;
        String str5;
        String string2;
        HashMap map2;
        MtopRequest mtopRequest;
        String strOptString2;
        String strOptString3;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String instanceId;
        String str11;
        String str12;
        HashMap map3;
        Mtop mtop;
        HashMap<String, String> mapIntercept;
        String str13 = HttpHeaderConstant.X_UA;
        String str14 = "?";
        String str15 = "type";
        try {
            jSONObject = new JSONObject((Map<?, ?>) map);
            string = jSONObject.getString("api");
            strOptString = jSONObject.optString("v", AtomString.ATOM__star_);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                str2 = HttpHeaderConstant.X_UA;
                str3 = "?";
                str4 = "type";
                str5 = "mtopsdk.MtopJSBridge";
                string2 = "{}";
                map2 = null;
            } else {
                str5 = "mtopsdk.MtopJSBridge";
                try {
                    map2 = new HashMap();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String str16 = str13;
                        String next = itKeys.next();
                        String str17 = str14;
                        Object obj = jSONObjectOptJSONObject.get(next);
                        String str18 = str15;
                        map2.put(next, obj.toString());
                        if (!(obj instanceof JSONArray) && !(obj instanceof JSONObject)) {
                            jSONObjectOptJSONObject.put(next, obj.toString());
                        }
                        str14 = str17;
                        str13 = str16;
                        str15 = str18;
                    }
                    str2 = str13;
                    str3 = str14;
                    str4 = str15;
                    string2 = jSONObjectOptJSONObject.toString();
                } catch (Exception e) {
                    e = e;
                    str = str5;
                    mtopBusiness = null;
                    TBSdkLog.m86613e(str, "parse mtop jsParamMap error, jsParamMap=" + map, e);
                    return mtopBusiness;
                }
            }
            try {
                boolean zOptBoolean = jSONObject.optBoolean("needLogin", false);
                String strOptString4 = jSONObject.optString("sessionOption", "AutoLoginAndManualLogin");
                mtopRequest = new MtopRequest();
                mtopRequest.setApiName(string);
                mtopRequest.setVersion(strOptString);
                mtopRequest.setNeedEcode(zOptBoolean);
                mtopRequest.setData(string2);
                mtopRequest.dataParams = map2;
                strOptString2 = jSONObject.optString("pageUrl");
                strOptString3 = jSONObject.optString("accountSite", "");
                str6 = strOptString4;
                str7 = "taobao";
            } catch (Exception e2) {
                e = e2;
                str = str5;
            }
        } catch (Exception e3) {
            e = e3;
            str = "mtopsdk.MtopJSBridge";
        }
        if (TextUtils.isEmpty(strOptString3)) {
            IWVRequestInterceptor iWVRequestInterceptor = MtopSetting.sWVRequestInterceptor;
            if (iWVRequestInterceptor == null || (mapIntercept = iWVRequestInterceptor.intercept(string, strOptString, strOptString2)) == null || mapIntercept.size() <= 0) {
                str10 = "";
            } else {
                strOptString3 = mapIntercept.get("accountSite");
                if (!TextUtils.isEmpty(strOptString3)) {
                    str10 = TextUtils.equals("taobao", strOptString3) ? "2" : "";
                    String str19 = mapIntercept.get("needLogin");
                    String str20 = mapIntercept.get("sessionOption");
                    if (str19 != null && (str19.equalsIgnoreCase("true") || str19.equalsIgnoreCase("false"))) {
                        mtopRequest.setNeedEcode(Boolean.parseBoolean(str19));
                    }
                    if (str20 != null && (str20.equalsIgnoreCase("AutoLoginOnly") || str20.equalsIgnoreCase("AutoLoginAndManualLogin"))) {
                        str6 = str20;
                    }
                }
            }
            TBSdkLog.m86613e(str, "parse mtop jsParamMap error, jsParamMap=" + map, e);
            return mtopBusiness;
        }
        if (TextUtils.equals("taobao", strOptString3)) {
            str10 = "1";
        } else {
            str8 = str6;
            str9 = "";
            if (TextUtils.isEmpty(strOptString3)) {
                str7 = strOptString3;
            } else {
                str9 = "0";
            }
            instanceId = MtopAccountSiteUtils.getInstanceId(str7);
            if (TextUtils.isEmpty(instanceId)) {
                Mtop mtop2 = Mtop.getInstance(instanceId);
                if (mtop2 != null) {
                    MtopBusiness mtopBusinessBuild = MtopBusiness.build(mtop2, mtopRequest);
                    try {
                        if (!TextUtils.isEmpty(str9) && !TextUtils.isEmpty(instanceId) && (mtop = Mtop.getInstance(instanceId)) != null) {
                            MtopStatistics mtopStatistics = new MtopStatistics(mtop.getMtopConfig().uploadStats, null);
                            HashSet hashSet = new HashSet();
                            hashSet.add("webUrl");
                            hashSet.add("api");
                            hashSet.add("version");
                            String str21 = str4;
                            hashSet.add(str21);
                            HashMap map4 = new HashMap();
                            if (!TextUtils.isEmpty(strOptString2)) {
                                String str22 = str3;
                                String str23 = strOptString2.contains(str22) ? StringUtils.splitString(strOptString2, str22)[0] : strOptString2;
                                map4.put("webUrl", str23);
                                map4.put("api", string);
                                map4.put("version", strOptString);
                                map4.put(str21, str9);
                                mtopStatistics.commitSiteTypeMonitorPoint(map4, hashSet);
                            }
                        }
                        mtopBusinessBuild.showLoginUI(!"AutoLoginOnly".equalsIgnoreCase(str8));
                        String strOptString5 = jSONObject.optString("method", "GET");
                        MethodEnum methodEnum = MethodEnum.POST;
                        if (methodEnum.getMethod().equalsIgnoreCase(strOptString5)) {
                            mtopBusinessBuild.reqMethod(methodEnum);
                        }
                        String strOptString6 = jSONObject.optString("mpHost", "");
                        if (StringUtils.isNotBlank(strOptString6)) {
                            mtopBusinessBuild.setCustomDomain(strOptString6);
                        }
                        if (jSONObject.optInt("secType", 0) > 0) {
                            mtopBusinessBuild.useWua();
                        }
                        String strOptString7 = jSONObject.optString("dataType", "");
                        if (!StringUtils.isBlank(strOptString7) && ("json".equals(strOptString7) || "originaljson".equals(strOptString7))) {
                            mtopBusinessBuild.setJsonType(JsonTypeEnum.valueOf(strOptString7.toUpperCase(Locale.US)));
                        }
                        String strOptString8 = jSONObject.optString("bizId", "");
                        String strOptString9 = jSONObject.optString("bizTopic", "");
                        if (!StringUtils.isBlank(strOptString8)) {
                            mtopBusinessBuild.setBizId(strOptString8);
                        }
                        if (!StringUtils.isBlank(strOptString9)) {
                            mtopBusinessBuild.setBizTopic(strOptString9);
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ext_headers");
                        if (jSONObjectOptJSONObject2 != null) {
                            map3 = new HashMap();
                            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                            str11 = "";
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                String string3 = jSONObjectOptJSONObject2.getString(next2);
                                if (!TextUtils.isEmpty(next2) && !TextUtils.isEmpty(string3)) {
                                    if ("referer".equalsIgnoreCase(next2)) {
                                        str11 = next2;
                                    }
                                    map3.put(next2, string3);
                                }
                            }
                            str12 = str2;
                        } else {
                            str11 = "";
                            str12 = str2;
                            map3 = null;
                        }
                        String strOptString10 = jSONObject.optString(str12);
                        if (!StringUtils.isBlank(strOptString10)) {
                            if (map3 == null) {
                                map3 = new HashMap();
                            }
                            map3.put(str12, URLEncoder.encode(strOptString10, SymbolExpUtil.CHARSET_UTF8));
                        }
                        if (SwitchConfig.getInstance().isAddRefererField()) {
                            String strOptString11 = jSONObject.optString("referer");
                            if (!StringUtils.isBlank(strOptString11)) {
                                if (map3 == null) {
                                    map3 = new HashMap();
                                }
                                if (StringUtils.isBlank(str11)) {
                                    map3.put("referer", strOptString11);
                                } else {
                                    map3.put(str11, strOptString11);
                                }
                            }
                        }
                        mtopBusinessBuild.headers((Map<String, String>) map3);
                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("ext_querys");
                        if (jSONObjectOptJSONObject3 != null) {
                            Iterator<String> itKeys3 = jSONObjectOptJSONObject3.keys();
                            while (itKeys3.hasNext()) {
                                String next3 = itKeys3.next();
                                String string4 = jSONObjectOptJSONObject3.getString(next3);
                                if (!TextUtils.isEmpty(next3) && !TextUtils.isEmpty(string4)) {
                                    mtopBusinessBuild.addHttpQueryParameter(next3, string4);
                                }
                            }
                        }
                        String strOptString12 = jSONObject.optString("ttid");
                        if (!StringUtils.isBlank(strOptString12)) {
                            mtopBusinessBuild.ttid(strOptString12);
                        }
                        if (!StringUtils.isBlank(strOptString2)) {
                            mtopBusinessBuild.setPageUrl(strOptString2);
                        }
                        mtopBusinessBuild.setReqSource(1);
                        String strOptString13 = jSONObject.optString(Constants.KEY_USER_ID);
                        if (!StringUtils.isBlank(strOptString13)) {
                            mtopBusinessBuild.setUserInfo(strOptString13);
                        }
                        mtopBusinessBuild.allowSwitchToPOST(jSONObject.optBoolean("allowSwitchToPOST", false));
                        if (!jSONObject.optBoolean("retryForbidden", false)) {
                            return mtopBusinessBuild;
                        }
                        mtopBusinessBuild.retryTime(0);
                        return mtopBusinessBuild;
                    } catch (Exception e4) {
                        e = e4;
                        mtopBusiness = mtopBusinessBuild;
                        str = str5;
                    }
                } else {
                    str = str5;
                    try {
                        TBSdkLog.m86610e(str, "get mtop instance by instanceId fail, instanceId is: " + instanceId);
                        return null;
                    } catch (Exception e5) {
                        e = e5;
                        mtopBusiness = null;
                        TBSdkLog.m86613e(str, "parse mtop jsParamMap error, jsParamMap=" + map, e);
                        return mtopBusiness;
                    }
                }
            } else {
                str = str5;
                try {
                    TBSdkLog.m86610e(str, "accountSite not bind mtop instance id, site: " + str7);
                    return null;
                } catch (Exception e6) {
                    e = e6;
                    mtopBusiness = null;
                    TBSdkLog.m86613e(str, "parse mtop jsParamMap error, jsParamMap=" + map, e);
                    return mtopBusiness;
                }
            }
        }
        str9 = str10;
        str8 = str6;
        if (TextUtils.isEmpty(strOptString3)) {
        }
        instanceId = MtopAccountSiteUtils.getInstanceId(str7);
        if (TextUtils.isEmpty(instanceId)) {
        }
    }

    public static Mtop getMtopFromAccountSite(Mtop mtop, String str, long j, boolean z) {
        MtopExternalInstanceConfigsData.InstanceConfig remoteInstanceConfig;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (mtop != null && !StringUtils.isBlank(str)) {
            MtopConfig mtopConfig = mtop.getMtopConfig();
            if (z) {
                remoteInstanceConfig = InstanceConfigsManager.getInstance().getLocalInstanceConfig(mtopConfig.context, mtopConfig.appKey, str);
            } else {
                remoteInstanceConfig = InstanceConfigsManager.getInstance().getRemoteInstanceConfig(mtopConfig.context, mtopConfig.appKey, str, j);
            }
            if (remoteInstanceConfig != null && !StringUtils.isBlank(remoteInstanceConfig.instanceId) && !StringUtils.isBlank(remoteInstanceConfig.accountSite)) {
                try {
                    List<Map<String, String>> list = remoteInstanceConfig.domains;
                    String str7 = "";
                    if (list == null || list.size() <= 2) {
                        str2 = "";
                        str3 = str2;
                        str4 = str3;
                    } else {
                        str2 = "";
                        str3 = str2;
                        str4 = str3;
                        for (Map<String, String> map : list) {
                            String str8 = map.get(SignConstants.MIDDLE_PARAM_ENV);
                            String str9 = map.get(C5263b.a.f18272H);
                            if (StringUtils.isNotBlank(str8) && StringUtils.isNotBlank(str9)) {
                                if (StringUtils.isStringEqual(str8, "pre")) {
                                    str2 = str9;
                                } else if (StringUtils.isStringEqual(str8, BuildConfig.FLAVOR_env)) {
                                    str3 = str9;
                                } else if (StringUtils.isStringEqual(str8, "daily")) {
                                    str4 = str9;
                                }
                            }
                        }
                    }
                    Map<String, String> map2 = remoteInstanceConfig.loginConfig;
                    if (map2 == null) {
                        str5 = "";
                        str6 = str5;
                    } else {
                        str7 = map2.get("implClass");
                        str6 = map2.get(AtomString.ATOM_function);
                        str5 = map2.get("parameter");
                    }
                    if (!StringUtils.isBlank(str2) && !StringUtils.isBlank(str3) && !StringUtils.isBlank(str4) && !StringUtils.isBlank(str7) && !StringUtils.isBlank(str6) && !StringUtils.isBlank(str5)) {
                        Mtop mtopInstance = Mtop.instance(remoteInstanceConfig.instanceId, mtop.getMtopConfig().context);
                        MtopSetting.setMtopDomain(remoteInstanceConfig.instanceId, str3, str2, str4);
                        IRemoteLogin iRemoteLogin = (IRemoteLogin) Class.forName(str7).getMethod(str6, String.class).invoke(null, remoteInstanceConfig.accountSite);
                        if (iRemoteLogin != null) {
                            RemoteLogin.setLoginImpl(mtopInstance, iRemoteLogin);
                            MtopAccountSiteUtils.bindInstanceId(remoteInstanceConfig.instanceId, remoteInstanceConfig.accountSite);
                            return mtopInstance;
                        }
                    }
                    return null;
                } catch (Exception e) {
                    TBSdkLog.m86613e("mtopsdk.MtopJSBridge", "do generateMtopFromRemoteInstanceId error.", e);
                }
            }
        }
        return null;
    }

    public static ScheduledExecutorService getScheduledExecutorService() {
        if (scheduledExecutorService == null) {
            synchronized (MtopJSBridge.class) {
                try {
                    if (scheduledExecutorService == null) {
                        scheduledExecutorService = new ScheduledThreadPoolExecutor(1, new DefaultThreadFactory());
                    }
                } finally {
                }
            }
        }
        return scheduledExecutorService;
    }

    public static class MtopJSListener implements IRemoteBaseListener, IRemoteCacheListener, IInteractingListener {
        public MtopResponse cachedResponse;
        public final IRemoteBaseListener listener;
        public final MtopBusiness mtopBusiness;
        public long timeout;
        public AtomicBoolean isFinish = new AtomicBoolean(false);
        public AtomicBoolean ignoreTimeout = new AtomicBoolean(false);
        public AtomicLong loginDuration = new AtomicLong(0);

        public MtopJSListener(MtopBusiness mtopBusiness, IRemoteBaseListener iRemoteBaseListener, int i) {
            this.mtopBusiness = mtopBusiness;
            this.listener = iRemoteBaseListener;
            this.timeout = i;
        }

        public void onTimeOut() {
            MtopNetworkProp mtopNetworkProp;
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m86610e("mtopsdk.MtopJSBridge", "callback onTimeOut");
            }
            if (this.ignoreTimeout.get()) {
                TBSdkLog.m86610e("mtopsdk.MtopJSBridge", "onInteracting callback ignoreTimeout");
                MtopBusiness mtopBusiness = this.mtopBusiness;
                if (mtopBusiness == null || (mtopNetworkProp = mtopBusiness.mtopProp) == null) {
                    return;
                }
                mtopNetworkProp.isLoginTimeout = true;
                return;
            }
            if (!this.isFinish.compareAndSet(false, true)) {
                TBSdkLog.m86610e("mtopsdk.MtopJSBridge", "onTimeOut task is finish");
                return;
            }
            this.mtopBusiness.cancelRequest();
            try {
                MtopResponse mtopResponse = this.cachedResponse;
                if (mtopResponse != null) {
                    this.listener.onSuccess(0, mtopResponse, null, null);
                } else {
                    this.listener.onSystemError(0, null, null);
                }
            } catch (Exception e) {
                TBSdkLog.m86613e("mtopsdk.MtopJSBridge", "do onTimeOut callback error.", e);
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onSuccess(final int i, final MtopResponse mtopResponse, final BaseOutDo baseOutDo, final Object obj) {
            if (this.isFinish.compareAndSet(false, true)) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m86607d("mtopsdk.MtopJSBridge", "callback onSuccess");
                }
                MtopJSBridge.getScheduledExecutorService().submit(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.MtopJSListener.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            MtopJSListener.this.listener.onSuccess(i, mtopResponse, baseOutDo, obj);
                        } catch (Exception e) {
                            TBSdkLog.m86613e("mtopsdk.MtopJSBridge", "do onSuccess callback error.", e);
                        }
                    }
                });
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onError(final int i, final MtopResponse mtopResponse, final Object obj) {
            if (this.isFinish.compareAndSet(false, true)) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m86607d("mtopsdk.MtopJSBridge", "callback onError");
                }
                MtopJSBridge.getScheduledExecutorService().submit(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.MtopJSListener.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            MtopJSListener.this.listener.onError(i, mtopResponse, obj);
                        } catch (Exception e) {
                            TBSdkLog.m86613e("mtopsdk.MtopJSBridge", "do onError callback error.", e);
                        }
                    }
                });
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteCacheListener
        public void onCached(MtopCacheEvent mtopCacheEvent, BaseOutDo baseOutDo, Object obj) {
            if (mtopCacheEvent != null) {
                this.cachedResponse = mtopCacheEvent.getMtopResponse();
            }
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m86607d("mtopsdk.MtopJSBridge", "callback onCached");
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
        public void onSystemError(final int i, final MtopResponse mtopResponse, final Object obj) {
            if (this.isFinish.compareAndSet(false, true)) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m86607d("mtopsdk.MtopJSBridge", "callback onSystemError");
                }
                MtopJSBridge.getScheduledExecutorService().submit(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.MtopJSListener.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            MtopJSListener.this.listener.onSystemError(i, mtopResponse, obj);
                        } catch (Exception e) {
                            TBSdkLog.m86613e("mtopsdk.MtopJSBridge", "do onSystemError callback error.", e);
                        }
                    }
                });
            }
        }

        @Override // com.taobao.tao.remotebusiness.IInteractingListener
        public void onInteract(String str) {
            MtopNetworkProp mtopNetworkProp;
            TBSdkLog.m86610e("mtopsdk.MtopJSBridge", "onInteract action: " + str);
            if (!this.isFinish.get() && SwitchConfig.getInstance().isOptH5LoginTimeout()) {
                if (TextUtils.equals(str, "login")) {
                    this.ignoreTimeout.set(true);
                    this.loginDuration.set(System.currentTimeMillis());
                } else if (TextUtils.equals(str, "interact_finish")) {
                    this.loginDuration.set(System.currentTimeMillis() - this.loginDuration.get());
                    if (this.ignoreTimeout.compareAndSet(true, false)) {
                        MtopBusiness mtopBusiness = this.mtopBusiness;
                        if (mtopBusiness != null && (mtopNetworkProp = mtopBusiness.mtopProp) != null) {
                            mtopNetworkProp.loginTime = this.loginDuration.get();
                        }
                        MtopJSBridge.getScheduledExecutorService().schedule(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.MtopJSListener.4
                            @Override // java.lang.Runnable
                            public void run() {
                                MtopJSListener.this.onTimeOut();
                            }
                        }, this.timeout, TimeUnit.MILLISECONDS);
                    }
                }
            }
        }
    }

    public static class JsParams {
        public Map<String, Object> mJsParamMap;
        public IRemoteBaseListener mListener;
        public int mTimeout;

        public JsParams(Map<String, Object> map, IRemoteBaseListener iRemoteBaseListener, int i) {
            this.mJsParamMap = map;
            this.mListener = iRemoteBaseListener;
            this.mTimeout = i;
        }
    }

    public static class DefaultThreadFactory implements ThreadFactory {
        public static final AtomicInteger poolNumber = new AtomicInteger(1);
        public final ThreadGroup group;
        public final String namePrefix;
        public final AtomicInteger threadNumber = new AtomicInteger(1);

        public DefaultThreadFactory() {
            ThreadGroup threadGroup;
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = Thread.currentThread().getThreadGroup();
            }
            this.group = threadGroup;
            this.namePrefix = "mtop pool-" + poolNumber.getAndIncrement() + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.group, runnable, this.namePrefix + this.threadNumber.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }
}
