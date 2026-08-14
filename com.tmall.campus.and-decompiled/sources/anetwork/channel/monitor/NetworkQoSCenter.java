package anetwork.channel.monitor;

import android.net.Network;
import android.os.Handler;
import android.os.HandlerThread;
import anet.channel.AwcnConfig;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import anetwork.channel.entity.RequestConfig;
import com.anythink.core.p215e.C5263b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes.dex */
public class NetworkQoSCenter {
    public ConcurrentHashMap<String, BWEstimator> domainsCellBWEstimators;
    public ConcurrentHashMap<String, BWEstimator> domainsWiFiBWEstimators;
    public BWEstimator globalBWEstimator;
    public HandlerThread handlerThread;
    public ConcurrentHashMap<String, BWEstimator> sceneBWEstimators;
    public Handler updateHandler;
    public static long lastPrintTime = System.currentTimeMillis();
    public static NetworkQoSCenter instance = new NetworkQoSCenter();
    public SimplePerformanceMonitor cellularPerformanceMonitor = new SimplePerformanceMonitor(true);
    public SimplePerformanceMonitor wifiPerformanceMonitor = new SimplePerformanceMonitor(false);
    public FragmentationRecommender fragmentationRecommender = new FragmentationRecommender();

    public static NetworkQoSCenter getInstance() {
        return instance;
    }

    public NetworkQoSCenter() {
        this.handlerThread = null;
        this.updateHandler = null;
        this.globalBWEstimator = null;
        this.domainsWiFiBWEstimators = null;
        this.domainsCellBWEstimators = null;
        this.sceneBWEstimators = null;
        HandlerThread handlerThread = new HandlerThread("BWEstimatorHandlerThread");
        this.handlerThread = handlerThread;
        handlerThread.start();
        this.updateHandler = new Handler(this.handlerThread.getLooper());
        this.globalBWEstimator = new BWEstimator();
        this.domainsWiFiBWEstimators = new ConcurrentHashMap<>();
        this.domainsCellBWEstimators = new ConcurrentHashMap<>();
        this.sceneBWEstimators = new ConcurrentHashMap<>();
    }

    public void update(final String str, final long j, final long j2) {
        NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
        if (status == null) {
            return;
        }
        final int i = status.isMobile() ? 1 : 2;
        this.updateHandler.post(new Runnable() { // from class: anetwork.channel.monitor.NetworkQoSCenter.1
            @Override // java.lang.Runnable
            public void run() {
                BWEstimator bWEstimator;
                String str2;
                NetworkQoSCenter.this.globalBWEstimator.update("global", j, j2);
                NetworkQoSCenter.this.dueToSceneBWEstimators(str, "video", j, j2);
                int i2 = i;
                ConcurrentHashMap concurrentHashMap = i2 == 1 ? NetworkQoSCenter.this.domainsCellBWEstimators : i2 == 2 ? NetworkQoSCenter.this.domainsWiFiBWEstimators : null;
                if (concurrentHashMap == null || (str2 = str) == null) {
                    bWEstimator = null;
                } else {
                    bWEstimator = (BWEstimator) concurrentHashMap.get(str2);
                    if (bWEstimator == null) {
                        bWEstimator = new BWEstimator();
                        concurrentHashMap.put(str, bWEstimator);
                    }
                    bWEstimator.update(C5263b.a.f18272H, j, j2);
                }
                NetworkQualityMonitor networkQualityMonitor = NetworkQualityMonitor.getInstance();
                if (networkQualityMonitor != null) {
                    networkQualityMonitor.updateGlobalQualityLevel(NetworkQoSCenter.this.globalBWEstimator.getQualityLevel(), NetworkQoSCenter.this.globalBWEstimator.prediction());
                    networkQualityMonitor.updateDomainQualityLevel(str, bWEstimator.getQualityLevel(), bWEstimator.prediction());
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (System.currentTimeMillis() - NetworkQoSCenter.lastPrintTime > 5000) {
                        long unused = NetworkQoSCenter.lastPrintTime = jCurrentTimeMillis;
                        ALog.m356e("anet.BWEstimator", "[Qos Interval] last window update globalQualityLevel=[" + NetworkQoSCenter.this.globalBWEstimator.getQualityLevel() + "] ,cur prediction=" + NetworkQoSCenter.this.globalBWEstimator.prediction() + " ,cur actual=" + NetworkQoSCenter.this.globalBWEstimator.actual(), null, new Object[0]);
                    }
                }
            }
        });
    }

