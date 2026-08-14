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
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.p1489ui.CommentItemView;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0002J&\u0010\u0013\u001a\u00020\u00072\n\u0010\u0014\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010\u0018\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0016H\u0014J\u0016\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0010\u0010\"\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rR(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/CommentAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "Lcom/tmall/campus/community/post/adapter/CommentAdapter$CommentHolder;", "()V", "onReplyShowClickListener", "Lkotlin/Function1;", "", "getOnReplyShowClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnReplyShowClickListener", "(Lkotlin/jvm/functions/Function1;)V", "postId", "", "postUserId", "deleteCommentById", "commentId", "insertComment", "newComment", "onBindViewHolder", "holder", "position", "", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "updateCommentPraiseStatus", "isPraise", "", "updatePostId", "updatePostUserId", "CommentHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCommentAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentAdapter.kt\ncom/tmall/campus/community/post/adapter/CommentAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n350#2,7:134\n350#2,7:141\n1#3:148\n*S KotlinDebug\n*F\n+ 1 CommentAdapter.kt\ncom/tmall/campus/community/post/adapter/CommentAdapter\n*L\n34#1:134,7\n50#1:141,7\n*E\n"})
public final class CommentAdapter extends BaseQuickAdapter<PostInfo.Comment, CommentHolder> {

    @Nullable
    public Function1<? super PostInfo.Comment, Unit> onReplyShowClickListener;

    @Nullable
    public String postId;

    @Nullable
    public String postUserId;

    public CommentAdapter() {
        super(null, 1, null);
    }

    @Nullable
    public final Function1<PostInfo.Comment, Unit> getOnReplyShowClickListener() {
        return this.onReplyShowClickListener;
    }

    public final void setOnReplyShowClickListener(@Nullable Function1<? super PostInfo.Comment, Unit> function1) {
        this.onReplyShowClickListener = function1;
    }

