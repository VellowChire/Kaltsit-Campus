package com.tmall.campus.community.topic.hot;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.topic.bean.PostHotTopic;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.expression.ExpressionManagerKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ResourceUtils;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HotTopicAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0007\u0016\u0017\u0018\u0019\u001a\u001b\u001cB\u000f\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0014J\"\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0014J \u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/community/topic/hot/HotTopicAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/community/topic/bean/PostHotTopic$LocalHotTopic;", "Lcom/tmall/campus/community/topic/hot/HotTopicAdapter$BaseTopicViewHolder;", "isFromSearch", "", "(Z)V", "getItemViewType", "", "position", "list", "", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "BaseTopicViewHolder", "Companion", "HotTopicViewHolder", "SpecialHotTopicViewHolder", "TopicCreateViewHolder", "TopicHeaderViewHolder", "TopicSearchViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class HotTopicAdapter extends BaseQuickAdapter<PostHotTopic.LocalHotTopic, BaseTopicViewHolder> {
    public final boolean isFromSearch;

    public HotTopicAdapter() {
        this(false, 1, null);
    }

    public HotTopicAdapter(boolean z) {
        super(null, 1, null);
        this.isFromSearch = z;
    }

    public /* synthetic */ HotTopicAdapter(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public int getItemViewType(int position, @NotNull List<? extends PostHotTopic.LocalHotTopic> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.isFromSearch) {
            PostHotTopic.LocalHotTopic localHotTopic = (PostHotTopic.LocalHotTopic) CollectionsKt___CollectionsKt.getOrNull(list, position);
            if (Intrinsics.areEqual(localHotTopic != null ? localHotTopic.getTopicId() : null, "创建话题")) {
                return 4;
            }
        }
        if (this.isFromSearch) {
            return 3;
        }
        PostHotTopic.LocalHotTopic localHotTopic2 = (PostHotTopic.LocalHotTopic) CollectionsKt___CollectionsKt.getOrNull(list, position);
        if (Intrinsics.areEqual(localHotTopic2 != null ? localHotTopic2.getTopicId() : null, "话题封面")) {
            return 5;
        }
        return position < 3 ? 1 : 2;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public BaseTopicViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_hot_topic_special, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new SpecialHotTopicViewHolder(viewInflate);
        }
        if (viewType == 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_hot_topic, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new HotTopicViewHolder(viewInflate2);
        }
        if (viewType == 3) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_hot_topic_search, parent, false);
            Intrinsics.checkNotNull(viewInflate3);
            return new TopicSearchViewHolder(viewInflate3);
        }
        if (viewType == 4) {
            View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_topic_create, parent, false);
            Intrinsics.checkNotNull(viewInflate4);
            return new TopicCreateViewHolder(viewInflate4);
        }
        if (viewType == 5) {
            View viewInflate5 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_topic_header, parent, false);
            Intrinsics.checkNotNull(viewInflate5);
            return new TopicHeaderViewHolder(viewInflate5);
        }
        View viewInflate6 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_hot_topic, parent, false);
        Intrinsics.checkNotNull(viewInflate6);
        return new HotTopicViewHolder(viewInflate6);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull BaseTopicViewHolder holder, int position, @Nullable PostHotTopic.LocalHotTopic item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.refresh(item, position);
    }

    /* JADX INFO: compiled from: HotTopicAdapter.kt */
    @Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u0004\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0011\u001a\u0004\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/community/topic/hot/HotTopicAdapter$BaseTopicViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "showSharp", "", "(Landroid/view/View;Z)V", "drawableSharp", "Landroid/graphics/drawable/Drawable;", "getDrawableSharp", "()Landroid/graphics/drawable/Drawable;", "tvContent", "Landroid/widget/TextView;", "getTvContent", "()Landroid/widget/TextView;", "tvContent$delegate", "Lkotlin/Lazy;", "tvTitle", "getTvTitle", "tvTitle$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/community/topic/bean/PostHotTopic$LocalHotTopic;", "position", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static class BaseTopicViewHolder extends RecyclerView.ViewHolder {

        @Nullable
        public final Drawable drawableSharp;

        /* JADX INFO: renamed from: tvContent$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvContent;

        /* JADX INFO: renamed from: tvTitle$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseTopicViewHolder(@NotNull final View itemView, boolean z) {
            Drawable drawable;
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.tvTitle = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.topic.hot.HotTopicAdapter$BaseTopicViewHolder$tvTitle$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) itemView.findViewById(R$id.tv_title);
                }
            });
            this.tvContent = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.topic.hot.HotTopicAdapter$BaseTopicViewHolder$tvContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) itemView.findViewById(R$id.tv_content);
                }
            });
            Drawable drawable2 = null;
            if (z && (drawable = Resource.INSTANCE.getDrawable(R$drawable.ic_topic_sharp)) != null) {
                drawable.setBounds(0, 0, (int) Resource.getDimens(R$dimen.dp_12), (int) Resource.getDimens(R$dimen.dp_12));
                drawable2 = drawable;
            }
            this.drawableSharp = drawable2;
        }

        public /* synthetic */ BaseTopicViewHolder(View view, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(view, (i & 2) != 0 ? false : z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TextView getTvTitle() {
            return (TextView) this.tvTitle.getValue();
        }

        private final TextView getTvContent() {
            return (TextView) this.tvContent.getValue();
        }

        @Nullable
        public final Drawable getDrawableSharp() {
            return this.drawableSharp;
        }

        public void refresh(@Nullable final PostHotTopic.LocalHotTopic itemInfo, int position) {
            if (itemInfo != null) {
                TextView tvTitle = getTvTitle();
                if (tvTitle != null) {
                    ExpressionManagerKt.setExpressionText(tvTitle, itemInfo.getTopicName());
                }
                TextView tvContent = getTvContent();
                if (tvContent != null) {
                    tvContent.setText(itemInfo.getDescription());
                }
                String cornerPic = itemInfo.getCornerPic();
                if (cornerPic == null || StringsKt__StringsJVMKt.isBlank(cornerPic)) {
                    TextView tvTitle2 = getTvTitle();
                    if (tvTitle2 != null) {
                        tvTitle2.setCompoundDrawables(this.drawableSharp, null, null, null);
                        return;
                    }
                    return;
                }
                Glide.with(this.itemView).load(itemInfo.getCornerPic()).into(new CustomTarget<Drawable>() { // from class: com.tmall.campus.community.topic.hot.HotTopicAdapter$BaseTopicViewHolder$refresh$1$1
                    @Override // com.bumptech.glide.request.target.Target
                    public void onLoadCleared(@Nullable Drawable placeholder) {
                    }

                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                        onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                    }

                    public void onResourceReady(@NotNull Drawable resource, @Nullable Transition<? super Drawable> transition) {
                        Intrinsics.checkNotNullParameter(resource, "resource");
                        if (itemInfo.getCornerWidth() == null || itemInfo.getCornerHeight() == null) {
                            TextView tvTitle3 = this.getTvTitle();
                            if (tvTitle3 != null) {
                                tvTitle3.setCompoundDrawablesWithIntrinsicBounds(this.getDrawableSharp(), (Drawable) null, resource, (Drawable) null);
                                return;
                            }
                            return;
                        }
                        ResourceUtils resourceUtils = ResourceUtils.INSTANCE;
                        resource.setBounds(0, 0, resourceUtils.dp2px(itemInfo.getCornerWidth().intValue()), resourceUtils.dp2px(itemInfo.getCornerHeight().intValue()));
                        TextView tvTitle4 = this.getTvTitle();
                        if (tvTitle4 != null) {
                            tvTitle4.setCompoundDrawables(this.getDrawableSharp(), null, resource, null);
                        }
                    }

                    @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                    public void onLoadFailed(@Nullable Drawable errorDrawable) {
                        TextView tvTitle3 = this.getTvTitle();
                        if (tvTitle3 != null) {
                            tvTitle3.setCompoundDrawables(this.getDrawableSharp(), null, null, null);
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: HotTopicAdapter.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\b¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/community/topic/hot/HotTopicAdapter$HotTopicViewHolder;", "Lcom/tmall/campus/community/topic/hot/HotTopicAdapter$BaseTopicViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "tvNum", "Landroid/widget/TextView;", "getTvNum", "()Landroid/widget/TextView;", "tvNum$delegate", "Lkotlin/Lazy;", "tvPv", "getTvPv", "tvPv$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/community/topic/bean/PostHotTopic$LocalHotTopic;", "position", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nHotTopicAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HotTopicAdapter.kt\ncom/tmall/campus/community/topic/hot/HotTopicAdapter$HotTopicViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
    public static final class HotTopicViewHolder extends BaseTopicViewHolder {

        /* JADX INFO: renamed from: tvNum$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvNum;

        /* JADX INFO: renamed from: tvPv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvPv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HotTopicViewHolder(@NotNull final View itemView) {
            super(itemView, false, 2, null);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.tvNum = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.topic.hot.HotTopicAdapter$HotTopicViewHolder$tvNum$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.tv_num);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvPv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.topic.hot.HotTopicAdapter$HotTopicViewHolder$tvPv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.tv_pv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
        }

        public final TextView getTvNum() {
            return (TextView) this.tvNum.getValue();
        }

        public final TextView getTvPv() {
            return (TextView) this.tvPv.getValue();
        }

        @Override // com.tmall.campus.community.topic.hot.HotTopicAdapter.BaseTopicViewHolder
        public void refresh(@Nullable PostHotTopic.LocalHotTopic itemInfo, int position) {
            super.refresh(itemInfo, position);
            if (itemInfo != null) {
                getTvNum().setText(String.valueOf(position + 1));
                Long pv = itemInfo.getPv();
                if (pv != null) {
                    getTvPv().setText(PostUtils.INSTANCE.formatViewCount((int) pv.longValue()));
                }
            }
        }
    }

    /* JADX INFO: compiled from: HotTopicAdapter.kt */
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/community/topic/hot/HotTopicAdapter$SpecialHotTopicViewHolder;", "Lcom/tmall/campus/community/topic/hot/HotTopicAdapter$BaseTopicViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "ivNum", "Landroid/widget/ImageView;", "getIvNum", "()Landroid/widget/ImageView;", "ivNum$delegate", "Lkotlin/Lazy;", "tvPv", "Landroid/widget/TextView;", "getTvPv", "()Landroid/widget/TextView;", "tvPv$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/community/topic/bean/PostHotTopic$LocalHotTopic;", "position", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nHotTopicAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HotTopicAdapter.kt\ncom/tmall/campus/community/topic/hot/HotTopicAdapter$SpecialHotTopicViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
    public static final class SpecialHotTopicViewHolder extends BaseTopicViewHolder {

        /* JADX INFO: renamed from: ivNum$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivNum;

        /* JADX INFO: renamed from: tvPv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvPv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SpecialHotTopicViewHolder(@NotNull final View itemView) {
            super(itemView, false, 2, null);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.ivNum = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.topic.hot.HotTopicAdapter$SpecialHotTopicViewHolder$ivNum$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.iv_num);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.tvPv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.topic.hot.HotTopicAdapter$SpecialHotTopicViewHolder$tvPv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.tv_pv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
        }

        public final ImageView getIvNum() {
            return (ImageView) this.ivNum.getValue();
        }

        private final TextView getTvPv() {
            return (TextView) this.tvPv.getValue();
        }

        @Override // com.tmall.campus.community.topic.hot.HotTopicAdapter.BaseTopicViewHolder
        public void refresh(@Nullable PostHotTopic.LocalHotTopic itemInfo, int position) {
            Long pv;
            super.refresh(itemInfo, position);
            if (position == 0) {
                getIvNum().setImageResource(R$drawable.ic_special_one);
                this.itemView.setPadding(0, (int) Resource.getDimens(R$dimen.dp_20), (int) Resource.getDimens(R$dimen.dp_14), (int) Resource.getDimens(R$dimen.dp_8));
            } else if (position == 1) {
                getIvNum().setImageResource(R$drawable.ic_special_two);
                this.itemView.setPadding(0, (int) Resource.getDimens(R$dimen.dp_8), (int) Resource.getDimens(R$dimen.dp_14), (int) Resource.getDimens(R$dimen.dp_8));
            } else if (position == 2) {
                getIvNum().setImageResource(R$drawable.ic_special_three);
                this.itemView.setPadding(0, (int) Resource.getDimens(R$dimen.dp_8), (int) Resource.getDimens(R$dimen.dp_14), (int) Resource.getDimens(R$dimen.dp_8));
            }
            if (itemInfo == null || (pv = itemInfo.getPv()) == null) {
                return;
            }
            getTvPv().setText(PostUtils.INSTANCE.formatViewCount((int) pv.longValue()));
        }
    }

    /* JADX INFO: compiled from: HotTopicAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/community/topic/hot/HotTopicAdapter$TopicSearchViewHolder;", "Lcom/tmall/campus/community/topic/hot/HotTopicAdapter$BaseTopicViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class TopicSearchViewHolder extends BaseTopicViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TopicSearchViewHolder(@NotNull View itemView) {
            super(itemView, true);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    /* JADX INFO: compiled from: HotTopicAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/community/topic/hot/HotTopicAdapter$TopicHeaderViewHolder;", "Lcom/tmall/campus/community/topic/hot/HotTopicAdapter$BaseTopicViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class TopicHeaderViewHolder extends BaseTopicViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TopicHeaderViewHolder(@NotNull View itemView) {
            super(itemView, false, 2, null);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    /* JADX INFO: compiled from: HotTopicAdapter.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0011\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\r¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/community/topic/hot/HotTopicAdapter$TopicCreateViewHolder;", "Lcom/tmall/campus/community/topic/hot/HotTopicAdapter$BaseTopicViewHolder;", "Lcom/tmall/campus/community/topic/bean/PostHotTopic$LocalHotTopic;", "itemInfo", "", "position", "", "refresh", "(Lcom/tmall/campus/community/topic/bean/PostHotTopic$LocalHotTopic;I)V", "Landroid/widget/TextView;", "tvDesc$delegate", "Lkotlin/Lazy;", "getTvDesc", "()Landroid/widget/TextView;", "tvDesc", "tvCreate$delegate", "getTvCreate", "tvCreate", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class TopicCreateViewHolder extends BaseTopicViewHolder {

        /* JADX INFO: renamed from: tvCreate$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvCreate;

        /* JADX INFO: renamed from: tvDesc$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvDesc;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TopicCreateViewHolder(@NotNull final View itemView) {
            super(itemView, false, 2, null);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.tvDesc = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.topic.hot.HotTopicAdapter$TopicCreateViewHolder$tvDesc$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.tv_desc);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvCreate = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.topic.hot.HotTopicAdapter$TopicCreateViewHolder$tvCreate$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.tv_create);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
        }

        public final TextView getTvDesc() {
            return (TextView) this.tvDesc.getValue();
        }

        @Override // com.tmall.campus.community.topic.hot.HotTopicAdapter.BaseTopicViewHolder
        public void refresh(@Nullable PostHotTopic.LocalHotTopic itemInfo, int position) {
            String topicName;
            super.refresh(itemInfo, position);
            if (itemInfo == null || (topicName = itemInfo.getTopicName()) == null) {
                return;
            }
            String str = '#' + topicName;
            TextView tvDesc = getTvDesc();
            String string = AppInfo.getAppContext().getString(R$string.create_topic_desc, str);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextViewExtensionsKt.setHighlight(tvDesc, string, str, "#191919");
        }
    }
}
