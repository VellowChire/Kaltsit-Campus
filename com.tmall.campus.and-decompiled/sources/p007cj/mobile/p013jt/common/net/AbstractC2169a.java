package p007cj.mobile.p013jt.common.net;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.zip.GZIPInputStream;
import mtopsdk.network.util.Constants;
import p007cj.mobile.p013jt.common.utils.C2310e1;

/* JADX INFO: renamed from: cj.mobile.jt.common.net.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2169a implements InterfaceC2180l {

    /* JADX INFO: renamed from: a */
    public final HashMap f3056a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f3057b = new HashMap();

    /* JADX INFO: renamed from: c */
    public static HttpURLConnection m1347c(HttpURLConnection httpURLConnection) {
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode >= 300 && responseCode < 400) {
                return (HttpURLConnection) new URL(httpURLConnection.getHeaderField("Location")).openConnection();
            }
            return httpURLConnection;
        } catch (Exception e) {
            e.printStackTrace();
            return httpURLConnection;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C2175g m1348a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return null;
        }
        C2175g c2175g = new C2175g();
        try {
            try {
                try {
                    c2175g.f3065a = httpURLConnection.getResponseCode();
                    String contentEncoding = httpURLConnection.getContentEncoding();
                    try {
                        httpURLConnection.getHeaderField("content-range");
                        Long.parseLong(httpURLConnection.getHeaderField(Constants.Protocol.CONTENT_LENGTH));
                    } catch (Exception unused) {
                    }
                    if (C2310e1.m1476a(contentEncoding) || !contentEncoding.equalsIgnoreCase("gzip")) {
                        c2175g.f3066b = m1345a(httpURLConnection.getInputStream());
                    } else {
                        c2175g.f3066b = m1346b(httpURLConnection.getInputStream());
                    }
                    this.f3057b.clear();
                    this.f3056a.clear();
                    if (httpURLConnection.getInputStream() != null) {
                        httpURLConnection.getInputStream().close();
                    }
                    if (httpURLConnection.getErrorStream() != null) {
                        httpURLConnection.getErrorStream().close();
                    }
                } catch (Throwable th) {
                    try {
                        this.f3057b.clear();
                        this.f3056a.clear();
                        if (httpURLConnection.getInputStream() != null) {
                            httpURLConnection.getInputStream().close();
                        }
                        if (httpURLConnection.getErrorStream() != null) {
                            httpURLConnection.getErrorStream().close();
                        }
                        httpURLConnection.disconnect();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            } catch (Exception unused3) {
                this.f3057b.clear();
                this.f3056a.clear();
                if (httpURLConnection.getInputStream() != null) {
                    httpURLConnection.getInputStream().close();
                }
                if (httpURLConnection.getErrorStream() != null) {
                    httpURLConnection.getErrorStream().close();
                }
            }
            httpURLConnection.disconnect();
        } catch (IOException unused4) {
        }
        return c2175g;
    }

    /* JADX INFO: renamed from: b */
    public final void m1350b(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            try {
                httpURLConnection.getResponseCode();
                try {
                    this.f3057b.clear();
                    this.f3056a.clear();
                    httpURLConnection.disconnect();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                try {
                    this.f3057b.clear();
                    this.f3056a.clear();
                    httpURLConnection.disconnect();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        } catch (Throwable th) {
            try {
                this.f3057b.clear();
                this.f3056a.clear();
                httpURLConnection.disconnect();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m1346b(InputStream inputStream) throws IOException {
        GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int i = gZIPInputStream.read(bArr);
                if (-1 == i) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } finally {
                gZIPInputStream.close();
                byteArrayOutputStream.close();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0034  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m1345a(InputStream inputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Exception e) {
            e = e;
            byteArrayOutputStream = null;
        } catch (Throwable th) {
            th = th;
            byteArrayOutputStream = byteArrayOutputStream2;
            if (byteArrayOutputStream != null) {
            }
            throw th;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStream.read(bArr);
                if (-1 == i) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Exception e2) {
            e = e2;
            try {
                e.printStackTrace();
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            if (byteArrayOutputStream != null) {
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1349a(String str, String str2) {
        HashMap map = this.f3056a;
        if (map != null && map.containsKey(str) && ((String) this.f3056a.get(str)).equals(str2)) {
            return;
        }
        this.f3056a.put(str, str2);
    }
}
