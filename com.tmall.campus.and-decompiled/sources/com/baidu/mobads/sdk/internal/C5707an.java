package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.an */
/* JADX INFO: loaded from: classes2.dex */
public class C5707an {

    /* JADX INFO: renamed from: a */
    public static final String f21062a = "OAdURLConnection";

    /* JADX INFO: renamed from: b */
    public static final String f21063b = "POST";

    /* JADX INFO: renamed from: c */
    public static final String f21064c = "GET";

    /* JADX INFO: renamed from: d */
    public static final String f21065d = "application/json";

    /* JADX INFO: renamed from: e */
    public static final String f21066e = "text/plain";

    /* JADX INFO: renamed from: f */
    private HttpURLConnection f21067f;

    /* JADX INFO: renamed from: g */
    private C5743bv f21068g;

    /* JADX INFO: renamed from: h */
    private b f21069h;

    /* JADX INFO: renamed from: i */
    private c f21070i;

    /* JADX INFO: renamed from: j */
    private String f21071j;

    /* JADX INFO: renamed from: k */
    private String f21072k;

    /* JADX INFO: renamed from: l */
    private String f21073l;

    /* JADX INFO: renamed from: m */
    private String f21074m;

    /* JADX INFO: renamed from: n */
    private int f21075n;

    /* JADX INFO: renamed from: o */
    private int f21076o;

    /* JADX INFO: renamed from: p */
    private boolean f21077p;

    /* JADX INFO: renamed from: q */
    private Uri.Builder f21078q;

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.an$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo17994a(String str, int i);

        /* JADX INFO: renamed from: a */
        void mo17995a(String str, String str2);
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.an$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void m17996a(InputStream inputStream, String str);

