package com.tmall.common.community.mention;

import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.MtopResponseExtensionsKt;
import com.tmall.campus.apicenter.bean.BaseResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MentionRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H\u0086@¢\u0006\u0002\u0010\tR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m86443d2 = {"Lcom/tmall/common/community/mention/MentionRepository;", "", "()V", "mentionApiService", "Lcom/tmall/common/community/mention/MentionApiService;", "kotlin.jvm.PlatformType", "getMentionUserList", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/common/community/mention/MentionUserListResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MentionRepository {

    @NotNull
    public static final MentionRepository INSTANCE = new MentionRepository();
    public static final MentionApiService mentionApiService = (MentionApiService) APICenter.get().create(MentionApiService.class);

    @Nullable
    public final Object getMentionUserList(@NotNull Continuation<? super BaseResponse<MentionUserListResult>> continuation) {
        APICall<MentionUserListResult> mentionUserList = mentionApiService.getMentionUserList();
        if (mentionUserList == null) {
            return null;
        }
        Object objExecuteImpl = MtopResponseExtensionsKt.executeImpl(mentionUserList, continuation);
        return objExecuteImpl == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecuteImpl : (BaseResponse) objExecuteImpl;
    }
}
