package com.octopus.p1218ad.internal.p1260c;

import com.kwad.sdk.api.core.RequestParamsUtils;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.utils.ThreadUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.d */
/* JADX INFO: compiled from: HTTPGet.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17236d {

    /* JADX INFO: renamed from: a */
    private final boolean f63723a;

    /* JADX INFO: renamed from: com.octopus.ad.internal.c.d$a */
    /* JADX INFO: compiled from: HTTPGet.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo74910a(int i, boolean z, String str);
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo75038a();

    /* JADX INFO: renamed from: a */
    public abstract void mo75039a(C17237e c17237e);

    public AbstractC17236d(boolean z) {
        this.f63723a = z;
    }

    /* JADX INFO: renamed from: b */
    public void m75079b() {
        ThreadUtils.runOnThreadPool(new Runnable() { // from class: com.octopus.ad.internal.c.d.1
            /* JADX WARN: Removed duplicated region for block: B:53:0x011f A[Catch: Exception -> 0x0123, TryCatch #15 {Exception -> 0x0123, blocks: (B:51:0x0115, B:53:0x011f, B:57:0x0127, B:59:0x012c), top: B:102:0x0115 }] */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0127 A[Catch: Exception -> 0x0123, TryCatch #15 {Exception -> 0x0123, blocks: (B:51:0x0115, B:53:0x011f, B:57:0x0127, B:59:0x012c), top: B:102:0x0115 }] */
            /* JADX WARN: Removed duplicated region for block: B:59:0x012c A[Catch: Exception -> 0x0123, TRY_LEAVE, TryCatch #15 {Exception -> 0x0123, blocks: (B:51:0x0115, B:53:0x011f, B:57:0x0127, B:59:0x012c), top: B:102:0x0115 }] */
            /* JADX WARN: Removed duplicated region for block: B:67:0x014a A[Catch: Exception -> 0x014e, TryCatch #2 {Exception -> 0x014e, blocks: (B:65:0x0140, B:67:0x014a, B:71:0x0152, B:73:0x0157), top: B:93:0x0140 }] */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0152 A[Catch: Exception -> 0x014e, TryCatch #2 {Exception -> 0x014e, blocks: (B:65:0x0140, B:67:0x014a, B:71:0x0152, B:73:0x0157), top: B:93:0x0140 }] */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0157 A[Catch: Exception -> 0x014e, TRY_LEAVE, TryCatch #2 {Exception -> 0x014e, blocks: (B:65:0x0140, B:67:0x014a, B:71:0x0152, B:73:0x0157), top: B:93:0x0140 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                InputStream inputStream;
                BufferedReader bufferedReader;
                StringBuilder sb;
                URL url;
                StringBuilder sb2;
                final C17237e c17237e = new C17237e();
                HttpURLConnection httpURLConnection = null;
                InputStream inputStream2 = null;
                httpURLConnection = null;
                httpURLConnection = null;
                try {
                    try {
                        url = new URL(AbstractC17236d.this.mo75038a());
                    } catch (Throwable th) {
                        try {
                            ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.c.d.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AbstractC17236d.this.mo75039a(c17237e);
                                }
                            });
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                        } catch (Exception e) {
                            C17177f.m74453d("OctopusAd", "Catch An Exception: " + e.getMessage());
                        }
                        throw th;
                    }
                } catch (Exception unused) {
                    inputStream = null;
                    bufferedReader = null;
                } catch (Throwable unused2) {
                    inputStream = null;
                    bufferedReader = null;
                }
                if (url.getHost() == null) {
                    c17237e.m75084a(false);
                    try {
                        ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.c.d.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractC17236d.this.mo75039a(c17237e);
                            }
                        });
                        return;
                    } catch (Exception e2) {
                        C17177f.m74453d("OctopusAd", "Catch An Exception: " + e2.getMessage());
                        return;
                    }
                }
                HttpURLConnection httpURLConnectionM75075a = AbstractC17236d.this.m75075a(url);
                try {
                    AbstractC17236d.this.m75077a(httpURLConnectionM75075a);
                    httpURLConnectionM75075a.connect();
                    int responseCode = httpURLConnectionM75075a.getResponseCode();
                    c17237e.m75080a(responseCode);
                    C17177f.m74449a("HTTPGet", "HTTPGet code:" + responseCode);
                } catch (Exception unused3) {
                    inputStream = null;
                    bufferedReader = null;
                } catch (Throwable unused4) {
                    inputStream = null;
                    bufferedReader = null;
                }
                if (AbstractC17236d.this.f63723a) {
                    inputStream = httpURLConnectionM75075a.getInputStream();
                    try {
                        sb2 = new StringBuilder();
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charset.defaultCharset()));
                    } catch (Exception unused5) {
                        bufferedReader = null;
                    } catch (Throwable unused6) {
                        bufferedReader = null;
                    }
                    while (true) {
                        try {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                } else {
                                    sb2.append(line);
                                }
                            } catch (Exception unused7) {
                            } catch (Throwable unused8) {
                                httpURLConnection = httpURLConnectionM75075a;
                                c17237e.m75084a(false);
                                c17237e.m75081a(EnumC17241i.TRANSPORT_ERROR);
                                try {
                                    ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.c.d.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            AbstractC17236d.this.mo75039a(c17237e);
                                        }
                                    });
                                    if (httpURLConnection != null) {
                                    }
                                    if (inputStream != null) {
                                    }
                                    if (bufferedReader != null) {
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    sb = new StringBuilder();
                                    sb.append("Catch An Exception: ");
                                    sb.append(e.getMessage());
                                    C17177f.m74453d("OctopusAd", sb.toString());
                                }
                            }
                            ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.c.d.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AbstractC17236d.this.mo75039a(c17237e);
                                }
                            });
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                        } catch (Exception e4) {
                            e = e4;
                            sb = new StringBuilder();
                            sb.append("Catch An Exception: ");
                            sb.append(e.getMessage());
                            C17177f.m74453d("OctopusAd", sb.toString());
                        }
                        httpURLConnection = httpURLConnectionM75075a;
                        c17237e.m75084a(false);
                        c17237e.m75081a(EnumC17241i.TRANSPORT_ERROR);
                    }
                    c17237e.m75082a(sb2.toString());
                    inputStream2 = inputStream;
                } else {
                    c17237e.m75082a("");
                    bufferedReader = null;
                }
                try {
                    c17237e.m75083a(httpURLConnectionM75075a.getHeaderFields());
                    c17237e.m75084a(httpURLConnectionM75075a.getResponseCode() >= 200 && httpURLConnectionM75075a.getResponseCode() < 400);
                    try {
                        ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.c.d.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractC17236d.this.mo75039a(c17237e);
                            }
                        });
                        httpURLConnectionM75075a.disconnect();
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                    } catch (Exception e5) {
                        e = e5;
                        sb = new StringBuilder();
                        sb.append("Catch An Exception: ");
                        sb.append(e.getMessage());
                        C17177f.m74453d("OctopusAd", sb.toString());
                    }
                } catch (Exception unused9) {
                    inputStream = inputStream2;
                    httpURLConnection = httpURLConnectionM75075a;
                    c17237e.m75084a(false);
                    c17237e.m75081a(EnumC17241i.TRANSPORT_ERROR);
                    ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.c.d.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractC17236d.this.mo75039a(c17237e);
                        }
                    });
                    if (httpURLConnection != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (bufferedReader != null) {
                    }
                } catch (Throwable unused10) {
                    inputStream = inputStream2;
                    httpURLConnection = httpURLConnectionM75075a;
                    c17237e.m75084a(false);
                    c17237e.m75081a(EnumC17241i.TRANSPORT_ERROR);
                    ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.c.d.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractC17236d.this.mo75039a(c17237e);
                        }
                    });
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public HttpURLConnection m75075a(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setDoOutput(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod("GET");
        return httpURLConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m75077a(HttpURLConnection httpURLConnection) throws ProtocolException {
        httpURLConnection.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, C17306q.m75560a().m75599m());
    }
}