    public final void deleteCommentById(@NotNull String commentId) {
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        int size = getItems().size();
        for (int i = 0; i < size; i++) {
            PostInfo.Comment item = getItem(i);
            if (item != null) {
                if (Intrinsics.areEqual(item.getId(), commentId)) {
                    removeAt(i);
                    return;
                }
                List<PostInfo.Comment> childComment = item.getChildComment();
                int i2 = -1;
                if (childComment != null) {
                    Iterator<PostInfo.Comment> it = childComment.iterator();
                    int i3 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        PostInfo.Comment next = it.next();
                        if (Intrinsics.areEqual(next != null ? next.getId() : null, commentId)) {
                            i2 = i3;
                            break;
                        }
                        i3++;
                    }
                }
                if (i2 >= 0) {
                    PostInfo.Comment comment = getItems().get(i);
                    List<PostInfo.Comment> childComment2 = comment.getChildComment();
                    if (childComment2 != null) {
                        childComment2.remove(i2);
                    }
                    comment.setChildCommentCount(Integer.valueOf(Math.max(0, (comment.getChildCommentCount() != null ? r4.intValue() : 0) - 1)));
                    notifyItemChanged(i);
                }
            }
        }
    }

    public final void insertComment(@NotNull PostInfo.Comment newComment) {
        PostInfo.Comment item;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(newComment, "newComment");
        String parentId = newComment.getParentId();
        if (((parentId == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(parentId)) == null) ? 0L : longOrNull.longValue()) == 0) {
            add(0, newComment);
            return;
        }
        Iterator<PostInfo.Comment> it = getItems().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getId(), newComment.getParentId())) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0 && (item = getItem(i)) != null) {
            Integer childCommentCount = item.getChildCommentCount();
            item.setChildCommentCount(Integer.valueOf((childCommentCount != null ? childCommentCount.intValue() : 0) + 1));
            List<PostInfo.Comment> childComment = item.getChildComment();
            if (childComment == null) {
                childComment = new ArrayList<>();
            }
            childComment.add(0, newComment);
            item.setChildComment(childComment);
            set(i, item);
        }
    }

    public final void updateCommentPraiseStatus(@NotNull String commentId, boolean isPraise) {
        PostInfo.Comment comment;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        int size = getItems().size();
        int iIntValue = 0;
        int i = 0;
        while (true) {
            comment = null;
            Object obj = null;
            comment = null;
            if (i >= size) {
                i = -1;
                break;
            }
            PostInfo.Comment item = getItem(i);
            if (item != null) {
                if (Intrinsics.areEqual(item.getId(), commentId)) {
                    comment = item;
                    break;
                }
                List<PostInfo.Comment> childComment = item.getChildComment();
                if (childComment != null) {
                    Iterator<T> it = childComment.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        PostInfo.Comment comment2 = (PostInfo.Comment) next;
                        if (Intrinsics.areEqual(comment2 != null ? comment2.getId() : null, commentId)) {
                            obj = next;
                            break;
                        }
                    }
                    comment = (PostInfo.Comment) obj;
                }
                if (comment != null) {
                    break;
                }
            }
            i++;
        }
        if (i < 0 || comment == null || Intrinsics.areEqual(comment.isPraise(), String.valueOf(isPraise))) {
            return;
        }
        comment.setPraise(String.valueOf(isPraise));
        String praiseCount = comment.getPraiseCount();
        if (praiseCount != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(praiseCount)) != null) {
            iIntValue = intOrNull.intValue();
        }
        comment.setPraiseCount(String.valueOf(isPraise ? iIntValue + 1 : iIntValue - 1));
        notifyItemChanged(i);
    }

    public final void updatePostId(@Nullable String postId) {
        this.postId = postId;
    }

    public final void updatePostUserId(@Nullable String postUserId) {
        this.postUserId = postUserId;
    }

    /* JADX INFO: compiled from: CommentAdapter.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/CommentAdapter$CommentHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/adapter/CommentAdapter;Landroid/view/View;)V", "commentItemView", "Lcom/tmall/campus/community/post/ui/CommentItemView;", "kotlin.jvm.PlatformType", "secondaryCommentItemView", "showMoreTv", "Landroid/widget/TextView;", "bindData", "", "item", "Lcom/tmall/campus/ui/bean/PostInfo$Comment;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class CommentHolder extends RecyclerView.ViewHolder {
        public final CommentItemView commentItemView;
        public CommentItemView secondaryCommentItemView;
        public final TextView showMoreTv;
        public final /* synthetic */ CommentAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CommentHolder(@NotNull CommentAdapter commentAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = commentAdapter;
            this.commentItemView = (CommentItemView) itemView.findViewById(R$id.comment_item_view);
            this.showMoreTv = (TextView) itemView.findViewById(R$id.show_more_tv);
            this.secondaryCommentItemView = (CommentItemView) itemView.findViewById(R$id.secondary_comment_item_view);
        }

        public final void bindData(@NotNull final PostInfo.Comment item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.commentItemView.bindData(this.this$0.postId, this.this$0.postUserId, item);
            List<PostInfo.Comment> childComment = item.getChildComment();
            PostInfo.Comment comment = childComment != null ? (PostInfo.Comment) CollectionsKt___CollectionsKt.getOrNull(childComment, 0) : null;
            if (comment != null) {
                CommentItemView secondaryCommentItemView = this.secondaryCommentItemView;
                Intrinsics.checkNotNullExpressionValue(secondaryCommentItemView, "secondaryCommentItemView");
                ViewExtensionsKt.visible(secondaryCommentItemView);
                List<PostInfo.Comment> childComment2 = item.getChildComment();
                if (childComment2 != null) {
                }
                this.secondaryCommentItemView.bindData(this.this$0.postId, this.this$0.postUserId, comment);
                Integer childCommentCount = item.getChildCommentCount();
                iIntValue = (childCommentCount != null ? childCommentCount.intValue() : 0) - 1;
            } else {
                CommentItemView secondaryCommentItemView2 = this.secondaryCommentItemView;
                Intrinsics.checkNotNullExpressionValue(secondaryCommentItemView2, "secondaryCommentItemView");
                ViewExtensionsKt.gone(secondaryCommentItemView2);
                TextView showMoreTv = this.showMoreTv;
                Intrinsics.checkNotNullExpressionValue(showMoreTv, "showMoreTv");
                ViewExtensionsKt.gone(showMoreTv);
                Integer childCommentCount2 = item.getChildCommentCount();
                if (childCommentCount2 != null) {
                    iIntValue = childCommentCount2.intValue();
                }
            }
            if (iIntValue >= 1) {
                this.showMoreTv.setText(Resource.getString(R$string.comment_reply_show_placeholder, String.valueOf(iIntValue)));
                TextView showMoreTv2 = this.showMoreTv;
                Intrinsics.checkNotNullExpressionValue(showMoreTv2, "showMoreTv");
                final CommentAdapter commentAdapter = this.this$0;
                ViewExtensionsKt.setOnThrottleClickListener(showMoreTv2, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.CommentAdapter$CommentHolder$bindData$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        Function1<PostInfo.Comment, Unit> onReplyShowClickListener = commentAdapter.getOnReplyShowClickListener();
                        if (onReplyShowClickListener != null) {
                            onReplyShowClickListener.invoke(item);
                        }
                    }
                });
                TextView showMoreTv3 = this.showMoreTv;
                Intrinsics.checkNotNullExpressionValue(showMoreTv3, "showMoreTv");
                ViewExtensionsKt.visible(showMoreTv3);
                return;
            }
            TextView showMoreTv4 = this.showMoreTv;
            Intrinsics.checkNotNullExpressionValue(showMoreTv4, "showMoreTv");
            ViewExtensionsKt.gone(showMoreTv4);
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public CommentHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_comment_list, parent, false);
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
