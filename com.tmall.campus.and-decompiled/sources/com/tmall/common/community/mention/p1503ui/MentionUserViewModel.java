package com.tmall.common.community.mention.p1503ui;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.common.community.mention.MentionRepository;
import com.tmall.common.community.mention.MentionUserInfo;
import com.tmall.common.community.mention.MentionUserListResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MentionUserViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fR#\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\r"}, m86443d2 = {"Lcom/tmall/common/community/mention/ui/MentionUserViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "mentionUserList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "", "Lcom/tmall/common/community/mention/MentionUserInfo;", "getMentionUserList", "()Landroidx/lifecycle/MutableLiveData;", "loadMentionUsers", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MentionUserViewModel extends ViewModel {

    @NotNull
    public final MutableLiveData<BaseResponse<List<MentionUserInfo>>> mentionUserList = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.common.community.mention.ui.MentionUserViewModel$loadMentionUsers$1 */
    /* JADX INFO: compiled from: MentionUserViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.common.community.mention.ui.MentionUserViewModel", m86453f = "MentionUserViewModel.kt", m86454i = {0}, m86455l = {14}, m86456m = "loadMentionUsers", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C231271 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C231271(Continuation<? super C231271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MentionUserViewModel.this.loadMentionUsers(this);
        }
    }

    @NotNull
    public final MutableLiveData<BaseResponse<List<MentionUserInfo>>> getMentionUserList() {
        return this.mentionUserList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadMentionUsers(@NotNull Continuation<? super Unit> continuation) {
        C231271 c231271;
        MentionUserViewModel mentionUserViewModel;
        List<MentionUserInfo> listEmptyList;
        if (continuation instanceof C231271) {
            c231271 = (C231271) continuation;
            int i = c231271.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c231271.label = i - Integer.MIN_VALUE;
            } else {
                c231271 = new C231271(continuation);
            }
        }
        Object mentionUserList = c231271.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c231271.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(mentionUserList);
            MentionRepository mentionRepository = MentionRepository.INSTANCE;
            c231271.L$0 = this;
            c231271.label = 1;
            mentionUserList = mentionRepository.getMentionUserList(c231271);
            if (mentionUserList == coroutine_suspended) {
                return coroutine_suspended;
            }
            mentionUserViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mentionUserViewModel = (MentionUserViewModel) c231271.L$0;
            ResultKt.throwOnFailure(mentionUserList);
        }
        BaseResponse baseResponse = (BaseResponse) mentionUserList;
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            MentionUserListResult mentionUserListResult = (MentionUserListResult) baseResponse.getData();
            if (mentionUserListResult == null || (listEmptyList = mentionUserListResult.getUsers()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            mentionUserViewModel.mentionUserList.postValue(new BaseResponse<>(baseResponse.getCode(), baseResponse.getMessage(), listEmptyList, false, 8, null));
        } else {
            mentionUserViewModel.mentionUserList.postValue(new BaseResponse<>(baseResponse != null ? baseResponse.getCode() : null, baseResponse != null ? baseResponse.getMessage() : null, null, false, 8, null));
        }
        return Unit.INSTANCE;
    }
}
