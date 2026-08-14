package com.tmall.campus.assistant.settings;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIConfigResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0013\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jj\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0004\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/assistant/settings/PageInfo;", "", "pattern", "", "isRegex", "", "scene", "showWindow", "perceptible", "interceptedApis", "", "description", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getInterceptedApis", "()Ljava/util/List;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPattern", "getPerceptible", "getScene", "getShowWindow", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;)Lcom/tmall/campus/assistant/settings/PageInfo;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PageInfo {

    @Nullable
    private final String description;

    @Nullable
    private final List<String> interceptedApis;

    @Nullable
    private final Boolean isRegex;

    @Nullable
    private final String pattern;

    @Nullable
    private final Boolean perceptible;

    @Nullable
    private final String scene;

    @Nullable
    private final Boolean showWindow;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PageInfo copy$default(PageInfo pageInfo, String str, Boolean bool, String str2, Boolean bool2, Boolean bool3, List list, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pageInfo.pattern;
        }
        if ((i & 2) != 0) {
            bool = pageInfo.isRegex;
        }
        Boolean bool4 = bool;
        if ((i & 4) != 0) {
            str2 = pageInfo.scene;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            bool2 = pageInfo.showWindow;
        }
        Boolean bool5 = bool2;
        if ((i & 16) != 0) {
            bool3 = pageInfo.perceptible;
        }
        Boolean bool6 = bool3;
        if ((i & 32) != 0) {
            list = pageInfo.interceptedApis;
        }
        List list2 = list;
        if ((i & 64) != 0) {
            str3 = pageInfo.description;
        }
        return pageInfo.copy(str, bool4, str4, bool5, bool6, list2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPattern() {
        return this.pattern;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsRegex() {
        return this.isRegex;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScene() {
        return this.scene;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getShowWindow() {
        return this.showWindow;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getPerceptible() {
        return this.perceptible;
    }

    @Nullable
    public final List<String> component6() {
        return this.interceptedApis;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final PageInfo copy(@Nullable String pattern, @Nullable Boolean isRegex, @Nullable String scene, @Nullable Boolean showWindow, @Nullable Boolean perceptible, @Nullable List<String> interceptedApis, @Nullable String description) {
        return new PageInfo(pattern, isRegex, scene, showWindow, perceptible, interceptedApis, description);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageInfo)) {
            return false;
        }
        PageInfo pageInfo = (PageInfo) other;
        return Intrinsics.areEqual(this.pattern, pageInfo.pattern) && Intrinsics.areEqual(this.isRegex, pageInfo.isRegex) && Intrinsics.areEqual(this.scene, pageInfo.scene) && Intrinsics.areEqual(this.showWindow, pageInfo.showWindow) && Intrinsics.areEqual(this.perceptible, pageInfo.perceptible) && Intrinsics.areEqual(this.interceptedApis, pageInfo.interceptedApis) && Intrinsics.areEqual(this.description, pageInfo.description);
    }

    public int hashCode() {
        String str = this.pattern;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isRegex;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.scene;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.showWindow;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.perceptible;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        List<String> list = this.interceptedApis;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.description;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PageInfo(pattern=" + this.pattern + ", isRegex=" + this.isRegex + ", scene=" + this.scene + ", showWindow=" + this.showWindow + ", perceptible=" + this.perceptible + ", interceptedApis=" + this.interceptedApis + ", description=" + this.description + DinamicTokenizer.TokenRPR;
    }

    public PageInfo(@Nullable String str, @Nullable Boolean bool, @Nullable String str2, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable List<String> list, @Nullable String str3) {
        this.pattern = str;
        this.isRegex = bool;
        this.scene = str2;
        this.showWindow = bool2;
        this.perceptible = bool3;
        this.interceptedApis = list;
        this.description = str3;
    }

    @Nullable
    public final String getPattern() {
        return this.pattern;
    }

    @Nullable
    public final Boolean isRegex() {
        return this.isRegex;
    }

    @Nullable
    public final String getScene() {
        return this.scene;
    }

    @Nullable
    public final Boolean getShowWindow() {
        return this.showWindow;
    }

    @Nullable
    public final Boolean getPerceptible() {
        return this.perceptible;
    }

    @Nullable
    public final List<String> getInterceptedApis() {
        return this.interceptedApis;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }
}
