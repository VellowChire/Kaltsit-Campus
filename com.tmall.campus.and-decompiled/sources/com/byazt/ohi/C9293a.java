package com.byazt.ohi;

import android.text.TextUtils;
import android.util.Pair;
import com.byazt.aze.C7132fo;
import com.byazt.aze.C7143w;
import com.byazt.cpz.C7412vf;
import com.byazt.p581pe.C9454y;
import com.byazt.p600qa.TTEncryptUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.LinkedList;
import java.util.Map;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ohi.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 906, 63})
public class C9293a {

    /* JADX INFO: renamed from: a */
    public static InterfaceC9296t f41217a = null;

    /* JADX INFO: renamed from: vf */
    public static boolean f41218vf = false;

    /* JADX INFO: renamed from: a */
    public static boolean m43902a() {
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43911vf() {
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static C9298w m43905vf(long j, String str, byte[] bArr, vf vfVar, String str2, boolean z) throws IOException {
        String str3;
        if (str == null) {
            return new C9298w(201);
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        int length = bArr.length;
        if (vf.GZIP == vfVar && length > 128) {
            bArr = m43903a(bArr);
            str3 = "gzip";
        } else if (vf.DEFLATER != vfVar || length <= 128) {
            str3 = null;
        } else {
            bArr = m43913vf(bArr);
            str3 = "deflate";
        }
        String str4 = str3;
        byte[] bArr2 = bArr;
        if (bArr2 == null) {
            return new C9298w(202);
        }
        if (z) {
            byte[] bArrM45777a = TTEncryptUtils.m45777a(bArr2, bArr2.length);
            if (bArrM45777a != null) {
                if (TextUtils.isEmpty(new URL(str).getQuery())) {
                    if (!str.endsWith("?")) {
                        str = str + "?";
                    }
                } else if (!str.endsWith("&")) {
                    str = str + "&";
                }
                str = str + "encrypt=true";
                str2 = "application/octet-stream;tt-data=a";
                bArr2 = bArrM45777a;
            }
            return m43909vf(str, bArr2, str2, str4, "POST", true, true);
        }
        return m43909vf(str, bArr2, str2, str4, "POST", true, false);
    }

    /* JADX INFO: renamed from: vf */
    private static byte[] m43913vf(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[8192];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        deflater.end();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m43903a(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C7132fo.m29143a(th);
                gZIPOutputStream.close();
                return null;
            } catch (Throwable th2) {
                gZIPOutputStream.close();
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b A[Catch: all -> 0x0052, TryCatch #1 {all -> 0x0052, blocks: (B:14:0x002e, B:16:0x0034, B:17:0x0038, B:19:0x003e, B:21:0x0046, B:25:0x005b, B:28:0x0066, B:30:0x006d, B:31:0x0072, B:33:0x0079, B:35:0x007e, B:39:0x0090, B:44:0x0098, B:45:0x009b, B:46:0x009c, B:48:0x00a4, B:66:0x00da, B:70:0x00f6, B:71:0x00fd, B:26:0x0060), top: B:88:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060 A[Catch: all -> 0x0052, TryCatch #1 {all -> 0x0052, blocks: (B:14:0x002e, B:16:0x0034, B:17:0x0038, B:19:0x003e, B:21:0x0046, B:25:0x005b, B:28:0x0066, B:30:0x006d, B:31:0x0072, B:33:0x0079, B:35:0x007e, B:39:0x0090, B:44:0x0098, B:45:0x009b, B:46:0x009c, B:48:0x00a4, B:66:0x00da, B:70:0x00f6, B:71:0x00fd, B:26:0x0060), top: B:88:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066 A[Catch: all -> 0x0052, TryCatch #1 {all -> 0x0052, blocks: (B:14:0x002e, B:16:0x0034, B:17:0x0038, B:19:0x003e, B:21:0x0046, B:25:0x005b, B:28:0x0066, B:30:0x006d, B:31:0x0072, B:33:0x0079, B:35:0x007e, B:39:0x0090, B:44:0x0098, B:45:0x009b, B:46:0x009c, B:48:0x00a4, B:66:0x00da, B:70:0x00f6, B:71:0x00fd, B:26:0x0060), top: B:88:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d A[Catch: all -> 0x0052, TryCatch #1 {all -> 0x0052, blocks: (B:14:0x002e, B:16:0x0034, B:17:0x0038, B:19:0x003e, B:21:0x0046, B:25:0x005b, B:28:0x0066, B:30:0x006d, B:31:0x0072, B:33:0x0079, B:35:0x007e, B:39:0x0090, B:44:0x0098, B:45:0x009b, B:46:0x009c, B:48:0x00a4, B:66:0x00da, B:70:0x00f6, B:71:0x00fd, B:26:0x0060), top: B:88:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0079 A[Catch: all -> 0x0052, TryCatch #1 {all -> 0x0052, blocks: (B:14:0x002e, B:16:0x0034, B:17:0x0038, B:19:0x003e, B:21:0x0046, B:25:0x005b, B:28:0x0066, B:30:0x006d, B:31:0x0072, B:33:0x0079, B:35:0x007e, B:39:0x0090, B:44:0x0098, B:45:0x009b, B:46:0x009c, B:48:0x00a4, B:66:0x00da, B:70:0x00f6, B:71:0x00fd, B:26:0x0060), top: B:88:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f6 A[Catch: all -> 0x0052, TRY_ENTER, TryCatch #1 {all -> 0x0052, blocks: (B:14:0x002e, B:16:0x0034, B:17:0x0038, B:19:0x003e, B:21:0x0046, B:25:0x005b, B:28:0x0066, B:30:0x006d, B:31:0x0072, B:33:0x0079, B:35:0x007e, B:39:0x0090, B:44:0x0098, B:45:0x009b, B:46:0x009c, B:48:0x00a4, B:66:0x00da, B:70:0x00f6, B:71:0x00fd, B:26:0x0060), top: B:88:0x002e }] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C9298w m43909vf(String str, byte[] bArr, String str2, String str3, String str4, boolean z, boolean z2) {
        InputStream inputStream;
        byte[] bArrM43912vf;
        DataOutputStream dataOutputStream;
        HttpURLConnection httpURLConnection = null;
        GZIPInputStream gZIPInputStream = null;
        try {
            InterfaceC9296t interfaceC9296t = f41217a;
            if (interfaceC9296t != null) {
                str = interfaceC9296t.m43928vf(str, bArr);
            }
            LinkedList<Pair> linkedList = new LinkedList();
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) (z2 ? new URL(C7412vf.m31196vf(str, linkedList)) : new URL(str)).openConnection();
            if (z2) {
                try {
                    if (!linkedList.isEmpty()) {
                        for (Pair pair : linkedList) {
                            if (pair != null) {
                                httpURLConnection2.setRequestProperty((String) pair.first, (String) pair.second);
                            }
                        }
                    }
                    if (z) {
                        httpURLConnection2.setDoOutput(false);
                    } else {
                        httpURLConnection2.setDoOutput(true);
                    }
                    if (str2 != null) {
                        httpURLConnection2.setRequestProperty("Content-Type", str2);
                    }
                    if (str3 != null) {
                        httpURLConnection2.setRequestProperty(Constants.Protocol.CONTENT_ENCODING, str3);
                    }
                    httpURLConnection2.setRequestProperty("Accept-Encoding", "gzip");
                    if (str4 != null) {
                        throw new IllegalArgumentException("request method is not null");
                    }
                    httpURLConnection2.setRequestMethod(str4);
                    if (bArr != null && bArr.length > 0) {
                        try {
                            dataOutputStream = new DataOutputStream(httpURLConnection2.getOutputStream());
                            try {
                                dataOutputStream.write(bArr);
                                dataOutputStream.flush();
                                C7143w.m29216vf(dataOutputStream);
                            } catch (Throwable th) {
                                th = th;
                                C7143w.m29216vf(dataOutputStream);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            dataOutputStream = null;
                        }
                    }
                    int responseCode = httpURLConnection2.getResponseCode();
                    if (responseCode != 200) {
                        C9298w c9298w = new C9298w(206, "http response code " + responseCode);
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Exception unused) {
                        }
                        C7143w.m29216vf(null);
                        return c9298w;
                    }
                    inputStream = httpURLConnection2.getInputStream();
                    try {
                        if ("gzip".equalsIgnoreCase(httpURLConnection2.getContentEncoding())) {
                            try {
                                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(inputStream);
                                try {
                                    bArrM43912vf = m43912vf(gZIPInputStream2);
                                    C7143w.m29216vf(gZIPInputStream2);
                                } catch (Throwable th3) {
                                    th = th3;
                                    gZIPInputStream = gZIPInputStream2;
                                    C7143w.m29216vf(gZIPInputStream);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } else {
                            bArrM43912vf = m43912vf(inputStream);
                        }
                        C9298w c9298wM43904t = m43904t(bArrM43912vf);
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Exception unused2) {
                        }
                        C7143w.m29216vf(inputStream);
                        return c9298wM43904t;
                    } catch (Throwable th5) {
                        httpURLConnection = httpURLConnection2;
                        th = th5;
                    }
                } catch (Throwable th6) {
                    httpURLConnection = httpURLConnection2;
                    th = th6;
                    inputStream = null;
                }
            } else {
                if (z) {
                }
                if (str2 != null) {
                }
                if (str3 != null) {
                }
                httpURLConnection2.setRequestProperty("Accept-Encoding", "gzip");
                if (str4 != null) {
                }
            }
        } catch (Throwable th7) {
            th = th7;
            inputStream = null;
        }
        try {
            C7132fo.m29143a(th);
            return new C9298w(207, th);
        } finally {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception unused3) {
                }
            }
            C7143w.m29216vf(inputStream);
        }
    }

    /* JADX INFO: renamed from: t */
    private static C9298w m43904t(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new C9298w(203);
        }
        String str = new String(bArr, Charset.forName(SymbolExpUtil.CHARSET_UTF8));
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.length() > 0) {
                return new C9298w(0, jSONObject);
            }
            return new C9298w(204, str);
        } catch (JSONException unused) {
            return new C9298w(204, str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9298w m43907vf(String str, String str2) {
        return m43908vf(str, str2, m43911vf());
    }

    /* JADX INFO: renamed from: vf */
    public static String m43910vf(Map map) {
        return C9454y.m45122i().m33088a();
    }

    /* JADX INFO: renamed from: a */
    public static String m43901a(Map map) {
        return C9454y.m45122i().m33091t();
    }

    /* JADX INFO: renamed from: vf */
    public static C9298w m43906vf(C9295i c9295i) {
        if (c9295i == null) {
            return new C9298w(201);
        }
        try {
            return m43905vf(2097152L, c9295i.m43923vf(), c9295i.m43922t(), vf.GZIP, "application/json; charset=utf-8", c9295i.m43921a());
        } catch (Throwable th) {
            C7132fo.m29143a(th);
            return new C9298w(207, th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C9298w m43908vf(String str, String str2, boolean z) {
        try {
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                return m43905vf(2097152L, str, str2.getBytes(), vf.GZIP, "application/json; charset=utf-8", z);
            }
            return new C9298w(201);
        } catch (Throwable th) {
            C7132fo.m29143a(th);
            return new C9298w(207, th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static byte[] m43912vf(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 != i) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                inputStream.close();
                try {
                    return byteArrayOutputStream.toByteArray();
                } finally {
                    C7143w.m29216vf(byteArrayOutputStream);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.ohi.a$vf */
    public enum vf {
        NONE(0),
        GZIP(1),
        DEFLATER(2);


        /* JADX INFO: renamed from: dt */
        public final int f41231dt;

        vf(int i) {
            this.f41231dt = i;
        }
    }

    /* JADX INFO: renamed from: com.byazt.ohi.a$a */
    public enum a {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5);


        /* JADX INFO: renamed from: mj */
        public final int f41226mj;

        a(int i) {
            this.f41226mj = i;
        }
    }
}
