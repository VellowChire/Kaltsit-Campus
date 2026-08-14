package com.tmall.campus.community.community.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.taobao.android.dinamicx.widget.viewpager.tab.DXTabItemWidgetNode;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.R$anim;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.community.bean.CommunityTabResourceCode;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityHomeTabLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 72\u00020\u00012\u00020\u0002:\u00017B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u001e\u001a\u00020\u0015H\u0002J\u001a\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\nH\u0002J\u0012\u0010#\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0012\u0010$\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0012\u0010%\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u0018\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000eH\u0002J\u0016\u0010*\u001a\u00020\u00152\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010,J\u000e\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u001dJ\u0018\u0010/\u001a\u00020\u00152\u0006\u0010 \u001a\u00020!2\u0006\u00100\u001a\u000201H\u0002J\u001a\u00102\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u00100\u001a\u000201H\u0002J\u0018\u00103\u001a\u00020\u00152\u0006\u0010 \u001a\u00020!2\u0006\u00100\u001a\u000201H\u0002J\u0018\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u00020\n2\u0006\u00106\u001a\u000201H\u0002R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R.\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, m86443d2 = {"Lcom/tmall/campus/community/community/widget/CommunityHomeTabLayout;", "Lcom/google/android/material/tabs/TabLayout;", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "data", "", "Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo;", "getData", "()Ljava/util/List;", "lastSelectedPosition", "Ljava/lang/Integer;", "onTabSelectedListener", "Lkotlin/Function2;", "", "getOnTabSelectedListener", "()Lkotlin/jvm/functions/Function2;", "setOnTabSelectedListener", "(Lkotlin/jvm/functions/Function2;)V", "tabLayoutMediator", "Lcom/google/android/material/tabs/TabLayoutMediator;", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "init", "initTabContent", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "position", "onTabReselected", "onTabSelected", "onTabUnselected", "playAnim", "ivLogo", "Landroid/widget/ImageView;", "item", "setData", "tabList", "", "setUpWithViewPager2", "viewPager2", "updateCommonParams", DXTabItemWidgetNode.TYPE_SELECTED, "", "updateHotTopicTab", "updateSelectStatus", "updateTabTextColor", "selectedPosition", "dark", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCommunityHomeTabLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommunityHomeTabLayout.kt\ncom/tmall/campus/community/community/widget/CommunityHomeTabLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,231:1\n1#2:232\n*E\n"})
public final class CommunityHomeTabLayout extends TabLayout implements TabLayout.OnTabSelectedListener {

    @NotNull
    public final List<CommunityTabResourceCode.CommunityTabInfo> data;

    @Nullable
    public Integer lastSelectedPosition;

    @Nullable
    public Function2<? super Integer, ? super CommunityTabResourceCode.CommunityTabInfo, Unit> onTabSelectedListener;

    @Nullable
    public TabLayoutMediator tabLayoutMediator;

    @Nullable
    public ViewPager2 viewPager;

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabReselected(@Nullable TabLayout.Tab tab) {
    }

    @Nullable
    public final Function2<Integer, CommunityTabResourceCode.CommunityTabInfo, Unit> getOnTabSelectedListener() {
        return this.onTabSelectedListener;
    }

    public final void setOnTabSelectedListener(@Nullable Function2<? super Integer, ? super CommunityTabResourceCode.CommunityTabInfo, Unit> function2) {
        this.onTabSelectedListener = function2;
    }

