package com.p1265qm.advlib.trdparty.identifier.utils;

import android.os.Handler;
import android.text.TextUtils;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.taobao.android.weex_ability.connection.MUSConnectionModule;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.i */
/* JADX INFO: loaded from: classes6.dex */
public class C17363i {

    /* JADX INFO: renamed from: a */
    private static Handler f64523a = new Handler(C17346c.m75777k().getMainLooper());

    /* JADX INFO: renamed from: b */
    private static final HostnameVerifier f64524b = new c();

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.i$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ d f64525a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f64526b;

        public a(d dVar, String str) {
            this.f64525a = dVar;
            this.f64526b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = this.f64525a;
            if (dVar != null) {
                dVar.mo75860a(this.f64526b);
            }
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.i$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ d f64527a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f64528b;

        public b(d dVar, String str) {
            this.f64527a = dVar;
            this.f64528b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = this.f64527a;
            if (dVar != null) {
                dVar.mo75861b(this.f64528b);
            }
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.i$c */
    public class c implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.i$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo75860a(String str);

        /* JADX INFO: renamed from: b */
        void mo75861b(String str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0115, code lost:
    
        if (r7 != null) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0139 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014a A[PHI: r1 r7
  0x014a: PHI (r1v1 boolean) = (r1v0 boolean), (r1v2 boolean) binds: [B:89:0x0148, B:48:0x00d7] A[DONT_GENERATE, DONT_INLINE]
  0x014a: PHI (r7v9 java.net.HttpURLConnection) = (r7v6 java.net.HttpURLConnection), (r7v10 java.net.HttpURLConnection) binds: [B:89:0x0148, B:48:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014f  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.CharSequence, java.lang.String, java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v0, types: [byte[], java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.io.DataOutputStream, java.io.OutputStream] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m75993a(String str, byte[] bArr, byte[] bArr2, Map<String, String> map, d dVar) {
        HttpURLConnection httpURLConnection;
        Throwable th;
        BufferedReader bufferedReader;
        Exception e;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        ?? r2 = 0;
        ?? r22 = 0;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection.setRequestProperty("accept", "*/*");
                    httpURLConnection.setRequestProperty(MUSConnectionModule.NAME, "Keep-Alive");
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                    httpURLConnection.setRequestProperty("charset", SymbolExpUtil.CHARSET_UTF8);
                    if (map != null && map.size() > 0) {
                        for (String str2 : map.keySet()) {
                            httpURLConnection.setRequestProperty(str2, map.get(str2));
                        }
                    }
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.setConnectTimeout(10000);
                    m75995a(httpURLConnection);
                    ?? r8 = (bArr2 == null || bArr2.length <= 0) ? (bArr == 0 || bArr.length <= 0) ? new byte[0] : bArr : bArr2;
                    ?? dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    try {
                        dataOutputStream.write(r8);
                        dataOutputStream.flush();
                        bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line != null) {
                                    sb.append(line);
                                } else {
                                    try {
                                        break;
                                    } catch (IOException e2) {
                                        C17373a.m76069a((Throwable) e2);
                                        m75994a(e2.toString(), dVar);
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                                r22 = dataOutputStream;
                                C17373a.m76069a((Throwable) e);
                                m75994a(e.toString(), dVar);
                                if (r22 != 0) {
                                }
                                if (bufferedReader != null) {
                                }
                                if (httpURLConnection != null) {
                                }
                                return sb.toString();
                            } catch (Throwable th2) {
                                th = th2;
                                r2 = dataOutputStream;
                                C17373a.m76069a(th);
                                if (r2 != 0) {
                                }
                                if (bufferedReader != null) {
                                }
                            }
                        }
                        dataOutputStream.close();
                        try {
                            bufferedReader.close();
                        } catch (IOException e4) {
                            C17373a.m76069a((Throwable) e4);
                            m75994a(e4.toString(), dVar);
                        }
                    } catch (Exception e5) {
                        e = e5;
                        bufferedReader = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = null;
                    }
                } catch (Exception e6) {
                    e = e6;
                    e = e;
                    bufferedReader = null;
                    C17373a.m76069a((Throwable) e);
                    m75994a(e.toString(), dVar);
                    if (r22 != 0) {
                        try {
                            r22.close();
                        } catch (IOException e7) {
                            C17373a.m76069a((Throwable) e7);
                            m75994a(e7.toString(), dVar);
                        }
                    }
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e8) {
                            C17373a.m76069a((Throwable) e8);
                            m75994a(e8.toString(), dVar);
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        if (!z) {
                        }
                    }
                    return sb.toString();
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    bufferedReader = null;
                    C17373a.m76069a(th);
                    if (r2 != 0) {
                        try {
                            r2.close();
                        } catch (IOException e9) {
                            C17373a.m76069a((Throwable) e9);
                            m75994a(e9.toString(), dVar);
                        }
                    }
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e10) {
                            C17373a.m76069a((Throwable) e10);
                            m75994a(e10.toString(), dVar);
                        }
                    }
                }
            } finally {
            }
        } catch (Exception e11) {
            e = e11;
            httpURLConnection = null;
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
        }
        z = false;
        httpURLConnection.disconnect();
        if (!z) {
            m75996b(sb.toString(), dVar);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private static void m75996b(String str, d dVar) {
        f64523a.post(new a(dVar, str));
    }

    /* JADX INFO: renamed from: a */
    private static void m75994a(String str, d dVar) {
        f64523a.post(new b(dVar, str));
    }

    /* JADX INFO: renamed from: a */
    public static void m75995a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection instanceof HttpsURLConnection) {
            ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(f64524b);
        }
    }
}
