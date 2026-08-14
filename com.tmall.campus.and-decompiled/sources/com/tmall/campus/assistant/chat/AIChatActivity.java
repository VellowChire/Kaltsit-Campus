package com.tmall.campus.assistant.chat;

import android.content.Intent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.anythink.core.common.p157m.C4913q;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.assistant.R$drawable;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.R$string;
import com.tmall.campus.assistant.base.view.ChatSendPanelView;
import com.tmall.campus.assistant.chat.AIChatActivity;
import com.tmall.campus.assistant.chat.adapter.AIChatMessageAdapter;
import com.tmall.campus.assistant.chat.bean.AICardViewComponent;
import com.tmall.campus.assistant.chat.bean.AIChatChunkInfo;
import com.tmall.campus.assistant.chat.bean.AIChatMessage;
import com.tmall.campus.assistant.chat.bean.ChatMessage;
import com.tmall.campus.assistant.chat.bean.MessageStatus;
import com.tmall.campus.assistant.session.bean.AICardDataComponent;
import com.tmall.campus.assistant.session.event.SessionDeleteEvent;
import com.tmall.campus.assistant.session.interceptor.AISessionInterceptor;
import com.tmall.campus.assistant.settings.AITopicResponse;
import com.tmall.campus.assistant.settings.AITopicsProvider;
import com.tmall.campus.assistant.settings.TopicInfo;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.leading.LeadingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.photoselector.PhotoPreviewUtil;
import com.tmall.campus.user.intercepter.LocalLoginInterceptor;
import com.tmall.campus.utils.ClipboardUtil;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.ViewPositionUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChatActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(interceptor = {LocalLoginInterceptor.class, AISessionInterceptor.class}, path = "/aiassistant/chat")
@Metadata(m86442d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 h2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001hB\u0005¢\u0006\u0002\u0010\u0004J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0002J\u0010\u00106\u001a\u0002032\u0006\u00107\u001a\u00020/H\u0002J\b\u00108\u001a\u000203H\u0002J\u0012\u00109\u001a\u00020\u00172\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u001a\u0010<\u001a\u0004\u0018\u00010\u00152\u0006\u0010=\u001a\u0002052\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u00020/H\u0016J\b\u0010A\u001a\u00020\u0015H\u0016J\b\u0010B\u001a\u00020\u0017H\u0002J\b\u0010C\u001a\u000203H\u0002J\b\u0010D\u001a\u000203H\u0016J\b\u0010E\u001a\u000203H\u0002J\b\u0010F\u001a\u000203H\u0002J\b\u0010G\u001a\u000203H\u0016J\b\u0010H\u001a\u00020\u0017H\u0016J\b\u0010I\u001a\u00020\u0017H\u0002J\u001a\u0010J\u001a\u00020\u00172\b\u0010K\u001a\u0004\u0018\u00010 2\u0006\u0010L\u001a\u00020;H\u0002J\u0010\u0010M\u001a\u0002032\u0006\u0010N\u001a\u00020/H\u0016J\u0010\u0010O\u001a\u0002032\u0006\u0010N\u001a\u00020/H\u0016J\b\u0010P\u001a\u000203H\u0016J\u0012\u0010Q\u001a\u0002032\b\u0010R\u001a\u0004\u0018\u00010SH\u0014J\u0018\u0010T\u001a\u0002032\u0006\u0010U\u001a\u0002052\u0006\u0010V\u001a\u00020/H\u0002J\u0012\u0010W\u001a\u0002032\b\b\u0002\u0010X\u001a\u00020\u0017H\u0002J\u0010\u0010Y\u001a\u0002032\u0006\u0010Z\u001a\u00020[H\u0002J\b\u0010\\\u001a\u000203H\u0002J\u0010\u0010]\u001a\u0002032\u0006\u0010^\u001a\u00020\u0017H\u0002J\b\u0010_\u001a\u00020\u0017H\u0002J\u0010\u0010`\u001a\u0002032\u0006\u00104\u001a\u000205H\u0002J\b\u0010a\u001a\u000203H\u0002J\b\u0010b\u001a\u000203H\u0002J\u0010\u0010c\u001a\u0002032\u0006\u0010d\u001a\u000205H\u0002J\b\u0010e\u001a\u000203H\u0016J\u0010\u0010f\u001a\u00020\u00172\u0006\u0010g\u001a\u00020\u0015H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u000e\u001a\u0004\b!\u0010\"R\u0016\u0010$\u001a\n\u0018\u00010%j\u0004\u0018\u0001`&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010)\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u000e\u001a\u0004\b+\u0010,R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000¨\u0006i"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/AIChatActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "Lcom/tmall/campus/ui/adapter/loadState/leading/LeadingLoadStateAdapter$OnLeadingListener;", "()V", "adapter", "Lcom/tmall/campus/assistant/chat/adapter/AIChatMessageAdapter;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "chatRv", "Landroidx/recyclerview/widget/RecyclerView;", "getChatRv", "()Landroidx/recyclerview/widget/RecyclerView;", "chatRv$delegate", "Lkotlin/Lazy;", "chatSendPanel", "Lcom/tmall/campus/assistant/base/view/ChatSendPanelView;", "getChatSendPanel", "()Lcom/tmall/campus/assistant/base/view/ChatSendPanelView;", "chatSendPanel$delegate", "fromPage", "", "isNeedCreateSession", "", "isUserScroll", "keyboardHelper", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "lastScrollBottomTime", "", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "llBackBottom", "Landroid/view/View;", "getLlBackBottom", "()Landroid/view/View;", "llBackBottom$delegate", "pendingScrollRunnable", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "thinkJob", "Lkotlinx/coroutines/Job;", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "getTitleBar", "()Lcom/tmall/campus/ui/widget/CampusTitleBar;", "titleBar$delegate", "totalScrolledDistance", "", "viewModel", "Lcom/tmall/campus/assistant/chat/AIChatViewModel;", "addNewMessage", "", "message", "Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", "adjustBackBottomButtonPosition", "keyboardHeight", "cleanStatus", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "generateComponents", "answer", "chunkInfo", "Lcom/tmall/campus/assistant/chat/bean/AIChatChunkInfo;", "getLayoutId", "getTrackPageName", "hasMessage", "initAdapterHelper", WeexContainerFragment.KEY_INIT_DATA, "initEvents", "initObserver", "initView", "isAllowLoading", "isCanAutoScrollToBottom", "isShouldHideInput", "v", "event", "keyBoardHide", "height", "keyBoardShow", "onLoad", "onNewIntent", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "onResend", "targetQuestion", "position", "onScrollToBottom", "isForce", "onSendMessage", "chatMessage", "Lcom/tmall/campus/assistant/chat/bean/ChatMessage;", "processInitMessage", "processLoadMoreHeaderState", ProtocolConst.KEY_HAS_MORE, "retryLatestMessageIfNeed", "saveQuestionAndStartAsk", "setupAdapterEmptyView", "smoothScrollToBottom", "startAsk", "question", "startWork", "updateLastItem", "payload", "Companion", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAIChatActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIChatActivity.kt\ncom/tmall/campus/assistant/chat/AIChatActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Runnable.kt\nkotlinx/coroutines/RunnableKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,547:1\n1#2:548\n17#3:549\n1549#4:550\n1620#4,3:551\n*S KotlinDebug\n*F\n+ 1 AIChatActivity.kt\ncom/tmall/campus/assistant/chat/AIChatActivity\n*L\n340#1:549\n473#1:550\n473#1:551,3\n*E\n"})
public final class AIChatActivity extends BaseActivity implements SoftKeyBoardHelper.OnSoftKeyBoardChangeListener, LeadingLoadStateAdapter.OnLeadingListener {

