package com.tmall.campus.members.code;

import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.fastjson.JSON;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.members.MemberApiService;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MemberCodeProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/members/code/MemberCodeProvider;", "", "", "isLoadCache", "Lcom/tmall/campus/members/code/MemberInfo;", "refresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getCurrent", "()Ljava/lang/String;", "", "getLastRefreshTime", "()J", "currMemberCode", "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "memberInfo", "Landroidx/lifecycle/MutableLiveData;", "getMemberInfo", "()Landroidx/lifecycle/MutableLiveData;", "<init>", "()V", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MemberCodeProvider {

    @Nullable
    public static volatile String currMemberCode;

    @NotNull
    public static final MemberCodeProvider INSTANCE = new MemberCodeProvider();

    @NotNull
    public static final MutableLiveData<MemberInfo> memberInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<MemberInfo> getMemberInfo() {
        return memberInfo;
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.code.MemberCodeProvider$refresh$2 */
    /* JADX INFO: compiled from: MemberCodeProvider.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/members/code/MemberInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.code.MemberCodeProvider$refresh$2", m86453f = "MemberCodeProvider.kt", m86454i = {1}, m86455l = {33, 59}, m86456m = "invokeSuspend", m86457n = {"result"}, m86458s = {"L$0"})
    public static final class C224102 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MemberInfo>, Object> {
        final /* synthetic */ boolean $isLoadCache;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224102(boolean z, Continuation<? super C224102> continuation) {
            super(2, continuation);
            this.$isLoadCache = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224102(this.$isLoadCache, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super MemberInfo> continuation) {
            return ((C224102) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00f0  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x010f A[Catch: Exception -> 0x0027, TryCatch #0 {Exception -> 0x0027, blocks: (B:7:0x0022, B:47:0x0144, B:14:0x0036, B:24:0x007b, B:26:0x0081, B:27:0x0090, B:29:0x009e, B:31:0x00a8, B:33:0x00ae, B:35:0x00ce, B:37:0x00e2, B:39:0x00e8, B:41:0x00f1, B:43:0x010f, B:48:0x0157, B:17:0x003d, B:19:0x005f, B:21:0x006e), top: B:52:0x000f }] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0157 A[Catch: Exception -> 0x0027, TRY_LEAVE, TryCatch #0 {Exception -> 0x0027, blocks: (B:7:0x0022, B:47:0x0144, B:14:0x0036, B:24:0x007b, B:26:0x0081, B:27:0x0090, B:29:0x009e, B:31:0x00a8, B:33:0x00ae, B:35:0x00ce, B:37:0x00e2, B:39:0x00e8, B:41:0x00f1, B:43:0x010f, B:48:0x0157, B:17:0x003d, B:19:0x005f, B:21:0x006e), top: B:52:0x000f }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            MemberInfo memberInfoBody;
            KVPreferences kVPreferences;
            APIResponse<MemberInfo> aPIResponseExecute;
            String str2;
            MemberInfo memberInfo;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String str3 = "member_info_user";
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Logger.d$default(Logger.INSTANCE, "MemberCodeProvider", "start refresh member code, isLoadCache: " + this.$isLoadCache, null, 4, null);
                    if (this.$isLoadCache) {
                        str = (String) KVPreferences.INSTANCE.get("member_info_user", "");
                        if (str.length() > 0) {
                            UserCenter userCenter = UserCenter.INSTANCE;
                            this.L$0 = str;
                            this.label = 1;
                            obj = userCenter.getUID(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        str2 = (String) KVPreferences.INSTANCE.get("member_info", "");
                        if (str2.length() > 0 && (memberInfo = (MemberInfo) JSON.parseObject(str2, MemberInfo.class)) != null && !memberInfo.isExpire()) {
                            MemberCodeProvider memberCodeProvider = MemberCodeProvider.INSTANCE;
                            MemberCodeProvider.currMemberCode = memberInfo.getMemberCode();
                            MemberCodeProvider.INSTANCE.getMemberInfo().postValue(memberInfo);
                            Logger.d$default(Logger.INSTANCE, "MemberCodeProvider", "use local member code cache", null, 4, null);
                            return memberInfo;
                        }
                    }
                    APICall<MemberInfo> memberCode = ((MemberApiService) APICenter.get().create(MemberApiService.class)).getMemberCode("android_app");
                    memberInfoBody = (memberCode != null || (aPIResponseExecute = memberCode.execute()) == null) ? null : aPIResponseExecute.body();
                    Logger logger = Logger.INSTANCE;
                    Logger.d$default(logger, "MemberCodeProvider", "get server member code result: " + memberInfoBody, null, 4, null);
                    if (memberInfoBody != null) {
                        MemberCodeProvider.currMemberCode = null;
                        MemberCodeProvider.INSTANCE.getMemberInfo().postValue(null);
                        Logger.d$default(logger, "MemberCodeProvider", "load member code error, server return null!", null, 4, null);
                        return memberInfoBody;
                    }
                    memberInfoBody.setGenerateTime(System.currentTimeMillis());
                    MemberCodeProvider memberCodeProvider2 = MemberCodeProvider.INSTANCE;
                    MemberCodeProvider.currMemberCode = memberInfoBody.getMemberCode();
                    MemberCodeProvider.INSTANCE.getMemberInfo().postValue(memberInfoBody);
                    KVPreferences kVPreferences2 = KVPreferences.INSTANCE;
                    kVPreferences2.put("member_info", JSON.toJSONString(memberInfoBody));
                    UserCenter userCenter2 = UserCenter.INSTANCE;
                    this.L$0 = memberInfoBody;
                    this.L$1 = kVPreferences2;
                    this.L$2 = "member_info_user";
                    this.label = 2;
                    Object uid = userCenter2.getUID(this);
                    if (uid == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    kVPreferences = kVPreferences2;
                    obj = uid;
                    kVPreferences.put(str3, obj);
                    KVPreferences.INSTANCE.put("member_info_refresh_time", Boxing.boxLong(System.currentTimeMillis()));
                    return memberInfoBody;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = (String) this.L$2;
                    kVPreferences = (KVPreferences) this.L$1;
                    memberInfoBody = (MemberInfo) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    kVPreferences.put(str3, obj);
                    KVPreferences.INSTANCE.put("member_info_refresh_time", Boxing.boxLong(System.currentTimeMillis()));
                    return memberInfoBody;
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(str, obj)) {
                    Log.d("MemberCodeProvider", "member info cache is invalid!");
                    KVPreferences kVPreferences3 = KVPreferences.INSTANCE;
                    kVPreferences3.remove("member_info");
                    kVPreferences3.remove("member_info_user");
                }
                str2 = (String) KVPreferences.INSTANCE.get("member_info", "");
                if (str2.length() > 0) {
                    MemberCodeProvider memberCodeProvider3 = MemberCodeProvider.INSTANCE;
                    MemberCodeProvider.currMemberCode = memberInfo.getMemberCode();
                    MemberCodeProvider.INSTANCE.getMemberInfo().postValue(memberInfo);
                    Logger.d$default(Logger.INSTANCE, "MemberCodeProvider", "use local member code cache", null, 4, null);
                    return memberInfo;
                }
                APICall<MemberInfo> memberCode2 = ((MemberApiService) APICenter.get().create(MemberApiService.class)).getMemberCode("android_app");
                if (memberCode2 != null) {
                    Logger logger2 = Logger.INSTANCE;
                    Logger.d$default(logger2, "MemberCodeProvider", "get server member code result: " + memberInfoBody, null, 4, null);
                    if (memberInfoBody != null) {
                    }
                }
                return memberInfoBody;
            } catch (Exception e) {
                MemberCodeProvider.currMemberCode = null;
                MemberCodeProvider.INSTANCE.getMemberInfo().postValue(null);
                Logger.d$default(Logger.INSTANCE, "MemberCodeProvider", "load member code error: " + e.getMessage(), null, 4, null);
                return null;
            }
        }
    }

    @Nullable
    public final Object refresh(boolean z, @NotNull Continuation<? super MemberInfo> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C224102(z, null), continuation);
    }

    @Nullable
    public final String getCurrent() {
        return currMemberCode;
    }

    public final long getLastRefreshTime() {
        return ((Number) KVPreferences.INSTANCE.get("member_info_refresh_time", 0L)).longValue();
    }
}
