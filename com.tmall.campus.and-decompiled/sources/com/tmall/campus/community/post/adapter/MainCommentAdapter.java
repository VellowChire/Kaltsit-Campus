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
import com.tmall.campus.p1499ui.adapter.BaseSingleItemAdapter;
import com.tmall.campus.p1499ui.bean.PostInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainCommentAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0016B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u001e\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0003R\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010\u000f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/MainCommentAdapter;", "Lcom/tmall/campus/ui/adapter/BaseSingleItemAdapter;", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "Lcom/tmall/campus/community/post/adapter/MainCommentAdapter$VH;", "postId", "", "postUserId", "(Ljava/lang/String;Ljava/lang/String;)V", "getPostId", "()Ljava/lang/String;", "getPostUserId", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "VH", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MainCommentAdapter extends BaseSingleItemAdapter<PostInfo.Comment, C21741VH> {

    @NotNull
    public final String postId;

    @NotNull
    public final String postUserId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainCommentAdapter(@NotNull String postId, @NotNull String postUserId) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(postId, "postId");
        Intrinsics.checkNotNullParameter(postUserId, "postUserId");
        this.postId = postId;
        this.postUserId = postUserId;
    }

    @NotNull
    public final String getPostId() {
        return this.postId;
    }

    @NotNull
    public final String getPostUserId() {
        return this.postUserId;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public C21741VH onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_comment_main, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new C21741VH(this, viewInflate);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.adapter.MainCommentAdapter$VH */
    /* JADX INFO: compiled from: MainCommentAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/MainCommentAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/adapter/MainCommentAdapter;Landroid/view/View;)V", "commentItemView", "Lcom/tmall/campus/community/post/ui/CommentItemView;", "kotlin.jvm.PlatformType", "bind", "", "item", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nMainCommentAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainCommentAdapter.kt\ncom/tmall/campus/community/post/adapter/MainCommentAdapter$VH\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,32:1\n1#2:33\n*E\n"})
    public final class C21741VH extends RecyclerView.ViewHolder {
        public final CommentItemView commentItemView;
        public final /* synthetic */ MainCommentAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21741VH(@NotNull MainCommentAdapter mainCommentAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = mainCommentAdapter;
            this.commentItemView = (CommentItemView) this.itemView.findViewById(R$id.comment_item_view);
        }

        public final void bind(@Nullable PostInfo.Comment item) {
            if (item != null) {
                MainCommentAdapter mainCommentAdapter = this.this$0;
                this.commentItemView.bindData(mainCommentAdapter.getPostId(), mainCommentAdapter.getPostUserId(), item);
            }
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseSingleItemAdapter
    public void onBindViewHolder(@NotNull C21741VH holder, @Nullable PostInfo.Comment item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(item);
    }
}
