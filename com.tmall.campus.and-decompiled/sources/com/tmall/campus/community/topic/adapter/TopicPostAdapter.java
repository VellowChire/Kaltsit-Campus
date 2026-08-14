package com.tmall.campus.community.topic.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.post.bean.TopicResourceCode;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TopicPostAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010\u000b\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0014¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/community/topic/adapter/TopicPostAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/community/post/bean/TopicResourceCode;", "Lcom/tmall/campus/community/topic/adapter/TopicPostAdapter$TopicPostViewHolder;", "()V", "onBindViewHolder", "", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "TopicPostViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TopicPostAdapter extends BaseQuickAdapter<TopicResourceCode, TopicPostViewHolder> {
    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull TopicPostViewHolder holder, int position, @Nullable TopicResourceCode item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public TopicPostAdapter() {
        super(null, 1, null);
    }

    /* JADX INFO: compiled from: TopicPostAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/community/topic/adapter/TopicPostAdapter$TopicPostViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/community/topic/adapter/TopicPostAdapter;Landroid/view/View;)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class TopicPostViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ TopicPostAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TopicPostViewHolder(@NotNull TopicPostAdapter topicPostAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = topicPostAdapter;
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public TopicPostViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_comment_main, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new TopicPostViewHolder(this, viewInflate);
    }
}
