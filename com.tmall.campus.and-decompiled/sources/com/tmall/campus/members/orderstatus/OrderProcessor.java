package com.tmall.campus.members.orderstatus;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.asm.Opcodes;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.mxchip.nordicscanner.ScanResult;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.members.LoadingEndEvent;
import com.tmall.campus.members.LoadingStartEvent;
import com.tmall.campus.members.MemberApiService;
import com.tmall.campus.members.R$string;
import com.tmall.campus.members.code.MemberCodeProvider;
import com.tmall.campus.members.orderstatus.PasswordDialog;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.push.protocol.MessageDispatcher;
import com.tmall.campus.push.protocol.MessageSubscriber;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import mtopsdk.framework.domain.FilterResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OrderProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\\\u0010\tJ\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\tJ\u0018\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u001a\u0010\u0015J\"\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ,\u0010!\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\b!\u0010\"J \u0010%\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0082@¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\rJ\u0017\u0010+\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010\rJ\u0017\u0010.\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\"\u00102\u001a\u0004\u0018\u0001012\u0006\u00100\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nH\u0082@¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u00106J\u001b\u00107\u001a\u0004\u0018\u00010#2\b\u0010 \u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b7\u00108J\u0018\u00109\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b9\u0010\u0015J\u0017\u0010;\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\b=\u0010<J\u0017\u0010>\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\b>\u0010<J\u0017\u0010?\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\b?\u0010<J\u0017\u0010@\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\b@\u0010\rJ\u0017\u0010A\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\bA\u0010<J\u0017\u0010B\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\bB\u0010<R\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\n0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\n0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010HR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\n0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR+\u0010W\u001a\u00020O2\u0006\u0010P\u001a\u00020O8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR+\u0010[\u001a\u00020O2\u0006\u0010P\u001a\u00020O8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bX\u0010R\u001a\u0004\bY\u0010T\"\u0004\bZ\u0010V¨\u0006]"}, m86443d2 = {"Lcom/tmall/campus/members/orderstatus/OrderProcessor;", "Lcom/tmall/campus/push/protocol/MessageSubscriber;", "Lcom/tmall/campus/configcenter/IConfigListener;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "startPoll", "(Lkotlinx/coroutines/CoroutineScope;)V", "pausePoll", "()V", "", "data", "onMessageReceived", "(Ljava/lang/String;)V", WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "prepareEnv", "memberCode", "continuePoll", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshIfNeed", "Lkotlinx/coroutines/Job;", "forceRefresh", "()Lkotlinx/coroutines/Job;", "checkOldCodeStatus", "", "onlyProcessResult", "oncePoll", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "command", "orderId", "processOrderById", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/members/orderstatus/OrderInfo;", "orderInfo", "onPayConfirm", "(Ljava/lang/String;Lcom/tmall/campus/members/orderstatus/OrderInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/appcompat/app/AppCompatActivity;", "getTopValidActivity", "()Landroidx/appcompat/app/AppCompatActivity;", "showOrderInvalidDialog", "showPwdLockDialog", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "openPwdSettings", "(Landroid/content/Context;)V", MUSConstants.PASSWORD, "Lcom/tmall/campus/members/orderstatus/RecheckStateInfo;", "continuePay", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/members/orderstatus/MemberCodePollInfo;", "pollMemberCode", "(Ljava/lang/String;)Lcom/tmall/campus/members/orderstatus/MemberCodePollInfo;", "getOrderInfo", "(Ljava/lang/String;)Lcom/tmall/campus/members/orderstatus/OrderInfo;", "processMessage", "code", "isOrderProcessing", "(Ljava/lang/String;)Z", "isOrderDone", "markOrderPayDone", "markOrderProcessing", "markOrderProcessingDone", "isCodePolling", "markCodePolling", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isEnvPrepared", "Ljava/util/concurrent/atomic/AtomicBoolean;", "", "codePollingSet", "Ljava/util/Set;", "orderProcessingSet", "orderPayCompleteSet", "pollJob", "Lkotlinx/coroutines/Job;", "isPause", "Z", "", "<set-?>", "pollTime$delegate", "Lkotlin/properties/ReadWriteProperty;", "getPollTime", "()J", "setPollTime", "(J)V", "pollTime", "expirePollTime$delegate", "getExpirePollTime", "setExpirePollTime", "expirePollTime", "<init>", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOrderProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderProcessor.kt\ncom/tmall/campus/members/orderstatus/OrderProcessor\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,394:1\n314#2,11:395\n*S KotlinDebug\n*F\n+ 1 OrderProcessor.kt\ncom/tmall/campus/members/orderstatus/OrderProcessor\n*L\n199#1:395,11\n*E\n"})
public final class OrderProcessor implements MessageSubscriber, IConfigListener {

