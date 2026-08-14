package mtopsdk.mtop.intf;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.stat.PrefetchStatistics;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class MtopPrefetch {
    public static final int MAX_PREFETCH_EXPIRE_TIME = 15000;
    private static final String TAG = "mtopsdk.MtopPrefetch";
    public long prefetchStartTime;
    public PrefetchStatistics stat;
    private long prefetchExpireTime = 5000;
    public volatile long prefetchResponseTime = 0;
    public long prefetchHitTime = 0;
    public AtomicBoolean response = new AtomicBoolean(false);
    public MtopContext mergeContext = null;
    public ReentrantLock lock = new ReentrantLock();
    public List<String> whiteListParams = new ArrayList();
    private IPrefetchCallback callback = null;
    private IPrefetchComparator comparator = null;
    private int prefetchMode = 0;

    public interface IPrefetchCallback {
        public static final String DATA_API = "data_api";
        public static final String DATA_COST_TIME = "data_cost_time";
        public static final String DATA_KEY = "data_key";
        public static final String DATA_REQ_PARAM = "data_req_param";
        public static final String DATA_SEQ = "data_seq";
        public static final String DATA_VERSION = "data_version";

        public interface PrefetchCallbackType {
            public static final String TYPE_CLEAR = "TYPE_CLEAR";
            public static final String TYPE_EXPIRE = "TYPE_EXPIRE";
            public static final String TYPE_FULL = "TYPE_FULL";
            public static final String TYPE_HIT = "TYPE_HIT";
            public static final String TYPE_MERGE = "TYPE_MERGE";
            public static final String TYPE_MISS = "TYPE_MISS";

            @Retention(RetentionPolicy.SOURCE)
            public @interface Definition {
            }
        }

        void onPrefetch(String str, HashMap<String, String> map);
    }

    public interface IPrefetchComparator {
        CompareResult compare(MtopBuilder mtopBuilder, MtopBuilder mtopBuilder2);
    }

    public interface PrefetchMode {
        public static final int MODE_DEFAULT = 0;
        public static final int MODE_LOCAL = 1;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    public MtopPrefetch(PrefetchStatistics prefetchStatistics) {
        this.prefetchStartTime = 0L;
        this.stat = prefetchStatistics;
        this.prefetchStartTime = System.currentTimeMillis();
    }

    public long getPrefetchExpireTime() {
        return this.prefetchExpireTime;
    }

    public void setPrefetchExpireTime(long j) {
        this.prefetchExpireTime = j;
    }

    public IPrefetchCallback getCallback() {
        return this.callback;
    }

    public void setCallback(IPrefetchCallback iPrefetchCallback) {
        this.callback = iPrefetchCallback;
    }

    public IPrefetchComparator getComparator() {
        return this.comparator;
    }

    public void setComparator(IPrefetchComparator iPrefetchComparator) {
        this.comparator = iPrefetchComparator;
    }

    public static class CompareResult {
        boolean same = false;
        HashMap<String, String> data = new HashMap<>();

        public boolean isSame() {
            return this.same;
        }

        public void setSame(boolean z) {
            this.same = z;
        }

        public HashMap<String, String> getData() {
            return this.data;
        }

        public void setData(HashMap<String, String> map) {
            this.data = map;
        }
    }

    public static class DefaultPrefetchComparator implements IPrefetchComparator {
        @Override // mtopsdk.mtop.intf.MtopPrefetch.IPrefetchComparator
        public CompareResult compare(MtopBuilder mtopBuilder, MtopBuilder mtopBuilder2) {
            CompareResult compareResult = new CompareResult();
            compareResult.setSame(isSameRequest(mtopBuilder.getMtopContext().mtopRequest, mtopBuilder2.getMtopContext().mtopRequest, mtopBuilder2.getMtopPrefetch().whiteListParams));
            return compareResult;
        }

        private boolean isSameRequest(MtopRequest mtopRequest, MtopRequest mtopRequest2, List<String> list) {
            if (!StringUtils.isBlank(mtopRequest.getKey()) && mtopRequest.getKey().equals(mtopRequest2.getKey()) && mtopRequest.isNeedEcode() == mtopRequest2.isNeedEcode() && mtopRequest.isNeedSession() == mtopRequest2.isNeedSession()) {
                return compareJsonStr(mtopRequest.getData(), mtopRequest2.getData(), list);
            }
            return false;
        }

        private boolean compareJsonStr(String str, String str2, List<String> list) {
            if (StringUtils.isBlank(str) || StringUtils.isBlank(str2)) {
                return false;
            }
            if (str.equals(str2)) {
                return true;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = new JSONObject(str2);
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (StringUtils.isNotBlank(next) && (list == null || !list.contains(next))) {
                        map.put(next, jSONObject.getString(next));
                    }
                }
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (StringUtils.isNotBlank(next2) && (list == null || !list.contains(next2))) {
                        map2.put(next2, jSONObject2.getString(next2));
                    }
                }
                if (map.size() != map2.size()) {
                    return false;
                }
                for (String str3 : map.keySet()) {
                    if (StringUtils.isNotBlank(str3) && !compareJsonStr((String) map.get(str3), (String) map2.get(str3), list)) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    public static void cleanPrefetchCache(Mtop mtop) {
        if (mtop == null || mtop.getPrefetchBuilderMap().isEmpty() || 15000 >= System.currentTimeMillis() - mtop.lastPrefetchResponseTime) {
            return;
        }
        synchronized (MtopPrefetch.class) {
            try {
            } finally {
            }
            if (!mtop.getPrefetchBuilderMap().isEmpty()) {
                Iterator<String> it = mtop.getPrefetchBuilderMap().keySet().iterator();
                while (it.hasNext()) {
                    MtopBuilder mtopBuilder = mtop.getPrefetchBuilderMap().get(it.next());
                    if (mtopBuilder != null && System.currentTimeMillis() - mtopBuilder.getMtopPrefetch().prefetchResponseTime > mtopBuilder.getMtopPrefetch().getPrefetchExpireTime()) {
                        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                            TBSdkLog.m86607d(TAG, "clean prefetch cache " + mtopBuilder.request.getKey());
                        }
                        onPrefetchAndCommit(IPrefetchCallback.PrefetchCallbackType.TYPE_CLEAR, mtopBuilder.getMtopPrefetch(), mtopBuilder.mtopContext, null);
                        it.remove();
                    }
                }
            }
        }
    }

    private static HashMap<String, String> buildCallbackData(String str, MtopContext mtopContext, MtopPrefetch mtopPrefetch, HashMap<String, String> map) {
        if (mtopPrefetch == null || mtopContext == null) {
            return null;
        }
        HashMap<String, String> map2 = new HashMap<>();
        map2.put(IPrefetchCallback.DATA_SEQ, mtopContext.seqNo);
        map2.put(IPrefetchCallback.DATA_KEY, mtopContext.mtopRequest.getKey());
        map2.put(IPrefetchCallback.DATA_API, mtopContext.mtopRequest.getApiName());
        map2.put(IPrefetchCallback.DATA_VERSION, mtopContext.mtopRequest.getVersion());
        long j = mtopPrefetch.prefetchHitTime;
        map2.put(IPrefetchCallback.DATA_COST_TIME, String.valueOf(j != 0 ? j - mtopPrefetch.prefetchResponseTime : -1L));
        if (IPrefetchCallback.PrefetchCallbackType.TYPE_MISS.equals(str)) {
            map2.put(IPrefetchCallback.DATA_REQ_PARAM, mtopContext.mtopRequest.getData());
        }
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    public static void onPrefetchAndCommit(final String str, MtopPrefetch mtopPrefetch, MtopContext mtopContext, HashMap<String, String> map) {
        if (mtopPrefetch != null) {
            try {
                final HashMap<String, String> mapBuildCallbackData = buildCallbackData(str, mtopContext, mtopPrefetch, map);
                MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: mtopsdk.mtop.intf.MtopPrefetch.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MtopPrefetch.this.getCallback().onPrefetch(str, mapBuildCallbackData);
                    }
                });
                PrefetchStatistics prefetchStatistics = mtopPrefetch.stat;
                if (prefetchStatistics != null) {
                    prefetchStatistics.doPrefetchCommit(str, mapBuildCallbackData);
                }
            } catch (Throwable th) {
                TBSdkLog.m86610e(TAG, "onPrefetch Error" + th.toString());
            }
        }
    }

    public void setPrefetchMode(int i) {
        if (i == 1 || i == 0) {
            this.prefetchMode = i;
        }
    }

    public boolean isLocalMode() {
        return this.prefetchMode == 1;
    }
}
