package anet.channel.strategy;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.entity.ConnType;
import anet.channel.quic.Http3ConnectionDetector;
import anet.channel.statist.AmdcStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.StrategyResultParser;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.strategy.dispatch.DispatchEvent;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.strategy.utils.AmdcThreadPoolExecutor;
import anet.channel.strategy.utils.Utils;
import anet.channel.util.ALog;
import anet.channel.util.ComplexUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.kuaishou.weapon.p887p0.C13009t;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class StrategyInstance implements IStrategyInstance, HttpDispatcher.IDispatchEventListener {
    public static AtomicBoolean isContainHttp3 = new AtomicBoolean(false);
    public static int detectHttp3Status = -1;
    public boolean isInitialized = false;
    public StrategyInfoHolder holder = null;
    public long lastPersistentTime = 0;
    public CopyOnWriteArraySet<IStrategyListener> listeners = new CopyOnWriteArraySet<>();
    public AtomicBoolean isLocalDns = new AtomicBoolean(false);

    public class DefaultStrategyFilter implements IStrategyFilter {
        public volatile String host;

        public DefaultStrategyFilter(String str) {
            this.host = str;
        }

        @Override // anet.channel.strategy.IStrategyFilter
        public boolean accept(IConnStrategy iConnStrategy) {
            int i;
            String str = iConnStrategy.getProtocol().protocol;
            if (LiveConfigKey.QUIC.equals(str) || "quicplain".equals(str)) {
                ALog.m357i("awcn.StrategyCenter", "gquic strategy disabled, host=" + this.host, null, "strategy", iConnStrategy);
                return false;
            }
            if (AwcnConfig.isSpdyOfflineEnable() && "spdy".equals(str)) {
                ALog.m357i("awcn.StrategyCenter", "spdy strategy disabled, host=" + this.host, null, "strategy", iConnStrategy);
                return false;
            }
            if (!AwcnConfig.isIpv6Enable() && Utils.isIPV6Address(iConnStrategy.getIp())) {
                ALog.m356e("awcn.StrategyCenter", "isIpv6Enable = false, not use ipv6, host=" + this.host, null, "strategy", iConnStrategy);
                return false;
            }
            if ("http3".equals(str) || "http3plain".equals(str) || "http3_1rtt".equals(str)) {
                if (!Http3ConnectionDetector.isQuicReady()) {
                    ALog.m356e("awcn.StrategyCenter", "[xquic remote] xquic not ready, can't use http3", null, "strategy", iConnStrategy);
                    return false;
                }
                if (AwcnConfig.isHostInHttp3BlackList(this.host)) {
                    ALog.m356e("awcn.StrategyCenter", "isHostInHttp3BlackList, not use http3, host=" + this.host, null, "strategy", iConnStrategy);
                    return false;
                }
                boolean zIsHttp3Enable = AwcnConfig.isHttp3Enable();
                StrategyInstance.detectHttp3Status = Http3ConnectionDetector.detectHttp3Status();
                if (AwcnConfig.isHostInHttp3WhiteList(this.host)) {
                    ALog.m356e("awcn.StrategyCenter", "isHttp3WhiteList, try use http3, host=" + this.host, null, "strategy", iConnStrategy);
                    return true;
                }
                boolean zIsHostIn1RttHttp3WhiteList = AwcnConfig.isHostIn1RttHttp3WhiteList(this.host);
                if (!zIsHttp3Enable || (i = StrategyInstance.detectHttp3Status) == 0 || (i == -1 && !zIsHostIn1RttHttp3WhiteList)) {
                    ALog.m356e("awcn.StrategyCenter", "http3 strategy disabled, host=" + this.host + " globalHttp3Enable=" + zIsHttp3Enable + " detectHttp3Status=" + StrategyInstance.detectHttp3Status + " is1RttHttp3WhiteList=" + zIsHostIn1RttHttp3WhiteList, null, "strategy", iConnStrategy);
                    return false;
                }
                if (NetworkStatusHelper.isVpn() && StrategyInstance.detectHttp3Status == -1 && AwcnConfig.isHostInHttp3DisabledWhiteList(this.host)) {
                    ALog.m356e("awcn.StrategyCenter", "vpn http3 strategy disabled, host=" + this.host + " globalHttp3Enable=" + zIsHttp3Enable + " detectHttp3Status=" + StrategyInstance.detectHttp3Status + " is1RttHttp3WhiteList=" + zIsHostIn1RttHttp3WhiteList, null, "strategy", iConnStrategy);
                    return false;
                }
                if (!AwcnConfig.isHttp3DefaultEnable() && AwcnConfig.isHostInHttp3DefaultWhiteList(this.host)) {
                    ALog.m356e("awcn.StrategyCenter", "Default http3 strategy disabled, host=" + this.host, null, "strategy", iConnStrategy);
                    return false;
                }
            }
            return true;
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public synchronized void initialize(Context context) {
        if (this.isInitialized || context == null) {
            return;
        }
        try {
            ALog.m357i("awcn.StrategyCenter", "StrategyCenter initialize started.", null, new Object[0]);
            AwcnConfig.init(context);
            NetworkStatusHelper.startListener(context);
            AmdcRuntimeInfo.setContext(context);
            StrategySerializeHelper.initialize(context);
            HttpDispatcher.getInstance().addListener(this);
            this.holder = StrategyInfoHolder.newInstance();
            this.isInitialized = true;
            ALog.m357i("awcn.StrategyCenter", "StrategyCenter initialize finished.", null, new Object[0]);
        } catch (Exception e) {
            ALog.m355e("awcn.StrategyCenter", "StrategyCenter initialize failed.", null, e, new Object[0]);
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public synchronized void switchEnv() {
        StrategySerializeHelper.clearStrategyFolder();
        HttpDispatcher.getInstance().switchENV();
        StrategyInfoHolder strategyInfoHolder = this.holder;
        if (strategyInfoHolder != null) {
            strategyInfoHolder.clear();
            this.holder = StrategyInfoHolder.newInstance();
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getSchemeByHost(String str, String str2) {
        return getSchemeByHost(str, str2, false);
    }

    public String getSchemeByHost(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (checkHolderIsNull()) {
            return str2 == null ? getGuessSchemeByHost(str) : str2;
        }
        String safeAislesByHost = this.holder.strategyConfig.getSafeAislesByHost(str, z);
        if (safeAislesByHost != null || TextUtils.isEmpty(str2)) {
            str2 = safeAislesByHost;
        }
        if (str2 == null) {
            str2 = getGuessSchemeByHost(str);
        }
        ALog.m354d("awcn.StrategyCenter", "getSchemeByHost", null, "host", str, NativeModel.JSON_KEY_SCHEME, str2);
        return str2;
    }

    public String getGuessSchemeByHost(String str) {
        String strGuessScheme = SchemeGuesser.getInstance().guessScheme(str);
        return strGuessScheme == null ? "http" : strGuessScheme;
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getCNameByHost(String str) {
        if (checkHolderIsNull() || TextUtils.isEmpty(str)) {
            return null;
        }
        return this.holder.getCurrStrategyTable().getCnameByHost(str);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getUniqueId(NetworkStatusHelper.NetworkStatus networkStatus) {
        StrategyInfoHolder strategyInfoHolder = this.holder;
        if (strategyInfoHolder == null) {
            return "error";
        }
        return strategyInfoHolder.getUniqueId(networkStatus);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public List<IConnStrategy> getConnStrategyListByHost(boolean z, String str) {
        return getConnStrategyListByHost(str, new DefaultStrategyFilter(str), false, z);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public List<IConnStrategy> getConnStrategyListByHost(String str, boolean z) {
        return getConnStrategyListByHost(str, new DefaultStrategyFilter(str), z);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public List<IConnStrategy> getConnStrategyListByHost(String str) {
        return getConnStrategyListByHost(str, new DefaultStrategyFilter(str));
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public List<IConnStrategy> getConnStrategyListByHost(String str, IStrategyFilter iStrategyFilter) {
        return getConnStrategyListByHost(str, iStrategyFilter, false, true);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public List<IConnStrategy> getLocalDnsConnStrategyListByHost(String str) {
        return this.holder.localDnsStrategyTable.queryByHost(str);
    }

    public List<IConnStrategy> getConnStrategyListByHost(String str, IStrategyFilter iStrategyFilter, boolean z) {
        return getConnStrategyListByHost(str, iStrategyFilter, false, true);
    }

    public List<IConnStrategy> getConnStrategyListByHost(String str, IStrategyFilter iStrategyFilter, boolean z, boolean z2) {
        String cnameByHost;
        List listQueryByHost;
        String str2 = str;
        boolean z3 = false;
        isContainHttp3.set(false);
        if (TextUtils.isEmpty(str) || checkHolderIsNull()) {
            return Collections.EMPTY_LIST;
        }
        if (z) {
            cnameByHost = this.holder.getCellularStrategyTable().getCnameByHost(str2, z);
        } else {
            cnameByHost = this.holder.getCurrStrategyTable().getCnameByHost(str2, z);
        }
        if (!TextUtils.isEmpty(cnameByHost)) {
            str2 = cnameByHost;
        }
        if (z) {
            listQueryByHost = this.holder.getCellularStrategyTable().queryByHost(str2, z);
        } else {
            listQueryByHost = this.holder.getCurrStrategyTable().queryByHost(str2, z);
        }
        if (z2) {
            if (listQueryByHost.isEmpty()) {
                listQueryByHost = this.holder.localDnsStrategyTable.queryByHost(str2);
                this.isLocalDns.set(true);
                ALog.m356e("[Ipv6_H3] getConnStrategyListByHost, isLocalDns", null, "host", str2, "localStrategy", listQueryByHost);
            }
            if (listQueryByHost.isEmpty()) {
                this.isLocalDns.set(false);
                ALog.m354d("[Ipv6_H3] getConnStrategyListByHost", null, "host", str2, "result", listQueryByHost);
                return listQueryByHost;
            }
        }
        if (AwcnConfig.isVpnDetectRacingOpened() && NetworkStatusHelper.isVpn()) {
            z3 = true;
        }
        ListIterator<IConnStrategy> listIterator = listQueryByHost.listIterator();
        while (listIterator.hasNext()) {
            IConnStrategy next = listIterator.next();
            if (isHttp3(next)) {
                isContainHttp3.set(true);
            }
            if ((z3 || (NetworkStatusHelper.getStatus().isWifi() && ComplexUtils.isAllowComplexConnect(str2, next.getIp()))) && isHttp3(next)) {
                IPConnStrategy iPConnStrategyCreate = IPConnStrategy.create(next, ConnProtocol.valueOf("http3_1rtt", "", ""));
                listIterator.set(iPConnStrategyCreate);
                ALog.m356e("awcn.StrategyCenter", "[vpn complex][Ipv6_H3] getConnStrategyListByHost, use h3_1rtt=", null, "host", str2, "useStrategy", iPConnStrategyCreate, "isVpnRacingOpened", Boolean.valueOf(z3));
                next = iPConnStrategyCreate;
            }
            if (iStrategyFilter != null && !iStrategyFilter.accept(next)) {
                listIterator.remove();
            }
        }
        if (ALog.isPrintLog(1)) {
            ALog.m354d("getConnStrategyListByHost", null, "host", str2, "result", listQueryByHost);
        }
        return listQueryByHost;
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public int getDetectHttp3Status() {
        return detectHttp3Status;
    }

    public boolean isHttp3(IConnStrategy iConnStrategy) {
        ConnType connTypeValueOf;
        if (iConnStrategy == null || (connTypeValueOf = ConnType.valueOf(iConnStrategy.getProtocol())) == null) {
            return false;
        }
        return connTypeValueOf.isHTTP3();
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public List<IConnStrategy> getIpv4ConnStrategyListByHost(String str, boolean z, int i) {
        List<IConnStrategy> listQueryIpv4ByHost = this.holder.localDnsStrategyTable.queryIpv4ByHost(str, z, i);
        if (listQueryIpv4ByHost.isEmpty()) {
            return listQueryIpv4ByHost;
        }
        ListIterator<IConnStrategy> listIterator = listQueryIpv4ByHost.listIterator();
        while (listIterator.hasNext()) {
            if (!new DefaultStrategyFilter(str).accept(listIterator.next())) {
                listIterator.remove();
            }
        }
        return listQueryIpv4ByHost;
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public void forceRefreshStrategy(String str) {
        if (checkHolderIsNull() || TextUtils.isEmpty(str)) {
            return;
        }
        ALog.m357i("awcn.StrategyCenter", "force refresh strategy", null, "host", str);
        this.holder.getCurrStrategyTable().sendAmdcRequest(str, true);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public void registerListener(IStrategyListener iStrategyListener) {
        ALog.m356e("awcn.StrategyCenter", "registerListener", null, "listener", this.listeners);
        if (iStrategyListener != null) {
            this.listeners.add(iStrategyListener);
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public void unregisterListener(IStrategyListener iStrategyListener) {
        ALog.m356e("awcn.StrategyCenter", "unregisterListener", null, "listener", this.listeners);
        this.listeners.remove(iStrategyListener);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getUnitByHost(String str) {
        if (checkHolderIsNull()) {
            return null;
        }
        return this.holder.strategyConfig.getUnitByHost(str);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getClientIp() {
        if (checkHolderIsNull()) {
            return "";
        }
        return this.holder.getCurrStrategyTable().clientIp;
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public void notifyConnEvent(String str, IConnStrategy iConnStrategy, ConnEvent connEvent) {
        if (checkHolderIsNull() || iConnStrategy == null || !(iConnStrategy instanceof IPConnStrategy)) {
            return;
        }
        IPConnStrategy iPConnStrategy = (IPConnStrategy) iConnStrategy;
        if (iPConnStrategy.ipSource == 1) {
            this.holder.localDnsStrategyTable.notifyConnEvent(str, iConnStrategy, connEvent);
        } else if (iPConnStrategy.ipSource == 0) {
            this.holder.getCurrStrategyTable().notifyConnEvent(str, iConnStrategy, connEvent);
        }
    }

    public final boolean checkHolderIsNull() {
        if (this.holder != null) {
            return false;
        }
        ALog.m359w("StrategyCenter not initialized", null, "isInitialized", Boolean.valueOf(this.isInitialized));
        return true;
    }

    @Override // anet.channel.strategy.dispatch.HttpDispatcher.IDispatchEventListener
    public void onEvent(DispatchEvent dispatchEvent) {
        AmdcStatistic amdcStatistic;
        JSONObject jSONObject;
        if (dispatchEvent.eventType != 1 || this.holder == null || (amdcStatistic = dispatchEvent.amdcStatistic) == null) {
            return;
        }
        amdcStatistic.eventStartTime = System.currentTimeMillis();
        try {
            jSONObject = (JSONObject) dispatchEvent.extraObject;
            if (jSONObject != null) {
                try {
                    jSONObject.put("st", dispatchEvent.amdcStatistic.f131st);
                    jSONObject.put(C13009t.f54762w, dispatchEvent.amdcStatistic.f130rm);
                } catch (Throwable th) {
                    th = th;
                    ALog.m355e("awcn.StrategyCenter", "[smooth] onEvent failed", null, th, new Object[0]);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            jSONObject = null;
        }
        StrategyResultParser.HttpDnsResponse httpDnsResponse = StrategyResultParser.parse(jSONObject);
        dispatchEvent.amdcStatistic.responseResultParseTimeEnd = System.currentTimeMillis();
        AmdcStatistic amdcStatistic2 = dispatchEvent.amdcStatistic;
        amdcStatistic2.responseResultParseTime = amdcStatistic2.responseResultParseTimeEnd - amdcStatistic2.eventStartTime;
        if (httpDnsResponse == null) {
            ALog.m356e("awcn.StrategyCenter", "[ap] receive amdc event， response null", null, new Object[0]);
            return;
        }
        httpDnsResponse.statusChangeType = amdcStatistic2.statusChangeType;
        ALog.m356e("awcn.StrategyCenter", "[ap] [amdc_file] receive response, Client_IP=" + httpDnsResponse.clientIp + " ,accessPoint=" + httpDnsResponse.accessPoint, null, new Object[0]);
        dispatchEvent.setAccessPoint(httpDnsResponse.accessPoint);
        StrategyInfoHolder strategyInfoHolder = this.holder;
        AmdcStatistic amdcStatistic3 = dispatchEvent.amdcStatistic;
        strategyInfoHolder.update(amdcStatistic3 != null && amdcStatistic3.isForceCellular, httpDnsResponse);
        dispatchEvent.amdcStatistic.responseUpdateTimeEnd = System.currentTimeMillis();
        AmdcStatistic amdcStatistic4 = dispatchEvent.amdcStatistic;
        amdcStatistic4.responseUpdateTime = amdcStatistic4.responseUpdateTimeEnd - amdcStatistic4.responseResultParseTimeEnd;
        saveData();
        dispatchEvent.amdcStatistic.responseSaveDataTimeEnd = System.currentTimeMillis();
        AmdcStatistic amdcStatistic5 = dispatchEvent.amdcStatistic;
        amdcStatistic5.responseSaveDataTime = amdcStatistic5.responseSaveDataTimeEnd - amdcStatistic5.responseUpdateTimeEnd;
        this.holder.startHttp3Detect(httpDnsResponse.accessPoint, httpDnsResponse.clientIp);
        dispatchEvent.amdcStatistic.responseH3DetectTimeEnd = System.currentTimeMillis();
        AmdcStatistic amdcStatistic6 = dispatchEvent.amdcStatistic;
        amdcStatistic6.responseH3DetectTime = amdcStatistic6.responseH3DetectTimeEnd - amdcStatistic6.responseSaveDataTimeEnd;
        Iterator<IStrategyListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onStrategyUpdated(httpDnsResponse);
            } catch (Exception e) {
                ALog.m355e("awcn.StrategyCenter", "[smooth] onStrategyUpdated failed", null, e, new Object[0]);
            }
        }
        dispatchEvent.amdcStatistic.responseListenerTimeEnd = System.currentTimeMillis();
        AmdcStatistic amdcStatistic7 = dispatchEvent.amdcStatistic;
        amdcStatistic7.responseListenerTime = amdcStatistic7.responseListenerTimeEnd - amdcStatistic7.responseH3DetectTimeEnd;
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public synchronized void saveData() {
        ALog.m357i("awcn.StrategyCenter", "saveData", null, new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastPersistentTime > 30000) {
            this.lastPersistentTime = jCurrentTimeMillis;
            AmdcThreadPoolExecutor.scheduleTask(new Runnable() { // from class: anet.channel.strategy.StrategyInstance.1
                @Override // java.lang.Runnable
                public void run() {
                    if (StrategyInstance.this.checkHolderIsNull()) {
                        return;
                    }
                    StrategyInstance.this.holder.saveData();
                }
            }, 500L);
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public boolean isContainHttp3() {
        return isContainHttp3.get();
    }
}
