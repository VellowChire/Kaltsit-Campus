package com.tmall.campus.community.post.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.post.PublishTitleTab;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: PublishTitleTabLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010#\u001a\u00020\u001aH\u0002J\u001a\u0010$\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020\nH\u0002J\u0012\u0010(\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0012\u0010\u0018\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0012\u0010)\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u000e\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\"J\u001a\u0010,\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010-\u001a\u00020.H\u0002R\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082.¢\u0006\u0004\n\u0002\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0017R(\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, m86443d2 = {"Lcom/tmall/campus/community/post/widget/PublishTitleTabLayout;", "Lcom/google/android/material/tabs/TabLayout;", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "data", "", "Lcom/tmall/campus/community/post/PublishTitleTab;", "[Lcom/tmall/campus/community/post/PublishTitleTab;", "findSenseTabGif", "", "getFindSenseTabGif", "()Ljava/lang/String;", "findSenseTabGif$delegate", "Lkotlin/Lazy;", "lastSelectedPosition", "Ljava/lang/Integer;", "onTabSelected", "Lkotlin/Function1;", "", "getOnTabSelected", "()Lkotlin/jvm/functions/Function1;", "setOnTabSelected", "(Lkotlin/jvm/functions/Function1;)V", "tabLayoutMediator", "Lcom/google/android/material/tabs/TabLayoutMediator;", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "init", "initTabContent", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "position", "onTabReselected", "onTabUnselected", "setUpWithViewPager2", "viewPager2", "updateTabSelectStatus", "isSelected", "", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PublishTitleTabLayout extends TabLayout implements TabLayout.OnTabSelectedListener {
    public PublishTitleTab[] data;

    /* JADX INFO: renamed from: findSenseTabGif$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy findSenseTabGif;

    @Nullable
    public Integer lastSelectedPosition;

    @Nullable
    public Function1<? super Integer, Unit> onTabSelected;

    @Nullable
    public TabLayoutMediator tabLayoutMediator;

    @Nullable
    public ViewPager2 viewPager;

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabReselected(@Nullable TabLayout.Tab tab) {
    }

    @Nullable
    public final Function1<Integer, Unit> getOnTabSelected() {
        return this.onTabSelected;
    }

    public final void setOnTabSelected(@Nullable Function1<? super Integer, Unit> function1) {
        this.onTabSelected = function1;
    }

    private final String getFindSenseTabGif() {
        return (String) this.findSenseTabGif.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PublishTitleTabLayout(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PublishTitleTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishTitleTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.findSenseTabGif = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.tmall.campus.community.post.widget.PublishTitleTabLayout$findSenseTabGif$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return ConfigUtils.readStringConfig("find_sense_tab_gif", "");
            }
        });
        init();
    }

    private final void init() {
        this.data = PublishTitleTab.values();
        addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
    }

    public final void setUpWithViewPager2(@NotNull ViewPager2 viewPager2) {
        Intrinsics.checkNotNullParameter(viewPager2, "viewPager2");
        this.viewPager = viewPager2;
        Intrinsics.checkNotNull(viewPager2);
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(this, viewPager2, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tmall.campus.community.post.widget.PublishTitleTabLayout$$ExternalSyntheticLambda0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                PublishTitleTabLayout.setUpWithViewPager2$lambda$0(this.f$0, tab, i);
            }
        });
        this.tabLayoutMediator = tabLayoutMediator;
        tabLayoutMediator.attach();
    }

    public static final void setUpWithViewPager2$lambda$0(PublishTitleTabLayout this$0, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(tab, "tab");
        this$0.initTabContent(tab, i);
    }

    private final void initTabContent(TabLayout.Tab tab, int position) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.item_tab_post, (ViewGroup) this, false);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_tab);
        PAGView pAGView = (PAGView) viewInflate.findViewById(R$id.pag_ai_corner);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_tab_gif);
        PublishTitleTab[] publishTitleTabArr = this.data;
        if (publishTitleTabArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            publishTitleTabArr = null;
        }
        String tabName = publishTitleTabArr[position].getTabName();
        if (position == PublishTitleTab.FIND_SENSE.ordinal()) {
            Intrinsics.checkNotNull(pAGView);
            ViewExtensionsKt.visible(pAGView);
            Intrinsics.checkNotNull(imageView);
            ViewExtensionsKt.visible(imageView);
        } else {
            Intrinsics.checkNotNull(pAGView);
            ViewExtensionsKt.gone(pAGView);
            Intrinsics.checkNotNull(imageView);
            ViewExtensionsKt.gone(imageView);
        }
        ImageViewExtensionsKt.load(imageView, getFindSenseTabGif(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        pAGView.setPath("assets://pag/post_title_find_sense.pag");
        textView.setText(tabName);
        if (tab == null) {
            return;
        }
        tab.setCustomView(viewInflate);
    }

    private final void updateTabSelectStatus(TabLayout.Tab tab, boolean isSelected) {
        View customView;
        if (tab == null || (customView = tab.getCustomView()) == null) {
            return;
        }
        TextView textView = (TextView) customView.findViewById(R$id.tv_tab);
        PAGView pAGView = (PAGView) customView.findViewById(R$id.pag_ai_corner);
        ImageView imageView = (ImageView) customView.findViewById(R$id.iv_tab_gif);
        textView.setEnabled(isSelected);
        if (isSelected) {
            textView.setTextSize(0, Resource.getSpDimensPixelSize(R$dimen.sp_20));
            textView.setTypeface(textView.getTypeface(), 1);
            if (tab.getPosition() == PublishTitleTab.FIND_SENSE.ordinal()) {
                Intrinsics.checkNotNull(imageView);
                ViewExtensionsKt.gone(imageView);
                Intrinsics.checkNotNull(pAGView);
                ViewExtensionsKt.visible(pAGView);
                PAGViewExtensionsKt.safePlay(pAGView);
                return;
            }
            return;
        }
        Typeface typefaceCreate = Typeface.create(textView.getTypeface(), 0);
        textView.setTextSize(0, Resource.getSpDimensPixelSize(R$dimen.sp_16));
        textView.setTypeface(typefaceCreate);
        Intrinsics.checkNotNull(pAGView);
        ViewExtensionsKt.gone(pAGView);
        if (tab.getPosition() == PublishTitleTab.FIND_SENSE.ordinal()) {
            Intrinsics.checkNotNull(imageView);
            ViewExtensionsKt.visible(imageView);
            ImageViewExtensionsKt.load(imageView, getFindSenseTabGif(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabSelected(@Nullable TabLayout.Tab tab) {
        Function1<? super Integer, Unit> function1;
        updateTabSelectStatus(tab, true);
        if ((tab != null ? Integer.valueOf(tab.getPosition()) : null) == null) {
            return;
        }
        int position = tab.getPosition();
        Integer num = this.lastSelectedPosition;
        if ((num == null || position != num.intValue()) && (function1 = this.onTabSelected) != null) {
            function1.invoke(Integer.valueOf(tab.getPosition()));
        }
        this.lastSelectedPosition = Integer.valueOf(tab.getPosition());
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabUnselected(@Nullable TabLayout.Tab tab) {
        updateTabSelectStatus(tab, false);
    }
}
