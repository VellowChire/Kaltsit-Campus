package com.p1574uc.webview.internal.stats;

import android.text.TextUtils;
import com.p1574uc.webview.base.C23687a;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.p1576io.C23700d;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.uc.webview.internal.stats.k */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23831k {

    /* JADX INFO: renamed from: a */
    private static final String f74876a = "k";

    /* JADX INFO: renamed from: a */
    public final boolean m82373a(List<C23824d> list) {
        String strM82380a;
        byte b2 = 0;
        String str = f74876a;
        Log.m81515d(str, "upload start");
        try {
            strM82380a = (EnvInfo.m81478a() ? new b(this, b2) : new c(this, b2)).m82380a(EnvInfo.m81493m());
        } catch (Throwable th) {
            Log.m81518e(f74876a, "upload failed", th);
        }
        if (TextUtils.isEmpty(strM82380a)) {
            Log.m81517e(str, "generateServerUrl falied");
            return false;
        }
        a aVar = new a("uc");
        HashMap map = new HashMap();
        C23829i.m82347a();
        C23829i.m82349a(map);
        for (Map.Entry entry : map.entrySet()) {
            aVar.m82375a((String) entry.getKey(), (String) entry.getValue());
        }
        for (C23824d c23824d : list) {
            aVar.m82374a().m82375a("lt", "ev").m82375a("ct", "corepv").m82375a("ev_ac", c23824d.f74840a).m82376a(c23824d.f74841b);
        }
        aVar.m82374a().m82375a("stat_size", String.valueOf(aVar.m82377b().length));
        aVar.f74878a.toString();
        Log.m81514b();
        C23687a.a aVar2 = new C23687a.a(m82372a(aVar.m82377b())) { // from class: com.uc.webview.internal.stats.k.1
            @Override // com.p1574uc.webview.base.C23687a.a
            /* JADX INFO: renamed from: a */
            public final byte[] mo81530a() {
                int length = this.f74057a.length;
                byte[] bArr = new byte[length + 16];
                bArr[0] = (byte) (length & 255);
                bArr[1] = (byte) ((length >> 8) & 255);
                bArr[2] = (byte) ((length >> 16) & 255);
                bArr[3] = (byte) ((length >> 24) & 255);
                for (int i = 4; i < 16; i++) {
                    bArr[i] = 0;
                }
                System.arraycopy(this.f74057a, 0, bArr, 16, length);
                return bArr;
            }
        };
        SecretKeySpec secretKeySpec = new SecretKeySpec(C23687a.f74056b, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, ivParameterSpec);
        byte[] bArrDoFinal = cipher.doFinal(aVar2.mo81530a());
        int i = 3;
        while (!m82371a(strM82380a, bArrDoFinal)) {
            i--;
            if (i <= 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m82372a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.finish();
                    return byteArrayOutputStream.toByteArray();
                } catch (Throwable th) {
                    th = th;
                    try {
                        Log.m81516d(f74876a, "zip failed", th);
                        return null;
                    } finally {
                        C23700d.m81636a(gZIPOutputStream);
                        C23700d.m81636a(byteArrayOutputStream);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m82371a(String str, byte[] bArr) {
        InputStream inputStream;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        int responseCode;
        byte[] bArr2;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            int length = bArr.length;
            Log.m81514b();
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setReadTimeout(5000);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty(Constants.Protocol.CONTENT_LENGTH, String.valueOf(bArr.length));
            outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bArr);
                responseCode = httpURLConnection.getResponseCode();
            } catch (Throwable th) {
                th = th;
                inputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
            outputStream = null;
        }
        if (responseCode != 200) {
            Log.m81521w(f74876a, "upload response error:".concat(String.valueOf(responseCode)));
            C23700d.m81636a(outputStream);
            C23700d.m81636a((Closeable) null);
            C23700d.m81636a((Closeable) null);
            return false;
        }
        InputStream inputStream2 = httpURLConnection.getInputStream();
        try {
            bArr2 = new byte[1024];
            byteArrayOutputStream = new ByteArrayOutputStream(inputStream2.available());
        } catch (Throwable th3) {
            th = th3;
        }
        while (true) {
            try {
                int i = inputStream2.read(bArr2);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, i);
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream2 = byteArrayOutputStream;
                Throwable th5 = th;
                inputStream = inputStream2;
                th = th5;
                try {
                    Log.m81518e(f74876a, "uploadInternal failed", th);
                } finally {
                    C23700d.m81636a(outputStream);
                    C23700d.m81636a(inputStream);
                    C23700d.m81636a(byteArrayOutputStream2);
                }
            }
            return false;
        }
        String str2 = new String(byteArrayOutputStream.toByteArray());
        Log.m81519i(f74876a, "upload response:".concat(str2));
        if (str2.contains("retcode=0")) {
            C23700d.m81636a(outputStream);
            C23700d.m81636a(inputStream2);
            C23700d.m81636a(byteArrayOutputStream);
            return true;
        }
        C23700d.m81636a(outputStream);
        C23700d.m81636a(inputStream2);
        C23700d.m81636a(byteArrayOutputStream);
        return false;
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.k$a */
    /* JADX INFO: compiled from: U4Source */
    public class a {

        /* JADX INFO: renamed from: a */
        final StringBuilder f74878a;

        public a(String str) {
            StringBuilder sb = new StringBuilder();
            this.f74878a = sb;
            sb.append("lt=");
            sb.append(str);
            sb.append("`");
        }

        /* JADX INFO: renamed from: a */
        public final a m82375a(String str, String str2) {
            if (!TextUtils.isEmpty(str2)) {
                StringBuilder sb = this.f74878a;
                sb.append(str);
                sb.append("=");
                sb.append(str2);
                sb.append("`");
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m82376a(Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                m82375a(entry.getKey(), entry.getValue());
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m82374a() {
            this.f74878a.append("\n");
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final byte[] m82377b() {
            return this.f74878a.toString().getBytes();
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.k$c */
    /* JADX INFO: compiled from: U4Source */
    public class c {
        private c() {
        }

        public /* synthetic */ c(C23831k c23831k, byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m82380a(String str) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String str2 = mo82378a() + str + strValueOf + "AppChk#2014";
            C23687a.b bVarM81531a = C23687a.b.m81531a();
            bVarM81531a.f74058a = str2.getBytes(Charset.forName("UTF-8"));
            String strM81535c = bVarM81531a.m81535c();
            if (TextUtils.isEmpty(strM81535c)) {
                return null;
            }
            return mo82379b() + "?uc_param_str=&chk=" + strM81535c.substring(strM81535c.length() - 8, strM81535c.length()) + "&vno=" + strValueOf + "&uuid=" + str + "&app=" + mo82378a() + "&zip=gzip&enc=aes";
        }

        /* JADX INFO: renamed from: a */
        public String mo82378a() {
            return "27120f2b4115";
        }

        /* JADX INFO: renamed from: b */
        public String mo82379b() {
            return GlobalSettings.getStringValue(224);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.stats.k$b */
    /* JADX INFO: compiled from: U4Source */
    public class b extends c {
        private b() {
            super(C23831k.this, (byte) 0);
        }

        public /* synthetic */ b(C23831k c23831k, byte b) {
            this();
        }

        @Override // com.p1574uc.webview.internal.stats.C23831k.c
        /* JADX INFO: renamed from: a */
        public final String mo82378a() {
            return "4ee01a39f0c1";
        }

        @Override // com.p1574uc.webview.internal.stats.C23831k.c
        /* JADX INFO: renamed from: b */
        public final String mo82379b() {
            return GlobalSettings.getStringValue(223);
        }
    }
}
