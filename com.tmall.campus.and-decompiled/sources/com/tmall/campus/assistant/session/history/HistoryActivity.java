package com.tmall.campus.assistant.session.history;

import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.session.history.HistoryActivity;
import com.tmall.campus.assistant.session.history.adapter.HistoryAdapter;
import com.tmall.campus.assistant.session.history.adapter.HistoryItemTouchHelperCallback;
import com.tmall.campus.assistant.session.history.bean.HistoryItem;
import com.tmall.campus.assistant.session.history.bean.HistoryListItem;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.CustomTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HistoryActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/ai/assistant/history")
@Metadata(m86442d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0013H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0013H\u0002J\b\u0010 \u001a\u00020\u0013H\u0002J\u0018\u0010!\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u0018H\u0002J\b\u0010#\u001a\u00020\u0013H\u0016J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010%\u001a\u00020\u0013H\u0016J\b\u0010&\u001a\u00020\u0013H\u0016J\b\u0010'\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/assistant/session/history/HistoryActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "()V", "adapter", "Lcom/tmall/campus/assistant/session/history/adapter/HistoryAdapter;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "itemTouchHelper", "Landroidx/recyclerview/widget/ItemTouchHelper;", "itemTouchHelperCallback", "Lcom/tmall/campus/assistant/session/history/adapter/HistoryItemTouchHelperCallback;", "rvHistory", "Landroidx/recyclerview/widget/RecyclerView;", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "viewModel", "Lcom/tmall/campus/assistant/session/history/HistoryViewModel;", "clearAllHistory", "", "deleteHistoryItem", "historyItem", "Lcom/tmall/campus/assistant/session/history/bean/HistoryItem;", "getLayoutId", "", "getTrackPageName", "", "initRecyclerView", "initView", "isAllowLoading", "", "observeViewModel", "onCleanHistory", "onDeleteHistoryItem", "position", "onFailRetry", "onHistoryItemClick", "onLoad", "startWork", "updateTrailingLoadState", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class HistoryActivity extends BaseActivity implements TrailingLoadStateAdapter.OnTrailingListener {
    public HistoryAdapter adapter;
    public QuickAdapterHelper adapterHelper;
    public ItemTouchHelper itemTouchHelper;
    public HistoryItemTouchHelperCallback itemTouchHelperCallback;
    public RecyclerView rvHistory;
    public CampusTitleBar titleBar;
    public HistoryViewModel viewModel;

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    public String getTrackPageName() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_session_history;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        View viewFindViewById = findViewById(R$id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titleBar = (CampusTitleBar) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.rv_history);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.rvHistory = (RecyclerView) viewFindViewById2;
        this.viewModel = (HistoryViewModel) new ViewModelProvider(this).get(HistoryViewModel.class);
        CampusTitleBar campusTitleBar = this.titleBar;
        if (campusTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            campusTitleBar = null;
        }
        campusTitleBar.setOnRightSecondClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HistoryActivity.initView$lambda$0(this.f$0, view);
            }
        });
        initRecyclerView();
        observeViewModel();
    }

    public static final void initView$lambda$0(HistoryActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onCleanHistory();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        super.startWork();
        HistoryViewModel historyViewModel = this.viewModel;
        if (historyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            historyViewModel = null;
        }
        historyViewModel.loadHistoryList(true);
    }

    private final void initRecyclerView() {
        this.adapter = new HistoryAdapter();
        RecyclerView recyclerView = this.rvHistory;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvHistory");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        HistoryAdapter historyAdapter = this.adapter;
        if (historyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            historyAdapter = null;
        }
        historyAdapter.setStateViewLayout(this, R$layout.view_session_history_empty);
        HistoryAdapter historyAdapter2 = this.adapter;
        if (historyAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            historyAdapter2 = null;
        }
        this.adapterHelper = new QuickAdapterHelper.Builder(historyAdapter2).setTrailingLoadStateAdapter(new CustomTrailingLoadStateAdapter(false, 1, null)).setTrailingLoadStateAdapter(this).build();
        RecyclerView recyclerView3 = this.rvHistory;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvHistory");
            recyclerView3 = null;
        }
        QuickAdapterHelper quickAdapterHelper = this.adapterHelper;
        if (quickAdapterHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            quickAdapterHelper = null;
        }
        recyclerView3.setAdapter(quickAdapterHelper.getMAdapter());
        HistoryAdapter historyAdapter3 = this.adapter;
        if (historyAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            historyAdapter3 = null;
        }
        HistoryItemTouchHelperCallback historyItemTouchHelperCallback = new HistoryItemTouchHelperCallback(historyAdapter3);
        this.itemTouchHelperCallback = historyItemTouchHelperCallback;
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(historyItemTouchHelperCallback);
        this.itemTouchHelper = itemTouchHelper;
        RecyclerView recyclerView4 = this.rvHistory;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvHistory");
            recyclerView4 = null;
        }
        itemTouchHelper.attachToRecyclerView(recyclerView4);
        HistoryAdapter historyAdapter4 = this.adapter;
        if (historyAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            historyAdapter4 = null;
        }
        historyAdapter4.setOnItemClickListener(new Function1<HistoryItem, Unit>() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity.initRecyclerView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HistoryItem historyItem) {
                invoke2(historyItem);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HistoryItem historyItem) {
                Intrinsics.checkNotNullParameter(historyItem, "historyItem");
                HistoryActivity.this.onHistoryItemClick(historyItem);
            }
        });
        HistoryAdapter historyAdapter5 = this.adapter;
        if (historyAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            historyAdapter5 = null;
        }
        historyAdapter5.setOnDeleteClickListener(new Function2<HistoryItem, Integer, Unit>() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity.initRecyclerView.2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(HistoryItem historyItem, Integer num) {
                invoke(historyItem, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull HistoryItem historyItem, int i) {
                Intrinsics.checkNotNullParameter(historyItem, "historyItem");
                HistoryActivity.this.onDeleteHistoryItem(historyItem, i);
            }
        });
        RecyclerView recyclerView5 = this.rvHistory;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvHistory");
        } else {
            recyclerView2 = recyclerView5;
        }
        recyclerView2.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return HistoryActivity.initRecyclerView$lambda$1(this.f$0, view, motionEvent);
            }
        });
    }

    public static final boolean initRecyclerView$lambda$1(HistoryActivity this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        HistoryItemTouchHelperCallback historyItemTouchHelperCallback = this$0.itemTouchHelperCallback;
        if (historyItemTouchHelperCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemTouchHelperCallback");
            historyItemTouchHelperCallback = null;
        }
        RecyclerView.ViewHolder lastOpenViewHolder = historyItemTouchHelperCallback.getLastOpenViewHolder();
        if (lastOpenViewHolder == null) {
            return false;
        }
        View itemView = lastOpenViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewExtensionsKt.smoothToHorizontal$default(itemView, 0, 0, 2, null);
        HistoryItemTouchHelperCallback historyItemTouchHelperCallback2 = this$0.itemTouchHelperCallback;
        if (historyItemTouchHelperCallback2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemTouchHelperCallback");
            historyItemTouchHelperCallback2 = null;
        }
        historyItemTouchHelperCallback2.setLastOpenViewHolder(null);
        return true;
    }

    public final void onDeleteHistoryItem(final HistoryItem historyItem, int position) {
        ConfirmDialog confirmDialogCreate = ConfirmDialog.INSTANCE.create("确认删除记录？", "删除后内容将无法恢复，请谨慎操作", "确认", "取消");
        confirmDialogCreate.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity.onDeleteHistoryItem.1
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
                if (z) {
                    HistoryActivity.this.deleteHistoryItem(historyItem);
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        confirmDialogCreate.show(supportFragmentManager, "delete_dialog");
    }

    public final void onCleanHistory() {
        ConfirmDialog confirmDialogCreate = ConfirmDialog.INSTANCE.create("确认清空记录？", "清空后内容将无法恢复，请谨慎操作", "确认", "取消");
        confirmDialogCreate.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity.onCleanHistory.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    HistoryActivity.this.clearAllHistory();
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        confirmDialogCreate.show(supportFragmentManager, "clean_dialog");
    }

    public final void onHistoryItemClick(HistoryItem historyItem) {
        ((Request) DRouter.build("/aiassistant/chat").putExtra("aiSession", historyItem.getOrigin())).start(this);
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.session.history.HistoryActivity$observeViewModel$1 */
    /* JADX INFO: compiled from: HistoryActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, m86443d2 = {"<anonymous>", "", "historyList", "", "Lcom/tmall/campus/assistant/session/history/bean/HistoryListItem;", "kotlin.jvm.PlatformType", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C214041 extends Lambda implements Function1<List<? extends HistoryListItem>, Unit> {
        public C214041() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends HistoryListItem> list) {
            invoke2(list);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<? extends HistoryListItem> list) {
            HistoryAdapter historyAdapter = HistoryActivity.this.adapter;
            RecyclerView recyclerView = null;
            if (historyAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                historyAdapter = null;
            }
            historyAdapter.setStateViewEnable(true);
            RecyclerView recyclerView2 = HistoryActivity.this.rvHistory;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvHistory");
                recyclerView2 = null;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            boolean z = linearLayoutManager == null || linearLayoutManager.findFirstVisibleItemPosition() == 0;
            HistoryAdapter historyAdapter2 = HistoryActivity.this.adapter;
            if (historyAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                historyAdapter2 = null;
            }
            Intrinsics.checkNotNull(list);
            historyAdapter2.setData(list);
            HistoryActivity.this.updateTrailingLoadState();
            if ((!list.isEmpty()) && z) {
                RecyclerView recyclerView3 = HistoryActivity.this.rvHistory;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvHistory");
                    recyclerView3 = null;
                }
                recyclerView3.scrollToPosition(0);
                RecyclerView recyclerView4 = HistoryActivity.this.rvHistory;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvHistory");
                    recyclerView4 = null;
                }
                final HistoryActivity historyActivity = HistoryActivity.this;
                recyclerView4.post(new Runnable() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity$observeViewModel$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        HistoryActivity.C214041.invoke$lambda$0(historyActivity);
                    }
                });
                RecyclerView recyclerView5 = HistoryActivity.this.rvHistory;
                if (recyclerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvHistory");
                } else {
                    recyclerView = recyclerView5;
                }
                final HistoryActivity historyActivity2 = HistoryActivity.this;
                recyclerView.postDelayed(new Runnable() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity$observeViewModel$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        HistoryActivity.C214041.invoke$lambda$1(historyActivity2);
                    }
                }, 100L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(HistoryActivity this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            RecyclerView recyclerView = this$0.rvHistory;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvHistory");
                recyclerView = null;
            }
            recyclerView.scrollToPosition(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$1(HistoryActivity this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            RecyclerView recyclerView = this$0.rvHistory;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvHistory");
                recyclerView = null;
            }
            recyclerView.scrollToPosition(0);
        }
    }

    public static final void observeViewModel$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void observeViewModel() {
        HistoryViewModel historyViewModel = this.viewModel;
        HistoryViewModel historyViewModel2 = null;
        if (historyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            historyViewModel = null;
        }
        MutableLiveData<List<HistoryListItem>> historyListData = historyViewModel.getHistoryListData();
        final C214041 c214041 = new C214041();
        historyListData.observe(this, new Observer() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HistoryActivity.observeViewModel$lambda$2(c214041, obj);
            }
        });
        HistoryViewModel historyViewModel3 = this.viewModel;
        if (historyViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            historyViewModel3 = null;
        }
        MutableLiveData<Boolean> mutableLiveDataIsLoading = historyViewModel3.isLoading();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity.observeViewModel.2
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
                HistoryViewModel historyViewModel4 = HistoryActivity.this.viewModel;
                if (historyViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    historyViewModel4 = null;
                }
                boolean z = false;
                if (historyViewModel4.getHistoryListData().getValue() != null && (!r0.isEmpty())) {
                    z = true;
                }
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue() && !z) {
                    HistoryActivity.this.showLoading();
                } else {
                    if (bool.booleanValue()) {
                        return;
                    }
                    HistoryActivity.this.hideLoading();
                }
            }
        };
        mutableLiveDataIsLoading.observe(this, new Observer() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HistoryActivity.observeViewModel$lambda$3(function1, obj);
            }
        });
        HistoryViewModel historyViewModel4 = this.viewModel;
        if (historyViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            historyViewModel4 = null;
        }
        MutableLiveData<String> errorMessage = historyViewModel4.getErrorMessage();
        final C214063 c214063 = new Function1<String, Unit>() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity.observeViewModel.3
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }
        };
        errorMessage.observe(this, new Observer() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HistoryActivity.observeViewModel$lambda$4(c214063, obj);
            }
        });
        HistoryViewModel historyViewModel5 = this.viewModel;
        if (historyViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            historyViewModel2 = historyViewModel5;
        }
        MutableLiveData<LoadState> loadState = historyViewModel2.getLoadState();
        final Function1<LoadState, Unit> function12 = new Function1<LoadState, Unit>() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity.observeViewModel.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LoadState loadState2) {
                invoke2(loadState2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LoadState loadState2) {
                HistoryActivity.this.updateTrailingLoadState();
            }
        };
        loadState.observe(this, new Observer() { // from class: com.tmall.campus.assistant.session.history.HistoryActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HistoryActivity.observeViewModel$lambda$5(function12, obj);
            }
        });
    }

    public static final void observeViewModel$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeViewModel$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void observeViewModel$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void deleteHistoryItem(HistoryItem historyItem) {
        View view;
        HistoryViewModel historyViewModel = this.viewModel;
        if (historyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            historyViewModel = null;
        }
        historyViewModel.deleteSession(historyItem.getId());
        HistoryItemTouchHelperCallback historyItemTouchHelperCallback = this.itemTouchHelperCallback;
        if (historyItemTouchHelperCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemTouchHelperCallback");
            historyItemTouchHelperCallback = null;
        }
        RecyclerView.ViewHolder lastOpenViewHolder = historyItemTouchHelperCallback.getLastOpenViewHolder();
        if (lastOpenViewHolder != null && (view = lastOpenViewHolder.itemView) != null) {
            ViewExtensionsKt.smoothToHorizontal$default(view, 0, 0, 2, null);
        }
        HistoryItemTouchHelperCallback historyItemTouchHelperCallback2 = this.itemTouchHelperCallback;
        if (historyItemTouchHelperCallback2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemTouchHelperCallback");
            historyItemTouchHelperCallback2 = null;
        }
        historyItemTouchHelperCallback2.setLastOpenViewHolder(null);
    }

    public final void clearAllHistory() {
        HistoryViewModel historyViewModel = this.viewModel;
        if (historyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            historyViewModel = null;
        }
        historyViewModel.clearAllSessions();
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.session.history.HistoryActivity$onLoad$1 */
    /* JADX INFO: compiled from: HistoryActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.session.history.HistoryActivity$onLoad$1", m86453f = "HistoryActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C214111(Continuation<? super C214111> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HistoryActivity.this.new C214111(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                HistoryViewModel historyViewModel = HistoryActivity.this.viewModel;
                if (historyViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    historyViewModel = null;
                }
                historyViewModel.loadMoreHistoryList();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onLoad() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C214111(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.session.history.HistoryActivity$onFailRetry$1 */
    /* JADX INFO: compiled from: HistoryActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.session.history.HistoryActivity$onFailRetry$1", m86453f = "HistoryActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C214101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C214101(Continuation<? super C214101> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HistoryActivity.this.new C214101(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C214101) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                HistoryViewModel historyViewModel = HistoryActivity.this.viewModel;
                if (historyViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    historyViewModel = null;
                }
                historyViewModel.loadMoreHistoryList();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onFailRetry() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C214101(null), 3, (Object) null);
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        HistoryViewModel historyViewModel = this.viewModel;
        if (historyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            historyViewModel = null;
        }
        return !Intrinsics.areEqual(historyViewModel.isLoading().getValue(), Boolean.TRUE);
    }

    public final void updateTrailingLoadState() {
        HistoryViewModel historyViewModel = this.viewModel;
        QuickAdapterHelper quickAdapterHelper = null;
        if (historyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            historyViewModel = null;
        }
        boolean z = false;
        if (historyViewModel.getHistoryListData().getValue() != null && (!r0.isEmpty())) {
            z = true;
        }
        HistoryViewModel historyViewModel2 = this.viewModel;
        if (historyViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            historyViewModel2 = null;
        }
        LoadState value = historyViewModel2.getLoadState().getValue();
        if (z && value != null) {
            QuickAdapterHelper quickAdapterHelper2 = this.adapterHelper;
            if (quickAdapterHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            } else {
                quickAdapterHelper = quickAdapterHelper2;
            }
            quickAdapterHelper.setTrailingLoadState(value);
            return;
        }
        QuickAdapterHelper quickAdapterHelper3 = this.adapterHelper;
        if (quickAdapterHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        } else {
            quickAdapterHelper = quickAdapterHelper3;
        }
        quickAdapterHelper.setTrailingLoadState(LoadState.None.INSTANCE);
    }
}
