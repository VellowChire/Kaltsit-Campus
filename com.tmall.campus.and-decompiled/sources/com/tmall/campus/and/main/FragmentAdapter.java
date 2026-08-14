package com.tmall.campus.and.main;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FragmentAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/and/main/FragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifeCycle", "Landroidx/lifecycle/Lifecycle;", "tabList", "", "Lcom/tmall/campus/and/main/MainTab;", "isLazy", "", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;[Lcom/tmall/campus/and/main/MainTab;Z)V", "[Lcom/tmall/campus/and/main/MainTab;", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "getItemCount", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FragmentAdapter extends FragmentStateAdapter {
    public final boolean isLazy;

    @NotNull
    public final MainTab[] tabList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentAdapter(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifeCycle, @NotNull MainTab[] tabList, boolean z) {
        super(fragmentManager, lifeCycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        this.tabList = tabList;
        this.isLazy = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.tabList.length;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NotNull
    public Fragment createFragment(int position) throws IllegalAccessException, InstantiationException {
        Fragment fragmentNewInstance;
        MainTab mainTab = this.tabList[position];
        if (mainTab.getFragmentClass() != null) {
            if (this.isLazy) {
                fragmentNewInstance = LazyFragment.INSTANCE.newInstance(mainTab.getFragmentClass());
            } else {
                fragmentNewInstance = mainTab.getFragmentClass().newInstance();
            }
            Intrinsics.checkNotNull(fragmentNewInstance);
            return fragmentNewInstance;
        }
        return new Fragment();
    }
}
