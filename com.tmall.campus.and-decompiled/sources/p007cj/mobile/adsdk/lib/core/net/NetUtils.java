package p007cj.mobile.adsdk.lib.core.net;

import android.net.Uri;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.NotActiveException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import org.json.HTTP;
import p007cj.mobile._e7;
import p007cj.mobile._gw;
import p007cj.mobile._ib;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class NetUtils {

    /* JADX INFO: renamed from: _a */
    public static final C1935_f f2476_a = new C1935_f();

    /* JADX INFO: renamed from: _b */
    public static final LinkedBlockingQueue f2477_b = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: _c */
    public static final LinkedBlockingQueue f2478_c = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: _d */
    public static final C1931_b f2479_d = new C1931_b(TimeUnit.SECONDS, new ArrayBlockingQueue(60), new ThreadFactoryC1930_a(), new ThreadPoolExecutor.CallerRunsPolicy());

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.core.net.NetUtils$_a */
    public class ThreadFactoryC1930_a implements ThreadFactory {

        /* JADX INFO: renamed from: _a */
        public final AtomicInteger f2480_a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            StringBuilder sbM779_a = _ib.m779_a("ClassNetUtils-");
            sbM779_a.append(this.f2480_a.getAndIncrement());
            Thread thread = new Thread(runnable, sbM779_a.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.core.net.NetUtils$_b */
    public class C1931_b extends ThreadPoolExecutor {
        public C1931_b(TimeUnit timeUnit, ArrayBlockingQueue arrayBlockingQueue, ThreadFactoryC1930_a threadFactoryC1930_a, ThreadPoolExecutor.CallerRunsPolicy callerRunsPolicy) {
            super(4, 10, 60L, timeUnit, arrayBlockingQueue, threadFactoryC1930_a, callerRunsPolicy);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public final void beforeExecute(Thread thread, Runnable runnable) {
            super.beforeExecute(thread, runnable);
            allowCoreThreadTimeOut(true);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.core.net.NetUtils$_c */
    public class RunnableC1932_c implements Runnable {

        /* JADX INFO: renamed from: cj.mobile.adsdk.lib.core.net.NetUtils$_c$_a */
        public class _a implements Runnable {

            /* JADX INFO: renamed from: _a */
            public final /* synthetic */ C1936_a f2481_a;

            public _a(C1936_a c1936_a) {
                this.f2481_a = c1936_a;
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                try {
                    NetUtils.m1159_b(this.f2481_a);
                } catch (Exception unused) {
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    for (C1936_a c1936_a : (List) NetUtils.f2478_c.take()) {
                        if (c1936_a != null) {
                            NetUtils.f2479_d.execute(new _a(c1936_a));
                        }
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                } catch (Exception unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.core.net.NetUtils$_d */
    public class RunnableC1933_d implements Runnable {

        /* JADX INFO: renamed from: cj.mobile.adsdk.lib.core.net.NetUtils$_d$_a */
        public class _a implements Runnable {

            /* JADX INFO: renamed from: _a */
            public final /* synthetic */ C1936_a f2482_a;

            public _a(C1936_a c1936_a) {
                this.f2482_a = c1936_a;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    NetUtils.m1155_a(this.f2482_a);
                } catch (Exception unused) {
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    C1936_a c1936_a = (C1936_a) NetUtils.f2477_b.take();
                    if (c1936_a != null) {
                        NetUtils.f2479_d.execute(new _a(c1936_a));
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                } catch (Exception unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.core.net.NetUtils$_e */
    public static class RunnableC1934_e implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final List<String> f2483_a;

        /* JADX INFO: renamed from: _b */
        public final HashMap<String, String> f2484_b;

        public RunnableC1934_e(List list) {
            this.f2483_a = list == null ? Collections.emptyList() : list;
            this.f2484_b = new HashMap<>();
        }

        @Override // java.lang.Runnable
        public final void run() {
            NetUtils.m1157_a(this.f2483_a, this.f2484_b);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.core.net.NetUtils$_f */
    public static class C1935_f implements _e7 {
        @Override // p007cj.mobile._e7
        /* JADX INFO: renamed from: _a */
        public final void mo597_a(C1936_a c1936_a) {
        }

        @Override // p007cj.mobile._e7
        /* JADX INFO: renamed from: _a */
        public final void mo598_a(C1936_a c1936_a, int i, String str) {
        }
    }

    static {
        Thread thread = new Thread(new RunnableC1932_c(), "Report_Thread");
        Thread thread2 = new Thread(new RunnableC1933_d(), "Simple_Thread");
        thread.setDaemon(true);
        thread.start();
        thread2.setDaemon(true);
        thread2.start();
    }

    /* JADX INFO: renamed from: _a */
    public static InputStream m1153_a(InputStream inputStream, String str) throws IOException {
        if (!"gzip".equals(str)) {
            return inputStream;
        }
        try {
            return new GZIPInputStream(inputStream);
        } catch (IOException e) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m1154_a(HttpURLConnection httpURLConnection) throws Throwable {
        InputStream inputStream;
        InputStream errorStream;
        Throwable th;
        BufferedReader bufferedReader = null;
        try {
            try {
                errorStream = httpURLConnection.getInputStream();
            } catch (IOException unused) {
                errorStream = httpURLConnection.getErrorStream();
            }
            if (errorStream == null) {
                if (errorStream != null) {
                    try {
                        errorStream.close();
                    } catch (IOException unused2) {
                    }
                }
                return null;
            }
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(errorStream, "UTF-8"));
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    }
                    String string = sb.toString();
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused3) {
                    }
                    try {
                        errorStream.close();
                    } catch (IOException unused4) {
                    }
                    return string;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused5) {
                        }
                    }
                    if (errorStream == null) {
                        throw th;
                    }
                    try {
                        errorStream.close();
                        throw th;
                    } catch (IOException unused6) {
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                inputStream = errorStream;
                th = th3;
                InputStream inputStream2 = inputStream;
                th = th;
                errorStream = inputStream2;
                if (bufferedReader != null) {
                }
                if (errorStream == null) {
                }
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            InputStream inputStream22 = inputStream;
            th = th;
            errorStream = inputStream22;
            if (bufferedReader != null) {
            }
            if (errorStream == null) {
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1155_a(C1936_a c1936_a) {
        _e7 _e7Var = c1936_a.f2492_h;
        if (_e7Var != null) {
            try {
                try {
                    try {
                        _e7Var.mo597_a(c1936_a);
                        String strM1160_c = m1160_c(c1936_a);
                        if (TextUtils.isEmpty(strM1160_c)) {
                            _e7Var.mo598_a(c1936_a, 0, null);
                        } else {
                            _e7Var.mo598_a(c1936_a, 1, strM1160_c);
                        }
                    } catch (_gw e) {
                        String message = e.getMessage();
                        if (message == null) {
                            message = "NetAPIException";
                        }
                        Logger.m1205e(message);
                        _e7Var.mo598_a(c1936_a, 0, message);
                    }
                } catch (IOException e2) {
                    String message2 = e2.getMessage();
                    if (message2 == null) {
                        message2 = "IOException: " + e2.getClass().getSimpleName();
                    }
                    Logger.m1205e(message2);
                    if (!PtgErrorCode.ILLEGAL_PATH.equals(message2) && !PtgErrorCode.ILLEGAL_REQUEST.equals(message2)) {
                        throw e2;
                    }
                    _e7Var.mo598_a(c1936_a, 0, message2);
                } catch (Exception e3) {
                    String message3 = e3.getMessage();
                    if (message3 == null) {
                        message3 = "Exception: " + e3.getClass().getSimpleName();
                    }
                    Logger.m1205e(message3);
                    _e7Var.mo598_a(c1936_a, 0, message3);
                }
                c1936_a.f2492_h = f2476_a;
                return;
            } catch (Throwable th) {
                c1936_a.f2492_h = f2476_a;
                throw th;
            }
        }
        c1936_a.f2492_h = f2476_a;
    }

    /* JADX INFO: renamed from: _a */
    public static void m1156_a(String str) {
        if (str == null) {
            Logger.m1206e(Logger.ILogger.TAG, "reportUrl is null");
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        m1157_a(arrayList, (HashMap<String, String>) null);
    }

    /* JADX INFO: renamed from: _a */
    public static void m1157_a(List<String> list, HashMap<String, String> map) {
        if (list == null) {
            Logger.m1206e(Logger.ILogger.TAG, "reportUrlList is null");
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            C1936_a c1936_a = new C1936_a(it.next());
            Random random = C1973_a.f2662_a;
            if (map != null && map.size() > 0) {
                c1936_a.f2485_a = new HashMap(map);
            }
            arrayList.add(c1936_a);
        }
        f2478_c.offer(arrayList);
    }

    /* JADX INFO: renamed from: _a */
    public static byte[] m1158_a(InputStream inputStream) {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } finally {
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused) {
        }
        try {
            inputStream.close();
        } catch (IOException unused2) {
        }
        return byteArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0106  */
    /* JADX INFO: renamed from: _b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m1159_b(C1936_a c1936_a) throws Throwable {
        HttpURLConnection httpURLConnection;
        String string;
        String string2;
        InputStream inputStream = null;
        if (c1936_a != null) {
            try {
                if (!TextUtils.isEmpty(c1936_a.f2487_c)) {
                    String str = c1936_a.f2487_c;
                    if (TextUtils.isEmpty(C1973_a.f2667_f)) {
                        StringBuilder sb = new StringBuilder();
                        for (char c : "\u0012\u000e\u000e\n@UU".toCharArray()) {
                            sb.append((char) (c ^ 'z'));
                        }
                        string = sb.toString();
                        C1973_a.f2667_f = string;
                    } else {
                        string = C1973_a.f2667_f;
                    }
                    if (!str.startsWith(string)) {
                        String str2 = c1936_a.f2487_c;
                        if (TextUtils.isEmpty(C1973_a.f2668_g)) {
                            StringBuilder sb2 = new StringBuilder();
                            for (char c2 : "\t\u0015\u0015\u0011\u0012[NN".toCharArray()) {
                                sb2.append((char) (c2 ^ 'a'));
                            }
                            string2 = sb2.toString();
                            C1973_a.f2668_g = string2;
                        } else {
                            string2 = C1973_a.f2668_g;
                        }
                        if (!str2.startsWith(string2)) {
                            httpURLConnection = null;
                        }
                    }
                    httpURLConnection = (HttpURLConnection) new URL(c1936_a.f2487_c).openConnection();
                    try {
                        httpURLConnection.setConnectTimeout(10000);
                        httpURLConnection.setReadTimeout(10000);
                        httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                        HashMap map = c1936_a.f2485_a;
                        if (map != null && map.size() > 0) {
                            for (Map.Entry entry : c1936_a.f2485_a.entrySet()) {
                                String str3 = (String) entry.getKey();
                                String str4 = (String) entry.getValue();
                                if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                                    httpURLConnection.setRequestProperty(str3, str4);
                                }
                            }
                        }
                        httpURLConnection.getResponseCode();
                        try {
                            inputStream = httpURLConnection.getInputStream();
                            do {
                            } while (inputStream.read(new byte[1024]) != -1);
                        } catch (IOException unused) {
                            InputStream errorStream = httpURLConnection.getErrorStream();
                            if (errorStream != null) {
                                try {
                                    do {
                                    } while (errorStream.read(new byte[1024]) != -1);
                                } finally {
                                    try {
                                        errorStream.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (httpURLConnection == null) {
                            throw th;
                        }
                        httpURLConnection.disconnect();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = null;
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused4) {
            }
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01bb  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.net.URL] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX INFO: renamed from: _c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m1160_c(C1936_a c1936_a) throws Throwable {
        PrintWriter printWriter;
        OutputStream outputStream;
        int responseCode;
        ?? r0 = HTTP.CRLF;
        ?? url = new URL(Uri.encode(c1936_a.f2487_c, "@#&=*+-_.,:!?()/~'%"));
        PrintWriter printWriter2 = null;
        printWriter2 = null;
        printWriter2 = null;
        printWriter2 = null;
        ?? r1 = 0;
        try {
            try {
                url = (HttpURLConnection) url.openConnection();
                try {
                    url.setRequestProperty("Connection", "Keep-Alive");
                    url.setRequestProperty("Accept-Encoding", "gzip");
                    for (Map.Entry entry : c1936_a.f2485_a.entrySet()) {
                        url.setRequestProperty(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                    }
                    url.setRequestMethod(c1936_a.f2488_d);
                    url.setDoInput(true);
                    int i = c1936_a.f2491_g;
                    if (i <= 0) {
                        i = 10000;
                    }
                    url.setConnectTimeout(i);
                    int i2 = c1936_a.f2491_g;
                    url.setReadTimeout(i2 > 0 ? i2 : 10000);
                    if ("POST".equals(c1936_a.f2488_d)) {
                        url.setDoOutput(true);
                        if (!TextUtils.isEmpty(c1936_a.f2489_e)) {
                            OutputStream outputStream2 = url.getOutputStream();
                            try {
                                outputStream2.write(c1936_a.f2489_e.getBytes("UTF-8"));
                                outputStream2.flush();
                                printWriter = null;
                                outputStream = outputStream2;
                            } catch (_gw e) {
                                e = e;
                                printWriter = null;
                                r1 = url;
                                throw e;
                            } catch (SocketTimeoutException e2) {
                                e = e2;
                                Logger.m1205e(e.getMessage());
                                throw new _gw("TIMEOUT_API_RESPONSE: " + e.getMessage());
                            } catch (IOException e3) {
                                e = e3;
                                printWriter = null;
                                r1 = url;
                                throw e;
                            } catch (Exception e4) {
                                e = e4;
                                Logger.m1205e(e.getMessage());
                                throw new _gw("Unknown: " + e.getMessage());
                            }
                            try {
                                responseCode = url.getResponseCode();
                                if (responseCode != -1) {
                                    if (printWriter != null) {
                                        try {
                                            printWriter.close();
                                        } catch (Exception unused) {
                                        }
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    url.disconnect();
                                    return null;
                                }
                                if (responseCode != 200) {
                                    if (responseCode == 204) {
                                        throw new NotActiveException();
                                    }
                                    if (responseCode == 400) {
                                        throw new IOException(PtgErrorCode.ILLEGAL_REQUEST);
                                    }
                                    if (responseCode == 404) {
                                        throw new IOException(PtgErrorCode.ILLEGAL_PATH);
                                    }
                                    if (responseCode == 500) {
                                        throw new IOException(m1154_a((HttpURLConnection) url));
                                    }
                                    if (responseCode == 502) {
                                        throw new IOException(PtgErrorCode.ILLEGAL_SERVER);
                                    }
                                    throw new _gw("API_RESPONSE_" + responseCode, url);
                                }
                                InputStream inputStreamM1153_a = m1153_a(url.getInputStream(), url.getContentEncoding());
                                if (inputStreamM1153_a == null) {
                                    if (printWriter != null) {
                                        try {
                                            printWriter.close();
                                        } catch (Exception unused3) {
                                        }
                                    }
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (IOException unused4) {
                                        }
                                    }
                                    url.disconnect();
                                    return null;
                                }
                                byte[] bArrM1158_a = m1158_a(inputStreamM1153_a);
                                c1936_a.f2490_f = bArrM1158_a;
                                String str = new String(bArrM1158_a, "UTF-8");
                                if (printWriter != null) {
                                    try {
                                        printWriter.close();
                                    } catch (Exception unused5) {
                                    }
                                }
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException unused6) {
                                    }
                                }
                                url.disconnect();
                                return str;
                            } catch (_gw e5) {
                                e = e5;
                                r1 = url;
                                throw e;
                            } catch (SocketTimeoutException e6) {
                                e = e6;
                                Logger.m1205e(e.getMessage());
                                throw new _gw("TIMEOUT_API_RESPONSE: " + e.getMessage());
                            } catch (IOException e7) {
                                e = e7;
                                r1 = url;
                                throw e;
                            } catch (Exception e8) {
                                e = e8;
                                Logger.m1205e(e.getMessage());
                                throw new _gw("Unknown: " + e.getMessage());
                            } catch (Throwable th) {
                                th = th;
                                r0 = outputStream;
                                printWriter2 = printWriter;
                                if (printWriter2 != null) {
                                    try {
                                        printWriter2.close();
                                    } catch (Exception unused7) {
                                    }
                                }
                                if (r0 != 0) {
                                    try {
                                        r0.close();
                                    } catch (IOException unused8) {
                                    }
                                }
                                if (url == 0) {
                                    throw th;
                                }
                                url.disconnect();
                                throw th;
                            }
                        }
                        HashMap map = c1936_a.f2486_b;
                        Random random = C1973_a.f2662_a;
                        if (map == null || map.size() <= 0) {
                            outputStream = null;
                            printWriter = null;
                        } else {
                            String str2 = "BOUNDARY" + Long.toHexString(System.currentTimeMillis());
                            String str3 = "--" + str2 + HTTP.CRLF;
                            url.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + str2);
                            url.connect();
                            OutputStream outputStream3 = url.getOutputStream();
                            try {
                                printWriter = new PrintWriter(outputStream3);
                                try {
                                    printWriter.write(HTTP.CRLF);
                                    printWriter.write(str3);
                                    for (Map.Entry entry2 : c1936_a.f2486_b.entrySet()) {
                                        String str4 = (String) entry2.getKey();
                                        Object value = entry2.getValue();
                                        if (!TextUtils.isEmpty(str4)) {
                                            printWriter.write("Content-Disposition: form-data; name=\"" + str4 + "\"" + HTTP.CRLF);
                                            printWriter.write(HTTP.CRLF);
                                            printWriter.write(String.valueOf(value));
                                            printWriter.write(HTTP.CRLF);
                                            printWriter.write(str3);
                                        }
                                    }
                                    printWriter.flush();
                                    if (printWriter.checkError()) {
                                        throw new IOException("Error writing multipart form data");
                                    }
                                    outputStream = outputStream3;
                                } catch (_gw e9) {
                                    e = e9;
                                    throw e;
                                } catch (SocketTimeoutException e10) {
                                    e = e10;
                                    Logger.m1205e(e.getMessage());
                                    throw new _gw("TIMEOUT_API_RESPONSE: " + e.getMessage());
                                } catch (IOException e11) {
                                    e = e11;
                                    throw e;
                                } catch (Exception e12) {
                                    e = e12;
                                    Logger.m1205e(e.getMessage());
                                    throw new _gw("Unknown: " + e.getMessage());
                                } catch (Throwable th2) {
                                    th = th2;
                                    r0 = outputStream3;
                                    printWriter2 = printWriter;
                                    if (printWriter2 != null) {
                                    }
                                    if (r0 != 0) {
                                    }
                                    if (url == 0) {
                                    }
                                }
                            } catch (_gw e13) {
                                e = e13;
                                printWriter = null;
                                r1 = url;
                            } catch (SocketTimeoutException e14) {
                                e = e14;
                                Logger.m1205e(e.getMessage());
                                throw new _gw("TIMEOUT_API_RESPONSE: " + e.getMessage());
                            } catch (IOException e15) {
                                e = e15;
                                printWriter = null;
                                r1 = url;
                            } catch (Exception e16) {
                                e = e16;
                                Logger.m1205e(e.getMessage());
                                throw new _gw("Unknown: " + e.getMessage());
                            } catch (Throwable th3) {
                                th = th3;
                                r0 = outputStream3;
                                if (printWriter2 != null) {
                                }
                                if (r0 != 0) {
                                }
                                if (url == 0) {
                                }
                            }
                        }
                        responseCode = url.getResponseCode();
                        if (responseCode != -1) {
                        }
                    }
                } catch (_gw e17) {
                    e = e17;
                    printWriter = null;
                } catch (SocketTimeoutException e18) {
                    e = e18;
                } catch (IOException e19) {
                    e = e19;
                    printWriter = null;
                } catch (Exception e20) {
                    e = e20;
                } catch (Throwable th4) {
                    th = th4;
                    r0 = 0;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (_gw e21) {
            e = e21;
            printWriter = null;
            throw e;
        } catch (SocketTimeoutException e22) {
            e = e22;
        } catch (IOException e23) {
            e = e23;
            printWriter = null;
            throw e;
        } catch (Exception e24) {
            e = e24;
        } catch (Throwable th6) {
            th = th6;
            r0 = 0;
            url = 0;
        }
        throw e;
    }

    public static void simpleGet(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C1936_a c1936_a = new C1936_a(str);
        c1936_a.f2488_d = "GET";
        f2477_b.offer(c1936_a);
    }

    public static void simplePost(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C1936_a c1936_a = new C1936_a(str);
        if (!TextUtils.isEmpty(str2)) {
            c1936_a.f2489_e = str2;
            c1936_a.f2488_d = "POST";
        }
        f2477_b.offer(c1936_a);
    }
}
