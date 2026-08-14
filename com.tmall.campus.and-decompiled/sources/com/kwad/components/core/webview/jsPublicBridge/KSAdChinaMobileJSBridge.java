package com.kwad.components.core.webview.jsPublicBridge;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.Keep;
import androidx.core.content.ContextCompat;
import com.kuaishou.weapon.p887p0.C12995g;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1100a.C14536b;
import com.kwad.sdk.core.p1100a.C14537c;
import com.kwad.sdk.core.p1100a.C14541g;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.SystemUtil;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes5.dex */
public class KSAdChinaMobileJSBridge {
    private static int aoN = 5000;
    private static final List<String> aoO = Arrays.asList("46000", "46002", "46007", "46004");
    private static final List<String> aoP = Arrays.asList("46003", "46005", "46011");
    private static final List<String> aoQ = Arrays.asList("46001", "46006", "46009");
    private WebView ade;
    private ConnectivityManager aoL;
    private TelephonyManager aoM;
    private Context mContext;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String[] m64986b(KSAdChinaMobileJSBridge kSAdChinaMobileJSBridge) {
        return m64996yn();
    }

    public enum OperatorType {
        CHINA_MOBILE(1),
        CHINA_TELECOM(2),
        CHINA_UNICOM(3),
        NO_PHONE_NUMBER_ACCESS_PERMISSION_UNDER_WIFI(-1),
        DATA_NOT_OPENED(-2),
        FAIL(-3);

        public final int value;

        OperatorType(int i) {
            this.value = i;
        }
    }

