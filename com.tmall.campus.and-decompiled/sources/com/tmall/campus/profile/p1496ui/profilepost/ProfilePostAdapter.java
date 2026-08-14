package com.tmall.campus.profile.p1496ui.profilepost;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.bean.DownloadInfo;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.community.FindPartnerSource;
import com.tmall.campus.profile.R$color;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.common.community.FindPartnerView;
import com.tmall.common.community.VideoViewHolder;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfilePostAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u0000 a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002abB\u0007¢\u0006\u0004\b_\u0010`J'\u0010\n\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0014¢\u0006\u0004\b\u0010\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fR2\u0010!\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R2\u0010'\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R2\u0010*\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R:\u0010.\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R6\u00104\u001a\u0016\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010/\u001a\u0004\b5\u00101\"\u0004\b6\u00103R*\u00108\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R8\u0010?\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u000f\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010/\u001a\u0004\b@\u00101\"\u0004\bA\u00103R0\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010\"\u001a\u0004\bC\u0010$\"\u0004\bD\u0010&R*\u0010E\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u00109\u001a\u0004\bF\u0010;\"\u0004\bG\u0010=RB\u0010I\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR0\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010\"\u001a\u0004\bP\u0010$\"\u0004\bQ\u0010&R6\u0010R\u001a\u0016\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010/\u001a\u0004\bS\u00101\"\u0004\bT\u00103R6\u0010U\u001a\u0016\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010/\u001a\u0004\bV\u00101\"\u0004\bW\u00103R0\u0010X\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010\"\u001a\u0004\bY\u0010$\"\u0004\bZ\u0010&R0\u0010[\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\"\u001a\u0004\b\\\u0010$\"\u0004\b]\u0010&R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010^¨\u0006c"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/ProfilePostAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/ui/bean/PostInfo;", "Lcom/tmall/campus/profile/ui/profilepost/ProfilePostAdapter$VH;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Lcom/tmall/campus/profile/ui/profilepost/ProfilePostAdapter$VH;", "holder", "position", "item", "", "onBindViewHolder", "(Lcom/tmall/campus/profile/ui/profilepost/ProfilePostAdapter$VH;ILcom/tmall/campus/ui/bean/PostInfo;)V", "", "", "payloads", "(Lcom/tmall/campus/profile/ui/profilepost/ProfilePostAdapter$VH;ILcom/tmall/campus/ui/bean/PostInfo;Ljava/util/List;)V", "Landroidx/fragment/app/FragmentManager;", "supportFragmentManager", "setFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "", "id", "getIndexById", "(Ljava/lang/String;)I", "getPostInfoById", "(Ljava/lang/String;)Lcom/tmall/campus/ui/bean/PostInfo;", "Lkotlin/Function1;", "onPublicPostListener", "Lkotlin/jvm/functions/Function1;", "getOnPublicPostListener", "()Lkotlin/jvm/functions/Function1;", "setOnPublicPostListener", "(Lkotlin/jvm/functions/Function1;)V", "onDeletePostListener", "getOnDeletePostListener", "setOnDeletePostListener", "onShareListener", "getOnShareListener", "setOnShareListener", "Lkotlin/Function2;", "onReportListener", "Lkotlin/jvm/functions/Function2;", "getOnReportListener", "()Lkotlin/jvm/functions/Function2;", "setOnReportListener", "(Lkotlin/jvm/functions/Function2;)V", "onSendFlowerListener", "getOnSendFlowerListener", "setOnSendFlowerListener", "Lkotlin/Function0;", "onLoginVerifyRefreshListener", "Lkotlin/jvm/functions/Function0;", "getOnLoginVerifyRefreshListener", "()Lkotlin/jvm/functions/Function0;", "setOnLoginVerifyRefreshListener", "(Lkotlin/jvm/functions/Function0;)V", "", "onLikePostListener", "getOnLikePostListener", "setOnLikePostListener", "onCommentOnListener", "getOnCommentOnListener", "setOnCommentOnListener", "onGuideUpgradeListener", "getOnGuideUpgradeListener", "setOnGuideUpgradeListener", "Lkotlin/Function3;", "onVoteOptionClickListener", "Lkotlin/jvm/functions/Function3;", "getOnVoteOptionClickListener", "()Lkotlin/jvm/functions/Function3;", "setOnVoteOptionClickListener", "(Lkotlin/jvm/functions/Function3;)V", "onLinkTagClickListener", "getOnLinkTagClickListener", "setOnLinkTagClickListener", "onAvatarClickListener", "getOnAvatarClickListener", "setOnAvatarClickListener", "onAttentionListener", "getOnAttentionListener", "setOnAttentionListener", "onSpecialLinkClickListener", "getOnSpecialLinkClickListener", "setOnSpecialLinkClickListener", "onChatListener", "getOnChatListener", "setOnChatListener", "Landroidx/fragment/app/FragmentManager;", "<init>", "()V", "Companion", "VH", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nProfilePostAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfilePostAdapter.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,139:1\n1#2:140\n350#3,7:141\n*S KotlinDebug\n*F\n+ 1 ProfilePostAdapter.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostAdapter\n*L\n131#1:141,7\n*E\n"})
public final class ProfilePostAdapter extends BaseQuickAdapter<PostInfo, C22753VH> {

    @Nullable
    public Function2<? super String, ? super String, Unit> onAttentionListener;

    @Nullable
    public Function2<? super Boolean, ? super String, Unit> onAvatarClickListener;

    @Nullable
    public Function1<? super PostInfo, Unit> onChatListener;

    @Nullable
    public Function1<? super PostInfo, Unit> onCommentOnListener;

    @Nullable
    public Function1<? super String, Unit> onDeletePostListener;

    @Nullable
    public Function0<Unit> onGuideUpgradeListener;

    @Nullable
    public Function2<? super String, ? super Boolean, Unit> onLikePostListener;

    @Nullable
    public Function1<? super String, Unit> onLinkTagClickListener;

    @Nullable
    public Function0<Unit> onLoginVerifyRefreshListener;

    @Nullable
    public Function1<? super String, Unit> onPublicPostListener;

    @Nullable
    public Function2<? super String, ? super String, Unit> onReportListener;

    @Nullable
    public Function2<? super String, ? super String, Unit> onSendFlowerListener;

    @Nullable
    public Function1<? super String, Unit> onShareListener;

    @Nullable
    public Function1<? super String, Unit> onSpecialLinkClickListener;

    @Nullable
    public Function3<? super String, ? super String, ? super String, Unit> onVoteOptionClickListener;

    @Nullable
    public FragmentManager supportFragmentManager;

    public ProfilePostAdapter() {
        super(null, 1, null);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, PostInfo postInfo, List list) {
        onBindViewHolder((C22753VH) viewHolder, i, postInfo, (List<? extends Object>) list);
    }

    public final void setOnPublicPostListener(@Nullable Function1<? super String, Unit> function1) {
        this.onPublicPostListener = function1;
    }

    public final void setOnDeletePostListener(@Nullable Function1<? super String, Unit> function1) {
        this.onDeletePostListener = function1;
    }

    public final void setOnShareListener(@Nullable Function1<? super String, Unit> function1) {
        this.onShareListener = function1;
    }

    public final void setOnReportListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.onReportListener = function2;
    }

    public final void setOnSendFlowerListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.onSendFlowerListener = function2;
    }

    public final void setOnLoginVerifyRefreshListener(@Nullable Function0<Unit> function0) {
        this.onLoginVerifyRefreshListener = function0;
    }

    public final void setOnLikePostListener(@Nullable Function2<? super String, ? super Boolean, Unit> function2) {
        this.onLikePostListener = function2;
    }

    public final void setOnCommentOnListener(@Nullable Function1<? super PostInfo, Unit> function1) {
        this.onCommentOnListener = function1;
    }

    public final void setOnGuideUpgradeListener(@Nullable Function0<Unit> function0) {
        this.onGuideUpgradeListener = function0;
    }

    public final void setOnVoteOptionClickListener(@Nullable Function3<? super String, ? super String, ? super String, Unit> function3) {
        this.onVoteOptionClickListener = function3;
    }

    public final void setOnLinkTagClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onLinkTagClickListener = function1;
    }

    public final void setOnAvatarClickListener(@Nullable Function2<? super Boolean, ? super String, Unit> function2) {
        this.onAvatarClickListener = function2;
    }

    public final void setOnAttentionListener(@Nullable Function2<? super String, ? super String, Unit> function2) {
        this.onAttentionListener = function2;
    }

    public final void setOnSpecialLinkClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onSpecialLinkClickListener = function1;
    }

    public final void setOnChatListener(@Nullable Function1<? super PostInfo, Unit> function1) {
        this.onChatListener = function1;
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.profilepost.ProfilePostAdapter$VH */
    /* JADX INFO: compiled from: ProfilePostAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\n\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/ProfilePostAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tmall/common/community/VideoViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "findPartner", "Lcom/tmall/common/community/FindPartnerView;", "getFindPartner", "()Lcom/tmall/common/community/FindPartnerView;", "getVideoView", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class C22753VH extends RecyclerView.ViewHolder implements VideoViewHolder {

        @NotNull
        public final FindPartnerView findPartner;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22753VH(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R$id.find_partner);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            FindPartnerView findPartnerView = (FindPartnerView) viewFindViewById;
            this.findPartner = findPartnerView;
            findPartnerView.setAppPage("Page_zdz_mine");
        }

        @NotNull
        public final FindPartnerView getFindPartner() {
            return this.findPartner;
        }

        @Override // com.tmall.common.community.VideoViewHolder
        @Nullable
        public FindPartnerView getVideoView() {
            if (this.findPartner.getVisibility() == 0) {
                return this.findPartner;
            }
            return null;
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public C22753VH onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_profile_post, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new C22753VH(viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull C22753VH holder, int position, @Nullable PostInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.itemView.setBackgroundColor(Resource.INSTANCE.getColor(R$color.white));
        FragmentManager fragmentManager = this.supportFragmentManager;
        if (fragmentManager != null) {
            holder.getFindPartner().setFragmentManager(fragmentManager);
        }
        FindPartnerView findPartner = holder.getFindPartner();
        findPartner.setOnPublicPostListener(this.onPublicPostListener);
        findPartner.setOnDeletePostListener(this.onDeletePostListener);
        findPartner.setOnReportListener(this.onReportListener);
        findPartner.setOnSendFlowerListener(this.onSendFlowerListener);
        findPartner.setOnMoreLoginVerifyListener(this.onLoginVerifyRefreshListener);
        findPartner.setOnLikePostListener(this.onLikePostListener);
        findPartner.setOnCommentOnListener(this.onCommentOnListener);
        findPartner.setOnGuideUpgradeListener(this.onGuideUpgradeListener);
        findPartner.setOnVoteOptionClickListener(this.onVoteOptionClickListener);
        findPartner.setOnLinkTagClickListener(this.onLinkTagClickListener);
        findPartner.setOnAvatarClickListener(this.onAvatarClickListener);
        findPartner.setOnAttentionListener(this.onAttentionListener);
        findPartner.setOnSpecialLinkClickListener(this.onSpecialLinkClickListener);
        findPartner.setOnChatListener(this.onChatListener);
        holder.getFindPartner().setPostInfo(item, FindPartnerSource.PERSONAL_PAGE);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void onBindViewHolder(@NotNull C22753VH holder, int position, @Nullable PostInfo item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, position, item, payloads);
            return;
        }
        try {
            Object obj = payloads.get(0);
            Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
            if (bundle == null) {
                return;
            }
            for (String str : bundle.keySet()) {
                if (str != null) {
                    switch (str.hashCode()) {
                        case -1407545538:
                            if (str.equals("key_attention")) {
                                String string = bundle.getString("key_attention", "");
                                FindPartnerView findPartner = holder.getFindPartner();
                                Intrinsics.checkNotNull(string);
                                findPartner.updateAttentionView(string);
                            }
                            break;
                        case 24074483:
                            if (str.equals("key_download_file")) {
                                DownloadInfo downloadInfo = (DownloadInfo) bundle.getParcelable("key_download_file");
                                if (item != null && downloadInfo != null) {
                                    holder.getFindPartner().updateDownloadStatus(item, downloadInfo);
                                }
                            }
                            break;
                        case 501190858:
                            if (str.equals("key_vote")) {
                                String string2 = bundle.getString("key_vote", "");
                                if (item != null) {
                                    holder.getFindPartner().updateVoteView(item, string2);
                                }
                            }
                            break;
                        case 1981703295:
                            if (str.equals("key_comment") && item != null) {
                                holder.getFindPartner().updateCommentStatus(item);
                            }
                            break;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void setFragmentManager(@NotNull FragmentManager supportFragmentManager) {
        Intrinsics.checkNotNullParameter(supportFragmentManager, "supportFragmentManager");
        this.supportFragmentManager = supportFragmentManager;
    }

    public final int getIndexById(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<PostInfo> it = getItems().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getId(), id)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Nullable
    public final PostInfo getPostInfoById(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        int indexById = getIndexById(id);
        if (indexById == -1) {
            return null;
        }
        return getItems().get(indexById);
    }
}
