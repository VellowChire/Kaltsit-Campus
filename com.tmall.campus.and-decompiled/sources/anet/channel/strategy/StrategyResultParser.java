package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.security.SecurityHelper;
import anet.channel.strategy.dispatch.AmdcPriorityHelper;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.strategy.utils.Utils;
import anet.channel.util.ALog;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: loaded from: classes.dex */
public class StrategyResultParser {
    public static HttpDnsResponse parse(JSONObject jSONObject) {
        try {
            return new HttpDnsResponse(jSONObject);
        } catch (Exception e) {
            ALog.m355e("StrategyResultParser", "Parse HttpDns response failed.", null, e, "JSON Content", jSONObject.toString());
            return null;
        }
    }

    public static class Strategy {
        public final Aisles aisles;

        /* JADX INFO: renamed from: ip */
        public final String f155ip;
        public final String path;

        public Strategy(JSONObject jSONObject) {
            this.f155ip = jSONObject.optString(TbAuthConstants.f4322IP);
            this.path = jSONObject.optString(FileProvider.ATTR_PATH);
            this.aisles = new Aisles(jSONObject);
        }
    }

    public static class Aisles {
        public final int cto;
        public final int heartbeat;
        public final int port;
        public final String protocol;
        public final String publicKey;
        public final int retry;
        public final int rto;
        public final String rtt;
        public final int supportMultiPath;

        public Aisles(JSONObject jSONObject) {
            this.port = jSONObject.optInt("port");
            this.protocol = jSONObject.optString("protocol");
            this.cto = jSONObject.optInt("cto");
            this.rto = jSONObject.optInt("rto");
            this.retry = jSONObject.optInt("retry");
            this.heartbeat = jSONObject.optInt("heartbeat");
            this.rtt = jSONObject.optString("rtt", "");
            this.publicKey = jSONObject.optString("publickey");
            this.supportMultiPath = "mp".equalsIgnoreCase(jSONObject.optString(FileProvider.ATTR_PATH)) ? 1 : 0;
        }
    }

    public static class HrTask {
        public final String host;
        public final Strategy[] strategies;

