package com.tmall.campus.messager.chat;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.dingpaas.aim.AIMConvService;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMMsgService;
import com.alibaba.dingpaas.aim.AIMNewMessage;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.tmall.campus.messager.chat.api.ChatApiRepository;
import com.tmall.campus.messager.chat.bean.DisplayInfo;
import com.tmall.campus.messager.chat.bean.MessageLoadResult;
import com.tmall.campus.p1494im.DingPaaS;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.utils.DateUtil;
import com.tmall.campus.utils.TimeUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseChatViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 U*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001UB\u0007¢\u0006\u0004\bT\u0010\u0010J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0014\u0010\u0010J\u0017\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001c\u001a\u00020\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0014¢\u0006\u0004\b#\u0010$J5\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040!2\b\u0010&\u001a\u0004\u0018\u00010\u00042\u0006\u0010'\u001a\u00020\u0007H$¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u001e¢\u0006\u0004\b*\u0010 J\u001d\u0010,\u001a\u00020\f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0014¢\u0006\u0004\b,\u0010$J\u001d\u0010/\u001a\u00020\f2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010!¢\u0006\u0004\b/\u0010$J\u001d\u00100\u001a\u00020\f2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010!¢\u0006\u0004\b0\u0010$J#\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0014¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\nH\u0004¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\fH&¢\u0006\u0004\b5\u0010\u0010J\u001d\u00106\u001a\u00020\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H$¢\u0006\u0004\b6\u0010$J\u0017\u00107\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b7\u0010\u000eR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0016\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010\u0018R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010<R\u001b\u0010B\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010?\u001a\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR0\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00020\u001a0\u00198\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001b\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010\u001dR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00070O8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S¨\u0006V"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/BaseChatViewModel;", "Lcom/tmall/campus/messager/chat/bean/DisplayInfo;", "T", "Landroidx/lifecycle/ViewModel;", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "m1", "m2", "", "isSameMessage", "(Lcom/alibaba/dingpaas/aim/AIMMessage;Lcom/alibaba/dingpaas/aim/AIMMessage;)Z", "", InnoMain.INNO_KEY_CID, "", "activeSession", "(Ljava/lang/String;)V", "unActiveSession", "()V", "lastMsgId", "clearRedPoint", "registerMessageListeners", "onCleared", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "conv", "bindSession", "(Lcom/alibaba/dingpaas/aim/AIMConversation;)V", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "adapter", "bindAdapter", "(Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;)V", "Lkotlinx/coroutines/Job;", "loadFirstPage", "()Lkotlinx/coroutines/Job;", "", "list", "onFirstPageOrNew", "(Ljava/util/List;)V", LiveConfigKey.ORIGIN, "previous", ProtocolConst.KEY_HAS_MORE, "transform", "(Ljava/util/List;Lcom/alibaba/dingpaas/aim/AIMMessage;Z)Ljava/util/List;", "loadMore", "resultList", "loadMoreAdd", "Lcom/alibaba/dingpaas/aim/AIMNewMessage;", "targetList", "addMessages", "updateTargetMessage", "sortList", "(Ljava/util/List;)Ljava/util/List;", "getAppCid", "()Ljava/lang/String;", "scrollToNewestMessage", "onNewMessage", "updateUserSession", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "getConv", "()Lcom/alibaba/dingpaas/aim/AIMConversation;", "setConv", "Ljava/lang/String;", "Lcom/tmall/campus/messager/chat/ChatMessageListener;", "chatMessageListener$delegate", "Lkotlin/Lazy;", "getChatMessageListener", "()Lcom/tmall/campus/messager/chat/ChatMessageListener;", "chatMessageListener", "Lcom/tmall/campus/messager/chat/ChatMessageChangeListener;", "chatMessageChangeListener$delegate", "getChatMessageChangeListener", "()Lcom/tmall/campus/messager/chat/ChatMessageChangeListener;", "chatMessageChangeListener", "", "cursor", "J", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "getAdapter", "()Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "setAdapter", "Landroidx/lifecycle/MutableLiveData;", "hasMoreLiveData", "Landroidx/lifecycle/MutableLiveData;", "getHasMoreLiveData", "()Landroidx/lifecycle/MutableLiveData;", "<init>", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseChatViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseChatViewModel.kt\ncom/tmall/campus/messager/chat/BaseChatViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,169:1\n1#2:170\n766#3:171\n857#3,2:172\n1549#3:174\n1620#3,3:175\n1864#3,3:178\n*S KotlinDebug\n*F\n+ 1 BaseChatViewModel.kt\ncom/tmall/campus/messager/chat/BaseChatViewModel\n*L\n108#1:171\n108#1:172,2\n108#1:174\n108#1:175,3\n120#1:178,3\n*E\n"})
public abstract class BaseChatViewModel<T extends DisplayInfo> extends ViewModel {
    public BaseQuickAdapter<T, ? extends RecyclerView.ViewHolder> adapter;

