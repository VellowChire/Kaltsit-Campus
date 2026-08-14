package anet.channel.detect;

import android.text.TextUtils;
import android.util.Pair;
import anet.channel.AwcnConfig;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.mtop.intf.MtopUnitStrategy;

/* JADX INFO: loaded from: classes.dex */
public class RTTDetector implements IRTTDetector {
    public volatile String currentNetwork;
    public static final List<Integer> supportType = new ArrayList();
    public static final List<String> supportHost = new ArrayList();
    public volatile LimitedQueue<Pair<Long, Long>> mtopRecord = new LimitedQueue<>(10);
    public volatile LimitedQueue<Pair<Long, Long>> accsRecord = new LimitedQueue<>(10);

    public RTTDetector() {
        List<Integer> list = supportType;
        list.add(1);
        list.add(2);
        list.add(3);
        List<String> list2 = supportHost;
        list2.add(MtopUnitStrategy.GUIDE_ONLINE_DOMAIN);
        list2.add("msgacs.m.taobao.com");
    }

    public void register() {
        NetworkStatusHelper.addStatusChangeListener(new NetworkStatusHelper.INetworkStatusChangeListener() { // from class: anet.channel.detect.RTTDetector.1
            @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
            public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
                if (AwcnConfig.isRTTDetectEnable()) {
                    String uniqueId = NetworkStatusHelper.getUniqueId(networkStatus);
                    if (TextUtils.isEmpty(uniqueId) || !uniqueId.equalsIgnoreCase(RTTDetector.this.currentNetwork)) {
                        return;
                    }
                    RTTDetector.this.mtopRecord = new LimitedQueue(10);
                    RTTDetector.this.accsRecord = new LimitedQueue(10);
                    RTTDetector.this.currentNetwork = uniqueId;
                }
            }
        });
    }

    @Override // anet.channel.detect.IRTTDetector
    public void recordRTT(String str, int i, long j) {
        LimitedQueue<Pair<Long, Long>> limitedQueue;
        if (AwcnConfig.isRTTDetectEnable() && supportType.contains(Integer.valueOf(i)) && supportHost.contains(str) && j > 0) {
            try {
                if (MtopUnitStrategy.GUIDE_ONLINE_DOMAIN.equalsIgnoreCase(str)) {
                    limitedQueue = this.mtopRecord;
                } else {
                    limitedQueue = "msgacs.m.taobao.com".equalsIgnoreCase(str) ? this.accsRecord : null;
                }
                if (limitedQueue == null) {
                    return;
                }
                ALog.m356e("awcn.RTTDetector", "[recordRTT]", null, "host", str, "rtt", Long.valueOf(j));
                limitedQueue.add(Pair.create(Long.valueOf(System.currentTimeMillis()), Long.valueOf(j)));
            } catch (Throwable unused) {
                ALog.m356e("awcn.RTTDetector", "[recordRTT]error", null, new Object[0]);
            }
        }
    }
}
