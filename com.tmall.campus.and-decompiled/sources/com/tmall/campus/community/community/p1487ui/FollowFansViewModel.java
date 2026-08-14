package com.tmall.campus.community.community.p1487ui;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.community.api.CommunityRepository;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.bean.FollowedUser;
import com.tmall.campus.p1499ui.bean.FollowedUserResponse;
import com.tmall.campus.user.UserCenter;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FollowFansViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b&\u0010'J,\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\f\u0010\u000bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R%\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a0\u00198\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR(\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010$R\u0018\u0010%\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0014¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/FollowFansViewModel;", "Landroidx/lifecycle/ViewModel;", "", "pageNum", "", "followedType", "pageSize", "", "getFollowOrFans", "(ILjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadFirstPage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadNextPage", "curPage", "I", "getCurPage", "()I", "setCurPage", "(I)V", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/ui/bean/FollowedUserResponse;", "followedUserResponse", "Landroidx/lifecycle/MutableLiveData;", "getFollowedUserResponse", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "loadState", "getLoadState", "setLoadState", "(Landroidx/lifecycle/MutableLiveData;)V", "pageCursor", "<init>", "()V", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class FollowFansViewModel extends ViewModel {
    public int curPage;

    @Nullable
    public String pageCursor;

    @NotNull
    public String type = "FOLLOW";

    @NotNull
    public final MutableLiveData<BaseResponse<FollowedUserResponse>> followedUserResponse = new MutableLiveData<>();

    @NotNull
    public MutableLiveData<LoadState> loadState = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.FollowFansViewModel$getFollowOrFans$1 */
    /* JADX INFO: compiled from: FollowFansViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.FollowFansViewModel", m86453f = "FollowFansViewModel.kt", m86454i = {0, 0, 0, 1, 1}, m86455l = {28, 28}, m86456m = "getFollowOrFans", m86457n = {"this", "followedType", "pageNum", "this", "pageNum"}, m86458s = {"L$0", "L$1", "I$0", "L$0", "I$0"})
    public static final class C216271 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C216271(Continuation<? super C216271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FollowFansViewModel.this.getFollowOrFans(0, null, 0, this);
        }
    }

    public final int getCurPage() {
        return this.curPage;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<FollowedUserResponse>> getFollowedUserResponse() {
        return this.followedUserResponse;
    }

    @NotNull
    public final MutableLiveData<LoadState> getLoadState() {
        return this.loadState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getFollowOrFans(int i, String str, int i2, Continuation<? super Unit> continuation) {
        C216271 c216271;
        String str2;
        int i3;
        FollowFansViewModel followFansViewModel;
        int i4;
        CommunityRepository communityRepository;
        BaseResponse<FollowedUserResponse> baseResponse;
        List<FollowedUser> list;
        if (continuation instanceof C216271) {
            c216271 = (C216271) continuation;
            int i5 = c216271.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c216271.label = i5 - Integer.MIN_VALUE;
            } else {
                c216271 = new C216271(continuation);
            }
        }
        C216271 c2162712 = c216271;
        Object followOrFans = c2162712.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = c2162712.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(followOrFans);
            if (i <= 1) {
                this.pageCursor = null;
            }
            CommunityRepository communityRepository2 = CommunityRepository.INSTANCE;
            UserCenter userCenter = UserCenter.INSTANCE;
            c2162712.L$0 = this;
            c2162712.L$1 = str;
            c2162712.L$2 = communityRepository2;
            c2162712.I$0 = i;
            c2162712.I$1 = i;
            c2162712.I$2 = i2;
            c2162712.label = 1;
            Object uid = userCenter.getUID(c2162712);
            if (uid == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            i3 = i2;
            followFansViewModel = this;
            i4 = i;
            communityRepository = communityRepository2;
            followOrFans = uid;
        } else {
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = c2162712.I$0;
                followFansViewModel = (FollowFansViewModel) c2162712.L$0;
                ResultKt.throwOnFailure(followOrFans);
                baseResponse = (BaseResponse) followOrFans;
                if (baseResponse != null || !baseResponse.getIsSuccessful()) {
                    if (followFansViewModel.curPage != 0) {
                        followFansViewModel.loadState.postValue(new LoadState.Error(new Exception(baseResponse != null ? baseResponse.getMessage() : null)));
                    }
                    return Unit.INSTANCE;
                }
                followFansViewModel.curPage = i;
                FollowedUserResponse data = baseResponse.getData();
                followFansViewModel.pageCursor = data != null ? data.getPageCursor() : null;
                followFansViewModel.followedUserResponse.postValue(baseResponse);
                FollowedUserResponse data2 = baseResponse.getData();
                if (data2 != null && (list = data2.getList()) != null && list.size() >= 20) {
                    followFansViewModel.loadState.postValue(new LoadState.NotLoading(false));
                } else {
                    followFansViewModel.loadState.postValue(new LoadState.NotLoading(true));
                }
                return Unit.INSTANCE;
            }
            int i7 = c2162712.I$2;
            int i8 = c2162712.I$1;
            int i9 = c2162712.I$0;
            communityRepository = (CommunityRepository) c2162712.L$2;
            String str3 = (String) c2162712.L$1;
            FollowFansViewModel followFansViewModel2 = (FollowFansViewModel) c2162712.L$0;
            ResultKt.throwOnFailure(followOrFans);
            str2 = str3;
            i3 = i7;
            i4 = i8;
            i = i9;
            followFansViewModel = followFansViewModel2;
        }
        String str4 = followFansViewModel.pageCursor;
        c2162712.L$0 = followFansViewModel;
        c2162712.L$1 = null;
        c2162712.L$2 = null;
        c2162712.I$0 = i;
        c2162712.label = 2;
        followOrFans = communityRepository.getFollowOrFans(i4, i3, (String) followOrFans, str2, str4, c2162712);
        if (followOrFans == coroutine_suspended) {
            return coroutine_suspended;
        }
        baseResponse = (BaseResponse) followOrFans;
        if (baseResponse != null) {
        }
        if (followFansViewModel.curPage != 0) {
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object getFollowOrFans$default(FollowFansViewModel followFansViewModel, int i, String str, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = followFansViewModel.type;
        }
        if ((i3 & 4) != 0) {
            i2 = 20;
        }
        return followFansViewModel.getFollowOrFans(i, str, i2, continuation);
    }

    @Nullable
    public final Object loadFirstPage(@NotNull Continuation<? super Unit> continuation) {
        this.curPage = 0;
        Object followOrFans$default = getFollowOrFans$default(this, 1, null, 0, continuation, 6, null);
        return followOrFans$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? followOrFans$default : Unit.INSTANCE;
    }

    @Nullable
    public final Object loadNextPage(@NotNull Continuation<? super Unit> continuation) {
        Object followOrFans$default = getFollowOrFans$default(this, this.curPage + 1, null, 0, continuation, 6, null);
        return followOrFans$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? followOrFans$default : Unit.INSTANCE;
    }
}
