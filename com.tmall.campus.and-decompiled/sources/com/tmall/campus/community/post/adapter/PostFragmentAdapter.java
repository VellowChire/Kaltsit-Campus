package com.tmall.campus.community.post.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tmall.campus.community.post.PublishTitleTab;
import com.tmall.campus.community.post.config.PublishConfig;
import com.tmall.campus.community.post.p1489ui.FindInspirationFragment;
import com.tmall.campus.community.post.p1489ui.PostUpdatesFragment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostFragmentAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/PostFragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "lifeCycle", "Landroidx/lifecycle/Lifecycle;", "tabList", "", "Lcom/tmall/campus/community/post/PublishTitleTab;", "publishConfig", "Lcom/tmall/campus/community/post/config/PublishConfig;", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;[Lcom/tmall/campus/community/post/PublishTitleTab;Lcom/tmall/campus/community/post/config/PublishConfig;)V", "[Lcom/tmall/campus/community/post/PublishTitleTab;", "createFragment", "Landroidx/fragment/app/Fragment;", "position", "", "getItemCount", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PostFragmentAdapter extends FragmentStateAdapter {

    @Nullable
    public final PublishConfig publishConfig;

    @NotNull
    public final PublishTitleTab[] tabList;

    /* JADX INFO: compiled from: PostFragmentAdapter.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PublishTitleTab.values().length];
            try {
                iArr[PublishTitleTab.POST_UPDATES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PublishTitleTab.FIND_SENSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostFragmentAdapter(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifeCycle, @NotNull PublishTitleTab[] tabList, @Nullable PublishConfig publishConfig) {
        super(fragmentManager, lifeCycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        this.tabList = tabList;
        this.publishConfig = publishConfig;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.tabList.length;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NotNull
    public Fragment createFragment(int position) {
        int i = WhenMappings.$EnumSwitchMapping$0[this.tabList[position].ordinal()];
        if (i == 1) {
            return PostUpdatesFragment.INSTANCE.newInstance(this.publishConfig);
        }
        if (i == 2) {
            return FindInspirationFragment.INSTANCE.newInstance(this.publishConfig);
        }
        throw new NoWhenBranchMatchedException();
    }
}
