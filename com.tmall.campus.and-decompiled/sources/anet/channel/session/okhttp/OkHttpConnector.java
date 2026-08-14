package anet.channel.session.okhttp;

import android.text.TextUtils;
import android.util.Pair;
import anet.channel.AwcnConfig;
import anet.channel.RequestCb;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.bytes.ByteArrayPool;
import anet.channel.encode.EncodingHelper;
import anet.channel.encode.ZstdDictHelper;
import anet.channel.encode.ZstdResponseHelper;
import anet.channel.fulltrace.AnalysisFactory;
import anet.channel.request.Cancelable;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.OkHttpAvailableStat;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.dispatch.DispatchZstdDictEvent;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.ByteCounterInputStream;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpHelper;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.android.okhttp.Call;
import com.android.okhttp.Callback;
import com.android.okhttp.Dns;
import com.android.okhttp.Headers;
import com.android.okhttp.MediaType;
import com.android.okhttp.Protocol;
import com.android.okhttp.Request;
import com.android.okhttp.RequestBody;
import com.android.okhttp.Response;
import com.android.okhttp.ResponseBody;
import com.android.taobao.zstd.ZstdInputStream;
import com.android.taobao.zstd.ZstdStreamInflater;
import com.android.taobao.zstd.dict.ZstdDecompressDict;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public class OkHttpConnector {
    public static Method builder_addHeader = null;
    public static Method builder_build = null;
    public static Constructor builder_constructor = null;
    public static Method builder_method = null;
    public static Method builder_url = null;
    public static Method call_cancel = null;
    public static Method call_enqueue = null;
    public static Method call_execute = null;
    public static Class clazz_OkHttpClient = null;
    public static Class clazz_Request_Builder = null;
    public static Method client_newCall = null;
    public static Method client_setDns = null;
    public static Method client_setFollowRedirects = null;
    public static Method client_setProtocols = null;
    public static Method headers_toMultimap = null;
    public static Object instance_OkHttpClient = null;
    public static volatile boolean mAvailable = false;
    public static final AtomicBoolean mChecked = new AtomicBoolean(false);
    public static Method mediaType_parse;
    public static Object protocol_http1;
    public static Object protocol_http2;
    public static Method requestBody_create;
    public static Method request_headers;
    public static Method responseBody_byteStream;
    public static Method response_body;
    public static Method response_code;
    public static Method response_headers;
    public static Method response_protocol;

    public static boolean checkEnvAvailable() {
        if (AwcnConfig.isOkHttpEnable() && mChecked.compareAndSet(false, true)) {
            try {
                Class<?> cls = Class.forName("com.android.okhttp.OkHttpClient");
                clazz_OkHttpClient = cls;
                client_setDns = ReflectUtils.getDeclaredMethod(cls, "setDns", Dns.class);
                client_setProtocols = ReflectUtils.getDeclaredMethod(clazz_OkHttpClient, "setProtocols", List.class);
                client_setFollowRedirects = ReflectUtils.getDeclaredMethod(clazz_OkHttpClient, "setFollowRedirects", Boolean.TYPE);
                protocol_http2 = Class.forName("com.android.okhttp.Protocol").getEnumConstants()[3];
                protocol_http1 = Class.forName("com.android.okhttp.Protocol").getEnumConstants()[1];
                Class<?> cls2 = Class.forName("com.android.okhttp.Request$Builder");
                clazz_Request_Builder = cls2;
                builder_constructor = ReflectUtils.getConstructor(cls2, new Class[0]);
                builder_url = ReflectUtils.getDeclaredMethod(clazz_Request_Builder, "url", String.class);
                builder_addHeader = ReflectUtils.getDeclaredMethod(clazz_Request_Builder, "addHeader", String.class, String.class);
                builder_method = ReflectUtils.getDeclaredMethod(clazz_Request_Builder, "method", String.class, RequestBody.class);
                builder_build = ReflectUtils.getDeclaredMethod(clazz_Request_Builder, "build", new Class[0]);
                request_headers = ReflectUtils.getDeclaredMethod(Request.class, "headers", new Class[0]);
                client_newCall = ReflectUtils.getDeclaredMethod(clazz_OkHttpClient, "newCall", Request.class);
                call_enqueue = ReflectUtils.getDeclaredMethod(Call.class, "enqueue", Callback.class);
                call_cancel = ReflectUtils.getDeclaredMethod(Call.class, EventBusEnum.ResultType.RESULT_CANCEL, new Class[0]);
                call_execute = ReflectUtils.getDeclaredMethod(Call.class, IMUSWeexWatchAdapter.RECORD_EXECUTE, new Class[0]);
                response_code = ReflectUtils.getDeclaredMethod(Response.class, "code", new Class[0]);
                response_protocol = ReflectUtils.getDeclaredMethod(Response.class, "protocol", new Class[0]);
                response_headers = ReflectUtils.getDeclaredMethod(Response.class, "headers", new Class[0]);
                response_body = ReflectUtils.getDeclaredMethod(Response.class, AgooConstants.MESSAGE_BODY, new Class[0]);
                responseBody_byteStream = ReflectUtils.getDeclaredMethod(ResponseBody.class, "byteStream", new Class[0]);
                headers_toMultimap = ReflectUtils.getDeclaredMethod(Headers.class, "toMultimap", new Class[0]);
                mediaType_parse = ReflectUtils.getMethod(MediaType.class, AtomString.ATOM_EXT_parse, String.class);
                requestBody_create = ReflectUtils.getMethod(RequestBody.class, AtomString.ATOM_EXT_create, MediaType.class, byte[].class);
                Object objNewInstance = clazz_OkHttpClient.newInstance();
                instance_OkHttpClient = objNewInstance;
                client_setDns.invoke(objNewInstance, new OkHttpDnsResolver());
                ArrayList arrayList = new ArrayList();
                arrayList.add((Protocol) protocol_http2);
                arrayList.add((Protocol) protocol_http1);
                client_setProtocols.invoke(instance_OkHttpClient, arrayList);
                client_setFollowRedirects.invoke(instance_OkHttpClient, Boolean.FALSE);
                mAvailable = true;
                ALog.m356e("awcn.OkHttpConnector", "[checkEnvAvailable success]", null, new Object[0]);
                AppMonitor.getInstance().commitStat(new OkHttpAvailableStat(1));
            } catch (Throwable th) {
                mAvailable = false;
                ALog.m355e("awcn.OkHttpConnector", "[checkEnvAvailable error]", null, th, new Object[0]);
                OkHttpAvailableStat okHttpAvailableStat = new OkHttpAvailableStat(0);
                okHttpAvailableStat.error = th.getMessage();
                AppMonitor.getInstance().commitStat(okHttpAvailableStat);
            }
        }
        return mAvailable;
    }

    public static boolean isAvailable() {
        return mAvailable;
    }

    public static boolean isOkHttpEnable(HttpUrl httpUrl) {
        return AwcnConfig.isOkHttpEnable() && checkEnvAvailable() && httpUrl != null && AwcnConfig.isInOkhttpWhiteList(httpUrl.host());
    }

    public static void preBuildConnections() {
        List<String> okhttpPreBuildList = AwcnConfig.getOkhttpPreBuildList();
        if (okhttpPreBuildList == null || okhttpPreBuildList.isEmpty()) {
            return;
        }
        Iterator<String> it = okhttpPreBuildList.iterator();
        while (it.hasNext()) {
            preBuildConnection(it.next());
        }
    }

    public static void preBuildConnection(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ThreadPoolExecutorFactory.submitPriorityTask(new Runnable() { // from class: anet.channel.session.okhttp.OkHttpConnector.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    OkHttpConnector.doPreBuildConnectionTask(str);
                } catch (Exception e) {
                    ALog.m355e("awcn.OkHttpConnector", "[preBuildConnection]error", null, e, new Object[0]);
                }
            }
        }, ThreadPoolExecutorFactory.Priority.NORMAL);
    }

    public static void doPreBuildConnectionTask(String str) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        if (!AwcnConfig.isOkHttpEnable() || !checkEnvAvailable()) {
            ALog.m356e("awcn.OkHttpConnector", "[preBuildConnection]okhttp disable.", null, new Object[0]);
            return;
        }
        Object objNewInstance = builder_constructor.newInstance(new Object[0]);
        builder_url.invoke(objNewInstance, "https://" + str);
        Response response = (Response) call_execute.invoke((Call) client_newCall.invoke(instance_OkHttpClient, (Request) builder_build.invoke(objNewInstance, new Object[0])), new Object[0]);
        if (response == null) {
            return;
        }
        Integer num = (Integer) response_code.invoke(response, new Object[0]);
        num.intValue();
        ALog.m356e("awcn.OkHttpConnector", "[preBuildConnection]", null, "host", str, "httpCode", num, "protocol", response_protocol.invoke(response, new Object[0]).toString());
    }

    public static Cancelable request(final anet.channel.request.Request request, final RequestCb requestCb, boolean z) throws Exception {
        if (request == null || request.getUrl() == null) {
            if (requestCb != null) {
                requestCb.onFinish(-102, ErrorConstant.getErrMsg(-102), new RequestStatistic(null, null));
            }
            return OkHttpCancelable.NULL;
        }
        Object objNewInstance = builder_constructor.newInstance(new Object[0]);
        builder_url.invoke(objNewInstance, request.getUrlString());
        ALog.m356e("awcn.OkHttpConnector", "", request.getSeq(), "request URL", request.getUrlString(), " bizReqId", request.f126rs.bizReqId);
        Map<String, String> headers = request.getHeaders();
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            builder_addHeader.invoke(objNewInstance, entry.getKey(), entry.getValue());
        }
        String strConcatString = headers.get("Host");
        if (strConcatString == null) {
            strConcatString = request.getHost();
        }
        if (request.getHttpUrl().containsNonDefaultPort()) {
            strConcatString = StringUtils.concatString(strConcatString, SymbolExpUtil.SYMBOL_COLON, String.valueOf(request.getHttpUrl().getPort()));
        }
        builder_addHeader.invoke(objNewInstance, "Host", strConcatString);
        if (NetworkStatusHelper.getApn().equals("cmwap")) {
            builder_addHeader.invoke(objNewInstance, "x-online-host", strConcatString);
        }
        if (!headers.containsKey("Accept-Encoding")) {
            builder_addHeader.invoke(objNewInstance, "Accept-Encoding", "gzip");
        }
        request.f126rs.sendStart = System.currentTimeMillis();
        RequestStatistic requestStatistic = request.f126rs;
        requestStatistic.processTime = requestStatistic.sendStart - request.f126rs.start;
        byte[] bodyBytes = request.getBodyBytes();
        if (bodyBytes != null) {
            int length = bodyBytes.length;
            builder_method.invoke(objNewInstance, request.getMethod(), (RequestBody) requestBody_create.invoke(RequestBody.class, (MediaType) mediaType_parse.invoke(MediaType.class, Charset.defaultCharset().toString()), request.getBodyBytes()));
            if (request.f126rs.reqBodyInflateSize <= 0) {
                request.f126rs.reqBodyInflateSize = length;
            }
            if (request.f126rs.reqBodyDeflateSize <= 0) {
                request.f126rs.reqBodyDeflateSize = length;
            }
            request.f126rs.sendDataSize = length;
        } else {
            builder_method.invoke(objNewInstance, request.getMethod(), null);
        }
        ALog.m356e("awcn.OkHttpConnector", "", request.getSeq(), "request Method", request.getMethod(), " bizReqId", request.f126rs.bizReqId);
        request.f126rs.sendEnd = System.currentTimeMillis();
        RequestStatistic requestStatistic2 = request.f126rs;
        requestStatistic2.sendDataTime = requestStatistic2.sendEnd - request.f126rs.sendStart;
        Request request2 = (Request) builder_build.invoke(objNewInstance, new Object[0]);
        Map map = (Map) headers_toMultimap.invoke(request_headers.invoke(request2, new Object[0]), new Object[0]);
        if (ALog.isPrintLog(2)) {
            ALog.m357i("awcn.OkHttpConnector", "", request.getSeq(), "request headers", map, " bizReqId", request.f126rs.bizReqId);
        }
        request.f126rs.reqHeadDeflateSize = map.toString().length();
        RequestStatistic requestStatistic3 = request.f126rs;
        requestStatistic3.reqHeadInflateSize = requestStatistic3.reqHeadDeflateSize;
        Call call = (Call) client_newCall.invoke(instance_OkHttpClient, request2);
        if (!z) {
            handlerResponse((Response) call_execute.invoke(call, new Object[0]), request, requestCb);
        } else {
            call_enqueue.invoke(call, new Callback() { // from class: anet.channel.session.okhttp.OkHttpConnector.2
            });
        }
        request.f126rs.useOkHttp = 1;
        return new OkHttpCancelable(call, request.getSeq());
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02d3 A[Catch: all -> 0x01b4, InvocationTargetException -> 0x0315, IllegalAccessException -> 0x031d, TRY_ENTER, TryCatch #5 {all -> 0x01b4, blocks: (B:46:0x0155, B:47:0x0171, B:52:0x0183, B:54:0x0195, B:62:0x01e1, B:105:0x02a9, B:108:0x02d3, B:112:0x02fa, B:85:0x023f, B:87:0x026d, B:89:0x0273, B:91:0x0279, B:93:0x027d, B:94:0x0284), top: B:130:0x0155 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026d A[Catch: all -> 0x01b4, InvocationTargetException -> 0x0315, IllegalAccessException -> 0x031d, TryCatch #5 {all -> 0x01b4, blocks: (B:46:0x0155, B:47:0x0171, B:52:0x0183, B:54:0x0195, B:62:0x01e1, B:105:0x02a9, B:108:0x02d3, B:112:0x02fa, B:85:0x023f, B:87:0x026d, B:89:0x0273, B:91:0x0279, B:93:0x027d, B:94:0x0284), top: B:130:0x0155 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void handlerResponse(Response response, anet.channel.request.Request request, RequestCb requestCb) throws Exception {
        boolean z;
        int i;
        int i2;
        Map<String, List<String>> map;
        boolean z2;
        int i3;
        String str;
        int i4;
        Map<String, List<String>> map2;
        String str2;
        char c;
        int body;
        RequestStatistic requestStatistic;
        DispatchZstdDictEvent dispatchZstdDictEvent;
        ZstdResponseHelper zstdResponseHeader;
        try {
            try {
                Integer num = (Integer) response_code.invoke(response, new Object[0]);
                int iIntValue = num.intValue();
                Map<String, List<String>> map3 = (Map) headers_toMultimap.invoke((Headers) response_headers.invoke(response, new Object[0]), new Object[0]);
                ALog.m356e("awcn.OkHttpConnector", "", request.getSeq(), "response code", num, " bizReqId", request.f126rs.bizReqId);
                if (ALog.isPrintLog(2)) {
                    try {
                        ALog.m357i("awcn.OkHttpConnector", "", request.getSeq(), "response headers", map3, " bizReqId", request.f126rs.bizReqId);
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                        if (z) {
                        }
                    }
                }
                request.f126rs.contentEncoding = HttpHelper.getSingleHeaderFieldByKey(map3, Constants.Protocol.CONTENT_ENCODING);
                request.f126rs.contentType = HttpHelper.getSingleHeaderFieldByKey(map3, "Content-Type");
                request.f126rs.server_cc = HttpHelper.getSingleHeaderFieldByKey(map3, "quic_co_tags");
                String singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map3, "Use-As-Dictionary");
                String singleHeaderFieldByKey2 = HttpHelper.getSingleHeaderFieldByKey(map3, "Latest-Dictionary");
                String str3 = request.getHttpUrl().host() + request.getHttpUrl().path();
                try {
                    if ("HEAD".equals(request.getMethod()) || iIntValue == 304 || iIntValue == 204 || (iIntValue >= 100 && iIntValue < 200)) {
                        i = 1;
                        if (requestCb != null) {
                            i2 = iIntValue;
                            map = map3;
                            requestCb.onResponseCode(i2, map);
                            z2 = true;
                        } else {
                            i2 = iIntValue;
                            map = map3;
                            z2 = false;
                        }
                        request.f126rs.rspStart = System.currentTimeMillis();
                        z = z2;
                        i3 = 0;
                    } else {
                        int contentLength = HttpHelper.parseContentLength(map3);
                        request.f126rs.contentLength = contentLength;
                        RequestStatistic requestStatistic2 = request.f126rs;
                        requestStatistic2.bodyDeflatedType = EncodingHelper.getBodyDeflatedType(requestStatistic2.contentEncoding);
                        RequestStatistic requestStatistic3 = request.f126rs;
                        requestStatistic3.bodyDeflatedRefer = 0;
                        String str4 = requestStatistic3.contentEncoding;
                        request.f126rs.isZstdNotReadyUse = !EncodingHelper.isZstdValid() && "zstd".equalsIgnoreCase(str4);
                        int bodyDeflatedType = str4 != null ? EncodingHelper.getBodyDeflatedType(str4) : 0;
                        if (bodyDeflatedType == 1 || bodyDeflatedType == 3 || bodyDeflatedType == 4) {
                            if (AwcnConfig.isHeaderIgnoreCaseEnable()) {
                                HttpHelper.removeHeaderFiledByKey(map3, Constants.Protocol.CONTENT_ENCODING);
                                HttpHelper.removeHeaderFiledByKey(map3, Constants.Protocol.CONTENT_LENGTH);
                            } else {
                                map3.remove(Constants.Protocol.CONTENT_ENCODING);
                                map3.remove(Constants.Protocol.CONTENT_LENGTH);
                            }
                        }
                        String string = response_protocol.invoke(response, new Object[0]).toString();
                        if (AtomString.ATOM_EXT_h2.equalsIgnoreCase(string)) {
                            request.f126rs.protocolType = string;
                        }
                        if (requestCb != null) {
                            requestCb.onResponseCode(iIntValue, map3);
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            request.f126rs.rspStart = System.currentTimeMillis();
                            InputStream inputStream = (InputStream) responseBody_byteStream.invoke((ResponseBody) response_body.invoke(response, new Object[0]), new Object[0]);
                            try {
                                String singleHeaderFieldByKey3 = HttpHelper.getSingleHeaderFieldByKey(map3, "Content-MD5");
                                try {
                                    dispatchZstdDictEvent = ZstdDictHelper.getDispatchZstdDictEvent(str3, request.f126rs.isZstdDictFlag == 1, request.f126rs.contentEncoding, singleHeaderFieldByKey, singleHeaderFieldByKey2, request.getSeq());
                                    if (dispatchZstdDictEvent != null) {
                                        try {
                                            zstdResponseHeader = new ZstdResponseHelper().parseZstdResponseHeader(dispatchZstdDictEvent.urlKey, dispatchZstdDictEvent.contentEncodeStr, dispatchZstdDictEvent.useAsDictionaryStr, dispatchZstdDictEvent.LatestDictionaryStr, request.getSeq());
                                        } catch (IOException e) {
                                            e = e;
                                            str = str4;
                                            i4 = iIntValue;
                                            map2 = map3;
                                            str2 = str3;
                                            body = 0;
                                            i = 1;
                                            c = 3;
                                            request.f126rs.bodyDeflatedRet = 0;
                                            onException(request, requestCb, -408, e);
                                            String seq = request.getSeq();
                                            Object[] objArr = new Object[5];
                                            objArr[0] = "bodyDeflatedType";
                                            objArr[i] = str;
                                            objArr[2] = e;
                                            objArr[c] = " bizReqId";
                                            objArr[4] = request.f126rs.bizReqId;
                                            ALog.m356e("awcn.OkHttpConnector", "decompress error ", seq, objArr);
                                            if (AwcnConfig.isZstdDictDecompressMtopEnable() && EncodingHelper.isZstdValid()) {
                                                requestStatistic = request.f126rs;
                                                if (requestStatistic.bodyDeflatedRet == 0 && requestStatistic.bodyDeflatedType == 4) {
                                                    ZstdDictHelper.updateZstdDictFail(str2, request.getSeq());
                                                }
                                            }
                                            NetworkStatusHelper.printNetworkDetail();
                                            i3 = body;
                                            i2 = i4;
                                            map = map2;
                                            RequestStatistic requestStatistic4 = request.f126rs;
                                            requestStatistic4.firstDataTime = requestStatistic4.rspStart - request.f126rs.sendEnd;
                                            request.f126rs.rspHeadDeflateSize = map.toString().length();
                                            RequestStatistic requestStatistic5 = request.f126rs;
                                            requestStatistic5.rspHeadInflateSize = requestStatistic5.rspHeadDeflateSize;
                                            if (!request.f126rs.isDone.get()) {
                                            }
                                            if (requestCb == null) {
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                    } else {
                                        zstdResponseHeader = null;
                                    }
                                    str = str4;
                                    i4 = iIntValue;
                                    str2 = str3;
                                    c = 3;
                                    map2 = map3;
                                    i = 1;
                                } catch (IOException e2) {
                                    e = e2;
                                    str = str4;
                                    i4 = iIntValue;
                                    map2 = map3;
                                    str2 = str3;
                                    c = 3;
                                    i = 1;
                                }
                                try {
                                    body = parseBody(inputStream, request, requestCb, singleHeaderFieldByKey3, str4, bodyDeflatedType, contentLength, dispatchZstdDictEvent, zstdResponseHeader);
                                    boolean z3 = body == 1;
                                    try {
                                        request.f126rs.bodyDeflatedRet = 1;
                                        if (AwcnConfig.isZstdDictDecompressMtopEnable() && EncodingHelper.isZstdValid() && zstdResponseHeader != null) {
                                            ALog.m356e("awcn.OkHttpConnector", "[zstd-d] dueToZstdLinkDictionary!", request.getSeq(), new Object[0]);
                                            zstdResponseHeader.dueToLinkDictionary(str2, request.getSeq());
                                        }
                                        i3 = body;
                                        z = z3;
                                    } catch (IOException e3) {
                                        e = e3;
                                        z = z3;
                                        request.f126rs.bodyDeflatedRet = 0;
                                        onException(request, requestCb, -408, e);
                                        String seq2 = request.getSeq();
                                        Object[] objArr2 = new Object[5];
                                        objArr2[0] = "bodyDeflatedType";
                                        objArr2[i] = str;
                                        objArr2[2] = e;
                                        objArr2[c] = " bizReqId";
                                        objArr2[4] = request.f126rs.bizReqId;
                                        ALog.m356e("awcn.OkHttpConnector", "decompress error ", seq2, objArr2);
                                        if (AwcnConfig.isZstdDictDecompressMtopEnable()) {
                                            requestStatistic = request.f126rs;
                                            if (requestStatistic.bodyDeflatedRet == 0) {
                                                ZstdDictHelper.updateZstdDictFail(str2, request.getSeq());
                                            }
                                        }
                                        NetworkStatusHelper.printNetworkDetail();
                                        i3 = body;
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    body = 0;
                                    request.f126rs.bodyDeflatedRet = 0;
                                    onException(request, requestCb, -408, e);
                                    String seq22 = request.getSeq();
                                    Object[] objArr22 = new Object[5];
                                    objArr22[0] = "bodyDeflatedType";
                                    objArr22[i] = str;
                                    objArr22[2] = e;
                                    objArr22[c] = " bizReqId";
                                    objArr22[4] = request.f126rs.bizReqId;
                                    ALog.m356e("awcn.OkHttpConnector", "decompress error ", seq22, objArr22);
                                    if (AwcnConfig.isZstdDictDecompressMtopEnable()) {
                                    }
                                    NetworkStatusHelper.printNetworkDetail();
                                    i3 = body;
                                    i2 = i4;
                                    map = map2;
                                    RequestStatistic requestStatistic42 = request.f126rs;
                                    requestStatistic42.firstDataTime = requestStatistic42.rspStart - request.f126rs.sendEnd;
                                    request.f126rs.rspHeadDeflateSize = map.toString().length();
                                    RequestStatistic requestStatistic52 = request.f126rs;
                                    requestStatistic52.rspHeadInflateSize = requestStatistic52.rspHeadDeflateSize;
                                    if (!request.f126rs.isDone.get()) {
                                    }
                                    if (requestCb == null) {
                                    }
                                }
                            } catch (IOException e5) {
                                e = e5;
                                str = str4;
                                i4 = iIntValue;
                                map2 = map3;
                                str2 = str3;
                                i = 1;
                                c = 3;
                            }
                            i2 = i4;
                            map = map2;
                        } catch (Throwable th2) {
                            th = th2;
                            if (z) {
                                ALog.m355e("awcn.OkHttpConnector", "OKHTTP Exception", request.getSeq(), th, new Object[0]);
                                throw th;
                            }
                            onException(request, requestCb, -500, th);
                            return;
                        }
                    }
                    RequestStatistic requestStatistic422 = request.f126rs;
                    requestStatistic422.firstDataTime = requestStatistic422.rspStart - request.f126rs.sendEnd;
                    request.f126rs.rspHeadDeflateSize = map.toString().length();
                    RequestStatistic requestStatistic522 = request.f126rs;
                    requestStatistic522.rspHeadInflateSize = requestStatistic522.rspHeadDeflateSize;
                    if (!request.f126rs.isDone.get()) {
                        request.f126rs.ret = i;
                        request.f126rs.statusCode = i2;
                        request.f126rs.msg = "SUCCESS";
                        request.f126rs.rspEnd = System.currentTimeMillis();
                        AnalysisFactory.getV3Instance().log(request.f126rs.span, "netRspRecvEnd", null);
                    }
                    if (requestCb == null || i3 == -1) {
                        return;
                    }
                    requestCb.onFinish(i2, "SUCCESS", request.f126rs);
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                }
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
        } catch (IllegalAccessException unused) {
            throw new Exception("OKHTTP-IllegalAccessException");
        } catch (InvocationTargetException unused2) {
            throw new Exception("OKHTTP-InvocationTargetException");
        }
    }

    public static void onException(anet.channel.request.Request request, RequestCb requestCb, int i, Throwable th) {
        String errMsg = ErrorConstant.getErrMsg(i);
        ALog.m356e("awcn.OkHttpConnector", "onException", request.getSeq(), "errorCode", Integer.valueOf(i), TLogEventConst.PARAM_ERR_MSG, errMsg, "url", request.getUrlString(), "host", request.getHost(), th, " bizReqId", request.f126rs.bizReqId);
        if (!request.f126rs.isDone.get()) {
            request.f126rs.statusCode = i;
            request.f126rs.msg = errMsg;
            request.f126rs.rspEnd = System.currentTimeMillis();
            AnalysisFactory.getV3Instance().log(request.f126rs.span, "netRspRecvEnd", null);
            if (i != -204) {
                AppMonitor.getInstance().commitStat(new ExceptionStatistic(i, errMsg, request.f126rs, th));
            }
        }
        if (requestCb != null) {
            requestCb.onFinish(i, errMsg, request.f126rs);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ad, code lost:
    
        anet.channel.util.ALog.m356e("awcn.OkHttpConnector", r17 + r0.toString(), r21.getSeq(), new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01cc, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01cd, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01ce, code lost:
    
        r5 = r17;
        r4 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01e1, code lost:
    
        r24 = r13;
        r19 = r5;
        r5 = r4;
        r4 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01f0, code lost:
    
        throw new java.util.concurrent.CancellationException("task cancelled");
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01f1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0146, code lost:
    
        r17 = r4;
        r18 = r5;
        r24 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x014c, code lost:
    
        if (r10 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x014e, code lost:
    
        r14.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0151, code lost:
    
        r14 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0155, code lost:
    
        r22.onDataReceive(r14, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0158, code lost:
    
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0159, code lost:
    
        r21.f126rs.recDataTime = java.lang.System.currentTimeMillis() - r21.f126rs.rspStart;
        r21.f126rs.rspBodyDeflateSize = r15.getReadByteCount();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x016e, code lost:
    
        if (r12 == null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0170, code lost:
    
        r12.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0174, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0176, code lost:
    
        if (r3 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0178, code lost:
    
        anet.channel.util.ALog.m356e("awcn.OkHttpConnector", "okhttpConnect parseBody zstdStreamInflater close", r21.getSeq(), new java.lang.Object[0]);
        r3.close();
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0187, code lost:
    
        r1 = 0;
        anet.channel.util.ALog.m356e("awcn.OkHttpConnector", "okhttpConnect parseBody zstdStreamInflater null", r21.getSeq(), new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0191, code lost:
    
        if (r24 == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0193, code lost:
    
        anet.channel.util.ALog.m356e("awcn.OkHttpConnector", "okhttpConnect parseBody decompressDict close", r21.getSeq(), new java.lang.Object[r1]);
        r24.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01a0, code lost:
    
        anet.channel.util.ALog.m356e("awcn.OkHttpConnector", r18, r21.getSeq(), new java.lang.Object[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0229 A[Catch: all -> 0x0225, TryCatch #3 {all -> 0x0225, blocks: (B:121:0x0221, B:125:0x0229, B:128:0x0244, B:129:0x0251, B:126:0x0238), top: B:139:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0238 A[Catch: all -> 0x0225, TryCatch #3 {all -> 0x0225, blocks: (B:121:0x0221, B:125:0x0229, B:128:0x0244, B:129:0x0251, B:126:0x0238), top: B:139:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0244 A[Catch: all -> 0x0225, TryCatch #3 {all -> 0x0225, blocks: (B:121:0x0221, B:125:0x0229, B:128:0x0244, B:129:0x0251, B:126:0x0238), top: B:139:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0251 A[Catch: all -> 0x0225, TRY_LEAVE, TryCatch #3 {all -> 0x0225, blocks: (B:121:0x0221, B:125:0x0229, B:128:0x0244, B:129:0x0251, B:126:0x0238), top: B:139:0x0221 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0221 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int parseBody(InputStream inputStream, anet.channel.request.Request request, RequestCb requestCb, String str, String str2, int i, int i2, DispatchZstdDictEvent dispatchZstdDictEvent, ZstdResponseHelper zstdResponseHelper) throws Throwable {
        OutputStream byteArrayOutputStream;
        String str3;
        String str4;
        Throwable th;
        ZstdStreamInflater zstdStreamInflater;
        ByteCounterInputStream byteCounterInputStream;
        ZstdDecompressDict zstdDecompressDict;
        int i3;
        ByteCounterInputStream byteCounterInputStream2;
        Pair pair;
        InputStream inputStream2;
        ZstdStreamInflater zstdStreamInflater2;
        int i4;
        ByteArray byteArrayRetrieve;
        ZstdDecompressDict zstdDecompressDict2;
        String str5;
        String str6;
        Throwable th2;
        InputStream inputStream3 = inputStream;
        String str7 = "okhttpConnect parseBody inputStream close fail, e=";
        String str8 = "okhttpConnect parseBody decompressDict null";
        if (inputStream3 == null) {
            onException(request, requestCb, -404, null);
            return 0;
        }
        if (requestCb == null) {
            byteArrayOutputStream = new ByteArrayOutputStream(i2 <= 0 ? 1024 : (i == 1 || i == 3 || i == 4) ? i2 * 2 : i2);
        } else {
            byteArrayOutputStream = null;
        }
        try {
            byteCounterInputStream2 = new ByteCounterInputStream(inputStream3);
            if (i == 4) {
                try {
                    Pair<ZstdInputStream, Pair<ZstdDecompressDict, ZstdStreamInflater>> zstdMtopInputStream = ZstdResponseHelper.getZstdMtopInputStream(new ByteArrayInputStream(byteCounterInputStream2.getByteArrayOutputStream(request.getSeq()).toByteArray()), dispatchZstdDictEvent, zstdResponseHelper, request.getSeq());
                    if (zstdMtopInputStream != null) {
                        inputStream2 = (InputStream) zstdMtopInputStream.first;
                        pair = (Pair) zstdMtopInputStream.second;
                    } else {
                        pair = null;
                        inputStream2 = null;
                    }
                    if (pair != null) {
                        zstdDecompressDict = (ZstdDecompressDict) pair.first;
                        try {
                            zstdStreamInflater = (ZstdStreamInflater) pair.second;
                        } catch (Throwable th3) {
                            th = th3;
                            byteCounterInputStream = byteCounterInputStream2;
                            zstdStreamInflater = null;
                            String str9 = str8;
                            str3 = str7;
                            str4 = str9;
                        }
                    } else {
                        zstdStreamInflater = null;
                        zstdDecompressDict = null;
                    }
                    if (inputStream2 != null) {
                        try {
                            zstdStreamInflater2 = zstdStreamInflater;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        try {
                            ALog.m356e("awcn.OkHttpConnector", "[zstd-d] readAnswer use zstd-d inputStream", request.getSeq(), new Object[0]);
                        } catch (Throwable th5) {
                            th = th5;
                            zstdStreamInflater = zstdStreamInflater2;
                            th = th;
                            inputStream3 = inputStream2;
                            byteCounterInputStream = byteCounterInputStream2;
                            String str92 = str8;
                            str3 = str7;
                            str4 = str92;
                            Throwable th6 = th;
                            request.f126rs.recDataTime = System.currentTimeMillis() - request.f126rs.rspStart;
                            request.f126rs.rspBodyDeflateSize = byteCounterInputStream.getReadByteCount();
                            if (inputStream3 != null) {
                            }
                            if (zstdStreamInflater != null) {
                            }
                            if (zstdDecompressDict != null) {
                            }
                        }
                    } else {
                        zstdStreamInflater2 = zstdStreamInflater;
                        inputStream2 = inputStream3;
                    }
                    zstdStreamInflater = zstdStreamInflater2;
                } catch (Throwable th7) {
                    th = th7;
                    byteCounterInputStream = byteCounterInputStream2;
                    zstdStreamInflater = null;
                    zstdDecompressDict = null;
                }
            } else {
                if (i == 1 || i == 3) {
                    try {
                        inputStream3 = EncodingHelper.getInputStream(str2, byteCounterInputStream2);
                        ALog.m356e("awcn.OkHttpConnector", "[zstd-d] readAnswer use " + i + " inputStream", request.getSeq(), new Object[0]);
                        inputStream2 = inputStream3;
                    } catch (Throwable th8) {
                        str3 = "okhttpConnect parseBody inputStream close fail, e=";
                        str4 = "okhttpConnect parseBody decompressDict null";
                        th = th8;
                        byteCounterInputStream = byteCounterInputStream2;
                        zstdStreamInflater = null;
                        zstdDecompressDict = null;
                    }
                } else {
                    inputStream2 = byteCounterInputStream2;
                }
                zstdStreamInflater = null;
                zstdDecompressDict = null;
            }
            i4 = 0;
            byteArrayRetrieve = null;
        } catch (Throwable th9) {
            str3 = "okhttpConnect parseBody inputStream close fail, e=";
            str4 = "okhttpConnect parseBody decompressDict null";
            th = th9;
            zstdStreamInflater = null;
            byteCounterInputStream = null;
        }
        while (true) {
            try {
            } catch (Throwable th10) {
                th = th10;
                String str10 = str8;
                str3 = str7;
                str4 = str10;
            }
            if (Thread.currentThread().isInterrupted()) {
                break;
            }
            if (byteArrayRetrieve == null) {
                try {
                    byteArrayRetrieve = ByteArrayPool.getInstance().retrieve(2048);
                } catch (Throwable th11) {
                    th = th11;
                    th = th;
                    inputStream3 = inputStream2;
                    byteCounterInputStream = byteCounterInputStream2;
                    String str922 = str8;
                    str3 = str7;
                    str4 = str922;
                }
            }
            int from = byteArrayRetrieve.readFrom(inputStream2);
            int i5 = i4;
            if (from == -1) {
                break;
            }
            if (byteArrayOutputStream != null) {
                byteArrayRetrieve.writeTo(byteArrayOutputStream);
            } else {
                try {
                    requestCb.onDataReceive(byteArrayRetrieve, false);
                    i5 = 1;
                    byteArrayRetrieve = null;
                } catch (Throwable th12) {
                    th2 = th12;
                    str5 = str7;
                    str6 = str8;
                    th = th2;
                    inputStream3 = inputStream2;
                    byteCounterInputStream = byteCounterInputStream2;
                    str3 = str5;
                    str4 = str6;
                    Throwable th62 = th;
                    request.f126rs.recDataTime = System.currentTimeMillis() - request.f126rs.rspStart;
                    request.f126rs.rspBodyDeflateSize = byteCounterInputStream.getReadByteCount();
                    if (inputStream3 != null) {
                    }
                    if (zstdStreamInflater != null) {
                    }
                    if (zstdDecompressDict != null) {
                    }
                }
            }
            str5 = str7;
            str6 = str8;
            try {
                zstdDecompressDict2 = zstdDecompressDict;
                ByteArray byteArray = byteArrayRetrieve;
                long j = from;
                try {
                    request.f126rs.recDataSize += j;
                    request.f126rs.rspBodyInflateSize += j;
                    i4 = i5;
                    zstdDecompressDict = zstdDecompressDict2;
                    byteArrayRetrieve = byteArray;
                    str7 = str5;
                    str8 = str6;
                } catch (Throwable th13) {
                    th2 = th13;
                    zstdDecompressDict = zstdDecompressDict2;
                }
            } catch (Throwable th14) {
                th2 = th14;
                th = th2;
                inputStream3 = inputStream2;
                byteCounterInputStream = byteCounterInputStream2;
                str3 = str5;
                str4 = str6;
                Throwable th622 = th;
                request.f126rs.recDataTime = System.currentTimeMillis() - request.f126rs.rspStart;
                request.f126rs.rspBodyDeflateSize = byteCounterInputStream.getReadByteCount();
                if (inputStream3 != null) {
                }
                if (zstdStreamInflater != null) {
                }
                if (zstdDecompressDict != null) {
                }
            }
            th2 = th13;
            zstdDecompressDict = zstdDecompressDict2;
            th = th2;
            inputStream3 = inputStream2;
            byteCounterInputStream = byteCounterInputStream2;
            str3 = str5;
            str4 = str6;
            Throwable th6222 = th;
            request.f126rs.recDataTime = System.currentTimeMillis() - request.f126rs.rspStart;
            request.f126rs.rspBodyDeflateSize = byteCounterInputStream.getReadByteCount();
            if (inputStream3 != null) {
                try {
                    inputStream3.close();
                } catch (Throwable th15) {
                    ALog.m356e("awcn.OkHttpConnector", str3 + th15.toString(), request.getSeq(), new Object[0]);
                    throw th6222;
                }
            }
            if (zstdStreamInflater != null) {
                ALog.m356e("awcn.OkHttpConnector", "okhttpConnect parseBody zstdStreamInflater close", request.getSeq(), new Object[0]);
                zstdStreamInflater.close();
                i3 = 0;
            } else {
                i3 = 0;
                ALog.m356e("awcn.OkHttpConnector", "okhttpConnect parseBody zstdStreamInflater null", request.getSeq(), new Object[0]);
            }
            if (zstdDecompressDict != null) {
                ALog.m356e("awcn.OkHttpConnector", "okhttpConnect parseBody decompressDict close", request.getSeq(), new Object[i3]);
                zstdDecompressDict.close();
                throw th6222;
            }
            ALog.m356e("awcn.OkHttpConnector", str4, request.getSeq(), new Object[0]);
            throw th6222;
            zstdDecompressDict = zstdDecompressDict2;
            th = th;
            inputStream3 = inputStream2;
            byteCounterInputStream = byteCounterInputStream2;
            Throwable th62222 = th;
            request.f126rs.recDataTime = System.currentTimeMillis() - request.f126rs.rspStart;
            request.f126rs.rspBodyDeflateSize = byteCounterInputStream.getReadByteCount();
            if (inputStream3 != null) {
            }
            if (zstdStreamInflater != null) {
            }
            if (zstdDecompressDict != null) {
            }
        }
    }
}
