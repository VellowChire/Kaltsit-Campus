package com.tmall.campus.launcher.job;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.taobao.android.weex_framework.module.builtin.WXStorageModule;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.launcher.HotSplashActivity;
import com.tmall.campus.launcher.SplashActivity;
import com.tmall.campus.launcher.StorageTracker;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.utils.ActivityLifecycleCallbacks;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.DeviceInfo;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.ighw.wireless.task.annotations.Task;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StorageCheckJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(name = WXStorageModule.NAME, priority = 5, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0007J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0007R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/launcher/job/StorageCheckJob;", "Ljava/lang/Runnable;", "", "run", "()V", "", "isStorageSufficient", "()Z", "showCleanStorageTip", "Landroidx/fragment/app/FragmentActivity;", "activity", "showDialog", "(Landroidx/fragment/app/FragmentActivity;)V", "isTodayChecked", "isStorageCheckEnabled", "", "curDate", "Ljava/lang/String;", "getCurDate", "()Ljava/lang/String;", "setCurDate", "(Ljava/lang/String;)V", "<init>", "Companion", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class StorageCheckJob implements Runnable {

    @Nullable
    public String curDate;

    @Override // java.lang.Runnable
    public void run() {
        if (!isStorageCheckEnabled() || isTodayChecked() || isStorageSufficient()) {
            return;
        }
        showCleanStorageTip();
    }

    public final boolean isStorageSufficient() {
        return DeviceInfo.INSTANCE.getFreeRom() > ConfigUtils.readLongConfig("free_storage_size", 104857600L);
    }

    public final void showCleanStorageTip() {
        Activity top2 = ActivityStack.INSTANCE.getTop();
        if (top2 != null && (top2 instanceof FragmentActivity)) {
            FragmentActivity fragmentActivity = (FragmentActivity) top2;
            if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && !(top2 instanceof SplashActivity) && !(top2 instanceof HotSplashActivity)) {
                showDialog(fragmentActivity);
                return;
            }
        }
        AppInfo.INSTANCE.getApplication().registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() { // from class: com.tmall.campus.launcher.job.StorageCheckJob.showCleanStorageTip.1
            @Override // com.tmall.campus.utils.ActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (!(activity instanceof FragmentActivity) || (activity instanceof SplashActivity) || (activity instanceof HotSplashActivity)) {
                    return;
                }
                AppInfo.INSTANCE.getApplication().unregisterActivityLifecycleCallbacks(this);
                StorageCheckJob.this.showDialog((FragmentActivity) activity);
            }
        });
    }

    public final void showDialog(final FragmentActivity activity) {
        KVPreferences.INSTANCE.put(this.curDate + "storage_check", Boolean.TRUE);
        StorageTracker.INSTANCE.report("enter", 2700, new String[0]);
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.user_confirm_title), Resource.getString(com.tmall.campus.launcher.R$string.insufficient_storage), Resource.getString(com.tmall.campus.launcher.R$string.clean_up), Resource.getString(R$string.dialog_cancel));
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.launcher.job.StorageCheckJob$showDialog$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    StorageTracker.INSTANCE.report("click", GLMapStaticValue.AM_PARAMETERNAME_SHOW_CONTENT, new String[0]);
                    DeviceUtils.INSTANCE.goCleanUpRom(activity);
                } else {
                    StorageTracker.INSTANCE.report("click", GLMapStaticValue.AM_PARAMETERNAME_SHOW_OPTION, new String[0]);
                }
            }
        });
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    public final boolean isTodayChecked() {
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        String str = (String) kVPreferences.get("storage_check_today_date", "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("YYYY-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
        String str2 = simpleDateFormat.format(new Date(System.currentTimeMillis()));
        this.curDate = str2;
        if (!Intrinsics.areEqual(str2, str)) {
            kVPreferences.remove(str + "storage_check");
            kVPreferences.put("storage_check_today_date", this.curDate);
        }
        if (this.curDate == null) {
            return false;
        }
        return ((Boolean) kVPreferences.get(this.curDate + "storage_check", Boolean.FALSE)).booleanValue();
    }

    public final boolean isStorageCheckEnabled() {
        return ConfigUtils.readBoolConfig("storage_check_switch", true);
    }
}
