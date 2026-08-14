package com.tmall.campus.messager.service;

import androidx.lifecycle.ViewModelKt;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.tmall.campus.messager.session.BaseSessionViewModel;
import com.tmall.campus.messager.session.SessionUtils;
import com.tmall.campus.messager.session.bean.SessionExtensionsKt;
import com.tmall.campus.messager.session.bean.SessionInfo;
import com.tmall.campus.messager.system.SystemUserInfo;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.utils.DateUtil;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomerServiceSessionViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016J\u0006\u0010\b\u001a\u00020\tJ(\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/messager/service/CustomerServiceSessionViewModel;", "Lcom/tmall/campus/messager/session/BaseSessionViewModel;", "()V", "addSessions", "", "targetList", "", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "loadSessions", "Lkotlinx/coroutines/Job;", "transformToDisplayInfo", "Ljava/util/ArrayList;", "Lcom/tmall/campus/messager/session/bean/SessionInfo;", "Lkotlin/collections/ArrayList;", LiveConfigKey.ORIGIN, "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCustomerServiceSessionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomerServiceSessionViewModel.kt\ncom/tmall/campus/messager/service/CustomerServiceSessionViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,58:1\n1855#2,2:59\n*S KotlinDebug\n*F\n+ 1 CustomerServiceSessionViewModel.kt\ncom/tmall/campus/messager/service/CustomerServiceSessionViewModel\n*L\n44#1:59,2\n*E\n"})
public final class CustomerServiceSessionViewModel extends BaseSessionViewModel {
    @Override // com.tmall.campus.messager.session.BaseSessionViewModel
    public /* bridge */ /* synthetic */ List transformToDisplayInfo(List list) {
        return transformToDisplayInfo((List<AIMConversation>) list);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.service.CustomerServiceSessionViewModel$loadSessions$1 */
    /* JADX INFO: compiled from: CustomerServiceSessionViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.service.CustomerServiceSessionViewModel$loadSessions$1", m86453f = "CustomerServiceSessionViewModel.kt", m86454i = {}, m86455l = {18, 22}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C225751(Continuation<? super C225751> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CustomerServiceSessionViewModel.this.new C225751(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SessionUtils sessionUtils = SessionUtils.INSTANCE;
                this.label = 1;
                obj = sessionUtils.loadSessionList(0, 2000, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            ArrayList<SessionInfo> arrayListTransformToDisplayInfo = CustomerServiceSessionViewModel.this.transformToDisplayInfo((List<AIMConversation>) obj);
            CustomerServiceSessionViewModel.this.getHasMoreLiveData$biz_messager_release().postValue(Boxing.boxBoolean(arrayListTransformToDisplayInfo.size() >= 2000));
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(CustomerServiceSessionViewModel.this, arrayListTransformToDisplayInfo, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.messager.service.CustomerServiceSessionViewModel$loadSessions$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: CustomerServiceSessionViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.messager.service.CustomerServiceSessionViewModel$loadSessions$1$1", m86453f = "CustomerServiceSessionViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ArrayList<SessionInfo> $transformResult;
            int label;
            final /* synthetic */ CustomerServiceSessionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CustomerServiceSessionViewModel customerServiceSessionViewModel, ArrayList<SessionInfo> arrayList, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = customerServiceSessionViewModel;
                this.$transformResult = arrayList;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$transformResult, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getSessionAdapter().setStateViewEnable(true);
                    this.this$0.getSessionAdapter().submitList(this.$transformResult);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @NotNull
    public final Job loadSessions() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225751(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.service.CustomerServiceSessionViewModel$addSessions$1 */
    /* JADX INFO: compiled from: CustomerServiceSessionViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.service.CustomerServiceSessionViewModel$addSessions$1", m86453f = "CustomerServiceSessionViewModel.kt", m86454i = {}, m86455l = {37}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nCustomerServiceSessionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomerServiceSessionViewModel.kt\ncom/tmall/campus/messager/service/CustomerServiceSessionViewModel$addSessions$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n766#2:59\n857#2:60\n858#2:62\n1#3:61\n*S KotlinDebug\n*F\n+ 1 CustomerServiceSessionViewModel.kt\ncom/tmall/campus/messager/service/CustomerServiceSessionViewModel$addSessions$1\n*L\n32#1:59\n32#1:60\n32#1:62\n*E\n"})
    public static final class C225741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<AIMConversation> $targetList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225741(List<AIMConversation> list, Continuation<? super C225741> continuation) {
            super(2, continuation);
            this.$targetList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CustomerServiceSessionViewModel.this.new C225741(this.$targetList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r4v0, types: [T, java.util.ArrayList, java.util.Collection] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = CustomerServiceSessionViewModel.this.transformToDisplayInfo(this.$targetList);
                List<SessionInfo> items = CustomerServiceSessionViewModel.this.getSessionAdapter().getItems();
                Iterable iterable = (Iterable) objectRef.element;
                ?? arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (true) {
                    Object obj2 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    SessionInfo sessionInfo = (SessionInfo) next;
                    Iterator<T> it2 = items.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual(((SessionInfo) next2).getCid(), sessionInfo.getCid())) {
                            obj2 = next2;
                            break;
                        }
                    }
                    if (((SessionInfo) obj2) == null) {
                        arrayList.add(next);
                    }
                }
                objectRef.element = arrayList;
                if (((List) arrayList).isEmpty()) {
                    return Unit.INSTANCE;
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(CustomerServiceSessionViewModel.this, objectRef, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.messager.service.CustomerServiceSessionViewModel$addSessions$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: CustomerServiceSessionViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.messager.service.CustomerServiceSessionViewModel$addSessions$1$2", m86453f = "CustomerServiceSessionViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<List<SessionInfo>> $transformList;
            int label;
            final /* synthetic */ CustomerServiceSessionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(CustomerServiceSessionViewModel customerServiceSessionViewModel, Ref.ObjectRef<List<SessionInfo>> objectRef, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = customerServiceSessionViewModel;
                this.$transformList = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$transformList, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getSessionAdapter().addAll(this.$transformList.element);
                return Unit.INSTANCE;
            }
        }
    }

    @Override // com.tmall.campus.messager.session.BaseSessionViewModel
    public void addSessions(@Nullable List<AIMConversation> targetList) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225741(targetList, null), 3, null);
    }

    @Override // com.tmall.campus.messager.session.BaseSessionViewModel
    @NotNull
    public ArrayList<SessionInfo> transformToDisplayInfo(@Nullable List<AIMConversation> origin) {
        ArrayList<SessionInfo> arrayList = new ArrayList<>();
        if (origin != null) {
            for (AIMConversation aIMConversation : origin) {
                if (SessionExtensionsKt.isService(aIMConversation)) {
                    SessionUtils sessionUtils = SessionUtils.INSTANCE;
                    SystemUserInfo systemInfo = sessionUtils.getSystemInfo(aIMConversation);
                    ExtUserInfo shopInfo = sessionUtils.getShopInfo(aIMConversation);
                    ExtUserInfo selfInfo = sessionUtils.getSelfInfo(aIMConversation);
                    String timeFormatText = DateUtil.INSTANCE.getTimeFormatText(new Date(aIMConversation.modifyTime), false);
                    int i = aIMConversation.redPoint;
                    String str = aIMConversation.draft;
                    arrayList.add(new SessionInfo(aIMConversation.cid, getLastMsgText(aIMConversation), timeFormatText, i, str, selfInfo, shopInfo, systemInfo, aIMConversation));
                }
            }
        }
        return arrayList;
    }
}
