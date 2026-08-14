package com.tmall.campus.launcher.track;

import android.app.Application;
import android.content.Context;
import com.alibaba.analytics.core.ClientVariables;
import com.p1580ut.mini.IUTApplication;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.core.sign.IUTRequestAuthentication;
import com.p1580ut.mini.core.sign.UTSecuritySDKRequestAuthentication;
import com.p1580ut.mini.crashhandler.IUTCrashCaughtListner;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UTInitManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/launcher/track/UTInitManager;", "", "()V", "initUT", "", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UTInitManager {

    @NotNull
    public static final UTInitManager INSTANCE = new UTInitManager();

    public final void initUT() {
        final String appKey = AppInfo.INSTANCE.getAppKey();
        ClientVariables.getInstance().setAppKey(appKey);
        UTAnalytics uTAnalytics = UTAnalytics.getInstance();
        Context appContext = AppInfo.getAppContext();
        Intrinsics.checkNotNull(appContext, "null cannot be cast to non-null type android.app.Application");
        uTAnalytics.setAppApplicationInstance((Application) appContext, new IUTApplication() { // from class: com.tmall.campus.launcher.track.UTInitManager.initUT.1
            @Override // com.p1580ut.mini.IUTApplication
            @Nullable
            public IUTCrashCaughtListner getUTCrashCraughtListener() {
                return null;
            }

            @Override // com.p1580ut.mini.IUTApplication
            public boolean isAliyunOsSystem() {
                return false;
            }

            @Override // com.p1580ut.mini.IUTApplication
            public boolean isUTCrashHandlerDisable() {
                return true;
            }

            @Override // com.p1580ut.mini.IUTApplication
            @NotNull
            public String getUTAppVersion() {
                return AppInfo.INSTANCE.getVersionName();
            }

            @Override // com.p1580ut.mini.IUTApplication
            @Nullable
            public String getUTChannel() {
                return AppInfo.INSTANCE.getMTLChannelId();
            }

            @Override // com.p1580ut.mini.IUTApplication
            @NotNull
            public IUTRequestAuthentication getUTRequestAuthInstance() {
                return new UTSecuritySDKRequestAuthentication(appKey);
            }

            @Override // com.p1580ut.mini.IUTApplication
            public boolean isUTLogEnable() {
                return AppInfo.INSTANCE.isDebug();
            }
        });
    }
}
