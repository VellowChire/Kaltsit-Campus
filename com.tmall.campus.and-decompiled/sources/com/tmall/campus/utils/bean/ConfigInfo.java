package com.tmall.campus.utils.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ConfigInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/utils/bean/ConfigInfo;", "", "enableGrayMode", "", "enablePhotoSolving", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getEnableGrayMode", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEnablePhotoSolving", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/tmall/campus/utils/bean/ConfigInfo;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ConfigInfo {

    @Nullable
    private final Boolean enableGrayMode;

    @Nullable
    private final Boolean enablePhotoSolving;

    public static /* synthetic */ ConfigInfo copy$default(ConfigInfo configInfo, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = configInfo.enableGrayMode;
        }
        if ((i & 2) != 0) {
            bool2 = configInfo.enablePhotoSolving;
        }
        return configInfo.copy(bool, bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnableGrayMode() {
        return this.enableGrayMode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getEnablePhotoSolving() {
        return this.enablePhotoSolving;
    }

    @NotNull
    public final ConfigInfo copy(@Nullable Boolean enableGrayMode, @Nullable Boolean enablePhotoSolving) {
        return new ConfigInfo(enableGrayMode, enablePhotoSolving);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigInfo)) {
            return false;
        }
        ConfigInfo configInfo = (ConfigInfo) other;
        return Intrinsics.areEqual(this.enableGrayMode, configInfo.enableGrayMode) && Intrinsics.areEqual(this.enablePhotoSolving, configInfo.enablePhotoSolving);
    }

    public int hashCode() {
        Boolean bool = this.enableGrayMode;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.enablePhotoSolving;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ConfigInfo(enableGrayMode=" + this.enableGrayMode + ", enablePhotoSolving=" + this.enablePhotoSolving + DinamicTokenizer.TokenRPR;
    }

    public ConfigInfo(@Nullable Boolean bool, @Nullable Boolean bool2) {
        this.enableGrayMode = bool;
        this.enablePhotoSolving = bool2;
    }

    @Nullable
    public final Boolean getEnableGrayMode() {
        return this.enableGrayMode;
    }

    @Nullable
    public final Boolean getEnablePhotoSolving() {
        return this.enablePhotoSolving;
    }
}
