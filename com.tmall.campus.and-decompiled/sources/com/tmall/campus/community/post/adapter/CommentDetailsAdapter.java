package com.tmall.campus.community.post.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.post.p1489ui.CommentItemView;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.bean.PostInfo;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentDetailsAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0018B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002J&\u0010\r\u001a\u00020\t2\n\u0010\u000e\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/CommentDetailsAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "Lcom/tmall/campus/community/post/adapter/CommentDetailsAdapter$CommentHolder;", "postId", "", "postUserId", "(Ljava/lang/String;Ljava/lang/String;)V", "deleteCommentById", "", "commentId", "insertComment", "newComment", "onBindViewHolder", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "CommentHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCommentDetailsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentDetailsAdapter.kt\ncom/tmall/campus/community/post/adapter/CommentDetailsAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n350#2,7:52\n1#3:59\n*S KotlinDebug\n*F\n+ 1 CommentDetailsAdapter.kt\ncom/tmall/campus/community/post/adapter/CommentDetailsAdapter\n*L\n23#1:52,7\n*E\n"})
public final class CommentDetailsAdapter extends BaseQuickAdapter<PostInfo.Comment, CommentHolder> {

    @NotNull
    public final String postId;

    @NotNull
    public final String postUserId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentDetailsAdapter(@NotNull String postId, @NotNull String postUserId) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(postId, "postId");
        Intrinsics.checkNotNullParameter(postUserId, "postUserId");
        this.postId = postId;
        this.postUserId = postUserId;
    }

    public final void deleteCommentById(@NotNull String commentId) {
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Iterator<PostInfo.Comment> it = getItems().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getId(), commentId)) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            removeAt(i);
        }
    }

    public final void insertComment(@NotNull PostInfo.Comment newComment) {
        Intrinsics.checkNotNullParameter(newComment, "newComment");
        add(0, newComment);
    }

    /* JADX INFO: compiled from: CommentDetailsAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/CommentDetailsAdapter$CommentHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/adapter/CommentDetailsAdapter;Landroid/view/View;)V", "commentItemView", "Lcom/tmall/campus/community/post/ui/CommentItemView;", "kotlin.jvm.PlatformType", "bindData", "", "item", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class CommentHolder extends RecyclerView.ViewHolder {
        public final CommentItemView commentItemView;
        public final /* synthetic */ CommentDetailsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CommentHolder(@NotNull CommentDetailsAdapter commentDetailsAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = commentDetailsAdapter;
            this.commentItemView = (CommentItemView) itemView.findViewById(R$id.comment_item_view);
        }

        public final void bindData(@NotNull PostInfo.Comment item) {
            Intrinsics.checkNotNullParameter(item, "item");
            CommentItemView commentItemView = this.commentItemView;
            Intrinsics.checkNotNullExpressionValue(commentItemView, "commentItemView");
            ViewExtensionsKt.visible(commentItemView);
            this.commentItemView.bindData(this.this$0.postId, this.this$0.postUserId, item);
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public CommentHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_comment_details, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new CommentHolder(this, viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull CommentHolder holder, int position, @Nullable PostInfo.Comment item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bindData(item);
        }
    }
}
