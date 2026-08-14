package com.tmall.campus.community.community.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tmall.campus.community.PostTabType;
import com.tmall.campus.community.community.p1487ui.AlumnusPostFragment;
import com.tmall.campus.community.community.p1487ui.FollowPostFragment;
import com.tmall.campus.community.community.p1487ui.LBSPostFragment;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LBSPostFragmentAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\tH\u0016J\u0014\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/community/community/adapter/LBSPostFragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifeCycle", "Landroidx/lifecycle/Lifecycle;", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;)V", "fragmentIndexMap", "", "", "Landroidx/fragment/app/Fragment;", "tabList", "", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$LocationInfo;", "createFragment", "position", "getItemCount", "setTabList", "", "tabs", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LBSPostFragmentAdapter extends FragmentStateAdapter {

    @NotNull
    public final Map<Integer, Fragment> fragmentIndexMap;

    @NotNull
    public final List<FindPartnerResourceCode.LocationInfo> tabList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LBSPostFragmentAdapter(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifeCycle) {
        super(fragmentManager, lifeCycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        this.tabList = new ArrayList();
        this.fragmentIndexMap = new LinkedHashMap();
    }

    public final void setTabList(@NotNull List<FindPartnerResourceCode.LocationInfo> tabs) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        this.tabList.clear();
        this.tabList.addAll(tabs);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.tabList.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NotNull
    public Fragment createFragment(int position) {
        LBSPostFragment lBSPostFragmentNewInstance;
        FindPartnerResourceCode.LocationInfo locationInfo = this.tabList.get(position);
        Integer tabType = locationInfo.getTabType();
        int type = PostTabType.SAME_CAMPUS.getType();
        if (tabType != null && tabType.intValue() == type) {
            lBSPostFragmentNewInstance = AlumnusPostFragment.INSTANCE.newInstance(locationInfo);
        } else {
            lBSPostFragmentNewInstance = (tabType != null && tabType.intValue() == PostTabType.FOLLOW_TAB.getType()) ? FollowPostFragment.INSTANCE.newInstance(locationInfo) : LBSPostFragment.INSTANCE.newInstance(locationInfo);
        }
        if (!this.fragmentIndexMap.keySet().contains(Integer.valueOf(position))) {
            this.fragmentIndexMap.put(Integer.valueOf(position), lBSPostFragmentNewInstance);
        }
        return lBSPostFragmentNewInstance;
    }
}