    @NotNull
    public static final String thinkingStopped = Resource.getString(R$string.thinking_stopped);
    public AIChatMessageAdapter adapter;
    public QuickAdapterHelper adapterHelper;

    @Nullable
    public String fromPage;
    public boolean isNeedCreateSession;
    public boolean isUserScroll;
    public SoftKeyBoardHelper keyboardHelper;
    public long lastScrollBottomTime;
    public LinearLayoutManager layoutManager;

    @Nullable
    public Runnable pendingScrollRunnable;

    @Nullable
    public Job thinkJob;
    public int totalScrolledDistance;
    public AIChatViewModel viewModel;

    /* JADX INFO: renamed from: chatRv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy chatRv = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$chatRv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RecyclerView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.f71447rv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (RecyclerView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: chatSendPanel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy chatSendPanel = LazyKt__LazyJVMKt.lazy(new Function0<ChatSendPanelView>() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$chatSendPanel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ChatSendPanelView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.chat_send_panel);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ChatSendPanelView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: titleBar$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy titleBar = LazyKt__LazyJVMKt.lazy(new Function0<CampusTitleBar>() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$titleBar$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CampusTitleBar invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.title_bar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (CampusTitleBar) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: llBackBottom$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy llBackBottom = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$llBackBottom$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.ll_back_bottom);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final RecyclerView getChatRv() {
        return (RecyclerView) this.chatRv.getValue();
    }

    public final ChatSendPanelView getChatSendPanel() {
        return (ChatSendPanelView) this.chatSendPanel.getValue();
    }

    public final CampusTitleBar getTitleBar() {
        return (CampusTitleBar) this.titleBar.getValue();
    }

    public final View getLlBackBottom() {
        return (View) this.llBackBottom.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        setLoadingBgColor(R$color.white);
        getTitleBar().setRightIcon(R$drawable.ic_chat_history);
        getTitleBar().setOnRightClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AIChatActivity.initView$lambda$0(this.f$0, view);
            }
        });
        getTitleBar().setRightSecondIcon(R$drawable.ic_create_session);
        getTitleBar().setOnRightSecondClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AIChatActivity.initView$lambda$1(this.f$0, view);
            }
        });
        SoftKeyBoardHelper softKeyBoardHelper = new SoftKeyBoardHelper(this);
        softKeyBoardHelper.setListener(this);
        this.keyboardHelper = softKeyBoardHelper;
        ViewExtensionsKt.gone(getLlBackBottom());
        getLlBackBottom().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AIChatActivity.initView$lambda$3(this.f$0, view);
            }
        });
        this.layoutManager = new LinearLayoutManager(this);
        RecyclerView chatRv = getChatRv();
        LinearLayoutManager linearLayoutManager = this.layoutManager;
        AIChatMessageAdapter aIChatMessageAdapter = null;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            linearLayoutManager = null;
        }
        chatRv.setLayoutManager(linearLayoutManager);
        this.totalScrolledDistance = 0;
        getChatRv().clearOnScrollListeners();
        getChatRv().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.assistant.chat.AIChatActivity.initView.5
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                AIChatMessageAdapter aIChatMessageAdapter2 = null;
                LinearLayoutManager linearLayoutManager2 = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager2 != null) {
                    AIChatMessageAdapter aIChatMessageAdapter3 = AIChatActivity.this.adapter;
                    if (aIChatMessageAdapter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        aIChatMessageAdapter3 = null;
                    }
                    if (aIChatMessageAdapter3.getItemCount() > 0) {
                        boolean z = false;
                        if (dy < 0) {
                            AIChatActivity.this.totalScrolledDistance += Math.abs(dy);
                        } else if (dy > 0) {
                            AIChatActivity aIChatActivity = AIChatActivity.this;
                            aIChatActivity.totalScrolledDistance = Math.max(0, aIChatActivity.totalScrolledDistance - Math.abs(dy));
                        }
                        int iFindLastCompletelyVisibleItemPosition = linearLayoutManager2.findLastCompletelyVisibleItemPosition();
                        AIChatMessageAdapter aIChatMessageAdapter4 = AIChatActivity.this.adapter;
                        if (aIChatMessageAdapter4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        } else {
                            aIChatMessageAdapter2 = aIChatMessageAdapter4;
                        }
                        if (iFindLastCompletelyVisibleItemPosition >= aIChatMessageAdapter2.getItemCount() - 1) {
                            AIChatActivity.this.totalScrolledDistance = 0;
                        }
                        AIChatActivity aIChatActivity2 = AIChatActivity.this;
                        if (aIChatActivity2.totalScrolledDistance >= 500 && AIChatActivity.this.hasMessage()) {
                            z = true;
                        }
                        aIChatActivity2.isUserScroll = z;
                        if (AIChatActivity.this.isUserScroll) {
                            ViewExtensionsKt.visible(AIChatActivity.this.getLlBackBottom());
                        } else {
                            ViewExtensionsKt.gone(AIChatActivity.this.getLlBackBottom());
                        }
                    }
                }
            }
        });
        getChatSendPanel().setOnSendListener(new Function1<ChatMessage, Unit>() { // from class: com.tmall.campus.assistant.chat.AIChatActivity.initView.6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ChatMessage chatMessage) {
                invoke2(chatMessage);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ChatMessage chatMessage) {
                Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
                AIChatActivity.this.onSendMessage(chatMessage);
            }
        });
        getChatSendPanel().setOnStopClickListener(new Function0<Unit>() { // from class: com.tmall.campus.assistant.chat.AIChatActivity.initView.7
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
                AIChatViewModel aIChatViewModel = AIChatActivity.this.viewModel;
                AIChatMessageAdapter aIChatMessageAdapter2 = null;
                if (aIChatViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aIChatViewModel = null;
                }
                aIChatViewModel.cancel();
                Job job = AIChatActivity.this.thinkJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, null, 1, null);
                }
                AIChatActivity.this.thinkJob = null;
                AIChatMessageAdapter aIChatMessageAdapter3 = AIChatActivity.this.adapter;
                if (aIChatMessageAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    aIChatMessageAdapter3 = null;
                }
                AIChatMessageAdapter aIChatMessageAdapter4 = AIChatActivity.this.adapter;
                if (aIChatMessageAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    aIChatMessageAdapter2 = aIChatMessageAdapter4;
                }
                AIChatMessage item = aIChatMessageAdapter3.getItem(aIChatMessageAdapter2.getItemCount() - 1);
                if (item == null || !item.isAnswer()) {
                    AIChatActivity.this.updateLastItem("update_status");
                } else {
                    item.setStatus(MessageStatus.DONE);
                    List<AICardViewComponent> viewComponents = item.getViewComponents();
                    if (viewComponents == null || viewComponents.isEmpty()) {
                        AICardViewComponent aICardViewComponent = new AICardViewComponent(null, null, null, false, 15, null);
                        aICardViewComponent.setText(AIChatActivity.thinkingStopped);
                        item.setViewComponents(CollectionsKt__CollectionsKt.mutableListOf(aICardViewComponent));
                        item.setStopped(true);
                    }
                    AIChatActivity.this.updateLastItem("update_full");
                }
                AIChatActivity.this.getChatSendPanel().hideStopLoading();
                AIChatActivity.this.getChatSendPanel().setEnabled(true);
            }
        });
        AIChatMessageAdapter aIChatMessageAdapter2 = this.adapter;
        if (aIChatMessageAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter2 = null;
        }
        aIChatMessageAdapter2.addOnItemChildClickListener(R$id.iv_copy, new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda4
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AIChatActivity.initView$lambda$6(this.f$0, baseQuickAdapter, view, i);
            }
        });
        AIChatMessageAdapter aIChatMessageAdapter3 = this.adapter;
        if (aIChatMessageAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter3 = null;
        }
        aIChatMessageAdapter3.addOnItemChildClickListener(R$id.iv_retry, new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda5
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AIChatActivity.initView$lambda$7(this.f$0, baseQuickAdapter, view, i);
            }
        });
        AIChatMessageAdapter aIChatMessageAdapter4 = this.adapter;
        if (aIChatMessageAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter4 = null;
        }
        aIChatMessageAdapter4.setOnFollowUpQuestionClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.assistant.chat.AIChatActivity.initView.10
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String question) {
                Intrinsics.checkNotNullParameter(question, "question");
                Logger.INSTANCE.viewClick("page_ai_chat", BlockEnum.AI_FOLLOW_UP_QUESTIONS.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, question));
                AIChatActivity.this.onSendMessage(ChatMessage.INSTANCE.createTextMessage(question));
            }
        });
        AIChatMessageAdapter aIChatMessageAdapter5 = this.adapter;
        if (aIChatMessageAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            aIChatMessageAdapter = aIChatMessageAdapter5;
        }
        aIChatMessageAdapter.addOnItemChildClickListener(R$id.iv_content, new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda6
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AIChatActivity.initView$lambda$8(this.f$0, baseQuickAdapter, view, i);
            }
        });
        setupAdapterEmptyView();
        initObserver();
        initAdapterHelper();
        initEvents();
    }

    public static final void initView$lambda$0(AIChatActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Logger.viewClick$default(Logger.INSTANCE, this$0.getTrackPageName(), BlockEnum.AI_CHAT_HISTORY.getBlock(), null, 4, null);
        DRouter.build("/ai/assistant/history").start(this$0);
    }

    public static final void initView$lambda$1(AIChatActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.hasMessage()) {
            Logger.viewClick$default(Logger.INSTANCE, this$0.getTrackPageName(), BlockEnum.AI_START_NEW_CHAT.getBlock(), null, 4, null);
            DRouter.build("/aiassistant/chat").start(this$0);
        }
    }

    public static final void initView$lambda$3(AIChatActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getChatRv().stopScroll();
        this$0.onScrollToBottom(true);
        this$0.totalScrolledDistance = 0;
        this$0.isUserScroll = false;
        ViewExtensionsKt.gone(this$0.getLlBackBottom());
    }

    public static final void initView$lambda$6(AIChatActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<AICardViewComponent> viewComponents;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "view");
        AIChatMessageAdapter aIChatMessageAdapter = this$0.adapter;
        if (aIChatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter = null;
        }
        AIChatMessage item = aIChatMessageAdapter.getItem(i);
        String strJoinToString$default = (item == null || (viewComponents = item.getViewComponents()) == null) ? null : CollectionsKt___CollectionsKt.joinToString$default(viewComponents, "\n", null, null, 0, null, new Function1<AICardViewComponent, CharSequence>() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$initView$8$text$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull AICardViewComponent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String text = it.getText();
                return text != null ? text : "";
            }
        }, 30, null);
        if (strJoinToString$default != null) {
            if (strJoinToString$default.length() <= 0) {
                strJoinToString$default = null;
            }
            if (strJoinToString$default != null) {
                ClipboardUtil.INSTANCE.copyToClipboard(this$0, strJoinToString$default);
                String string = this$0.getString(R$string.copied);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                ToastUtils.showToast$default(string, 0, 2, null);
            }
        }
    }

    public static final void initView$lambda$7(AIChatActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "view");
        AIChatMessageAdapter aIChatMessageAdapter = this$0.adapter;
        AIChatMessageAdapter aIChatMessageAdapter2 = null;
        if (aIChatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter = null;
        }
        AIChatMessage item = aIChatMessageAdapter.getItem(i);
        if (item == null) {
            return;
        }
        AIChatMessage targetQuestion = item.getTargetQuestion();
        if (targetQuestion == null) {
            AIChatMessageAdapter aIChatMessageAdapter3 = this$0.adapter;
            if (aIChatMessageAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                aIChatMessageAdapter3 = null;
            }
            targetQuestion = aIChatMessageAdapter3.getItem(i - 1);
            if (targetQuestion == null) {
                return;
            }
        }
        AIChatMessageAdapter aIChatMessageAdapter4 = this$0.adapter;
        if (aIChatMessageAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            aIChatMessageAdapter2 = aIChatMessageAdapter4;
        }
        aIChatMessageAdapter2.removeAt(i);
        this$0.onResend(targetQuestion, i);
    }

    public static final void initView$lambda$8(AIChatActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "view");
        AIChatMessageAdapter aIChatMessageAdapter = this$0.adapter;
        if (aIChatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter = null;
        }
        AIChatMessage item = aIChatMessageAdapter.getItem(i);
        if (item == null) {
            return;
        }
        String imageLocalPath = item.getImageLocalPath();
        if (imageLocalPath == null && (imageLocalPath = item.getImageUrl()) == null) {
            return;
        }
        PhotoPreviewUtil.previewPicture$default(PhotoPreviewUtil.INSTANCE, this$0, 0, CollectionsKt__CollectionsJVMKt.listOf(imageLocalPath), false, null, 16, null);
    }

    public final void initEvents() {
        LiveEventBus.Bus.observe$default(LiveEventBus.INSTANCE.m78653on(SessionDeleteEvent.class), this, null, false, new Observer() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIChatActivity.initEvents$lambda$9(this.f$0, (SessionDeleteEvent) obj);
            }
        }, 6, null);
    }

    public static final void initEvents$lambda$9(AIChatActivity this$0, SessionDeleteEvent sessionDeleteEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AIChatViewModel aIChatViewModel = this$0.viewModel;
        if (aIChatViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aIChatViewModel = null;
        }
        Intrinsics.checkNotNull(sessionDeleteEvent);
        if (aIChatViewModel.onSessionDeleted(sessionDeleteEvent)) {
            this$0.setIntent(new Intent());
            this$0.cleanStatus();
            this$0.initFlow();
        }
    }

    public final void onResend(AIChatMessage targetQuestion, int position) {
        targetQuestion.markResend();
        startAsk(targetQuestion);
    }

    public final void setupAdapterEmptyView() {
        AIChatGuideView aIChatGuideView = new AIChatGuideView(this.fromPage, this, null, 0, 12, null);
        aIChatGuideView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        aIChatGuideView.setOnSendMessage(new Function2<ChatMessage, TopicInfo, Unit>() { // from class: com.tmall.campus.assistant.chat.AIChatActivity.setupAdapterEmptyView.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(ChatMessage chatMessage, TopicInfo topicInfo) {
                invoke2(chatMessage, topicInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ChatMessage message, @NotNull TopicInfo question) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(question, "question");
                Logger.INSTANCE.viewClick(AIChatActivity.this.getTrackPageName(), BlockEnum.AI_RECOMMENDED_QUESTIONS.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, question));
                AIChatActivity.this.onSendMessage(message);
            }
        });
        AIChatMessageAdapter aIChatMessageAdapter = this.adapter;
        AIChatMessageAdapter aIChatMessageAdapter2 = null;
        if (aIChatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter = null;
        }
        aIChatMessageAdapter.setStateView(aIChatGuideView);
        AIChatMessageAdapter aIChatMessageAdapter3 = this.adapter;
        if (aIChatMessageAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            aIChatMessageAdapter2 = aIChatMessageAdapter3;
        }
        aIChatMessageAdapter2.setStateViewEnable(false);
        AITopicsProvider aITopicsProvider = AITopicsProvider.INSTANCE;
        aITopicsProvider.getTopicLiveData().removeObservers(this);
        LiveData<AITopicResponse> topicLiveData = aITopicsProvider.getTopicLiveData();
        final Function1<AITopicResponse, Unit> function1 = new Function1<AITopicResponse, Unit>() { // from class: com.tmall.campus.assistant.chat.AIChatActivity.setupAdapterEmptyView.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AITopicResponse aITopicResponse) {
                invoke2(aITopicResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable AITopicResponse aITopicResponse) {
                if (aITopicResponse == null) {
                    return;
                }
                AIChatMessageAdapter aIChatMessageAdapter4 = AIChatActivity.this.adapter;
                if (aIChatMessageAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    aIChatMessageAdapter4 = null;
                }
                View stateView = aIChatMessageAdapter4.getStateView();
                AIChatGuideView aIChatGuideView2 = stateView instanceof AIChatGuideView ? (AIChatGuideView) stateView : null;
                if (aIChatGuideView2 != null) {
                    aIChatGuideView2.bindTopicResponse(aITopicResponse);
                }
            }
        };
        topicLiveData.observe(this, new Observer() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIChatActivity.setupAdapterEmptyView$lambda$10(function1, obj);
            }
        });
        aITopicsProvider.refreshIfEmpty();
    }

    public static final void setupAdapterEmptyView$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void onSendMessage(ChatMessage chatMessage) {
        String text = chatMessage.getText();
        AIChatViewModel aIChatViewModel = null;
        if (chatMessage.hasImage()) {
            getChatSendPanel().setEnabled(false);
            AIChatViewModel aIChatViewModel2 = this.viewModel;
            if (aIChatViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aIChatViewModel2 = null;
            }
            saveQuestionAndStartAsk(aIChatViewModel2.createImageMessage(text, chatMessage.getImageOssKey(), chatMessage.getImagePath(), Integer.valueOf(chatMessage.getImageWidth()), Integer.valueOf(chatMessage.getImageHeight())));
            return;
        }
        if (text == null || text.length() == 0) {
            return;
        }
        AIChatViewModel aIChatViewModel3 = this.viewModel;
        if (aIChatViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            aIChatViewModel = aIChatViewModel3;
        }
        saveQuestionAndStartAsk(aIChatViewModel.createUserMessage(text));
    }

    public static final void initObserver$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void initObserver() {
        AIChatViewModel aIChatViewModel = this.viewModel;
        AIChatViewModel aIChatViewModel2 = null;
        if (aIChatViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aIChatViewModel = null;
        }
        MutableLiveData<Boolean> mutableLiveDataIsOutputting = aIChatViewModel.isOutputting();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.assistant.chat.AIChatActivity.initObserver.1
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
                    AIChatActivity.this.getChatSendPanel().setEnabled(false);
                    AIChatActivity.this.getChatSendPanel().showStopLoading();
                    AIChatActivity.this.isUserScroll = false;
                    AIChatActivity.this.totalScrolledDistance = 0;
                    return;
                }
                AIChatActivity.this.isUserScroll = false;
                AIChatActivity.this.totalScrolledDistance = 0;
                AIChatActivity.this.getChatSendPanel().setEnabled(true);
                AIChatActivity.this.getChatSendPanel().hideStopLoading();
            }
        };
        mutableLiveDataIsOutputting.observe(this, new Observer() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIChatActivity.initObserver$lambda$11(function1, obj);
            }
        });
        AIChatViewModel aIChatViewModel3 = this.viewModel;
        if (aIChatViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aIChatViewModel3 = null;
        }
        MutableLiveData<Boolean> mutableLiveDataIsLoading = aIChatViewModel3.isLoading();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.assistant.chat.AIChatActivity.initObserver.2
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
                    AIChatActivity.this.showLoading();
                } else {
                    AIChatActivity.this.hideLoading();
                }
            }
        };
        mutableLiveDataIsLoading.observe(this, new Observer() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda11
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIChatActivity.initObserver$lambda$12(function12, obj);
            }
        });
        AIChatViewModel aIChatViewModel4 = this.viewModel;
        if (aIChatViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aIChatViewModel4 = null;
        }
        MutableLiveData<List<AIChatMessage>> messageList = aIChatViewModel4.getMessageList();
        final C213673 c213673 = new C213673();
        messageList.observe(this, new Observer() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda12
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIChatActivity.initObserver$lambda$13(c213673, obj);
            }
        });
        AIChatViewModel aIChatViewModel5 = this.viewModel;
        if (aIChatViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            aIChatViewModel2 = aIChatViewModel5;
        }
        MutableLiveData<Boolean> hasMoreLiveData = aIChatViewModel2.getHasMoreLiveData();
        final Function1<Boolean, Unit> function13 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.assistant.chat.AIChatActivity.initObserver.4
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
                AIChatActivity aIChatActivity = AIChatActivity.this;
                Intrinsics.checkNotNull(bool);
                aIChatActivity.processLoadMoreHeaderState(bool.booleanValue());
            }
        };
        hasMoreLiveData.observe(this, new Observer() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda13
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIChatActivity.initObserver$lambda$14(function13, obj);
            }
        });
    }

    public static final void initObserver$lambda$12(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.chat.AIChatActivity$initObserver$3 */
    /* JADX INFO: compiled from: AIChatActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, m86443d2 = {"<anonymous>", "", AdvanceSetting.NETWORK_TYPE, "", "Lcom/tmall/campus/assistant/chat/bean/AIChatMessage;", "kotlin.jvm.PlatformType", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C213673 extends Lambda implements Function1<List<? extends AIChatMessage>, Unit> {
        public C213673() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends AIChatMessage> list) {
            invoke2((List<AIChatMessage>) list);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<AIChatMessage> list) {
            AIChatMessageAdapter aIChatMessageAdapter = AIChatActivity.this.adapter;
            AIChatMessageAdapter aIChatMessageAdapter2 = null;
            if (aIChatMessageAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                aIChatMessageAdapter = null;
            }
            aIChatMessageAdapter.setStateViewEnable(true);
            if (list != null) {
                final AIChatActivity aIChatActivity = AIChatActivity.this;
                AIChatMessageAdapter aIChatMessageAdapter3 = aIChatActivity.adapter;
                if (aIChatMessageAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    aIChatMessageAdapter3 = null;
                }
                if (aIChatMessageAdapter3.getItems().isEmpty()) {
                    AIChatMessageAdapter aIChatMessageAdapter4 = aIChatActivity.adapter;
                    if (aIChatMessageAdapter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        aIChatMessageAdapter2 = aIChatMessageAdapter4;
                    }
                    aIChatMessageAdapter2.submitList(list);
                    aIChatActivity.getChatRv().post(new Runnable() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$initObserver$3$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            AIChatActivity.C213673.invoke$lambda$1$lambda$0(aIChatActivity);
                        }
                    });
                } else {
                    AIChatMessageAdapter aIChatMessageAdapter5 = aIChatActivity.adapter;
                    if (aIChatMessageAdapter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        aIChatMessageAdapter2 = aIChatMessageAdapter5;
                    }
                    aIChatMessageAdapter2.addAll(0, list);
                }
                aIChatActivity.retryLatestMessageIfNeed();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$1$lambda$0(AIChatActivity this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.onScrollToBottom(true);
        }
    }

    public static final void initObserver$lambda$13(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void initObserver$lambda$14(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void processLoadMoreHeaderState(boolean hasMore) {
        QuickAdapterHelper quickAdapterHelper = null;
        if (!hasMore) {
            QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
            if (quickAdapterHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            } else {
                quickAdapterHelper = quickAdapterHelper2;
            }
            quickAdapterHelper.setLeadingLoadState(LoadState.None.INSTANCE);
            return;
        }
        QuickAdapterHelper quickAdapterHelper3 = this.adapterHelper;
        if (quickAdapterHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper3;
        }
        quickAdapterHelper.setLeadingLoadState(new LoadState.NotLoading(false));
    }

    public final void initAdapterHelper() {
        AIChatMessageAdapter aIChatMessageAdapter = this.adapter;
        QuickAdapterHelper quickAdapterHelper = null;
        if (aIChatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter = null;
        }
        this.adapterHelper = new QuickAdapterHelper.Builder(aIChatMessageAdapter).setLeadingLoadStateAdapter(this).build();
        RecyclerView chatRv = getChatRv();
        QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
        if (quickAdapterHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper2;
        }
        chatRv.setAdapter(quickAdapterHelper.getMAdapter());
    }

    public final boolean retryLatestMessageIfNeed() {
        return getChatRv().post(new Runnable() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                AIChatActivity.retryLatestMessageIfNeed$lambda$17(this.f$0);
            }
        });
    }

    public static final void retryLatestMessageIfNeed$lambda$17(AIChatActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AIChatMessageAdapter aIChatMessageAdapter = this$0.adapter;
        AIChatMessageAdapter aIChatMessageAdapter2 = null;
        if (aIChatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter = null;
        }
        AIChatMessageAdapter aIChatMessageAdapter3 = this$0.adapter;
        if (aIChatMessageAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter3 = null;
        }
        AIChatMessage item = aIChatMessageAdapter.getItem(aIChatMessageAdapter3.getItemCount() - 1);
        if (item == null || item.isAnswer()) {
            return;
        }
        AIChatViewModel aIChatViewModel = this$0.viewModel;
        if (aIChatViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aIChatViewModel = null;
        }
        AIChatMessage aIChatMessageCreateAssistantMessage = aIChatViewModel.createAssistantMessage("", item);
        aIChatMessageCreateAssistantMessage.setStatus(MessageStatus.DONE);
        aIChatMessageCreateAssistantMessage.setStopped(true);
        AICardViewComponent aICardViewComponent = new AICardViewComponent(null, null, null, false, 15, null);
        aICardViewComponent.setText(thinkingStopped);
        Unit unit = Unit.INSTANCE;
        aIChatMessageCreateAssistantMessage.setViewComponents(CollectionsKt__CollectionsKt.mutableListOf(aICardViewComponent));
        AIChatMessageAdapter aIChatMessageAdapter4 = this$0.adapter;
        if (aIChatMessageAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            aIChatMessageAdapter2 = aIChatMessageAdapter4;
        }
        aIChatMessageAdapter2.add(aIChatMessageCreateAssistantMessage);
    }

    public final boolean isCanAutoScrollToBottom() {
        if (!this.isUserScroll) {
            AIChatMessageAdapter aIChatMessageAdapter = this.adapter;
            if (aIChatMessageAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                aIChatMessageAdapter = null;
            }
            if (aIChatMessageAdapter.getItemCount() > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean hasMessage() {
        AIChatMessageAdapter aIChatMessageAdapter = this.adapter;
        if (aIChatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter = null;
        }
        return !aIChatMessageAdapter.getItems().isEmpty();
    }

    public final void smoothScrollToBottom() {
        if (isCanAutoScrollToBottom()) {
            if (System.currentTimeMillis() - this.lastScrollBottomTime <= 100) {
                Runnable runnable = this.pendingScrollRunnable;
                if (runnable != null) {
                    getChatRv().removeCallbacks(runnable);
                }
                Runnable runnable2 = new Runnable() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$smoothScrollToBottom$$inlined$Runnable$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AIChatActivity.onScrollToBottom$default(this.this$0, false, 1, null);
                    }
                };
                getChatRv().postDelayed(runnable2, 100L);
                this.pendingScrollRunnable = runnable2;
                return;
            }
            getChatRv().post(new Runnable() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AIChatActivity.smoothScrollToBottom$lambda$21(this.f$0);
                }
            });
        }
    }

    public static final void smoothScrollToBottom$lambda$21(AIChatActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        onScrollToBottom$default(this$0, false, 1, null);
    }

    public static /* synthetic */ void onScrollToBottom$default(AIChatActivity aIChatActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        aIChatActivity.onScrollToBottom(z);
    }

