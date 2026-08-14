package com.tmall.campus.and.main.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShortcutConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/and/main/bean/ShortcutConfig;", "", "shortcuts", "", "Lcom/tmall/campus/and/main/bean/ShortcutConfig$ShortcutItem;", "(Ljava/util/List;)V", "getShortcuts", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "ShortcutItem", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ShortcutConfig {

    @Nullable
    private final List<ShortcutItem> shortcuts;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShortcutConfig copy$default(ShortcutConfig shortcutConfig, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = shortcutConfig.shortcuts;
        }
        return shortcutConfig.copy(list);
    }

    @Nullable
    public final List<ShortcutItem> component1() {
        return this.shortcuts;
    }

    @NotNull
    public final ShortcutConfig copy(@Nullable List<ShortcutItem> shortcuts) {
        return new ShortcutConfig(shortcuts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ShortcutConfig) && Intrinsics.areEqual(this.shortcuts, ((ShortcutConfig) other).shortcuts);
    }

    public int hashCode() {
        List<ShortcutItem> list = this.shortcuts;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShortcutConfig(shortcuts=" + this.shortcuts + DinamicTokenizer.TokenRPR;
    }

    public ShortcutConfig(@Nullable List<ShortcutItem> list) {
        this.shortcuts = list;
    }

    @Nullable
    public final List<ShortcutItem> getShortcuts() {
        return this.shortcuts;
    }

    /* JADX INFO: compiled from: ShortcutConfig.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JU\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/and/main/bean/ShortcutConfig$ShortcutItem;", "", "id", "", "shortLabel", "longLabel", "iconUrl", "iconRes", "targetPath", "enabled", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getEnabled", "()Z", "getIconRes", "()Ljava/lang/String;", "getIconUrl", "getId", "getLongLabel", "getShortLabel", "getTargetPath", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ShortcutItem {
        private final boolean enabled;

        @Nullable
        private final String iconRes;

        @Nullable
        private final String iconUrl;

        @NotNull
        private final String id;

        @Nullable
        private final String longLabel;

        @NotNull
        private final String shortLabel;

        @NotNull
        private final String targetPath;

        public static /* synthetic */ ShortcutItem copy$default(ShortcutItem shortcutItem, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = shortcutItem.id;
            }
            if ((i & 2) != 0) {
                str2 = shortcutItem.shortLabel;
            }
            String str7 = str2;
            if ((i & 4) != 0) {
                str3 = shortcutItem.longLabel;
            }
            String str8 = str3;
            if ((i & 8) != 0) {
                str4 = shortcutItem.iconUrl;
            }
            String str9 = str4;
            if ((i & 16) != 0) {
                str5 = shortcutItem.iconRes;
            }
            String str10 = str5;
            if ((i & 32) != 0) {
                str6 = shortcutItem.targetPath;
            }
            String str11 = str6;
            if ((i & 64) != 0) {
                z = shortcutItem.enabled;
            }
            return shortcutItem.copy(str, str7, str8, str9, str10, str11, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getShortLabel() {
            return this.shortLabel;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLongLabel() {
            return this.longLabel;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getIconUrl() {
            return this.iconUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getIconRes() {
            return this.iconRes;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTargetPath() {
            return this.targetPath;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        @NotNull
        public final ShortcutItem copy(@NotNull String id, @NotNull String shortLabel, @Nullable String longLabel, @Nullable String iconUrl, @Nullable String iconRes, @NotNull String targetPath, boolean enabled) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(shortLabel, "shortLabel");
            Intrinsics.checkNotNullParameter(targetPath, "targetPath");
            return new ShortcutItem(id, shortLabel, longLabel, iconUrl, iconRes, targetPath, enabled);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShortcutItem)) {
                return false;
            }
            ShortcutItem shortcutItem = (ShortcutItem) other;
            return Intrinsics.areEqual(this.id, shortcutItem.id) && Intrinsics.areEqual(this.shortLabel, shortcutItem.shortLabel) && Intrinsics.areEqual(this.longLabel, shortcutItem.longLabel) && Intrinsics.areEqual(this.iconUrl, shortcutItem.iconUrl) && Intrinsics.areEqual(this.iconRes, shortcutItem.iconRes) && Intrinsics.areEqual(this.targetPath, shortcutItem.targetPath) && this.enabled == shortcutItem.enabled;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.shortLabel.hashCode()) * 31;
            String str = this.longLabel;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.iconUrl;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.iconRes;
            return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.targetPath.hashCode()) * 31) + Boolean.hashCode(this.enabled);
        }

        @NotNull
        public String toString() {
            return "ShortcutItem(id=" + this.id + ", shortLabel=" + this.shortLabel + ", longLabel=" + this.longLabel + ", iconUrl=" + this.iconUrl + ", iconRes=" + this.iconRes + ", targetPath=" + this.targetPath + ", enabled=" + this.enabled + DinamicTokenizer.TokenRPR;
        }

        public ShortcutItem(@NotNull String id, @NotNull String shortLabel, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String targetPath, boolean z) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(shortLabel, "shortLabel");
            Intrinsics.checkNotNullParameter(targetPath, "targetPath");
            this.id = id;
            this.shortLabel = shortLabel;
            this.longLabel = str;
            this.iconUrl = str2;
            this.iconRes = str3;
            this.targetPath = targetPath;
            this.enabled = z;
        }

        public /* synthetic */ ShortcutItem(String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, str5, str6, (i & 64) != 0 ? true : z);
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getShortLabel() {
            return this.shortLabel;
        }

        @Nullable
        public final String getLongLabel() {
            return this.longLabel;
        }

        @Nullable
        public final String getIconUrl() {
            return this.iconUrl;
        }

        @Nullable
        public final String getIconRes() {
            return this.iconRes;
        }

        @NotNull
        public final String getTargetPath() {
            return this.targetPath;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }
    }
}
