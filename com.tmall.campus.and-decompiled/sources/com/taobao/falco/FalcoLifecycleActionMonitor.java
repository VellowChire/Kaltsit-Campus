package com.taobao.falco;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import anet.channel.util.ALog;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoSpanImpl;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.falco.FalcoLoadActionMonitor;
import com.taobao.flowcustoms.afc.plugin.AfcPluginInterface;
import com.taobao.flowcustoms.afc.plugin.AfcPluginManager;
import com.taobao.flowcustoms.afc.utils.AfcFlowStatusHelper;
import com.taobao.opentracing.api.tag.LongTag;
import com.taobao.opentracing.api.tag.StringTag;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoLifecycleActionMonitor extends FalcoLoadActionMonitor.LoadActionLifecycle implements AfcFlowStatusHelper.IAfcFlowStatusListener {
    public static volatile boolean launchSystemRecovery = false;
    public static volatile long launchTimestamp = 0;
    public static volatile String launchType = "COLD";
    public static volatile boolean processSystemRecovery;
    public String mAfcId;
    public String mAfcRouterUrl;
    public final FalcoLifecycleActionSpanImpl mColdLaunchSpan;
    public final Map<String, FalcoLoadActionSpanImpl> mCorrectedContainerSpans;
    public FalcoLifecycleActionSpanImpl mCurrentLaunchSpan;
    public final Set<Long> mFragmentCodeSet;
    public FalcoLoadActionSpanImpl mLandingPageLoadSpan;
    public FalcoLifecycleActionSpanImpl mLastBackgroundSpan;
    public FalcoLifecycleActionSpanImpl mLastLaunchSpan;
    public String mLaunchUrl;
    public final Set<String> mNeedCorrectedPageNames;
    public final TouchToLoadRecordQueue mTouchToLoadRecords;
    public boolean mCurrentColdLaunchProcess = true;
    public int mForegroundActivityCount = 0;
    public int mForegroundFragmentCount = 0;
    public boolean mBackgroundNeedToConsume = false;
    public long mFinalPageCode = -1;
    public long mFirstActivityTimestamp = -1;
    public boolean mIsFirstActivityWithCreated = true;
    public boolean mIsFirstPageRecovery = false;
    public boolean mHasArrivedLandingPage = false;
    public long mHotLaunchWaitingPageCode = -1;
    public boolean mHasPerfectWaitingPage = false;
    public boolean mHasSetAfcInfo = false;
    public long mAfcRouterStart = -1;
    public long mAfcRouterEnd = -1;

    public static /* synthetic */ int access$1204(FalcoLifecycleActionMonitor falcoLifecycleActionMonitor) {
        int i = falcoLifecycleActionMonitor.mForegroundFragmentCount + 1;
        falcoLifecycleActionMonitor.mForegroundFragmentCount = i;
        return i;
    }

    public static /* synthetic */ int access$1206(FalcoLifecycleActionMonitor falcoLifecycleActionMonitor) {
        int i = falcoLifecycleActionMonitor.mForegroundFragmentCount - 1;
        falcoLifecycleActionMonitor.mForegroundFragmentCount = i;
        return i;
    }

    public static /* synthetic */ int access$304(FalcoLifecycleActionMonitor falcoLifecycleActionMonitor) {
        int i = falcoLifecycleActionMonitor.mForegroundActivityCount + 1;
        falcoLifecycleActionMonitor.mForegroundActivityCount = i;
        return i;
    }

    public static /* synthetic */ int access$306(FalcoLifecycleActionMonitor falcoLifecycleActionMonitor) {
        int i = falcoLifecycleActionMonitor.mForegroundActivityCount - 1;
        falcoLifecycleActionMonitor.mForegroundActivityCount = i;
        return i;
    }

    public FalcoLifecycleActionMonitor() {
        TouchToLoadRecordQueue touchToLoadRecordQueue = new TouchToLoadRecordQueue();
        this.mTouchToLoadRecords = touchToLoadRecordQueue;
        this.mFragmentCodeSet = new HashSet();
        HashMap map = new HashMap(2);
        this.mCorrectedContainerSpans = map;
        HashSet hashSet = new HashSet(1);
        this.mNeedCorrectedPageNames = hashSet;
        launchType = "COLD";
        launchTimestamp = SceneIdentifier.getProcessStartTime();
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer == null) {
            ALog.m356e("falco.LifeCycleActionMonitor", "[constructor] error: tracer is null", null, new Object[0]);
            this.mColdLaunchSpan = null;
        } else {
            FalcoLifecycleActionSpanImpl falcoLifecycleActionSpanImpl = (FalcoLifecycleActionSpanImpl) falcoTracer.buildSpan("falco_touch", "touch").withStartTimestamp(SceneIdentifier.getProcessStartTime()).startTouchActionSpan();
            this.mColdLaunchSpan = falcoLifecycleActionSpanImpl;
            falcoLifecycleActionSpanImpl.category("launch");
            touchToLoadRecordQueue.addRecord(new TouchToLoadRecord("launch", falcoLifecycleActionSpanImpl));
        }
        this.mLastLaunchSpan = null;
        this.mLastBackgroundSpan = null;
        this.mCurrentLaunchSpan = this.mColdLaunchSpan;
        map.put(SceneIdentifier.PAGE_WELCOME, null);
        map.put("com.taobao.tao.TBMainActivity", null);
        map.put("com.taobao.tao.welcome.Alias1Welcome88VIP", null);
        hashSet.add("com.taobao.tao.homepage.HomepageFragment");
    }

    public void init(FalcoLoadActionMonitor falcoLoadActionMonitor) {
        if (falcoLoadActionMonitor == null) {
            ALog.m356e("falco.LifeCycleActionMonitor", "[init] error: loadActionMonitor is null", null, new Object[0]);
            return;
        }
        try {
            falcoLoadActionMonitor.registerLifecycleCallback(this);
            AfcFlowStatusHelper.registerFlowStatusListener(this);
            AfcPluginManager afcPluginManagerInstance = AfcPluginManager.instance();
            if (afcPluginManagerInstance == null) {
                ALog.m356e("falco.LifeCycleActionMonitor", "[init] error: afcPluginManager is null", null, new Object[0]);
            } else {
                afcPluginManagerInstance.registerPlugin(new AfcPrevPlugin());
                afcPluginManagerInstance.registerPlugin(new AfcPostPlugin());
            }
        } catch (Exception e) {
            ALog.m355e("falco.LifeCycleActionMonitor", "[init] error: some exception happened", null, e, new Object[0]);
        }
    }

    @Override // com.taobao.falco.FalcoLoadActionMonitor.LoadActionLifecycle
    public void onActivityCreated(Activity activity, Bundle bundle, long j, final long j2) {
        final boolean z = bundle != null;
        ThreadPoolExecutorFactory.submitFalcoLifecycleTask(new Runnable() { // from class: com.taobao.falco.FalcoLifecycleActionMonitor.1
            @Override // java.lang.Runnable
            public void run() {
                if (FalcoLifecycleActionMonitor.this.mForegroundActivityCount == 0) {
                    FalcoLifecycleActionMonitor.this.mFirstActivityTimestamp = j2;
                    FalcoLifecycleActionMonitor.this.mIsFirstActivityWithCreated = true;
                    FalcoLifecycleActionMonitor.this.mIsFirstPageRecovery = z;
                    FalcoLifecycleActionMonitor.launchSystemRecovery = z;
                    if (!FalcoLifecycleActionMonitor.this.mCurrentColdLaunchProcess) {
                        FalcoLifecycleActionMonitor.launchType = "WARM";
                        FalcoLifecycleActionMonitor.launchTimestamp = j2;
                        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
                        if (falcoTracer == null) {
                            ALog.m356e("falco.LifeCycleActionMonitor", "[onActivityCreated] error: tracer is null", null, new Object[0]);
                            FalcoLifecycleActionMonitor.this.mCurrentLaunchSpan = null;
                            return;
                        }
                        FalcoLifecycleActionMonitor.this.mCurrentLaunchSpan = (FalcoLifecycleActionSpanImpl) falcoTracer.buildSpan("falco_touch", "touch").withStartTimestamp(j2).startTouchActionSpan();
                        FalcoLifecycleActionMonitor.this.mCurrentLaunchSpan.category("launch");
                        FalcoLifecycleActionMonitor.this.mTouchToLoadRecords.addRecord(new TouchToLoadRecord("launch", FalcoLifecycleActionMonitor.this.mCurrentLaunchSpan));
                        return;
                    }
                    FalcoLifecycleActionMonitor.processSystemRecovery = z;
                }
            }
        });
    }

    @Override // com.taobao.falco.FalcoLoadActionMonitor.LoadActionLifecycle
    public void onActivityStarted(Activity activity, final long j, final long j2) {
        final String localClassName = activity.getLocalClassName();
        final String activityUrl = getActivityUrl(activity);
        ThreadPoolExecutorFactory.submitFalcoLifecycleTask(new Runnable() { // from class: com.taobao.falco.FalcoLifecycleActionMonitor.2
            @Override // java.lang.Runnable
            public void run() {
                FalcoLifecycleActionMonitor.access$304(FalcoLifecycleActionMonitor.this);
                if (FalcoLifecycleActionMonitor.this.mForegroundActivityCount != 1 || FalcoLifecycleActionMonitor.this.mCurrentColdLaunchProcess || FalcoLifecycleActionMonitor.this.mIsFirstActivityWithCreated) {
                    return;
                }
                FalcoLifecycleActionMonitor.launchType = "HOT";
                FalcoLifecycleActionMonitor.launchTimestamp = j2;
                FalcoLifecycleActionMonitor.launchSystemRecovery = false;
                FalcoLifecycleActionMonitor.this.doHotLaunch(j, localClassName, activityUrl, j2);
            }
        });
    }

    @Override // com.taobao.falco.FalcoLoadActionMonitor.LoadActionLifecycle
    public void onActivityStopped(Activity activity, final long j, final long j2) {
        ThreadPoolExecutorFactory.submitFalcoLifecycleTask(new Runnable() { // from class: com.taobao.falco.FalcoLifecycleActionMonitor.3
            @Override // java.lang.Runnable
            public void run() {
                FalcoLifecycleActionMonitor.access$306(FalcoLifecycleActionMonitor.this);
                boolean z = false;
                if (FalcoLifecycleActionMonitor.this.mForegroundActivityCount < 0) {
                    FalcoLifecycleActionMonitor.this.mForegroundActivityCount = 0;
                }
                FalcoLifecycleActionMonitor falcoLifecycleActionMonitor = FalcoLifecycleActionMonitor.this;
                if (falcoLifecycleActionMonitor.mForegroundActivityCount == 0 && FalcoLifecycleActionMonitor.this.mForegroundFragmentCount == 0) {
                    z = true;
                }
                falcoLifecycleActionMonitor.mBackgroundNeedToConsume = z;
                if (FalcoLifecycleActionMonitor.this.mBackgroundNeedToConsume) {
                    FalcoLifecycleActionMonitor.this.mFinalPageCode = j;
                }
                FalcoLifecycleActionMonitor.this.doActivityStopped(j, j2);
            }
        });
    }

    @Override // com.taobao.falco.FalcoLoadActionMonitor.LoadActionLifecycle
    public void onFragmentCreated(Fragment fragment, Bundle bundle, final long j) {
        final boolean z = bundle != null;
        ThreadPoolExecutorFactory.submitFalcoLifecycleTask(new Runnable() { // from class: com.taobao.falco.FalcoLifecycleActionMonitor.4
            @Override // java.lang.Runnable
            public void run() {
                if (FalcoLifecycleActionMonitor.this.mForegroundActivityCount == 0 && z) {
                    FalcoLifecycleActionMonitor.this.mIsFirstPageRecovery = true;
                }
                FalcoLifecycleActionMonitor.this.mFragmentCodeSet.add(Long.valueOf(j));
            }
        });
    }

    @Override // com.taobao.falco.FalcoLoadActionMonitor.LoadActionLifecycle
    public void onFragmentStarted(Fragment fragment, long j) {
        ThreadPoolExecutorFactory.submitFalcoLifecycleTask(new Runnable() { // from class: com.taobao.falco.FalcoLifecycleActionMonitor.5
            @Override // java.lang.Runnable
            public void run() {
                FalcoLifecycleActionMonitor.access$1204(FalcoLifecycleActionMonitor.this);
            }
        });
    }

    @Override // com.taobao.falco.FalcoLoadActionMonitor.LoadActionLifecycle
    public void onFragmentResumed(Fragment fragment, final long j) {
        FragmentActivity activity = fragment.getActivity();
        final long jGenStatelessPageCode = activity != null ? FalcoLoadActionMonitor.PageCodeUtils.genStatelessPageCode(activity.hashCode(), 1) : -1L;
        final String name = fragment.getClass().getName();
        ThreadPoolExecutorFactory.submitFalcoLifecycleTask(new Runnable() { // from class: com.taobao.falco.FalcoLifecycleActionMonitor.6
            @Override // java.lang.Runnable
            public void run() {
                if (FalcoLifecycleActionMonitor.this.mHotLaunchWaitingPageCode == -1 || FalcoLifecycleActionMonitor.this.mHotLaunchWaitingPageCode != jGenStatelessPageCode || FalcoLifecycleActionMonitor.this.mHasPerfectWaitingPage || FalcoLifecycleActionMonitor.this.mFragmentCodeSet.contains(Long.valueOf(j))) {
                    return;
                }
                FalcoLifecycleActionMonitor.this.mHasPerfectWaitingPage = true;
                if (FalcoLifecycleActionMonitor.this.mCurrentLaunchSpan != null) {
                    String stringFrom = FalcoLifecycleActionMonitor.getStringFrom(FalcoLifecycleActionMonitor.this.mCurrentLaunchSpan, FalcoTouchActionSpanImpl.PAGE_NAME);
                    FalcoLifecycleActionMonitor.this.mCurrentLaunchSpan.pageName(stringFrom + "_" + name);
                }
            }
        });
    }

    @Override // com.taobao.falco.FalcoLoadActionMonitor.LoadActionLifecycle
    public void onFragmentStopped(Fragment fragment, final long j) {
        ThreadPoolExecutorFactory.submitFalcoLifecycleTask(new Runnable() { // from class: com.taobao.falco.FalcoLifecycleActionMonitor.7
            @Override // java.lang.Runnable
            public void run() {
                FalcoLifecycleActionMonitor.access$1206(FalcoLifecycleActionMonitor.this);
                boolean z = false;
                if (FalcoLifecycleActionMonitor.this.mForegroundFragmentCount < 0) {
                    FalcoLifecycleActionMonitor.this.mForegroundFragmentCount = 0;
                }
                FalcoLifecycleActionMonitor falcoLifecycleActionMonitor = FalcoLifecycleActionMonitor.this;
                if (falcoLifecycleActionMonitor.mForegroundActivityCount == 0 && FalcoLifecycleActionMonitor.this.mForegroundFragmentCount == 0) {
                    z = true;
                }
                falcoLifecycleActionMonitor.mBackgroundNeedToConsume = z;
                if (FalcoLifecycleActionMonitor.this.mBackgroundNeedToConsume) {
                    FalcoLifecycleActionMonitor.this.mFinalPageCode = j;
                }
            }
        });
    }

    @Override // com.taobao.falco.FalcoLoadActionMonitor.LoadActionLifecycle
    public void onFragmentDestroyed(Fragment fragment, final long j) {
        ThreadPoolExecutorFactory.submitFalcoLifecycleTask(new Runnable() { // from class: com.taobao.falco.FalcoLifecycleActionMonitor.8
            @Override // java.lang.Runnable
            public void run() {
                FalcoLifecycleActionMonitor.this.mFragmentCodeSet.remove(Long.valueOf(j));
            }
        });
    }

    @Override // com.taobao.falco.FalcoLoadActionMonitor.LoadActionLifecycle
    public void onLoadPageStart(final FalcoTouchActionSpanImpl falcoTouchActionSpanImpl, final FalcoLoadActionSpanImpl falcoLoadActionSpanImpl, long j) {
        ThreadPoolExecutorFactory.submitFalcoLifecycleTask(new Runnable() { // from class: com.taobao.falco.FalcoLifecycleActionMonitor.9
            @Override // java.lang.Runnable
            public void run() {
                FalcoLifecycleActionMonitor.this.doLoadActionStart(falcoTouchActionSpanImpl, falcoLoadActionSpanImpl);
            }
        });
    }

    @Override // com.taobao.falco.FalcoLoadActionMonitor.LoadActionLifecycle
    public void onLoadPageStop(final FalcoLoadActionSpanImpl falcoLoadActionSpanImpl, final long j, final String str, final String str2, final String str3, final long j2, final Set<String> set) {
        ThreadPoolExecutorFactory.submitFalcoLifecycleTask(new Runnable() { // from class: com.taobao.falco.FalcoLifecycleActionMonitor.10
            @Override // java.lang.Runnable
            public void run() {
                FalcoLifecycleActionMonitor.this.doLoadActionStop(falcoLoadActionSpanImpl, j, str, str2, str3, j2, set);
            }
        });
    }

    public final void doHotLaunch(long j, String str, String str2, long j2) {
        this.mHasArrivedLandingPage = true;
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer == null) {
            ALog.m356e("falco.LifeCycleActionMonitor", "[doHotLaunch] error: tracer is null", null, new Object[0]);
            this.mCurrentLaunchSpan = null;
        } else {
            FalcoLifecycleActionSpanImpl falcoLifecycleActionSpanImpl = (FalcoLifecycleActionSpanImpl) falcoTracer.buildSpan("falco_touch", "touch").withStartTimestamp(j2).startTouchActionSpan();
            this.mCurrentLaunchSpan = falcoLifecycleActionSpanImpl;
            falcoLifecycleActionSpanImpl.category("b2f");
            this.mCurrentLaunchSpan.pageName(str);
            this.mCurrentLaunchSpan.pageUrl(str2);
            this.mCurrentLaunchSpan.launchStart(j2);
            this.mCurrentLaunchSpan.launchType("HOT");
            this.mCurrentLaunchSpan.launchStatus(0);
            this.mCurrentLaunchSpan.backgroundOrForegroundType("B2F");
            this.mTouchToLoadRecords.addRecord(new TouchToLoadRecord("b2f", this.mCurrentLaunchSpan));
        }
        this.mHotLaunchWaitingPageCode = j;
    }

    public final void doActivityStopped(long j, long j2) {
        FalcoLifecycleActionSpanImpl falcoLifecycleActionSpanImpl;
        if (j != this.mHotLaunchWaitingPageCode || (falcoLifecycleActionSpanImpl = this.mCurrentLaunchSpan) == null) {
            return;
        }
        this.mHotLaunchWaitingPageCode = -1L;
        falcoLifecycleActionSpanImpl.leaveTime(j2 - falcoLifecycleActionSpanImpl.startTime());
        commonFieldWhenFinish(this.mCurrentLaunchSpan);
        this.mCurrentLaunchSpan.finish();
    }

    public final void doInBackground(long j, String str, String str2, long j2) {
        this.mCurrentColdLaunchProcess = false;
        this.mFirstActivityTimestamp = -1L;
        this.mIsFirstActivityWithCreated = false;
        this.mIsFirstPageRecovery = false;
        this.mHasArrivedLandingPage = false;
        this.mHotLaunchWaitingPageCode = -1L;
        this.mHasPerfectWaitingPage = false;
        this.mFragmentCodeSet.clear();
        this.mLastLaunchSpan = this.mCurrentLaunchSpan;
        this.mCurrentLaunchSpan = null;
        this.mLandingPageLoadSpan = null;
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer == null) {
            ALog.m356e("falco.LifeCycleActionMonitor", "[doInBackground] error: tracer is null", null, new Object[0]);
            this.mLastBackgroundSpan = null;
        } else {
            FalcoLifecycleActionSpanImpl falcoLifecycleActionSpanImpl = (FalcoLifecycleActionSpanImpl) falcoTracer.buildSpan("falco_touch", "touch").withStartTimestamp(j2).startTouchActionSpan();
            this.mLastBackgroundSpan = falcoLifecycleActionSpanImpl;
            falcoLifecycleActionSpanImpl.category("f2b");
            this.mLastBackgroundSpan.pageName(str);
            this.mLastBackgroundSpan.pageUrl(str2);
            FalcoLifecycleActionSpanImpl falcoLifecycleActionSpanImpl2 = this.mLastLaunchSpan;
            if (falcoLifecycleActionSpanImpl2 != null) {
                this.mLastBackgroundSpan.launchStart(getLongFrom(falcoLifecycleActionSpanImpl2, FalcoLifecycleActionSpanImpl.LAUNCH_START).longValue());
                this.mLastBackgroundSpan.launchType(getStringFrom(this.mLastLaunchSpan, FalcoLifecycleActionSpanImpl.LAUNCH_TYPE));
            }
            this.mLastBackgroundSpan.leaveType("F2B");
            this.mLastBackgroundSpan.launchStatus(1);
            this.mLastBackgroundSpan.fromPageName(str);
            this.mLastBackgroundSpan.fromPageUrl(str2);
            this.mLastBackgroundSpan.backgroundOrForegroundType("F2B");
            commonFieldWhenFinish(this.mLastBackgroundSpan);
            this.mTouchToLoadRecords.addRecord(new TouchToLoadRecord("f2b", this.mLastBackgroundSpan));
            this.mLastBackgroundSpan.finish();
        }
        this.mHasSetAfcInfo = false;
        this.mAfcRouterStart = -1L;
        this.mAfcRouterEnd = -1L;
        this.mAfcRouterUrl = null;
        Iterator<String> it = this.mCorrectedContainerSpans.keySet().iterator();
        while (it.hasNext()) {
            this.mCorrectedContainerSpans.put(it.next(), null);
        }
    }

    public final void doLoadActionStart(FalcoTouchActionSpanImpl falcoTouchActionSpanImpl, FalcoLoadActionSpanImpl falcoLoadActionSpanImpl) {
        String originPageName;
        if (!this.mHasArrivedLandingPage && falcoLoadActionSpanImpl != null && (originPageName = falcoLoadActionSpanImpl.getOriginPageName()) != null && this.mCorrectedContainerSpans.containsKey(originPageName)) {
            this.mCorrectedContainerSpans.put(originPageName, falcoLoadActionSpanImpl);
        }
        if (falcoTouchActionSpanImpl == null) {
            if (this.mTouchToLoadRecords.isEmpty()) {
                return;
            }
            TouchToLoadRecord last = this.mTouchToLoadRecords.getLast();
            falcoLoadActionSpanImpl.fromTouchFalcoId(last.touchActionSpan.getFalcoId());
            last.addLoadRecord(falcoLoadActionSpanImpl);
            return;
        }
        if (!this.mTouchToLoadRecords.isEmpty()) {
            TouchToLoadRecord last2 = this.mTouchToLoadRecords.getLast();
            if (last2.touchActionSpan == falcoTouchActionSpanImpl) {
                last2.addLoadRecord(falcoLoadActionSpanImpl);
                return;
            }
        }
        String category = falcoTouchActionSpanImpl.getCategory();
        if (TextUtils.isEmpty(category)) {
            category = "tap";
        }
        TouchToLoadRecord touchToLoadRecord = new TouchToLoadRecord(category, falcoTouchActionSpanImpl);
        this.mTouchToLoadRecords.addRecord(touchToLoadRecord);
        touchToLoadRecord.addLoadRecord(falcoLoadActionSpanImpl);
    }

    public final void doLoadActionStop(FalcoLoadActionSpanImpl falcoLoadActionSpanImpl, long j, String str, String str2, String str3, long j2, Set<String> set) {
        String str4 = str == null ? "" : str;
        String str5 = str2 == null ? "" : str2;
        String str6 = str3 == null ? "" : str3;
        if (!this.mHasArrivedLandingPage && falcoLoadActionSpanImpl != null && !set.contains(str5)) {
            this.mLandingPageLoadSpan = falcoLoadActionSpanImpl;
            if (falcoLoadActionSpanImpl.getWithoutTouchActionSpan() && this.mLandingPageLoadSpan.getHasTouchedFlag()) {
                this.mHasArrivedLandingPage = true;
                doReportLifecycleAction();
            }
        }
        boolean z = this.mBackgroundNeedToConsume && this.mFinalPageCode == j;
        if (z) {
            if (!this.mHasArrivedLandingPage) {
                this.mHasArrivedLandingPage = true;
                doReportLifecycleAction();
            }
            this.mBackgroundNeedToConsume = false;
            this.mFinalPageCode = -1L;
        }
        if (falcoLoadActionSpanImpl != null) {
            falcoLoadActionSpanImpl.finish(j2);
        }
        if (z) {
            doInBackground(j, str4, str6, j2);
        }
    }

    public final void doReportLifecycleAction() {
        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.mLandingPageLoadSpan;
        if (falcoLoadActionSpanImpl == null || this.mCurrentLaunchSpan == null) {
            return;
        }
        String originPageName = falcoLoadActionSpanImpl.getOriginPageName();
        if (!TextUtils.isEmpty(originPageName) && this.mNeedCorrectedPageNames.contains(originPageName)) {
            String pageName = this.mLandingPageLoadSpan.getPageName();
            if (!TextUtils.isEmpty(pageName) && pageName.length() > originPageName.length() + 1) {
                FalcoLoadActionSpanImpl falcoLoadActionSpanImpl2 = this.mCorrectedContainerSpans.get(pageName.substring(0, (pageName.length() - originPageName.length()) - 1));
                if (falcoLoadActionSpanImpl2 != null) {
                    this.mLandingPageLoadSpan.pageDisplayTime(Long.valueOf(falcoLoadActionSpanImpl2.getPageDisplayTime()));
                    this.mLandingPageLoadSpan.pageInteractiveTime(Long.valueOf(falcoLoadActionSpanImpl2.getPageInteractiveTime()));
                }
            }
        }
        if (this.mCurrentColdLaunchProcess) {
            this.mCurrentLaunchSpan.launchType("COLD");
            this.mCurrentLaunchSpan.launchStart(SceneIdentifier.getProcessStartTime());
        } else {
            this.mCurrentLaunchSpan.launchType("WARM");
            this.mCurrentLaunchSpan.launchStart(this.mFirstActivityTimestamp);
        }
        this.mCurrentLaunchSpan.systemRecovery(this.mIsFirstPageRecovery ? "1" : "0");
        this.mCurrentLaunchSpan.launchStatus(0);
        this.mCurrentLaunchSpan.setLoadFalcoId(this.mLandingPageLoadSpan.getFalcoId());
        this.mCurrentLaunchSpan.copyPropsFrom(this.mLandingPageLoadSpan);
        commonFieldWhenFinish(this.mCurrentLaunchSpan);
        this.mCurrentLaunchSpan.finish();
        Iterator<String> it = this.mCorrectedContainerSpans.keySet().iterator();
        while (it.hasNext()) {
            this.mCorrectedContainerSpans.put(it.next(), null);
        }
    }

    public final void commonFieldWhenFinish(FalcoLifecycleActionSpanImpl falcoLifecycleActionSpanImpl) {
        falcoLifecycleActionSpanImpl.afcId(this.mAfcId);
        falcoLifecycleActionSpanImpl.launchUrl(this.mLaunchUrl);
        falcoLifecycleActionSpanImpl.processStart(SceneIdentifier.getProcessStartTime());
        falcoLifecycleActionSpanImpl.afcRouterStart(this.mAfcRouterStart - falcoLifecycleActionSpanImpl.startTime());
        falcoLifecycleActionSpanImpl.afcRouterEnd(this.mAfcRouterEnd - falcoLifecycleActionSpanImpl.startTime());
        falcoLifecycleActionSpanImpl.afcRouterUrl(this.mAfcRouterUrl);
        falcoLifecycleActionSpanImpl.installation(SceneIdentifier.getInstallType());
        FalcoEnvironmentImpl globalInstance = FalcoEnvironmentImpl.getGlobalInstance();
        if (globalInstance != null) {
            falcoLifecycleActionSpanImpl.envFalcoId(globalInstance.falcoId());
            FalcoBatteryInfo falcoBatteryInfoBatteryInfo = globalInstance.batteryInfo();
            falcoLifecycleActionSpanImpl.lowPowerMode(falcoBatteryInfoBatteryInfo.lowPowerMode);
            falcoLifecycleActionSpanImpl.temperature(falcoBatteryInfoBatteryInfo.temperature);
        }
        FalcoLifecycleActionSpanImpl falcoLifecycleActionSpanImpl2 = this.mLastLaunchSpan;
        if (falcoLifecycleActionSpanImpl2 != null) {
            falcoLifecycleActionSpanImpl.parentAfcId(getStringFrom(falcoLifecycleActionSpanImpl2, FalcoLifecycleActionSpanImpl.AFC_ID));
        }
    }

    public static String getActivityUrl(Activity activity) {
        Intent intent = activity.getIntent();
        String dataString = intent != null ? intent.getDataString() : null;
        return dataString == null ? "" : dataString;
    }

    public static String getStringFrom(FalcoSpanImpl falcoSpanImpl, StringTag stringTag) {
        Object tagItem = falcoSpanImpl.getTagItem(stringTag.getKey());
        if (tagItem instanceof String) {
            return (String) tagItem;
        }
        return "";
    }

    public static Long getLongFrom(FalcoSpanImpl falcoSpanImpl, LongTag longTag) {
        Object tagItem = falcoSpanImpl.getTagItem(longTag.getKey());
        if (tagItem instanceof Long) {
            return (Long) tagItem;
        }
        return -1L;
    }

    public final class AfcPrevPlugin implements AfcPluginInterface {
        public AfcPrevPlugin() {
        }
    }

    public final class AfcPostPlugin implements AfcPluginInterface {
        public AfcPostPlugin() {
        }
    }

    public static final class TouchToLoadRecord extends LinkedList<FalcoLoadActionSpanImpl> {
        final String category;
        final FalcoTouchActionSpanImpl touchActionSpan;

        public TouchToLoadRecord(String str, FalcoTouchActionSpanImpl falcoTouchActionSpanImpl) {
            this.category = str;
            this.touchActionSpan = falcoTouchActionSpanImpl;
        }

        public void addLoadRecord(FalcoLoadActionSpanImpl falcoLoadActionSpanImpl) {
            this.touchActionSpan.setLoadFalcoId(falcoLoadActionSpanImpl.getFalcoId());
            falcoLoadActionSpanImpl.touchCategory(this.category);
            addLast(falcoLoadActionSpanImpl);
        }
    }

    public static final class TouchToLoadRecordQueue extends LinkedList<TouchToLoadRecord> {
        private TouchToLoadRecordQueue() {
        }

        public void addRecord(TouchToLoadRecord touchToLoadRecord) {
            if (!isEmpty()) {
                TouchToLoadRecord touchToLoadRecordRemoveFirst = removeFirst();
                touchToLoadRecord.touchActionSpan.parentFalcoId(touchToLoadRecordRemoveFirst.touchActionSpan.getFalcoId());
                if ("tap".equals(touchToLoadRecordRemoveFirst.category) || "flick".equals(touchToLoadRecordRemoveFirst.category)) {
                    touchToLoadRecordRemoveFirst.touchActionSpan.finish();
                }
            }
            addLast(touchToLoadRecord);
        }
    }
}
