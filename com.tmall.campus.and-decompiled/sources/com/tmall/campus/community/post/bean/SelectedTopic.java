package com.tmall.campus.community.post.bean;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.post.config.ConfigInfo;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SelectedTopic.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R4\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/SelectedTopic;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;", "topic", "Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;", "getTopic", "()Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;", "setTopic", "(Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;)V", "Lkotlin/Triple;", "indexTriple", "Lkotlin/Triple;", "getIndexTriple", "()Lkotlin/Triple;", "setIndexTriple", "(Lkotlin/Triple;)V", "<init>", "(Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;Lkotlin/Triple;)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class SelectedTopic {

    @NotNull
    public Triple<Integer, Integer, Integer> indexTriple;

    @NotNull
    public ConfigInfo.TopicInfo topic;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedTopic)) {
            return false;
        }
        SelectedTopic selectedTopic = (SelectedTopic) other;
        return Intrinsics.areEqual(this.topic, selectedTopic.topic) && Intrinsics.areEqual(this.indexTriple, selectedTopic.indexTriple);
    }

    public int hashCode() {
        return (this.topic.hashCode() * 31) + this.indexTriple.hashCode();
    }

    @NotNull
    public String toString() {
        return "SelectedTopic(topic=" + this.topic + ", indexTriple=" + this.indexTriple + DinamicTokenizer.TokenRPR;
    }

    public SelectedTopic(@NotNull ConfigInfo.TopicInfo topic, @NotNull Triple<Integer, Integer, Integer> indexTriple) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(indexTriple, "indexTriple");
        this.topic = topic;
        this.indexTriple = indexTriple;
    }

    @NotNull
    public final ConfigInfo.TopicInfo getTopic() {
        return this.topic;
    }

    @NotNull
    public final Triple<Integer, Integer, Integer> getIndexTriple() {
        return this.indexTriple;
    }

    public final void setIndexTriple(@NotNull Triple<Integer, Integer, Integer> triple) {
        Intrinsics.checkNotNullParameter(triple, "<set-?>");
        this.indexTriple = triple;
    }
}
