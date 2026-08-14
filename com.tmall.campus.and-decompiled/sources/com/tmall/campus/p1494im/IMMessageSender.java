package com.tmall.campus.p1494im;

import com.ali.user.open.core.util.ParamsConstants;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.aim.AIMFileMimeType;
import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMModule;
import com.alibaba.dingpaas.aim.AIMMsgAudioContent;
import com.alibaba.dingpaas.aim.AIMMsgAudioType;
import com.alibaba.dingpaas.aim.AIMMsgContent;
import com.alibaba.dingpaas.aim.AIMMsgContentType;
import com.alibaba.dingpaas.aim.AIMMsgCustomContent;
import com.alibaba.dingpaas.aim.AIMMsgImageCompressType;
import com.alibaba.dingpaas.aim.AIMMsgImageContent;
import com.alibaba.dingpaas.aim.AIMMsgImageFileType;
import com.alibaba.dingpaas.aim.AIMMsgReSendMessage;
import com.alibaba.dingpaas.aim.AIMMsgReSendMsgListener;
import com.alibaba.dingpaas.aim.AIMMsgRecallMsgListener;
import com.alibaba.dingpaas.aim.AIMMsgSendMessage;
import com.alibaba.dingpaas.aim.AIMMsgSendMsgListener;
import com.alibaba.dingpaas.aim.AIMMsgService;
import com.alibaba.dingpaas.aim.AIMMsgTextContent;
import com.alibaba.dingpaas.aim.AIMMsgVideoContent;
import com.alibaba.dingpaas.base.DPSError;
import com.alibaba.dingpaas.base.DPSUserId;
import com.luck.picture.lib.config.PictureMimeType;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.accs.utl.BaseMonitor;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import com.tmall.campus.video.VideoUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IMMessageSender.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002()B\u000f\u0012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'J\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ2\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ2\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010\u000eJ,\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\"\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020 H\u0082@¢\u0006\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/im/IMMessageSender;", "", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "conv", "", "text", "Lcom/tmall/campus/im/MessageSendResult;", "sendMessage", "(Lcom/alibaba/dingpaas/aim/AIMConversation;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "localPath", "", "width", "height", "sendImageMessage", "(Lcom/alibaba/dingpaas/aim/AIMConversation;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendVideoMessage", "", "duration", "sendAudioMessage", "(Lcom/alibaba/dingpaas/aim/AIMConversation;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "type", "sendCustomTextMessage", "(ILcom/alibaba/dingpaas/aim/AIMConversation;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "message", "Lcom/alibaba/dingpaas/base/DPSError;", BaseMonitor.COUNT_POINT_RESEND, "(Lcom/alibaba/dingpaas/aim/AIMMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", InnoMain.INNO_KEY_CID, "mid", "recall", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/alibaba/dingpaas/aim/AIMMsgSendMessage;", "onSend", "(Lcom/alibaba/dingpaas/aim/AIMMsgSendMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/alibaba/dingpaas/base/DPSUserId;", "currentUserId", "Lcom/alibaba/dingpaas/base/DPSUserId;", "<init>", "(Lcom/alibaba/dingpaas/base/DPSUserId;)V", "Companion", "SimpleMsgSendMsgListener", "campus_im_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nIMMessageSender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IMMessageSender.kt\ncom/tmall/campus/im/IMMessageSender\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,245:1\n314#2,11:246\n314#2,11:257\n*S KotlinDebug\n*F\n+ 1 IMMessageSender.kt\ncom/tmall/campus/im/IMMessageSender\n*L\n175#1:246,11\n195#1:257,11\n*E\n"})
public final class IMMessageSender {

    @NotNull
    public final DPSUserId currentUserId;

    public IMMessageSender(@NotNull DPSUserId currentUserId) {
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        this.currentUserId = currentUserId;
    }