    public final void dueToSceneBWEstimators(String str, String str2, long j, long j2) {
        try {
            if (this.sceneBWEstimators == null || str == null || str2 == null || !AwcnConfig.isHostInBWEstimatorList(str, str2)) {
                return;
            }
            BWEstimator bWEstimator = this.sceneBWEstimators.get(str2);
            if (bWEstimator == null) {
                bWEstimator = new BWEstimator();
                this.sceneBWEstimators.put(str2, bWEstimator);
            }
            bWEstimator.update(str2, j, j2);
        } catch (Throwable th) {
            ALog.m355e("anet.NetworkQoSCenter", "[dueToSceneBWEstimators] error", null, th, new Object[0]);
        }
    }

    public double getBandwidth(int i, int i2, String str) {
        NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
        if (status == null) {
            return -1.0d;
        }
        return getBandwidth(i, i2, str, status.isMobile() ? 1 : 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double getBandwidth(int i, int i2, String str, int i3) {
        BWEstimator bWEstimator;
        if (i == 0) {
            bWEstimator = this.globalBWEstimator;
        } else if (i != 1 || str == null) {
            bWEstimator = null;
        } else if (i3 == 1) {
            bWEstimator = this.domainsCellBWEstimators.get(str);
        } else if (i3 == 2) {
            bWEstimator = this.domainsWiFiBWEstimators.get(str);
        }
        if (bWEstimator == null) {
            return -1.0d;
        }
        if (i2 == 0) {
            return bWEstimator.actual();
        }
        if (i2 == 1) {
            return bWEstimator.prediction();
        }
        return -1.0d;
    }

    public static int getRequestPriority(RequestConfig requestConfig) {
        int i = 4;
        if (requestConfig == null) {
            return 4;
        }
        String flowRefer = requestConfig.getFlowRefer();
        if (flowRefer == null) {
            requestConfig.priority = 4;
            return 4;
        }
        if (!AwcnConfig.isSupportQoS(flowRefer)) {
            requestConfig.priority = 4;
            return 4;
        }
        ALog.m356e("anet.NetworkQoSCenter", "[QoS] f-refer:" + flowRefer + ", QoS=YES", requestConfig.seqNo, new Object[0]);
        String priorityLevel = requestConfig.getPriorityLevel();
        if (priorityLevel == null) {
            ALog.m356e("anet.NetworkQoSCenter", "[QoS] f-priority-level : null", requestConfig.seqNo, new Object[0]);
            requestConfig.priority = 4;
            return 4;
        }
        if (priorityLevel.equalsIgnoreCase("high")) {
            ALog.m356e("anet.NetworkQoSCenter", "[QoS] f-priority-level : high", requestConfig.seqNo, new Object[0]);
            i = 0;
        } else if (priorityLevel.equalsIgnoreCase("low")) {
            ALog.m356e("anet.NetworkQoSCenter", "[QoS] f-priority-level : low", requestConfig.seqNo, new Object[0]);
            i = 9;
        } else {
            ALog.m356e("anet.NetworkQoSCenter", "[QoS] f-priority-level : " + priorityLevel, requestConfig.seqNo, new Object[0]);
        }
        requestConfig.priority = i;
        return i;
    }

    public FragmentationRecommender getFragmentationRecommender() {
        return this.fragmentationRecommender;
    }

    public void input(long j, long j2, long j3, boolean z, int i) {
        ALog.m357i("anet.NetworkQoSCenter", "[fragmentation] input QoS data: traffic=[" + j + "], elapse=[" + j2 + "], srtt=[" + j3 + "] + isCDN=[" + z + "], path=[" + i + "]", null, new Object[0]);
        if (i == 1) {
            this.cellularPerformanceMonitor.input(j, j2, j3, z);
        } else if (i == 2) {
            this.wifiPerformanceMonitor.input(j, j2, j3, z);
        }
    }

    public double getBandwidthPrediction(int i, boolean z) {
        double bandwidthPrediction;
        if (i == 1) {
            bandwidthPrediction = this.cellularPerformanceMonitor.getBandwidthPrediction(z);
        } else {
            bandwidthPrediction = i == 2 ? this.wifiPerformanceMonitor.getBandwidthPrediction(z) : 0.0d;
        }
        ALog.m356e("anet.NetworkQoSCenter", "[fragmentation] getBandwidthPrediction(path:" + i + ", isCdn:" + z + ") =>" + bandwidthPrediction, null, new Object[0]);
        return bandwidthPrediction;
    }

    public static int getNetworkQosSmoothWindowSize() {
        int networkQosSmoothWindowSize = AwcnConfig.getNetworkQosSmoothWindowSize();
        if (networkQosSmoothWindowSize <= 0) {
            return 32;
        }
        return networkQosSmoothWindowSize;
    }

    public class FragmentationRecommender {
        public FragmentationRecommender() {
        }

        public ArrayList<Fragment> getFragmentation(long j, boolean z, boolean z2, NetworkStatusHelper.NetworkStatus networkStatus) {
            if (networkStatus == null || j <= AwcnConfig.getFragmentFileLengthThreshold()) {
                return null;
            }
            long fragmentSize = AwcnConfig.getFragmentSize();
            if (fragmentSize <= 0 || fragmentSize > j) {
                ALog.m357i("anet.NetworkQoSCenter", "[fragmentation] configured fragment size error: bs=[" + fragmentSize + "] + fl=[" + j + "]", null, new Object[0]);
                return null;
            }
            ArrayList<Fragment> arrayListAllocateFragments = allocateFragments(j, fragmentSize);
            if (arrayListAllocateFragments == null || arrayListAllocateFragments.isEmpty()) {
                return null;
            }
            routingFragments(arrayListAllocateFragments, z, z2, networkStatus);
            return arrayListAllocateFragments;
        }

        public ArrayList<Fragment> getFragmentation(String str, boolean z, boolean z2, NetworkStatusHelper.NetworkStatus networkStatus) {
            ArrayList<Fragment> arrayListAllocateFragments;
            if (str == null || networkStatus == null || (arrayListAllocateFragments = allocateFragments(str)) == null || arrayListAllocateFragments.isEmpty()) {
                return null;
            }
            routingFragments(arrayListAllocateFragments, z, z2, networkStatus);
            return arrayListAllocateFragments;
        }

        public final ArrayList<Fragment> allocateFragments(long j, long j2) {
            ArrayList<Fragment> arrayList = new ArrayList<>();
            long j3 = 0;
            int i = 0;
            while (j3 < j) {
                long j4 = j3 + j2;
                long j5 = j4 - 1;
                if (j5 >= j) {
                    j5 = j - 1;
                }
                arrayList.add(new Fragment(j3, j5, i));
                i++;
                j3 = j4;
            }
            ALog.m356e("anet.NetworkQoSCenter", "[fragmentation] allocate fragments: c=[" + i + "], fl=[" + j + "], bs=[" + j2 + "]", null, new Object[0]);
            return arrayList;
        }

        public final ArrayList<Fragment> allocateFragments(String str) {
            String[] strArrSplit;
            String[] strArrSplit2;
            ArrayList<Fragment> arrayList = null;
            if (str != null && str.length() >= 5 && (strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA)) != null && strArrSplit.length != 0) {
                arrayList = new ArrayList<>();
                for (String str2 : strArrSplit) {
                    if (str2 != null && (strArrSplit2 = str2.trim().split("-")) != null && strArrSplit2.length == 3) {
                        arrayList.add(new Fragment(Long.parseLong(strArrSplit2[0]), Long.parseLong(strArrSplit2[1]), Integer.parseInt(strArrSplit2[2])));
                    }
                }
            }
            return arrayList;
        }

        public final void routingFragments(ArrayList<Fragment> arrayList, boolean z, boolean z2, NetworkStatusHelper.NetworkStatus networkStatus) {
            double cell4GBandwidthQualityCoeff;
            if (networkStatus.isMobile() || (networkStatus.isWifi() && !z2)) {
                int i = networkStatus.isMobile() ? 1 : 2;
                ALog.m356e("anet.NetworkQoSCenter", "[fragmentation] routing fragments to single net, isCellularAvailable=" + z2, null, new Object[0]);
                routingFragmentsSingleNet(arrayList, i, false);
                return;
            }
            Network cellularNetwork = NetworkStatusHelper.getCellularNetwork();
            NetworkStatusHelper.NetworkStatus networkStatus2 = NetworkStatusHelper.getNetworkStatus(cellularNetwork);
            NetworkQoSCenter networkQoSCenter = NetworkQoSCenter.getInstance();
            double bandwidthPrediction = networkQoSCenter.getBandwidthPrediction(2, z);
            double bandwidthPrediction2 = networkQoSCenter.getBandwidthPrediction(1, z);
            ALog.m356e("anet.NetworkQoSCenter", "[fragmentation] routing get raw bandwidth: wifi=[" + bandwidthPrediction + "], cellular=[" + bandwidthPrediction2 + "]", null, new Object[0]);
            if (bandwidthPrediction <= Double.MIN_VALUE && bandwidthPrediction2 <= Double.MIN_VALUE) {
                bandwidthPrediction = 100.0d;
                bandwidthPrediction2 = 50.0d;
            } else if (bandwidthPrediction2 <= Double.MIN_VALUE && cellularNetwork != null && (networkStatus2 == NetworkStatusHelper.NetworkStatus.G5 || networkStatus2 == NetworkStatusHelper.NetworkStatus.G4)) {
                bandwidthPrediction2 = bandwidthPrediction * 0.5d;
                ALog.m356e("anet.NetworkQoSCenter", "[fragmentation] routing reset cellular as half of wifi[" + bandwidthPrediction2 + "]", null, new Object[0]);
            }
            if (networkStatus2 == NetworkStatusHelper.NetworkStatus.G5) {
                cell4GBandwidthQualityCoeff = AwcnConfig.getCell5GBandwidthQualityCoeff();
                ALog.m356e("anet.NetworkQoSCenter", "[fragmentation] routing adjust cellular ratio coefficient in 5G, coeff=[" + cell4GBandwidthQualityCoeff + "]", null, new Object[0]);
            } else if (networkStatus2 == NetworkStatusHelper.NetworkStatus.G4) {
                cell4GBandwidthQualityCoeff = AwcnConfig.getCell4GBandwidthQualityCoeff();
                ALog.m356e("anet.NetworkQoSCenter", "[fragmentation] routing adjust cellular ratio coefficient in 4G, coeff=[" + cell4GBandwidthQualityCoeff + "]", null, new Object[0]);
            } else {
                ALog.m356e("anet.NetworkQoSCenter", "[fragmentation] routing adjust cellular ratio coeff=[0]", null, new Object[0]);
                cell4GBandwidthQualityCoeff = 0.0d;
            }
            double d = bandwidthPrediction2 * cell4GBandwidthQualityCoeff;
            ALog.m356e("anet.NetworkQoSCenter", "[fragmentation] routing adjust cellular bandwidth with coefficient: [" + d + "]", null, new Object[0]);
            double doublePathsSlipdownCoeff = AwcnConfig.getDoublePathsSlipdownCoeff();
            if (doublePathsSlipdownCoeff < 0.0d) {
                doublePathsSlipdownCoeff = 0.20000000298023224d;
            }
            double d2 = bandwidthPrediction + d;
            double d3 = bandwidthPrediction / d2;
            if (d / d2 < doublePathsSlipdownCoeff) {
                ALog.m356e("anet.NetworkQoSCenter", "[fragmentation] routing slip down to path of Wi-Fi", null, new Object[0]);
                routingFragmentsSingleNet(arrayList, 2, false);
            } else if (d3 < doublePathsSlipdownCoeff) {
                ALog.m356e("anet.NetworkQoSCenter", "[fragmentation] routing slip down to path of Cellular", null, new Object[0]);
                routingFragmentsSingleNet(arrayList, 1, true);
            } else {
                ALog.m356e("anet.NetworkQoSCenter", "[fragmentation] routing fragments with DOUBLE network-interface", null, new Object[0]);
                routingFragmentsDoubleNet(arrayList, d3);
            }
        }

        public final void routingFragmentsSingleNet(ArrayList<Fragment> arrayList, int i, boolean z) {
            int size = arrayList.size();
            Math.round(size / 2.0f);
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment = arrayList.get(i2);
                fragment.pathType = i;
                fragment.isMultipath = z;
            }
        }

        public final void routingFragmentsDoubleNet(ArrayList<Fragment> arrayList, double d) {
            int size = arrayList.size();
            int iRound = Math.round((float) (((double) size) * d));
            int i = 0;
            while (i < size) {
                Fragment fragment = arrayList.get(i);
                boolean z = true;
                fragment.pathType = i < iRound ? 2 : 1;
                if (i < iRound) {
                    z = false;
                }
                fragment.isMultipath = z;
                i++;
            }
        }

        public class Fragment {
            public int index;
            public boolean isMultipath = false;
            public int pathType;
            public long rangeEnd;
            public long rangeStart;

            public Fragment(long j, long j2, int i) {
                this.rangeStart = j;
                this.rangeEnd = j2;
                this.index = i;
            }
        }
    }

