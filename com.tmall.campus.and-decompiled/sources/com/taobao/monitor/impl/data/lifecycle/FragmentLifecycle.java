package com.taobao.monitor.impl.data.lifecycle;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.taobao.android.nav.Nav;
import com.taobao.application.common.impl.AppPreferencesImpl;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.data.fps.FrameRateCollectorManager;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.processor.custom.PageBuilder;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.FragmentLifecycleDispatcher;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.util.PageUtils;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.procedure.IPage;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentLifecycle extends FragmentManager.FragmentLifecycleCallbacks {
    public static final Map<WeakReference<Fragment>, Long> PRE_ATTACH_TIME_MAP = new ConcurrentHashMap();
    public final Activity activity;
    public final IPage activityPage;
    public final Map<Fragment, IPage> fragmentCustomPageMap = new HashMap();
    public final String groupRelatedId;
    public FragmentLifecycleDispatcher lifeCycleDispatcher;

    public FragmentLifecycle(Activity activity, IPage iPage, String str) {
        this.activity = activity;
        this.groupRelatedId = str;
        this.activityPage = iPage;
        IDispatcher<?> dispatcher = APMContext.getDispatcher("FRAGMENT_LIFECYCLE_DISPATCHER");
        if (dispatcher instanceof FragmentLifecycleDispatcher) {
            this.lifeCycleDispatcher = (FragmentLifecycleDispatcher) dispatcher;
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentPreAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        super.onFragmentPreAttached(fragmentManager, fragment, context);
        String schemaUrl = getSchemaUrl(this.activity, fragment);
        IPage iPageCreate = new PageBuilder().setContext(fragment).setPageWindow(this.activity.getWindow()).setParentPage(this.activityPage).setGroupRelatedId(this.groupRelatedId).create();
        this.fragmentCustomPageMap.put(fragment, iPageCreate);
        ProcedureGlobal.PROCEDURE_MANAGER.putFragmentPage(fragment, iPageCreate);
        Bundle arguments = fragment.getArguments();
        if (arguments != null && arguments.containsKey("CLICK_TIME")) {
            iPageCreate.getPageBeginStandard().onPageClickTime(arguments.getLong("CLICK_TIME"));
        }
        iPageCreate.getPageLifecycleCallback().onPageCreate(PageUtils.getSimpleName(fragment), schemaUrl, getCreateParams(this.activity, fragment));
        logFragmentLifecycle(fragment, "onFragmentPreAttached");
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentPreAttached(fragment, TimeUtils.currentTimeMillis());
        }
        PRE_ATTACH_TIME_MAP.put(new WeakReference<>(fragment), Long.valueOf(TimeUtils.currentTimeMillis()));
        if (isSecondLevelFragment(fragment)) {
            String str = GlobalStats.curJumpPageSchemaUrl;
            AppPreferencesImpl.instance().putString("lastJumpPageSchemaUrl", str);
            GlobalStats.curJumpPageSchemaUrl = getSchemaUrl(this.activity, fragment);
            if (iPageCreate instanceof Page) {
                ((Page) iPageCreate).setLastJumpUrl(str);
            }
        }
    }

    public final Map<String, Object> getCreateParams(Activity activity, Fragment fragment) {
        HashMap map = new HashMap();
        map.put("activityName", PageUtils.getSimpleName(activity));
        map.put("fullPageName", PageUtils.getPageName(fragment));
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            if (arguments.getBoolean("isFragmentModel", false)) {
                map.put("isFragmentModel", Boolean.TRUE);
                map.put("navStartTime", Long.valueOf(TimeUtils.currentTimeToUptime(arguments.getLong(Nav.NAV_TO_URL_START_TIME, -1L))));
                map.put("navStartPageTime", Long.valueOf(TimeUtils.currentTimeToUptime(arguments.getLong("NAV_START_FRAGMENT_TIME", -1L))));
            }
            map.put("constructPageTime", Long.valueOf(arguments.getLong("CONSTRUCT_PAGE_TIME")));
        }
        if (!map.containsKey("navStartTime")) {
            try {
                Intent intent = activity.getIntent();
                if (intent != null) {
                    map.put("navStartTime", Long.valueOf(TimeUtils.currentTimeToUptime(intent.getLongExtra(Nav.NAV_TO_URL_START_TIME, -1L))));
                    map.put("navStartPageTime", Long.valueOf(TimeUtils.currentTimeToUptime(intent.getLongExtra(Nav.NAV_START_ACTIVITY_TIME, -1L))));
                }
            } catch (Exception e) {
                DataLoggerUtils.log("FragmentLifecycle", e);
            }
        }
        return map;
    }

    public final boolean isSecondLevelFragment(Fragment fragment) {
        Bundle arguments = fragment.getArguments();
        return arguments != null && arguments.getBoolean("isFragmentModel", false);
    }

    public final String getSchemaUrl(Activity activity, Fragment fragment) {
        Bundle arguments = fragment.getArguments();
        if (arguments != null && arguments.getBoolean("isFragmentModel", false)) {
            Object obj = arguments.get("originActivityUrl");
            if (obj == null) {
                return null;
            }
            return obj.toString();
        }
        return PageUtils.getSchemaUrl(activity);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        super.onFragmentAttached(fragmentManager, fragment, context);
        logFragmentLifecycle(fragment, "onFragmentAttached");
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.dispatchFragmentAttached(fragment, TimeUtils.currentTimeMillis());
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentPreCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        super.onFragmentPreCreated(fragmentManager, fragment, bundle);
        logFragmentLifecycle(fragment, "onFragmentPreCreated");
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.dispatchFragmentPreCreated(fragment, TimeUtils.currentTimeMillis());
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        super.onFragmentCreated(fragmentManager, fragment, bundle);
        logFragmentLifecycle(fragment, "onFragmentCreated");
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentCreated(fragment, TimeUtils.currentTimeMillis());
        }
        IPage iPage = this.fragmentCustomPageMap.get(fragment);
        if (iPage instanceof Page) {
            iPage.getPageDataSetter().addProperty("recoveryFromSavedInstance", bundle == null ? null : bundle.getString("apmFragmentRecovery"));
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentActivityCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        super.onFragmentActivityCreated(fragmentManager, fragment, bundle);
        logFragmentLifecycle(fragment, "onFragmentActivityCreated");
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.dispatchFragmentActivityCreated(fragment, TimeUtils.currentTimeMillis());
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        super.onFragmentViewCreated(fragmentManager, fragment, view, bundle);
        logFragmentLifecycle(fragment, "onFragmentViewCreated");
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.dispatchFragmentViewCreated(fragment, TimeUtils.currentTimeMillis());
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentStarted(fragmentManager, fragment);
        logFragmentLifecycle(fragment, "onFragmentStarted");
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.dispatchFragmentStarted(fragment, TimeUtils.currentTimeMillis());
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentResumed(fragmentManager, fragment);
        GlobalStats.topFragment = PageUtils.getPageName(fragment);
        IPage iPage = this.fragmentCustomPageMap.get(fragment);
        if (iPage != null) {
            iPage.getPageLifecycleCallback().onPageAppear();
        }
        if (isSecondLevelFragment(fragment)) {
            GlobalStats.curJumpPageSchemaUrl = getSchemaUrl(this.activity, fragment);
            if (iPage instanceof Page) {
                AppPreferencesImpl.instance().putString("lastJumpPageSchemaUrl", ((Page) iPage).getLastJumpUrl());
            }
        }
        logFragmentLifecycle(fragment, "onFragmentResumed");
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentResumed(fragment, TimeUtils.currentTimeMillis());
        }
        FrameRateCollectorManager.getInstance().listenSubPage(iPage);
        AppPreferencesImpl.instance().putString("currFragmentName", PageUtils.getPageName(fragment));
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentPaused(fragmentManager, fragment);
        GlobalStats.topFragment = "";
        IPage iPage = this.fragmentCustomPageMap.get(fragment);
        if (DynamicConstants.useNewStandard) {
            if ((iPage instanceof Page) && (iPage.getPageLifecycleCallback() instanceof CustomPageLifecycle)) {
                iPage.getPageLifecycleCallback().onPageDisappear();
            }
        } else if ((iPage instanceof Page) && (iPage.getPageLifecycleCallback() instanceof CustomPageLifecycle)) {
            ((CustomPageLifecycle) iPage.getPageLifecycleCallback()).onPagePause();
        }
        logFragmentLifecycle(fragment, "onFragmentPaused");
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentPaused(fragment, TimeUtils.currentTimeMillis());
        }
        FrameRateCollectorManager.getInstance().unlistenSubPage(iPage);
        AppPreferencesImpl.instance().remove("currFragmentName");
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentStopped(fragmentManager, fragment);
        if (!DynamicConstants.useNewStandard) {
            IPage iPage = this.fragmentCustomPageMap.get(fragment);
            if (iPage instanceof Page) {
                iPage.getPageLifecycleCallback().onPageDisappear();
            }
        }
        logFragmentLifecycle(fragment, "onFragmentStopped");
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.dispatchFragmentStopped(fragment, TimeUtils.currentTimeMillis());
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        super.onFragmentSaveInstanceState(fragmentManager, fragment, bundle);
        logFragmentLifecycle(fragment, "onFragmentSaveInstanceState");
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentSaveInstanceState(fragment, TimeUtils.currentTimeMillis());
        }
        IPage iPage = this.fragmentCustomPageMap.get(fragment);
        if (iPage instanceof Page) {
            bundle.putString("apmFragmentRecovery", iPage.getPageSession());
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentViewDestroyed(fragmentManager, fragment);
        logFragmentLifecycle(fragment, "onFragmentViewDestroyed");
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.dispatchFragmentViewDestroyed(fragment, TimeUtils.currentTimeMillis());
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentDestroyed(fragmentManager, fragment);
        logFragmentLifecycle(fragment, "onFragmentDestroyed");
        if (DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            return;
        }
        this.lifeCycleDispatcher.dispatchFragmentDestroyed(fragment, TimeUtils.currentTimeMillis());
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentDetached(fragmentManager, fragment);
        logFragmentLifecycle(fragment, "onFragmentDetached");
        IPage iPage = this.fragmentCustomPageMap.get(fragment);
        if (iPage != null) {
            iPage.getPageLifecycleCallback().onPageDestroy();
            ProcedureGlobal.PROCEDURE_MANAGER.removeProcedure(iPage);
            this.fragmentCustomPageMap.remove(fragment);
        }
        if (!DispatcherManager.isEmpty(this.lifeCycleDispatcher)) {
            this.lifeCycleDispatcher.dispatchFragmentDetached(fragment, TimeUtils.currentTimeMillis());
        }
        Iterator<Map.Entry<WeakReference<Fragment>, Long>> it = PRE_ATTACH_TIME_MAP.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<WeakReference<Fragment>, Long> next = it.next();
            if (next.getKey() == null || next.getKey().get() == null || next.getKey().get() == fragment) {
                it.remove();
            }
        }
    }

    public static long findPreAttachedTime(Fragment fragment) {
        Fragment fragment2;
        for (Map.Entry<WeakReference<Fragment>, Long> entry : PRE_ATTACH_TIME_MAP.entrySet()) {
            if (entry.getKey() != null && (fragment2 = entry.getKey().get()) != null && fragment2 == fragment) {
                return entry.getValue().longValue();
            }
        }
        return -1L;
    }

    public final void logFragmentLifecycle(@NonNull Fragment fragment, @NonNull String str) {
        IPage iPage = this.fragmentCustomPageMap.get(fragment);
        if (iPage == null) {
            DataLoggerUtils.logEvent("PageLifeCycle", "nonFragmentPageSession", PageUtils.getPageName(fragment), str);
        } else {
            DataLoggerUtils.logEvent("PageLifeCycle", iPage.getPageSession(), PageUtils.getPageName(fragment), str);
        }
    }
}
