package com.tmall.campus.assistant.chat.card;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.fastjson.JSON;
import com.anythink.core.p212d.p214b.C5255e;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.R$drawable;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.chat.card.ListCardView;
import com.tmall.campus.assistant.chat.card.OnlineProductCardView;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OnlineProductCardView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0004\u001d\u001e\u001f B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0014\u0010\u0016\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J\b\u0010\u001a\u001a\u00020\u0013H\u0002J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\bH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/card/OnlineProductCardView;", "Landroid/widget/FrameLayout;", "Lcom/tmall/campus/assistant/chat/card/IAICardView;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/tmall/campus/assistant/chat/card/OnlineProductCardView$OnlineProductPagerAdapter;", "indicatorWindowStart", "lastPosition", "llIndicators", "Landroid/widget/LinearLayout;", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "refresh", "", "item", "", "setData", "data", "", "Lcom/tmall/campus/assistant/chat/card/OnlineProductCardView$OnlineProductCardItem;", "setupViewPager", "updateIndicators", "currentPosition", "BenefitPoint", "Companion", "OnlineProductCardItem", "OnlineProductPagerAdapter", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nOnlineProductCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnlineProductCardView.kt\ncom/tmall/campus/assistant/chat/card/OnlineProductCardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,390:1\n1#2:391\n*E\n"})
public final class OnlineProductCardView extends FrameLayout implements IAICardView {

    @NotNull
    public final OnlineProductPagerAdapter adapter;
    public int indicatorWindowStart;
    public int lastPosition;

    @NotNull
    public final LinearLayout llIndicators;

