package com.tmall.campus.assistant.chat;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.stream.MtopStreamErrorEvent;
import com.taobao.tao.stream.MtopStreamFinishEvent;
import com.taobao.tao.stream.MtopStreamResponse;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APIStreamCallback;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.assistant.chat.AICardCollector;
import com.tmall.campus.assistant.chat.apiservice.AIChatApiService;
import com.tmall.campus.assistant.chat.bean.AICardViewComponent;
import com.tmall.campus.assistant.chat.bean.AIChatChunkInfo;
import com.tmall.campus.assistant.chat.bean.AIChatDetailResponse;
import com.tmall.campus.assistant.chat.bean.AIChatMessage;
import com.tmall.campus.assistant.chat.bean.AttachmentInfo;
import com.tmall.campus.assistant.chat.bean.MessageStatus;
import com.tmall.campus.assistant.chat.bean.Role;
import com.tmall.campus.assistant.guide.GuideShortcut;
import com.tmall.campus.assistant.session.AISessionRepository;
import com.tmall.campus.assistant.session.apiservice.AISessionCreateResponse;
import com.tmall.campus.assistant.session.bean.AICardDataComponent;
import com.tmall.campus.assistant.session.bean.AIChatStreamResponse;
import com.tmall.campus.assistant.session.bean.Recommend;
import com.tmall.campus.assistant.session.event.SessionDeleteEvent;
import com.tmall.campus.utils.UUIDGenerator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChatViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 [2\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\bZ\u0010\u001eJ+\u0010\u0007\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ(\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u0005¢\u0006\u0004\b!\u0010\"J#\u0010$\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b$\u0010%J?\u0010+\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010\u00052\b\u0010'\u001a\u0004\u0018\u00010\u00052\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010*\u001a\u0004\u0018\u00010(¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u00052\u0006\u0010-\u001a\u00020\u0011¢\u0006\u0004\b.\u0010/J\u001b\u00103\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00100\u001a\u00020\u0011¢\u0006\u0004\b3\u00104J\r\u00106\u001a\u000205¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u000205¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\u001aH\u0014¢\u0006\u0004\b9\u0010\u001eJ\u0015\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b=\u0010>R$\u0010?\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\u001cR$\u0010D\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010@\u001a\u0004\bE\u0010B\"\u0004\bF\u0010\u001cR \u0010I\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR(\u0010L\u001a\b\u0012\u0004\u0012\u00020<0K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bL\u0010N\"\u0004\bO\u0010PR(\u0010Q\u001a\b\u0012\u0004\u0012\u00020<0K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010M\u001a\u0004\bQ\u0010N\"\u0004\bR\u0010PR.\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00020K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010M\u001a\u0004\bT\u0010N\"\u0004\bU\u0010PR(\u0010V\u001a\b\u0012\u0004\u0012\u00020<0K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010M\u001a\u0004\bW\u0010N\"\u0004\bX\u0010PR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010@¨\u0006\\"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/AIChatViewModel;", "Landroidx/lifecycle/ViewModel;", "", "Lcom/tmall/campus/assistant/session/bean/AICardDataComponent;", "components", "", "card", "findComponentInfo", "(Ljava/util/List;Ljava/lang/String;)Lcom/tmall/campus/assistant/session/bean/AICardDataComponent;", "toCardName", "(Ljava/lang/String;)Ljava/lang/String;", "initialTopic", "extend", "ensureSessionCreated", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/assistant/chat/bean/AIChatDetailResponse;", "data", "Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", "transfer2MessageList", "(Lcom/tmall/campus/assistant/chat/bean/AIChatDetailResponse;)Ljava/util/List;", "Lcom/tmall/campus/assistant/chat/bean/AICardViewComponent;", "textComponents", "", "reduceViewComponents", "(Ljava/util/List;)Ljava/util/List;", ChannelProtocol.SessionId, "", "bindSessionId", "(Ljava/lang/String;)V", DXBindingXConstant.RESET, "()V", EventBusEnum.ResultType.RESULT_CANCEL, "content", "createUserMessage", "(Ljava/lang/String;)Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", MediationConstant.KEY_EXTRA_INFO, "createTextMessage", "(Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", XQRichTextView.IMAGE_URL, "localImagePath", "", "width", "height", "createImageMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", "targetQuestion", "createAssistantMessage", "(Ljava/lang/String;Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;)Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", "message", "Lkotlinx/coroutines/flow/Flow;", "Lcom/tmall/campus/assistant/chat/bean/AIChatChunkInfo;", "sendMessage", "(Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;)Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/Job;", "getChatDetail", "()Lkotlinx/coroutines/Job;", "loadMore", "onCleared", "Lcom/tmall/campus/assistant/session/event/SessionDeleteEvent;", "event", "", "onSessionDeleted", "(Lcom/tmall/campus/assistant/session/event/SessionDeleteEvent;)Z", "initializeSessionId", "Ljava/lang/String;", "getInitializeSessionId", "()Ljava/lang/String;", "setInitializeSessionId", "initializeExtraInfo", "getInitializeExtraInfo", "setInitializeExtraInfo", "Lcom/tmall/campus/apicenter/APICall;", "", "apiCall", "Lcom/tmall/campus/apicenter/APICall;", "Landroidx/lifecycle/MutableLiveData;", "isOutputting", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "setOutputting", "(Landroidx/lifecycle/MutableLiveData;)V", "isLoading", "setLoading", "messageList", "getMessageList", "setMessageList", "hasMoreLiveData", "getHasMoreLiveData", "setHasMoreLiveData", "currPageCursor", "<init>", "Companion", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIChatViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIChatViewModel.kt\ncom/tmall/campus/assistant/chat/AIChatViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,332:1\n1#2:333\n766#3:334\n857#3,2:335\n1855#3,2:337\n*S KotlinDebug\n*F\n+ 1 AIChatViewModel.kt\ncom/tmall/campus/assistant/chat/AIChatViewModel\n*L\n262#1:334\n262#1:335,2\n266#1:337,2\n*E\n"})
public final class AIChatViewModel extends ViewModel {

    @Nullable
    public APICall<Object> apiCall;

    @Nullable
    public String currPageCursor;

    @Nullable
    public String initializeExtraInfo;

    @Nullable
    public String initializeSessionId;

    @NotNull
    public MutableLiveData<Boolean> isOutputting = new MutableLiveData<>();

    @NotNull
    public MutableLiveData<Boolean> isLoading = new MutableLiveData<>();

    @NotNull
    public MutableLiveData<List<AIChatMessage>> messageList = new MutableLiveData<>();

    @NotNull
    public MutableLiveData<Boolean> hasMoreLiveData = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.assistant.chat.AIChatViewModel$ensureSessionCreated$1 */
    /* JADX INFO: compiled from: AIChatViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.chat.AIChatViewModel", m86453f = "AIChatViewModel.kt", m86454i = {}, m86455l = {219}, m86456m = "ensureSessionCreated", m86457n = {}, m86458s = {})
    public static final class C213771 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C213771(Continuation<? super C213771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AIChatViewModel.this.ensureSessionCreated(null, null, this);
        }
    }

    @Nullable
    public final String getInitializeSessionId() {
        return this.initializeSessionId;
    }

    public final void setInitializeSessionId(@Nullable String str) {
        this.initializeSessionId = str;
    }

    @Nullable
    public final String getInitializeExtraInfo() {
        return this.initializeExtraInfo;
    }

    public final void setInitializeExtraInfo(@Nullable String str) {
        this.initializeExtraInfo = str;
    }

    @NotNull
    public final MutableLiveData<Boolean> isOutputting() {
        return this.isOutputting;
    }

    @NotNull
    public final MutableLiveData<Boolean> isLoading() {
        return this.isLoading;
    }

    @NotNull
    public final MutableLiveData<List<AIChatMessage>> getMessageList() {
        return this.messageList;
    }

    @NotNull
    public final MutableLiveData<Boolean> getHasMoreLiveData() {
        return this.hasMoreLiveData;
    }

    public final void bindSessionId(@Nullable String sessionId) {
        this.initializeSessionId = sessionId;
    }

    public final void reset() {
        APICall<Object> aPICall = this.apiCall;
        if (aPICall != null) {
            aPICall.cancel();
        }
        this.isOutputting = new MutableLiveData<>();
        this.isLoading = new MutableLiveData<>();
        this.messageList = new MutableLiveData<>();
        this.hasMoreLiveData = new MutableLiveData<>();
        this.initializeExtraInfo = null;
        this.currPageCursor = null;
        this.apiCall = null;
    }

    public final void cancel() {
        APICall<Object> aPICall = this.apiCall;
        if (aPICall != null) {
            aPICall.cancel();
        }
        this.apiCall = null;
    }

    @NotNull
    public final AIChatMessage createUserMessage(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new AIChatMessage(this.initializeSessionId, content, Role.USER.getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 8388592, null);
    }

    @NotNull
    public final AIChatMessage createTextMessage(@Nullable String content, @Nullable String extraInfo) {
        return new AIChatMessage(this.initializeSessionId, content, Role.USER.getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, extraInfo, null, false, 7339776, null);
    }

    @NotNull
    public final AIChatMessage createImageMessage(@Nullable String content, @Nullable String imageUrl, @Nullable String localImagePath, @Nullable Integer width, @Nullable Integer height) {
        return new AIChatMessage(this.initializeSessionId, content, Role.USER.getValue(), null, imageUrl, height, width, localImagePath, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 8388352, null);
    }

    @NotNull
    public final AIChatMessage createAssistantMessage(@Nullable String content, @NotNull AIChatMessage targetQuestion) {
        Intrinsics.checkNotNullParameter(targetQuestion, "targetQuestion");
        AIChatMessage aIChatMessage = new AIChatMessage(this.initializeSessionId, content, Role.ASSISTANT.getValue(), null, null, null, null, null, null, null, null, targetQuestion.getLocalMsgId(), null, null, null, null, null, null, null, null, null, null, false, 8386544, null);
        aIChatMessage.setTargetQuestion(targetQuestion);
        return aIChatMessage;
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.chat.AIChatViewModel$sendMessage$1 */
    /* JADX INFO: compiled from: AIChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/tmall/campus/assistant/chat/bean/AIChatChunkInfo;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.chat.AIChatViewModel$sendMessage$1", m86453f = "AIChatViewModel.kt", m86454i = {0}, m86455l = {113, 118, 205}, m86456m = "invokeSuspend", m86457n = {"$this$callbackFlow"}, m86458s = {"L$0"})
    public static final class C213801 extends SuspendLambda implements Function2<ProducerScope<? super AIChatChunkInfo>, Continuation<? super Unit>, Object> {
        final /* synthetic */ AIChatMessage $message;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C213801(AIChatMessage aIChatMessage, Continuation<? super C213801> continuation) {
            super(2, continuation);
            this.$message = aIChatMessage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C213801 c213801 = AIChatViewModel.this.new C213801(this.$message, continuation);
            c213801.L$0 = obj;
            return c213801;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull ProducerScope<? super AIChatChunkInfo> producerScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213801) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            final ProducerScope producerScope;
            String jSONString;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                producerScope = (ProducerScope) this.L$0;
                AIChatViewModel aIChatViewModel = AIChatViewModel.this;
                String content = this.$message.getContent();
                this.L$0 = producerScope;
                this.label = 1;
                obj = AIChatViewModel.ensureSessionCreated$default(aIChatViewModel, content, null, this, 2, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                producerScope = (ProducerScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            if (str != null && str.length() != 0) {
                APICall aPICall = AIChatViewModel.this.apiCall;
                if (aPICall != null) {
                    aPICall.cancel();
                }
                GuideShortcut.INSTANCE.recordRecentSessionId(str);
                AIChatViewModel.this.setInitializeSessionId(str);
                String localMsgId = this.$message.getLocalMsgId();
                if (localMsgId == null || localMsgId.length() == 0) {
                    this.$message.setLocalMsgId(UUIDGenerator.INSTANCE.newOne());
                }
                String imageUrl = this.$message.getImageUrl();
                if (imageUrl == null || imageUrl.length() <= 0) {
                    jSONString = null;
                } else {
                    ArrayList arrayList = new ArrayList();
                    String imageUrl2 = this.$message.getImageUrl();
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.$message.getWidth());
                    sb.append('*');
                    sb.append(this.$message.getHeight());
                    arrayList.add(new AttachmentInfo("image", imageUrl2, sb.toString()));
                    jSONString = JSON.toJSONString(arrayList);
                }
                AIChatViewModel.this.isOutputting().postValue(Boxing.boxBoolean(true));
                AIChatViewModel aIChatViewModel2 = AIChatViewModel.this;
                AIChatApiService aiChatApiService = AIChatRepository.INSTANCE.getAiChatApiService();
                String initializeSessionId = AIChatViewModel.this.getInitializeSessionId();
                String localMsgId2 = this.$message.getLocalMsgId();
                String content2 = this.$message.getContent();
                Boolean boolIsRetry = this.$message.isRetry();
                String extraInfo = this.$message.getExtraInfo();
                if (extraInfo == null) {
                    extraInfo = AIChatViewModel.this.getInitializeExtraInfo();
                }
                aIChatViewModel2.apiCall = aiChatApiService.chat(initializeSessionId, localMsgId2, content2, null, jSONString, boolIsRetry, extraInfo);
                AICardCollector.INSTANCE.reset();
                APICall aPICall2 = AIChatViewModel.this.apiCall;
                if (aPICall2 != null) {
                    final AIChatViewModel aIChatViewModel3 = AIChatViewModel.this;
                    aPICall2.enqueueStream(new APIStreamCallback<Object>() { // from class: com.tmall.campus.assistant.chat.AIChatViewModel.sendMessage.1.2
                        @Override // com.tmall.campus.apicenter.APIStreamCallback
                        public void onReceiveData(@Nullable APICall<Object> call, @Nullable MtopStreamResponse response) {
                            byte[] bArr;
                            List<String> questions;
                            if (response != null) {
                                try {
                                    bArr = response.bytedata;
                                } catch (Exception e) {
                                    producerScope.mo86893trySendJP2dKIU(new AIChatChunkInfo(false, "", false, null, null, 24, null));
                                    aIChatViewModel3.isOutputting().postValue(Boolean.FALSE);
                                    AIChatTracker.INSTANCE.reportError("AIChatViewModel", "sendMessage: " + e.getMessage());
                                    SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                                    return;
                                }
                            } else {
                                bArr = null;
                            }
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            String str2 = new String(bArr, Charsets.UTF_8);
                            if (str2.length() > 0) {
                                String string = JSON.parseObject(str2).getString("data");
                                Intrinsics.checkNotNull(string);
                                if (string.length() > 0) {
                                    AIChatStreamResponse aIChatStreamResponse = (AIChatStreamResponse) JSON.parseObject(string, AIChatStreamResponse.class);
                                    if (AIChatStreamResponse.INSTANCE.isLastFrame(aIChatStreamResponse)) {
                                        Recommend recommend = aIChatStreamResponse.getRecommend();
                                        producerScope.mo86893trySendJP2dKIU(new AIChatChunkInfo(true, "", false, null, (recommend == null || (questions = recommend.getQuestions()) == null) ? null : CollectionsKt___CollectionsKt.filterNotNull(questions), 8, null));
                                        return;
                                    }
                                    List<AICardCollector.CardMatchResult> listProcess = AICardCollector.INSTANCE.process(aIChatStreamResponse.getContent());
                                    AIChatViewModel aIChatViewModel4 = aIChatViewModel3;
                                    ProducerScope<AIChatChunkInfo> producerScope2 = producerScope;
                                    for (AICardCollector.CardMatchResult cardMatchResult : listProcess) {
                                        String matchCardType = cardMatchResult.getMatchCardType();
                                        if (matchCardType != null && matchCardType.length() != 0) {
                                            producerScope2.mo86893trySendJP2dKIU(new AIChatChunkInfo(true, "", false, CollectionsKt__CollectionsJVMKt.listOf(aIChatViewModel4.findComponentInfo(aIChatStreamResponse.getComponents(), cardMatchResult.getMatchCardType())), null, 16, null));
                                        }
                                        String text = cardMatchResult.getText();
                                        String string2 = text != null ? StringsKt__StringsKt.trim((CharSequence) text).toString() : null;
                                        if (string2 != null && string2.length() != 0) {
                                            String text2 = cardMatchResult.getText();
                                            Intrinsics.checkNotNull(text2);
                                            producerScope2.mo86893trySendJP2dKIU(new AIChatChunkInfo(true, text2, false, null, null, 24, null));
                                        }
                                    }
                                }
                            }
                        }

                        @Override // com.tmall.campus.apicenter.APIStreamCallback
                        public void onFailure(@Nullable APICall<Object> call, @Nullable MtopStreamErrorEvent event) {
                            producerScope.mo86893trySendJP2dKIU(new AIChatChunkInfo(false, "", true, null, null, 24, null));
                            aIChatViewModel3.isOutputting().postValue(Boolean.FALSE);
                            AIChatTracker aIChatTracker = AIChatTracker.INSTANCE;
                            String[] strArr = new String[1];
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("sendMessage: onFailure: code: ");
                            sb2.append(event != null ? Integer.valueOf(event.responseCode) : null);
                            sb2.append(", retMsg: ");
                            sb2.append(event != null ? event.retMsg : null);
                            sb2.append(", retCode: ");
                            sb2.append(event != null ? event.retCode : null);
                            strArr[0] = sb2.toString();
                            aIChatTracker.reportError("AIChatViewModel", strArr);
                            SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                            AIChatLogger.INSTANCE.m78651d("onFailure");
                        }

                        @Override // com.tmall.campus.apicenter.APIStreamCallback
                        public void onFinish(@Nullable APICall<Object> call, @Nullable MtopStreamFinishEvent event) {
                            producerScope.mo86893trySendJP2dKIU(new AIChatChunkInfo(true, "", true, null, null, 24, null));
                            aIChatViewModel3.isOutputting().postValue(Boolean.FALSE);
                            SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                            AIChatLogger.INSTANCE.m78651d(DAttrConstant.VIEW_EVENT_FINISH);
                        }
                    });
                }
                final AIChatViewModel aIChatViewModel4 = AIChatViewModel.this;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.assistant.chat.AIChatViewModel.sendMessage.1.3
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        APICall aPICall3 = aIChatViewModel4.apiCall;
                        if (aPICall3 != null) {
                            aPICall3.cancel();
                        }
                    }
                };
                this.L$0 = null;
                this.label = 3;
                if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            producerScope.mo86893trySendJP2dKIU(new AIChatChunkInfo(false, "Failed to create session", true, null, null, 24, null));
            AIChatViewModel.this.isOutputting().postValue(Boxing.boxBoolean(false));
            AnonymousClass1 anonymousClass1 = new Function0<Unit>() { // from class: com.tmall.campus.assistant.chat.AIChatViewModel.sendMessage.1.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
            this.L$0 = null;
            this.label = 2;
            if (ProduceKt.awaitClose(producerScope, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Flow<AIChatChunkInfo> sendMessage(@NotNull AIChatMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return FlowKt.callbackFlow(new C213801(message, null));
    }

    public final AICardDataComponent findComponentInfo(List<AICardDataComponent> components, String card) {
        Object next;
        if (components != null) {
            Iterator<T> it = components.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                AICardDataComponent aICardDataComponent = (AICardDataComponent) next;
                StringBuilder sb = new StringBuilder();
                sb.append(Typography.less);
                sb.append(aICardDataComponent != null ? aICardDataComponent.getItemType() : null);
                sb.append("/>");
                if (Intrinsics.areEqual(sb.toString(), card)) {
                    break;
                }
            }
            AICardDataComponent aICardDataComponent2 = (AICardDataComponent) next;
            if (aICardDataComponent2 != null) {
                return aICardDataComponent2;
            }
        }
        return new AICardDataComponent(toCardName(card), null);
    }

    public final String toCardName(String card) {
        String strReplace$default;
        String strReplace$default2;
        return (card == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(card, "<", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strReplace$default, "/>", "", false, 4, (Object) null)) == null) ? "" : strReplace$default2;
    }

    public static /* synthetic */ Object ensureSessionCreated$default(AIChatViewModel aIChatViewModel, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return aIChatViewModel.ensureSessionCreated(str, str2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ensureSessionCreated(String str, String str2, Continuation<? super String> continuation) {
        C213771 c213771;
        if (continuation instanceof C213771) {
            c213771 = (C213771) continuation;
            int i = c213771.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c213771.label = i - Integer.MIN_VALUE;
            } else {
                c213771 = new C213771(continuation);
            }
        }
        Object objCreateSession = c213771.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c213771.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCreateSession);
            String str3 = this.initializeSessionId;
            if (str3 != null && str3.length() != 0) {
                return this.initializeSessionId;
            }
            if (str == null || str.length() == 0) {
                return null;
            }
            AISessionRepository aISessionRepository = AISessionRepository.INSTANCE;
            c213771.label = 1;
            objCreateSession = aISessionRepository.createSession(str, str2, c213771);
            if (objCreateSession == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCreateSession);
        }
        AISessionCreateResponse aISessionCreateResponse = (AISessionCreateResponse) objCreateSession;
        if (aISessionCreateResponse != null) {
            return aISessionCreateResponse.getSessionId();
        }
        return null;
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.chat.AIChatViewModel$getChatDetail$1 */
    /* JADX INFO: compiled from: AIChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.chat.AIChatViewModel$getChatDetail$1", m86453f = "AIChatViewModel.kt", m86454i = {}, m86455l = {227, 237, 237, 237, 237}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C213781(Continuation<? super C213781> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AIChatViewModel.this.new C213781(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x00d2 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Throwable th;
            AIChatViewModel aIChatViewModel;
            Unit unit;
            AIChatDetailResponse aIChatDetailResponse;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                } catch (Exception e) {
                    e.printStackTrace();
                    this.L$0 = null;
                    this.label = 4;
                    if (DelayKt.delay(200L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (Throwable th2) {
                this.L$0 = th2;
                this.label = 5;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                th = th2;
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AIChatViewModel.this.isLoading().postValue(Boxing.boxBoolean(true));
                String initializeSessionId = AIChatViewModel.this.getInitializeSessionId();
                if (initializeSessionId != null) {
                    aIChatViewModel = AIChatViewModel.this;
                    AIChatRepository aIChatRepository = AIChatRepository.INSTANCE;
                    String str = aIChatViewModel.currPageCursor;
                    this.L$0 = aIChatViewModel;
                    this.label = 1;
                    obj = aIChatRepository.getDetail(initializeSessionId, 20, str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.L$0 = null;
                this.label = 3;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                AIChatViewModel.this.isLoading().postValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            if (i != 1) {
                if (i == 2) {
                    unit = (Unit) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    AIChatViewModel.this.isLoading().postValue(Boxing.boxBoolean(false));
                    return unit;
                }
                if (i == 3 || i == 4) {
                    ResultKt.throwOnFailure(obj);
                    AIChatViewModel.this.isLoading().postValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                }
                if (i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) this.L$0;
                ResultKt.throwOnFailure(obj);
                AIChatViewModel.this.isLoading().postValue(Boxing.boxBoolean(false));
                throw th;
            }
            aIChatViewModel = (AIChatViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && (aIChatDetailResponse = (AIChatDetailResponse) baseResponse.getData()) != null) {
                aIChatViewModel.currPageCursor = aIChatDetailResponse.getPageCursor();
                aIChatViewModel.getMessageList().postValue(aIChatViewModel.transfer2MessageList(aIChatDetailResponse));
                aIChatViewModel.getHasMoreLiveData().postValue(Boxing.boxBoolean(Intrinsics.areEqual(aIChatDetailResponse.getHasMore(), Boxing.boxBoolean(true))));
                this.L$0 = null;
                this.label = 3;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                }
                AIChatViewModel.this.isLoading().postValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            Unit unit2 = Unit.INSTANCE;
            this.L$0 = unit2;
            this.label = 2;
            if (DelayKt.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            unit = unit2;
            AIChatViewModel.this.isLoading().postValue(Boxing.boxBoolean(false));
            return unit;
        }
    }

    @NotNull
    public final Job getChatDetail() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C213781(null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.chat.AIChatViewModel$loadMore$1 */
    /* JADX INFO: compiled from: AIChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.chat.AIChatViewModel$loadMore$1", m86453f = "AIChatViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C213791(Continuation<? super C213791> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AIChatViewModel.this.new C213791(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            AIChatViewModel aIChatViewModel;
            AIChatDetailResponse aIChatDetailResponse;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = AIChatViewModel.this.currPageCursor;
                if (str == null || str.length() == 0) {
                    return Unit.INSTANCE;
                }
                String initializeSessionId = AIChatViewModel.this.getInitializeSessionId();
                if (initializeSessionId != null) {
                    AIChatViewModel aIChatViewModel2 = AIChatViewModel.this;
                    AIChatRepository aIChatRepository = AIChatRepository.INSTANCE;
                    String str2 = aIChatViewModel2.currPageCursor;
                    this.L$0 = aIChatViewModel2;
                    this.label = 1;
                    obj = aIChatRepository.getDetail(initializeSessionId, 20, str2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    aIChatViewModel = aIChatViewModel2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aIChatViewModel = (AIChatViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && (aIChatDetailResponse = (AIChatDetailResponse) baseResponse.getData()) != null) {
                aIChatViewModel.currPageCursor = aIChatDetailResponse.getPageCursor();
                aIChatViewModel.getMessageList().postValue(aIChatViewModel.transfer2MessageList(aIChatDetailResponse));
                aIChatViewModel.getHasMoreLiveData().postValue(Boxing.boxBoolean(Intrinsics.areEqual(aIChatDetailResponse.getHasMore(), Boxing.boxBoolean(true))));
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job loadMore() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C213791(null), 2, null);
    }

    public final List<AIChatMessage> transfer2MessageList(AIChatDetailResponse data) {
        ArrayList<AIChatMessage> arrayList;
        Object next;
        String str;
        String str2;
        String text;
        List listFilterNotNull;
        List<AICardViewComponent> viewComponents;
        List<AIChatMessage> messages = data.getMessages();
        if (messages == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(messages)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : listFilterNotNull) {
                AIChatMessage aIChatMessage = (AIChatMessage) obj;
                String content = aIChatMessage.getContent();
                if ((content != null && content.length() != 0) || ((viewComponents = aIChatMessage.getViewComponents()) != null && !viewComponents.isEmpty())) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList != null) {
            for (AIChatMessage aIChatMessage2 : arrayList) {
                aIChatMessage2.setStatus(MessageStatus.DONE);
                ArrayList<AICardCollector.CardMatchResult> textComponents = AICardCollector.INSTANCE.getTextComponents(aIChatMessage2.getContent());
                ArrayList arrayList2 = new ArrayList();
                for (AICardCollector.CardMatchResult cardMatchResult : textComponents) {
                    if (cardMatchResult.isCard()) {
                        arrayList2.add(new AICardViewComponent(null, findComponentInfo(aIChatMessage2.getComponents(), cardMatchResult.getMatchCardType()), null, false, 13, null));
                    } else if (cardMatchResult.isText() && (text = cardMatchResult.getText()) != null && text.length() != 0) {
                        AICardViewComponent aICardViewComponent = new AICardViewComponent(null, null, null, false, 15, null);
                        aICardViewComponent.setText(cardMatchResult.getText());
                        arrayList2.add(aICardViewComponent);
                    }
                }
                aIChatMessage2.setViewComponents(reduceViewComponents(arrayList2));
                String imageUrl = aIChatMessage2.getImageUrl();
                if (imageUrl == null || imageUrl.length() == 0) {
                    String imageLocalPath = aIChatMessage2.getImageLocalPath();
                    if (imageLocalPath == null || imageLocalPath.length() == 0) {
                        List<AttachmentInfo> attachments = aIChatMessage2.getAttachments();
                        if (attachments != null) {
                            Iterator<T> it = attachments.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (Intrinsics.areEqual(((AttachmentInfo) next).getType(), "image")) {
                                    break;
                                }
                            }
                            AttachmentInfo attachmentInfo = (AttachmentInfo) next;
                            if (attachmentInfo != null) {
                                aIChatMessage2.setImageUrl(attachmentInfo.getUrl());
                                String size = attachmentInfo.getSize();
                                List listSplit$default = size != null ? StringsKt__StringsKt.split$default((CharSequence) size, new String[]{AtomString.ATOM__star_}, false, 0, 6, (Object) null) : null;
                                aIChatMessage2.setWidth((listSplit$default == null || (str2 = (String) listSplit$default.get(0)) == null) ? null : Integer.valueOf(Integer.parseInt(str2)));
                                aIChatMessage2.setHeight((listSplit$default == null || (str = (String) listSplit$default.get(1)) == null) ? null : Integer.valueOf(Integer.parseInt(str)));
                            }
                        }
                    }
                }
            }
        }
        return arrayList == null ? CollectionsKt__CollectionsKt.emptyList() : arrayList;
    }

    public final List<AICardViewComponent> reduceViewComponents(List<AICardViewComponent> textComponents) {
        AICardViewComponent next;
        ArrayList arrayList = new ArrayList();
        Iterator<AICardViewComponent> it = textComponents.iterator();
        while (true) {
            AICardViewComponent aICardViewComponent = null;
            while (it.hasNext()) {
                next = it.next();
                if (next.isCard()) {
                    break;
                }
                if (aICardViewComponent == null) {
                    arrayList.add(next);
                    aICardViewComponent = next;
                } else {
                    aICardViewComponent.setText(aICardViewComponent.getText() + next.getText());
                }
            }
            return arrayList;
            arrayList.add(next);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        APICall<Object> aPICall = this.apiCall;
        if (aPICall == null || aPICall.isCanceled()) {
            return;
        }
        APICall<Object> aPICall2 = this.apiCall;
        if (aPICall2 != null) {
            aPICall2.cancel();
        }
        this.apiCall = null;
    }

    public final boolean onSessionDeleted(@NotNull SessionDeleteEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getIsClear() || Intrinsics.areEqual(GuideShortcut.INSTANCE.getRecentSessionId(), event.getDeleteId())) {
            GuideShortcut.INSTANCE.clear();
        }
        return event.getIsClear() || Intrinsics.areEqual(event.getDeleteId(), this.initializeSessionId);
    }
}
