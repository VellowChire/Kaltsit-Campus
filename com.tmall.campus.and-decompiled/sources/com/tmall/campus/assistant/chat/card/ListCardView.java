package com.tmall.campus.assistant.chat.card;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.fastjson.JSON;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.R$drawable;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.chat.card.ListCardView;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.route.INavigator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ListCardView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0004$%&'B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0012\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0014\u0010\u001c\u001a\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ \u0010\u001e\u001a\u00020\u00152\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00150\u0014J \u0010 \u001a\u00020\u00152\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00150\u0014J\b\u0010!\u001a\u00020\u0015H\u0002J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\bH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/card/ListCardView;", "Landroid/widget/FrameLayout;", "Lcom/tmall/campus/assistant/chat/card/IAICardView;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/tmall/campus/assistant/chat/card/ListCardView$ListCardPagerAdapter;", "allData", "", "Lcom/tmall/campus/assistant/chat/card/ListCardView$ListCardItem;", "indicatorWindowStart", "lastPosition", "llIndicators", "Landroid/widget/LinearLayout;", "onMainButtonClickListener", "Lkotlin/Function2;", "", "onSubButtonClickListener", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "refresh", "item", "", "setData", "data", "setOnMainButtonClickListener", "listener", "setOnSubButtonClickListener", "setupViewPager", "updateIndicators", "currentPosition", "ActionButton", "Companion", "ListCardItem", "ListCardPagerAdapter", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nListCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListCardView.kt\ncom/tmall/campus/assistant/chat/card/ListCardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,339:1\n1#2:340\n*E\n"})
public final class ListCardView extends FrameLayout implements IAICardView {

    @NotNull
    public final ListCardPagerAdapter adapter;

    @NotNull
    public List<ListCardItem> allData;
    public int indicatorWindowStart;
    public int lastPosition;

    @NotNull
    public final LinearLayout llIndicators;

    @Nullable
    public Function2<? super ListCardItem, ? super Integer, Unit> onMainButtonClickListener;

    @Nullable
    public Function2<? super ListCardItem, ? super Integer, Unit> onSubButtonClickListener;

