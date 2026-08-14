package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import mtopsdk.network.util.Constants;
import mtopsdk.security.util.SignConstants;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.l */
/* JADX INFO: loaded from: classes5.dex */
public class C13001l {

    /* JADX INFO: renamed from: a */
    private static final String f54663a = "gzip";

    /* JADX INFO: renamed from: b */
    private static final int f54664b = 1024;

    /* JADX INFO: renamed from: d */
    private static volatile C13001l f54665d;

    /* JADX INFO: renamed from: e */
    private static Context f54666e;

    /* JADX INFO: renamed from: c */
    private boolean f54667c = false;

    /* JADX INFO: renamed from: a */
    public static C13001l m58629a(Context context) {
        if (f54665d == null) {
            synchronized (C13001l.class) {
                try {
                    if (f54665d == null) {
                        f54665d = new C13001l(context);
                    }
                } finally {
                }
            }
        }
        return f54665d;
    }

    private C13001l(Context context) {
        f54666e = context;
    }

    /* JADX INFO: renamed from: a */
    public void m58636a(C13002m c13002m, InterfaceC12998j interfaceC12998j) throws Throwable {
        m58637a(c13002m, interfaceC12998j, "GET");
    }

    /* JADX INFO: renamed from: a */
    public HttpURLConnection m58635a(String str, String str2) {
        HttpURLConnection httpURLConnection;
        try {
            URL url = new URL(str);
            if ("https".equals(url.getProtocol())) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                m58631a(httpsURLConnection);
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) url.openConnection();
            }
            try {
                httpURLConnection.setRequestMethod(str2);
                httpURLConnection.setAllowUserInteraction(true);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setChunkedStreamingMode(0);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                if (!str2.equalsIgnoreCase(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST)) {
                    return httpURLConnection;
                }
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                return httpURLConnection;
            } catch (Exception unused) {
                return httpURLConnection;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m58631a(HttpsURLConnection httpsURLConnection) {
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8 A[Catch: Exception -> 0x0100, TryCatch #1 {Exception -> 0x0100, blocks: (B:54:0x00f3, B:56:0x00f8, B:58:0x00fd), top: B:74:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fd A[Catch: Exception -> 0x0100, TRY_LEAVE, TryCatch #1 {Exception -> 0x0100, blocks: (B:54:0x00f3, B:56:0x00f8, B:58:0x00fd), top: B:74:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m58637a(C13002m c13002m, InterfaceC12998j interfaceC12998j, String str) throws Throwable {
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream2;
        ByteArrayOutputStream byteArrayOutputStream2;
        String string;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
            HttpURLConnection httpURLConnectionM58635a = m58635a(c13002m.f54668a, str);
            String strM58642b = c13002m.m58642b();
            if (!TextUtils.isEmpty(strM58642b) && httpURLConnectionM58635a != null) {
                httpURLConnectionM58635a.setRequestProperty("Cookie", strM58642b);
            }
            String strM58644c = c13002m.m58644c();
            if (!TextUtils.isEmpty(strM58644c) && httpURLConnectionM58635a != null) {
                httpURLConnectionM58635a.setRequestProperty(SignConstants.MIDDLE_PARAM_ENV, strM58644c);
            }
            if (str.equalsIgnoreCase(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST)) {
                byte[] bytes = c13002m.m58640a() != null ? c13002m.m58640a().toString().getBytes() : null;
                if (bytes != null && bytes.length > 0) {
                    httpURLConnectionM58635a.setRequestProperty(Constants.Protocol.CONTENT_LENGTH, String.valueOf(bytes.length));
                    OutputStream outputStream = httpURLConnectionM58635a.getOutputStream();
                    outputStream.write(bytes);
                    outputStream.flush();
                    outputStream.close();
                }
            }
            boolean z = false;
            if (httpURLConnectionM58635a.getResponseCode() == 200) {
                inputStream2 = httpURLConnectionM58635a.getInputStream();
                try {
                    try {
                        new C12996h(f54666e).m58605b(C12981dd.f54589d, httpURLConnectionM58635a.getDate() - System.currentTimeMillis());
                        C12993e.m58578c("WeaponHttpTask --   date " + httpURLConnectionM58635a.getDate() + TextNode.PADDING_TEXT + System.currentTimeMillis());
                    } catch (Throwable th) {
                        byteArrayOutputStream = null;
                        inputStream = inputStream2;
                        th = th;
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused) {
                                throw th;
                            }
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (interfaceC12998j != null) {
                            interfaceC12998j.mo58389b(null);
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                }
                try {
                    byteArrayOutputStream2 = new ByteArrayOutputStream();
                } catch (Exception unused3) {
                    byteArrayOutputStream2 = null;
                }
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream2.read(bArr);
                        if (i == -1) {
                            break;
                        } else {
                            byteArrayOutputStream2.write(bArr, 0, i);
                        }
                    }
                    z = true;
                    byteArrayOutputStream3 = byteArrayOutputStream2;
                    string = byteArrayOutputStream2.toString();
                } catch (Exception unused4) {
                    if (byteArrayOutputStream2 != null) {
                        try {
                            byteArrayOutputStream2.close();
                        } catch (Exception unused5) {
                            return;
                        }
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    if (interfaceC12998j != null) {
                        interfaceC12998j.mo58389b(null);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    inputStream = inputStream2;
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (interfaceC12998j != null) {
                    }
                    throw th;
                }
            } else {
                inputStream2 = null;
                string = null;
            }
            if (byteArrayOutputStream3 != null) {
                try {
                    byteArrayOutputStream3.close();
                } catch (Exception unused6) {
                    return;
                }
            }
            if (inputStream2 != null) {
                inputStream2.close();
            }
            if (z) {
                if (interfaceC12998j != null) {
                    interfaceC12998j.mo58388a(string);
                }
            } else if (interfaceC12998j != null) {
                interfaceC12998j.mo58389b(string);
            }
        } catch (Exception unused7) {
            inputStream2 = null;
            byteArrayOutputStream2 = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
            byteArrayOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m58639b(C13002m c13002m, InterfaceC12998j interfaceC12998j) throws Throwable {
        m58637a(c13002m, interfaceC12998j, "POST");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e1 A[Catch: Exception -> 0x00e4, TRY_LEAVE, TryCatch #5 {Exception -> 0x00e4, blocks: (B:46:0x00dc, B:48:0x00e1), top: B:68:0x00dc }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m58633a(C13002m c13002m) throws Throwable {
        InputStream inputStream;
        InputStream inputStream2;
        ByteArrayOutputStream byteArrayOutputStream;
        String string;
        HttpURLConnection httpURLConnectionM58635a;
        ByteArrayOutputStream byteArrayOutputStream2;
        byte[] bArr;
        boolean z = false;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
            httpURLConnectionM58635a = m58635a(c13002m.f54668a, "POST");
            String strM58642b = c13002m.m58642b();
            if (!TextUtils.isEmpty(strM58642b) && httpURLConnectionM58635a != null) {
                httpURLConnectionM58635a.setRequestProperty("Cookie", strM58642b);
            }
            String strM58644c = c13002m.m58644c();
            if (!TextUtils.isEmpty(strM58644c) && httpURLConnectionM58635a != null) {
                httpURLConnectionM58635a.setRequestProperty(SignConstants.MIDDLE_PARAM_ENV, strM58644c);
            }
            byte[] bytes = c13002m.m58640a() != null ? c13002m.m58640a().toString().getBytes() : null;
            if (bytes != null && bytes.length > 0) {
                httpURLConnectionM58635a.setRequestProperty(Constants.Protocol.CONTENT_LENGTH, String.valueOf(bytes.length));
                OutputStream outputStream = httpURLConnectionM58635a.getOutputStream();
                outputStream.write(bytes);
                outputStream.flush();
                outputStream.close();
            }
        } catch (Exception unused) {
            inputStream2 = null;
            byteArrayOutputStream = null;
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        if (httpURLConnectionM58635a.getResponseCode() == 200) {
            inputStream2 = httpURLConnectionM58635a.getInputStream();
            try {
                try {
                    new C12996h(f54666e).m58605b(C12981dd.f54589d, httpURLConnectionM58635a.getDate() - System.currentTimeMillis());
                    C12993e.m58578c("WeaponHttpTask --   date " + httpURLConnectionM58635a.getDate() + TextNode.PADDING_TEXT + System.currentTimeMillis());
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    inputStream = inputStream2;
                    th = th3;
                    if (byteArrayOutputStream3 != null) {
                        try {
                            byteArrayOutputStream3.close();
                        } catch (Exception unused2) {
                            throw th;
                        }
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            } catch (Exception unused3) {
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Exception unused4) {
                byteArrayOutputStream = null;
            }
            try {
                bArr = new byte[1024];
            } catch (Exception unused5) {
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused6) {
                        string = null;
                        if (z) {
                        }
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                string = null;
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream3 = byteArrayOutputStream;
                Throwable th32 = th;
                inputStream = inputStream2;
                th = th32;
                if (byteArrayOutputStream3 != null) {
                }
                if (inputStream != null) {
                }
                throw th;
            }
            while (true) {
                int i = inputStream2.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
                if (z) {
                    return string;
                }
                return null;
            }
            string = byteArrayOutputStream.toString();
            z = true;
            byteArrayOutputStream2 = byteArrayOutputStream;
        } else {
            inputStream2 = null;
            string = null;
            byteArrayOutputStream2 = null;
        }
        if (byteArrayOutputStream2 != null) {
            try {
                byteArrayOutputStream2.close();
            } catch (Exception unused7) {
            }
        }
        if (inputStream2 != null) {
            inputStream2.close();
        }
        if (z) {
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m58638a(String str, File file) {
        HttpURLConnection httpURLConnectionM58635a;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        InputStream inputStreamM58630a = null;
        try {
            httpURLConnectionM58635a = m58635a(str, "GET");
        } catch (Throwable unused) {
            httpURLConnectionM58635a = null;
        }
        try {
            inputStreamM58630a = m58630a(httpURLConnectionM58635a);
            boolean zM58632a = m58632a(inputStreamM58630a, file);
            if (inputStreamM58630a != null) {
                try {
                    inputStreamM58630a.close();
                } catch (Throwable unused2) {
                    return false;
                }
            }
            if (httpURLConnectionM58635a != null) {
                httpURLConnectionM58635a.disconnect();
            }
            return zM58632a;
        } catch (Throwable unused3) {
            if (inputStreamM58630a != null) {
                try {
                    inputStreamM58630a.close();
                } catch (Throwable unused4) {
                    return false;
                }
            }
            if (httpURLConnectionM58635a != null) {
                httpURLConnectionM58635a.disconnect();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private InputStream m58630a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return null;
        }
        try {
            if ("gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding())) {
                this.f54667c = true;
            } else {
                this.f54667c = false;
            }
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m58632a(InputStream inputStream, File file) {
        BufferedOutputStream bufferedOutputStream;
        if (this.f54667c) {
            try {
                inputStream = new GZIPInputStream(inputStream);
            } catch (IOException unused) {
            }
        }
        if (inputStream == null) {
            return false;
        }
        try {
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        bufferedOutputStream.write(bArr, 0, i);
                        bufferedOutputStream.flush();
                    } else {
                        try {
                            bufferedOutputStream.close();
                            return true;
                        } catch (IOException unused2) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused3) {
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                return false;
            }
        } catch (Throwable unused5) {
            bufferedOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m58634a(Map<String, String> map) {
        String str = "";
        for (Map.Entry<String, String> entry : map.entrySet()) {
            str = str + "&" + entry.getKey() + "=" + entry.getValue();
        }
        return str.substring(1);
    }
}