    public final void onScrollToBottom(boolean isForce) {
        if (isForce || isCanAutoScrollToBottom()) {
            LinearLayoutManager linearLayoutManager = this.layoutManager;
            AIChatMessageAdapter aIChatMessageAdapter = null;
            if (linearLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                linearLayoutManager = null;
            }
            AIChatMessageAdapter aIChatMessageAdapter2 = this.adapter;
            if (aIChatMessageAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                aIChatMessageAdapter = aIChatMessageAdapter2;
            }
            linearLayoutManager.scrollToPositionWithOffset(aIChatMessageAdapter.getItemCount() - 1, C4913q.f15309o);
            this.lastScrollBottomTime = System.currentTimeMillis();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        String stringExtra = getIntent().getStringExtra(ChannelProtocol.SessionId);
        this.isNeedCreateSession = stringExtra == null || stringExtra.length() == 0;
        this.fromPage = getIntent().getStringExtra("fromPage");
        AIChatViewModel aIChatViewModel = (AIChatViewModel) new ViewModelProvider(this).get(AIChatViewModel.class);
        this.viewModel = aIChatViewModel;
        AIChatViewModel aIChatViewModel2 = null;
        if (aIChatViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aIChatViewModel = null;
        }
        aIChatViewModel.reset();
        AIChatViewModel aIChatViewModel3 = this.viewModel;
        if (aIChatViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            aIChatViewModel2 = aIChatViewModel3;
        }
        aIChatViewModel2.bindSessionId(stringExtra);
        this.adapter = new AIChatMessageAdapter(this);
        processInitMessage();
    }

    public final void processInitMessage() {
        try {
            ChatMessage chatMessage = (ChatMessage) getIntent().getParcelableExtra("initialMessage");
            String stringExtra = getIntent().getStringExtra("text");
            AIChatViewModel aIChatViewModel = null;
            if (chatMessage == null || (!chatMessage.hasText() && !chatMessage.hasImage())) {
                if (stringExtra != null && stringExtra.length() != 0) {
                    String strDecode = URLDecoder.decode(stringExtra, "UTF-8");
                    String stringExtra2 = getIntent().getStringExtra(MediationConstant.KEY_EXTRA_INFO);
                    String strDecode2 = stringExtra2 != null ? URLDecoder.decode(stringExtra2, "UTF-8") : null;
                    AIChatViewModel aIChatViewModel2 = this.viewModel;
                    if (aIChatViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        aIChatViewModel2 = null;
                    }
                    aIChatViewModel2.setInitializeExtraInfo(strDecode2);
                    AIChatViewModel aIChatViewModel3 = this.viewModel;
                    if (aIChatViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        aIChatViewModel = aIChatViewModel3;
                    }
                    saveQuestionAndStartAsk(aIChatViewModel.createTextMessage(strDecode, strDecode2));
                    return;
                }
                return;
            }
            AIChatViewModel aIChatViewModel4 = this.viewModel;
            if (aIChatViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aIChatViewModel4 = null;
            }
            saveQuestionAndStartAsk(aIChatViewModel4.createImageMessage(chatMessage != null ? chatMessage.getText() : null, chatMessage != null ? chatMessage.getImageOssKey() : null, chatMessage != null ? chatMessage.getImagePath() : null, chatMessage != null ? Integer.valueOf(chatMessage.getImageWidth()) : null, chatMessage != null ? Integer.valueOf(chatMessage.getImageHeight()) : null));
        } catch (Exception e) {
            AIChatLogger.INSTANCE.m78652e("processInitMessage error: " + e.getMessage());
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        cleanStatus();
        initFlow();
    }

    public final void cleanStatus() {
        Job job = this.thinkJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.thinkJob = null;
        this.isUserScroll = false;
        this.totalScrolledDistance = 0;
        Runnable runnable = this.pendingScrollRunnable;
        if (runnable != null) {
            getChatRv().removeCallbacks(runnable);
        }
        this.pendingScrollRunnable = null;
        this.lastScrollBottomTime = 0L;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        AIChatMessageAdapter aIChatMessageAdapter = null;
        AIChatViewModel aIChatViewModel = null;
        if (!this.isNeedCreateSession) {
            AIChatViewModel aIChatViewModel2 = this.viewModel;
            if (aIChatViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                aIChatViewModel = aIChatViewModel2;
            }
            aIChatViewModel.getChatDetail();
            return;
        }
        AIChatMessageAdapter aIChatMessageAdapter2 = this.adapter;
        if (aIChatMessageAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            aIChatMessageAdapter = aIChatMessageAdapter2;
        }
        aIChatMessageAdapter.setStateViewEnable(true);
    }

    public final void saveQuestionAndStartAsk(AIChatMessage message) {
        addNewMessage(message);
        startAsk(message);
    }

    public final void addNewMessage(AIChatMessage message) {
        AIChatMessageAdapter aIChatMessageAdapter = this.adapter;
        AIChatMessageAdapter aIChatMessageAdapter2 = null;
        if (aIChatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter = null;
        }
        aIChatMessageAdapter.add(message);
        AIChatMessageAdapter aIChatMessageAdapter3 = this.adapter;
        if (aIChatMessageAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter3 = null;
        }
        if (aIChatMessageAdapter3.getItemCount() >= 2) {
            AIChatMessageAdapter aIChatMessageAdapter4 = this.adapter;
            if (aIChatMessageAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                aIChatMessageAdapter4 = null;
            }
            AIChatMessageAdapter aIChatMessageAdapter5 = this.adapter;
            if (aIChatMessageAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                aIChatMessageAdapter2 = aIChatMessageAdapter5;
            }
            aIChatMessageAdapter4.notifyItemChanged(aIChatMessageAdapter2.getItemCount() - 2, "update_status");
        }
        smoothScrollToBottom();
    }

    public final void startAsk(AIChatMessage question) {
        Job job = this.thinkJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        AIChatViewModel aIChatViewModel = this.viewModel;
        if (aIChatViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aIChatViewModel = null;
        }
        aIChatViewModel.cancel();
        AIChatViewModel aIChatViewModel2 = this.viewModel;
        if (aIChatViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aIChatViewModel2 = null;
        }
        AIChatMessage aIChatMessageCreateAssistantMessage = aIChatViewModel2.createAssistantMessage("", question);
        aIChatMessageCreateAssistantMessage.setStatus(MessageStatus.THINKING);
        addNewMessage(aIChatMessageCreateAssistantMessage);
        this.thinkJob = CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C213751(question, aIChatMessageCreateAssistantMessage, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.chat.AIChatActivity$startAsk$1 */
    /* JADX INFO: compiled from: AIChatActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.chat.AIChatActivity$startAsk$1", m86453f = "AIChatActivity.kt", m86454i = {}, m86455l = {442}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C213751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AIChatMessage $answer;
        final /* synthetic */ AIChatMessage $question;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C213751(AIChatMessage aIChatMessage, AIChatMessage aIChatMessage2, Continuation<? super C213751> continuation) {
            super(2, continuation);
            this.$question = aIChatMessage;
            this.$answer = aIChatMessage2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AIChatActivity.this.new C213751(this.$question, this.$answer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AIChatViewModel aIChatViewModel = AIChatActivity.this.viewModel;
                if (aIChatViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aIChatViewModel = null;
                }
                Flow<AIChatChunkInfo> flowSendMessage = aIChatViewModel.sendMessage(this.$question);
                final AIChatMessage aIChatMessage = this.$answer;
                final AIChatActivity aIChatActivity = AIChatActivity.this;
                FlowCollector<? super AIChatChunkInfo> flowCollector = new FlowCollector() { // from class: com.tmall.campus.assistant.chat.AIChatActivity.startAsk.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AIChatChunkInfo) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull AIChatChunkInfo aIChatChunkInfo, @NotNull Continuation<? super Unit> continuation) {
                        MessageStatus messageStatus;
                        if (!aIChatChunkInfo.isSuccess()) {
                            messageStatus = MessageStatus.FAIL;
                        } else if (aIChatChunkInfo.getDone()) {
                            List<AICardViewComponent> viewComponents = aIChatMessage.getViewComponents();
                            AICardViewComponent aICardViewComponent = null;
                            if (viewComponents != null) {
                                Iterator<T> it = viewComponents.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    T next = it.next();
                                    AICardViewComponent aICardViewComponent2 = (AICardViewComponent) next;
                                    if (aICardViewComponent2.isText()) {
                                        String text = aICardViewComponent2.getText();
                                        String string = text != null ? StringsKt__StringsKt.trim((CharSequence) text).toString() : null;
                                        if (string != null && string.length() != 0) {
                                            aICardViewComponent = next;
                                            break;
                                        }
                                    }
                                }
                                aICardViewComponent = aICardViewComponent;
                            }
                            messageStatus = aICardViewComponent != null ? MessageStatus.DONE : MessageStatus.FAIL;
                        } else {
                            messageStatus = MessageStatus.OUTPUTTING;
                        }
                        List<String> followUpQuestions = aIChatChunkInfo.getFollowUpQuestions();
                        if (followUpQuestions != null && !followUpQuestions.isEmpty()) {
                            aIChatMessage.setFollowUpQuestions(CollectionsKt___CollectionsKt.filterNotNull(aIChatChunkInfo.getFollowUpQuestions()));
                        }
                        List<AICardDataComponent> cards = aIChatChunkInfo.getCards();
                        boolean z = (cards != null && (cards.isEmpty() ^ true)) || StringsKt__StringsKt.trim((CharSequence) aIChatChunkInfo.getContent()).toString().length() > 0;
                        boolean z2 = aIChatMessage.getStatus() != messageStatus;
                        aIChatMessage.setStatus(messageStatus);
                        String strGenerateComponents = aIChatActivity.generateComponents(aIChatMessage, aIChatChunkInfo);
                        if (z2) {
                            aIChatActivity.updateLastItem("update_status");
                        }
                        if (z && strGenerateComponents != null && strGenerateComponents.length() != 0) {
                            aIChatActivity.updateLastItem(strGenerateComponents);
                        }
                        if (z2 || z) {
                            aIChatActivity.smoothScrollToBottom();
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowSendMessage.collect(flowCollector, this) == coroutine_suspended) {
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

    public final boolean updateLastItem(final String payload) {
        return getChatRv().post(new Runnable() { // from class: com.tmall.campus.assistant.chat.AIChatActivity$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                AIChatActivity.updateLastItem$lambda$24(this.f$0, payload);
            }
        });
    }

    public static final void updateLastItem$lambda$24(AIChatActivity this$0, String payload) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(payload, "$payload");
        AIChatMessageAdapter aIChatMessageAdapter = this$0.adapter;
        AIChatMessageAdapter aIChatMessageAdapter2 = null;
        if (aIChatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            aIChatMessageAdapter = null;
        }
        AIChatMessageAdapter aIChatMessageAdapter3 = this$0.adapter;
        if (aIChatMessageAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            aIChatMessageAdapter2 = aIChatMessageAdapter3;
        }
        aIChatMessageAdapter.notifyItemChanged(aIChatMessageAdapter2.getItemCount() - 1, payload);
    }

    public final String generateComponents(AIChatMessage answer, AIChatChunkInfo chunkInfo) {
        List<AICardViewComponent> viewComponents = answer.getViewComponents();
        if (viewComponents == null) {
            viewComponents = new ArrayList<>();
        }
        List<AICardDataComponent> cards = chunkInfo.getCards();
        if (cards != null) {
            List<AICardDataComponent> list = cards;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new AICardViewComponent(null, (AICardDataComponent) it.next(), null, false, 13, null));
            }
            viewComponents.addAll(arrayList);
        }
        String string = StringsKt__StringsKt.trim((CharSequence) chunkInfo.getContent()).toString();
        if (string == null || string.length() == 0) {
            return null;
        }
        AICardViewComponent aICardViewComponent = (AICardViewComponent) CollectionsKt___CollectionsKt.lastOrNull((List) viewComponents);
        if (aICardViewComponent != null && aICardViewComponent.isText()) {
            aICardViewComponent.setText(aICardViewComponent.getText() + chunkInfo.getContent());
            aICardViewComponent.getStreaming().postValue(aICardViewComponent.getText());
            return null;
        }
        AICardViewComponent aICardViewComponent2 = new AICardViewComponent(null, null, null, false, 15, null);
        aICardViewComponent2.setText(chunkInfo.getContent());
        aICardViewComponent2.getStreaming().postValue(chunkInfo.getContent());
        viewComponents.add(aICardViewComponent2);
        answer.setViewComponents(viewComponents);
        return "update_full";
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev) {
        if (ev != null && ev.getAction() == 0 && isShouldHideInput(getCurrentFocus(), ev)) {
            getChatSendPanel().hideAttachmentSelectorIfVisible();
            getChatSendPanel().hideKeyboard();
        }
        return super.dispatchTouchEvent(ev);
    }

    private final boolean isShouldHideInput(View v, MotionEvent event) {
        ViewPositionUtils viewPositionUtils = ViewPositionUtils.INSTANCE;
        return (viewPositionUtils.isClickInView(getChatSendPanel(), event) || viewPositionUtils.isClickInView(getLlBackBottom(), event)) ? false : true;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_ai_chat;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_ai_chat";
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
        smoothScrollToBottom();
        adjustBackBottomButtonPosition(height);
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
        smoothScrollToBottom();
        adjustBackBottomButtonPosition(0);
        getChatSendPanel().clearInputFocus();
    }

    public final void adjustBackBottomButtonPosition(int keyboardHeight) {
        ViewGroup.LayoutParams layoutParams = getLlBackBottom().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (keyboardHeight > 0) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = getResources().getDimensionPixelSize(R$dimen.dp_76) + getResources().getDimensionPixelSize(R$dimen.dp_26);
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = getResources().getDimensionPixelSize(R$dimen.dp_76);
        }
        getLlBackBottom().setLayoutParams(layoutParams2);
    }

    @Override // com.tmall.campus.ui.adapter.loadState.leading.LeadingLoadStateAdapter.OnLeadingListener
    public void onLoad() {
        AIChatViewModel aIChatViewModel = this.viewModel;
        if (aIChatViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aIChatViewModel = null;
        }
        aIChatViewModel.loadMore();
    }

    @Override // com.tmall.campus.ui.adapter.loadState.leading.LeadingLoadStateAdapter.OnLeadingListener
    public boolean isAllowLoading() {
        AIChatViewModel aIChatViewModel = this.viewModel;
        AIChatViewModel aIChatViewModel2 = null;
        if (aIChatViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aIChatViewModel = null;
        }
        Boolean value = aIChatViewModel.isLoading().getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            AIChatViewModel aIChatViewModel3 = this.viewModel;
            if (aIChatViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                aIChatViewModel2 = aIChatViewModel3;
            }
            if (!Intrinsics.areEqual(aIChatViewModel2.isOutputting().getValue(), bool)) {
                return true;
            }
        }
        return false;
    }
}