    @NotNull
    public static final Set<String> codePollingSet;

    /* JADX INFO: renamed from: expirePollTime$delegate, reason: from kotlin metadata */
    @NotNull
    public static final ReadWriteProperty expirePollTime;
    public static volatile boolean isPause;

    @NotNull
    public static final Set<String> orderPayCompleteSet;

    @NotNull
    public static final Set<String> orderProcessingSet;

    @Nullable
    public static Job pollJob;

    /* JADX INFO: renamed from: pollTime$delegate, reason: from kotlin metadata */
    @NotNull
    public static final ReadWriteProperty pollTime;
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(OrderProcessor.class, "pollTime", "getPollTime()J", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(OrderProcessor.class, "expirePollTime", "getExpirePollTime()J", 0))};

    @NotNull
    public static final OrderProcessor INSTANCE = new OrderProcessor();

    @NotNull
    public static final AtomicBoolean isEnvPrepared = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.tmall.campus.members.orderstatus.OrderProcessor$checkOldCodeStatus$1 */
    /* JADX INFO: compiled from: OrderProcessor.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.orderstatus.OrderProcessor", m86453f = "OrderProcessor.kt", m86454i = {0, 0}, m86455l = {Opcodes.IAND, ScanResult.TX_POWER_NOT_PRESENT}, m86456m = "checkOldCodeStatus", m86457n = {"this", "memberCode"}, m86458s = {"L$0", "L$1"})
    public static final class C224151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C224151(Continuation<? super C224151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrderProcessor.this.checkOldCodeStatus(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.orderstatus.OrderProcessor$continuePoll$1 */
    /* JADX INFO: compiled from: OrderProcessor.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.orderstatus.OrderProcessor", m86453f = "OrderProcessor.kt", m86454i = {0}, m86455l = {106, 107}, m86456m = "continuePoll", m86457n = {"memberCode"}, m86458s = {"L$0"})
    public static final class C224171 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C224171(Continuation<? super C224171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrderProcessor.this.continuePoll(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.orderstatus.OrderProcessor$oncePoll$1 */
    /* JADX INFO: compiled from: OrderProcessor.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.orderstatus.OrderProcessor", m86453f = "OrderProcessor.kt", m86454i = {0, 0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK, Opcodes.FCMPL, MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF}, m86456m = "oncePoll", m86457n = {"this", "memberCode", "onlyProcessResult"}, m86458s = {"L$0", "L$1", "Z$0"})
    public static final class C224211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C224211(Continuation<? super C224211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrderProcessor.this.oncePoll(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.orderstatus.OrderProcessor$processMessage$1 */
    /* JADX INFO: compiled from: OrderProcessor.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.orderstatus.OrderProcessor", m86453f = "OrderProcessor.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_COST_TIME}, m86456m = "processMessage", m86457n = {}, m86458s = {})
    public static final class C224221 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C224221(Continuation<? super C224221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrderProcessor.this.processMessage(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.orderstatus.OrderProcessor$processOrderById$1 */
    /* JADX INFO: compiled from: OrderProcessor.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.orderstatus.OrderProcessor", m86453f = "OrderProcessor.kt", m86454i = {0, 0, 1, 1, 2, 2, 3, 3}, m86455l = {170, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_SWITCH_COUNT, 184, 187}, m86456m = "processOrderById", m86457n = {"this", "orderId", "this", "orderId", "this", "orderId", "this", "orderId"}, m86458s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    public static final class C224231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C224231(Continuation<? super C224231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrderProcessor.this.processOrderById(null, null, null, this);
        }
    }

    static {
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        codePollingSet = setSynchronizedSet;
        Set<String> setSynchronizedSet2 = Collections.synchronizedSet(new HashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet2, "synchronizedSet(...)");
        orderProcessingSet = setSynchronizedSet2;
        Set<String> setSynchronizedSet3 = Collections.synchronizedSet(new HashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet3, "synchronizedSet(...)");
        orderPayCompleteSet = setSynchronizedSet3;
        isPause = true;
        Delegates delegates = Delegates.INSTANCE;
        pollTime = delegates.notNull();
        expirePollTime = delegates.notNull();
    }

    public final long getPollTime() {
        return ((Number) pollTime.getValue(this, $$delegatedProperties[0])).longValue();
    }

    public final void setPollTime(long j) {
        pollTime.setValue(this, $$delegatedProperties[0], Long.valueOf(j));
    }

    public final long getExpirePollTime() {
        return ((Number) expirePollTime.getValue(this, $$delegatedProperties[1])).longValue();
    }

    public final void setExpirePollTime(long j) {
        expirePollTime.setValue(this, $$delegatedProperties[1], Long.valueOf(j));
    }

    public final void prepareEnv() {
        if (isEnvPrepared.compareAndSet(false, true)) {
            setPollTime(ConfigUtils.readLongConfig("code_normal_poll_time", 10000L));
            setExpirePollTime(ConfigUtils.readLongConfig("code_expire_poll_time", 10000L));
            Configuration configuration = Configuration.INSTANCE;
            configuration.observe("code_normal_poll_time", this);
            configuration.observe("code_expire_poll_time", this);
            MessageDispatcher.INSTANCE.subscribe("pay", this);
        }
    }

    public final void startPoll(@NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        String current = MemberCodeProvider.INSTANCE.getCurrent();
        if (current == null || current.length() == 0) {
            Logger.d$default(Logger.INSTANCE, "OrderProcessor", "startPoll: code is null or empty", null, 4, null);
            return;
        }
        if (isCodePolling(current)) {
            Logger.d$default(Logger.INSTANCE, "OrderProcessor", "startPoll: " + current + " is polling", null, 4, null);
            return;
        }
        isPause = false;
        markCodePolling(current);
        pollJob = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C224251(current, null), 3, null);
        Logger.d$default(Logger.INSTANCE, "OrderProcessor", current + " start poll", null, 4, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.orderstatus.OrderProcessor$startPoll$1 */
    /* JADX INFO: compiled from: OrderProcessor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.orderstatus.OrderProcessor$startPoll$1", m86453f = "OrderProcessor.kt", m86454i = {}, m86455l = {91}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $memberCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224251(String str, Continuation<? super C224251> continuation) {
            super(2, continuation);
            this.$memberCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224251(this.$memberCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrderProcessor orderProcessor = OrderProcessor.INSTANCE;
                orderProcessor.prepareEnv();
                String str = this.$memberCode;
                this.label = 1;
                if (orderProcessor.continuePoll(str, this) == coroutine_suspended) {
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

    public final void pausePoll() {
        if (isPause) {
            return;
        }
        isPause = true;
        Job job = pollJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        codePollingSet.clear();
        Logger.d$default(Logger.INSTANCE, "OrderProcessor", "pause poll", null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object continuePoll(String str, Continuation<? super Unit> continuation) {
        C224171 c224171;
        if (continuation instanceof C224171) {
            c224171 = (C224171) continuation;
            int i = c224171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c224171.label = i - Integer.MIN_VALUE;
            } else {
                c224171 = new C224171(continuation);
            }
        }
        Object obj = c224171.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c224171.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long pollTime2 = getPollTime();
            c224171.L$0 = str;
            c224171.label = 1;
            if (DelayKt.delay(pollTime2, c224171) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            str = (String) c224171.L$0;
            ResultKt.throwOnFailure(obj);
        }
        CoroutineDispatcher io2 = Dispatchers.getIO();
        C224182 c224182 = new C224182(str, null);
        c224171.L$0 = null;
        c224171.label = 2;
        if (BuildersKt.withContext(io2, c224182, c224171) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.orderstatus.OrderProcessor$continuePoll$2 */
    /* JADX INFO: compiled from: OrderProcessor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.orderstatus.OrderProcessor$continuePoll$2", m86453f = "OrderProcessor.kt", m86454i = {}, m86455l = {107}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224182 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $memberCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224182(String str, Continuation<? super C224182> continuation) {
            super(2, continuation);
            this.$memberCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224182(this.$memberCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224182) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrderProcessor orderProcessor = OrderProcessor.INSTANCE;
                String str = this.$memberCode;
                this.label = 1;
                if (OrderProcessor.oncePoll$default(orderProcessor, str, false, this, 2, null) == coroutine_suspended) {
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

    public final void refreshIfNeed(String memberCode) {
        String current = MemberCodeProvider.INSTANCE.getCurrent();
        if (Intrinsics.areEqual(memberCode, current)) {
            forceRefresh();
            return;
        }
        Logger.w$default(Logger.INSTANCE, "OrderProcessor", "code has been refreshed: " + memberCode + " -> " + current + ", skip", null, 4, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.orderstatus.OrderProcessor$forceRefresh$1 */
    /* JADX INFO: compiled from: OrderProcessor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.orderstatus.OrderProcessor$forceRefresh$1", m86453f = "OrderProcessor.kt", m86454i = {}, m86455l = {120}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C224191(Continuation<? super C224191> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224191(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Logger.d$default(Logger.INSTANCE, "OrderProcessor", "force refresh member code", null, 4, null);
                LiveEventBus.send$default(LiveEventBus.INSTANCE, new LoadingStartEvent(), false, false, 6, null);
                MemberCodeProvider memberCodeProvider = MemberCodeProvider.INSTANCE;
                this.label = 1;
                if (memberCodeProvider.refresh(false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            LiveEventBus.send$default(LiveEventBus.INSTANCE, new LoadingEndEvent(), false, false, 6, null);
            return Unit.INSTANCE;
        }
    }

    public final Job forceRefresh() {
        return CoroutineExtensionsKt.launch$default(AppInfo.getAppContext(), Dispatchers.getMain(), (CoroutineStart) null, new C224191(null), 2, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object checkOldCodeStatus(String str, Continuation<? super Unit> continuation) {
        C224151 c224151;
        OrderProcessor orderProcessor;
        if (continuation instanceof C224151) {
            c224151 = (C224151) continuation;
            int i = c224151.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c224151.label = i - Integer.MIN_VALUE;
            } else {
                c224151 = new C224151(continuation);
            }
        }
        Object obj = c224151.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c224151.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long expirePollTime2 = getExpirePollTime();
            c224151.L$0 = this;
            c224151.L$1 = str;
            c224151.label = 1;
            if (DelayKt.delay(expirePollTime2, c224151) == coroutine_suspended) {
                return coroutine_suspended;
            }
            orderProcessor = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            str = (String) c224151.L$1;
            orderProcessor = (OrderProcessor) c224151.L$0;
            ResultKt.throwOnFailure(obj);
        }
        c224151.L$0 = null;
        c224151.L$1 = null;
        c224151.label = 2;
        if (orderProcessor.oncePoll(str, true, c224151) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object oncePoll$default(OrderProcessor orderProcessor, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return orderProcessor.oncePoll(str, z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object oncePoll(String str, boolean z, Continuation<? super Unit> continuation) {
        C224211 c224211;
        String str2;
        boolean z2;
        OrderProcessor orderProcessor;
        if (continuation instanceof C224211) {
            c224211 = (C224211) continuation;
            int i = c224211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c224211.label = i - Integer.MIN_VALUE;
            } else {
                c224211 = new C224211(continuation);
            }
        }
        Object objIsLogin = c224211.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c224211.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsLogin);
            if (isPause) {
                Logger.w$default(Logger.INSTANCE, "OrderProcessor", "pollingOnce isPause: true, stop polling", null, 4, null);
                return Unit.INSTANCE;
            }
            UserCenter userCenter = UserCenter.INSTANCE;
            c224211.L$0 = this;
            str2 = str;
            c224211.L$1 = str2;
            z2 = z;
            c224211.Z$0 = z2;
            c224211.label = 1;
            objIsLogin = userCenter.isLogin(c224211);
            if (objIsLogin == coroutine_suspended) {
                return coroutine_suspended;
            }
            orderProcessor = this;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    ResultKt.throwOnFailure(objIsLogin);
                    return Unit.INSTANCE;
                }
                if (i2 == 3) {
                    ResultKt.throwOnFailure(objIsLogin);
                    return Unit.INSTANCE;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objIsLogin);
                return Unit.INSTANCE;
            }
            boolean z3 = c224211.Z$0;
            String str3 = (String) c224211.L$1;
            OrderProcessor orderProcessor2 = (OrderProcessor) c224211.L$0;
            ResultKt.throwOnFailure(objIsLogin);
            z2 = z3;
            str2 = str3;
            orderProcessor = orderProcessor2;
        }
        if (!((Boolean) objIsLogin).booleanValue()) {
            Logger.w$default(Logger.INSTANCE, "OrderProcessor", "pollingOnce: not login, skip", null, 4, null);
            return Unit.INSTANCE;
        }
        MemberCodePollInfo memberCodePollInfoPollMemberCode = orderProcessor.pollMemberCode(str2);
        String command = memberCodePollInfoPollMemberCode != null ? memberCodePollInfoPollMemberCode.getCommand() : null;
        if (z2) {
            Logger.w$default(Logger.INSTANCE, "OrderProcessor", "check once result: " + memberCodePollInfoPollMemberCode, null, 4, null);
        } else {
            Logger.d$default(Logger.INSTANCE, "OrderProcessor", "poll result: " + memberCodePollInfoPollMemberCode, null, 4, null);
        }
        if (!z2 && (command == null || Intrinsics.areEqual(command, FilterResult.CONTINUE))) {
            String current = MemberCodeProvider.INSTANCE.getCurrent();
            if (!Intrinsics.areEqual(current, str2)) {
                Logger.w$default(Logger.INSTANCE, "OrderProcessor", "code is changed: " + str2 + " -> " + current, null, 4, null);
                c224211.L$0 = null;
                c224211.L$1 = null;
                c224211.label = 2;
                if (orderProcessor.checkOldCodeStatus(str2, c224211) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            c224211.L$0 = null;
            c224211.L$1 = null;
            c224211.label = 3;
            if (orderProcessor.continuePoll(str2, c224211) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        String paymentOrderId = memberCodePollInfoPollMemberCode != null ? memberCodePollInfoPollMemberCode.getPaymentOrderId() : null;
        c224211.L$0 = null;
        c224211.L$1 = null;
        c224211.label = 4;
        if (orderProcessor.processOrderById(command, str2, paymentOrderId, c224211) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processOrderById(String str, String str2, String str3, Continuation<? super Unit> continuation) throws Throwable {
        C224231 c224231;
        OrderProcessor orderProcessor;
        String str4;
        OrderProcessor orderProcessor2;
        String str5;
        OrderProcessor orderProcessor3;
        String str6;
        OrderProcessor orderProcessor4;
        String str7;
        OrderProcessor orderProcessor5;
        String str8 = str3;
        if (continuation instanceof C224231) {
            c224231 = (C224231) continuation;
            int i = c224231.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c224231.label = i - Integer.MIN_VALUE;
            } else {
                c224231 = new C224231(continuation);
            }
        }
        Object obj = c224231.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c224231.label;
        try {
        } catch (Exception e) {
            e = e;
            str8 = str2;
            orderProcessor = str8;
        } catch (Throwable th) {
            th = th;
            str8 = str2;
            orderProcessor = str8;
        }
        if (i2 != 0) {
            if (i2 == 1) {
                str7 = (String) c224231.L$1;
                orderProcessor5 = (OrderProcessor) c224231.L$0;
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
                orderProcessor5.markOrderProcessingDone(str7);
                return unit;
            }
            if (i2 == 2) {
                str6 = (String) c224231.L$1;
                orderProcessor4 = (OrderProcessor) c224231.L$0;
                ResultKt.throwOnFailure(obj);
                Unit unit2 = Unit.INSTANCE;
                orderProcessor4.markOrderProcessingDone(str6);
                return unit2;
            }
            if (i2 == 3) {
                str5 = (String) c224231.L$1;
                orderProcessor3 = (OrderProcessor) c224231.L$0;
                ResultKt.throwOnFailure(obj);
                Unit unit3 = Unit.INSTANCE;
                orderProcessor3.markOrderProcessingDone(str5);
                return unit3;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) c224231.L$1;
            orderProcessor2 = (OrderProcessor) c224231.L$0;
            ResultKt.throwOnFailure(obj);
            Unit unit4 = Unit.INSTANCE;
            orderProcessor2.markOrderProcessingDone(str4);
            return unit4;
        }
        ResultKt.throwOnFailure(obj);
        if (str8 == null || StringsKt__StringsJVMKt.isBlank(str3)) {
            return Unit.INSTANCE;
        }
        try {
        } catch (Exception e2) {
            e = e2;
            orderProcessor = this;
            try {
                Logger.e$default(Logger.INSTANCE, "OrderProcessor", String.valueOf(e.getMessage()), null, 4, null);
                orderProcessor.markOrderProcessingDone(str8);
            } catch (Throwable th2) {
                th = th2;
                orderProcessor.markOrderProcessingDone(str8);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            orderProcessor = this;
            orderProcessor.markOrderProcessingDone(str8);
            throw th;
        }
        if (isOrderProcessing(str8)) {
            Logger.d$default(Logger.INSTANCE, "OrderProcessor", "processOrderById: " + str8 + " is processing", null, 4, null);
            Unit unit5 = Unit.INSTANCE;
            markOrderProcessingDone(str8);
            return unit5;
        }
        if (isOrderDone(str8)) {
            Logger.d$default(Logger.INSTANCE, "OrderProcessor", "processOrderById: " + str8 + " is pay done", null, 4, null);
            Unit unit6 = Unit.INSTANCE;
            markOrderProcessingDone(str8);
            return unit6;
        }
        markOrderProcessing(str8);
        if (!Intrinsics.areEqual(str, "INVALID") && !Intrinsics.areEqual(str, "PAY_FAIL")) {
            if (Intrinsics.areEqual(str, "PAY_DONE")) {
                markOrderPayDone(str8);
                OrderInfo orderInfo = getOrderInfo(str8);
                if (orderInfo == null) {
                    c224231.L$0 = this;
                    c224231.L$1 = str8;
                    c224231.label = 1;
                    if (continuePoll(str2, c224231) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str7 = str8;
                    orderProcessor5 = this;
                    Unit unit7 = Unit.INSTANCE;
                    orderProcessor5.markOrderProcessingDone(str7);
                    return unit7;
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C224242 c224242 = new C224242(str2, orderInfo, null);
                c224231.L$0 = this;
                c224231.L$1 = str8;
                c224231.label = 2;
                if (BuildersKt.withContext(main, c224242, c224231) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str6 = str8;
                orderProcessor4 = this;
                Unit unit22 = Unit.INSTANCE;
                orderProcessor4.markOrderProcessingDone(str6);
                return unit22;
            }
            if (!Intrinsics.areEqual(str, "PAY_CONFIRM")) {
                Logger.w$default(Logger.INSTANCE, "OrderProcessor", "unknown command: " + str, null, 4, null);
                markOrderProcessingDone(str8);
                return Unit.INSTANCE;
            }
            OrderInfo orderInfo2 = getOrderInfo(str8);
            if (orderInfo2 == null) {
                c224231.L$0 = this;
                c224231.L$1 = str8;
                c224231.label = 3;
                if (continuePoll(str2, c224231) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str5 = str8;
                orderProcessor3 = this;
                Unit unit32 = Unit.INSTANCE;
                orderProcessor3.markOrderProcessingDone(str5);
                return unit32;
            }
            c224231.L$0 = this;
            c224231.L$1 = str8;
            c224231.label = 4;
            if (onPayConfirm(str2, orderInfo2, c224231) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str4 = str8;
            orderProcessor2 = this;
            Unit unit42 = Unit.INSTANCE;
            orderProcessor2.markOrderProcessingDone(str4);
            return unit42;
        }
        refreshIfNeed(str2);
        Unit unit8 = Unit.INSTANCE;
        markOrderProcessingDone(str8);
        return unit8;
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.orderstatus.OrderProcessor$processOrderById$2 */
    /* JADX INFO: compiled from: OrderProcessor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.orderstatus.OrderProcessor$processOrderById$2", m86453f = "OrderProcessor.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nOrderProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderProcessor.kt\ncom/tmall/campus/members/orderstatus/OrderProcessor$processOrderById$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,394:1\n1#2:395\n*E\n"})
    public static final class C224242 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $memberCode;
        final /* synthetic */ OrderInfo $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224242(String str, OrderInfo orderInfo, Continuation<? super C224242> continuation) {
            super(2, continuation);
            this.$memberCode = str;
            this.$result = orderInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224242(this.$memberCode, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224242) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OrderProcessor orderProcessor = OrderProcessor.INSTANCE;
            AppCompatActivity topValidActivity = orderProcessor.getTopValidActivity();
            if (topValidActivity != null) {
                OrderDetailActivity.INSTANCE.start(topValidActivity, this.$result);
            }
            orderProcessor.refreshIfNeed(this.$memberCode);
            return Unit.INSTANCE;
        }
    }

    public final AppCompatActivity getTopValidActivity() {
        Activity top2 = ActivityStack.INSTANCE.getTop();
        if (top2 == null || top2.isFinishing() || top2.isDestroyed() || !(top2 instanceof AppCompatActivity)) {
            return null;
        }
        return (AppCompatActivity) top2;
    }

    public final void showOrderInvalidDialog(final String memberCode) {
        AppCompatActivity topValidActivity = getTopValidActivity();
        if (topValidActivity != null) {
            String string = topValidActivity.getString(R$string.btn_ok);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ConfirmDialog confirmDialogCreate$default = ConfirmDialog.Companion.create$default(ConfirmDialog.INSTANCE, null, Resource.getString(R$string.order_invalid_tooltip), string, null, 9, null);
            confirmDialogCreate$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.members.orderstatus.OrderProcessor$showOrderInvalidDialog$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    OrderProcessor.INSTANCE.refreshIfNeed(memberCode);
                }
            });
            FragmentManager supportFragmentManager = topValidActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            confirmDialogCreate$default.show(supportFragmentManager, "OrderProcessor");
        }
    }

    public final void showPwdLockDialog(final String memberCode) {
        final AppCompatActivity topValidActivity = getTopValidActivity();
        if (topValidActivity != null) {
            String string = topValidActivity.getString(R$string.btn_ok);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = topValidActivity.getString(R$string.order_pwd_lock_tooltip);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = topValidActivity.getString(R$string.btn_forgot_password);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            ConfirmDialog confirmDialogCreate$default = ConfirmDialog.Companion.create$default(ConfirmDialog.INSTANCE, null, string2, string, string3, 1, null);
            confirmDialogCreate$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.members.orderstatus.OrderProcessor$showPwdLockDialog$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    OrderProcessor orderProcessor = OrderProcessor.INSTANCE;
                    orderProcessor.refreshIfNeed(memberCode);
                    if (z) {
                        return;
                    }
                    orderProcessor.openPwdSettings(topValidActivity);
                }
            });
            FragmentManager supportFragmentManager = topValidActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            confirmDialogCreate$default.show(supportFragmentManager, "OrderProcessor");
        }
    }

    public final void openPwdSettings(Context context) {
        RouterExtensionsKt.openWebViewUrl(context, ConfigUtils.readStringConfig("pay_password_settings_url", ""));
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.orderstatus.OrderProcessor$continuePay$2 */
    /* JADX INFO: compiled from: OrderProcessor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/members/orderstatus/RecheckStateInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.orderstatus.OrderProcessor$continuePay$2", m86453f = "OrderProcessor.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224162 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RecheckStateInfo>, Object> {
        final /* synthetic */ String $orderId;
        final /* synthetic */ String $password;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224162(String str, String str2, Continuation<? super C224162> continuation) {
            super(2, continuation);
            this.$orderId = str;
            this.$password = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224162(this.$orderId, this.$password, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super RecheckStateInfo> continuation) {
            return ((C224162) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APIResponse<RecheckStateInfo> aPIResponseExecute;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                APICall<RecheckStateInfo> aPICallRecheckOrder = ((MemberApiService) APICenter.get().create(MemberApiService.class)).recheckOrder(this.$orderId, this.$password);
                if (aPICallRecheckOrder == null || (aPIResponseExecute = aPICallRecheckOrder.execute()) == null) {
                    return null;
                }
                return aPIResponseExecute.body();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public final Object continuePay(String str, String str2, Continuation<? super RecheckStateInfo> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C224162(str2, str, null), continuation);
    }

    public final MemberCodePollInfo pollMemberCode(String memberCode) {
        APIResponse<MemberCodePollInfo> aPIResponseExecute;
        try {
            APICall<MemberCodePollInfo> aPICallPollMemberCode = ((MemberApiService) APICenter.get().create(MemberApiService.class)).pollMemberCode(memberCode);
            if (aPICallPollMemberCode == null || (aPIResponseExecute = aPICallPollMemberCode.execute()) == null) {
                return null;
            }
            return aPIResponseExecute.body();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final Object onPayConfirm(final String str, OrderInfo orderInfo, Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        String payFeeStr = orderInfo.getPayFeeStr();
        final String paymentOrderId = orderInfo.getPaymentOrderId();
        if (payFeeStr != null && payFeeStr.length() != 0 && paymentOrderId != null) {
            final AppCompatActivity topValidActivity = INSTANCE.getTopValidActivity();
            if (topValidActivity == null) {
                Logger.w$default(Logger.INSTANCE, "OrderProcessor", "no valid activity, cannot not show password dialog", null, 4, null);
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boxing.boxBoolean(false), null, 2, null);
            } else {
                final PasswordDialog passwordDialog = new PasswordDialog();
                passwordDialog.setTitle(payFeeStr, orderInfo.getPayConfirmReason());
                passwordDialog.setOnCloseListener(new PasswordDialog.OnCloseListener() { // from class: com.tmall.campus.members.orderstatus.OrderProcessor$onPayConfirm$2$1
                    @Override // com.tmall.campus.members.orderstatus.PasswordDialog.OnCloseListener
                    public void onClose() {
                        OrderProcessor.INSTANCE.refreshIfNeed(str);
                        ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boolean.FALSE, null, 2, null);
                    }
                });
                passwordDialog.setOnCompleteListener(new PasswordDialog.OnCompleteListener() { // from class: com.tmall.campus.members.orderstatus.OrderProcessor$onPayConfirm$2$2
                    @Override // com.tmall.campus.members.orderstatus.PasswordDialog.OnCompleteListener
                    public void onComplete(@NotNull String pwd) {
                        Intrinsics.checkNotNullParameter(pwd, "pwd");
                        CoroutineExtensionsKt.launch$default(topValidActivity, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new OrderProcessor$onPayConfirm$2$2$onComplete$1(pwd, paymentOrderId, passwordDialog, str, cancellableContinuationImpl, null), 2, (Object) null);
                    }
                });
                FragmentManager supportFragmentManager = topValidActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                passwordDialog.show(supportFragmentManager, "OrderProcessor");
            }
        } else {
            Logger.d$default(Logger.INSTANCE, "OrderProcessor", "onPayConfirm: data invalid: " + orderInfo, null, 4, null);
            ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, Boxing.boxBoolean(false), null, 2, null);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final OrderInfo getOrderInfo(String orderId) {
        APIResponse<OrderInfo> aPIResponseExecute;
        try {
            APICall<OrderInfo> orderInfo = ((MemberApiService) APICenter.get().create(MemberApiService.class)).getOrderInfo(orderId);
            if (orderInfo == null || (aPIResponseExecute = orderInfo.execute()) == null) {
                return null;
            }
            return aPIResponseExecute.body();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.tmall.campus.push.protocol.MessageSubscriber
    public void onMessageReceived(@Nullable String data) {
        if (data == null) {
            return;
        }
        Logger.d$default(Logger.INSTANCE, "OrderProcessor", "onMessageReceived: " + data, null, 4, null);
        if (AppInfo.INSTANCE.isDebug()) {
            ToastUtils.showToast$default("收到Push支付消息：" + data, 0, 2, null);
        }
        CoroutineExtensionsKt.launch$default(AppInfo.getAppContext(), Dispatchers.getIO(), (CoroutineStart) null, new C224201(data, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.members.orderstatus.OrderProcessor$onMessageReceived$1 */
    /* JADX INFO: compiled from: OrderProcessor.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.members.orderstatus.OrderProcessor$onMessageReceived$1", m86453f = "OrderProcessor.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_CHECK_SILENCE_INTERVAL}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C224201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C224201(String str, Continuation<? super C224201> continuation) {
            super(2, continuation);
            this.$data = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C224201(this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C224201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrderProcessor orderProcessor = OrderProcessor.INSTANCE;
                String str = this.$data;
                this.label = 1;
                if (orderProcessor.processMessage(str, this) == coroutine_suspended) {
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

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processMessage(String str, Continuation<? super Unit> continuation) {
        C224221 c224221;
        String memberCode;
        if (continuation instanceof C224221) {
            c224221 = (C224221) continuation;
            int i = c224221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c224221.label = i - Integer.MIN_VALUE;
            } else {
                c224221 = new C224221(continuation);
            }
        }
        Object obj = c224221.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c224221.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                PushOrderInfo pushOrderInfo = (PushOrderInfo) JSON.parseObject(str, PushOrderInfo.class);
                if (pushOrderInfo != null && (memberCode = pushOrderInfo.getMemberCode()) != null) {
                    String command = pushOrderInfo.getCommand();
                    String orderId = pushOrderInfo.getOrderId();
                    c224221.label = 1;
                    if (processOrderById(command, memberCode, orderId, c224221) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                Logger.d$default(Logger.INSTANCE, "OrderProcessor", "processMessage: memberCode is null", null, 4, null);
                return Unit.INSTANCE;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }

    public final synchronized boolean isOrderProcessing(String code) {
        return orderProcessingSet.contains(code);
    }

    public final synchronized boolean isOrderDone(String code) {
        return orderPayCompleteSet.contains(code);
    }

    public final synchronized boolean markOrderPayDone(String code) {
        return orderPayCompleteSet.add(code);
    }

    public final synchronized boolean markOrderProcessing(String code) {
        return orderProcessingSet.add(code);
    }

    public final synchronized void markOrderProcessingDone(String code) {
        orderProcessingSet.remove(code);
    }

    public final synchronized boolean isCodePolling(String code) {
        return codePollingSet.contains(code);
    }

    public final synchronized boolean markCodePolling(String code) {
        return codePollingSet.add(code);
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Long longOrNull;
        Long longOrNull2;
        Intrinsics.checkNotNullParameter(config, "config");
        long jLongValue = 10000;
        if (Intrinsics.areEqual(config, "code_normal_poll_time")) {
            if (value != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(value)) != null) {
                jLongValue = longOrNull2.longValue();
            }
            setPollTime(jLongValue);
            return;
        }
        if (Intrinsics.areEqual(config, "code_expire_poll_time")) {
            if (value != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(value)) != null) {
                jLongValue = longOrNull.longValue();
            }
            setExpirePollTime(jLongValue);
        }
    }
}