    @NotNull
    public final ViewPager2 viewPager;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OnlineProductCardView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OnlineProductCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ OnlineProductCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OnlineProductCardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.adapter = new OnlineProductPagerAdapter();
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_card_common_list, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.view_pager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.viewPager = (ViewPager2) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.ll_indicators);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.llIndicators = (LinearLayout) viewFindViewById2;
        setupViewPager();
    }

    private final void setupViewPager() {
        this.viewPager.setAdapter(this.adapter);
        this.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tmall.campus.assistant.chat.card.OnlineProductCardView.setupViewPager.1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                OnlineProductCardView.this.updateIndicators(position);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateIndicators(int currentPosition) {
        int i;
        this.llIndicators.removeAllViews();
        int itemCount = this.adapter.getItemCount();
        if (itemCount <= 1) {
            this.llIndicators.setVisibility(8);
            return;
        }
        this.llIndicators.setVisibility(0);
        int iMin = Math.min(itemCount, 5);
        boolean z = currentPosition >= this.lastPosition;
        this.lastPosition = currentPosition;
        if (itemCount <= 5) {
            this.indicatorWindowStart = 0;
            i = 0;
        } else {
            i = this.indicatorWindowStart;
            int i2 = currentPosition - i;
            if (z) {
                if (i2 < 3) {
                    currentPosition = i2;
                } else if (currentPosition >= itemCount - 1) {
                    i = itemCount - 5;
                    this.indicatorWindowStart = i;
                    currentPosition -= i;
                } else {
                    i = currentPosition - 3;
                    this.indicatorWindowStart = i;
                    currentPosition = 3;
                }
            } else if (i2 <= 1) {
                if (currentPosition <= 0) {
                    this.indicatorWindowStart = 0;
                    currentPosition = 0;
                    i = 0;
                } else {
                    i = currentPosition - 1;
                    this.indicatorWindowStart = i;
                    currentPosition = 1;
                }
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.dp_8);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.dp_5);
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(R$dimen.dp_3);
        int i3 = 0;
        while (i3 < iMin) {
            View view = new View(getContext());
            boolean z2 = i3 == currentPosition;
            int i4 = ((i3 == 0 && i > 0) || (i3 == iMin + (-1) && i + iMin < itemCount)) ? dimensionPixelSize2 : dimensionPixelSize;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, i4);
            layoutParams.setMargins(dimensionPixelSize3, 0, dimensionPixelSize3, 0);
            layoutParams.gravity = 16;
            view.setLayoutParams(layoutParams);
            if (z2) {
                view.setBackgroundResource(R$drawable.bg_card_indicator_selected);
            } else {
                view.setBackgroundResource(R$drawable.bg_card_indicator);
            }
            this.llIndicators.addView(view);
            i3++;
        }
    }

    /* JADX INFO: compiled from: OnlineProductCardView.kt */
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\tH\u0016J\u001c\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\tH\u0016J\u0014\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/card/OnlineProductCardView$OnlineProductPagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/assistant/chat/card/OnlineProductCardView$OnlineProductPagerAdapter$PageViewHolder;", "()V", "pages", "", "", "Lcom/tmall/campus/assistant/chat/card/OnlineProductCardView$OnlineProductCardItem;", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setData", "allData", "PageViewHolder", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class OnlineProductPagerAdapter extends RecyclerView.Adapter<PageViewHolder> {

        @NotNull
        public final List<List<OnlineProductCardItem>> pages = new ArrayList();

        /* JADX INFO: compiled from: OnlineProductCardView.kt */
        @Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/card/OnlineProductCardView$OnlineProductPagerAdapter$PageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/assistant/chat/card/OnlineProductCardView$OnlineProductPagerAdapter;Landroid/view/View;)V", "llContainer", "Landroid/widget/LinearLayout;", "navigator", "Lcom/tmall/campus/route/INavigator;", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "Lkotlin/Lazy;", "bind", "", "pageItems", "", "Lcom/tmall/campus/assistant/chat/card/OnlineProductCardView$OnlineProductCardItem;", "bindItemView", "item", "handlePrice", "Landroid/text/SpannableString;", C5255e.a.f18114h, "", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
        @SourceDebugExtension({"SMAP\nOnlineProductCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnlineProductCardView.kt\ncom/tmall/campus/assistant/chat/card/OnlineProductCardView$OnlineProductPagerAdapter$PageViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,390:1\n1864#2,3:391\n151#3,6:394\n29#4:400\n29#4:401\n*S KotlinDebug\n*F\n+ 1 OnlineProductCardView.kt\ncom/tmall/campus/assistant/chat/card/OnlineProductCardView$OnlineProductPagerAdapter$PageViewHolder\n*L\n235#1:391,3\n371#1:394,6\n300#1:400\n307#1:401\n*E\n"})
        public final class PageViewHolder extends RecyclerView.ViewHolder {

            @NotNull
            public final LinearLayout llContainer;

            /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
            @NotNull
            public final Lazy navigator;
            public final /* synthetic */ OnlineProductPagerAdapter this$0;

            @NotNull
            public final SpannableString handlePrice(@NotNull String price) {
                Intrinsics.checkNotNullParameter(price, "price");
                int length = price.length();
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    }
                    if (price.charAt(i) == '.') {
                        break;
                    }
                    i++;
                }
                SpannableString spannableString = new SpannableString(price);
                float sp = UnitExtensionsKt.getSp(10);
                float sp2 = UnitExtensionsKt.getSp(16);
                if (i != -1) {
                    spannableString.setSpan(new AbsoluteSizeSpan((int) sp2), 0, i, 33);
                    spannableString.setSpan(new AbsoluteSizeSpan((int) sp), i + 1, price.length(), 33);
                } else {
                    spannableString.setSpan(new AbsoluteSizeSpan((int) sp2), 0, price.length(), 33);
                }
                return spannableString;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PageViewHolder(@NotNull OnlineProductPagerAdapter onlineProductPagerAdapter, View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.this$0 = onlineProductPagerAdapter;
                this.llContainer = (LinearLayout) itemView;
                this.navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.assistant.chat.card.OnlineProductCardView$OnlineProductPagerAdapter$PageViewHolder$navigator$2
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final INavigator invoke() {
                        return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                    }
                });
            }

            private final INavigator getNavigator() {
                return (INavigator) this.navigator.getValue();
            }

            public final void bind(@NotNull List<OnlineProductCardItem> pageItems) {
                Intrinsics.checkNotNullParameter(pageItems, "pageItems");
                this.llContainer.removeAllViews();
                int i = 0;
                for (Object obj : pageItems) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    View viewInflate = LayoutInflater.from(this.itemView.getContext()).inflate(R$layout.view_card_online_product, (ViewGroup) this.llContainer, false);
                    Intrinsics.checkNotNull(viewInflate);
                    bindItemView(viewInflate, (OnlineProductCardItem) obj);
                    this.llContainer.addView(viewInflate);
                    if (i < pageItems.size() - 1) {
                        View view = new View(viewInflate.getContext());
                        view.setLayoutParams(new LinearLayout.LayoutParams(-1, viewInflate.getContext().getResources().getDimensionPixelSize(R$dimen.dp_8)));
                        this.llContainer.addView(view);
                    }
                    i = i2;
                }
            }

            public final void bindItemView(View itemView, OnlineProductCardItem item) {
                TextView textView;
                TextView textView2;
                TextView textView3;
                TextView textView4;
                TextView textView5;
                TextView textView6;
                TextView textView7;
                TextView textView8;
                String subsidyDesc;
                String text;
                View viewFindViewById = itemView.findViewById(R$id.iv_product_image);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                ImageView imageView = (ImageView) viewFindViewById;
                View viewFindViewById2 = itemView.findViewById(R$id.tv_product_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                TextView textView9 = (TextView) viewFindViewById2;
                View viewFindViewById3 = itemView.findViewById(R$id.tv_price);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                TextView textView10 = (TextView) viewFindViewById3;
                View viewFindViewById4 = itemView.findViewById(R$id.tv_sold_count);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                TextView textView11 = (TextView) viewFindViewById4;
                View viewFindViewById5 = itemView.findViewById(R$id.tv_buy_button);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                TextView textView12 = (TextView) viewFindViewById5;
                View viewFindViewById6 = itemView.findViewById(R$id.cl_tags);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
                ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById6;
                View viewFindViewById7 = itemView.findViewById(R$id.cl_point_gift);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
                ConstraintLayout constraintLayout2 = (ConstraintLayout) viewFindViewById7;
                View viewFindViewById8 = itemView.findViewById(R$id.tv_discount_prefix);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
                TextView textView13 = (TextView) viewFindViewById8;
                View viewFindViewById9 = itemView.findViewById(R$id.tv_subsidy_desc);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
                TextView textView14 = (TextView) viewFindViewById9;
                View viewFindViewById10 = itemView.findViewById(R$id.tv_discount_content);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
                TextView textView15 = (TextView) viewFindViewById10;
                View viewFindViewById11 = itemView.findViewById(R$id.cl_discount_type);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
                ConstraintLayout constraintLayout3 = (ConstraintLayout) viewFindViewById11;
                View viewFindViewById12 = itemView.findViewById(R$id.tv_desc);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
                TextView textView16 = (TextView) viewFindViewById12;
                String picUrl = item.getPicUrl();
                if (picUrl == null || picUrl.length() == 0) {
                    textView = textView16;
                    textView2 = textView15;
                    textView3 = textView14;
                    textView4 = textView13;
                    textView5 = textView12;
                    textView6 = textView11;
                } else {
                    textView = textView16;
                    textView2 = textView15;
                    textView3 = textView14;
                    textView4 = textView13;
                    textView5 = textView12;
                    textView6 = textView11;
                    ImageViewExtensionsKt.load(imageView, item.getPicUrl(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
                textView9.setText(item.getItemTitle());
                String reservePrice = item.getReservePrice();
                if (reservePrice != null && reservePrice.length() != 0) {
                    textView10.setText(handlePrice(item.getReservePrice()));
                } else {
                    ViewExtensionsKt.gone(textView10);
                    View viewFindViewById13 = itemView.findViewById(R$id.tv_price_symbol);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
                    ViewExtensionsKt.gone(viewFindViewById13);
                }
                String soldQuantity = item.getSoldQuantity();
                if (soldQuantity != null && soldQuantity.length() != 0) {
                    TextView textView17 = textView6;
                    textView17.setText(item.getSoldQuantity());
                    ViewExtensionsKt.visible(textView17);
                } else {
                    ViewExtensionsKt.gone(textView6);
                }
                ListCardView.ActionButton mainButton = item.getMainButton();
                if (mainButton != null && (text = mainButton.getText()) != null && text.length() != 0) {
                    final TextView textView18 = textView5;
                    textView18.setText(mainButton.getText());
                    final String url = mainButton.getUrl();
                    textView18.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.chat.card.OnlineProductCardView$OnlineProductPagerAdapter$PageViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            OnlineProductCardView.OnlineProductPagerAdapter.PageViewHolder.bindItemView$lambda$1(url, this, textView18, view);
                        }
                    });
                    ViewExtensionsKt.visible(textView18);
                } else {
                    final TextView textView19 = textView5;
                    String url2 = item.getUrl();
                    if (url2 != null && url2.length() != 0) {
                        final String url3 = item.getUrl();
                        textView19.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.chat.card.OnlineProductCardView$OnlineProductPagerAdapter$PageViewHolder$$ExternalSyntheticLambda1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                OnlineProductCardView.OnlineProductPagerAdapter.PageViewHolder.bindItemView$lambda$2(this.f$0, textView19, url3, view);
                            }
                        });
                        ViewExtensionsKt.visible(textView19);
                    } else {
                        ViewExtensionsKt.gone(textView19);
                    }
                }
                List<BenefitPoint> benefitPoints = item.getBenefitPoints();
                List<BenefitPoint> list = benefitPoints;
                if (list != null && !list.isEmpty()) {
                    BenefitPoint benefitPoint = (BenefitPoint) CollectionsKt___CollectionsKt.firstOrNull((List) benefitPoints);
                    String subsidyDesc2 = benefitPoint != null ? benefitPoint.getSubsidyDesc() : null;
                    if (subsidyDesc2 != null && !StringsKt__StringsJVMKt.isBlank(subsidyDesc2)) {
                        ViewExtensionsKt.visible(constraintLayout);
                        BenefitPoint benefitPoint2 = (BenefitPoint) CollectionsKt___CollectionsKt.firstOrNull((List) benefitPoints);
                        String type = benefitPoint2 != null ? benefitPoint2.getType() : null;
                        if (type != null) {
                            int iHashCode = type.hashCode();
                            if (iHashCode != 772813146) {
                                if (iHashCode != 1166678040) {
                                    if (iHashCode == 1780523679 && type.equals("POINT_GIFT")) {
                                        String desc = benefitPoint2.getDesc();
                                        if (desc == null || StringsKt__StringsJVMKt.isBlank(desc) || (subsidyDesc = benefitPoint2.getSubsidyDesc()) == null || StringsKt__StringsJVMKt.isBlank(subsidyDesc)) {
                                            ViewExtensionsKt.gone(constraintLayout);
                                        } else {
                                            ViewExtensionsKt.visible(constraintLayout);
                                        }
                                        ViewExtensionsKt.visible(constraintLayout2);
                                        ViewExtensionsKt.gone(constraintLayout3);
                                        textView.setText(benefitPoint2.getDesc());
                                        textView3.setText(benefitPoint2.getSubsidyDesc());
                                        return;
                                    }
                                } else if (type.equals("EDUCATION_DISCOUNT")) {
                                    ViewExtensionsKt.gone(constraintLayout2);
                                    ViewExtensionsKt.visible(constraintLayout3);
                                    Resource resource = Resource.INSTANCE;
                                    TextView textView20 = textView4;
                                    textView20.setBackground(resource.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_education_discount_prefix));
                                    TextView textView21 = textView2;
                                    textView21.setBackground(resource.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_education_discount));
                                    textView21.setTextColor(resource.getColor(R$color.cb_education_discount));
                                    textView20.setText(benefitPoint2.getDesc());
                                    textView21.setText(benefitPoint2.getSubsidyDesc());
                                    return;
                                }
                                textView7 = textView2;
                                textView8 = textView4;
                            } else {
                                textView7 = textView2;
                                textView8 = textView4;
                                if (type.equals("STUDENT_EXCLUSIVE")) {
                                    ViewExtensionsKt.gone(constraintLayout2);
                                    ViewExtensionsKt.visible(constraintLayout3);
                                    Resource resource2 = Resource.INSTANCE;
                                    textView8.setBackground(resource2.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_student_exclusive_prefix));
                                    textView7.setBackground(resource2.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_student_exclusive));
                                    textView7.setTextColor(resource2.getColor(R$color.color_FF485E));
                                    textView8.setText(benefitPoint2.getDesc());
                                    textView7.setText(benefitPoint2.getSubsidyDesc());
                                    return;
                                }
                            }
                            ViewExtensionsKt.gone(constraintLayout2);
                            ViewExtensionsKt.visible(constraintLayout3);
                            Resource resource3 = Resource.INSTANCE;
                            textView8.setBackground(resource3.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_student_exclusive_prefix));
                            textView7.setBackground(resource3.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_student_exclusive));
                            textView7.setTextColor(resource3.getColor(R$color.color_FF485E));
                            textView8.setText(benefitPoint2.getDesc());
                            textView7.setText(benefitPoint2.getSubsidyDesc());
                            return;
                        }
                        return;
                    }
                }
                ViewExtensionsKt.gone(constraintLayout);
            }

            public static final void bindItemView$lambda$1(String str, PageViewHolder this$0, TextView tvGoBuy, View view) {
                INavigator navigator;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(tvGoBuy, "$tvGoBuy");
                if (str == null || str.length() == 0 || (navigator = this$0.getNavigator()) == null) {
                    return;
                }
                Context context = tvGoBuy.getContext();
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                navigator.openPage(context, uri);
            }

            public static final void bindItemView$lambda$2(PageViewHolder this$0, TextView tvGoBuy, String str, View view) {
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(tvGoBuy, "$tvGoBuy");
                INavigator navigator = this$0.getNavigator();
                if (navigator != null) {
                    Context context = tvGoBuy.getContext();
                    Uri uri = Uri.parse(str);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                    navigator.openPage(context, uri);
                }
            }
        }

        public final void setData(@NotNull List<OnlineProductCardItem> allData) {
            Intrinsics.checkNotNullParameter(allData, "allData");
            this.pages.clear();
            int i = 0;
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, allData.size() - 1, 3);
            if (progressionLastElement >= 0) {
                while (true) {
                    int i2 = i + 3;
                    this.pages.add(allData.subList(i, Math.min(i2, allData.size())));
                    if (i == progressionLastElement) {
                        break;
                    } else {
                        i = i2;
                    }
                }
            }
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public PageViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            LinearLayout linearLayout = new LinearLayout(parent.getContext());
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            linearLayout.setOrientation(1);
            return new PageViewHolder(this, linearLayout);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NotNull PageViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bind(this.pages.get(position));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.pages.size();
        }
    }

    public final void setData(@NotNull List<OnlineProductCardItem> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.adapter.setData(data);
        post(new Runnable() { // from class: com.tmall.campus.assistant.chat.card.OnlineProductCardView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OnlineProductCardView.setData$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$0(OnlineProductCardView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateIndicators(0);
    }

    @Override // com.tmall.campus.assistant.chat.card.IAICardView
    public void refresh(@Nullable String item) {
        List<OnlineProductCardItem> array;
        if (item == null || (array = JSON.parseArray(item, OnlineProductCardItem.class)) == null) {
            return;
        }
        setData(array);
    }

    /* JADX INFO: compiled from: OnlineProductCardView.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0015J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÅ\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u001b\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019¨\u0006>"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/card/OnlineProductCardView$OnlineProductCardItem;", "", "picUrl", "", "itemTitle", "soldQuantity", "reservePrice", "itemTag", "url", "promotionAmount", "subsidy", "couponAmount", "pointGiftQuantity", "type", "desc", "subsidyDesc", "benefitPoints", "", "Lcom/tmall/campus/assistant/chat/card/OnlineProductCardView$BenefitPoint;", "mainButton", "Lcom/tmall/campus/assistant/chat/card/ListCardView$ActionButton;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tmall/campus/assistant/chat/card/ListCardView$ActionButton;)V", "getBenefitPoints", "()Ljava/util/List;", "getCouponAmount", "()Ljava/lang/String;", "getDesc", "getItemTag", "getItemTitle", "getMainButton", "()Lcom/tmall/campus/assistant/chat/card/ListCardView$ActionButton;", "getPicUrl", "getPointGiftQuantity", "getPromotionAmount", "getReservePrice", "getSoldQuantity", "getSubsidy", "getSubsidyDesc", "getType", "getUrl", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class OnlineProductCardItem {

        @Nullable
        private final List<BenefitPoint> benefitPoints;

        @Nullable
        private final String couponAmount;

        @Nullable
        private final String desc;

        @Nullable
        private final String itemTag;

        @Nullable
        private final String itemTitle;

        @Nullable
        private final ListCardView.ActionButton mainButton;

        @Nullable
        private final String picUrl;

        @Nullable
        private final String pointGiftQuantity;

        @Nullable
        private final String promotionAmount;

        @Nullable
        private final String reservePrice;

        @Nullable
        private final String soldQuantity;

        @Nullable
        private final String subsidy;

        @Nullable
        private final String subsidyDesc;

        @Nullable
        private final String type;

        @Nullable
        private final String url;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPicUrl() {
            return this.picUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getPointGiftQuantity() {
            return this.pointGiftQuantity;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getSubsidyDesc() {
            return this.subsidyDesc;
        }

        @Nullable
        public final List<BenefitPoint> component14() {
            return this.benefitPoints;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final ListCardView.ActionButton getMainButton() {
            return this.mainButton;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getItemTitle() {
            return this.itemTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSoldQuantity() {
            return this.soldQuantity;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getReservePrice() {
            return this.reservePrice;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getItemTag() {
            return this.itemTag;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getPromotionAmount() {
            return this.promotionAmount;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getSubsidy() {
            return this.subsidy;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getCouponAmount() {
            return this.couponAmount;
        }

        @NotNull
        public final OnlineProductCardItem copy(@Nullable String picUrl, @Nullable String itemTitle, @Nullable String soldQuantity, @Nullable String reservePrice, @Nullable String itemTag, @Nullable String url, @Nullable String promotionAmount, @Nullable String subsidy, @Nullable String couponAmount, @Nullable String pointGiftQuantity, @Nullable String type, @Nullable String desc, @Nullable String subsidyDesc, @Nullable List<BenefitPoint> benefitPoints, @Nullable ListCardView.ActionButton mainButton) {
            return new OnlineProductCardItem(picUrl, itemTitle, soldQuantity, reservePrice, itemTag, url, promotionAmount, subsidy, couponAmount, pointGiftQuantity, type, desc, subsidyDesc, benefitPoints, mainButton);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnlineProductCardItem)) {
                return false;
            }
            OnlineProductCardItem onlineProductCardItem = (OnlineProductCardItem) other;
            return Intrinsics.areEqual(this.picUrl, onlineProductCardItem.picUrl) && Intrinsics.areEqual(this.itemTitle, onlineProductCardItem.itemTitle) && Intrinsics.areEqual(this.soldQuantity, onlineProductCardItem.soldQuantity) && Intrinsics.areEqual(this.reservePrice, onlineProductCardItem.reservePrice) && Intrinsics.areEqual(this.itemTag, onlineProductCardItem.itemTag) && Intrinsics.areEqual(this.url, onlineProductCardItem.url) && Intrinsics.areEqual(this.promotionAmount, onlineProductCardItem.promotionAmount) && Intrinsics.areEqual(this.subsidy, onlineProductCardItem.subsidy) && Intrinsics.areEqual(this.couponAmount, onlineProductCardItem.couponAmount) && Intrinsics.areEqual(this.pointGiftQuantity, onlineProductCardItem.pointGiftQuantity) && Intrinsics.areEqual(this.type, onlineProductCardItem.type) && Intrinsics.areEqual(this.desc, onlineProductCardItem.desc) && Intrinsics.areEqual(this.subsidyDesc, onlineProductCardItem.subsidyDesc) && Intrinsics.areEqual(this.benefitPoints, onlineProductCardItem.benefitPoints) && Intrinsics.areEqual(this.mainButton, onlineProductCardItem.mainButton);
        }

        public int hashCode() {
            String str = this.picUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.itemTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.soldQuantity;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.reservePrice;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.itemTag;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.url;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.promotionAmount;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.subsidy;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.couponAmount;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.pointGiftQuantity;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.type;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.desc;
            int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.subsidyDesc;
            int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
            List<BenefitPoint> list = this.benefitPoints;
            int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
            ListCardView.ActionButton actionButton = this.mainButton;
            return iHashCode14 + (actionButton != null ? actionButton.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnlineProductCardItem(picUrl=" + this.picUrl + ", itemTitle=" + this.itemTitle + ", soldQuantity=" + this.soldQuantity + ", reservePrice=" + this.reservePrice + ", itemTag=" + this.itemTag + ", url=" + this.url + ", promotionAmount=" + this.promotionAmount + ", subsidy=" + this.subsidy + ", couponAmount=" + this.couponAmount + ", pointGiftQuantity=" + this.pointGiftQuantity + ", type=" + this.type + ", desc=" + this.desc + ", subsidyDesc=" + this.subsidyDesc + ", benefitPoints=" + this.benefitPoints + ", mainButton=" + this.mainButton + DinamicTokenizer.TokenRPR;
        }

        public OnlineProductCardItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable List<BenefitPoint> list, @Nullable ListCardView.ActionButton actionButton) {
            this.picUrl = str;
            this.itemTitle = str2;
            this.soldQuantity = str3;
            this.reservePrice = str4;
            this.itemTag = str5;
            this.url = str6;
            this.promotionAmount = str7;
            this.subsidy = str8;
            this.couponAmount = str9;
            this.pointGiftQuantity = str10;
            this.type = str11;
            this.desc = str12;
            this.subsidyDesc = str13;
            this.benefitPoints = list;
            this.mainButton = actionButton;
        }

        @Nullable
        public final String getPicUrl() {
            return this.picUrl;
        }

        @Nullable
        public final String getItemTitle() {
            return this.itemTitle;
        }

        @Nullable
        public final String getSoldQuantity() {
            return this.soldQuantity;
        }

        @Nullable
        public final String getReservePrice() {
            return this.reservePrice;
        }

        @Nullable
        public final String getItemTag() {
            return this.itemTag;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        public final String getPromotionAmount() {
            return this.promotionAmount;
        }

        @Nullable
        public final String getSubsidy() {
            return this.subsidy;
        }

        @Nullable
        public final String getCouponAmount() {
            return this.couponAmount;
        }

        @Nullable
        public final String getPointGiftQuantity() {
            return this.pointGiftQuantity;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final String getSubsidyDesc() {
            return this.subsidyDesc;
        }

        @Nullable
        public final List<BenefitPoint> getBenefitPoints() {
            return this.benefitPoints;
        }

        @Nullable
        public final ListCardView.ActionButton getMainButton() {
            return this.mainButton;
        }
    }

    /* JADX INFO: compiled from: OnlineProductCardView.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/card/OnlineProductCardView$BenefitPoint;", "", "type", "", "desc", "subsidyDesc", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "getSubsidyDesc", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class BenefitPoint {

        @Nullable
        private final String desc;

        @Nullable
        private final String subsidyDesc;

        @Nullable
        private final String type;

        public static /* synthetic */ BenefitPoint copy$default(BenefitPoint benefitPoint, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = benefitPoint.type;
            }
            if ((i & 2) != 0) {
                str2 = benefitPoint.desc;
            }
            if ((i & 4) != 0) {
                str3 = benefitPoint.subsidyDesc;
            }
            return benefitPoint.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubsidyDesc() {
            return this.subsidyDesc;
        }

        @NotNull
        public final BenefitPoint copy(@Nullable String type, @Nullable String desc, @Nullable String subsidyDesc) {
            return new BenefitPoint(type, desc, subsidyDesc);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BenefitPoint)) {
                return false;
            }
            BenefitPoint benefitPoint = (BenefitPoint) other;
            return Intrinsics.areEqual(this.type, benefitPoint.type) && Intrinsics.areEqual(this.desc, benefitPoint.desc) && Intrinsics.areEqual(this.subsidyDesc, benefitPoint.subsidyDesc);
        }

        public int hashCode() {
            String str = this.type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.desc;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subsidyDesc;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BenefitPoint(type=" + this.type + ", desc=" + this.desc + ", subsidyDesc=" + this.subsidyDesc + DinamicTokenizer.TokenRPR;
        }

        public BenefitPoint(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.type = str;
            this.desc = str2;
            this.subsidyDesc = str3;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getDesc() {
            return this.desc;
        }

        @Nullable
        public final String getSubsidyDesc() {
            return this.subsidyDesc;
        }
    }
}
