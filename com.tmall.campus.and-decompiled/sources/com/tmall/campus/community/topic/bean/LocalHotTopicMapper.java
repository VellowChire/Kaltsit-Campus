package com.tmall.campus.community.topic.bean;

import com.tmall.campus.community.topic.bean.PostHotTopic;
import com.tmall.campus.utils.BaseMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LocalHotTopicMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/LocalHotTopicMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "Lcom/tmall/campus/community/topic/bean/PostHotTopic$LocalHotTopic;", "Lcom/tmall/campus/community/topic/bean/HotTopic;", "()V", "transform", "data", "index", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LocalHotTopicMapper extends BaseMapper<PostHotTopic.LocalHotTopic, HotTopic> {
    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    public PostHotTopic.LocalHotTopic transform(@NotNull HotTopic data, int index) {
        Intrinsics.checkNotNullParameter(data, "data");
        String topicId = data.getTopicId();
        String topicName = data.getTopicName();
        String cornerPic = data.getCornerPic();
        String cornerHeight = data.getCornerHeight();
        Integer intOrNull = cornerHeight != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(cornerHeight) : null;
        String cornerWidth = data.getCornerWidth();
        Integer intOrNull2 = cornerWidth != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(cornerWidth) : null;
        String backgroundPic = data.getBackgroundPic();
        String priority = data.getPriority();
        Integer intOrNull3 = priority != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(priority) : null;
        String description = data.getDescription();
        String pv = data.getPv();
        Long longOrNull = pv != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(pv) : null;
        String uv = data.getUv();
        Long longOrNull2 = uv != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(uv) : null;
        String createTime = data.getCreateTime();
        return new PostHotTopic.LocalHotTopic(topicId, topicName, cornerPic, intOrNull, intOrNull2, backgroundPic, intOrNull3, description, longOrNull, longOrNull2, createTime != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(createTime) : null, data.getActType());
    }
}
