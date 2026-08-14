package com.taobao.android.alimuise;

import android.net.Uri;
import android.os.LocaleList;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import anet.channel.request.ByteArrayEntry;
import anetwork.channel.NetworkCallBack$FinishListener;
import anetwork.channel.NetworkCallBack$ProgressListener;
import anetwork.channel.NetworkCallBack$ResponseCodeListener;
import anetwork.channel.NetworkEvent$FinishEvent;
import anetwork.channel.NetworkEvent$ProgressEvent;
import anetwork.channel.Request;
import anetwork.channel.degrade.DegradableNetwork;
import anetwork.channel.entity.RequestImpl;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex.util.WeexAppMonitor;
import com.taobao.android.weex_framework.adapter.IMUSHttpAdapter;
import com.taobao.android.weex_framework.common.MUSRequest;
import com.taobao.android.weex_framework.common.MUSResponse;
import com.taobao.android.weex_framework.devtool.NetworkTracker;
import com.taobao.android.weex_framework.util.MUSLog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class MUSHttpAdapter implements IMUSHttpAdapter {
    public static final String TAG = "[Request]";

    public static void preloadClass() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void commitAppMonitor(MUSRequest mUSRequest, MUSResponse mUSResponse) {
        double dUptimeMillis = SystemClock.uptimeMillis();
        try {
            String string = Uri.parse(mUSRequest.url).buildUpon().clearQuery().build().toString();
            Map<String, Object> map = mUSResponse.extendParams;
            String str = "http";
            if (map != null && "ZCache".equals(map.get("connectionType"))) {
                str = "zcache";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", (Object) string);
            jSONObject.put("cacheType", (Object) str);
            jSONObject.put("code", (Object) mUSResponse.statusCode);
            jSONObject.put("deviceLevel", (Object) String.valueOf(WeexEngineConfig.getDeviceLevel()));
            String str2 = mUSResponse.errorCode;
            if (str2 != null) {
                WeexAppMonitor.Avail.Point.HTTP_DOWNLOAD.commitFailAsync(jSONObject, str2, mUSResponse.errorMsg);
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("zcacheCheckTime", Double.valueOf(mUSRequest.zcacheEndTime - mUSRequest.startTime));
            map2.put("downloadTime", Double.valueOf(dUptimeMillis - mUSRequest.zcacheEndTime));
            map2.put("resourceSize", Double.valueOf(mUSResponse.originalData != null ? r11.length : 0.0d));
            WeexAppMonitor.Avail.Point.HTTP_DOWNLOAD.commitSuccessAsync(jSONObject);
            WeexAppMonitor.Performance.Point.HTTP_DOWNLOAD.commitAsync(jSONObject, map2);
        } catch (Throwable th) {
            MUSLog.m78528e(th);
        }
    }

    @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter
    public void sendRequest(MUSRequest mUSRequest, IMUSHttpAdapter.HttpRequestListener httpRequestListener) {
        if (httpRequestListener == null || mUSRequest == null) {
            return;
        }
        NetworkTracker networkTracker = new NetworkTracker();
        httpRequestListener.onHttpStart();
        networkTracker.willBeSent(mUSRequest);
        mUSRequest.startTime = SystemClock.uptimeMillis();
        MUSResponse mUSResponse = new MUSResponse();
        if (mUSResponse.extendParams == null) {
            mUSResponse.extendParams = new HashMap();
        }
        if (TextUtils.isEmpty(mUSRequest.url)) {
            mUSResponse.statusCode = String.valueOf(16);
            mUSResponse.errorMsg = "request url is empty!";
            networkTracker.loadingFinished(mUSResponse);
            httpRequestListener.onHttpFinish(mUSResponse);
            return;
        }
        mUSRequest.zcacheEndTime = SystemClock.uptimeMillis();
        sendRequestByHttp(mUSRequest, mUSResponse, httpRequestListener, networkTracker);
    }

    public static boolean isPageTemplate(Uri uri) {
        return uri != null && (uri.getPath().endsWith(".wlm") || uri.getPath().endsWith(".wlasm"));
    }

    public static boolean isBundledUrl(Uri uri) {
        return uri != null && (uri.getHost().startsWith("mo.m.taobao.com") || uri.getHost().startsWith("pre-mo.m.taobao.com")) && "true".equals(uri.getQueryParameter("wh_muise"));
    }

    private void sendRequestByHttp(MUSRequest mUSRequest, MUSResponse mUSResponse, IMUSHttpAdapter.HttpRequestListener httpRequestListener, @Nullable NetworkTracker networkTracker) {
        Request requestAssembleRequest;
        try {
            MUSLog.m78531i(TAG, "Http request start, url: " + mUSRequest.url);
            mUSResponse.statusCode = String.valueOf(16);
            mUSResponse.errorMsg = "default err";
            mUSRequest.timeOutMs = 10000;
            requestAssembleRequest = assembleRequest(mUSRequest);
        } catch (Exception e) {
            e = e;
        }
        try {
            parseTimeoutMs(requestAssembleRequest, mUSRequest.url);
            new DegradableNetwork(WeexEngineConfig.getApplication()).asyncSend(requestAssembleRequest, null, null, new NetworkListener(mUSRequest, mUSResponse, httpRequestListener, mUSRequest.url, networkTracker));
        } catch (Exception e2) {
            e = e2;
            MUSLog.m78527e(TAG, e);
            mUSResponse.statusCode = String.valueOf(16);
            mUSResponse.errorCode = String.valueOf(16);
            mUSResponse.errorMsg = e.getMessage();
            if (networkTracker != null) {
                networkTracker.loadingFinished(mUSResponse);
            }
            httpRequestListener.onHttpFinish(mUSResponse);
        }
    }

    private void parseTimeoutMs(Request request, String str) {
        if (request == null) {
            return;
        }
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("wx_request_timeout");
            if (TextUtils.isEmpty(queryParameter)) {
                return;
            }
            int i = (int) (Float.parseFloat(queryParameter) * 1000.0f);
            if (i <= 0) {
                i = 10000;
            }
            request.setConnectTimeout(i);
            request.setReadTimeout(i);
        } catch (Throwable unused) {
        }
    }

    private String getLanguageString() {
        try {
            Locale locale = LocaleList.getDefault().get(0);
            String str = locale.getLanguage() + "-" + locale.getCountry();
            if (locale.getLanguage().equals("zh")) {
                return str + ",zh;q=0.8,en-US;q=0.5,en;q=0.3";
            }
            return str + SymbolExpUtil.SYMBOL_COMMA + locale.getLanguage() + ";q=0.8,en-US;q=0.5,en;q=0.3";
        } catch (Throwable unused) {
            return "zh-CN,zh;q=0.8,en-US;q=0.5,en;q=0.3";
        }
    }

    private Request assembleRequest(MUSRequest mUSRequest) {
        RequestImpl requestImpl = new RequestImpl(mUSRequest.url);
        requestImpl.setBizId(4102);
        Map<String, String> map = mUSRequest.params;
        if (map != null) {
            for (String str : map.keySet()) {
                requestImpl.addHeader(str, mUSRequest.params.get(str));
            }
        }
        requestImpl.addHeader("Accept-Language", getLanguageString());
        String str2 = mUSRequest.method;
        if (TextUtils.isEmpty(str2)) {
            str2 = "GET";
        }
        requestImpl.setMethod(str2);
        requestImpl.setCharset("UTF-8");
        requestImpl.setRetryTime(2);
        requestImpl.setConnectTimeout(mUSRequest.timeOutMs);
        if (!TextUtils.isEmpty(mUSRequest.body)) {
            requestImpl.setBodyEntry(new ByteArrayEntry(mUSRequest.body.getBytes()));
        }
        return requestImpl;
    }

    public void onHttpFinish(IMUSHttpAdapter.HttpRequestListener httpRequestListener, MUSResponse mUSResponse) {
        httpRequestListener.onHttpFinish(mUSResponse);
    }

    public class NetworkListener implements NetworkCallBack$FinishListener, NetworkCallBack$ProgressListener, NetworkCallBack$ResponseCodeListener {
        private ByteArrayOutputStream mByteArrayOutputStream = new ByteArrayOutputStream();
        private Map<String, List<String>> mHeader;
        private MUSRequest mMUSRequest;
        private MUSResponse mMUSResponse;
        private IMUSHttpAdapter.HttpRequestListener mOnHttpListener;
        private String mUrl;
        private NetworkTracker tracker;

        public NetworkListener(MUSRequest mUSRequest, MUSResponse mUSResponse, IMUSHttpAdapter.HttpRequestListener httpRequestListener, String str, @Nullable NetworkTracker networkTracker) {
            this.mMUSRequest = mUSRequest;
            this.mMUSResponse = mUSResponse;
            this.mOnHttpListener = httpRequestListener;
            this.mUrl = str;
            this.tracker = networkTracker;
        }

        @Override // anetwork.channel.NetworkCallBack$FinishListener
        public void onFinished(NetworkEvent$FinishEvent networkEvent$FinishEvent, Object obj) {
            onHttpFinish(networkEvent$FinishEvent);
        }

        private void onHttpFinish(NetworkEvent$FinishEvent networkEvent$FinishEvent) {
            this.mMUSResponse.statusCode = String.valueOf(networkEvent$FinishEvent.getHttpCode());
            if (networkEvent$FinishEvent.getHttpCode() == 200) {
                byte[] byteArray = this.mByteArrayOutputStream.toByteArray();
                if (MUSLog.isOpen()) {
                    MUSLog.m78531i(MUSHttpAdapter.TAG, "Http request finished succ, length: " + byteArray.length + ", url: " + this.mUrl);
                }
                this.mMUSResponse.originalData = byteArray;
            } else if (networkEvent$FinishEvent.getHttpCode() == 304) {
                if (MUSLog.isOpen()) {
                    MUSLog.m78531i(MUSHttpAdapter.TAG, "Http request finished 304, url: " + this.mUrl);
                }
            } else if (networkEvent$FinishEvent.getHttpCode() == 404) {
                MUSLog.m78525e(MUSHttpAdapter.TAG, "Http request finished error code: 404, url: " + this.mUrl);
                this.mMUSResponse.errorCode = String.valueOf(networkEvent$FinishEvent.getHttpCode());
                this.mMUSResponse.errorMsg = "404 NOT FOUND!";
            } else {
                MUSLog.m78525e(MUSHttpAdapter.TAG, "Http request finished error code: " + networkEvent$FinishEvent.getHttpCode() + ", url: " + this.mUrl);
                this.mMUSResponse.errorCode = String.valueOf(networkEvent$FinishEvent.getHttpCode());
                this.mMUSResponse.errorMsg = "net_err: " + networkEvent$FinishEvent.getDesc() + "|code: " + networkEvent$FinishEvent.getHttpCode();
            }
            MUSHttpAdapter.this.commitAppMonitor(this.mMUSRequest, this.mMUSResponse);
            MUSHttpAdapter.this.onHttpFinish(this.mOnHttpListener, this.mMUSResponse);
            NetworkTracker networkTracker = this.tracker;
            if (networkTracker != null) {
                networkTracker.loadingFinished();
            }
            ByteArrayOutputStream byteArrayOutputStream = this.mByteArrayOutputStream;
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                    this.mByteArrayOutputStream = null;
                } catch (IOException e) {
                    if (MUSLog.isOpen()) {
                        MUSLog.m78527e(MUSHttpAdapter.TAG, e);
                    }
                }
            }
        }

        @Override // anetwork.channel.NetworkCallBack$ProgressListener
        public void onDataReceived(NetworkEvent$ProgressEvent networkEvent$ProgressEvent, Object obj) {
            if (networkEvent$ProgressEvent == null) {
                return;
            }
            this.mByteArrayOutputStream.write(networkEvent$ProgressEvent.getBytedata(), 0, networkEvent$ProgressEvent.getSize());
            this.mOnHttpListener.onHttpResponseProgress(this.mByteArrayOutputStream.size());
            NetworkTracker networkTracker = this.tracker;
            if (networkTracker != null) {
                networkTracker.dataReceived(networkEvent$ProgressEvent.getBytedata());
            }
        }

        @Override // anetwork.channel.NetworkCallBack$ResponseCodeListener
        public boolean onResponseCode(int i, Map<String, List<String>> map, Object obj) {
            if (map == null) {
                map = new HashMap<>();
            }
            this.mHeader = map;
            this.mMUSResponse.headers = new HashMap(map);
            this.mOnHttpListener.onHeadersReceived(i, map);
            NetworkTracker networkTracker = this.tracker;
            if (networkTracker == null) {
                return true;
            }
            networkTracker.responseReceived(i, false, map);
            return true;
        }
    }
}
