package com.tmall.campus.messager.system;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SystemMessageActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/chat/system")
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001'B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u001fH\u0016J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u001fH\u0016J\b\u0010%\u001a\u00020\u001fH\u0016J\b\u0010&\u001a\u00020\u001fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/messager/system/SystemMessageActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "()V", "adapter", "Lcom/tmall/campus/messager/system/SystemMessageAdapter;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "chatRv", "Landroidx/recyclerview/widget/RecyclerView;", "getChatRv", "()Landroidx/recyclerview/widget/RecyclerView;", "chatRv$delegate", "Lkotlin/Lazy;", "conv", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "getTitleBar", "()Lcom/tmall/campus/ui/widget/CampusTitleBar;", "titleBar$delegate", "viewModel", "Lcom/tmall/campus/messager/system/SystemViewModel;", "getViewModel", "()Lcom/tmall/campus/messager/system/SystemViewModel;", "viewModel$delegate", "getLayoutId", "", "getTrackPageName", "", WeexContainerFragment.KEY_INIT_DATA, "", "initTitleBar", "initView", "isAllowLoading", "", "onFailRetry", "onLoad", "startWork", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SystemMessageActivity extends BaseActivity implements TrailingLoadStateAdapter.OnTrailingListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public SystemMessageAdapter adapter;
    public QuickAdapterHelper adapterHelper;

    @Nullable
    public AIMConversation conv;

    /* JADX INFO: renamed from: titleBar$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy titleBar = LazyKt__LazyJVMKt.lazy(new Function0<CampusTitleBar>() { // from class: com.tmall.campus.messager.system.SystemMessageActivity$titleBar$2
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

    /* JADX INFO: renamed from: chatRv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy chatRv = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.messager.system.SystemMessageActivity$chatRv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RecyclerView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.chat_rv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (RecyclerView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<SystemViewModel>() { // from class: com.tmall.campus.messager.system.SystemMessageActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SystemViewModel invoke() {
            return (SystemViewModel) new ViewModelProvider(this.this$0).get(SystemViewModel.class);
        }
    });

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return true;
    }

    private final CampusTitleBar getTitleBar() {
        return (CampusTitleBar) this.titleBar.getValue();
    }

    private final RecyclerView getChatRv() {
        return (RecyclerView) this.chatRv.getValue();
    }

    public final SystemViewModel getViewModel() {
        return (SystemViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: SystemMessageActivity.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/messager/system/SystemMessageActivity$Companion;", "", "()V", "KEY_SESSION", "", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "conv", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context, @NotNull AIMConversation conv) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(conv, "conv");
            ((Request) DRouter.build("/chat/system").putExtra("session", conv)).start(context);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_system_message;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        super.initData();
        Serializable serializableExtra = getIntent().getSerializableExtra("session");
        this.conv = serializableExtra instanceof AIMConversation ? (AIMConversation) serializableExtra : null;
        this.adapter = new SystemMessageAdapter();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        initTitleBar();
        getChatRv().setLayoutManager(new LinearLayoutManager(this));
        SystemMessageAdapter systemMessageAdapter = this.adapter;
        QuickAdapterHelper quickAdapterHelper = null;
        if (systemMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            systemMessageAdapter = null;
        }
        this.adapterHelper = new QuickAdapterHelper.Builder(systemMessageAdapter).setTrailingLoadStateAdapter(this).build();
        RecyclerView chatRv = getChatRv();
        QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
        if (quickAdapterHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper2;
        }
        chatRv.setAdapter(quickAdapterHelper.getMAdapter());
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        super.startWork();
        getViewModel().bindSession(this.conv);
        SystemViewModel viewModel = getViewModel();
        SystemMessageAdapter systemMessageAdapter = this.adapter;
        if (systemMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            systemMessageAdapter = null;
        }
        viewModel.bindAdapter(systemMessageAdapter);
        MutableLiveData<Boolean> hasMoreLiveData = getViewModel().getHasMoreLiveData();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.messager.system.SystemMessageActivity.startWork.1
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
                QuickAdapterHelper quickAdapterHelper = null;
                if (!bool.booleanValue()) {
                    QuickAdapterHelper quickAdapterHelper2 = SystemMessageActivity.this.adapterHelper;
                    if (quickAdapterHelper2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                    } else {
                        quickAdapterHelper = quickAdapterHelper2;
                    }
                    quickAdapterHelper.setTrailingLoadState(LoadState.None.INSTANCE);
                    return;
                }
                QuickAdapterHelper quickAdapterHelper3 = SystemMessageActivity.this.adapterHelper;
                if (quickAdapterHelper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
                } else {
                    quickAdapterHelper = quickAdapterHelper3;
                }
                quickAdapterHelper.setTrailingLoadState(new LoadState.NotLoading(!bool.booleanValue()));
            }
        };
        hasMoreLiveData.observe(this, new Observer() { // from class: com.tmall.campus.messager.system.SystemMessageActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SystemMessageActivity.startWork$lambda$0(function1, obj);
            }
        });
        getViewModel().loadFirstPage();
        getViewModel().registerMessageListeners();
    }

    public static final void startWork$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initTitleBar() {
        getTitleBar().setOnLeftClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.system.SystemMessageActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SystemMessageActivity.initTitleBar$lambda$1(this.f$0, view);
            }
        });
    }

    public static final void initTitleBar$lambda$1(SystemMessageActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_zdzmessage_notice";
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onLoad() {
        getViewModel().loadMore();
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onFailRetry() {
        getViewModel().loadMore();
    }
}
