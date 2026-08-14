package p007cj.mobile.utils;

import android.content.Context;
import com.ali.user.mobile.rpc.ApiConstants;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.event.MUSEvent;
import java.io.IOException;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.ConnectionPool;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONObject;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.base.BaseHttp;

/* JADX INFO: loaded from: classes.dex */
public class HttpUtils extends BaseHttp {
    public static OkHttpClient client;
    public static Map<String, ArrayList<Map<String, Object>>> taskAll = new HashMap();
    public static Map<String, Long> taskTime = new HashMap();

    public static OkHttpClient getHttpClient() {
        if (client == null) {
            Common.getTOKEN();
            OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().addInterceptor(new Interceptor() { // from class: cj.mobile.utils.HttpUtils.9
                @Override // okhttp3.Interceptor
                public Response intercept(Interceptor.Chain chain) throws IOException {
                    return chain.proceed(chain.request().newBuilder().build());
                }
            });
            TimeUnit timeUnit = TimeUnit.SECONDS;
            client = builderAddInterceptor.connectionPool(new ConnectionPool(20, 15L, timeUnit)).connectTimeout(5L, timeUnit).hostnameVerifier(new HostnameVerifier() { // from class: cj.mobile.utils.HttpUtils.8
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return "api.wxcjgg.cn".equals(str) || "user.wxcjgg.cn".equals(str) || "api.shanghailingye.cn".equals(str);
                }
            }).proxy(Proxy.NO_PROXY).build();
        }
        return client;
    }

    public static Map<String, Object> getMapNew(int i, int i2, String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("cpm", i + "");
        map.put("plat", str);
        map.put("p_id", str2);
        map.put("mat", str4);
        map.put("mat_id", str3);
        return map;
    }

    public static List<Map<String, String>> getPlats() {
        HashMap map = new HashMap();
        map.put("gdt", Utils.getGDTCode());
        map.put(Common.csjStr, Utils.getCsjCode());
        map.put("ks", Utils.getKsCode());
        map.put(Common.bdStr, Utils.getBDCode());
        map.put(Common.qumengStr, Utils.getQMCode());
        map.put(Common.sigStr, Utils.getSigCode());
        map.put(Common.octopusStr, Utils.getZyCode());
        map.put(Common.tkStr, Utils.getTKCode());
        map.put(Common.jyStr, Utils.getJYCode());
        map.put(Common.wmStr, Utils.getWMCode());
        map.put(Common.hxStr, Utils.getHuiXCode());
        map.put(Common.fwStr, Utils.getFWCode());
        map.put(Common.jdStr, Utils.getJDCode());
        map.put(Common.jtStr, Utils.getJTCode());
        map.put(Common.zfStr, Utils.getZFCode());
        map.put(Common.tbStr, Utils.getTBCode());
        map.put(Common.qxStr, Utils.getQXCode());
        ArrayList arrayList = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            HashMap map2 = new HashMap();
            map2.put("plat", str);
            map2.put("ver", (String) map.get(str));
            arrayList.add(map2);
        }
        return arrayList;
    }

    public static void httpDelVideoUrl(String str) {
        OkHttpClient httpClient = getHttpClient();
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject((Map<?, ?>) map);
        map.put("vid", str);
        httpClient.newCall(new Request.Builder().url(HttpCommon.DelVideo).post(RequestBody.create(MediaType.parse("application/json"), jSONObject.toString())).build()).enqueue(new Callback() { // from class: cj.mobile.utils.HttpUtils.3
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                response.close();
            }
        });
    }

    public static void httpGet(String str) {
        getHttpClient().newCall(new Request.Builder().url(str).get().build()).enqueue(new Callback() { // from class: cj.mobile.utils.HttpUtils.2
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
            }
        });
    }

    public static void httpPost(Context context, String str, Map<String, Object> map, final HttpCallback httpCallback) {
        OkHttpClient httpClient = getHttpClient();
        map.put("deviceId", PhoneUtils.getDeviceId(context));
        map.put("aId", PhoneUtils.getAndroidId(context));
        map.put("oId", PhoneUtils.getOaid(context));
        map.put("brand", PhoneUtils.getBrand());
        map.put("model", PhoneUtils.getModel());
        map.put("osVer", PhoneUtils.getOsVer());
        map.put("appV", PhoneUtils.getAppVersionName(context));
        map.put("appNum", Integer.valueOf(PhoneUtils.getAppVersionCode(context)));
        map.put("sdkV", CJMobileAd.getSdkVersion());
        map.put("sdkNum", Integer.valueOf(CJMobileAd.getSdkCode()));
        httpClient.newCall(new Request.Builder().url(str).post(RequestBody.create(MediaType.parse("application/json"), new JSONObject((Map<?, ?>) map).toString())).addHeader("token", Common.getTOKEN()).build()).enqueue(new Callback() { // from class: cj.mobile.utils.HttpUtils.1
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                httpCallback.onError(iOException);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                httpCallback.onSuccess(response.body().string());
                response.close();
            }
        });
    }

    public static void httpPostsTask(String str, Map<String, Object> map) {
        getHttpClient().newCall(new Request.Builder().url(str).post(RequestBody.create(MediaType.parse("application/json"), new JSONObject((Map<?, ?>) map).toString())).addHeader("token", Common.getTOKEN()).build()).enqueue(new Callback() { // from class: cj.mobile.utils.HttpUtils.5
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                response.body().string();
                response.close();
            }
        });
    }

    public static void httpSupTask(Context context, String str, Map<String, Object> map) {
        OkHttpClient httpClient = getHttpClient();
        map.put("appId", Common.appKey);
        map.put("eid", PhoneUtils.getDeviceId(context));
        httpClient.newCall(new Request.Builder().url(str).post(RequestBody.create(MediaType.parse("application/json"), new JSONObject((Map<?, ?>) map).toString())).addHeader("token", Common.getTOKEN()).build()).enqueue(new Callback() { // from class: cj.mobile.utils.HttpUtils.10
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                response.close();
            }
        });
    }

    public static void httpTaskClick(Context context, String str, String str2, String str3, int i, int i2, String str4, String str5) {
        String str6;
        HashMap map = new HashMap();
        map.put("app_id", Common.appKey);
        map.put(MediationConstant.EXTRA_ADID, str);
        map.put("dev_id", PhoneUtils.getDeviceId(context));
        map.put("a_id", PhoneUtils.getAndroidId(context));
        map.put("oaid", PhoneUtils.getOaid(context));
        map.put("brand", PhoneUtils.getBrand());
        map.put("model", PhoneUtils.getModel());
        map.put("os_ver", PhoneUtils.getOsVer());
        map.put("r_id", str5);
        map.put("cpm", i + "");
        map.put("plat", str2);
        map.put("p_id", str3);
        map.put("m_id", Integer.valueOf(i2));
        if ((str4 == null || str4.equals("")) && (str6 = Common.userId) != null && !str6.equals("")) {
            str4 = Common.userId;
        }
        map.put("u_id", str4);
        map.put("app_v", PhoneUtils.getAppVersionName(context));
        map.put("sdk_v", CJMobileAd.getSdkVersion());
        httpPostsTask(HttpCommon.Http_task_click, map);
    }

    public static void httpTaskError(String str, String str2, String str3, Object obj) {
        ArrayList<Map<String, Object>> arrayList = taskAll.get("error" + str3);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        Map<String, Object> mapNew = getMapNew(0, 0, str, str2, "", "");
        mapNew.put(ApiConstants.ApiField.INFO, obj.toString());
        arrayList.add(mapNew);
        taskAll.put("error" + str3, arrayList);
    }

    public static void httpTaskInit(Context context) {
        String string;
        HashMap map = new HashMap();
        map.put("app_id", Common.appKey);
        try {
            string = context.getApplicationInfo().labelRes != 0 ? context.getString(context.getApplicationInfo().labelRes) : context.getApplicationInfo().nonLocalizedLabel.toString();
        } catch (Exception unused) {
            string = "";
        }
        map.put("app_name", string);
        map.put("package_name", context.getApplicationInfo().packageName);
        map.put("dev_id", PhoneUtils.getDeviceId(context));
        map.put("a_id", PhoneUtils.getAndroidId(context));
        map.put("oaid", PhoneUtils.getOaid(context));
        map.put("brand", PhoneUtils.getBrand());
        map.put("model", PhoneUtils.getModel());
        map.put("sdk_v", CJMobileAd.getSdkVersion());
        map.put("sdk_code", Integer.valueOf(CJMobileAd.getSdkCode()));
        map.put("os_ver", PhoneUtils.getOsVer());
        map.put("hasSim", Integer.valueOf(Common.isHasSim));
        map.put("app_v", PhoneUtils.getAppVersionName(context));
        map.put("plat", getPlats());
        httpPost(context, HttpCommon.Http_task_init, map, new HttpCallback() { // from class: cj.mobile.utils.HttpUtils.6
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str) {
            }
        });
    }

    public static void httpTaskRequest(String str, String str2, String str3) {
        ArrayList<Map<String, Object>> arrayList = taskAll.get("request" + str3);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(getMapNew(0, 0, str, str2, "", ""));
        taskAll.put("request" + str3, arrayList);
    }

    public static void httpTaskShow(Context context, String str, String str2, String str3, int i, int i2, String str4, String str5, String str6, String str7, String str8) {
        String str9;
        HashMap map = new HashMap();
        map.put("app_id", Common.appKey);
        map.put(MediationConstant.EXTRA_ADID, str);
        map.put("dev_id", PhoneUtils.getDeviceId(context));
        map.put("a_id", PhoneUtils.getAndroidId(context));
        map.put("oaid", PhoneUtils.getOaid(context));
        map.put("brand", PhoneUtils.getBrand());
        map.put("model", PhoneUtils.getModel());
        map.put("os_ver", PhoneUtils.getOsVer());
        map.put("cpm", i + "");
        map.put("plat", str2);
        map.put("p_id", str3);
        map.put("m_id", Integer.valueOf(i2));
        if ((str4 == null || str4.equals("")) && (str9 = Common.userId) != null && !str9.equals("")) {
            str4 = Common.userId;
        }
        map.put("u_id", str4);
        map.put("r_id", str5);
        map.put("p_r_id", str6);
        map.put("app_v", PhoneUtils.getAppVersionName(context));
        map.put("sdk_v", CJMobileAd.getSdkVersion());
        map.put("mat", str7);
        map.put("mat_id", str8);
        httpPostsTask(HttpCommon.Http_task_show, map);
    }

    public static void httpTaskSuccess(String str, int i, int i2, String str2, String str3, String str4, String str5) {
        ArrayList<Map<String, Object>> arrayList = taskAll.get(MUSEvent.ON_LOAD + str3);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(getMapNew(i, i2, str, str2, str5, str4));
        taskAll.put(MUSEvent.ON_LOAD + str3, arrayList);
    }

    public static void sendHttpTask(Context context, String str, int i, String str2, long j) {
        HashMap map = new HashMap();
        map.put("app_id", Common.appKey);
        map.put(MediationConstant.EXTRA_ADID, str);
        map.put("dev_id", PhoneUtils.getDeviceId(context));
        map.put("a_id", PhoneUtils.getAndroidId(context));
        map.put("oaid", PhoneUtils.getOaid(context));
        map.put("brand", PhoneUtils.getBrand());
        map.put("model", PhoneUtils.getModel());
        map.put("os_ver", PhoneUtils.getOsVer());
        map.put("load_complete_time", Long.valueOf(j));
        map.put("app_v", PhoneUtils.getAppVersionName(context));
        map.put("sdk_v", CJMobileAd.getSdkVersion());
        map.put("r_id", str2);
        if (taskAll.get("request" + str2) != null) {
            ArrayList<Map<String, Object>> arrayList = taskAll.get("request" + str2);
            taskAll.remove("request" + str2);
            map.put("list", arrayList);
            httpPostsTask(HttpCommon.Http_task_request, map);
        }
        if (taskAll.get(MUSEvent.ON_LOAD + str2) != null) {
            ArrayList<Map<String, Object>> arrayList2 = taskAll.get(MUSEvent.ON_LOAD + str2);
            taskAll.remove(MUSEvent.ON_LOAD + str2);
            map.put("list", arrayList2);
            map.put("m_id", Integer.valueOf(i));
            httpPostsTask(HttpCommon.Http_task_success, map);
        }
        if (taskAll.get("error" + str2) != null) {
            ArrayList<Map<String, Object>> arrayList3 = taskAll.get("error" + str2);
            taskAll.remove("error" + str2);
            map.put("list", arrayList3);
            httpPostsTask(HttpCommon.Http_task_error, map);
        }
    }

    @Override // p007cj.mobile.base.BaseHttp
    public String getToken() {
        return Common.getTOKEN();
    }

    public void httpRewardService(Context context, long j, String str, String str2, String str3, String str4, String str5) {
        OkHttpClient httpClient = getHttpClient();
        HashMap map = new HashMap();
        map.put("adv_id", str);
        map.put("user_id", str2);
        map.put("request_id", str4);
        map.put("deviceId", PhoneUtils.getDeviceId(context));
        map.put("aId", PhoneUtils.getAndroidId(context));
        map.put("oId", PhoneUtils.getOaid(context));
        map.put("extend", str3);
        map.put("timestamp", Long.valueOf(j));
        map.put("sign", str5);
        httpClient.newCall(new Request.Builder().url(HttpCommon.Http_service_reward).post(RequestBody.create(MediaType.parse("application/json"), new JSONObject((Map<?, ?>) map).toString())).build()).enqueue(new Callback() { // from class: cj.mobile.utils.HttpUtils.7
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                LogUtils.logV("reward-service", "网络请求失败");
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                LogUtils.logV("reward-service", response.body().string());
            }
        });
    }

    public static void httpGet(String str, final HttpCallback httpCallback) {
        getHttpClient().newCall(new Request.Builder().url(str).get().build()).enqueue(new Callback() { // from class: cj.mobile.utils.HttpUtils.4
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                httpCallback.onError(iOException);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                httpCallback.onSuccess(response.body().string());
            }
        });
    }
}
