package android.taobao.windvane.jsbridge.api;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import anet.channel.status.NetworkStatusHelper;
import com.taobao.accs.utl.UtilityImpl;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVNetwork extends WVApiPlugin {
    public final int NETWORK_TYPE_GPRS = 1;
    public final int NETWORK_TYPE_EDGE = 2;
    public final int NETWORK_TYPE_UMTS = 3;
    public final int NETWORK_TYPE_CDMA = 4;
    public final int NETWORK_TYPE_EVDO_0 = 5;
    public final int NETWORK_TYPE_EVDO_A = 6;
    public final int NETWORK_TYPE_1xRTT = 7;
    public final int NETWORK_TYPE_HSDPA = 8;
    public final int NETWORK_TYPE_HSUPA = 9;
    public final int NETWORK_TYPE_HSPA = 10;
    public final int NETWORK_TYPE_IDEN = 11;
    public final int NETWORK_TYPE_EVDO_B = 12;
    public final int NETWORK_TYPE_LTE = 13;
    public final int NETWORK_TYPE_EHRPD = 14;
    public final int NETWORK_TYPE_HSPAP = 15;
    public final int NETWORK_TYPE_GSM = 16;
    public final int NETWORK_TYPE_NR = 20;

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"getNetworkType".equals(str)) {
            return false;
        }
        getNetworkType(str2, wVCallBackContext);
        return true;
    }

    public final void getNetworkType(String str, WVCallBackContext wVCallBackContext) {
        boolean zOptBoolean;
        boolean zOptBoolean2;
        NetworkInfo activeNetworkInfo;
        WVResult wVResult = new WVResult();
        try {
            JSONObject jSONObject = new JSONObject(str);
            zOptBoolean = jSONObject.optBoolean("wifiStatus", false);
            try {
                zOptBoolean2 = jSONObject.optBoolean("wifiList", false);
            } catch (Exception unused) {
                zOptBoolean2 = false;
            }
        } catch (Exception unused2) {
            zOptBoolean = false;
        }
        if (zOptBoolean) {
            try {
                WifiInfo connectionInfo = ((WifiManager) this.mContext.getSystemService(UtilityImpl.NET_TYPE_WIFI)).getConnectionInfo();
                if (connectionInfo != null) {
                    String ssid = connectionInfo.getSSID();
                    if (ssid.startsWith("\"") && ssid.endsWith("\"")) {
                        ssid = ssid.substring(1, ssid.length() - 1);
                    }
                    wVResult.addData("ssid", ssid);
                    wVResult.addData("bssid", connectionInfo.getBSSID());
                }
            } catch (Throwable unused3) {
            }
        }
        if (zOptBoolean2) {
            try {
                WifiManager wifiManager = (WifiManager) this.mContext.getSystemService(UtilityImpl.NET_TYPE_WIFI);
                wifiManager.startScan();
                JSONArray jSONArray = new JSONArray();
                List<ScanResult> scanResults = wifiManager.getScanResults();
                for (int i = 0; i < scanResults.size(); i++) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("ssid", scanResults.get(i).SSID);
                    jSONObject2.put("bssid", scanResults.get(i).BSSID);
                    jSONArray.put(jSONObject2);
                }
                wVResult.addData("wifiList", jSONArray);
            } catch (Throwable unused4) {
            }
        }
        WVCommonConfig.getInstance();
        if (WVCommonConfig.commonConfig.open5GAdapter) {
            try {
                NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
                String networkSubType = NetworkStatusHelper.getNetworkSubType();
                switch (C01581.$SwitchMap$anet$channel$status$NetworkStatusHelper$NetworkStatus[status.ordinal()]) {
                    case 1:
                        wVResult.addData("type", "NONE");
                        break;
                    case 2:
                        wVResult.addData("type", "NO");
                        break;
                    case 3:
                        wVResult.addData("type", "2G");
                        break;
                    case 4:
                        wVResult.addData("type", "3G");
                        break;
                    case 5:
                        wVResult.addData("type", "4G");
                        break;
                    case 6:
                        wVResult.addData("type", "WIFI");
                        break;
                    case 7:
                        wVResult.addData("type", "5G");
                        break;
                    default:
                        wVResult.addData("type", "UNKNOWN");
                        break;
                }
                wVResult.addData("message", networkSubType);
            } catch (Throwable th) {
                wVResult.addData("", th.getMessage());
                wVCallBackContext.error(wVResult);
                return;
            }
        } else {
            try {
                activeNetworkInfo = ((ConnectivityManager) this.mContext.getSystemService("connectivity")).getActiveNetworkInfo();
            } catch (Throwable th2) {
                wVResult.addData("msg", th2.getMessage());
                wVCallBackContext.error(wVResult);
                activeNetworkInfo = null;
            }
            if (activeNetworkInfo == null) {
                wVResult.addData("type", "NONE");
                wVCallBackContext.success(wVResult);
                return;
            }
            if (activeNetworkInfo.getType() == 1) {
                wVResult.addData("type", "WIFI");
                wVCallBackContext.success(wVResult);
                return;
            }
            switch (activeNetworkInfo.getSubtype()) {
                case 1:
                    wVResult.addData("message", "GPRS");
                    wVResult.addData("type", "2G");
                    break;
                case 2:
                    wVResult.addData("message", "EDGE");
                    wVResult.addData("type", "2G");
                    break;
                case 3:
                    wVResult.addData("message", "UMTS");
                    wVResult.addData("type", "3G");
                    break;
                case 4:
                    wVResult.addData("message", "CDMA");
                    wVResult.addData("type", "2G");
                    break;
                case 5:
                    wVResult.addData("message", "EVDO_0");
                    wVResult.addData("type", "3G");
                    break;
                case 6:
                    wVResult.addData("message", "EVDO_A");
                    wVResult.addData("type", "3G");
                    break;
                case 7:
                    wVResult.addData("message", "1xRTT");
                    wVResult.addData("type", "2G");
                    break;
                case 8:
                    wVResult.addData("message", "HSDPA");
                    wVResult.addData("type", "3G");
                    break;
                case 9:
                    wVResult.addData("message", "HSUPA");
                    wVResult.addData("type", "3G");
                    break;
                case 10:
                    wVResult.addData("message", "HSPA");
                    wVResult.addData("type", "3G");
                    break;
                case 11:
                    wVResult.addData("message", "IDEN");
                    wVResult.addData("type", "2G");
                    break;
                case 12:
                    wVResult.addData("message", "EVDO_B");
                    wVResult.addData("type", "3G");
                    break;
                case 13:
                    wVResult.addData("message", "LTE");
                    wVResult.addData("type", "4G");
                    break;
                case 14:
                    wVResult.addData("message", "EHRPD");
                    wVResult.addData("type", "3G");
                    break;
                case 15:
                    wVResult.addData("message", "HSPAP");
                    wVResult.addData("type", "3G");
                    break;
                case 16:
                    WVCommonConfig.getInstance();
                    if (WVCommonConfig.commonConfig.open5GAdapter) {
                        wVResult.addData("message", "GSM");
                        wVResult.addData("type", "2G");
                        break;
                    }
                case 17:
                    WVCommonConfig.getInstance();
                    if (WVCommonConfig.commonConfig.open5GAdapter) {
                        wVResult.addData("message", "TD_SCDMA");
                        wVResult.addData("type", "3G");
                        break;
                    }
                case 18:
                    WVCommonConfig.getInstance();
                    if (WVCommonConfig.commonConfig.open5GAdapter) {
                        wVResult.addData("message", "IWLAN");
                        wVResult.addData("type", "WIFI");
                        break;
                    }
                case 19:
                    WVCommonConfig.getInstance();
                    if (WVCommonConfig.commonConfig.open5GAdapter) {
                        wVResult.addData("message", "LTE_CA");
                        wVResult.addData("type", "4G");
                        break;
                    }
                case 20:
                    WVCommonConfig.getInstance();
                    if (WVCommonConfig.commonConfig.open5GAdapter) {
                        wVResult.addData("message", "NR");
                        wVResult.addData("type", "5G");
                        break;
                    }
                default:
                    wVResult.addData("type", "UNKNOWN");
                    break;
            }
        }
        wVCallBackContext.success(wVResult);
    }

    /* JADX INFO: renamed from: android.taobao.windvane.jsbridge.api.WVNetwork$1 */
    public static /* synthetic */ class C01581 {
        public static final /* synthetic */ int[] $SwitchMap$anet$channel$status$NetworkStatusHelper$NetworkStatus;

        static {
            int[] iArr = new int[NetworkStatusHelper.NetworkStatus.values().length];
            $SwitchMap$anet$channel$status$NetworkStatusHelper$NetworkStatus = iArr;
            try {
                iArr[NetworkStatusHelper.NetworkStatus.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$anet$channel$status$NetworkStatusHelper$NetworkStatus[NetworkStatusHelper.NetworkStatus.NO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$anet$channel$status$NetworkStatusHelper$NetworkStatus[NetworkStatusHelper.NetworkStatus.G2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$anet$channel$status$NetworkStatusHelper$NetworkStatus[NetworkStatusHelper.NetworkStatus.G3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$anet$channel$status$NetworkStatusHelper$NetworkStatus[NetworkStatusHelper.NetworkStatus.G4.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$anet$channel$status$NetworkStatusHelper$NetworkStatus[NetworkStatusHelper.NetworkStatus.WIFI.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$anet$channel$status$NetworkStatusHelper$NetworkStatus[NetworkStatusHelper.NetworkStatus.G5.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }
}