    public class SimplePerformanceMonitor {
        public SimpleSmoothWindow bandwidthWindowCDN;
        public SimpleSmoothWindow bandwidthWindowIDC;
        public boolean isMobile;
        public SimpleSmoothWindow srttWindowCDN;
        public SimpleSmoothWindow srttWindowIDC;

        public SimplePerformanceMonitor(boolean z) {
            this.isMobile = z;
            int networkQosSmoothWindowSize = NetworkQoSCenter.getNetworkQosSmoothWindowSize();
            this.bandwidthWindowIDC = NetworkQoSCenter.this.new SimpleSmoothWindow(networkQosSmoothWindowSize);
            this.bandwidthWindowCDN = NetworkQoSCenter.this.new SimpleSmoothWindow(networkQosSmoothWindowSize);
            this.srttWindowIDC = NetworkQoSCenter.this.new SimpleSmoothWindow(networkQosSmoothWindowSize);
            this.srttWindowCDN = NetworkQoSCenter.this.new SimpleSmoothWindow(networkQosSmoothWindowSize);
        }

        public void input(long j, long j2, long j3, boolean z) {
            if (z) {
                if (j2 > 0) {
                    this.bandwidthWindowCDN.add(j / j2);
                }
                if (j3 > 0) {
                    this.srttWindowCDN.add(j3);
                    return;
                }
                return;
            }
            if (j2 > 0) {
                this.bandwidthWindowIDC.add(j / j2);
            }
            if (j3 > 0) {
                this.srttWindowIDC.add(j3);
            }
        }

