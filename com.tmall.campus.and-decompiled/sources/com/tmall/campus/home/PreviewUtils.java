package com.tmall.campus.home;

import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PreviewUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/home/PreviewUtils;", "", "()V", "isMainDraftInDebug", "", "isMainPreviewInDebug", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PreviewUtils {

    @NotNull
    public static final PreviewUtils INSTANCE = new PreviewUtils();

    @Nullable
    public final String isMainPreviewInDebug() {
        AppInfo appInfo = AppInfo.INSTANCE;
        if (appInfo.isDebug() && appInfo.getEnv() != 1) {
            return String.valueOf(appInfo.isPreview());
        }
        return null;
    }

    @Nullable
    public final String isMainDraftInDebug() {
        AppInfo appInfo = AppInfo.INSTANCE;
        if (appInfo.isDebug() && appInfo.getEnv() != 1) {
            return String.valueOf(appInfo.isDraft());
        }
        return null;
    }
}
