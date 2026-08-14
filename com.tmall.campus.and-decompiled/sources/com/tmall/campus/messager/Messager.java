package com.tmall.campus.messager;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.dingpaas.aim.AIMConvCreateSingleConvListener;
import com.alibaba.dingpaas.aim.AIMConvGetConvListener;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.base.DPSEngineStartListener;
import com.alibaba.dingpaas.base.DPSError;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.didi.drouter.router.Result;
import com.didi.drouter.router.RouterCallback;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.messager.chat.MessageSendResult;
import com.tmall.campus.messager.chat.MessageSender;
import com.tmall.campus.messager.session.SessionUtils;
import com.tmall.campus.messager.session.bean.SessionExtensionsKt;
import com.tmall.campus.p1494im.DingPaaS;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import com.tmall.campus.utils.ToastUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: Messager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b5\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J.\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ,\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J0\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b \u0010!J4\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b#\u0010\u001aJ\u001a\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b%\u0010&J\u001a\u0010\f\u001a\u0004\u0018\u00010$2\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\f\u0010&J\u000f\u0010'\u001a\u00020\u0002H\u0002¢\u0006\u0004\b'\u0010\u0004J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020$0\u001e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b(\u0010!R\"\u0010)\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+\"\u0004\b,\u0010-R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00130.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\u00130.8\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102¨\u00066"}, m86443d2 = {"Lcom/tmall/campus/messager/Messager;", "", "", "init", "()V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "targetUserId", "Lcom/tmall/campus/ui/bean/PostInfo;", "postInfo", "", "createSession", "(Landroid/content/Context;Ljava/lang/String;Lcom/tmall/campus/ui/bean/PostInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "message", "createSessionAndSend", "(Ljava/lang/String;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "sendFlowerMessage", "(Ljava/lang/String;Landroidx/fragment/app/FragmentManager;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "customType", "customJsonStr", "sendShareMessage", "(ILjava/lang/String;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "from", "openMessager", "(Landroid/content/Context;Ljava/lang/String;)V", "", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "getRecentUsers", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "type", "createSessionAndSendCustomTextMessage", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "getLocalSession", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "safeReadEnableConfig", "getRecentUserConv", Constant.API_PARAMS_KEY_ENABLE, "Z", "()Z", "setEnable", "(Z)V", "Landroidx/lifecycle/MutableLiveData;", "unReadMessageCount", "Landroidx/lifecycle/MutableLiveData;", "getUnReadMessageCount", "()Landroidx/lifecycle/MutableLiveData;", "unReadCustomerServiceMessageCount", "getUnReadCustomerServiceMessageCount", "<init>", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMessager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Messager.kt\ncom/tmall/campus/messager/Messager\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,195:1\n314#2,11:196\n314#2,11:207\n314#2,11:218\n766#3:229\n857#3,2:230\n1549#3:232\n1620#3,3:233\n*S KotlinDebug\n*F\n+ 1 Messager.kt\ncom/tmall/campus/messager/Messager\n*L\n58#1:196,11\n131#1:207,11\n148#1:218,11\n186#1:229\n186#1:230,2\n191#1:232\n191#1:233,3\n*E\n"})
public final class Messager {
    public static volatile boolean isEnable;

    @NotNull
    public static final Messager INSTANCE = new Messager();

    @NotNull
    public static final MutableLiveData<Integer> unReadMessageCount = new MutableLiveData<>();

