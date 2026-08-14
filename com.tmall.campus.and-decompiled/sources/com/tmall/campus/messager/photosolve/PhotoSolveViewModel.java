package com.tmall.campus.messager.photosolve;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.stream.MtopStreamErrorEvent;
import com.taobao.tao.stream.MtopStreamFinishEvent;
import com.taobao.tao.stream.MtopStreamResponse;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APIStreamCallback;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.photosolve.bean.ArrayBase;
import com.tmall.campus.messager.photosolve.bean.Choice;
import com.tmall.campus.messager.photosolve.bean.Content;
import com.tmall.campus.messager.photosolve.bean.ConversationIdInfo;
import com.tmall.campus.messager.photosolve.bean.Message;
import com.tmall.campus.messager.photosolve.bean.Output;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveApiService;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveChunkInfo;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveMessage;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveRepository;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveStreamResponse;
import com.tmall.campus.messager.photosolve.bean.PlanData;
import com.tmall.campus.messager.photosolve.bean.Raw;
import com.tmall.campus.messager.photosolve.bean.ResourceFrame;
import com.tmall.campus.messager.photosolve.bean.ResourceResponse;
import com.tmall.campus.messager.photosolve.bean.Role;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.UUIDGenerator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoSolveViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\u0018\u0000 I2\u00020\u0001:\u0001IB\u0007¢\u0006\u0004\bH\u0010\u0015J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R\"\u0010-\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00103\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102R$\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010.R%\u0010?\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010>0\u001d8\u0006¢\u0006\f\n\u0004\b?\u0010\u001f\u001a\u0004\b\u0014\u0010 R,\u0010B\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010A\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006J"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/PhotoSolveViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;", "genImageMessage", "()Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;", "", "content", "genQuestionMessage", "(Ljava/lang/String;)Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;", "question", "genAnswerMessage", "(Ljava/lang/String;Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;)Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;", "message", "Lkotlinx/coroutines/flow/Flow;", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveChunkInfo;", "sendMessage", "(Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;)Lkotlinx/coroutines/flow/Flow;", "", "saveMessage", "(Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;)V", "getSampleList", "()V", "", "turnOn", "Z", "getTurnOn", "()Z", "setTurnOn", "(Z)V", "Landroidx/lifecycle/MutableLiveData;", "isThinking", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "setThinking", "(Landroidx/lifecycle/MutableLiveData;)V", "", AtomString.ATOM_with, "I", "getWith", "()I", "setWith", "(I)V", "height", "getHeight", "setHeight", "key", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "localPath", "getLocalPath", "setLocalPath", "", "id", "Ljava/lang/Long;", "getId", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "conversationKey", "", "sampleList", "Lcom/tmall/campus/apicenter/APICall;", "", "apiCall", "Lcom/tmall/campus/apicenter/APICall;", "getApiCall", "()Lcom/tmall/campus/apicenter/APICall;", "setApiCall", "(Lcom/tmall/campus/apicenter/APICall;)V", "<init>", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PhotoSolveViewModel extends ViewModel {

    @Nullable
    public APICall<Object> apiCall;
    public int height;

    @Nullable
    public Long id;
    public volatile boolean turnOn;
    public int with;

    @NotNull
    public MutableLiveData<Boolean> isThinking = new MutableLiveData<>();

    @NotNull
    public String key = "";

    @NotNull
    public String localPath = "";

    @NotNull
    public final String conversationKey = UUIDGenerator.INSTANCE.newOne();

    @NotNull
    public final MutableLiveData<List<String>> sampleList = new MutableLiveData<>();

    public final boolean getTurnOn() {
        return this.turnOn;
    }

    public final void setTurnOn(boolean z) {
        this.turnOn = z;
    }

    @NotNull
    public final MutableLiveData<Boolean> isThinking() {
        return this.isThinking;
    }

    public final void setWith(int i) {
        this.with = i;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final void setKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    @NotNull
    public final String getLocalPath() {
        return this.localPath;
    }

    public final void setLocalPath(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localPath = str;
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    public final void setId(@Nullable Long l) {
        this.id = l;
    }

    @NotNull
    public final MutableLiveData<List<String>> getSampleList() {
        return this.sampleList;
    }

    @Nullable
    public final APICall<Object> getApiCall() {
        return this.apiCall;
    }

    public final void setApiCall(@Nullable APICall<Object> aPICall) {
        this.apiCall = aPICall;
    }

    @NotNull
    public final PhotoSolveMessage genImageMessage() {
        PhotoSolveMessage photoSolveMessage = new PhotoSolveMessage("按照题号分段，帮我给出每道题的答案和解析，并总结学科、知识点", Role.USER.getValue(), this.key, Integer.valueOf(this.height), Integer.valueOf(this.with), "photosolve", this.id, this.conversationKey);
        photoSolveMessage.setLocalImagePath(this.localPath);
        return photoSolveMessage;
    }

    @NotNull
    public final PhotoSolveMessage genQuestionMessage(@Nullable String content) {
        return new PhotoSolveMessage(content, Role.USER.getValue(), this.key, null, null, "photosolve", this.id, this.conversationKey);
    }

    @NotNull
    public final PhotoSolveMessage genAnswerMessage(@Nullable String content, @NotNull PhotoSolveMessage question) {
        Intrinsics.checkNotNullParameter(question, "question");
        PhotoSolveMessage photoSolveMessage = new PhotoSolveMessage(content, Role.ASSISTANT.getValue(), null, null, null, "photosolve", this.id, this.conversationKey);
        photoSolveMessage.setTargetQuestion(question);
        return photoSolveMessage;
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.photosolve.PhotoSolveViewModel$sendMessage$1 */
    /* JADX INFO: compiled from: PhotoSolveViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveChunkInfo;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.photosolve.PhotoSolveViewModel$sendMessage$1", m86453f = "PhotoSolveViewModel.kt", m86454i = {}, m86455l = {108}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225601 extends SuspendLambda implements Function2<ProducerScope<? super PhotoSolveChunkInfo>, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhotoSolveMessage $message;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225601(PhotoSolveMessage photoSolveMessage, Continuation<? super C225601> continuation) {
            super(2, continuation);
            this.$message = photoSolveMessage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C225601 c225601 = PhotoSolveViewModel.this.new C225601(this.$message, continuation);
            c225601.L$0 = obj;
            return c225601;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull ProducerScope<? super PhotoSolveChunkInfo> producerScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225601) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                PhotoSolveViewModel.this.isThinking().postValue(Boxing.boxBoolean(true));
                PhotoSolveViewModel.this.setTurnOn(true);
                PhotoSolveViewModel photoSolveViewModel = PhotoSolveViewModel.this;
                PhotoSolveApiService photoSolveApiService = PhotoSolveRepository.INSTANCE.getPhotoSolveApiService();
                String content = this.$message.getContent();
                if (content == null) {
                    content = "按照题号分段，帮我给出每道题的答案和解析，并总结学科、知识点";
                }
                photoSolveViewModel.setApiCall(PhotoSolveApiService.DefaultImpls.chat$default(photoSolveApiService, content, this.$message.getImage(), PhotoSolveViewModel.this.getId(), null, null, 24, null));
                APICall<Object> apiCall = PhotoSolveViewModel.this.getApiCall();
                if (apiCall != null) {
                    final PhotoSolveViewModel photoSolveViewModel2 = PhotoSolveViewModel.this;
                    apiCall.enqueueStream(new APIStreamCallback<Object>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveViewModel.sendMessage.1.1
                        @Override // com.tmall.campus.apicenter.APIStreamCallback
                        public void onReceiveData(@Nullable APICall<Object> call, @Nullable MtopStreamResponse response) {
                            byte[] bArr;
                            Output output;
                            List<Choice> choices;
                            Choice choice;
                            Message message;
                            List<Content> content2;
                            Content content3;
                            if (response != null) {
                                try {
                                    bArr = response.bytedata;
                                } catch (Exception e) {
                                    producerScope.mo86893trySendJP2dKIU(new PhotoSolveChunkInfo(false, "", false));
                                    photoSolveViewModel2.isThinking().postValue(Boolean.FALSE);
                                    PhotoSolveTracker.INSTANCE.reportError("PhotoSolveViewModel", "sendMessage: " + e.getMessage());
                                    SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                                    return;
                                }
                            } else {
                                bArr = null;
                            }
                            if (bArr == null) {
                                bArr = new byte[0];
                            }
                            Raw raw = ((PhotoSolveStreamResponse) JSON.parseObject(JSON.parseObject(new String(bArr, Charsets.UTF_8)).getString("data"), PhotoSolveStreamResponse.class)).getRaw();
                            String text = (raw == null || (output = raw.getOutput()) == null || (choices = output.getChoices()) == null || (choice = (Choice) CollectionsKt___CollectionsKt.getOrNull(choices, 0)) == null || (message = choice.getMessage()) == null || (content2 = message.getContent()) == null || (content3 = (Content) CollectionsKt___CollectionsKt.getOrNull(content2, 0)) == null) ? null : content3.getText();
                            if (text != null && !StringsKt__StringsJVMKt.isBlank(text)) {
                                producerScope.mo86893trySendJP2dKIU(new PhotoSolveChunkInfo(true, text, false));
                                Logger.i$default(Logger.INSTANCE, "PhotoSolveViewModel", "text: " + text, null, 4, null);
                            }
                        }

                        @Override // com.tmall.campus.apicenter.APIStreamCallback
                        public void onFailure(@Nullable APICall<Object> call, @Nullable MtopStreamErrorEvent event) {
                            producerScope.mo86893trySendJP2dKIU(new PhotoSolveChunkInfo(false, "", true));
                            photoSolveViewModel2.isThinking().postValue(Boolean.FALSE);
                            PhotoSolveTracker photoSolveTracker = PhotoSolveTracker.INSTANCE;
                            String[] strArr = new String[1];
                            StringBuilder sb = new StringBuilder();
                            sb.append("sendMessage: onFailure: code: ");
                            sb.append(event != null ? Integer.valueOf(event.responseCode) : null);
                            sb.append(", retMsg: ");
                            sb.append(event != null ? event.retMsg : null);
                            sb.append(", retCode: ");
                            sb.append(event != null ? event.retCode : null);
                            strArr[0] = sb.toString();
                            photoSolveTracker.reportError("PhotoSolveViewModel", strArr);
                            SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                        }

                        @Override // com.tmall.campus.apicenter.APIStreamCallback
                        public void onFinish(@Nullable APICall<Object> call, @Nullable MtopStreamFinishEvent event) {
                            producerScope.mo86893trySendJP2dKIU(new PhotoSolveChunkInfo(true, "", true));
                            photoSolveViewModel2.isThinking().postValue(Boolean.FALSE);
                            SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                        }
                    });
                }
                final PhotoSolveViewModel photoSolveViewModel3 = PhotoSolveViewModel.this;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveViewModel.sendMessage.1.2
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
                        APICall<Object> apiCall2 = photoSolveViewModel3.getApiCall();
                        if (apiCall2 != null) {
                            apiCall2.cancel();
                        }
                    }
                };
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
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

    @NotNull
    public final Flow<PhotoSolveChunkInfo> sendMessage(@NotNull PhotoSolveMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return FlowKt.callbackFlow(new C225601(message, null));
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.photosolve.PhotoSolveViewModel$saveMessage$1 */
    /* JADX INFO: compiled from: PhotoSolveViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.photosolve.PhotoSolveViewModel$saveMessage$1", m86453f = "PhotoSolveViewModel.kt", m86454i = {}, m86455l = {125}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhotoSolveMessage $message;
        int label;
        final /* synthetic */ PhotoSolveViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225591(PhotoSolveMessage photoSolveMessage, PhotoSolveViewModel photoSolveViewModel, Continuation<? super C225591> continuation) {
            super(2, continuation);
            this.$message = photoSolveMessage;
            this.this$0 = photoSolveViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C225591(this.$message, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PhotoSolveRepository photoSolveRepository = PhotoSolveRepository.INSTANCE;
                PhotoSolveMessage photoSolveMessage = this.$message;
                this.label = 1;
                obj = photoSolveRepository.save(photoSolveMessage, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && baseResponse.getIsSuccessful()) {
                PhotoSolveViewModel photoSolveViewModel = this.this$0;
                ConversationIdInfo conversationIdInfo = (ConversationIdInfo) baseResponse.getData();
                photoSolveViewModel.setId(conversationIdInfo != null ? conversationIdInfo.getConversationId() : null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void saveMessage(@NotNull PhotoSolveMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225591(message, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.photosolve.PhotoSolveViewModel$getSampleList$1 */
    /* JADX INFO: compiled from: PhotoSolveViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.photosolve.PhotoSolveViewModel$getSampleList$1", m86453f = "PhotoSolveViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SPADE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPhotoSolveViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSolveViewModel.kt\ncom/tmall/campus/messager/photosolve/PhotoSolveViewModel$getSampleList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1603#2,9:154\n1855#2:163\n1856#2:165\n1612#2:166\n1#3:164\n*S KotlinDebug\n*F\n+ 1 PhotoSolveViewModel.kt\ncom/tmall/campus/messager/photosolve/PhotoSolveViewModel$getSampleList$1\n*L\n146#1:154,9\n146#1:163\n146#1:165\n146#1:166\n146#1:164\n*E\n"})
    public static final class C225581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C225581(Continuation<? super C225581> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PhotoSolveViewModel.this.new C225581(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            String str2;
            List<ResourceFrame> resourceFrameList;
            ResourceFrame resourceFrame;
            PlanData planData;
            List<ArrayBase> arrayBase;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AppInfo appInfo = AppInfo.INSTANCE;
                if (appInfo.getEnv() == 0) {
                    str = "138";
                } else {
                    str = "137";
                }
                if (appInfo.getEnv() == 0) {
                    str2 = "355";
                } else {
                    str2 = "353";
                }
                PhotoSolveRepository photoSolveRepository = PhotoSolveRepository.INSTANCE;
                this.label = 1;
                obj = photoSolveRepository.getReSample(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse != null && baseResponse.getIsSuccessful()) {
                ResourceResponse resourceResponse = (ResourceResponse) baseResponse.getData();
                ArrayList arrayList = null;
                if (resourceResponse != null && (resourceFrameList = resourceResponse.getResourceFrameList()) != null && (resourceFrame = (ResourceFrame) CollectionsKt___CollectionsKt.getOrNull(resourceFrameList, 0)) != null && (planData = resourceFrame.getPlanData()) != null && (arrayBase = planData.getArrayBase()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (ArrayBase arrayBase2 : arrayBase) {
                        String custCategoryName = arrayBase2 != null ? arrayBase2.getCustCategoryName() : null;
                        if (custCategoryName != null) {
                            arrayList2.add(custCategoryName);
                        }
                    }
                    arrayList = arrayList2;
                }
                PhotoSolveViewModel.this.getSampleList().postValue(arrayList);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: getSampleList, reason: collision with other method in class */
    public final void m87404getSampleList() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225581(null), 3, null);
    }
}