        public double getBandwidthPrediction(boolean z) {
            return (z ? this.bandwidthWindowCDN : this.bandwidthWindowIDC).getAverage();
        }
    }

    public class SimpleSmoothWindow {
        public int size;
        public Queue<Double> window = new LinkedList();
        public double sum = 0.0d;

        public SimpleSmoothWindow(int i) {
            this.size = i;
        }

        public synchronized void add(double d) {
            this.window.add(Double.valueOf(d));
            this.sum += d;
            if (this.window.size() > this.size) {
                this.sum -= this.window.remove().doubleValue();
            }
        }

        public synchronized double getAverage() {
            try {
                if (isEmpty()) {
                    return 0.0d;
                }
                if (this.window.size() > 10) {
                    filter();
                }
                return this.sum / ((double) this.window.size());
            } catch (Throwable th) {
                throw th;
            }
        }

        public final boolean isEmpty() {
            return this.window.isEmpty();
        }

        public final void filter() {
            int size = this.window.size();
            double[] dArr = new double[size];
            for (int i = 0; i < size; i++) {
                dArr[i] = this.window.poll().doubleValue();
            }
            Arrays.sort(dArr);
            int i2 = size / 2;
            double median = getMedian(Arrays.copyOfRange(dArr, 0, i2));
            double median2 = getMedian(Arrays.copyOfRange(dArr, i2, size));
            double d = (median2 - median) * 1.5d;
            double d2 = median - d;
            double d3 = median2 + d;
            this.sum = 0.0d;
            for (int i3 = 0; i3 < size; i3++) {
                double d4 = dArr[i3];
                if (d4 >= d2 && d4 <= d3) {
                    this.window.offer(Double.valueOf(d4));
                    this.sum += d4;
                }
            }
        }

        public final double getMedian(double[] dArr) {
            int length = dArr.length / 2;
            if (dArr.length % 2 == 0) {
                return (dArr[length - 1] + dArr[length]) / 2.0d;
            }
            return dArr[length];
        }
    }
}
