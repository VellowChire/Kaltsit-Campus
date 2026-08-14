package com.tmall.campus.messager.session;

import androidx.core.app.NotificationCompat;
import com.alibaba.dingpaas.aim.AIMConvGetConvListener;
import com.alibaba.dingpaas.aim.AIMConvService;
import com.alibaba.dingpaas.aim.AIMConvServiceCompleteListener;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.base.DPSError;
import com.alibaba.dingpaas.base.DPSUserId;
import com.alibaba.fastjson.JSON;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.tmall.campus.messager.MessagerTracker;
import com.tmall.campus.messager.system.SystemUserInfo;
import com.tmall.campus.p1494im.DingPaaS;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SessionUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/messager/session/SessionUtils;", "", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "conversation", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "getOtherInfo", "(Lcom/alibaba/dingpaas/aim/AIMConversation;)Lcom/tmall/campus/route/bean/ExtUserInfo;", "getShopInfo", "getSelfInfo", "Lcom/tmall/campus/messager/system/SystemUserInfo;", "getSystemInfo", "(Lcom/alibaba/dingpaas/aim/AIMConversation;)Lcom/tmall/campus/messager/system/SystemUserInfo;", "", "start", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "Ljava/util/ArrayList;", "loadSessionList", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", InnoMain.INNO_KEY_CID, "", "removeSession", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<init>", "()V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSessionUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionUtils.kt\ncom/tmall/campus/messager/session/SessionUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,98:1\n1#2:99\n314#3,11:100\n314#3,11:111\n*S KotlinDebug\n*F\n+ 1 SessionUtils.kt\ncom/tmall/campus/messager/session/SessionUtils\n*L\n58#1:100,11\n81#1:111,11\n*E\n"})
public final class SessionUtils {

    @NotNull
    public static final SessionUtils INSTANCE = new SessionUtils();

    @Nullable
    public final ExtUserInfo getOtherInfo(@NotNull AIMConversation conversation) {
        Object next;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        try {
            ArrayList<DPSUserId> userids = conversation.userids;
            Intrinsics.checkNotNullExpressionValue(userids, "userids");
            Iterator<T> it = userids.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (!Intrinsics.areEqual(((DPSUserId) next).uid, UserCenter.INSTANCE.getUIDSync())) {
                    break;
                }
            }
            DPSUserId dPSUserId = (DPSUserId) next;
            ExtUserInfo extUserInfo = (ExtUserInfo) JSON.parseObject(conversation.getExtension().get(dPSUserId != null ? dPSUserId.uid : null), ExtUserInfo.class);
            extUserInfo.setUid(dPSUserId != null ? dPSUserId.uid : null);
            return extUserInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final ExtUserInfo getShopInfo(@NotNull AIMConversation conversation) {
        Object next;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        try {
            ArrayList<DPSUserId> userids = conversation.userids;
            Intrinsics.checkNotNullExpressionValue(userids, "userids");
            Iterator<T> it = userids.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (!Intrinsics.areEqual(((DPSUserId) next).uid, UserCenter.INSTANCE.getUIDSync())) {
                    break;
                }
            }
            DPSUserId dPSUserId = (DPSUserId) next;
            ExtUserInfo extUserInfo = (ExtUserInfo) JSON.parseObject(conversation.getExtension().get("shop"), ExtUserInfo.class);
            extUserInfo.setUid(dPSUserId != null ? dPSUserId.uid : null);
            return extUserInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final ExtUserInfo getSelfInfo(@NotNull AIMConversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        try {
            String uIDSync = UserCenter.INSTANCE.getUIDSync();
            ExtUserInfo extUserInfo = (ExtUserInfo) JSON.parseObject(conversation.getExtension().get(uIDSync), ExtUserInfo.class);
            extUserInfo.setUid(uIDSync);
            return extUserInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final SystemUserInfo getSystemInfo(@NotNull AIMConversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        try {
            return (SystemUserInfo) JSON.parseObject(conversation.getExtension().get(NotificationCompat.CATEGORY_SYSTEM), SystemUserInfo.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final Object loadSessionList(int i, int i2, @NotNull Continuation<? super ArrayList<AIMConversation>> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null) {
            MessagerTracker.INSTANCE.trackMessage(false, "get conv service failed");
            cancellableContinuationImpl.resumeWith(Result.m87511constructorimpl(null));
        } else {
            sessionConvService.listLocalConversationsWithOffset(i, i2, new AIMConvGetConvListener() { // from class: com.tmall.campus.messager.session.SessionUtils$loadSessionList$2$2
                @Override // com.alibaba.dingpaas.aim.AIMConvGetConvListener
                public void onSuccess(@Nullable ArrayList<AIMConversation> list) {
                    List<AIMConversation> listSubList;
                    String str = "";
                    if (list != null && (listSubList = list.subList(0, Math.min(10, list.size()))) != null) {
                        Iterator<T> it = listSubList.iterator();
                        while (it.hasNext()) {
                            str = str + ((AIMConversation) it.next()).cid + ", ";
                        }
                    }
                    MessagerTracker messagerTracker = MessagerTracker.INSTANCE;
                    String[] strArr = new String[1];
                    StringBuilder sb = new StringBuilder();
                    sb.append("get conv list size : ");
                    sb.append(list != null ? Integer.valueOf(list.size()) : null);
                    sb.append(". List top ten is: ");
                    sb.append(str);
                    strArr[0] = sb.toString();
                    messagerTracker.trackMessage(false, strArr);
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, list, null, 2, null);
                }

                @Override // com.alibaba.dingpaas.aim.AIMConvGetConvListener
                public void onFailure(@Nullable DPSError error) {
                    MessagerTracker.INSTANCE.trackMessage(false, "get conv list failed: " + JSON.toJSONString(error));
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
                }
            });
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Nullable
    public final Object removeSession(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null) {
            MessagerTracker.INSTANCE.trackMessage(false, "get conv service failed");
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m87511constructorimpl(Boxing.boxBoolean(false)));
        } else {
            sessionConvService.removeLocalConversation(str, new AIMConvServiceCompleteListener() { // from class: com.tmall.campus.messager.session.SessionUtils$removeSession$2$2
                @Override // com.alibaba.dingpaas.aim.AIMConvServiceCompleteListener
                public void onSuccess() {
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.TRUE, null, 2, null);
                }

                @Override // com.alibaba.dingpaas.aim.AIMConvServiceCompleteListener
                public void onFailure(@Nullable DPSError error) {
                    MessagerTracker.INSTANCE.trackMessage(false, "hide failed: " + JSON.toJSONString(error));
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.FALSE, null, 2, null);
                }
            });
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
