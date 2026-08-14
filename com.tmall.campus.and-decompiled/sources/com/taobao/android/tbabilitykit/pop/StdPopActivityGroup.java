package com.taobao.android.tbabilitykit.pop;

import android.app.Activity;
import android.app.ActivityGroup;
import android.app.ActivityManager;
import android.app.Application;
import android.app.LocalActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.alibaba.ability.MegaUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTPageStatus;
import com.taobao.android.abilitykit.ability.pop.IInsidePopLifeCycleListener;
import com.taobao.android.abilitykit.ability.pop.model.AKNativeParams;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.ability.pop.presenter.AKBasePopPresenter;
import com.taobao.android.abilitykit.ability.pop.presenter.IAKPopPresenter;
import com.taobao.android.abilitykit.ability.pop.render.AKPopContainer;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.abilitykit.utils.OrangeUtil;
import com.taobao.android.abilitykit.utils.Utils;
import com.taobao.android.autosize.TBAutoSizeConfig;
import com.taobao.android.autosize.TBDeviceUtils;
import com.taobao.android.autosize.stack.PopActivityStackManager;
import com.taobao.android.tbabilitykit.C20185R;
import com.taobao.tao.log.TLog;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StdPopActivityGroup.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class StdPopActivityGroup extends ActivityGroup implements IInsidePopLifeCycleListener {

    @NotNull
    public static final String KEY_ORIENTATION = "Mega_Orientation";
    private boolean hasDismissed;
    private boolean isFinishFromChild;
    private boolean isModifyDisplayInfo;
    private boolean isSubActTransparent;
    private Application.ActivityLifecycleCallbacks lifecycleCallbacks;
    private ScreenChangeListener listener;

    @Nullable
    private StdPopRunnable mRunnable;
    private boolean requestOrientationOnO;

    @Nullable
    private ContentObserver rotationObserver;
    private Application.ActivityLifecycleCallbacks tempLifeCycleCb;
    private boolean translucent;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final LinkedList<StdPopActivityGroup> sActivityStack = new LinkedList<>();

    public StdPopActivityGroup() {
        super(true);
    }

    @Nullable
    public final StdPopRunnable getMRunnable() {
        return this.mRunnable;
    }

    public final void setMRunnable(@Nullable StdPopRunnable stdPopRunnable) {
        this.mRunnable = stdPopRunnable;
    }

    @Nullable
    public final ContentObserver getRotationObserver() {
        return this.rotationObserver;
    }

    public final void setRotationObserver(@Nullable ContentObserver contentObserver) {
        this.rotationObserver = contentObserver;
    }

    /* JADX INFO: compiled from: StdPopActivityGroup.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean dealLaunchMode(@Nullable ActivityInfo activityInfo, @NotNull Intent intent, @Nullable Intent intent2, @Nullable Context context) {
            Intent intent3;
            Uri data;
            Intent intent4;
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (activityInfo != null && Utils.isLargeScreen(context)) {
                int i = activityInfo.launchMode;
                String string = null;
                data = null;
                Uri data2 = null;
                string = null;
                string = null;
                if (i == 1) {
                    TLog.loge(AKConst.STD_POP_TAG, " single top " + activityInfo.name);
                    if (!StdPopActivityGroup.sActivityStack.isEmpty()) {
                        StdPopActivityGroup it = (StdPopActivityGroup) StdPopActivityGroup.sActivityStack.getFirst();
                        Intrinsics.checkNotNullExpressionValue(it, "it");
                        if (Intrinsics.areEqual(it.getCurrentActivity().getClass().getName(), activityInfo.name)) {
                            TLog.loge(AKConst.STD_POP_TAG, "found single top " + activityInfo.name);
                            if (intent2 != null) {
                                Activity currentActivity = it.getCurrentActivity();
                                Intrinsics.checkNotNullExpressionValue(currentActivity, "it.currentActivity");
                                currentActivity.setIntent(intent2);
                            }
                            intent.addFlags(536870912);
                            Activity currentActivity2 = it.getCurrentActivity();
                            if (currentActivity2 != null && (intent4 = currentActivity2.getIntent()) != null) {
                                data2 = intent4.getData();
                            }
                            AppMonitor.Counter.commit("AbilityKit", "StdPopSingleTop", String.valueOf(data2), 1.0d);
                            return true;
                        }
                    }
                } else if (i == 2) {
                    TLog.loge(AKConst.STD_POP_TAG, " single task act " + activityInfo.name);
                    Iterator it2 = StdPopActivityGroup.sActivityStack.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "sActivityStack.iterator()");
                    while (it2.hasNext()) {
                        StdPopActivityGroup stdPopActivityGroup = (StdPopActivityGroup) it2.next();
                        if (Intrinsics.areEqual(stdPopActivityGroup.getCurrentActivity().getClass().getName(), activityInfo.name)) {
                            Activity currentActivity3 = stdPopActivityGroup.getCurrentActivity();
                            if (currentActivity3 != null && (intent3 = currentActivity3.getIntent()) != null && (data = intent3.getData()) != null) {
                                string = data.toString();
                            }
                            AppMonitor.Counter.commit("AbilityKit", "StdPopSingleTask", string, 1.0d);
                            TLog.loge(AKConst.STD_POP_TAG, " found act = " + StdPopActivityGroup.class.getName());
                            Intent intent5 = new Intent();
                            intent5.putExtra("fakeNewIntent", true);
                            if (!PopActivityStackManager.getInstance().singleTask(stdPopActivityGroup, intent5)) {
                                return false;
                            }
                            intent.addFlags(536870912);
                            if (intent2 != null) {
                                Activity currentActivity4 = stdPopActivityGroup.getCurrentActivity();
                                Intrinsics.checkNotNullExpressionValue(currentActivity4, "activity.currentActivity");
                                currentActivity4.setIntent(intent2);
                            }
                            return true;
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(intent.addFlags(268435456), "intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)");
                } else if (i == 3) {
                    intent.addFlags(268435456);
                    intent.addFlags(AMapEngineUtils.HALF_MAX_P20_WIDTH);
                    AppMonitor.Counter.commit("AbilityKit", "StdPopSingleInstance", activityInfo.name, 1.0d);
                }
            }
            return false;
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(@Nullable Context context) {
        this.mRunnable = ActivityCtnUtils.getRunnable();
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public void onStart() {
        StdPopRunnable stdPopRunnable;
        AKPopParams popParams;
        AKPopConfig aKPopConfig;
        super.onStart();
        if (!TBDeviceUtils.isTablet(this) || (stdPopRunnable = this.mRunnable) == null || (popParams = stdPopRunnable.getPopParams()) == null || (aKPopConfig = popParams.popConfig) == null || !aKPopConfig.getAutoRotate() || !OrangeUtil.enablePadAutoOrientation()) {
            return;
        }
        int intExtra = getIntent().getIntExtra(KEY_ORIENTATION, -1);
        Log.i(AKConst.STD_POP_TAG, "orientation = " + intExtra);
        if (intExtra == -1 || intExtra == 4) {
            return;
        }
        if (isAutoRotateOn()) {
            Log.i(AKConst.STD_POP_TAG, "打开系统自动旋转");
            setRequestedOrientation(10);
        } else {
            Log.i(AKConst.STD_POP_TAG, "关闭系统自动旋转");
            setRequestedOrientation(3);
        }
        Handler handler = new Handler(Looper.getMainLooper());
        C201921 c201921 = new C201921(handler, intExtra, handler);
        this.rotationObserver = c201921;
        getContentResolver().registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), false, c201921);
    }

    /* JADX INFO: renamed from: com.taobao.android.tbabilitykit.pop.StdPopActivityGroup$onStart$1 */
    /* JADX INFO: compiled from: StdPopActivityGroup.kt */
    public static final class C201921 extends ContentObserver {
        final /* synthetic */ Handler $handler;
        final /* synthetic */ int $orientation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C201921(Handler handler, int i, Handler handler2) {
            super(handler2);
            this.$handler = handler;
            this.$orientation = i;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            boolean z2 = Settings.System.getInt(StdPopActivityGroup.this.getContentResolver(), "accelerometer_rotation", 0) == 1;
            if (z2) {
                this.$handler.postDelayed(new Runnable() { // from class: com.taobao.android.tbabilitykit.pop.StdPopActivityGroup$onStart$1$onChange$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        StdPopActivityGroup.this.setRequestedOrientation(10);
                    }
                }, 10L);
            } else {
                StdPopActivityGroup.this.setRequestedOrientation(this.$orientation);
            }
            AppMonitor.Counter.commit("AbilityKit", "systemRotationChanged", "{\n    \"selfChange\":" + z + ",\n    \"autoRotate\":" + z2 + " \n" + C3781i.f5608d, 1.0d);
        }
    }

    public final boolean isAutoRotateOn() {
        return Settings.System.getInt(getContentResolver(), "accelerometer_rotation", 0) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0150  */
    @Override // android.app.ActivityGroup, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(@Nullable final Bundle bundle) {
        AKPopParams popParams;
        AKPopConfig aKPopConfig;
        Window window;
        StdPopRunnable stdPopRunnable;
        AKPopParams popParams2;
        AKPopConfig aKPopConfig2;
        AKPopParams popParams3;
        AKPopConfig aKPopConfig3;
        sActivityStack.addFirst(this);
        this.translucent = OrangeUtil.translucentFullScreenPadDrawer();
        StdPopRunnable stdPopRunnable2 = this.mRunnable;
        String drawerMode = null;
        AKPopParams popParams4 = stdPopRunnable2 != null ? stdPopRunnable2.getPopParams() : null;
        if (!(popParams4 instanceof AKNativeParams)) {
            popParams4 = null;
        }
        AKNativeParams aKNativeParams = (AKNativeParams) popParams4;
        this.isSubActTransparent = Utils.isActTransparent(aKNativeParams != null ? aKNativeParams.getActivityInfo() : null, this);
        UTAnalytics uTAnalytics = UTAnalytics.getInstance();
        Intrinsics.checkNotNullExpressionValue(uTAnalytics, "UTAnalytics.getInstance()");
        uTAnalytics.getDefaultTracker().skipPage(this);
        this.requestOrientationOnO = OrangeUtil.requestOrientationOnO();
        this.isModifyDisplayInfo = OrangeUtil.modifySubActDisplayInfo();
        StdPopRunnable stdPopRunnable3 = this.mRunnable;
        if (stdPopRunnable3 == null) {
            super.onCreate(bundle);
            finish();
            return;
        }
        TLog.loge(AKConst.STD_POP_TAG, "stdGroup onCreate");
        if (OrangeUtil.stdGroupEnableBindService()) {
            this.lifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.taobao.android.tbabilitykit.pop.StdPopActivityGroup.onCreate.1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(@NotNull Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPostCreated(@NotNull Activity activity, @Nullable Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPreCreated(@NotNull Activity activity, @Nullable Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(@NotNull Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(@NotNull Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(@NotNull Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle2) {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Log.e(AKConst.STD_POP_TAG, "onActivityCreated act " + activity.getClass().getName() + " is child " + activity.isChild());
                    if (Utils.isLargeScreen(StdPopActivityGroup.this) && !activity.isChild() && (activityLifecycleCallbacks = StdPopActivityGroup.this.tempLifeCycleCb) != null) {
                        try {
                            activityLifecycleCallbacks.onActivityCreated(activity, bundle2);
                        } catch (Throwable th) {
                            TLog.loge(AKConst.STD_POP_TAG, "splitContainer onActivityDestroyed error = " + th);
                        }
                    }
                    if (Intrinsics.areEqual(activity.getParent(), StdPopActivityGroup.this)) {
                        StdPopActivityGroup stdPopActivityGroup = StdPopActivityGroup.this;
                        CustomContext customContext = new CustomContext(activity.getBaseContext());
                        customContext.setParentBase(StdPopActivityGroup.this.getBaseContext());
                        Unit unit = Unit.INSTANCE;
                        stdPopActivityGroup.changeActBase(activity, customContext);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(@NotNull Activity activity) {
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    try {
                        if (!Utils.isLargeScreen(StdPopActivityGroup.this) || activity.isChild() || (activityLifecycleCallbacks = StdPopActivityGroup.this.tempLifeCycleCb) == null) {
                            return;
                        }
                        activityLifecycleCallbacks.onActivityCreated(activity, bundle);
                    } catch (Throwable th) {
                        TLog.loge(AKConst.STD_POP_TAG, "splitContainer onActivityDestroyed error = " + th);
                    }
                }
            };
            removeSplitContainer();
            getApplication().registerActivityLifecycleCallbacks(this.lifecycleCallbacks);
        }
        int i = Build.VERSION.SDK_INT;
        if (i == 26) {
            setTheme(C20185R.style.Theme_Ability_NotTranslucent_NoTitleBar);
        }
        if (stdPopRunnable3.getPopParams().popConfig.getUseH5UTFlag()) {
            UTAnalytics uTAnalytics2 = UTAnalytics.getInstance();
            Intrinsics.checkNotNullExpressionValue(uTAnalytics2, "UTAnalytics.getInstance()");
            uTAnalytics2.getDefaultTracker().updatePageStatus(this, UTPageStatus.UT_H5_IN_WebView);
        }
        if (stdPopRunnable3.getPopParams().popConfig.getDroidFullScreen()) {
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().addFlags(TTAdConstant.KEY_CLICK_AREA);
            Window window2 = getWindow();
            Intrinsics.checkNotNullExpressionValue(window2, "window");
            window2.setStatusBarColor(0);
        }
        super.onCreate(bundle);
        stdPopRunnable3.run(this);
        StdPopRunnable stdPopRunnable4 = this.mRunnable;
        AKPopParams popParams5 = stdPopRunnable4 != null ? stdPopRunnable4.getPopParams() : null;
        if (!(popParams5 instanceof AKNativeParams)) {
            popParams5 = null;
        }
        AKNativeParams aKNativeParams2 = (AKNativeParams) popParams5;
        boolean z = aKNativeParams2 != null && aKNativeParams2.getEnablePadActTransition();
        if (z) {
            StdPopRunnable stdPopRunnable5 = this.mRunnable;
            if (Intrinsics.areEqual(AKPopParams.DEFAULT_LANDSCAPE_DRAWER, (stdPopRunnable5 == null || (popParams3 = stdPopRunnable5.getPopParams()) == null || (aKPopConfig3 = popParams3.popConfig) == null) ? null : aKPopConfig3.getDrawerMode()) && (stdPopRunnable = this.mRunnable) != null && (popParams2 = stdPopRunnable.getPopParams()) != null && (aKPopConfig2 = popParams2.popConfig) != null && aKPopConfig2.getDrawerNotModal()) {
                overridePendingTransition(C20185R.anim.mega_slide_in_right, 0);
            }
        } else if (z && OrangeUtil.enableEnterAnim()) {
            StdPopRunnable stdPopRunnable6 = this.mRunnable;
            if (stdPopRunnable6 != null && (popParams = stdPopRunnable6.getPopParams()) != null && (aKPopConfig = popParams.popConfig) != null) {
                drawerMode = aKPopConfig.getDrawerMode();
            }
            if (Intrinsics.areEqual(AKPopParams.PAD_FULL_SCREEN_DRAWER, drawerMode)) {
                if (i >= 30) {
                    overridePendingTransition(C20185R.anim.mega_slide_in_right, C20185R.anim.mega_slide_out_left);
                } else {
                    overridePendingTransition(C20185R.anim.mega_slide_in_right, 0);
                }
            }
        } else {
            overridePendingTransition(0, 0);
        }
        if (stdPopRunnable3.getPopParams().popConfig.getDroidFullScreen()) {
            LocalActivityManager localActivityManager = getLocalActivityManager();
            Intrinsics.checkNotNullExpressionValue(localActivityManager, "localActivityManager");
            Activity currentActivity = localActivityManager.getCurrentActivity();
            if (currentActivity != null && (window = currentActivity.getWindow()) != null) {
                window.setStatusBarColor(0);
            }
        }
        if (stdPopRunnable3.getPopParams().popConfig.getAutoRotate()) {
            ScreenChangeListener screenChangeListener = new ScreenChangeListener(stdPopRunnable3.getPopParams(), this, stdPopRunnable3.getPopPresenter());
            this.listener = screenChangeListener;
            TBAutoSizeConfig.getInstance().registerHighPriorityScreenChangedListener(screenChangeListener);
        }
        setupSubActivity();
    }

    public final void setupSubActivity() {
        Window window;
        Activity currentActivity;
        Resources resources;
        DisplayMetrics displayMetrics;
        Window window2;
        LocalActivityManager localActivityManager;
        Activity currentActivity2;
        Resources resources2;
        DisplayMetrics displayMetrics2;
        Window window3;
        WindowManager.LayoutParams attributes;
        Window window4;
        StdPopRunnable stdPopRunnable = this.mRunnable;
        if (stdPopRunnable != null) {
            AKPopParams popParams = stdPopRunnable.getPopParams();
            WindowManager.LayoutParams attributes2 = null;
            if (!(popParams instanceof AKNativeParams)) {
                popParams = null;
            }
            AKNativeParams aKNativeParams = (AKNativeParams) popParams;
            if (aKNativeParams != null && aKNativeParams.getRecoverWindow()) {
                LocalActivityManager localActivityManager2 = getLocalActivityManager();
                Intrinsics.checkNotNullExpressionValue(localActivityManager2, "localActivityManager");
                Activity currentActivity3 = localActivityManager2.getCurrentActivity();
                if (currentActivity3 != null && (window4 = currentActivity3.getWindow()) != null) {
                    int statusBarColor = window4.getStatusBarColor();
                    Window window5 = getWindow();
                    Intrinsics.checkNotNullExpressionValue(window5, "window");
                    window5.setStatusBarColor(statusBarColor);
                }
                LocalActivityManager localActivityManager3 = getLocalActivityManager();
                Intrinsics.checkNotNullExpressionValue(localActivityManager3, "localActivityManager");
                Activity currentActivity4 = localActivityManager3.getCurrentActivity();
                if (currentActivity4 != null && (window3 = currentActivity4.getWindow()) != null && (attributes = window3.getAttributes()) != null) {
                    int i = attributes.flags;
                    Window window6 = getWindow();
                    Intrinsics.checkNotNullExpressionValue(window6, "window");
                    window6.getAttributes().flags = i;
                    getWindow().clearFlags(2);
                    getWindow().clearFlags(4);
                }
            }
            if (Intrinsics.areEqual(AKPopParams.DEFAULT_LANDSCAPE_DRAWER, stdPopRunnable.getPopParams().popConfig.getDrawerMode()) && stdPopRunnable.getPopParams().popConfig.getDrawerNotModal()) {
                int screenWidth = TBAutoSizeConfig.getInstance().getScreenWidth(this);
                getWindow().addFlags(32);
                Window window7 = getWindow();
                Intrinsics.checkNotNullExpressionValue(window7, "window");
                WindowManager.LayoutParams attributes3 = window7.getAttributes();
                attributes3.height = -1;
                attributes3.width = screenWidth / 2;
                if (this.isModifyDisplayInfo && (localActivityManager = getLocalActivityManager()) != null && (currentActivity2 = localActivityManager.getCurrentActivity()) != null && (resources2 = currentActivity2.getResources()) != null && (displayMetrics2 = resources2.getDisplayMetrics()) != null) {
                    displayMetrics2.widthPixels = attributes3.width;
                }
                Window window8 = getWindow();
                Intrinsics.checkNotNullExpressionValue(window8, "window");
                window8.setAttributes(attributes3);
                getWindow().setGravity(8388629);
            }
            if (Intrinsics.areEqual(AKPopParams.DEFAULT_LANDSCAPE_DRAWER, stdPopRunnable.getPopParams().popConfig.getDrawerMode())) {
                int screenWidth2 = TBAutoSizeConfig.getInstance().getScreenWidth(this);
                LocalActivityManager localActivityManager4 = getLocalActivityManager();
                Intrinsics.checkNotNullExpressionValue(localActivityManager4, "localActivityManager");
                Activity currentActivity5 = localActivityManager4.getCurrentActivity();
                if (currentActivity5 != null && (window2 = currentActivity5.getWindow()) != null) {
                    attributes2 = window2.getAttributes();
                }
                if (attributes2 != null) {
                    attributes2.width = screenWidth2 / 2;
                }
                if (this.isModifyDisplayInfo && attributes2 != null) {
                    int i2 = attributes2.width;
                    LocalActivityManager localActivityManager5 = getLocalActivityManager();
                    if (localActivityManager5 != null && (currentActivity = localActivityManager5.getCurrentActivity()) != null && (resources = currentActivity.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                        displayMetrics.widthPixels = i2;
                    }
                }
                if (attributes2 != null) {
                    attributes2.height = TBAutoSizeConfig.getInstance().getScreenHeight(this);
                }
                LocalActivityManager localActivityManager6 = getLocalActivityManager();
                Intrinsics.checkNotNullExpressionValue(localActivityManager6, "localActivityManager");
                Activity currentActivity6 = localActivityManager6.getCurrentActivity();
                if (currentActivity6 == null || (window = currentActivity6.getWindow()) == null) {
                    return;
                }
                window.setAttributes(attributes2);
            }
        }
    }

    @Override // android.app.ActivityGroup, android.app.Activity
    public void onResume() {
        Window window;
        AKPopParams popParams;
        AKPopConfig aKPopConfig;
        View decorView;
        View decorView2;
        Activity currentActivity;
        Window window2;
        View decorView3;
        Activity currentActivity2;
        Window window3;
        View decorView4;
        Activity currentActivity3;
        Window window4;
        Activity currentActivity4;
        Activity currentActivity5;
        Activity currentActivity6;
        Intent intent;
        AKPopParams popParams2;
        AKPopConfig aKPopConfig2;
        AKPopParams popParams3;
        AKPopConfig aKPopConfig3;
        super.onResume();
        if (Utils.isLargeScreen(this) && (isRootInActivities() || isRootActivity())) {
            try {
                StdPopRunnable stdPopRunnable = this.mRunnable;
                if (stdPopRunnable != null && (popParams2 = stdPopRunnable.getPopParams()) != null && (aKPopConfig2 = popParams2.popConfig) != null && aKPopConfig2.getDrawerNotModal()) {
                    StdPopRunnable stdPopRunnable2 = this.mRunnable;
                    if (Intrinsics.areEqual(AKPopParams.DEFAULT_LANDSCAPE_DRAWER, (stdPopRunnable2 == null || (popParams3 = stdPopRunnable2.getPopParams()) == null || (aKPopConfig3 = popParams3.popConfig) == null) ? null : aKPopConfig3.getDrawerMode())) {
                        getWindow().addFlags(2);
                    }
                }
                Point screenSize = Utils.getScreenSize(this);
                Window window5 = getWindow();
                Intrinsics.checkNotNullExpressionValue(window5, "window");
                window5.getDecorView().findViewWithTag(AKPopContainer.CONTAINER_TAG).setBackgroundDrawable(new BitmapDrawable(Utils.decodeSampledBitmapFromResource(getResources(), C20185R.drawable.mega_drawer_bg, screenSize.x, screenSize.y)));
                StringBuilder sb = new StringBuilder();
                sb.append("uri = ");
                LocalActivityManager localActivityManager = getLocalActivityManager();
                sb.append((localActivityManager == null || (currentActivity6 = localActivityManager.getCurrentActivity()) == null || (intent = currentActivity6.getIntent()) == null) ? null : intent.getData());
                AppMonitor.Counter.commit("AbilityKit", "STD_POP_IN_ROOT", sb.toString(), 1.0d);
            } catch (Throwable unused) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("isRootActivity = ");
                LocalActivityManager localActivityManager2 = getLocalActivityManager();
                sb2.append((localActivityManager2 == null || (currentActivity4 = localActivityManager2.getCurrentActivity()) == null) ? null : currentActivity4.getClass().getName());
                TLog.loge(AKConst.STD_POP_TAG, sb2.toString());
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("isRootActivity = ");
            LocalActivityManager localActivityManager3 = getLocalActivityManager();
            sb3.append((localActivityManager3 == null || (currentActivity5 = localActivityManager3.getCurrentActivity()) == null) ? null : currentActivity5.getClass().getName());
            TLog.loge(AKConst.STD_POP_TAG, sb3.toString());
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("stdPopGroup onResume localAmsDecorView = ");
        LocalActivityManager localActivityManager4 = getLocalActivityManager();
        sb4.append((localActivityManager4 == null || (currentActivity3 = localActivityManager4.getCurrentActivity()) == null || (window4 = currentActivity3.getWindow()) == null) ? null : window4.getDecorView());
        sb4.append(" width = ");
        LocalActivityManager localActivityManager5 = getLocalActivityManager();
        sb4.append((localActivityManager5 == null || (currentActivity2 = localActivityManager5.getCurrentActivity()) == null || (window3 = currentActivity2.getWindow()) == null || (decorView4 = window3.getDecorView()) == null) ? null : Integer.valueOf(decorView4.getWidth()));
        sb4.append(" height = ");
        LocalActivityManager localActivityManager6 = getLocalActivityManager();
        sb4.append((localActivityManager6 == null || (currentActivity = localActivityManager6.getCurrentActivity()) == null || (window2 = currentActivity.getWindow()) == null || (decorView3 = window2.getDecorView()) == null) ? null : Integer.valueOf(decorView3.getHeight()));
        sb4.append(' ');
        sb4.append(" currentDecorView = ");
        Window window6 = getWindow();
        sb4.append(window6 != null ? window6.getDecorView() : null);
        sb4.append(" width = ");
        Window window7 = getWindow();
        sb4.append((window7 == null || (decorView2 = window7.getDecorView()) == null) ? null : Integer.valueOf(decorView2.getWidth()));
        sb4.append(" height = ");
        Window window8 = getWindow();
        sb4.append((window8 == null || (decorView = window8.getDecorView()) == null) ? null : Integer.valueOf(decorView.getHeight()));
        TLog.loge(AKConst.STD_POP_TAG, sb4.toString());
        if (this.translucent && !this.isSubActTransparent) {
            StdPopRunnable stdPopRunnable3 = this.mRunnable;
            if (Intrinsics.areEqual(AKPopParams.PAD_FULL_SCREEN_DRAWER, (stdPopRunnable3 == null || (popParams = stdPopRunnable3.getPopParams()) == null || (aKPopConfig = popParams.popConfig) == null) ? null : aKPopConfig.getDrawerMode()) && Utils.setTranslucent(this, false) && (window = getWindow()) != null) {
                StdPopRunnable stdPopRunnable4 = this.mRunnable;
                AKPopParams popParams4 = stdPopRunnable4 != null ? stdPopRunnable4.getPopParams() : null;
                if (popParams4 != null) {
                    window.setBackgroundDrawable(new ColorDrawable(Utils.getActivityBgGround(((AKNativeParams) popParams4).getActivityInfo(), this)));
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.taobao.android.abilitykit.ability.pop.model.AKNativeParams");
                }
            }
        }
        if (Build.VERSION.SDK_INT != 26 || this.requestOrientationOnO) {
            return;
        }
        Utils.convertActivityToTranslucentAfterL(this);
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT != 26 || this.requestOrientationOnO) {
            super.setRequestedOrientation(i);
        }
    }

    @Override // android.app.ActivityGroup, android.app.Activity
    public void onPause() {
        recoverSplitContainer();
        super.onPause();
    }

    private final void removeSplitContainer() {
        if (OrangeUtil.handleSplitWindow(this)) {
            try {
                Field field = Application.class.getDeclaredField("mActivityLifecycleCallbacks");
                Intrinsics.checkNotNullExpressionValue(field, "field");
                boolean zIsAccessible = field.isAccessible();
                field.setAccessible(true);
                Object obj = field.get(getApplication());
                if (!(obj instanceof ArrayList)) {
                    obj = null;
                }
                ArrayList arrayList = (ArrayList) obj;
                field.setAccessible(zIsAccessible);
                Iterator it = arrayList != null ? arrayList.iterator() : null;
                while (it != null && it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = (Application.ActivityLifecycleCallbacks) next;
                    String name = activityLifecycleCallbacks.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "callBack.javaClass.name");
                    if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "androidx.window.extensions.embedding.SplitController$LifecycleCallbacks", false, 2, (Object) null)) {
                        TLog.loge(AKConst.STD_POP_TAG, "found SplitContainer " + activityLifecycleCallbacks);
                        this.tempLifeCycleCb = activityLifecycleCallbacks;
                    }
                }
                if (this.tempLifeCycleCb == null || arrayList == null) {
                    return;
                }
                synchronized (arrayList) {
                    TLog.loge(AKConst.STD_POP_TAG, "remove SplitContainer " + TypeIntrinsics.asMutableCollection(arrayList).remove(this.tempLifeCycleCb));
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                TLog.loge(AKConst.STD_POP_TAG, "tempLifeCycleCb throwble = " + th);
            }
        }
    }

    private final void recoverSplitContainer() {
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
        if (OrangeUtil.handleSplitWindow(this) && (activityLifecycleCallbacks = this.tempLifeCycleCb) != null) {
            try {
                Field field = Application.class.getDeclaredField("mActivityLifecycleCallbacks");
                Intrinsics.checkNotNullExpressionValue(field, "field");
                boolean zIsAccessible = field.isAccessible();
                field.setAccessible(true);
                Object obj = field.get(getApplication());
                if (!(obj instanceof ArrayList)) {
                    obj = null;
                }
                ArrayList arrayList = (ArrayList) obj;
                field.setAccessible(zIsAccessible);
                if (arrayList != null) {
                    synchronized (activityLifecycleCallbacks) {
                        TLog.loge(AKConst.STD_POP_TAG, "add SplitContainer " + arrayList.add(activityLifecycleCallbacks));
                        this.tempLifeCycleCb = null;
                        Unit unit = Unit.INSTANCE;
                    }
                }
            } catch (Throwable th) {
                TLog.loge(AKConst.STD_POP_TAG, "tempLifeCycleCb throwble = " + th);
            }
            TLog.loge(AKConst.STD_POP_TAG, "registerActivityLifecycleCallbacks ");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void finish() {
        AKPopParams popParams;
        AKPopConfig aKPopConfig;
        Activity currentActivity;
        if (!this.isFinishFromChild) {
            LocalActivityManager localActivityManager = getLocalActivityManager();
            if ((localActivityManager != null ? localActivityManager.getCurrentActivity() : null) != null) {
                this.isFinishFromChild = true;
                LocalActivityManager localActivityManager2 = getLocalActivityManager();
                if (localActivityManager2 == null || (currentActivity = localActivityManager2.getCurrentActivity()) == null) {
                    return;
                }
                currentActivity.finish();
                return;
            }
        }
        super.finish();
        if (Build.VERSION.SDK_INT < 30 || !OrangeUtil.translucentFullScreenPadDrawer()) {
            overridePendingTransition(0, 0);
        } else {
            StdPopRunnable stdPopRunnable = this.mRunnable;
            if (Intrinsics.areEqual(AKPopParams.PAD_FULL_SCREEN_DRAWER, (stdPopRunnable == null || (popParams = stdPopRunnable.getPopParams()) == null || (aKPopConfig = popParams.popConfig) == null) ? null : aKPopConfig.getDrawerMode())) {
                overridePendingTransition(C20185R.anim.mega_slide_in_left, C20185R.anim.mega_slide_out_right);
            }
        }
        if (OrangeUtil.nativePopDismissWhenFinish()) {
            MegaUtils.runOnMain$default(new Runnable() { // from class: com.taobao.android.tbabilitykit.pop.StdPopActivityGroup.finish.1
                @Override // java.lang.Runnable
                public final void run() {
                    IAKPopPresenter<?, ?> popPresenter;
                    StdPopRunnable mRunnable = StdPopActivityGroup.this.getMRunnable();
                    if (mRunnable != null && (popPresenter = mRunnable.getPopPresenter()) != null) {
                        popPresenter.dismiss(null, false);
                    }
                    StdPopActivityGroup.this.hasDismissed = true;
                }
            }, 0L, 2, null);
        }
    }

    @Override // android.app.ActivityGroup, android.app.Activity
    public void onDestroy() {
        StdPopRunnable stdPopRunnable;
        IAKPopPresenter<?, ?> popPresenter;
        try {
            sActivityStack.remove(this);
        } catch (NoSuchElementException unused) {
        }
        if (!this.hasDismissed && (stdPopRunnable = this.mRunnable) != null && (popPresenter = stdPopRunnable.getPopPresenter()) != null) {
            popPresenter.dismiss(null, false);
        }
        if (this.listener != null) {
            TBAutoSizeConfig tBAutoSizeConfig = TBAutoSizeConfig.getInstance();
            ScreenChangeListener screenChangeListener = this.listener;
            Intrinsics.checkNotNull(screenChangeListener);
            tBAutoSizeConfig.unregisterOnScreenChangedListener(screenChangeListener);
            this.listener = null;
        }
        if (this.lifecycleCallbacks != null) {
            getApplication().unregisterActivityLifecycleCallbacks(this.lifecycleCallbacks);
        }
        ContentObserver contentObserver = this.rotationObserver;
        if (contentObserver != null) {
            getContentResolver().unregisterContentObserver(contentObserver);
        }
        try {
            super.onDestroy();
        } catch (Throwable th) {
            AppMonitor.Counter.commit("AbilityKit", "stdPopGroupDestroyErr", th.toString(), 1.0d);
            TLog.loge(AKConst.STD_POP_TAG, "stdPopGroup destroy error = " + th);
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void finishFromChild(@Nullable Activity activity) {
        Bundle extras;
        try {
            this.isFinishFromChild = true;
            Object field = getField(activity, "mResultData");
            String string = null;
            if (!(field instanceof Intent)) {
                field = null;
            }
            Intent intent = (Intent) field;
            Object field2 = getField(activity, "mResultCode");
            if (!(field2 instanceof Integer)) {
                field2 = null;
            }
            Integer num = (Integer) field2;
            StringBuilder sb = new StringBuilder();
            sb.append("finishFromChild mResultCode = ");
            sb.append(num);
            sb.append(" data = ");
            if (intent != null && (extras = intent.getExtras()) != null) {
                string = extras.toString();
            }
            sb.append(string);
            TLog.loge(AKConst.STD_POP_TAG, AKConst.STD_POP_TAG, sb.toString());
            setResult(num != null ? num.intValue() : 0, intent);
        } catch (Throwable unused) {
        }
        super.finishFromChild(activity);
    }

    private final Object getField(Activity activity, String str) {
        if (activity == null || str == null) {
            return null;
        }
        try {
            Field field = Activity.class.getDeclaredField(str);
            Intrinsics.checkNotNullExpressionValue(field, "field");
            boolean zIsAccessible = field.isAccessible();
            field.setAccessible(true);
            Object obj = field.get(activity);
            field.setAccessible(zIsAccessible);
            return obj;
        } catch (Throwable unused) {
            TLog.loge(AKConst.STD_POP_TAG, AKConst.STD_POP_TAG, "getField failed key = " + str);
            return null;
        }
    }

    private final Object invokeOnNewIntent(Activity activity, String str, Intent intent) {
        if (activity == null || str == null) {
            return null;
        }
        try {
            Method method = Activity.class.getDeclaredMethod(str, Intent.class);
            Intrinsics.checkNotNullExpressionValue(method, "method");
            method.setAccessible(true);
            return method.invoke(activity, intent);
        } catch (Throwable th) {
            TLog.loge(AKConst.STD_POP_TAG, AKConst.STD_POP_TAG, "invokeOnNewIntent err = " + th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeActBase(Activity activity, Context context) {
        if (activity != null) {
            try {
                Field field = ContextWrapper.class.getDeclaredField("mBase");
                Intrinsics.checkNotNullExpressionValue(field, "field");
                boolean zIsAccessible = field.isAccessible();
                field.setAccessible(true);
                field.set(activity, context);
                field.setAccessible(zIsAccessible);
            } catch (Throwable th) {
                TLog.loge(AKConst.STD_POP_TAG, AKConst.STD_POP_TAG, "changeActBase err = " + th);
            }
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        Activity currentActivity;
        LocalActivityManager localActivityManager = getLocalActivityManager();
        if ((localActivityManager != null ? localActivityManager.getCurrentActivity() : null) != null) {
            try {
                LocalActivityManager localActivityManager2 = getLocalActivityManager();
                if (localActivityManager2 != null && (currentActivity = localActivityManager2.getCurrentActivity()) != null) {
                    currentActivity.onBackPressed();
                }
            } catch (Throwable th) {
                TLog.loge(AKConst.STD_POP_TAG, AKConst.STD_POP_TAG, "backPressErr = " + th);
                AppMonitor.Counter.commit("AbilityKit", "StdGroupBackPressErr", th.toString(), 1.0d);
            }
            if (OrangeUtil.callStdGroupBackPress()) {
                super.onBackPressed();
                return;
            }
            return;
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        LocalActivityManager localActivityManager;
        Activity currentActivity;
        Bundle extras;
        super.onNewIntent(intent);
        if ((intent != null && intent.getBooleanExtra("fakeNewIntent", false)) || (localActivityManager = getLocalActivityManager()) == null || (currentActivity = localActivityManager.getCurrentActivity()) == null) {
            return;
        }
        if (intent != null && (extras = intent.getExtras()) != null) {
            currentActivity.getIntent().putExtras(extras);
        }
        invokeOnNewIntent(currentActivity, "onNewIntent", currentActivity.getIntent());
    }

    private final boolean isRootActivity() {
        Activity currentActivity;
        try {
            Object systemService = getSystemService("activity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
            }
            boolean z = true;
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) systemService).getRunningTasks(1);
            Intrinsics.checkNotNullExpressionValue(runningTasks, "runningTasks");
            if (!(!runningTasks.isEmpty())) {
                return false;
            }
            ComponentName componentName = runningTasks.get(0).baseActivity;
            String name = null;
            if (!Intrinsics.areEqual(componentName != null ? componentName.getClassName() : null, StdPopActivityGroup.class.getName())) {
                String className = componentName != null ? componentName.getClassName() : null;
                LocalActivityManager localActivityManager = getLocalActivityManager();
                if (localActivityManager != null && (currentActivity = localActivityManager.getCurrentActivity()) != null) {
                    name = currentActivity.getClass().getName();
                }
                if (!Intrinsics.areEqual(className, name)) {
                    z = false;
                }
            }
            TLog.loge(AKConst.STD_POP_TAG, "isRootActivity by runningTask = " + z);
            return z;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0.get(1), r7) != false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean isRootInActivities() {
        Activity currentActivity;
        List<Activity> allActivities = Utils.getAllActivities();
        if (allActivities.size() == 1 && Intrinsics.areEqual(allActivities.get(0), this)) {
            TLog.loge(AKConst.STD_POP_TAG, "start with root");
            return true;
        }
        if (allActivities.size() == 2) {
            String name = null;
            if (Intrinsics.areEqual(allActivities.get(0), this)) {
                Activity activity = allActivities.get(1);
                LocalActivityManager localActivityManager = getLocalActivityManager();
                if (!Intrinsics.areEqual(activity, localActivityManager != null ? localActivityManager.getCurrentActivity() : null)) {
                }
                StringBuilder sb = new StringBuilder();
                sb.append("start with root localActivityManager?.currentActivity = ");
                LocalActivityManager localActivityManager2 = getLocalActivityManager();
                if (localActivityManager2 != null && (currentActivity = localActivityManager2.getCurrentActivity()) != null) {
                    name = currentActivity.getClass().getName();
                }
                sb.append(name);
                TLog.loge(AKConst.STD_POP_TAG, sb.toString());
                return true;
            }
            Activity activity2 = allActivities.get(0);
            LocalActivityManager localActivityManager3 = getLocalActivityManager();
            if (Intrinsics.areEqual(activity2, localActivityManager3 != null ? localActivityManager3.getCurrentActivity() : null)) {
            }
        }
        return false;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.IInsidePopLifeCycleListener
    public void onInnerWindowStateChanged(@NotNull String state, @Nullable JSONObject jSONObject) {
        AKPopParams popParams;
        Intrinsics.checkNotNullParameter(state, "state");
        if (jSONObject != null) {
            StdPopRunnable stdPopRunnable = this.mRunnable;
            jSONObject.put(AKPopParams.KEY_POP_ID, (stdPopRunnable == null || (popParams = stdPopRunnable.getPopParams()) == null) ? null : popParams.popId);
            jSONObject.put("from", "innerPopForward");
        }
        StdPopRunnable stdPopRunnable2 = this.mRunnable;
        IAKPopPresenter<?, ?> popPresenter = stdPopRunnable2 != null ? stdPopRunnable2.getPopPresenter() : null;
        AKBasePopPresenter aKBasePopPresenter = (AKBasePopPresenter) (popPresenter instanceof AKBasePopPresenter ? popPresenter : null);
        if (aKBasePopPresenter != null) {
            aKBasePopPresenter.notifyPopWindowStateChanged(state, jSONObject);
        }
    }

    @Override // com.taobao.android.abilitykit.ability.pop.IInsidePopLifeCycleListener
    public void onInnerPopPositionChanged(@Nullable JSONObject jSONObject) {
        IAKPopRender mRender;
        AKPopParams popParams;
        JSONObject jSONObject2 = new JSONObject();
        StdPopRunnable stdPopRunnable = this.mRunnable;
        jSONObject2.put(AKPopParams.KEY_POP_ID, (stdPopRunnable == null || (popParams = stdPopRunnable.getPopParams()) == null) ? null : popParams.popId);
        jSONObject2.put("from", "innerPopForward");
        if (jSONObject != null) {
            jSONObject2.put("data", jSONObject);
        }
        StdPopRunnable stdPopRunnable2 = this.mRunnable;
        IAKPopPresenter<?, ?> popPresenter = stdPopRunnable2 != null ? stdPopRunnable2.getPopPresenter() : null;
        AKBasePopPresenter aKBasePopPresenter = (AKBasePopPresenter) (popPresenter instanceof AKBasePopPresenter ? popPresenter : null);
        if (aKBasePopPresenter == null || (mRender = aKBasePopPresenter.getMRender()) == null) {
            return;
        }
        mRender.onLifecycleCallback(IAKPopRender.LifecycleType.CHANGE_POSITION, jSONObject2);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.IInsidePopLifeCycleListener
    public void onInnerPopStateChanged(@NotNull String state, @Nullable JSONObject jSONObject) {
        IAKPopRender mRender;
        AKPopParams popParams;
        Intrinsics.checkNotNullParameter(state, "state");
        JSONObject jSONObject2 = new JSONObject();
        StdPopRunnable stdPopRunnable = this.mRunnable;
        jSONObject2.put(AKPopParams.KEY_POP_ID, (stdPopRunnable == null || (popParams = stdPopRunnable.getPopParams()) == null) ? null : popParams.popId);
        jSONObject2.put("from", "innerPopForward");
        if (jSONObject != null) {
            jSONObject2.put("data", jSONObject);
        }
        StdPopRunnable stdPopRunnable2 = this.mRunnable;
        IAKPopPresenter<?, ?> popPresenter = stdPopRunnable2 != null ? stdPopRunnable2.getPopPresenter() : null;
        AKBasePopPresenter aKBasePopPresenter = (AKBasePopPresenter) (popPresenter instanceof AKBasePopPresenter ? popPresenter : null);
        if (aKBasePopPresenter == null || (mRender = aKBasePopPresenter.getMRender()) == null) {
            return;
        }
        mRender.onLifecycleCallback(state, jSONObject2);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        StdPopRunnable stdPopRunnable;
        AKPopParams popParams;
        AKPopConfig aKPopConfig;
        Activity currentActivity;
        if (!OrangeUtil.downgradeDisPatchKeyDown() && (stdPopRunnable = this.mRunnable) != null && (popParams = stdPopRunnable.getPopParams()) != null && (aKPopConfig = popParams.popConfig) != null && !aKPopConfig.getDroidShouldHandleBack()) {
            try {
                LocalActivityManager localActivityManager = getLocalActivityManager();
                if (localActivityManager != null && (currentActivity = localActivityManager.getCurrentActivity()) != null) {
                    if (currentActivity.onKeyDown(i, keyEvent)) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                TLog.loge(AKConst.STD_POP_TAG, AKConst.STD_POP_TAG, "handle key down error = " + th);
                AppMonitor.Counter.commit("AbilityKit", "disPatchKeyDown2ChildError", th.toString(), 1.0d);
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        AKPopParams popParams;
        AKPopConfig aKPopConfig;
        super.onRestart();
        TLog.loge(AKConst.STD_POP_TAG, "lifecycle onRestart " + this);
        if (!this.translucent || this.isSubActTransparent) {
            return;
        }
        StdPopRunnable stdPopRunnable = this.mRunnable;
        if (Intrinsics.areEqual(AKPopParams.DEFAULT_LANDSCAPE_DRAWER, (stdPopRunnable == null || (popParams = stdPopRunnable.getPopParams()) == null || (aKPopConfig = popParams.popConfig) == null) ? null : aKPopConfig.getDrawerMode())) {
            Utils.setTranslucent(this, true);
        }
    }
}
