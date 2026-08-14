package com.ubixnow.ooooo;

import android.text.TextUtils;
import com.ubixnow.utils.BaseUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.HttpsURLConnection;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.ubixnow.ooooo.n */
/* JADX INFO: compiled from: AbsNetTask.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC23651n implements InterfaceRunnableC23658s {
    private static final int OooO00o = 20000;
    private static final int OooO0O0 = 20000;
    private String OooO0OO = oO00o00O.OooO0O0 + "net";
    private OooO0O0 OooO0Oo;
    private InterfaceC23656q OooO0o0;

    /* JADX INFO: renamed from: com.ubixnow.ooooo.n$OooO00o */
    /* JADX INFO: compiled from: AbsNetTask.java */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            OooO0O0.values();
            int[] iArr = new int[2];
            OooO00o = iArr;
            try {
                iArr[OooO0O0.Get.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[OooO0O0.Post.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ubixnow.ooooo.n$OooO0O0 */
    /* JADX INFO: compiled from: AbsNetTask.java */
    public enum OooO0O0 {
        Get,
        Post
    }

    public AbstractC23651n(OooO0O0 oooO0O0) {
        this.OooO0Oo = oooO0O0;
    }

    private void OooO0O0() {
        C23655p c23655pOooO00o = null;
        try {
            try {
                c23655pOooO00o = OooO00o(OooO00o(OooO0Oo()), 1, 1);
            } catch (Exception e) {
                OooO00o(oO00o00.networkError, e.getMessage());
                if (0 == 0) {
                    return;
                }
            }
            if (c23655pOooO00o == null) {
                oO00o00O.OooO00o(this.OooO0OO, "  httpResult  == null");
                if (c23655pOooO00o != null) {
                    c23655pOooO00o.OooO00o();
                    return;
                }
                return;
            }
            int iOooO0O0 = c23655pOooO00o.OooO0O0();
            if (iOooO0O0 >= 200 && iOooO0O0 < 400) {
                InterfaceC23656q interfaceC23656q = this.OooO0o0;
                if (interfaceC23656q != null) {
                    interfaceC23656q.OooO00o(c23655pOooO00o);
                }
                c23655pOooO00o.OooO00o();
                return;
            }
            OooO00o(iOooO0O0 + "", "NetException:" + C23655p.OooO00o(iOooO0O0));
            c23655pOooO00o.OooO00o();
        } catch (Throwable th) {
            if (0 != 0) {
                c23655pOooO00o.OooO00o();
            }
            throw th;
        }
    }

    public void OooO00o(InterfaceC23656q interfaceC23656q) {
        this.OooO0o0 = interfaceC23656q;
    }

    public abstract void OooO0O0(HttpURLConnection httpURLConnection);

    public abstract byte[] OooO0OO();

    public abstract String OooO0Oo() throws Exception;

    @Override // java.lang.Runnable
    public void run() {
        if (oOO0000.OooO0O0(BaseUtils.getContext())) {
            OooO0O0();
            return;
        }
        oO00o00O.OooO00o(this.OooO0OO, "没有网络连接，网络任务中断");
        OooO00o(oO00o00.networkError, "没有网络连接，网络任务中断。status:" + oOO0000.OooO0oo);
    }

    private C23655p OooO00o(HttpURLConnection httpURLConnection, int i, int i2) throws Exception {
        if (httpURLConnection == null) {
            oO00o00O.OooO00o(this.OooO0OO, "connection == null");
            OooO00o(oO00o00.networkError, "connection == null");
            return null;
        }
        if (i >= 5) {
            oO00o00O.OooO00o(this.OooO0OO, "循环重定向超过5次");
            InterfaceC23656q interfaceC23656q = this.OooO0o0;
            if (interfaceC23656q != null) {
                interfaceC23656q.OooO00o(new oO0OOO00(oO00o00.httpStatuException, "循环重定向超过5次"));
            }
            return null;
        }
        try {
            C23655p c23655p = new C23655p(httpURLConnection);
            int iOooO0O0 = c23655p.OooO0O0();
            if (iOooO0O0 > 300 && iOooO0O0 < 400) {
                String headerField = httpURLConnection.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    oO00o00O.OooO00o(this.OooO0OO, " location  == null");
                } else {
                    oO00o00O.OooO00o(this.OooO0OO, "重定向 ： " + headerField);
                    i++;
                    c23655p = OooO00o(OooO00o(headerField), i, i2);
                }
            }
            return c23655p;
        } catch (SocketTimeoutException e) {
            if (i2 < 1) {
                oO00o00O.OooO00o("重试请求");
                return OooO00o(OooO00o(OooO0Oo()), i, i2 + 1);
            }
            oO00o00O.OooO00o(this.OooO0OO, "已达到重试上限");
            throw e;
        }
    }

    public HttpURLConnection OooO00o(String str) throws Exception {
        HttpURLConnection httpURLConnectionOooO00o;
        if (TextUtils.isEmpty(str)) {
            oO00o00O.OooO00o(this.OooO0OO, "url null!");
            return null;
        }
        URL url = new URL(str);
        if (str.substring(0, str.indexOf(SymbolExpUtil.SYMBOL_COLON)).equals("https")) {
            httpURLConnectionOooO00o = OooO0O0(url);
        } else {
            httpURLConnectionOooO00o = OooO00o(url);
        }
        return OooO00o(httpURLConnectionOooO00o);
    }

    private HttpURLConnection OooO00o(HttpURLConnection httpURLConnection) throws Exception {
        OooO0O0(httpURLConnection);
        int iOrdinal = this.OooO0Oo.ordinal();
        if (iOrdinal == 0) {
            httpURLConnection.setRequestMethod("GET");
        } else if (iOrdinal == 1) {
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            OutputStream outputStream = null;
            try {
                try {
                    outputStream = httpURLConnection.getOutputStream();
                    byte[] bArrOooO0OO = OooO0OO();
                    if (bArrOooO0OO != null && bArrOooO0OO.length > 0) {
                        outputStream.write(bArrOooO0OO);
                    }
                    oO00O0o0.OooO00o(outputStream);
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                    oO00O0o0.OooO00o(outputStream);
                }
            } catch (Throwable th) {
                oO00O0o0.OooO00o(outputStream);
                throw th;
            }
        }
        return httpURLConnection;
    }

    private HttpsURLConnection OooO0O0(URL url) throws NoSuchAlgorithmException, IOException, KeyManagementException {
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
        httpsURLConnection.setConnectTimeout(20000);
        httpsURLConnection.setReadTimeout(20000);
        httpsURLConnection.setHostnameVerifier(new C23657r());
        httpsURLConnection.setInstanceFollowRedirects(true);
        return httpsURLConnection;
    }

    private HttpURLConnection OooO00o(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(20000);
        httpURLConnection.setReadTimeout(20000);
        httpURLConnection.setInstanceFollowRedirects(true);
        return httpURLConnection;
    }

    private void OooO00o(String str, String str2) {
        InterfaceC23656q interfaceC23656q = this.OooO0o0;
        if (interfaceC23656q != null) {
            interfaceC23656q.OooO00o(new oO0OOO00(str, str2));
        }
    }
}
