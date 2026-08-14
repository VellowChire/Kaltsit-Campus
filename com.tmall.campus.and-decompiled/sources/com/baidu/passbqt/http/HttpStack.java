package com.baidu.passbqt.http;

import android.text.TextUtils;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.json.HTTP;

/* JADX INFO: loaded from: classes2.dex */
public class HttpStack {

    /* JADX INFO: renamed from: c */
    public static final char[] f22038c = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    /* JADX INFO: renamed from: d */
    public String f22039d = "AgzTBLLDxWSdvY0AbyfzsK8KCwpuSV";

    /* JADX INFO: renamed from: e */
    public boolean f22040e = false;

    /* JADX INFO: renamed from: a */
    public HttpStack m18862a(HttpRequestHandler httpRequestHandler) {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0078 A[EXC_TOP_SPLITTER, PHI: r2
  0x0078: PHI (r2v3 java.io.OutputStream) = (r2v2 java.io.OutputStream), (r2v4 java.io.OutputStream) binds: [B:28:0x0082, B:22:0x0076] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m18867a(PassHttpClientRequest passHttpClientRequest) throws IOException, IllegalArgumentException {
        HttpURLConnection httpURLConnectionM18864a;
        byte[] bArrM18874a;
        HttpResponseHandler httpResponseHandler;
        if (passHttpClientRequest == null || passHttpClientRequest.f22056f) {
            return;
        }
        m18866a();
        int i = C58761.f22041a[passHttpClientRequest.f22055e.ordinal()];
        OutputStream outputStream = null;
        if (i == 1) {
            httpURLConnectionM18864a = m18864a(passHttpClientRequest.f22054d);
            bArrM18874a = null;
        } else if (i == 2) {
            httpURLConnectionM18864a = m18875b(passHttpClientRequest.f22054d);
            bArrM18874a = m18874a(httpURLConnectionM18864a, passHttpClientRequest.f22054d);
        } else {
            throw new IllegalArgumentException(passHttpClientRequest.f22055e + " method not support");
        }
        m18870a(httpURLConnectionM18864a, passHttpClientRequest.f22054d.f22063e);
        m18871a(httpURLConnectionM18864a, passHttpClientRequest.f22054d.f22061c);
        m18872a(httpURLConnectionM18864a, passHttpClientRequest.f22054d.f22066h);
        PassHttpCookieUtil.m18886a(passHttpClientRequest.f22052a, httpURLConnectionM18864a, passHttpClientRequest.f22054d);
        if (bArrM18874a != null) {
            try {
                outputStream = httpURLConnectionM18864a.getOutputStream();
                if (outputStream != null) {
                    outputStream.write(bArrM18874a);
                    outputStream.flush();
                }
            } catch (Exception unused) {
                if (outputStream != null) {
                }
            } catch (Throwable th) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception unused3) {
                }
            }
        }
        InputStream inputStream = httpURLConnectionM18864a.getInputStream();
        int responseCode = httpURLConnectionM18864a.getResponseCode();
        HashMap<String, String> mapM18865a = m18865a(httpURLConnectionM18864a);
        byte[] bArrM18873a = m18873a(inputStream);
        try {
            inputStream.close();
        } catch (Exception unused4) {
        }
        PassHttpCookieUtil.m18890b(passHttpClientRequest.f22052a, httpURLConnectionM18864a, passHttpClientRequest.f22054d);
        if (passHttpClientRequest.f22056f || (httpResponseHandler = passHttpClientRequest.f22053b) == null) {
            return;
        }
        httpResponseHandler.m18859c(responseCode, mapM18865a, bArrM18873a);
    }

    /* JADX INFO: renamed from: com.baidu.passbqt.http.HttpStack$1 */
    public /* synthetic */ class C58761 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22041a;

