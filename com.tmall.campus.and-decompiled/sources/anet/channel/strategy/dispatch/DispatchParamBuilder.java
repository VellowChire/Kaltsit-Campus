package anet.channel.strategy.dispatch;

import android.os.Build;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.security.SecurityHelper;
import anet.channel.statist.AmdcStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import anet.channel.util.Inet64Util;
import anet.channel.util.Utils;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.anythink.core.p215e.C5263b;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.accs.antibrush.CookieMgr;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DispatchParamBuilder {
    public static Map buildParamMap(Map<String, Object> map, AmdcStatistic amdcStatistic) {
        String appkey;
        String sign;
        if (amdcStatistic == null) {
            ALog.m356e("amdc.DispatchParamBuilder", "amdc as is empty", null, new Object[0]);
            return null;
        }
        IAmdcSign sign2 = AmdcRuntimeInfo.getSign();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = jCurrentTimeMillis - GlobalAppRuntimeInfo.getInitTime() <= AwcnConfig.getAmdcLightTime();
        boolean zIsAmdcPriorityUpdateEnable = AwcnConfig.isAmdcPriorityUpdateEnable();
        boolean zIsAmdcLimitEnable = AwcnConfig.isAmdcLimitEnable();
        boolean z2 = zIsAmdcLimitEnable ? true : zIsAmdcPriorityUpdateEnable;
        ALog.m356e("amdc.DispatchParamBuilder", "amdc buildParamMap", amdcStatistic.seqNo, "isAllowLightAmdcRequest", Boolean.valueOf(z), "time", Long.valueOf(jCurrentTimeMillis - GlobalAppRuntimeInfo.getInitTime()), "isAmdcPriorityUpdateEnable", Boolean.valueOf(z2), "isAmdcLimitEnable", Boolean.valueOf(zIsAmdcLimitEnable));
        if (z) {
            appkey = GlobalAppRuntimeInfo.getAppkey();
            if (appkey == null || appkey.isEmpty()) {
                ALog.m356e("amdc.DispatchParamBuilder", "amdc appkey is empty", amdcStatistic.seqNo, "isAllowLightAmdcRequest", Boolean.valueOf(z));
                return null;
            }
        } else {
            if (sign2 == null) {
                ALog.m356e("amdc.DispatchParamBuilder", "amdc sign is null", amdcStatistic.seqNo, "isAllowLightAmdcRequest", Boolean.valueOf(z));
                return null;
            }
            if (TextUtils.isEmpty(sign2.getAppkey())) {
                ALog.m356e("amdc.DispatchParamBuilder", "amdc appkey is empty", amdcStatistic.seqNo, "isAllowLightAmdcRequest", Boolean.valueOf(z));
                return null;
            }
            appkey = sign2.getAppkey();
        }
        NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
        if (!NetworkStatusHelper.isConnected()) {
            ALog.m356e("amdc.DispatchParamBuilder", "no network, don't send amdc request", amdcStatistic.seqNo, new Object[0]);
            return null;
        }
        map.put("appkey", appkey);
        map.put("platform", "android");
        map.put(XStateConstants.KEY_NETTYPE, status.toString());
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : AmdcRuntimeInfo.getParams().entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            if (jSONObject.length() > 0) {
                map.put("other", jSONObject.toString());
            }
        } catch (Exception unused) {
            ALog.m356e("amdc.DispatchParamBuilder", "other set error.", amdcStatistic.seqNo, new Object[0]);
        }
        map.put("channel", AmdcRuntimeInfo.appChannel);
        map.put("appName", AmdcRuntimeInfo.appName);
        map.put("appVersion", AmdcRuntimeInfo.appVersion);
        map.put("stackType", Integer.toString(getStackType()));
        map.put(C5263b.a.f18272H, formatDomains(map));
        String abStrategy = Utils.getAbStrategy();
        if (!TextUtils.isEmpty(abStrategy)) {
            map.put("abStrategy", abStrategy);
        }
        map.put("t", String.valueOf(System.currentTimeMillis()));
        HashMap map2 = new HashMap();
        map2.put("platformVersion", Build.VERSION.RELEASE);
        if (!TextUtils.isEmpty(GlobalAppRuntimeInfo.getUtdid())) {
            map2.put("deviceId", GlobalAppRuntimeInfo.getUtdid());
        }
        map2.put("carrier", NetworkStatusHelper.getCarrier());
        map2.put("mnc", NetworkStatusHelper.getSimOp());
        if (z) {
            map.put(C13009t.f54762w, "l");
            map.put("signType", "noSec");
            map.put("cv", "1");
        } else {
            map.put("signType", sign2.useSecurityGuard() ? CookieMgr.KEY_SEC : "noSec");
        }
        map.put(C3770a.f5518t, "1");
        String userId = GlobalAppRuntimeInfo.getUserId();
        if (!z2) {
            map.put("v", XStateConstants.VALUE_INNER_PV);
        } else {
            if (!zIsAmdcLimitEnable) {
                map.put("v", "6.4");
            } else {
                if (amdcStatistic.launchCacheFlag == 0) {
                    map.put("cf", "n");
                }
                map.put("v", "6.5");
            }
            String priority = AmdcPriorityHelper.getPriority(0, "amdc", userId);
            if (priority != null && !priority.isEmpty()) {
                map2.put("uPriority", priority);
            }
            amdcStatistic.priority = priority;
            ALog.m356e("amdc.DispatchParamBuilder", "[amdc priority] [amdc] set priority =" + priority, amdcStatistic.seqNo, "isAmdcLimitEnable", Boolean.valueOf(zIsAmdcLimitEnable), "cacheFlag", Integer.valueOf(amdcStatistic.launchCacheFlag));
        }
        if (!TextUtils.isEmpty(userId)) {
            map2.put("sid", userId);
        }
        if (z) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String strEncryptNoDeps = SecurityHelper.encryptNoDeps(SecurityHelper.getSecretKey(strValueOf), new JSONObject((Map<?, ?>) map2).toString(), amdcStatistic.seqNo, "[amdc]");
            ALog.m356e("amdc.DispatchParamBuilder", "amdc rm is l, encryptNoDeps!", amdcStatistic.seqNo, "isAllowLightAmdcRequest", Boolean.valueOf(z));
            Object objReplaceAll = (strEncryptNoDeps == null || strEncryptNoDeps.isEmpty()) ? null : strEncryptNoDeps.replaceAll("\n", "");
            map.put("st", strValueOf);
            map.put("secData", objReplaceAll);
            sign = "def";
        } else {
            map.put("secData", sign2.aesEncryptStr(new JSONObject((Map<?, ?>) map2).toString()));
            ALog.m356e("amdc.DispatchParamBuilder", "amdc rm not is l, aesEncryptStr!", amdcStatistic.seqNo, "isAllowLightAmdcRequest", Boolean.valueOf(z));
            HashMap map3 = new HashMap();
            map3.putAll(map);
            map3.putAll(map2);
            sign = getSign(sign2, map3);
            if (TextUtils.isEmpty(sign)) {
                return null;
            }
        }
        map.put("sign", sign);
        amdcStatistic.version = DispatchCore.parseObjectString(map, "v");
        map.put("networkId", NetworkStatusHelper.getUniqueId(status));
        return map;
    }

    public static int getStackType() {
        int stackType = Inet64Util.getStackType();
        if (stackType != 2) {
            return stackType != 3 ? 4 : 1;
        }
        return 2;
    }

    public static String formatDomains(Map map) {
        Set set = (Set) map.remove("hosts");
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public static String getSign(IAmdcSign iAmdcSign, Map<String, String> map) {
        StringBuilder sb = new StringBuilder(128);
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("appkey")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get(C5263b.a.f18272H)));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("appName")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("appVersion")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("bssid")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("channel")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("deviceId")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("lat")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("lng")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("machine")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get(XStateConstants.KEY_NETTYPE)));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("other")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("platform")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("platformVersion")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("preIp")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("sid")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("t")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("v")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("signType")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("cv")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("carrier")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("mnc")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("stackType")));
        sb.append("&");
        sb.append(anet.channel.strategy.utils.Utils.stringNull2Empty(map.get("abStrategy")));
        try {
            return iAmdcSign.sign(sb.toString());
        } catch (Exception e) {
            ALog.m355e("amdc.DispatchParamBuilder", "get sign failed", null, e, new Object[0]);
            return null;
        }
    }
}
