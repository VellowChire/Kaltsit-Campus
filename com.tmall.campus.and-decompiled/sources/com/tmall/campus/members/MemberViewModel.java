package com.tmall.campus.members;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.members.code.MemberCodeProvider;
import com.tmall.campus.members.code.MemberInfo;
import com.tmall.campus.members.orderstatus.PromotionInfo;
import com.tmall.campus.members.paymethod.PayMethodListInfo;
import com.tmall.campus.members.quickpay.PayAbilityInfo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MemberViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0086@¢\u0006\u0002\u0010\u0014J\"\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0014J\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010 J\"\u0010!\u001a\u00020\u001f2\b\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0002\u0010\u001bR\u0019\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/members/MemberViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "memberInfo", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/members/code/MemberInfo;", "getMemberInfo", "()Landroidx/lifecycle/MutableLiveData;", "payAbilityInfo", "Lcom/tmall/campus/members/quickpay/PayAbilityInfo;", "getPayAbilityInfo", "promotionStr", "", "getPromotionStr", "storeMemberInfo", "Lcom/tmall/campus/members/StoreMemberInfo;", "getStoreMemberInfo", "getLastRefreshTime", "", "getPayAbility", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPayMethodList", "Lcom/tmall/campus/members/paymethod/PayMethodListInfo;", "loadPromotion", "", "id", "type", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryPaidMemberInfo", "refresh", "isLoadCache", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectPayMethod", "Companion", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MemberViewModel extends ViewModel {

    @NotNull
    public final MutableLiveData<PayAbilityInfo> payAbilityInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<MemberInfo> memberInfo = MemberCodeProvider.INSTANCE.getMemberInfo();

    @NotNull
    public final MutableLiveData<StoreMemberInfo> storeMemberInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> promotionStr = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<PayAbilityInfo> getPayAbilityInfo() {
        return this.payAbilityInfo;
    }

    @NotNull
    public final MutableLiveData<MemberInfo> getMemberInfo() {
        return this.memberInfo;
    }

    @NotNull
    public final MutableLiveData<StoreMemberInfo> getStoreMemberInfo() {
        return this.storeMemberInfo;
    }

    @NotNull
    public final MutableLiveData<String> getPromotionStr() {
        return this.promotionStr;
    }

    @Nullable
    public final Object refresh(boolean z, @NotNull Continuation<? super MemberInfo> continuation) {
        return MemberCodeProvider.INSTANCE.refresh(z, continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MemberViewModel$getPayAbility$2 */
    /* JADX INFO: compiled from: MemberViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/members/quickpay/PayAbilityInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MemberViewModel$getPayAbility$2", m86453f = "MemberViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223822 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PayAbilityInfo>, Object> {
        int label;

        public C223822(Continuation<? super C223822> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MemberViewModel.this.new C223822(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super PayAbilityInfo> continuation) {
            return ((C223822) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APIResponse<PayAbilityInfo> aPIResponseExecute;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                APICall<PayAbilityInfo> payAbility = ((MemberApiService) APICenter.get().create(MemberApiService.class)).getPayAbility();
                PayAbilityInfo payAbilityInfoBody = (payAbility == null || (aPIResponseExecute = payAbility.execute()) == null) ? null : aPIResponseExecute.body();
                MemberViewModel.this.getPayAbilityInfo().postValue(payAbilityInfoBody);
                return payAbilityInfoBody;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    @Nullable
    public final Object getPayAbility(@NotNull Continuation<? super PayAbilityInfo> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C223822(null), continuation);
    }

    public final long getLastRefreshTime() {
        return MemberCodeProvider.INSTANCE.getLastRefreshTime();
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MemberViewModel$getPayMethodList$2 */
    /* JADX INFO: compiled from: MemberViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/members/paymethod/PayMethodListInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MemberViewModel$getPayMethodList$2", m86453f = "MemberViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223832 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PayMethodListInfo>, Object> {
        int label;

        public C223832(Continuation<? super C223832> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C223832(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super PayMethodListInfo> continuation) {
            return ((C223832) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APIResponse<PayMethodListInfo> aPIResponseExecute;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                APICall<PayMethodListInfo> payMethodList = ((MemberApiService) APICenter.get().create(MemberApiService.class)).getPayMethodList();
                if (payMethodList == null || (aPIResponseExecute = payMethodList.execute()) == null) {
                    return null;
                }
                return aPIResponseExecute.body();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    @Nullable
    public final Object getPayMethodList(@NotNull Continuation<? super PayMethodListInfo> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C223832(null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MemberViewModel$selectPayMethod$2 */
    /* JADX INFO: compiled from: MemberViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MemberViewModel$selectPayMethod$2", m86453f = "MemberViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223862 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ String $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C223862(String str, String str2, Continuation<? super C223862> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$type = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C223862(this.$id, this.$type, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C223862) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APIResponse<String> aPIResponseExecute;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z = false;
            try {
                APICall<String> aPICallSelectPayMethod = ((MemberApiService) APICenter.get().create(MemberApiService.class)).selectPayMethod(this.$id, this.$type);
                if (((aPICallSelectPayMethod == null || (aPIResponseExecute = aPICallSelectPayMethod.execute()) == null) ? null : aPIResponseExecute.body()) != null) {
                    z = true;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return Boxing.boxBoolean(z);
        }
    }

    @Nullable
    public final Object selectPayMethod(@Nullable String str, @Nullable String str2, @NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C223862(str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MemberViewModel$loadPromotion$2 */
    /* JADX INFO: compiled from: MemberViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MemberViewModel$loadPromotion$2", m86453f = "MemberViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223842 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ String $type;
        int label;
        final /* synthetic */ MemberViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C223842(String str, String str2, MemberViewModel memberViewModel, Continuation<? super C223842> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$type = str2;
            this.this$0 = memberViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C223842(this.$id, this.$type, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223842) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APIResponse<PromotionInfo> aPIResponseExecute;
            PromotionInfo promotionInfoBody;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                APICall<PromotionInfo> promotion = ((MemberApiService) APICenter.get().create(MemberApiService.class)).getPromotion(this.$id, this.$type);
                this.this$0.getPromotionStr().postValue((promotion == null || (aPIResponseExecute = promotion.execute()) == null || (promotionInfoBody = aPIResponseExecute.body()) == null) ? null : promotionInfoBody.getDisplayTitle());
            } catch (Exception unused) {
                this.this$0.getPromotionStr().postValue(null);
            }
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object loadPromotion(@Nullable String str, @Nullable String str2, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C223842(str, str2, this, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.MemberViewModel$queryPaidMemberInfo$2 */
    /* JADX INFO: compiled from: MemberViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.MemberViewModel$queryPaidMemberInfo$2", m86453f = "MemberViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223852 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223852(Continuation<? super C223852> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MemberViewModel.this.new C223852(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223852) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APIResponse<StoreMemberInfo> aPIResponseExecute;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                APICall<StoreMemberInfo> aPICallQueryPaidMemberInfo = ((MemberApiService) APICenter.get().create(MemberApiService.class)).queryPaidMemberInfo();
                MemberViewModel.this.getStoreMemberInfo().postValue((aPICallQueryPaidMemberInfo == null || (aPIResponseExecute = aPICallQueryPaidMemberInfo.execute()) == null) ? null : aPIResponseExecute.body());
            } catch (Exception unused) {
                MemberViewModel.this.getStoreMemberInfo().postValue(null);
            }
            return Unit.INSTANCE;
        }
    }

    @Nullable
    public final Object queryPaidMemberInfo(@NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C223852(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
