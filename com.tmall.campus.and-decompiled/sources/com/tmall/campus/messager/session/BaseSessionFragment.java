package com.tmall.campus.messager.session;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.session.bean.SessionExtensionsKt;
import com.tmall.campus.messager.session.bean.SessionInfo;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.base.BaseFragment;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseSessionFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0007¢\u0006\u0004\b2\u0010\nJ\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\nJ\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0003H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0003H\u0004¢\u0006\u0004\b\u0018\u0010\u0017R\"\u0010\u001a\u001a\u00020\u00198\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00063"}, m86443d2 = {"Lcom/tmall/campus/messager/session/BaseSessionFragment;", "Lcom/tmall/campus/ui/base/BaseFragment;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnItemClickListener;", "Lcom/tmall/campus/messager/session/bean/SessionInfo;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "", "getFragmentLayoutId", "()I", "", WeexContainerFragment.KEY_INIT_DATA, "()V", "Landroid/view/View;", "contentView", "initView", "(Landroid/view/View;)V", "", "getPageName", "()Ljava/lang/String;", "onLoad", "onFailRetry", "sessionInfo", "", "isSystemSession", "(Lcom/tmall/campus/messager/session/bean/SessionInfo;)Z", "isServiceSession", "Landroidx/recyclerview/widget/RecyclerView;", "sessionRv", "Landroidx/recyclerview/widget/RecyclerView;", "getSessionRv", "()Landroidx/recyclerview/widget/RecyclerView;", "setSessionRv", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/tmall/campus/messager/session/SessionAdapter;", "adapter", "Lcom/tmall/campus/messager/session/SessionAdapter;", "getAdapter", "()Lcom/tmall/campus/messager/session/SessionAdapter;", "setAdapter", "(Lcom/tmall/campus/messager/session/SessionAdapter;)V", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "adapterHelper", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "getAdapterHelper", "()Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "setAdapterHelper", "(Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;)V", "Lcom/tmall/campus/messager/session/BaseSessionViewModel;", "getSessionViewModel", "()Lcom/tmall/campus/messager/session/BaseSessionViewModel;", "sessionViewModel", "<init>", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public abstract class BaseSessionFragment extends BaseFragment implements BaseQuickAdapter.OnItemClickListener<SessionInfo>, TrailingLoadStateAdapter.OnTrailingListener {
    public SessionAdapter adapter;
    public QuickAdapterHelper adapterHelper;
    public RecyclerView sessionRv;

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageName */
    public String getWebTitle() {
        return null;
    }

    @NotNull
    public abstract BaseSessionViewModel getSessionViewModel();

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public boolean isAllowLoading() {
        return TrailingLoadStateAdapter.OnTrailingListener.DefaultImpls.isAllowLoading(this);
    }

    @NotNull
    public final RecyclerView getSessionRv() {
        RecyclerView recyclerView = this.sessionRv;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionRv");
        return null;
    }

    public final void setSessionRv(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.sessionRv = recyclerView;
    }

    @NotNull
    public final SessionAdapter getAdapter() {
        SessionAdapter sessionAdapter = this.adapter;
        if (sessionAdapter != null) {
            return sessionAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    public final void setAdapter(@NotNull SessionAdapter sessionAdapter) {
        Intrinsics.checkNotNullParameter(sessionAdapter, "<set-?>");
        this.adapter = sessionAdapter;
    }

    @NotNull
    public final QuickAdapterHelper getAdapterHelper() {
        QuickAdapterHelper quickAdapterHelper = this.adapterHelper;
        if (quickAdapterHelper != null) {
            return quickAdapterHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
        return null;
    }

    public final void setAdapterHelper(@NotNull QuickAdapterHelper quickAdapterHelper) {
        Intrinsics.checkNotNullParameter(quickAdapterHelper, "<set-?>");
        this.adapterHelper = quickAdapterHelper;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_session;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void initData() {
        super.initData();
        Bundle arguments = getArguments();
        setAdapter(new SessionAdapter(arguments != null ? arguments.getString("from") : null));
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    @SuppressLint({"ClickableViewAccessibility"})
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R$id.session_rv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setSessionRv((RecyclerView) viewFindViewById);
        getSessionRv().setLayoutManager(new LinearLayoutManager(getContext()));
        getAdapter().setOnItemClickListener(this);
        Context context = getContext();
        if (context != null) {
            getAdapter().setStateViewLayout(context, R$layout.view_session_empty);
        }
        getSessionViewModel().bindAdapter(getAdapter());
        setAdapterHelper(new QuickAdapterHelper.Builder(getAdapter()).setTrailingLoadStateAdapter(this).build());
        getSessionRv().setAdapter(getAdapterHelper().getMAdapter());
        final ItemTouchHelperCallback itemTouchHelperCallback = new ItemTouchHelperCallback(getAdapter());
        new ItemTouchHelper(itemTouchHelperCallback).attachToRecyclerView(getSessionRv());
        getAdapter().setOnItemTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.messager.session.BaseSessionFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return BaseSessionFragment.initView$lambda$1(itemTouchHelperCallback, view, motionEvent);
            }
        });
        getAdapter().addOnItemChildClickListener(R$id.tv_delete, new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tmall.campus.messager.session.BaseSessionFragment$$ExternalSyntheticLambda1
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BaseSessionFragment.initView$lambda$3(this.f$0, itemTouchHelperCallback, baseQuickAdapter, view, i);
            }
        });
    }

    public static final boolean initView$lambda$1(ItemTouchHelperCallback itemTouchHelperCallback, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(itemTouchHelperCallback, "$itemTouchHelperCallback");
        RecyclerView.ViewHolder lastOpenViewHolder = itemTouchHelperCallback.getLastOpenViewHolder();
        if (lastOpenViewHolder == null) {
            return false;
        }
        View itemView = lastOpenViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewExtensionsKt.smoothToHorizontal$default(itemView, 0, 0, 2, null);
        itemTouchHelperCallback.setLastOpenViewHolder(null);
        return true;
    }

    public static final void initView$lambda$3(BaseSessionFragment this$0, ItemTouchHelperCallback itemTouchHelperCallback, BaseQuickAdapter adapter, View view, int i) {
        String trackPageName;
        View view2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(itemTouchHelperCallback, "$itemTouchHelperCallback");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        SessionInfo sessionInfo = (SessionInfo) adapter.getItem(i);
        if (sessionInfo != null) {
            BaseSessionViewModel sessionViewModel = this$0.getSessionViewModel();
            String cid = sessionInfo.getOrigin().cid;
            Intrinsics.checkNotNullExpressionValue(cid, "cid");
            sessionViewModel.removeSessions(cid);
            RecyclerView.ViewHolder lastOpenViewHolder = itemTouchHelperCallback.getLastOpenViewHolder();
            if (lastOpenViewHolder != null && (view2 = lastOpenViewHolder.itemView) != null) {
                Intrinsics.checkNotNull(view2);
                ViewExtensionsKt.smoothToHorizontal$default(view2, 0, 0, 2, null);
            }
        }
        Logger logger = Logger.INSTANCE;
        FragmentActivity activity = this$0.getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity == null || (trackPageName = baseActivity.getTrackPageName()) == null) {
            return;
        }
        Logger.viewClick$default(logger, trackPageName, BlockEnum.CUSTOMER_SERVICE_INFO_MOVE.getBlock(), null, 4, null);
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onLoad() {
        getSessionViewModel().loadMore();
    }

    @Override // com.tmall.campus.ui.adapter.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
    public void onFailRetry() {
        getSessionViewModel().loadMore();
    }

    public final boolean isSystemSession(@NotNull SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        return SessionExtensionsKt.isSystem(sessionInfo.getOrigin());
    }

    public final boolean isServiceSession(@NotNull SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        return SessionExtensionsKt.isService(sessionInfo.getOrigin());
    }
}
