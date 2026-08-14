package com.tmall.campus.profile.p1496ui;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import com.tmall.campus.profile.bean.ProfileRecyclerItem;
import com.tmall.campus.profile.p1496ui.benefit.BenefitCard;
import com.tmall.campus.profile.p1496ui.paidvip.PaidVipView;
import com.tmall.campus.profile.p1496ui.widget.ProfileMyServiceScrollView;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0015\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006:;<=>?B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016J\u0018\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020 H\u0016J\u0018\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020 H\u0016J\u000e\u0010)\u001a\u00020\r2\u0006\u0010\"\u001a\u00020 J\u0014\u0010*\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0+J\u0010\u0010,\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0014\u0010-\u001a\u00020\r2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u001a\u0010/\u001a\u00020\r2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000fJ\u001a\u00100\u001a\u00020\r2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000fJ\u001a\u00101\u001a\u00020\r2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000fJ\u001a\u00102\u001a\u00020\r2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000fJ\u001a\u00103\u001a\u00020\r2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000fJ\u0014\u00104\u001a\u00020\r2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00160\fJ\u001a\u00105\u001a\u00020\r2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000fJ\u001a\u00106\u001a\u00020\r2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000fJ\u001a\u00107\u001a\u00020\r2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000fJ\u0010\u00108\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0014\u00109\u001a\u00020\r2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;)V", "data", "", "Lcom/tmall/campus/profile/bean/ProfileRecyclerItem;", "onEditUserInfoClickListener", "Lkotlin/Function0;", "", "onMemberItemClickListener", "Lkotlin/Function1;", "", "onModuleClickListener", "onOrderClickListener", "onProfileBannerItemClick", "onSaveMoneyClickListener", "onStudentAuthClickListener", "", "onToProfilePostClickListener", "onToolsClickListener", "onViewAllOrderClickListener", "onViewMoreClickListener", "socialInfo", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$SocialInfo;", Constants.KEY_USER_ID, "Lcom/tmall/campus/user/biz/UserInfo;", "getItemCount", "", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "removeItemAt", "setData", "", "setHeaderData", "setOnEditUserInfoClickListener", "listener", "setOnMemberItemClickListener", "setOnModuleClickListener", "setOnOrderClickListener", "setOnProfileBannerItemClick", "setOnSaveMoneyClickListener", "setOnStudentAuthClickListener", "setOnToolsClickListener", "setOnViewAllOrderClickListener", "setOnViewMoreClickListener", "setSocialInfo", "setToProfilePostClickListener", "ProfileBannerHeader", "ProfileMemberHeader", "ProfileModuleHeader", "ProfileOrderHeader", "ProfileToolHeader", "ProfileTopHeader", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ProfileAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    @NotNull
    public final Context context;

    @NotNull
    public List<ProfileRecyclerItem> data;

    @NotNull
    public final LifecycleOwner lifecycleOwner;

    @Nullable
    public Function0<Unit> onEditUserInfoClickListener;

    @Nullable
    public Function1<? super String, Unit> onMemberItemClickListener;

    @Nullable
    public Function1<? super String, Unit> onModuleClickListener;

    @Nullable
    public Function1<? super String, Unit> onOrderClickListener;

    @Nullable
    public Function1<? super String, Unit> onProfileBannerItemClick;

    @Nullable
    public Function1<? super String, Unit> onSaveMoneyClickListener;

    @Nullable
    public Function0<Boolean> onStudentAuthClickListener;

    @Nullable
    public Function0<Unit> onToProfilePostClickListener;

    @Nullable
    public Function1<? super String, Unit> onToolsClickListener;

    @Nullable
    public Function1<? super String, Unit> onViewAllOrderClickListener;

    @Nullable
    public Function1<? super String, Unit> onViewMoreClickListener;

    @Nullable
    public ProfileFrameworkV2Info.SocialInfo socialInfo;

    @Nullable
    public UserInfo userInfo;

    public ProfileAdapter(@NotNull Context context, @NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.context = context;
        this.lifecycleOwner = lifecycleOwner;
        this.data = new ArrayList();
    }

    public final void setHeaderData(@Nullable UserInfo userInfo) {
        this.userInfo = userInfo;
        notifyItemRangeChanged(0, 1);
    }

    public final void setSocialInfo(@Nullable ProfileFrameworkV2Info.SocialInfo socialInfo) {
        this.socialInfo = socialInfo;
    }

    public final void setData(@NotNull List<ProfileRecyclerItem> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.clear();
        this.data.addAll(data);
        notifyDataSetChanged();
    }

    public final void setOnEditUserInfoClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onEditUserInfoClickListener = listener;
    }

    public final void setOnStudentAuthClickListener(@NotNull Function0<Boolean> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onStudentAuthClickListener = listener;
    }

    public final void setOnProfileBannerItemClick(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onProfileBannerItemClick = listener;
    }

    public final void setOnModuleClickListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onModuleClickListener = listener;
    }

    public final void setOnToolsClickListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onToolsClickListener = listener;
    }

    public final void setOnSaveMoneyClickListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onSaveMoneyClickListener = listener;
    }

    public final void setOnViewMoreClickListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onViewMoreClickListener = listener;
    }

    public final void setOnMemberItemClickListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onMemberItemClickListener = listener;
    }

    public final void setOnOrderClickListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onOrderClickListener = listener;
    }

    public final void setOnViewAllOrderClickListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onViewAllOrderClickListener = listener;
    }

    public final void setToProfilePostClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onToProfilePostClickListener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (viewType) {
            case 0:
                View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.header_profile_top, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                return new ProfileTopHeader(this, viewInflate);
            case 1:
                View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.header_profile_tools, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
                return new ProfileToolHeader(this, viewInflate2);
            case 2:
                View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R$layout.header_profile_module, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
                return new ProfileModuleHeader(this, viewInflate3);
            case 3:
                View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R$layout.header_profile_ad, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate4, "inflate(...)");
                return new ProfileBannerHeader(this, viewInflate4);
            case 4:
            case 6:
                View viewInflate5 = LayoutInflater.from(parent.getContext()).inflate(R$layout.header_profile_member, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate5, "inflate(...)");
                return new ProfileMemberHeader(this, viewInflate5);
            case 5:
                View viewInflate6 = LayoutInflater.from(parent.getContext()).inflate(R$layout.header_profile_order, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate6, "inflate(...)");
                return new ProfileOrderHeader(this, viewInflate6);
            default:
                View viewInflate7 = LayoutInflater.from(parent.getContext()).inflate(R$layout.header_profile_tools, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate7, "inflate(...)");
                return new ProfileToolHeader(this, viewInflate7);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ProfileTopHeader) {
            ((ProfileTopHeader) holder).bindProfileTop(this.userInfo);
            return;
        }
        if (holder instanceof ProfileToolHeader) {
            ((ProfileToolHeader) holder).bindProfileTools(this.data.get(position - 1));
            return;
        }
        if (holder instanceof ProfileModuleHeader) {
            ((ProfileModuleHeader) holder).bindProfileModule(this.data.get(position - 1));
            return;
        }
        if (holder instanceof ProfileBannerHeader) {
            int i = position - 1;
            ((ProfileBannerHeader) holder).bindProfileBanner(this.data.get(i), i);
        } else if (holder instanceof ProfileOrderHeader) {
            ((ProfileOrderHeader) holder).bindProfileOrder(this.data.get(position - 1));
        } else if (holder instanceof ProfileMemberHeader) {
            ((ProfileMemberHeader) holder).bindData(this.data.get(position - 1));
        }
    }

    /* JADX INFO: compiled from: ProfileAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileAdapter$ProfileTopHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/profile/ui/ProfileAdapter;Landroid/view/View;)V", "profileTop", "Lcom/tmall/campus/profile/ui/ProfileTopView;", "kotlin.jvm.PlatformType", "bindProfileTop", "", Constants.KEY_USER_ID, "Lcom/tmall/campus/user/biz/UserInfo;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ProfileTopHeader extends RecyclerView.ViewHolder {
        public final ProfileTopView profileTop;
        public final /* synthetic */ ProfileAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProfileTopHeader(@NotNull ProfileAdapter profileAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = profileAdapter;
            this.profileTop = (ProfileTopView) itemView.findViewById(R$id.view_top);
        }

        public final void bindProfileTop(@Nullable UserInfo userInfo) {
            this.profileTop.setUserInfo(userInfo);
            this.profileTop.setSocialInfo(this.this$0.socialInfo);
            this.profileTop.setOnEditUserInfoClickListener(this.this$0.onEditUserInfoClickListener);
            this.profileTop.setOnStudentAuthClickListener(this.this$0.onStudentAuthClickListener);
            this.profileTop.setOnToProfilePostClickListener(this.this$0.onToProfilePostClickListener);
        }
    }

    /* JADX INFO: compiled from: ProfileAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileAdapter$ProfileToolHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/profile/ui/ProfileAdapter;Landroid/view/View;)V", "profileTool", "Lcom/tmall/campus/profile/ui/widget/ProfileMyServiceScrollView;", "kotlin.jvm.PlatformType", "bindProfileTools", "", "item", "Lcom/tmall/campus/profile/bean/ProfileRecyclerItem;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ProfileToolHeader extends RecyclerView.ViewHolder {
        public final ProfileMyServiceScrollView profileTool;
        public final /* synthetic */ ProfileAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProfileToolHeader(@NotNull ProfileAdapter profileAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = profileAdapter;
            this.profileTool = (ProfileMyServiceScrollView) itemView.findViewById(R$id.view_profile_module);
        }

        public final void bindProfileTools(@NotNull ProfileRecyclerItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getData() instanceof List) {
                try {
                    Object data = item.getData();
                    List<ProfileFrameworkV2Info.ToolInfoV2> list = data instanceof List ? (List) data : null;
                    if (list != null) {
                        this.profileTool.setOnModuleClickListener(this.this$0.onModuleClickListener);
                        int size = list.size();
                        if (size == 1) {
                            this.profileTool.setSingleLineCount(1.0f);
                        } else if (size == 2) {
                            this.profileTool.setSingleLineCount(2.0f);
                        } else if (size == 3) {
                            this.profileTool.setSingleLineCount(3.0f);
                        } else if (size == 4) {
                            this.profileTool.setSingleLineCount(4.0f);
                        }
                        this.profileTool.setData(list);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: ProfileAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileAdapter$ProfileModuleHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/profile/ui/ProfileAdapter;Landroid/view/View;)V", "profileModule", "Lcom/tmall/campus/profile/ui/widget/ProfileMyServiceScrollView;", "kotlin.jvm.PlatformType", "bindProfileModule", "", "item", "Lcom/tmall/campus/profile/bean/ProfileRecyclerItem;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ProfileModuleHeader extends RecyclerView.ViewHolder {
        public final ProfileMyServiceScrollView profileModule;
        public final /* synthetic */ ProfileAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProfileModuleHeader(@NotNull ProfileAdapter profileAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = profileAdapter;
            this.profileModule = (ProfileMyServiceScrollView) itemView.findViewById(R$id.view_profile_module);
        }

        public final void bindProfileModule(@NotNull ProfileRecyclerItem item) {
            List<ProfileFrameworkV2Info.ToolInfoV2> functions;
            Intrinsics.checkNotNullParameter(item, "item");
            try {
                Object data = item.getData();
                ProfileFrameworkV2Info.ModuleInfoV2 moduleInfoV2 = data instanceof ProfileFrameworkV2Info.ModuleInfoV2 ? (ProfileFrameworkV2Info.ModuleInfoV2) data : null;
                if (moduleInfoV2 == null || (functions = moduleInfoV2.getFunctions()) == null) {
                    return;
                }
                this.profileModule.setOnModuleClickListener(this.this$0.onModuleClickListener);
                this.profileModule.setSingleLineCount(4.75f);
                this.profileModule.setData(functions);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: ProfileAdapter.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileAdapter$ProfileBannerHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/profile/ui/ProfileAdapter;Landroid/view/View;)V", "debounceDelay", "", "flAdContainer", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "lastAdTime", "bindProfileBanner", "", "item", "Lcom/tmall/campus/profile/bean/ProfileRecyclerItem;", "position", "", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ProfileBannerHeader extends RecyclerView.ViewHolder {
        public final long debounceDelay;
        public final FrameLayout flAdContainer;
        public long lastAdTime;
        public final /* synthetic */ ProfileAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProfileBannerHeader(@NotNull ProfileAdapter profileAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = profileAdapter;
            this.flAdContainer = (FrameLayout) itemView.findViewById(R$id.fl_ad_container);
            this.debounceDelay = C3774b.f5560a;
        }

        public final void bindProfileBanner(@NotNull ProfileRecyclerItem item, final int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            try {
                if (item.getData() instanceof String) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    if (jUptimeMillis - this.lastAdTime < this.debounceDelay) {
                        return;
                    }
                    try {
                        Object data = item.getData();
                        if ((data instanceof String ? (String) data : null) != null) {
                            final ProfileAdapter profileAdapter = this.this$0;
                            Context context = profileAdapter.context;
                            FrameLayout flAdContainer = this.flAdContainer;
                            Intrinsics.checkNotNullExpressionValue(flAdContainer, "flAdContainer");
                            CampusAd.showMixAd(context, flAdContainer, AdNode.MINEBANNER.getNode(), AdConfigNode.MINEBANNER.getProgramNode(), new Function1<Boolean, Unit>() { // from class: com.tmall.campus.profile.ui.ProfileAdapter$ProfileBannerHeader$bindProfileBanner$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                    invoke(bool.booleanValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(boolean z) {
                                    if (z) {
                                        ProgramConfigUtils.handleCloseStatus$default(AdConfigNode.MINEBANNER.getProgramNode(), null, 2, null);
                                    }
                                    profileAdapter.removeItemAt(position);
                                }
                            });
                            this.lastAdTime = jUptimeMillis;
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void removeItemAt(int position) {
        if (position >= 0) {
            try {
                if (position < this.data.size()) {
                    this.data.remove(position);
                    notifyDataSetChanged();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: ProfileAdapter.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileAdapter$ProfileMemberHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/profile/ui/ProfileAdapter;Landroid/view/View;)V", "benefitCard", "Lcom/tmall/campus/profile/ui/benefit/BenefitCard;", "kotlin.jvm.PlatformType", "paidVipView", "Lcom/tmall/campus/profile/ui/paidvip/PaidVipView;", "bindData", "", "item", "Lcom/tmall/campus/profile/bean/ProfileRecyclerItem;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ProfileMemberHeader extends RecyclerView.ViewHolder {
        public final BenefitCard benefitCard;
        public final PaidVipView paidVipView;
        public final /* synthetic */ ProfileAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProfileMemberHeader(@NotNull ProfileAdapter profileAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = profileAdapter;
            this.benefitCard = (BenefitCard) itemView.findViewById(R$id.benefit_card);
            this.paidVipView = (PaidVipView) itemView.findViewById(R$id.paid_vip_view);
        }

        public final void bindData(@NotNull ProfileRecyclerItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            try {
                Object data = item.getData();
                if (data instanceof ProfileFrameworkV2Info.MemberBenefitNew) {
                    BenefitCard benefitCard = this.benefitCard;
                    Intrinsics.checkNotNullExpressionValue(benefitCard, "benefitCard");
                    ViewExtensionsKt.gone(benefitCard);
                    PaidVipView paidVipView = this.paidVipView;
                    Intrinsics.checkNotNullExpressionValue(paidVipView, "paidVipView");
                    ViewExtensionsKt.visible(paidVipView);
                    this.paidVipView.bindData((ProfileFrameworkV2Info.MemberBenefitNew) item.getData());
                } else if (data instanceof ProfileFrameworkV2Info.MemberBenefitV2) {
                    PaidVipView paidVipView2 = this.paidVipView;
                    Intrinsics.checkNotNullExpressionValue(paidVipView2, "paidVipView");
                    ViewExtensionsKt.gone(paidVipView2);
                    BenefitCard benefitCard2 = this.benefitCard;
                    Intrinsics.checkNotNullExpressionValue(benefitCard2, "benefitCard");
                    ViewExtensionsKt.visible(benefitCard2);
                    this.benefitCard.setOnAuthClickListener(this.this$0.onStudentAuthClickListener);
                    this.benefitCard.bindData(UserCenter.INSTANCE.getStudentCampus(), ((ProfileFrameworkV2Info.MemberBenefitV2) item.getData()).getSaveMoney(), (ProfileFrameworkV2Info.MemberBenefitV2) item.getData());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: ProfileAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileAdapter$ProfileOrderHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/profile/ui/ProfileAdapter;Landroid/view/View;)V", "profileOrderView", "Lcom/tmall/campus/profile/ui/ProfileOrderView;", "kotlin.jvm.PlatformType", "bindProfileOrder", "", "item", "Lcom/tmall/campus/profile/bean/ProfileRecyclerItem;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ProfileOrderHeader extends RecyclerView.ViewHolder {
        public final ProfileOrderView profileOrderView;
        public final /* synthetic */ ProfileAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProfileOrderHeader(@NotNull ProfileAdapter profileAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = profileAdapter;
            this.profileOrderView = (ProfileOrderView) itemView.findViewById(R$id.view_profile_order);
        }

        public final void bindProfileOrder(@NotNull ProfileRecyclerItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            try {
                Object data = item.getData();
                ProfileFrameworkV2Info.OrderInfo orderInfo = data instanceof ProfileFrameworkV2Info.OrderInfo ? (ProfileFrameworkV2Info.OrderInfo) data : null;
                if (orderInfo != null) {
                    ProfileAdapter profileAdapter = this.this$0;
                    this.profileOrderView.setOnOrderClickListener(profileAdapter.onOrderClickListener);
                    this.profileOrderView.setOnViewAllClickListener(profileAdapter.onViewAllOrderClickListener);
                    this.profileOrderView.setData(orderInfo);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position == 0) {
            return 0;
        }
        return this.data.get(position - 1).getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size() + 1;
    }
}
