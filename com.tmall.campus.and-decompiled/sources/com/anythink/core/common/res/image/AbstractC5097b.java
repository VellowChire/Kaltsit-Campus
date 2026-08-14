package com.anythink.core.common.res.image;

import android.os.SystemClock;
import com.anythink.core.common.p202v.p204b.AbstractRunnableC5187f;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Map;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: renamed from: com.anythink.core.common.res.image.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5097b {

    /* JADX INFO: renamed from: a */
    private final String f16990a = getClass().getSimpleName();

    /* JADX INFO: renamed from: d */
    protected String f16991d;

    /* JADX INFO: renamed from: e */
    protected boolean f16992e;

    /* JADX INFO: renamed from: f */
    protected long f16993f;

    /* JADX INFO: renamed from: g */
    protected long f16994g;

    /* JADX INFO: renamed from: h */
    protected long f16995h;

    /* JADX INFO: renamed from: i */
    protected long f16996i;

    /* JADX INFO: renamed from: j */
    protected long f16997j;

    /* JADX INFO: renamed from: g */
    private static int m13587g() {
        return 60000;
    }

    /* JADX INFO: renamed from: h */
    private static int m13588h() {
        return 60000;
    }

    /* JADX INFO: renamed from: a */
    public abstract Map<String, String> mo7220a();

    /* JADX INFO: renamed from: a */
    public abstract void mo7222a(AbstractRunnableC5187f abstractRunnableC5187f);

    /* JADX INFO: renamed from: a */
    public abstract void mo7223a(String str);

    /* JADX INFO: renamed from: a */
    public abstract boolean mo7224a(InputStream inputStream);

    /* JADX INFO: renamed from: b */
    public abstract void mo7225b();

    /* JADX INFO: renamed from: c */
    public abstract void mo7226c();

    public AbstractC5097b(String str) {
        this.f16991d = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m13589d() {
        this.f16992e = false;
        mo7222a(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: e */
    private void m13585e() {
        this.f16992e = true;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.res.image.b$1, reason: invalid class name */
    public class AnonymousClass1 extends AbstractRunnableC5187f {
        public AnonymousClass1() {
        }

        @Override // com.anythink.core.common.p202v.p204b.AbstractRunnableC5187f
        /* JADX INFO: renamed from: a */
        public final void mo11641a() throws Throwable {
            try {
                m13590b(AbstractC5097b.this.f16991d);
            } catch (Exception e) {
                AbstractC5097b.this.mo7223a(e.getMessage());
            } catch (OutOfMemoryError e2) {
                e = e2;
                System.gc();
                AbstractC5097b.this.mo7223a(e.getMessage());
            } catch (StackOverflowError e3) {
                e = e3;
                System.gc();
                AbstractC5097b.this.mo7223a(e.getMessage());
            }
        }

        /* JADX INFO: renamed from: b */
        private void m13590b(String str) throws Throwable {
            HttpURLConnection httpURLConnection;
            AbstractC5097b.this.f16993f = System.currentTimeMillis();
            AbstractC5097b.this.f16994g = SystemClock.elapsedRealtime();
            HttpURLConnection httpURLConnection2 = null;
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                } catch (Throwable th) {
                    th = th;
                }
            } catch (OutOfMemoryError e) {
                e = e;
            } catch (StackOverflowError e2) {
                e = e2;
            } catch (Error e3) {
                e = e3;
            } catch (SocketTimeoutException e4) {
                e = e4;
            } catch (ConnectTimeoutException e5) {
                e = e5;
            } catch (Exception e6) {
                e = e6;
            }
            try {
                httpURLConnection.setInstanceFollowRedirects(false);
                Map<String, String> mapMo7220a = AbstractC5097b.this.mo7220a();
                if (mapMo7220a != null && mapMo7220a.size() > 0) {
                    for (String str2 : mapMo7220a.keySet()) {
                        httpURLConnection.addRequestProperty(str2, mapMo7220a.get(str2));
                    }
                }
                AbstractC5097b abstractC5097b = AbstractC5097b.this;
                if (abstractC5097b.f16992e) {
                    abstractC5097b.mo7223a("Task had been canceled.");
                    httpURLConnection.disconnect();
                    return;
                }
                httpURLConnection.setConnectTimeout(60000);
                httpURLConnection.setReadTimeout(60000);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 200) {
                    AbstractC5097b abstractC5097b2 = AbstractC5097b.this;
                    if (abstractC5097b2.f16992e) {
                        abstractC5097b2.mo7223a("Task had been canceled.");
                        httpURLConnection.disconnect();
                        return;
                    }
                    abstractC5097b2.f16997j = httpURLConnection.getContentLength();
                    InputStream inputStream = httpURLConnection.getInputStream();
                    boolean zMo7224a = AbstractC5097b.this.mo7224a(inputStream);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    AbstractC5097b.this.f16995h = System.currentTimeMillis();
                    AbstractC5097b.this.f16996i = SystemClock.elapsedRealtime();
                    if (zMo7224a) {
                        AbstractC5097b.this.mo7226c();
                    } else {
                        AbstractC5097b.this.mo7223a("Save fail!");
                    }
                    httpURLConnection.disconnect();
                    return;
                }
                if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
                    AbstractC5097b.this.mo7223a("Resource download fail, status code: " + responseCode + ", " + httpURLConnection.getResponseMessage() + ", url: " + str);
                    httpURLConnection.disconnect();
                    return;
                }
                AbstractC5097b abstractC5097b3 = AbstractC5097b.this;
                if (abstractC5097b3.f16992e) {
                    abstractC5097b3.mo7223a("Task had been canceled.");
                } else {
                    String headerField = httpURLConnection.getHeaderField("Location");
                    if (headerField != null) {
                        if (!headerField.toLowerCase().startsWith("http")) {
                            AbstractC5097b.this.mo7223a("Final url is wrong:".concat(headerField));
                            httpURLConnection.disconnect();
                            return;
                        }
                        m13590b(headerField);
                    }
                }
                httpURLConnection.disconnect();
            } catch (Error e7) {
                e = e7;
                httpURLConnection2 = httpURLConnection;
                System.gc();
                AbstractC5097b.this.mo7223a(e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (SocketTimeoutException e8) {
                e = e8;
                httpURLConnection2 = httpURLConnection;
                AbstractC5097b.this.mo7223a(e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (Exception e9) {
                e = e9;
                httpURLConnection2 = httpURLConnection;
                AbstractC5097b.this.mo7223a(e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (OutOfMemoryError e10) {
                e = e10;
                httpURLConnection2 = httpURLConnection;
                System.gc();
                AbstractC5097b.this.mo7223a(e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (StackOverflowError e11) {
                e = e11;
                httpURLConnection2 = httpURLConnection;
                System.gc();
                AbstractC5097b.this.mo7223a(e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (ConnectTimeoutException e12) {
                e = e12;
                httpURLConnection2 = httpURLConnection;
                AbstractC5097b.this.mo7223a(e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection2 = httpURLConnection;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m13586f() {
        mo7222a(new AnonymousClass1());
    }
}
