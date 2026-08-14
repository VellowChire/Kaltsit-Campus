package com.tmall.campus.profile.p1496ui;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.bean.ProfileFrameworkInfo;
import com.tmall.campus.utils.DeviceUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileMemberAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 &2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002&'B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0012\u001a\u00020\nH\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0014\u0010\u0016\u001a\u00020\r2\n\u0010\u0017\u001a\u00060\u0002R\u00020\u0000H\u0002J\u001e\u0010\u0018\u001a\u00020\r2\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\b\b\u0001\u0010\u0019\u001a\u00020\nH\u0016J\u001c\u0010\u001a\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\nH\u0016J\u0018\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0005H\u0002J \u0010!\u001a\u00020\r2\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\"2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020%H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileMemberAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/profile/ui/ProfileMemberAdapter$ViewHolder;", "()V", "authStatus", "", "data", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$MemberBenefit;", "margin12", "", "onItemClickListener", "Lkotlin/Function1;", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "getItemCount", "getRichText", "Landroid/text/SpannableStringBuilder;", "content", "itemClickEvent", "holder", "onBindViewHolder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "removeTag", "spannableString", "startTag", "setData", "", "setLayoutParams", "itemView", "Landroid/view/View;", "Companion", "ViewHolder", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nProfileMemberAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileMemberAdapter.kt\ncom/tmall/campus/profile/ui/ProfileMemberAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1#2:141\n*E\n"})
public final class ProfileMemberAdapter extends RecyclerView.Adapter<ViewHolder> {

    @Nullable
    public String authStatus;

    @Nullable
    public Function1<? super String, Unit> onItemClickListener;
    public final int margin12 = (int) Resource.getDimens(R$dimen.dp_12);

    @NotNull
    public final List<ProfileFrameworkInfo.MemberBenefit> data = new ArrayList();

    @Nullable
    public final Function1<String, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onItemClickListener = function1;
    }

    /* JADX INFO: compiled from: ProfileMemberAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileMemberAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/profile/ui/ProfileMemberAdapter;Landroid/view/View;)V", "ivBenefit", "Landroid/widget/ImageView;", "getIvBenefit", "()Landroid/widget/ImageView;", "tvMemberTip", "Landroid/widget/TextView;", "getTvMemberTip", "()Landroid/widget/TextView;", "tvMemberTitle", "getTvMemberTitle", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final ImageView ivBenefit;
        public final /* synthetic */ ProfileMemberAdapter this$0;

        @NotNull
        public final TextView tvMemberTip;

        @NotNull
        public final TextView tvMemberTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ProfileMemberAdapter profileMemberAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = profileMemberAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_benefit);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivBenefit = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_member_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvMemberTitle = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_member_tip);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvMemberTip = (TextView) viewFindViewById3;
        }

        @NotNull
        public final ImageView getIvBenefit() {
            return this.ivBenefit;
        }

        @NotNull
        public final TextView getTvMemberTitle() {
            return this.tvMemberTitle;
        }

        @NotNull
        public final TextView getTvMemberTip() {
            return this.tvMemberTip;
        }
    }

    public final void setData(@NotNull List<ProfileFrameworkInfo.MemberBenefit> data, @Nullable String authStatus) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.authStatus = authStatus;
        this.data.clear();
        this.data.addAll(data);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_profile_member, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        ViewHolder viewHolder = new ViewHolder(this, viewInflate);
        itemClickEvent(viewHolder);
        return viewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        Resource resource;
        int i;
        Resource resource2;
        int i2;
        String title;
        String tip;
        String icon;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ProfileFrameworkInfo.MemberBenefit memberBenefit = this.data.get(position);
        if (memberBenefit != null && (icon = memberBenefit.getIcon()) != null) {
            ImageViewExtensionsKt.load(holder.getIvBenefit(), icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        if (memberBenefit != null && (tip = memberBenefit.getTip()) != null) {
            holder.getTvMemberTip().setText(tip);
        }
        TextView tvMemberTitle = holder.getTvMemberTitle();
        String str = this.authStatus;
        AuthStatus authStatus = AuthStatus.AUTHENTICATED;
        if (Intrinsics.areEqual(str, authStatus.getValue())) {
            resource = Resource.INSTANCE;
            i = R$color.ct_member_benefit_title;
        } else {
            resource = Resource.INSTANCE;
            i = R$color.ct_profile_tool;
        }
        tvMemberTitle.setTextColor(resource.getColor(i));
        TextView tvMemberTip = holder.getTvMemberTip();
        if (Intrinsics.areEqual(this.authStatus, authStatus.getValue())) {
            resource2 = Resource.INSTANCE;
            i2 = R$color.ct_member_benefit_tip;
        } else {
            resource2 = Resource.INSTANCE;
            i2 = R$color.color_999999;
        }
        tvMemberTip.setTextColor(resource2.getColor(i2));
        if (memberBenefit != null && (title = memberBenefit.getTitle()) != null) {
            holder.getTvMemberTitle().setText(getRichText(title));
        }
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        setLayoutParams(itemView);
        Logger logger = Logger.INSTANCE;
        View itemView2 = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        logger.bindExposureTag(itemView2, BlockEnum.PROFILEBLOCK_RIGHT_DETAIL.getBlock(), "tmindex" + position, memberBenefit != null ? BeanUtils.INSTANCE.beanToMap(memberBenefit) : null);
    }

    public final void itemClickEvent(final ViewHolder holder) {
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewExtensionsKt.setOnThrottleClickListener(itemView, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileMemberAdapter.itemClickEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String jumpUrl;
                Function1<String, Unit> onItemClickListener;
                ProfileFrameworkInfo.MemberBenefit memberBenefit = (ProfileFrameworkInfo.MemberBenefit) ProfileMemberAdapter.this.data.get(holder.getAdapterPosition());
                if (memberBenefit != null && (jumpUrl = memberBenefit.getJumpUrl()) != null && (onItemClickListener = ProfileMemberAdapter.this.getOnItemClickListener()) != null) {
                    onItemClickListener.invoke(jumpUrl);
                }
                Logger.INSTANCE.viewClick("Page_Mine", BlockEnum.PROFILEBLOCK_RIGHT_DETAIL.getBlock(), memberBenefit != null ? UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(holder.getAdapterPosition()), memberBenefit) : null);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public final void setLayoutParams(View itemView) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        DeviceUtils deviceUtils = DeviceUtils.INSTANCE;
        int screenWidth = (deviceUtils.getScreenWidth() - (this.margin12 * 2)) / 4;
        if (this.data.size() > 4) {
            screenWidth = (int) (((double) (deviceUtils.getScreenWidth() - (this.margin12 * 2))) / 4.5d);
        }
        layoutParams.width = screenWidth;
        itemView.setLayoutParams(layoutParams);
    }

    public final SpannableStringBuilder getRichText(String content) {
        Matcher matcher = Pattern.compile("<b>(.*?)</b>").matcher(content);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
        while (matcher.find()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.cb_order_corner)), matcher.start(), matcher.end() - 1, 33);
        }
        removeTag(spannableStringBuilder, "<b>");
        removeTag(spannableStringBuilder, "</b>");
        return spannableStringBuilder;
    }

    public final void removeTag(SpannableStringBuilder spannableString, String startTag) {
        try {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, startTag, 0, false, 6, (Object) null);
            while (iIndexOf$default != -1) {
                spannableString.delete(iIndexOf$default, startTag.length() + iIndexOf$default);
                iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, startTag, 0, false, 6, (Object) null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
