package com.ubixnow.ooooo;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* JADX INFO: compiled from: AnalyticsMessages.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOo00ooO {
    private static final String OooO00o = "【----ubix_埋点】---upload";
    private static final int OooO0O0 = 3;
    private static final int OooO0OO = 4;
    private static final int OooO0Oo = 5;
    private static final int OooO0o = 7;
    private static final int OooO0o0 = 6;
    private static final Map<Context, oOo00ooO> OooO0oO = new HashMap();
    private final Context OooO;
    private oO0O00O OooOO0O;
    private boolean OooOOO;
    private int OooOOO0;
    private final int[] OooOO0o = {5, 8, 13, 21, 34, 55, 89, MediaPlayer.MEDIA_PLAYER_OPTION_SPADE, 233};
    private final oOo0o0oO OooOO0 = oOo0o0oO.OooO0O0();
    private final OooO00o OooO0oo = new OooO00o();

    private oOo00ooO(Context context, oO0O00O oo0o00o) {
        this.OooO = context;
        this.OooOO0O = oo0o00o;
    }

    private boolean OooO00o(int i) {
        return (i == 404 || i == 403 || (i >= 500 && i < 600)) ? false : true;
    }

    public static /* synthetic */ int OooO0OO(oOo00ooO ooo00ooo) {
        int i = ooo00ooo.OooOOO0 + 1;
        ooo00ooo.OooOOO0 = i;
        return i;
    }

    private void OooO0Oo() {
        try {
            if (this.OooOOO) {
                return;
            }
            this.OooOOO = true;
            int i = this.OooOO0o[this.OooOOO0] * 1000;
            Message messageObtain = Message.obtain();
            messageObtain.what = 5;
            messageObtain.arg1 = i;
            this.OooO0oo.OooO00o(messageObtain, i);
        } catch (Exception e) {
            oOo0000O.OooO0O0(OooO00o, e.getMessage());
        }
    }

    public void OooO0O0() {
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = 7;
            this.OooO0oo.OooO00o(messageObtain);
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    public void OooO0OO() {
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            this.OooO0oo.OooO00o(messageObtain);
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    public static oOo00ooO OooO00o(Context context, oO0O00O oo0o00o) {
        oOo00ooO ooo00ooo;
        Map<Context, oOo00ooO> map = OooO0oO;
        synchronized (map) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (!map.containsKey(applicationContext)) {
                    ooo00ooo = new oOo00ooO(applicationContext, oo0o00o);
                    map.put(applicationContext, ooo00ooo);
                } else {
                    ooo00ooo = map.get(applicationContext);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ooo00ooo;
    }

    /* JADX INFO: compiled from: AnalyticsMessages.java */
    public class OooO00o {
        private final Object OooO00o = new Object();
        private Handler OooO0O0;

        /* JADX INFO: renamed from: com.ubixnow.ooooo.oOo00ooO$OooO00o$OooO00o, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnalyticsMessages.java */
        public class HandlerC26323OooO00o extends Handler {
            public HandlerC26323OooO00o(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) throws Throwable {
                try {
                    int i = message.what;
                    if (i == 3 || i == 6 || i == 7) {
                        oOo00ooO.this.OooO00o(message);
                    } else if (i == 4) {
                        try {
                            oOo00ooO.this.OooOO0.OooO00o();
                        } catch (Exception e) {
                            oOo0000O.OooO00o(e);
                        }
                    } else {
                        if (i == 5) {
                            if (oOo00ooO.this.OooOOO0 != 8 && oOo00ooO.this.OooOOO) {
                                oOo00ooO.this.OooO00o(message);
                                if (!oOo00ooO.this.OooOOO) {
                                    return;
                                }
                                oOo00ooO.this.OooO00o(oOo00ooO.this.OooOO0o[oOo00ooO.OooO0OO(oOo00ooO.this)] * 1000);
                            }
                            return;
                        }
                        oOo0000O.OooO0O0(oOo00ooO.OooO00o, "Unexpected message received by SensorsData worker: " + message);
                    }
                } catch (RuntimeException e2) {
                    oOo0000O.OooO0O0(oOo00ooO.OooO00o, "Worker threw an unhandled exception", e2);
                }
            }
        }

        public OooO00o() {
            HandlerThread handlerThread = new HandlerThread("AnalyticsMessages.Worker", 1);
            handlerThread.start();
            this.OooO0O0 = new HandlerC26323OooO00o(handlerThread.getLooper());
        }

        public void OooO00o(Message message) {
            synchronized (this.OooO00o) {
                try {
                    Handler handler = this.OooO0O0;
                    if (handler == null) {
                        oOo0000O.OooO0O0(oOo00ooO.OooO00o, "Dead worker dropping a message: " + message.what);
                    } else {
                        handler.sendMessage(message);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void OooO00o(Message message, long j) {
            synchronized (this.OooO00o) {
                try {
                    Handler handler = this.OooO0O0;
                    if (handler == null) {
                        oOo0000O.OooO0O0(oOo00ooO.OooO00o, "Dead worker dropping a message: " + message.what);
                    } else if (!handler.hasMessages(message.what)) {
                        oOo0000O.OooO0O0(oOo00ooO.OooO00o, "delay 执行时间：" + j);
                        this.OooO0O0.sendMessageDelayed(message, j);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static byte[] OooO00o(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr, 0, 8192);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public void OooO00o(String str, JSONObject jSONObject) {
        try {
            synchronized (this.OooOO0) {
                try {
                    int iOooO00o = this.OooOO0.OooO00o(jSONObject);
                    if (iOooO00o < 0) {
                        oOo0000O.OooO0O0(OooO00o, "Failed to enqueue the event: " + jSONObject);
                    }
                    Message messageObtain = Message.obtain();
                    if (iOooO00o >= this.OooOO0O.OooO()) {
                        messageObtain.what = 3;
                        this.OooO0oo.OooO00o(messageObtain);
                    } else {
                        messageObtain.what = 6;
                        this.OooO0oo.OooO00o(messageObtain, this.OooOO0O.OooOO0O());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            oOo0000O.OooO0O0(OooO00o, "enqueueEventMessage error:" + e);
        }
    }

    public void OooO00o(long j) {
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = 5;
            if (j > 0) {
                this.OooO0oo.OooO00o(messageObtain, j);
            } else {
                this.OooO0oo.OooO00o(messageObtain, this.OooOO0O.OooOO0O());
            }
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    public void OooO00o() {
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            this.OooO0oo.OooO00o(messageObtain);
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0168 A[PHI: r8
  0x0168: PHI (r8v21 java.lang.String) = (r8v11 java.lang.String), (r8v22 java.lang.String) binds: [B:43:0x00d5, B:64:0x0166] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void OooO00o(Message message) throws Throwable {
        String[] strArrOooO00o;
        String str;
        try {
            if (!oOO0000.OooO0O0(this.OooO)) {
                return;
            }
            if (message.what == 3 && this.OooOO0.OooO0OO() < this.OooOO0O.OooO()) {
                return;
            }
            synchronized (this.OooOO0) {
                strArrOooO00o = this.OooOO0.OooO00o("events", 50);
            }
            if (strArrOooO00o == null) {
                return;
            }
            boolean z = false;
            String str2 = strArrOooO00o[0];
            boolean z2 = true;
            String str3 = strArrOooO00o[1];
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0O0("------ubix_埋点】--", " rawMessage： " + str3);
            }
            try {
                try {
                    try {
                        try {
                            if (!TextUtils.isEmpty(str3)) {
                                OooO00o(this.OooOO0O.OooO0oO(), str3, false);
                                this.OooOOO0 = 0;
                                this.OooOOO = false;
                            }
                            if (!TextUtils.isEmpty(null)) {
                                oOo0000O.OooO0O0(OooO00o, null);
                            }
                            int iOooO00o = this.OooOO0.OooO00o(str2);
                            Message messageObtain = Message.obtain();
                            if (iOooO00o >= this.OooOO0O.OooO()) {
                                messageObtain.what = 3;
                                this.OooO0oo.OooO00o(messageObtain);
                            } else if (iOooO00o > 0) {
                                messageObtain.what = 6;
                                this.OooO0oo.OooO00o(messageObtain, this.OooOO0O.OooOO0O());
                            }
                            oOo0000O.OooO0O0(OooO00o, String.format(Locale.CHINA, "Events flushed. [left = %s]", Integer.valueOf(iOooO00o)));
                        } catch (Throwable th) {
                            th = th;
                            th = th;
                            z = z2;
                            if (!TextUtils.isEmpty(null)) {
                                oOo0000O.OooO0O0(OooO00o, null);
                            }
                            if (!z) {
                                int iOooO00o2 = this.OooOO0.OooO00o(str2);
                                Message messageObtain2 = Message.obtain();
                                if (iOooO00o2 >= this.OooOO0O.OooO()) {
                                    messageObtain2.what = 3;
                                    this.OooO0oo.OooO00o(messageObtain2);
                                } else if (iOooO00o2 > 0) {
                                    messageObtain2.what = 6;
                                    this.OooO0oo.OooO00o(messageObtain2, this.OooOO0O.OooOO0O());
                                }
                                oOo0000O.OooO0O0(OooO00o, String.format(Locale.CHINA, "Events flushed. [left = %s]", Integer.valueOf(iOooO00o2)));
                            } else {
                                OooO0Oo();
                            }
                            throw th;
                        }
                    } catch (ooo0o e) {
                        str = "Connection error: " + e.getMessage();
                        if (!TextUtils.isEmpty(str)) {
                            oOo0000O.OooO0O0(OooO00o, str);
                        }
                        OooO0Oo();
                    }
                } catch (oO0Oo0o0 e2) {
                    boolean zOooO00o = OooO00o(e2.OooO00o());
                    try {
                        String str4 = "ResponseErrorException: " + e2.getMessage();
                        if (!TextUtils.isEmpty(str4)) {
                            oOo0000O.OooO0O0(OooO00o, str4);
                        }
                        if (zOooO00o) {
                            int iOooO00o3 = this.OooOO0.OooO00o(str2);
                            Message messageObtain3 = Message.obtain();
                            if (iOooO00o3 >= this.OooOO0O.OooO()) {
                                messageObtain3.what = 3;
                                this.OooO0oo.OooO00o(messageObtain3);
                            } else if (iOooO00o3 > 0) {
                                messageObtain3.what = 6;
                                this.OooO0oo.OooO00o(messageObtain3, this.OooOO0O.OooOO0O());
                            }
                            oOo0000O.OooO0O0(OooO00o, String.format(Locale.CHINA, "Events flushed. [left = %s]", Integer.valueOf(iOooO00o3)));
                            return;
                        }
                        OooO0Oo();
                    } catch (Throwable th2) {
                        th = th2;
                        z2 = zOooO00o;
                        th = th;
                        z = z2;
                        if (!TextUtils.isEmpty(null)) {
                        }
                        if (!z) {
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    str = "Exception: " + e3.getMessage();
                    if (!TextUtils.isEmpty(str)) {
                    }
                    OooO0Oo();
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e4) {
            oOo0000O.OooO00o(e4);
        }
    }

    private HttpURLConnection OooO00o(String str) throws IOException {
        URL url = new URL(str);
        if (str.startsWith("https")) {
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                httpsURLConnection.setHostnameVerifier(new C23657r());
                httpsURLConnection.setInstanceFollowRedirects(true);
                httpsURLConnection.setUseCaches(false);
                return httpsURLConnection;
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
            }
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setUseCaches(false);
        return httpURLConnection;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0099: MOVE (r0 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:34:0x0098 */
    private void OooO00o(String str, String str2, boolean z) throws Throwable {
        HttpURLConnection httpURLConnectionOooO00o;
        OutputStream outputStream;
        InputStream inputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        int responseCode;
        InputStream errorStream;
        BufferedOutputStream bufferedOutputStream3 = null;
        try {
            try {
                httpURLConnectionOooO00o = OooO00o(str);
                try {
                    httpURLConnectionOooO00o.setInstanceFollowRedirects(false);
                    httpURLConnectionOooO00o.setRequestProperty("Content-Type", "application/x-protobuf");
                    httpURLConnectionOooO00o.setDoOutput(true);
                    httpURLConnectionOooO00o.setRequestMethod("POST");
                    httpURLConnectionOooO00o.setConnectTimeout(30000);
                    httpURLConnectionOooO00o.setReadTimeout(30000);
                    outputStream = httpURLConnectionOooO00o.getOutputStream();
                    try {
                        bufferedOutputStream2 = new BufferedOutputStream(outputStream);
                        try {
                            bufferedOutputStream2.write(str2.getBytes());
                            bufferedOutputStream2.flush();
                            responseCode = httpURLConnectionOooO00o.getResponseCode();
                            if (!z && oOO0000.OooO00o(responseCode)) {
                                String strOooO00o = oOO0000.OooO00o(httpURLConnectionOooO00o, str);
                                if (!TextUtils.isEmpty(strOooO00o)) {
                                    OooO00o(bufferedOutputStream2, outputStream, null, httpURLConnectionOooO00o);
                                    OooO00o(strOooO00o, str2, true);
                                    OooO00o(bufferedOutputStream2, outputStream, null, httpURLConnectionOooO00o);
                                    return;
                                }
                            }
                            try {
                                errorStream = httpURLConnectionOooO00o.getInputStream();
                            } catch (FileNotFoundException unused) {
                                errorStream = httpURLConnectionOooO00o.getErrorStream();
                            }
                        } catch (IOException e) {
                            e = e;
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        throw new ooo0o(e);
                    } catch (Exception e4) {
                        e = e4;
                        throw new ooo0o(e);
                    } catch (Throwable th) {
                        th = th;
                        inputStream = null;
                        OooO00o(bufferedOutputStream3, outputStream, inputStream, httpURLConnectionOooO00o);
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                } catch (Exception e6) {
                    e = e6;
                } catch (Throwable th2) {
                    th = th2;
                    outputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
                bufferedOutputStream3 = bufferedOutputStream;
            }
            try {
                byte[] bArrOooO00o = OooO00o(errorStream);
                errorStream.close();
                new String(bArrOooO00o, "UTF-8");
                if (oOo0000O.OooO00o() && (responseCode < 200 || responseCode >= 300)) {
                    throw new ooo0o(responseCode + "");
                }
                OooO00o(bufferedOutputStream2, outputStream, null, httpURLConnectionOooO00o);
            } catch (IOException e7) {
                e = e7;
                throw new ooo0o(e);
            } catch (Exception e8) {
                e = e8;
                throw new ooo0o(e);
            } catch (Throwable th4) {
                bufferedOutputStream3 = bufferedOutputStream2;
                inputStream = errorStream;
                th = th4;
                OooO00o(bufferedOutputStream3, outputStream, inputStream, httpURLConnectionOooO00o);
                throw th;
            }
        } catch (IOException e9) {
            e = e9;
        } catch (Exception e10) {
            e = e10;
        } catch (Throwable th5) {
            th = th5;
            httpURLConnectionOooO00o = null;
            outputStream = null;
        }
    }

    private void OooO00o(BufferedOutputStream bufferedOutputStream, OutputStream outputStream, InputStream inputStream, HttpURLConnection httpURLConnection) {
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.close();
            } catch (Exception e) {
                oOo0000O.OooO0O0(OooO00o, e.getMessage());
            }
        }
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Exception e2) {
                oOo0000O.OooO0O0(OooO00o, e2.getMessage());
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e3) {
                oOo0000O.OooO0O0(OooO00o, e3.getMessage());
            }
        }
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e4) {
                oOo0000O.OooO0O0(OooO00o, e4.getMessage());
            }
        }
    }
}
