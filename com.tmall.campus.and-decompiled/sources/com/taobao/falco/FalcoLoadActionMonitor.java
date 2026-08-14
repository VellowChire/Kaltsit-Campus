package com.taobao.falco;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Choreographer;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import anet.channel.util.ALog;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.analysis.p1452v3.FalcoGlobal;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.util.Switcher;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.android.autosize.TBAutoSizeConfig;
import com.taobao.android.nav.Nav;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.application.common.Apm$OnPageListener;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IApmEventListener;
import com.taobao.falco.ActivityInvocationHandler;
import com.taobao.falco.FalcoLoadActionSpan;
import com.taobao.falco.FalcoNativePageLifecycleCallbacks;
import com.taobao.falco.FalcoTouchActionSpan;
import com.taobao.falco.FalcoViewNavigator;
import com.taobao.falco.WindowHookManager;
import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.WindowEventDispatcher;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoLoadActionMonitor implements FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback, WindowEventDispatcher.OnEventListener, IApmEventListener, ActivityInvocationHandler.IActivityHookCallback, Apm$OnPageListener, WindowHookManager.DispatchEventListener, FalcoViewNavigator {
    public ActivityHookManager activityHookManager;
    public volatile String currentPageName;
    public volatile String currentPageUrl;
    public String currentTouchId;
    public final Set<String> ignoredPageNames;
    public volatile String lastPageName;
    public volatile String lastPageUrl;
    public volatile LoadActionLifecycle lifecycleCallback;
    public final Map<Long, Long> preAttachTimestamps;
    public long rageClickDistance;
    public int screenHeight;
    public int screenWidth;
    public volatile FalcoTouchActionSpanImpl touchActionSpan;
    public Handler uiHandler;
    public WindowHookManager windowHookManager;
    public final LinkedList<TouchRecord> touchRecordStack = new LinkedList<>();
    public final Map<Long, FalcoLoadActionSpanImpl> activeLoadActionSpans = new ConcurrentHashMap();
    public final Map<Integer, LinkedList<ApmPageRecord>> simplePageNameToPageCode = new HashMap();
    public final TaskStack activityRecords = new TaskStack();
    public long lastTouchUpTime = 0;
    public float lastTouchUpX = 0.0f;
    public float lastTouchUpY = 0.0f;
    public int rageClickCount = 0;
    public volatile long currentPageCode = -1;
    public volatile long lastPageCode = -1;
    public volatile long latestCreatedPageCode = -1;
    public boolean visualEnable = false;
    public boolean isColdLaunch = true;
    public long launchTimestamp = -1;
    public int foregroundActivityCount = 0;

    public static class TouchRecord {
        public FalcoGcActionMonitor gcActionMonitor;
        public boolean hasSelected;
        public String loadActionId;
        public String location;
        public String pageName;
        public String pageUrl;
        public long startActivityTime;
        public long startTime;
        public long time;
        public String touchActionId;
        public FalcoTouchActionSpanImpl touchActionSpan;
        public String touchId;

        public TouchRecord() {
        }

        public void recycle() {
            FalcoTouchActionSpanImpl falcoTouchActionSpanImpl;
            if (!this.hasSelected && (falcoTouchActionSpanImpl = this.touchActionSpan) != null) {
                falcoTouchActionSpanImpl.finish();
            }
            FalcoGcActionMonitor falcoGcActionMonitor = this.gcActionMonitor;
            if (falcoGcActionMonitor != null) {
                falcoGcActionMonitor.recycle();
            }
        }
    }

    public static class LoadRunnable implements Runnable {
        public final int flag;
        public final FalcoLoadActionMonitor monitor;
        public final Object[] objects;

        public LoadRunnable(FalcoLoadActionMonitor falcoLoadActionMonitor, int i, Object... objArr) {
            this.monitor = falcoLoadActionMonitor;
            this.flag = i;
            this.objects = objArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            switch (this.flag) {
                case 0:
                    FalcoLoadActionMonitor falcoLoadActionMonitor = this.monitor;
                    Object[] objArr = this.objects;
                    falcoLoadActionMonitor.doTouchDown((String) objArr[0], (String) objArr[1], ((Long) objArr[2]).longValue(), ((Float) this.objects[3]).floatValue(), ((Float) this.objects[4]).floatValue());
                    break;
                case 1:
                    FalcoLoadActionMonitor falcoLoadActionMonitor2 = this.monitor;
                    Object[] objArr2 = this.objects;
                    falcoLoadActionMonitor2.doTouchUp((String) objArr2[0], (String) objArr2[1], ((Long) objArr2[2]).longValue(), ((Float) this.objects[3]).floatValue(), ((Float) this.objects[4]).floatValue());
                    break;
                case 2:
                    this.monitor.doStartActivity(((Long) this.objects[0]).longValue());
                    break;
                case 3:
                    FalcoLoadActionMonitor falcoLoadActionMonitor3 = this.monitor;
                    Object[] objArr3 = this.objects;
                    falcoLoadActionMonitor3.doPageCreate((String) objArr3[0], (String) objArr3[1], (String) objArr3[2], (String) objArr3[3], ((Long) objArr3[4]).longValue(), ((Long) this.objects[5]).longValue(), ((Long) this.objects[6]).longValue(), ((Long) this.objects[7]).longValue(), ((Boolean) this.objects[8]).booleanValue());
                    break;
                case 4:
                    this.monitor.doPageStart(((Long) this.objects[0]).longValue(), ((Long) this.objects[1]).longValue());
                    break;
                case 5:
                    this.monitor.doFirstFrameRender(((Long) this.objects[0]).longValue(), ((Long) this.objects[1]).longValue(), ((Long) this.objects[2]).longValue(), ((Long) this.objects[3]).longValue());
                    break;
                case 6:
                    FalcoLoadActionMonitor falcoLoadActionMonitor4 = this.monitor;
                    Object[] objArr4 = this.objects;
                    falcoLoadActionMonitor4.doPageVisible((String) objArr4[0], ((Long) objArr4[1]).longValue());
                    break;
                case 7:
                    FalcoLoadActionMonitor falcoLoadActionMonitor5 = this.monitor;
                    Object[] objArr5 = this.objects;
                    falcoLoadActionMonitor5.doPageInteractive((String) objArr5[0], ((Long) objArr5[1]).longValue());
                    break;
                case 8:
                    FalcoLoadActionMonitor falcoLoadActionMonitor6 = this.monitor;
                    long jLongValue = ((Long) this.objects[0]).longValue();
                    long jLongValue2 = ((Long) this.objects[1]).longValue();
                    Object[] objArr6 = this.objects;
                    falcoLoadActionMonitor6.doPageStop(jLongValue, jLongValue2, (String) objArr6[2], (String) objArr6[3], (String) objArr6[4], (String) objArr6[5], ((Boolean) objArr6[6]).booleanValue());
                    break;
                case 9:
                    this.monitor.doGetLoadActionSpan((FalcoLoadActionSpan.SpanCallback) this.objects[0]);
                    break;
                case 10:
                    this.monitor.doGetTouchActionSpan((FalcoTouchActionSpan.SpanCallback) this.objects[0]);
                    break;
                case 11:
                    FalcoLoadActionMonitor falcoLoadActionMonitor7 = this.monitor;
                    int iIntValue = ((Integer) this.objects[0]).intValue();
                    long jLongValue3 = ((Long) this.objects[1]).longValue();
                    Object[] objArr7 = this.objects;
                    falcoLoadActionMonitor7.doKeyBack(iIntValue, jLongValue3, (String) objArr7[2], (String) objArr7[3], ((Long) objArr7[4]).longValue());
                    break;
                case 12:
                    this.monitor.doBackground();
                    break;
                case 13:
                    this.monitor.doPagePause(((Long) this.objects[0]).longValue());
                    break;
                case 14:
                    this.monitor.doPageDestroyed(((Long) this.objects[0]).longValue());
                    break;
                case 15:
                    FalcoLoadActionMonitor falcoLoadActionMonitor8 = this.monitor;
                    Object[] objArr8 = this.objects;
                    falcoLoadActionMonitor8.doBeginCustomViewTransition((FalcoViewNavigator.FalcoViewInfo) objArr8[0], ((Long) objArr8[1]).longValue());
                    break;
                case 16:
                    FalcoLoadActionMonitor falcoLoadActionMonitor9 = this.monitor;
                    Object[] objArr9 = this.objects;
                    falcoLoadActionMonitor9.doFinishCustomViewTransition((FalcoViewNavigator.FalcoViewInfo) objArr9[0], ((Long) objArr9[1]).longValue());
                    break;
                case 17:
                    FalcoLoadActionMonitor falcoLoadActionMonitor10 = this.monitor;
                    Object[] objArr10 = this.objects;
                    falcoLoadActionMonitor10.doGetViewLoadActionSpan((FalcoViewNavigator.FalcoViewInfo) objArr10[0], (FalcoLoadActionSpan.SpanCallback) objArr10[1]);
                    break;
                case 18:
                    FalcoLoadActionMonitor falcoLoadActionMonitor11 = this.monitor;
                    long jLongValue4 = ((Long) this.objects[0]).longValue();
                    Object[] objArr11 = this.objects;
                    falcoLoadActionMonitor11.doKeyCustomEnter(jLongValue4, (String) objArr11[1], (String) objArr11[2], ((Long) objArr11[3]).longValue());
                    break;
                case 19:
                    FalcoLoadActionMonitor falcoLoadActionMonitor12 = this.monitor;
                    Object[] objArr12 = this.objects;
                    falcoLoadActionMonitor12.doTouchMove((String) objArr12[0], (String) objArr12[1], ((Long) objArr12[2]).longValue(), ((Float) this.objects[3]).floatValue(), ((Float) this.objects[4]).floatValue());
                    break;
                case 20:
                    this.monitor.doPagePreAttach(((Long) this.objects[0]).longValue(), ((Long) this.objects[1]).longValue());
                    break;
            }
        }
    }

    public FalcoLoadActionMonitor() {
        HashSet hashSet = new HashSet(5);
        this.ignoredPageNames = hashSet;
        this.screenWidth = 0;
        this.screenHeight = 0;
        this.preAttachTimestamps = new HashMap(2);
        hashSet.add(SceneIdentifier.PAGE_WELCOME);
        hashSet.add("com.taobao.tao.TBMainActivity");
        hashSet.add("com.taobao.tao.tbmainfragment.TBMainFragment");
        hashSet.add("com.taobao.android.autosize.orientation.ConfigChangeProvider$ConfigChangeObserver");
        hashSet.add("com.taobao.android.autosize.orientation.ConfigChangeProvider$ConfigChangeObserverSupportV4");
    }

    public void register(boolean z, boolean z2, boolean z3, long j) {
        this.rageClickDistance = j;
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.visualEnable = Switcher.isLocalLoadVisualEnable();
        try {
            if (z2) {
                WindowHookManager windowHookManager = new WindowHookManager();
                this.windowHookManager = windowHookManager;
                windowHookManager.init(this, z3);
            } else {
                IDispatcher<?> dispatcher = APMContext.getDispatcher("WINDOW_EVENT_DISPATCHER");
                if (dispatcher != null) {
                    ALog.m356e("falco.LoadActionMonitor", "register windowDispatcher", null, new Object[0]);
                    dispatcher.addListener(this);
                }
            }
            FalcoNativePageLifecycleCallbacks.getInstance().registerActivityLifeCycleCallback(this);
            FalcoNativePageLifecycleCallbacks.getInstance().registerFragmentLifeCycleCallback(new InnerFragmentLifeCycle(this));
            ApmManager.addPageListener(this);
            ApmManager.addApmEventListener(this);
            if (z) {
                ActivityHookManager activityHookManager = new ActivityHookManager();
                this.activityHookManager = activityHookManager;
                activityHookManager.hookAMS(this);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.LoadActionMonitor", "registerPageMonitor error", null, th, new Object[0]);
        }
    }

    @Override // com.taobao.monitor.impl.trace.WindowEventDispatcher.OnEventListener
    public void onKey(Activity activity, KeyEvent keyEvent, long j) {
        handlerKeyEvent(activity, keyEvent, j);
    }

    @Override // com.taobao.monitor.impl.trace.WindowEventDispatcher.OnEventListener
    public void onTouch(Activity activity, int i, float f, float f2, long j) {
        handlerTouchEvent(activity, i, f, f2, j + getTimeOffset());
    }

    @Override // com.taobao.falco.WindowHookManager.DispatchEventListener
    public void onDispatchTouchEvent(Activity activity, int i, float f, float f2, long j) {
        handlerTouchEvent(activity, i, f, f2, j);
    }

    @Override // com.taobao.falco.WindowHookManager.DispatchEventListener
    public void onDispatchKeyEvent(Activity activity, KeyEvent keyEvent, long j) {
        handlerKeyEvent(activity, keyEvent, j);
    }

    public final void handlerTouchEvent(Activity activity, int i, float f, float f2, long j) {
        String str = this.currentPageName;
        String str2 = this.currentPageUrl;
        int i2 = i == 0 ? 0 : 1 == i ? 1 : 2 == i ? 19 : -1;
        if (i2 != -1) {
            ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, i2, str, str2, Long.valueOf(j), Float.valueOf(f), Float.valueOf(f2)));
        }
    }

    public final void handlerKeyEvent(Activity activity, KeyEvent keyEvent, long j) {
        int keyCode = keyEvent.getKeyCode();
        long j2 = this.currentPageCode;
        String str = this.currentPageName;
        String str2 = this.currentPageUrl;
        if (keyCode == 4) {
            ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 11, Integer.valueOf(keyEvent.getAction()), Long.valueOf(j2), str, str2, Long.valueOf(j)));
        } else if (keyCode == WindowHookManager.DispatchEventListener.KEYCODE_CUSTOM_ENTER) {
            ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 18, Long.valueOf(j2), str, str2, Long.valueOf(j)));
        }
    }

    @Override // com.taobao.falco.ActivityInvocationHandler.IActivityHookCallback
    public void onStartActivity(Intent intent) {
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 2, Long.valueOf(System.currentTimeMillis())));
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivityCreated(Activity activity, Bundle bundle) {
        String dataString;
        long longExtra;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String localClassName = activity.getLocalClassName();
        String simpleName = activity.getClass().getSimpleName();
        long jGenStatelessPageCode = PageCodeUtils.genStatelessPageCode(activity.hashCode(), 1);
        Intent intent = activity.getIntent();
        long longExtra2 = -1;
        if (intent != null) {
            dataString = intent.getDataString();
            longExtra2 = intent.getLongExtra(Nav.NAV_TO_URL_START_UPTIME, -1L);
            longExtra = intent.getLongExtra(Nav.NAV_START_ACTIVITY_UPTIME, -1L);
        } else {
            dataString = null;
            longExtra = -1;
        }
        boolean z = bundle != null;
        if (longExtra2 > 0 && longExtra > 0) {
            long timeOffset = getTimeOffset();
            longExtra2 += timeOffset;
            longExtra += timeOffset;
        }
        currentLoadActionLifecycle().onActivityCreated(activity, bundle, jGenStatelessPageCode, jCurrentTimeMillis);
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 3, localClassName, localClassName, simpleName, dataString, Long.valueOf(jGenStatelessPageCode), Long.valueOf(jCurrentTimeMillis), Long.valueOf(longExtra2), Long.valueOf(longExtra), Boolean.valueOf(z)));
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivityStarted(Activity activity) {
        this.foregroundActivityCount++;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jGenStatelessPageCode = PageCodeUtils.genStatelessPageCode(activity.hashCode(), 1);
        currentLoadActionLifecycle().onActivityStarted(activity, jGenStatelessPageCode, jCurrentTimeMillis);
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 4, Long.valueOf(jGenStatelessPageCode), Long.valueOf(jCurrentTimeMillis)));
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivityResumed(Activity activity) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jGenStatelessPageCode = PageCodeUtils.genStatelessPageCode(activity.hashCode(), 1);
        this.currentPageName = activity.getLocalClassName();
        this.currentPageCode = jGenStatelessPageCode;
        this.currentPageUrl = "";
        Intent intent = activity.getIntent();
        if (intent != null) {
            this.currentPageUrl = intent.getDataString();
        }
        currentLoadActionLifecycle().onActivityResumed(activity, jGenStatelessPageCode);
        pageResume(activity, null, jGenStatelessPageCode, jCurrentTimeMillis);
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivityPaused(Activity activity) {
        long jGenStatelessPageCode = PageCodeUtils.genStatelessPageCode(activity.hashCode(), 1);
        currentLoadActionLifecycle().onActivityPaused(activity, jGenStatelessPageCode);
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 13, Long.valueOf(jGenStatelessPageCode)));
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivityStopped(Activity activity) {
        int i = this.foregroundActivityCount - 1;
        this.foregroundActivityCount = i;
        if (i < 0) {
            this.foregroundActivityCount = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String localClassName = activity.getLocalClassName();
        String simpleName = activity.getClass().getSimpleName();
        Intent intent = activity.getIntent();
        String dataString = intent != null ? intent.getDataString() : null;
        if (dataString == null) {
            dataString = "";
        }
        String str = dataString;
        long jGenStatelessPageCode = PageCodeUtils.genStatelessPageCode(activity.hashCode(), 1);
        if (this.currentPageCode == jGenStatelessPageCode) {
            this.currentPageName = null;
            this.currentPageCode = -1L;
            this.currentPageUrl = null;
        }
        currentLoadActionLifecycle().onActivityStopped(activity, jGenStatelessPageCode, jCurrentTimeMillis);
        Object[] objArr = new Object[7];
        objArr[0] = Long.valueOf(jGenStatelessPageCode);
        objArr[1] = Long.valueOf(jCurrentTimeMillis);
        objArr[2] = localClassName;
        objArr[3] = localClassName;
        objArr[4] = simpleName;
        objArr[5] = str;
        objArr[6] = Boolean.valueOf(this.foregroundActivityCount == 0);
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 8, objArr));
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        currentLoadActionLifecycle().onActivitySaveInstanceState(activity, bundle);
    }

    @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
    public void onActivityDestroyed(Activity activity) {
        WindowHookManager windowHookManager = this.windowHookManager;
        if (windowHookManager != null) {
            windowHookManager.removeProxy(activity);
        }
        long jGenStatelessPageCode = PageCodeUtils.genStatelessPageCode(activity.hashCode(), 1);
        currentLoadActionLifecycle().onActivityDestroyed(activity);
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 14, Long.valueOf(jGenStatelessPageCode)));
    }

    public final void onFragmentPreAttached(Fragment fragment, long j) {
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 20, Long.valueOf(PageCodeUtils.genStatelessPageCode(fragment.hashCode(), 2)), Long.valueOf(j)));
    }

    public final void onFragmentCreated(Fragment fragment, Bundle bundle, long j) {
        String str;
        long j2;
        long jGenStatelessPageCode = PageCodeUtils.genStatelessPageCode(fragment.hashCode(), 2);
        FragmentActivity activity = fragment.getActivity();
        String name = fragment.getClass().getName();
        String simpleName = fragment.getClass().getSimpleName();
        if (activity != null) {
            str = activity.getLocalClassName() + "_" + name;
        } else {
            str = name;
        }
        boolean z = bundle != null;
        Bundle arguments = fragment.getArguments();
        long j3 = -1;
        if (arguments != null) {
            j3 = arguments.getLong(Nav.NAV_TO_URL_START_TIME, -1L);
            j2 = arguments.getLong("NAV_START_FRAGMENT_TIME", -1L);
        } else {
            j2 = -1;
        }
        currentLoadActionLifecycle().onFragmentCreated(fragment, bundle, jGenStatelessPageCode);
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 3, str, name, simpleName, null, Long.valueOf(jGenStatelessPageCode), Long.valueOf(j), Long.valueOf(j3), Long.valueOf(j2), Boolean.valueOf(z)));
    }

    public final void onFragmentStarted(Fragment fragment, long j) {
        long jGenStatelessPageCode = PageCodeUtils.genStatelessPageCode(fragment.hashCode(), 2);
        currentLoadActionLifecycle().onFragmentStarted(fragment, jGenStatelessPageCode);
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 4, Long.valueOf(jGenStatelessPageCode), Long.valueOf(j)));
    }

    public final void onFragmentResumed(final Fragment fragment, final long j) {
        String str;
        Intent intent;
        final FragmentActivity activity = fragment.getActivity();
        final long jGenStatelessPageCode = PageCodeUtils.genStatelessPageCode(fragment.hashCode(), 2);
        String name = fragment.getClass().getName();
        if (activity == null) {
            str = name;
        } else {
            str = activity.getLocalClassName() + "_" + name;
        }
        if (!this.ignoredPageNames.contains(name) && fragment.getView() != null) {
            this.currentPageCode = jGenStatelessPageCode;
            this.currentPageName = str;
            this.currentPageUrl = "";
            if (activity != null && (intent = activity.getIntent()) != null) {
                this.currentPageUrl = intent.getDataString();
            }
        }
        currentLoadActionLifecycle().onFragmentResumed(fragment, jGenStatelessPageCode);
        this.uiHandler.postAtFrontOfQueue(new Runnable() { // from class: com.taobao.falco.FalcoLoadActionMonitor.1
            @Override // java.lang.Runnable
            public void run() {
                FalcoLoadActionMonitor.this.pageResume(activity, fragment, jGenStatelessPageCode, j);
            }
        });
    }

    public final void onFragmentPaused(Fragment fragment, long j) {
        long jGenStatelessPageCode = PageCodeUtils.genStatelessPageCode(fragment.hashCode(), 2);
        currentLoadActionLifecycle().onFragmentPaused(fragment, jGenStatelessPageCode);
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 13, Long.valueOf(jGenStatelessPageCode)));
    }

    public final void onFragmentStopped(Fragment fragment, long j) {
        String str;
        long jGenStatelessPageCode = PageCodeUtils.genStatelessPageCode(fragment.hashCode(), 2);
        FragmentActivity activity = fragment.getActivity();
        String name = fragment.getClass().getName();
        if (activity == null) {
            str = name;
        } else {
            str = activity.getLocalClassName() + "_" + name;
        }
        String simpleName = fragment.getClass().getSimpleName();
        if (this.currentPageCode == jGenStatelessPageCode) {
            if (activity != null) {
                this.currentPageName = activity.getLocalClassName();
                this.currentPageCode = PageCodeUtils.genStatelessPageCode(activity.hashCode(), 1);
                this.currentPageUrl = "";
                Intent intent = activity.getIntent();
                if (intent != null) {
                    this.currentPageUrl = intent.getDataString();
                }
            } else {
                this.currentPageName = null;
                this.currentPageCode = -1L;
                this.currentPageUrl = null;
            }
        }
        currentLoadActionLifecycle().onFragmentStopped(fragment, jGenStatelessPageCode);
        Object[] objArr = new Object[7];
        objArr[0] = Long.valueOf(jGenStatelessPageCode);
        objArr[1] = Long.valueOf(j);
        objArr[2] = str;
        objArr[3] = name;
        objArr[4] = simpleName;
        objArr[5] = "";
        objArr[6] = Boolean.valueOf(this.foregroundActivityCount == 0);
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 8, objArr));
    }

    public final void onFragmentDestroyed(Fragment fragment) {
        WindowHookManager windowHookManager = this.windowHookManager;
        if (windowHookManager != null) {
            windowHookManager.removeProxy(fragment);
        }
        long jGenStatelessPageCode = PageCodeUtils.genStatelessPageCode(fragment.hashCode(), 2);
        currentLoadActionLifecycle().onFragmentDestroyed(fragment, jGenStatelessPageCode);
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 14, Long.valueOf(jGenStatelessPageCode)));
    }

    @Override // com.taobao.application.common.IApmEventListener
    public void onEvent(int i) {
        if (i == 1) {
            ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 12, new Object[0]));
        }
    }

    @Override // com.taobao.application.common.IPageListener
    public void onPageChanged(String str, int i, long j) {
        long timeOffset = j + getTimeOffset();
        if (i == 2) {
            ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 6, str, Long.valueOf(timeOffset)));
        } else if (i == 3) {
            ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 7, str, Long.valueOf(timeOffset)));
        }
    }

    @Override // com.taobao.falco.FalcoViewNavigator
    public void beginTransitionWithViewInfo(FalcoViewNavigator.FalcoViewInfo falcoViewInfo) {
        if (falcoViewInfo == null) {
            ALog.m356e("falco.LoadActionMonitor", "[beginTransitionWithViewInfo] invalid viewInfo", null, new Object[0]);
        } else {
            ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 15, falcoViewInfo, Long.valueOf(System.currentTimeMillis())));
        }
    }

    @Override // com.taobao.falco.FalcoViewNavigator
    public void finishTransitionWithViewInfo(FalcoViewNavigator.FalcoViewInfo falcoViewInfo) {
        if (falcoViewInfo == null) {
            ALog.m356e("falco.LoadActionMonitor", "[finishTransitionWithViewInfo] invalid viewInfo", null, new Object[0]);
        } else {
            ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 16, falcoViewInfo, Long.valueOf(System.currentTimeMillis())));
        }
    }

    @Override // com.taobao.falco.FalcoViewNavigator
    public void getViewLoadActionSpan(FalcoViewNavigator.FalcoViewInfo falcoViewInfo, FalcoLoadActionSpan.SpanCallback spanCallback) {
        if (falcoViewInfo == null || spanCallback == null) {
            ALog.m356e("falco.LoadActionMonitor", "[getViewLoadActionSpan] invalid viewInfo or callback is null", null, new Object[0]);
        } else {
            ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 17, falcoViewInfo, spanCallback));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void doBeginCustomViewTransition(FalcoViewNavigator.FalcoViewInfo falcoViewInfo, long j) {
        long j2;
        long j3;
        long j4;
        ActivityRecord first = null;
        ALog.m356e("falco.LoadActionMonitor", "doBeginCustomViewTransition", null, UTDataCollectorNodeColumn.PAGE, falcoViewInfo.pageName, "pageCode", Integer.valueOf(falcoViewInfo.pageCode), "transitionType", falcoViewInfo.transitionType, "isHomePage", Boolean.valueOf(falcoViewInfo.isHomePage), "time", Long.valueOf(j));
        long jGenStatelessPageCode = PageCodeUtils.genStatelessPageCode(falcoViewInfo.pageCode, 3);
        if (C3793d.f5690u.equals(falcoViewInfo.transitionType)) {
            if (this.lastPageCode != -1) {
                this.currentPageCode = this.lastPageCode;
                this.currentPageName = this.lastPageName;
                this.currentPageUrl = this.lastPageUrl;
                this.lastPageCode = -1L;
                this.lastPageName = null;
                this.lastPageUrl = null;
            }
            doCustomViewStop(jGenStatelessPageCode, C3793d.f5690u);
            return;
        }
        if (this.activityRecords.isEmpty()) {
            j2 = -1;
        } else {
            first = this.activityRecords.getFirst();
            if (!first.isEmpty()) {
                long jLongValue = first.getFirst().longValue();
                if (PageCodeUtils.getPageType(jLongValue) != 3 || PageCodeUtils.getPageState(jLongValue) == 1) {
                    jLongValue = -1;
                }
                this.lastPageCode = this.currentPageCode;
                this.lastPageName = this.currentPageName;
                this.lastPageUrl = this.currentPageUrl;
                this.currentPageCode = jGenStatelessPageCode;
                this.currentPageName = falcoViewInfo.pageName;
                this.currentPageUrl = falcoViewInfo.pageUrl;
                first.currentCustomPageCode = jGenStatelessPageCode;
                j2 = jLongValue;
            }
        }
        if (falcoViewInfo.isHomePage) {
            if (!this.activeLoadActionSpans.containsKey(Long.valueOf(jGenStatelessPageCode)) && first != null) {
                FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(first.activityCode));
                if (falcoLoadActionSpanImpl != null) {
                    this.activeLoadActionSpans.put(Long.valueOf(jGenStatelessPageCode), falcoLoadActionSpanImpl);
                }
                first.addLast(Long.valueOf(PageCodeUtils.changePageState(jGenStatelessPageCode, 1)));
            }
            j4 = j2;
            j3 = -1;
        } else {
            String str = TextUtils.isEmpty(falcoViewInfo.pageName) ? "" : falcoViewInfo.pageName;
            long j5 = j2;
            j3 = -1;
            doPageCreate(str, str, null, falcoViewInfo.pageUrl, jGenStatelessPageCode, j, -1L, -1L, false);
            FalcoLoadActionSpanImpl falcoLoadActionSpanImpl2 = this.activeLoadActionSpans.get(Long.valueOf(jGenStatelessPageCode));
            if (falcoLoadActionSpanImpl2 != null && !falcoLoadActionSpanImpl2.isFinished()) {
                falcoLoadActionSpanImpl2.pageFirstFrameRenderStart(Long.valueOf(j));
            }
            j4 = j5;
        }
        if (j4 != j3) {
            doCustomViewStop(j4, "jumpNextPage");
        }
    }

    public final void doFinishCustomViewTransition(FalcoViewNavigator.FalcoViewInfo falcoViewInfo, long j) {
        ALog.m356e("falco.LoadActionMonitor", "doFinishCustomViewTransition", null, UTDataCollectorNodeColumn.PAGE, falcoViewInfo.pageName, "pageCode", Integer.valueOf(falcoViewInfo.pageCode), "transitionType", falcoViewInfo.transitionType, "isHomePage", Boolean.valueOf(falcoViewInfo.isHomePage), "time", Long.valueOf(j));
        if (falcoViewInfo.isHomePage || C3793d.f5690u.equals(falcoViewInfo.transitionType)) {
            return;
        }
        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(PageCodeUtils.genStatelessPageCode(falcoViewInfo.pageCode, 3)));
        if (falcoLoadActionSpanImpl == null || falcoLoadActionSpanImpl.isFinished()) {
            return;
        }
        falcoLoadActionSpanImpl.pageFirstFrameRenderEnd(Long.valueOf(j));
    }

    public final void doGetViewLoadActionSpan(FalcoViewNavigator.FalcoViewInfo falcoViewInfo, FalcoLoadActionSpan.SpanCallback spanCallback) {
        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(PageCodeUtils.genStatelessPageCode(falcoViewInfo.pageCode, 3)));
        if (falcoLoadActionSpanImpl != null) {
            spanCallback.onLoadActionSpan(falcoLoadActionSpanImpl);
        }
    }

    public final void doCustomViewStop(long j, String str) {
        String str2;
        String str3;
        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(j));
        if (falcoLoadActionSpanImpl != null) {
            str2 = (String) falcoLoadActionSpanImpl.getTagItem(FalcoLoadActionSpanImpl.PAGE_NAME.getKey());
            str3 = (String) falcoLoadActionSpanImpl.getTagItem(FalcoLoadActionSpanImpl.PAGE_URL.getKey());
        } else {
            str2 = null;
            str3 = null;
        }
        String str4 = str2 == null ? "" : str2;
        doPageStopActual(j, 3, System.currentTimeMillis(), str4, str4, null, str3 == null ? "" : str3, str);
    }

    public final void doPageVisible(String str, long j) {
        ApmPageRecord first;
        ALog.m356e("falco.LoadActionMonitor", "onPageVisible", null, UTDataCollectorNodeColumn.PAGE, str, "time", Long.valueOf(j));
        LinkedList<ApmPageRecord> linkedList = this.simplePageNameToPageCode.get(Integer.valueOf(str.hashCode()));
        if (linkedList == null) {
            return;
        }
        while (!linkedList.isEmpty() && ((first = linkedList.getFirst()) == null || (first.hasVisible && first.hasInteractive))) {
            linkedList.removeFirst();
        }
        for (ApmPageRecord apmPageRecord : linkedList) {
            if (apmPageRecord != null && !apmPageRecord.hasVisible) {
                apmPageRecord.hasVisible = true;
                FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(apmPageRecord.pageCode));
                if (falcoLoadActionSpanImpl != null) {
                    falcoLoadActionSpanImpl.pageDisplayTime(Long.valueOf(j));
                    return;
                }
                return;
            }
        }
    }

    public final void doPageInteractive(String str, long j) {
        ApmPageRecord first;
        ALog.m356e("falco.LoadActionMonitor", "onPageInteractive", null, UTDataCollectorNodeColumn.PAGE, str, "time", Long.valueOf(j));
        LinkedList<ApmPageRecord> linkedList = this.simplePageNameToPageCode.get(Integer.valueOf(str.hashCode()));
        if (linkedList == null) {
            return;
        }
        while (!linkedList.isEmpty() && ((first = linkedList.getFirst()) == null || (first.hasVisible && first.hasInteractive))) {
            linkedList.removeFirst();
        }
        for (ApmPageRecord apmPageRecord : linkedList) {
            if (apmPageRecord != null && !apmPageRecord.hasInteractive) {
                apmPageRecord.hasInteractive = true;
                FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(apmPageRecord.pageCode));
                if (falcoLoadActionSpanImpl != null) {
                    falcoLoadActionSpanImpl.pageInteractiveTime(Long.valueOf(j));
                    FalcoGcActionMonitor falcoGcActionMonitorRemoveGcActionMonitor = falcoLoadActionSpanImpl.removeGcActionMonitor();
                    if (falcoGcActionMonitorRemoveGcActionMonitor != null) {
                        falcoGcActionMonitorRemoveGcActionMonitor.setTopicFalcoId(falcoLoadActionSpanImpl.getFalcoId());
                        falcoGcActionMonitorRemoveGcActionMonitor.setPageName((String) falcoLoadActionSpanImpl.getTagItem(FalcoLoadActionSpanImpl.PAGE_NAME.getKey()));
                        falcoGcActionMonitorRemoveGcActionMonitor.setPageUrl((String) falcoLoadActionSpanImpl.getTagItem(FalcoLoadActionSpanImpl.PAGE_URL.getKey()));
                        falcoGcActionMonitorRemoveGcActionMonitor.stageOnceDelayedDefault();
                        falcoGcActionMonitorRemoveGcActionMonitor.recycle();
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public final void doTouchDown(String str, String str2, long j, float f, float f2) {
        String falcoId;
        ALog.m356e("falco.LoadActionMonitor", "onTouchDown", null, "pageName", str, "time", Long.valueOf(j));
        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(this.currentPageCode));
        if (falcoLoadActionSpanImpl == null) {
            falcoId = "";
        } else {
            falcoLoadActionSpanImpl.setHasTouchedFlag(true);
            falcoId = falcoLoadActionSpanImpl.getFalcoId();
        }
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer != null) {
            this.touchActionSpan = (FalcoTouchActionSpanImpl) falcoTracer.buildSpan("falco_touch", "touch").withStartTimestamp(j).startTouchActionSpan();
            this.touchActionSpan.category("tap");
            this.touchActionSpan.pageName(str);
            this.touchActionSpan.pageUrl(str2);
            this.touchActionSpan.touchDownTime(Long.valueOf(j));
            this.touchActionSpan.touchDownLocation(f, f2);
            this.touchActionSpan.fromLoadFalcoId(falcoId);
            this.touchActionSpan.screenSize(this.screenWidth, this.screenHeight);
        } else {
            this.touchActionSpan = null;
        }
        TouchRecord touchRecord = new TouchRecord();
        touchRecord.startTime = j;
        touchRecord.time = j;
        touchRecord.pageName = str;
        touchRecord.pageUrl = str2;
        touchRecord.location = f + "_" + f2;
        touchRecord.touchId = touchRecord.time + "_" + touchRecord.location;
        touchRecord.loadActionId = falcoId;
        if (this.touchActionSpan != null) {
            touchRecord.touchActionSpan = this.touchActionSpan;
            touchRecord.touchActionId = this.touchActionSpan.getFalcoId();
            this.touchActionSpan.rageClicksGroupId(getRageClickGroupId(j, f, f2));
        }
        FalcoGcActionMonitor falcoGcActionMonitor = new FalcoGcActionMonitor();
        falcoGcActionMonitor.setTopic("falco.load_action");
        falcoGcActionMonitor.setSimpleTopic(MUSEvent.ON_LOAD);
        falcoGcActionMonitor.setFromPageName(str);
        falcoGcActionMonitor.setFromPageUrl(str2);
        falcoGcActionMonitor.start();
        touchRecord.gcActionMonitor = falcoGcActionMonitor.addRuntimeReference();
        this.touchRecordStack.push(touchRecord);
        if (this.touchRecordStack.size() > 10) {
            this.touchRecordStack.removeLast().recycle();
        }
    }

    public final void doTouchMove(String str, String str2, long j, float f, float f2) {
        ALog.m356e("falco.LoadActionMonitor", "onTouchMove", null, "pageName", str, "time", Long.valueOf(j));
        TouchRecord touchRecordPeek = this.touchRecordStack.peek();
        if (touchRecordPeek != null) {
            FalcoTouchActionSpanImpl falcoTouchActionSpanImpl = touchRecordPeek.touchActionSpan;
            if (falcoTouchActionSpanImpl != null) {
                falcoTouchActionSpanImpl.touchMoveTime(Long.valueOf(j));
                falcoTouchActionSpanImpl.touchMoveLocation(f, f2);
            }
            if (touchRecordPeek.hasSelected) {
                return;
            }
            touchRecordPeek.time = j;
            FalcoGcActionMonitor falcoGcActionMonitor = touchRecordPeek.gcActionMonitor;
            if (falcoGcActionMonitor != null) {
                falcoGcActionMonitor.start();
            }
        }
    }

    public final void doTouchUp(String str, String str2, long j, float f, float f2) {
        ALog.m356e("falco.LoadActionMonitor", "onTouchUp", null, "activity", str, "time", Long.valueOf(j));
        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(this.currentPageCode));
        if (falcoLoadActionSpanImpl != null) {
            falcoLoadActionSpanImpl.setHasTouchedFlag(true);
        }
        TouchRecord touchRecordPeek = this.touchRecordStack.peek();
        if (touchRecordPeek != null) {
            FalcoTouchActionSpanImpl falcoTouchActionSpanImpl = touchRecordPeek.touchActionSpan;
            if (falcoTouchActionSpanImpl != null && !falcoTouchActionSpanImpl.isFinished()) {
                falcoTouchActionSpanImpl.touchUpTime(Long.valueOf(j));
                falcoTouchActionSpanImpl.touchUpLocation(f, f2);
                FalcoTouchActionSpan.Point touchDownLocation = falcoTouchActionSpanImpl.getTouchDownLocation();
                if (touchDownLocation != null && (Math.abs(f - touchDownLocation.f71289x) > 50.0f || Math.abs(f2 - touchDownLocation.f71290y) > 50.0f)) {
                    falcoTouchActionSpanImpl.category("flick");
                }
            }
            if (touchRecordPeek.hasSelected) {
                return;
            }
            touchRecordPeek.time = j;
            FalcoGcActionMonitor falcoGcActionMonitor = touchRecordPeek.gcActionMonitor;
            if (falcoGcActionMonitor != null) {
                falcoGcActionMonitor.start();
            }
        }
    }

    public final void doKeyBack(int i, long j, String str, String str2, long j2) {
        ALog.m356e("falco.LoadActionMonitor", "doKeyBack", null, "pageCode", Long.valueOf(j), "time", Long.valueOf(j2));
        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(j));
        if (falcoLoadActionSpanImpl != null) {
            falcoLoadActionSpanImpl.leaveType(C3793d.f5690u);
        }
        if (i == 0) {
            doTouchDown(str, str2, j2, 0.0f, 0.0f);
        } else if (i == 1) {
            doTouchUp(str, str2, j2, 0.0f, 0.0f);
        }
    }

    public final void doKeyCustomEnter(long j, String str, String str2, long j2) {
        ALog.m356e("falco.LoadActionMonitor", "doKeyCustomEnter", null, "pageCode", Long.valueOf(j), "time", Long.valueOf(j2));
        doTouchDown(str, str2, j2, 0.0f, 0.0f);
        doTouchUp(str, str2, j2, 0.0f, 0.0f);
    }

    public final void doBackground() {
        ALog.m356e("falco.LoadActionMonitor", "doBackground", null, new Object[0]);
        Iterator<TouchRecord> it = this.touchRecordStack.iterator();
        while (it.hasNext()) {
            it.next().recycle();
        }
        this.touchRecordStack.clear();
        this.isColdLaunch = false;
        this.launchTimestamp = -1L;
        this.currentTouchId = null;
        this.lastPageCode = -1L;
        this.lastPageName = null;
        this.lastPageUrl = null;
        this.currentPageCode = -1L;
        this.currentPageName = null;
        this.currentPageUrl = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getRageClickGroupId(long j, float f, float f2) {
        if (this.lastTouchUpTime == 0) {
            this.lastTouchUpTime = j;
            this.lastTouchUpX = f;
            this.lastTouchUpY = f2;
            this.rageClickCount = 1;
            return String.valueOf(j);
        }
        float fAbs = Math.abs(f - this.lastTouchUpX);
        float fAbs2 = Math.abs(f2 - this.lastTouchUpY);
        if (j - this.lastTouchUpTime <= 1000) {
            long j2 = this.rageClickDistance;
            if (fAbs > j2 || fAbs2 > j2) {
                this.lastTouchUpTime = j;
                this.lastTouchUpX = f;
                this.lastTouchUpY = f2;
                this.rageClickCount = 1;
            } else {
                int i = this.rageClickCount + 1;
                this.rageClickCount = i;
                if (i == 3) {
                    ALog.m356e("falco.LoadActionMonitor", "Detected a rageClicks event, occurred on the page: " + this.currentPageName, null, new Object[0]);
                }
            }
        }
        return String.valueOf(this.lastTouchUpTime);
    }

    public final void pageResume(final Activity activity, final Fragment fragment, final long j, final long j2) {
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.taobao.falco.FalcoLoadActionMonitor.2
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j3) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                FalcoLoadActionMonitor.this.uiHandler.postAtFrontOfQueue(new Runnable() { // from class: com.taobao.falco.FalcoLoadActionMonitor.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        ChoreographerFrameCallbackC205822 choreographerFrameCallbackC205822 = ChoreographerFrameCallbackC205822.this;
                        FalcoLoadActionMonitor.this.showVisual(activity, j, jCurrentTimeMillis2);
                        if (FalcoLoadActionMonitor.this.windowHookManager != null) {
                            WindowHookManager windowHookManager = FalcoLoadActionMonitor.this.windowHookManager;
                            ChoreographerFrameCallbackC205822 choreographerFrameCallbackC2058222 = ChoreographerFrameCallbackC205822.this;
                            windowHookManager.addProxy(activity, fragment);
                        }
                        ChoreographerFrameCallbackC205822 choreographerFrameCallbackC2058223 = ChoreographerFrameCallbackC205822.this;
                        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(FalcoLoadActionMonitor.this, 5, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis2)));
                    }
                });
            }
        });
    }

    public final void doPagePreAttach(long j, long j2) {
        this.preAttachTimestamps.put(Long.valueOf(j), Long.valueOf(j2));
    }

    public final void doStartActivity(long j) {
        ALog.m356e("falco.LoadActionMonitor", "onStartActivity", null, "time", Long.valueOf(j));
        TouchRecord touchRecordPeek = this.touchRecordStack.peek();
        if (touchRecordPeek != null) {
            this.currentTouchId = touchRecordPeek.touchId;
            touchRecordPeek.startActivityTime = j;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void doPageCreate(String str, String str2, String str3, String str4, long j, long j2, long j3, long j4, boolean z) {
        TouchRecord touchRecordPeek;
        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl;
        Object[] objArr = 0;
        ALog.m356e("falco.LoadActionMonitor", "doPageCreate", null, UTDataCollectorNodeColumn.PAGE, str, "pageCode", Long.valueOf(j), "time", Long.valueOf(j2));
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer != null && this.activeLoadActionSpans.get(Long.valueOf(j)) == null) {
            int pageType = PageCodeUtils.getPageType(j);
            if (pageType == 3 && this.activityRecords.isEmpty()) {
                return;
            }
            if (this.touchRecordStack.isEmpty()) {
                touchRecordPeek = null;
            } else {
                if (TextUtils.isEmpty(this.currentTouchId)) {
                    this.currentTouchId = this.touchRecordStack.peek().touchId;
                }
                touchRecordPeek = null;
                while (this.touchRecordStack.size() > 1) {
                    touchRecordPeek = this.touchRecordStack.peekLast();
                    if (touchRecordPeek.touchId.equals(this.currentTouchId)) {
                        break;
                    }
                    touchRecordPeek.recycle();
                    this.touchRecordStack.removeLast();
                }
                if (this.touchRecordStack.size() == 1) {
                    touchRecordPeek = this.touchRecordStack.peek();
                }
                this.currentTouchId = null;
            }
            if (touchRecordPeek == null) {
                if (this.isColdLaunch) {
                    falcoLoadActionSpanImpl = (FalcoLoadActionSpanImpl) falcoTracer.buildSpan("falco_load", "tap").withStartTimestamp(SceneIdentifier.getProcessStartTime()).startLoadActionSpan();
                } else {
                    if (this.launchTimestamp == -1) {
                        this.launchTimestamp = j2;
                    }
                    falcoLoadActionSpanImpl = (FalcoLoadActionSpanImpl) falcoTracer.buildSpan("falco_load", "tap").withStartTimestamp(this.launchTimestamp).startLoadActionSpan();
                }
                falcoLoadActionSpanImpl.setWithoutTouchActionSpan(true);
                falcoLoadActionSpanImpl.fromPageName("");
                falcoLoadActionSpanImpl.fromPageUrl("");
                falcoLoadActionSpanImpl.fromPageFalcoId("");
                falcoLoadActionSpanImpl.fromTouchFalcoId("");
            } else {
                touchRecordPeek.hasSelected = true;
                falcoLoadActionSpanImpl = (FalcoLoadActionSpanImpl) falcoTracer.buildSpan("falco_load", "tap").withStartTimestamp(touchRecordPeek.time).startLoadActionSpan();
                falcoLoadActionSpanImpl.setWithoutTouchActionSpan(false);
                falcoLoadActionSpanImpl.touchStartTime(Long.valueOf(touchRecordPeek.startTime));
                falcoLoadActionSpanImpl.fromPageName(touchRecordPeek.pageName);
                falcoLoadActionSpanImpl.fromPageUrl(touchRecordPeek.pageUrl);
                falcoLoadActionSpanImpl.fromPageFalcoId(touchRecordPeek.loadActionId);
                falcoLoadActionSpanImpl.fromTouchFalcoId(touchRecordPeek.touchActionId);
                long j5 = touchRecordPeek.startActivityTime;
                if (j5 > 0) {
                    falcoLoadActionSpanImpl.openPage(Long.valueOf(j5));
                }
                falcoLoadActionSpanImpl.setGcActionMonitor(touchRecordPeek.gcActionMonitor.addRuntimeReference());
            }
            falcoLoadActionSpanImpl.techStack("native");
            falcoLoadActionSpanImpl.pageCreateStart(Long.valueOf(j2));
            falcoLoadActionSpanImpl.pageName(str);
            falcoLoadActionSpanImpl.setOriginPageName(str2);
            falcoLoadActionSpanImpl.pageCode(j);
            falcoLoadActionSpanImpl.fromRecovery(z);
            if (!TextUtils.isEmpty(str4)) {
                falcoLoadActionSpanImpl.pageUrl(str4);
            }
            Long lRemove = this.preAttachTimestamps.remove(Long.valueOf(j));
            if (lRemove != null) {
                falcoLoadActionSpanImpl.pageStartTime(lRemove);
            } else {
                falcoLoadActionSpanImpl.pageStartTime(Long.valueOf(j2));
            }
            if (j3 > 0 && j4 > 0) {
                falcoLoadActionSpanImpl.routeStart(Long.valueOf(j3));
                falcoLoadActionSpanImpl.routeEnd(Long.valueOf(j4));
            }
            if (pageType == 1) {
                this.activityRecords.addFirst(new ActivityRecord(j));
            } else {
                if (this.activityRecords.isEmpty()) {
                    this.activityRecords.addFirst(new ActivityRecord(-1L));
                }
                this.activityRecords.getFirst().addFirst(Long.valueOf(j));
            }
            this.latestCreatedPageCode = j;
            this.activeLoadActionSpans.put(Long.valueOf(j), falcoLoadActionSpanImpl);
            if (!TextUtils.isEmpty(str3)) {
                LinkedList<ApmPageRecord> linkedList = this.simplePageNameToPageCode.get(Integer.valueOf(str3.hashCode()));
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                    this.simplePageNameToPageCode.put(Integer.valueOf(str3.hashCode()), linkedList);
                }
                ApmPageRecord apmPageRecord = new ApmPageRecord();
                apmPageRecord.pageCode = j;
                linkedList.addLast(apmPageRecord);
            }
            currentLoadActionLifecycle().onLoadPageStart(touchRecordPeek != null ? touchRecordPeek.touchActionSpan : null, falcoLoadActionSpanImpl, j);
        }
    }

    public final void doPageStart(long j, long j2) {
        ALog.m356e("falco.LoadActionMonitor", "doPageStart", null, "pageCode", Long.valueOf(j), "time", Long.valueOf(j2));
        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(j));
        if (falcoLoadActionSpanImpl == null || falcoLoadActionSpanImpl.isStopCalculate()) {
            return;
        }
        falcoLoadActionSpanImpl.pageCreateEnd(Long.valueOf(j2));
    }

    public final void doFirstFrameRender(long j, long j2, long j3, long j4) {
        String str;
        String str2;
        ALog.m356e("falco.LoadActionMonitor", "doFirstFrameRender", null, "pageCode", Long.valueOf(j), "pageResumeTime", Long.valueOf(j2), "firstFrameRenderStart", Long.valueOf(j3), "firstFrameRenderEnd", Long.valueOf(j4));
        if (PageCodeUtils.getPageType(j) == 1) {
            ActivityRecord activityRecordCorrespondActivityRecord = this.activityRecords.correspondActivityRecord(j);
            if (activityRecordCorrespondActivityRecord != null) {
                long j5 = activityRecordCorrespondActivityRecord.currentCustomPageCode;
                if (j5 != -1) {
                    FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(j5));
                    if (falcoLoadActionSpanImpl == null) {
                        str = "";
                        str2 = "";
                    } else {
                        str = (String) falcoLoadActionSpanImpl.getTagItem(FalcoLoadActionSpanImpl.PAGE_NAME.getKey());
                        str2 = (String) falcoLoadActionSpanImpl.getTagItem(FalcoLoadActionSpanImpl.PAGE_URL.getKey());
                    }
                    this.currentPageCode = activityRecordCorrespondActivityRecord.currentCustomPageCode;
                    this.currentPageName = str;
                    this.currentPageUrl = str2;
                }
            }
            updateScreenSize();
        }
        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl2 = this.activeLoadActionSpans.get(Long.valueOf(j));
        if (falcoLoadActionSpanImpl2 == null || !falcoLoadActionSpanImpl2.pageCreated() || falcoLoadActionSpanImpl2.isStopCalculate()) {
            return;
        }
        falcoLoadActionSpanImpl2.pageReadyFirstFrameStart(Long.valueOf(j2));
        falcoLoadActionSpanImpl2.pageFirstFrameRenderStart(Long.valueOf(j3));
        falcoLoadActionSpanImpl2.pageFirstFrameRenderEnd(Long.valueOf(j4));
    }

    public final void doPagePause(long j) {
        ALog.m356e("falco.LoadActionMonitor", "doPagePause", null, "pageCode", Long.valueOf(j));
        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(j));
        if (falcoLoadActionSpanImpl == null || falcoLoadActionSpanImpl.getPageCode() != j) {
            return;
        }
        falcoLoadActionSpanImpl.stopCalculate();
    }

    public final void doPageStop(long j, long j2, String str, String str2, String str3, String str4, boolean z) {
        String str5;
        String str6;
        String str7;
        String str8;
        ALog.m356e("falco.LoadActionMonitor", "doPageStop", null, "pageCode", Long.valueOf(j), "time", Long.valueOf(j2));
        String str9 = "jumpNextPage";
        if (PageCodeUtils.getPageType(j) == 1) {
            if (z) {
                str6 = "F2B";
            } else {
                str6 = (this.activityRecords.isEmpty() || j == this.activityRecords.getFirst().activityCode) ? C3793d.f5690u : "jumpNextPage";
            }
            ActivityRecord activityRecordCorrespondActivityRecord = this.activityRecords.correspondActivityRecord(j);
            if (activityRecordCorrespondActivityRecord != null) {
                for (Long l : activityRecordCorrespondActivityRecord) {
                    long jLongValue = l.longValue();
                    if (PageCodeUtils.getPageType(jLongValue) == 3 && PageCodeUtils.getPageState(jLongValue) != 1) {
                        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(l);
                        if (falcoLoadActionSpanImpl != null) {
                            str8 = (String) falcoLoadActionSpanImpl.getTagItem(FalcoLoadActionSpanImpl.PAGE_NAME.getKey());
                            str7 = (String) falcoLoadActionSpanImpl.getTagItem(FalcoLoadActionSpanImpl.PAGE_URL.getKey());
                        } else {
                            str7 = null;
                            str8 = null;
                        }
                        String str10 = str8 == null ? "" : str8;
                        doPageStopActual(jLongValue, 3, j2, str10, str10, null, str7 == null ? "" : str7, str6);
                    }
                }
            }
            doPageStopActual(j, 1, j2, str, str2, str3, str4, str6);
            return;
        }
        if (z) {
            str5 = "F2B";
        } else if (this.activityRecords.isEmpty()) {
            str5 = C3793d.f5690u;
        } else {
            ActivityRecord first = this.activityRecords.getFirst();
            if (!first.isEmpty() && first.getFirst().longValue() == j) {
                str9 = C3793d.f5690u;
            }
            str5 = str9;
        }
        doPageStopActual(j, 2, j2, str, str2, str3, str4, str5);
    }

    public final void doPageStopActual(long j, int i, long j2, String str, String str2, String str3, String str4, String str5) {
        LinkedList<ApmPageRecord> linkedList;
        ApmPageRecord next;
        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(j));
        if (falcoLoadActionSpanImpl != null && falcoLoadActionSpanImpl.getPageCode() == j) {
            falcoLoadActionSpanImpl.leaveType(str5);
        }
        if (i != 1) {
            removeSubPageRecord(j, i);
        }
        if (!TextUtils.isEmpty(str3) && (linkedList = this.simplePageNameToPageCode.get(Integer.valueOf(str3.hashCode()))) != null) {
            Iterator<ApmPageRecord> it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next != null && next.pageCode == j) {
                    break;
                }
            }
            if (next != null) {
                linkedList.remove(next);
            }
            if (linkedList.isEmpty()) {
                this.simplePageNameToPageCode.remove(Integer.valueOf(str3.hashCode()));
            }
        }
        currentLoadActionLifecycle().onLoadPageStop(falcoLoadActionSpanImpl, j, str, str2, str4, j2, this.ignoredPageNames);
    }

    public final void doPageDestroyed(long j) {
        if (PageCodeUtils.getPageType(j) == 1) {
            ActivityRecord activityRecordCorrespondActivityRecord = this.activityRecords.correspondActivityRecord(j);
            if (activityRecordCorrespondActivityRecord != null) {
                Iterator<Long> it = activityRecordCorrespondActivityRecord.iterator();
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    if (PageCodeUtils.getPageType(jLongValue) == 3) {
                        this.activeLoadActionSpans.remove(Long.valueOf(PageCodeUtils.getStatelessPageCode(jLongValue)));
                    }
                }
            }
            this.activityRecords.remove(activityRecordCorrespondActivityRecord);
        }
        this.activeLoadActionSpans.remove(Long.valueOf(j));
    }

    public final void removeSubPageRecord(long j, int i) {
        ActivityRecord activityRecordLocatedActivityRecord = this.activityRecords.locatedActivityRecord(j);
        if (activityRecordLocatedActivityRecord != null) {
            activityRecordLocatedActivityRecord.removeSubPage(j, i);
            if (activityRecordLocatedActivityRecord.activityCode == -1 && activityRecordLocatedActivityRecord.isEmpty()) {
                this.activityRecords.remove(activityRecordLocatedActivityRecord);
            }
        }
    }

    public final void showVisual(Activity activity, long j, long j2) {
        FalcoLoadActionSpanImpl falcoLoadActionSpanImpl;
        if (!this.visualEnable || (falcoLoadActionSpanImpl = this.activeLoadActionSpans.get(Long.valueOf(j))) == null || !falcoLoadActionSpanImpl.pageCreated() || falcoLoadActionSpanImpl.isStopCalculate()) {
            return;
        }
        FalcoVisualTool.showTips(activity, "tapResponse：" + (j2 - falcoLoadActionSpanImpl.startTime()));
    }

    public FalcoLoadActionSpan getActiveLoadActionSpan() {
        return this.activeLoadActionSpans.get(Long.valueOf(this.latestCreatedPageCode));
    }

    public FalcoTouchActionSpan getTouchActionSpan() {
        return this.touchActionSpan;
    }

    public void getActiveLoadActionSpanAsync(FalcoLoadActionSpan.SpanCallback spanCallback) {
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 9, spanCallback));
    }

    public final void doGetLoadActionSpan(FalcoLoadActionSpan.SpanCallback spanCallback) {
        if (spanCallback != null) {
            spanCallback.onLoadActionSpan(getActiveLoadActionSpan());
        }
    }

    public void getTouchActionSpanAsync(FalcoTouchActionSpan.SpanCallback spanCallback) {
        ThreadPoolExecutorFactory.submitFalcoLoadTask(new LoadRunnable(this, 10, spanCallback));
    }

    public void registerLifecycleCallback(LoadActionLifecycle loadActionLifecycle) {
        this.lifecycleCallback = loadActionLifecycle;
    }

    public final LoadActionLifecycle currentLoadActionLifecycle() {
        LoadActionLifecycle loadActionLifecycle = this.lifecycleCallback;
        return loadActionLifecycle == null ? LoadActionLifecycle.DEFAULT : loadActionLifecycle;
    }

    public final void doGetTouchActionSpan(FalcoTouchActionSpan.SpanCallback spanCallback) {
        if (spanCallback != null) {
            spanCallback.onTouchActionSpan(getTouchActionSpan());
        }
    }

    public final long getTimeOffset() {
        return System.currentTimeMillis() - SystemClock.uptimeMillis();
    }

    public final void updateScreenSize() {
        Context contextRetrieveContext = FalcoGlobal.retrieveContext();
        if (contextRetrieveContext != null) {
            this.screenWidth = TBAutoSizeConfig.getInstance().getScreenWidth(contextRetrieveContext);
            this.screenHeight = TBAutoSizeConfig.getInstance().getScreenHeight(contextRetrieveContext);
        }
    }

    public static class InnerFragmentLifeCycle implements FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback {
        public final FalcoLoadActionMonitor monitor;

        public InnerFragmentLifeCycle(FalcoLoadActionMonitor falcoLoadActionMonitor) {
            this.monitor = falcoLoadActionMonitor;
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentPreAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
            this.monitor.onFragmentPreAttached(fragment, System.currentTimeMillis());
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
            this.monitor.onFragmentCreated(fragment, bundle, System.currentTimeMillis());
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
            this.monitor.onFragmentStarted(fragment, System.currentTimeMillis());
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
            this.monitor.onFragmentResumed(fragment, System.currentTimeMillis());
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
            this.monitor.onFragmentPaused(fragment, System.currentTimeMillis());
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
            this.monitor.onFragmentStopped(fragment, System.currentTimeMillis());
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
            this.monitor.currentLoadActionLifecycle().onFragmentSaveInstanceState(fragment, bundle, PageCodeUtils.genStatelessPageCode(fragment.hashCode(), 2));
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
            this.monitor.onFragmentDestroyed(fragment);
        }
    }

    public static class LoadActionLifecycle {
        public static final LoadActionLifecycle DEFAULT = new LoadActionLifecycle();

        public void onActivityCreated(Activity activity, Bundle bundle, long j, long j2) {
        }

        public void onActivityDestroyed(Activity activity) {
        }

        public void onActivityPaused(Activity activity, long j) {
        }

        public void onActivityResumed(Activity activity, long j) {
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        public void onActivityStarted(Activity activity, long j, long j2) {
        }

        public void onActivityStopped(Activity activity, long j, long j2) {
        }

        public void onFragmentCreated(Fragment fragment, Bundle bundle, long j) {
        }

        public void onFragmentDestroyed(Fragment fragment, long j) {
        }

        public void onFragmentPaused(Fragment fragment, long j) {
        }

        public void onFragmentResumed(Fragment fragment, long j) {
        }

        public void onFragmentSaveInstanceState(Fragment fragment, Bundle bundle, long j) {
        }

        public void onFragmentStarted(Fragment fragment, long j) {
        }

        public void onFragmentStopped(Fragment fragment, long j) {
        }

        public void onLoadPageStart(FalcoTouchActionSpanImpl falcoTouchActionSpanImpl, FalcoLoadActionSpanImpl falcoLoadActionSpanImpl, long j) {
            if (falcoTouchActionSpanImpl != null) {
                falcoTouchActionSpanImpl.finish();
            }
        }

        public void onLoadPageStop(FalcoLoadActionSpanImpl falcoLoadActionSpanImpl, long j, String str, String str2, String str3, long j2, Set<String> set) {
            if (falcoLoadActionSpanImpl != null) {
                falcoLoadActionSpanImpl.finish(j2);
            }
        }
    }

    public static final class PageCodeUtils {
        public static long genStatelessPageCode(int i, int i2) {
            return ((long) i) | (((long) i2) << 32);
        }

        public static int getPageState(long j) {
            return (int) ((j & 240518168576L) >>> 35);
        }

        public static int getPageType(long j) {
            return (int) ((j & 30064771072L) >>> 32);
        }

        public static long getStatelessPageCode(long j) {
            return j & (-240518168577L);
        }

        public static long changePageState(long j, int i) {
            return getStatelessPageCode(j) | (((long) i) << 35);
        }
    }

    public static final class ActivityRecord extends LinkedList<Long> {
        final long activityCode;
        long currentCustomPageCode = -1;

        public ActivityRecord(long j) {
            this.activityCode = j;
        }

        public void removeSubPage(long j, int i) {
            remove(Long.valueOf(j));
            if (i == 3) {
                addLast(Long.valueOf(PageCodeUtils.changePageState(j, 1)));
            }
        }
    }

    public static final class TaskStack extends LinkedList<ActivityRecord> {
        private TaskStack() {
        }

        public ActivityRecord correspondActivityRecord(long j) {
            for (ActivityRecord activityRecord : this) {
                if (activityRecord.activityCode == j) {
                    return activityRecord;
                }
            }
            return null;
        }

        public ActivityRecord locatedActivityRecord(long j) {
            for (ActivityRecord activityRecord : this) {
                Iterator<Long> it = activityRecord.iterator();
                while (it.hasNext()) {
                    if (it.next().longValue() == j) {
                        return activityRecord;
                    }
                }
            }
            return null;
        }
    }

    public static final class ApmPageRecord {
        public boolean hasInteractive;
        public boolean hasVisible;
        public long pageCode;

        public ApmPageRecord() {
        }
    }
}
