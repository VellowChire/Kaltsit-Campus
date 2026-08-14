package com.tmall.campus.p1499ui.widget.community;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TextTabLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010)\u001a\u00020\u000bH\u0016J\u0017\u0010*\u001a\u0004\u0018\u00010\u00152\u0006\u0010+\u001a\u00028\u0000H&¢\u0006\u0002\u0010,J\b\u0010-\u001a\u00020\u000fH\u0002J\u0018\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u000bH\u0016J\u0012\u0010\r\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0012\u00102\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0012\u00103\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0012\u00104\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u000e\u00105\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015J\u0014\u00106\u001a\u00020\u000f2\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u000008J\u000e\u00109\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020(J\u001b\u0010;\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000b2\u0006\u0010+\u001a\u00028\u0000¢\u0006\u0002\u0010<J\u001a\u0010=\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u0001002\u0006\u0010>\u001a\u00020?H\u0016R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R<\u0010 \u001a$\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010!j\u0004\u0018\u0001`\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/TextTabLayout;", "T", "Lcom/google/android/material/tabs/TabLayout;", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onTabReselected", "Lkotlin/Function0;", "", "getOnTabReselected", "()Lkotlin/jvm/functions/Function0;", "setOnTabReselected", "(Lkotlin/jvm/functions/Function0;)V", "pageName", "", "getPageName", "()Ljava/lang/String;", "setPageName", "(Ljava/lang/String;)V", "tabContentList", "", "getTabContentList", "()Ljava/util/List;", "tabLayoutMediator", "Lcom/google/android/material/tabs/TabLayoutMediator;", "tabRouter", "Lkotlin/Function2;", "Lcom/tmall/campus/ui/widget/community/tabRouter;", "getTabRouter", "()Lkotlin/jvm/functions/Function2;", "setTabRouter", "(Lkotlin/jvm/functions/Function2;)V", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "getTabLayout", "getTabText", "tabContent", "(Ljava/lang/Object;)Ljava/lang/String;", "init", "initTabContent", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "position", "onTabSelected", "onTabUnselected", "selectTab", "setAppPage", "setTabContentList", "tabContents", "", "setUpWithViewPager2", "viewPager2", "updateTabContent", "(ILjava/lang/Object;)V", "updateTabSelectStatus", "isSelected", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public abstract class TextTabLayout<T> extends TabLayout implements TabLayout.OnTabSelectedListener {

    @Nullable
    public Function0<Unit> onTabReselected;

    @Nullable
    public String pageName;

    @NotNull
    public final List<T> tabContentList;

    @Nullable
    public TabLayoutMediator tabLayoutMediator;

    @Nullable
    public Function2<? super Integer, ? super Function0<Unit>, Unit> tabRouter;

    @Nullable
    public ViewPager2 viewPager;

    @Nullable
    public abstract String getTabText(T tabContent);

    @NotNull
    public final List<T> getTabContentList() {
        return this.tabContentList;
    }

    @Nullable
    public final Function2<Integer, Function0<Unit>, Unit> getTabRouter() {
        return this.tabRouter;
    }

    public final void setTabRouter(@Nullable Function2<? super Integer, ? super Function0<Unit>, Unit> function2) {
        this.tabRouter = function2;
    }

    @Nullable
    public final String getPageName() {
        return this.pageName;
    }

    public final void setPageName(@Nullable String str) {
        this.pageName = str;
    }

    @Nullable
    public final Function0<Unit> getOnTabReselected() {
        return this.onTabReselected;
    }

    public final void setOnTabReselected(@Nullable Function0<Unit> function0) {
        this.onTabReselected = function0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextTabLayout(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tabContentList = new ArrayList();
        init();
    }

    private final void init() {
        addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
    }

    public final void setUpWithViewPager2(@NotNull ViewPager2 viewPager2) {
        Intrinsics.checkNotNullParameter(viewPager2, "viewPager2");
        this.viewPager = viewPager2;
        Intrinsics.checkNotNull(viewPager2);
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(this, viewPager2, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tmall.campus.ui.widget.community.TextTabLayout$$ExternalSyntheticLambda0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                TextTabLayout.setUpWithViewPager2$lambda$0(this.f$0, tab, i);
            }
        });
        this.tabLayoutMediator = tabLayoutMediator;
        tabLayoutMediator.attach();
    }

    public static final void setUpWithViewPager2$lambda$0(TextTabLayout this$0, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(tab, "tab");
        this$0.initTabContent(tab, i);
    }

    public final void setTabContentList(@NotNull List<? extends T> tabContents) {
        Intrinsics.checkNotNullParameter(tabContents, "tabContents");
        this.tabContentList.clear();
        this.tabContentList.addAll(tabContents);
    }

    public final void setAppPage(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.pageName = pageName;
    }

    public int getTabLayout() {
        return R$layout.item_tab_community;
    }

    public void initTabContent(@NotNull TabLayout.Tab tab, int position) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        View viewInflate = LayoutInflater.from(getContext()).inflate(getTabLayout(), (ViewGroup) this, false);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_tab);
        textView.setText(getTabText(this.tabContentList.get(position)));
        textView.setEnabled(false);
        tab.setCustomView(viewInflate);
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabSelected(@Nullable TabLayout.Tab tab) {
        updateTabSelectStatus(tab, true);
    }

    @Override // com.google.android.material.tabs.TabLayout
    public void selectTab(@Nullable final TabLayout.Tab tab) {
        Function2<? super Integer, ? super Function0<Unit>, Unit> function2 = this.tabRouter;
        if (function2 != null) {
            function2.mo86887invoke(tab != null ? Integer.valueOf(tab.getPosition()) : null, new Function0<Unit>(this) { // from class: com.tmall.campus.ui.widget.community.TextTabLayout.selectTab.1
                final /* synthetic */ TextTabLayout<T> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    TextTabLayout.super.selectTab(tab);
                }
            });
            obj = Unit.INSTANCE;
        }
        if (obj == null) {
            super.selectTab(tab);
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabUnselected(@Nullable TabLayout.Tab tab) {
        updateTabSelectStatus(tab, false);
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabReselected(@Nullable TabLayout.Tab tab) {
        Function0<Unit> function0 = this.onTabReselected;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void updateTabSelectStatus(@Nullable TabLayout.Tab tab, boolean isSelected) {
        View customView;
        if (tab == null || (customView = tab.getCustomView()) == null) {
            return;
        }
        TextView textView = (TextView) customView.findViewById(R$id.tv_tab);
        textView.setEnabled(isSelected);
        if (isSelected) {
            textView.setTypeface(textView.getTypeface(), 1);
        } else {
            textView.setTypeface(Typeface.create(textView.getTypeface(), 0));
        }
    }

    public final void updateTabContent(int position, T tabContent) {
        View customView;
        View customView2;
        if (position >= this.tabContentList.size()) {
            return;
        }
        this.tabContentList.set(position, tabContent);
        TabLayout.Tab tabAt = getTabAt(position);
        if (tabAt == null || (customView = tabAt.getCustomView()) == null) {
            return;
        }
        ((TextView) customView.findViewById(R$id.tv_tab)).setText(getTabText(tabContent));
        TabLayout.Tab tabAt2 = getTabAt(position);
        ViewParent parent = (tabAt2 == null || (customView2 = tabAt2.getCustomView()) == null) ? null : customView2.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = -1;
        }
        if (layoutParams != null) {
            layoutParams.width = -2;
        }
        if (viewGroup == null) {
            return;
        }
        viewGroup.setLayoutParams(layoutParams);
    }
}
