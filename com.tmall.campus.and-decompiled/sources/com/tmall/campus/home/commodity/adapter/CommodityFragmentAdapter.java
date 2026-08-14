package com.tmall.campus.home.commodity.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tmall.campus.home.commodity.p1491ui.CommodityFragment;
import com.tmall.campus.home.main.bean.FeedsChannelResourceCode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommodityFragmentAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\tH\u0016J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\tJ\b\u0010\u0011\u001a\u00020\tH\u0016J\u0016\u0010\u0012\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0015R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/adapter/CommodityFragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifeCycle", "Landroidx/lifecycle/Lifecycle;", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;)V", "fragmentIndexMap", "", "", "Landroidx/fragment/app/Fragment;", "tabList", "", "Lcom/tmall/campus/home/main/bean/FeedsChannelResourceCode$FeedsChannel;", "createFragment", "position", "getFragmentByIndex", "getItemCount", "setTabList", "", "tabs", "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommodityFragmentAdapter extends FragmentStateAdapter {

    @NotNull
    public final Map<Integer, Fragment> fragmentIndexMap;

    @NotNull
    public final List<FeedsChannelResourceCode.FeedsChannel> tabList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommodityFragmentAdapter(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifeCycle) {
        super(fragmentManager, lifeCycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        this.tabList = new ArrayList();
        this.fragmentIndexMap = new LinkedHashMap();
    }

    public final void setTabList(@Nullable List<FeedsChannelResourceCode.FeedsChannel> tabs) {
        this.tabList.clear();
        this.fragmentIndexMap.clear();
        if (tabs != null && (!tabs.isEmpty())) {
            this.tabList.addAll(tabs);
        }
        notifyDataSetChanged();
    }

    @Nullable
    public final Fragment getFragmentByIndex(int position) {
        try {
            return this.fragmentIndexMap.get(Integer.valueOf(position));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.tabList.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NotNull
    public Fragment createFragment(int position) {
        CommodityFragment commodityFragmentNewInstance = CommodityFragment.INSTANCE.newInstance(this.tabList.get(position).getChannelType());
        if (!this.fragmentIndexMap.keySet().contains(Integer.valueOf(position))) {
            this.fragmentIndexMap.put(Integer.valueOf(position), commodityFragmentNewInstance);
        }
        return commodityFragmentNewInstance;
    }
}
