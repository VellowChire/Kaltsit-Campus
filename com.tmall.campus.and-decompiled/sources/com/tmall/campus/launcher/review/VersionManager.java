package com.tmall.campus.launcher.review;

import androidx.lifecycle.MutableLiveData;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: VersionManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/launcher/review/VersionManager;", "", "", "getLatestVersion$campus_launcher_release", "()V", "getLatestVersion", "", "isLatestVersion", "()Z", "Landroidx/lifecycle/MutableLiveData;", "", "latestVersionInfo", "Landroidx/lifecycle/MutableLiveData;", "getLatestVersionInfo", "()Landroidx/lifecycle/MutableLiveData;", "<init>", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class VersionManager {

    @NotNull
    public static final VersionManager INSTANCE = new VersionManager();

    @NotNull
    public static final MutableLiveData<String> latestVersionInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> getLatestVersionInfo() {
        return latestVersionInfo;
    }

    public final void getLatestVersion$campus_launcher_release() {
        APIResponse<ReviewStatus> aPIResponseExecute;
        Logger logger = Logger.INSTANCE;
        Logger.d$default(logger, "VersionManager", "start get latest version", null, 4, null);
        try {
            APICall<ReviewStatus> latestVersion = ((VersionService) APICenter.get().create(VersionService.class)).getLatestVersion();
            ReviewStatus reviewStatusBody = (latestVersion == null || (aPIResponseExecute = latestVersion.execute()) == null) ? null : aPIResponseExecute.body();
            String androidApprovalVersion = reviewStatusBody != null ? reviewStatusBody.getAndroidApprovalVersion() : null;
            if (androidApprovalVersion != null && androidApprovalVersion.length() != 0) {
                Logger.d$default(logger, "VersionManager", "latest version: " + androidApprovalVersion, null, 4, null);
                latestVersionInfo.postValue(androidApprovalVersion);
                return;
            }
            Logger.d$default(logger, "VersionManager", "latest version is null or empty", null, 4, null);
            latestVersionInfo.postValue(null);
        } catch (Exception e) {
            Logger.d$default(Logger.INSTANCE, "VersionManager", "get latest version failed: " + e.getMessage(), null, 4, null);
            latestVersionInfo.postValue(null);
        }
    }

    public final boolean isLatestVersion() {
        MutableLiveData<String> mutableLiveData = latestVersionInfo;
        String value = mutableLiveData.getValue();
        return (value == null || value.length() == 0 || !Intrinsics.areEqual(mutableLiveData.getValue(), AppInfo.INSTANCE.getAppVersionName())) ? false : true;
    }
}
