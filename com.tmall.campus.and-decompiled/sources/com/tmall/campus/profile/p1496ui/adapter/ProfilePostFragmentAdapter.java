package com.tmall.campus.profile.p1496ui.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tmall.campus.profile.bean.ProfilePostInfo;
import com.tmall.campus.profile.enums.ProfileTabType;
import com.tmall.campus.profile.p1496ui.profilepost.ProfileNoteFragment;
import com.tmall.campus.profile.p1496ui.profilepost.ProfilePostFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfilePostFragmentAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0017\u001a\u00020\u00162\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0018J\u0010\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u001b\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/adapter/ProfilePostFragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifeCycle", "Landroidx/lifecycle/Lifecycle;", "havanaId", "", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;Ljava/lang/String;)V", "locationList", "", "Lcom/tmall/campus/profile/bean/ProfilePostInfo$ProfileLocationInfo;", "onDataUpdateListener", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnDataUpdateListener;", "onPostCountChangeListener", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostFragment$OnPostCountChangeListener;", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "getItemCount", "refreshFragmentAtPosition", "", "setData", "", "setOnDataUpdateListener", "listener", "setOnPostCountChangeListener", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ProfilePostFragmentAdapter extends FragmentStateAdapter {

    @NotNull
    public final FragmentManager fragmentManager;

    @Nullable
    public final String havanaId;

    @NotNull
    public final List<ProfilePostInfo.ProfileLocationInfo> locationList;

    @Nullable
    public ProfilePostFragment.OnDataUpdateListener onDataUpdateListener;

    @Nullable
    public ProfilePostFragment.OnPostCountChangeListener onPostCountChangeListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePostFragmentAdapter(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifeCycle, @Nullable String str) {
        super(fragmentManager, lifeCycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        this.havanaId = str;
        this.locationList = new ArrayList();
        this.fragmentManager = fragmentManager;
    }

    public final void setData(@Nullable List<ProfilePostInfo.ProfileLocationInfo> locationList) {
        List<ProfilePostInfo.ProfileLocationInfo> list = locationList;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.locationList.clear();
        this.locationList.addAll(list);
        notifyDataSetChanged();
    }

    public final void setOnPostCountChangeListener(@Nullable ProfilePostFragment.OnPostCountChangeListener listener) {
        this.onPostCountChangeListener = listener;
    }

    public final void setOnDataUpdateListener(@Nullable ProfilePostFragment.OnDataUpdateListener listener) {
        this.onDataUpdateListener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.locationList.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NotNull
    public Fragment createFragment(int position) {
        ProfilePostInfo.ProfileLocationInfo profileLocationInfo = this.locationList.get(position);
        if (Intrinsics.areEqual(profileLocationInfo.getTabType(), ProfileTabType.PROFILE_NOTE.getType())) {
            ProfileNoteFragment profileNoteFragmentNewInstance = ProfileNoteFragment.INSTANCE.newInstance(profileLocationInfo, this.havanaId);
            profileNoteFragmentNewInstance.setOnPostCountChangeListener(this.onPostCountChangeListener);
            profileNoteFragmentNewInstance.setOnDataUpdateListener(this.onDataUpdateListener);
            return profileNoteFragmentNewInstance;
        }
        ProfilePostFragment profilePostFragmentNewInstance = ProfilePostFragment.INSTANCE.newInstance(profileLocationInfo, this.havanaId);
        profilePostFragmentNewInstance.setOnPostCountChangeListener(this.onPostCountChangeListener);
        profilePostFragmentNewInstance.setOnDataUpdateListener(this.onDataUpdateListener);
        return profilePostFragmentNewInstance;
    }

    public final void refreshFragmentAtPosition(int position) {
        StringBuilder sb = new StringBuilder();
        sb.append('f');
        sb.append(position);
        Fragment fragmentFindFragmentByTag = this.fragmentManager.findFragmentByTag(sb.toString());
        if (fragmentFindFragmentByTag instanceof ProfileNoteFragment) {
            ((ProfileNoteFragment) fragmentFindFragmentByTag).resetAndRefresh();
        } else if (fragmentFindFragmentByTag instanceof ProfilePostFragment) {
            ((ProfilePostFragment) fragmentFindFragmentByTag).resetAndRefresh();
        }
    }
}
