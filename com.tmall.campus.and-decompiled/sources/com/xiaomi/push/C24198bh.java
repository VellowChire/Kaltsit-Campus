package com.xiaomi.push;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.weex_framework.util.AtomString;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.HTTP;

/* JADX INFO: renamed from: com.xiaomi.push.bh */
/* JADX INFO: loaded from: classes8.dex */
public class C24198bh {

    /* JADX INFO: renamed from: a */
    public static final Pattern f76152a = Pattern.compile("([^\\s;]+)(.*)");

    /* JADX INFO: renamed from: b */
    public static final Pattern f76153b = Pattern.compile("(.*?charset\\s*=[^a-zA-Z0-9]*)([-a-zA-Z0-9]+)(.*)", 2);

    /* JADX INFO: renamed from: c */
    public static final Pattern f76154c = Pattern.compile("(\\<\\?xml\\s+.*?encoding\\s*=[^a-zA-Z0-9]*)([-a-zA-Z0-9]+)(.*)", 2);

    /* JADX INFO: renamed from: com.xiaomi.push.bh$a */
    public static final class a extends FilterInputStream {

        /* JADX INFO: renamed from: a */
        public boolean f76155a;

        public a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            int i3;
            if (!this.f76155a && (i3 = super.read(bArr, i, i2)) != -1) {
                return i3;
            }
            this.f76155a = true;
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.bh$b */
    public static class b {
    }