        public HrTask(JSONObject jSONObject) {
            this.host = jSONObject.optString("host");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("strategies");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.strategies = new Strategy[length];
                for (int i = 0; i < length; i++) {
                    this.strategies[i] = new Strategy(jSONArrayOptJSONArray.optJSONObject(i));
                }
                return;
            }
            this.strategies = null;
        }
    }

    public static class HttpDnsResponse {
        public final String accessPoint;
        public String cityCode;
        public final String clientIp;
        public final int configVersion;
        public String countryCode;
        public Dns[] dns;
        public final int fcLevel;
        public final int fcTime;
        public final HrTask[] hrTasks;
        public String ispCode;

        /* JADX INFO: renamed from: rm */
        public final String f154rm;
        public int statusChangeType = HttpDispatcher.AmdcConditionType.DEFAULT_AMDC.ordinal();
        public final String uPriority;
        public final long uPriorityTtl;
        public final String userId;

        public HttpDnsResponse(JSONObject jSONObject) throws JSONException {
            String strAesDecryptStr;
            this.countryCode = null;
            this.cityCode = null;
            this.ispCode = null;
            this.clientIp = jSONObject.optString(TbAuthConstants.f4322IP);
            this.userId = jSONObject.optString("uid", null);
            this.configVersion = jSONObject.optInt("cv");
            this.fcLevel = jSONObject.optInt("fcl");
            this.fcTime = jSONObject.optInt("fct");
            String strOptString = jSONObject.optString(C13009t.f54762w);
            this.f154rm = strOptString;
            if ("l".equalsIgnoreCase(strOptString)) {
                strAesDecryptStr = SecurityHelper.decryptNoDeps(SecurityHelper.getSecretKey(jSONObject.optString("st")), jSONObject.optString("secData"), null, "[amdc]");
            } else {
                strAesDecryptStr = AmdcRuntimeInfo.getSign().aesDecryptStr(jSONObject.optString("secData"));
            }
            if (strAesDecryptStr != null) {
                JSONObject jSONObject2 = new JSONObject(strAesDecryptStr);
                this.accessPoint = jSONObject2.optString("accessPoint");
                String strOptString2 = jSONObject2.optString("uPriority");
                this.uPriority = strOptString2;
                long jOptLong = jSONObject2.optLong("uPriorityTtl");
                this.uPriorityTtl = jOptLong;
                this.countryCode = jSONObject2.optString("countryCode");
                this.cityCode = jSONObject2.optString("cityCode");
                this.ispCode = jSONObject2.optString("ispCode");
                GlobalAppRuntimeInfo.setAmdcInfo(this.countryCode + SymbolExpUtil.SYMBOL_COMMA + this.cityCode + SymbolExpUtil.SYMBOL_COMMA + this.ispCode);
                if (strOptString2 != null && !strOptString2.isEmpty()) {
                    ALog.m356e("anet.HttpDnsResponse", "[amdc priority] uPriority=" + strOptString2, "amdc", RemoteMessageConst.TTL, Long.valueOf(jOptLong));
                    AmdcPriorityHelper.updatePriorityInfo("amdc", GlobalAppRuntimeInfo.getUserId(), strOptString2, jOptLong);
                }
            } else {
                this.accessPoint = null;
                this.uPriority = null;
                this.uPriorityTtl = -1L;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(BaseMonitor.COUNT_POINT_DNS);
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.dns = new Dns[length];
                for (int i = 0; i < length; i++) {
                    this.dns[i] = new Dns(jSONArrayOptJSONArray.optJSONObject(i));
                }
            } else {
                this.dns = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("hrTask");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                this.hrTasks = new HrTask[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    this.hrTasks[i2] = new HrTask(jSONArrayOptJSONArray2.optJSONObject(i2));
                }
                return;
            }
            this.hrTasks = null;
        }
    }

    public static class Channel {
        public ChannelAttribute[] attributes;
        public boolean hasHttp3;
        public boolean hasIpv6;
        public String[] ips;

        public Channel(JSONObject jSONObject) {
            this.hasIpv6 = false;
            this.hasHttp3 = false;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.ips = new String[length];
                for (int i = 0; i < length; i++) {
                    this.ips[i] = jSONArrayOptJSONArray.optString(i);
                    if (Utils.isIPV6Address(this.ips[i])) {
                        this.hasIpv6 = true;
                    }
                }
            } else {
                this.ips = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("attributes");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                this.attributes = new ChannelAttribute[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    this.attributes[i2] = new ChannelAttribute(jSONArrayOptJSONArray2.optJSONObject(i2));
                    if (this.attributes[i2].hasHttp3) {
                        this.hasHttp3 = true;
                    }
                }
                return;
            }
            this.attributes = null;
        }
    }

    public static class ChannelAttribute {
        public final int cto;
        public boolean hasHttp3;
        public final int heartbeat;
        public final int port;
        public final String protocol;
        public final String publicKey;
        public final int retry;
        public final int rto;
        public final String rtt;
        public final int supportMultiPath;
        public String unit = null;
        public String accessPoint = null;
        public String clientIp = null;

        public ChannelAttribute(JSONObject jSONObject) {
            this.hasHttp3 = false;
            this.port = jSONObject.optInt("port");
            String strOptString = jSONObject.optString("protocol");
            this.protocol = strOptString;
            this.hasHttp3 = "http3".equalsIgnoreCase(strOptString);
            this.cto = jSONObject.optInt("cto");
            this.rto = jSONObject.optInt("rto");
            this.retry = jSONObject.optInt("retry");
            this.heartbeat = jSONObject.optInt("heartbeat");
            this.publicKey = jSONObject.optString("publickey");
            this.rtt = jSONObject.optString("rtt");
            this.supportMultiPath = "mp".equalsIgnoreCase(jSONObject.optString(FileProvider.ATTR_PATH)) ? 1 : 0;
        }
    }

    public static class Server {
        public Channel[] channels;
        public boolean isStaticBgp;
        public ProxyServer[] proxies;

        public Server(JSONObject jSONObject) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channels");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.channels = new Channel[length];
                for (int i = 0; i < length; i++) {
                    this.channels[i] = new Channel(jSONArrayOptJSONArray.optJSONObject(i));
                }
            } else {
                this.channels = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("proxies");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                this.proxies = new ProxyServer[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    this.proxies[i2] = new ProxyServer(jSONArrayOptJSONArray2.optJSONObject(i2));
                }
            } else {
                this.proxies = null;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("labels");
            if (jSONObjectOptJSONObject != null) {
                this.isStaticBgp = "bgp-static".equalsIgnoreCase(jSONObjectOptJSONObject.optString("networkRouteProtocolType"));
            }
        }
    }

    public static class ProxyServer {
        public Channel[] proxyChannel;

        public ProxyServer(JSONObject jSONObject) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channels");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.proxyChannel = new Channel[length];
                for (int i = 0; i < length; i++) {
                    this.proxyChannel[i] = new Channel(jSONArrayOptJSONArray.optJSONObject(i));
                }
                return;
            }
            this.proxyChannel = null;
        }
    }

    public static class Dns {
        public HashMap<String, Boolean> abStrategy;
        public boolean clear;
        public String cname;
        public boolean effectNow;
        public boolean hasHttp3;
        public boolean hasIPv6;
        public String host;
        public String safeAisles;
        public Server[] servers;
        public String tags;
        public int ttl;
        public String unit;
        public int updateMode;
        public int version;

        public Dns(JSONObject jSONObject) {
            this.host = jSONObject.optString("host");
            this.ttl = jSONObject.optInt(RemoteMessageConst.TTL);
            this.safeAisles = jSONObject.optString("safeAisles");
            this.cname = jSONObject.optString("cname", null);
            this.unit = jSONObject.optString("unit", null);
            this.clear = jSONObject.optInt(AtomString.ATOM_EXT_clear) == 1;
            this.effectNow = jSONObject.optBoolean("effectNow");
            this.version = jSONObject.optInt("version");
            this.updateMode = jSONObject.optInt("um");
            String strOptString = jSONObject.optString(C5735bn.f21301l);
            this.tags = strOptString;
            if (strOptString != null && !strOptString.isEmpty()) {
                ALog.m356e("anet.HttpDnsResponse", "[amdc priority] tags=" + this.tags, "amdc", "host", this.host);
                AmdcPriorityHelper.updatePriorityHost("amdc", GlobalAppRuntimeInfo.getUserId(), this.tags, this.host);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("servers");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.servers = new Server[length];
                for (int i = 0; i < length; i++) {
                    this.servers[i] = new Server(jSONArrayOptJSONArray.optJSONObject(i));
                }
            } else {
                this.servers = null;
            }
            if (this.servers != null) {
                int i2 = 0;
                while (true) {
                    Server[] serverArr = this.servers;
                    if (i2 >= serverArr.length) {
                        break;
                    }
                    Channel[] channelArr = serverArr[i2].channels;
                    if (channelArr != null && channelArr.length > 0) {
                        Channel channel = channelArr[0];
                        this.hasIPv6 = channel != null && channel.hasIpv6;
                        this.hasHttp3 = channel != null && channel.hasHttp3;
                    }
                    i2++;
                }
            }
            String strOptString2 = jSONObject.optString("abStrategy");
            if (!TextUtils.isEmpty(strOptString2)) {
                this.abStrategy = new HashMap<>();
                String[] strArrSplit = strOptString2.split(SymbolExpUtil.SYMBOL_COMMA);
                if (strArrSplit == null || strArrSplit.length <= 0) {
                    return;
                }
                for (String str : strArrSplit) {
                    String[] strArrSplit2 = str.split("=");
                    if (strArrSplit2 != null && strArrSplit2.length == 2) {
                        try {
                            this.abStrategy.put(strArrSplit2[0], Boolean.valueOf(Integer.parseInt(strArrSplit2[1]) == 1));
                        } catch (Exception unused) {
                        }
                    }
                }
                return;
            }
            this.abStrategy = null;
        }
    }
}