    @Nullable
    public String cid;

    @Nullable
    public AIMConversation conv;

    /* JADX INFO: renamed from: chatMessageListener$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy chatMessageListener = LazyKt__LazyJVMKt.lazy(new Function0<ChatMessageListener>(this) { // from class: com.tmall.campus.messager.chat.BaseChatViewModel$chatMessageListener$2
        final /* synthetic */ BaseChatViewModel<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ChatMessageListener invoke() {
            return new ChatMessageListener(this.this$0);
        }
    });

    /* JADX INFO: renamed from: chatMessageChangeListener$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy chatMessageChangeListener = LazyKt__LazyJVMKt.lazy(new Function0<ChatMessageChangeListener>(this) { // from class: com.tmall.campus.messager.chat.BaseChatViewModel$chatMessageChangeListener$2
        final /* synthetic */ BaseChatViewModel<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ChatMessageChangeListener invoke() {
            return new ChatMessageChangeListener(this.this$0);
        }
    });
    public long cursor = -1;

    @NotNull
    public final MutableLiveData<Boolean> hasMoreLiveData = new MutableLiveData<>();

    public void onFirstPageOrNew(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public abstract void onNewMessage(@NotNull List<? extends T> list);

    public abstract void scrollToNewestMessage();

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public List<T> sortList(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return list;
    }

    @NotNull
    public abstract List<T> transform(@NotNull List<AIMMessage> origin, @Nullable AIMMessage previous, boolean hasMore);

    @Nullable
    public final AIMConversation getConv() {
        return this.conv;
    }

    public final ChatMessageListener getChatMessageListener() {
        return (ChatMessageListener) this.chatMessageListener.getValue();
    }

    public final ChatMessageChangeListener getChatMessageChangeListener() {
        return (ChatMessageChangeListener) this.chatMessageChangeListener.getValue();
    }

    @NotNull
    public final BaseQuickAdapter<T, ? extends RecyclerView.ViewHolder> getAdapter() {
        BaseQuickAdapter<T, ? extends RecyclerView.ViewHolder> baseQuickAdapter = this.adapter;
        if (baseQuickAdapter != null) {
            return baseQuickAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    public final void setAdapter(@NotNull BaseQuickAdapter<T, ? extends RecyclerView.ViewHolder> baseQuickAdapter) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<set-?>");
        this.adapter = baseQuickAdapter;
    }

    @NotNull
    public final MutableLiveData<Boolean> getHasMoreLiveData() {
        return this.hasMoreLiveData;
    }

    public final void registerMessageListeners() {
        AIMMsgService messageService = DingPaaS.INSTANCE.getMessageService();
        if (messageService == null) {
            return;
        }
        messageService.addMsgListener(getChatMessageListener());
        messageService.addMsgChangeListener(getChatMessageChangeListener());
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        AIMMsgService messageService = DingPaaS.INSTANCE.getMessageService();
        if (messageService == null) {
            return;
        }
        messageService.removeMsgListener(getChatMessageListener());
        messageService.removeMsgChangeListener(getChatMessageChangeListener());
        unActiveSession();
    }

    public final void bindSession(@Nullable AIMConversation conv) {
        this.conv = conv;
        String str = conv != null ? conv.cid : null;
        this.cid = str;
        activeSession(str);
    }

    public final void bindAdapter(@NotNull BaseQuickAdapter<T, ? extends RecyclerView.ViewHolder> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        setAdapter(adapter);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.BaseChatViewModel$loadFirstPage$1 */
    /* JADX INFO: compiled from: BaseChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, m86443d2 = {"<anonymous>", "", "T", "Lcom/tmall/campus/messager/chat/bean/DisplayInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.BaseChatViewModel$loadFirstPage$1", m86453f = "BaseChatViewModel.kt", m86454i = {}, m86455l = {59, 64}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BaseChatViewModel<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225091(BaseChatViewModel<T> baseChatViewModel, Continuation<? super C225091> continuation) {
            super(2, continuation);
            this.this$0 = baseChatViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C225091(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MessageLoader messageLoader = MessageLoader.INSTANCE;
                String str = this.this$0.cid;
                if (str == null) {
                    return Unit.INSTANCE;
                }
                this.label = 1;
                obj = MessageLoader.loadMessages$default(messageLoader, -1L, str, 0, false, this, 12, null);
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
            MessageLoadResult messageLoadResult = (MessageLoadResult) obj;
            List<AIMMessage> messageList = messageLoadResult.getMessageList();
            boolean hasMore = messageLoadResult.getHasMore();
            if (true ^ messageList.isEmpty()) {
                this.this$0.cursor = ((AIMMessage) CollectionsKt___CollectionsKt.first((List) messageList)).createdAt;
            }
            BaseChatViewModel<T> baseChatViewModel = this.this$0;
            List<T> listSortList = baseChatViewModel.sortList(baseChatViewModel.transform(messageList, null, hasMore));
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, hasMore, listSortList, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.messager.chat.BaseChatViewModel$loadFirstPage$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: BaseChatViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, m86443d2 = {"<anonymous>", "", "T", "Lcom/tmall/campus/messager/chat/bean/DisplayInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.BaseChatViewModel$loadFirstPage$1$1", m86453f = "BaseChatViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $hasMore;
            final /* synthetic */ List<T> $resultList;
            int label;
            final /* synthetic */ BaseChatViewModel<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(BaseChatViewModel<T> baseChatViewModel, boolean z, List<? extends T> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = baseChatViewModel;
                this.$hasMore = z;
                this.$resultList = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$hasMore, this.$resultList, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                AIMMessage origin;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getHasMoreLiveData().setValue(Boxing.boxBoolean(this.$hasMore));
                this.this$0.getAdapter().submitList(this.$resultList);
                this.this$0.onFirstPageOrNew((List<? extends T>) this.$resultList);
                this.this$0.scrollToNewestMessage();
                BaseChatViewModel<T> baseChatViewModel = this.this$0;
                DisplayInfo displayInfo = (DisplayInfo) CollectionsKt___CollectionsKt.lastOrNull((List) this.$resultList);
                String str = (displayInfo == null || (origin = displayInfo.getOrigin()) == null) ? null : origin.mid;
                if (str == null) {
                    return Unit.INSTANCE;
                }
                baseChatViewModel.clearRedPoint(str);
                return Unit.INSTANCE;
            }
        }
    }

    @NotNull
    public final Job loadFirstPage() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C225091(this, null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.BaseChatViewModel$loadMore$1 */
    /* JADX INFO: compiled from: BaseChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, m86443d2 = {"<anonymous>", "", "T", "Lcom/tmall/campus/messager/chat/bean/DisplayInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.BaseChatViewModel$loadMore$1", m86453f = "BaseChatViewModel.kt", m86454i = {}, m86455l = {80, 85}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BaseChatViewModel<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225101(BaseChatViewModel<T> baseChatViewModel, Continuation<? super C225101> continuation) {
            super(2, continuation);
            this.this$0 = baseChatViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C225101(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225101) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MessageLoader messageLoader = MessageLoader.INSTANCE;
                long j = this.this$0.cursor;
                String str = this.this$0.cid;
                if (str == null) {
                    return Unit.INSTANCE;
                }
                this.label = 1;
                obj = MessageLoader.loadMessages$default(messageLoader, j, str, 0, false, this, 12, null);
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
            MessageLoadResult messageLoadResult = (MessageLoadResult) obj;
            boolean hasMore = messageLoadResult.getHasMore();
            List<AIMMessage> messageList = messageLoadResult.getMessageList();
            if (true ^ messageList.isEmpty()) {
                this.this$0.cursor = ((AIMMessage) CollectionsKt___CollectionsKt.first((List) messageList)).createdAt;
            }
            BaseChatViewModel<T> baseChatViewModel = this.this$0;
            List<T> listSortList = baseChatViewModel.sortList(baseChatViewModel.transform(messageList, null, hasMore));
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, hasMore, listSortList, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.messager.chat.BaseChatViewModel$loadMore$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: BaseChatViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, m86443d2 = {"<anonymous>", "", "T", "Lcom/tmall/campus/messager/chat/bean/DisplayInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.BaseChatViewModel$loadMore$1$1", m86453f = "BaseChatViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $hasMore;
            final /* synthetic */ List<T> $resultList;
            int label;
            final /* synthetic */ BaseChatViewModel<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(BaseChatViewModel<T> baseChatViewModel, boolean z, List<? extends T> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = baseChatViewModel;
                this.$hasMore = z;
                this.$resultList = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$hasMore, this.$resultList, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                AIMMessage origin;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getHasMoreLiveData().setValue(Boxing.boxBoolean(this.$hasMore));
                T item = this.this$0.getAdapter().getItem(0);
                if (item != null && (!this.$resultList.isEmpty())) {
                    DisplayInfo displayInfo = (DisplayInfo) CollectionsKt___CollectionsKt.lastOrNull((List) this.$resultList);
                    long j = (displayInfo == null || (origin = displayInfo.getOrigin()) == null) ? 0L : origin.createdAt;
                    long j2 = item.getOrigin().createdAt;
                    if (TimeUtils.INSTANCE.isThan5Minutes(j, j2)) {
                        item.setTimeStr(DateUtil.getTimeFormatText$default(DateUtil.INSTANCE, new Date(j2), false, 2, null));
                    } else {
                        item.setTimeStr(null);
                    }
                    this.this$0.getAdapter().set(0, item);
                }
                this.this$0.loadMoreAdd((List<? extends T>) this.$resultList);
                return Unit.INSTANCE;
            }
        }
    }

    @NotNull
    public final Job loadMore() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C225101(this, null), 2, null);
    }

    public void loadMoreAdd(@NotNull List<? extends T> resultList) {
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        getAdapter().addAll(0, resultList);
    }

    public final void addMessages(@Nullable List<AIMNewMessage> targetList) {
        if (targetList != null) {
            if ((targetList.isEmpty() ^ true ? targetList : null) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : targetList) {
                if (Intrinsics.areEqual(((AIMNewMessage) obj).msg.cid, getCid())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((AIMNewMessage) it.next()).msg);
            }
            T item = getAdapter().getItem(getAdapter().getItemCount() - 1);
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain(), null, new C225082(this, sortList(transform(arrayList2, item != null ? item.getOrigin() : null, true)), null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.BaseChatViewModel$addMessages$2 */
    /* JADX INFO: compiled from: BaseChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, m86443d2 = {"<anonymous>", "", "T", "Lcom/tmall/campus/messager/chat/bean/DisplayInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.BaseChatViewModel$addMessages$2", m86453f = "BaseChatViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<T> $transformList;
        int label;
        final /* synthetic */ BaseChatViewModel<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C225082(BaseChatViewModel<T> baseChatViewModel, List<? extends T> list, Continuation<? super C225082> continuation) {
            super(2, continuation);
            this.this$0 = baseChatViewModel;
            this.$transformList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C225082(this.this$0, this.$transformList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225082) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.onFirstPageOrNew((List<? extends T>) this.$transformList);
            this.this$0.onNewMessage((List<? extends T>) this.$transformList);
            return Unit.INSTANCE;
        }
    }

    public final void updateTargetMessage(@Nullable List<AIMMessage> targetList) {
        if (targetList != null) {
            if ((targetList.isEmpty() ^ true ? targetList : null) == null) {
                return;
            }
            for (AIMMessage aIMMessage : targetList) {
                int i = 0;
                for (Object obj : getAdapter().getItems()) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    DisplayInfo displayInfo = (DisplayInfo) obj;
                    if (isSameMessage(displayInfo.getOrigin(), aIMMessage)) {
                        displayInfo.setOrigin(aIMMessage);
                        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain(), null, new BaseChatViewModel$updateTargetMessage$2$1(this, i, displayInfo, null), 2, null);
                    }
                    i = i2;
                }
            }
        }
    }

    private final boolean isSameMessage(AIMMessage m1, AIMMessage m2) {
        String str;
        return Intrinsics.areEqual(m1.cid, m2.cid) && (Intrinsics.areEqual(m1.localid, m2.localid) || !(!Intrinsics.areEqual(m1.mid, m2.mid) || (str = m1.mid) == null || str.length() == 0));
    }

    private final void activeSession(String cid) {
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null || cid == null) {
            return;
        }
        sessionConvService.setActiveCid(cid);
    }

    private final void unActiveSession() {
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null) {
            return;
        }
        sessionConvService.setActiveCid("");
    }

    @Nullable
    /* JADX INFO: renamed from: getAppCid, reason: from getter */
    public final String getCid() {
        return this.cid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearRedPoint(String lastMsgId) {
        String str;
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null || (str = this.cid) == null || lastMsgId == null) {
            return;
        }
        sessionConvService.clearRedPoint(str, lastMsgId, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.BaseChatViewModel$updateUserSession$1 */
    /* JADX INFO: compiled from: BaseChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, m86443d2 = {"<anonymous>", "", "T", "Lcom/tmall/campus/messager/chat/bean/DisplayInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.BaseChatViewModel$updateUserSession$1", m86453f = "BaseChatViewModel.kt", m86454i = {}, m86455l = {166}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225111(String str, Continuation<? super C225111> continuation) {
            super(2, continuation);
            this.$cid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C225111(this.$cid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChatApiRepository chatApiRepository = ChatApiRepository.INSTANCE;
                String strRemoveSuffix = StringsKt__StringsKt.removeSuffix(this.$cid, (CharSequence) "@tmall-campus");
                this.label = 1;
                if (chatApiRepository.updateUserSession(strRemoveSuffix, this) == coroutine_suspended) {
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
    }

    public final void updateUserSession(@Nullable String cid) {
        if (cid == null || cid.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C225111(cid, null), 2, null);
    }
}
