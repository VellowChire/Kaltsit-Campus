package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SchoolToolsRightInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JM\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\bHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/SchoolToolsRightInfo;", "", "title", "", "iconUrl", "name", "jumpUrl", "type", "", "tag", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getIconUrl", "()Ljava/lang/String;", "getJumpUrl", "getName", "getTag", "getTitle", "getType", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SchoolToolsRightInfo {

    @Nullable
    private final String iconUrl;

    @Nullable
    private final String jumpUrl;

    @Nullable
    private final String name;

    @NotNull
    private final String tag;

    @Nullable
    private final String title;
    private final int type;

    public static /* synthetic */ SchoolToolsRightInfo copy$default(SchoolToolsRightInfo schoolToolsRightInfo, String str, String str2, String str3, String str4, int i, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = schoolToolsRightInfo.title;
        }
        if ((i2 & 2) != 0) {
            str2 = schoolToolsRightInfo.iconUrl;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            str3 = schoolToolsRightInfo.name;
        }
        String str7 = str3;
        if ((i2 & 8) != 0) {
            str4 = schoolToolsRightInfo.jumpUrl;
        }
        String str8 = str4;
        if ((i2 & 16) != 0) {
            i = schoolToolsRightInfo.type;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            str5 = schoolToolsRightInfo.tag;
        }
        return schoolToolsRightInfo.copy(str, str6, str7, str8, i3, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    public final SchoolToolsRightInfo copy(@Nullable String title, @Nullable String iconUrl, @Nullable String name, @Nullable String jumpUrl, int type, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new SchoolToolsRightInfo(title, iconUrl, name, jumpUrl, type, tag);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SchoolToolsRightInfo)) {
            return false;
        }
        SchoolToolsRightInfo schoolToolsRightInfo = (SchoolToolsRightInfo) other;
        return Intrinsics.areEqual(this.title, schoolToolsRightInfo.title) && Intrinsics.areEqual(this.iconUrl, schoolToolsRightInfo.iconUrl) && Intrinsics.areEqual(this.name, schoolToolsRightInfo.name) && Intrinsics.areEqual(this.jumpUrl, schoolToolsRightInfo.jumpUrl) && this.type == schoolToolsRightInfo.type && Intrinsics.areEqual(this.tag, schoolToolsRightInfo.tag);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.iconUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.jumpUrl;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Integer.hashCode(this.type)) * 31) + this.tag.hashCode();
    }

    @NotNull
    public String toString() {
        return "SchoolToolsRightInfo(title=" + this.title + ", iconUrl=" + this.iconUrl + ", name=" + this.name + ", jumpUrl=" + this.jumpUrl + ", type=" + this.type + ", tag=" + this.tag + DinamicTokenizer.TokenRPR;
    }

    public SchoolToolsRightInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.title = str;
        this.iconUrl = str2;
        this.name = str3;
        this.jumpUrl = str4;
        this.type = i;
        this.tag = tag;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final int getType() {
        return this.type;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }
}
