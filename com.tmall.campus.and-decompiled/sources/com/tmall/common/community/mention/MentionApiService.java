package com.tmall.common.community.mention;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.http.API;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MentionApiService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H'¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/common/community/mention/MentionApiService;", "", "getMentionUserList", "Lcom/tmall/campus/apicenter/APICall;", "Lcom/tmall/common/community/mention/MentionUserListResult;", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface MentionApiService {
    @API(value = "mtop.tmall.campus.content.mention.user.list", version = "1.0")
    @Nullable
    APICall<MentionUserListResult> getMentionUserList();
}
