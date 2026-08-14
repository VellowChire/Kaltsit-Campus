package com.amap.api.col.p094s;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.p094s.AbstractC4218du;
import com.amap.api.col.p094s.C4162bs;
import com.amap.api.maps.AMapException;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.io.PushbackInputStream;
import java.lang.ref.SoftReference;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSession;
import mtopsdk.common.util.SymbolExpUtil;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: renamed from: com.amap.api.col.s.dr */
/* JADX INFO: compiled from: HttpUrlUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4215dr {

    /* JADX INFO: renamed from: k */
    public static SoftReference<SSLContext> f8780k;

    /* JADX INFO: renamed from: t */
    public static SoftReference<C4216ds> f8781t;

    /* JADX INFO: renamed from: a */
    public boolean f8782a;

    /* JADX INFO: renamed from: b */
    public SSLContext f8783b;

    /* JADX INFO: renamed from: c */
    public Proxy f8784c;

    /* JADX INFO: renamed from: g */
    public String f8788g;

    /* JADX INFO: renamed from: i */
    public d f8789i;

    /* JADX INFO: renamed from: l */
    public boolean f8791l;

    /* JADX INFO: renamed from: m */
    public String f8792m;

    /* JADX INFO: renamed from: n */
    public String f8793n;

    /* JADX INFO: renamed from: d */
    public volatile boolean f8785d = false;

    /* JADX INFO: renamed from: e */
    public long f8786e = -1;

    /* JADX INFO: renamed from: f */
    public long f8787f = 0;

    /* JADX INFO: renamed from: j */
    public String f8790j = "";

    /* JADX INFO: renamed from: o */
    public boolean f8794o = false;

    /* JADX INFO: renamed from: p */
    public boolean f8795p = false;

    /* JADX INFO: renamed from: q */
    public String f8796q = "";

    /* JADX INFO: renamed from: r */
    public String f8797r = "";

    /* JADX INFO: renamed from: s */
    public String f8798s = "";

    /* JADX INFO: renamed from: u */
    public f f8799u = new f();

    /* JADX INFO: renamed from: a */
    public static void m6452a() {
    }

    /* JADX INFO: renamed from: c */
    public final void m6465c(AbstractC4218du abstractC4218du) throws C4160bq {
        this.f8789i = new d((byte) 0);
        this.f8795p = abstractC4218du.m6515x();
        this.f8784c = abstractC4218du.m6505n();
        abstractC4218du.m6510s();
        this.f8791l = abstractC4218du.m6507p();
        this.f8790j = abstractC4218du.m6516y();
        this.f8782a = C4167bx.m6077a().m6086b(abstractC4218du.m6509r());
        String strM6503l = abstractC4218du.m6511t().m6518b() ? abstractC4218du.m6503l() : abstractC4218du.m6502k();
        this.f8792m = strM6503l;
        this.f8792m = C4214dq.m6429a(strM6503l, this.f8790j);
        this.f8793n = abstractC4218du.mo5982i();
        if ("loc".equals(this.f8790j)) {
            String strM6502k = abstractC4218du.m6502k();
            String strM6503l2 = abstractC4218du.m6503l();
            if (!TextUtils.isEmpty(strM6502k)) {
                try {
                    this.f8797r = new URL(strM6502k).getHost();
                } catch (Exception unused) {
                }
            }
            if (TextUtils.isEmpty(strM6503l2)) {
                return;
            }
            try {
                if (!TextUtils.isEmpty(this.f8793n)) {
                    this.f8796q = this.f8793n;
                } else {
                    this.f8796q = new URL(strM6503l2).getHost();
                }
            } catch (Exception unused2) {
            }
        }
    }

    public C4215dr() {
        C4162bs.m5962d();
        try {
            this.f8788g = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            C4194cx.m6297a(th, "ht", "ic");
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6450a(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        HashMap<String, String> map2 = C4212do.f8762e;
        if (map2 != null) {
            if (map != null) {
                map.putAll(map2);
            } else {
                map = map2;
            }
        }
        if (map == null || map.size() <= 0) {
            return str;
        }
        int iIndexOf = str.indexOf("?");
        if (iIndexOf >= 0) {
            HashMap map3 = new HashMap();
            String strSubstring = str.substring(iIndexOf);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value == null) {
                    value = "";
                }
                if (!strSubstring.matches(".*[\\?\\&]" + URLEncoder.encode(key) + "=.*")) {
                    map3.put(key, value);
                }
            }
            map = map3;
        }
        if (map.size() == 0) {
            return str;
        }
        String strM6451a = m6451a(map);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        if (iIndexOf >= 0) {
            if (!str.endsWith("?") && !str.endsWith("&")) {
                stringBuffer.append("&");
            }
        } else {
            stringBuffer.append("?");
        }
        if (strM6451a != null) {
            stringBuffer.append(strM6451a);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public final C4219dv m6459a(AbstractC4218du abstractC4218du) throws C4160bq {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        m6465c(abstractC4218du);
                                        String strM6450a = m6450a(this.f8792m, abstractC4218du.mo5789e());
                                        this.f8792m = strM6450a;
                                        C4219dv c4219dvM6443b = C4214dq.m6443b(strM6450a, this.f8790j);
                                        if (c4219dvM6443b == null) {
                                            b bVarM6457a = m6457a(abstractC4218du, false);
                                            httpURLConnection = bVarM6457a.f8810a;
                                            this.f8799u.f8831b = SystemClock.elapsedRealtime();
                                            httpURLConnection.connect();
                                            this.f8799u.m6474a();
                                            C4219dv c4219dvM6458a = m6458a(bVarM6457a);
                                            this.f8799u.m6478a(c4219dvM6458a);
                                            try {
                                                httpURLConnection.disconnect();
                                            } catch (Throwable th) {
                                                C4194cx.m6297a(th, "ht", "mgr");
                                            }
                                            this.f8799u.m6482d();
                                            return c4219dvM6458a;
                                        }
                                        this.f8799u.m6482d();
                                        return c4219dvM6443b;
                                    } catch (Throwable th2) {
                                        th2.printStackTrace();
                                        this.f8799u.m6475a(9);
                                        throw new C4160bq(AMapException.ERROR_UNKNOWN);
                                    }
                                } catch (ConnectException e2) {
                                    this.f8799u.m6480b(m6447a(e2));
                                    this.f8799u.m6475a(6);
                                    throw new C4160bq(AMapException.ERROR_CONNECTION);
                                }
                            } catch (ConnectTimeoutException e3) {
                                e3.printStackTrace();
                                this.f8799u.m6480b(m6447a(e3));
                                this.f8799u.m6475a(2);
                                throw new C4160bq("IO 操作异常 - IOException");
                            }
                        } catch (C4160bq e4) {
                            if (!e4.m5915i() && e4.m5913g() != 10) {
                                this.f8799u.m6475a(e4.m5912f());
                            }
                            throw e4;
                        } catch (MalformedURLException unused) {
                            this.f8799u.m6475a(8);
                            throw new C4160bq("url异常 - MalformedURLException");
                        }
                    } catch (SocketTimeoutException e5) {
                        this.f8799u.m6480b(m6447a(e5));
                        this.f8799u.m6475a(2);
                        throw new C4160bq("socket 连接超时 - SocketTimeoutException");
                    } catch (IOException unused2) {
                        this.f8799u.m6475a(7);
                        throw new C4160bq("IO 操作异常 - IOException");
                    }
                } catch (SocketException e6) {
                    this.f8799u.m6480b(m6447a(e6));
                    this.f8799u.m6475a(6);
                    throw new C4160bq(AMapException.ERROR_SOCKET);
                } catch (SSLException e7) {
                    e7.printStackTrace();
                    this.f8799u.m6480b(m6447a(e7));
                    this.f8799u.m6475a(4);
                    throw new C4160bq("IO 操作异常 - IOException");
                }
            } catch (InterruptedIOException unused3) {
                this.f8799u.m6480b(7101);
                this.f8799u.m6475a(7);
                throw new C4160bq(AMapException.ERROR_UNKNOWN);
            } catch (UnknownHostException unused4) {
                this.f8799u.m6475a(9);
                throw new C4160bq("未知主机 - UnKnowHostException");
            }
        } catch (Throwable th3) {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th4) {
                    C4194cx.m6297a(th4, "ht", "mgr");
                }
            }
            this.f8799u.m6482d();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4219dv m6464b(AbstractC4218du abstractC4218du) throws C4160bq {
        DataOutputStream dataOutputStream;
        Throwable th;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                m6465c(abstractC4218du);
                C4219dv c4219dvM6443b = C4214dq.m6443b(this.f8792m, this.f8790j);
                if (c4219dvM6443b == null) {
                    b bVarM6457a = m6457a(abstractC4218du, true);
                    HttpURLConnection httpURLConnection2 = bVarM6457a.f8810a;
                    try {
                        this.f8799u.f8831b = SystemClock.elapsedRealtime();
                        httpURLConnection2.connect();
                        this.f8799u.m6474a();
                        byte[] bArrMo5810g = abstractC4218du.mo5810g();
                        if (bArrMo5810g == null || bArrMo5810g.length == 0) {
                            Map<String, String> mapMo5789e = abstractC4218du.mo5789e();
                            HashMap<String, String> map = C4212do.f8762e;
                            if (map != null) {
                                if (mapMo5789e != null) {
                                    mapMo5789e.putAll(map);
                                } else {
                                    mapMo5789e = map;
                                }
                            }
                            String strM6451a = m6451a(mapMo5789e);
                            if (!TextUtils.isEmpty(strM6451a)) {
                                bArrMo5810g = C4174cd.m6162a(strM6451a);
                            }
                        }
                        if (bArrMo5810g != null && bArrMo5810g.length > 0) {
                            try {
                                this.f8799u.f8831b = SystemClock.elapsedRealtime();
                                outputStream = httpURLConnection2.getOutputStream();
                                try {
                                    dataOutputStream = new DataOutputStream(outputStream);
                                    try {
                                        dataOutputStream.write(bArrMo5810g);
                                        dataOutputStream.close();
                                        if (outputStream != null) {
                                            outputStream.close();
                                        }
                                        this.f8799u.m6479b();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (dataOutputStream != null) {
                                            dataOutputStream.close();
                                        }
                                        if (outputStream != null) {
                                            outputStream.close();
                                        }
                                        this.f8799u.m6479b();
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    dataOutputStream = null;
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                dataOutputStream = null;
                                th = th4;
                                outputStream = null;
                            }
                        }
                        C4219dv c4219dvM6458a = m6458a(bVarM6457a);
                        this.f8799u.m6478a(c4219dvM6458a);
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Throwable th5) {
                            C4194cx.m6297a(th5, "ht", "mPt");
                        }
                        this.f8799u.m6482d();
                        return c4219dvM6458a;
                    } catch (C4160bq e2) {
                        e = e2;
                    } catch (InterruptedIOException unused) {
                        this.f8799u.m6480b(7101);
                        this.f8799u.m6475a(7);
                        throw new C4160bq(AMapException.ERROR_UNKNOWN);
                    } catch (ConnectException e3) {
                        e = e3;
                        e.printStackTrace();
                        this.f8799u.m6480b(m6447a(e));
                        this.f8799u.m6475a(6);
                        throw new C4160bq(AMapException.ERROR_CONNECTION);
                    } catch (MalformedURLException e4) {
                        e = e4;
                        e.printStackTrace();
                        this.f8799u.m6475a(8);
                        throw new C4160bq("url异常 - MalformedURLException");
                    } catch (SocketException e5) {
                        e = e5;
                        e.printStackTrace();
                        this.f8799u.m6480b(m6447a(e));
                        this.f8799u.m6475a(6);
                        throw new C4160bq(AMapException.ERROR_SOCKET);
                    } catch (SocketTimeoutException e6) {
                        e = e6;
                        e.printStackTrace();
                        this.f8799u.m6480b(m6447a(e));
                        this.f8799u.m6475a(2);
                        throw new C4160bq("socket 连接超时 - SocketTimeoutException");
                    } catch (UnknownHostException e7) {
                        e = e7;
                        e.printStackTrace();
                        this.f8799u.m6475a(5);
                        throw new C4160bq("未知主机 - UnKnowHostException");
                    } catch (SSLException e8) {
                        e = e8;
                        e.printStackTrace();
                        this.f8799u.m6480b(m6447a(e));
                        this.f8799u.m6475a(4);
                        throw new C4160bq("IO 操作异常 - IOException");
                    } catch (ConnectTimeoutException e9) {
                        e = e9;
                        e.printStackTrace();
                        this.f8799u.m6480b(m6447a(e));
                        this.f8799u.m6475a(2);
                        throw new C4160bq("IO 操作异常 - IOException");
                    } catch (IOException e10) {
                        e = e10;
                        e.printStackTrace();
                        this.f8799u.m6475a(7);
                        throw new C4160bq("IO 操作异常 - IOException");
                    } catch (Throwable th6) {
                        th = th6;
                        C4194cx.m6297a(th, "ht", "mPt");
                        this.f8799u.m6475a(9);
                        throw new C4160bq(AMapException.ERROR_UNKNOWN);
                    }
                } else {
                    this.f8799u.m6482d();
                    return c4219dvM6443b;
                }
            } catch (Throwable th7) {
                if (0 != 0) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th8) {
                        C4194cx.m6297a(th8, "ht", "mPt");
                    }
                }
                this.f8799u.m6482d();
                throw th7;
            }
        } catch (C4160bq e11) {
            e = e11;
        } catch (InterruptedIOException unused2) {
        } catch (ConnectException e12) {
            e = e12;
        } catch (MalformedURLException e13) {
            e = e13;
        } catch (SocketException e14) {
            e = e14;
        } catch (SocketTimeoutException e15) {
            e = e15;
        } catch (UnknownHostException e16) {
            e = e16;
        } catch (SSLException e17) {
            e = e17;
        } catch (ConnectTimeoutException e18) {
            e = e18;
        } catch (IOException e19) {
            e = e19;
        } catch (Throwable th9) {
            th = th9;
        }
        if (!e.m5915i() && e.m5913g() != 10) {
            this.f8799u.m6475a(e.m5913g());
        }
        C4194cx.m6297a(e, "ht", "mPt");
        throw e;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.dr$b */
    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public HttpURLConnection f8810a;

        /* JADX INFO: renamed from: b */
        public int f8811b = this.f8811b;

        /* JADX INFO: renamed from: b */
        public int f8811b = this.f8811b;

        public b(HttpURLConnection httpURLConnection) {
            this.f8810a = httpURLConnection;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4216ds m6463b() {
        try {
            SoftReference<C4216ds> softReference = f8781t;
            if (softReference == null || softReference.get() == null) {
                f8781t = new SoftReference<>(new C4216ds(C4162bs.f8336c, this.f8783b));
            }
            C4216ds c4216ds = f8780k != null ? f8781t.get() : null;
            return c4216ds == null ? new C4216ds(C4162bs.f8336c, this.f8783b) : c4216ds;
        } catch (Throwable th) {
            C4198da.m6321c(th, "ht", "gsf");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013b A[Catch: all -> 0x01a8, TryCatch #1 {all -> 0x01a8, blocks: (B:41:0x00c6, B:44:0x00de, B:46:0x00e1, B:48:0x00e5, B:50:0x00eb, B:54:0x00f4, B:57:0x0100, B:59:0x0103, B:61:0x0109, B:71:0x0135, B:73:0x013b, B:75:0x0145, B:77:0x0156, B:79:0x017e, B:81:0x019f, B:82:0x01a2, B:62:0x011f, B:64:0x0123, B:66:0x0126, B:68:0x012c, B:69:0x0131), top: B:132:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017e A[Catch: all -> 0x01a8, TryCatch #1 {all -> 0x01a8, blocks: (B:41:0x00c6, B:44:0x00de, B:46:0x00e1, B:48:0x00e5, B:50:0x00eb, B:54:0x00f4, B:57:0x0100, B:59:0x0103, B:61:0x0109, B:71:0x0135, B:73:0x013b, B:75:0x0145, B:77:0x0156, B:79:0x017e, B:81:0x019f, B:82:0x01a2, B:62:0x011f, B:64:0x0123, B:66:0x0126, B:68:0x012c, B:69:0x0131), top: B:132:0x00c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d3  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b m6457a(AbstractC4218du abstractC4218du, boolean z) throws IOException, C4160bq {
        String str;
        boolean z2;
        URL url;
        Proxy proxy;
        URLConnection uRLConnectionOpenConnection;
        HttpURLConnection httpURLConnection;
        C4216ds c4216dsM6463b;
        SoftReference<SSLContext> softReference;
        String str2;
        InetAddress[] allByName;
        String hostAddress;
        f fVar = this.f8799u;
        AbstractC4218du.b bVarM6511t = abstractC4218du.m6511t();
        c cVar = fVar.f8832c;
        cVar.f8812a = C4215dr.this.f8788g;
        cVar.f8813b = bVarM6511t;
        fVar.f8830a = SystemClock.elapsedRealtime();
        Map<String, String> mapMo5706f = abstractC4218du.mo5706f();
        if (mapMo5706f == null) {
            mapMo5706f = new HashMap<>();
        }
        e eVarM6470a = this.f8789i.m6470a(this.f8793n);
        int i = C4212do.f8758a;
        String string = this.f8792m;
        Uri uri = Uri.parse(string);
        String host = uri.getHost();
        if (i == 1) {
            str = C4212do.f8759b;
        } else if (i != 2) {
            str = "";
        } else {
            HashMap<String, String> map = C4212do.f8760c;
            if (map == null) {
                str = "";
            } else {
                str = map.get(host);
            }
            z2 = false;
            if (!TextUtils.isEmpty(str)) {
                abstractC4218du.m6513v();
                string = uri.buildUpon().encodedAuthority(str).build().toString();
                if (z2) {
                    mapMo5706f.put("targetHost", host);
                    this.f8798s = host;
                }
                if (z2 && this.f8782a) {
                    eVarM6470a.m6472a(str);
                }
            }
            this.f8792m = string;
            url = new URL(this.f8792m);
            this.f8799u.m6477a(abstractC4218du, url);
            if (m6456b(url.getHost()) && abstractC4218du.mo6311b_()) {
                AbstractC4218du.b bVarM6511t2 = abstractC4218du.m6511t();
                str2 = this.f8799u.f8832c.f8816e;
                if (m6461a(str2) && ((bVarM6511t2.m6518b() && C4162bs.f8340g) || (bVarM6511t2.m6519c() && C4162bs.m5973h(str2)))) {
                    try {
                        this.f8799u.f8831b = SystemClock.elapsedRealtime();
                        allByName = InetAddress.getAllByName(this.f8799u.f8832c.f8816e);
                        if (allByName == null && allByName.length > 0 && allByName[0] != null) {
                            boolean z3 = C4162bs.m5946a() && C4162bs.m5957b();
                            "---canUseIpv6---".concat(String.valueOf(z3));
                            if (z3) {
                                for (int i2 = 0; i2 < allByName.length; i2++) {
                                    if (allByName[i2] instanceof Inet6Address) {
                                        hostAddress = "[" + allByName[i2].getHostAddress() + "]";
                                        break;
                                    }
                                }
                                hostAddress = "";
                                if (TextUtils.isEmpty(hostAddress)) {
                                    InetAddress inetAddress = allByName[0];
                                    hostAddress = inetAddress.getHostAddress();
                                    if (inetAddress instanceof Inet6Address) {
                                        hostAddress = "[" + hostAddress + "]";
                                    }
                                }
                            } else {
                                for (InetAddress inetAddress2 : allByName) {
                                    if (inetAddress2 instanceof Inet4Address) {
                                        hostAddress = inetAddress2.getHostAddress();
                                        break;
                                    }
                                }
                                hostAddress = "";
                                if (TextUtils.isEmpty(hostAddress)) {
                                }
                            }
                        } else {
                            hostAddress = "";
                        }
                        f fVar2 = this.f8799u;
                        "---onDNSEnd---ip=".concat(String.valueOf(hostAddress));
                        fVar2.f8832c.f8814c = hostAddress.replace("[", "").replace("]", "");
                        fVar2.f8832c.f8818g = SystemClock.elapsedRealtime() - fVar2.f8831b;
                        if (!TextUtils.isEmpty(hostAddress)) {
                            Uri uri2 = Uri.parse(this.f8792m);
                            String host2 = uri2.getHost();
                            Uri uriBuild = uri2.buildUpon().encodedAuthority(hostAddress).build();
                            this.f8793n = host2;
                            mapMo5706f.put("host", host2);
                            if (this.f8782a) {
                                eVarM6470a.m6473b(host2);
                            }
                            this.f8792m = uriBuild.toString();
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.f8782a) {
                this.f8792m = C4167bx.m6078a(this.f8792m);
            }
            Objects.toString(abstractC4218du.m6511t());
            URL url2 = new URL(this.f8792m);
            proxy = this.f8784c;
            if (proxy == null) {
                uRLConnectionOpenConnection = url2.openConnection(proxy);
            } else {
                uRLConnectionOpenConnection = url2.openConnection();
            }
            if (this.f8782a) {
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            } else {
                try {
                    SoftReference<SSLContext> softReference2 = f8780k;
                    if (softReference2 == null || softReference2.get() == null) {
                        f8780k = new SoftReference<>(SSLContext.getInstance("TLS"));
                    }
                    softReference = f8780k;
                } catch (Throwable unused2) {
                }
                SSLContext sSLContext = softReference != null ? softReference.get() : null;
                if (sSLContext == null) {
                    try {
                        sSLContext = SSLContext.getInstance("TLS");
                    } catch (Throwable th) {
                        C4194cx.m6297a(th, "ht", "ne");
                    }
                }
                sSLContext.init(null, null, null);
                this.f8783b = sSLContext;
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                if (C4162bs.f.f8388a && (c4216dsM6463b = m6463b()) != null) {
                    httpsURLConnection.setSSLSocketFactory(c4216dsM6463b);
                    c4216dsM6463b.m6485a();
                } else {
                    httpsURLConnection.setSSLSocketFactory(this.f8783b.getSocketFactory());
                }
                httpsURLConnection.setHostnameVerifier(eVarM6470a);
                httpURLConnection = httpsURLConnection;
            }
            if (Build.VERSION.SDK != null) {
                httpURLConnection.setRequestProperty("Connection", "close");
            }
            int iM6512u = (int) (((long) abstractC4218du.m6512u()) - (this.f8799u.f8832c.f8818g / 1000));
            m6460a(mapMo5706f, httpURLConnection);
            httpURLConnection.setConnectTimeout(iM6512u);
            httpURLConnection.setReadTimeout(iM6512u);
            if (!z) {
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
            } else {
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoInput(true);
            }
            return new b(httpURLConnection);
        }
        z2 = true;
        if (!TextUtils.isEmpty(str)) {
        }
        this.f8792m = string;
        url = new URL(this.f8792m);
        this.f8799u.m6477a(abstractC4218du, url);
        if (m6456b(url.getHost())) {
            AbstractC4218du.b bVarM6511t22 = abstractC4218du.m6511t();
            str2 = this.f8799u.f8832c.f8816e;
            if (m6461a(str2)) {
                this.f8799u.f8831b = SystemClock.elapsedRealtime();
                allByName = InetAddress.getAllByName(this.f8799u.f8832c.f8816e);
                if (allByName == null) {
                    hostAddress = "";
                    f fVar22 = this.f8799u;
                    "---onDNSEnd---ip=".concat(String.valueOf(hostAddress));
                    fVar22.f8832c.f8814c = hostAddress.replace("[", "").replace("]", "");
                    fVar22.f8832c.f8818g = SystemClock.elapsedRealtime() - fVar22.f8831b;
                    if (!TextUtils.isEmpty(hostAddress)) {
                    }
                }
            }
        }
        if (this.f8782a) {
        }
        Objects.toString(abstractC4218du.m6511t());
        URL url22 = new URL(this.f8792m);
        proxy = this.f8784c;
        if (proxy == null) {
        }
        if (this.f8782a) {
        }
        if (Build.VERSION.SDK != null) {
        }
        int iM6512u2 = (int) (((long) abstractC4218du.m6512u()) - (this.f8799u.f8832c.f8818g / 1000));
        m6460a(mapMo5706f, httpURLConnection);
        httpURLConnection.setConnectTimeout(iM6512u2);
        httpURLConnection.setReadTimeout(iM6512u2);
        if (!z) {
        }
        return new b(httpURLConnection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0188 A[Catch: all -> 0x0031, IOException -> 0x0037, SocketTimeoutException -> 0x003d, ConnectTimeoutException -> 0x0043, TRY_ENTER, TryCatch #18 {SocketTimeoutException -> 0x003d, ConnectTimeoutException -> 0x0043, IOException -> 0x0037, all -> 0x0031, blocks: (B:3:0x0007, B:5:0x0019, B:7:0x0023, B:9:0x0029, B:18:0x0049, B:51:0x00bb, B:111:0x0188, B:112:0x01d4), top: B:156:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0225 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b6 A[PHI: r2
  0x00b6: PHI (r2v11 java.lang.String) = (r2v0 java.lang.String), (r2v19 java.lang.String), (r2v19 java.lang.String) binds: [B:4:0x0017, B:150:0x00b6, B:20:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bb A[Catch: all -> 0x0031, IOException -> 0x0037, SocketTimeoutException -> 0x003d, ConnectTimeoutException -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #18 {SocketTimeoutException -> 0x003d, ConnectTimeoutException -> 0x0043, IOException -> 0x0037, all -> 0x0031, blocks: (B:3:0x0007, B:5:0x0019, B:7:0x0023, B:9:0x0029, B:18:0x0049, B:51:0x00bb, B:111:0x0188, B:112:0x01d4), top: B:156:0x0007 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4219dv m6458a(b bVar) throws Throwable {
        InputStream inputStream;
        InputStream inputStream2;
        PushbackInputStream pushbackInputStream;
        InputStream inputStream3;
        boolean zM6462a;
        InputStream inputStream4;
        InputStream inputStream5;
        char c2;
        String str = "";
        ByteArrayOutputStream byteArrayOutputStream = null;
        gZIPInputStream = null;
        gZIPInputStream = null;
        gZIPInputStream = null;
        InputStream gZIPInputStream = null;
        byteArrayOutputStream = null;
        byteArrayOutputStream = null;
        try {
            try {
                C4214dq.m6430a();
                HttpURLConnection httpURLConnection = bVar.f8810a;
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                int responseCode = httpURLConnection.getResponseCode();
                if (headerFields == null) {
                    zM6462a = false;
                    if (responseCode == 200) {
                        C4160bq c4160bq = new C4160bq("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode + "  " + str + TextNode.PADDING_TEXT + this.f8788g, str, this.f8788g);
                        c4160bq.m5906a(httpURLConnection.getResponseMessage());
                        c4160bq.m5907a(headerFields);
                        this.f8799u.m6480b(responseCode);
                        this.f8799u.m6475a(10);
                        c4160bq.m5914h();
                        throw c4160bq;
                    }
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        this.f8799u.f8831b = SystemClock.elapsedRealtime();
                        inputStream2 = httpURLConnection.getInputStream();
                        try {
                            pushbackInputStream = new PushbackInputStream(inputStream2, 2);
                        } catch (SocketTimeoutException e2) {
                            e = e2;
                        } catch (ConnectTimeoutException e3) {
                            e = e3;
                        } catch (IOException e4) {
                            e = e4;
                            inputStream5 = null;
                            pushbackInputStream = null;
                        } catch (Throwable th) {
                            th = th;
                            inputStream4 = null;
                            pushbackInputStream = null;
                        }
                    } catch (SocketTimeoutException e5) {
                        e = e5;
                    } catch (ConnectTimeoutException e6) {
                        e = e6;
                    } catch (IOException e7) {
                        e = e7;
                        inputStream5 = null;
                        inputStream2 = null;
                        pushbackInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream4 = null;
                        inputStream2 = null;
                        pushbackInputStream = null;
                    }
                    try {
                        byte[] bArr = new byte[2];
                        pushbackInputStream.read(bArr);
                        pushbackInputStream.unread(bArr);
                        gZIPInputStream = (bArr[0] == 31 && bArr[1] == -117) ? new GZIPInputStream(pushbackInputStream) : pushbackInputStream;
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int i = gZIPInputStream.read(bArr2);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream2.write(bArr2, 0, i);
                        }
                        this.f8799u.m6481c();
                        C4198da.m6318b();
                        C4219dv c4219dv = new C4219dv();
                        c4219dv.f8874a = byteArrayOutputStream2.toByteArray();
                        c4219dv.f8875b = headerFields;
                        c4219dv.f8876c = this.f8788g;
                        c4219dv.f8877d = str;
                        c4219dv.f8878e = zM6462a;
                        C4214dq.m6437a(httpURLConnection.getURL(), c4219dv);
                        this.f8799u.m6476a(c4219dv.f8874a.length);
                        try {
                            byteArrayOutputStream2.close();
                        } catch (Throwable th3) {
                            C4194cx.m6297a(th3, "ht", "par");
                        }
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (Throwable th4) {
                                C4194cx.m6297a(th4, "ht", "par");
                            }
                        }
                        try {
                            pushbackInputStream.close();
                        } catch (Throwable th5) {
                            C4194cx.m6297a(th5, "ht", "par");
                        }
                        try {
                            gZIPInputStream.close();
                        } catch (Throwable th6) {
                            C4194cx.m6297a(th6, "ht", "par");
                        }
                        return c4219dv;
                    } catch (SocketTimeoutException e8) {
                        e = e8;
                        throw e;
                    } catch (ConnectTimeoutException e9) {
                        e = e9;
                        throw e;
                    } catch (IOException e10) {
                        e = e10;
                        inputStream5 = gZIPInputStream;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        inputStream3 = inputStream5;
                        try {
                            if (e instanceof InterruptedIOException) {
                                C4160bq c4160bq2 = new C4160bq("IO 操作异常 - IOException", str, this.f8788g);
                                if (!TextUtils.isEmpty(e.getMessage()) && e.getMessage().equals("thread interrupted")) {
                                    c4160bq2.m5916j();
                                    throw c4160bq2;
                                }
                                throw c4160bq2;
                            }
                            throw e;
                        } catch (Throwable th7) {
                            th = th7;
                            inputStream = inputStream3;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        inputStream4 = gZIPInputStream;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        inputStream = inputStream4;
                        if (byteArrayOutputStream != null) {
                        }
                        if (inputStream2 != null) {
                        }
                        if (pushbackInputStream != null) {
                        }
                        if (inputStream == 0) {
                        }
                    }
                } else {
                    List<String> list = headerFields.get("gsid");
                    if (list != null && list.size() > 0) {
                        str = list.get(0);
                    }
                    this.f8799u.f8832c.f8822k = m6454b(headerFields);
                    try {
                        if (!TextUtils.isEmpty(this.f8790j)) {
                            if (this.f8794o) {
                                if (headerFields.containsKey("sc")) {
                                    zM6462a = m6462a(headerFields, false);
                                    c2 = 1;
                                } else {
                                    C4162bs.m5967e(this.f8790j);
                                    zM6462a = false;
                                    c2 = 0;
                                }
                            } else {
                                zM6462a = m6462a(headerFields, true);
                                c2 = 2;
                            }
                            try {
                                if (zM6462a) {
                                    if (this.f8790j.equals("loc")) {
                                        String host = this.f8798s;
                                        if (TextUtils.isEmpty(host)) {
                                            host = httpURLConnection.getURL().getHost();
                                        }
                                        C4162bs.m5942a(this.f8790j, c2 == 2, host, host, this.f8793n);
                                    } else {
                                        C4162bs.m5956b(this.f8790j, c2 == 2);
                                    }
                                } else if (c2 == 1) {
                                    C4214dq.m6438a(false, this.f8790j);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                    if (responseCode == 200) {
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                inputStream = "";
            }
        } catch (SocketTimeoutException e11) {
            throw e11;
        } catch (ConnectTimeoutException e12) {
            throw e12;
        } catch (IOException e13) {
            e = e13;
            inputStream3 = null;
            inputStream2 = null;
            pushbackInputStream = null;
        } catch (Throwable th10) {
            th = th10;
            inputStream = 0;
            inputStream2 = null;
            pushbackInputStream = null;
        }
        if (byteArrayOutputStream != null) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th11) {
                C4194cx.m6297a(th11, "ht", "par");
            }
        }
        if (inputStream2 != null) {
            try {
                inputStream2.close();
            } catch (Throwable th12) {
                C4194cx.m6297a(th12, "ht", "par");
            }
        }
        if (pushbackInputStream != null) {
            try {
                pushbackInputStream.close();
            } catch (Throwable th13) {
                C4194cx.m6297a(th13, "ht", "par");
            }
        }
        if (inputStream == 0) {
            try {
                inputStream.close();
                throw th;
            } catch (Throwable th14) {
                C4194cx.m6297a(th14, "ht", "par");
                throw th;
            }
        }
        throw th;
    }

    /* JADX INFO: renamed from: b */
    public static String m6454b(Map<String, List<String>> map) {
        try {
            List<String> list = map.get("sc");
            if (list == null || list.size() <= 0) {
                return "";
            }
            String str = list.get(0);
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (!str.contains("#")) {
                return str;
            }
            String[] strArrSplit = str.split("#");
            return strArrSplit.length > 1 ? strArrSplit[0] : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6462a(Map<String, List<String>> map, boolean z) {
        List<String> list;
        try {
            List<String> list2 = map.get("sc");
            if (list2 == null || list2.size() <= 0) {
                return false;
            }
            String str = list2.get(0);
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (str.contains("#")) {
                String[] strArrSplit = str.split("#");
                if (strArrSplit.length <= 1 || !"1".equals(strArrSplit[1])) {
                    return false;
                }
            }
            if (!z) {
                return true;
            }
            if (!map.containsKey("lct") || (list = map.get("lct")) == null || list.size() <= 0) {
                return false;
            }
            return C4162bs.m5947a(this.f8790j, C4162bs.m5928a(list));
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6460a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        c cVarM5969f;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    httpURLConnection.addRequestProperty(str, map.get(str));
                }
            } catch (Throwable th) {
                C4194cx.m6297a(th, "ht", "adh");
                return;
            }
        }
        HashMap<String, String> map2 = C4212do.f8761d;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                httpURLConnection.addRequestProperty(str2, C4212do.f8761d.get(str2));
            }
        }
        String strM6071b = "";
        if (!this.f8792m.contains("/v3/iasdkauth") && !TextUtils.isEmpty(this.f8790j) && C4162bs.m5964d(this.f8790j)) {
            this.f8794o = true;
            C4162bs.g gVarM5968f = C4162bs.m5968f(this.f8790j);
            httpURLConnection.addRequestProperty("lct", String.valueOf(gVarM5968f.f8394a));
            httpURLConnection.addRequestProperty("lct-info", gVarM5968f.f8395b);
            httpURLConnection.addRequestProperty("aks", C4162bs.m5958c(C4162bs.m5931a(this.f8790j)));
            httpURLConnection.addRequestProperty("lct-args", m6449a(C4162bs.m5951b(this.f8790j) != null ? C4162bs.m5951b(this.f8790j).m6131c() : "", this.f8790j));
        }
        httpURLConnection.addRequestProperty("csid", this.f8788g);
        if (m6461a(this.f8799u.f8832c.f8816e)) {
            f fVar = this.f8799u;
            if (!TextUtils.isEmpty(fVar.f8832c.f8814c)) {
                strM6071b = C4166bw.m6071b(C4208dk.m6355a(fVar.f8832c.f8814c.getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                String str3 = fVar.f8832c.f8814c;
            }
            if (!TextUtils.isEmpty(strM6071b)) {
                httpURLConnection.addRequestProperty("sip", strM6071b);
            }
            if (C4162bs.f8343j && (cVarM5969f = C4162bs.m5969f()) != null) {
                httpURLConnection.addRequestProperty("nls", cVarM5969f.m6469b());
                this.f8799u.f8834e = cVarM5969f;
            }
            a aVarM5965e = C4162bs.m5965e();
            if (aVarM5965e != null) {
                httpURLConnection.addRequestProperty("nlf", aVarM5965e.m6467b());
                this.f8799u.f8833d = aVarM5965e;
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.dr$e */
    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class e implements HostnameVerifier {

        /* JADX INFO: renamed from: a */
        public String f8828a;

        /* JADX INFO: renamed from: b */
        public String f8829b;

        public e() {
        }

        public /* synthetic */ e(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m6472a(String str) {
            String[] strArrSplit;
            if (!TextUtils.isEmpty(this.f8828a) && str.contains(SymbolExpUtil.SYMBOL_COLON) && (strArrSplit = str.split(SymbolExpUtil.SYMBOL_COLON)) != null && strArrSplit.length > 0) {
                this.f8828a = strArrSplit[0];
            } else {
                this.f8828a = str;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m6473b(String str) {
            this.f8829b = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m6471a() {
            return this.f8829b;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            if (!TextUtils.isEmpty(this.f8828a)) {
                return this.f8828a.equals(str);
            }
            if (!TextUtils.isEmpty(this.f8829b)) {
                return defaultHostnameVerifier.verify(this.f8829b, sSLSession);
            }
            return defaultHostnameVerifier.verify(str, sSLSession);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.dr$d */
    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class d {

        /* JADX INFO: renamed from: a */
        public Vector<e> f8826a;

        /* JADX INFO: renamed from: b */
        public volatile e f8827b;

        public d() {
            this.f8826a = new Vector<>();
            this.f8827b = new e((byte) 0);
        }

        public /* synthetic */ d(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final e m6470a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.f8827b;
            }
            byte b = 0;
            for (int i = 0; i < this.f8826a.size(); i++) {
                e eVar = this.f8826a.get(i);
                if (eVar != null && eVar.m6471a().equals(str)) {
                    return eVar;
                }
            }
            e eVar2 = new e(b);
            eVar2.m6473b(str);
            this.f8826a.add(eVar2);
            return eVar2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6451a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value == null) {
                value = "";
            }
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(URLEncoder.encode(key));
            sb.append("=");
            sb.append(URLEncoder.encode(value));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6461a(String str) {
        if (this.f8791l) {
            return true;
        }
        return (!TextUtils.isEmpty(this.f8793n) && (this.f8793n.contains("rest") || this.f8793n.contains("apilocate"))) || m6456b(str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6456b(String str) {
        return str.contains("rest") || str.contains("apilocate");
    }

    /* JADX INFO: renamed from: a */
    public static int m6447a(Exception exc) {
        if (exc instanceof SSLHandshakeException) {
            return 4101;
        }
        if (exc instanceof SSLKeyException) {
            return 4102;
        }
        if (exc instanceof SSLProtocolException) {
            return 4103;
        }
        if (exc instanceof SSLPeerUnverifiedException) {
            return 4104;
        }
        if (exc instanceof ConnectException) {
            return 6101;
        }
        if (exc instanceof SocketException) {
            return 6102;
        }
        if (exc instanceof ConnectTimeoutException) {
            return 2101;
        }
        return exc instanceof SocketTimeoutException ? 2102 : 0;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.dr$f */
    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public class f {

        /* JADX INFO: renamed from: a */
        public long f8830a = 0;

        /* JADX INFO: renamed from: b */
        public long f8831b = 0;

        /* JADX INFO: renamed from: c */
        public c f8832c = new c();

        /* JADX INFO: renamed from: d */
        public a f8833d;

        /* JADX INFO: renamed from: e */
        public c f8834e;

        /* JADX INFO: renamed from: f */
        public String f8835f;

        /* JADX INFO: renamed from: g */
        public URL f8836g;

        public f() {
        }

        /* JADX INFO: renamed from: a */
        public final void m6477a(AbstractC4218du abstractC4218du, URL url) {
            this.f8836g = url;
            this.f8832c.f8815d = url.getPath();
            this.f8832c.f8816e = url.getHost();
            if (!TextUtils.isEmpty(C4215dr.this.f8793n) && abstractC4218du.m6511t().m6518b()) {
                c cVar = this.f8832c;
                cVar.f8814c = cVar.f8816e.replace("[", "").replace("]", "");
                this.f8832c.f8816e = C4215dr.this.f8793n;
            }
            if (abstractC4218du.m6511t().m6518b()) {
                abstractC4218du.m6501d(this.f8832c.f8816e);
            }
            if (abstractC4218du.m6511t().m6520d()) {
                this.f8835f = abstractC4218du.m6514w();
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m6474a() {
            this.f8832c.f8819h = SystemClock.elapsedRealtime() - this.f8831b;
        }

        /* JADX INFO: renamed from: b */
        public final void m6479b() {
            this.f8832c.f8820i = SystemClock.elapsedRealtime() - this.f8831b;
        }

        /* JADX INFO: renamed from: c */
        public final void m6481c() {
            this.f8832c.f8821j = SystemClock.elapsedRealtime() - this.f8831b;
        }

        /* JADX INFO: renamed from: a */
        public final void m6478a(C4219dv c4219dv) {
            c cVarClone;
            try {
                this.f8832c.f8817f = SystemClock.elapsedRealtime() - this.f8830a;
                if (c4219dv != null) {
                    c4219dv.f8879f = this.f8832c.f8813b.m6519c();
                }
                if (this.f8832c.f8813b.m6518b()) {
                    c cVar = this.f8832c;
                    if (cVar.f8817f > 10000) {
                        C4162bs.m5945a(false, cVar.f8816e);
                    }
                }
                if (this.f8832c.f8813b.m6520d()) {
                    C4162bs.m5945a(false, this.f8835f);
                }
                boolean zM6461a = C4215dr.this.m6461a(this.f8832c.f8816e);
                if (zM6461a) {
                    C4162bs.m5961c(this.f8832c);
                    C4162bs.m5944a(true, this.f8833d);
                    c cVar2 = this.f8832c;
                    if (cVar2.f8817f > C4162bs.f8338e && (cVarClone = cVar2.clone()) != null) {
                        cVarClone.f8824m = 1;
                        C4162bs.m5955b(cVarClone);
                        cVarClone.toString();
                        C4215dr.m6452a();
                    }
                }
                C4162bs.m5943a(this.f8836g.toString(), this.f8832c.f8813b.m6519c(), false, zM6461a);
                this.f8832c.toString();
                C4215dr.m6452a();
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m6475a(int i) {
            "----errorcode-----".concat(String.valueOf(i));
            C4215dr.m6452a();
            try {
                this.f8832c.f8817f = SystemClock.elapsedRealtime() - this.f8830a;
                c cVar = this.f8832c;
                cVar.f8824m = i;
                if (cVar.f8813b.m6521e()) {
                    C4162bs.m5945a(false, this.f8832c.f8816e);
                }
                boolean zM6461a = C4215dr.this.m6461a(this.f8832c.f8816e);
                if (zM6461a) {
                    if (C4215dr.this.f8795p && !TextUtils.isEmpty(C4215dr.this.f8793n) && this.f8832c.f8813b.m6518b()) {
                        C4162bs.m5959c();
                    }
                    if (this.f8832c.f8813b.m6519c()) {
                        C4162bs.m5945a(this.f8832c.f8813b.m6519c(), this.f8832c.f8816e);
                    }
                    C4162bs.m5961c(this.f8834e);
                    C4162bs.m5944a(false, this.f8833d);
                    C4162bs.m5955b(this.f8832c);
                }
                C4162bs.m5943a(this.f8836g.toString(), this.f8832c.f8813b.m6519c(), true, zM6461a);
                this.f8832c.toString();
                C4215dr.m6452a();
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m6480b(int i) {
            this.f8832c.f8825n = i;
        }

        /* JADX INFO: renamed from: a */
        public final void m6476a(long j) {
            this.f8832c.f8823l = new DecimalFormat("0.00").format(j / 1024.0f);
        }

        /* JADX INFO: renamed from: d */
        public final void m6482d() {
            c cVarClone = this.f8832c.clone();
            if (this.f8832c.f8817f > C4162bs.f8338e) {
                cVarClone.f8824m = 1;
            }
            C4162bs.m5939a(cVarClone);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.dr$c */
    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class c implements Cloneable {

        /* JADX INFO: renamed from: a */
        public String f8812a = "";

        /* JADX INFO: renamed from: b */
        public AbstractC4218du.b f8813b = AbstractC4218du.b.FIRST_NONDEGRADE;

        /* JADX INFO: renamed from: c */
        public String f8814c = "";

        /* JADX INFO: renamed from: d */
        public String f8815d = "";

        /* JADX INFO: renamed from: e */
        public String f8816e = "";

        /* JADX INFO: renamed from: f */
        public long f8817f = 0;

        /* JADX INFO: renamed from: g */
        public long f8818g = 0;

        /* JADX INFO: renamed from: h */
        public long f8819h = 0;

        /* JADX INFO: renamed from: i */
        public long f8820i = 0;

        /* JADX INFO: renamed from: j */
        public long f8821j = 0;

        /* JADX INFO: renamed from: k */
        public String f8822k = "-";

        /* JADX INFO: renamed from: l */
        public String f8823l = "-";

        /* JADX INFO: renamed from: m */
        public int f8824m = 0;

        /* JADX INFO: renamed from: n */
        public int f8825n = 0;

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c clone() {
            try {
                return (c) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public final String m6469b() {
            String str;
            String str2;
            if (TextUtils.isEmpty(this.f8814c)) {
                str = "-#";
            } else {
                str = this.f8814c + "#";
            }
            if (!TextUtils.isEmpty(this.f8815d)) {
                str2 = str + this.f8815d + "#";
            } else {
                str2 = str + "-#";
            }
            String strM6071b = C4166bw.m6071b(C4208dk.m6355a(((((str2 + this.f8813b.m6517a() + "#") + this.f8819h + "#") + this.f8821j + "#") + this.f8817f).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
            C4215dr.m6452a();
            return strM6071b;
        }

        public final String toString() {
            return "RequestInfo{csid='" + this.f8812a + DinamicTokenizer.TokenSQ + ", degradeType=" + this.f8813b + ", serverIp='" + this.f8814c + DinamicTokenizer.TokenSQ + ", path='" + this.f8815d + DinamicTokenizer.TokenSQ + ", hostname='" + this.f8816e + DinamicTokenizer.TokenSQ + ", totalTime=" + this.f8817f + ", DNSTime=" + this.f8818g + ", connectionTime=" + this.f8819h + ", writeTime=" + this.f8820i + ", readTime=" + this.f8821j + ", serverTime='" + this.f8822k + DinamicTokenizer.TokenSQ + ", datasize='" + this.f8823l + DinamicTokenizer.TokenSQ + ", errorcode=" + this.f8824m + ", errorcodeSub=" + this.f8825n + DinamicTokenizer.TokenRBR;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.dr$a */
    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class a implements Cloneable, Comparable {

        /* JADX INFO: renamed from: a */
        public int f8800a;

        /* JADX INFO: renamed from: b */
        public String f8801b;

        /* JADX INFO: renamed from: c */
        public String f8802c;

        /* JADX INFO: renamed from: d */
        public String f8803d;

        /* JADX INFO: renamed from: e */
        public String f8804e;

        /* JADX INFO: renamed from: f */
        public int f8805f;

        /* JADX INFO: renamed from: g */
        public int f8806g;

        /* JADX INFO: renamed from: h */
        public int f8807h;

        /* JADX INFO: renamed from: i */
        public long f8808i;

        /* JADX INFO: renamed from: j */
        public volatile AtomicInteger f8809j = new AtomicInteger(1);

        public a(c cVar) {
            this.f8801b = cVar.f8814c;
            this.f8802c = cVar.f8816e;
            this.f8804e = cVar.f8815d;
            this.f8805f = cVar.f8824m;
            this.f8806g = cVar.f8825n;
            this.f8807h = cVar.f8813b.m6517a();
            this.f8803d = cVar.f8812a;
            this.f8808i = cVar.f8817f;
            if (this.f8805f == 10) {
                this.f8800a = 0;
            }
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a clone() {
            try {
                return (a) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f8800a - ((a) obj).f8800a;
        }

        /* JADX INFO: renamed from: b */
        public final String m6467b() {
            String str;
            String str2;
            String str3;
            String str4;
            try {
                String str5 = this.f8805f + "#";
                if (!TextUtils.isEmpty(this.f8804e)) {
                    str = str5 + this.f8804e + "#";
                } else {
                    str = str5 + "-#";
                }
                String str6 = (str + this.f8807h + "#") + this.f8809j + "#";
                if (!TextUtils.isEmpty(this.f8801b)) {
                    str2 = str6 + this.f8801b + "#";
                } else {
                    str2 = str6 + "-#";
                }
                if (this.f8805f == 1) {
                    str3 = str2 + this.f8803d + "#";
                } else {
                    str3 = str2 + "-#";
                }
                if (this.f8805f == 1) {
                    str4 = str3 + this.f8808i + "#";
                } else {
                    str4 = str3 + "-#";
                }
                String strM6071b = C4166bw.m6071b(C4208dk.m6355a(((str4 + this.f8802c + "#") + this.f8806g).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                C4215dr.m6452a();
                return strM6071b;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m6449a(String str, String str2) {
        String strM6150a;
        String str3 = Build.MANUFACTURER;
        Context context = C4162bs.f8336c;
        if (context == null) {
            strM6150a = "";
        } else {
            strM6150a = C4174cd.m6150a(context);
        }
        return String.format("platform=Android&sdkversion=%s&product=%s&manufacture=%s&abitype=%s", str, str2, str3, strM6150a);
    }
}