        static {
            int[] iArr = new int[Method.values().length];
            f22041a = iArr;
            try {
                iArr[Method.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22041a[Method.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m18872a(HttpURLConnection httpURLConnection, HashMap<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18871a(HttpURLConnection httpURLConnection, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        httpURLConnection.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, str);
    }

    /* JADX INFO: renamed from: a */
    public final void m18870a(HttpURLConnection httpURLConnection, int i) {
        httpURLConnection.setConnectTimeout(i == 0 ? 15000 : i);
        if (i == 0) {
            i = 15000;
        }
        httpURLConnection.setReadTimeout(i);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m18874a(HttpURLConnection httpURLConnection, PassHttpParamDTO passHttpParamDTO) throws IOException {
        HttpHashMap httpHashMap = passHttpParamDTO.f22062d;
        if (httpHashMap instanceof MultipartHashMap) {
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + this.f22039d);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            HttpHashMap httpHashMap2 = passHttpParamDTO.f22062d;
            if (httpHashMap2 != null) {
                for (Map.Entry entry : httpHashMap2.m18852a().entrySet()) {
                    if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                        m18869a(byteArrayOutputStream, URLEncoder.encode((String) entry.getKey(), "UTF-8"), URLEncoder.encode((String) entry.getValue(), "UTF-8"));
                    }
                }
            }
            ((MultipartHashMap) passHttpParamDTO.f22062d).getClass();
            throw null;
        }
        if (httpHashMap instanceof HttpHashMap) {
            return m18863a(httpHashMap).getBytes("UTF-8");
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final HttpURLConnection m18864a(PassHttpParamDTO passHttpParamDTO) throws IOException {
        HttpURLConnection httpURLConnection;
        String strM18863a = m18863a(passHttpParamDTO.f22062d);
        if (!TextUtils.isEmpty(strM18863a)) {
            passHttpParamDTO.f22059a += "?" + strM18863a;
        }
        URL url = new URL(passHttpParamDTO.f22059a);
        if (TextUtils.isEmpty(passHttpParamDTO.f22067i)) {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        } else {
            httpURLConnection = (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(passHttpParamDTO.f22067i, passHttpParamDTO.f22068j)));
        }
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setUseCaches(false);
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: b */
    public final HttpURLConnection m18875b(PassHttpParamDTO passHttpParamDTO) throws IOException {
        HttpURLConnection httpURLConnection;
        URL url = new URL(passHttpParamDTO.f22059a);
        if (TextUtils.isEmpty(passHttpParamDTO.f22067i)) {
            httpURLConnection = (HttpURLConnection) url.openConnection();
        } else {
            httpURLConnection = (HttpURLConnection) url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(passHttpParamDTO.f22067i, passHttpParamDTO.f22068j)));
        }
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        return httpURLConnection;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(3:63|3|(1:5)(1:72))|6|7|59|38|69|42|57|46|75) */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] m18873a(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream);
        byte[] bArr = new byte[8192];
        while (true) {
            try {
                try {
                    try {
                        int i = bufferedInputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                    } catch (IOException e) {
                        e.printStackTrace();
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                        return null;
                    }
                } finally {
                }
            } catch (IOException e5) {
            }
        }
        bufferedOutputStream.flush();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            bufferedOutputStream.close();
        } catch (IOException e6) {
            e6.printStackTrace();
        }
        try {
            bufferedInputStream.close();
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        try {
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e8) {
            e8.printStackTrace();
            return byteArray;
        }
    }

    /* JADX INFO: renamed from: a */
    public final HashMap<String, String> m18865a(HttpURLConnection httpURLConnection) {
        HashMap<String, String> map = new HashMap<>();
        int size = httpURLConnection.getHeaderFields().size();
        for (int i = 0; i < size; i++) {
            String headerFieldKey = httpURLConnection.getHeaderFieldKey(i);
            String headerField = httpURLConnection.getHeaderField(i);
            if ("Set-Cookie".equals(headerFieldKey) && !TextUtils.isEmpty(headerField) && headerField.contains("=")) {
                headerFieldKey = headerField.substring(0, headerField.indexOf("="));
            }
            map.put(headerFieldKey, headerField);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public final void m18866a() {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 30; i++) {
            char[] cArr = f22038c;
            sb.append(cArr[random.nextInt(cArr.length)]);
        }
        this.f22039d = sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public final void m18868a(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        Random random = new Random();
        for (int i = 0; i < 30; i++) {
            char[] cArr = f22038c;
            char c = cArr[random.nextInt(cArr.length)];
        }
        byte[] bytes = ("\r\n--" + this.f22039d + HTTP.CRLF).getBytes();
        if (!this.f22040e) {
            this.f22040e = true;
            byteArrayOutputStream.write(("--" + this.f22039d + HTTP.CRLF).getBytes());
            return;
        }
        byteArrayOutputStream.write(bytes);
    }

    /* JADX INFO: renamed from: a */
    public final void m18869a(ByteArrayOutputStream byteArrayOutputStream, String str, String str2) throws IOException {
        m18868a(byteArrayOutputStream);
        byteArrayOutputStream.write(("Content-Disposition: form-data; name=\"" + str + "\"\r\n\r\n").getBytes());
        byteArrayOutputStream.write(str2.getBytes());
    }

    /* JADX INFO: renamed from: a */
    public final String m18863a(HttpHashMap httpHashMap) {
        StringBuilder sb = new StringBuilder();
        if (httpHashMap != null && httpHashMap.m18852a() != null) {
            for (Map.Entry entry : httpHashMap.m18852a().entrySet()) {
                if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                    try {
                        sb.append(URLEncoder.encode((String) entry.getKey(), "UTF-8"));
                        sb.append("=");
                        sb.append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
                        sb.append("&");
                    } catch (UnsupportedEncodingException e) {
                        PassHttpUtils.m18892a(e.getMessage());
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(sb)) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }
}
