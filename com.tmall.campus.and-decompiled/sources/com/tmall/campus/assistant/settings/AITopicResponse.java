package com.tmall.campus.assistant.settings;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AITopicResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B1\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u001b\u0010\u000e\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00032\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/assistant/settings/AITopicResponse;", "", "sceneTopicMap", "", "", "Lcom/tmall/campus/assistant/settings/AITopicResponse$TopicInfoList;", "topicGroups", "", "Lcom/tmall/campus/assistant/settings/AITopicResponse$TopicGroup;", "(Ljava/util/Map;Ljava/util/List;)V", "getSceneTopicMap", "()Ljava/util/Map;", "getTopicGroups", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "TopicGroup", "TopicInfoList", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AITopicResponse {

    @Nullable
    private final Map<String, TopicInfoList> sceneTopicMap;

    @Nullable
    private final List<TopicGroup> topicGroups;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AITopicResponse copy$default(AITopicResponse aITopicResponse, Map map, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            map = aITopicResponse.sceneTopicMap;
        }
        if ((i & 2) != 0) {
            list = aITopicResponse.topicGroups;
        }
        return aITopicResponse.copy(map, list);
    }

    @Nullable
    public final Map<String, TopicInfoList> component1() {
        return this.sceneTopicMap;
    }

    @Nullable
    public final List<TopicGroup> component2() {
        return this.topicGroups;
    }

    @NotNull
    public final AITopicResponse copy(@Nullable Map<String, TopicInfoList> sceneTopicMap, @Nullable List<TopicGroup> topicGroups) {
        return new AITopicResponse(sceneTopicMap, topicGroups);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AITopicResponse)) {
            return false;
        }
        AITopicResponse aITopicResponse = (AITopicResponse) other;
        return Intrinsics.areEqual(this.sceneTopicMap, aITopicResponse.sceneTopicMap) && Intrinsics.areEqual(this.topicGroups, aITopicResponse.topicGroups);
    }

    public int hashCode() {
        Map<String, TopicInfoList> map = this.sceneTopicMap;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<TopicGroup> list = this.topicGroups;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AITopicResponse(sceneTopicMap=" + this.sceneTopicMap + ", topicGroups=" + this.topicGroups + DinamicTokenizer.TokenRPR;
    }

    public AITopicResponse(@Nullable Map<String, TopicInfoList> map, @Nullable List<TopicGroup> list) {
        this.sceneTopicMap = map;
        this.topicGroups = list;
    }

    @Nullable
    public final Map<String, TopicInfoList> getSceneTopicMap() {
        return this.sceneTopicMap;
    }

    @Nullable
    public final List<TopicGroup> getTopicGroups() {
        return this.topicGroups;
    }

    /* JADX INFO: compiled from: AITopicResponse.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/assistant/settings/AITopicResponse$TopicGroup;", "", "groupName", "", "topics", "", "Lcom/tmall/campus/assistant/settings/TopicInfo;", "(Ljava/lang/String;Ljava/util/List;)V", "getGroupName", "()Ljava/lang/String;", "getTopics", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class TopicGroup {

        @Nullable
        private final String groupName;

        @Nullable
        private final List<TopicInfo> topics;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TopicGroup copy$default(TopicGroup topicGroup, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = topicGroup.groupName;
            }
            if ((i & 2) != 0) {
                list = topicGroup.topics;
            }
            return topicGroup.copy(str, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGroupName() {
            return this.groupName;
        }

        @Nullable
        public final List<TopicInfo> component2() {
            return this.topics;
        }

        @NotNull
        public final TopicGroup copy(@Nullable String groupName, @Nullable List<TopicInfo> topics) {
            return new TopicGroup(groupName, topics);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TopicGroup)) {
                return false;
            }
            TopicGroup topicGroup = (TopicGroup) other;
            return Intrinsics.areEqual(this.groupName, topicGroup.groupName) && Intrinsics.areEqual(this.topics, topicGroup.topics);
        }

        public int hashCode() {
            String str = this.groupName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<TopicInfo> list = this.topics;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TopicGroup(groupName=" + this.groupName + ", topics=" + this.topics + DinamicTokenizer.TokenRPR;
        }

        public TopicGroup(@Nullable String str, @Nullable List<TopicInfo> list) {
            this.groupName = str;
            this.topics = list;
        }

        @Nullable
        public final String getGroupName() {
            return this.groupName;
        }

        @Nullable
        public final List<TopicInfo> getTopics() {
            return this.topics;
        }
    }

    /* JADX INFO: compiled from: AITopicResponse.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0005¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/assistant/settings/AITopicResponse$TopicInfoList;", "Ljava/util/ArrayList;", "Lcom/tmall/campus/assistant/settings/TopicInfo;", "Lkotlin/collections/ArrayList;", "()V", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class TopicInfoList extends ArrayList<TopicInfo> {
        public /* bridge */ boolean contains(TopicInfo topicInfo) {
            return super.contains((Object) topicInfo);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof TopicInfo) {
                return contains((TopicInfo) obj);
            }
            return false;
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ int indexOf(TopicInfo topicInfo) {
            return super.indexOf((Object) topicInfo);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof TopicInfo) {
                return indexOf((TopicInfo) obj);
            }
            return -1;
        }

        public /* bridge */ int lastIndexOf(TopicInfo topicInfo) {
            return super.lastIndexOf((Object) topicInfo);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof TopicInfo) {
                return lastIndexOf((TopicInfo) obj);
            }
            return -1;
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public final /* bridge */ TopicInfo remove(int i) {
            return removeAt(i);
        }

        public /* bridge */ boolean remove(TopicInfo topicInfo) {
            return super.remove((Object) topicInfo);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean remove(Object obj) {
            if (obj instanceof TopicInfo) {
                return remove((TopicInfo) obj);
            }
            return false;
        }

        public /* bridge */ TopicInfo removeAt(int i) {
            return (TopicInfo) super.remove(i);
        }

        @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ int size() {
            return getSize();
        }
    }
}
