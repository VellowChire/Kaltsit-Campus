package com.taobao.android.stdpop.api.viewpager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.taobao.android.megadesign.viewpager.CustomTabLayout;
import com.taobao.android.megadesign.viewpager.CustomViewPagerAdapter;
import com.taobao.android.tbabilitykit.C20185R;
import com.taobao.tao.util.StringUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PanelViewPagerFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class PanelViewPagerFragment extends Fragment {
    private FrameLayout mCloseButton;
    private List<PanelPageUrlInfo> mDataSource;
    private int mInitialIndex;
    private View.OnClickListener mOnCloseClickListener;
    private CustomTabLayout.OnTabClickListener mOnTabSelectedListener;
    private CustomTabLayout mTabLayout;
    private ViewPager mViewPager;
    private CustomViewPagerAdapter mViewPagerAdapter;

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(C20185R.layout.std_panel_viewpager_layout, viewGroup, false);
        this.mViewPager = (ViewPager) viewInflate.findViewById(C20185R.id.std_panel_viewpager);
        this.mTabLayout = (CustomTabLayout) viewInflate.findViewById(C20185R.id.std_panel_tab_layout);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(C20185R.id.std_close_button_container);
        this.mCloseButton = frameLayout;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(this.mOnCloseClickListener);
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        this.mViewPagerAdapter = new CustomViewPagerAdapter(childFragmentManager);
        setupViewPager();
        return viewInflate;
    }

    private final void setupViewPager() {
        CustomTabLayout customTabLayout;
        List<PanelPageUrlInfo> list = this.mDataSource;
        if (list != null) {
            for (PanelPageUrlInfo panelPageUrlInfo : list) {
                if (panelPageUrlInfo.getFragment() != null || !StringUtil.isEmpty(panelPageUrlInfo.getUrl())) {
                    if (panelPageUrlInfo.getFragment() == null) {
                        CustomViewPagerAdapter customViewPagerAdapter = this.mViewPagerAdapter;
                        if (customViewPagerAdapter != null) {
                            customViewPagerAdapter.addFragment(PanelBuildFragment.Companion.newInstance(panelPageUrlInfo), panelPageUrlInfo.getTitle());
                        }
                    } else {
                        CustomViewPagerAdapter customViewPagerAdapter2 = this.mViewPagerAdapter;
                        if (customViewPagerAdapter2 != null) {
                            customViewPagerAdapter2.addFragment(panelPageUrlInfo.getFragment(), panelPageUrlInfo.getTitle());
                        }
                    }
                    CustomTabLayout customTabLayout2 = this.mTabLayout;
                    if (customTabLayout2 != null) {
                        customTabLayout2.addTab(panelPageUrlInfo.getTitle());
                    }
                }
            }
        }
        ViewPager viewPager = this.mViewPager;
        if (viewPager != null) {
            viewPager.setAdapter(this.mViewPagerAdapter);
        }
        CustomTabLayout.OnTabClickListener onTabClickListener = this.mOnTabSelectedListener;
        if (onTabClickListener != null && (customTabLayout = this.mTabLayout) != null) {
            customTabLayout.setOnTabClickListener(onTabClickListener);
        }
        CustomTabLayout customTabLayout3 = this.mTabLayout;
        if (customTabLayout3 != null) {
            customTabLayout3.setInitTabIndex(this.mInitialIndex);
        }
        CustomTabLayout customTabLayout4 = this.mTabLayout;
        if (customTabLayout4 != null) {
            customTabLayout4.setupWithViewPager(this.mViewPager);
        }
    }

    public final void setOnTabSelectedListener(@NotNull CustomTabLayout.OnTabClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mOnTabSelectedListener = listener;
    }

    public final void setDataSource(@Nullable List<PanelPageUrlInfo> list) {
        this.mDataSource = list;
    }

    public final void setInitialTabIndex(int i) {
        this.mInitialIndex = i;
    }

    public final void setOnCloseClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mOnCloseClickListener = listener;
    }
}
