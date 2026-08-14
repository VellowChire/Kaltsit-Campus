package com.tmall.campus.community.post.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseSingleItemAdapter;
import com.tmall.campus.p1499ui.bean.PostInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentNumAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\u0003R\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010\t\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0014¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/CommentNumAdapter;", "Lcom/tmall/campus/ui/adapter/BaseSingleItemAdapter;", "Lcom/tmall/campus/ui/bean/PostInfo;", "Lcom/tmall/campus/community/post/adapter/CommentNumAdapter$ViewHolder;", "()V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "ViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCommentNumAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentNumAdapter.kt\ncom/tmall/campus/community/post/adapter/CommentNumAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
public final class CommentNumAdapter extends BaseSingleItemAdapter<PostInfo, ViewHolder> {
    public CommentNumAdapter() {
        super(null, 1, null);
    }

    /* JADX INFO: compiled from: CommentNumAdapter.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/CommentNumAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/adapter/CommentNumAdapter;Landroid/view/View;)V", "tvCommentNum", "Landroid/widget/TextView;", "bindData", "", "item", "Lcom/tmall/campus/ui/bean/PostInfo;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ CommentNumAdapter this$0;

        @NotNull
        public final TextView tvCommentNum;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull CommentNumAdapter commentNumAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = commentNumAdapter;
            View viewFindViewById = itemView.findViewById(R$id.tv_comment_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvCommentNum = (TextView) viewFindViewById;
        }

        public final void bindData(@NotNull PostInfo item) {
            Intrinsics.checkNotNullParameter(item, "item");
            String commentCount = item.getCommentCount();
            if (commentCount == null || StringsKt__StringsJVMKt.isBlank(commentCount) || Intrinsics.areEqual(item.getCommentCount(), "0")) {
                ViewExtensionsKt.gone(this.tvCommentNum);
            } else {
                ViewExtensionsKt.visible(this.tvCommentNum);
                this.tvCommentNum.setText(item.getCommentCount());
            }
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.header_comment_count, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseSingleItemAdapter
    public void onBindViewHolder(@NotNull ViewHolder holder, @Nullable PostInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bindData(item);
        }
    }
}
