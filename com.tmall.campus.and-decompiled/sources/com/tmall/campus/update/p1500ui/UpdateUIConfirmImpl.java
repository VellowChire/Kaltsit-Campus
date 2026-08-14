package com.tmall.campus.update.p1500ui;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.update.Config;
import com.taobao.update.activitymanager.ActivityStackManager;
import com.taobao.update.adapter.UIConfirm;
import com.taobao.update.adapter.UserAction;
import com.taobao.update.datasource.local.UpdateInfo;
import com.taobao.update.datasource.local.UpdateLocalDataStore;
import com.taobao.update.framework.UpdateRuntime;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.update.R$string;
import com.tmall.campus.update.UpgradeLogger;
import com.tmall.campus.update.p1500ui.UpdateUIConfirmDialog;
import com.tmall.campus.utils.ActivityLifecycleCallbacks;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.NetworkUtils;
import com.tmall.campus.utils.ToastUtils;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UpdateUIConfirmImpl.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J$\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0002\u0010\u0010J$\u0010\u0011\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/update/ui/UpdateUIConfirmImpl;", "Lcom/taobao/update/adapter/UIConfirm;", "()V", "alertForConfirm", "", "message", "", "action", "Lcom/taobao/update/adapter/UserAction;", "checkNetworkState", "activity", "Landroidx/fragment/app/FragmentActivity;", "size", "closeApp", "getFormatSize", "", "(Ljava/lang/Long;)Ljava/lang/String;", "showDialog", "showDownloadDialog", "showInstallDialog", "Companion", "campus_update_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UpdateUIConfirmImpl implements UIConfirm {
    @Override // com.taobao.update.adapter.UIConfirm
    public void alertForConfirm(@Nullable final String message, @Nullable final UserAction action) {
        List<String> list;
        Activity activityPeekTopActivity = ActivityStackManager.getInstance().peekTopActivity();
        if (activityPeekTopActivity != null && (activityPeekTopActivity instanceof FragmentActivity)) {
            FragmentActivity fragmentActivity = (FragmentActivity) activityPeekTopActivity;
            if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && ((list = Config.blackDialogActivity) == null || !list.contains(activityPeekTopActivity.getClass().getName()))) {
                showDialog(fragmentActivity, message, action);
                return;
            }
        }
        UpdateRuntime.getContext().registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() { // from class: com.tmall.campus.update.ui.UpdateUIConfirmImpl.alertForConfirm.1
            @Override // com.tmall.campus.utils.ActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NotNull Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (Config.blackDialogActivity.contains(activity.getClass().getName()) || !(activity instanceof FragmentActivity)) {
                    return;
                }
                UpdateRuntime.getContext().unregisterActivityLifecycleCallbacks(this);
                UpdateUIConfirmImpl.this.showDialog((FragmentActivity) activity, message, action);
            }
        });
    }

    public final void showDialog(FragmentActivity activity, String message, UserAction action) {
        if (action == null) {
            return;
        }
        String confirmText = action.getConfirmText();
        if (Intrinsics.areEqual(confirmText, activity.getResources().getString(R$string.download_now))) {
            showDownloadDialog(activity, action);
        } else if (Intrinsics.areEqual(confirmText, activity.getResources().getString(R$string.install_now))) {
            showInstallDialog(activity, action);
        }
    }

    public final void showDownloadDialog(final FragmentActivity activity, final UserAction action) {
        UpdateInfo cacheData;
        Map<String, UpdateInfo.UpdateData> map;
        UpdateInfo.UpdateData updateData;
        UpdateLocalDataStore updateLocalDataStore = UpdateLocalDataStore.getInstance(activity);
        JSONObject jSONObject = (updateLocalDataStore == null || (cacheData = updateLocalDataStore.getCacheData()) == null || (map = cacheData.updateList) == null || (updateData = map.get("main")) == null) ? null : updateData.value;
        Integer numValueOf = jSONObject != null ? Integer.valueOf(jSONObject.getIntValue("remindStrategy")) : null;
        final Long l = jSONObject != null ? jSONObject.getLong("size") : null;
        String string = jSONObject != null ? jSONObject.getString(ApiConstants.ApiField.INFO) : null;
        boolean z = numValueOf != null && numValueOf.intValue() == 2;
        NetworkUtils networkUtils = NetworkUtils.INSTANCE;
        final UpdateUIConfirmDialog updateUIConfirmDialogNewInstance = UpdateUIConfirmDialog.INSTANCE.newInstance(activity.getResources().getString(R$string.update_title), string, activity.getResources().getString(R$string.update_now), activity.getResources().getString(R$string.not_update), z, networkUtils.isWifiConnected() ? Resource.getString(R$string.wifi_download_tips) : null);
        final boolean z2 = z;
        updateUIConfirmDialogNewInstance.setConfirmListener(new Function0<Unit>() { // from class: com.tmall.campus.update.ui.UpdateUIConfirmImpl.showDownloadDialog.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (!z2) {
                    this.checkNetworkState(activity, action, this.getFormatSize(l));
                    updateUIConfirmDialogNewInstance.dismiss();
                } else {
                    action.onConfirm();
                    UpgradeLogger.INSTANCE.reportDownload(SecExceptionCode.SEC_ERROR_UT_ANDROID_INVALID_PARA, new String[0]);
                    ToastUtils.showToast$default(Resource.getString(R$string.new_version_download_tips), 0, 2, null);
                }
            }
        });
        updateUIConfirmDialogNewInstance.setCancelListener(new Function0<Unit>() { // from class: com.tmall.campus.update.ui.UpdateUIConfirmImpl.showDownloadDialog.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                UpgradeLogger.INSTANCE.reportDownload(2902, new String[0]);
                action.onCancel();
                updateUIConfirmDialogNewInstance.dismiss();
            }
        });
        updateUIConfirmDialogNewInstance.setCancelable(!z);
        UpgradeLogger upgradeLogger = UpgradeLogger.INSTANCE;
        String[] strArr = new String[3];
        strArr[0] = String.valueOf(z);
        strArr[1] = networkUtils.isWifiConnected() ? UtilityImpl.NET_TYPE_WIFI : "mobile";
        strArr[2] = String.valueOf(string);
        upgradeLogger.reportDownload(SecExceptionCode.SEC_ERROR_UT_ANDROID, strArr);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        updateUIConfirmDialogNewInstance.show(supportFragmentManager, "UpdateUIConfirmImpl");
    }

    public final void showInstallDialog(FragmentActivity activity, final UserAction action) {
        UpdateInfo cacheData;
        Map<String, UpdateInfo.UpdateData> map;
        UpdateInfo.UpdateData updateData;
        UpdateLocalDataStore updateLocalDataStore = UpdateLocalDataStore.getInstance(activity);
        JSONObject jSONObject = (updateLocalDataStore == null || (cacheData = updateLocalDataStore.getCacheData()) == null || (map = cacheData.updateList) == null || (updateData = map.get("main")) == null) ? null : updateData.value;
        Integer numValueOf = jSONObject != null ? Integer.valueOf(jSONObject.getIntValue("remindStrategy")) : null;
        final boolean z = numValueOf != null && numValueOf.intValue() == 2;
        final UpdateUIConfirmDialog updateUIConfirmDialogNewInstance$default = UpdateUIConfirmDialog.Companion.newInstance$default(UpdateUIConfirmDialog.INSTANCE, activity.getResources().getString(R$string.update_title), Resource.getString(R$string.install_tips), activity.getResources().getString(R$string.local_install_now), activity.getResources().getString(z ? R$string.close_app : R$string.not_install), z, null, 32, null);
        updateUIConfirmDialogNewInstance$default.setConfirmListener(new Function0<Unit>() { // from class: com.tmall.campus.update.ui.UpdateUIConfirmImpl.showInstallDialog.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                UpgradeLogger.INSTANCE.reportInstall(2904, new String[0]);
                action.onConfirm();
                if (z) {
                    this.closeApp();
                }
            }
        });
        updateUIConfirmDialogNewInstance$default.setCancelListener(new Function0<Unit>() { // from class: com.tmall.campus.update.ui.UpdateUIConfirmImpl.showInstallDialog.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                UpgradeLogger.INSTANCE.reportInstall(2905, new String[0]);
                action.onCancel();
                updateUIConfirmDialogNewInstance$default.dismiss();
            }
        });
        updateUIConfirmDialogNewInstance$default.setCancelable(!z);
        UpgradeLogger upgradeLogger = UpgradeLogger.INSTANCE;
        String[] strArr = new String[2];
        strArr[0] = String.valueOf(z);
        strArr[1] = NetworkUtils.INSTANCE.isWifiConnected() ? UtilityImpl.NET_TYPE_WIFI : "mobile";
        upgradeLogger.reportInstall(2903, strArr);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        updateUIConfirmDialogNewInstance$default.show(supportFragmentManager, "UpdateUIConfirmImpl");
    }

    public final void closeApp() {
        ActivityStack.INSTANCE.finishAll();
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    public final void checkNetworkState(FragmentActivity activity, final UserAction action, String size) {
        NetworkUtils networkUtils = NetworkUtils.INSTANCE;
        if (networkUtils.isMobileConnected()) {
            UpdateUIConfirmDialog.Companion companion = UpdateUIConfirmDialog.INSTANCE;
            String string = activity.getResources().getString(R$string.mobile_network_title);
            StringBuilder sb = new StringBuilder();
            sb.append(activity.getResources().getString(R$string.mobile_network_content));
            if (size == null) {
                size = "";
            }
            sb.append(size);
            final UpdateUIConfirmDialog updateUIConfirmDialogNewInstance$default = UpdateUIConfirmDialog.Companion.newInstance$default(companion, string, sb.toString(), activity.getResources().getString(R$string.update_now), activity.getResources().getString(R$string.not_update), false, null, 48, null);
            updateUIConfirmDialogNewInstance$default.setCancelListener(new Function0<Unit>() { // from class: com.tmall.campus.update.ui.UpdateUIConfirmImpl.checkNetworkState.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    UpgradeLogger.INSTANCE.reportDownload(2902, new String[0]);
                    UserAction userAction = action;
                    if (userAction != null) {
                        userAction.onCancel();
                    }
                    updateUIConfirmDialogNewInstance$default.dismiss();
                }
            });
            updateUIConfirmDialogNewInstance$default.setConfirmListener(new Function0<Unit>() { // from class: com.tmall.campus.update.ui.UpdateUIConfirmImpl.checkNetworkState.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    UpgradeLogger.INSTANCE.reportDownload(SecExceptionCode.SEC_ERROR_UT_ANDROID_INVALID_PARA, new String[0]);
                    UserAction userAction = action;
                    if (userAction != null) {
                        userAction.onConfirm();
                    }
                    ToastUtils.showToast$default(Resource.getString(R$string.new_version_download_tips), 0, 2, null);
                    updateUIConfirmDialogNewInstance$default.dismiss();
                }
            });
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            updateUIConfirmDialogNewInstance$default.show(supportFragmentManager, "");
            return;
        }
        if (networkUtils.isWifiConnected()) {
            UpgradeLogger.INSTANCE.reportDownload(SecExceptionCode.SEC_ERROR_UT_ANDROID_INVALID_PARA, new String[0]);
            if (action != null) {
                action.onConfirm();
            }
            ToastUtils.showToast$default(Resource.getString(R$string.new_version_download_tips), 0, 2, null);
        }
    }

    public final String getFormatSize(Long size) {
        if (size == null) {
            return null;
        }
        double dLongValue = size.longValue() / 1024.0f;
        if (dLongValue < 1.0d) {
            StringBuilder sb = new StringBuilder();
            sb.append(size);
            sb.append('B');
            return sb.toString();
        }
        double d = 1024.0f;
        double d2 = dLongValue / d;
        if (d2 < 1.0d) {
            return new BigDecimal(dLongValue).setScale(2, 4).toPlainString() + "KB";
        }
        double d3 = d2 / d;
        if (d3 < 1.0d) {
            return new BigDecimal(d2).setScale(2, 4).toPlainString() + "MB";
        }
        double d4 = d3 / d;
        if (d4 < 1.0d) {
            return new BigDecimal(d3).setScale(2, 4).toPlainString() + "GB";
        }
        return new BigDecimal(d4).setScale(2, 4).toPlainString() + "TB";
    }
}
