package com.tmall.campus.assistant.settings;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIConfigResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000fJ\u001b\u0010\u001c\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0013\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0007HÆ\u0003Jv\u0010\"\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00032\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\fHÖ\u0001J\t\u0010'\u001a\u00020\u0004HÖ\u0001R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0018\u0010\u0014R#\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/assistant/settings/AIConfigResponse;", "", "scenes", "", "", "Lcom/tmall/campus/assistant/settings/SceneInfo;", "pages", "", "Lcom/tmall/campus/assistant/settings/PageInfo;", "enable", "", "feelStableTime", "", "refreshTime", "supportCards", "(Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFeelStableTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPages", "()Ljava/util/List;", "getRefreshTime", "getScenes", "()Ljava/util/Map;", "getSupportCards", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/Map;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/tmall/campus/assistant/settings/AIConfigResponse;", "equals", "other", "hashCode", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIConfigResponse {

    @Nullable
    private final Boolean enable;

    @Nullable
    private final Integer feelStableTime;

    @Nullable
    private final List<PageInfo> pages;

    @Nullable
    private final Integer refreshTime;

    @Nullable
    private final Map<String, SceneInfo> scenes;

    @Nullable
    private final List<String> supportCards;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AIConfigResponse copy$default(AIConfigResponse aIConfigResponse, Map map, List list, Boolean bool, Integer num, Integer num2, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            map = aIConfigResponse.scenes;
        }
        if ((i & 2) != 0) {
            list = aIConfigResponse.pages;
        }
        List list3 = list;
        if ((i & 4) != 0) {
            bool = aIConfigResponse.enable;
        }
        Boolean bool2 = bool;
        if ((i & 8) != 0) {
            num = aIConfigResponse.feelStableTime;
        }
        Integer num3 = num;
        if ((i & 16) != 0) {
            num2 = aIConfigResponse.refreshTime;
        }
        Integer num4 = num2;
        if ((i & 32) != 0) {
            list2 = aIConfigResponse.supportCards;
        }
        return aIConfigResponse.copy(map, list3, bool2, num3, num4, list2);
    }

    @Nullable
    public final Map<String, SceneInfo> component1() {
        return this.scenes;
    }

    @Nullable
    public final List<PageInfo> component2() {
        return this.pages;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getFeelStableTime() {
        return this.feelStableTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getRefreshTime() {
        return this.refreshTime;
    }

    @Nullable
    public final List<String> component6() {
        return this.supportCards;
    }

    @NotNull
    public final AIConfigResponse copy(@Nullable Map<String, SceneInfo> scenes, @Nullable List<PageInfo> pages, @Nullable Boolean enable, @Nullable Integer feelStableTime, @Nullable Integer refreshTime, @Nullable List<String> supportCards) {
        return new AIConfigResponse(scenes, pages, enable, feelStableTime, refreshTime, supportCards);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIConfigResponse)) {
            return false;
        }
        AIConfigResponse aIConfigResponse = (AIConfigResponse) other;
        return Intrinsics.areEqual(this.scenes, aIConfigResponse.scenes) && Intrinsics.areEqual(this.pages, aIConfigResponse.pages) && Intrinsics.areEqual(this.enable, aIConfigResponse.enable) && Intrinsics.areEqual(this.feelStableTime, aIConfigResponse.feelStableTime) && Intrinsics.areEqual(this.refreshTime, aIConfigResponse.refreshTime) && Intrinsics.areEqual(this.supportCards, aIConfigResponse.supportCards);
    }

    public int hashCode() {
        Map<String, SceneInfo> map = this.scenes;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<PageInfo> list = this.pages;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.enable;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.feelStableTime;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.refreshTime;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list2 = this.supportCards;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AIConfigResponse(scenes=" + this.scenes + ", pages=" + this.pages + ", enable=" + this.enable + ", feelStableTime=" + this.feelStableTime + ", refreshTime=" + this.refreshTime + ", supportCards=" + this.supportCards + DinamicTokenizer.TokenRPR;
    }

    public AIConfigResponse(@Nullable Map<String, SceneInfo> map, @Nullable List<PageInfo> list, @Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable List<String> list2) {
        this.scenes = map;
        this.pages = list;
        this.enable = bool;
        this.feelStableTime = num;
        this.refreshTime = num2;
        this.supportCards = list2;
    }

    @Nullable
    public final Map<String, SceneInfo> getScenes() {
        return this.scenes;
    }

    @Nullable
    public final List<PageInfo> getPages() {
        return this.pages;
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final Integer getFeelStableTime() {
        return this.feelStableTime;
    }

    @Nullable
    public final Integer getRefreshTime() {
        return this.refreshTime;
    }

    @Nullable
    public final List<String> getSupportCards() {
        return this.supportCards;
    }
}
