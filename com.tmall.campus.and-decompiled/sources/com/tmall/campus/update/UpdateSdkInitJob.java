package com.tmall.campus.update;

import android.app.Application;
import com.taobao.update.Config;
import com.taobao.update.UpdateManager;
import com.taobao.update.wrapper.AppInfoHelper;
import com.tmall.campus.update.p1500ui.UpdateUIConfirmImpl;
import com.tmall.campus.utils.AppInfo;
import com.tmall.ighw.wireless.task.annotations.Task;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: compiled from: UpdateSdkInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = false, name = C25842a.f78984d, priority = 4, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/update/UpdateSdkInitJob;", "Ljava/lang/Runnable;", "registerLifecycle", "", "(Z)V", "run", "", "Companion", "campus_update_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UpdateSdkInitJob implements Runnable {
    public final boolean registerLifecycle;

    public UpdateSdkInitJob() {
        this(false, 1, null);
    }

    public UpdateSdkInitJob(boolean z) {
        this.registerLifecycle = z;
    }

    public /* synthetic */ UpdateSdkInitJob(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    @Override // java.lang.Runnable
    public void run() {
        AppInfo appInfo = AppInfo.INSTANCE;
        Application application = appInfo.getApplication();
        Config config = new Config(application);
        config.ttid = AppInfo.getTTID();
        config.group = appInfo.getGroup();
        config.autoStart = true;
        config.appName = AppInfoHelper.getAppDispName(application);
        config.logoResourceId = appInfo.getAppIcon();
        config.uiConfirmClass = UpdateUIConfirmImpl.class;
        Config.blackDialogActivity.add("com.tmall.campus.launcher.SplashActivity");
        UpdateManager.getInstance().init(config, this.registerLifecycle);
    }
}
