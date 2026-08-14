package com.tmall.campus.and.share.user.api;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import com.tmall.campus.apicenter.http.Field;
import com.tmall.campus.p1499ui.bean.FollowedUserResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JH\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0001\u0010\n\u001a\u00020\t2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\tH'¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/and/share/user/api/ShareApiService;", "", "getFollowOrFans", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/campus/ui/bean/FollowedUserResponse;", "pageNum", "", "pageSize", "havanaId", "", "followedType", "pageCursor", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface ShareApiService {
    @API(value = "mtop.tmall.campus.content.follow.followed.user.get", version = "1.0")
    @Nullable
    APICall<FollowedUserResponse> getFollowOrFans(@Field("pageNum") int pageNum, @Field("pageSize") int pageSize, @Field("havanaId") @Nullable String havanaId, @Field("followedType") @NotNull String followedType, @Field("pageCursor") @Nullable String pageCursor);
}
