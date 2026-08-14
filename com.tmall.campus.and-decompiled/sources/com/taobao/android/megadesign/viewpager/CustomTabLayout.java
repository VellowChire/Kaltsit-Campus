package com.taobao.android.megadesign.viewpager;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import com.taobao.android.megadesign.C20053R;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomTabLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u001eB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\bH\u0002J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\bJ\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u000bJ\u000e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\bJ\u0010\u0010\u001c\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m86443d2 = {"Lcom/taobao/android/megadesign/viewpager/CustomTabLayout;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mInitTabIndex", "", "mSelectedTabIndex", "mTabClickListener", "Lcom/taobao/android/megadesign/viewpager/CustomTabLayout$OnTabClickListener;", "mTabs", "", "Landroid/view/View;", "mViewPager", "Landroidx/viewpager/widget/ViewPager;", "addTab", "", "tabView", "title", "", "selectTab", "index", "setInitTabIndex", "setOnTabClickListener", "listener", "setTabIndex", "setupWithViewPager", "viewPager", "OnTabClickListener", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class CustomTabLayout extends LinearLayout {
    private int mInitTabIndex;
    private int mSelectedTabIndex;
    private OnTabClickListener mTabClickListener;
    private final List<View> mTabs;
    private ViewPager mViewPager;

    /* JADX INFO: compiled from: CustomTabLayout.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H&¨\u0006\u000b"}, m86443d2 = {"Lcom/taobao/android/megadesign/viewpager/CustomTabLayout$OnTabClickListener;", "", "onTabClick", "", "position", "", "tabView", "Landroid/view/View;", "onTabSelected", "curPosition", "lastPosition", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public interface OnTabClickListener {
        void onTabClick(int position, @NotNull View tabView);

        void onTabSelected(int curPosition, int lastPosition);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabLayout(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.mSelectedTabIndex = -1;
        this.mTabs = new ArrayList();
        setOrientation(0);
    }

    public final void addTab(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        final View tabView = LayoutInflater.from(getContext()).inflate(C20053R.layout.custom_tab_item, (ViewGroup) this, false);
        TextView tabText = (TextView) tabView.findViewById(C20053R.id.tab_item_text);
        Intrinsics.checkNotNullExpressionValue(tabText, "tabText");
        tabText.setText(title);
        tabView.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.megadesign.viewpager.CustomTabLayout.addTab.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomTabLayout customTabLayout = CustomTabLayout.this;
                customTabLayout.selectTab(customTabLayout.mTabs.indexOf(tabView));
                OnTabClickListener onTabClickListener = CustomTabLayout.this.mTabClickListener;
                if (onTabClickListener != null) {
                    int iIndexOf = CustomTabLayout.this.mTabs.indexOf(tabView);
                    View tabView2 = tabView;
                    Intrinsics.checkNotNullExpressionValue(tabView2, "tabView");
                    onTabClickListener.onTabClick(iIndexOf, tabView2);
                }
                ViewPager viewPager = CustomTabLayout.this.mViewPager;
                if (viewPager != null) {
                    viewPager.setCurrentItem(CustomTabLayout.this.mTabs.indexOf(tabView));
                }
            }
        });
        addView(tabView);
        List<View> list = this.mTabs;
        Intrinsics.checkNotNullExpressionValue(tabView, "tabView");
        list.add(tabView);
    }

    public final void addTab(@NotNull final View tabView) {
        Intrinsics.checkNotNullParameter(tabView, "tabView");
        tabView.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.megadesign.viewpager.CustomTabLayout.addTab.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomTabLayout customTabLayout = CustomTabLayout.this;
                customTabLayout.selectTab(customTabLayout.mTabs.indexOf(tabView));
                OnTabClickListener onTabClickListener = CustomTabLayout.this.mTabClickListener;
                if (onTabClickListener != null) {
                    onTabClickListener.onTabClick(CustomTabLayout.this.mTabs.indexOf(tabView), tabView);
                }
                ViewPager viewPager = CustomTabLayout.this.mViewPager;
                if (viewPager != null) {
                    viewPager.setCurrentItem(CustomTabLayout.this.mTabs.indexOf(tabView));
                }
            }
        });
        addView(tabView);
        this.mTabs.add(tabView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectTab(int index) {
        if (index == this.mSelectedTabIndex || this.mTabs.isEmpty()) {
            return;
        }
        OnTabClickListener onTabClickListener = this.mTabClickListener;
        if (onTabClickListener != null) {
            onTabClickListener.onTabSelected(index, this.mSelectedTabIndex);
        }
        int i = this.mSelectedTabIndex;
        if (i != -1) {
            ((TextView) this.mTabs.get(i).findViewById(C20053R.id.tab_item_text)).setTextColor(ContextCompat.getColor(getContext(), C20053R.color.tb_text_secondary2));
        }
        this.mSelectedTabIndex = index;
        ((TextView) this.mTabs.get(index).findViewById(C20053R.id.tab_item_text)).setTextColor(ContextCompat.getColor(getContext(), C20053R.color.tb_text_primary));
    }

    public final void setupWithViewPager(@Nullable ViewPager viewPager) {
        this.mViewPager = viewPager;
        if (viewPager != null) {
            viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.taobao.android.megadesign.viewpager.CustomTabLayout.setupWithViewPager.1
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int state) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int position) {
                    CustomTabLayout.this.selectTab(position);
                }
            });
        }
        if (this.mSelectedTabIndex == -1 && this.mInitTabIndex == 0) {
            setTabIndex(0);
        } else {
            setTabIndex(this.mInitTabIndex);
        }
    }

    public final void setOnTabClickListener(@NotNull OnTabClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mTabClickListener = listener;
    }

    public final void setTabIndex(int index) {
        int size = this.mTabs.size();
        if (index >= 0 && size > index) {
            selectTab(index);
            ViewPager viewPager = this.mViewPager;
            if (viewPager != null) {
                viewPager.setCurrentItem(index);
                return;
            }
            return;
        }
        selectTab(0);
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(0);
        }
    }

    public final void setInitTabIndex(int index) {
        this.mInitTabIndex = index;
    }
}
