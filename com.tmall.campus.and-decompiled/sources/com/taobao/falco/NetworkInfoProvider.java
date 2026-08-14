package com.taobao.falco;

import android.content.Context;
import android.net.wifi.WifiManager;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.Inet64Util;
import anetwork.channel.monitor.NetworkMetricsHelper;
import anetwork.channel.monitor.NetworkQualityMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.analysis.p1452v3.FalcoGlobal;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.falco.FalcoEnvironmentImpl;
import java.util.concurrent.TimeUnit;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkInfoProvider implements NetworkStatusHelper.INetworkStatusChangeListener, NetworkStatusHelper.IVpnProxyStatusChangeListener {
    public final FalcoEnvironmentImpl mEnv;
    public volatile boolean mIsRegisteredUt;
    public volatile boolean mIsReportUt;
    public int mNetQualityLevel = -1;
    public long mQualityCheckPeriodMillis = 1000;
    public volatile Record mRecord = new Record(new FalcoNetworkInfo());

    public static int getProxyType(boolean z, boolean z2) {
        if (z && z2) {
            return 3;
        }
        if (z) {
            return 2;
        }
        return z2 ? 1 : 0;
    }

    public NetworkInfoProvider(FalcoEnvironmentImpl falcoEnvironmentImpl) {
        this.mEnv = falcoEnvironmentImpl;
    }

    public void init(boolean z) {
        this.mIsReportUt = z;
        ThreadPoolExecutorFactory.submitFalcoEnvTask(new Runnable() { // from class: com.taobao.falco.NetworkInfoProvider.1
            @Override // java.lang.Runnable
            public void run() {
                NetworkInfoProvider.this.triggerOnceManually();
            }
        });
        NetworkStatusHelper.addStatusChangeListener(this);
        NetworkStatusHelper.registerVpnProxyStatusListener(this);
    }

    public FalcoNetworkInfo networkInfo() {
        return this.mRecord.networkInfo;
    }

    public FalcoNetworkMetrics networkMetrics() {
        double srttAvgCDN = NetworkMetricsHelper.getSrttAvgCDN();
        double srttMaxCDN = NetworkMetricsHelper.getSrttMaxCDN();
        double srttMinCDN = NetworkMetricsHelper.getSrttMinCDN();
        double srttAvgIDC = NetworkMetricsHelper.getSrttAvgIDC();
        double srttMaxIDC = NetworkMetricsHelper.getSrttMaxIDC();
        double srttMinIDC = NetworkMetricsHelper.getSrttMinIDC();
        double frttAvgCDN = NetworkMetricsHelper.getFrttAvgCDN();
        double frttMaxCDN = NetworkMetricsHelper.getFrttMaxCDN();
        double frttMinCDN = NetworkMetricsHelper.getFrttMinCDN();
        double frttAvgIDC = NetworkMetricsHelper.getFrttAvgIDC();
        double frttMaxIDC = NetworkMetricsHelper.getFrttMaxIDC();
        double frttMinIDC = NetworkMetricsHelper.getFrttMinIDC();
        double lossratioAvgCDN = NetworkMetricsHelper.getLossratioAvgCDN();
        double lossratioMaxCDN = NetworkMetricsHelper.getLossratioMaxCDN();
        double lossratioAvgIDC = NetworkMetricsHelper.getLossratioAvgIDC();
        double lossratioMaxIDC = NetworkMetricsHelper.getLossratioMaxIDC();
        FalcoNetworkMetrics falcoNetworkMetrics = new FalcoNetworkMetrics();
        if (Double.isNaN(srttAvgCDN)) {
            srttAvgCDN = -1.0d;
        }
        falcoNetworkMetrics.srttAvgCDN = srttAvgCDN;
        if (Double.isNaN(srttMaxCDN)) {
            srttMaxCDN = -1.0d;
        }
        falcoNetworkMetrics.srttMaxCDN = srttMaxCDN;
        if (Double.isNaN(srttMinCDN)) {
            srttMinCDN = -1.0d;
        }
        falcoNetworkMetrics.srttMinCDN = srttMinCDN;
        if (Double.isNaN(srttAvgIDC)) {
            srttAvgIDC = -1.0d;
        }
        falcoNetworkMetrics.srttAvgIDC = srttAvgIDC;
        if (Double.isNaN(srttMaxIDC)) {
            srttMaxIDC = -1.0d;
        }
        falcoNetworkMetrics.srttMaxIDC = srttMaxIDC;
        if (Double.isNaN(srttMinIDC)) {
            srttMinIDC = -1.0d;
        }
        falcoNetworkMetrics.srttMinIDC = srttMinIDC;
        if (Double.isNaN(frttAvgCDN)) {
            frttAvgCDN = -1.0d;
        }
        falcoNetworkMetrics.frttAvgCDN = frttAvgCDN;
        falcoNetworkMetrics.frttMaxCDN = Double.isNaN(frttMaxCDN) ? -1.0d : frttMaxCDN;
        falcoNetworkMetrics.frttMinCDN = Double.isNaN(frttMinCDN) ? -1.0d : frttMinCDN;
        falcoNetworkMetrics.frttAvgIDC = Double.isNaN(frttAvgIDC) ? -1.0d : frttAvgIDC;
        falcoNetworkMetrics.frttMaxIDC = Double.isNaN(frttMaxIDC) ? -1.0d : frttMaxIDC;
        falcoNetworkMetrics.frttMinIDC = Double.isNaN(frttMinIDC) ? -1.0d : frttMinIDC;
        falcoNetworkMetrics.lossratioAvgCDN = Double.isNaN(lossratioAvgCDN) ? -1.0d : lossratioAvgCDN;
        falcoNetworkMetrics.lossratioMaxCDN = Double.isNaN(lossratioMaxCDN) ? -1.0d : lossratioMaxCDN;
        falcoNetworkMetrics.lossratioAvgIDC = Double.isNaN(lossratioAvgIDC) ? -1.0d : lossratioAvgIDC;
        falcoNetworkMetrics.lossratioMaxIDC = Double.isNaN(lossratioMaxIDC) ? -1.0d : lossratioMaxIDC;
        falcoNetworkMetrics.recentWinCount = NetworkMetricsHelper.getRecentWinCount();
        falcoNetworkMetrics.recentWinFail = NetworkMetricsHelper.getRecentWinFail();
        falcoNetworkMetrics.recentWinBWE = NetworkMetricsHelper.getRecentWinBWE();
        falcoNetworkMetrics.mtuCDN = NetworkMetricsHelper.getMtuCDN();
        falcoNetworkMetrics.mtuIDC = NetworkMetricsHelper.getMtuIDC();
        falcoNetworkMetrics.signalDBM = NetworkMetricsHelper.getSignalDBM();
        falcoNetworkMetrics.signalRSSI = NetworkMetricsHelper.getSignalRSSI();
        falcoNetworkMetrics.signalSINR = NetworkMetricsHelper.getSignalSINR();
        falcoNetworkMetrics.score = NetworkMetricsHelper.getSore();
        falcoNetworkMetrics.netQualityLevel = this.mRecord.networkInfo.netQualityLevel;
        return falcoNetworkMetrics;
    }

    @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
    public void onNetworkStatusChanged(final NetworkStatusHelper.NetworkStatus networkStatus) {
        ThreadPoolExecutorFactory.submitFalcoEnvTask(new Runnable() { // from class: com.taobao.falco.NetworkInfoProvider.2
            @Override // java.lang.Runnable
            public void run() {
                NetworkInfoProvider.this.doUpdateNetworkInfo(networkStatus);
            }
        });
    }

    @Override // anet.channel.status.NetworkStatusHelper.IVpnProxyStatusChangeListener
    public void onVpnProxyStatusChanged(final boolean z, final boolean z2) {
        ThreadPoolExecutorFactory.submitFalcoEnvTask(new Runnable() { // from class: com.taobao.falco.NetworkInfoProvider.3
            @Override // java.lang.Runnable
            public void run() {
                NetworkInfoProvider.this.doUpdateVpnInfo(z, z2);
            }
        });
    }

    public final void triggerOnceManually() {
        FalcoNetworkInfo falcoNetworkInfoObtainNetworkInfo = obtainNetworkInfo(NetworkStatusHelper.getStatus());
        Record record = new Record(falcoNetworkInfoObtainNetworkInfo);
        updateRecord(record, "NetworkInfo Init|falcoId=" + record.falcoId + ", " + falcoNetworkInfoObtainNetworkInfo);
        this.mEnv.notify(falcoNetworkInfoObtainNetworkInfo);
        ThreadPoolExecutorFactory.submitFalcoEnvTask(new NetQualityCheckTask(this), getQualityCheckPeriodMillis(), TimeUnit.MILLISECONDS);
    }

    public final void doUpdateNetworkInfo(NetworkStatusHelper.NetworkStatus networkStatus) {
        FalcoNetworkInfo falcoNetworkInfoObtainNetworkInfo = obtainNetworkInfo(networkStatus);
        Record record = new Record(falcoNetworkInfoObtainNetworkInfo);
        updateRecord(record, "NetworkInfo Update|falcoId=" + record.falcoId + ", " + falcoNetworkInfoObtainNetworkInfo);
        this.mEnv.notify(falcoNetworkInfoObtainNetworkInfo);
    }

    public final void doUpdateVpnInfo(boolean z, boolean z2) {
        FalcoNetworkInfo falcoNetworkInfo = this.mRecord.networkInfo;
        FalcoNetworkInfo falcoNetworkInfo2 = new FalcoNetworkInfo();
        falcoNetworkInfo2.netType = falcoNetworkInfo.netType;
        falcoNetworkInfo2.apn = falcoNetworkInfo.apn;
        falcoNetworkInfo2.wifiSsid = falcoNetworkInfo.wifiSsid;
        falcoNetworkInfo2.carrier = falcoNetworkInfo.carrier;
        falcoNetworkInfo2.isAirplaneMode = falcoNetworkInfo.isAirplaneMode;
        falcoNetworkInfo2.isWifiEnabled = falcoNetworkInfo.isWifiEnabled;
        int i = falcoNetworkInfo.isCellularRestricted;
        falcoNetworkInfo2.isWifiRestricted = i;
        falcoNetworkInfo2.isCellularRestricted = i;
        falcoNetworkInfo2.proxyType = getProxyType(z, z2);
        falcoNetworkInfo2.ipStack = falcoNetworkInfo.ipStack;
        int rUMNetworkQualityLevel = NetworkQualityMonitor.getRUMNetworkQualityLevel();
        this.mNetQualityLevel = rUMNetworkQualityLevel;
        falcoNetworkInfo2.netQualityLevel = rUMNetworkQualityLevel;
        Record record = new Record(falcoNetworkInfo2);
        updateRecord(record, "NetworkInfo Update|falcoId=" + record.falcoId + ", proxyType=" + falcoNetworkInfo2.proxyType);
        this.mEnv.notify(falcoNetworkInfo2);
    }

    public final void doUpdateQualityLevel(int i) {
        FalcoNetworkInfo falcoNetworkInfo = this.mRecord.networkInfo;
        FalcoNetworkInfo falcoNetworkInfo2 = new FalcoNetworkInfo();
        falcoNetworkInfo2.netType = falcoNetworkInfo.netType;
        falcoNetworkInfo2.apn = falcoNetworkInfo.apn;
        falcoNetworkInfo2.wifiSsid = falcoNetworkInfo.wifiSsid;
        falcoNetworkInfo2.carrier = falcoNetworkInfo.carrier;
        falcoNetworkInfo2.isAirplaneMode = falcoNetworkInfo.isAirplaneMode;
        falcoNetworkInfo2.isWifiEnabled = falcoNetworkInfo.isWifiEnabled;
        int i2 = falcoNetworkInfo.isCellularRestricted;
        falcoNetworkInfo2.isWifiRestricted = i2;
        falcoNetworkInfo2.isCellularRestricted = i2;
        falcoNetworkInfo2.proxyType = falcoNetworkInfo.proxyType;
        falcoNetworkInfo2.ipStack = falcoNetworkInfo.ipStack;
        this.mNetQualityLevel = i;
        falcoNetworkInfo2.netQualityLevel = i;
        Record record = new Record(falcoNetworkInfo2);
        updateRecord(record, "NetworkInfo Update|falcoId=" + record.falcoId + ", netQualityLevel=" + falcoNetworkInfo2.netQualityLevel);
        this.mEnv.notify(falcoNetworkInfo2);
    }

    public final void updateRecord(Record record, String str) {
        String str2;
        Record record2 = record;
        this.mRecord = record2;
        if (this.mIsReportUt) {
            if (this.mIsRegisteredUt) {
                str2 = "isAirplaneMode";
            } else {
                this.mIsRegisteredUt = true;
                MeasureSet measureSetCreate = MeasureSet.create();
                measureSetCreate.addMeasure("isAirplaneMode");
                measureSetCreate.addMeasure("isWifiEnabled");
                measureSetCreate.addMeasure("isWifiRestricted");
                measureSetCreate.addMeasure("isCellularRestricted");
                measureSetCreate.addMeasure("proxyType");
                measureSetCreate.addMeasure("ipStack");
                measureSetCreate.addMeasure("netQualityLevel");
                str2 = "isAirplaneMode";
                DimensionSet dimensionSetCreate = DimensionSet.create();
                dimensionSetCreate.addDimension("falcoId");
                dimensionSetCreate.addDimension(XStateConstants.KEY_NETTYPE);
                dimensionSetCreate.addDimension("apn");
                dimensionSetCreate.addDimension("wifiSsid");
                dimensionSetCreate.addDimension("carrier");
                AppMonitorAdapter.register("falco", "falco_network", measureSetCreate, dimensionSetCreate, true);
            }
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            record2 = record;
            measureValueSetCreate.setValue(str2, record2.networkInfo.isAirplaneMode);
            measureValueSetCreate.setValue("isWifiEnabled", record2.networkInfo.isWifiEnabled);
            measureValueSetCreate.setValue("isWifiRestricted", record2.networkInfo.isWifiRestricted);
            measureValueSetCreate.setValue("isCellularRestricted", record2.networkInfo.isCellularRestricted);
            measureValueSetCreate.setValue("proxyType", record2.networkInfo.proxyType);
            measureValueSetCreate.setValue("ipStack", record2.networkInfo.ipStack);
            measureValueSetCreate.setValue("netQualityLevel", record2.networkInfo.netQualityLevel);
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("falcoId", record2.falcoId);
            dimensionValueSetCreate.setValue(XStateConstants.KEY_NETTYPE, record2.networkInfo.netType);
            dimensionValueSetCreate.setValue("apn", record2.networkInfo.apn);
            dimensionValueSetCreate.setValue("wifiSsid", record2.networkInfo.wifiSsid);
            dimensionValueSetCreate.setValue("carrier", record2.networkInfo.carrier);
            AppMonitorAdapter.commitStat("falco", "falco_network", dimensionValueSetCreate, measureValueSetCreate);
        }
        this.mEnv.log(str);
        this.mEnv.update(FalcoEnvironmentImpl.Category.NETWORK, record2.falcoId);
    }

    public final FalcoNetworkInfo obtainNetworkInfo(NetworkStatusHelper.NetworkStatus networkStatus) {
        String type = networkStatus.getType();
        FalcoNetworkInfo falcoNetworkInfo = new FalcoNetworkInfo();
        if ("NONE".equals(type) || "NO".equals(type)) {
            type = "NoNetwork";
        }
        falcoNetworkInfo.netType = type;
        falcoNetworkInfo.apn = NetworkStatusHelper.getApn();
        falcoNetworkInfo.wifiSsid = NetworkStatusHelper.getWifiSSID();
        falcoNetworkInfo.carrier = NetworkStatusHelper.getCarrier();
        falcoNetworkInfo.isAirplaneMode = NetworkStatusHelper.isAirplaneMode();
        falcoNetworkInfo.isWifiEnabled = isWifiEnabled();
        falcoNetworkInfo.isWifiRestricted = NetworkStatusHelper.isWifiRestricted();
        falcoNetworkInfo.isCellularRestricted = NetworkStatusHelper.isCellularRestricted();
        falcoNetworkInfo.proxyType = getProxyType(NetworkStatusHelper.isVpn(), NetworkStatusHelper.isProxy());
        falcoNetworkInfo.ipStack = Inet64Util.getStackType();
        int rUMNetworkQualityLevel = NetworkQualityMonitor.getRUMNetworkQualityLevel();
        this.mNetQualityLevel = rUMNetworkQualityLevel;
        falcoNetworkInfo.netQualityLevel = rUMNetworkQualityLevel;
        return falcoNetworkInfo;
    }

    public final long getQualityCheckPeriodMillis() {
        long j = this.mQualityCheckPeriodMillis;
        if (j >= 10000) {
            return j;
        }
        long j2 = j << 1;
        this.mQualityCheckPeriodMillis = j2 <= 10000 ? j2 : 10000L;
        return j;
    }

    public static int isWifiEnabled() {
        WifiManager wifiManager;
        Context contextRetrieveContext = FalcoGlobal.retrieveContext();
        if (contextRetrieveContext == null || (wifiManager = (WifiManager) contextRetrieveContext.getApplicationContext().getSystemService(UtilityImpl.NET_TYPE_WIFI)) == null) {
            return -1;
        }
        return wifiManager.isWifiEnabled() ? 1 : 0;
    }

    public static final class Record {
        public final String falcoId = FalcoUtils.falcoId();
        public final FalcoNetworkInfo networkInfo;

        public Record(FalcoNetworkInfo falcoNetworkInfo) {
            this.networkInfo = falcoNetworkInfo;
        }
    }

    public static final class NetQualityCheckTask implements Runnable {
        public final NetworkInfoProvider provider;

        public NetQualityCheckTask(NetworkInfoProvider networkInfoProvider) {
            this.provider = networkInfoProvider;
        }

        @Override // java.lang.Runnable
        public void run() {
            int rUMNetworkQualityLevel = NetworkQualityMonitor.getRUMNetworkQualityLevel();
            if (rUMNetworkQualityLevel != this.provider.mNetQualityLevel) {
                this.provider.doUpdateQualityLevel(rUMNetworkQualityLevel);
            }
            ThreadPoolExecutorFactory.submitFalcoEnvTask(this, this.provider.getQualityCheckPeriodMillis(), TimeUnit.MILLISECONDS);
        }
    }
}