    @Nullable
    public final Object sendMessage(@NotNull AIMConversation aIMConversation, @NotNull String str, @NotNull Continuation<? super MessageSendResult> continuation) {
        AIMMsgTextContent aIMMsgTextContent = new AIMMsgTextContent();
        aIMMsgTextContent.text = str;
        AIMMsgContent aIMMsgContent = new AIMMsgContent();
        aIMMsgContent.contentType = AIMMsgContentType.CONTENT_TYPE_TEXT;
        aIMMsgContent.textContent = aIMMsgTextContent;
        AIMMsgSendMessage aIMMsgSendMessage = new AIMMsgSendMessage();
        aIMMsgSendMessage.cid = aIMConversation.cid;
        aIMMsgSendMessage.content = aIMMsgContent;
        ArrayList<DPSUserId> arrayList = new ArrayList<>();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, new ArrayList(aIMConversation.userids));
        aIMMsgSendMessage.receivers = arrayList;
        return onSend(aIMMsgSendMessage, continuation);
    }

    @Nullable
    public final Object sendImageMessage(@NotNull AIMConversation aIMConversation, @NotNull String str, int i, int i2, @NotNull Continuation<? super MessageSendResult> continuation) {
        AIMMsgImageContent aIMMsgImageContent = new AIMMsgImageContent();
        aIMMsgImageContent.localPath = str;
        aIMMsgImageContent.width = i;
        aIMMsgImageContent.height = i2;
        aIMMsgImageContent.type = AIMMsgImageCompressType.IMAGE_COMPRESS_TYPE_ORIGINAL;
        aIMMsgImageContent.fileType = AIMMsgImageFileType.IMAGE_FILE_TYPE_JPG;
        aIMMsgImageContent.mimeType = "image/jpeg";
        AIMMsgContent aIMMsgContent = new AIMMsgContent();
        aIMMsgContent.contentType = AIMMsgContentType.CONTENT_TYPE_IMAGE;
        aIMMsgContent.imageContent = aIMMsgImageContent;
        AIMMsgSendMessage aIMMsgSendMessage = new AIMMsgSendMessage();
        ArrayList<DPSUserId> arrayList = new ArrayList<>();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, new ArrayList(aIMConversation.userids));
        aIMMsgSendMessage.cid = aIMConversation.cid;
        aIMMsgSendMessage.content = aIMMsgContent;
        aIMMsgSendMessage.receivers = arrayList;
        return onSend(aIMMsgSendMessage, continuation);
    }

    @Nullable
    public final Object sendVideoMessage(@NotNull AIMConversation aIMConversation, @NotNull String str, int i, int i2, @NotNull Continuation<? super MessageSendResult> continuation) {
        AIMMsgVideoContent aIMMsgVideoContent = new AIMMsgVideoContent();
        aIMMsgVideoContent.localPath = str;
        aIMMsgVideoContent.width = i;
        aIMMsgVideoContent.height = i2;
        aIMMsgVideoContent.fileType = PictureMimeType.MP4;
        aIMMsgVideoContent.mimeType = "video/mp4";
        File videoCoverFile = VideoUtil.INSTANCE.getVideoCoverFile(str);
        aIMMsgVideoContent.coverLocalPath = videoCoverFile != null ? videoCoverFile.getPath() : null;
        aIMMsgVideoContent.coverFileType = AIMMsgImageFileType.IMAGE_FILE_TYPE_JPG;
        aIMMsgVideoContent.coverMimeType = "image/jpeg";
        AIMMsgContent aIMMsgContent = new AIMMsgContent();
        aIMMsgContent.contentType = AIMMsgContentType.CONTENT_TYPE_VIDEO;
        aIMMsgContent.videoContent = aIMMsgVideoContent;
        AIMMsgSendMessage aIMMsgSendMessage = new AIMMsgSendMessage();
        ArrayList<DPSUserId> arrayList = new ArrayList<>();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, new ArrayList(aIMConversation.userids));
        aIMMsgSendMessage.cid = aIMConversation.cid;
        aIMMsgSendMessage.content = aIMMsgContent;
        aIMMsgSendMessage.receivers = arrayList;
        return onSend(aIMMsgSendMessage, continuation);
    }

    @Nullable
    public final Object sendAudioMessage(@NotNull AIMConversation aIMConversation, @NotNull String str, long j, @NotNull Continuation<? super MessageSendResult> continuation) {
        AIMMsgAudioContent aIMMsgAudioContent = new AIMMsgAudioContent();
        aIMMsgAudioContent.localPath = str;
        aIMMsgAudioContent.uploadPath = str;
        aIMMsgAudioContent.mimeType = AIMFileMimeType.MT_AUDIO_MP3;
        aIMMsgAudioContent.audioType = AIMMsgAudioType.AUDIO_TYPE_UNKNOWN;
        aIMMsgAudioContent.duration = j;
        AIMMsgContent aIMMsgContent = new AIMMsgContent();
        aIMMsgContent.contentType = AIMMsgContentType.CONTENT_TYPE_AUDIO;
        aIMMsgContent.audioContent = aIMMsgAudioContent;
        AIMMsgSendMessage aIMMsgSendMessage = new AIMMsgSendMessage();
        ArrayList<DPSUserId> arrayList = new ArrayList<>();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, new ArrayList(aIMConversation.userids));
        aIMMsgSendMessage.cid = aIMConversation.cid;
        aIMMsgSendMessage.content = aIMMsgContent;
        aIMMsgSendMessage.receivers = arrayList;
        return onSend(aIMMsgSendMessage, continuation);
    }

    @Nullable
    public final Object sendCustomTextMessage(int i, @NotNull AIMConversation aIMConversation, @NotNull String str, @NotNull Continuation<? super MessageSendResult> continuation) {
        AIMMsgCustomContent aIMMsgCustomContent = new AIMMsgCustomContent();
        aIMMsgCustomContent.type = i;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        aIMMsgCustomContent.binaryData = bytes;
        AIMMsgContent aIMMsgContent = new AIMMsgContent();
        aIMMsgContent.contentType = AIMMsgContentType.CONTENT_TYPE_CUSTOM;
        aIMMsgContent.customContent = aIMMsgCustomContent;
        AIMMsgSendMessage aIMMsgSendMessage = new AIMMsgSendMessage();
        aIMMsgSendMessage.cid = aIMConversation.cid;
        aIMMsgSendMessage.content = aIMMsgContent;
        ArrayList<DPSUserId> arrayList = new ArrayList<>();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, new ArrayList(aIMConversation.userids));
        aIMMsgSendMessage.receivers = arrayList;
        return onSend(aIMMsgSendMessage, continuation);
    }

    public final Object onSend(AIMMsgSendMessage aIMMsgSendMessage, Continuation<? super MessageSendResult> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        AIMMsgService msgService = AIMModule.getModuleInstance(this.currentUserId).getMsgService();
        final String strValueOf = String.valueOf(System.currentTimeMillis());
        HashMap<String, String> map = aIMMsgSendMessage.localExtension;
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(ParamsConstants.Key.PARAM_TRACE_ID, strValueOf);
        aIMMsgSendMessage.localExtension = map;
        msgService.sendMessage(aIMMsgSendMessage, new SimpleMsgSendMsgListener(this) { // from class: com.tmall.campus.im.IMMessageSender$onSend$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super();
            }

            @Override // com.tmall.campus.im.IMMessageSender.SimpleMsgSendMsgListener, com.alibaba.dingpaas.aim.AIMMsgSendMsgListener
            public void onFailure(@Nullable DPSError error) {
                super.onFailure(error);
                Continuation<MessageSendResult> continuation2 = safeContinuation;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m87511constructorimpl(new MessageSendResult(null, error, strValueOf)));
            }

            @Override // com.tmall.campus.im.IMMessageSender.SimpleMsgSendMsgListener, com.alibaba.dingpaas.aim.AIMMsgSendMsgListener
            public void onSuccess(@Nullable AIMMessage message) {
                super.onSuccess(message);
                Continuation<MessageSendResult> continuation2 = safeContinuation;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m87511constructorimpl(new MessageSendResult(message, null, strValueOf)));
            }
        }, new HashMap<>());
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX INFO: compiled from: IMMessageSender.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0096\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/im/IMMessageSender$SimpleMsgSendMsgListener;", "Lcom/alibaba/dingpaas/aim/AIMMsgSendMsgListener;", "(Lcom/tmall/campus/im/IMMessageSender;)V", "onFailure", "", "error", "Lcom/alibaba/dingpaas/base/DPSError;", "onProgress", "progress", "", "onSuccess", "message", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "campus_im_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public class SimpleMsgSendMsgListener implements AIMMsgSendMsgListener {
        public SimpleMsgSendMsgListener() {
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgSendMsgListener
        public void onProgress(double progress) {
            Logger.d$default(Logger.INSTANCE, "IMMessageSender", "onProgress: " + progress, null, 4, null);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgSendMsgListener
        public void onSuccess(@Nullable AIMMessage message) {
            Logger.d$default(Logger.INSTANCE, "IMMessageSender", "onSuccess: " + message, null, 4, null);
        }

        @Override // com.alibaba.dingpaas.aim.AIMMsgSendMsgListener
        public void onFailure(@Nullable DPSError error) {
            Logger.d$default(Logger.INSTANCE, "IMMessageSender", "onFailure: " + error, null, 4, null);
        }
    }

    @Nullable
    public final Object recall(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super DPSError> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        AIMModule.getModuleInstance(this.currentUserId).getMsgService().recallMessage(str, str2, new AIMMsgRecallMsgListener() { // from class: com.tmall.campus.im.IMMessageSender$recall$2$1
            @Override // com.alibaba.dingpaas.aim.AIMMsgRecallMsgListener
            public void onSuccess() {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
            }

            @Override // com.alibaba.dingpaas.aim.AIMMsgRecallMsgListener
            public void onFailure(@Nullable DPSError error) {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, error, null, 2, null);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Nullable
    public final Object resend(@NotNull AIMMessage aIMMessage, @NotNull Continuation<? super DPSError> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        AIMMsgService msgService = AIMModule.getModuleInstance(this.currentUserId).getMsgService();
        AIMMsgReSendMessage aIMMsgReSendMessage = new AIMMsgReSendMessage();
        aIMMsgReSendMessage.cid = aIMMessage.cid;
        aIMMsgReSendMessage.localid = aIMMessage.localid;
        msgService.resendMessage(aIMMsgReSendMessage, new AIMMsgReSendMsgListener() { // from class: com.tmall.campus.im.IMMessageSender$resend$2$1
            @Override // com.alibaba.dingpaas.aim.AIMMsgReSendMsgListener
            public void onProgress(double progress) {
            }

            @Override // com.alibaba.dingpaas.aim.AIMMsgReSendMsgListener
            public void onSuccess(@Nullable AIMMessage message) {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
            }

            @Override // com.alibaba.dingpaas.aim.AIMMsgReSendMsgListener
            public void onFailure(@Nullable DPSError error) {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, error, null, 2, null);
            }
        }, new HashMap<>());
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