    public KSAdChinaMobileJSBridge(WebView webView) {
        this.ade = webView;
        try {
            Context context = ServiceProvider.getContext();
            this.mContext = context;
            this.aoL = (ConnectivityManager) context.getSystemService("connectivity");
            this.aoM = (TelephonyManager) this.mContext.getSystemService("phone");
            C14994c.m68247d("KSAdChinaMobileJSBridge", "init KSAdChinaMobileJSBridge succeed");
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    @JavascriptInterface
    @Keep
    public void ksadGetPhoneNumber(String str) {
        if (!SystemUtil.m70673b(this.mContext, C12995g.f54641b)) {
            m64994t(-1, "无网络权限");
            return;
        }
        try {
            C14994c.m68247d("KSAdChinaMobileJSBridge", "ksadGetPhoneNumber called, data:" + str);
            int type = this.aoL.getActiveNetworkInfo().getType();
            if (type == 0) {
                m64987bv(str);
                return;
            }
            boolean z = true;
            if (type == 1) {
                boolean z2 = 1 != this.aoM.getSimState();
                if (ContextCompat.checkSelfPermission(this.mContext, "android.permission.CHANGE_NETWORK_STATE") != 0) {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(this.aoM.isDataEnabled());
                if (z2 && z && boolValueOf.booleanValue()) {
                    m64987bv(str);
                    return;
                }
                if (!z2) {
                    m64994t(-1, "sim卡不可用");
                } else if (!z) {
                    m64994t(-1, "无网络切换权限");
                } else {
                    if (boolValueOf.booleanValue()) {
                        return;
                    }
                    m64994t(-1, "移动数据未打开");
                }
            }
        } catch (Exception e) {
            m64994t(-5, e.toString());
        }
    }

    @JavascriptInterface
    @Keep
    public int ksadGetOperJudge() {
        try {
            C14994c.m68247d("KSAdChinaMobileJSBridge", "ksadGetOperJudge called");
            String simOperator = this.aoM.getSimOperator();
            if (aoO.contains(simOperator)) {
                return OperatorType.CHINA_MOBILE.value;
            }
            if (aoP.contains(simOperator)) {
                return OperatorType.CHINA_TELECOM.value;
            }
            if (aoQ.contains(simOperator)) {
                return OperatorType.CHINA_UNICOM.value;
            }
            C14994c.m68247d("KSAdChinaMobileJSBridge", "ksadGetOperJudge operator:" + simOperator + " not in list");
            return OperatorType.FAIL.value;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return OperatorType.FAIL.value;
        }
    }

    /* JADX INFO: renamed from: bv */
    private void m64987bv(String str) {
        try {
            Map<String, String> jSON2MapString = C15548ac.parseJSON2MapString(str);
            String str2 = jSON2MapString.get("url");
            if (str2.isEmpty()) {
                m64994t(-2, "url参数为空");
                return;
            }
            final URL url = new URL(str2);
            final String strM64991bz = m64991bz(jSON2MapString.get("method"));
            if (strM64991bz.isEmpty()) {
                m64994t(-2, "method参数为空");
                return;
            }
            jSON2MapString.get("operType");
            String str3 = jSON2MapString.get("headers");
            if (str3.isEmpty()) {
                m64994t(-2, "headers参数为空");
                return;
            }
            final Map<String, String> jSON2MapString2 = C15548ac.parseJSON2MapString(str3);
            final String str4 = jSON2MapString.get("params");
            if (str4.isEmpty()) {
                m64994t(-2, "params参数为空");
                return;
            }
            this.aoL.requestNetwork(new NetworkRequest.Builder().addCapability(12).addTransportType(0).build(), new ConnectivityManager.NetworkCallback() { // from class: com.kwad.components.core.webview.jsPublicBridge.KSAdChinaMobileJSBridge.1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onAvailable(final Network network) {
                    new Thread(new Runnable() { // from class: com.kwad.components.core.webview.jsPublicBridge.KSAdChinaMobileJSBridge.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (!KSAdChinaMobileJSBridge.this.aoL.getNetworkCapabilities(network).hasTransport(0)) {
                                    KSAdChinaMobileJSBridge.this.m64994t(-1, "network 移动数据未打开");
                                    return;
                                }
                                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) network.openConnection(url);
                                httpsURLConnection.setConnectTimeout(KSAdChinaMobileJSBridge.aoN);
                                httpsURLConnection.setReadTimeout(KSAdChinaMobileJSBridge.aoN);
                                httpsURLConnection.setRequestMethod(strM64991bz);
                                for (Map.Entry entry : jSON2MapString2.entrySet()) {
                                    httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                }
                                HashMap map = new HashMap();
                                String[] strArrM64986b = KSAdChinaMobileJSBridge.m64986b(KSAdChinaMobileJSBridge.this);
                                map.put("ipv4List", strArrM64986b[0]);
                                map.put("ipv6List", strArrM64986b[1]);
                                map.put("networkType", String.valueOf(KSAdChinaMobileJSBridge.this.m64995ym()));
                                map.put("packageName", ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getAppName());
                                String[] strArrM64990by = KSAdChinaMobileJSBridge.this.m64990by(C15548ac.parseMap2JSON(map).toString());
                                if (!strArrM64990by[0].isEmpty() && !strArrM64990by[1].isEmpty()) {
                                    httpsURLConnection.setRequestProperty("sdkSecret", strArrM64990by[0]);
                                    httpsURLConnection.setRequestProperty("sdkData", strArrM64990by[1]);
                                    if (strM64991bz.equals("POST")) {
                                        httpsURLConnection.setDoOutput(true);
                                        httpsURLConnection.setRequestProperty("Charset", "UTF-8");
                                        httpsURLConnection.setRequestProperty("Content-Type", "application/json");
                                        OutputStream outputStream = httpsURLConnection.getOutputStream();
                                        outputStream.write(str4.getBytes());
                                        outputStream.close();
                                    } else {
                                        httpsURLConnection.setDoOutput(false);
                                    }
                                    int responseCode = httpsURLConnection.getResponseCode();
                                    if (responseCode != 200) {
                                        KSAdChinaMobileJSBridge.this.m64994t(responseCode, httpsURLConnection.getErrorStream().toString());
                                        return;
                                    }
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream(), "UTF-8"));
                                    String str5 = "";
                                    while (true) {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            bufferedReader.close();
                                            KSAdChinaMobileJSBridge.this.m64988bw(str5);
                                            KSAdChinaMobileJSBridge.this.aoL.unregisterNetworkCallback(this);
                                            return;
                                        }
                                        str5 = str5 + line;
                                    }
                                }
                            } catch (Exception e) {
                                C14994c.printStackTraceOnly(e);
                                KSAdChinaMobileJSBridge.this.m64994t(-5, e.getMessage());
                            }
                        }
                    }).start();
                }
            });
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            m64994t(-5, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bw */
    public void m64988bw(String str) {
        final String str2 = String.format(Locale.US, "javascript:window.receiveNetworkSwitch({data:\"%s\", netType:%d})", m64989bx(str), Integer.valueOf(m64995ym()));
        this.ade.post(new Runnable() { // from class: com.kwad.components.core.webview.jsPublicBridge.KSAdChinaMobileJSBridge.2
            @Override // java.lang.Runnable
            public final void run() {
                C14994c.m68247d("KSAdChinaMobileJSBridge", "jsSuccessCall: " + str2);
                KSAdChinaMobileJSBridge.this.ade.evaluateJavascript(str2, null);
            }
        });
    }

    /* JADX INFO: renamed from: bx */
    private static String m64989bx(String str) {
        if (str == null) {
            return null;
        }
        return str.replace("\"", "\\\"");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m64994t(int i, String str) {
        final String str2 = String.format(Locale.US, "javascript:window.receiveNetworkSwitch({resultCode: %d, desc: %s})", Integer.valueOf(i), str);
        this.ade.post(new Runnable() { // from class: com.kwad.components.core.webview.jsPublicBridge.KSAdChinaMobileJSBridge.3
            @Override // java.lang.Runnable
            public final void run() {
                C14994c.m68247d("KSAdChinaMobileJSBridge", "jsFailCall: " + str2);
                KSAdChinaMobileJSBridge.this.ade.evaluateJavascript(str2, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: by */
    public String[] m64990by(String str) {
        String[] strArr = new String[2];
        try {
            String strM68172KX = C14969e.m68172KX();
            C14994c.m68247d("KSAdChinaMobileJSBridge", "public key is " + strM68172KX);
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            C14994c.m68247d("KSAdChinaMobileJSBridge", "aesKey: " + bArr);
            byte[] bArrEncode = C14537c.m67038LN().encode(C14541g.m67050e(bArr, strM68172KX));
            Charset charset = StandardCharsets.UTF_8;
            String str2 = new String(bArrEncode, charset);
            C14994c.m68247d("KSAdChinaMobileJSBridge", "sdkScret: " + str2);
            String str3 = new String(C14537c.m67038LN().encode(C14536b.m67037d(bArr, str)), charset);
            C14994c.m68247d("KSAdChinaMobileJSBridge", "sdkData: " + str3);
            strArr[0] = str2;
            strArr[1] = str3;
        } catch (Exception e) {
            m64994t(-3, e.getMessage());
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ym */
    public int m64995ym() {
        try {
            if (this.aoL == null) {
                return -1;
            }
            boolean zIsDataEnabled = this.aoM.isDataEnabled();
            boolean zIsWifiConnected = C15562aq.isWifiConnected(this.mContext);
            if (zIsDataEnabled && zIsWifiConnected) {
                return 3;
            }
            if (zIsDataEnabled) {
                return 1;
            }
            return zIsWifiConnected ? 2 : -1;
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
            return -1;
        }
    }

    /* JADX INFO: renamed from: yn */
    private static String[] m64996yn() {
        String[] strArr = {"", ""};
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (!networkInterfaceNextElement.getName().toLowerCase().contains("wlan")) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if (!inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
                            String hostAddress = inetAddressNextElement.getHostAddress();
                            if (!TextUtils.isEmpty(hostAddress)) {
                                if (inetAddressNextElement instanceof Inet6Address) {
                                    sb.append(hostAddress);
                                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                                } else if (inetAddressNextElement instanceof Inet4Address) {
                                    sb2.append(hostAddress);
                                    sb2.append(SymbolExpUtil.SYMBOL_COMMA);
                                }
                            }
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(sb)) {
                sb = sb.delete(sb.length() - 1, sb.length());
            }
            if (!TextUtils.isEmpty(sb2)) {
                sb2 = sb2.delete(sb2.length() - 1, sb2.length());
            }
            strArr[0] = sb2.toString();
            strArr[1] = sb.toString();
            C14994c.m68247d("KSAdChinaMobileJSBridge", "ipv4List: " + strArr[0]);
            C14994c.m68247d("KSAdChinaMobileJSBridge", "ipv6List: " + strArr[1]);
        } catch (Exception unused) {
        }
        return strArr;
    }

    /* JADX INFO: renamed from: bz */
    private static String m64991bz(String str) {
        if (str.equals(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST)) {
            return "POST";
        }
        return str.equals("get") ? "GET" : str;
    }
}
