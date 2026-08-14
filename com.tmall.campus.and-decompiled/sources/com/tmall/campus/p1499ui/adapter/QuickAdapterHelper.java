package com.tmall.campus.p1499ui.adapter;

import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.campus.p1499ui.adapter.loadState.leading.DefaultLeadingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.leading.LeadingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.DefaultTrailingLoadStateAdapter;
import com.tmall.campus.p1499ui.adapter.loadState.trailing.TrailingLoadStateAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuickAdapterHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00013B=\b\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002\u0012\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e\u0012\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013\u0012\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u001d\u0010\u0004\u001a\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\bJ\u001d\u0010\t\u001a\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\t\u0010\u0005R\u001f\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010!R\u0011\u0010\u0003\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b#\u0010$R$\u0010+\u001a\u00020%2\u0006\u0010&\u001a\u00020%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010.\u001a\u00020%2\u0006\u0010&\u001a\u00020%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*¨\u00064"}, m86443d2 = {"Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "adapter", "addBeforeAdapter", "(Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;)Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "", "index", "(ILcom/tmall/campus/ui/adapter/BaseQuickAdapter;)Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "addAfterAdapter", "contentAdapter", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "getContentAdapter", "()Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/ui/adapter/loadState/leading/LeadingLoadStateAdapter;", "leadingLoadStateAdapter", "Lcom/tmall/campus/ui/adapter/loadState/leading/LeadingLoadStateAdapter;", "getLeadingLoadStateAdapter", "()Lcom/tmall/campus/ui/adapter/loadState/leading/LeadingLoadStateAdapter;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter;", "trailingLoadStateAdapter", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter;", "getTrailingLoadStateAdapter", "()Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter;", "Ljava/util/ArrayList;", "mBeforeList", "Ljava/util/ArrayList;", "mAfterList", "Landroidx/recyclerview/widget/ConcatAdapter;", "mAdapter", "Landroidx/recyclerview/widget/ConcatAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnViewAttachStateChangeListener;", "firstAdapterOnViewAttachChangeListener", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter$OnViewAttachStateChangeListener;", "lastAdapterOnViewAttachChangeListener", "getAdapter", "()Landroidx/recyclerview/widget/ConcatAdapter;", "Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "value", "getLeadingLoadState", "()Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "setLeadingLoadState", "(Lcom/tmall/campus/ui/adapter/loadState/LoadState;)V", "leadingLoadState", "getTrailingLoadState", "setTrailingLoadState", "trailingLoadState", "Landroidx/recyclerview/widget/ConcatAdapter$Config;", WeexContainerFragment.KEY_CONFIG, "<init>", "(Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;Lcom/tmall/campus/ui/adapter/loadState/leading/LeadingLoadStateAdapter;Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter;Landroidx/recyclerview/widget/ConcatAdapter$Config;)V", "Builder", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nQuickAdapterHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickAdapterHelper.kt\ncom/tmall/campus/ui/adapter/QuickAdapterHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,411:1\n1#2:412\n1855#3,2:413\n1855#3,2:415\n*S KotlinDebug\n*F\n+ 1 QuickAdapterHelper.kt\ncom/tmall/campus/ui/adapter/QuickAdapterHelper\n*L\n196#1:413,2\n264#1:415,2\n*E\n"})
public final class QuickAdapterHelper {

    @NotNull
    public final BaseQuickAdapter<?, ?> contentAdapter;

    @Nullable
    public BaseQuickAdapter.OnViewAttachStateChangeListener firstAdapterOnViewAttachChangeListener;

    @Nullable
    public BaseQuickAdapter.OnViewAttachStateChangeListener lastAdapterOnViewAttachChangeListener;

    @Nullable
    public final LeadingLoadStateAdapter<?> leadingLoadStateAdapter;

    @NotNull
    public final ConcatAdapter mAdapter;

    @NotNull
    public final ArrayList<BaseQuickAdapter<?, ?>> mAfterList;

    @NotNull
    public final ArrayList<BaseQuickAdapter<?, ?>> mBeforeList;

    @Nullable
    public final TrailingLoadStateAdapter<?> trailingLoadStateAdapter;

