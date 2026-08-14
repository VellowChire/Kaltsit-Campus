package com.tmall.campus.messager.chat;

import android.app.Activity;
import android.app.Dialog;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.fragment.app.FragmentManager;
import com.ali.user.open.core.util.ParamsConstants;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMMsgLocalExtensionUpdateInfo;
import com.alibaba.dingpaas.aim.AIMMsgSendStatus;
import com.alibaba.dingpaas.aim.AIMMsgService;
import com.alibaba.dingpaas.base.DPSError;
import com.alibaba.fastjson.JSON;
import com.amap.api.maps.model.MyLocationStyle;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.MediaExtraInfo;
import com.luck.picture.lib.utils.MediaUtils;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.R$string;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import com.tmall.campus.messager.chat.bean.MessageLoadResult;
import com.tmall.campus.p1494im.DingPaaS;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.ChatLimitBottomDialog;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.UriUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MessageSender.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bD\u0010=J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\nJ0\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J2\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J0\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\f2\u0006\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\"J!\u0010&\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020*2\u0006\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u001dH\u0002¢\u0006\u0004\b+\u0010,J;\u0010+\u001a\u00020*2\u0006\u0010(\u001a\u00020\u001b2\"\u0010/\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0-j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`.H\u0002¢\u0006\u0004\b+\u00100J\u0017\u00101\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b1\u00102J'\u00106\u001a\u0004\u0018\u00010\u001b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001b032\u0006\u00105\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u00107J'\u0010:\u001a\u00020*2\u0006\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020*H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020*H\u0002¢\u0006\u0004\b>\u0010=R\u001e\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010B¨\u0006E"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/MessageSender;", "", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "conv", "Lcom/luck/picture/lib/entity/LocalMedia;", "media", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lcom/tmall/campus/messager/chat/MessageSendResult;", "sendImage", "(Lcom/alibaba/dingpaas/aim/AIMConversation;Lcom/luck/picture/lib/entity/LocalMedia;Landroidx/fragment/app/FragmentManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendVideo", "", "audioPath", "", "duration", "sendAudio", "(Lcom/alibaba/dingpaas/aim/AIMConversation;Ljava/lang/String;JLandroidx/fragment/app/FragmentManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "text", "", "bizErrorToast", "sendTextMessage", "(Lcom/alibaba/dingpaas/aim/AIMConversation;Ljava/lang/String;Landroidx/fragment/app/FragmentManager;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "type", "sendCustomTextMessage", "(ILcom/alibaba/dingpaas/aim/AIMConversation;Ljava/lang/String;Landroidx/fragment/app/FragmentManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "message", "Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;", "resendMessage", "(Lcom/alibaba/dingpaas/aim/AIMMessage;Landroidx/fragment/app/FragmentManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", LiveConfigKey.ORIGIN, "getBizErrorCode", "(Ljava/lang/String;)Ljava/lang/String;", "getBizErrorReason", "Lcom/alibaba/dingpaas/base/DPSError;", "error", "createErrorMessage", "(Lcom/alibaba/dingpaas/base/DPSError;Z)Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;", "targetMessage", MyLocationStyle.ERROR_INFO, "", "updateLocalExtensions", "(Lcom/alibaba/dingpaas/aim/AIMMessage;Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "locationExtensions", "(Lcom/alibaba/dingpaas/aim/AIMMessage;Ljava/util/HashMap;)V", "createIllegalErrorInfo", "(Lcom/alibaba/dingpaas/base/DPSError;)Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;", "", "messageList", ParamsConstants.Key.PARAM_TRACE_ID, "findTargetMessage", "(Ljava/util/List;Ljava/lang/String;)Lcom/alibaba/dingpaas/aim/AIMMessage;", "errorCode", "bizReason", "onBizError", "(Ljava/lang/String;Ljava/lang/String;Z)V", "showChatLimitDialog", "()V", "showAuthExpiredDialog", "Ljava/lang/ref/WeakReference;", "Lcom/tmall/campus/ui/widget/dialog/ChatLimitBottomDialog;", "chatLimitDialog", "Ljava/lang/ref/WeakReference;", "fragmentManagerRef", "<init>", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMessageSender.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageSender.kt\ncom/tmall/campus/messager/chat/MessageSender\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n1#2:267\n*E\n"})
public final class MessageSender {

    @NotNull
    public static final MessageSender INSTANCE = new MessageSender();

    @Nullable
    public static WeakReference<ChatLimitBottomDialog> chatLimitDialog;

    @Nullable
    public static WeakReference<FragmentManager> fragmentManagerRef;

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.MessageSender$resendMessage$1 */
    /* JADX INFO: compiled from: MessageSender.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.MessageSender", m86453f = "MessageSender.kt", m86454i = {0, 0}, m86455l = {150}, m86456m = "resendMessage", m86457n = {"this", "message"}, m86458s = {"L$0", "L$1"})
    public static final class C225221 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C225221(Continuation<? super C225221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageSender.this.resendMessage(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.MessageSender$sendAudio$1 */
    /* JADX INFO: compiled from: MessageSender.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.MessageSender", m86453f = "MessageSender.kt", m86454i = {0, 0, 1, 1, 1, 1}, m86455l = {94, 98}, m86456m = "sendAudio", m86457n = {"this", "conv", "this", ParamsConstants.Key.PARAM_TRACE_ID, "message", "dpsError"}, m86458s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
    public static final class C225231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C225231(Continuation<? super C225231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageSender.this.sendAudio(null, null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.MessageSender$sendCustomTextMessage$1 */
    /* JADX INFO: compiled from: MessageSender.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.MessageSender", m86453f = "MessageSender.kt", m86454i = {0, 0, 1, 1, 1}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME}, m86456m = "sendCustomTextMessage", m86457n = {"this", "conv", "this", ParamsConstants.Key.PARAM_TRACE_ID, "dpsError"}, m86458s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class C225241 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C225241(Continuation<? super C225241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageSender.this.sendCustomTextMessage(0, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.MessageSender$sendImage$1 */
    /* JADX INFO: compiled from: MessageSender.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.MessageSender", m86453f = "MessageSender.kt", m86454i = {0, 0, 1, 1, 1, 1}, m86455l = {50, 54}, m86456m = "sendImage", m86457n = {"this", "conv", "this", ParamsConstants.Key.PARAM_TRACE_ID, "message", "dpsError"}, m86458s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
    public static final class C225251 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C225251(Continuation<? super C225251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageSender.this.sendImage(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.MessageSender$sendTextMessage$1 */
    /* JADX INFO: compiled from: MessageSender.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.MessageSender", m86453f = "MessageSender.kt", m86454i = {0, 0, 0, 1, 1, 1, 1}, m86455l = {113, 118}, m86456m = "sendTextMessage", m86457n = {"this", "conv", "bizErrorToast", "this", ParamsConstants.Key.PARAM_TRACE_ID, "dpsError", "bizErrorToast"}, m86458s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
    public static final class C225261 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C225261(Continuation<? super C225261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageSender.this.sendTextMessage(null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.MessageSender$sendVideo$1 */
    /* JADX INFO: compiled from: MessageSender.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.MessageSender", m86453f = "MessageSender.kt", m86454i = {0, 0, 1, 1, 1, 1}, m86455l = {75, 79}, m86456m = "sendVideo", m86457n = {"this", "conv", "this", ParamsConstants.Key.PARAM_TRACE_ID, "message", "dpsError"}, m86458s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
    public static final class C225271 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C225271(Continuation<? super C225271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageSender.this.sendVideo(null, null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0102 A[Catch: Exception -> 0x0115, TryCatch #0 {Exception -> 0x0115, blocks: (B:14:0x0041, B:38:0x00f6, B:40:0x0102, B:42:0x0108, B:19:0x0056, B:26:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b4, B:34:0x00ba, B:22:0x0063), top: B:46:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0108 A[Catch: Exception -> 0x0115, TRY_LEAVE, TryCatch #0 {Exception -> 0x0115, blocks: (B:14:0x0041, B:38:0x00f6, B:40:0x0102, B:42:0x0108, B:19:0x0056, B:26:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b4, B:34:0x00ba, B:22:0x0063), top: B:46:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendImage(@NotNull AIMConversation aIMConversation, @NotNull LocalMedia localMedia, @NotNull FragmentManager fragmentManager, @NotNull Continuation<? super MessageSendResult> continuation) {
        C225251 c225251;
        AIMConversation aIMConversation2;
        Object objSendImageMessage;
        MessageSender messageSender;
        String str;
        MessageSender messageSender2;
        DPSError dPSError;
        AIMMessage aIMMessage;
        AIMMessage aIMMessageFindTargetMessage;
        if (continuation instanceof C225251) {
            c225251 = (C225251) continuation;
            int i = c225251.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c225251.label = i - Integer.MIN_VALUE;
            } else {
                c225251 = new C225251(continuation);
            }
        }
        C225251 c2252512 = c225251;
        Object obj = c2252512.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2252512.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                fragmentManagerRef = new WeakReference<>(fragmentManager);
                int width = localMedia.getWidth();
                int height = localMedia.getHeight();
                String filePathByUri = UriUtils.getFilePathByUri(AppInfo.getAppContext(), Uri.parse(localMedia.getPath()));
                DingPaaS dingPaaS = DingPaaS.INSTANCE;
                Intrinsics.checkNotNull(filePathByUri);
                c2252512.L$0 = this;
                aIMConversation2 = aIMConversation;
                c2252512.L$1 = aIMConversation2;
                c2252512.label = 1;
                objSendImageMessage = dingPaaS.sendImageMessage(aIMConversation, filePathByUri, width, height, c2252512);
                if (objSendImageMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                messageSender = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    dPSError = (DPSError) c2252512.L$3;
                    aIMMessage = (AIMMessage) c2252512.L$2;
                    str = (String) c2252512.L$1;
                    messageSender2 = (MessageSender) c2252512.L$0;
                    ResultKt.throwOnFailure(obj);
                    aIMMessageFindTargetMessage = messageSender2.findTargetMessage(((MessageLoadResult) obj).getMessageList(), str);
                    if (aIMMessageFindTargetMessage != null) {
                        return new MessageSendResult(aIMMessage, null, 2, null);
                    }
                    ErrorMessageInfo errorMessageInfoCreateErrorMessage$default = createErrorMessage$default(messageSender2, dPSError, false, 2, null);
                    messageSender2.updateLocalExtensions(aIMMessageFindTargetMessage, errorMessageInfoCreateErrorMessage$default);
                    return new MessageSendResult(aIMMessageFindTargetMessage, errorMessageInfoCreateErrorMessage$default);
                }
                AIMConversation aIMConversation3 = (AIMConversation) c2252512.L$1;
                MessageSender messageSender3 = (MessageSender) c2252512.L$0;
                ResultKt.throwOnFailure(obj);
                messageSender = messageSender3;
                objSendImageMessage = obj;
                aIMConversation2 = aIMConversation3;
            }
            com.tmall.campus.p1494im.MessageSendResult messageSendResult = (com.tmall.campus.p1494im.MessageSendResult) objSendImageMessage;
            String localTraceId = messageSendResult.getLocalTraceId();
            if (localTraceId == null) {
                return new MessageSendResult(null, null, 3, null);
            }
            AIMMessage message = messageSendResult.getMessage();
            DPSError error = messageSendResult.getError();
            if (error == null) {
                return new MessageSendResult(message, null, 2, null);
            }
            MessageLoader messageLoader = MessageLoader.INSTANCE;
            String cid = aIMConversation2.cid;
            Intrinsics.checkNotNullExpressionValue(cid, "cid");
            c2252512.L$0 = messageSender;
            c2252512.L$1 = localTraceId;
            c2252512.L$2 = message;
            c2252512.L$3 = error;
            c2252512.label = 2;
            MessageSender messageSender4 = messageSender;
            Object objLoadMessages$default = MessageLoader.loadMessages$default(messageLoader, -1L, cid, 0, true, c2252512, 4, null);
            if (objLoadMessages$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = localTraceId;
            messageSender2 = messageSender4;
            dPSError = error;
            aIMMessage = message;
            obj = objLoadMessages$default;
            aIMMessageFindTargetMessage = messageSender2.findTargetMessage(((MessageLoadResult) obj).getMessageList(), str);
            if (aIMMessageFindTargetMessage != null) {
            }
        } catch (Exception unused) {
            ToastUtils.showToast$default(Resource.getString(R$string.invalid_image_tooltip), 0, 2, null);
            return new MessageSendResult(null, null, 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x010e A[Catch: Exception -> 0x0121, TryCatch #0 {Exception -> 0x0121, blocks: (B:14:0x0041, B:38:0x0102, B:40:0x010e, B:42:0x0114, B:19:0x0056, B:26:0x00a8, B:28:0x00b0, B:30:0x00b6, B:32:0x00c0, B:34:0x00c6, B:22:0x0063), top: B:46:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0114 A[Catch: Exception -> 0x0121, TRY_LEAVE, TryCatch #0 {Exception -> 0x0121, blocks: (B:14:0x0041, B:38:0x0102, B:40:0x010e, B:42:0x0114, B:19:0x0056, B:26:0x00a8, B:28:0x00b0, B:30:0x00b6, B:32:0x00c0, B:34:0x00c6, B:22:0x0063), top: B:46:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendVideo(@NotNull AIMConversation aIMConversation, @NotNull LocalMedia localMedia, @NotNull FragmentManager fragmentManager, @NotNull Continuation<? super MessageSendResult> continuation) {
        C225271 c225271;
        AIMConversation aIMConversation2;
        Object objSendVideoMessage;
        MessageSender messageSender;
        String str;
        MessageSender messageSender2;
        DPSError dPSError;
        AIMMessage aIMMessage;
        AIMMessage aIMMessageFindTargetMessage;
        if (continuation instanceof C225271) {
            c225271 = (C225271) continuation;
            int i = c225271.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c225271.label = i - Integer.MIN_VALUE;
            } else {
                c225271 = new C225271(continuation);
            }
        }
        C225271 c2252712 = c225271;
        Object obj = c2252712.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2252712.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                fragmentManagerRef = new WeakReference<>(fragmentManager);
                MediaExtraInfo videoSize = MediaUtils.getVideoSize(AppInfo.getAppContext(), localMedia.getPath());
                int width = videoSize.getWidth();
                int height = videoSize.getHeight();
                String filePathByUri = UriUtils.getFilePathByUri(AppInfo.getAppContext(), Uri.parse(localMedia.getPath()));
                DingPaaS dingPaaS = DingPaaS.INSTANCE;
                Intrinsics.checkNotNull(filePathByUri);
                c2252712.L$0 = this;
                aIMConversation2 = aIMConversation;
                c2252712.L$1 = aIMConversation2;
                c2252712.label = 1;
                objSendVideoMessage = dingPaaS.sendVideoMessage(aIMConversation, filePathByUri, width, height, c2252712);
                if (objSendVideoMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                messageSender = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    dPSError = (DPSError) c2252712.L$3;
                    aIMMessage = (AIMMessage) c2252712.L$2;
                    str = (String) c2252712.L$1;
                    messageSender2 = (MessageSender) c2252712.L$0;
                    ResultKt.throwOnFailure(obj);
                    aIMMessageFindTargetMessage = messageSender2.findTargetMessage(((MessageLoadResult) obj).getMessageList(), str);
                    if (aIMMessageFindTargetMessage != null) {
                        return new MessageSendResult(aIMMessage, null, 2, null);
                    }
                    ErrorMessageInfo errorMessageInfoCreateErrorMessage$default = createErrorMessage$default(messageSender2, dPSError, false, 2, null);
                    messageSender2.updateLocalExtensions(aIMMessageFindTargetMessage, errorMessageInfoCreateErrorMessage$default);
                    return new MessageSendResult(aIMMessageFindTargetMessage, errorMessageInfoCreateErrorMessage$default);
                }
                AIMConversation aIMConversation3 = (AIMConversation) c2252712.L$1;
                MessageSender messageSender3 = (MessageSender) c2252712.L$0;
                ResultKt.throwOnFailure(obj);
                messageSender = messageSender3;
                objSendVideoMessage = obj;
                aIMConversation2 = aIMConversation3;
            }
            com.tmall.campus.p1494im.MessageSendResult messageSendResult = (com.tmall.campus.p1494im.MessageSendResult) objSendVideoMessage;
            String localTraceId = messageSendResult.getLocalTraceId();
            if (localTraceId == null) {
                return new MessageSendResult(null, null, 3, null);
            }
            AIMMessage message = messageSendResult.getMessage();
            DPSError error = messageSendResult.getError();
            if (error == null) {
                return new MessageSendResult(message, null, 2, null);
            }
            MessageLoader messageLoader = MessageLoader.INSTANCE;
            String cid = aIMConversation2.cid;
            Intrinsics.checkNotNullExpressionValue(cid, "cid");
            c2252712.L$0 = messageSender;
            c2252712.L$1 = localTraceId;
            c2252712.L$2 = message;
            c2252712.L$3 = error;
            c2252712.label = 2;
            MessageSender messageSender4 = messageSender;
            Object objLoadMessages$default = MessageLoader.loadMessages$default(messageLoader, -1L, cid, 0, true, c2252712, 4, null);
            if (objLoadMessages$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = localTraceId;
            messageSender2 = messageSender4;
            dPSError = error;
            aIMMessage = message;
            obj = objLoadMessages$default;
            aIMMessageFindTargetMessage = messageSender2.findTargetMessage(((MessageLoadResult) obj).getMessageList(), str);
            if (aIMMessageFindTargetMessage != null) {
            }
        } catch (Exception unused) {
            ToastUtils.showToast$default(Resource.getString(R$string.invalid_video_tooltip), 0, 2, null);
            return new MessageSendResult(null, null, 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00eb A[Catch: Exception -> 0x00fe, TryCatch #0 {Exception -> 0x00fe, blocks: (B:14:0x0041, B:38:0x00df, B:40:0x00eb, B:42:0x00f1, B:19:0x0056, B:26:0x0085, B:28:0x008d, B:30:0x0093, B:32:0x009d, B:34:0x00a3, B:22:0x0063), top: B:46:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f1 A[Catch: Exception -> 0x00fe, TRY_LEAVE, TryCatch #0 {Exception -> 0x00fe, blocks: (B:14:0x0041, B:38:0x00df, B:40:0x00eb, B:42:0x00f1, B:19:0x0056, B:26:0x0085, B:28:0x008d, B:30:0x0093, B:32:0x009d, B:34:0x00a3, B:22:0x0063), top: B:46:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendAudio(@NotNull AIMConversation aIMConversation, @NotNull String str, long j, @NotNull FragmentManager fragmentManager, @NotNull Continuation<? super MessageSendResult> continuation) {
        C225231 c225231;
        AIMConversation aIMConversation2;
        Object objSendAudioMessage;
        MessageSender messageSender;
        String str2;
        MessageSender messageSender2;
        DPSError dPSError;
        AIMMessage aIMMessage;
        AIMMessage aIMMessageFindTargetMessage;
        if (continuation instanceof C225231) {
            c225231 = (C225231) continuation;
            int i = c225231.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c225231.label = i - Integer.MIN_VALUE;
            } else {
                c225231 = new C225231(continuation);
            }
        }
        C225231 c2252312 = c225231;
        Object obj = c2252312.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2252312.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                fragmentManagerRef = new WeakReference<>(fragmentManager);
                DingPaaS dingPaaS = DingPaaS.INSTANCE;
                c2252312.L$0 = this;
                aIMConversation2 = aIMConversation;
                c2252312.L$1 = aIMConversation2;
                c2252312.label = 1;
                objSendAudioMessage = dingPaaS.sendAudioMessage(aIMConversation, str, j, c2252312);
                if (objSendAudioMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                messageSender = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    dPSError = (DPSError) c2252312.L$3;
                    aIMMessage = (AIMMessage) c2252312.L$2;
                    str2 = (String) c2252312.L$1;
                    messageSender2 = (MessageSender) c2252312.L$0;
                    ResultKt.throwOnFailure(obj);
                    aIMMessageFindTargetMessage = messageSender2.findTargetMessage(((MessageLoadResult) obj).getMessageList(), str2);
                    if (aIMMessageFindTargetMessage != null) {
                        return new MessageSendResult(aIMMessage, null, 2, null);
                    }
                    ErrorMessageInfo errorMessageInfoCreateErrorMessage$default = createErrorMessage$default(messageSender2, dPSError, false, 2, null);
                    messageSender2.updateLocalExtensions(aIMMessageFindTargetMessage, errorMessageInfoCreateErrorMessage$default);
                    return new MessageSendResult(aIMMessageFindTargetMessage, errorMessageInfoCreateErrorMessage$default);
                }
                AIMConversation aIMConversation3 = (AIMConversation) c2252312.L$1;
                MessageSender messageSender3 = (MessageSender) c2252312.L$0;
                ResultKt.throwOnFailure(obj);
                messageSender = messageSender3;
                objSendAudioMessage = obj;
                aIMConversation2 = aIMConversation3;
            }
            com.tmall.campus.p1494im.MessageSendResult messageSendResult = (com.tmall.campus.p1494im.MessageSendResult) objSendAudioMessage;
            String localTraceId = messageSendResult.getLocalTraceId();
            if (localTraceId == null) {
                return new MessageSendResult(null, null, 3, null);
            }
            AIMMessage message = messageSendResult.getMessage();
            DPSError error = messageSendResult.getError();
            if (error == null) {
                return new MessageSendResult(message, null, 2, null);
            }
            MessageLoader messageLoader = MessageLoader.INSTANCE;
            String cid = aIMConversation2.cid;
            Intrinsics.checkNotNullExpressionValue(cid, "cid");
            c2252312.L$0 = messageSender;
            c2252312.L$1 = localTraceId;
            c2252312.L$2 = message;
            c2252312.L$3 = error;
            c2252312.label = 2;
            MessageSender messageSender4 = messageSender;
            Object objLoadMessages$default = MessageLoader.loadMessages$default(messageLoader, -1L, cid, 0, true, c2252312, 4, null);
            if (objLoadMessages$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = localTraceId;
            messageSender2 = messageSender4;
            dPSError = error;
            aIMMessage = message;
            obj = objLoadMessages$default;
            aIMMessageFindTargetMessage = messageSender2.findTargetMessage(((MessageLoadResult) obj).getMessageList(), str2);
            if (aIMMessageFindTargetMessage != null) {
            }
        } catch (Exception unused) {
            ToastUtils.showToast$default(Resource.getString(R$string.invalid_voice_tooltip), 0, 2, null);
            return new MessageSendResult(null, null, 3, null);
        }
    }

    public static /* synthetic */ Object sendTextMessage$default(MessageSender messageSender, AIMConversation aIMConversation, String str, FragmentManager fragmentManager, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return messageSender.sendTextMessage(aIMConversation, str, fragmentManager, z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9 A[Catch: all -> 0x00ec, TryCatch #0 {all -> 0x00ec, blocks: (B:14:0x0040, B:38:0x00cd, B:40:0x00d9, B:42:0x00df, B:19:0x0057, B:26:0x0089, B:28:0x0095, B:30:0x009b, B:32:0x00a1, B:34:0x00a7, B:22:0x0065), top: B:46:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00df A[Catch: all -> 0x00ec, TRY_LEAVE, TryCatch #0 {all -> 0x00ec, blocks: (B:14:0x0040, B:38:0x00cd, B:40:0x00d9, B:42:0x00df, B:19:0x0057, B:26:0x0089, B:28:0x0095, B:30:0x009b, B:32:0x00a1, B:34:0x00a7, B:22:0x0065), top: B:46:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendTextMessage(@NotNull AIMConversation aIMConversation, @NotNull String str, @NotNull FragmentManager fragmentManager, boolean z, @NotNull Continuation<? super MessageSendResult> continuation) {
        C225261 c225261;
        MessageSender messageSender;
        Object obj;
        boolean z2;
        MessageSender messageSender2;
        String str2;
        DPSError dPSError;
        boolean z3;
        AIMMessage aIMMessageFindTargetMessage;
        AIMConversation aIMConversation2 = aIMConversation;
        if (continuation instanceof C225261) {
            c225261 = (C225261) continuation;
            int i = c225261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c225261.label = i - Integer.MIN_VALUE;
            } else {
                c225261 = new C225261(continuation);
            }
        }
        C225261 c2252612 = c225261;
        Object obj2 = c2252612.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2252612.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                fragmentManagerRef = new WeakReference<>(fragmentManager);
                DingPaaS dingPaaS = DingPaaS.INSTANCE;
                c2252612.L$0 = this;
                c2252612.L$1 = aIMConversation2;
                c2252612.Z$0 = z;
                c2252612.label = 1;
                Object objSendMessage = dingPaaS.sendMessage(aIMConversation2, str, c2252612);
                if (objSendMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                messageSender = this;
                obj = objSendMessage;
                z2 = z;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z3 = c2252612.Z$0;
                    dPSError = (DPSError) c2252612.L$2;
                    str2 = (String) c2252612.L$1;
                    messageSender2 = (MessageSender) c2252612.L$0;
                    ResultKt.throwOnFailure(obj2);
                    aIMMessageFindTargetMessage = messageSender2.findTargetMessage(((MessageLoadResult) obj2).getMessageList(), str2);
                    if (aIMMessageFindTargetMessage != null) {
                        return new MessageSendResult(null, null, 3, null);
                    }
                    ErrorMessageInfo errorMessageInfoCreateErrorMessage = messageSender2.createErrorMessage(dPSError, z3);
                    messageSender2.updateLocalExtensions(aIMMessageFindTargetMessage, errorMessageInfoCreateErrorMessage);
                    return new MessageSendResult(aIMMessageFindTargetMessage, errorMessageInfoCreateErrorMessage);
                }
                boolean z4 = c2252612.Z$0;
                AIMConversation aIMConversation3 = (AIMConversation) c2252612.L$1;
                MessageSender messageSender3 = (MessageSender) c2252612.L$0;
                ResultKt.throwOnFailure(obj2);
                messageSender = messageSender3;
                z2 = z4;
                aIMConversation2 = aIMConversation3;
                obj = obj2;
            }
            com.tmall.campus.p1494im.MessageSendResult messageSendResult = (com.tmall.campus.p1494im.MessageSendResult) obj;
            AIMMessage message = messageSendResult.getMessage();
            String localTraceId = messageSendResult.getLocalTraceId();
            if (localTraceId == null) {
                return new MessageSendResult(null, null, 3, null);
            }
            DPSError error = messageSendResult.getError();
            if (error == null) {
                return new MessageSendResult(message, null, 2, null);
            }
            MessageLoader messageLoader = MessageLoader.INSTANCE;
            String cid = aIMConversation2.cid;
            Intrinsics.checkNotNullExpressionValue(cid, "cid");
            c2252612.L$0 = messageSender;
            c2252612.L$1 = localTraceId;
            c2252612.L$2 = error;
            c2252612.Z$0 = z2;
            c2252612.label = 2;
            Object objLoadMessages = messageLoader.loadMessages(-1L, cid, 5, true, c2252612);
            if (objLoadMessages == coroutine_suspended) {
                return coroutine_suspended;
            }
            messageSender2 = messageSender;
            str2 = localTraceId;
            dPSError = error;
            boolean z5 = z2;
            obj2 = objLoadMessages;
            z3 = z5;
            aIMMessageFindTargetMessage = messageSender2.findTargetMessage(((MessageLoadResult) obj2).getMessageList(), str2);
            if (aIMMessageFindTargetMessage != null) {
            }
        } catch (Throwable unused) {
            return new MessageSendResult(null, null, 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5 A[Catch: all -> 0x00d9, TryCatch #0 {all -> 0x00d9, blocks: (B:14:0x003e, B:38:0x00b9, B:40:0x00c5, B:42:0x00cb, B:19:0x0053, B:26:0x0078, B:28:0x0084, B:30:0x008a, B:32:0x0090, B:34:0x0096, B:22:0x005b), top: B:46:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb A[Catch: all -> 0x00d9, TRY_LEAVE, TryCatch #0 {all -> 0x00d9, blocks: (B:14:0x003e, B:38:0x00b9, B:40:0x00c5, B:42:0x00cb, B:19:0x0053, B:26:0x0078, B:28:0x0084, B:30:0x008a, B:32:0x0090, B:34:0x0096, B:22:0x005b), top: B:46:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendCustomTextMessage(int i, @NotNull AIMConversation aIMConversation, @NotNull String str, @NotNull FragmentManager fragmentManager, @NotNull Continuation<? super MessageSendResult> continuation) {
        C225241 c225241;
        MessageSender messageSender;
        MessageSender messageSender2;
        String str2;
        DPSError dPSError;
        AIMMessage aIMMessageFindTargetMessage;
        AIMConversation aIMConversation2 = aIMConversation;
        if (continuation instanceof C225241) {
            c225241 = (C225241) continuation;
            int i2 = c225241.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c225241.label = i2 - Integer.MIN_VALUE;
            } else {
                c225241 = new C225241(continuation);
            }
        }
        C225241 c2252412 = c225241;
        Object objSendCustomTextMessage = c2252412.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c2252412.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objSendCustomTextMessage);
                fragmentManagerRef = new WeakReference<>(fragmentManager);
                DingPaaS dingPaaS = DingPaaS.INSTANCE;
                c2252412.L$0 = this;
                c2252412.L$1 = aIMConversation2;
                c2252412.label = 1;
                objSendCustomTextMessage = dingPaaS.sendCustomTextMessage(i, aIMConversation2, str, c2252412);
                if (objSendCustomTextMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                messageSender = this;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    dPSError = (DPSError) c2252412.L$2;
                    str2 = (String) c2252412.L$1;
                    messageSender2 = (MessageSender) c2252412.L$0;
                    ResultKt.throwOnFailure(objSendCustomTextMessage);
                    aIMMessageFindTargetMessage = messageSender2.findTargetMessage(((MessageLoadResult) objSendCustomTextMessage).getMessageList(), str2);
                    if (aIMMessageFindTargetMessage != null) {
                        return new MessageSendResult(null, null, 3, null);
                    }
                    ErrorMessageInfo errorMessageInfoCreateErrorMessage$default = createErrorMessage$default(messageSender2, dPSError, false, 2, null);
                    messageSender2.updateLocalExtensions(aIMMessageFindTargetMessage, errorMessageInfoCreateErrorMessage$default);
                    return new MessageSendResult(aIMMessageFindTargetMessage, errorMessageInfoCreateErrorMessage$default);
                }
                aIMConversation2 = (AIMConversation) c2252412.L$1;
                MessageSender messageSender3 = (MessageSender) c2252412.L$0;
                ResultKt.throwOnFailure(objSendCustomTextMessage);
                messageSender = messageSender3;
            }
            com.tmall.campus.p1494im.MessageSendResult messageSendResult = (com.tmall.campus.p1494im.MessageSendResult) objSendCustomTextMessage;
            AIMMessage message = messageSendResult.getMessage();
            String localTraceId = messageSendResult.getLocalTraceId();
            if (localTraceId == null) {
                return new MessageSendResult(null, null, 3, null);
            }
            DPSError error = messageSendResult.getError();
            if (error == null) {
                return new MessageSendResult(message, null, 2, null);
            }
            MessageLoader messageLoader = MessageLoader.INSTANCE;
            String cid = aIMConversation2.cid;
            Intrinsics.checkNotNullExpressionValue(cid, "cid");
            c2252412.L$0 = messageSender;
            c2252412.L$1 = localTraceId;
            c2252412.L$2 = error;
            c2252412.label = 2;
            Object objLoadMessages = messageLoader.loadMessages(-1L, cid, 5, true, c2252412);
            if (objLoadMessages == coroutine_suspended) {
                return coroutine_suspended;
            }
            messageSender2 = messageSender;
            str2 = localTraceId;
            objSendCustomTextMessage = objLoadMessages;
            dPSError = error;
            aIMMessageFindTargetMessage = messageSender2.findTargetMessage(((MessageLoadResult) objSendCustomTextMessage).getMessageList(), str2);
            if (aIMMessageFindTargetMessage != null) {
            }
        } catch (Throwable unused) {
            return new MessageSendResult(null, null, 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object resendMessage(@NotNull AIMMessage aIMMessage, @NotNull FragmentManager fragmentManager, @NotNull Continuation<? super ErrorMessageInfo> continuation) {
        C225221 c225221;
        MessageSender messageSender;
        if (continuation instanceof C225221) {
            c225221 = (C225221) continuation;
            int i = c225221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c225221.label = i - Integer.MIN_VALUE;
            } else {
                c225221 = new C225221(continuation);
            }
        }
        Object objResendMessage = c225221.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c225221.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objResendMessage);
            fragmentManagerRef = new WeakReference<>(fragmentManager);
            DingPaaS dingPaaS = DingPaaS.INSTANCE;
            c225221.L$0 = this;
            c225221.L$1 = aIMMessage;
            c225221.label = 1;
            objResendMessage = dingPaaS.resendMessage(aIMMessage, c225221);
            if (objResendMessage == coroutine_suspended) {
                return coroutine_suspended;
            }
            messageSender = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aIMMessage = (AIMMessage) c225221.L$1;
            messageSender = (MessageSender) c225221.L$0;
            ResultKt.throwOnFailure(objResendMessage);
        }
        DPSError dPSError = (DPSError) objResendMessage;
        if (dPSError == null) {
            aIMMessage.status = AIMMsgSendStatus.SEND_STATUS_SENT_SUCCESS;
            HashMap<String, String> map = aIMMessage.localExtension;
            if (map.containsKey(ErrorMessageInfo.KEY)) {
                map.remove(ErrorMessageInfo.KEY);
                Intrinsics.checkNotNull(map);
                messageSender.updateLocalExtensions(aIMMessage, map);
            }
            return null;
        }
        ErrorMessageInfo errorMessageInfoCreateErrorMessage$default = createErrorMessage$default(messageSender, dPSError, false, 2, null);
        messageSender.updateLocalExtensions(aIMMessage, errorMessageInfoCreateErrorMessage$default);
        return errorMessageInfoCreateErrorMessage$default;
    }

    public final String getBizErrorCode(String origin) {
        return (String) StringsKt__StringsKt.split$default((CharSequence) origin, new String[]{"$"}, false, 0, 6, (Object) null).get(0);
    }

    public final String getBizErrorReason(String origin) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) origin, new String[]{"$"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 2) {
            return (String) listSplit$default.get(1);
        }
        return (String) listSplit$default.get(0);
    }

    public static /* synthetic */ ErrorMessageInfo createErrorMessage$default(MessageSender messageSender, DPSError dPSError, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return messageSender.createErrorMessage(dPSError, z);
    }

    public final ErrorMessageInfo createErrorMessage(DPSError error, boolean bizErrorToast) {
        int i = error.code;
        if (i != 100010) {
            if (i == 400350000) {
                return createIllegalErrorInfo(error);
            }
            String string = Resource.getString(R$string.message_send_failed);
            if (bizErrorToast) {
                ToastUtils.showToast$default(string, 0, 2, null);
            }
            return new ErrorMessageInfo(error.code, string, null, null, null, 28, null);
        }
        String str = error.reason;
        Intrinsics.checkNotNull(str);
        String bizErrorCode = getBizErrorCode(str);
        String bizErrorReason = getBizErrorReason(str);
        onBizError(bizErrorCode, bizErrorReason, bizErrorToast);
        return new ErrorMessageInfo(error.code, bizErrorReason, null, null, null, 28, null);
    }

    public final void updateLocalExtensions(AIMMessage targetMessage, ErrorMessageInfo errorInfo) {
        HashMap<String, String> map = targetMessage.localExtension;
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(ErrorMessageInfo.KEY, JSON.toJSONString(errorInfo));
        map.remove(ParamsConstants.Key.PARAM_TRACE_ID);
        updateLocalExtensions(targetMessage, map);
    }

    public final void updateLocalExtensions(AIMMessage targetMessage, HashMap<String, String> locationExtensions) {
        AIMMsgLocalExtensionUpdateInfo aIMMsgLocalExtensionUpdateInfo = new AIMMsgLocalExtensionUpdateInfo(targetMessage.cid, targetMessage.localid, locationExtensions);
        AIMMsgService messageService = DingPaaS.INSTANCE.getMessageService();
        if (messageService != null) {
            messageService.updateLocalExtension(CollectionsKt__CollectionsKt.arrayListOf(aIMMsgLocalExtensionUpdateInfo), null);
        }
    }

    public final ErrorMessageInfo createIllegalErrorInfo(DPSError error) {
        String string = Resource.getString(R$string.illegal_message_tips);
        String string2 = Resource.getString(R$string.illegal_message_key);
        String string3 = Resource.getString(R$string.illegal_message_key_color);
        return new ErrorMessageInfo(error.code, string, string2, ConfigUtils.readStringConfig("community_rule_url", ""), string3);
    }

    public final AIMMessage findTargetMessage(List<AIMMessage> messageList, String traceId) {
        Object next;
        Iterator<T> it = messageList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((AIMMessage) next).localExtension.get(ParamsConstants.Key.PARAM_TRACE_ID), traceId)) {
                break;
            }
        }
        return (AIMMessage) next;
    }

    public final void onBizError(String errorCode, String bizReason, boolean bizErrorToast) {
        if (Intrinsics.areEqual(errorCode, "FAIL_SERV_STUDENT_AUTH_NOT_PASS")) {
            showChatLimitDialog();
            return;
        }
        if (Intrinsics.areEqual(errorCode, "FAIL_SERV_CERTIFIED_INVALID")) {
            showAuthExpiredDialog();
        } else {
            if (!bizErrorToast || bizReason.length() <= 0) {
                return;
            }
            ToastUtils.showToast$default(bizReason, 0, 2, null);
        }
    }

    public final void showChatLimitDialog() {
        FragmentManager fragmentManager;
        ChatLimitBottomDialog chatLimitBottomDialog;
        Dialog dialog;
        WeakReference<FragmentManager> weakReference = fragmentManagerRef;
        if (weakReference == null || (fragmentManager = weakReference.get()) == null) {
            return;
        }
        WeakReference<ChatLimitBottomDialog> weakReference2 = chatLimitDialog;
        if (weakReference2 == null || (chatLimitBottomDialog = weakReference2.get()) == null || (dialog = chatLimitBottomDialog.getDialog()) == null || !dialog.isShowing()) {
            String string = Resource.getString(com.tmall.campus.p1499ui.R$string.chat_count_exhausted);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Resource.getString(com.tmall.campus.p1499ui.R$string.chat_limit_content));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.color_FF2842)), 25, 31, 18);
            final ChatLimitBottomDialog chatLimitBottomDialogNewInstance = ChatLimitBottomDialog.INSTANCE.newInstance(string, spannableStringBuilder, R$drawable.ic_chat_header, Resource.getString(com.tmall.campus.p1499ui.R$string.go_authentication));
            chatLimitBottomDialogNewInstance.setOnJumpClickListener(new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.MessageSender.showChatLimitDialog.1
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
                    Logger.viewClick$default(Logger.INSTANCE, "Page_zdz_homepage", BlockEnum.POST_NONE_CHAT_CHANCE_DIALOG.getBlock(), null, 4, null);
                    Activity top2 = ActivityStack.INSTANCE.getTop();
                    if (top2 != null) {
                        RouterExtensionsKt.openWebViewUrl(top2, LocalUrlConfig.INSTANCE.getSTUDENT_AUTHENTICATE_URL());
                    }
                    chatLimitBottomDialogNewInstance.dismiss();
                }
            });
            chatLimitBottomDialogNewInstance.show(fragmentManager, "AuthNoPass");
            chatLimitDialog = new WeakReference<>(chatLimitBottomDialogNewInstance);
        }
    }

    public final void showAuthExpiredDialog() {
        FragmentManager fragmentManager;
        ChatLimitBottomDialog chatLimitBottomDialog;
        Dialog dialog;
        WeakReference<FragmentManager> weakReference = fragmentManagerRef;
        if (weakReference == null || (fragmentManager = weakReference.get()) == null) {
            return;
        }
        WeakReference<ChatLimitBottomDialog> weakReference2 = chatLimitDialog;
        if (weakReference2 == null || (chatLimitBottomDialog = weakReference2.get()) == null || (dialog = chatLimitBottomDialog.getDialog()) == null || !dialog.isShowing()) {
            final ChatLimitBottomDialog chatLimitBottomDialogNewInstance = ChatLimitBottomDialog.INSTANCE.newInstance(Resource.getString(R$string.student_auth_expired), Resource.getString(R$string.student_auth_expired_tooltip), R$drawable.ic_auth_expired, Resource.getString(R$string.btn_customer_service));
            chatLimitBottomDialogNewInstance.setOnJumpClickListener(new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.MessageSender.showAuthExpiredDialog.1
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
                    Logger.viewClick$default(Logger.INSTANCE, "Page_zdz_homepage", BlockEnum.POST_AUTHENTICATION_EXPIRED.getBlock(), null, 4, null);
                    Activity top2 = ActivityStack.INSTANCE.getTop();
                    if (top2 != null) {
                        RouterExtensionsKt.openWebViewUrl(top2, LocalUrlConfig.getFeedbackUrl$default(LocalUrlConfig.INSTANCE, null, 1, null));
                    }
                    chatLimitBottomDialogNewInstance.dismiss();
                }
            });
            chatLimitBottomDialogNewInstance.show(fragmentManager, "AuthExpired");
            chatLimitDialog = new WeakReference<>(chatLimitBottomDialogNewInstance);
        }
    }
}
