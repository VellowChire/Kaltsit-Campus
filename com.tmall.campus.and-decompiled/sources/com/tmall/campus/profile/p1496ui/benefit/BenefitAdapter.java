package com.tmall.campus.profile.p1496ui.benefit;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.bizwebview.plugin.Navigator;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.profile.R$drawable;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.R$string;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import com.tmall.campus.user.UserCenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt___StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BenefitAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007\"#$%&'(B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0013\u001a\u00020\nH\u0016J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0018\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u0018\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\nH\u0016J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0002H\u0016J$\u0010!\u001a\u00020\u00172\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\nR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "benefitItems", "", "", "narrowWidth", "", "onAuthCheck", "Lkotlin/Function0;", "", "getOnAuthCheck", "()Lkotlin/jvm/functions/Function0;", "setOnAuthCheck", "(Lkotlin/jvm/functions/Function0;)V", "wideWidth", "getItemCount", "getItemViewType", "position", "jumpToUrl", "", "url", "", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onViewDetachedFromWindow", "setContent", "BaseViewHolder", "Companion", "EcItemViewHolder", "ExchangeItemViewHolder", "PointWithdrawViewHolder", "PostTopicViewHolder", "VerticalImageSpan", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nBenefitAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BenefitAdapter.kt\ncom/tmall/campus/profile/ui/benefit/BenefitAdapter\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,590:1\n29#2:591\n*S KotlinDebug\n*F\n+ 1 BenefitAdapter.kt\ncom/tmall/campus/profile/ui/benefit/BenefitAdapter\n*L\n116#1:591\n*E\n"})
public final class BenefitAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    @NotNull
    public List<? extends Object> benefitItems;

    @NotNull
    public final Context context;
    public int narrowWidth;

    @Nullable
    public Function0<Boolean> onAuthCheck;
    public int wideWidth;

    public BenefitAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.benefitItems = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.benefitItems, position % this.benefitItems.size());
        if (orNull instanceof ProfileFrameworkV2Info.EcItem) {
            return 0;
        }
        if (orNull instanceof ProfileFrameworkV2Info.ExchangeItem) {
            return 1;
        }
        if (orNull instanceof ProfileFrameworkV2Info.PointWithdraw) {
            return 2;
        }
        return orNull instanceof ProfileFrameworkV2Info.PostTopic ? 3 : 0;
    }

    @Nullable
    public final Function0<Boolean> getOnAuthCheck() {
        return this.onAuthCheck;
    }

    public final void setOnAuthCheck(@Nullable Function0<Boolean> function0) {
        this.onAuthCheck = function0;
    }

    public final void setContent(@NotNull List<? extends Object> benefitItems, int narrowWidth, int wideWidth) {
        Intrinsics.checkNotNullParameter(benefitItems, "benefitItems");
        this.benefitItems = benefitItems;
        this.narrowWidth = narrowWidth;
        this.wideWidth = wideWidth;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_benefit_ec_item, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new EcItemViewHolder(this, viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_benefit_exchange_item, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new ExchangeItemViewHolder(this, viewInflate2);
        }
        if (viewType == 2) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_benefit_point_withdraw, parent, false);
            Intrinsics.checkNotNull(viewInflate3);
            return new PointWithdrawViewHolder(this, viewInflate3);
        }
        if (viewType == 3) {
            View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_benefit_post_topic, parent, false);
            Intrinsics.checkNotNull(viewInflate4);
            return new PostTopicViewHolder(this, viewInflate4);
        }
        View viewInflate5 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_benefit_ec_item, parent, false);
        Intrinsics.checkNotNull(viewInflate5);
        return new EcItemViewHolder(this, viewInflate5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.benefitItems, position % this.benefitItems.size());
        if (holder instanceof EcItemViewHolder) {
            EcItemViewHolder ecItemViewHolder = (EcItemViewHolder) holder;
            ProfileFrameworkV2Info.EcItem ecItem = orNull instanceof ProfileFrameworkV2Info.EcItem ? (ProfileFrameworkV2Info.EcItem) orNull : null;
            if (ecItem == null) {
                return;
            }
            ecItemViewHolder.bind(ecItem);
            return;
        }
        if (holder instanceof ExchangeItemViewHolder) {
            ExchangeItemViewHolder exchangeItemViewHolder = (ExchangeItemViewHolder) holder;
            ProfileFrameworkV2Info.ExchangeItem exchangeItem = orNull instanceof ProfileFrameworkV2Info.ExchangeItem ? (ProfileFrameworkV2Info.ExchangeItem) orNull : null;
            if (exchangeItem == null) {
                return;
            }
            exchangeItemViewHolder.bind(exchangeItem);
            return;
        }
        if (holder instanceof PointWithdrawViewHolder) {
            PointWithdrawViewHolder pointWithdrawViewHolder = (PointWithdrawViewHolder) holder;
            ProfileFrameworkV2Info.PointWithdraw pointWithdraw = orNull instanceof ProfileFrameworkV2Info.PointWithdraw ? (ProfileFrameworkV2Info.PointWithdraw) orNull : null;
            if (pointWithdraw == null) {
                return;
            }
            pointWithdrawViewHolder.bind(pointWithdraw);
            return;
        }
        if (holder instanceof PostTopicViewHolder) {
            PostTopicViewHolder postTopicViewHolder = (PostTopicViewHolder) holder;
            ProfileFrameworkV2Info.PostTopic postTopic = orNull instanceof ProfileFrameworkV2Info.PostTopic ? (ProfileFrameworkV2Info.PostTopic) orNull : null;
            if (postTopic == null) {
                return;
            }
            postTopicViewHolder.bind(postTopic);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.benefitItems.isEmpty() ? 0 : Integer.MAX_VALUE;
    }

    public final void jumpToUrl(@Nullable String url) {
        Navigator navigator = Navigator.INSTANCE;
        Context context = this.context;
        if (url != null) {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            if (uri == null) {
                return;
            }
            Navigator.openPage$default(navigator, context, uri, null, 4, null);
        }
    }

    /* JADX INFO: compiled from: BenefitAdapter.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010$\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00138\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00138\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\u0017R\u001c\u0010 \u001a\u0004\u0018\u00010\u00138\u0004X\u0084\u0004¢\u0006\f\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00138\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\u0017¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter$BaseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "progress", "", "updateTransition", "(F)V", "Landroidx/cardview/widget/CardView;", "card", "Landroidx/cardview/widget/CardView;", "getCard", "()Landroidx/cardview/widget/CardView;", "Landroid/view/View;", "layoutCompact", "Landroid/view/View;", "getLayoutCompact", "()Landroid/view/View;", "layoutExpanded", "getLayoutExpanded", "Landroid/widget/TextView;", "tvCompactTitle", "Landroid/widget/TextView;", "getTvCompactTitle", "()Landroid/widget/TextView;", "tvExpandedTitle", "getTvExpandedTitle", "tvCompactSubtitle", "getTvCompactSubtitle", "tvExpandedSubtitle", "getTvExpandedSubtitle", "tvExpandedDown1", "getTvExpandedDown1", "tvExpandedDown2", "getTvExpandedDown2", "tvCompactDown", "getTvCompactDown", "itemView", "<init>", "(Landroid/view/View;)V", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nBenefitAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BenefitAdapter.kt\ncom/tmall/campus/profile/ui/benefit/BenefitAdapter$BaseViewHolder\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,590:1\n441#2:591\n441#2:592\n441#2:593\n441#2:594\n441#2:595\n441#2:596\n441#2:597\n441#2:598\n441#2:599\n441#2:600\n441#2:601\n441#2:602\n*S KotlinDebug\n*F\n+ 1 BenefitAdapter.kt\ncom/tmall/campus/profile/ui/benefit/BenefitAdapter$BaseViewHolder\n*L\n137#1:591\n138#1:592\n140#1:593\n141#1:594\n142#1:595\n145#1:596\n146#1:597\n148#1:598\n149#1:599\n150#1:600\n151#1:601\n152#1:602\n*E\n"})
    public static abstract class BaseViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final CardView card;

        @NotNull
        public final View layoutCompact;

        @NotNull
        public final View layoutExpanded;

        @Nullable
        public final TextView tvCompactDown;

        @Nullable
        public final TextView tvCompactSubtitle;

        @Nullable
        public final TextView tvCompactTitle;

        @Nullable
        public final TextView tvExpandedDown1;

        @Nullable
        public final TextView tvExpandedDown2;

        @Nullable
        public final TextView tvExpandedSubtitle;

        @Nullable
        public final TextView tvExpandedTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(R$id.card_root);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            CardView cardView = (CardView) viewFindViewById;
            this.card = cardView;
            View viewFindViewById2 = itemView.findViewById(R$id.layout_compact);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.layoutCompact = viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.layout_expanded);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.layoutExpanded = viewFindViewById3;
            TextView textView = (TextView) itemView.findViewById(R$id.tv_compact_title);
            this.tvCompactTitle = textView;
            TextView textView2 = (TextView) itemView.findViewById(R$id.tv_expanded_title);
            this.tvExpandedTitle = textView2;
            TextView textView3 = (TextView) itemView.findViewById(R$id.tv_compact_subtitle);
            this.tvCompactSubtitle = textView3;
            TextView textView4 = (TextView) itemView.findViewById(R$id.tv_expanded_subtitle);
            this.tvExpandedSubtitle = textView4;
            TextView textView5 = (TextView) itemView.findViewById(R$id.tv_expanded_down1);
            this.tvExpandedDown1 = textView5;
            TextView textView6 = (TextView) itemView.findViewById(R$id.tv_expanded_down2);
            this.tvExpandedDown2 = textView6;
            TextView textView7 = (TextView) itemView.findViewById(R$id.tv_compact_down);
            this.tvCompactDown = textView7;
            if (UserCenter.INSTANCE.isStudentOrSeniorAuthed()) {
                cardView.setBackgroundResource(R$drawable.bg_benefit_card_item);
                if (textView != null) {
                    textView.setTextColor(Color.parseColor("#844753"));
                }
                if (textView2 != null) {
                    textView2.setTextColor(Color.parseColor("#844753"));
                }
                if (textView3 != null) {
                    textView3.setTextColor(Color.parseColor("#FF2842"));
                }
                if (textView4 != null) {
                    textView4.setTextColor(Color.parseColor("#FF2842"));
                }
                if (textView7 != null) {
                    textView7.setTextColor(Color.parseColor("#FF2842"));
                    return;
                }
                return;
            }
            cardView.setBackgroundResource(R$drawable.bg_benefit_card_not_auth_item);
            if (textView != null) {
                textView.setTextColor(Color.parseColor("#5C6B8C"));
            }
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor("#5C6B8C"));
            }
            if (textView3 != null) {
                textView3.setTextColor(Color.parseColor("#F28723"));
            }
            if (textView4 != null) {
                textView4.setTextColor(Color.parseColor("#F28723"));
            }
            if (textView5 != null) {
                textView5.setTextColor(Color.parseColor("#F28723"));
            }
            if (textView6 != null) {
                textView6.setTextColor(Color.parseColor("#F28723"));
            }
            if (textView7 != null) {
                textView7.setTextColor(Color.parseColor("#F28723"));
            }
        }

        @NotNull
        public final View getLayoutCompact() {
            return this.layoutCompact;
        }

        @Nullable
        public final TextView getTvCompactTitle() {
            return this.tvCompactTitle;
        }

        @Nullable
        public final TextView getTvExpandedTitle() {
            return this.tvExpandedTitle;
        }

        @Nullable
        public final TextView getTvCompactSubtitle() {
            return this.tvCompactSubtitle;
        }

        @Nullable
        public final TextView getTvExpandedSubtitle() {
            return this.tvExpandedSubtitle;
        }

        @Nullable
        public final TextView getTvExpandedDown1() {
            return this.tvExpandedDown1;
        }

        @Nullable
        public final TextView getTvExpandedDown2() {
            return this.tvExpandedDown2;
        }

        @Nullable
        public final TextView getTvCompactDown() {
            return this.tvCompactDown;
        }

        public final void updateTransition(float progress) {
            this.layoutExpanded.setAlpha(progress);
            this.layoutCompact.setAlpha(1.0f - progress);
        }
    }

    /* JADX INFO: compiled from: BenefitAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter$EcItemViewHolder;", "Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter$BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter;Landroid/view/View;)V", "ivCompact", "Landroid/widget/ImageView;", "ivCompactDown", "ivExpanded1", "ivExpanded2", "ivExpandedDown1", "ivExpandedDown2", "bind", "", "item", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$EcItem;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class EcItemViewHolder extends BaseViewHolder {

        @NotNull
        public final ImageView ivCompact;

        @NotNull
        public final ImageView ivCompactDown;

        @NotNull
        public final ImageView ivExpanded1;

        @NotNull
        public final ImageView ivExpanded2;

        @NotNull
        public final ImageView ivExpandedDown1;

        @NotNull
        public final ImageView ivExpandedDown2;
        public final /* synthetic */ BenefitAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EcItemViewHolder(@NotNull BenefitAdapter benefitAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = benefitAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_compact);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivCompact = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.iv_expanded1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.ivExpanded1 = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.iv_expanded2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.ivExpanded2 = (ImageView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.iv_expanded_down1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.ivExpandedDown1 = (ImageView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.iv_expanded_down2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.ivExpandedDown2 = (ImageView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R$id.iv_compact_down);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.ivCompactDown = (ImageView) viewFindViewById6;
        }

        public final void bind(@NotNull final ProfileFrameworkV2Info.EcItem item) {
            ProfileFrameworkV2Info.EcItemDetail ecItemDetail;
            ProfileFrameworkV2Info.EcItemDetail ecItemDetail2;
            String icon;
            ProfileFrameworkV2Info.EcItemDetail ecItemDetail3;
            String icon2;
            ProfileFrameworkV2Info.EcItemDetail ecItemDetail4;
            String icon3;
            ProfileFrameworkV2Info.EcItemDetail ecItemDetail5;
            ProfileFrameworkV2Info.EcItemDetail ecItemDetail6;
            Intrinsics.checkNotNullParameter(item, "item");
            TextView tvCompactTitle = getTvCompactTitle();
            if (tvCompactTitle != null) {
                tvCompactTitle.setText(item.getTitle());
            }
            List<ProfileFrameworkV2Info.EcItemDetail> items = item.getItems();
            String desc = null;
            String desc2 = (items == null || (ecItemDetail6 = (ProfileFrameworkV2Info.EcItemDetail) CollectionsKt___CollectionsKt.getOrNull(items, 0)) == null) ? null : ecItemDetail6.getDesc();
            List<ProfileFrameworkV2Info.EcItemDetail> items2 = item.getItems();
            String desc3 = (items2 == null || (ecItemDetail5 = (ProfileFrameworkV2Info.EcItemDetail) CollectionsKt___CollectionsKt.getOrNull(items2, 1)) == null) ? null : ecItemDetail5.getDesc();
            if (desc2 == null || StringsKt__StringsJVMKt.isBlank(desc2)) {
                ViewExtensionsKt.gone(this.ivCompactDown);
                TextView tvCompactDown = getTvCompactDown();
                if (tvCompactDown != null) {
                    ViewExtensionsKt.gone(tvCompactDown);
                }
            } else {
                ViewExtensionsKt.visible(this.ivCompactDown);
                TextView tvCompactDown2 = getTvCompactDown();
                if (tvCompactDown2 != null) {
                    ViewExtensionsKt.visible(tvCompactDown2);
                }
                TextView tvCompactDown3 = getTvCompactDown();
                if (tvCompactDown3 != null) {
                    tvCompactDown3.setText(desc2);
                }
            }
            List<ProfileFrameworkV2Info.EcItemDetail> items3 = item.getItems();
            if (items3 != null && (ecItemDetail4 = (ProfileFrameworkV2Info.EcItemDetail) CollectionsKt___CollectionsKt.getOrNull(items3, 0)) != null && (icon3 = ecItemDetail4.getIcon()) != null) {
                ImageViewExtensionsKt.load(this.ivCompact, icon3, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            String desc4 = item.getDesc();
            if (desc4 == null || StringsKt__StringsJVMKt.isBlank(desc4)) {
                TextView tvCompactSubtitle = getTvCompactSubtitle();
                if (tvCompactSubtitle != null) {
                    ViewExtensionsKt.gone(tvCompactSubtitle);
                }
            } else {
                TextView tvCompactSubtitle2 = getTvCompactSubtitle();
                if (tvCompactSubtitle2 != null) {
                    ViewExtensionsKt.visible(tvCompactSubtitle2);
                }
                ViewExtensionsKt.gone(this.ivCompactDown);
                TextView tvCompactDown4 = getTvCompactDown();
                if (tvCompactDown4 != null) {
                    ViewExtensionsKt.gone(tvCompactDown4);
                }
                TextView tvCompactSubtitle3 = getTvCompactSubtitle();
                if (tvCompactSubtitle3 != null) {
                    tvCompactSubtitle3.setText(desc4);
                }
            }
            TextView tvExpandedTitle = getTvExpandedTitle();
            if (tvExpandedTitle != null) {
                tvExpandedTitle.setText(item.getTitle());
            }
            List<ProfileFrameworkV2Info.EcItemDetail> items4 = item.getItems();
            if (items4 != null && (ecItemDetail3 = (ProfileFrameworkV2Info.EcItemDetail) CollectionsKt___CollectionsKt.getOrNull(items4, 0)) != null && (icon2 = ecItemDetail3.getIcon()) != null) {
                ImageViewExtensionsKt.load(this.ivExpanded1, icon2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            List<ProfileFrameworkV2Info.EcItemDetail> items5 = item.getItems();
            if (items5 != null && (ecItemDetail2 = (ProfileFrameworkV2Info.EcItemDetail) CollectionsKt___CollectionsKt.getOrNull(items5, 1)) != null && (icon = ecItemDetail2.getIcon()) != null) {
                ImageViewExtensionsKt.load(this.ivExpanded2, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            TextView tvExpandedDown1 = getTvExpandedDown1();
            if (tvExpandedDown1 != null) {
                ViewExtensionsKt.visible(tvExpandedDown1);
            }
            TextView tvExpandedDown2 = getTvExpandedDown2();
            if (tvExpandedDown2 != null) {
                ViewExtensionsKt.visible(tvExpandedDown2);
            }
            if (desc2 == null || StringsKt__StringsJVMKt.isBlank(desc2)) {
                ViewExtensionsKt.gone(this.ivExpandedDown1);
                TextView tvExpandedDown12 = getTvExpandedDown1();
                if (tvExpandedDown12 != null) {
                    ViewExtensionsKt.gone(tvExpandedDown12);
                }
            } else {
                ViewExtensionsKt.visible(this.ivExpandedDown1);
                TextView tvExpandedDown13 = getTvExpandedDown1();
                if (tvExpandedDown13 != null) {
                    ViewExtensionsKt.visible(tvExpandedDown13);
                }
                TextView tvExpandedDown14 = getTvExpandedDown1();
                if (tvExpandedDown14 != null) {
                    tvExpandedDown14.setText(desc2);
                }
            }
            if (desc3 == null || StringsKt__StringsJVMKt.isBlank(desc3)) {
                ViewExtensionsKt.gone(this.ivExpandedDown2);
                TextView tvExpandedDown22 = getTvExpandedDown2();
                if (tvExpandedDown22 != null) {
                    ViewExtensionsKt.gone(tvExpandedDown22);
                }
            } else {
                ViewExtensionsKt.visible(this.ivExpandedDown2);
                TextView tvExpandedDown23 = getTvExpandedDown2();
                if (tvExpandedDown23 != null) {
                    ViewExtensionsKt.visible(tvExpandedDown23);
                }
                TextView tvExpandedDown24 = getTvExpandedDown2();
                if (tvExpandedDown24 != null) {
                    tvExpandedDown24.setText(desc3);
                }
            }
            TextView tvExpandedDown25 = getTvExpandedDown2();
            if (tvExpandedDown25 != null) {
                List<ProfileFrameworkV2Info.EcItemDetail> items6 = item.getItems();
                if (items6 != null && (ecItemDetail = (ProfileFrameworkV2Info.EcItemDetail) CollectionsKt___CollectionsKt.getOrNull(items6, 1)) != null) {
                    desc = ecItemDetail.getDesc();
                }
                tvExpandedDown25.setText(desc);
            }
            String fullDesc = item.getFullDesc();
            if (fullDesc == null || StringsKt__StringsJVMKt.isBlank(fullDesc)) {
                TextView tvExpandedSubtitle = getTvExpandedSubtitle();
                if (tvExpandedSubtitle != null) {
                    ViewExtensionsKt.gone(tvExpandedSubtitle);
                }
            } else {
                TextView tvExpandedSubtitle2 = getTvExpandedSubtitle();
                if (tvExpandedSubtitle2 != null) {
                    ViewExtensionsKt.visible(tvExpandedSubtitle2);
                }
                ViewExtensionsKt.gone(this.ivExpandedDown1);
                TextView tvExpandedDown15 = getTvExpandedDown1();
                if (tvExpandedDown15 != null) {
                    ViewExtensionsKt.gone(tvExpandedDown15);
                }
                ViewExtensionsKt.gone(this.ivExpandedDown2);
                TextView tvExpandedDown26 = getTvExpandedDown2();
                if (tvExpandedDown26 != null) {
                    ViewExtensionsKt.gone(tvExpandedDown26);
                }
                TextView tvExpandedSubtitle3 = getTvExpandedSubtitle();
                if (tvExpandedSubtitle3 != null) {
                    tvExpandedSubtitle3.setText(desc4);
                }
            }
            View layoutCompact = getLayoutCompact();
            final BenefitAdapter benefitAdapter = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(layoutCompact, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.benefit.BenefitAdapter$EcItemViewHolder$bind$4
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
                    ProfileFrameworkV2Info.EcItemDetail ecItemDetail7;
                    Function0<Boolean> onAuthCheck = benefitAdapter.getOnAuthCheck();
                    if (onAuthCheck != null && onAuthCheck.invoke().booleanValue()) {
                        BenefitAdapter benefitAdapter2 = benefitAdapter;
                        List<ProfileFrameworkV2Info.EcItemDetail> items7 = item.getItems();
                        benefitAdapter2.jumpToUrl((items7 == null || (ecItemDetail7 = (ProfileFrameworkV2Info.EcItemDetail) CollectionsKt___CollectionsKt.getOrNull(items7, 0)) == null) ? null : ecItemDetail7.getJumpUrl());
                    }
                    Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.MEMBER_BENEFIT_EC_ITEM.getBlock(), null, 4, null);
                }
            });
            ImageView imageView = this.ivExpanded1;
            final BenefitAdapter benefitAdapter2 = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.benefit.BenefitAdapter$EcItemViewHolder$bind$5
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
                    ProfileFrameworkV2Info.EcItemDetail ecItemDetail7;
                    Function0<Boolean> onAuthCheck = benefitAdapter2.getOnAuthCheck();
                    if (onAuthCheck != null && onAuthCheck.invoke().booleanValue()) {
                        BenefitAdapter benefitAdapter3 = benefitAdapter2;
                        List<ProfileFrameworkV2Info.EcItemDetail> items7 = item.getItems();
                        benefitAdapter3.jumpToUrl((items7 == null || (ecItemDetail7 = (ProfileFrameworkV2Info.EcItemDetail) CollectionsKt___CollectionsKt.getOrNull(items7, 0)) == null) ? null : ecItemDetail7.getJumpUrl());
                    }
                    Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.MEMBER_BENEFIT_EC_ITEM.getBlock(), null, 4, null);
                }
            });
            ImageView imageView2 = this.ivExpanded2;
            final BenefitAdapter benefitAdapter3 = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(imageView2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.benefit.BenefitAdapter$EcItemViewHolder$bind$6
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
                    ProfileFrameworkV2Info.EcItemDetail ecItemDetail7;
                    Function0<Boolean> onAuthCheck = benefitAdapter3.getOnAuthCheck();
                    if (onAuthCheck != null && onAuthCheck.invoke().booleanValue()) {
                        BenefitAdapter benefitAdapter4 = benefitAdapter3;
                        List<ProfileFrameworkV2Info.EcItemDetail> items7 = item.getItems();
                        benefitAdapter4.jumpToUrl((items7 == null || (ecItemDetail7 = (ProfileFrameworkV2Info.EcItemDetail) CollectionsKt___CollectionsKt.getOrNull(items7, 1)) == null) ? null : ecItemDetail7.getJumpUrl());
                    }
                    Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.MEMBER_BENEFIT_EC_ITEM.getBlock(), null, 4, null);
                }
            });
            Logger logger = Logger.INSTANCE;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            Logger.bindExposureTag$default(logger, itemView, BlockEnum.MEMBER_BENEFIT_EC_ITEM.getBlock(), "tmindex" + getAdapterPosition(), null, 8, null);
            if (UserCenter.INSTANCE.isStudentOrSeniorAuthed()) {
                TextView tvCompactDown5 = getTvCompactDown();
                if (tvCompactDown5 != null) {
                    tvCompactDown5.setBackgroundResource(R$drawable.bg_fff1f3_corner_4);
                }
                TextView tvExpandedDown16 = getTvExpandedDown1();
                if (tvExpandedDown16 != null) {
                    tvExpandedDown16.setBackgroundResource(R$drawable.bg_fff1f3_corner_4);
                }
                TextView tvExpandedDown27 = getTvExpandedDown2();
                if (tvExpandedDown27 != null) {
                    tvExpandedDown27.setBackgroundResource(R$drawable.bg_fff1f3_corner_4);
                }
                this.ivCompactDown.setImageResource(R$drawable.ic_price_down);
                this.ivExpandedDown1.setImageResource(R$drawable.ic_price_down);
                this.ivExpandedDown2.setImageResource(R$drawable.ic_price_down);
                return;
            }
            TextView tvCompactDown6 = getTvCompactDown();
            if (tvCompactDown6 != null) {
                tvCompactDown6.setBackgroundResource(R$drawable.bg_fff8f1_corner_4);
            }
            TextView tvExpandedDown17 = getTvExpandedDown1();
            if (tvExpandedDown17 != null) {
                tvExpandedDown17.setBackgroundResource(R$drawable.bg_fff8f1_corner_4);
            }
            TextView tvExpandedDown28 = getTvExpandedDown2();
            if (tvExpandedDown28 != null) {
                tvExpandedDown28.setBackgroundResource(R$drawable.bg_fff8f1_corner_4);
            }
            this.ivCompactDown.setImageResource(R$drawable.ic_price_down_yellow);
            this.ivExpandedDown1.setImageResource(R$drawable.ic_price_down_yellow);
            this.ivExpandedDown2.setImageResource(R$drawable.ic_price_down_yellow);
        }
    }

    /* JADX INFO: compiled from: BenefitAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter$ExchangeItemViewHolder;", "Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter$BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter;Landroid/view/View;)V", "ivCompact", "Landroid/widget/ImageView;", "ivExpanded1", "ivExpanded2", "bind", "", "item", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ExchangeItem;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ExchangeItemViewHolder extends BaseViewHolder {

        @NotNull
        public final ImageView ivCompact;

        @NotNull
        public final ImageView ivExpanded1;

        @NotNull
        public final ImageView ivExpanded2;
        public final /* synthetic */ BenefitAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExchangeItemViewHolder(@NotNull BenefitAdapter benefitAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = benefitAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_compact);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivCompact = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.iv_expanded1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.ivExpanded1 = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.iv_expanded2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.ivExpanded2 = (ImageView) viewFindViewById3;
        }

        public final void bind(@NotNull final ProfileFrameworkV2Info.ExchangeItem item) {
            ProfileFrameworkV2Info.ExchangeItemDetail exchangeItemDetail;
            String icon;
            ProfileFrameworkV2Info.ExchangeItemDetail exchangeItemDetail2;
            String icon2;
            ProfileFrameworkV2Info.ExchangeItemDetail exchangeItemDetail3;
            String icon3;
            Intrinsics.checkNotNullParameter(item, "item");
            TextView tvCompactTitle = getTvCompactTitle();
            if (tvCompactTitle != null) {
                tvCompactTitle.setText(item.getTitle());
            }
            String desc = item.getDesc();
            if (desc != null && StringsKt__StringsJVMKt.endsWith$default(desc, ">", false, 2, null)) {
                TextView tvCompactSubtitle = getTvCompactSubtitle();
                if (tvCompactSubtitle != null) {
                    tvCompactSubtitle.setText(StringsKt___StringsKt.dropLast(desc, 1));
                }
                if (UserCenter.INSTANCE.isStudentOrSeniorAuthed()) {
                    TextView tvCompactSubtitle2 = getTvCompactSubtitle();
                    if (tvCompactSubtitle2 != null) {
                        tvCompactSubtitle2.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, Resource.INSTANCE.getDrawable(R$drawable.ic_red_arrow), (Drawable) null);
                    }
                } else {
                    TextView tvCompactSubtitle3 = getTvCompactSubtitle();
                    if (tvCompactSubtitle3 != null) {
                        tvCompactSubtitle3.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, Resource.INSTANCE.getDrawable(R$drawable.ic_yellow_arrow), (Drawable) null);
                    }
                }
            } else {
                TextView tvCompactSubtitle4 = getTvCompactSubtitle();
                if (tvCompactSubtitle4 != null) {
                    tvCompactSubtitle4.setText(desc);
                }
                TextView tvCompactSubtitle5 = getTvCompactSubtitle();
                if (tvCompactSubtitle5 != null) {
                    tvCompactSubtitle5.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                }
            }
            List<ProfileFrameworkV2Info.ExchangeItemDetail> items = item.getItems();
            if (items != null && (exchangeItemDetail3 = (ProfileFrameworkV2Info.ExchangeItemDetail) CollectionsKt___CollectionsKt.getOrNull(items, 0)) != null && (icon3 = exchangeItemDetail3.getIcon()) != null) {
                ImageViewExtensionsKt.load(this.ivCompact, icon3, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            TextView tvExpandedTitle = getTvExpandedTitle();
            if (tvExpandedTitle != null) {
                tvExpandedTitle.setText(item.getTitle());
            }
            List<ProfileFrameworkV2Info.ExchangeItemDetail> items2 = item.getItems();
            if (items2 != null && (exchangeItemDetail2 = (ProfileFrameworkV2Info.ExchangeItemDetail) CollectionsKt___CollectionsKt.getOrNull(items2, 0)) != null && (icon2 = exchangeItemDetail2.getIcon()) != null) {
                ImageViewExtensionsKt.load(this.ivExpanded1, icon2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            List<ProfileFrameworkV2Info.ExchangeItemDetail> items3 = item.getItems();
            if (items3 != null && (exchangeItemDetail = (ProfileFrameworkV2Info.ExchangeItemDetail) CollectionsKt___CollectionsKt.getOrNull(items3, 1)) != null && (icon = exchangeItemDetail.getIcon()) != null) {
                ImageViewExtensionsKt.load(this.ivExpanded2, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            TextView tvExpandedDown1 = getTvExpandedDown1();
            if (tvExpandedDown1 != null) {
                ViewExtensionsKt.gone(tvExpandedDown1);
            }
            TextView tvExpandedDown2 = getTvExpandedDown2();
            if (tvExpandedDown2 != null) {
                ViewExtensionsKt.gone(tvExpandedDown2);
            }
            TextView tvExpandedSubtitle = getTvExpandedSubtitle();
            if (tvExpandedSubtitle != null) {
                ViewExtensionsKt.visible(tvExpandedSubtitle);
            }
            String fullDesc = item.getFullDesc();
            if (fullDesc != null && StringsKt__StringsJVMKt.endsWith$default(fullDesc, ">", false, 2, null)) {
                TextView tvExpandedSubtitle2 = getTvExpandedSubtitle();
                if (tvExpandedSubtitle2 != null) {
                    tvExpandedSubtitle2.setText(StringsKt___StringsKt.dropLast(fullDesc, 1));
                }
                if (UserCenter.INSTANCE.isStudentOrSeniorAuthed()) {
                    TextView tvExpandedSubtitle3 = getTvExpandedSubtitle();
                    if (tvExpandedSubtitle3 != null) {
                        tvExpandedSubtitle3.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, Resource.INSTANCE.getDrawable(R$drawable.ic_red_arrow), (Drawable) null);
                    }
                } else {
                    TextView tvExpandedSubtitle4 = getTvExpandedSubtitle();
                    if (tvExpandedSubtitle4 != null) {
                        tvExpandedSubtitle4.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, Resource.INSTANCE.getDrawable(R$drawable.ic_yellow_arrow), (Drawable) null);
                    }
                }
            } else {
                TextView tvExpandedSubtitle5 = getTvExpandedSubtitle();
                if (tvExpandedSubtitle5 != null) {
                    tvExpandedSubtitle5.setText(fullDesc);
                }
                TextView tvExpandedSubtitle6 = getTvExpandedSubtitle();
                if (tvExpandedSubtitle6 != null) {
                    tvExpandedSubtitle6.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                }
            }
            View layoutCompact = getLayoutCompact();
            final BenefitAdapter benefitAdapter = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(layoutCompact, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.benefit.BenefitAdapter$ExchangeItemViewHolder$bind$4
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
                    ProfileFrameworkV2Info.ExchangeItemDetail exchangeItemDetail4;
                    Function0<Boolean> onAuthCheck = benefitAdapter.getOnAuthCheck();
                    if (onAuthCheck != null && onAuthCheck.invoke().booleanValue()) {
                        BenefitAdapter benefitAdapter2 = benefitAdapter;
                        List<ProfileFrameworkV2Info.ExchangeItemDetail> items4 = item.getItems();
                        benefitAdapter2.jumpToUrl((items4 == null || (exchangeItemDetail4 = (ProfileFrameworkV2Info.ExchangeItemDetail) CollectionsKt___CollectionsKt.getOrNull(items4, 0)) == null) ? null : exchangeItemDetail4.getJumpUrl());
                    }
                    Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.MEMBER_BENEFIT_EXCHANGE_ITEM.getBlock(), null, 4, null);
                }
            });
            ImageView imageView = this.ivExpanded1;
            final BenefitAdapter benefitAdapter2 = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.benefit.BenefitAdapter$ExchangeItemViewHolder$bind$5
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
                    ProfileFrameworkV2Info.ExchangeItemDetail exchangeItemDetail4;
                    Function0<Boolean> onAuthCheck = benefitAdapter2.getOnAuthCheck();
                    if (onAuthCheck != null && onAuthCheck.invoke().booleanValue()) {
                        BenefitAdapter benefitAdapter3 = benefitAdapter2;
                        List<ProfileFrameworkV2Info.ExchangeItemDetail> items4 = item.getItems();
                        benefitAdapter3.jumpToUrl((items4 == null || (exchangeItemDetail4 = (ProfileFrameworkV2Info.ExchangeItemDetail) CollectionsKt___CollectionsKt.getOrNull(items4, 0)) == null) ? null : exchangeItemDetail4.getJumpUrl());
                    }
                    Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.MEMBER_BENEFIT_EXCHANGE_ITEM.getBlock(), null, 4, null);
                }
            });
            ImageView imageView2 = this.ivExpanded2;
            final BenefitAdapter benefitAdapter3 = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(imageView2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.benefit.BenefitAdapter$ExchangeItemViewHolder$bind$6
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
                    ProfileFrameworkV2Info.ExchangeItemDetail exchangeItemDetail4;
                    Function0<Boolean> onAuthCheck = benefitAdapter3.getOnAuthCheck();
                    if (onAuthCheck != null && onAuthCheck.invoke().booleanValue()) {
                        BenefitAdapter benefitAdapter4 = benefitAdapter3;
                        List<ProfileFrameworkV2Info.ExchangeItemDetail> items4 = item.getItems();
                        benefitAdapter4.jumpToUrl((items4 == null || (exchangeItemDetail4 = (ProfileFrameworkV2Info.ExchangeItemDetail) CollectionsKt___CollectionsKt.getOrNull(items4, 1)) == null) ? null : exchangeItemDetail4.getJumpUrl());
                    }
                    Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.MEMBER_BENEFIT_EXCHANGE_ITEM.getBlock(), null, 4, null);
                }
            });
            Logger logger = Logger.INSTANCE;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            Logger.bindExposureTag$default(logger, itemView, BlockEnum.MEMBER_BENEFIT_EXCHANGE_ITEM.getBlock(), "tmindex" + getAdapterPosition(), null, 8, null);
        }
    }

    /* JADX INFO: compiled from: BenefitAdapter.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter$PointWithdrawViewHolder;", "Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter$BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter;Landroid/view/View;)V", "ivCompact", "Landroid/widget/ImageView;", "tvPoint", "Landroid/widget/TextView;", "tvWithdraw", "tvWithdrawValue", "bind", "", "item", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$PointWithdraw;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nBenefitAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BenefitAdapter.kt\ncom/tmall/campus/profile/ui/benefit/BenefitAdapter$PointWithdrawViewHolder\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,590:1\n441#2:591\n441#2:592\n*S KotlinDebug\n*F\n+ 1 BenefitAdapter.kt\ncom/tmall/campus/profile/ui/benefit/BenefitAdapter$PointWithdrawViewHolder\n*L\n412#1:591\n416#1:592\n*E\n"})
    public final class PointWithdrawViewHolder extends BaseViewHolder {

        @NotNull
        public final ImageView ivCompact;
        public final /* synthetic */ BenefitAdapter this$0;

        @NotNull
        public final TextView tvPoint;

        @NotNull
        public final TextView tvWithdraw;

        @NotNull
        public final TextView tvWithdrawValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PointWithdrawViewHolder(@NotNull BenefitAdapter benefitAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = benefitAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_compact);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivCompact = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_point);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvPoint = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_withdraw_value);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvWithdrawValue = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.tv_withdraw);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvWithdraw = (TextView) viewFindViewById4;
        }

        public final void bind(@NotNull final ProfileFrameworkV2Info.PointWithdraw item) {
            String string;
            Intrinsics.checkNotNullParameter(item, "item");
            TextView tvCompactTitle = getTvCompactTitle();
            if (tvCompactTitle != null) {
                tvCompactTitle.setText(item.getTitle());
            }
            TextView tvCompactSubtitle = getTvCompactSubtitle();
            if (tvCompactSubtitle != null) {
                tvCompactSubtitle.setText(item.getDesc());
            }
            TextView tvExpandedTitle = getTvExpandedTitle();
            if (tvExpandedTitle != null) {
                tvExpandedTitle.setText(item.getTitle());
            }
            TextView textView = this.tvPoint;
            Integer pointAmount = item.getPointAmount();
            if (pointAmount == null || (string = pointAmount.toString()) == null) {
                string = "0";
            }
            textView.setText(string);
            String withdrawAmount = item.getWithdrawAmount();
            if (withdrawAmount == null) {
                withdrawAmount = "0.0";
            }
            this.tvWithdrawValue.setText(Resource.getString(R$string.withdraw_value, withdrawAmount));
            if (UserCenter.INSTANCE.isStudentOrSeniorAuthed()) {
                this.tvWithdraw.setTextColor(Color.parseColor("#FF485E"));
                this.tvWithdraw.setBackgroundResource(R$drawable.bg_corner_50_ff485e);
            } else {
                this.tvWithdraw.setTextColor(Color.parseColor("#F28723"));
                this.tvWithdraw.setBackgroundResource(R$drawable.bg_corner_50_f28723);
            }
            View layoutCompact = getLayoutCompact();
            final BenefitAdapter benefitAdapter = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(layoutCompact, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.benefit.BenefitAdapter$PointWithdrawViewHolder$bind$1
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
                    Function0<Boolean> onAuthCheck = benefitAdapter.getOnAuthCheck();
                    if (onAuthCheck != null && onAuthCheck.invoke().booleanValue()) {
                        benefitAdapter.jumpToUrl(item.getJumpUrl());
                    }
                    Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.MEMBER_BENEFIT_POINT_WITHDRAW.getBlock(), null, 4, null);
                }
            });
            Logger logger = Logger.INSTANCE;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            Logger.bindExposureTag$default(logger, itemView, BlockEnum.MEMBER_BENEFIT_POINT_WITHDRAW.getBlock(), "tmindex" + getAdapterPosition(), null, 8, null);
        }
    }

    /* JADX INFO: compiled from: BenefitAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter$PostTopicViewHolder;", "Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter$BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter;Landroid/view/View;)V", "tvCompactTopic", "Landroid/widget/TextView;", "tvTopic1", "tvTopic2", "bind", "", "item", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$PostTopic;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class PostTopicViewHolder extends BaseViewHolder {
        public final /* synthetic */ BenefitAdapter this$0;

        @NotNull
        public final TextView tvCompactTopic;

        @NotNull
        public final TextView tvTopic1;

        @NotNull
        public final TextView tvTopic2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PostTopicViewHolder(@NotNull BenefitAdapter benefitAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = benefitAdapter;
            View viewFindViewById = itemView.findViewById(R$id.tv_compact_topic);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.tvCompactTopic = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_topic1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvTopic1 = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_topic2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvTopic2 = (TextView) viewFindViewById3;
        }

        public final void bind(@NotNull final ProfileFrameworkV2Info.PostTopic item) {
            String str;
            Drawable drawable;
            Intrinsics.checkNotNullParameter(item, "item");
            TextView tvCompactTitle = getTvCompactTitle();
            if (tvCompactTitle != null) {
                tvCompactTitle.setText(item.getTitle());
            }
            String desc = item.getDesc();
            int i = 2;
            int i2 = 0;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (desc != null && StringsKt__StringsJVMKt.endsWith$default(desc, ">", false, 2, null)) {
                TextView tvCompactSubtitle = getTvCompactSubtitle();
                if (tvCompactSubtitle != null) {
                    tvCompactSubtitle.setText(StringsKt___StringsKt.dropLast(desc, 1));
                }
                if (UserCenter.INSTANCE.isStudentOrSeniorAuthed()) {
                    TextView tvCompactSubtitle2 = getTvCompactSubtitle();
                    if (tvCompactSubtitle2 != null) {
                        tvCompactSubtitle2.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, Resource.INSTANCE.getDrawable(R$drawable.ic_red_arrow), (Drawable) null);
                    }
                } else {
                    TextView tvCompactSubtitle3 = getTvCompactSubtitle();
                    if (tvCompactSubtitle3 != null) {
                        tvCompactSubtitle3.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, Resource.INSTANCE.getDrawable(R$drawable.ic_yellow_arrow), (Drawable) null);
                    }
                }
            } else {
                TextView tvCompactSubtitle4 = getTvCompactSubtitle();
                if (tvCompactSubtitle4 != null) {
                    tvCompactSubtitle4.setText(desc);
                }
                TextView tvCompactSubtitle5 = getTvCompactSubtitle();
                if (tvCompactSubtitle5 != null) {
                    tvCompactSubtitle5.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                }
            }
            TextView tvExpandedTitle = getTvExpandedTitle();
            if (tvExpandedTitle != null) {
                tvExpandedTitle.setText(item.getTitle());
            }
            if (desc != null && StringsKt__StringsJVMKt.endsWith$default(desc, ">", false, 2, null)) {
                TextView tvExpandedSubtitle = getTvExpandedSubtitle();
                if (tvExpandedSubtitle != null) {
                    tvExpandedSubtitle.setText(StringsKt___StringsKt.dropLast(desc, 1));
                }
                if (UserCenter.INSTANCE.isStudentOrSeniorAuthed()) {
                    TextView tvExpandedSubtitle2 = getTvExpandedSubtitle();
                    if (tvExpandedSubtitle2 != null) {
                        tvExpandedSubtitle2.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, Resource.INSTANCE.getDrawable(R$drawable.ic_red_arrow), (Drawable) null);
                    }
                } else {
                    TextView tvExpandedSubtitle3 = getTvExpandedSubtitle();
                    if (tvExpandedSubtitle3 != null) {
                        tvExpandedSubtitle3.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, Resource.INSTANCE.getDrawable(R$drawable.ic_yellow_arrow), (Drawable) null);
                    }
                }
            } else {
                TextView tvExpandedSubtitle4 = getTvExpandedSubtitle();
                if (tvExpandedSubtitle4 != null) {
                    tvExpandedSubtitle4.setText(desc);
                }
                TextView tvExpandedSubtitle5 = getTvExpandedSubtitle();
                if (tvExpandedSubtitle5 != null) {
                    tvExpandedSubtitle5.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                }
            }
            List<String> topic = item.getTopic();
            if (topic == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(topic, 0)) == null) {
                str = "";
            }
            UserCenter userCenter = UserCenter.INSTANCE;
            if (userCenter.isStudentOrSeniorAuthed()) {
                drawable = Resource.INSTANCE.getDrawable(R$drawable.ic_red_sharp);
            } else {
                drawable = Resource.INSTANCE.getDrawable(R$drawable.ic_gray_sharp);
            }
            if (drawable != null) {
                drawable.setBounds(0, 0, (int) Resource.getDimens(R$dimen.dp_12), (int) Resource.getDimens(R$dimen.dp_12));
                SpannableString spannableString = new SpannableString("# " + str);
                spannableString.setSpan(new VerticalImageSpan(drawable, i2, i, defaultConstructorMarker), 0, 1, 33);
                this.tvCompactTopic.setText(spannableString);
            }
            TextView textView = this.tvTopic1;
            List<String> topic2 = item.getTopic();
            textView.setText(topic2 != null ? (String) CollectionsKt___CollectionsKt.getOrNull(topic2, 0) : null);
            TextView textView2 = this.tvTopic2;
            List<String> topic3 = item.getTopic();
            textView2.setText(topic3 != null ? (String) CollectionsKt___CollectionsKt.getOrNull(topic3, 1) : null);
            if (userCenter.isStudentOrSeniorAuthed()) {
                TextView textView3 = this.tvTopic1;
                Resource resource = Resource.INSTANCE;
                textView3.setCompoundDrawablesRelativeWithIntrinsicBounds(resource.getDrawable(R$drawable.ic_red_sharp), (Drawable) null, (Drawable) null, (Drawable) null);
                this.tvTopic2.setCompoundDrawablesRelativeWithIntrinsicBounds(resource.getDrawable(R$drawable.ic_red_sharp), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                TextView textView4 = this.tvTopic1;
                Resource resource2 = Resource.INSTANCE;
                textView4.setCompoundDrawablesRelativeWithIntrinsicBounds(resource2.getDrawable(R$drawable.ic_gray_sharp), (Drawable) null, (Drawable) null, (Drawable) null);
                this.tvTopic2.setCompoundDrawablesRelativeWithIntrinsicBounds(resource2.getDrawable(R$drawable.ic_gray_sharp), (Drawable) null, (Drawable) null, (Drawable) null);
            }
            View layoutCompact = getLayoutCompact();
            final BenefitAdapter benefitAdapter = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(layoutCompact, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.benefit.BenefitAdapter$PostTopicViewHolder$bind$2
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
                    Function0<Boolean> onAuthCheck = benefitAdapter.getOnAuthCheck();
                    if (onAuthCheck != null && onAuthCheck.invoke().booleanValue()) {
                        benefitAdapter.jumpToUrl(item.getJumpUrl());
                    }
                    Logger.viewClick$default(Logger.INSTANCE, "Page_Mine", BlockEnum.MEMBER_BENEFIT_POST_TOPIC.getBlock(), null, 4, null);
                }
            });
            Logger logger = Logger.INSTANCE;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            Logger.bindExposureTag$default(logger, itemView, BlockEnum.MEMBER_BENEFIT_POST_TOPIC.getBlock(), "tmindex" + getAdapterPosition(), null, 8, null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NotNull RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        layoutParams.width = this.wideWidth;
        holder.itemView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: compiled from: BenefitAdapter.kt */
    @Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006JR\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J4\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/benefit/BenefitAdapter$VerticalImageSpan;", "Landroid/text/style/ImageSpan;", "drawable", "Landroid/graphics/drawable/Drawable;", "verticalOffset", "", "(Landroid/graphics/drawable/Drawable;I)V", MediationConstant.RIT_TYPE_DRAW, "", "canvas", "Landroid/graphics/Canvas;", "text", "", "start", "end", "x", "", "top", "y", "bottom", "paint", "Landroid/graphics/Paint;", "getSize", "fm", "Landroid/graphics/Paint$FontMetricsInt;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class VerticalImageSpan extends ImageSpan {
        public final int verticalOffset;

        public /* synthetic */ VerticalImageSpan(Drawable drawable, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(drawable, (i2 & 2) != 0 ? 0 : i);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VerticalImageSpan(@NotNull Drawable drawable, int i) {
            super(drawable, 1);
            Intrinsics.checkNotNullParameter(drawable, "drawable");
            this.verticalOffset = i;
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public int getSize(@NotNull Paint paint, @Nullable CharSequence text, int start, int end, @Nullable Paint.FontMetricsInt fm) {
            Rect bounds;
            Intrinsics.checkNotNullParameter(paint, "paint");
            Drawable drawable = getDrawable();
            if (drawable == null || (bounds = drawable.getBounds()) == null) {
                return 0;
            }
            if (fm != null) {
                int i = fm.descent - fm.ascent;
                int iHeight = bounds.height();
                int i2 = fm.ascent + (i / 2);
                int i3 = iHeight / 2;
                int i4 = this.verticalOffset;
                int i5 = (i2 - i3) - i4;
                fm.ascent = i5;
                int i6 = (i2 + i3) - i4;
                fm.descent = i6;
                fm.top = i5;
                fm.bottom = i6;
            }
            return bounds.right;
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public void draw(@NotNull Canvas canvas, @Nullable CharSequence text, int start, int end, float x, int top2, int y, int bottom, @NotNull Paint paint) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(paint, "paint");
            Drawable drawable = getDrawable();
            if (drawable == null) {
                return;
            }
            canvas.save();
            int i = paint.getFontMetricsInt().descent;
            int i2 = paint.getFontMetricsInt().ascent;
            canvas.translate(x, ((y + ((paint.getFontMetricsInt().descent + paint.getFontMetricsInt().ascent) / 2)) - (drawable.getBounds().height() / 2)) - this.verticalOffset);
            drawable.draw(canvas);
            canvas.restore();
        }
    }
}
