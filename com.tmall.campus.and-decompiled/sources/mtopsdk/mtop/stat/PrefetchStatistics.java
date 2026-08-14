package mtopsdk.mtop.stat;

import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.MtopPrefetch;

/* JADX INFO: loaded from: classes8.dex */
public class PrefetchStatistics {
    private static final String MTOP_PREFETCH = "mtopPrefetch";
    private static final String MTOP_STATS_MODULE = "mtopsdk";
    private static final String TAG = "mtopsdk.PrefetchStatistics";
    private static volatile AtomicBoolean isRegistered = new AtomicBoolean(false);
    private String seqNo = "";
    private IUploadStats uploadStats;

    public PrefetchStatistics(IUploadStats iUploadStats) {
        this.uploadStats = iUploadStats;
    }

    public void doPrefetchCommit(String str, HashMap<String, String> map) {
        int i;
        if (map == null) {
            return;
        }
        String str2 = map.get(MtopPrefetch.IPrefetchCallback.DATA_SEQ);
        this.seqNo = str2;
        if (this.uploadStats == null) {
            TBSdkLog.m86611e(TAG, str2, "[doPrefetchCommit]register MtopStats error, uploadStats=null");
            return;
        }
        if (MtopPrefetch.IPrefetchCallback.PrefetchCallbackType.TYPE_HIT.equals(str)) {
            i = 1;
        } else if (MtopPrefetch.IPrefetchCallback.PrefetchCallbackType.TYPE_MISS.equals(str)) {
            i = 2;
        } else if (MtopPrefetch.IPrefetchCallback.PrefetchCallbackType.TYPE_EXPIRE.equals(str)) {
            i = 3;
        } else if (MtopPrefetch.IPrefetchCallback.PrefetchCallbackType.TYPE_CLEAR.equals(str)) {
            i = 4;
        } else {
            i = MtopPrefetch.IPrefetchCallback.PrefetchCallbackType.TYPE_MERGE.equals(str) ? 5 : 0;
        }
        if (isRegistered.compareAndSet(false, true)) {
            registerPrefetchStats();
        }
        try {
            HashMap map2 = new HashMap();
            map2.put("api", map.get(MtopPrefetch.IPrefetchCallback.DATA_API));
            map2.put("version", map.get(MtopPrefetch.IPrefetchCallback.DATA_VERSION));
            map2.put("key", map.get(MtopPrefetch.IPrefetchCallback.DATA_KEY));
            HashMap map3 = new HashMap();
            map3.put("time", Double.valueOf(Double.parseDouble(map.get(MtopPrefetch.IPrefetchCallback.DATA_COST_TIME))));
            map3.put("type", Double.valueOf(i));
            this.uploadStats.onCommit(MTOP_STATS_MODULE, MTOP_PREFETCH, map2, map3);
        } catch (Throwable th) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[doPrefetchCommit] commit mtopStats error ---" + th.toString());
        }
    }

    private void registerPrefetchStats() {
        try {
            if (this.uploadStats == null) {
                TBSdkLog.m86611e(TAG, this.seqNo, "[registerPrefetchStats]register MtopStats error, uploadStats=null");
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add("api");
            hashSet.add("version");
            hashSet.add("key");
            HashSet hashSet2 = new HashSet();
            hashSet2.add("time");
            hashSet2.add("type");
            IUploadStats iUploadStats = this.uploadStats;
            if (iUploadStats != null) {
                iUploadStats.onRegister(MTOP_STATS_MODULE, MTOP_PREFETCH, hashSet, hashSet2, false);
            }
        } catch (Throwable th) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[registerPrefetchStats] register MtopStats error ---" + th.toString());
        }
    }
}