        /* JADX INFO: renamed from: a */
        void m17997a(String str, int i);
    }

    public C5707an(String str) {
        this(str, "GET");
    }

    public C5707an(String str, String str2) {
        this.f21068g = C5743bv.m18291a();
        this.f21069h = null;
        this.f21070i = null;
        this.f21074m = f21066e;
        this.f21075n = 10000;
        this.f21076o = 10000;
        this.f21077p = false;
        this.f21078q = null;
        this.f21071j = str;
        this.f21072k = str2;
    }

    /* JADX INFO: renamed from: a */
    public String m17982a() throws Throwable {
        m17980e();
        HttpURLConnection httpURLConnection = this.f21067f;
        if (httpURLConnection != null) {
            try {
                if (httpURLConnection.getResponseCode() / 100 == 2) {
                    String strM17991c = m17991c();
                    HttpURLConnection httpURLConnection2 = this.f21067f;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    return strM17991c;
                }
                HttpURLConnection httpURLConnection3 = this.f21067f;
                if (httpURLConnection3 != null) {
                    httpURLConnection3.disconnect();
                }
                return null;
            } catch (Throwable unused) {
                HttpURLConnection httpURLConnection4 = this.f21067f;
                if (httpURLConnection4 != null) {
                    httpURLConnection4.disconnect();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m17989b() {
        try {
            C5726be.m18169a().m18171a((AbstractRunnableC5799j) new a());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m17980e() throws Throwable {
        if (TextUtils.isEmpty(this.f21071j) || !C5773cs.m18423a().m18435f(this.f21071j)) {
            return;
        }
        try {
            HttpURLConnection httpURLConnectionM18427a = C5773cs.m18423a().m18427a(new URL(this.f21071j));
            this.f21067f = httpURLConnectionM18427a;
            httpURLConnectionM18427a.setConnectTimeout(this.f21075n);
            if (Integer.parseInt(C5735bn.m18234a((Context) null).m18246b()) < 8) {
                System.setProperty("http.keepAlive", "false");
            }
            this.f21067f.setRequestMethod(this.f21072k);
            this.f21067f.setUseCaches(this.f21077p);
            if (!TextUtils.isEmpty(this.f21073l)) {
                this.f21067f.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, this.f21073l);
            }
            this.f21067f.setRequestProperty("Content-type", this.f21074m);
            this.f21067f.setRequestProperty("Connection", "keep-alive");
            this.f21067f.setRequestProperty("Cache-Control", HttpHeaderConstant.NO_CACHE);
            if (this.f21072k.equals("POST")) {
                this.f21067f.setDoInput(true);
                this.f21067f.setDoOutput(true);
                Uri.Builder builder = this.f21078q;
                if (builder != null) {
                    m17978a(builder.build().getEncodedQuery(), this.f21067f);
                }
            }
        } catch (Exception e) {
            b bVar = this.f21069h;
            if (bVar != null) {
                bVar.mo17994a("Net Create RuntimeError: " + e.toString(), 0);
            }
            c cVar = this.f21070i;
            if (cVar != null) {
                cVar.m17997a("Net Create RuntimeError: " + e.toString(), 0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17978a(String str, HttpURLConnection httpURLConnection) throws Throwable {
        OutputStream outputStream;
        BufferedWriter bufferedWriter = null;
        try {
            outputStream = httpURLConnection.getOutputStream();
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                try {
                    bufferedWriter2.write(str);
                    bufferedWriter2.flush();
                    bufferedWriter2.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    if (bufferedWriter != null) {
                        bufferedWriter.close();
                    }
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m17981f() {
        HttpURLConnection httpURLConnection;
        try {
            try {
                this.f21067f.connect();
                this.f21068g.m18294a(f21062a, this.f21067f.getRequestMethod() + " connect code :" + this.f21067f.getResponseCode());
                int responseCode = this.f21067f.getResponseCode();
                if (responseCode == 302 || responseCode == 301) {
                    this.f21067f.setInstanceFollowRedirects(false);
                    HttpURLConnection httpURLConnectionM17976a = m17976a(this.f21067f);
                    this.f21067f = httpURLConnectionM17976a;
                    responseCode = httpURLConnectionM17976a.getResponseCode();
                }
                if (responseCode / 100 != 2) {
                    b bVar = this.f21069h;
                    if (bVar != null) {
                        bVar.mo17994a(this.f21067f.getResponseMessage(), responseCode);
                    }
                    c cVar = this.f21070i;
                    if (cVar != null) {
                        cVar.m17997a(this.f21067f.getResponseMessage(), responseCode);
                    }
                } else {
                    String strM18436g = C5773cs.m18423a().m18436g(this.f21071j);
                    b bVar2 = this.f21069h;
                    if (bVar2 != null) {
                        bVar2.mo17995a(m17991c(), strM18436g);
                    }
                    c cVar2 = this.f21070i;
                    if (cVar2 != null) {
                        cVar2.m17996a(this.f21067f.getInputStream(), strM18436g);
                    }
                }
                httpURLConnection = this.f21067f;
                if (httpURLConnection == null) {
                    return;
                }
            } catch (Exception e) {
                b bVar3 = this.f21069h;
                if (bVar3 != null) {
                    bVar3.mo17994a("Net Connect RuntimeError: " + e.toString(), 0);
                }
                c cVar3 = this.f21070i;
                if (cVar3 != null) {
                    cVar3.m17997a("Net Connect RuntimeError: " + e.toString(), 0);
                }
                httpURLConnection = this.f21067f;
                if (httpURLConnection == null) {
                    return;
                }
            }
            httpURLConnection.disconnect();
        } catch (Throwable th) {
            HttpURLConnection httpURLConnection2 = this.f21067f;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public String m17991c() throws Exception {
        InputStream inputStream = null;
        try {
            inputStream = this.f21067f.getInputStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[128];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    byteArrayOutputStream.flush();
                    String string = byteArrayOutputStream.toString();
                    inputStream.close();
                    return string;
                }
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17988a(Map<String, String> map) {
        if (this.f21067f != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f21067f.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private HttpURLConnection m17976a(HttpURLConnection httpURLConnection) {
        while (true) {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 302 && responseCode != 301) {
                    return httpURLConnection;
                }
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(httpURLConnection.getHeaderField("Location")).openConnection();
                try {
                    httpURLConnection2.setConnectTimeout(httpURLConnection2.getConnectTimeout());
                    httpURLConnection2.setInstanceFollowRedirects(false);
                    httpURLConnection2.setRequestProperty("Range", "bytes=0-");
                    httpURLConnection = httpURLConnection2;
                } catch (Exception unused) {
                    return httpURLConnection2;
                }
            } catch (Exception unused2) {
                return httpURLConnection;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m17992d() {
        HttpURLConnection httpURLConnection = this.f21067f;
        if (httpURLConnection != null) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Exception e) {
                C5719az.m18112h(f21062a).mo18146f(e.toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17985a(b bVar) {
        this.f21069h = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m17986a(c cVar) {
        this.f21070i = cVar;
    }

    /* JADX INFO: renamed from: a */
    public void m17983a(int i) {
        this.f21075n = i;
    }

    /* JADX INFO: renamed from: b */
    public void m17990b(int i) {
        this.f21076o = i;
    }

    /* JADX INFO: renamed from: a */
    public void m17984a(Uri.Builder builder) {
        this.f21078q = builder;
    }

    /* JADX INFO: renamed from: a */
    public void m17987a(String str) {
        this.f21074m = str;
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.an$a */
    public class a extends AbstractRunnableC5799j {
        public a() {
        }

        @Override // com.baidu.mobads.sdk.internal.AbstractRunnableC5799j
        /* JADX INFO: renamed from: i */
        public Object mo17993i() throws Throwable {
            C5707an.this.m17980e();
            C5707an.this.m17981f();
            return null;
        }
    }
}