    @NotNull
    public final ViewPager2 viewPager;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ListCardView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ListCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ListCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ListCardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.adapter = new ListCardPagerAdapter();
        this.allData = CollectionsKt__CollectionsKt.emptyList();
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_card_common_list, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.view_pager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.viewPager = (ViewPager2) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.ll_indicators);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.llIndicators = (LinearLayout) viewFindViewById2;
        setupViewPager();
    }

    public final void setupViewPager() {
        this.viewPager.setAdapter(this.adapter);
        this.adapter.setOnMainButtonClickListener(new Function2<ListCardItem, Integer, Unit>() { // from class: com.tmall.campus.assistant.chat.card.ListCardView.setupViewPager.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(ListCardItem listCardItem, Integer num) {
                invoke(listCardItem, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull ListCardItem item, int i) {
                Intrinsics.checkNotNullParameter(item, "item");
                Function2 function2 = ListCardView.this.onMainButtonClickListener;
                if (function2 != null) {
                    function2.mo86887invoke(item, Integer.valueOf(i));
                }
            }
        });
        this.adapter.setOnSubButtonClickListener(new Function2<ListCardItem, Integer, Unit>() { // from class: com.tmall.campus.assistant.chat.card.ListCardView.setupViewPager.2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(ListCardItem listCardItem, Integer num) {
                invoke(listCardItem, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull ListCardItem item, int i) {
                Intrinsics.checkNotNullParameter(item, "item");
                Function2 function2 = ListCardView.this.onSubButtonClickListener;
                if (function2 != null) {
                    function2.mo86887invoke(item, Integer.valueOf(i));
                }
            }
        });
        this.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.tmall.campus.assistant.chat.card.ListCardView.setupViewPager.3
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                ListCardView.this.updateIndicators(position);
            }
        });
    }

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

    public final void setData(@NotNull List<ListCardItem> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.allData = data;
        this.adapter.setData(data);
        post(new Runnable() { // from class: com.tmall.campus.assistant.chat.card.ListCardView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ListCardView.setData$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$0(ListCardView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateIndicators(0);
    }

    @Override // com.tmall.campus.assistant.chat.card.IAICardView
    public void refresh(@Nullable String item) {
        List<ListCardItem> array;
        if (item == null || (array = JSON.parseArray(item, ListCardItem.class)) == null) {
            return;
        }
        setData(array);
    }

    public final void setOnMainButtonClickListener(@NotNull Function2<? super ListCardItem, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onMainButtonClickListener = listener;
    }

    public final void setOnSubButtonClickListener(@NotNull Function2<? super ListCardItem, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onSubButtonClickListener = listener;
    }

    /* JADX INFO: compiled from: ListCardView.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003JE\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/card/ListCardView$ListCardItem;", "", RemoteMessageConst.Notification.ICON, "", "title", "subTitle", "mainButton", "Lcom/tmall/campus/assistant/chat/card/ListCardView$ActionButton;", "subButton", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/assistant/chat/card/ListCardView$ActionButton;Lcom/tmall/campus/assistant/chat/card/ListCardView$ActionButton;)V", "getIcon", "()Ljava/lang/String;", "getMainButton", "()Lcom/tmall/campus/assistant/chat/card/ListCardView$ActionButton;", "getSubButton", "getSubTitle", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ListCardItem {

        @Nullable
        private final String icon;

        @Nullable
        private final ActionButton mainButton;

        @Nullable
        private final ActionButton subButton;

        @Nullable
        private final String subTitle;

        @Nullable
        private final String title;

        public static /* synthetic */ ListCardItem copy$default(ListCardItem listCardItem, String str, String str2, String str3, ActionButton actionButton, ActionButton actionButton2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = listCardItem.icon;
            }
            if ((i & 2) != 0) {
                str2 = listCardItem.title;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                str3 = listCardItem.subTitle;
            }
            String str5 = str3;
            if ((i & 8) != 0) {
                actionButton = listCardItem.mainButton;
            }
            ActionButton actionButton3 = actionButton;
            if ((i & 16) != 0) {
                actionButton2 = listCardItem.subButton;
            }
            return listCardItem.copy(str, str4, str5, actionButton3, actionButton2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final ActionButton getMainButton() {
            return this.mainButton;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final ActionButton getSubButton() {
            return this.subButton;
        }

        @NotNull
        public final ListCardItem copy(@Nullable String icon, @Nullable String title, @Nullable String subTitle, @Nullable ActionButton mainButton, @Nullable ActionButton subButton) {
            return new ListCardItem(icon, title, subTitle, mainButton, subButton);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListCardItem)) {
                return false;
            }
            ListCardItem listCardItem = (ListCardItem) other;
            return Intrinsics.areEqual(this.icon, listCardItem.icon) && Intrinsics.areEqual(this.title, listCardItem.title) && Intrinsics.areEqual(this.subTitle, listCardItem.subTitle) && Intrinsics.areEqual(this.mainButton, listCardItem.mainButton) && Intrinsics.areEqual(this.subButton, listCardItem.subButton);
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subTitle;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            ActionButton actionButton = this.mainButton;
            int iHashCode4 = (iHashCode3 + (actionButton == null ? 0 : actionButton.hashCode())) * 31;
            ActionButton actionButton2 = this.subButton;
            return iHashCode4 + (actionButton2 != null ? actionButton2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ListCardItem(icon=" + this.icon + ", title=" + this.title + ", subTitle=" + this.subTitle + ", mainButton=" + this.mainButton + ", subButton=" + this.subButton + DinamicTokenizer.TokenRPR;
        }

        public ListCardItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable ActionButton actionButton, @Nullable ActionButton actionButton2) {
            this.icon = str;
            this.title = str2;
            this.subTitle = str3;
            this.mainButton = actionButton;
            this.subButton = actionButton2;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final ActionButton getMainButton() {
            return this.mainButton;
        }

        @Nullable
        public final ActionButton getSubButton() {
            return this.subButton;
        }

        @Nullable
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: ListCardView.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/card/ListCardView$ActionButton;", "", "text", "", "url", "enabled", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getText", "()Ljava/lang/String;", "getUrl", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tmall/campus/assistant/chat/card/ListCardView$ActionButton;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ActionButton {

        @Nullable
        private final Boolean enabled;

        @Nullable
        private final String text;

        @Nullable
        private final String url;

        public static /* synthetic */ ActionButton copy$default(ActionButton actionButton, String str, String str2, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = actionButton.text;
            }
            if ((i & 2) != 0) {
                str2 = actionButton.url;
            }
            if ((i & 4) != 0) {
                bool = actionButton.enabled;
            }
            return actionButton.copy(str, str2, bool);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getEnabled() {
            return this.enabled;
        }

        @NotNull
        public final ActionButton copy(@Nullable String text, @Nullable String url, @Nullable Boolean enabled) {
            return new ActionButton(text, url, enabled);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionButton)) {
                return false;
            }
            ActionButton actionButton = (ActionButton) other;
            return Intrinsics.areEqual(this.text, actionButton.text) && Intrinsics.areEqual(this.url, actionButton.url) && Intrinsics.areEqual(this.enabled, actionButton.enabled);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.url;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool = this.enabled;
            return iHashCode2 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActionButton(text=" + this.text + ", url=" + this.url + ", enabled=" + this.enabled + DinamicTokenizer.TokenRPR;
        }

        public ActionButton(@Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
            this.text = str;
            this.url = str2;
            this.enabled = bool;
        }

        @Nullable
        public final Boolean getEnabled() {
            return this.enabled;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: ListCardView.kt */
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u0007H\u0016J\u001c\u0010\u000e\u001a\u00020\b2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\u001c\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J\u0014\u0010\u0015\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\fJ \u0010\u0017\u001a\u00020\b2\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005J \u0010\u0019\u001a\u00020\b2\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005R\"\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/card/ListCardView$ListCardPagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/assistant/chat/card/ListCardView$ListCardPagerAdapter$PageViewHolder;", "()V", "onMainButtonClickListener", "Lkotlin/Function2;", "Lcom/tmall/campus/assistant/chat/card/ListCardView$ListCardItem;", "", "", "onSubButtonClickListener", "pages", "", "", "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setData", "allData", "setOnMainButtonClickListener", "listener", "setOnSubButtonClickListener", "PageViewHolder", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class ListCardPagerAdapter extends RecyclerView.Adapter<PageViewHolder> {

        @Nullable
        public Function2<? super ListCardItem, ? super Integer, Unit> onMainButtonClickListener;

        @Nullable
        public Function2<? super ListCardItem, ? super Integer, Unit> onSubButtonClickListener;

        @NotNull
        public final List<List<ListCardItem>> pages = new ArrayList();

        public final void setData(@NotNull List<ListCardItem> allData) {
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

        public final void setOnMainButtonClickListener(@NotNull Function2<? super ListCardItem, ? super Integer, Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.onMainButtonClickListener = listener;
        }

        public final void setOnSubButtonClickListener(@NotNull Function2<? super ListCardItem, ? super Integer, Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.onSubButtonClickListener = listener;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        public PageViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            LinearLayout linearLayout = new LinearLayout(parent.getContext());
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            linearLayout.setOrientation(1);
            linearLayout.setId(R$id.ll_container);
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

        /* JADX INFO: compiled from: ListCardView.kt */
        @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ \u0010\f\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/card/ListCardView$ListCardPagerAdapter$PageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/assistant/chat/card/ListCardView$ListCardPagerAdapter;Landroid/view/View;)V", "llContainer", "Landroid/widget/LinearLayout;", "bind", "", "pageItems", "", "Lcom/tmall/campus/assistant/chat/card/ListCardView$ListCardItem;", "bindItemView", "item", "position", "", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
        @SourceDebugExtension({"SMAP\nListCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListCardView.kt\ncom/tmall/campus/assistant/chat/card/ListCardView$ListCardPagerAdapter$PageViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,339:1\n1864#2,3:340\n1#3:343\n29#4:344\n29#4:345\n*S KotlinDebug\n*F\n+ 1 ListCardView.kt\ncom/tmall/campus/assistant/chat/card/ListCardView$ListCardPagerAdapter$PageViewHolder\n*L\n275#1:340,3\n320#1:344\n332#1:345\n*E\n"})
        public final class PageViewHolder extends RecyclerView.ViewHolder {

            @NotNull
            public final LinearLayout llContainer;
            public final /* synthetic */ ListCardPagerAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PageViewHolder(@NotNull ListCardPagerAdapter listCardPagerAdapter, View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.this$0 = listCardPagerAdapter;
                this.llContainer = (LinearLayout) itemView;
            }

            public final void bind(@NotNull List<ListCardItem> pageItems) {
                Intrinsics.checkNotNullParameter(pageItems, "pageItems");
                this.llContainer.removeAllViews();
                int i = 0;
                for (Object obj : pageItems) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    View viewInflate = LayoutInflater.from(this.itemView.getContext()).inflate(R$layout.view_card_common_list_item, (ViewGroup) this.llContainer, false);
                    Intrinsics.checkNotNull(viewInflate);
                    bindItemView(viewInflate, (ListCardItem) obj, i);
                    this.llContainer.addView(viewInflate);
                    if (i < pageItems.size() - 1) {
                        View view = new View(viewInflate.getContext());
                        view.setLayoutParams(new LinearLayout.LayoutParams(-1, viewInflate.getContext().getResources().getDimensionPixelSize(R$dimen.dp_8)));
                        this.llContainer.addView(view);
                    }
                    i = i2;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x00d6  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void bindItemView(View itemView, final ListCardItem item, final int position) {
                TextView textView;
                TextView textView2;
                final TextView textView3;
                Unit unit;
                View viewFindViewById = itemView.findViewById(R$id.iv_logo);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                ImageView imageView = (ImageView) viewFindViewById;
                View viewFindViewById2 = itemView.findViewById(R$id.tv_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                TextView textView4 = (TextView) viewFindViewById2;
                View viewFindViewById3 = itemView.findViewById(R$id.tv_subtitle);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                TextView textView5 = (TextView) viewFindViewById3;
                View viewFindViewById4 = itemView.findViewById(R$id.tv_main);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                TextView textView6 = (TextView) viewFindViewById4;
                View viewFindViewById5 = itemView.findViewById(R$id.tv_sub);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
                TextView textView7 = (TextView) viewFindViewById5;
                Logger.INSTANCE.bindExposureTag(itemView, BlockEnum.AI_CARD.getBlock(), String.valueOf(position), BeanUtils.INSTANCE.beanToMap(item));
                String icon = item.getIcon();
                if (icon == null || icon.length() == 0) {
                    textView = textView6;
                    textView2 = textView5;
                } else {
                    textView = textView6;
                    textView2 = textView5;
                    ImageViewExtensionsKt.load(imageView, item.getIcon(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
                textView4.setText(item.getTitle());
                textView2.setText(item.getSubTitle());
                ActionButton mainButton = item.getMainButton();
                Unit unit2 = null;
                if (mainButton == null) {
                    textView3 = textView;
                    unit = null;
                } else {
                    String text = mainButton.getText();
                    if (!(!(text == null || text.length() == 0))) {
                        mainButton = null;
                    }
                    if (mainButton != null) {
                        textView3 = textView;
                        textView3.setEnabled(Intrinsics.areEqual(mainButton.getEnabled(), Boolean.TRUE));
                        textView3.setText(mainButton.getText());
                        final String url = mainButton.getUrl();
                        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.chat.card.ListCardView$ListCardPagerAdapter$PageViewHolder$$ExternalSyntheticLambda0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ListCardView.ListCardPagerAdapter.PageViewHolder.bindItemView$lambda$4$lambda$3(position, item, url, textView3, view);
                            }
                        });
                        ViewExtensionsKt.visible(textView3);
                        unit = Unit.INSTANCE;
                    }
                }
                if (unit == null) {
                    ViewExtensionsKt.gone(textView3);
                }
                ActionButton subButton = item.getSubButton();
                if (subButton != null) {
                    String text2 = subButton.getText();
                    if (!(!(text2 == null || text2.length() == 0))) {
                        subButton = null;
                    }
                    if (subButton != null) {
                        textView7.setText(subButton.getText());
                        final String url2 = subButton.getUrl();
                        textView7.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.chat.card.ListCardView$ListCardPagerAdapter$PageViewHolder$$ExternalSyntheticLambda1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ListCardView.ListCardPagerAdapter.PageViewHolder.bindItemView$lambda$9$lambda$8(position, item, url2, textView3, view);
                            }
                        });
                        ViewExtensionsKt.visible(textView7);
                        unit2 = Unit.INSTANCE;
                    }
                }
                if (unit2 == null) {
                    ViewExtensionsKt.gone(textView7);
                }
            }

            public static final void bindItemView$lambda$4$lambda$3(int i, ListCardItem item, String str, TextView tvMain, View view) {
                INavigator iNavigator;
                Intrinsics.checkNotNullParameter(item, "$item");
                Intrinsics.checkNotNullParameter(tvMain, "$tvMain");
                Logger.INSTANCE.viewClick("page_ai_chat", BlockEnum.AI_CARD_FIRST_BTN.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(i), item));
                if (str == null || (iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0])) == null) {
                    return;
                }
                Context context = tvMain.getContext();
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                iNavigator.openPage(context, uri);
            }

            public static final void bindItemView$lambda$9$lambda$8(int i, ListCardItem item, String str, TextView tvMain, View view) {
                INavigator iNavigator;
                Intrinsics.checkNotNullParameter(item, "$item");
                Intrinsics.checkNotNullParameter(tvMain, "$tvMain");
                Logger.INSTANCE.viewClick("page_ai_chat", BlockEnum.AI_CARD_SECOND_BTN.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(i), item));
                if (str == null || (iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0])) == null) {
                    return;
                }
                Context context = tvMain.getContext();
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                iNavigator.openPage(context, uri);
            }
        }
    }
}
