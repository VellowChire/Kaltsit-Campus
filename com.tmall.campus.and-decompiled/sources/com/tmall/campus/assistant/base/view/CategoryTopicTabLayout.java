package com.tmall.campus.assistant.base.view;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.android.material.tabs.TabLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.settings.AITopicResponse;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CategoryTopicTabLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0014\u0010\u0019\u001a\u00020\u000f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bJ\u0010\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u000e\u0010 \u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\bJ\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\bH\u0002R7\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/CategoryTopicTabLayout;", "Lcom/google/android/material/tabs/TabLayout;", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onTabSelectedListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "tabIndex", "", "getOnTabSelectedListener", "()Lkotlin/jvm/functions/Function1;", "setOnTabSelectedListener", "(Lkotlin/jvm/functions/Function1;)V", "applyTabStyle", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "isSelected", "", "bindGroups", AtomString.ATOM_groups, "", "Lcom/tmall/campus/assistant/settings/AITopicResponse$TopicGroup;", "onTabReselected", "onTabSelected", "onTabUnselected", "selectTab", "updateAllTabStyles", "selectedIndex", "Companion", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCategoryTopicTabLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CategoryTopicTabLayout.kt\ncom/tmall/campus/assistant/base/view/CategoryTopicTabLayout\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,121:1\n1855#2,2:122\n66#3,4:124\n38#3:128\n54#3:129\n73#3:130\n*S KotlinDebug\n*F\n+ 1 CategoryTopicTabLayout.kt\ncom/tmall/campus/assistant/base/view/CategoryTopicTabLayout\n*L\n54#1:122,2\n104#1:124,4\n104#1:128\n104#1:129\n104#1:130\n*E\n"})
public final class CategoryTopicTabLayout extends TabLayout implements TabLayout.OnTabSelectedListener {

    @NotNull
    public static final int[] SELECTED_COLORS;
    public static final int UNSELECTED_COLOR;

    @Nullable
    public Function1<? super Integer, Unit> onTabSelectedListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryTopicTabLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryTopicTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabReselected(@NotNull TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    public /* synthetic */ CategoryTopicTabLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CategoryTopicTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
    }

    static {
        Resource resource = Resource.INSTANCE;
        SELECTED_COLORS = new int[]{resource.getColor(R$color.color_F3BBFF), resource.getColor(R$color.color_B387FF)};
        UNSELECTED_COLOR = resource.getColor(R$color.color_A892CB);
    }

    @Nullable
    public final Function1<Integer, Unit> getOnTabSelectedListener() {
        return this.onTabSelectedListener;
    }

    public final void setOnTabSelectedListener(@Nullable Function1<? super Integer, Unit> function1) {
        this.onTabSelectedListener = function1;
    }

    public final void bindGroups(@NotNull List<AITopicResponse.TopicGroup> groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        removeAllTabs();
        for (AITopicResponse.TopicGroup topicGroup : groups) {
            TabLayout.Tab tabNewTab = newTab();
            Intrinsics.checkNotNullExpressionValue(tabNewTab, "newTab(...)");
            View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.item_category_topic_tab, (ViewGroup) this, false);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) viewInflate;
            textView.setText(topicGroup.getGroupName());
            tabNewTab.setCustomView(textView);
            addTab(tabNewTab);
        }
    }

    public final void selectTab(int tabIndex) {
        TabLayout.Tab tabAt;
        updateAllTabStyles(tabIndex);
        if (getSelectedTabPosition() == tabIndex || (tabAt = getTabAt(tabIndex)) == null) {
            return;
        }
        tabAt.select();
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabSelected(@NotNull TabLayout.Tab tab) {
        String strValueOf;
        CharSequence text;
        Intrinsics.checkNotNullParameter(tab, "tab");
        applyTabStyle(tab, true);
        Function1<? super Integer, Unit> function1 = this.onTabSelectedListener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(tab.getPosition()));
        }
        View customView = tab.getCustomView();
        TextView textView = customView instanceof TextView ? (TextView) customView : null;
        if (textView == null || (text = textView.getText()) == null || (strValueOf = text.toString()) == null) {
            strValueOf = String.valueOf(tab.getPosition());
        }
        Logger.INSTANCE.viewClick("page_ai_chat", BlockEnum.AI_CATEGORY_QUESTION_TAB.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, strValueOf));
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public void onTabUnselected(@NotNull TabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        applyTabStyle(tab, false);
    }

    public final void updateAllTabStyles(int selectedIndex) {
        int tabCount = getTabCount();
        int i = 0;
        while (i < tabCount) {
            TabLayout.Tab tabAt = getTabAt(i);
            if (tabAt != null) {
                applyTabStyle(tabAt, i == selectedIndex);
            }
            i++;
        }
    }

    public final void applyTabStyle(TabLayout.Tab tab, boolean isSelected) {
        View customView = tab.getCustomView();
        final TextView textView = customView instanceof TextView ? (TextView) customView : null;
        if (textView == null) {
            return;
        }
        textView.setTypeface(isSelected ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        textView.setTextSize(isSelected ? 14.0f : 12.0f);
        if (isSelected) {
            if (!ViewCompat.isLaidOut(textView) || textView.isLayoutRequested()) {
                textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.tmall.campus.assistant.base.view.CategoryTopicTabLayout$applyTabStyle$$inlined$doOnLayout$1
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(@NotNull View view, int left, int top2, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        view.removeOnLayoutChangeListener(this);
                        textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView.getWidth(), 0.0f, CategoryTopicTabLayout.SELECTED_COLORS, (float[]) null, Shader.TileMode.CLAMP));
                        textView.invalidate();
                    }
                });
                return;
            } else {
                textView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView.getWidth(), 0.0f, SELECTED_COLORS, (float[]) null, Shader.TileMode.CLAMP));
                textView.invalidate();
                return;
            }
        }
        textView.getPaint().setShader(null);
        textView.setTextColor(UNSELECTED_COLOR);
        textView.invalidate();
    }
}
