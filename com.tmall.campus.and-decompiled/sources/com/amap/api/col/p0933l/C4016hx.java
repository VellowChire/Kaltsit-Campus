package com.amap.api.col.p0933l;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.p0933l.AbstractC4020ia;
import com.amap.api.col.p0933l.C3946fh;
import com.amap.api.col.p0933l.C4014hv;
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

/* JADX INFO: renamed from: com.amap.api.col.3l.hx */
/* JADX INFO: compiled from: HttpUrlUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4016hx {

    /* JADX INFO: renamed from: k */
    public static SoftReference<SSLContext> f7275k;

    /* JADX INFO: renamed from: t */
    public static SoftReference<C4017hy> f7276t;

    /* JADX INFO: renamed from: a */
    public boolean f7277a;

    /* JADX INFO: renamed from: b */
    public SSLContext f7278b;

    /* JADX INFO: renamed from: c */
    public Proxy f7279c;

    /* JADX INFO: renamed from: g */
    public String f7283g;

    /* JADX INFO: renamed from: i */
    public d f7284i;

    /* JADX INFO: renamed from: l */
    public boolean f7286l;

    /* JADX INFO: renamed from: m */
    public String f7287m;

    /* JADX INFO: renamed from: n */
    public String f7288n;

    /* JADX INFO: renamed from: d */
    public volatile boolean f7280d = false;

    /* JADX INFO: renamed from: e */
    public long f7281e = -1;

    /* JADX INFO: renamed from: f */
    public long f7282f = 0;

    /* JADX INFO: renamed from: j */
    public String f7285j = "";

    /* JADX INFO: renamed from: o */
    public boolean f7289o = false;

    /* JADX INFO: renamed from: p */
    public boolean f7290p = false;

    /* JADX INFO: renamed from: q */
    public String f7291q = "";

    /* JADX INFO: renamed from: r */
    public String f7292r = "";

    /* JADX INFO: renamed from: s */
    public String f7293s = "";

    /* JADX INFO: renamed from: u */
    public f f7294u = new f();

    /* JADX INFO: renamed from: b */
    public static void m5010b() {
    }

    /* JADX INFO: renamed from: d */
    public final void m5026d(AbstractC4020ia abstractC4020ia) throws C3944ff {
        this.f7284i = new d((byte) 0);
        this.f7290p = abstractC4020ia.isIPV6Request();
        this.f7279c = abstractC4020ia.getProxy();
        abstractC4020ia.getUrlConnectionImpl();
        this.f7286l = abstractC4020ia.isBinary();
        this.f7285j = abstractC4020ia.parseSdkNameFromRequest();
        this.f7277a = C3950fl.m4452a().m4459a(abstractC4020ia.isHttps());
        String strM5066b = abstractC4020ia.getDegradeType().m5068b() ? abstractC4020ia.m5066b() : abstractC4020ia.m5065a();
        this.f7287m = strM5066b;
        this.f7287m = C4015hw.m4984a(strM5066b, this.f7285j);
        this.f7288n = abstractC4020ia.getIPDNSName();
        if ("loc".equals(this.f7285j)) {
            String strM5065a = abstractC4020ia.m5065a();
            String strM5066b2 = abstractC4020ia.m5066b();
            if (!TextUtils.isEmpty(strM5065a)) {
                try {
                    this.f7292r = new URL(strM5065a).getHost();
                } catch (Exception unused) {
                }
            }
            if (TextUtils.isEmpty(strM5066b2)) {
                return;
            }
            try {
                if (!TextUtils.isEmpty(this.f7288n)) {
                    this.f7291q = this.f7288n;
                } else {
                    this.f7291q = new URL(strM5066b2).getHost();
                }
            } catch (Exception unused2) {
            }
        }
    }

    public C4016hx() {
        C3946fh.m4336e();
        try {
            this.f7283g = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            C3984gs.m4765a(th, "ht", "ic");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5016a() {
        this.f7280d = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m5017a(long j) {
        this.f7282f = j;
    }

    /* JADX INFO: renamed from: b */
    public final void m5023b(long j) {
        this.f7281e = j;
    }

    /* JADX INFO: renamed from: a */
    public static String m5005a(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        HashMap<String, String> map2 = C4012ht.f7253e;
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
        String strM5007a = m5007a(map);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        if (iIndexOf >= 0) {
            if (!str.endsWith("?") && !str.endsWith("&")) {
                stringBuffer.append("&");
            }
        } else {
            stringBuffer.append("?");
        }
        if (strM5007a != null) {
            stringBuffer.append(strM5007a);
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:609|5|6|(21:621|8|(1:10)|34|623|35|(4:617|37|615|38)(1:95)|611|96|97|(1:99)(1:100)|101|(1:104)|105|(6:107|546|108|(2:550|113)|117|118)(16:119|120|619|121|(6:128|129|(4:131|613|132|(1:134)(1:625))(1:168)|(2:170|630)(2:171|629)|172|122)|628|195|196|(1:198)(1:199)|200|(2:603|202)|554|208|(2:556|213)|217|218)|307|(2:589|309)|(2:579|316)|(2:581|321)|325|326)|33|34|623|35|(0)(0)|611|96|97|(0)(0)|101|(0)|105|(0)(0)|307|(0)|(0)|(0)|325|326) */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x02b1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x02b2, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x02bb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x02bc, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x02c5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x02c6, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x02cf, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x02d0, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x02d9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x02da, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x02e3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x02e4, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x02ed, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x02ee, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x02f7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x02f8, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0301, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0302, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x030b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x030c, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0315, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0316, code lost:
    
        r5 = r0;
        r8 = null;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x031f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0320, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0325, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0326, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x032b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x032c, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0331, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0332, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0337, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0338, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x033d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x033e, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x0343, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0344, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0349, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x034a, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x034f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0350, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0355, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0356, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x035b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x035c, code lost:
    
        r7 = null;
        r5 = r0;
        r8 = null;
     */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0654: IF  (r12 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:519:0x065f, block:B:514:0x0654 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x065f: IF  (r7 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:524:0x066a, block:B:519:0x065f */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0643: IF  (r8 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:514:0x0654, block:B:507:0x0643 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0148 A[Catch: all -> 0x00cc, ff -> 0x00d1, IOException -> 0x00d6, InterruptedIOException -> 0x00db, SocketTimeoutException -> 0x00e0, SocketException -> 0x00e5, UnknownHostException -> 0x00ea, MalformedURLException -> 0x00ef, ConnectTimeoutException -> 0x00f4, SSLException -> 0x00f9, ConnectException -> 0x00fe, TRY_ENTER, TRY_LEAVE, TryCatch #55 {ff -> 0x00d1, SocketTimeoutException -> 0x00e0, InterruptedIOException -> 0x00db, ConnectException -> 0x00fe, MalformedURLException -> 0x00ef, SocketException -> 0x00e5, UnknownHostException -> 0x00ea, SSLException -> 0x00f9, ConnectTimeoutException -> 0x00f4, IOException -> 0x00d6, all -> 0x00cc, blocks: (B:38:0x00bc, B:107:0x0148), top: B:615:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0192 A[Catch: all -> 0x02b1, ff -> 0x02bb, IOException -> 0x02c5, InterruptedIOException -> 0x02cf, SocketTimeoutException -> 0x02d9, SocketException -> 0x02e3, UnknownHostException -> 0x02ed, MalformedURLException -> 0x02f7, ConnectTimeoutException -> 0x0301, SSLException -> 0x030b, ConnectException -> 0x0315, TRY_ENTER, TRY_LEAVE, TryCatch #57 {ff -> 0x02bb, SocketTimeoutException -> 0x02d9, InterruptedIOException -> 0x02cf, ConnectException -> 0x0315, MalformedURLException -> 0x02f7, SocketException -> 0x02e3, UnknownHostException -> 0x02ed, SSLException -> 0x030b, ConnectTimeoutException -> 0x0301, IOException -> 0x02c5, all -> 0x02b1, blocks: (B:96:0x0130, B:119:0x0192), top: B:611:0x0130 }] */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0629 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:528:0x052f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0634 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:532:0x053a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:534:0x043e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0449 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0566 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0571 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:548:0x047b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0486 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:558:0x05a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:560:0x05b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:562:0x04ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:564:0x04c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:566:0x03cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:568:0x03d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:571:0x05ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:573:0x05f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:575:0x04f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0504 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0408 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:581:0x0413 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:583:0x051e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:585:0x04e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:587:0x042d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:589:0x03f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0618 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0555 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:597:0x04a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:599:0x046a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:601:0x03ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:605:0x05d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0597 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:617:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013c  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5018a(AbstractC4020ia abstractC4020ia, C4014hv.a aVar) {
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        DataOutputStream dataOutputStream;
        Throwable th;
        InputStream inputStream2;
        HttpURLConnection httpURLConnection2;
        Throwable th2;
        InputStream inputStream3;
        ConnectTimeoutException connectTimeoutException;
        InputStream inputStream4;
        SSLException sSLException;
        InputStream inputStream5;
        Throwable th3;
        InputStream inputStream6;
        SocketTimeoutException socketTimeoutException;
        InputStream inputStream7;
        SocketException socketException;
        InputStream inputStream8;
        Throwable th4;
        InputStream inputStream9;
        ConnectException connectException;
        InputStream inputStream10;
        Throwable th5;
        InputStream inputStream11;
        C3944ff c3944ff;
        InputStream inputStream12;
        byte[] entityBytes;
        AbstractC4020ia abstractC4020ia2;
        boolean z;
        int responseCode;
        DataOutputStream dataOutputStream2;
        int i;
        try {
            if (aVar == null) {
                return;
            }
            try {
                m5026d(abstractC4020ia);
                this.f7287m = m5005a(this.f7287m, abstractC4020ia.getParams());
                entityBytes = abstractC4020ia.getEntityBytes();
            } catch (C3944ff e2) {
                dataOutputStream = null;
                c3944ff = e2;
                inputStream12 = null;
                httpURLConnection2 = null;
            } catch (InterruptedIOException e3) {
                dataOutputStream = null;
                th5 = e3;
                inputStream11 = null;
                httpURLConnection2 = null;
            } catch (ConnectException e4) {
                dataOutputStream = null;
                connectException = e4;
                inputStream10 = null;
                httpURLConnection2 = null;
            } catch (MalformedURLException e5) {
                dataOutputStream = null;
                th4 = e5;
                inputStream9 = null;
                httpURLConnection2 = null;
            } catch (SocketException e6) {
                dataOutputStream = null;
                socketException = e6;
                inputStream8 = null;
                httpURLConnection2 = null;
            } catch (SocketTimeoutException e7) {
                dataOutputStream = null;
                socketTimeoutException = e7;
                inputStream7 = null;
                httpURLConnection2 = null;
            } catch (UnknownHostException e8) {
                dataOutputStream = null;
                th3 = e8;
                inputStream6 = null;
                httpURLConnection2 = null;
            } catch (SSLException e9) {
                dataOutputStream = null;
                sSLException = e9;
                inputStream5 = null;
                httpURLConnection2 = null;
            } catch (ConnectTimeoutException e10) {
                dataOutputStream = null;
                connectTimeoutException = e10;
                inputStream4 = null;
                httpURLConnection2 = null;
            } catch (IOException e11) {
                dataOutputStream = null;
                th2 = e11;
                inputStream3 = null;
                httpURLConnection2 = null;
            } catch (Throwable th6) {
                dataOutputStream = null;
                th = th6;
                inputStream2 = null;
                httpURLConnection2 = null;
            }
            if (entityBytes != null) {
                try {
                    if (entityBytes.length > 0) {
                        abstractC4020ia2 = abstractC4020ia;
                        z = true;
                    }
                    httpURLConnection2 = m5013a(abstractC4020ia2, z, false).f7305a;
                    httpURLConnection2.setRequestProperty("RANGE", "bytes=" + this.f7282f + "-");
                    this.f7294u.f7326b = SystemClock.elapsedRealtime();
                    httpURLConnection2.connect();
                    this.f7294u.m5035a();
                    if (z) {
                        dataOutputStream = null;
                    } else {
                        try {
                            this.f7294u.f7326b = SystemClock.elapsedRealtime();
                            OutputStream outputStream2 = httpURLConnection2.getOutputStream();
                            dataOutputStream = new DataOutputStream(outputStream2);
                            try {
                                dataOutputStream.write(entityBytes);
                                dataOutputStream.close();
                                outputStream2.close();
                                this.f7294u.m5040b();
                            } catch (C3944ff e12) {
                                c3944ff = e12;
                                inputStream12 = null;
                            } catch (SocketTimeoutException e13) {
                                socketTimeoutException = e13;
                                inputStream7 = null;
                                this.f7294u.m5041b(m5002a(socketTimeoutException));
                                this.f7294u.m5036a(2);
                                aVar.onException(socketTimeoutException);
                                if (inputStream7 != null) {
                                }
                                if (httpURLConnection2 != null) {
                                }
                                if (dataOutputStream != null) {
                                }
                                this.f7294u.m5043d();
                                return;
                            } catch (InterruptedIOException e14) {
                                th5 = e14;
                                inputStream11 = null;
                                this.f7294u.m5041b(7101);
                                this.f7294u.m5036a(7);
                                aVar.onException(th5);
                                if (inputStream11 != null) {
                                }
                                if (httpURLConnection2 != null) {
                                }
                                if (dataOutputStream != null) {
                                }
                                this.f7294u.m5043d();
                                return;
                            } catch (ConnectException e15) {
                                connectException = e15;
                                inputStream10 = null;
                                this.f7294u.m5041b(m5002a(connectException));
                                this.f7294u.m5036a(6);
                                aVar.onException(connectException);
                                if (inputStream10 != null) {
                                }
                                if (httpURLConnection2 != null) {
                                }
                                if (dataOutputStream != null) {
                                }
                                this.f7294u.m5043d();
                                return;
                            } catch (MalformedURLException e16) {
                                th4 = e16;
                                inputStream9 = null;
                                this.f7294u.m5036a(8);
                                aVar.onException(th4);
                                if (inputStream9 != null) {
                                }
                                if (httpURLConnection2 != null) {
                                }
                                if (dataOutputStream != null) {
                                }
                                this.f7294u.m5043d();
                                return;
                            } catch (SocketException e17) {
                                socketException = e17;
                                inputStream8 = null;
                                this.f7294u.m5041b(m5002a(socketException));
                                this.f7294u.m5036a(6);
                                aVar.onException(socketException);
                                if (inputStream8 != null) {
                                }
                                if (httpURLConnection2 != null) {
                                }
                                if (dataOutputStream != null) {
                                }
                                this.f7294u.m5043d();
                                return;
                            } catch (UnknownHostException e18) {
                                th3 = e18;
                                inputStream6 = null;
                                this.f7294u.m5036a(5);
                                aVar.onException(th3);
                                if (inputStream6 != null) {
                                }
                                if (httpURLConnection2 != null) {
                                }
                                if (dataOutputStream != null) {
                                }
                                this.f7294u.m5043d();
                                return;
                            } catch (SSLException e19) {
                                sSLException = e19;
                                inputStream5 = null;
                                sSLException.printStackTrace();
                                this.f7294u.m5041b(m5002a(sSLException));
                                this.f7294u.m5036a(4);
                                aVar.onException(sSLException);
                                if (inputStream5 != null) {
                                }
                                if (httpURLConnection2 != null) {
                                }
                                if (dataOutputStream != null) {
                                }
                                this.f7294u.m5043d();
                                return;
                            } catch (ConnectTimeoutException e20) {
                                connectTimeoutException = e20;
                                inputStream4 = null;
                                connectTimeoutException.printStackTrace();
                                this.f7294u.m5041b(m5002a(connectTimeoutException));
                                this.f7294u.m5036a(2);
                                aVar.onException(connectTimeoutException);
                                if (inputStream4 != null) {
                                }
                                if (httpURLConnection2 != null) {
                                }
                                if (dataOutputStream != null) {
                                }
                                this.f7294u.m5043d();
                                return;
                            } catch (IOException e21) {
                                th2 = e21;
                                inputStream3 = null;
                                this.f7294u.m5036a(7);
                                aVar.onException(th2);
                                if (inputStream3 != null) {
                                }
                                if (httpURLConnection2 != null) {
                                }
                                if (dataOutputStream != null) {
                                }
                                this.f7294u.m5043d();
                                return;
                            } catch (Throwable th7) {
                                th = th7;
                                inputStream2 = null;
                                this.f7294u.m5036a(9);
                                aVar.onException(th);
                                if (inputStream2 != null) {
                                }
                                if (httpURLConnection2 != null) {
                                }
                                if (dataOutputStream != null) {
                                }
                                this.f7294u.m5043d();
                                return;
                            }
                        } catch (C3944ff e22) {
                            c3944ff = e22;
                            dataOutputStream = null;
                            inputStream12 = null;
                        } catch (InterruptedIOException e23) {
                            th5 = e23;
                            dataOutputStream = null;
                            inputStream11 = null;
                            this.f7294u.m5041b(7101);
                            this.f7294u.m5036a(7);
                            aVar.onException(th5);
                            if (inputStream11 != null) {
                            }
                            if (httpURLConnection2 != null) {
                            }
                            if (dataOutputStream != null) {
                            }
                            this.f7294u.m5043d();
                            return;
                        } catch (ConnectException e24) {
                            connectException = e24;
                            dataOutputStream = null;
                            inputStream10 = null;
                            this.f7294u.m5041b(m5002a(connectException));
                            this.f7294u.m5036a(6);
                            aVar.onException(connectException);
                            if (inputStream10 != null) {
                            }
                            if (httpURLConnection2 != null) {
                            }
                            if (dataOutputStream != null) {
                            }
                            this.f7294u.m5043d();
                            return;
                        } catch (MalformedURLException e25) {
                            th4 = e25;
                            dataOutputStream = null;
                            inputStream9 = null;
                            this.f7294u.m5036a(8);
                            aVar.onException(th4);
                            if (inputStream9 != null) {
                            }
                            if (httpURLConnection2 != null) {
                            }
                            if (dataOutputStream != null) {
                            }
                            this.f7294u.m5043d();
                            return;
                        } catch (SocketException e26) {
                            socketException = e26;
                            dataOutputStream = null;
                            inputStream8 = null;
                            this.f7294u.m5041b(m5002a(socketException));
                            this.f7294u.m5036a(6);
                            aVar.onException(socketException);
                            if (inputStream8 != null) {
                            }
                            if (httpURLConnection2 != null) {
                            }
                            if (dataOutputStream != null) {
                            }
                            this.f7294u.m5043d();
                            return;
                        } catch (SocketTimeoutException e27) {
                            socketTimeoutException = e27;
                            dataOutputStream = null;
                            inputStream7 = null;
                            this.f7294u.m5041b(m5002a(socketTimeoutException));
                            this.f7294u.m5036a(2);
                            aVar.onException(socketTimeoutException);
                            if (inputStream7 != null) {
                            }
                            if (httpURLConnection2 != null) {
                            }
                            if (dataOutputStream != null) {
                            }
                            this.f7294u.m5043d();
                            return;
                        } catch (UnknownHostException e28) {
                            th3 = e28;
                            dataOutputStream = null;
                            inputStream6 = null;
                            this.f7294u.m5036a(5);
                            aVar.onException(th3);
                            if (inputStream6 != null) {
                            }
                            if (httpURLConnection2 != null) {
                            }
                            if (dataOutputStream != null) {
                            }
                            this.f7294u.m5043d();
                            return;
                        } catch (SSLException e29) {
                            sSLException = e29;
                            dataOutputStream = null;
                            inputStream5 = null;
                            sSLException.printStackTrace();
                            this.f7294u.m5041b(m5002a(sSLException));
                            this.f7294u.m5036a(4);
                            aVar.onException(sSLException);
                            if (inputStream5 != null) {
                            }
                            if (httpURLConnection2 != null) {
                            }
                            if (dataOutputStream != null) {
                            }
                            this.f7294u.m5043d();
                            return;
                        } catch (ConnectTimeoutException e30) {
                            connectTimeoutException = e30;
                            dataOutputStream = null;
                            inputStream4 = null;
                            connectTimeoutException.printStackTrace();
                            this.f7294u.m5041b(m5002a(connectTimeoutException));
                            this.f7294u.m5036a(2);
                            aVar.onException(connectTimeoutException);
                            if (inputStream4 != null) {
                            }
                            if (httpURLConnection2 != null) {
                            }
                            if (dataOutputStream != null) {
                            }
                            this.f7294u.m5043d();
                            return;
                        } catch (IOException e31) {
                            th2 = e31;
                            dataOutputStream = null;
                            inputStream3 = null;
                            this.f7294u.m5036a(7);
                            aVar.onException(th2);
                            if (inputStream3 != null) {
                            }
                            if (httpURLConnection2 != null) {
                            }
                            if (dataOutputStream != null) {
                            }
                            this.f7294u.m5043d();
                            return;
                        } catch (Throwable th8) {
                            th = th8;
                            dataOutputStream = null;
                            inputStream2 = null;
                            this.f7294u.m5036a(9);
                            aVar.onException(th);
                            if (inputStream2 != null) {
                            }
                            if (httpURLConnection2 != null) {
                            }
                            if (dataOutputStream != null) {
                            }
                            this.f7294u.m5043d();
                            return;
                        }
                    }
                    String strM5006a = m5006a(httpURLConnection2);
                    responseCode = httpURLConnection2.getResponseCode();
                    if (!(responseCode == 200) || !(responseCode != 206)) {
                        this.f7294u.m5041b(responseCode);
                        this.f7294u.m5036a(10);
                        aVar.onException(new C3944ff("网络异常原因：" + httpURLConnection2.getResponseMessage() + " 网络异常状态码：" + responseCode, strM5006a, this.f7283g));
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Throwable th9) {
                            C3984gs.m4765a(th9, "ht", "mdr");
                        }
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                            } catch (Throwable th10) {
                                C3984gs.m4765a(th10, "ht", "mdr");
                            }
                        }
                        this.f7294u.m5043d();
                        return;
                    }
                    this.f7294u.f7326b = SystemClock.elapsedRealtime();
                    InputStream inputStream13 = httpURLConnection2.getInputStream();
                    try {
                        byte[] bArr = new byte[1024];
                        int i2 = 0;
                        while (!Thread.interrupted() && !this.f7280d && (i = inputStream13.read(bArr, 0, 1024)) > 0) {
                            long j = this.f7281e;
                            if (j != -1) {
                                dataOutputStream2 = dataOutputStream;
                                try {
                                    if (this.f7282f >= j) {
                                        break;
                                    }
                                } catch (C3944ff e32) {
                                    e = e32;
                                    inputStream12 = inputStream13;
                                    dataOutputStream = dataOutputStream2;
                                    c3944ff = e;
                                    this.f7294u.m5036a(c3944ff.m4280g());
                                    aVar.onException(c3944ff);
                                    if (inputStream12 != null) {
                                    }
                                    if (httpURLConnection2 != null) {
                                    }
                                    if (dataOutputStream != null) {
                                    }
                                    this.f7294u.m5043d();
                                } catch (SocketTimeoutException e33) {
                                    e = e33;
                                    inputStream7 = inputStream13;
                                    dataOutputStream = dataOutputStream2;
                                    socketTimeoutException = e;
                                    this.f7294u.m5041b(m5002a(socketTimeoutException));
                                    this.f7294u.m5036a(2);
                                    aVar.onException(socketTimeoutException);
                                    if (inputStream7 != null) {
                                        try {
                                            inputStream7.close();
                                        } catch (IOException e34) {
                                            C3984gs.m4765a(e34, "ht", "mdr");
                                        } catch (Throwable th11) {
                                            C3984gs.m4765a(th11, "ht", "mdr");
                                        }
                                    }
                                    if (httpURLConnection2 != null) {
                                        try {
                                            httpURLConnection2.disconnect();
                                        } catch (Throwable th12) {
                                            C3984gs.m4765a(th12, "ht", "mdr");
                                        }
                                    }
                                    if (dataOutputStream != null) {
                                        try {
                                            dataOutputStream.close();
                                        } catch (Throwable th13) {
                                            C3984gs.m4765a(th13, "ht", "mdr");
                                        }
                                    }
                                    this.f7294u.m5043d();
                                    return;
                                } catch (InterruptedIOException e35) {
                                    e = e35;
                                    inputStream11 = inputStream13;
                                    dataOutputStream = dataOutputStream2;
                                    th5 = e;
                                    this.f7294u.m5041b(7101);
                                    this.f7294u.m5036a(7);
                                    aVar.onException(th5);
                                    if (inputStream11 != null) {
                                        try {
                                            inputStream11.close();
                                        } catch (IOException e36) {
                                            C3984gs.m4765a(e36, "ht", "mdr");
                                        } catch (Throwable th14) {
                                            C3984gs.m4765a(th14, "ht", "mdr");
                                        }
                                    }
                                    if (httpURLConnection2 != null) {
                                        try {
                                            httpURLConnection2.disconnect();
                                        } catch (Throwable th15) {
                                            C3984gs.m4765a(th15, "ht", "mdr");
                                        }
                                    }
                                    if (dataOutputStream != null) {
                                        try {
                                            dataOutputStream.close();
                                        } catch (Throwable th16) {
                                            C3984gs.m4765a(th16, "ht", "mdr");
                                        }
                                    }
                                    this.f7294u.m5043d();
                                    return;
                                } catch (ConnectException e37) {
                                    e = e37;
                                    inputStream10 = inputStream13;
                                    dataOutputStream = dataOutputStream2;
                                    connectException = e;
                                    this.f7294u.m5041b(m5002a(connectException));
                                    this.f7294u.m5036a(6);
                                    aVar.onException(connectException);
                                    if (inputStream10 != null) {
                                        try {
                                            inputStream10.close();
                                        } catch (IOException e38) {
                                            C3984gs.m4765a(e38, "ht", "mdr");
                                        } catch (Throwable th17) {
                                            C3984gs.m4765a(th17, "ht", "mdr");
                                        }
                                    }
                                    if (httpURLConnection2 != null) {
                                        try {
                                            httpURLConnection2.disconnect();
                                        } catch (Throwable th18) {
                                            C3984gs.m4765a(th18, "ht", "mdr");
                                        }
                                    }
                                    if (dataOutputStream != null) {
                                        try {
                                            dataOutputStream.close();
                                        } catch (Throwable th19) {
                                            C3984gs.m4765a(th19, "ht", "mdr");
                                        }
                                    }
                                    this.f7294u.m5043d();
                                    return;
                                } catch (MalformedURLException e39) {
                                    e = e39;
                                    inputStream9 = inputStream13;
                                    dataOutputStream = dataOutputStream2;
                                    th4 = e;
                                    this.f7294u.m5036a(8);
                                    aVar.onException(th4);
                                    if (inputStream9 != null) {
                                        try {
                                            inputStream9.close();
                                        } catch (IOException e40) {
                                            C3984gs.m4765a(e40, "ht", "mdr");
                                        } catch (Throwable th20) {
                                            C3984gs.m4765a(th20, "ht", "mdr");
                                        }
                                    }
                                    if (httpURLConnection2 != null) {
                                        try {
                                            httpURLConnection2.disconnect();
                                        } catch (Throwable th21) {
                                            C3984gs.m4765a(th21, "ht", "mdr");
                                        }
                                    }
                                    if (dataOutputStream != null) {
                                        try {
                                            dataOutputStream.close();
                                        } catch (Throwable th22) {
                                            C3984gs.m4765a(th22, "ht", "mdr");
                                        }
                                    }
                                    this.f7294u.m5043d();
                                    return;
                                } catch (SocketException e41) {
                                    e = e41;
                                    inputStream8 = inputStream13;
                                    dataOutputStream = dataOutputStream2;
                                    socketException = e;
                                    this.f7294u.m5041b(m5002a(socketException));
                                    this.f7294u.m5036a(6);
                                    aVar.onException(socketException);
                                    if (inputStream8 != null) {
                                        try {
                                            inputStream8.close();
                                        } catch (IOException e42) {
                                            C3984gs.m4765a(e42, "ht", "mdr");
                                        } catch (Throwable th23) {
                                            C3984gs.m4765a(th23, "ht", "mdr");
                                        }
                                    }
                                    if (httpURLConnection2 != null) {
                                        try {
                                            httpURLConnection2.disconnect();
                                        } catch (Throwable th24) {
                                            C3984gs.m4765a(th24, "ht", "mdr");
                                        }
                                    }
                                    if (dataOutputStream != null) {
                                        try {
                                            dataOutputStream.close();
                                        } catch (Throwable th25) {
                                            C3984gs.m4765a(th25, "ht", "mdr");
                                        }
                                    }
                                    this.f7294u.m5043d();
                                    return;
                                } catch (UnknownHostException e43) {
                                    e = e43;
                                    inputStream6 = inputStream13;
                                    dataOutputStream = dataOutputStream2;
                                    th3 = e;
                                    this.f7294u.m5036a(5);
                                    aVar.onException(th3);
                                    if (inputStream6 != null) {
                                        try {
                                            inputStream6.close();
                                        } catch (IOException e44) {
                                            C3984gs.m4765a(e44, "ht", "mdr");
                                        } catch (Throwable th26) {
                                            C3984gs.m4765a(th26, "ht", "mdr");
                                        }
                                    }
                                    if (httpURLConnection2 != null) {
                                        try {
                                            httpURLConnection2.disconnect();
                                        } catch (Throwable th27) {
                                            C3984gs.m4765a(th27, "ht", "mdr");
                                        }
                                    }
                                    if (dataOutputStream != null) {
                                        try {
                                            dataOutputStream.close();
                                        } catch (Throwable th28) {
                                            C3984gs.m4765a(th28, "ht", "mdr");
                                        }
                                    }
                                    this.f7294u.m5043d();
                                    return;
                                } catch (SSLException e45) {
                                    e = e45;
                                    inputStream5 = inputStream13;
                                    dataOutputStream = dataOutputStream2;
                                    sSLException = e;
                                    sSLException.printStackTrace();
                                    this.f7294u.m5041b(m5002a(sSLException));
                                    this.f7294u.m5036a(4);
                                    aVar.onException(sSLException);
                                    if (inputStream5 != null) {
                                        try {
                                            inputStream5.close();
                                        } catch (IOException e46) {
                                            C3984gs.m4765a(e46, "ht", "mdr");
                                        } catch (Throwable th29) {
                                            C3984gs.m4765a(th29, "ht", "mdr");
                                        }
                                    }
                                    if (httpURLConnection2 != null) {
                                        try {
                                            httpURLConnection2.disconnect();
                                        } catch (Throwable th30) {
                                            C3984gs.m4765a(th30, "ht", "mdr");
                                        }
                                    }
                                    if (dataOutputStream != null) {
                                        try {
                                            dataOutputStream.close();
                                        } catch (Throwable th31) {
                                            C3984gs.m4765a(th31, "ht", "mdr");
                                        }
                                    }
                                    this.f7294u.m5043d();
                                    return;
                                } catch (ConnectTimeoutException e47) {
                                    e = e47;
                                    inputStream4 = inputStream13;
                                    dataOutputStream = dataOutputStream2;
                                    connectTimeoutException = e;
                                    connectTimeoutException.printStackTrace();
                                    this.f7294u.m5041b(m5002a(connectTimeoutException));
                                    this.f7294u.m5036a(2);
                                    aVar.onException(connectTimeoutException);
                                    if (inputStream4 != null) {
                                        try {
                                            inputStream4.close();
                                        } catch (IOException e48) {
                                            C3984gs.m4765a(e48, "ht", "mdr");
                                        } catch (Throwable th32) {
                                            C3984gs.m4765a(th32, "ht", "mdr");
                                        }
                                    }
                                    if (httpURLConnection2 != null) {
                                        try {
                                            httpURLConnection2.disconnect();
                                        } catch (Throwable th33) {
                                            C3984gs.m4765a(th33, "ht", "mdr");
                                        }
                                    }
                                    if (dataOutputStream != null) {
                                        try {
                                            dataOutputStream.close();
                                        } catch (Throwable th34) {
                                            C3984gs.m4765a(th34, "ht", "mdr");
                                        }
                                    }
                                    this.f7294u.m5043d();
                                    return;
                                } catch (IOException e49) {
                                    e = e49;
                                    inputStream3 = inputStream13;
                                    dataOutputStream = dataOutputStream2;
                                    th2 = e;
                                    this.f7294u.m5036a(7);
                                    aVar.onException(th2);
                                    if (inputStream3 != null) {
                                        try {
                                            inputStream3.close();
                                        } catch (IOException e50) {
                                            C3984gs.m4765a(e50, "ht", "mdr");
                                        } catch (Throwable th35) {
                                            C3984gs.m4765a(th35, "ht", "mdr");
                                        }
                                    }
                                    if (httpURLConnection2 != null) {
                                        try {
                                            httpURLConnection2.disconnect();
                                        } catch (Throwable th36) {
                                            C3984gs.m4765a(th36, "ht", "mdr");
                                        }
                                    }
                                    if (dataOutputStream != null) {
                                        try {
                                            dataOutputStream.close();
                                        } catch (Throwable th37) {
                                            C3984gs.m4765a(th37, "ht", "mdr");
                                        }
                                    }
                                    this.f7294u.m5043d();
                                    return;
                                } catch (Throwable th38) {
                                    th = th38;
                                    inputStream2 = inputStream13;
                                    dataOutputStream = dataOutputStream2;
                                    th = th;
                                    this.f7294u.m5036a(9);
                                    aVar.onException(th);
                                    if (inputStream2 != null) {
                                        try {
                                            inputStream2.close();
                                        } catch (IOException e51) {
                                            C3984gs.m4765a(e51, "ht", "mdr");
                                        } catch (Throwable th39) {
                                            C3984gs.m4765a(th39, "ht", "mdr");
                                        }
                                    }
                                    if (httpURLConnection2 != null) {
                                        try {
                                            httpURLConnection2.disconnect();
                                        } catch (Throwable th40) {
                                            C3984gs.m4765a(th40, "ht", "mdr");
                                        }
                                    }
                                    if (dataOutputStream != null) {
                                        try {
                                            dataOutputStream.close();
                                        } catch (Throwable th41) {
                                            C3984gs.m4765a(th41, "ht", "mdr");
                                        }
                                    }
                                    this.f7294u.m5043d();
                                    return;
                                }
                            } else {
                                dataOutputStream2 = dataOutputStream;
                            }
                            if (i == 1024) {
                                aVar.onDownload(bArr, this.f7282f);
                            } else {
                                byte[] bArr2 = new byte[i];
                                System.arraycopy(bArr, 0, bArr2, 0, i);
                                aVar.onDownload(bArr2, this.f7282f);
                            }
                            this.f7282f += (long) i;
                            i2 += i;
                            dataOutputStream = dataOutputStream2;
                        }
                        dataOutputStream2 = dataOutputStream;
                        this.f7294u.m5037a(i2);
                        this.f7294u.m5042c();
                        if (this.f7280d) {
                            aVar.onStop();
                        } else {
                            aVar.onFinish();
                        }
                        this.f7294u.m5039a((C4021ib) null);
                        if (inputStream13 != null) {
                            try {
                                inputStream13.close();
                            } catch (IOException e52) {
                                C3984gs.m4765a(e52, "ht", "mdr");
                            } catch (Throwable th42) {
                                C3984gs.m4765a(th42, "ht", "mdr");
                            }
                        }
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Throwable th43) {
                            C3984gs.m4765a(th43, "ht", "mdr");
                        }
                        if (dataOutputStream2 != null) {
                            try {
                                dataOutputStream2.close();
                            } catch (Throwable th44) {
                                C3984gs.m4765a(th44, "ht", "mdr");
                            }
                        }
                        this.f7294u.m5043d();
                        return;
                    } catch (C3944ff e53) {
                        e = e53;
                        inputStream12 = inputStream13;
                    } catch (InterruptedIOException e54) {
                        e = e54;
                        inputStream11 = inputStream13;
                    } catch (ConnectException e55) {
                        e = e55;
                        inputStream10 = inputStream13;
                    } catch (MalformedURLException e56) {
                        e = e56;
                        inputStream9 = inputStream13;
                    } catch (SocketException e57) {
                        e = e57;
                        inputStream8 = inputStream13;
                    } catch (SocketTimeoutException e58) {
                        e = e58;
                        inputStream7 = inputStream13;
                    } catch (UnknownHostException e59) {
                        e = e59;
                        inputStream6 = inputStream13;
                    } catch (SSLException e60) {
                        e = e60;
                        inputStream5 = inputStream13;
                    } catch (ConnectTimeoutException e61) {
                        e = e61;
                        inputStream4 = inputStream13;
                    } catch (IOException e62) {
                        e = e62;
                        inputStream3 = inputStream13;
                    } catch (Throwable th45) {
                        th = th45;
                        inputStream2 = inputStream13;
                    }
                } catch (C3944ff e63) {
                    c3944ff = e63;
                    dataOutputStream = null;
                    inputStream12 = null;
                    httpURLConnection2 = null;
                } catch (InterruptedIOException e64) {
                    th5 = e64;
                    dataOutputStream = null;
                    inputStream11 = null;
                    httpURLConnection2 = null;
                    this.f7294u.m5041b(7101);
                    this.f7294u.m5036a(7);
                    aVar.onException(th5);
                    if (inputStream11 != null) {
                    }
                    if (httpURLConnection2 != null) {
                    }
                    if (dataOutputStream != null) {
                    }
                    this.f7294u.m5043d();
                    return;
                } catch (ConnectException e65) {
                    connectException = e65;
                    dataOutputStream = null;
                    inputStream10 = null;
                    httpURLConnection2 = null;
                    this.f7294u.m5041b(m5002a(connectException));
                    this.f7294u.m5036a(6);
                    aVar.onException(connectException);
                    if (inputStream10 != null) {
                    }
                    if (httpURLConnection2 != null) {
                    }
                    if (dataOutputStream != null) {
                    }
                    this.f7294u.m5043d();
                    return;
                } catch (MalformedURLException e66) {
                    th4 = e66;
                    dataOutputStream = null;
                    inputStream9 = null;
                    httpURLConnection2 = null;
                    this.f7294u.m5036a(8);
                    aVar.onException(th4);
                    if (inputStream9 != null) {
                    }
                    if (httpURLConnection2 != null) {
                    }
                    if (dataOutputStream != null) {
                    }
                    this.f7294u.m5043d();
                    return;
                } catch (SocketException e67) {
                    socketException = e67;
                    dataOutputStream = null;
                    inputStream8 = null;
                    httpURLConnection2 = null;
                    this.f7294u.m5041b(m5002a(socketException));
                    this.f7294u.m5036a(6);
                    aVar.onException(socketException);
                    if (inputStream8 != null) {
                    }
                    if (httpURLConnection2 != null) {
                    }
                    if (dataOutputStream != null) {
                    }
                    this.f7294u.m5043d();
                    return;
                } catch (SocketTimeoutException e68) {
                    socketTimeoutException = e68;
                    dataOutputStream = null;
                    inputStream7 = null;
                    httpURLConnection2 = null;
                    this.f7294u.m5041b(m5002a(socketTimeoutException));
                    this.f7294u.m5036a(2);
                    aVar.onException(socketTimeoutException);
                    if (inputStream7 != null) {
                    }
                    if (httpURLConnection2 != null) {
                    }
                    if (dataOutputStream != null) {
                    }
                    this.f7294u.m5043d();
                    return;
                } catch (UnknownHostException e69) {
                    th3 = e69;
                    dataOutputStream = null;
                    inputStream6 = null;
                    httpURLConnection2 = null;
                    this.f7294u.m5036a(5);
                    aVar.onException(th3);
                    if (inputStream6 != null) {
                    }
                    if (httpURLConnection2 != null) {
                    }
                    if (dataOutputStream != null) {
                    }
                    this.f7294u.m5043d();
                    return;
                } catch (SSLException e70) {
                    sSLException = e70;
                    dataOutputStream = null;
                    inputStream5 = null;
                    httpURLConnection2 = null;
                    sSLException.printStackTrace();
                    this.f7294u.m5041b(m5002a(sSLException));
                    this.f7294u.m5036a(4);
                    aVar.onException(sSLException);
                    if (inputStream5 != null) {
                    }
                    if (httpURLConnection2 != null) {
                    }
                    if (dataOutputStream != null) {
                    }
                    this.f7294u.m5043d();
                    return;
                } catch (ConnectTimeoutException e71) {
                    connectTimeoutException = e71;
                    dataOutputStream = null;
                    inputStream4 = null;
                    httpURLConnection2 = null;
                    connectTimeoutException.printStackTrace();
                    this.f7294u.m5041b(m5002a(connectTimeoutException));
                    this.f7294u.m5036a(2);
                    aVar.onException(connectTimeoutException);
                    if (inputStream4 != null) {
                    }
                    if (httpURLConnection2 != null) {
                    }
                    if (dataOutputStream != null) {
                    }
                    this.f7294u.m5043d();
                    return;
                } catch (IOException e72) {
                    th2 = e72;
                    dataOutputStream = null;
                    inputStream3 = null;
                    httpURLConnection2 = null;
                    this.f7294u.m5036a(7);
                    aVar.onException(th2);
                    if (inputStream3 != null) {
                    }
                    if (httpURLConnection2 != null) {
                    }
                    if (dataOutputStream != null) {
                    }
                    this.f7294u.m5043d();
                    return;
                } catch (Throwable th46) {
                    th = th46;
                    dataOutputStream = null;
                    inputStream2 = null;
                    httpURLConnection2 = null;
                    this.f7294u.m5036a(9);
                    aVar.onException(th);
                    if (inputStream2 != null) {
                    }
                    if (httpURLConnection2 != null) {
                    }
                    if (dataOutputStream != null) {
                    }
                    this.f7294u.m5043d();
                    return;
                }
                this.f7294u.m5036a(c3944ff.m4280g());
                aVar.onException(c3944ff);
                if (inputStream12 != null) {
                    try {
                        inputStream12.close();
                    } catch (IOException e73) {
                        C3984gs.m4765a(e73, "ht", "mdr");
                    } catch (Throwable th47) {
                        C3984gs.m4765a(th47, "ht", "mdr");
                    }
                }
                if (httpURLConnection2 != null) {
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Throwable th48) {
                        C3984gs.m4765a(th48, "ht", "mdr");
                    }
                }
                if (dataOutputStream != null) {
                    try {
                        dataOutputStream.close();
                    } catch (Throwable th49) {
                        C3984gs.m4765a(th49, "ht", "mdr");
                    }
                }
                this.f7294u.m5043d();
            }
            abstractC4020ia2 = abstractC4020ia;
            z = false;
            httpURLConnection2 = m5013a(abstractC4020ia2, z, false).f7305a;
            httpURLConnection2.setRequestProperty("RANGE", "bytes=" + this.f7282f + "-");
            this.f7294u.f7326b = SystemClock.elapsedRealtime();
            httpURLConnection2.connect();
            this.f7294u.m5035a();
            if (z) {
            }
            String strM5006a2 = m5006a(httpURLConnection2);
            responseCode = httpURLConnection2.getResponseCode();
            if (!((responseCode == 200) & (responseCode != 206))) {
            }
            this.f7294u.m5036a(c3944ff.m4280g());
            aVar.onException(c3944ff);
            if (inputStream12 != null) {
            }
            if (httpURLConnection2 != null) {
            }
            if (dataOutputStream != null) {
            }
            this.f7294u.m5043d();
        } catch (Throwable th50) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e74) {
                    C3984gs.m4765a(e74, "ht", "mdr");
                } catch (Throwable th51) {
                    C3984gs.m4765a(th51, "ht", "mdr");
                }
            }
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th52) {
                    C3984gs.m4765a(th52, "ht", "mdr");
                }
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Throwable th53) {
                    C3984gs.m4765a(th53, "ht", "mdr");
                }
            }
            this.f7294u.m5043d();
            throw th50;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, String> m5015a(AbstractC4020ia abstractC4020ia) throws C3944ff {
        int i;
        HttpURLConnection httpURLConnection;
        String headerFieldKey;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                m5026d(abstractC4020ia);
                this.f7287m = m5005a(this.f7287m, abstractC4020ia.getParams());
                httpURLConnection = m5013a(abstractC4020ia, false, false).f7305a;
            } finally {
                if (0 != 0) {
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Throwable th) {
                        C3984gs.m4765a(th, "hth", "mgr");
                    }
                }
                this.f7294u.m5043d();
            }
        } catch (C3944ff e2) {
            e = e2;
        } catch (SocketTimeoutException e3) {
            e = e3;
        } catch (InterruptedIOException unused) {
        } catch (ConnectException e4) {
            e = e4;
        } catch (MalformedURLException unused2) {
        } catch (SocketException e5) {
            e = e5;
        } catch (UnknownHostException unused3) {
        } catch (SSLException e6) {
            e = e6;
        } catch (ConnectTimeoutException e7) {
            e = e7;
        } catch (IOException unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f7294u.f7326b = SystemClock.elapsedRealtime();
            httpURLConnection.connect();
            this.f7294u.m5035a();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode >= 400) {
                this.f7294u.m5041b(responseCode);
                this.f7294u.m5036a(10);
                C3944ff c3944ff = new C3944ff("http读取header失败");
                c3944ff.m4272a(responseCode);
                throw c3944ff;
            }
            HashMap map = new HashMap();
            for (i = 0; i < 50 && (headerFieldKey = httpURLConnection.getHeaderFieldKey(i)) != null; i++) {
                map.put(headerFieldKey.toLowerCase(), httpURLConnection.getHeaderField(headerFieldKey));
            }
            this.f7294u.m5039a((C4021ib) null);
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th3) {
                C3984gs.m4765a(th3, "hth", "mgr");
            }
            this.f7294u.m5043d();
            return map;
        } catch (C3944ff e8) {
            e = e8;
            this.f7294u.m5036a(e.m4280g());
            throw e;
        } catch (InterruptedIOException unused5) {
            this.f7294u.m5041b(7101);
            this.f7294u.m5036a(7);
            throw new C3944ff(AMapException.ERROR_UNKNOWN);
        } catch (ConnectException e9) {
            e = e9;
            this.f7294u.m5041b(m5002a(e));
            this.f7294u.m5036a(6);
            throw new C3944ff(AMapException.ERROR_CONNECTION);
        } catch (MalformedURLException unused6) {
            this.f7294u.m5036a(8);
            throw new C3944ff("url异常 - MalformedURLException");
        } catch (SocketException e10) {
            e = e10;
            this.f7294u.m5041b(m5002a(e));
            this.f7294u.m5036a(6);
            throw new C3944ff(AMapException.ERROR_SOCKET);
        } catch (SocketTimeoutException e11) {
            e = e11;
            this.f7294u.m5041b(m5002a(e));
            this.f7294u.m5036a(2);
            throw new C3944ff("socket 连接超时 - SocketTimeoutException");
        } catch (UnknownHostException unused7) {
            this.f7294u.m5036a(9);
            throw new C3944ff("未知主机 - UnKnowHostException");
        } catch (SSLException e12) {
            e = e12;
            e.printStackTrace();
            this.f7294u.m5041b(m5002a(e));
            this.f7294u.m5036a(4);
            throw new C3944ff("IO 操作异常 - IOException");
        } catch (ConnectTimeoutException e13) {
            e = e13;
            e.printStackTrace();
            this.f7294u.m5041b(m5002a(e));
            this.f7294u.m5036a(2);
            throw new C3944ff("IO 操作异常 - IOException");
        } catch (IOException unused8) {
            this.f7294u.m5036a(7);
            throw new C3944ff("IO 操作异常 - IOException");
        } catch (Throwable th4) {
            th = th4;
            this.f7294u.m5036a(9);
            th.printStackTrace();
            throw new C3944ff(AMapException.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4021ib m5022b(AbstractC4020ia abstractC4020ia) throws C3944ff {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    m5026d(abstractC4020ia);
                                    String strM5005a = m5005a(this.f7287m, abstractC4020ia.getParams());
                                    this.f7287m = strM5005a;
                                    C4021ib c4021ibM4998b = C4015hw.m4998b(strM5005a, this.f7285j);
                                    if (c4021ibM4998b == null) {
                                        b bVarM5013a = m5013a(abstractC4020ia, false, true);
                                        httpURLConnection = bVarM5013a.f7305a;
                                        this.f7294u.f7326b = SystemClock.elapsedRealtime();
                                        httpURLConnection.connect();
                                        this.f7294u.m5035a();
                                        C4021ib c4021ibM5014a = m5014a(bVarM5013a, abstractC4020ia.isIgnoreGZip());
                                        this.f7294u.m5039a(c4021ibM5014a);
                                        try {
                                            httpURLConnection.disconnect();
                                        } catch (Throwable th) {
                                            C3984gs.m4765a(th, "ht", "mgr");
                                        }
                                        this.f7294u.m5043d();
                                        return c4021ibM5014a;
                                    }
                                    this.f7294u.m5043d();
                                    return c4021ibM4998b;
                                } catch (Throwable th2) {
                                    th2.printStackTrace();
                                    this.f7294u.m5036a(9);
                                    throw new C3944ff(AMapException.ERROR_UNKNOWN);
                                }
                            } catch (SSLException e2) {
                                e2.printStackTrace();
                                this.f7294u.m5041b(m5002a(e2));
                                this.f7294u.m5036a(4);
                                throw new C3944ff("IO 操作异常 - IOException");
                            } catch (IOException unused) {
                                this.f7294u.m5036a(7);
                                throw new C3944ff("IO 操作异常 - IOException");
                            }
                        } catch (SocketTimeoutException e3) {
                            this.f7294u.m5041b(m5002a(e3));
                            this.f7294u.m5036a(2);
                            throw new C3944ff("socket 连接超时 - SocketTimeoutException");
                        } catch (ConnectTimeoutException e4) {
                            e4.printStackTrace();
                            this.f7294u.m5041b(m5002a(e4));
                            this.f7294u.m5036a(2);
                            throw new C3944ff("IO 操作异常 - IOException");
                        }
                    } catch (C3944ff e5) {
                        if (!e5.m4282i() && e5.m4280g() != 10) {
                            this.f7294u.m5036a(e5.m4279f());
                        }
                        throw e5;
                    } catch (InterruptedIOException unused2) {
                        this.f7294u.m5041b(7101);
                        this.f7294u.m5036a(7);
                        throw new C3944ff(AMapException.ERROR_UNKNOWN);
                    }
                } catch (ConnectException e6) {
                    this.f7294u.m5041b(m5002a(e6));
                    this.f7294u.m5036a(6);
                    throw new C3944ff(AMapException.ERROR_CONNECTION);
                } catch (SocketException e7) {
                    this.f7294u.m5041b(m5002a(e7));
                    this.f7294u.m5036a(6);
                    throw new C3944ff(AMapException.ERROR_SOCKET);
                }
            } catch (MalformedURLException unused3) {
                this.f7294u.m5036a(8);
                throw new C3944ff("url异常 - MalformedURLException");
            } catch (UnknownHostException unused4) {
                this.f7294u.m5036a(9);
                throw new C3944ff("未知主机 - UnKnowHostException");
            }
        } catch (Throwable th3) {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th4) {
                    C3984gs.m4765a(th4, "ht", "mgr");
                }
            }
            this.f7294u.m5043d();
            throw th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX INFO: renamed from: c */
    public final C4021ib m5025c(AbstractC4020ia abstractC4020ia) throws C3944ff {
        OutputStream outputStream;
        ?? r7 = 0;
        r7 = 0;
        try {
            try {
                m5026d(abstractC4020ia);
                C4021ib c4021ibM4998b = C4015hw.m4998b(this.f7287m, this.f7285j);
                if (c4021ibM4998b == null) {
                    b bVarM5013a = m5013a(abstractC4020ia, true, true);
                    HttpURLConnection httpURLConnection = bVarM5013a.f7305a;
                    try {
                        this.f7294u.f7326b = SystemClock.elapsedRealtime();
                        httpURLConnection.connect();
                        this.f7294u.m5035a();
                        byte[] entityBytes = abstractC4020ia.getEntityBytes();
                        if (entityBytes == null || entityBytes.length == 0) {
                            Map<String, String> params = abstractC4020ia.getParams();
                            HashMap<String, String> map = C4012ht.f7253e;
                            if (map != null) {
                                if (params != null) {
                                    params.putAll(map);
                                } else {
                                    params = map;
                                }
                            }
                            String strM5007a = m5007a(params);
                            if (!TextUtils.isEmpty(strM5007a)) {
                                entityBytes = C3957fs.m4537a(strM5007a);
                            }
                        }
                        if (entityBytes != null && entityBytes.length > 0) {
                            try {
                                this.f7294u.f7326b = SystemClock.elapsedRealtime();
                                outputStream = httpURLConnection.getOutputStream();
                                try {
                                    DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
                                    try {
                                        dataOutputStream.write(entityBytes);
                                        dataOutputStream.close();
                                        if (outputStream != null) {
                                            outputStream.close();
                                        }
                                        this.f7294u.m5040b();
                                    } catch (Throwable th) {
                                        th = th;
                                        r7 = dataOutputStream;
                                        if (r7 != 0) {
                                            r7.close();
                                        }
                                        if (outputStream != null) {
                                            outputStream.close();
                                        }
                                        this.f7294u.m5040b();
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
                        C4021ib c4021ibM5014a = m5014a(bVarM5013a, abstractC4020ia.isIgnoreGZip());
                        this.f7294u.m5039a(c4021ibM5014a);
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable th4) {
                            C3984gs.m4765a(th4, "ht", "mPt");
                        }
                        this.f7294u.m5043d();
                        return c4021ibM5014a;
                    } catch (C3944ff e2) {
                        e = e2;
                    } catch (InterruptedIOException unused) {
                        this.f7294u.m5041b(7101);
                        this.f7294u.m5036a(7);
                        throw new C3944ff(AMapException.ERROR_UNKNOWN);
                    } catch (ConnectException e3) {
                        e = e3;
                        e.printStackTrace();
                        this.f7294u.m5041b(m5002a(e));
                        this.f7294u.m5036a(6);
                        throw new C3944ff(AMapException.ERROR_CONNECTION);
                    } catch (MalformedURLException e4) {
                        e = e4;
                        e.printStackTrace();
                        this.f7294u.m5036a(8);
                        throw new C3944ff("url异常 - MalformedURLException");
                    } catch (SocketException e5) {
                        e = e5;
                        e.printStackTrace();
                        this.f7294u.m5041b(m5002a(e));
                        this.f7294u.m5036a(6);
                        throw new C3944ff(AMapException.ERROR_SOCKET);
                    } catch (SocketTimeoutException e6) {
                        e = e6;
                        e.printStackTrace();
                        this.f7294u.m5041b(m5002a(e));
                        this.f7294u.m5036a(2);
                        throw new C3944ff("socket 连接超时 - SocketTimeoutException");
                    } catch (UnknownHostException e7) {
                        e = e7;
                        e.printStackTrace();
                        this.f7294u.m5036a(5);
                        throw new C3944ff("未知主机 - UnKnowHostException");
                    } catch (SSLException e8) {
                        e = e8;
                        e.printStackTrace();
                        this.f7294u.m5041b(m5002a(e));
                        this.f7294u.m5036a(4);
                        throw new C3944ff("IO 操作异常 - IOException");
                    } catch (ConnectTimeoutException e9) {
                        e = e9;
                        e.printStackTrace();
                        this.f7294u.m5041b(m5002a(e));
                        this.f7294u.m5036a(2);
                        throw new C3944ff("IO 操作异常 - IOException");
                    } catch (IOException e10) {
                        e = e10;
                        e.printStackTrace();
                        this.f7294u.m5036a(7);
                        throw new C3944ff("IO 操作异常 - IOException");
                    } catch (Throwable th5) {
                        th = th5;
                        C3984gs.m4765a(th, "ht", "mPt");
                        this.f7294u.m5036a(9);
                        throw new C3944ff(AMapException.ERROR_UNKNOWN);
                    }
                } else {
                    this.f7294u.m5043d();
                    return c4021ibM4998b;
                }
            } catch (Throwable th6) {
                if (0 != 0) {
                    try {
                        r7.disconnect();
                    } catch (Throwable th7) {
                        C3984gs.m4765a(th7, "ht", "mPt");
                    }
                }
                this.f7294u.m5043d();
                throw th6;
            }
        } catch (C3944ff e11) {
            e = e11;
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
        } catch (InterruptedIOException unused2) {
        } catch (IOException e19) {
            e = e19;
        } catch (Throwable th8) {
            th = th8;
        }
        if (!e.m4282i() && e.m4280g() != 10) {
            this.f7294u.m5036a(e.m4280g());
        }
        C3984gs.m4765a(e, "ht", "mPt");
        throw e;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.hx$b */
    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public HttpURLConnection f7305a;

        /* JADX INFO: renamed from: b */
        public int f7306b = this.f7306b;

        /* JADX INFO: renamed from: b */
        public int f7306b = this.f7306b;

        public b(HttpURLConnection httpURLConnection) {
            this.f7305a = httpURLConnection;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C4017hy m5024c() {
        try {
            SoftReference<C4017hy> softReference = f7276t;
            if (softReference == null || softReference.get() == null) {
                f7276t = new SoftReference<>(new C4017hy(C3946fh.f6696c, this.f7278b));
            }
            C4017hy c4017hy = f7275k != null ? f7276t.get() : null;
            return c4017hy == null ? new C4017hy(C3946fh.f6696c, this.f7278b) : c4017hy;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "ht", "gsf");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013d A[Catch: all -> 0x01aa, TryCatch #1 {all -> 0x01aa, blocks: (B:41:0x00c8, B:44:0x00e0, B:46:0x00e3, B:48:0x00e7, B:50:0x00ed, B:54:0x00f6, B:57:0x0102, B:59:0x0105, B:61:0x010b, B:71:0x0137, B:73:0x013d, B:75:0x0147, B:77:0x0158, B:79:0x0180, B:81:0x01a1, B:82:0x01a4, B:62:0x0121, B:64:0x0125, B:66:0x0128, B:68:0x012e, B:69:0x0133), top: B:132:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0180 A[Catch: all -> 0x01aa, TryCatch #1 {all -> 0x01aa, blocks: (B:41:0x00c8, B:44:0x00e0, B:46:0x00e3, B:48:0x00e7, B:50:0x00ed, B:54:0x00f6, B:57:0x0102, B:59:0x0105, B:61:0x010b, B:71:0x0137, B:73:0x013d, B:75:0x0147, B:77:0x0158, B:79:0x0180, B:81:0x01a1, B:82:0x01a4, B:62:0x0121, B:64:0x0125, B:66:0x0128, B:68:0x012e, B:69:0x0133), top: B:132:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d5  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b m5013a(AbstractC4020ia abstractC4020ia, boolean z, boolean z2) throws C3944ff, IOException {
        String str;
        boolean z3;
        URL url;
        Proxy proxy;
        URLConnection uRLConnectionOpenConnection;
        HttpURLConnection httpURLConnection;
        C4017hy c4017hyM5024c;
        SoftReference<SSLContext> softReference;
        String str2;
        InetAddress[] allByName;
        String hostAddress;
        f fVar = this.f7294u;
        AbstractC4020ia.b degradeType = abstractC4020ia.getDegradeType();
        c cVar = fVar.f7327c;
        cVar.f7307a = C4016hx.this.f7283g;
        cVar.f7308b = degradeType;
        fVar.f7325a = SystemClock.elapsedRealtime();
        Map<String, String> requestHead = abstractC4020ia.getRequestHead();
        if (requestHead == null) {
            requestHead = new HashMap<>();
        }
        e eVarM5031a = this.f7284i.m5031a(this.f7288n);
        int i = C4012ht.f7249a;
        String string = this.f7287m;
        Uri uri = Uri.parse(string);
        String host = uri.getHost();
        if (i == 1) {
            str = C4012ht.f7250b;
        } else if (i != 2) {
            str = "";
        } else {
            HashMap<String, String> map = C4012ht.f7251c;
            if (map == null) {
                str = "";
            } else {
                str = map.get(host);
            }
            z3 = false;
            if (!TextUtils.isEmpty(str)) {
                abstractC4020ia.setHostToIP(false);
                string = uri.buildUpon().encodedAuthority(str).build().toString();
                if (z3) {
                    requestHead.put("targetHost", host);
                    this.f7293s = host;
                }
                if (z3 && this.f7277a) {
                    eVarM5031a.m5033a(str);
                }
            }
            this.f7287m = string;
            url = new URL(this.f7287m);
            this.f7294u.m5038a(abstractC4020ia, url);
            if (m5012b(url.getHost()) && abstractC4020ia.isHostToIP()) {
                AbstractC4020ia.b degradeType2 = abstractC4020ia.getDegradeType();
                str2 = this.f7294u.f7327c.f7311e;
                if (m5020a(str2) && ((degradeType2.m5068b() && C3946fh.f6700g) || (degradeType2.m5069c() && C3946fh.m4344h(str2)))) {
                    try {
                        this.f7294u.f7326b = SystemClock.elapsedRealtime();
                        allByName = InetAddress.getAllByName(this.f7294u.f7327c.f7311e);
                        if (allByName == null && allByName.length > 0 && allByName[0] != null) {
                            boolean z4 = C3946fh.m4317a() && C3946fh.m4332c();
                            "---canUseIpv6---".concat(String.valueOf(z4));
                            if (z4) {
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
                        f fVar2 = this.f7294u;
                        "---onDNSEnd---ip=".concat(String.valueOf(hostAddress));
                        fVar2.f7327c.f7309c = hostAddress.replace("[", "").replace("]", "");
                        fVar2.f7327c.f7313g = SystemClock.elapsedRealtime() - fVar2.f7326b;
                        if (!TextUtils.isEmpty(hostAddress)) {
                            Uri uri2 = Uri.parse(this.f7287m);
                            String host2 = uri2.getHost();
                            Uri uriBuild = uri2.buildUpon().encodedAuthority(hostAddress).build();
                            this.f7288n = host2;
                            requestHead.put("host", host2);
                            if (this.f7277a) {
                                eVarM5031a.m5034b(host2);
                            }
                            this.f7287m = uriBuild.toString();
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.f7277a) {
                this.f7287m = C3950fl.m4453a(this.f7287m);
            }
            Objects.toString(abstractC4020ia.getDegradeType());
            URL url2 = new URL(this.f7287m);
            proxy = this.f7279c;
            if (proxy == null) {
                uRLConnectionOpenConnection = url2.openConnection(proxy);
            } else {
                uRLConnectionOpenConnection = url2.openConnection();
            }
            if (this.f7277a) {
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            } else {
                try {
                    SoftReference<SSLContext> softReference2 = f7275k;
                    if (softReference2 == null || softReference2.get() == null) {
                        f7275k = new SoftReference<>(SSLContext.getInstance("TLS"));
                    }
                    softReference = f7275k;
                } catch (Throwable unused2) {
                }
                SSLContext sSLContext = softReference != null ? softReference.get() : null;
                if (sSLContext == null) {
                    try {
                        sSLContext = SSLContext.getInstance("TLS");
                    } catch (Throwable th) {
                        C3984gs.m4765a(th, "ht", "ne");
                    }
                }
                sSLContext.init(null, null, null);
                this.f7278b = sSLContext;
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                if (C3946fh.f.f6748a && (c4017hyM5024c = m5024c()) != null) {
                    httpsURLConnection.setSSLSocketFactory(c4017hyM5024c);
                    c4017hyM5024c.m5046a();
                } else {
                    httpsURLConnection.setSSLSocketFactory(this.f7278b.getSocketFactory());
                }
                httpsURLConnection.setHostnameVerifier(eVarM5031a);
                httpURLConnection = httpsURLConnection;
            }
            if (Build.VERSION.SDK != null) {
                httpURLConnection.setRequestProperty("Connection", "close");
            }
            int real_max_timeout = (int) (((long) abstractC4020ia.getReal_max_timeout()) - (this.f7294u.f7327c.f7313g / 1000));
            m5019a(requestHead, httpURLConnection, z2);
            httpURLConnection.setConnectTimeout(real_max_timeout);
            httpURLConnection.setReadTimeout(real_max_timeout);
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
        z3 = true;
        if (!TextUtils.isEmpty(str)) {
        }
        this.f7287m = string;
        url = new URL(this.f7287m);
        this.f7294u.m5038a(abstractC4020ia, url);
        if (m5012b(url.getHost())) {
            AbstractC4020ia.b degradeType22 = abstractC4020ia.getDegradeType();
            str2 = this.f7294u.f7327c.f7311e;
            if (m5020a(str2)) {
                this.f7294u.f7326b = SystemClock.elapsedRealtime();
                allByName = InetAddress.getAllByName(this.f7294u.f7327c.f7311e);
                if (allByName == null) {
                    hostAddress = "";
                    f fVar22 = this.f7294u;
                    "---onDNSEnd---ip=".concat(String.valueOf(hostAddress));
                    fVar22.f7327c.f7309c = hostAddress.replace("[", "").replace("]", "");
                    fVar22.f7327c.f7313g = SystemClock.elapsedRealtime() - fVar22.f7326b;
                    if (!TextUtils.isEmpty(hostAddress)) {
                    }
                }
            }
        }
        if (this.f7277a) {
        }
        Objects.toString(abstractC4020ia.getDegradeType());
        URL url22 = new URL(this.f7287m);
        proxy = this.f7279c;
        if (proxy == null) {
        }
        if (this.f7277a) {
        }
        if (Build.VERSION.SDK != null) {
        }
        int real_max_timeout2 = (int) (((long) abstractC4020ia.getReal_max_timeout()) - (this.f7294u.f7327c.f7313g / 1000));
        m5019a(requestHead, httpURLConnection, z2);
        httpURLConnection.setConnectTimeout(real_max_timeout2);
        httpURLConnection.setReadTimeout(real_max_timeout2);
        if (!z) {
        }
        return new b(httpURLConnection);
    }

    /* JADX INFO: renamed from: a */
    public static String m5006a(HttpURLConnection httpURLConnection) {
        List<String> list;
        if (httpURLConnection == null) {
            return "";
        }
        try {
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            if (headerFields != null && (list = headerFields.get("gsid")) != null && list.size() > 0) {
                return list.get(0);
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0196 A[Catch: all -> 0x0035, IOException -> 0x003c, SocketTimeoutException -> 0x0042, ConnectTimeoutException -> 0x0048, TRY_ENTER, TryCatch #19 {SocketTimeoutException -> 0x0042, ConnectTimeoutException -> 0x0048, IOException -> 0x003c, all -> 0x0035, blocks: (B:3:0x0009, B:5:0x001d, B:7:0x0027, B:9:0x002d, B:18:0x004e, B:51:0x00c0, B:112:0x0196, B:113:0x01e2), top: B:165:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0221 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x022c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0237 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0216 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb A[PHI: r4
  0x00bb: PHI (r4v10 java.lang.String) = (r4v0 java.lang.String), (r4v26 java.lang.String), (r4v26 java.lang.String) binds: [B:4:0x001b, B:151:0x00bb, B:20:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c0 A[Catch: all -> 0x0035, IOException -> 0x003c, SocketTimeoutException -> 0x0042, ConnectTimeoutException -> 0x0048, TRY_ENTER, TRY_LEAVE, TryCatch #19 {SocketTimeoutException -> 0x0042, ConnectTimeoutException -> 0x0048, IOException -> 0x003c, all -> 0x0035, blocks: (B:3:0x0009, B:5:0x001d, B:7:0x0027, B:9:0x002d, B:18:0x004e, B:51:0x00c0, B:112:0x0196, B:113:0x01e2), top: B:165:0x0009 }] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.InputStream] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4021ib m5014a(b bVar, boolean z) throws Throwable {
        Throwable th;
        ?? r6;
        InputStream inputStream;
        PushbackInputStream pushbackInputStream;
        Object obj;
        boolean zM5021a;
        InputStream inputStream2;
        InputStream inputStream3;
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
                C4015hw.m4985a();
                HttpURLConnection httpURLConnection = bVar.f7305a;
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                int responseCode = httpURLConnection.getResponseCode();
                if (headerFields == null) {
                    zM5021a = false;
                    if (responseCode == 200) {
                        C3944ff c3944ff = new C3944ff("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode + "  " + str + TextNode.PADDING_TEXT + this.f7283g, str, this.f7283g);
                        c3944ff.m4273a(httpURLConnection.getResponseMessage());
                        c3944ff.m4274a(headerFields);
                        this.f7294u.m5041b(responseCode);
                        this.f7294u.m5036a(10);
                        c3944ff.m4281h();
                        throw c3944ff;
                    }
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        this.f7294u.f7326b = SystemClock.elapsedRealtime();
                        inputStream = httpURLConnection.getInputStream();
                        try {
                            pushbackInputStream = new PushbackInputStream(inputStream, 2);
                            try {
                                byte[] bArr = new byte[2];
                                pushbackInputStream.read(bArr);
                                pushbackInputStream.unread(bArr);
                                gZIPInputStream = (bArr[0] == 31 && bArr[1] == -117 && !z) ? new GZIPInputStream(pushbackInputStream) : pushbackInputStream;
                                byte[] bArr2 = new byte[1024];
                                while (true) {
                                    int i = gZIPInputStream.read(bArr2);
                                    if (i == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream2.write(bArr2, 0, i);
                                }
                                this.f7294u.m5042c();
                                C3987gv.m4790c();
                                C4021ib c4021ib = new C4021ib();
                                c4021ib.f7381a = byteArrayOutputStream2.toByteArray();
                                c4021ib.f7382b = headerFields;
                                c4021ib.f7383c = this.f7283g;
                                c4021ib.f7384d = str;
                                c4021ib.f7385e = zM5021a;
                                C4015hw.m4992a(httpURLConnection.getURL(), c4021ib);
                                this.f7294u.m5037a(c4021ib.f7381a.length);
                                try {
                                    byteArrayOutputStream2.close();
                                } catch (Throwable th2) {
                                    C3984gs.m4765a(th2, "ht", "par");
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th3) {
                                        C3984gs.m4765a(th3, "ht", "par");
                                    }
                                }
                                try {
                                    pushbackInputStream.close();
                                } catch (Throwable th4) {
                                    C3984gs.m4765a(th4, "ht", "par");
                                }
                                try {
                                    gZIPInputStream.close();
                                } catch (Throwable th5) {
                                    C3984gs.m4765a(th5, "ht", "par");
                                }
                                return c4021ib;
                            } catch (SocketTimeoutException e2) {
                                e = e2;
                                throw e;
                            } catch (ConnectTimeoutException e3) {
                                e = e3;
                                throw e;
                            } catch (IOException e4) {
                                e = e4;
                                inputStream3 = gZIPInputStream;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                obj = inputStream3;
                                try {
                                    if (e instanceof InterruptedIOException) {
                                        C3944ff c3944ff2 = new C3944ff("IO 操作异常 - IOException", str, this.f7283g);
                                        if (!TextUtils.isEmpty(e.getMessage()) && e.getMessage().equals("thread interrupted")) {
                                            c3944ff2.m4283j();
                                            throw c3944ff2;
                                        }
                                        throw c3944ff2;
                                    }
                                    throw e;
                                } catch (Throwable th6) {
                                    th = th6;
                                    th = th;
                                    r6 = obj;
                                    if (byteArrayOutputStream != null) {
                                    }
                                    if (inputStream != null) {
                                    }
                                    if (pushbackInputStream != null) {
                                    }
                                    if (r6 == 0) {
                                    }
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                inputStream2 = gZIPInputStream;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                r6 = inputStream2;
                                if (byteArrayOutputStream != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (pushbackInputStream != null) {
                                }
                                if (r6 == 0) {
                                }
                            }
                        } catch (SocketTimeoutException e5) {
                            e = e5;
                        } catch (ConnectTimeoutException e6) {
                            e = e6;
                        } catch (IOException e7) {
                            e = e7;
                            inputStream3 = null;
                            pushbackInputStream = null;
                        } catch (Throwable th8) {
                            th = th8;
                            inputStream2 = null;
                            pushbackInputStream = null;
                        }
                    } catch (SocketTimeoutException e8) {
                        e = e8;
                    } catch (ConnectTimeoutException e9) {
                        e = e9;
                    } catch (IOException e10) {
                        e = e10;
                        inputStream3 = null;
                        inputStream = null;
                        pushbackInputStream = null;
                    } catch (Throwable th9) {
                        th = th9;
                        inputStream2 = null;
                        inputStream = null;
                        pushbackInputStream = null;
                    }
                } else {
                    List<String> list = headerFields.get("gsid");
                    if (list != null && list.size() > 0) {
                        str = list.get(0);
                    }
                    this.f7294u.f7327c.f7317k = m5009b(headerFields);
                    try {
                        if (!TextUtils.isEmpty(this.f7285j)) {
                            if (this.f7289o) {
                                if (headerFields.containsKey("sc")) {
                                    zM5021a = m5021a(headerFields, false);
                                    c2 = 1;
                                } else {
                                    C3946fh.m4338e(this.f7285j);
                                    zM5021a = false;
                                    c2 = 0;
                                }
                            } else {
                                zM5021a = m5021a(headerFields, true);
                                c2 = 2;
                            }
                            try {
                                if (zM5021a) {
                                    if (this.f7285j.equals("loc")) {
                                        String host = this.f7293s;
                                        if (TextUtils.isEmpty(host)) {
                                            host = httpURLConnection.getURL().getHost();
                                        }
                                        C3946fh.m4313a(this.f7285j, c2 == 2, host, host, this.f7288n);
                                    } else {
                                        C3946fh.m4327b(this.f7285j, c2 == 2);
                                    }
                                } else if (c2 == 1) {
                                    C4015hw.m4993a(false, this.f7285j);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                    if (responseCode == 200) {
                    }
                }
            } catch (Throwable th10) {
                th = th10;
                obj = "";
                th = th;
                r6 = obj;
                if (byteArrayOutputStream != null) {
                }
                if (inputStream != null) {
                }
                if (pushbackInputStream != null) {
                }
                if (r6 == 0) {
                }
            }
        } catch (SocketTimeoutException e11) {
            throw e11;
        } catch (ConnectTimeoutException e12) {
            throw e12;
        } catch (IOException e13) {
            e = e13;
            obj = null;
            inputStream = null;
            pushbackInputStream = null;
        } catch (Throwable th11) {
            th = th11;
            r6 = 0;
            inputStream = null;
            pushbackInputStream = null;
        }
        if (byteArrayOutputStream != null) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th12) {
                C3984gs.m4765a(th12, "ht", "par");
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Throwable th13) {
                C3984gs.m4765a(th13, "ht", "par");
            }
        }
        if (pushbackInputStream != null) {
            try {
                pushbackInputStream.close();
            } catch (Throwable th14) {
                C3984gs.m4765a(th14, "ht", "par");
            }
        }
        if (r6 == 0) {
            try {
                r6.close();
                throw th;
            } catch (Throwable th15) {
                C3984gs.m4765a(th15, "ht", "par");
                throw th;
            }
        }
        throw th;
    }

    /* JADX INFO: renamed from: b */
    public static String m5009b(Map<String, List<String>> map) {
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
    public final boolean m5021a(Map<String, List<String>> map, boolean z) {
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
            return C3946fh.m4318a(this.f7285j, C3946fh.m4296a(list));
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5019a(Map<String, String> map, HttpURLConnection httpURLConnection, boolean z) {
        c cVarM4341g;
        String strM4507b;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    httpURLConnection.addRequestProperty(str, map.get(str));
                }
            } catch (Throwable th) {
                C3984gs.m4765a(th, "ht", "adh");
                return;
            }
        }
        HashMap<String, String> map2 = C4012ht.f7252d;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                httpURLConnection.addRequestProperty(str2, C4012ht.f7252d.get(str2));
            }
        }
        String strM4446b = "";
        if (z && !this.f7287m.contains("/v3/iasdkauth") && !TextUtils.isEmpty(this.f7285j) && C3946fh.m4335d(this.f7285j)) {
            this.f7289o = true;
            C3946fh.g gVarM4339f = C3946fh.m4339f(this.f7285j);
            httpURLConnection.addRequestProperty("lct", String.valueOf(gVarM4339f.f6754a));
            httpURLConnection.addRequestProperty("lct-info", gVarM4339f.f6755b);
            httpURLConnection.addRequestProperty("aks", C3946fh.m4329c(C3946fh.m4301a(this.f7285j)));
            if (C3946fh.m4322b(this.f7285j) == null) {
                strM4507b = "";
            } else {
                strM4507b = C3946fh.m4322b(this.f7285j).m4507b();
            }
            httpURLConnection.addRequestProperty("lct-args", m5004a(strM4507b, this.f7285j));
        }
        httpURLConnection.addRequestProperty("csid", this.f7283g);
        if (m5020a(this.f7294u.f7327c.f7311e)) {
            f fVar = this.f7294u;
            if (!TextUtils.isEmpty(fVar.f7327c.f7309c)) {
                strM4446b = C3949fk.m4446b(C4008hp.m4905a(fVar.f7327c.f7309c.getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                String str3 = fVar.f7327c.f7309c;
            }
            if (!TextUtils.isEmpty(strM4446b)) {
                httpURLConnection.addRequestProperty("sip", strM4446b);
            }
            if (C3946fh.f6703j && (cVarM4341g = C3946fh.m4341g()) != null) {
                httpURLConnection.addRequestProperty("nls", cVarM4341g.m5030b());
                this.f7294u.f7329e = cVarM4341g;
            }
            a aVarM4340f = C3946fh.m4340f();
            if (aVarM4340f != null) {
                httpURLConnection.addRequestProperty("nlf", aVarM4340f.m5028b());
                this.f7294u.f7328d = aVarM4340f;
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.hx$e */
    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class e implements HostnameVerifier {

        /* JADX INFO: renamed from: a */
        public String f7323a;

        /* JADX INFO: renamed from: b */
        public String f7324b;

        public e() {
        }

        public /* synthetic */ e(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m5033a(String str) {
            String[] strArrSplit;
            if (!TextUtils.isEmpty(this.f7323a) && str.contains(SymbolExpUtil.SYMBOL_COLON) && (strArrSplit = str.split(SymbolExpUtil.SYMBOL_COLON)) != null && strArrSplit.length > 0) {
                this.f7323a = strArrSplit[0];
            } else {
                this.f7323a = str;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m5034b(String str) {
            this.f7324b = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m5032a() {
            return this.f7324b;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            if (!TextUtils.isEmpty(this.f7323a)) {
                return this.f7323a.equals(str);
            }
            if (!TextUtils.isEmpty(this.f7324b)) {
                return defaultHostnameVerifier.verify(this.f7324b, sSLSession);
            }
            return defaultHostnameVerifier.verify(str, sSLSession);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.hx$d */
    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class d {

        /* JADX INFO: renamed from: a */
        public Vector<e> f7321a;

        /* JADX INFO: renamed from: b */
        public volatile e f7322b;

        public d() {
            this.f7321a = new Vector<>();
            this.f7322b = new e((byte) 0);
        }

        public /* synthetic */ d(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final e m5031a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.f7322b;
            }
            byte b = 0;
            for (int i = 0; i < this.f7321a.size(); i++) {
                e eVar = this.f7321a.get(i);
                if (eVar != null && eVar.m5032a().equals(str)) {
                    return eVar;
                }
            }
            e eVar2 = new e(b);
            eVar2.m5034b(str);
            this.f7321a.add(eVar2);
            return eVar2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m5007a(Map<String, String> map) {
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
    public final boolean m5020a(String str) {
        if (this.f7286l) {
            return true;
        }
        return (!TextUtils.isEmpty(this.f7288n) && (this.f7288n.contains("rest") || this.f7288n.contains("apilocate"))) || m5012b(str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5012b(String str) {
        return str.contains("rest") || str.contains("apilocate");
    }

    /* JADX INFO: renamed from: a */
    public static int m5002a(Exception exc) {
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

    /* JADX INFO: renamed from: com.amap.api.col.3l.hx$f */
    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public class f {

        /* JADX INFO: renamed from: a */
        public long f7325a = 0;

        /* JADX INFO: renamed from: b */
        public long f7326b = 0;

        /* JADX INFO: renamed from: c */
        public c f7327c = new c();

        /* JADX INFO: renamed from: d */
        public a f7328d;

        /* JADX INFO: renamed from: e */
        public c f7329e;

        /* JADX INFO: renamed from: f */
        public String f7330f;

        /* JADX INFO: renamed from: g */
        public URL f7331g;

        public f() {
        }

        /* JADX INFO: renamed from: a */
        public final void m5038a(AbstractC4020ia abstractC4020ia, URL url) {
            this.f7331g = url;
            this.f7327c.f7310d = url.getPath();
            this.f7327c.f7311e = url.getHost();
            if (!TextUtils.isEmpty(C4016hx.this.f7288n) && abstractC4020ia.getDegradeType().m5068b()) {
                c cVar = this.f7327c;
                cVar.f7309c = cVar.f7311e.replace("[", "").replace("]", "");
                this.f7327c.f7311e = C4016hx.this.f7288n;
            }
            if (abstractC4020ia.getDegradeType().m5068b()) {
                abstractC4020ia.setNon_degrade_final_Host(this.f7327c.f7311e);
            }
            if (abstractC4020ia.getDegradeType().m5070d()) {
                this.f7330f = abstractC4020ia.getNon_degrade_final_Host();
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m5035a() {
            this.f7327c.f7314h = SystemClock.elapsedRealtime() - this.f7326b;
        }

        /* JADX INFO: renamed from: b */
        public final void m5040b() {
            this.f7327c.f7315i = SystemClock.elapsedRealtime() - this.f7326b;
        }

        /* JADX INFO: renamed from: c */
        public final void m5042c() {
            this.f7327c.f7316j = SystemClock.elapsedRealtime() - this.f7326b;
        }

        /* JADX INFO: renamed from: a */
        public final void m5039a(C4021ib c4021ib) {
            c cVarClone;
            try {
                this.f7327c.f7312f = SystemClock.elapsedRealtime() - this.f7325a;
                if (c4021ib != null) {
                    c4021ib.f7386f = this.f7327c.f7308b.m5069c();
                }
                if (this.f7327c.f7308b.m5068b()) {
                    c cVar = this.f7327c;
                    if (cVar.f7312f > 10000) {
                        C3946fh.m4316a(false, cVar.f7311e);
                    }
                }
                if (this.f7327c.f7308b.m5070d()) {
                    C3946fh.m4316a(false, this.f7330f);
                }
                boolean zM5020a = C4016hx.this.m5020a(this.f7327c.f7311e);
                if (zM5020a) {
                    C3946fh.m4331c(this.f7327c);
                    C3946fh.m4315a(true, this.f7328d);
                    c cVar2 = this.f7327c;
                    if (cVar2.f7312f > C3946fh.f6698e && (cVarClone = cVar2.clone()) != null) {
                        cVarClone.f7319m = 1;
                        C3946fh.m4326b(cVarClone);
                        cVarClone.toString();
                        C4016hx.m5010b();
                    }
                }
                C3946fh.m4314a(this.f7331g.toString(), this.f7327c.f7308b.m5069c(), false, zM5020a);
                this.f7327c.toString();
                C4016hx.m5010b();
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m5036a(int i) {
            "----errorcode-----".concat(String.valueOf(i));
            C4016hx.m5010b();
            try {
                this.f7327c.f7312f = SystemClock.elapsedRealtime() - this.f7325a;
                c cVar = this.f7327c;
                cVar.f7319m = i;
                if (cVar.f7308b.m5071e()) {
                    C3946fh.m4316a(false, this.f7327c.f7311e);
                }
                boolean zM5020a = C4016hx.this.m5020a(this.f7327c.f7311e);
                if (zM5020a) {
                    if (C4016hx.this.f7290p && !TextUtils.isEmpty(C4016hx.this.f7288n) && this.f7327c.f7308b.m5068b()) {
                        C3946fh.m4333d();
                    }
                    if (this.f7327c.f7308b.m5069c()) {
                        C3946fh.m4316a(this.f7327c.f7308b.m5069c(), this.f7327c.f7311e);
                    }
                    C3946fh.m4331c(this.f7329e);
                    C3946fh.m4315a(false, this.f7328d);
                    C3946fh.m4326b(this.f7327c);
                }
                C3946fh.m4314a(this.f7331g.toString(), this.f7327c.f7308b.m5069c(), true, zM5020a);
                this.f7327c.toString();
                C4016hx.m5010b();
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m5041b(int i) {
            this.f7327c.f7320n = i;
        }

        /* JADX INFO: renamed from: a */
        public final void m5037a(long j) {
            this.f7327c.f7318l = new DecimalFormat("0.00").format(j / 1024.0f);
        }

        /* JADX INFO: renamed from: d */
        public final void m5043d() {
            c cVarClone = this.f7327c.clone();
            if (this.f7327c.f7312f > C3946fh.f6698e) {
                cVarClone.f7319m = 1;
            }
            C3946fh.m4310a(cVarClone);
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.hx$c */
    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class c implements Cloneable {

        /* JADX INFO: renamed from: a */
        public String f7307a = "";

        /* JADX INFO: renamed from: b */
        public AbstractC4020ia.b f7308b = AbstractC4020ia.b.FIRST_NONDEGRADE;

        /* JADX INFO: renamed from: c */
        public String f7309c = "";

        /* JADX INFO: renamed from: d */
        public String f7310d = "";

        /* JADX INFO: renamed from: e */
        public String f7311e = "";

        /* JADX INFO: renamed from: f */
        public long f7312f = 0;

        /* JADX INFO: renamed from: g */
        public long f7313g = 0;

        /* JADX INFO: renamed from: h */
        public long f7314h = 0;

        /* JADX INFO: renamed from: i */
        public long f7315i = 0;

        /* JADX INFO: renamed from: j */
        public long f7316j = 0;

        /* JADX INFO: renamed from: k */
        public String f7317k = "-";

        /* JADX INFO: renamed from: l */
        public String f7318l = "-";

        /* JADX INFO: renamed from: m */
        public int f7319m = 0;

        /* JADX INFO: renamed from: n */
        public int f7320n = 0;

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c clone() {
            try {
                return (c) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public final String m5030b() {
            String str;
            String str2;
            if (TextUtils.isEmpty(this.f7309c)) {
                str = "-#";
            } else {
                str = this.f7309c + "#";
            }
            if (!TextUtils.isEmpty(this.f7310d)) {
                str2 = str + this.f7310d + "#";
            } else {
                str2 = str + "-#";
            }
            String strM4446b = C3949fk.m4446b(C4008hp.m4905a(((((str2 + this.f7308b.m5067a() + "#") + this.f7314h + "#") + this.f7316j + "#") + this.f7312f).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
            C4016hx.m5010b();
            return strM4446b;
        }

        public final String toString() {
            return "RequestInfo{csid='" + this.f7307a + DinamicTokenizer.TokenSQ + ", degradeType=" + this.f7308b + ", serverIp='" + this.f7309c + DinamicTokenizer.TokenSQ + ", path='" + this.f7310d + DinamicTokenizer.TokenSQ + ", hostname='" + this.f7311e + DinamicTokenizer.TokenSQ + ", totalTime=" + this.f7312f + ", DNSTime=" + this.f7313g + ", connectionTime=" + this.f7314h + ", writeTime=" + this.f7315i + ", readTime=" + this.f7316j + ", serverTime='" + this.f7317k + DinamicTokenizer.TokenSQ + ", datasize='" + this.f7318l + DinamicTokenizer.TokenSQ + ", errorcode=" + this.f7319m + ", errorcodeSub=" + this.f7320n + DinamicTokenizer.TokenRBR;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.hx$a */
    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class a implements Cloneable, Comparable {

        /* JADX INFO: renamed from: a */
        public int f7295a;

        /* JADX INFO: renamed from: b */
        public String f7296b;

        /* JADX INFO: renamed from: c */
        public String f7297c;

        /* JADX INFO: renamed from: d */
        public String f7298d;

        /* JADX INFO: renamed from: e */
        public String f7299e;

        /* JADX INFO: renamed from: f */
        public int f7300f;

        /* JADX INFO: renamed from: g */
        public int f7301g;

        /* JADX INFO: renamed from: h */
        public int f7302h;

        /* JADX INFO: renamed from: i */
        public long f7303i;

        /* JADX INFO: renamed from: j */
        public volatile AtomicInteger f7304j = new AtomicInteger(1);

        public a(c cVar) {
            this.f7296b = cVar.f7309c;
            this.f7297c = cVar.f7311e;
            this.f7299e = cVar.f7310d;
            this.f7300f = cVar.f7319m;
            this.f7301g = cVar.f7320n;
            this.f7302h = cVar.f7308b.m5067a();
            this.f7298d = cVar.f7307a;
            this.f7303i = cVar.f7312f;
            if (this.f7300f == 10) {
                this.f7295a = 0;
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
            return this.f7295a - ((a) obj).f7295a;
        }

        /* JADX INFO: renamed from: b */
        public final String m5028b() {
            String str;
            String str2;
            String str3;
            String str4;
            try {
                String str5 = this.f7300f + "#";
                if (!TextUtils.isEmpty(this.f7299e)) {
                    str = str5 + this.f7299e + "#";
                } else {
                    str = str5 + "-#";
                }
                String str6 = (str + this.f7302h + "#") + this.f7304j + "#";
                if (!TextUtils.isEmpty(this.f7296b)) {
                    str2 = str6 + this.f7296b + "#";
                } else {
                    str2 = str6 + "-#";
                }
                if (this.f7300f == 1) {
                    str3 = str2 + this.f7298d + "#";
                } else {
                    str3 = str2 + "-#";
                }
                if (this.f7300f == 1) {
                    str4 = str3 + this.f7303i + "#";
                } else {
                    str4 = str3 + "-#";
                }
                String strM4446b = C3949fk.m4446b(C4008hp.m4905a(((str4 + this.f7297c + "#") + this.f7301g).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                C4016hx.m5010b();
                return strM4446b;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m5004a(String str, String str2) {
        String strM4525a;
        String str3 = Build.MANUFACTURER;
        Context context = C3946fh.f6696c;
        if (context == null) {
            strM4525a = "";
        } else {
            strM4525a = C3957fs.m4525a(context);
        }
        return String.format("platform=Android&sdkversion=%s&product=%s&manufacture=%s&abitype=%s", str, str2, str3, strM4525a);
    }
}
