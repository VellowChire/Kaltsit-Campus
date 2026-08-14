package mtopsdk.framework.manager.impl;

import java.util.LinkedList;
import java.util.List;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IAfterFilter;
import mtopsdk.framework.filter.IBeforeFilter;
import mtopsdk.framework.manager.FilterManager;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractFilterManager implements FilterManager {
    private static final String TAG = "mtopsdk.AbstractFilterManager";
    protected final List<IBeforeFilter> beforeFilters = new LinkedList();
    protected final List<IAfterFilter> afterFilters = new LinkedList();

    @Override // mtopsdk.framework.manager.FilterManager
    public void addBefore(IBeforeFilter iBeforeFilter) {
        this.beforeFilters.add(iBeforeFilter);
    }

    @Override // mtopsdk.framework.manager.FilterManager
    public void addAfter(IAfterFilter iAfterFilter) {
        this.afterFilters.add(iAfterFilter);
    }

    @Override // mtopsdk.framework.manager.FilterManager
    public void start(String str, MtopContext mtopContext) {
        boolean zIsBlank = StringUtils.isBlank(str);
        for (IBeforeFilter iBeforeFilter : this.beforeFilters) {
            if (!zIsBlank) {
                if (str.equals(iBeforeFilter.getName())) {
                    if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.m86615i(TAG, mtopContext.seqNo, "[start]jump to beforeFilter:" + str);
                    }
                    zIsBlank = true;
                } else {
                    continue;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strDoBefore = iBeforeFilter.doBefore(mtopContext);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m86608d(TAG, mtopContext.seqNo, "[start]execute BeforeFilter: " + iBeforeFilter.getName() + ",time(ms)= " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            if (strDoBefore == null || "STOP".equals(strDoBefore)) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86615i(TAG, mtopContext.seqNo, "[start]execute BeforeFilter: " + iBeforeFilter.getName() + ",result=" + strDoBefore);
                    return;
                }
                return;
            }
        }
    }

    @Override // mtopsdk.framework.manager.FilterManager
    public void callback(String str, MtopContext mtopContext) {
        boolean zIsBlank = StringUtils.isBlank(str);
        for (IAfterFilter iAfterFilter : this.afterFilters) {
            if (!zIsBlank) {
                if (str.equals(iAfterFilter.getName())) {
                    if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.m86615i(TAG, mtopContext.seqNo, "[callback]jump to afterFilter:" + str);
                    }
                    zIsBlank = true;
                } else {
                    continue;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strDoAfter = iAfterFilter.doAfter(mtopContext);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m86608d(TAG, mtopContext.seqNo, "[callback]execute AfterFilter: " + iAfterFilter.getName() + ",time(ms)= " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            if (strDoAfter == null || "STOP".equals(strDoAfter)) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86615i(TAG, mtopContext.seqNo, "[callback]execute AfterFilter: " + iAfterFilter.getName() + ",result=" + strDoAfter);
                    return;
                }
                return;
            }
        }
    }
}
