package com.tmall.campus.profile.p1496ui;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.taobao.update.datasource.UpdateDataSource;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.AppInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SettingsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\rJ\u001e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0012R)\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "appVersion", "Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "getAppVersion", "()Landroidx/lifecycle/MutableLiveData;", "appVersion$delegate", "Lkotlin/Lazy;", "checkUpdate", "", "Landroidx/lifecycle/LiveData;", "updateCommonStatus", "profileId", "profileKey", "profileValue", "", "updateRecommendStatus", "open", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SettingsViewModel extends ViewModel {

    /* JADX INFO: renamed from: appVersion$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy appVersion = LazyKt__LazyJVMKt.lazy(new Function0<MutableLiveData<String>>() { // from class: com.tmall.campus.profile.ui.SettingsViewModel$appVersion$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MutableLiveData<String> invoke() {
            return new MutableLiveData<>(AppInfo.INSTANCE.getAppVersionName());
        }
    });

    /* JADX INFO: renamed from: getAppVersion, reason: collision with other method in class */
    public final MutableLiveData<String> m87425getAppVersion() {
        return (MutableLiveData) this.appVersion.getValue();
    }

    @NotNull
    public final LiveData<String> getAppVersion() {
        return m87425getAppVersion();
    }

    public final void checkUpdate() {
        UpdateDataSource.getInstance().startUpdate(false, false);
    }

    public final void updateRecommendStatus(boolean open) {
        UserCenter.INSTANCE.updateRecommendStatus(open);
    }

    public final void updateCommonStatus(@NotNull String profileId, @NotNull String profileKey, boolean profileValue) {
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        Intrinsics.checkNotNullParameter(profileKey, "profileKey");
        UserCenter.INSTANCE.updateCommonStatus(profileId, profileKey, profileValue);
    }
}
