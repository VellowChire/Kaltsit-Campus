package com.tmall.campus.and.share.user;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.alibaba.fastjson.JSON;
import com.didi.drouter.api.DRouter;
import com.tmall.campus.and.share.user.api.ShareRepository;
import com.tmall.campus.and.share.user.api.ShareUser;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.bean.FollowedUser;
import com.tmall.campus.p1499ui.bean.FollowedUserResponse;
import com.tmall.campus.p1499ui.widget.dialog.IMessageProvider;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.route.bean.ExtUserInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserListViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 @2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b>\u0010?J\u0010\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0004J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000bJ,\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R%\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010+0*0)8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00060)8\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010/R(\u00103\u001a\b\u0012\u0004\u0012\u0002020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/\"\u0004\b5\u00106R\u0018\u00107\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010$R\u0016\u00109\u001a\u0004\u0018\u0001088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u0004\u0018\u00010;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006A"}, m86443d2 = {"Lcom/tmall/campus/and/share/user/UserListViewModel;", "Landroidx/lifecycle/ViewModel;", "", "loadFirstPage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadNextPage", "", "Lcom/tmall/campus/ui/bean/FollowedUser;", "followedUsers", "Lcom/tmall/campus/and/share/user/api/ShareUser;", "mapFollowedUsersToShareUsers", "(Ljava/util/List;)Ljava/util/List;", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "extUserInfos", "mapExtUserInfosToShareUsers", "", "pageNum", "", "followedType", "pageSize", "getFollowOrFans", "(ILjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecentUsers", "followedUser", "mapFollowedUserToShareUser", "(Lcom/tmall/campus/ui/bean/FollowedUser;)Lcom/tmall/campus/and/share/user/api/ShareUser;", "extUserInfo", "mapExtUserInfoToShareUser", "(Lcom/tmall/campus/route/bean/ExtUserInfo;)Lcom/tmall/campus/and/share/user/api/ShareUser;", "curPage", "I", "getCurPage", "()I", "setCurPage", "(I)V", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/ui/bean/FollowedUserResponse;", "followedUserResponse", "Landroidx/lifecycle/MutableLiveData;", "getFollowedUserResponse", "()Landroidx/lifecycle/MutableLiveData;", "recentUserResponse", "getRecentUserResponse", "Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "loadState", "getLoadState", "setLoadState", "(Landroidx/lifecycle/MutableLiveData;)V", "pageCursor", "Lcom/tmall/campus/route/IUserCenter;", "userCenterService", "Lcom/tmall/campus/route/IUserCenter;", "Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;", "messageProvider", "Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;", "<init>", "()V", "Companion", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nUserListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserListViewModel.kt\ncom/tmall/campus/and/share/user/UserListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1603#2,9:121\n1855#2:130\n1856#2:133\n1612#2:134\n1603#2,9:135\n1855#2:144\n1856#2:146\n1612#2:147\n1#3:131\n1#3:132\n1#3:145\n*S KotlinDebug\n*F\n+ 1 UserListViewModel.kt\ncom/tmall/campus/and/share/user/UserListViewModel\n*L\n94#1:121,9\n94#1:130\n94#1:133\n94#1:134\n100#1:135,9\n100#1:144\n100#1:146\n100#1:147\n94#1:132\n100#1:145\n*E\n"})
public final class UserListViewModel extends ViewModel {
    public int curPage;

    @Nullable
    public String pageCursor;

    @NotNull
    public String type = "FOLLOW";

    @NotNull
    public final MutableLiveData<BaseResponse<FollowedUserResponse>> followedUserResponse = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<ShareUser>> recentUserResponse = new MutableLiveData<>();

    @NotNull
    public MutableLiveData<LoadState> loadState = new MutableLiveData<>();

    @Nullable
    public final IUserCenter userCenterService = (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);

    @Nullable
    public final IMessageProvider messageProvider = (IMessageProvider) DRouter.build(IMessageProvider.class).getService(new Object[0]);

    /* JADX INFO: renamed from: com.tmall.campus.and.share.user.UserListViewModel$getFollowOrFans$1 */
    /* JADX INFO: compiled from: UserListViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.user.UserListViewModel", m86453f = "UserListViewModel.kt", m86454i = {0, 0, 0, 1, 1}, m86455l = {41, 41}, m86456m = "getFollowOrFans", m86457n = {"this", "followedType", "pageNum", "this", "pageNum"}, m86458s = {"L$0", "L$1", "I$0", "L$0", "I$0"})
    public static final class C213251 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C213251(Continuation<? super C213251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserListViewModel.this.getFollowOrFans(0, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.user.UserListViewModel$getRecentUsers$1 */
    /* JADX INFO: compiled from: UserListViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.user.UserListViewModel", m86453f = "UserListViewModel.kt", m86454i = {0}, m86455l = {69}, m86456m = "getRecentUsers", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C213261 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C213261(Continuation<? super C213261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserListViewModel.this.getRecentUsers(this);
        }
    }

    public final int getCurPage() {
        return this.curPage;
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
    public final MutableLiveData<List<ShareUser>> getRecentUserResponse() {
        return this.recentUserResponse;
    }

    @NotNull
    public final MutableLiveData<LoadState> getLoadState() {
        return this.loadState;
    }

    public static /* synthetic */ Object getFollowOrFans$default(UserListViewModel userListViewModel, int i, String str, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = userListViewModel.type;
        }
        if ((i3 & 4) != 0) {
            i2 = 20;
        }
        return userListViewModel.getFollowOrFans(i, str, i2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getFollowOrFans(int i, String str, int i2, Continuation<? super Unit> continuation) {
        C213251 c213251;
        ShareRepository shareRepository;
        String str2;
        int i3;
        String str3;
        UserListViewModel userListViewModel;
        int i4;
        UserListViewModel userListViewModel2;
        String str4;
        int i5;
        BaseResponse<FollowedUserResponse> baseResponse;
        List<FollowedUser> list;
        if (continuation instanceof C213251) {
            c213251 = (C213251) continuation;
            int i6 = c213251.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c213251.label = i6 - Integer.MIN_VALUE;
            } else {
                c213251 = new C213251(continuation);
            }
        }
        C213251 c2132512 = c213251;
        Object uid = c2132512.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c2132512.label;
        if (i7 == 0) {
            ResultKt.throwOnFailure(uid);
            if (i <= 1) {
                this.pageCursor = null;
            }
            shareRepository = ShareRepository.INSTANCE;
            IUserCenter iUserCenter = this.userCenterService;
            if (iUserCenter == null) {
                str2 = str;
                i3 = i2;
                str3 = null;
                userListViewModel = this;
                i4 = i;
                String str5 = userListViewModel.pageCursor;
                c2132512.L$0 = userListViewModel;
                c2132512.L$1 = null;
                c2132512.L$2 = null;
                c2132512.I$0 = i;
                c2132512.label = 2;
                uid = shareRepository.getFollowOrFans(i4, i3, str3, str2, str5, c2132512);
                if (uid == coroutine_suspended) {
                    return coroutine_suspended;
                }
                baseResponse = (BaseResponse) uid;
                if (baseResponse != null) {
                }
                if (userListViewModel.curPage != 0) {
                }
                return Unit.INSTANCE;
            }
            c2132512.L$0 = this;
            c2132512.L$1 = str;
            c2132512.L$2 = shareRepository;
            c2132512.I$0 = i;
            c2132512.I$1 = i;
            c2132512.I$2 = i2;
            c2132512.label = 1;
            uid = iUserCenter.getUID(c2132512);
            if (uid == coroutine_suspended) {
                return coroutine_suspended;
            }
            userListViewModel2 = this;
            str4 = str;
            i5 = i;
        } else {
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = c2132512.I$0;
                userListViewModel = (UserListViewModel) c2132512.L$0;
                ResultKt.throwOnFailure(uid);
                baseResponse = (BaseResponse) uid;
                if (baseResponse != null || !baseResponse.getIsSuccessful()) {
                    if (userListViewModel.curPage != 0) {
                        userListViewModel.loadState.postValue(new LoadState.Error(new Exception(baseResponse != null ? baseResponse.getMessage() : null)));
                    }
                    return Unit.INSTANCE;
                }
                userListViewModel.curPage = i;
                FollowedUserResponse data = baseResponse.getData();
                userListViewModel.pageCursor = data != null ? data.getPageCursor() : null;
                userListViewModel.followedUserResponse.postValue(baseResponse);
                FollowedUserResponse data2 = baseResponse.getData();
                if (data2 != null && (list = data2.getList()) != null && list.size() >= 20) {
                    userListViewModel.loadState.postValue(new LoadState.NotLoading(false));
                } else {
                    userListViewModel.loadState.postValue(new LoadState.NotLoading(true));
                }
                return Unit.INSTANCE;
            }
            i2 = c2132512.I$2;
            i = c2132512.I$1;
            i5 = c2132512.I$0;
            shareRepository = (ShareRepository) c2132512.L$2;
            str4 = (String) c2132512.L$1;
            userListViewModel2 = (UserListViewModel) c2132512.L$0;
            ResultKt.throwOnFailure(uid);
        }
        str2 = str4;
        i3 = i2;
        i4 = i;
        i = i5;
        userListViewModel = userListViewModel2;
        str3 = (String) uid;
        String str52 = userListViewModel.pageCursor;
        c2132512.L$0 = userListViewModel;
        c2132512.L$1 = null;
        c2132512.L$2 = null;
        c2132512.I$0 = i;
        c2132512.label = 2;
        uid = shareRepository.getFollowOrFans(i4, i3, str3, str2, str52, c2132512);
        if (uid == coroutine_suspended) {
        }
        baseResponse = (BaseResponse) uid;
        if (baseResponse != null) {
        }
        if (userListViewModel.curPage != 0) {
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object loadFirstPage(@NotNull Continuation<? super Unit> continuation) {
        this.curPage = 0;
        if (Intrinsics.areEqual(this.type, "RECENT")) {
            Object recentUsers = getRecentUsers(continuation);
            return recentUsers == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? recentUsers : Unit.INSTANCE;
        }
        Object followOrFans$default = getFollowOrFans$default(this, 1, null, 0, continuation, 6, null);
        return followOrFans$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? followOrFans$default : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getRecentUsers(Continuation<? super Unit> continuation) {
        C213261 c213261;
        List<ExtUserInfo> list;
        UserListViewModel userListViewModel;
        if (continuation instanceof C213261) {
            c213261 = (C213261) continuation;
            int i = c213261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c213261.label = i - Integer.MIN_VALUE;
            } else {
                c213261 = new C213261(continuation);
            }
        }
        Object recentUsers = c213261.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c213261.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(recentUsers);
            IMessageProvider iMessageProvider = this.messageProvider;
            if (iMessageProvider == null) {
                list = null;
                userListViewModel = this;
                userListViewModel.recentUserResponse.postValue(userListViewModel.mapExtUserInfosToShareUsers(list));
                return Unit.INSTANCE;
            }
            c213261.L$0 = this;
            c213261.label = 1;
            recentUsers = iMessageProvider.getRecentUsers(2000, c213261);
            if (recentUsers == coroutine_suspended) {
                return coroutine_suspended;
            }
            userListViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            userListViewModel = (UserListViewModel) c213261.L$0;
            ResultKt.throwOnFailure(recentUsers);
        }
        list = (List) recentUsers;
        userListViewModel.recentUserResponse.postValue(userListViewModel.mapExtUserInfosToShareUsers(list));
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object loadNextPage(@NotNull Continuation<? super Unit> continuation) {
        Object followOrFans$default = getFollowOrFans$default(this, this.curPage + 1, null, 0, continuation, 6, null);
        return followOrFans$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? followOrFans$default : Unit.INSTANCE;
    }

    public final ShareUser mapFollowedUserToShareUser(FollowedUser followedUser) {
        return new ShareUser(followedUser.getId(), followedUser.getCampusNickName(), followedUser.getAvatarUrl());
    }

    public final ShareUser mapExtUserInfoToShareUser(ExtUserInfo extUserInfo) {
        return new ShareUser(extUserInfo.getUid(), extUserInfo.getNickname(), extUserInfo.getAvatar());
    }

    @NotNull
    public final List<ShareUser> mapFollowedUsersToShareUsers(@Nullable List<FollowedUser> followedUsers) {
        if (followedUsers == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (FollowedUser followedUser : followedUsers) {
            ShareUser shareUserMapFollowedUserToShareUser = followedUser != null ? mapFollowedUserToShareUser(followedUser) : null;
            if (shareUserMapFollowedUserToShareUser != null) {
                arrayList.add(shareUserMapFollowedUserToShareUser);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<ShareUser> mapExtUserInfosToShareUsers(@Nullable List<ExtUserInfo> extUserInfos) {
        ArrayList arrayList = null;
        if (extUserInfos != null) {
            ArrayList arrayList2 = new ArrayList();
            for (ExtUserInfo extUserInfo : extUserInfos) {
                ShareUser shareUserMapExtUserInfoToShareUser = extUserInfo != null ? mapExtUserInfoToShareUser(extUserInfo) : null;
                if (shareUserMapExtUserInfoToShareUser != null) {
                    arrayList2.add(shareUserMapExtUserInfoToShareUser);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            return arrayList;
        }
        String stringConfig = ConfigUtils.readStringConfig("ben_mao", "");
        if (!StringsKt__StringsJVMKt.isBlank(stringConfig)) {
            try {
                return CollectionsKt__CollectionsJVMKt.listOf((ShareUser) JSON.parseObject(stringConfig, ShareUser.class));
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "ShareView", "parse ben mao error " + e.getMessage(), null, 4, null);
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
