package com.taobao.themis.kernel.metaInfo.manifest.preset;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PresetBaseInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class PresetBaseInfo {

    @NotNull
    public final String appId;

    @NotNull
    public final String name;

    @NotNull
    public final String navigationUrl;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PresetBaseInfo)) {
            return false;
        }
        PresetBaseInfo presetBaseInfo = (PresetBaseInfo) obj;
        return Intrinsics.areEqual(this.name, presetBaseInfo.name) && Intrinsics.areEqual(this.appId, presetBaseInfo.appId) && Intrinsics.areEqual(this.navigationUrl, presetBaseInfo.navigationUrl);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.appId.hashCode()) * 31) + this.navigationUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "PresetBaseInfo(name=" + this.name + ", appId=" + this.appId + ", navigationUrl=" + this.navigationUrl + DinamicTokenizer.TokenRPR;
    }

    public PresetBaseInfo(@NotNull String name, @NotNull String appId, @NotNull String navigationUrl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(navigationUrl, "navigationUrl");
        this.name = name;
        this.appId = appId;
        this.navigationUrl = navigationUrl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }
}
