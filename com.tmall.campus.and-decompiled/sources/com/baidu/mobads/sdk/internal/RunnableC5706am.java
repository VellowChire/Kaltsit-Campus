package com.baidu.mobads.sdk.internal;

import android.content.Context;
import com.baidu.mobads.sdk.internal.InterfaceC5821x;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Observable;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.am */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC5706am extends Observable implements InterfaceC5821x, Runnable {

    /* JADX INFO: renamed from: i */
    protected static final int f21048i = 10240;

    /* JADX INFO: renamed from: j */
    protected static final int f21049j = 10240;

    /* JADX INFO: renamed from: k */
    public static final String f21050k = ".tmp";

    /* JADX INFO: renamed from: m */
    private static final String f21051m = "FileDownloader";

    /* JADX INFO: renamed from: a */
    protected Context f21052a;

    /* JADX INFO: renamed from: b */
    protected URL f21053b;

    /* JADX INFO: renamed from: c */
    protected String f21054c;

    /* JADX INFO: renamed from: d */
    protected String f21055d;

    /* JADX INFO: renamed from: e */
    protected int f21056e;

    /* JADX INFO: renamed from: f */
    protected InterfaceC5821x.a f21057f;

    /* JADX INFO: renamed from: g */
    protected int f21058g;

    /* JADX INFO: renamed from: h */
    protected int f21059h;

    /* JADX INFO: renamed from: l */
    protected byte[] f21060l;

    /* JADX INFO: renamed from: n */
    private boolean f21061n;

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    /* JADX INFO: renamed from: a */
    public void mo17958a(boolean z) {
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    @Deprecated
    /* JADX INFO: renamed from: b */
    public void mo17959b() {
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    @Deprecated
    /* JADX INFO: renamed from: c */
    public void mo17960c() {
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    @Deprecated
    /* JADX INFO: renamed from: d */
    public void mo17961d() {
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    @Deprecated
    /* JADX INFO: renamed from: f */
    public String mo17963f() {
        return null;
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    @Deprecated
    /* JADX INFO: renamed from: h */
    public String mo17965h() {
        return null;
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    @Deprecated
    /* JADX INFO: renamed from: i */
    public String mo17966i() {
        return null;
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    /* JADX INFO: renamed from: m */
    public void mo17970m() {
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    /* JADX INFO: renamed from: n */
    public boolean mo17971n() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public byte[] m17972o() {
        return this.f21060l;
    }

    public RunnableC5706am(Context context, URL url, String str, String str2, boolean z) {
        this.f21052a = context;
        this.f21053b = url;
        this.f21054c = str;
        this.f21061n = z;
        if (str2 != null && str2.trim().length() > 0) {
            this.f21055d = str2;
        } else {
            String file = url.getFile();
            this.f21055d = file.substring(file.lastIndexOf(47) + 1);
        }
        this.f21056e = -1;
        this.f21057f = InterfaceC5821x.a.DOWNLOADING;
        this.f21058g = 0;
        this.f21059h = 0;
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    /* JADX INFO: renamed from: a */
    public void mo17955a() {
        m17957a(InterfaceC5821x.a.DOWNLOADING);
        m17973p();
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    /* JADX INFO: renamed from: e */
    public String mo17962e() {
        return this.f21053b.toString();
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    /* JADX INFO: renamed from: j */
    public int mo17967j() {
        return this.f21056e;
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    /* JADX INFO: renamed from: k */
    public float mo17968k() {
        return Math.abs((this.f21058g / this.f21056e) * 100.0f);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    /* JADX INFO: renamed from: l */
    public InterfaceC5821x.a mo17969l() {
        return this.f21057f;
    }

    /* JADX INFO: renamed from: a */
    public void m17957a(InterfaceC5821x.a aVar) {
        this.f21057f = aVar;
        m17974q();
    }

    /* JADX INFO: renamed from: p */
    public void m17973p() {
        C5726be.m18169a().m18174a(this);
    }

    /* JADX INFO: renamed from: a */
    public void m17956a(int i, float f) {
        this.f21058g += i;
        m17974q();
    }

    /* JADX INFO: renamed from: q */
    public void m17974q() {
        setChanged();
        notifyObservers();
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5821x
    /* JADX INFO: renamed from: g */
    public String mo17964g() {
        return this.f21054c + this.f21055d;
    }

    /* JADX INFO: renamed from: s */
    private void m17954s() {
        m17957a(InterfaceC5821x.a.ERROR);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        BufferedInputStream bufferedInputStream;
        HttpURLConnection httpURLConnection;
        Exception e;
        BufferedOutputStream bufferedOutputStream;
        InterfaceC5821x.a aVar;
        int i;
        BufferedOutputStream bufferedOutputStream2 = null;
        byteArrayOutputStream = null;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        bufferedOutputStream2 = null;
        bufferedOutputStream2 = null;
        bufferedOutputStream2 = null;
        bufferedOutputStream2 = null;
        bufferedOutputStream2 = null;
        try {
            if (this.f21053b != null && !C5773cs.m18423a().m18435f(this.f21053b.toString())) {
                C5773cs.m18423a().m18428a((HttpURLConnection) null);
                return;
            }
            HttpURLConnection httpURLConnectionM18427a = C5773cs.m18423a().m18427a(this.f21053b);
            try {
                httpURLConnectionM18427a.setConnectTimeout(10000);
                httpURLConnectionM18427a.setInstanceFollowRedirects(true);
                httpURLConnectionM18427a.connect();
                int responseCode = httpURLConnectionM18427a.getResponseCode();
                if (responseCode == 302 || responseCode == 301) {
                    httpURLConnectionM18427a.setInstanceFollowRedirects(false);
                    httpURLConnectionM18427a = m17953a(httpURLConnectionM18427a);
                    responseCode = httpURLConnectionM18427a.getResponseCode();
                }
                if (responseCode / 100 != 2) {
                    m17954s();
                }
                int contentLength = httpURLConnectionM18427a.getContentLength();
                if (contentLength > 0) {
                    this.f21056e = contentLength;
                }
                File file = new File(this.f21054c);
                if (!file.exists()) {
                    file.mkdirs();
                }
                bufferedInputStream = new BufferedInputStream(httpURLConnectionM18427a.getInputStream());
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(mo17964g() + ".tmp"));
                } catch (Exception e2) {
                    e = e2;
                    httpURLConnection = httpURLConnectionM18427a;
                    byteArrayOutputStream = null;
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = httpURLConnectionM18427a;
                    byteArrayOutputStream = null;
                }
            } catch (Exception e3) {
                httpURLConnection = httpURLConnectionM18427a;
                e = e3;
                byteArrayOutputStream = null;
                bufferedInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = null;
                httpURLConnection = httpURLConnectionM18427a;
                byteArrayOutputStream = null;
            }
            try {
                byte[] bArr = new byte[10240];
                byteArrayOutputStream2 = this.f21061n ? new ByteArrayOutputStream() : null;
                int i2 = 0;
                while (true) {
                    InterfaceC5821x.a aVar2 = this.f21057f;
                    aVar = InterfaceC5821x.a.DOWNLOADING;
                    if (aVar2 != aVar || (i = bufferedInputStream.read(bArr, 0, 10240)) == -1) {
                        break;
                    }
                    bufferedOutputStream.write(bArr, 0, i);
                    if (byteArrayOutputStream2 != null) {
                        byteArrayOutputStream2.write(bArr, 0, i);
                    }
                    i2 += i;
                    m17956a(i, i2 / this.f21056e);
                }
                bufferedOutputStream.flush();
                if (byteArrayOutputStream2 != null) {
                    byteArrayOutputStream2.flush();
                }
                if (this.f21057f == aVar) {
                    m17975r();
                    m17957a(InterfaceC5821x.a.COMPLETED);
                }
                try {
                    bufferedOutputStream.close();
                } catch (Exception e4) {
                    C5743bv.m18291a().m18308c(f21051m, e4.getMessage());
                }
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception e5) {
                        C5743bv.m18291a().m18308c(f21051m, e5.getMessage());
                    }
                }
                try {
                    bufferedInputStream.close();
                } catch (Exception e6) {
                    C5743bv.m18291a().m18308c(f21051m, e6.getMessage());
                }
                C5773cs.m18423a().m18428a(httpURLConnectionM18427a);
                return;
            } catch (Exception e7) {
                e = e7;
                HttpURLConnection httpURLConnection2 = httpURLConnectionM18427a;
                byteArrayOutputStream = byteArrayOutputStream2;
                bufferedOutputStream2 = bufferedOutputStream;
                httpURLConnection = httpURLConnection2;
            } catch (Throwable th3) {
                th = th3;
                HttpURLConnection httpURLConnection3 = httpURLConnectionM18427a;
                byteArrayOutputStream = byteArrayOutputStream2;
                bufferedOutputStream2 = bufferedOutputStream;
                httpURLConnection = httpURLConnection3;
                if (bufferedOutputStream2 != null) {
                }
                if (byteArrayOutputStream != null) {
                }
                if (bufferedInputStream != null) {
                }
                C5773cs.m18423a().m18428a(httpURLConnection);
                throw th;
            }
        } catch (Exception e8) {
            bufferedInputStream = null;
            httpURLConnection = null;
            e = e8;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
            bufferedInputStream = null;
            httpURLConnection = null;
        }
        try {
            C5743bv.m18291a().m18308c(f21051m, e.getMessage());
            m17954s();
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (Exception e9) {
                    C5743bv.m18291a().m18308c(f21051m, e9.getMessage());
                }
            }
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (Exception e10) {
                    C5743bv.m18291a().m18308c(f21051m, e10.getMessage());
                }
            }
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (Exception e11) {
                    C5743bv.m18291a().m18308c(f21051m, e11.getMessage());
                }
            }
            C5773cs.m18423a().m18428a(httpURLConnection);
        } catch (Throwable th5) {
            th = th5;
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (Exception e12) {
                    C5743bv.m18291a().m18308c(f21051m, e12.getMessage());
                }
            }
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (Exception e13) {
                    C5743bv.m18291a().m18308c(f21051m, e13.getMessage());
                }
            }
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (Exception e14) {
                    C5743bv.m18291a().m18308c(f21051m, e14.getMessage());
                }
            }
            C5773cs.m18423a().m18428a(httpURLConnection);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private HttpURLConnection m17953a(HttpURLConnection httpURLConnection) {
        while (true) {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 302 && responseCode != 301) {
                    return httpURLConnection;
                }
                URL url = new URL(httpURLConnection.getHeaderField("Location"));
                this.f21053b = url;
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
                try {
                    httpURLConnection2.setConnectTimeout(10000);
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

    /* JADX INFO: renamed from: r */
    public void m17975r() {
        C5741bt.m18280a(this.f21054c + this.f21055d + ".tmp", this.f21054c + this.f21055d);
    }
}
