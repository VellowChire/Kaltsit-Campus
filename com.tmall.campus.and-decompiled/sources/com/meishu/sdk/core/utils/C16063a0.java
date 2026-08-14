package com.meishu.sdk.core.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.dingpaas.aim.AIMFileMimeType;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.safe.RunnableC16036l;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0 */
/* JADX INFO: compiled from: HttpUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class C16063a0 {

    /* JADX INFO: renamed from: a */
    public static OkHttpClient f60102a;

    /* JADX INFO: renamed from: b */
    public static OkHttpClient f60103b;

    /* JADX INFO: renamed from: c */
    public static Handler f60104c;

    /* JADX INFO: renamed from: d */
    public static long f60105d;

    /* JADX INFO: renamed from: e */
    public static long f60106e;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$a */
    /* JADX INFO: compiled from: HttpUtil.java */
    public class a implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16136z f60107a;

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HttpUtil.java */
        public class C26185a extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ IOException f60108a;

            public C26185a(IOException iOException) {
                this.f60108a = iOException;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                try {
                    a.this.f60107a.onFailure(this.f60108a);
                    String[] strArr = ErrorCodeUtil.ERROR_REPORT_URL;
                    if (strArr == null || strArr.length <= 0) {
                        return;
                    }
                    C16063a0.m71819a(strArr[0], ErrorCodeUtil.NETWORK_ERROR, this.f60108a.toString());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public a(InterfaceC16136z interfaceC16136z) {
            this.f60107a = interfaceC16136z;
        }

        @Override // okhttp3.Callback
        public void onFailure(@NotNull Call call, @NotNull IOException iOException) {
            C16063a0.f60104c.post(new C26185a(iOException));
        }

        @Override // okhttp3.Callback
        public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
            ResponseBody responseBodyBody = response.body();
            C16112q0 c16112q0 = new C16112q0(response.code(), response.isSuccessful());
            response.headers();
            if (responseBodyBody != null) {
                try {
                    c16112q0.f60255c = responseBodyBody.string();
                } catch (Throwable th) {
                    c16112q0.f60255c = "";
                    th.printStackTrace();
                }
            }
            try {
                try {
                    this.f60107a.mo71711a(c16112q0);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                response.close();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$b */
    /* JADX INFO: compiled from: HttpUtil.java */
    public class b implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ i f60110a;

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$b$a */
        /* JADX INFO: compiled from: HttpUtil.java */
        public class a extends RunnableC16036l {
            public a() {
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                try {
                    i iVar = b.this.f60110a;
                    if (iVar != null) {
                        iVar.mo71827a();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HttpUtil.java */
        public class C26186b extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Response f60112a;

            public C26186b(Response response) {
                this.f60112a = response;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                try {
                    if (this.f60112a.isSuccessful()) {
                        i iVar = b.this.f60110a;
                        if (iVar != null) {
                            iVar.success();
                        }
                    } else {
                        i iVar2 = b.this.f60110a;
                        if (iVar2 != null) {
                            iVar2.mo71827a();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    try {
                        i iVar3 = b.this.f60110a;
                        if (iVar3 != null) {
                            iVar3.mo71827a();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }

        public b(i iVar) {
            this.f60110a = iVar;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            SdkHandler.runOnMainThread(new a());
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            SdkHandler.runOnMainThread(new C26186b(response));
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$c */
    /* JADX INFO: compiled from: HttpUtil.java */
    public class c extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ i f60114a;

        public c(i iVar) {
            this.f60114a = iVar;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                i iVar = this.f60114a;
                if (iVar != null) {
                    iVar.mo71827a();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$d */
    /* JADX INFO: compiled from: HttpUtil.java */
    public class d implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16134y f60115a;

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$d$a */
        /* JADX INFO: compiled from: HttpUtil.java */
        public class a extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ IOException f60116a;

            public a(IOException iOException) {
                this.f60116a = iOException;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                d.this.f60115a.onFailure(this.f60116a);
                String[] strArr = ErrorCodeUtil.ERROR_REPORT_URL;
                if (strArr == null || strArr.length <= 0) {
                    return;
                }
                C16063a0.m71819a(strArr[0], ErrorCodeUtil.NETWORK_ERROR, this.f60116a.toString());
            }
        }

        public d(InterfaceC16134y interfaceC16134y) {
            this.f60115a = interfaceC16134y;
        }

        @Override // okhttp3.Callback
        public void onFailure(@NotNull Call call, @NotNull IOException iOException) {
            StringBuilder sbM71655a = C15897a.m71655a("e=");
            sbM71655a.append(iOException.getMessage());
            LogUtil.m71802e("HttpUtil", sbM71655a.toString());
            C16063a0.f60104c.post(new a(iOException));
        }

        @Override // okhttp3.Callback
        public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
            HttpResponse<byte[]> httpResponse = new HttpResponse<>();
            if (response.isSuccessful()) {
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    byte[] bArrBytes = responseBodyBody.bytes();
                    httpResponse.setSuccessful(true);
                    httpResponse.setErrorCode(response.code());
                    httpResponse.setHeader(response.headers());
                    httpResponse.setResponseBody(bArrBytes);
                } else {
                    httpResponse.setSuccessful(false);
                    httpResponse.setErrorCode(response.code());
                    httpResponse.setErrorDescription("bad file");
                }
            } else {
                httpResponse.setSuccessful(false);
                httpResponse.setErrorCode(response.code());
                httpResponse.setErrorDescription(response.message());
            }
            try {
                this.f60115a.onResponse(httpResponse);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                response.close();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$e */
    /* JADX INFO: compiled from: HttpUtil.java */
    public class e implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16136z f60118a;

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$e$a */
        /* JADX INFO: compiled from: HttpUtil.java */
        public class a extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ IOException f60119a;

            public a(IOException iOException) {
                this.f60119a = iOException;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                e.this.f60118a.onFailure(this.f60119a);
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$e$b */
        /* JADX INFO: compiled from: HttpUtil.java */
        public class b extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C16112q0 f60121a;

            public b(C16112q0 c16112q0) {
                this.f60121a = c16112q0;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                try {
                    e.this.f60118a.mo71711a(this.f60121a);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public e(InterfaceC16136z interfaceC16136z) {
            this.f60118a = interfaceC16136z;
        }

        @Override // okhttp3.Callback
        public void onFailure(@NotNull Call call, @NotNull IOException iOException) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                C16063a0.f60104c.post(new a(iOException));
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
            ResponseBody responseBodyBody = response.body();
            C16112q0 c16112q0 = new C16112q0(response.code(), response.isSuccessful());
            response.headers();
            if (responseBodyBody != null) {
                try {
                    c16112q0.f60255c = responseBodyBody.string();
                } catch (Throwable th) {
                    c16112q0.f60255c = "";
                    th.printStackTrace();
                }
            }
            response.close();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                C16063a0.f60104c.post(new b(c16112q0));
                return;
            }
            try {
                this.f60118a.mo71711a(c16112q0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$f */
    /* JADX INFO: compiled from: HttpUtil.java */
    public class f implements InterfaceC16136z<C16112q0> {
        @Override // com.meishu.sdk.core.utils.InterfaceC16136z
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ void mo71711a(C16112q0 c16112q0) throws IOException {
        }

        @Override // com.meishu.sdk.core.utils.InterfaceC16136z
        public void onFailure(@NotNull IOException iOException) {
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$g */
    /* JADX INFO: compiled from: HttpUtil.java */
    public class g implements Callback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f60123a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16134y f60124b;

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$g$a */
        /* JADX INFO: compiled from: HttpUtil.java */
        public class a extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ IOException f60125a;

            public a(IOException iOException) {
                this.f60125a = iOException;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                try {
                    g.this.f60124b.onFailure(this.f60125a);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$g$b */
        /* JADX INFO: compiled from: HttpUtil.java */
        public class b extends RunnableC16036l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ HttpResponse f60127a;

            public b(HttpResponse httpResponse) {
                this.f60127a = httpResponse;
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                try {
                    g.this.f60124b.onResponse(this.f60127a);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        public g(boolean z, InterfaceC16134y interfaceC16134y) {
            this.f60123a = z;
            this.f60124b = interfaceC16134y;
        }

        @Override // okhttp3.Callback
        public void onFailure(@NotNull Call call, IOException iOException) {
            if (Looper.myLooper() != Looper.getMainLooper() && this.f60123a) {
                C16063a0.f60104c.post(new a(iOException));
                return;
            }
            try {
                this.f60124b.onFailure(iOException);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(@NotNull Call call, @NotNull Response response) throws IOException {
            HttpResponse<byte[]> httpResponse = new HttpResponse<>();
            if (response.isSuccessful()) {
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    try {
                        byte[] bArrBytes = responseBodyBody.bytes();
                        httpResponse.setSuccessful(true);
                        httpResponse.setResponseBody(bArrBytes);
                    } catch (Throwable unused) {
                        httpResponse.setSuccessful(false);
                        httpResponse.setErrorCode(ErrorCodeUtil.RES_READ_RESPONSE_ERROR.intValue());
                        httpResponse.setErrorDescription("read response error");
                    }
                } else {
                    httpResponse.setSuccessful(false);
                    httpResponse.setErrorCode(response.code());
                    httpResponse.setErrorDescription("bad file");
                }
            } else {
                httpResponse.setSuccessful(false);
                httpResponse.setErrorCode(response.code());
                httpResponse.setErrorDescription(response.message());
            }
            response.close();
            if (Looper.myLooper() != Looper.getMainLooper() && this.f60123a) {
                C16063a0.f60104c.post(new b(httpResponse));
                return;
            }
            try {
                this.f60124b.onResponse(httpResponse);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$h */
    /* JADX INFO: compiled from: HttpUtil.java */
    public class h extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16134y f60129a;

        public h(InterfaceC16134y interfaceC16134y) {
            this.f60129a = interfaceC16134y;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            this.f60129a.onFailure(new IOException("get file error"));
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.a0$i */
    /* JADX INFO: compiled from: HttpUtil.java */
    public interface i {
        /* JADX INFO: renamed from: a */
        void mo71827a();

        void success();
    }

    static {
        MediaType.parse("text/x-markdown; charset=utf-8");
        MediaType.parse("image/png");
        MediaType.parse(AIMFileMimeType.MT_AUDIO_MP3);
        MediaType.parse("video/mp4");
        MediaType.parse("application/octet-stream");
        MediaType.parse("application/json; charset=utf-8");
        f60104c = new Handler(Looper.getMainLooper());
        f60105d = System.currentTimeMillis();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f60102a = builder.connectTimeout(5L, timeUnit).readTimeout(5L, timeUnit).dns(new C16123u("sdk.1rtb.net")).build();
        f60106e = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public static OkHttpClient m71814a() {
        m71825b();
        return f60103b;
    }

    /* JADX INFO: renamed from: b */
    public static void m71825b() {
        if (f60103b != null) {
            return;
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f60103b = builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).build();
    }

    /* JADX INFO: renamed from: a */
    public static void m71822a(@NotNull String str, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, @NotNull InterfaceC16136z<C16112q0> interfaceC16136z) {
        try {
            HttpUrl httpUrl = HttpUrl.parse(str);
            if (httpUrl == null) {
                return;
            }
            Request.Builder builderUrl = new Request.Builder().url(httpUrl.newBuilder().build());
            FormBody.Builder builder = new FormBody.Builder();
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                builder.add(entry.getKey(), entry.getValue());
            }
            builderUrl.post(builder.build());
            Request requestBuild = builderUrl.build();
            LogUtil.m71801d("HttpUtil", "url[" + requestBuild.url().url().toString() + "]");
            f60102a.newCall(requestBuild).enqueue(new a(interfaceC16136z));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m71826b(Context context, String[] strArr, Map<String, Object> map) {
        if (strArr == null) {
            return;
        }
        try {
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                String strReplace = strArr[i2];
                if (map != null) {
                    if (map.containsKey("expectCostPrice")) {
                        Object obj = map.get("expectCostPrice");
                        if (m71824a(obj)) {
                            strReplace = strReplace.replace("__MS_WIN_PRICE__", C16088i0.m71913b(obj + ""));
                        }
                    }
                    if (map.containsKey("highestLossPrice") && m71824a(map.get("highestLossPrice"))) {
                        strReplace = strReplace.replace("__MS_LOSS_PRICE__", C16088i0.m71913b(map.get("highestLossPrice") + ""));
                    }
                }
                m71815a(context, strReplace, new C16087i());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71823a(Request request, @NotNull InterfaceC16134y interfaceC16134y) {
        if (request == null) {
            return;
        }
        try {
            LogUtil.m71801d("HttpUtil", "url[" + request.url().url().toString() + "]");
            f60102a.newCall(request).enqueue(new d(interfaceC16134y));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71821a(@NotNull String str, Map<String, String> map, @NotNull InterfaceC16136z<C16112q0> interfaceC16136z) {
        try {
            HttpUrl httpUrl = HttpUrl.parse(str);
            if (httpUrl == null) {
                return;
            }
            Request requestBuild = new Request.Builder().url(httpUrl.newBuilder().build()).get().build();
            LogUtil.m71801d("HttpUtil", "url[" + requestBuild.url().url().toString() + "]");
            f60102a.newCall(requestBuild).enqueue(new e(interfaceC16136z));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71820a(String str, Map<String, String> map, C16087i c16087i) {
        try {
            Headers.Builder builder = new Headers.Builder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builder.add(entry.getKey(), entry.getValue());
            }
            HttpUrl httpUrl = HttpUrl.parse(str);
            if (httpUrl == null) {
                return;
            }
            Request requestBuild = new Request.Builder().headers(builder.build()).url(httpUrl.newBuilder().build()).get().build();
            if (f60103b == null) {
                m71825b();
            }
            LogUtil.m71801d("HttpUtil", "url[" + requestBuild.url().url().toString() + "]");
            f60103b.newCall(requestBuild).enqueue(new C16076e0(c16087i));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71815a(Context context, String str, C16087i c16087i) {
        try {
            HashMap map = new HashMap();
            String strM72032n = C16135y0.m72032n(context);
            map.put("X-Requested-With", "");
            map.put(RequestParamsUtils.USER_AGENT_KEY, strM72032n != null ? strM72032n : "");
            m71820a(str, map, c16087i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71819a(String str, Integer num, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (num == null) {
            num = -1;
        }
        int iIntValue = num.intValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String[] strArr = {"__ERROR_CODE__", "__ERROR_MESSAGE__", "__MS_EVENT_SEC__", "__MS_EVENT_MSEC__"};
        String[] strArr2 = new String[4];
        strArr2[0] = iIntValue != 0 ? String.valueOf(iIntValue) : "__ERROR_CODE__";
        if (TextUtils.isEmpty(str2)) {
            str2 = "__ERROR_MESSAGE__";
        }
        strArr2[1] = str2;
        strArr2[2] = String.valueOf(jCurrentTimeMillis / 1000);
        strArr2[3] = String.valueOf(jCurrentTimeMillis);
        String string = TextUtils.replace(str, strArr, strArr2).toString();
        LogUtil.m71801d("HttpUtil", "错误上报： " + string);
        m71821a(string, (Map<String, String>) null, new f());
    }

    /* JADX INFO: renamed from: a */
    public static void m71818a(String str, @NotNull InterfaceC16134y interfaceC16134y, boolean z) {
        try {
            Request requestBuild = new Request.Builder().url(str).build();
            if (f60103b == null) {
                m71825b();
            }
            f60103b.newCall(requestBuild).enqueue(new g(z, interfaceC16134y));
        } catch (Throwable th) {
            if (Looper.myLooper() != Looper.getMainLooper() && z) {
                f60104c.post(new h(interfaceC16134y));
            } else {
                try {
                    interfaceC16134y.onFailure(new IOException("get file error"));
                } catch (Exception unused) {
                    th.printStackTrace();
                }
            }
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71816a(Context context, String[] strArr, Map<String, Object> map) {
        if (strArr == null) {
            return;
        }
        try {
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                String strReplace = strArr[i2];
                if (map != null) {
                    if (map.containsKey("winPrice") && m71824a(map.get("winPrice"))) {
                        strReplace = strReplace.replace("__MS_WIN_PRICE__", C16088i0.m71913b(map.get("winPrice") + ""));
                    }
                    if (map.containsKey("lossReason")) {
                        String str = map.get("lossReason") + "";
                        if ("1".equals(str) || "101".equals(str) || "10001".equals(str)) {
                            strReplace = strReplace.replace("__MS_LOSS_REASON__", C16088i0.m71913b(str));
                        }
                    }
                    if (map.containsKey("adnId")) {
                        String str2 = map.get("adnId") + "";
                        if ("1".equals(str2) || "2".equals(str2) || "3".equals(str2) || "4".equals(str2)) {
                            strReplace = strReplace.replace("__MS_ADN_ID__", str2);
                        }
                    }
                }
                m71815a(context, strReplace, new C16087i());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71824a(Object obj) {
        if ((obj instanceof Double) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Float)) {
            return true;
        }
        if (obj instanceof String) {
            try {
                Double.parseDouble((String) obj);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m71817a(String str, i iVar) {
        try {
            f60103b.newCall(new Request.Builder().url(str).head().build()).enqueue(new b(iVar));
        } catch (Exception e2) {
            e2.printStackTrace();
            SdkHandler.runOnMainThread(new c(iVar));
        }
    }
}
