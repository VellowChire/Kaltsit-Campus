package com.taobao.orange.sync;

import android.text.TextUtils;
import anet.channel.bytes.ByteArray;
import anet.channel.request.Request;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.interceptor.Callback;
import anetwork.channel.interceptor.Interceptor;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.util.AndroidUtil;
import com.taobao.orange.util.OLog;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkInterceptor implements Interceptor {
    @Override // anetwork.channel.interceptor.Interceptor
    public Future intercept(final Interceptor.Chain chain) {
        boolean z;
        Request.Builder builderNewBuilder;
        Request request = chain.request();
        Callback callback = chain.callback();
        boolean z2 = false;
        if (GlobalOrange.indexUpdMode == OConstant.UPDMODE.O_EVENT || TextUtils.isEmpty(request.getHost()) || GlobalOrange.probeHosts.isEmpty()) {
            z = false;
        } else {
            Iterator<String> it = GlobalOrange.probeHosts.iterator();
            while (it.hasNext()) {
                if (request.getHost().contains(it.next())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (GlobalOrange.processIsolated && GlobalOrange.isChannelProcess && OConstant.SUB_PROCESS_INDEX_QUERY_HOSTS[GlobalOrange.env.getEnvMode()].equals(request.getHost())) {
            z = true;
            z2 = true;
        }
        if (z) {
            if (GlobalOrange.indexDiff > 0) {
                if (z2) {
                    builderNewBuilder = chain.request().newBuilder().setAllowRequestInBg(true);
                } else {
                    builderNewBuilder = chain.request().newBuilder();
                }
                Request.Builder builderAddLocalEnvToBuilder = addLocalEnvToBuilder(builderNewBuilder);
                int i = GlobalOrange.indexDiff;
                if (i == 1) {
                    if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeader)) {
                        builderAddLocalEnvToBuilder.addHeader("a-orange-q", GlobalOrange.reqOrangeHeader);
                    }
                    if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeaderDiff)) {
                        builderAddLocalEnvToBuilder.addHeader("a-orange-dq", GlobalOrange.reqOrangeHeaderDiff);
                    }
                    request = builderAddLocalEnvToBuilder.build();
                } else if (i == 2) {
                    if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeaderDiff)) {
                        builderAddLocalEnvToBuilder.addHeader("a-orange-dq", GlobalOrange.reqOrangeHeaderDiff);
                    }
                    request = builderAddLocalEnvToBuilder.build();
                } else {
                    if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeader)) {
                        builderAddLocalEnvToBuilder.addHeader("a-orange-q", GlobalOrange.reqOrangeHeader);
                    }
                    request = builderAddLocalEnvToBuilder.build();
                }
            } else if (!TextUtils.isEmpty(GlobalOrange.reqOrangeHeader)) {
                Request.Builder builderAddLocalEnvToBuilder2 = addLocalEnvToBuilder(chain.request().newBuilder());
                if (z2) {
                    request = builderAddLocalEnvToBuilder2.setAllowRequestInBg(true).addHeader("a-orange-q", GlobalOrange.reqOrangeHeader).build();
                } else {
                    request = builderAddLocalEnvToBuilder2.addHeader("a-orange-q", GlobalOrange.reqOrangeHeader).build();
                }
            }
            callback = new Callback() { // from class: com.taobao.orange.sync.NetworkInterceptor.1
                @Override // anetwork.channel.interceptor.Callback
                public void onResponseCode(int i2, final Map<String, List<String>> map) {
                    if (map != null) {
                        if (GlobalOrange.indexDiff > 0) {
                            if (map.containsKey("a-orange-dp")) {
                                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.sync.NetworkInterceptor.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            AndroidUtil.setThreadPriority();
                                            String orangeFromKey = NetworkInterceptor.getOrangeFromKey(map, "a-orange-dp");
                                            GlobalOrange.indexResponseHeader = "a-orange-dp";
                                            IndexUpdateHandler.updateIndex(orangeFromKey, false);
                                        } catch (Throwable th) {
                                            OLog.m78561e("NetworkInterceptor", "intercept", th, new Object[0]);
                                        }
                                    }
                                });
                            } else if (map.containsKey("a-orange-p")) {
                                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.sync.NetworkInterceptor.1.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            AndroidUtil.setThreadPriority();
                                            String orangeFromKey = NetworkInterceptor.getOrangeFromKey(map, "a-orange-p");
                                            GlobalOrange.indexResponseHeader = "a-orange-p";
                                            IndexUpdateHandler.updateIndex(orangeFromKey, false);
                                        } catch (Throwable th) {
                                            OLog.m78561e("NetworkInterceptor", "intercept", th, new Object[0]);
                                        }
                                    }
                                });
                            }
                        } else if (map.containsKey("a-orange-p")) {
                            OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.sync.NetworkInterceptor.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        AndroidUtil.setThreadPriority();
                                        String orangeFromKey = NetworkInterceptor.getOrangeFromKey(map, "a-orange-p");
                                        GlobalOrange.indexResponseHeader = "a-orange-p";
                                        IndexUpdateHandler.updateIndex(orangeFromKey, false);
                                    } catch (Throwable th) {
                                        OLog.m78561e("NetworkInterceptor", "intercept", th, new Object[0]);
                                    }
                                }
                            });
                        }
                    }
                    chain.callback().onResponseCode(i2, map);
                }

                @Override // anetwork.channel.interceptor.Callback
                public void onDataReceiveSize(int i2, int i3, ByteArray byteArray) {
                    chain.callback().onDataReceiveSize(i2, i3, byteArray);
                }

                @Override // anetwork.channel.interceptor.Callback
                public void onFinish(DefaultFinishEvent defaultFinishEvent) {
                    chain.callback().onFinish(defaultFinishEvent);
                }
            };
        }
        return chain.proceed(request, callback);
    }

    public final Request.Builder addLocalEnvToBuilder(Request.Builder builder) {
        if (GlobalOrange.indexEnvCheck) {
            if (OConstant.ENV.ONLINE == GlobalOrange.env) {
                builder.addHeader("a-orange-env", IAdInterListener.AdReqParam.PROD);
            } else if (OConstant.ENV.PREPARE == GlobalOrange.env) {
                builder.addHeader("a-orange-env", "pre");
            } else if (OConstant.ENV.TEST == GlobalOrange.env) {
                builder.addHeader("a-orange-env", "daily");
            }
        }
        return builder;
    }

    public static String getOrangeFromKey(Map<String, List<String>> map, String str) {
        List<String> value;
        Iterator<Map.Entry<String, List<String>>> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                value = null;
                break;
            }
            Map.Entry<String, List<String>> next = it.next();
            if (str.equalsIgnoreCase(next.getKey())) {
                value = next.getValue();
                break;
            }
        }
        if (value == null || value.isEmpty()) {
            OLog.m78566w("NetworkInterceptor", "getOrangeFromKey fail", "not exist a-orange-p");
            return null;
        }
        for (String str2 : value) {
            if (str2 != null && str2.startsWith("resourceId")) {
                if (OLog.isPrintLog(1)) {
                    OLog.m78560d("NetworkInterceptor", "getOrangeFromKey", "value", str2);
                }
                try {
                    return URLDecoder.decode(str2, SymbolExpUtil.CHARSET_UTF8);
                } catch (UnsupportedEncodingException e) {
                    OLog.m78565w("NetworkInterceptor", "getOrangeFromKey", e, new Object[0]);
                    return null;
                }
            }
        }
        OLog.m78566w("NetworkInterceptor", "getOrangeFromKey fail", "parseValue no resourceId");
        return null;
    }
}
