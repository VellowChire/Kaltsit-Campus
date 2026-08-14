package com.taobao.android.weex_framework.module.builtin.stream;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.adapter.IMUSHttpAdapter;
import com.taobao.android.weex_framework.common.MUSRequest;
import com.taobao.android.weex_framework.common.MUSResponse;
import com.taobao.android.weex_framework.devtool.NetworkResourceType;
import com.taobao.android.weex_framework.module.builtin.stream.Options;
import com.taobao.android.weex_framework.p1469ui.MUSMethod;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.MUSLog;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public class WXStreamModule extends WeexInnerModule {
    public static final String KEY_USER_AGENT = "user-agent";
    public static final String MODULE_NAME = "stream";
    public static final String STATUS = "status";
    public static final String STATUS_TEXT = "statusText";
    private static final String TAG = "WXStreamModule";
    final IMUSHttpAdapter mAdapter = WeexAdapterFactory.getHttpAdapter();
    public static final String[] METHODS = {"fetch"};
    static final Pattern CHARSET_PATTERN = Pattern.compile("charset=([a-z0-9-]+)");

    public interface ResponseCallback {
        void onResponse(MUSResponse mUSResponse, Map<String, String> map);
    }

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) throws Exception {
        fetch(getArg(weexValueArr, 0).toJSONObjectOrNull(), getCallback(weexValueArr, 1), getCallback(weexValueArr, 2));
        return null;
    }

    @MUSMethod(uiThread = false)
    public void fetch(JSONObject jSONObject, WeexCallback weexCallback, WeexCallback weexCallback2) {
        try {
            doFetchInternal(jSONObject, weexCallback, weexCallback2);
        } catch (Throwable th) {
            MUSLog.m78527e(TAG, th);
        }
    }

    private void doFetchInternal(JSONObject jSONObject, final WeexCallback weexCallback, WeexCallback weexCallback2) {
        if (jSONObject == null || jSONObject.getString("url") == null) {
            if (weexCallback != null) {
                HashMap map = new HashMap();
                map.put(AtomString.ATOM_ok, Boolean.FALSE);
                map.put(STATUS_TEXT, Status.ERR_INVALID_REQUEST);
                weexCallback.invoke(map);
                return;
            }
            return;
        }
        String string = jSONObject.getString("method");
        String string2 = jSONObject.getString("url");
        JSONObject jSONObject2 = jSONObject.getJSONObject("headers");
        String string3 = jSONObject.getString(AgooConstants.MESSAGE_BODY);
        String string4 = jSONObject.getString("type");
        int intValue = jSONObject.getIntValue("timeout");
        if (string != null) {
            string = string.toUpperCase(Locale.ROOT);
        }
        Options.Builder builder = new Options.Builder();
        if (!"GET".equals(string) && !"POST".equals(string) && !"PUT".equals(string) && !"DELETE".equals(string) && !"HEAD".equals(string) && !"PATCH".equals(string)) {
            string = "GET";
        }
        Options.Builder timeout = builder.setMethod(string).setUrl(string2).setBody(string3).setType(string4).setTimeout(intValue);
        extractHeaders(jSONObject2, timeout);
        final Options optionsCreateOptions = timeout.createOptions();
        sendRequest(optionsCreateOptions, new ResponseCallback() { // from class: com.taobao.android.weex_framework.module.builtin.stream.WXStreamModule.1
            @Override // com.taobao.android.weex_framework.module.builtin.stream.WXStreamModule.ResponseCallback
            public void onResponse(MUSResponse mUSResponse, Map<String, String> map2) {
                String header;
                if (weexCallback != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    if (mUSResponse == null || BiddingConst.ADN_ID.OTHER.equals(mUSResponse.statusCode)) {
                        jSONObject3.put("status", (Object) (-1));
                        jSONObject3.put(WXStreamModule.STATUS_TEXT, (Object) Status.ERR_CONNECT_FAILED);
                    } else {
                        int i = Integer.parseInt(mUSResponse.statusCode);
                        jSONObject3.put("status", (Object) Integer.valueOf(i));
                        jSONObject3.put(AtomString.ATOM_ok, (Object) Boolean.valueOf(i >= 200 && i <= 299));
                        byte[] bArr = mUSResponse.originalData;
                        if (bArr == null) {
                            jSONObject3.put("data", (Object) null);
                        } else {
                            if (map2 == null) {
                                header = "";
                            } else {
                                header = WXStreamModule.getHeader(map2, "Content-Type");
                            }
                            try {
                                jSONObject3.put("data", WXStreamModule.this.parseData(WXStreamModule.readAsString(bArr, header), optionsCreateOptions.getType()));
                            } catch (JSONException e) {
                                MUSLog.m78527e("", e);
                                jSONObject3.put(AtomString.ATOM_ok, (Object) Boolean.FALSE);
                                jSONObject3.put("data", (Object) "{'err':'Data parse failed!'}");
                            }
                        }
                        jSONObject3.put(WXStreamModule.STATUS_TEXT, (Object) Status.getStatusText(mUSResponse.statusCode));
                    }
                    jSONObject3.put("headers", (Object) map2);
                    weexCallback.invoke(jSONObject3);
                }
            }
        }, weexCallback2);
    }

    public Object parseData(String str, Options.Type type) throws JSONException {
        if (type == Options.Type.json) {
            return JSON.parse(str);
        }
        if (type != Options.Type.jsonp) {
            return str;
        }
        if (str == null || str.isEmpty()) {
            return new JSONObject();
        }
        int iIndexOf = str.indexOf("(") + 1;
        int iLastIndexOf = str.lastIndexOf(")");
        if (iIndexOf == 0 || iIndexOf >= iLastIndexOf || iLastIndexOf <= 0) {
            return new JSONObject();
        }
        return JSON.parse(str.substring(iIndexOf, iLastIndexOf));
    }

    public static String getHeader(Map<String, String> map, String str) {
        if (map == null || str == null) {
            return null;
        }
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return map.get(str.toLowerCase(Locale.ROOT));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String readAsString(byte[] bArr, String str) {
        String strGroup;
        if (str != null) {
            Matcher matcher = CHARSET_PATTERN.matcher(str.toLowerCase(Locale.ROOT));
            if (matcher.find()) {
                strGroup = matcher.group(1);
            } else {
                strGroup = SymbolExpUtil.CHARSET_UTF8;
            }
        }
        try {
            return new String(bArr, strGroup);
        } catch (UnsupportedEncodingException e) {
            MUSLog.m78527e("", e);
            return new String(bArr);
        }
    }

    private void extractHeaders(JSONObject jSONObject, Options.Builder builder) {
        String config = MUSEnvironment.getConfig("system", "userAgent");
        if (jSONObject != null) {
            for (String str : jSONObject.keySet()) {
                if (str.equals("user-agent")) {
                    config = jSONObject.getString(str);
                } else {
                    builder.putHeader(str, jSONObject.getString(str));
                }
            }
        }
        builder.putHeader("user-agent", config);
    }

    private void sendRequest(Options options, ResponseCallback responseCallback, WeexCallback weexCallback) {
        MUSRequest mUSRequest = new MUSRequest();
        mUSRequest.method = options.getMethod();
        mUSRequest.url = options.getUrl();
        mUSRequest.body = options.getBody();
        mUSRequest.timeOutMs = options.getTimeout();
        mUSRequest.requestContext = new MUSRequest.RequestContext(NetworkResourceType.Fetch, getWeexInstance() != null ? getWeexInstance().getInstanceId() : -1);
        if (options.getHeaders() != null) {
            mUSRequest.params.putAll(options.getHeaders());
        }
        IMUSHttpAdapter httpAdapter = this.mAdapter;
        if (httpAdapter == null) {
            httpAdapter = WeexAdapterFactory.getHttpAdapter();
        }
        if (httpAdapter != null) {
            httpAdapter.sendRequest(mUSRequest, new StreamHttpListener(responseCallback, weexCallback));
        } else {
            MUSLog.m78525e(TAG, "No HttpAdapter found,request failed.");
        }
    }

    public static class StreamHttpListener implements IMUSHttpAdapter.HttpRequestListener {
        private ResponseCallback mCallback;
        private WeexCallback mProgressCallback;
        private Map<String, String> mRespHeaders;
        private JSONObject mResponse;

        @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
        public void onHttpUploadProgress(int i) {
        }

        private StreamHttpListener(ResponseCallback responseCallback, WeexCallback weexCallback) {
            this.mResponse = new JSONObject();
            this.mCallback = responseCallback;
            this.mProgressCallback = weexCallback;
        }

        @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
        public void onHttpStart() {
            if (this.mProgressCallback != null) {
                this.mResponse.put("readyState", (Object) 1);
                this.mResponse.put("length", (Object) 0);
                this.mProgressCallback.invokeAndKeepAlive(this.mResponse);
            }
        }

        @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
        public void onHeadersReceived(int i, Map<String, List<String>> map) {
            this.mResponse.put("readyState", (Object) 2);
            this.mResponse.put("status", (Object) Integer.valueOf(i));
            HashMap map2 = new HashMap();
            if (map != null) {
                for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                    if (entry.getValue().size() != 0) {
                        if (entry.getValue().size() == 1) {
                            map2.put(entry.getKey() != null ? entry.getKey() : "_", entry.getValue().get(0));
                        } else {
                            map2.put(entry.getKey() != null ? entry.getKey() : "_", entry.getValue().toString());
                        }
                    }
                }
            }
            this.mResponse.put("headers", (Object) map2);
            this.mRespHeaders = map2;
            WeexCallback weexCallback = this.mProgressCallback;
            if (weexCallback != null) {
                weexCallback.invokeAndKeepAlive(this.mResponse);
            }
        }

        @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
        public void onHttpResponseProgress(int i) {
            this.mResponse.put("length", (Object) Integer.valueOf(i));
            WeexCallback weexCallback = this.mProgressCallback;
            if (weexCallback != null) {
                weexCallback.invokeAndKeepAlive(this.mResponse);
            }
        }

        @Override // com.taobao.android.weex_framework.adapter.IMUSHttpAdapter.HttpRequestListener
        public void onHttpFinish(MUSResponse mUSResponse) {
            byte[] bArr;
            ResponseCallback responseCallback = this.mCallback;
            if (responseCallback != null) {
                responseCallback.onResponse(mUSResponse, this.mRespHeaders);
            }
            if (MUSLog.isOpen()) {
                MUSLog.m78521d(WXStreamModule.TAG, (mUSResponse == null || (bArr = mUSResponse.originalData) == null) ? "response data is NUll!" : new String(bArr));
            }
        }
    }
}