    @NotNull
    public final List<CommunityTabResourceCode.CommunityTabInfo> getData() {
        return this.data;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommunityHomeTabLayout(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommunityHomeTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityHomeTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.data = new ArrayList();
        init();
    }

    public final void setData(@Nullable List<CommunityTabResourceCode.CommunityTabInfo> tabList) {
        if (tabList == null) {
            return;
        }
        this.data.clear();
        this.data.addAll(tabList);
    }

    public final void setUpWithViewPager2(@NotNull ViewPager2 viewPager2) {
        Intrinsics.checkNotNullParameter(viewPager2, "viewPager2");
        this.viewPager = viewPager2;
        Intrinsics.checkNotNull(viewPager2);
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(this, viewPager2, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tmall.campus.community.community.widget.CommunityHomeTabLayout$$ExternalSyntheticLambda0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                CommunityHomeTabLayout.setUpWithViewPager2$lambda$0(this.f$0, tab, i);
            }
        });
        this.tabLayoutMediator = tabLayoutMediator;
        tabLayoutMediator.attach();
    }

    public static final void setUpWithViewPager2$lambda$0(CommunityHomeTabLayout this$0, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(tab, "tab");
        this$0.initTabContent(tab, i);
    }

    private final void initTabContent(TabLayout.Tab tab, int position) {
        TabLayout.Tab tabAt;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.item_tab_home_community, (ViewGroup) this, false);
        CommunityTabResourceCode.CommunityTabInfo communityTabInfo = this.data.get(position);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_content);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_content);
        if (position == 1) {
            Intrinsics.checkNotNull(textView);
            ViewExtensionsKt.gone(textView);
            Intrinsics.checkNotNull(imageView);
            ViewExtensionsKt.visible(imageView);
            imageView.setImageResource(R$drawable.ic_tab_hot_topic_content_unselected);
        } else {
            Intrinsics.checkNotNull(textView);
            ViewExtensionsKt.visible(textView);
            Intrinsics.checkNotNull(imageView);
            ViewExtensionsKt.gone(imageView);
        }
        String tabName = communityTabInfo.getTabName();
        if (tabName != null) {
            textView.setText(tabName);
        }
        if (position == 0 && (tabAt = getTabAt(position)) != null) {
            tabAt.select();
        }
        if (tab == null) {
            return;
        }
        tab.setCustomView(viewInflate);
    }

    private final void init() {
        addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabSelected(@Nullable TabLayout.Tab tab) {
        Function2<? super Integer, ? super CommunityTabResourceCode.CommunityTabInfo, Unit> function2;
        if (tab == null) {
            return;
        }
        int position = tab.getPosition();
        Integer num = this.lastSelectedPosition;
        if ((num == null || position != num.intValue()) && (function2 = this.onTabSelectedListener) != null) {
            function2.mo86887invoke(Integer.valueOf(tab.getPosition()), this.data.get(position));
        }
        updateSelectStatus(tab, true);
        this.lastSelectedPosition = Integer.valueOf(tab.getPosition());
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabUnselected(@Nullable TabLayout.Tab tab) {
        if (tab == null) {
            return;
        }
        updateSelectStatus(tab, false);
    }

    public final void updateSelectStatus(TabLayout.Tab tab, boolean selected) {
        updateCommonParams(tab, selected);
        updateHotTopicTab(tab, selected);
    }

    public final void updateCommonParams(TabLayout.Tab tab, boolean selected) {
        View customView = tab.getCustomView();
        if (customView != null) {
            int position = tab.getPosition();
            CommunityTabResourceCode.CommunityTabInfo communityTabInfo = this.data.get(position);
            ImageView imageView = (ImageView) customView.findViewById(R$id.iv_content);
            TextView textView = (TextView) customView.findViewById(R$id.tv_content);
            ImageView imageView2 = (ImageView) customView.findViewById(R$id.iv_logo);
            FrameLayout frameLayout = (FrameLayout) customView.findViewById(R$id.fl_content_container);
            frameLayout.setBackground(selected ? Resource.INSTANCE.getDrawable(R$drawable.bg_tab_home_community) : null);
            Intrinsics.checkNotNull(imageView2);
            if (selected) {
                ViewExtensionsKt.visible(imageView2);
            } else {
                ViewExtensionsKt.gone(imageView2);
            }
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            layoutParams2.leftMargin = selected ? DimensionExtensionsKt.getMargin18() : 0;
            layoutParams4.leftMargin = selected ? DimensionExtensionsKt.getMargin18() : 0;
            imageView.setLayoutParams(layoutParams2);
            textView.setLayoutParams(layoutParams4);
            if (selected) {
                frameLayout.setPadding(DimensionExtensionsKt.getMargin6(), customView.getPaddingTop(), DimensionExtensionsKt.getMargin6(), customView.getPaddingBottom());
                updateTabTextColor(position, !Intrinsics.areEqual(communityTabInfo.getWhiteMode(), Boolean.TRUE));
                textView.setTextColor(Resource.INSTANCE.getColor(R$color.white));
                Integer num = this.lastSelectedPosition;
                if (num != null && num.intValue() == position) {
                    ViewExtensionsKt.visible(imageView2);
                    String tabLogo = communityTabInfo.getTabLogo();
                    if (tabLogo != null && !StringsKt__StringsJVMKt.isBlank(tabLogo)) {
                        ImageViewExtensionsKt.load(imageView2, communityTabInfo.getTabLogo(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                        return;
                    }
                    Integer logoResourceId = communityTabInfo.getLogoResourceId();
                    if (logoResourceId != null) {
                        imageView2.setImageResource(logoResourceId.intValue());
                        return;
                    }
                    return;
                }
                playAnim(imageView2, communityTabInfo);
                return;
            }
            frameLayout.setPadding(0, customView.getPaddingTop(), 0, customView.getPaddingBottom());
        }
    }

    public final void updateHotTopicTab(TabLayout.Tab tab, boolean selected) {
        TabLayout.Tab tabAt;
        View customView;
        if (tab == null) {
            return;
        }
        int position = tab.getPosition();
        CommunityTabResourceCode.CommunityTabInfo communityTabInfo = this.data.get(position);
        if (!selected || (tabAt = getTabAt(1)) == null || (customView = tabAt.getCustomView()) == null) {
            return;
        }
        if (position == 1) {
            ((ImageView) customView.findViewById(R$id.iv_content)).setImageResource(R$drawable.ic_tab_hot_topic_content_selected);
        } else {
            ((ImageView) customView.findViewById(R$id.iv_content)).setImageResource(!Intrinsics.areEqual(communityTabInfo.getWhiteMode(), Boolean.TRUE) ? R$drawable.ic_tab_hot_topic_content_unselected : R$drawable.ic_tab_hot_topic_content_white);
        }
    }

    public final void updateTabTextColor(int selectedPosition, boolean dark) {
        TabLayout.Tab tabAt;
        View customView;
        TextView textView;
        int tabCount = getTabCount();
        for (int i = 0; i < tabCount; i++) {
            if (i != selectedPosition && (tabAt = getTabAt(i)) != null && (customView = tabAt.getCustomView()) != null && (textView = (TextView) customView.findViewById(R$id.tv_content)) != null) {
                textView.setTextColor(Resource.INSTANCE.getColor(dark ? com.tmall.campus.p1499ui.R$color.color_191919 : R$color.white));
            }
        }
    }

    public final void playAnim(final ImageView ivLogo, CommunityTabResourceCode.CommunityTabInfo item) {
        String tabLogo = item.getTabLogo();
        if (tabLogo != null && !StringsKt__StringsJVMKt.isBlank(tabLogo)) {
            ImageViewExtensionsKt.load(ivLogo, item.getTabLogo(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? new RequestListener<Drawable>() { // from class: com.tmall.campus.community.community.widget.CommunityHomeTabLayout$playAnim$1$1
                @Override // com.bumptech.glide.request.RequestListener
                public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @Nullable Target<Drawable> target, boolean isFirstResource) {
                    ViewExtensionsKt.gone(ivLogo);
                    return false;
                }

                @Override // com.bumptech.glide.request.RequestListener
                public boolean onResourceReady(@Nullable Drawable resource, @Nullable Object model, @Nullable Target<Drawable> target, @Nullable DataSource dataSource, boolean isFirstResource) {
                    ViewExtensionsKt.visible(ivLogo);
                    ivLogo.startAnimation(AnimationUtils.loadAnimation(ivLogo.getContext(), R$anim.anim_tab_logo));
                    return false;
                }
            } : null));
            return;
        }
        if (item.getLogoResourceId() != null) {
            Integer logoResourceId = item.getLogoResourceId();
            if (logoResourceId != null) {
                ImageViewExtensionsKt.load(ivLogo, logoResourceId.intValue(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? new RequestListener<Drawable>() { // from class: com.tmall.campus.community.community.widget.CommunityHomeTabLayout$playAnim$1$2$1
                    @Override // com.bumptech.glide.request.RequestListener
                    public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @Nullable Target<Drawable> target, boolean isFirstResource) {
                        ViewExtensionsKt.gone(ivLogo);
                        return false;
                    }

                    @Override // com.bumptech.glide.request.RequestListener
                    public boolean onResourceReady(@Nullable Drawable resource, @Nullable Object model, @Nullable Target<Drawable> target, @Nullable DataSource dataSource, boolean isFirstResource) {
                        ViewExtensionsKt.visible(ivLogo);
                        ivLogo.startAnimation(AnimationUtils.loadAnimation(ivLogo.getContext(), R$anim.anim_tab_logo));
                        return false;
                    }
                } : null));
                return;
            }
            return;
        }
        ViewExtensionsKt.gone(ivLogo);
    }
}
