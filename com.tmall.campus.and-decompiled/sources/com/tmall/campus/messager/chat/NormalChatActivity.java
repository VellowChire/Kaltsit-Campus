package com.tmall.campus.messager.chat;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.fastjson.asm.Opcodes;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.ChatDetailsInterceptor;
import com.tmall.campus.messager.R$color;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.chat.bean.ChatMessageInfo;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.FollowStatus;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.FlowerBizType;
import com.tmall.campus.p1499ui.enums.FollowChannal;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.community.AttentionCallback;
import com.tmall.campus.p1499ui.widget.community.ICommunityProvider;
import com.tmall.campus.p1499ui.widget.dialog.SendFlowerDialog;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.ViewPositionUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.common.community.MessageEditText;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: NormalChatActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(interceptor = {ChatDetailsInterceptor.class}, path = "/chat/details")
@Metadata(m86442d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 B2\u00020\u00012\u00020\u0002:\u0001BB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u000202H\u0002J\b\u00104\u001a\u000202H\u0016J\u001a\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u00052\u0006\u00108\u001a\u000209H\u0014J\u0010\u0010:\u001a\u0002022\u0006\u0010;\u001a\u00020.H\u0016J\u0010\u0010<\u001a\u0002022\u0006\u0010;\u001a\u00020.H\u0016J\b\u0010=\u001a\u000202H\u0002J\b\u0010>\u001a\u000202H\u0002J\b\u0010?\u001a\u000202H\u0002J\b\u0010@\u001a\u000202H\u0002J\b\u0010A\u001a\u000202H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\t\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010 \u001a\u0004\u0018\u00010\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b!\u0010\u001eR\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010%\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\t\u001a\u0004\b*\u0010+¨\u0006C"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/NormalChatActivity;", "Lcom/tmall/campus/messager/chat/BaseChatActivity;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "()V", "clHuhu", "Landroid/view/View;", "getClHuhu", "()Landroid/view/View;", "clHuhu$delegate", "Lkotlin/Lazy;", "clMuyu", "getClMuyu", "clMuyu$delegate", "clPokeFace", "getClPokeFace", "clPokeFace$delegate", "clSendFlower", "getClSendFlower", "clSendFlower$delegate", "clStickYou", "getClStickYou", "clStickYou$delegate", "pagReceive", "Lorg/libpag/PAGView;", "getPagReceive", "()Lorg/libpag/PAGView;", "pagReceive$delegate", "postProvider", "Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "getPostProvider", "()Lcom/tmall/campus/ui/widget/community/ICommunityProvider;", "postProvider$delegate", "service", "getService", "service$delegate", "softKeyBoardHelper", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "svQuick", "getSvQuick", "svQuick$delegate", "tvFollow", "Landroid/widget/TextView;", "getTvFollow", "()Landroid/widget/TextView;", "tvFollow$delegate", "getHeaderId", "", "getTrackPageName", "", "initBoard", "", "initFollow", "initOther", "isShouldHideInput", "", "v", "event", "Landroid/view/MotionEvent;", "keyBoardHide", "height", "keyBoardShow", "refreshFollow", "sendFlower", "showReceiveFlowerAnim", "showSvIfNecessary", "updateUserTitleBar", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NormalChatActivity extends BaseChatActivity implements SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public SoftKeyBoardHelper softKeyBoardHelper;

    /* JADX INFO: renamed from: tvFollow$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvFollow = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity$tvFollow$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_follow);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: pagReceive$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy pagReceive = LazyKt__LazyJVMKt.lazy(new Function0<PAGView>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity$pagReceive$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PAGView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.pag_receive);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (PAGView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: svQuick$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy svQuick = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity$svQuick$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.sv_quick);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: clSendFlower$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy clSendFlower = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity$clSendFlower$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_send_flower);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: clHuhu$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy clHuhu = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity$clHuhu$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_huhu);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: clStickYou$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy clStickYou = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity$clStickYou$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_stick_you);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: clPokeFace$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy clPokeFace = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity$clPokeFace$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_poke_face);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: clMuyu$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy clMuyu = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity$clMuyu$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_muyu);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: service$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy service = LazyKt__LazyJVMKt.lazy(new Function0<ICommunityProvider>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity$service$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ICommunityProvider invoke() {
            return (ICommunityProvider) DRouter.build(ICommunityProvider.class).getService(new Object[0]);
        }
    });

    /* JADX INFO: renamed from: postProvider$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy postProvider = LazyKt__LazyJVMKt.lazy(new Function0<ICommunityProvider>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity$postProvider$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ICommunityProvider invoke() {
            return (ICommunityProvider) DRouter.build(ICommunityProvider.class).getService(new Object[0]);
        }
    });

    /* JADX INFO: compiled from: NormalChatActivity.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/NormalChatActivity$Companion;", "", "()V", "RECEIVE_FLOWER_PAG", "", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "conv", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "otherExtUserInfo", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "selfUserInfo", "draft", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context, @NotNull AIMConversation conv, @Nullable ExtUserInfo otherExtUserInfo, @Nullable ExtUserInfo selfUserInfo, @Nullable String draft) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(conv, "conv");
            ((Request) ((Request) ((Request) ((Request) DRouter.build("/chat/details").putExtra("draft", draft)).putExtra("other", otherExtUserInfo)).putExtra("self", selfUserInfo)).putExtra("session", conv)).start(context);
        }
    }

    public final TextView getTvFollow() {
        return (TextView) this.tvFollow.getValue();
    }

    public final PAGView getPagReceive() {
        return (PAGView) this.pagReceive.getValue();
    }

    public final View getSvQuick() {
        return (View) this.svQuick.getValue();
    }

    public final View getClSendFlower() {
        return (View) this.clSendFlower.getValue();
    }

    public final View getClHuhu() {
        return (View) this.clHuhu.getValue();
    }

    public final View getClStickYou() {
        return (View) this.clStickYou.getValue();
    }

    public final View getClPokeFace() {
        return (View) this.clPokeFace.getValue();
    }

    public final View getClMuyu() {
        return (View) this.clMuyu.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ICommunityProvider getService() {
        return (ICommunityProvider) this.service.getValue();
    }

    public final ICommunityProvider getPostProvider() {
        return (ICommunityProvider) this.postProvider.getValue();
    }

    @Override // com.tmall.campus.messager.chat.BaseChatActivity
    public int getHeaderId() {
        return R$layout.activity_chat_title_bar;
    }

    @Override // com.tmall.campus.messager.chat.BaseChatActivity
    public void initOther() {
        getContent().setBackgroundColor(getColor(R$color.color_f4));
        MessageEditText messageEditText = getMessageEditText();
        String string = getString(R$string.message_input_hint);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        messageEditText.setHint(string);
        setUserHeaderAdapter(new UserInfoAdapter());
        MutableLiveData<List<ChatMessageInfo>> newData = getChatViewModel().getNewData();
        final Function1<List<? extends ChatMessageInfo>, Unit> function1 = new Function1<List<? extends ChatMessageInfo>, Unit>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity.initOther.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends ChatMessageInfo> list) {
                invoke2((List<ChatMessageInfo>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<ChatMessageInfo> list) {
                Object next;
                int itemCount = NormalChatActivity.this.getChatAdapter().getItemCount();
                ChatAdapter chatAdapter = NormalChatActivity.this.getChatAdapter();
                Intrinsics.checkNotNull(list);
                chatAdapter.addAll(list);
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    ChatMessageInfo chatMessageInfo = (ChatMessageInfo) next;
                    if (chatMessageInfo.isSelf() && chatMessageInfo.getOrigin().isLocal) {
                        break;
                    }
                }
                if (((ChatMessageInfo) next) != null) {
                    NormalChatActivity.this.getChatViewModel().scrollToNewestMessage();
                    return;
                }
                RecyclerView.LayoutManager layoutManager = NormalChatActivity.this.getChatAdapter().getRecyclerView().getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= itemCount - 1) {
                    NormalChatActivity.this.getChatViewModel().scrollToNewestMessage();
                }
            }
        };
        newData.observe(this, new Observer() { // from class: com.tmall.campus.messager.chat.NormalChatActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NormalChatActivity.initOther$lambda$0(function1, obj);
            }
        });
        MutableLiveData<Boolean> showFlowerAnim = getChatViewModel().getShowFlowerAnim();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity.initOther.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    NormalChatActivity.this.showReceiveFlowerAnim();
                }
            }
        };
        showFlowerAnim.observe(this, new Observer() { // from class: com.tmall.campus.messager.chat.NormalChatActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NormalChatActivity.initOther$lambda$1(function12, obj);
            }
        });
        initFollow();
        initBoard();
    }

    public static final void initOther$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void initOther$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void initBoard() {
        ViewExtensionsKt.visible(getSvQuick());
        this.softKeyBoardHelper = new SoftKeyBoardHelper(this);
        getMessageEditText().setOnIMRecordingStart(new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity.initBoard.1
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
                ViewExtensionsKt.gone(NormalChatActivity.this.getSvQuick());
            }
        });
        getMessageEditText().setOnIMRecordingStop(new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity.initBoard.2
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
                NormalChatActivity.this.showSvIfNecessary();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getClSendFlower(), new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity.initBoard.3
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
                NormalChatActivity.this.sendFlower();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getClHuhu(), new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity.initBoard.4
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
                ChatViewModel chatViewModel = NormalChatActivity.this.getChatViewModel();
                FragmentManager supportFragmentManager = NormalChatActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                chatViewModel.sendTextMessage("[呼呼]", supportFragmentManager);
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getClStickYou(), new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity.initBoard.5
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
                ChatViewModel chatViewModel = NormalChatActivity.this.getChatViewModel();
                FragmentManager supportFragmentManager = NormalChatActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                chatViewModel.sendTextMessage("[贴贴]", supportFragmentManager);
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getClPokeFace(), new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity.initBoard.6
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
                ChatViewModel chatViewModel = NormalChatActivity.this.getChatViewModel();
                FragmentManager supportFragmentManager = NormalChatActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                chatViewModel.sendTextMessage("[戳一戳]", supportFragmentManager);
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getClMuyu(), new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity.initBoard.7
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
                ChatViewModel chatViewModel = NormalChatActivity.this.getChatViewModel();
                FragmentManager supportFragmentManager = NormalChatActivity.this.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                chatViewModel.sendTextMessage("[功德+1]", supportFragmentManager);
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.NormalChatActivity$sendFlower$1 */
    /* JADX INFO: compiled from: NormalChatActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.NormalChatActivity$sendFlower$1", m86453f = "NormalChatActivity.kt", m86454i = {}, m86455l = {Opcodes.IAND}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C225401(Continuation<? super C225401> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NormalChatActivity.this.new C225401(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Logger.viewClick$default(Logger.INSTANCE, "Page_chat", BlockEnum.ZDZ_CHAT_SEND_FLOWER_BUTTON.getBlock(), null, 4, null);
                ICommunityProvider postProvider = NormalChatActivity.this.getPostProvider();
                if (postProvider != null) {
                    NormalChatActivity normalChatActivity = NormalChatActivity.this;
                    String type = FlowerBizType.DZ_CHAT.getType();
                    final NormalChatActivity normalChatActivity2 = NormalChatActivity.this;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity.sendFlower.1.1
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
                            String uid;
                            String strEncryptUserId;
                            ExtUserInfo otherUserInfo = normalChatActivity2.getOtherUserInfo();
                            if (otherUserInfo == null || (uid = otherUserInfo.getUid()) == null || (strEncryptUserId = DecryptUtil.INSTANCE.encryptUserId(uid)) == null) {
                                return;
                            }
                            SendFlowerDialog sendFlowerDialogNewInstance$default = SendFlowerDialog.Companion.newInstance$default(SendFlowerDialog.INSTANCE, FlowerBizType.DZ_CHAT.getType(), strEncryptUserId, strEncryptUserId, null, 8, null);
                            FragmentManager supportFragmentManager = normalChatActivity2.getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            sendFlowerDialogNewInstance$default.show(supportFragmentManager, (String) null);
                        }
                    };
                    this.label = 1;
                    if (postProvider.checkSendFlower(normalChatActivity, type, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    public final void sendFlower() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C225401(null), 2, (Object) null);
    }

    public final void showReceiveFlowerAnim() {
        if (getPagReceive().isPlaying()) {
            return;
        }
        ViewExtensionsKt.visible(getPagReceive());
        getPagReceive().setPath("assets://pag/receive_flower.pag");
        getPagReceive().setRepeatCount(1);
        PAGViewExtensionsKt.safePlay(getPagReceive());
        getPagReceive().addListener(new PAGView.PAGViewListener() { // from class: com.tmall.campus.messager.chat.NormalChatActivity.showReceiveFlowerAnim.1
            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationCancel(@Nullable PAGView pagView) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationRepeat(@Nullable PAGView pagView) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationStart(@Nullable PAGView pagView) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationUpdate(@Nullable PAGView pagView) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationEnd(@Nullable PAGView pagView) {
                ViewExtensionsKt.gone(NormalChatActivity.this.getPagReceive());
            }
        });
    }

    public final void initFollow() {
        refreshFollow();
        ViewExtensionsKt.setOnThrottleClickListener(getTvFollow(), new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.NormalChatActivity.initFollow.1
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
                String uid;
                String status;
                ExtUserInfo otherUserInfo = NormalChatActivity.this.getOtherUserInfo();
                if (otherUserInfo == null || (uid = otherUserInfo.getUid()) == null) {
                    return;
                }
                final NormalChatActivity normalChatActivity = NormalChatActivity.this;
                ICommunityProvider service = normalChatActivity.getService();
                if (service != null) {
                    AttentionCallback attentionCallback = new AttentionCallback() { // from class: com.tmall.campus.messager.chat.NormalChatActivity$initFollow$1$1$1
                        @Override // com.tmall.campus.p1499ui.widget.community.AttentionCallback
                        public void updateFollowView(@NotNull String havanaId, @NotNull String followStatus) {
                            Intrinsics.checkNotNullParameter(havanaId, "havanaId");
                            Intrinsics.checkNotNullParameter(followStatus, "followStatus");
                            ExtUserInfo selfUserInfo = normalChatActivity.getSelfUserInfo();
                            if (selfUserInfo != null) {
                                selfUserInfo.setFollowedStatus(followStatus);
                            }
                            normalChatActivity.refreshFollow();
                        }
                    };
                    String strEncryptUserId = DecryptUtil.INSTANCE.encryptUserId(uid);
                    if (strEncryptUserId == null) {
                        return;
                    }
                    ExtUserInfo selfUserInfo = normalChatActivity.getSelfUserInfo();
                    if (selfUserInfo == null || (status = selfUserInfo.getFollowedStatus()) == null) {
                        status = FollowStatus.UNFOLLOW.getStatus();
                    }
                    service.postAttentionManager(normalChatActivity, attentionCallback, strEncryptUserId, status, FollowChannal.POST_CHAT_DETAIL);
                }
            }
        });
    }

    public final void refreshFollow() {
        ExtUserInfo selfUserInfo = getSelfUserInfo();
        String followedStatus = selfUserInfo != null ? selfUserInfo.getFollowedStatus() : null;
        if (Intrinsics.areEqual(followedStatus, FollowStatus.FOLLOWED.getStatus())) {
            getTvFollow().setText(Resource.getString(R$string.post_attentioned));
            getTvFollow().setBackgroundResource(R$drawable.bg_post_attentioned);
            getTvFollow().setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.color_BFBFBF));
            return;
        }
        if (Intrinsics.areEqual(followedStatus, FollowStatus.FANS_FOLLOWED.getStatus())) {
            getTvFollow().setText(Resource.getString(R$string.post_attention_back));
            getTvFollow().setBackgroundResource(R$drawable.bg_post_attention);
            getTvFollow().setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.ct_official_tag));
        } else if (Intrinsics.areEqual(followedStatus, FollowStatus.ALL_FOLLOWED.getStatus())) {
            getTvFollow().setText(Resource.getString(R$string.post_attention_each_other));
            getTvFollow().setBackgroundResource(R$drawable.bg_post_attentioned);
            getTvFollow().setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.color_BFBFBF));
        } else if (Intrinsics.areEqual(followedStatus, FollowStatus.UNFOLLOW.getStatus())) {
            getTvFollow().setText(Resource.getString(R$string.post_attention));
            getTvFollow().setBackgroundResource(R$drawable.bg_post_attention);
            getTvFollow().setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.ct_official_tag));
        } else {
            getTvFollow().setText(Resource.getString(R$string.post_attention));
            getTvFollow().setBackgroundResource(R$drawable.bg_post_attention);
            getTvFollow().setTextColor(Resource.INSTANCE.getColor(com.tmall.campus.p1499ui.R$color.ct_official_tag));
        }
    }

    @Override // com.tmall.campus.messager.chat.BaseChatActivity
    public void updateUserTitleBar() {
        super.updateUserTitleBar();
        refreshFollow();
    }

    @Override // com.tmall.campus.messager.chat.BaseChatActivity, com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_chat";
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
        ViewExtensionsKt.gone(getSvQuick());
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
        showSvIfNecessary();
    }

    public final void showSvIfNecessary() {
        SoftKeyBoardHelper softKeyBoardHelper = this.softKeyBoardHelper;
        if (softKeyBoardHelper == null || softKeyBoardHelper.getIsKeyBoardShow() || getMessageEditText().isShowingBoard()) {
            return;
        }
        ViewExtensionsKt.visible(getSvQuick());
    }

    @Override // com.tmall.campus.messager.chat.BaseChatActivity
    public boolean isShouldHideInput(@Nullable View v, @NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ViewPositionUtils viewPositionUtils = ViewPositionUtils.INSTANCE;
        return (viewPositionUtils.isClickInView(getMessageEditText(), event) || viewPositionUtils.isClickInView(getSvQuick(), event)) ? false : true;
    }
}
