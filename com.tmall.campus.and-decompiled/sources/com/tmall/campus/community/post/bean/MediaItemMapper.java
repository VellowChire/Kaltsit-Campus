package com.tmall.campus.community.post.bean;

import com.tmall.campus.community.post.bean.CustomPostLocalRequest;
import com.tmall.campus.utils.BaseMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MediaItemMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/MediaItemMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$MediaItem;", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest$MediaItemWithIndex;", "()V", "transform", "data", "index", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MediaItemMapper extends BaseMapper<CustomPostLocalRequest.MediaItem, CustomPostLocalRequest.MediaItemWithIndex> {
    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    public CustomPostLocalRequest.MediaItem transform(@NotNull CustomPostLocalRequest.MediaItemWithIndex data, int index) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new CustomPostLocalRequest.MediaItem(data.getType(), data.getImgKey(), data.getWidth(), data.getHeight(), data.getVidKey(), data.getVidInfo());
    }
}
