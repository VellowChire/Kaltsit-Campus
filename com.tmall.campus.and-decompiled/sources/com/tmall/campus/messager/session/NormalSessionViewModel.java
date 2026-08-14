package com.tmall.campus.messager.session;

import androidx.lifecycle.ViewModelKt;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.tmall.campus.messager.service.api.CombineSessionInfo;
import com.tmall.campus.messager.session.bean.SessionExtensionsKt;
import com.tmall.campus.messager.session.bean.SessionInfo;
import com.tmall.campus.messager.session.bean.SessionSort;
import com.tmall.campus.messager.system.SystemUserInfo;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.utils.DateUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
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

/* JADX INFO: compiled from: NormalSessionViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001f\u0010 J%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0007J-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0010j\b\u0012\u0004\u0012\u00020\u0005`\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/messager/session/NormalSessionViewModel;", "Lcom/tmall/campus/messager/session/BaseSessionViewModel;", "", "Lcom/alibaba/dingpaas/aim/AIMConversation;", LiveConfigKey.ORIGIN, "Lcom/tmall/campus/messager/session/bean/SessionInfo;", "transformToDisplayInfo", "(Ljava/util/List;)Ljava/util/List;", "Lkotlinx/coroutines/Job;", "loadSessionsAndCombine", "()Lkotlinx/coroutines/Job;", "targetList", "", "addSessions", "(Ljava/util/List;)V", "transformToDisplayInfoAndCombine", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "transformResult", "addLocalSession", "(Ljava/util/ArrayList;)Ljava/util/List;", "Lcom/tmall/campus/messager/service/api/CombineSessionInfo;", "serviceSession", "Lcom/tmall/campus/messager/service/api/CombineSessionInfo;", "getServiceSession", "()Lcom/tmall/campus/messager/service/api/CombineSessionInfo;", "setServiceSession", "(Lcom/tmall/campus/messager/service/api/CombineSessionInfo;)V", "headerSession", "getHeaderSession", "setHeaderSession", "<init>", "()V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nNormalSessionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalSessionViewModel.kt\ncom/tmall/campus/messager/session/NormalSessionViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1855#2,2:135\n1549#2:137\n1620#2,3:138\n1855#2,2:141\n*S KotlinDebug\n*F\n+ 1 NormalSessionViewModel.kt\ncom/tmall/campus/messager/session/NormalSessionViewModel\n*L\n25#1:135,2\n46#1:137\n46#1:138,3\n64#1:141,2\n*E\n"})
public final class NormalSessionViewModel extends BaseSessionViewModel {

    @Nullable
    public CombineSessionInfo headerSession;

    @Nullable
    public CombineSessionInfo serviceSession;

    public final List<SessionInfo> addLocalSession(ArrayList<SessionInfo> transformResult) {
        return transformResult;
    }

    @Nullable
    public final CombineSessionInfo getHeaderSession() {
        return this.headerSession;
    }

    public final void setHeaderSession(@Nullable CombineSessionInfo combineSessionInfo) {
        this.headerSession = combineSessionInfo;
    }

    @Override // com.tmall.campus.messager.session.BaseSessionViewModel
    @NotNull
    public List<SessionInfo> transformToDisplayInfo(@Nullable List<AIMConversation> origin) {
        ExtUserInfo otherInfo;
        ArrayList arrayList = new ArrayList();
        if (origin != null) {
            for (AIMConversation aIMConversation : origin) {
                SessionUtils sessionUtils = SessionUtils.INSTANCE;
                SystemUserInfo systemInfo = sessionUtils.getSystemInfo(aIMConversation);
                if (SessionExtensionsKt.isService(aIMConversation)) {
                    otherInfo = sessionUtils.getShopInfo(aIMConversation);
                } else {
                    otherInfo = sessionUtils.getOtherInfo(aIMConversation);
                }
                ExtUserInfo extUserInfo = otherInfo;
                ExtUserInfo selfInfo = sessionUtils.getSelfInfo(aIMConversation);
                String timeFormatText = DateUtil.INSTANCE.getTimeFormatText(new Date(aIMConversation.modifyTime), false);
                int i = aIMConversation.redPoint;
                String str = aIMConversation.draft;
                arrayList.add(new SessionInfo(aIMConversation.cid, getLastMsgText(aIMConversation), timeFormatText, i, str, selfInfo, extUserInfo, systemInfo, aIMConversation));
            }
        }
        return arrayList;
    }

    public final List<SessionInfo> transformToDisplayInfoAndCombine(List<AIMConversation> origin) {
        ArrayList<SessionInfo> arrayList;
        ArrayList<SessionInfo> sessionInfoList;
        ArrayList<SessionInfo> sessionInfoList2;
        ExtUserInfo otherInfo;
        if (origin != null) {
            List<AIMConversation> list = origin;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (AIMConversation aIMConversation : list) {
                SessionUtils sessionUtils = SessionUtils.INSTANCE;
                SystemUserInfo systemInfo = sessionUtils.getSystemInfo(aIMConversation);
                if (SessionExtensionsKt.isService(aIMConversation)) {
                    otherInfo = sessionUtils.getShopInfo(aIMConversation);
                } else {
                    otherInfo = sessionUtils.getOtherInfo(aIMConversation);
                }
                ExtUserInfo extUserInfo = otherInfo;
                ExtUserInfo selfInfo = sessionUtils.getSelfInfo(aIMConversation);
                arrayList.add(new SessionInfo(aIMConversation.cid, getLastMsgText(aIMConversation), DateUtil.INSTANCE.getTimeFormatText(new Date(aIMConversation.modifyTime), false), aIMConversation.redPoint, aIMConversation.draft, selfInfo, extUserInfo, systemInfo, aIMConversation));
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (SessionInfo sessionInfo : arrayList) {
            if (SessionExtensionsKt.isService(sessionInfo.getOrigin())) {
                CombineSessionInfo combineSessionInfo = this.serviceSession;
                if (combineSessionInfo == null) {
                    CombineSessionInfo combineSessionInfo2 = new CombineSessionInfo(sessionInfo.getCid(), sessionInfo.getLastMsg(), sessionInfo.getTimeStr(), sessionInfo.getRedCount(), sessionInfo.getDraft(), sessionInfo.getSelfUserInfo(), sessionInfo.getOtherUserInfo(), sessionInfo.getSystemUserInfo(), sessionInfo.getOrigin());
                    this.serviceSession = combineSessionInfo2;
                    combineSessionInfo2.getSessionInfoList().add(sessionInfo);
                    arrayList2.add(combineSessionInfo2);
                } else if (combineSessionInfo != null && (sessionInfoList = combineSessionInfo.getSessionInfoList()) != null) {
                    sessionInfoList.add(sessionInfo);
                }
            } else if (SessionExtensionsKt.isHeader(sessionInfo.getOrigin())) {
                CombineSessionInfo combineSessionInfo3 = this.headerSession;
                if (combineSessionInfo3 == null) {
                    CombineSessionInfo combineSessionInfo4 = new CombineSessionInfo(sessionInfo.getCid(), sessionInfo.getLastMsg(), sessionInfo.getTimeStr(), sessionInfo.getRedCount(), sessionInfo.getDraft(), sessionInfo.getSelfUserInfo(), sessionInfo.getOtherUserInfo(), sessionInfo.getSystemUserInfo(), sessionInfo.getOrigin());
                    this.headerSession = combineSessionInfo4;
                    combineSessionInfo4.getSessionInfoList().add(sessionInfo);
                    arrayList2.add(combineSessionInfo4);
                } else if (combineSessionInfo3 != null && (sessionInfoList2 = combineSessionInfo3.getSessionInfoList()) != null) {
                    sessionInfoList2.add(sessionInfo);
                }
            } else {
                arrayList2.add(sessionInfo);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.session.NormalSessionViewModel$loadSessionsAndCombine$1 */
    /* JADX INFO: compiled from: NormalSessionViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.session.NormalSessionViewModel$loadSessionsAndCombine$1", m86453f = "NormalSessionViewModel.kt", m86454i = {}, m86455l = {93, 108}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C225891(Continuation<? super C225891> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NormalSessionViewModel.this.new C225891(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225891) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objLoadSessionList;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SessionUtils sessionUtils = SessionUtils.INSTANCE;
                this.label = 1;
                objLoadSessionList = sessionUtils.loadSessionList(0, 2000, this);
                if (objLoadSessionList == coroutine_suspended) {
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
                objLoadSessionList = obj;
            }
            List listTransformToDisplayInfoAndCombine = NormalSessionViewModel.this.transformToDisplayInfoAndCombine((ArrayList) objLoadSessionList);
            ArrayList arrayList = new ArrayList(listTransformToDisplayInfoAndCombine != null ? listTransformToDisplayInfoAndCombine : new ArrayList());
            Collections.sort(arrayList, new SessionSort());
            if (NormalSessionViewModel.this.getHeaderSession() == null && !(CollectionsKt___CollectionsKt.getOrNull(arrayList, 0) instanceof CombineSessionInfo)) {
                AIMConversation aIMConversation = new AIMConversation();
                aIMConversation.bizType = "xypraise";
                CombineSessionInfo combineSessionInfo = new CombineSessionInfo(null, null, null, 0, null, null, null, null, aIMConversation);
                NormalSessionViewModel.this.setHeaderSession(combineSessionInfo);
                arrayList.add(0, combineSessionInfo);
            }
            NormalSessionViewModel.this.getHasMoreLiveData$biz_messager_release().postValue(Boxing.boxBoolean(arrayList.size() >= 2000));
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(NormalSessionViewModel.this, arrayList, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.messager.session.NormalSessionViewModel$loadSessionsAndCombine$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: NormalSessionViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.messager.session.NormalSessionViewModel$loadSessionsAndCombine$1$2", m86453f = "NormalSessionViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ArrayList<SessionInfo> $transformResult;
            int label;
            final /* synthetic */ NormalSessionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(NormalSessionViewModel normalSessionViewModel, ArrayList<SessionInfo> arrayList, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = normalSessionViewModel;
                this.$transformResult = arrayList;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$transformResult, continuation);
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
                this.this$0.getSessionAdapter().setStateViewEnable(true);
                this.this$0.getSessionAdapter().submitList(this.this$0.addLocalSession(this.$transformResult));
                return Unit.INSTANCE;
            }
        }
    }

    @NotNull
    public final Job loadSessionsAndCombine() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225891(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.session.NormalSessionViewModel$addSessions$1 */
    /* JADX INFO: compiled from: NormalSessionViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.session.NormalSessionViewModel$addSessions$1", m86453f = "NormalSessionViewModel.kt", m86454i = {}, m86455l = {128}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nNormalSessionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalSessionViewModel.kt\ncom/tmall/campus/messager/session/NormalSessionViewModel$addSessions$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n766#2:135\n857#2:136\n858#2:138\n1#3:137\n*S KotlinDebug\n*F\n+ 1 NormalSessionViewModel.kt\ncom/tmall/campus/messager/session/NormalSessionViewModel$addSessions$1\n*L\n123#1:135\n123#1:136\n123#1:138\n*E\n"})
    public static final class C225881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<AIMConversation> $targetList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225881(List<AIMConversation> list, Continuation<? super C225881> continuation) {
            super(2, continuation);
            this.$targetList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NormalSessionViewModel.this.new C225881(this.$targetList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v1, types: [T, java.util.List] */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList, java.util.Collection] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            T arrayList;
            Object next;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<SessionInfo> items = NormalSessionViewModel.this.getSessionAdapter().getItems();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? TransformToDisplayInfoAndCombine = NormalSessionViewModel.this.transformToDisplayInfoAndCombine(this.$targetList);
                objectRef.element = TransformToDisplayInfoAndCombine;
                List list = (List) TransformToDisplayInfoAndCombine;
                if (list != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        SessionInfo sessionInfo = (SessionInfo) obj2;
                        Iterator<T> it = items.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (Intrinsics.areEqual(((SessionInfo) next).getCid(), sessionInfo.getCid())) {
                                break;
                            }
                        }
                        if (((SessionInfo) next) == null) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = 0;
                }
                objectRef.element = arrayList;
                Collection collection = (Collection) arrayList;
                if (collection == null || collection.isEmpty()) {
                    return Unit.INSTANCE;
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(NormalSessionViewModel.this, objectRef, null);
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

        /* JADX INFO: renamed from: com.tmall.campus.messager.session.NormalSessionViewModel$addSessions$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: NormalSessionViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.messager.session.NormalSessionViewModel$addSessions$1$2", m86453f = "NormalSessionViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<List<SessionInfo>> $transformList;
            int label;
            final /* synthetic */ NormalSessionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(NormalSessionViewModel normalSessionViewModel, Ref.ObjectRef<List<SessionInfo>> objectRef, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = normalSessionViewModel;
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
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225881(targetList, null), 3, null);
    }
}