    public /* synthetic */ QuickAdapterHelper(BaseQuickAdapter baseQuickAdapter, LeadingLoadStateAdapter leadingLoadStateAdapter, TrailingLoadStateAdapter trailingLoadStateAdapter, ConcatAdapter.Config config, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseQuickAdapter, leadingLoadStateAdapter, trailingLoadStateAdapter, config);
    }

    public QuickAdapterHelper(BaseQuickAdapter<?, ?> baseQuickAdapter, LeadingLoadStateAdapter<?> leadingLoadStateAdapter, TrailingLoadStateAdapter<?> trailingLoadStateAdapter, ConcatAdapter.Config config) {
        this.contentAdapter = baseQuickAdapter;
        this.leadingLoadStateAdapter = leadingLoadStateAdapter;
        this.trailingLoadStateAdapter = trailingLoadStateAdapter;
        this.mBeforeList = new ArrayList<>(0);
        this.mAfterList = new ArrayList<>(0);
        ConcatAdapter concatAdapter = new ConcatAdapter(config, (RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[0]);
        this.mAdapter = concatAdapter;
        if (leadingLoadStateAdapter != null) {
            concatAdapter.addAdapter(leadingLoadStateAdapter);
            BaseQuickAdapter.OnViewAttachStateChangeListener onViewAttachStateChangeListener = new BaseQuickAdapter.OnViewAttachStateChangeListener() { // from class: com.tmall.campus.ui.adapter.QuickAdapterHelper$1$1
                @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnViewAttachStateChangeListener
                public void onViewDetachedFromWindow(@NotNull RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                }

                @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnViewAttachStateChangeListener
                public void onViewAttachedToWindow(@NotNull RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    this.this$0.getLeadingLoadStateAdapter().checkPreload$campus_ui_release(holder.getBindingAdapterPosition());
                }
            };
            baseQuickAdapter.addOnViewAttachStateChangeListener(onViewAttachStateChangeListener);
            this.firstAdapterOnViewAttachChangeListener = onViewAttachStateChangeListener;
        }
        concatAdapter.addAdapter(baseQuickAdapter);
        if (trailingLoadStateAdapter != null) {
            concatAdapter.addAdapter(trailingLoadStateAdapter);
            BaseQuickAdapter.OnViewAttachStateChangeListener onViewAttachStateChangeListener2 = new BaseQuickAdapter.OnViewAttachStateChangeListener() { // from class: com.tmall.campus.ui.adapter.QuickAdapterHelper$2$1
                @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnViewAttachStateChangeListener
                public void onViewDetachedFromWindow(@NotNull RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                }

                @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnViewAttachStateChangeListener
                public void onViewAttachedToWindow(@NotNull RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    TrailingLoadStateAdapter<?> trailingLoadStateAdapter2 = this.this$0.getTrailingLoadStateAdapter();
                    RecyclerView.Adapter<? extends RecyclerView.ViewHolder> bindingAdapter = holder.getBindingAdapter();
                    trailingLoadStateAdapter2.checkPreload$campus_ui_release(bindingAdapter != null ? bindingAdapter.getItemCount() : 0, holder.getBindingAdapterPosition());
                }
            };
            baseQuickAdapter.addOnViewAttachStateChangeListener(onViewAttachStateChangeListener2);
            this.lastAdapterOnViewAttachChangeListener = onViewAttachStateChangeListener2;
        }
    }

    @Nullable
    public final LeadingLoadStateAdapter<?> getLeadingLoadStateAdapter() {
        return this.leadingLoadStateAdapter;
    }

    @Nullable
    public final TrailingLoadStateAdapter<?> getTrailingLoadStateAdapter() {
        return this.trailingLoadStateAdapter;
    }

    @NotNull
    /* JADX INFO: renamed from: getAdapter, reason: from getter */
    public final ConcatAdapter getMAdapter() {
        return this.mAdapter;
    }

    public final void setLeadingLoadState(@NotNull LoadState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LeadingLoadStateAdapter<?> leadingLoadStateAdapter = this.leadingLoadStateAdapter;
        if (leadingLoadStateAdapter == null) {
            return;
        }
        leadingLoadStateAdapter.setLoadState(value);
    }

    public final void setTrailingLoadState(@NotNull LoadState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        TrailingLoadStateAdapter<?> trailingLoadStateAdapter = this.trailingLoadStateAdapter;
        if (trailingLoadStateAdapter == null) {
            return;
        }
        trailingLoadStateAdapter.setLoadState(value);
    }

    @NotNull
    public final QuickAdapterHelper addBeforeAdapter(@NotNull BaseQuickAdapter<?, ?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        addBeforeAdapter(this.mBeforeList.size(), adapter);
        return this;
    }

    @NotNull
    public final QuickAdapterHelper addBeforeAdapter(int index, @NotNull BaseQuickAdapter<?, ?> adapter) {
        BaseQuickAdapter.OnViewAttachStateChangeListener onViewAttachStateChangeListener;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (index < 0 || index > this.mBeforeList.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + this.mBeforeList.size() + ". Given:" + index);
        }
        if (index == 0 && (onViewAttachStateChangeListener = this.firstAdapterOnViewAttachChangeListener) != null) {
            if (this.mBeforeList.isEmpty()) {
                this.contentAdapter.removeOnViewAttachStateChangeListener(onViewAttachStateChangeListener);
            } else {
                ((BaseQuickAdapter) CollectionsKt___CollectionsKt.first((List) this.mBeforeList)).removeOnViewAttachStateChangeListener(onViewAttachStateChangeListener);
            }
            adapter.addOnViewAttachStateChangeListener(onViewAttachStateChangeListener);
        }
        if (this.leadingLoadStateAdapter != null) {
            index++;
        }
        if (this.mAdapter.addAdapter(index, adapter)) {
            this.mBeforeList.add(adapter);
        }
        return this;
    }

    @NotNull
    public final QuickAdapterHelper addAfterAdapter(@NotNull BaseQuickAdapter<?, ?> adapter) {
        boolean zAddAdapter;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        BaseQuickAdapter.OnViewAttachStateChangeListener onViewAttachStateChangeListener = this.lastAdapterOnViewAttachChangeListener;
        if (onViewAttachStateChangeListener != null) {
            if (this.mAfterList.isEmpty()) {
                this.contentAdapter.removeOnViewAttachStateChangeListener(onViewAttachStateChangeListener);
            } else {
                ((BaseQuickAdapter) CollectionsKt___CollectionsKt.last((List) this.mAfterList)).removeOnViewAttachStateChangeListener(onViewAttachStateChangeListener);
            }
            adapter.addOnViewAttachStateChangeListener(onViewAttachStateChangeListener);
        }
        if (this.trailingLoadStateAdapter == null) {
            zAddAdapter = this.mAdapter.addAdapter(adapter);
        } else {
            zAddAdapter = this.mAdapter.addAdapter(r0.getAdapters().size() - 1, adapter);
        }
        if (zAddAdapter) {
            this.mAfterList.add(adapter);
        }
        return this;
    }

    /* JADX INFO: compiled from: QuickAdapterHelper.kt */
    @Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0016\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0015¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\u0004\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0004\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ!\u0010\u0004\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001b\u0010\r\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\r\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/ui/adapter/QuickAdapterHelper$Builder;", "", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter;", "loadStateAdapter", "setTrailingLoadStateAdapter", "(Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter;)Lcom/tmall/campus/ui/adapter/QuickAdapterHelper$Builder;", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "loadMoreListener", "(Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;)Lcom/tmall/campus/ui/adapter/QuickAdapterHelper$Builder;", "", "isLoadEndDisplay", "(Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;Z)Lcom/tmall/campus/ui/adapter/QuickAdapterHelper$Builder;", "Lcom/tmall/campus/ui/adapter/loadState/leading/LeadingLoadStateAdapter;", "setLeadingLoadStateAdapter", "(Lcom/tmall/campus/ui/adapter/loadState/leading/LeadingLoadStateAdapter;)Lcom/tmall/campus/ui/adapter/QuickAdapterHelper$Builder;", "Lcom/tmall/campus/ui/adapter/loadState/leading/LeadingLoadStateAdapter$OnLeadingListener;", "loadListener", "(Lcom/tmall/campus/ui/adapter/loadState/leading/LeadingLoadStateAdapter$OnLeadingListener;)Lcom/tmall/campus/ui/adapter/QuickAdapterHelper$Builder;", "Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "build", "()Lcom/tmall/campus/ui/adapter/QuickAdapterHelper;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "contentAdapter", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "leadingLoadStateAdapter", "Lcom/tmall/campus/ui/adapter/loadState/leading/LeadingLoadStateAdapter;", "trailingLoadStateAdapter", "Lcom/tmall/campus/ui/adapter/loadState/trailing/TrailingLoadStateAdapter;", "Landroidx/recyclerview/widget/ConcatAdapter$Config;", WeexContainerFragment.KEY_CONFIG, "Landroidx/recyclerview/widget/ConcatAdapter$Config;", "<init>", "(Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;)V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class Builder {

        @NotNull
        public ConcatAdapter.Config config;

        @NotNull
        public final BaseQuickAdapter<?, ?> contentAdapter;

        @Nullable
        public LeadingLoadStateAdapter<?> leadingLoadStateAdapter;

        @Nullable
        public TrailingLoadStateAdapter<?> trailingLoadStateAdapter;

        public Builder(@NotNull BaseQuickAdapter<?, ?> contentAdapter) {
            Intrinsics.checkNotNullParameter(contentAdapter, "contentAdapter");
            this.contentAdapter = contentAdapter;
            ConcatAdapter.Config DEFAULT = ConcatAdapter.Config.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            this.config = DEFAULT;
        }

        @NotNull
        public final Builder setTrailingLoadStateAdapter(@Nullable TrailingLoadStateAdapter<?> loadStateAdapter) {
            this.trailingLoadStateAdapter = loadStateAdapter;
            return this;
        }

        @NotNull
        public final Builder setTrailingLoadStateAdapter(@Nullable TrailingLoadStateAdapter.OnTrailingListener loadMoreListener) {
            TrailingLoadStateAdapter<?> defaultTrailingLoadStateAdapter = this.trailingLoadStateAdapter;
            if (defaultTrailingLoadStateAdapter == null) {
                defaultTrailingLoadStateAdapter = new DefaultTrailingLoadStateAdapter(false, 1, null);
            }
            defaultTrailingLoadStateAdapter.setOnLoadMoreListener(loadMoreListener);
            return setTrailingLoadStateAdapter(defaultTrailingLoadStateAdapter);
        }

        @NotNull
        public final Builder setTrailingLoadStateAdapter(@Nullable TrailingLoadStateAdapter.OnTrailingListener loadMoreListener, boolean isLoadEndDisplay) {
            DefaultTrailingLoadStateAdapter defaultTrailingLoadStateAdapter = new DefaultTrailingLoadStateAdapter(isLoadEndDisplay);
            defaultTrailingLoadStateAdapter.setOnLoadMoreListener(loadMoreListener);
            return setTrailingLoadStateAdapter(defaultTrailingLoadStateAdapter);
        }

        @NotNull
        public final Builder setLeadingLoadStateAdapter(@Nullable LeadingLoadStateAdapter<?> loadStateAdapter) {
            this.leadingLoadStateAdapter = loadStateAdapter;
            return this;
        }

        @NotNull
        public final Builder setLeadingLoadStateAdapter(@Nullable LeadingLoadStateAdapter.OnLeadingListener loadListener) {
            LeadingLoadStateAdapter<?> defaultLeadingLoadStateAdapter = this.leadingLoadStateAdapter;
            if (defaultLeadingLoadStateAdapter == null) {
                defaultLeadingLoadStateAdapter = new DefaultLeadingLoadStateAdapter();
            }
            defaultLeadingLoadStateAdapter.setOnLeadingListener(loadListener);
            return setLeadingLoadStateAdapter(defaultLeadingLoadStateAdapter);
        }

        @NotNull
        public final QuickAdapterHelper build() {
            return new QuickAdapterHelper(this.contentAdapter, this.leadingLoadStateAdapter, this.trailingLoadStateAdapter, this.config, null);
        }
    }
}
