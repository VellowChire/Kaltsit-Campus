package com.tmall.campus.launcher;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.multidex.MultiDexApplication;
import com.alibaba.android.common.ServiceProxyFactory;
import com.didi.drouter.api.DRouter;
import com.tencent.mmkv.MMKV;
import com.tmall.campus.launcher.lifecycle.AdHotLaunchLifecycleCallback;
import com.tmall.campus.launcher.lifecycle.AppLifecycleLogger;
import com.tmall.campus.launcher.proxy.GlobalProxy;
import com.tmall.campus.launcher.push.PushLifeCycleCallback;
import com.tmall.campus.launcher.track.LaunchTracker;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.AppCreateInitializer;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.AppLifecycle;
import com.tmall.campus.utils.WebViewUtils;
import com.tmall.ighw.wireless.task.runtime.TaskExecutor;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CampusApp.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0002R+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/launcher/CampusApp;", "Landroidx/multidex/MultiDexApplication;", "()V", "<set-?>", "", "isPrivacyIntercepted", "()Z", "setPrivacyIntercepted", "(Z)V", "isPrivacyIntercepted$delegate", "Lkotlin/properties/ReadWriteProperty;", "attachBaseContext", "", "base", "Landroid/content/Context;", "onCreate", "startNextInitFlow", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCampusApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampusApp.kt\ncom/tmall/campus/launcher/CampusApp\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1855#2,2:66\n*S KotlinDebug\n*F\n+ 1 CampusApp.kt\ncom/tmall/campus/launcher/CampusApp\n*L\n63#1:66,2\n*E\n"})
public final class CampusApp extends MultiDexApplication {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(CampusApp.class, "isPrivacyIntercepted", "isPrivacyIntercepted()Z", 0))};

    /* JADX INFO: renamed from: isPrivacyIntercepted$delegate, reason: from kotlin metadata */
    @NotNull
    public final ReadWriteProperty isPrivacyIntercepted = Delegates.INSTANCE.notNull();

    public final boolean isPrivacyIntercepted() {
        return ((Boolean) this.isPrivacyIntercepted.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final void setPrivacyIntercepted(boolean z) {
        this.isPrivacyIntercepted.setValue(this, $$delegatedProperties[0], Boolean.valueOf(z));
    }

    @Override // androidx.multidex.MultiDexApplication, android.content.ContextWrapper
    public void attachBaseContext(@Nullable Context base) {
        super.attachBaseContext(base);
        LaunchTracker.INSTANCE.recordLaunchStart();
        AppInfo.INSTANCE.setAppContext(this);
        MMKV.initialize(this);
        RTPermissions rTPermissions = RTPermissions.INSTANCE;
        rTPermissions.setLauncherActivity(SplashActivity.class);
        setPrivacyIntercepted(rTPermissions.isPrivacyIntercepted(this));
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        if (isPrivacyIntercepted()) {
            return;
        }
        startNextInitFlow();
    }

    public final void startNextInitFlow() {
        WebViewUtils.INSTANCE.handleWebViewDir(this);
        AppInfo appInfo = AppInfo.INSTANCE;
        appInfo.initBaseComponent(appInfo.getApplication());
        ServiceProxyFactory.registerProxy(new GlobalProxy());
        TaskExecutor.start();
        LaunchTracker.INSTANCE.coreTaskInitFinish();
        AppLifecycle appLifecycle = AppLifecycle.INSTANCE;
        appLifecycle.registerAppLifecycleCallback(new AppLifecycleLogger());
        appLifecycle.registerAppLifecycleCallback(new PushLifeCycleCallback());
        ProcessLifecycleOwner.get().getLifecycle().addObserver(new AdHotLaunchLifecycleCallback(this));
        ActivityPageLogger.INSTANCE.reportPageConstTime(this);
        ActivityStack.INSTANCE.init(this);
        RTPermissions.setupPermissionDelegate();
        List allService = DRouter.build(AppCreateInitializer.class).getAllService(new Object[0]);
        Intrinsics.checkNotNullExpressionValue(allService, "getAllService(...)");
        Iterator it = allService.iterator();
        while (it.hasNext()) {
            ((AppCreateInitializer) it.next()).onCreate();
        }
    }
}
