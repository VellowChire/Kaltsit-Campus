package com.ubix.ssp.p1504ad.p1509e.p1520r;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.ubix.ssp.p1504ad.core.monitor.data.p1507c.C23147b;
import com.ubix.ssp.p1504ad.p1509e.p1520r.p1523s.C23229a;
import com.ubix.ssp.p1504ad.p1509e.p1520r.p1523s.C23230b;
import com.ubix.ssp.p1504ad.p1509e.p1525s.C23236c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23212c {

    /* JADX INFO: renamed from: a */
    private static final Map<Context, C23212c> f72422a = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Context f72424c;

    /* JADX INFO: renamed from: e */
    private C23223n f72426e;

    /* JADX INFO: renamed from: g */
    private int f72428g;

    /* JADX INFO: renamed from: h */
    private boolean f72429h;

    /* JADX INFO: renamed from: f */
    private final int[] f72427f = {5, 8, 13, 21, 34, 55, 89, MediaPlayer.MEDIA_PLAYER_OPTION_SPADE, 233};

    /* JADX INFO: renamed from: d */
    private final C23147b f72425d = C23147b.m78891b();

    /* JADX INFO: renamed from: b */
    private final a f72423b = new a();

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.c$a */
    public class a {

        /* JADX INFO: renamed from: a */
        private final Object f72430a = new Object();

        /* JADX INFO: renamed from: b */
        private Handler f72431b;

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.c$a$a, reason: collision with other inner class name */
        public class HandlerC26303a extends Handler {
            public HandlerC26303a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) throws Throwable {
                try {
                    int i = message.what;
                    if (i == 3 || i == 6 || i == 7) {
                        C23212c.this.m79473a(message);
                    } else if (i == 4) {
                        try {
                            C23212c.this.f72425d.m78894a();
                        } catch (Exception e) {
                            C23217h.m79522a(e);
                        }
                    } else {
                        if (i == 5) {
                            if (C23212c.this.f72428g != 8 && C23212c.this.f72429h) {
                                C23212c.this.m79473a(message);
                                if (!C23212c.this.f72429h) {
                                    return;
                                }
                                C23212c.this.m79485a(C23212c.this.f72427f[C23212c.m79480c(C23212c.this)] * 1000);
                            }
                            return;
                        }
                        C23217h.m79527b("----埋点", "Unexpected message received by SensorsData worker: " + message);
                    }
                } catch (RuntimeException e2) {
                    C23217h.m79524a("----埋点", "Worker threw an unhandled exception", e2);
                }
            }
        }

        public a() {
            HandlerThread handlerThread = new HandlerThread("AnalyticsMessages.Worker", 1);
            handlerThread.start();
            this.f72431b = new HandlerC26303a(handlerThread.getLooper());
        }

        /* JADX INFO: renamed from: a */
        public void m79488a(Message message) {
            synchronized (this.f72430a) {
                try {
                    Handler handler = this.f72431b;
                    if (handler == null) {
                        C23217h.m79527b("----埋点", "Dead worker dropping a message: " + message.what);
                    } else {
                        handler.sendMessage(message);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m79489a(Message message, long j) {
            synchronized (this.f72430a) {
                try {
                    Handler handler = this.f72431b;
                    if (handler == null) {
                        C23217h.m79527b("----埋点", "Dead worker dropping a message: " + message.what);
                    } else if (!handler.hasMessages(message.what)) {
                        C23217h.m79527b("----埋点", "delay 执行时间：" + j);
                        this.f72431b.sendMessageDelayed(message, j);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private C23212c(Context context, C23223n c23223n) {
        this.f72424c = context;
        this.f72426e = c23223n;
    }

    /* JADX INFO: renamed from: a */
    public static C23212c m79472a(Context context, C23223n c23223n) {
        C23212c c23212c;
        Map<Context, C23212c> map = f72422a;
        synchronized (map) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (map.containsKey(applicationContext)) {
                    c23212c = map.get(applicationContext);
                } else {
                    c23212c = new C23212c(applicationContext, c23223n);
                    map.put(applicationContext, c23212c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c23212c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015a A[PHI: r8
  0x015a: PHI (r8v24 java.lang.String) = (r8v23 java.lang.String), (r8v25 java.lang.String) binds: [B:62:0x0158, B:41:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b0  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m79473a(Message message) throws Throwable {
        String[] strArrM78895a;
        Throwable th;
        String str;
        String str2;
        try {
            if (!C23312c.m80013g(this.f72424c)) {
                return;
            }
            if (message.what == 3 && this.f72425d.m78896c() < this.f72426e.mo79576g()) {
                return;
            }
            synchronized (this.f72425d) {
                strArrM78895a = this.f72425d.m78895a("events", 50);
            }
            if (strArrM78895a == null) {
                return;
            }
            boolean z = false;
            String str3 = strArrM78895a[0];
            boolean z2 = true;
            String str4 = strArrM78895a[1];
            C23329t.m80216b("rawMessage=" + str4);
            try {
                try {
                    try {
                        try {
                            if (!TextUtils.isEmpty(str4)) {
                                m79476a(this.f72426e.mo79579k(), str4, false);
                                this.f72428g = 0;
                                this.f72429h = false;
                            }
                            if (!TextUtils.isEmpty(null)) {
                                C23217h.m79527b("----埋点", null);
                            }
                            int iM78892a = this.f72425d.m78892a(str3);
                            Message messageObtain = Message.obtain();
                            if (iM78892a >= this.f72426e.mo79576g()) {
                                messageObtain.what = 3;
                                this.f72423b.m79488a(messageObtain);
                            } else if (iM78892a > 0) {
                                messageObtain.what = 6;
                                this.f72423b.m79489a(messageObtain, this.f72426e.mo79577h());
                            }
                            str = String.format(Locale.CHINA, "Events flushed. [left = %s]", Integer.valueOf(iM78892a));
                        } catch (Throwable th2) {
                            th = th2;
                            if (!TextUtils.isEmpty(null)) {
                                C23217h.m79527b("----埋点", null);
                            }
                            if (z) {
                                m79481c();
                            } else {
                                int iM78892a2 = this.f72425d.m78892a(str3);
                                Message messageObtain2 = Message.obtain();
                                if (iM78892a2 >= this.f72426e.mo79576g()) {
                                    messageObtain2.what = 3;
                                    this.f72423b.m79488a(messageObtain2);
                                } else if (iM78892a2 > 0) {
                                    messageObtain2.what = 6;
                                    this.f72423b.m79489a(messageObtain2, this.f72426e.mo79577h());
                                }
                                C23217h.m79527b("----埋点", String.format(Locale.CHINA, "Events flushed. [left = %s]", Integer.valueOf(iM78892a2)));
                            }
                            throw th;
                        }
                    } catch (Exception e) {
                        str2 = "Exception: " + e.getMessage();
                        if (!TextUtils.isEmpty(str2)) {
                            C23217h.m79527b("----埋点", str2);
                        }
                        m79481c();
                        return;
                    }
                } catch (C23229a e2) {
                    str2 = "Connection error: " + e2.getMessage();
                    if (!TextUtils.isEmpty(str2)) {
                    }
                    m79481c();
                    return;
                } catch (C23230b e3) {
                    boolean zM79477a = m79477a(e3.m79597a());
                    try {
                        String str5 = "ResponseErrorException: " + e3.getMessage();
                        if (!TextUtils.isEmpty(str5)) {
                            C23217h.m79527b("----埋点", str5);
                        }
                        if (zM79477a) {
                            int iM78892a3 = this.f72425d.m78892a(str3);
                            Message messageObtain3 = Message.obtain();
                            if (iM78892a3 >= this.f72426e.mo79576g()) {
                                messageObtain3.what = 3;
                                this.f72423b.m79488a(messageObtain3);
                            } else if (iM78892a3 > 0) {
                                messageObtain3.what = 6;
                                this.f72423b.m79489a(messageObtain3, this.f72426e.mo79577h());
                            }
                            str = String.format(Locale.CHINA, "Events flushed. [left = %s]", Integer.valueOf(iM78892a3));
                        }
                        m79481c();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        z2 = zM79477a;
                        th = th;
                        z = z2;
                        if (!TextUtils.isEmpty(null)) {
                        }
                        if (z) {
                        }
                        throw th;
                    }
                }
                C23217h.m79527b("----埋点", str);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e4) {
            C23217h.m79522a(e4);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m79475a(BufferedOutputStream bufferedOutputStream, OutputStream outputStream, InputStream inputStream, HttpURLConnection httpURLConnection) {
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.close();
            } catch (Exception e) {
                C23217h.m79527b("----埋点", e.getMessage());
            }
        }
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Exception e2) {
                C23217h.m79527b("----埋点", e2.getMessage());
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e3) {
                C23217h.m79527b("----埋点", e3.getMessage());
            }
        }
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e4) {
                C23217h.m79527b("----埋点", e4.getMessage());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.ubix.ssp.ad.e.r.c] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX INFO: renamed from: a */
    private void m79476a(String str, String str2, boolean z) throws Throwable {
        InputStream inputStream;
        BufferedOutputStream bufferedOutputStream;
        InputStream errorStream;
        try {
            try {
                HashMap map = new HashMap();
                map.put("Content-Type", "application/x-protobuf");
                str = C23236c.m79627a(str, "POST", 10000, map, false);
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (TextUtils.isEmpty(str2)) {
                    bufferedOutputStream = null;
                } else {
                    if (C23329t.m80214a()) {
                        C23329t.m80224f(str2);
                    }
                    bufferedOutputStream = new BufferedOutputStream(str.getOutputStream());
                    try {
                        bufferedOutputStream.write(str2.getBytes());
                        bufferedOutputStream.flush();
                    } catch (IOException e) {
                        e = e;
                        throw new C23229a(e);
                    } catch (Exception e2) {
                        e = e2;
                        throw new C23229a(e);
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = null;
                        m79475a(bufferedOutputStream, null, inputStream, str);
                        throw th;
                    }
                }
                try {
                    errorStream = str.getInputStream();
                } catch (FileNotFoundException unused) {
                    errorStream = str.getErrorStream();
                }
                try {
                    byte[] bArrM79478a = m79478a(errorStream);
                    errorStream.close();
                    int responseCode = str.getResponseCode();
                    C23329t.m80216b("埋点response=" + new String(bArrM79478a, "UTF-8"));
                    if (C23217h.m79526a()) {
                        if (responseCode < 200 || responseCode >= 300) {
                            throw new C23229a(responseCode + "");
                        }
                        C23329t.m80216b("埋点汇报成功=" + responseCode + "；" + str2);
                    }
                    m79475a(bufferedOutputStream, null, null, str);
                } catch (IOException e3) {
                    e = e3;
                    throw new C23229a(e);
                } catch (Exception e4) {
                    e = e4;
                    throw new C23229a(e);
                }
            } catch (IOException e5) {
                e = e5;
                throw new C23229a(e);
            } catch (Exception e6) {
                e = e6;
                throw new C23229a(e);
            } catch (Throwable th3) {
                th = th3;
                str = str;
                inputStream = null;
                bufferedOutputStream = null;
                m79475a(bufferedOutputStream, null, inputStream, str);
                throw th;
            }
        } catch (IOException e7) {
            e = e7;
        } catch (Exception e8) {
            e = e8;
        } catch (Throwable th4) {
            th = th4;
            str = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m79477a(int i) {
        return (i == 404 || i == 403 || (i >= 500 && i < 600)) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m79478a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr, 0, 8192);
            if (i == -1) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m79480c(C23212c c23212c) {
        int i = c23212c.f72428g + 1;
        c23212c.f72428g = i;
        return i;
    }

    /* JADX INFO: renamed from: c */
    private void m79481c() {
        try {
            if (this.f72429h) {
                return;
            }
            this.f72429h = true;
            int i = this.f72427f[this.f72428g] * 1000;
            Message messageObtain = Message.obtain();
            messageObtain.what = 5;
            messageObtain.arg1 = i;
            this.f72423b.m79489a(messageObtain, i);
        } catch (Exception e) {
            C23217h.m79527b("----埋点", e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79484a() {
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = 7;
            this.f72423b.m79488a(messageObtain);
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79485a(long j) {
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = 5;
            if (j > 0) {
                this.f72423b.m79489a(messageObtain, j);
            } else {
                this.f72423b.m79489a(messageObtain, this.f72426e.mo79577h());
            }
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79486a(String str, JSONObject jSONObject) {
        try {
            synchronized (this.f72425d) {
                try {
                    int iM78893a = this.f72425d.m78893a(jSONObject);
                    C23329t.m80216b("total count=" + iM78893a);
                    if (iM78893a < 0) {
                        C23217h.m79527b("----埋点", "Failed to enqueue the event: " + jSONObject);
                    }
                    Message messageObtain = Message.obtain();
                    if (iM78893a >= this.f72426e.mo79576g()) {
                        messageObtain.what = 3;
                        this.f72423b.m79488a(messageObtain);
                    } else {
                        messageObtain.what = 6;
                        this.f72423b.m79489a(messageObtain, this.f72426e.mo79577h());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            C23217h.m79527b("----埋点", "enqueueEventMessage error:" + e);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m79487b() {
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            this.f72423b.m79488a(messageObtain);
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
    }
}
