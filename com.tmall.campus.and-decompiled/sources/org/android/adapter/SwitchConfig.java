package org.android.adapter;

import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.android.weex_framework.util.AtomString;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.android.netutil.UtilTool;
import org.android.spdy.SpdyAgent;
import org.android.spdy.spduLog;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class SwitchConfig {
    public static volatile int mDeviceLevel;
    public static final List<String> ALL_PATH = new ArrayList();
    public static volatile boolean sTLogEnable = true;
    public static volatile boolean isMultiNetworkEnable = true;
    public static CopyOnWriteArrayList<String> weakNetworkForceCellularHostWhiteList = null;
    public static CopyOnWriteArrayList<String> multiNetworkHarmonyWhiteList = null;
    public static CopyOnWriteArrayList<String> backgroundMultiNetworkBrandBlockList = null;
    public static CopyOnWriteArrayList<String> connectFastTimeoutHostWhiteList = null;
    public static volatile long quicConnectTimeoutMs = 5000;
    public static volatile long tcpConnectTimeoutMs = 6000;
    public static volatile boolean isTunnelProxyEnable = true;
    public static volatile boolean isRequestReadIdleTimeoutEnable = true;
    public static volatile long requestReadIdleTimeoutMsNormal = 2500;
    public static volatile long bodyReadIdleTimeoutMsNormal = C3774b.f5560a;
    public static volatile ConcurrentHashMap<String, List<String>> requestFastTimeoutWhiteURLNormal = null;
    public static volatile long requestReadIdleTimeoutMsFast = 1500;
    public static volatile long bodyReadIdleTimeoutMsFast = C3774b.f5560a;
    public static volatile ConcurrentHashMap<String, List<String>> requestFastTimeoutWhiteURLFast = null;
    public static volatile ConcurrentHashMap<String, List<String>> requestTimeoutURLBlockList = null;
    public static volatile boolean isMpquicEnable = true;
    public static CopyOnWriteArrayList<String> mpquicConnectCompensateHostWhiteList = null;
    public static volatile long quic0rttCacheExpiredTime = 604800000;
    public static volatile boolean isAgentFreeEnable = false;
    public static volatile boolean isMultipathNetworkUpperEnable = true;
    public static volatile boolean isQuicSoPluginLoadEnable = true;
    public static volatile boolean isZstdSoPluginLoadEnable = true;
    public static volatile boolean isAmdcMulitPathEnable = true;
    public static CopyOnWriteArrayList<String> requestLimitSpeedHostWhiteList = null;
    public static CopyOnWriteArrayList<String> cdnConnectOptionPictureHostList = null;
    public static volatile String connectOptionPicture = null;
    public static CopyOnWriteArrayList<String> recvBufferResizeHostWhiteList = null;
    public static CopyOnWriteArrayList<String> multiSessionHostWhiteList = null;
    public static volatile boolean isMultiThreadOptEnable = false;
    public static CopyOnWriteArrayList<String> quic0RTTFastTimeoutHostWhiteList = null;
    public static volatile boolean isRootCaEnable = false;
    public static CopyOnWriteArrayList<String> fecHostWhiteList = null;
    public static CopyOnWriteArrayList<String> quicPtoOptHostWhiteList = null;
    public static CopyOnWriteArrayList<String> qpackResizeHostWhiteList = null;
    public static volatile long allowLaunchPassTime = 15000;
    public static volatile boolean isMpAllowIPv6 = false;
    public static volatile boolean isAllowQuicProofPassEnable = true;
    public static volatile boolean isCDNPublicKeyToPlainEnable = true;
    public static volatile boolean isPublicKeyToPlainEnable = false;
    public static volatile boolean isQuic0RttOptEnable = true;
    public static volatile boolean isDnsBlackConnectLockOptEnable = true;
    public static volatile boolean isConnectFastTimeoutABEnable = false;
    public static volatile boolean isTunnelClosedAB = false;
    public static volatile boolean isRequestReadIdleTimeoutABEnable = false;
    public static volatile boolean isBodyReadIdleTimeoutABEnable = false;
    public static volatile boolean isMpquicCompensateAB = false;
    public static volatile boolean isAmdcMpPathABDisable = false;
    public static volatile boolean isQuicConnectOptionPictureEableAB = false;
    public static volatile boolean isFecEnableAB = false;
    public static volatile boolean isQpackOptEnableAB = false;

    public static void setTLogEnable(boolean z) {
        sTLogEnable = z;
    }

    public static boolean isTLogEnable() {
        return sTLogEnable;
    }

    public static void setJniTLogEnable(boolean z) {
        SpdyAgent.configSwitchValueByKey(1L, z ? 1 : 0, 0.0d, null);
    }

    public static void setJniTLogXquicLevel(long j) {
        SpdyAgent.configSwitchValueByKey(16L, (int) j, 0.0d, null);
    }

    public static void setMultiNetworkEnable(boolean z) {
        isMultiNetworkEnable = z;
    }

    public static boolean isMultiNetworkEnable() {
        return isMultiNetworkEnable;
    }

    public static void setBackgroundMultiNetworkBrandBlockList(String str) {
        backgroundMultiNetworkBrandBlockList = jsonStringToArrayList(str, "setBackgroundMultiNetworkBrandBlockList");
    }

    public static boolean isInBackgroundMultiNetworkBrandBlockList() {
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = backgroundMultiNetworkBrandBlockList;
            if (copyOnWriteArrayList == null) {
                return false;
            }
            if (copyOnWriteArrayList.contains(AtomString.ATOM__star_)) {
                return true;
            }
            return backgroundMultiNetworkBrandBlockList.contains(Build.BRAND.toLowerCase());
        } catch (Exception unused) {
            return false;
        }
    }

    public static void setMultiNetworkHarmonyWhiteList(String str) {
        multiNetworkHarmonyWhiteList = jsonStringToArrayList(str, "setMultiNetworkHarmonyWhiteList");
    }

    public static boolean isInMultiNetworkHarmonyWhiteList(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = multiNetworkHarmonyWhiteList;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return false;
        }
        return multiNetworkHarmonyWhiteList.contains(str) || multiNetworkHarmonyWhiteList.contains(AtomString.ATOM__star_);
    }

    public static void setWeakNetworkForceCellularHostWhiteList(String str) {
        weakNetworkForceCellularHostWhiteList = jsonStringToArrayList(str, "setWeakNetworkForceCellularHostWhiteList");
    }

    public static boolean isInWeakNetworkForceCellularHostWhiteList(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = weakNetworkForceCellularHostWhiteList) == null) {
            return false;
        }
        if (copyOnWriteArrayList.contains(AtomString.ATOM__star_)) {
            return true;
        }
        return weakNetworkForceCellularHostWhiteList.contains(str);
    }

    public static void setConnectFastTimeoutHostWhiteList(String str) {
        connectFastTimeoutHostWhiteList = jsonStringToArrayList(str, "setConnectFastTimeoutHostWhiteList");
    }

    public static boolean isInConnectFastTimeoutHostWhiteList(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = connectFastTimeoutHostWhiteList) == null) {
            return false;
        }
        if (copyOnWriteArrayList.contains(AtomString.ATOM__star_)) {
            return true;
        }
        return connectFastTimeoutHostWhiteList.contains(str);
    }

    public static void setQuicConnectTimeoutMS(long j) {
        if (j > 20000) {
            j = 20000;
        }
        if (j > 0) {
            quicConnectTimeoutMs = j;
        }
    }

    public static long getQuicConnectTimeoutMS() {
        return quicConnectTimeoutMs;
    }

    public static void setTcpConnectTimeoutMS(long j) {
        if (j > 20000) {
            j = 20000;
        }
        if (j > 0) {
            tcpConnectTimeoutMs = j;
        }
    }

    public static long getTcpConnectTimeoutMS() {
        return tcpConnectTimeoutMs;
    }

    public static void setTunnelProxyEnable(boolean z) {
        isTunnelProxyEnable = z;
    }

    public static boolean isTunnelProxyEnable() {
        return isTunnelProxyEnable;
    }

    public static void setRequestReadIdleTimeoutEnable(boolean z) {
        isRequestReadIdleTimeoutEnable = z;
        SpdyAgent.configSwitchValueByKey(2L, z ? 1 : 0, 0.0d, null);
    }

    public static boolean isRequestReadIdleTimeoutEnable() {
        return isRequestReadIdleTimeoutEnable;
    }

    public static long getRequestReadIdleTimeoutMsNormal() {
        return requestReadIdleTimeoutMsNormal;
    }

    public static long getRequestReadIdleTimeoutMsFast() {
        return requestReadIdleTimeoutMsFast;
    }

    public static long getBodyReadIdleTimeoutMsNormal() {
        return bodyReadIdleTimeoutMsNormal;
    }

    public static long getBodyReadIdleTimeoutMsFast() {
        return bodyReadIdleTimeoutMsFast;
    }

    public static void setRequestFastTimeoutParameterConfig(String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        if (TextUtils.isEmpty(str)) {
            requestFastTimeoutWhiteURLNormal = null;
            requestFastTimeoutWhiteURLFast = null;
            return;
        }
        try {
            JSONArray jSONArray3 = new JSONArray(str);
            int i = 0;
            while (i < jSONArray3.length()) {
                ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
                JSONObject jSONObject = jSONArray3.getJSONObject(i);
                String string = jSONObject.getString("type");
                if (TextUtils.isEmpty(string)) {
                    jSONArray = jSONArray3;
                } else {
                    long jOptLong = jSONObject.optLong("request_idle_time");
                    long jOptLong2 = jSONObject.optLong("body_idle_time");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("url");
                    if (jSONObjectOptJSONObject == null) {
                        jSONArray = jSONArray3;
                    } else {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object obj = jSONObjectOptJSONObject.get(next);
                            if (AtomString.ATOM__star_.equals(obj)) {
                                concurrentHashMap.put(next, ALL_PATH);
                            } else {
                                if (obj instanceof JSONArray) {
                                    JSONArray jSONArray4 = (JSONArray) obj;
                                    int length = jSONArray4.length();
                                    ArrayList arrayList = new ArrayList(length);
                                    int i2 = 0;
                                    while (i2 < length) {
                                        Object obj2 = jSONArray4.get(i2);
                                        jSONArray2 = jSONArray3;
                                        try {
                                            if (obj2 instanceof String) {
                                                arrayList.add((String) obj2);
                                            }
                                            i2++;
                                            jSONArray3 = jSONArray2;
                                        } catch (Exception unused) {
                                        }
                                    }
                                    jSONArray2 = jSONArray3;
                                    if (!arrayList.isEmpty()) {
                                        concurrentHashMap.put(next, arrayList);
                                    }
                                }
                                jSONArray3 = jSONArray2;
                            }
                            jSONArray2 = jSONArray3;
                            jSONArray3 = jSONArray2;
                        }
                        jSONArray = jSONArray3;
                        if ("fast".equalsIgnoreCase(string)) {
                            if (jOptLong > 0) {
                                requestReadIdleTimeoutMsFast = jOptLong;
                            }
                            if (jOptLong2 > 0) {
                                bodyReadIdleTimeoutMsFast = jOptLong2;
                            }
                            if (!concurrentHashMap.isEmpty()) {
                                requestFastTimeoutWhiteURLFast = concurrentHashMap;
                            }
                        } else if ("normal".equalsIgnoreCase(string)) {
                            if (jOptLong > 0) {
                                requestReadIdleTimeoutMsNormal = jOptLong;
                            }
                            if (jOptLong2 > 0) {
                                bodyReadIdleTimeoutMsNormal = jOptLong2;
                            }
                            if (!concurrentHashMap.isEmpty()) {
                                requestFastTimeoutWhiteURLNormal = concurrentHashMap;
                            }
                        }
                    }
                }
                i++;
                jSONArray3 = jSONArray;
            }
        } catch (Exception e) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setRequestFastTimeoutWhiteURL] parse jsonObject failed", e);
        }
    }

    public static boolean isInRequestFastTimeoutWhiteURL(URL url, String str) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        List<String> list;
        if (url != null && str != null && !TextUtils.isEmpty(str)) {
            try {
                if ("fast".equalsIgnoreCase(str)) {
                    concurrentHashMap = requestFastTimeoutWhiteURLFast;
                } else {
                    concurrentHashMap = "normal".equalsIgnoreCase(str) ? requestFastTimeoutWhiteURLNormal : null;
                }
                if (concurrentHashMap == null || (list = concurrentHashMap.get(url.getHost())) == null) {
                    return false;
                }
                if (list == ALL_PATH) {
                    return true;
                }
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (url.getPath().startsWith(it.next())) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static void setRequestTimeoutURLBlockList(String str) {
        if (TextUtils.isEmpty(str)) {
            requestTimeoutURLBlockList = null;
            return;
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                try {
                    if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i = 0; i < length; i++) {
                            Object obj2 = jSONArray.get(i);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception e) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setRequestTimeoutURLBlockList] fail", e);
        }
        requestTimeoutURLBlockList = concurrentHashMap;
    }

    public static boolean isInRequestTimeoutURLBlockList(URL url) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap = requestTimeoutURLBlockList;
        if (url != null && concurrentHashMap != null) {
            try {
                List<String> list = concurrentHashMap.get(url.getHost());
                if (list == null) {
                    return false;
                }
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (url.getPath().startsWith(it.next())) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static void setMpquicEnable(boolean z) {
        isMpquicEnable = z;
    }

    public static void setHttp3OptEnable(boolean z) {
        SpdyAgent.configSwitchValueByKey(17L, z ? 1 : 0, 0.0d, null);
        spduLog.Tloge("tnetsdk.SwitchConfig", null, "http3_opt_enable=" + z, new Object[0]);
    }

    public static void parseCommonSwitchConfigAndSet(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                boolean z = jSONObject.getBoolean("cid_update_enable");
                SpdyAgent.configSwitchValueByKey(25L, z ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "cidUpdateEnable=" + z, new Object[0]);
            } catch (Exception unused) {
            }
            try {
                boolean z2 = jSONObject.getBoolean("zstd_rso");
                setZstdSoPluginLoadEnable(z2);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "zstdRso=" + z2, new Object[0]);
            } catch (Exception unused2) {
            }
            try {
                boolean z3 = jSONObject.getBoolean("mp_net_enable");
                setMultiNetworkEnable(z3);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "mpNetEnable=" + z3, new Object[0]);
            } catch (Exception unused3) {
            }
            try {
                setMultipathNetworkUpperEnable(jSONObject.getBoolean("mp_net_upper_enable"));
            } catch (Exception unused4) {
            }
            try {
                boolean z4 = jSONObject.getBoolean("encode_decode_opt");
                SpdyAgent.configSwitchValueByKey(36L, z4 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "encodeDecodeOpt=" + z4, new Object[0]);
            } catch (Exception unused5) {
            }
            try {
                boolean z5 = jSONObject.getBoolean("storage_remove");
                SpdyAgent.configSwitchValueByKey(39L, z5 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "storageRemove=" + z5, new Object[0]);
            } catch (Exception unused6) {
            }
            try {
                boolean z6 = jSONObject.getBoolean("storage_env_fix");
                SpdyAgent.configSwitchValueByKey(40L, z6 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "storageEnvFix=" + z6, new Object[0]);
            } catch (Exception unused7) {
            }
            try {
                boolean z7 = jSONObject.getBoolean("quic_opt");
                SpdyAgent.configSwitchValueByKey(41L, z7 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "quicOpt=" + z7, new Object[0]);
            } catch (Exception unused8) {
            }
            try {
                boolean z8 = jSONObject.getBoolean("atoi_enable");
                SpdyAgent.configSwitchValueByKey(32L, z8 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "atoiEnable=" + z8, new Object[0]);
            } catch (Exception unused9) {
            }
            try {
                setRootCaEnable(jSONObject.getBoolean("root_ca_enable"));
            } catch (Exception unused10) {
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("fec_host");
                if (jSONArrayOptJSONArray != null) {
                    setFecHostWhiteList(jSONArrayOptJSONArray);
                }
            } catch (Exception e) {
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "fec_host fail", e);
            }
            try {
                setAllowLaunchPassTime(jSONObject.optLong("launch_pass_Time", 15000L));
                setAllowQuicProofPassEnable(jSONObject.getBoolean("quic_proof"));
            } catch (Exception unused11) {
            }
            try {
                boolean z9 = jSONObject.getBoolean("sssl_pubkey_retry");
                SpdyAgent.configSwitchValueByKey(42L, z9 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "sssl_pubkey_retry=" + z9, new Object[0]);
            } catch (Exception unused12) {
            }
            try {
                boolean z10 = jSONObject.getBoolean("sssl_pubkey_plain");
                setPublicKeyToPlainEnable(z10);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "sssl_pubkey_plain=" + z10, new Object[0]);
            } catch (Exception unused13) {
            }
            int iOptInt = jSONObject.optInt("tunnel_cc_type");
            if (iOptInt > 0) {
                SpdyAgent.configSwitchValueByKey(18L, iOptInt, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "tunnel_cc_type=" + iOptInt, new Object[0]);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pto_host");
            if (jSONArrayOptJSONArray2 != null) {
                setQuicPtoHostWhiteList(jSONArrayOptJSONArray2);
            }
            if (jSONObject.optBoolean("jni_env_opt", false)) {
                SpdyAgent.configSwitchValueByKey(45L, 1, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "jniEnvOpt=true", new Object[0]);
            }
            int iOptInt2 = jSONObject.optInt("qpack_size");
            if (iOptInt2 > 0) {
                SpdyAgent.configSwitchValueByKey(46L, iOptInt2, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "qpack_size=" + iOptInt2, new Object[0]);
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("qpack_host");
            if (jSONArrayOptJSONArray3 != null) {
                setQpackResizeHostWhiteList(jSONArrayOptJSONArray3);
            } else {
                setQpackResizeHostWhiteList(new JSONArray("[\"trade-acs.m.taobao.com\"]"));
            }
            int iOptInt3 = jSONObject.optInt("quic_v1_enable");
            if (iOptInt3 > 0) {
                SpdyAgent.configSwitchValueByKey(47L, iOptInt3, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "quic v1 enable=" + iOptInt3, new Object[0]);
            }
        } catch (Exception e2) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[parseCommonSwitchConfigAndSet] error", e2);
        }
    }

    public static void parseMpquicParameterConfigAndSet(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            StringBuilder sb = new StringBuilder(128);
            sb.append("[mp config] ");
            boolean zOptBoolean = jSONObject.optBoolean("mpquic_enable", true);
            if (!zOptBoolean) {
                setMpquicEnable(zOptBoolean);
            }
            int iOptInt = jSONObject.optInt("mp_version");
            if (iOptInt > 0) {
                SpdyAgent.configSwitchValueByKey(3L, iOptInt, 0.0d, null);
                sb.append("version=");
                sb.append(iOptInt);
            }
            int iOptInt2 = jSONObject.optInt("reinj_hard_deadline");
            if (iOptInt2 > 0) {
                SpdyAgent.configSwitchValueByKey(7L, iOptInt2, 0.0d, null);
                sb.append(",hardDeadline=");
                sb.append(iOptInt2);
            }
            int iOptInt3 = jSONObject.optInt("reinj_deadline_lower_bound");
            if (iOptInt3 > 0) {
                SpdyAgent.configSwitchValueByKey(8L, iOptInt3, 0.0d, null);
                sb.append(",deadlineLowerBound=");
                sb.append(iOptInt3);
            }
            int iOptInt4 = jSONObject.optInt("scheduler_bw_Bps_thr");
            if (iOptInt4 > 0) {
                SpdyAgent.configSwitchValueByKey(10L, iOptInt4, 0.0d, null);
                sb.append(",bwBpsThr=");
                sb.append(iOptInt4);
            }
            double dOptDouble = jSONObject.optDouble("scheduler_loss_percent_thr_high");
            if (dOptDouble > 0.1d) {
                SpdyAgent.configSwitchValueByKey(11L, 0, dOptDouble, null);
                sb.append(",lossPercentThrHigh=");
                sb.append(dOptDouble);
            }
            double dOptDouble2 = jSONObject.optDouble("scheduler_loss_percent_thr_low");
            if (dOptDouble2 > 0.1d) {
                SpdyAgent.configSwitchValueByKey(12L, 0, dOptDouble2, null);
                sb.append(",lossPercentThrLow=");
                sb.append(dOptDouble2);
            }
            int iOptInt5 = jSONObject.optInt("scheduler_pto_cnt_thr");
            if (iOptInt5 > 0) {
                SpdyAgent.configSwitchValueByKey(13L, iOptInt5, 0.0d, null);
                sb.append(",ptoCntThr=");
                sb.append(iOptInt5);
            }
            int iOptInt6 = jSONObject.optInt("scheduler_rtt_us_thr_high");
            if (iOptInt6 > 0) {
                SpdyAgent.configSwitchValueByKey(14L, iOptInt6, 0.0d, null);
                sb.append(",rttUsThrHigh=");
                sb.append(iOptInt6);
            }
            int iOptInt7 = jSONObject.optInt("scheduler_rtt_us_thr_low");
            if (iOptInt7 > 0) {
                SpdyAgent.configSwitchValueByKey(15L, iOptInt7, 0.0d, null);
                sb.append(",rttUsThrLow=");
                sb.append(iOptInt7);
            }
            int iOptInt8 = jSONObject.optInt("path_keep_alive_time");
            if (iOptInt8 > 0) {
                SpdyAgent.configSwitchValueByKey(4L, iOptInt8, 0.0d, null);
                sb.append(",pathKeepAliveTime=");
                sb.append(iOptInt8);
            }
            int iOptInt9 = jSONObject.optInt("scheduler_type");
            if (iOptInt9 > 0) {
                SpdyAgent.configSwitchValueByKey(9L, iOptInt9, 0.0d, null);
                sb.append(",schedulerType=");
                sb.append(iOptInt9);
            }
            int iOptInt10 = jSONObject.optInt("reinj_type");
            if (iOptInt10 > 0) {
                SpdyAgent.configSwitchValueByKey(5L, iOptInt10, 0.0d, null);
                sb.append(",reinjType=");
                sb.append(iOptInt10);
            }
            double dOptDouble3 = jSONObject.optDouble("reinj_deadline_srtt_factor");
            if (dOptDouble3 > 0.1d) {
                SpdyAgent.configSwitchValueByKey(6L, 0, dOptDouble3, null);
                sb.append(",reinjSRTTFactor=");
                sb.append(dOptDouble3);
            }
            int iOptInt11 = jSONObject.optInt("disable_extern_info");
            if (iOptInt11 > 0) {
                SpdyAgent.configSwitchValueByKey(27L, 0, 0.0d, null);
                sb.append(",disableExternInfo=");
                sb.append(iOptInt11);
            }
            setAmdcMulitPathEnable(jSONObject.optBoolean("enable_amdc_mp", true));
            if (jSONObject.optBoolean("enable_ipv6", false)) {
                setMpquicAllowIPv6(true);
                sb.append(",enableIpv6=");
                sb.append(true);
            }
            int iOptInt12 = jSONObject.optInt("bind_net_opt");
            if (iOptInt12 > 0) {
                SpdyAgent.configSwitchValueByKey(43L, iOptInt12, 0.0d, null);
                sb.append(",bindNetOpt=");
                sb.append(iOptInt12);
            }
            spduLog.Tloge("tnetsdk.SwitchConfig", null, sb.toString(), new Object[0]);
        } catch (Exception e) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[parseMpquicParameterConfigAndSet] error", e);
        }
    }

    public static void setMpquicConnectCompensateHostWhiteList(String str) {
        mpquicConnectCompensateHostWhiteList = jsonStringToArrayList(str, "setMpquicConnectCompensateHostWhiteList");
    }

    public static boolean isInMpquicConnectCompensateHostWhiteList(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = mpquicConnectCompensateHostWhiteList) == null) {
            return false;
        }
        if (copyOnWriteArrayList.contains(AtomString.ATOM__star_)) {
            return true;
        }
        return mpquicConnectCompensateHostWhiteList.contains(str);
    }

    public static void setQuic0RttCacheExpiredTimeMs(long j) {
        if (j > 0) {
            quic0rttCacheExpiredTime = j;
        }
    }

    public static void setAgentFreeEnable(boolean z) {
        isAgentFreeEnable = z;
    }

    public static boolean isAgentFreeEnable() {
        return isAgentFreeEnable;
    }

    public static int getChannelMemOptEnable() {
        return "com.taobao.taobao:channel".equals(UtilTool.getProcessName()) ? 1 : 0;
    }

    public static boolean isQuicSoPluginLoadEnable() {
        return isQuicSoPluginLoadEnable;
    }

    public static void setQuicSoPluginLoadEnable(boolean z) {
        isQuicSoPluginLoadEnable = z;
    }

    public static boolean isZstdSoPluginLoadEnable() {
        return isZstdSoPluginLoadEnable;
    }

    public static void setZstdSoPluginLoadEnable(boolean z) {
        isZstdSoPluginLoadEnable = z;
    }

    public static boolean isNeedPluginLoadQuicSo() {
        return isQuicSoPluginLoadEnable() && !"com.taobao.taobao:channel".equals(UtilTool.getProcessName());
    }

    public static void setHttpZstdEncodeEnable(boolean z) {
        SpdyAgent.configSwitchValueByKey(24L, z ? 1 : 0, 0.0d, null);
    }

    public static void setMultipathNetworkUpperEnable(boolean z) {
        isMultipathNetworkUpperEnable = z;
    }

    public static boolean isMultipathNetworkUpperEnable() {
        return isMultipathNetworkUpperEnable;
    }

    public static boolean isAmdcMulitPathEnable() {
        return isAmdcMulitPathEnable;
    }

    public static void setAmdcMulitPathEnable(boolean z) {
        isAmdcMulitPathEnable = z;
    }

    public static void setRequestLimitSpeedHostWhiteList(String str) {
        requestLimitSpeedHostWhiteList = jsonStringToArrayList(str, "[setRequestLimitSpeedHostWhiteList]");
    }

    public static boolean isInRequestLimitSpeedHostWhiteList(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = requestLimitSpeedHostWhiteList) == null) {
            return false;
        }
        return copyOnWriteArrayList.contains(str);
    }

    public static void setConnectOptionConfig(String str) {
        if (TextUtils.isEmpty(str)) {
            cdnConnectOptionPictureHostList = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string = jSONObject.getString("type");
                String strOptString = jSONObject.optString("connect_option");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("host");
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(strOptString) && jSONArrayOptJSONArray != null) {
                    CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        String string2 = jSONArrayOptJSONArray.getString(i2);
                        if (!TextUtils.isEmpty(string2)) {
                            copyOnWriteArrayList.add(string2);
                        }
                    }
                    if (!copyOnWriteArrayList.isEmpty()) {
                        spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setConnectOptionConfig] ", "type", string, "option", strOptString, "hostsList", copyOnWriteArrayList);
                        if ("picture".equalsIgnoreCase(string)) {
                            connectOptionPicture = strOptString;
                            cdnConnectOptionPictureHostList = copyOnWriteArrayList;
                        }
                    }
                }
            }
        } catch (Exception e) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setConnectOptionConfig] parse failed", e);
        }
    }

    public static String getConnectOptionConfig(String str) {
        if (!TextUtils.isEmpty(str) && (!TextUtils.isEmpty(connectOptionPicture) || cdnConnectOptionPictureHostList != null)) {
            try {
                if (isQuicConnectOptionPictureABEnable() && cdnConnectOptionPictureHostList.contains(str)) {
                    return connectOptionPicture;
                }
            } catch (Exception e) {
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "[getConnectOptionConfig] error", e);
            }
        }
        return null;
    }

    public static void setQuicInitAndMinCwnd(long j) {
        spduLog.Tloge("tnetsdk.SwitchConfig", null, "setQuicInitAndMinCwnd, cwnd=" + j, new Object[0]);
        SpdyAgent.configSwitchValueByKey(29L, (int) j, 0.0d, null);
    }

    public static void setDeviceLevel(int i) {
        mDeviceLevel = i;
    }

    public static void setRecvBufferResizeHostWhiteList(JSONArray jSONArray) {
        recvBufferResizeHostWhiteList = jsonArrayToArrayList(jSONArray, "[RecvBufferResizeHosts]");
    }

    public static boolean isInRecvBufferResizeHostWhiteList(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = recvBufferResizeHostWhiteList) == null) {
            return false;
        }
        return copyOnWriteArrayList.contains(str);
    }

    public static void setSendAndRecvBodyOptimizeConfig(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Long lValueOf = Long.valueOf(jSONObject.optLong("raw_size"));
            if (lValueOf.intValue() > 0 && lValueOf.intValue() < 262144) {
                SpdyAgent.configSwitchValueByKey(33L, lValueOf.intValue(), 0.0d, null);
            }
            Long lValueOf2 = Long.valueOf(jSONObject.optLong("deflated_size"));
            if (lValueOf2.intValue() > 0 && lValueOf2.intValue() < 262144) {
                SpdyAgent.configSwitchValueByKey(34L, lValueOf2.intValue(), 0.0d, null);
            }
            try {
                boolean z = jSONObject.getBoolean("direct_enable");
                SpdyAgent.configSwitchValueByKey(35L, z ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "direct_enable=" + z, new Object[0]);
            } catch (Exception unused) {
            }
            try {
                boolean z2 = jSONObject.getBoolean("recvmmsg_enable");
                SpdyAgent.configSwitchValueByKey(31L, z2 ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "recvmmsg_enable=" + z2, new Object[0]);
            } catch (Exception unused2) {
            }
            try {
                boolean z3 = jSONObject.getBoolean("sendmmsg_enable");
                boolean zIsValidPathEnv = UtilTool.isValidPathEnv(SpdyAgent.getContext());
                SpdyAgent.configSwitchValueByKey(37L, (z3 && zIsValidPathEnv) ? 1 : 0, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "sendmmsgEnable=" + z3, "isValidEnv", Boolean.valueOf(zIsValidPathEnv));
            } catch (Exception unused3) {
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resize_host");
                if (jSONArrayOptJSONArray != null) {
                    setRecvBufferResizeHostWhiteList(jSONArrayOptJSONArray);
                }
            } catch (Exception unused4) {
            }
            int iOptInt = jSONObject.optInt("quic_cache_size");
            if (iOptInt >= 8192 && iOptInt <= 262144) {
                SpdyAgent.configSwitchValueByKey(48L, iOptInt, 0.0d, null);
                spduLog.Tloge("tnetsdk.SwitchConfig", null, "quicCacheSize=" + iOptInt, new Object[0]);
            }
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "RecvBody", "rawSize", lValueOf, "deflatedSize", lValueOf2);
        } catch (Exception e) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, "[setSendAndRecvBodyOptimizeConfig] error", e);
        }
    }

    public static void setMultiSessionHostWhiteList(String str) {
        multiSessionHostWhiteList = jsonStringToArrayList(str, "[MultiSessionHosts]");
    }

    public static boolean isInMultiSessionHostWhiteList(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = multiSessionHostWhiteList) == null) {
            return false;
        }
        if (copyOnWriteArrayList.contains(AtomString.ATOM__star_)) {
            return true;
        }
        return multiSessionHostWhiteList.contains(str);
    }

    public static void setMultiThreadOptEnable(boolean z) {
        isMultiThreadOptEnable = z;
        spduLog.Tloge("tnetsdk.SwitchConfig", null, "setMultiThreadOptEnable=" + z, new Object[0]);
    }

    public static boolean isMultiThreadOptEnable() {
        return isMultiThreadOptEnable;
    }

    public static int getMultiThreadNum() {
        return isMultiThreadOptEnable() ? 2 : 1;
    }

    public static void setQuic0RTTFastTimeoutHostWhiteList(String str) {
        quic0RTTFastTimeoutHostWhiteList = jsonStringToArrayList(str, "[Quic0RTTFastTimeoutHosts]");
    }

    public static boolean isInQuic0RTTFastTimeoutHostWhiteList(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = quic0RTTFastTimeoutHostWhiteList) == null) {
            return false;
        }
        return copyOnWriteArrayList.contains(str);
    }

    public static void setFecHostWhiteList(JSONArray jSONArray) {
        fecHostWhiteList = jsonArrayToArrayList(jSONArray, "[setFecHostWhiteList]");
    }

    public static boolean isInFecHostWhiteList(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = fecHostWhiteList) == null) {
            return false;
        }
        return copyOnWriteArrayList.contains(str);
    }

    public static void setQuicPtoHostWhiteList(JSONArray jSONArray) {
        quicPtoOptHostWhiteList = jsonArrayToArrayList(jSONArray, "setQuicPtoHostWhiteList");
    }

    public static boolean isInQuicPtoHostWhiteList(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = quicPtoOptHostWhiteList) == null) {
            return false;
        }
        return copyOnWriteArrayList.contains(str);
    }

    public static void setQpackResizeHostWhiteList(JSONArray jSONArray) {
        qpackResizeHostWhiteList = jsonArrayToArrayList(jSONArray, "setQpackResizeHostWhiteList");
    }

    public static boolean isInQpackResizeHostWhiteList(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = qpackResizeHostWhiteList) == null) {
            return false;
        }
        return copyOnWriteArrayList.contains(str);
    }

    public static void setRootCaEnable(boolean z) {
        isRootCaEnable = z;
    }

    public static boolean isRootCaEnable() {
        return isRootCaEnable;
    }

    public static void setAllowLaunchPassTime(long j) {
        allowLaunchPassTime = j;
    }

    public static long getAllowLaunchPassTime() {
        return allowLaunchPassTime;
    }

    public static void setMpquicAllowIPv6(boolean z) {
        isMpAllowIPv6 = z;
    }

    public static boolean isMpquicAllowIPv6() {
        return isMpAllowIPv6;
    }

    public static void setAllowQuicProofPassEnable(boolean z) {
        isAllowQuicProofPassEnable = z;
    }

    public static boolean isAllowQuicProofPassEnable() {
        return isAllowQuicProofPassEnable;
    }

    public static void setCDNPublicKeyToPlainEnable(boolean z) {
        isCDNPublicKeyToPlainEnable = z;
        spduLog.Tloge("tnetsdk.SwitchConfig", null, "CDNPublicKeyToPlain=" + z, new Object[0]);
    }

    public static boolean isCDNPublicKeyToPlainEnable() {
        return isCDNPublicKeyToPlainEnable;
    }

    public static void setPublicKeyToPlainEnable(boolean z) {
        isPublicKeyToPlainEnable = z;
    }

    public static boolean isPublicKeyToPlainEnable() {
        return isPublicKeyToPlainEnable;
    }

    public static boolean isQuic0RttOptEnable() {
        return isQuic0RttOptEnable;
    }

    public static void setQuic0RttOptEnable(boolean z) {
        isQuic0RttOptEnable = z;
    }

    public static boolean isDnsBlackConnectLockOptEnable() {
        return isDnsBlackConnectLockOptEnable;
    }

    public static void setDnsBlackConnectLockOptEnable(boolean z) {
        isDnsBlackConnectLockOptEnable = z;
    }

    public static void setConnectFastTimeoutABEnable(boolean z) {
        isConnectFastTimeoutABEnable = z;
    }

    public static boolean isConnectFastTimeoutABEnable() {
        return isConnectFastTimeoutABEnable;
    }

    public static void setTunnelClosedABEnable(boolean z) {
        isTunnelClosedAB = z;
    }

    public static boolean isTunnelClosedABEnable() {
        return isTunnelClosedAB;
    }

    public static void setMpquicCompensateABEnable(boolean z) {
        isMpquicCompensateAB = z;
    }

    public static boolean isMpquicCompensateABEnable() {
        return isMpquicCompensateAB;
    }

    public static void setAmdcMpPathABDisable(boolean z) {
        isAmdcMpPathABDisable = z;
    }

    public static boolean isAmdcMpPathABDisable() {
        return isAmdcMpPathABDisable;
    }

    public static void setRequestReadIdleTimeoutABEnable(boolean z) {
        isRequestReadIdleTimeoutABEnable = z;
    }

    public static boolean isRequestReadIdleTimeoutABEnable() {
        return isRequestReadIdleTimeoutABEnable;
    }

    public static void setBodyReadIdleTimeoutABEnable(boolean z) {
        isBodyReadIdleTimeoutABEnable = z;
    }

    public static boolean isBodyReadIdleTimeoutABEnable() {
        return isBodyReadIdleTimeoutABEnable;
    }

    public static void setQuicConnectOptionPictureABEnable(boolean z) {
        isQuicConnectOptionPictureEableAB = z;
    }

    public static boolean isQuicConnectOptionPictureABEnable() {
        return isQuicConnectOptionPictureEableAB;
    }

    public static void setFecABEnable(boolean z) {
        isFecEnableAB = z;
    }

    public static boolean isFecABEnable() {
        return isFecEnableAB;
    }

    public static void setQuicFecMaskModeABEnable(boolean z) {
        SpdyAgent.configSwitchValueByKey(44L, z ? 1 : 0, 0.0d, null);
    }

    public static void setQpackOptABEnable(boolean z) {
        isQpackOptEnableAB = z;
    }

    public static boolean isQpackOptABEnable() {
        return isQpackOptEnableAB;
    }

    public static CopyOnWriteArrayList<String> jsonArrayToArrayList(JSONArray jSONArray, String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (jSONArray == null) {
            return null;
        }
        try {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    String string = jSONArray.getString(i);
                    if (!TextUtils.isEmpty(string)) {
                        copyOnWriteArrayList.add(string);
                    }
                } catch (Exception e) {
                    e = e;
                    spduLog.Tloge("tnetsdk.SwitchConfig", null, str, "error", e);
                }
            }
        } catch (Exception e2) {
            e = e2;
            copyOnWriteArrayList = null;
        }
        return copyOnWriteArrayList;
    }

    public static CopyOnWriteArrayList<String> jsonStringToArrayList(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return jsonArrayToArrayList(new JSONArray(str), str2);
        } catch (Exception e) {
            spduLog.Tloge("tnetsdk.SwitchConfig", null, str2, "error", e);
            return null;
        }
    }
}
