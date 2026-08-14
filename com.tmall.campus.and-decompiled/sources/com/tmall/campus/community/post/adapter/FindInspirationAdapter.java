package com.tmall.campus.community.post.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.portrait.bean.InspirationResource;
import com.tmall.campus.community.post.widget.InspirationView;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FindInspirationAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0004J&\u0010\r\u001a\u00020\b2\n\u0010\u000e\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010H\u0014R4\u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/FindInspirationAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/community/portrait/bean/InspirationResource$AIPhotoItem;", "Lcom/tmall/campus/community/post/adapter/FindInspirationAdapter$InspirationHolder;", "()V", "onGenerateListener", "Lkotlin/Function3;", "", "", "getOnGenerateListener", "()Lkotlin/jvm/functions/Function3;", "setOnGenerateListener", "(Lkotlin/jvm/functions/Function3;)V", "onBindViewHolder", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "InspirationHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nFindInspirationAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FindInspirationAdapter.kt\ncom/tmall/campus/community/post/adapter/FindInspirationAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
public final class FindInspirationAdapter extends BaseQuickAdapter<InspirationResource.AIPhotoItem, InspirationHolder> {

    @Nullable
    public Function3<? super String, ? super String, ? super String, Unit> onGenerateListener;

    public FindInspirationAdapter() {
        super(null, 1, null);
    }

    @Nullable
    public final Function3<String, String, String, Unit> getOnGenerateListener() {
        return this.onGenerateListener;
    }

    public final void setOnGenerateListener(@Nullable Function3<? super String, ? super String, ? super String, Unit> function3) {
        this.onGenerateListener = function3;
    }

    /* JADX INFO: compiled from: FindInspirationAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/FindInspirationAdapter$InspirationHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/adapter/FindInspirationAdapter;Landroid/view/View;)V", "inspirationView", "Lcom/tmall/campus/community/post/widget/InspirationView;", "kotlin.jvm.PlatformType", "bindData", "", "item", "Lcom/tmall/campus/community/portrait/bean/InspirationResource$AIPhotoItem;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class InspirationHolder extends RecyclerView.ViewHolder {
        public final InspirationView inspirationView;
        public final /* synthetic */ FindInspirationAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InspirationHolder(@NotNull FindInspirationAdapter findInspirationAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = findInspirationAdapter;
            this.inspirationView = (InspirationView) itemView.findViewById(R$id.inspirationView);
        }

        public final void bindData(@NotNull InspirationResource.AIPhotoItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.inspirationView.setInspirationInfo(item);
            this.inspirationView.setOnGenerateListener(this.this$0.getOnGenerateListener());
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public InspirationHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_find_inspiration, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new InspirationHolder(this, viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull InspirationHolder holder, int position, @Nullable InspirationResource.AIPhotoItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bindData(item);
        }
    }
}
