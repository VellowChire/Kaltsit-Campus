package mtopsdk.network.impl;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MockResponse;
import mtopsdk.network.AbstractCallImpl;
import mtopsdk.network.NetworkCallback;
import mtopsdk.network.cookie.CookieManager;
import mtopsdk.network.domain.Request;
import mtopsdk.network.domain.RequestBody;
import mtopsdk.network.domain.Response;
import mtopsdk.network.domain.ResponseBody;
import mtopsdk.network.util.Constants;
import mtopsdk.network.util.NetworkUtils;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultCallImpl extends AbstractCallImpl {
    private static final String TAG = "mtopsdk.DefaultCallImpl";
    ExecutorService executorService;

    @Override // mtopsdk.network.Ext
    public boolean isNoNetworkError(int i) {
        return i == -1 || i == -2 || i == -3;
    }

    public DefaultCallImpl(Request request, ExecutorService executorService) {
        super(request, null);
        this.executorService = executorService;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009d A[LOOP:0: B:45:0x0044->B:44:0x009d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091 A[SYNTHETIC] */
    @Override // mtopsdk.network.Call
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Response execute() throws InterruptedException {
        String message;
        int i;
        int i2;
        Response response;
        MockResponse mockResponse;
        Request request = request();
        String str = null;
        if (AbstractCallImpl.isDebugApk && AbstractCallImpl.isOpenMock && (mockResponse = getMockResponse(request.api)) != null) {
            int i3 = mockResponse.statusCode;
            Map<String, List<String>> map = mockResponse.headers;
            byte[] bArr = mockResponse.byteData;
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86615i(TAG, this.seqNo, "[execute]get MockResponse succeed.mockResponse=" + mockResponse);
            }
            return buildResponse(request, i3, null, map, bArr, null);
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            try {
                HttpURLConnection httpURLConnectionOpenConnection = openConnection(request);
                prepareRequest(httpURLConnectionOpenConnection, request);
                response = readResponse(httpURLConnectionOpenConnection, request);
                break;
            } catch (ConnectException e) {
                message = e.getMessage();
                i = -6;
                int i6 = i;
                str = message;
                i5 = i6;
                i2 = i4 + 1;
                if (i4 >= request.retryTimes) {
                    response = null;
                    break;
                }
                i4 = i2;
            } catch (SocketTimeoutException e2) {
                message = e2.getMessage();
                i = -2;
                int i62 = i;
                str = message;
                i5 = i62;
                i2 = i4 + 1;
                if (i4 >= request.retryTimes) {
                }
            } catch (UnknownHostException e3) {
                message = e3.getMessage();
                i = -1;
                int i622 = i;
                str = message;
                i5 = i622;
                i2 = i4 + 1;
                if (i4 >= request.retryTimes) {
                }
            } catch (SSLHandshakeException e4) {
                message = e4.getMessage();
                i = -4;
                int i6222 = i;
                str = message;
                i5 = i6222;
                i2 = i4 + 1;
                if (i4 >= request.retryTimes) {
                }
            } catch (SSLException e5) {
                message = e5.getMessage();
                i = -5;
                int i62222 = i;
                str = message;
                i5 = i62222;
                i2 = i4 + 1;
                if (i4 >= request.retryTimes) {
                }
            } catch (ConnectTimeoutException e6) {
                message = e6.getMessage();
                i = -3;
                int i622222 = i;
                str = message;
                i5 = i622222;
                i2 = i4 + 1;
                if (i4 >= request.retryTimes) {
                }
            } catch (Exception e7) {
                message = e7.getMessage();
                i = -7;
                int i6222222 = i;
                str = message;
                i5 = i6222222;
                i2 = i4 + 1;
                if (i4 >= request.retryTimes) {
                }
            }
            i4 = i2;
        }
        return response == null ? buildResponse(request, i5, str, null, null, null) : response;
    }

    @Override // mtopsdk.network.Call
    public void enqueue(NetworkCallback networkCallback) {
        ExecutorService executorService = this.executorService;
        if (executorService != null) {
            try {
                this.future = executorService.submit(new AsyncCallTask(request(), networkCallback));
                return;
            } catch (Exception e) {
                networkCallback.onFailure(this, e);
                return;
            }
        }
        networkCallback.onFailure(this, new Exception("miss executorService in CallImpl "));
    }

    public HttpURLConnection openConnection(Request request) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(request.url).openConnection();
        httpURLConnection.setConnectTimeout(request.connectTimeoutMills);
        httpURLConnection.setReadTimeout(request.readTimeoutMills);
        return httpURLConnection;
    }

    public void prepareRequest(HttpURLConnection httpURLConnection, Request request) throws IOException {
        httpURLConnection.setRequestMethod(request.method);
        for (Map.Entry<String, String> entry : request.headers.entrySet()) {
            if (!entry.getKey().equalsIgnoreCase("Cookie")) {
                httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        if (!StringUtils.isBlank(CookieManager.getCookie(request.url))) {
            httpURLConnection.addRequestProperty("Cookie", CookieManager.getCookie(request.url));
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86615i(TAG, request.seqNo, "request url =" + request.url);
            TBSdkLog.m86615i(TAG, request.seqNo, "request headers =" + httpURLConnection.getRequestProperties());
        }
        if ("POST".equalsIgnoreCase(request.method)) {
            httpURLConnection.setDoOutput(true);
        }
        RequestBody requestBody = request.body;
        if (requestBody != null) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.addRequestProperty("Content-Type", requestBody.contentType());
            long jContentLength = requestBody.contentLength();
            if (jContentLength != -1) {
                httpURLConnection.setFixedLengthStreamingMode((int) jContentLength);
                httpURLConnection.addRequestProperty(Constants.Protocol.CONTENT_LENGTH, String.valueOf(jContentLength));
            }
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                try {
                    requestBody.writeTo(outputStream);
                } catch (Exception e) {
                    TBSdkLog.m86613e(TAG, "write outputstream error.", e);
                }
            } finally {
                NetworkUtils.closeQuietly(outputStream);
            }
        }
    }

    public Response readResponse(HttpURLConnection httpURLConnection, Request request) throws IOException {
        final InputStream inputStream;
        if (Thread.currentThread().isInterrupted()) {
            TBSdkLog.m86608d(TAG, this.seqNo, "[readResponse]call task is canceled.");
            throw new CancellationException("call canceled");
        }
        int responseCode = httpURLConnection.getResponseCode();
        String responseMessage = httpURLConnection.getResponseMessage();
        if (responseMessage == null) {
            responseMessage = "";
        }
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        storeCookies(request.url, headerFields);
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86615i(TAG, request.seqNo, "response headers:" + headerFields);
        }
        final String contentType = httpURLConnection.getContentType();
        final int contentLength = httpURLConnection.getContentLength();
        boolean zCheckContentEncodingGZip = NetworkUtils.checkContentEncodingGZip(headerFields);
        if (responseCode >= 400) {
            inputStream = httpURLConnection.getErrorStream();
        } else if (zCheckContentEncodingGZip) {
            inputStream = new GZIPInputStream(httpURLConnection.getInputStream());
        } else {
            inputStream = httpURLConnection.getInputStream();
        }
        ResponseBody responseBody = new ResponseBody() { // from class: mtopsdk.network.impl.DefaultCallImpl.1
            @Override // mtopsdk.network.domain.ResponseBody
            public String contentType() {
                return contentType;
            }

            @Override // mtopsdk.network.domain.ResponseBody
            public long contentLength() throws IOException {
                return contentLength;
            }

            @Override // mtopsdk.network.domain.ResponseBody
            public InputStream byteStream() {
                return inputStream;
            }
        };
        if (Thread.currentThread().isInterrupted()) {
            TBSdkLog.m86608d(TAG, this.seqNo, "[readResponse]call task is canceled.");
            throw new CancellationException("call canceled");
        }
        responseBody.getBytes();
        return new Response.Builder().request(request).code(responseCode).message(responseMessage).headers(HeaderHandlerUtil.cloneHeaderMap(headerFields)).body(responseBody).build();
    }

    public void storeCookies(String str, Map<String, List<String>> map) {
        if (str == null || map == null) {
            return;
        }
        try {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && (key.equalsIgnoreCase("Set-Cookie") || key.equalsIgnoreCase("Set-Cookie2"))) {
                    Iterator<String> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        CookieManager.setCookie(str, it.next());
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public class AsyncCallTask implements Runnable {
        NetworkCallback callback;
        Request request;

        public AsyncCallTask(Request request, NetworkCallback networkCallback) {
            this.request = request;
            this.callback = networkCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (((AbstractCallImpl) DefaultCallImpl.this).canceled) {
                    TBSdkLog.m86608d(DefaultCallImpl.TAG, ((AbstractCallImpl) DefaultCallImpl.this).seqNo, "call task is canceled.");
                    this.callback.onCancel(DefaultCallImpl.this);
                    return;
                }
                Response responseExecute = DefaultCallImpl.this.execute();
                if (responseExecute == null) {
                    this.callback.onFailure(DefaultCallImpl.this, new Exception("response is null"));
                } else {
                    this.callback.onResponse(DefaultCallImpl.this, responseExecute);
                }
            } catch (InterruptedException unused) {
                this.callback.onCancel(DefaultCallImpl.this);
            } catch (CancellationException unused2) {
                this.callback.onCancel(DefaultCallImpl.this);
            } catch (Exception e) {
                this.callback.onFailure(DefaultCallImpl.this, e);
                TBSdkLog.m86612e(DefaultCallImpl.TAG, ((AbstractCallImpl) DefaultCallImpl.this).seqNo, "do call.execute failed.", e);
            }
        }
    }
}
