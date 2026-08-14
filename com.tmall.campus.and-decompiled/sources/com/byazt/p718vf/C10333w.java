package com.byazt.p718vf;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.jkh.C8529vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.unionpay.tsmservice.mini.data.Constant;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.HttpsURLConnection;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.vf.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 16, 80})
public class C10333w {

    /* JADX INFO: renamed from: a */
    public final C10332vf f46941a;

    /* JADX INFO: renamed from: vf */
    public final Context f46945vf;

    /* JADX INFO: renamed from: t */
    public boolean f46944t = false;

    /* JADX INFO: renamed from: dt */
    public int f46942dt = 0;

    /* JADX INFO: renamed from: i */
    public int f46943i = -3;

    /* JADX INFO: renamed from: com.byazt.vf.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 16, 480})
    public static final class vf {
        /* JADX INFO: renamed from: vf */
        public static String m50489vf(int i) {
            switch (i) {
                case 200:
                    return "200_但取号失败";
                case 102101:
                    return "无网络状态";
                case 102102:
                    return "网络异常";
                case 102103:
                    return "预取号只开WiFi";
                case 102203:
                    return "输入参数错误";
                case 102204:
                    return "崩溃错误";
                case 102508:
                    return "数据网络切换失败";
                case 200010:
                    return "imsi获取失败或者没有sim卡，预取号失败";
                case 200050:
                    return "EOF异常";
                default:
                    return "wifi取号失败....";
            }
        }
    }

    public C10333w(Context context, C10332vf c10332vf) {
        this.f46945vf = context;
        this.f46941a = c10332vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m50481vf(String str, InterfaceC10331t interfaceC10331t) {
        if (interfaceC10331t == null) {
            return;
        }
        boolean zM50457vf = C10329i.m50457vf(this.f46945vf);
        this.f46942dt = C10329i.m50456vf(this.f46945vf, zM50457vf);
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("headers");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("params");
            Map<String, List<String>> mapM50474vf = m50474vf(jSONObjectOptJSONObject);
            String upperCase = jSONObject.optString("method").toUpperCase();
            String strOptString = jSONObject.optString("url");
            this.f46941a.m50472vf("method", upperCase);
            this.f46941a.m50472vf("url", strOptString);
            this.f46943i = jSONObject.optInt("operType");
            try {
                if (m50480vf(zM50457vf, this.f46941a, interfaceC10331t)) {
                    if (this.f46944t) {
                        m50479vf(mapM50474vf, jSONObjectOptJSONObject2, interfaceC10331t);
                    } else {
                        m50476vf(null, mapM50474vf, jSONObjectOptJSONObject2, interfaceC10331t);
                    }
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                interfaceC10331t.mo50466vf(false, this.f46942dt, 102204, vf.m50489vf(102204), null, null);
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            interfaceC10331t.mo50466vf(false, this.f46942dt, 102203, vf.m50489vf(102203), null, null);
        }
    }

    /* JADX INFO: renamed from: vf */
    private Map<String, List<String>> m50474vf(JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                List list = (List) map.get(next);
                if (list == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(strOptString);
                    map.put(next, arrayList);
                } else {
                    list.add(strOptString);
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return map;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m50480vf(boolean z, C10332vf c10332vf, InterfaceC10331t interfaceC10331t) {
        c10332vf.m50471vf("networktype", this.f46942dt);
        C8826qa.m41136vf("transmit_business", "preCheck networkType:" + this.f46942dt);
        String packageName = this.f46945vf.getPackageName();
        String strM50454vf = C10327a.m50454vf(C10328dt.m50455vf(this.f46945vf, packageName));
        c10332vf.m50472vf("apppackage", packageName);
        c10332vf.m50472vf("appsign", strM50454vf);
        int i = this.f46942dt;
        if (i == 3) {
            this.f46944t = true;
        }
        if (!z) {
            interfaceC10331t.mo50466vf(false, i, 200010, vf.m50489vf(200010), null, null);
            return false;
        }
        if (i == 0) {
            interfaceC10331t.mo50466vf(false, i, 102101, vf.m50489vf(102101), null, null);
            return false;
        }
        if (i != 2) {
            return true;
        }
        interfaceC10331t.mo50466vf(false, i, 102103, vf.m50489vf(102103), null, null);
        return false;
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: vf */
    private void m50479vf(final Map<String, List<String>> map, final JSONObject jSONObject, final InterfaceC10331t interfaceC10331t) {
        C8826qa.m41136vf("transmit_business", "wifiSwitchAndDoRequest");
        final a aVarM50484vf = a.m50484vf(this.f46945vf);
        a.m50484vf(this.f46945vf).m50488vf(new ConnectivityManager.NetworkCallback() { // from class: com.byazt.vf.w.1

            /* JADX INFO: renamed from: w */
            public final AtomicBoolean f46951w = new AtomicBoolean(false);

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) throws Throwable {
                C8826qa.m41136vf("transmit_business", "wifiSwitchAndDoRequest onAvailable:".concat(String.valueOf(network)));
                if (this.f46951w.getAndSet(true) || network == null) {
                    return;
                }
                C10333w.this.m50476vf(network, map, jSONObject, interfaceC10331t);
                aVarM50484vf.m50487vf(1000L);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                C8826qa.m41136vf("transmit_business", "wifiSwitchAndDoRequest onUnavailable");
                interfaceC10331t.mo50466vf(false, C10333w.this.f46942dt, 102508, vf.m50489vf(102508), null, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50476vf(Network network, Map<String, List<String>> map, JSONObject jSONObject, InterfaceC10331t interfaceC10331t) throws Throwable {
        String strM50470vf = this.f46941a.m50470vf("url");
        String strM50470vf2 = this.f46941a.m50470vf("method");
        C10330mj c10330mj = new C10330mj(strM50470vf, strM50470vf2, map, jSONObject);
        c10330mj.m50464vf(this.f46941a.m50470vf("apppackage"));
        c10330mj.m50460a(this.f46941a.m50470vf("appsign"));
        if ("get".equalsIgnoreCase(strM50470vf2)) {
            c10330mj.m50465vf("Content-Type", "application/x-www-form-urlencoded");
        }
        try {
            C8529vf.m39114vf(c10330mj, this.f46941a.m50469a("networktype"), this.f46941a.m50470vf("apppackage"), this.f46943i);
            m50475vf(network, c10330mj, interfaceC10331t);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x023c  */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.byazt.vf.w] */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.byazt.vf.t] */
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m50475vf(Network network, C10330mj c10330mj, InterfaceC10331t interfaceC10331t) throws Throwable {
        StringBuilder sb;
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream;
        OutputStream outputStream2;
        OutputStream outputStream3;
        int i;
        OutputStream outputStream4;
        int responseCode;
        OutputStream outputStream5;
        ?? r12;
        ?? r122;
        HttpsURLConnection httpsURLConnection2;
        InputStream inputStream;
        InputStream inputStream2;
        C8826qa.m41136vf("transmit_business", "doRealTransmitRequest: " + c10330mj.m50459a());
        SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            URL url = new URL(c10330mj.m50459a());
            if (network != null) {
                httpsURLConnection2 = (HttpsURLConnection) network.openConnection(url);
            } else {
                httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
            }
            httpsURLConnection = httpsURLConnection2;
            try {
                Map<String, List<String>> mapM50463vf = c10330mj.m50463vf();
                if (mapM50463vf != null) {
                    for (String str : mapM50463vf.keySet()) {
                        List<String> list = mapM50463vf.get(str);
                        if (list != null) {
                            Iterator<String> it = list.iterator();
                            while (it.hasNext()) {
                                httpsURLConnection.addRequestProperty(str, it.next());
                            }
                        }
                    }
                }
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setInstanceFollowRedirects(false);
                httpsURLConnection.setConnectTimeout(5000);
                httpsURLConnection.setReadTimeout(5000);
                httpsURLConnection.setDefaultUseCaches(false);
                httpsURLConnection.setRequestMethod(c10330mj.m50461dt());
                if (c10330mj.m50461dt().equalsIgnoreCase(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST)) {
                    C8826qa.m41136vf("transmit_business", "doRealTransmitRequest params:" + c10330mj.m50462t());
                    httpsURLConnection.setDoOutput(true);
                    outputStream = httpsURLConnection.getOutputStream();
                    try {
                        outputStream.write(c10330mj.m50462t().getBytes(SymbolExpUtil.CHARSET_UTF8));
                        outputStream.flush();
                    } catch (IOException e) {
                        e = e;
                        sb = null;
                        outputStream3 = null;
                        responseCode = -1;
                        outputStream5 = outputStream3;
                        r122 = outputStream3;
                        try {
                            C8826qa.m41125dt("transmit_business", "doRealTransmitRequest e: " + e.toString());
                            C8826qa.m41139vf(e);
                            int i2 = e instanceof EOFException ? 200050 : 102102;
                            m50478vf(outputStream);
                            m50478vf(outputStream5);
                            if (httpsURLConnection != null) {
                            }
                            interfaceC10331t.mo50466vf(false, this.f46942dt, i2, TextUtils.isEmpty(null) ? vf.m50489vf(i2) : null, r122, TextUtils.isEmpty(sb) ? "" : sb.toString());
                        } catch (Throwable th) {
                            th = th;
                            i = responseCode;
                            outputStream4 = outputStream5;
                            r12 = r122;
                            m50478vf(outputStream);
                            m50478vf(outputStream4);
                            if (httpsURLConnection != null) {
                            }
                            interfaceC10331t.mo50466vf(false, this.f46942dt, i, TextUtils.isEmpty(null) ? vf.m50489vf(i) : null, r12, TextUtils.isEmpty(sb) ? "" : sb.toString());
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sb = null;
                        outputStream2 = null;
                        i = -1;
                        outputStream4 = outputStream2;
                        r12 = outputStream2;
                        m50478vf(outputStream);
                        m50478vf(outputStream4);
                        if (httpsURLConnection != null) {
                        }
                        interfaceC10331t.mo50466vf(false, this.f46942dt, i, TextUtils.isEmpty(null) ? vf.m50489vf(i) : null, r12, TextUtils.isEmpty(sb) ? "" : sb.toString());
                        throw th;
                    }
                } else {
                    outputStream = null;
                }
                responseCode = httpsURLConnection.getResponseCode();
                try {
                    Map<String, List<String>> headerFields = httpsURLConnection.getHeaderFields();
                    try {
                        InputStream inputStream3 = httpsURLConnection.getInputStream();
                        try {
                            byte[] bArr = new byte[2048];
                            StringBuilder sb2 = new StringBuilder();
                            while (true) {
                                try {
                                    try {
                                        int i3 = inputStream3.read(bArr);
                                        if (i3 <= 0) {
                                            break;
                                        } else {
                                            sb2.append(new String(bArr, 0, i3, SymbolExpUtil.CHARSET_UTF8));
                                        }
                                    } catch (IOException e2) {
                                        e = e2;
                                        sb = sb2;
                                        inputStream2 = inputStream3;
                                        r122 = headerFields;
                                        outputStream5 = inputStream2;
                                        C8826qa.m41125dt("transmit_business", "doRealTransmitRequest e: " + e.toString());
                                        C8826qa.m41139vf(e);
                                        int i22 = e instanceof EOFException ? 200050 : 102102;
                                        m50478vf(outputStream);
                                        m50478vf(outputStream5);
                                        if (httpsURLConnection != null) {
                                            httpsURLConnection.disconnect();
                                        }
                                        interfaceC10331t.mo50466vf(false, this.f46942dt, i22, TextUtils.isEmpty(null) ? vf.m50489vf(i22) : null, r122, TextUtils.isEmpty(sb) ? "" : sb.toString());
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    sb = sb2;
                                    inputStream = inputStream3;
                                    i = responseCode;
                                    r12 = headerFields;
                                    outputStream4 = inputStream;
                                    m50478vf(outputStream);
                                    m50478vf(outputStream4);
                                    if (httpsURLConnection != null) {
                                        httpsURLConnection.disconnect();
                                    }
                                    interfaceC10331t.mo50466vf(false, this.f46942dt, i, TextUtils.isEmpty(null) ? vf.m50489vf(i) : null, r12, TextUtils.isEmpty(sb) ? "" : sb.toString());
                                    throw th;
                                }
                            }
                            String string = sb2.toString();
                            if (!TextUtils.isEmpty(string)) {
                                if (string.contains("getNewUnicomPhone") || string.contains("getTelecomPhone")) {
                                    if ((string.contains("\"result\":0") || string.contains("\"result\":\"0\"")) && string.contains("\"data\":")) {
                                        z = true;
                                        string = "取号成功";
                                    } else {
                                        string = string.contains("getNewUnicomPhone") ? "联通取号失败" : "电信取号失败";
                                    }
                                } else {
                                    try {
                                        JSONObject jSONObject = new JSONObject(sb2.toString());
                                        String string2 = jSONObject.getString(Constant.KEY_RESULT_CODE);
                                        if (string2 == null || !string2.equals("103000")) {
                                            string = jSONObject.getString("desc");
                                        } else {
                                            z = true;
                                            string = "取号成功";
                                        }
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            m50478vf(outputStream);
                            m50478vf(inputStream3);
                            httpsURLConnection.disconnect();
                            interfaceC10331t.mo50466vf(z, this.f46942dt, responseCode, TextUtils.isEmpty(string) ? vf.m50489vf(responseCode) : string, headerFields, TextUtils.isEmpty(sb2) ? "" : sb2.toString());
                        } catch (IOException e3) {
                            e = e3;
                            sb = null;
                            inputStream2 = inputStream3;
                        } catch (Throwable th4) {
                            th = th4;
                            sb = null;
                            inputStream = inputStream3;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        sb = null;
                        inputStream2 = null;
                    } catch (Throwable th5) {
                        th = th5;
                        sb = null;
                        inputStream = null;
                    }
                } catch (IOException e5) {
                    e = e5;
                    sb = null;
                    outputStream5 = null;
                    r122 = 0;
                } catch (Throwable th6) {
                    th = th6;
                    sb = null;
                    outputStream5 = null;
                    r122 = 0;
                    i = responseCode;
                    outputStream4 = outputStream5;
                    r12 = r122;
                    m50478vf(outputStream);
                    m50478vf(outputStream4);
                    if (httpsURLConnection != null) {
                    }
                    interfaceC10331t.mo50466vf(false, this.f46942dt, i, TextUtils.isEmpty(null) ? vf.m50489vf(i) : null, r12, TextUtils.isEmpty(sb) ? "" : sb.toString());
                    throw th;
                }
            } catch (IOException e6) {
                e = e6;
                sb = null;
                outputStream = null;
                outputStream3 = outputStream;
                responseCode = -1;
                outputStream5 = outputStream3;
                r122 = outputStream3;
                C8826qa.m41125dt("transmit_business", "doRealTransmitRequest e: " + e.toString());
                C8826qa.m41139vf(e);
                int i222 = e instanceof EOFException ? 200050 : 102102;
                m50478vf(outputStream);
                m50478vf(outputStream5);
                if (httpsURLConnection != null) {
                }
                interfaceC10331t.mo50466vf(false, this.f46942dt, i222, TextUtils.isEmpty(null) ? vf.m50489vf(i222) : null, r122, TextUtils.isEmpty(sb) ? "" : sb.toString());
            } catch (Throwable th7) {
                th = th7;
                sb = null;
                outputStream = null;
                outputStream2 = outputStream;
                i = -1;
                outputStream4 = outputStream2;
                r12 = outputStream2;
                m50478vf(outputStream);
                m50478vf(outputStream4);
                if (httpsURLConnection != null) {
                }
                interfaceC10331t.mo50466vf(false, this.f46942dt, i, TextUtils.isEmpty(null) ? vf.m50489vf(i) : null, r12, TextUtils.isEmpty(sb) ? "" : sb.toString());
                throw th;
            }
        } catch (IOException e7) {
            e = e7;
            sb = null;
            httpsURLConnection = null;
            outputStream = null;
        } catch (Throwable th8) {
            th = th8;
            sb = null;
            httpsURLConnection = null;
            outputStream = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50478vf(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.vf.w$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 16, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM})
    public static class a {

        /* JADX INFO: renamed from: i */
        public static volatile a f46952i;

        /* JADX INFO: renamed from: a */
        public Network f46953a;

        /* JADX INFO: renamed from: dt */
        public boolean f46954dt;

        /* JADX INFO: renamed from: mj */
        public final Runnable f46955mj = new Runnable() { // from class: com.byazt.vf.w.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.this.m50486vf();
            }
        };

        /* JADX INFO: renamed from: t */
        public ConnectivityManager.NetworkCallback f46956t;

        /* JADX INFO: renamed from: vf */
        public ConnectivityManager f46957vf;

        /* JADX INFO: renamed from: w */
        public Handler f46958w;

        private a(Context context) {
            try {
                this.f46957vf = (ConnectivityManager) context.getSystemService("connectivity");
                this.f46958w = new Handler(Looper.getMainLooper());
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }

        /* JADX INFO: renamed from: vf */
        public static a m50484vf(Context context) {
            if (f46952i == null) {
                synchronized (a.class) {
                    try {
                        if (f46952i == null) {
                            f46952i = new a(context);
                        }
                    } finally {
                    }
                }
            }
            return f46952i;
        }

        @TargetApi(21)
        /* JADX INFO: renamed from: vf */
        public void m50488vf(final ConnectivityManager.NetworkCallback networkCallback) {
            NetworkInfo networkInfo;
            this.f46958w.removeCallbacks(this.f46955mj);
            ConnectivityManager connectivityManager = this.f46957vf;
            if (connectivityManager == null) {
                C8826qa.m41136vf("transmit_business", "forceNet mConnectivityManager is null");
                return;
            }
            Network network = this.f46953a;
            if (network != null && !this.f46954dt && (networkInfo = connectivityManager.getNetworkInfo(network)) != null && networkInfo.isAvailable()) {
                C8826qa.m41136vf("transmit_business", "forceNet reuse network");
                networkCallback.onAvailable(this.f46953a);
                return;
            }
            ConnectivityManager.NetworkCallback networkCallback2 = this.f46956t;
            if (networkCallback2 != null) {
                try {
                    this.f46957vf.unregisterNetworkCallback(networkCallback2);
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                    this.f46956t = null;
                }
                C8826qa.m41136vf("transmit_business", "forceNet clear");
            }
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addTransportType(0).build();
            ConnectivityManager.NetworkCallback networkCallback3 = new ConnectivityManager.NetworkCallback() { // from class: com.byazt.vf.w.a.1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network2) {
                    try {
                        if (a.this.f46957vf.getNetworkCapabilities(network2).hasTransport(0)) {
                            a.this.f46953a = network2;
                            networkCallback.onAvailable(network2);
                            a.this.f46954dt = false;
                        } else {
                            C8826qa.m41136vf("transmit_business", "forceNet check fail...");
                            a.this.f46953a = null;
                            networkCallback.onAvailable(null);
                            a.this.f46954dt = true;
                        }
                    } catch (Exception e2) {
                        C8826qa.m41139vf(e2);
                        networkCallback.onAvailable(null);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network2) {
                    a.this.f46954dt = true;
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onUnavailable() {
                    super.onUnavailable();
                    networkCallback.onUnavailable();
                }
            };
            this.f46956t = networkCallback3;
            this.f46957vf.requestNetwork(networkRequestBuild, networkCallback3, 5000);
        }

        /* JADX INFO: renamed from: vf */
        public void m50487vf(long j) {
            this.f46958w.postDelayed(this.f46955mj, j);
        }

        /* JADX INFO: renamed from: vf */
        public void m50486vf() {
            if (this.f46957vf == null) {
                return;
            }
            try {
                if (this.f46956t == null) {
                    return;
                }
                C8826qa.m41136vf("transmit_business", "unregisterNetwork");
                this.f46957vf.unregisterNetworkCallback(this.f46956t);
                this.f46956t = null;
                this.f46953a = null;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }
}