    /* JADX INFO: renamed from: a */
    public static int m84138a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return -1;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return -1;
            }
            return activeNetworkInfo.getType();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static NetworkInfo m84139a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return null;
            }
            return connectivityManager.getActiveNetworkInfo();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static C24196bf m84140a(Context context, String str, String str2, Map<String, String> map, String str3) {
        HttpURLConnection httpURLConnectionM84150a;
        int i;
        BufferedReader bufferedReader;
        C24196bf c24196bf = new C24196bf();
        try {
            try {
                try {
                    httpURLConnectionM84150a = m84150a(context, m84151a(str));
                    httpURLConnectionM84150a.setConnectTimeout(10000);
                    httpURLConnectionM84150a.setReadTimeout(15000);
                    String str4 = str2;
                    if (str2 == 0) {
                        str4 = "GET";
                    }
                    httpURLConnectionM84150a.setRequestMethod(str4);
                    if (map != null) {
                        for (String str5 : map.keySet()) {
                            httpURLConnectionM84150a.setRequestProperty(str5, map.get(str5));
                        }
                    }
                    i = 0;
                    if (!TextUtils.isEmpty(str3)) {
                        httpURLConnectionM84150a.setDoOutput(true);
                        byte[] bytes = str3.getBytes();
                        OutputStream outputStream = httpURLConnectionM84150a.getOutputStream();
                        try {
                            outputStream.write(bytes, 0, bytes.length);
                            outputStream.flush();
                            outputStream.close();
                        } catch (IOException e) {
                            e = e;
                        } catch (Throwable th) {
                            th = th;
                            throw new IOException(th.getMessage());
                        }
                    }
                    c24196bf.f76149a = httpURLConnectionM84150a.getResponseCode();
                    AbstractC24090b.m83710a("Http POST Response Code: " + c24196bf.f76149a);
                } finally {
                    C24532z.m86369a((Closeable) null);
                    C24532z.m86369a((Closeable) str2);
                }
            } catch (IOException e2) {
                e = e2;
            }
            while (true) {
                String headerFieldKey = httpURLConnectionM84150a.getHeaderFieldKey(i);
                String headerField = httpURLConnectionM84150a.getHeaderField(i);
                if (headerFieldKey == null && headerField == null) {
                    try {
                        break;
                    } catch (IOException unused) {
                        bufferedReader = new BufferedReader(new InputStreamReader(new a(httpURLConnectionM84150a.getErrorStream())));
                    }
                } else {
                    c24196bf.f76151a.put(headerFieldKey, headerField);
                    i += 2;
                }
                throw new IOException("err while request " + str + SymbolExpUtil.SYMBOL_COLON + e.getClass().getSimpleName());
            }
            bufferedReader = new BufferedReader(new InputStreamReader(new a(httpURLConnectionM84150a.getInputStream())));
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            String property = System.getProperty("line.separator");
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                stringBuffer.append(line);
                stringBuffer.append(property);
            }
            c24196bf.f76150a = stringBuffer.toString();
            bufferedReader.close();
            C24532z.m86369a((Closeable) null);
            C24532z.m86369a((Closeable) null);
            return c24196bf;
        } catch (IOException e3) {
            e = e3;
        } catch (Throwable th3) {
            th = th3;
            throw new IOException(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static C24196bf m84141a(Context context, String str, Map<String, String> map) {
        return m84140a(context, str, "POST", (Map<String, String>) null, m84149a(map));
    }

    /* JADX INFO: renamed from: a */
    public static InputStream m84142a(Context context, URL url, boolean z, String str, String str2) {
        return m84143a(context, url, z, str, str2, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static InputStream m84143a(Context context, URL url, boolean z, String str, String str2, Map<String, String> map, b bVar) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException(AtomString.ATOM_EXT_context);
        }
        if (url == null) {
            throw new IllegalArgumentException("url");
        }
        if (!z) {
            url = new URL(m84147a(url.toString()));
        }
        try {
            HttpURLConnection.setFollowRedirects(true);
            HttpURLConnection httpURLConnectionM84150a = m84150a(context, url);
            httpURLConnectionM84150a.setConnectTimeout(10000);
            httpURLConnectionM84150a.setReadTimeout(15000);
            if (!TextUtils.isEmpty(str)) {
                httpURLConnectionM84150a.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, str);
            }
            if (str2 != null) {
                httpURLConnectionM84150a.setRequestProperty("Cookie", str2);
            }
            if (map != null) {
                for (String str3 : map.keySet()) {
                    httpURLConnectionM84150a.setRequestProperty(str3, map.get(str3));
                }
            }
            return new a(httpURLConnectionM84150a.getInputStream());
        } catch (IOException e) {
            throw new IOException("IOException:" + e.getClass().getSimpleName());
        } catch (Throwable th) {
            throw new IOException(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m84144a(Context context) {
        if (m84156e(context)) {
            return UtilityImpl.NET_TYPE_WIFI;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return "";
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return "";
            }
            return (activeNetworkInfo.getTypeName() + "-" + activeNetworkInfo.getSubtypeName() + "-" + activeNetworkInfo.getExtraInfo()).toLowerCase();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m84145a(Context context, URL url) {
        return m84146a(context, url, false, null, "UTF-8", null);
    }

    /* JADX INFO: renamed from: a */
    public static String m84146a(Context context, URL url, boolean z, String str, String str2, String str3) throws Throwable {
        InputStream inputStreamM84142a;
        try {
            inputStreamM84142a = m84142a(context, url, z, str, str3);
            try {
                StringBuilder sb = new StringBuilder(1024);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamM84142a, str2));
                char[] cArr = new char[4096];
                while (true) {
                    int i = bufferedReader.read(cArr);
                    if (-1 == i) {
                        C24532z.m86369a(inputStreamM84142a);
                        return sb.toString();
                    }
                    sb.append(cArr, 0, i);
                }
            } catch (Throwable th) {
                th = th;
                C24532z.m86369a(inputStreamM84142a);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamM84142a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m84147a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        new String();
        return String.format("%s&key=%s", str, C24203bm.m84191a(String.format("%sbe988a6134bc8254465424e5a70ef037", str)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static String m84148a(String str, Map<String, String> map, File file, String str2) {
        HttpURLConnection httpURLConnection;
        DataOutputStream dataOutputStream;
        FileInputStream fileInputStream;
        byte[] bArr;
        if (!file.exists()) {
            return null;
        }
        String name = file.getName();
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=*****");
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpURLConnection.setFixedLengthStreamingMode(name.length() + 77 + ((int) file.length()) + str2.length());
                dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                dataOutputStream.writeBytes("--*****\r\n");
                dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"" + str2 + "\";filename=\"" + file.getName() + "\"" + HTTP.CRLF);
                dataOutputStream.writeBytes(HTTP.CRLF);
                fileInputStream = new FileInputStream(file);
                try {
                    bArr = new byte[1024];
                } catch (IOException e) {
                    e = e;
                } catch (Throwable th) {
                    th = th;
                }
            } finally {
                C24532z.m86369a((Closeable) null);
                C24532z.m86369a((Closeable) file);
            }
        } catch (IOException e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
        }
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i == -1) {
                break;
            }
            dataOutputStream.write(bArr, 0, i);
            dataOutputStream.flush();
            throw new IOException("IOException:" + e.getClass().getSimpleName());
        }
        dataOutputStream.writeBytes(HTTP.CRLF);
        dataOutputStream.writeBytes("--");
        dataOutputStream.writeBytes("*****");
        dataOutputStream.writeBytes("--");
        dataOutputStream.writeBytes(HTTP.CRLF);
        dataOutputStream.flush();
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new a(httpURLConnection.getInputStream())));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    String string = stringBuffer.toString();
                    C24532z.m86369a(fileInputStream);
                    C24532z.m86369a(bufferedReader);
                    return string;
                }
                stringBuffer.append(line);
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th3) {
                th = th3;
                throw new IOException(th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m84149a(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                try {
                    stringBuffer.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                    stringBuffer.append("=");
                    stringBuffer.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
                    stringBuffer.append("&");
                } catch (UnsupportedEncodingException e) {
                    AbstractC24090b.m83710a("Failed to convert from params map to string: " + e);
                    AbstractC24090b.m83710a("map: " + map.toString());
                    return null;
                }
            }
        }
        if (stringBuffer.length() > 0) {
            stringBuffer = stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static HttpURLConnection m84150a(Context context, URL url) {
        return (HttpURLConnection) (("http".equals(url.getProtocol()) && m84152a(context)) ? url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("10.0.0.200", 80))) : url.openConnection());
    }

    /* JADX INFO: renamed from: a */
    public static URL m84151a(String str) {
        return new URL(str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84152a(Context context) {
        if (!"CN".equalsIgnoreCase(((TelephonyManager) context.getSystemService("phone")).getSimCountryIso())) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return false;
            }
            String extraInfo = activeNetworkInfo.getExtraInfo();
            if (!TextUtils.isEmpty(extraInfo) && extraInfo.length() >= 3 && extraInfo.contains("ctwap")) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m84153b(Context context) {
        return m84138a(context) >= 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m84154c(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                return networkCapabilities.hasCapability(16);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m84155d(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception unused) {
            activeNetworkInfo = null;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m84156e(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && 1 == activeNetworkInfo.getType();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m84157f(Context context) {
        NetworkInfo networkInfoM84139a = m84139a(context);
        return networkInfoM84139a != null && networkInfoM84139a.getType() == 0 && 20 == networkInfoM84139a.getSubtype();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m84158g(Context context) {
        NetworkInfo networkInfoM84139a = m84139a(context);
        return networkInfoM84139a != null && networkInfoM84139a.getType() == 0 && 13 == networkInfoM84139a.getSubtype();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m84159h(Context context) {
        NetworkInfo networkInfoM84139a = m84139a(context);
        if (networkInfoM84139a == null || networkInfoM84139a.getType() != 0) {
            return false;
        }
        String subtypeName = networkInfoM84139a.getSubtypeName();
        if (!"TD-SCDMA".equalsIgnoreCase(subtypeName) && !"CDMA2000".equalsIgnoreCase(subtypeName) && !"WCDMA".equalsIgnoreCase(subtypeName)) {
            switch (networkInfoM84139a.getSubtype()) {
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m84160i(Context context) {
        NetworkInfo networkInfoM84139a = m84139a(context);
        if (networkInfoM84139a == null || networkInfoM84139a.getType() != 0) {
            return false;
        }
        int subtype = networkInfoM84139a.getSubtype();
        return subtype == 1 || subtype == 2 || subtype == 4 || subtype == 7 || subtype == 11;
    }
}
