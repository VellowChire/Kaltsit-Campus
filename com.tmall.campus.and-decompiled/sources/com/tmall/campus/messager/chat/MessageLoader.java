package com.tmall.campus.messager.chat;

import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMMsgListLocalMsgsListener;
import com.alibaba.dingpaas.aim.AIMMsgListPreviousMsgsListener;
import com.alibaba.dingpaas.aim.AIMMsgService;
import com.alibaba.dingpaas.base.DPSError;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.chat.bean.MessageLoadResult;
import com.tmall.campus.p1494im.DingPaaS;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MessageLoader.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J4\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/MessageLoader;", "", "", "cursor", "", InnoMain.INNO_KEY_CID, "", "pageSize", "", "justLocal", "Lcom/tmall/campus/messager/chat/bean/MessageLoadResult;", "loadMessages", "(JLjava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listPreviousMsgList", "(JLjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listPreviousLocalMsgList", "<init>", "()V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MessageLoader {

    @NotNull
    public static final MessageLoader INSTANCE = new MessageLoader();

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.MessageLoader$loadMessages$1 */
    /* JADX INFO: compiled from: MessageLoader.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.MessageLoader", m86453f = "MessageLoader.kt", m86454i = {0, 0, 0, 0, 0, 0, 1}, m86455l = {22, 33}, m86456m = "loadMessages", m86457n = {"this", InnoMain.INNO_KEY_CID, "msgList", "pageSize", "justLocal", "lastCursor", "msgList"}, m86458s = {"L$0", "L$1", "L$2", "I$0", "Z$0", "J$0", "L$0"})
    public static final class C225211 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C225211(Continuation<? super C225211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageLoader.this.loadMessages(0L, null, 0, false, this);
        }
    }

    public static /* synthetic */ Object loadMessages$default(MessageLoader messageLoader, long j, String str, int i, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 20;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            z = false;
        }
        return messageLoader.loadMessages(j, str, i3, z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadMessages(long j, @NotNull String str, int i, boolean z, @NotNull Continuation<? super MessageLoadResult> continuation) {
        C225211 c225211;
        int i2;
        long j2;
        boolean z2;
        ArrayList arrayList;
        String str2;
        MessageLoader messageLoader;
        Boolean boolBoxBoolean;
        String str3;
        long j3;
        ArrayList arrayList2;
        List<AIMMessage> messageList;
        if (continuation instanceof C225211) {
            c225211 = (C225211) continuation;
            int i3 = c225211.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c225211.label = i3 - Integer.MIN_VALUE;
            } else {
                c225211 = new C225211(continuation);
            }
        }
        C225211 c2252112 = c225211;
        Object objListPreviousLocalMsgList = c2252112.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c2252112.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objListPreviousLocalMsgList);
            ArrayList arrayList3 = new ArrayList();
            c2252112.L$0 = this;
            c2252112.L$1 = str;
            c2252112.L$2 = arrayList3;
            i2 = i;
            c2252112.I$0 = i2;
            c2252112.Z$0 = z;
            c2252112.J$0 = j;
            c2252112.label = 1;
            objListPreviousLocalMsgList = listPreviousLocalMsgList(j, str, i, c2252112);
            if (objListPreviousLocalMsgList == coroutine_suspended) {
                return coroutine_suspended;
            }
            j2 = j;
            z2 = z;
            arrayList = arrayList3;
            str2 = str;
            messageLoader = this;
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                arrayList2 = (ArrayList) c2252112.L$0;
                ResultKt.throwOnFailure(objListPreviousLocalMsgList);
                MessageLoadResult messageLoadResult = (MessageLoadResult) objListPreviousLocalMsgList;
                boolBoxBoolean = messageLoadResult == null ? Boxing.boxBoolean(messageLoadResult.getHasMore()) : null;
                messageList = messageLoadResult != null ? messageLoadResult.getMessageList() : null;
                if (messageList != null && (!messageList.isEmpty())) {
                    arrayList2.addAll(0, messageList);
                }
                arrayList = arrayList2;
                return new MessageLoadResult(arrayList, boolBoxBoolean != null ? boolBoxBoolean.booleanValue() : false);
            }
            j2 = c2252112.J$0;
            z2 = c2252112.Z$0;
            int i5 = c2252112.I$0;
            arrayList = (ArrayList) c2252112.L$2;
            str2 = (String) c2252112.L$1;
            messageLoader = (MessageLoader) c2252112.L$0;
            ResultKt.throwOnFailure(objListPreviousLocalMsgList);
            i2 = i5;
        }
        MessageLoadResult messageLoadResult2 = (MessageLoadResult) objListPreviousLocalMsgList;
        boolBoxBoolean = messageLoadResult2 != null ? Boxing.boxBoolean(messageLoadResult2.getHasMore()) : null;
        List<AIMMessage> messageList2 = messageLoadResult2 != null ? messageLoadResult2.getMessageList() : null;
        if (messageList2 == null || !(!messageList2.isEmpty())) {
            str3 = str2;
            j3 = j2;
        } else {
            arrayList.addAll(messageList2);
            AIMMessage aIMMessage = messageList2.get(0);
            str3 = str2;
            j3 = aIMMessage.createdAt;
            Logger.d$default(Logger.INSTANCE, "MessageLoader", "local last：" + aIMMessage.content.textContent.text + ", " + messageList2.size(), null, 4, null);
        }
        if (arrayList.size() < i2 && !z2) {
            int size = i2 - arrayList.size();
            c2252112.L$0 = arrayList;
            c2252112.L$1 = null;
            c2252112.L$2 = null;
            c2252112.label = 2;
            objListPreviousLocalMsgList = messageLoader.listPreviousMsgList(j3, str3, size, c2252112);
            if (objListPreviousLocalMsgList == coroutine_suspended) {
                return coroutine_suspended;
            }
            arrayList2 = arrayList;
            MessageLoadResult messageLoadResult3 = (MessageLoadResult) objListPreviousLocalMsgList;
            if (messageLoadResult3 == null) {
            }
            if (messageLoadResult3 != null) {
            }
            if (messageList != null) {
                arrayList2.addAll(0, messageList);
            }
            arrayList = arrayList2;
        }
        return new MessageLoadResult(arrayList, boolBoxBoolean != null ? boolBoxBoolean.booleanValue() : false);
    }

    public final Object listPreviousMsgList(final long j, String str, int i, Continuation<? super MessageLoadResult> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        AIMMsgService messageService = DingPaaS.INSTANCE.getMessageService();
        if (messageService != null) {
            messageService.listPreviousMsgs(str, j, i + 1, new AIMMsgListPreviousMsgsListener() { // from class: com.tmall.campus.messager.chat.MessageLoader$listPreviousMsgList$2$1
                @Override // com.alibaba.dingpaas.aim.AIMMsgListPreviousMsgsListener
                public void onSuccess(@Nullable ArrayList<AIMMessage> list, boolean hasMore) {
                    if (list != null && (!list.isEmpty()) && j != -1) {
                        CollectionsKt__MutableCollectionsKt.removeLastOrNull(list);
                    }
                    if (list == null) {
                        list = new ArrayList<>();
                    }
                    safeContinuation.resumeWith(Result.m87511constructorimpl(new MessageLoadResult(list, hasMore)));
                }

                @Override // com.alibaba.dingpaas.aim.AIMMsgListPreviousMsgsListener
                public void onFailure(@Nullable ArrayList<ArrayList<AIMMessage>> list, @Nullable DPSError p1) {
                    safeContinuation.resumeWith(Result.m87511constructorimpl(null));
                }
            });
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final Object listPreviousLocalMsgList(final long j, String str, int i, Continuation<? super MessageLoadResult> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        AIMMsgService messageService = DingPaaS.INSTANCE.getMessageService();
        if (messageService != null) {
            messageService.listPreviousLocalMsgs(str, j, i + 1, new AIMMsgListLocalMsgsListener() { // from class: com.tmall.campus.messager.chat.MessageLoader$listPreviousLocalMsgList$2$1
                @Override // com.alibaba.dingpaas.aim.AIMMsgListLocalMsgsListener
                public void onSuccess(@Nullable ArrayList<AIMMessage> list, boolean hasMore) {
                    if (list != null && (!list.isEmpty()) && j != -1) {
                        CollectionsKt__MutableCollectionsKt.removeLastOrNull(list);
                    }
                    if (list == null) {
                        list = new ArrayList<>();
                    }
                    safeContinuation.resumeWith(Result.m87511constructorimpl(new MessageLoadResult(list, hasMore)));
                }

                @Override // com.alibaba.dingpaas.aim.AIMMsgListLocalMsgsListener
                public void onFailure(@Nullable DPSError error) {
                    safeContinuation.resumeWith(Result.m87511constructorimpl(null));
                }
            });
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
