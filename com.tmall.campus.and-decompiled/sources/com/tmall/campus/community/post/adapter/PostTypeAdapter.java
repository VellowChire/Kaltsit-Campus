package com.tmall.campus.community.post.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.post.adapter.PostTypeAdapter;
import com.tmall.campus.community.post.bean.PostTemplate;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.AppInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostTypeAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001+B\u0007¢\u0006\u0004\b)\u0010*J#\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR<\u0010\u0013\u001a\u001c\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0012\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R0\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010$R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/PostTypeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/community/post/adapter/PostTypeAdapter$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/tmall/campus/community/post/adapter/PostTypeAdapter$ViewHolder;", "viewHolder", "position", "", "onBindViewHolder", "(Lcom/tmall/campus/community/post/adapter/PostTypeAdapter$ViewHolder;I)V", "getItemCount", "()I", "Lkotlin/Function2;", "Lcom/tmall/campus/community/post/bean/PostTemplate$Category;", "Lkotlin/Function0;", "onFirstTypeInterceptor", "Lkotlin/jvm/functions/Function2;", "getOnFirstTypeInterceptor", "()Lkotlin/jvm/functions/Function2;", "setOnFirstTypeInterceptor", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function1;", "onFirstTypeSelected", "Lkotlin/jvm/functions/Function1;", "getOnFirstTypeSelected", "()Lkotlin/jvm/functions/Function1;", "setOnFirstTypeSelected", "(Lkotlin/jvm/functions/Function1;)V", "", "data", "Ljava/util/List;", "curSelectedPosition", "I", "lastSelectedPosition", "", "isNormalPost", "Z", "<init>", "()V", "ViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPostTypeAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostTypeAdapter.kt\ncom/tmall/campus/community/post/adapter/PostTypeAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1#2:86\n350#3,7:87\n*S KotlinDebug\n*F\n+ 1 PostTypeAdapter.kt\ncom/tmall/campus/community/post/adapter/PostTypeAdapter\n*L\n37#1:87,7\n*E\n"})
public final class PostTypeAdapter extends RecyclerView.Adapter<ViewHolder> {

    @Nullable
    public Function2<? super PostTemplate.Category, ? super Function0<Unit>, Unit> onFirstTypeInterceptor;

    @Nullable
    public Function1<? super PostTemplate.Category, Unit> onFirstTypeSelected;

    @NotNull
    public final List<PostTemplate.Category> data = new ArrayList();
    public int curSelectedPosition = -1;
    public int lastSelectedPosition = -1;
    public boolean isNormalPost = true;

    @Nullable
    public final Function2<PostTemplate.Category, Function0<Unit>, Unit> getOnFirstTypeInterceptor() {
        return this.onFirstTypeInterceptor;
    }

    @Nullable
    public final Function1<PostTemplate.Category, Unit> getOnFirstTypeSelected() {
        return this.onFirstTypeSelected;
    }

    /* JADX INFO: compiled from: PostTypeAdapter.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/PostTypeAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tmall/campus/community/post/bean/PostTemplate$Category;", "item", "", "position", "", "bindData", "(Lcom/tmall/campus/community/post/bean/PostTemplate$Category;I)V", "updateSelectUI", "Landroid/view/View;", "itemView", "Landroid/view/View;", "getItemView", "()Landroid/view/View;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "tvType", "Landroid/widget/TextView;", "<init>", "(Lcom/tmall/campus/community/post/adapter/PostTypeAdapter;Landroid/view/View;)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nPostTypeAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostTypeAdapter.kt\ncom/tmall/campus/community/post/adapter/PostTypeAdapter$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final View itemView;
        public final /* synthetic */ PostTypeAdapter this$0;
        public final TextView tvType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PostTypeAdapter postTypeAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = postTypeAdapter;
            this.itemView = itemView;
            this.tvType = (TextView) itemView.findViewById(R$id.tv_type);
        }

        public final void bindData(@NotNull final PostTemplate.Category item, final int position) {
            Resource resource;
            int i;
            Function1<PostTemplate.Category, Unit> onFirstTypeSelected;
            Intrinsics.checkNotNullParameter(item, "item");
            TextView textView = this.tvType;
            if (this.this$0.isNormalPost) {
                resource = Resource.INSTANCE;
                i = R$drawable.bg_post_type;
            } else {
                resource = Resource.INSTANCE;
                i = R$drawable.bg_post_type_ai;
            }
            textView.setBackground(resource.getDrawable(i));
            this.tvType.setTextColor(ContextCompat.getColorStateList(AppInfo.getAppContext(), this.this$0.isNormalPost ? R$color.text_post_type_normal : R$color.text_post_type_ai));
            String name = item.getName();
            if (name != null) {
                this.tvType.setText(name);
            }
            this.tvType.setEnabled(position == this.this$0.curSelectedPosition);
            if (position == 0 && this.this$0.curSelectedPosition == 0 && (onFirstTypeSelected = this.this$0.getOnFirstTypeSelected()) != null) {
                onFirstTypeSelected.invoke(item);
            }
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            final PostTypeAdapter postTypeAdapter = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(itemView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.PostTypeAdapter$ViewHolder$bindData$2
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
                    Unit unit;
                    Function2<PostTemplate.Category, Function0<Unit>, Unit> onFirstTypeInterceptor = postTypeAdapter.getOnFirstTypeInterceptor();
                    if (onFirstTypeInterceptor != null) {
                        final PostTemplate.Category category = item;
                        final PostTypeAdapter.ViewHolder viewHolder = this;
                        final int i2 = position;
                        onFirstTypeInterceptor.mo86887invoke(category, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.PostTypeAdapter$ViewHolder$bindData$2.1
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
                                viewHolder.updateSelectUI(category, i2);
                            }
                        });
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        this.updateSelectUI(item, position);
                    }
                }
            });
        }

        public final void updateSelectUI(PostTemplate.Category item, int position) {
            this.this$0.curSelectedPosition = position;
            if (this.this$0.lastSelectedPosition != this.this$0.curSelectedPosition) {
                PostTypeAdapter postTypeAdapter = this.this$0;
                postTypeAdapter.notifyItemChanged(postTypeAdapter.lastSelectedPosition);
                this.this$0.notifyItemChanged(position);
            }
            PostTypeAdapter postTypeAdapter2 = this.this$0;
            postTypeAdapter2.lastSelectedPosition = postTypeAdapter2.curSelectedPosition;
            Function1<PostTemplate.Category, Unit> onFirstTypeSelected = this.this$0.getOnFirstTypeSelected();
            if (onFirstTypeSelected != null) {
                onFirstTypeSelected.invoke(item);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_post_type, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        viewHolder.bindData(this.data.get(position), position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}
