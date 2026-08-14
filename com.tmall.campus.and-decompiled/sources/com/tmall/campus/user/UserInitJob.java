package com.tmall.campus.user;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.taobao.windvane.jsbridge.WVPluginManager;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.ali.user.mobile.common.api.AliUserLogin;
import com.ali.user.mobile.common.api.LoginApprearanceExtensions;
import com.ali.user.mobile.coordinator.Coordinator;
import com.ali.user.mobile.service.NumberAuthService;
import com.ali.user.mobile.service.ServiceFactory;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.Login;
import com.taobao.login4android.broadcast.LoginBroadcastHelper;
import com.taobao.login4android.constants.LoginEnvType;
import com.tmall.campus.user.biz.UserDataSpace;
import com.tmall.campus.user.p1501ui.CUserLoginActivity;
import com.tmall.campus.user.p1501ui.GuideFragment;
import com.tmall.campus.user.p1501ui.OneKeyLoginFragment;
import com.tmall.campus.user.p1501ui.SmsCodeFragment;
import com.tmall.campus.user.p1501ui.TwoStepMobileLoginFragment;
import com.tmall.campus.user.plugin.UserJsBridge;
import com.tmall.campus.user.settings.UserProvider;
import com.tmall.campus.user.ucc.UCCApiManger;
import com.tmall.campus.user.ucc.UCCImpl;
import com.tmall.campus.utils.AppInfo;
import com.tmall.ighw.wireless.task.annotations.Task;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = true, name = "user", priority = 3, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\u0004H\u0016¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/user/UserInitJob;", "Ljava/lang/Runnable;", "()V", "afterSDKInited", "", "customUI", "prefetchPhoneNum", "registerLoginReceiver", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "run", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UserInitJob implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        LoginEnvType loginEnvType;
        final long jUptimeMillis = SystemClock.uptimeMillis();
        UserLogger.INSTANCE.m78665d("login sdk init start");
        LocalBroadcastManager.getInstance(AppInfo.getAppContext()).registerReceiver(new BroadcastReceiver() { // from class: com.tmall.campus.user.UserInitJob.run.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                UserCenter.INSTANCE.setSDKInited(true);
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                this.afterSDKInited();
                UserLogger.INSTANCE.m78665d("login sdk init completed, cost: " + jUptimeMillis2 + "ms");
            }
        }, new IntentFilter(com.ali.user.mobile.info.AppInfo.INITED_ACTION));
        AppInfo appInfo = AppInfo.INSTANCE;
        int env = appInfo.getEnv();
        if (env == 0) {
            loginEnvType = LoginEnvType.ONLINE;
        } else if (env == 1) {
            loginEnvType = LoginEnvType.PRE;
        } else {
            loginEnvType = LoginEnvType.DEV;
        }
        Login.init(AppInfo.getAppContext(), AppInfo.getTTID(), appInfo.getVersionName(), loginEnvType, new UserProvider());
        AutoLoginAfterProcessor.INSTANCE.setup();
    }

    public final void afterSDKInited() {
        UserDataSpace.INSTANCE.loadCacheUserInfo();
        UCCApiManger.INSTANCE.init(AppInfo.getAppContext());
        registerLoginReceiver(AppInfo.getAppContext());
        customUI();
        MtopSessionInvalidReceiver.INSTANCE.register(AppInfo.getAppContext());
        WVPluginManager.registerPlugin("UserJsBridge", UserJsBridge.class);
        prefetchPhoneNum();
    }

    public final void customUI() {
        LoginApprearanceExtensions loginApprearanceExtensions = new LoginApprearanceExtensions();
        loginApprearanceExtensions.setFullyCustomizedOneKeyLoginFragment(OneKeyLoginFragment.class);
        loginApprearanceExtensions.setFullyCustomizedLoginSmsCodeFragment(SmsCodeFragment.class);
        loginApprearanceExtensions.setFullyCustomizeTwoStepMobileLoginFragment(TwoStepMobileLoginFragment.class);
        loginApprearanceExtensions.setNeedLoginToolbar(false);
        loginApprearanceExtensions.setUserLoginActivity(CUserLoginActivity.class);
        loginApprearanceExtensions.setFullyCustomizeGuideFragment(GuideFragment.class);
        loginApprearanceExtensions.setNeedDarkStatusBarMode(true);
        loginApprearanceExtensions.setNeedCountryModule(true);
        loginApprearanceExtensions.setUccHelper(UCCImpl.class);
        AliUserLogin.setLoginAppreanceExtions(loginApprearanceExtensions);
    }

    public final void prefetchPhoneNum() {
        if (Login.checkSessionValid()) {
            return;
        }
        if (((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)) == null) {
            UserLogger.INSTANCE.m78666e("prefetchPhoneNum: 无法获取NumberAuthService");
        } else {
            Coordinator.execute(new Runnable() { // from class: com.tmall.campus.user.UserInitJob$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    UserInitJob.prefetchPhoneNum$lambda$0();
                }
            });
        }
    }

    public static final void prefetchPhoneNum$lambda$0() {
        ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).preFecth();
    }

    public final void registerLoginReceiver(Context context) {
        LoginBroadcastHelper.registerLoginReceiver(context, LoginManager.INSTANCE);
    }
}
