package mtopsdk.framework.filter.duplex;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.analysis.abtest.ABTestCenter;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.RemoteConfig;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IAfterFilter;
import mtopsdk.framework.filter.IBeforeFilter;
import mtopsdk.mtop.common.MtopCallback;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.intf.MtopPrefetch;
import mtopsdk.mtop.util.FullTraceHelper;
import mtopsdk.mtop.util.MtopStatistics;

/* JADX INFO: loaded from: classes8.dex */
public class PrefetchDuplexFilter implements IBeforeFilter, IAfterFilter {
    private static final String TAG = "mtopsdk.PrefetchDuplexFilter";

    @Override // mtopsdk.framework.filter.IBeforeFilter
    public String doBefore(MtopContext mtopContext) {
        MtopBuilder mtopBuilder;
        try {
            if (isContinue() || mtopContext.property.streamMode) {
                return FilterResult.CONTINUE;
            }
            if (mtopContext.mtopBuilder.getMtopPrefetch() != null) {
                mtopContext.mtopInstance.addPrefetchBuilderToMap(mtopContext.mtopBuilder, mtopContext.mtopRequest.getKey());
                return FilterResult.CONTINUE;
            }
            if (mtopContext.property.useCache || isIgnorePrefetch(mtopContext.mtopRequest.dataParams) || (mtopBuilder = mtopContext.mtopInstance.getPrefetchBuilderMap().get(mtopContext.mtopRequest.getKey())) == null || mtopBuilder.getMtopPrefetch().isLocalMode()) {
                return FilterResult.CONTINUE;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            MtopPrefetch.CompareResult compareResultCompare = mtopBuilder.getMtopPrefetch().getComparator().compare(mtopContext.mtopBuilder, mtopBuilder);
            if (compareResultCompare == null || !compareResultCompare.isSame()) {
                MtopPrefetch.onPrefetchAndCommit(MtopPrefetch.IPrefetchCallback.PrefetchCallbackType.TYPE_MISS, mtopBuilder.getMtopPrefetch(), mtopContext, compareResultCompare != null ? compareResultCompare.getData() : null);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m86607d(TAG, mtopContext.seqNo + "not hit, miss not the same request");
                }
                return FilterResult.CONTINUE;
            }
            try {
                mtopBuilder.getMtopPrefetch().lock.lock();
                if (!mtopBuilder.getMtopPrefetch().response.get() && mtopBuilder.getMtopPrefetch().mergeContext == null) {
                    mtopBuilder.getMtopPrefetch().mergeContext = mtopContext;
                    mtopBuilder.getMtopPrefetch().lock.unlock();
                    return "STOP";
                }
                mtopBuilder.getMtopPrefetch().lock.unlock();
                if (jCurrentTimeMillis - mtopBuilder.getMtopPrefetch().prefetchResponseTime > mtopBuilder.getMtopPrefetch().getPrefetchExpireTime()) {
                    MtopPrefetch.onPrefetchAndCommit(MtopPrefetch.IPrefetchCallback.PrefetchCallbackType.TYPE_EXPIRE, mtopBuilder.getMtopPrefetch(), mtopContext, null);
                    mtopContext.mtopInstance.getPrefetchBuilderMap().remove(mtopContext.mtopRequest.getKey());
                    if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                        TBSdkLog.m86607d(TAG, mtopContext.seqNo + "not hit, time expired");
                    }
                    return FilterResult.CONTINUE;
                }
                MtopStatistics mtopStatistics = mtopContext.stats;
                MtopResponse mtopResponse = mtopBuilder.getMtopContext().mtopResponse;
                mtopResponse.setMtopStat(mtopStatistics);
                FullTraceHelper.recordRspCbDispatch(mtopStatistics);
                mtopStatistics.isPrefetch = true;
                MtopFinishEvent mtopFinishEvent = new MtopFinishEvent(mtopResponse);
                mtopFinishEvent.seqNo = mtopContext.seqNo;
                mtopStatistics.serverTraceId = HeaderHandlerUtil.getSingleHeaderFieldByKey(mtopResponse.getHeaderFields(), HttpHeaderConstant.SERVER_TRACE_ID);
                mtopStatistics.eagleEyeTraceId = HeaderHandlerUtil.getSingleHeaderFieldByKey(mtopResponse.getHeaderFields(), HttpHeaderConstant.EAGLE_TRACE_ID);
                mtopStatistics.retCode = mtopResponse.getRetCode();
                mtopStatistics.statusCode = mtopResponse.getResponseCode();
                mtopStatistics.mappingCode = mtopResponse.getMappingCode();
                mtopStatistics.onEndAndCommit();
                MtopListener mtopListener = mtopContext.mtopListener;
                boolean z = true ^ (mtopContext.mtopBuilder instanceof MtopBusiness);
                if (z) {
                    FullTraceHelper.recordRspCbStart(mtopStatistics);
                }
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m86607d(TAG, mtopContext.seqNo + "hit cache");
                }
                if (mtopListener instanceof MtopCallback.MtopFinishListener) {
                    ((MtopCallback.MtopFinishListener) mtopListener).onFinished(mtopFinishEvent, mtopContext.property.reqContext);
                }
                if (z) {
                    FullTraceHelper.recordRspCbEnd(mtopContext.stats);
                    mtopStatistics.commitFullTrace();
                }
                mtopBuilder.getMtopPrefetch().prefetchHitTime = jCurrentTimeMillis;
                MtopPrefetch.onPrefetchAndCommit(MtopPrefetch.IPrefetchCallback.PrefetchCallbackType.TYPE_HIT, mtopBuilder.getMtopPrefetch(), mtopContext, null);
                mtopContext.mtopInstance.getPrefetchBuilderMap().remove(mtopContext.mtopRequest.getKey());
                return "STOP";
            } catch (Throwable th) {
                mtopBuilder.getMtopPrefetch().lock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            TBSdkLog.m86612e(TAG, mtopContext.seqNo, "call prefetch filter before error,apiKey=" + mtopContext.mtopRequest.getKey(), th2);
            return FilterResult.CONTINUE;
        }
    }

    @Override // mtopsdk.framework.filter.IAfterFilter
    public String doAfter(MtopContext mtopContext) {
        try {
            if (isContinue()) {
                return FilterResult.CONTINUE;
            }
            MtopNetworkProp mtopNetworkProp = mtopContext.property;
            if (mtopNetworkProp.streamMode || mtopNetworkProp.useCache) {
                return FilterResult.CONTINUE;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (mtopContext.mtopBuilder.getMtopPrefetch() != null) {
                MtopPrefetch mtopPrefetch = mtopContext.mtopBuilder.getMtopPrefetch();
                if (mtopPrefetch.isLocalMode() || mtopPrefetch.response.get()) {
                    return FilterResult.CONTINUE;
                }
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m86607d(TAG, mtopContext.seqNo + "save prefetch request and get response " + mtopContext.mtopRequest.getKey());
                }
                if (mtopContext.mtopResponse != null) {
                    mtopPrefetch.prefetchResponseTime = jCurrentTimeMillis;
                    mtopContext.mtopInstance.lastPrefetchResponseTime = jCurrentTimeMillis;
                    ReentrantLock reentrantLock = mtopPrefetch.lock;
                    try {
                        reentrantLock.lock();
                        mtopPrefetch.response.compareAndSet(false, true);
                        if (mtopPrefetch.mergeContext != null) {
                            mtopPrefetch.prefetchHitTime = jCurrentTimeMillis;
                            MtopPrefetch.onPrefetchAndCommit(MtopPrefetch.IPrefetchCallback.PrefetchCallbackType.TYPE_MERGE, mtopPrefetch, mtopContext, null);
                            mtopContext.mtopInstance.getPrefetchBuilderMap().remove(mtopContext.mtopRequest.getKey());
                            MtopContext mtopContext2 = mtopPrefetch.mergeContext;
                            mtopContext.mtopListener = mtopContext2.mtopListener;
                            mtopContext.mtopBuilder = mtopContext2.mtopBuilder;
                            mtopContext.stats.isPrefetch = true;
                        }
                        reentrantLock.unlock();
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            TBSdkLog.m86611e(TAG, mtopContext.seqNo, "checking after error " + th2);
        }
        return FilterResult.CONTINUE;
    }

    private boolean isContinue() {
        if (RemoteConfig.getInstance().prefetch && Mtop.mIsFullTrackValid) {
            return (ABTestCenter.isTBSpeedEdition(RemoteConfig.TB_SPEED_TS_ENABLE) || ABTestCenter.isTBSpeedEdition(RemoteConfig.TB_SPEED_U_LAND)) ? false : true;
        }
        return true;
    }

    private boolean isIgnorePrefetch(Map<String, String> map) {
        if (map == null || map.isEmpty() || !SwitchConfig.getInstance().isEnablePrefetchIgnore()) {
            return false;
        }
        return TextUtils.equals(map.get("ignorePrefetch"), "true");
    }

    @Override // mtopsdk.framework.filter.IMtopFilter
    @NonNull
    public String getName() {
        return TAG;
    }
}