    @NotNull
    public static final MutableLiveData<Integer> unReadCustomerServiceMessageCount = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.tmall.campus.messager.Messager$createSessionAndSend$1 */
    /* JADX INFO: compiled from: Messager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.Messager", m86453f = "Messager.kt", m86454i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2}, m86455l = {75, 79, 79, 85}, m86456m = "createSessionAndSend", m86457n = {"this", "targetUserId", "fragmentManager", "message", "this", "targetUserId", "fragmentManager", "message", "fragmentManager", "message"}, m86458s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
    public static final class C224941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C224941(Continuation<? super C224941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Messager.this.createSessionAndSend(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.Messager$createSessionAndSendCustomTextMessage$1 */
    /* JADX INFO: compiled from: Messager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.Messager", m86453f = "Messager.kt", m86454i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, m86455l = {99, 103, 103, 109}, m86456m = "createSessionAndSendCustomTextMessage", m86457n = {"this", "targetUserId", "fragmentManager", "message", "type", "this", "targetUserId", "fragmentManager", "message", "type", "fragmentManager", "message", "type"}, m86458s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "I$0"})
    public static final class C224951 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C224951(Continuation<? super C224951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Messager.this.createSessionAndSendCustomTextMessage(0, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.Messager$getRecentUserConv$1 */
    /* JADX INFO: compiled from: Messager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.Messager", m86453f = "Messager.kt", m86454i = {0}, m86455l = {185}, m86456m = "getRecentUserConv", m86457n = {MUSMonitor.MODULE_MEASURE_KEY_COUNT}, m86458s = {"I$0"})
    public static final class C224961 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C224961(Continuation<? super C224961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Messager.this.getRecentUserConv(0, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.Messager$getRecentUsers$1 */
    /* JADX INFO: compiled from: Messager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.Messager", m86453f = "Messager.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED}, m86456m = "getRecentUsers", m86457n = {}, m86458s = {})
    public static final class C224971 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C224971(Continuation<? super C224971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Messager.this.getRecentUsers(0, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.Messager$sendFlowerMessage$1 */
    /* JADX INFO: compiled from: Messager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.Messager", m86453f = "Messager.kt", m86454i = {}, m86455l = {SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH}, m86456m = "sendFlowerMessage", m86457n = {}, m86458s = {})
    public static final class C224991 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C224991(Continuation<? super C224991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Messager.this.sendFlowerMessage(null, null, 0, this);
        }
    }

    public final boolean isEnable() {
        return isEnable;
    }

    @NotNull
    public final MutableLiveData<Integer> getUnReadMessageCount() {
        return unReadMessageCount;
    }

    @NotNull
    public final MutableLiveData<Integer> getUnReadCustomerServiceMessageCount() {
        return unReadCustomerServiceMessageCount;
    }

    public final void init() {
        safeReadEnableConfig();
        if (isEnable) {
            DingPaaS.INSTANCE.initEngine(new DPSEngineStartListener() { // from class: com.tmall.campus.messager.Messager.init.1
                @Override // com.alibaba.dingpaas.base.DPSEngineStartListener
                public void onFailure(@Nullable DPSError e) {
                }

                @Override // com.alibaba.dingpaas.base.DPSEngineStartListener
                public void onSuccess() {
                    LoginHandler loginHandler = LoginHandler.INSTANCE;
                    loginHandler.imLogin();
                    UserCenter.INSTANCE.registerGlobalActionHandler(loginHandler);
                }
            });
        }
    }

    @Nullable
    public final Object createSession(@Nullable Context context, @NotNull String str, @Nullable PostInfo postInfo, @NotNull Continuation<? super Boolean> continuation) {
        if (context == null) {
            return Boxing.boxBoolean(false);
        }
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ((Request) ((Request) ((Request) DRouter.build("/chat/details").putExtra("uid", str)).putExtra("needDecode", false)).putExtra("postInfo", postInfo)).start(context, new RouterCallback() { // from class: com.tmall.campus.messager.Messager$createSession$2$1
            @Override // com.didi.drouter.router.RouterCallback
            public final void onResult(@NotNull Result it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.valueOf(it.isActivityStarted()), null, 2, null);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createSessionAndSend(@NotNull String str, @NotNull FragmentManager fragmentManager, @Nullable String str2, @NotNull Continuation<? super Boolean> continuation) {
        C224941 c224941;
        Messager messager;
        String str3;
        String str4;
        AIMConversation aIMConversation;
        MessageSendResult messageSendResult;
        if (continuation instanceof C224941) {
            c224941 = (C224941) continuation;
            int i = c224941.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c224941.label = i - Integer.MIN_VALUE;
            } else {
                c224941 = new C224941(continuation);
            }
        }
        C224941 c2249412 = c224941;
        Object objImFullLogin = c2249412.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2249412.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objImFullLogin);
            if (!isEnable) {
                ToastUtils.showToast$default(Resource.getString(R$string.messager_disable_tooltip), 0, 2, null);
                return Boxing.boxBoolean(false);
            }
            LoginHandler loginHandler = LoginHandler.INSTANCE;
            if (loginHandler.isLogin()) {
                messager = this;
                c2249412.L$0 = messager;
                c2249412.L$1 = str;
                c2249412.L$2 = fragmentManager;
                c2249412.L$3 = str2;
                c2249412.label = 2;
                objImFullLogin = messager.getLocalSession(str, c2249412);
                if (objImFullLogin != coroutine_suspended) {
                    return coroutine_suspended;
                }
                String str5 = str2;
                str3 = str;
                str4 = str5;
                aIMConversation = (AIMConversation) objImFullLogin;
                if (aIMConversation == null) {
                }
                String str6 = str4;
                if (aIMConversation == null) {
                }
            } else {
                c2249412.L$0 = this;
                c2249412.L$1 = str;
                c2249412.L$2 = fragmentManager;
                c2249412.L$3 = str2;
                c2249412.label = 1;
                objImFullLogin = loginHandler.imFullLogin(c2249412);
                if (objImFullLogin == coroutine_suspended) {
                    return coroutine_suspended;
                }
                messager = this;
            }
        } else if (i2 == 1) {
            str2 = (String) c2249412.L$3;
            fragmentManager = (FragmentManager) c2249412.L$2;
            str = (String) c2249412.L$1;
            messager = (Messager) c2249412.L$0;
            ResultKt.throwOnFailure(objImFullLogin);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objImFullLogin);
                    messageSendResult = (MessageSendResult) objImFullLogin;
                    if (messageSendResult.getMessage() != null && messageSendResult.getErrorMessageInfo() == null) {
                        return Boxing.boxBoolean(true);
                    }
                    return Boxing.boxBoolean(false);
                }
                str4 = (String) c2249412.L$1;
                fragmentManager = (FragmentManager) c2249412.L$0;
                ResultKt.throwOnFailure(objImFullLogin);
                aIMConversation = (AIMConversation) objImFullLogin;
                String str62 = str4;
                if (aIMConversation == null) {
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                    return Boxing.boxBoolean(false);
                }
                if (str62 != null && str62.length() != 0) {
                    MessageSender messageSender = MessageSender.INSTANCE;
                    c2249412.L$0 = null;
                    c2249412.L$1 = null;
                    c2249412.L$2 = null;
                    c2249412.L$3 = null;
                    c2249412.label = 4;
                    objImFullLogin = messageSender.sendTextMessage(aIMConversation, str62, fragmentManager, true, c2249412);
                    if (objImFullLogin == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    messageSendResult = (MessageSendResult) objImFullLogin;
                    if (messageSendResult.getMessage() != null) {
                        return Boxing.boxBoolean(true);
                    }
                }
                return Boxing.boxBoolean(false);
            }
            str4 = (String) c2249412.L$3;
            fragmentManager = (FragmentManager) c2249412.L$2;
            str3 = (String) c2249412.L$1;
            messager = (Messager) c2249412.L$0;
            ResultKt.throwOnFailure(objImFullLogin);
            aIMConversation = (AIMConversation) objImFullLogin;
            if (aIMConversation == null) {
                c2249412.L$0 = fragmentManager;
                c2249412.L$1 = str4;
                c2249412.L$2 = null;
                c2249412.L$3 = null;
                c2249412.label = 3;
                objImFullLogin = messager.createSession(str3, c2249412);
                if (objImFullLogin == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aIMConversation = (AIMConversation) objImFullLogin;
            }
            String str622 = str4;
            if (aIMConversation == null) {
            }
        }
        if (!((Boolean) objImFullLogin).booleanValue()) {
            ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
            return Boxing.boxBoolean(false);
        }
        c2249412.L$0 = messager;
        c2249412.L$1 = str;
        c2249412.L$2 = fragmentManager;
        c2249412.L$3 = str2;
        c2249412.label = 2;
        objImFullLogin = messager.getLocalSession(str, c2249412);
        if (objImFullLogin != coroutine_suspended) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createSessionAndSendCustomTextMessage(int i, String str, FragmentManager fragmentManager, String str2, Continuation<? super Boolean> continuation) {
        C224951 c224951;
        Messager messager;
        String str3;
        String str4;
        AIMConversation aIMConversation;
        AIMConversation aIMConversation2;
        MessageSendResult messageSendResult;
        if (continuation instanceof C224951) {
            c224951 = (C224951) continuation;
            int i2 = c224951.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c224951.label = i2 - Integer.MIN_VALUE;
            } else {
                c224951 = new C224951(continuation);
            }
        }
        C224951 c2249512 = c224951;
        Object objImFullLogin = c2249512.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c2249512.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objImFullLogin);
            if (!isEnable) {
                ToastUtils.showToast$default(Resource.getString(R$string.messager_disable_tooltip), 0, 2, null);
                return Boxing.boxBoolean(false);
            }
            LoginHandler loginHandler = LoginHandler.INSTANCE;
            if (loginHandler.isLogin()) {
                messager = this;
                c2249512.L$0 = messager;
                c2249512.L$1 = str;
                c2249512.L$2 = fragmentManager;
                c2249512.L$3 = str2;
                c2249512.I$0 = i;
                c2249512.label = 2;
                objImFullLogin = messager.getLocalSession(str, c2249512);
                if (objImFullLogin != coroutine_suspended) {
                    return coroutine_suspended;
                }
                String str5 = str2;
                str3 = str;
                str4 = str5;
                aIMConversation = (AIMConversation) objImFullLogin;
                if (aIMConversation == null) {
                }
                aIMConversation2 = aIMConversation;
                if (aIMConversation2 == null) {
                }
            } else {
                c2249512.L$0 = this;
                c2249512.L$1 = str;
                c2249512.L$2 = fragmentManager;
                c2249512.L$3 = str2;
                c2249512.I$0 = i;
                c2249512.label = 1;
                objImFullLogin = loginHandler.imFullLogin(c2249512);
                if (objImFullLogin == coroutine_suspended) {
                    return coroutine_suspended;
                }
                messager = this;
            }
        } else if (i3 == 1) {
            i = c2249512.I$0;
            str2 = (String) c2249512.L$3;
            fragmentManager = (FragmentManager) c2249512.L$2;
            str = (String) c2249512.L$1;
            messager = (Messager) c2249512.L$0;
            ResultKt.throwOnFailure(objImFullLogin);
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objImFullLogin);
                    messageSendResult = (MessageSendResult) objImFullLogin;
                    if (messageSendResult.getMessage() != null && messageSendResult.getErrorMessageInfo() == null) {
                        return Boxing.boxBoolean(true);
                    }
                    return Boxing.boxBoolean(false);
                }
                i = c2249512.I$0;
                str4 = (String) c2249512.L$1;
                fragmentManager = (FragmentManager) c2249512.L$0;
                ResultKt.throwOnFailure(objImFullLogin);
                aIMConversation = (AIMConversation) objImFullLogin;
                aIMConversation2 = aIMConversation;
                if (aIMConversation2 == null) {
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                    return Boxing.boxBoolean(false);
                }
                if (str4 != null && str4.length() != 0) {
                    MessageSender messageSender = MessageSender.INSTANCE;
                    c2249512.L$0 = null;
                    c2249512.L$1 = null;
                    c2249512.L$2 = null;
                    c2249512.L$3 = null;
                    c2249512.label = 4;
                    objImFullLogin = messageSender.sendCustomTextMessage(i, aIMConversation2, str4, fragmentManager, c2249512);
                    if (objImFullLogin == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    messageSendResult = (MessageSendResult) objImFullLogin;
                    if (messageSendResult.getMessage() != null) {
                        return Boxing.boxBoolean(true);
                    }
                }
                return Boxing.boxBoolean(false);
            }
            i = c2249512.I$0;
            str4 = (String) c2249512.L$3;
            fragmentManager = (FragmentManager) c2249512.L$2;
            str3 = (String) c2249512.L$1;
            messager = (Messager) c2249512.L$0;
            ResultKt.throwOnFailure(objImFullLogin);
            aIMConversation = (AIMConversation) objImFullLogin;
            if (aIMConversation == null) {
                c2249512.L$0 = fragmentManager;
                c2249512.L$1 = str4;
                c2249512.L$2 = null;
                c2249512.L$3 = null;
                c2249512.I$0 = i;
                c2249512.label = 3;
                objImFullLogin = messager.createSession(str3, c2249512);
                if (objImFullLogin == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aIMConversation = (AIMConversation) objImFullLogin;
            }
            aIMConversation2 = aIMConversation;
            if (aIMConversation2 == null) {
            }
        }
        if (!((Boolean) objImFullLogin).booleanValue()) {
            ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
            return Boxing.boxBoolean(false);
        }
        c2249512.L$0 = messager;
        c2249512.L$1 = str;
        c2249512.L$2 = fragmentManager;
        c2249512.L$3 = str2;
        c2249512.I$0 = i;
        c2249512.label = 2;
        objImFullLogin = messager.getLocalSession(str, c2249512);
        if (objImFullLogin != coroutine_suspended) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendFlowerMessage(@NotNull String str, @NotNull FragmentManager fragmentManager, int i, @NotNull Continuation<? super Boolean> continuation) {
        C224991 c224991;
        if (continuation instanceof C224991) {
            c224991 = (C224991) continuation;
            int i2 = c224991.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c224991.label = i2 - Integer.MIN_VALUE;
            } else {
                c224991 = new C224991(continuation);
            }
        }
        C224991 c2249912 = c224991;
        Object objCreateSessionAndSendCustomTextMessage = c2249912.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c2249912.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objCreateSessionAndSendCustomTextMessage);
                String string = new JSONObject((Map<?, ?>) MapsKt__MapsKt.mapOf(TuplesKt.m86450to(MUSMonitor.MODULE_MEASURE_KEY_COUNT, Boxing.boxInt(i)), TuplesKt.m86450to("senderNickname", UserCenter.INSTANCE.getNickName()))).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                c2249912.label = 1;
                objCreateSessionAndSendCustomTextMessage = createSessionAndSendCustomTextMessage(401, str, fragmentManager, string, c2249912);
                if (objCreateSessionAndSendCustomTextMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCreateSessionAndSendCustomTextMessage);
            }
            return objCreateSessionAndSendCustomTextMessage;
        } catch (Exception unused) {
            return Boxing.boxBoolean(false);
        }
    }

    @Nullable
    public final Object sendShareMessage(int i, @NotNull String str, @NotNull FragmentManager fragmentManager, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation) {
        return createSessionAndSendCustomTextMessage(i, str, fragmentManager, str2, continuation);
    }

    public final void openMessager(@NotNull Context context, @NotNull String from) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        if (!isEnable) {
            ToastUtils.showToast$default(Resource.getString(R$string.messager_disable_tooltip), 0, 2, null);
        } else {
            ((Request) ((Request) DRouter.build("/chat/list").putExtra("loginRequired", true)).putExtra("from", from)).start(context);
        }
    }

    public final void safeReadEnableConfig() {
        try {
            isEnable = ConfigUtils.readBoolConfig("messager_switch_enable", false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getRecentUserConv(int i, Continuation<? super List<AIMConversation>> continuation) {
        C224961 c224961;
        if (continuation instanceof C224961) {
            c224961 = (C224961) continuation;
            int i2 = c224961.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c224961.label = i2 - Integer.MIN_VALUE;
            } else {
                c224961 = new C224961(continuation);
            }
        }
        Object objLoadSessionList = c224961.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c224961.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objLoadSessionList);
            SessionUtils sessionUtils = SessionUtils.INSTANCE;
            c224961.I$0 = i;
            c224961.label = 1;
            objLoadSessionList = sessionUtils.loadSessionList(0, 2000, c224961);
            if (objLoadSessionList == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c224961.I$0;
            ResultKt.throwOnFailure(objLoadSessionList);
        }
        ArrayList arrayList = (ArrayList) objLoadSessionList;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (SessionExtensionsKt.isUser((AIMConversation) obj)) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.take(arrayList2, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getRecentUsers(int i, @NotNull Continuation<? super List<ExtUserInfo>> continuation) {
        C224971 c224971;
        if (continuation instanceof C224971) {
            c224971 = (C224971) continuation;
            int i2 = c224971.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c224971.label = i2 - Integer.MIN_VALUE;
            } else {
                c224971 = new C224971(continuation);
            }
        }
        Object recentUserConv = c224971.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c224971.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(recentUserConv);
            c224971.label = 1;
            recentUserConv = getRecentUserConv(i, c224971);
            if (recentUserConv == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(recentUserConv);
        }
        Iterable iterable = (Iterable) recentUserConv;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ExtUserInfo otherInfo = SessionUtils.INSTANCE.getOtherInfo((AIMConversation) it.next());
            if (otherInfo == null) {
                otherInfo = new ExtUserInfo(null, null, null, null, null, null, null, null, null, null, null);
            }
            arrayList.add(otherInfo);
        }
        return arrayList;
    }

    public final Object createSession(String str, Continuation<? super AIMConversation> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        DingPaaS.INSTANCE.createSingleSession(str, null, new HashMap<>(), new AIMConvCreateSingleConvListener() { // from class: com.tmall.campus.messager.Messager$createSession$4$1
            @Override // com.alibaba.dingpaas.aim.AIMConvCreateSingleConvListener
            public void onSuccess(@Nullable AIMConversation conversation) {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, conversation, null, 2, null);
            }

            @Override // com.alibaba.dingpaas.aim.AIMConvCreateSingleConvListener
            public void onFailure(@Nullable DPSError error) {
                String str2 = error != null ? error.reason : null;
                if (str2 != null) {
                    if (str2.length() <= 0) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        ToastUtils.showToast$default(str2, 0, 2, null);
                    }
                }
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object getLocalSession(String str, Continuation<? super AIMConversation> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        DingPaaS.INSTANCE.getSingleSession(str, new AIMConvGetConvListener() { // from class: com.tmall.campus.messager.Messager$getLocalSession$2$1
            @Override // com.alibaba.dingpaas.aim.AIMConvGetConvListener
            public void onSuccess(@Nullable ArrayList<AIMConversation> list) {
                if (list == null || list.isEmpty()) {
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
                } else {
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, list.get(0), null, 2, null);
                }
            }

            @Override // com.alibaba.dingpaas.aim.AIMConvGetConvListener
            public void onFailure(@Nullable DPSError error) {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
