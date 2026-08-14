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
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J5\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/assistant/settings/SceneInfo;", "", "sectionTitle", "", "sectionIcon", "topics", "", "Lcom/tmall/campus/assistant/settings/TopicInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getSectionIcon", "()Ljava/lang/String;", "getSectionTitle", "getTopics", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SceneInfo {

    @Nullable
    private final String sectionIcon;

    @Nullable
    private final String sectionTitle;

    @Nullable
    private final List<TopicInfo> topics;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SceneInfo copy$default(SceneInfo sceneInfo, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sceneInfo.sectionTitle;
        }
        if ((i & 2) != 0) {
            str2 = sceneInfo.sectionIcon;
        }
        if ((i & 4) != 0) {
            list = sceneInfo.topics;
        }
        return sceneInfo.copy(str, str2, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSectionTitle() {
        return this.sectionTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSectionIcon() {
        return this.sectionIcon;
    }

    @Nullable
    public final List<TopicInfo> component3() {
        return this.topics;
    }

    @NotNull
    public final SceneInfo copy(@Nullable String sectionTitle, @Nullable String sectionIcon, @Nullable List<TopicInfo> topics) {
        return new SceneInfo(sectionTitle, sectionIcon, topics);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SceneInfo)) {
            return false;
        }
        SceneInfo sceneInfo = (SceneInfo) other;
        return Intrinsics.areEqual(this.sectionTitle, sceneInfo.sectionTitle) && Intrinsics.areEqual(this.sectionIcon, sceneInfo.sectionIcon) && Intrinsics.areEqual(this.topics, sceneInfo.topics);
    }

    public int hashCode() {
        String str = this.sectionTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sectionIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<TopicInfo> list = this.topics;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SceneInfo(sectionTitle=" + this.sectionTitle + ", sectionIcon=" + this.sectionIcon + ", topics=" + this.topics + DinamicTokenizer.TokenRPR;
    }

    public SceneInfo(@Nullable String str, @Nullable String str2, @Nullable List<TopicInfo> list) {
        this.sectionTitle = str;
        this.sectionIcon = str2;
        this.topics = list;
    }

    @Nullable
    public final String getSectionTitle() {
        return this.sectionTitle;
    }

    @Nullable
    public final String getSectionIcon() {
        return this.sectionIcon;
    }

    @Nullable
    public final List<TopicInfo> getTopics() {
        return this.topics;
    }
}
