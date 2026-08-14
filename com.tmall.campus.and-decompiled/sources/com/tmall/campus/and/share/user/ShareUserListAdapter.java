package com.tmall.campus.and.share.user;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.and.share.R$id;
import com.tmall.campus.and.share.R$layout;
import com.tmall.campus.and.share.user.api.ShareUser;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.route.IUserCenter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareUserListAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 &2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002&'B\u0007¢\u0006\u0004\b%\u0010\u0019J+\u0010\n\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0010\u001a\u00020\u000f2\n\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0010\u001a\u00020\u000f2\n\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0014¢\u0006\u0004\b\u0010\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u000f2\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f0\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R*\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/and/share/user/ShareUserListAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/and/share/user/api/ShareUser;", "Lcom/tmall/campus/and/share/user/ShareUserListAdapter$ViewHolder;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Lcom/tmall/campus/and/share/user/ShareUserListAdapter$ViewHolder;", "holder", "position", "item", "", "onBindViewHolder", "(Lcom/tmall/campus/and/share/user/ShareUserListAdapter$ViewHolder;ILcom/tmall/campus/and/share/user/api/ShareUser;)V", "", "", "payloads", "(Lcom/tmall/campus/and/share/user/ShareUserListAdapter$ViewHolder;ILcom/tmall/campus/and/share/user/api/ShareUser;Ljava/util/List;)V", "selectUser", "(I)V", "clearSelection", "()V", "Lkotlin/Function2;", "listener", "setOnUserSelectedListener", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/tmall/campus/route/IUserCenter;", "userCenterService", "Lcom/tmall/campus/route/IUserCenter;", "selectedPosition", "I", "onUserSelectedListener", "Lkotlin/jvm/functions/Function2;", "<init>", "Companion", "ViewHolder", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nShareUserListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareUserListAdapter.kt\ncom/tmall/campus/and/share/user/ShareUserListAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
public final class ShareUserListAdapter extends BaseQuickAdapter<ShareUser, ViewHolder> {

    @Nullable
    public Function2<? super ShareUser, ? super Integer, Unit> onUserSelectedListener;
    public int selectedPosition;

    @Nullable
    public final IUserCenter userCenterService;

    public ShareUserListAdapter() {
        super(null, 1, null);
        this.userCenterService = (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);
        this.selectedPosition = -1;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, ShareUser shareUser, List list) {
        onBindViewHolder((ViewHolder) viewHolder, i, shareUser, (List<? extends Object>) list);
    }

    /* JADX INFO: compiled from: ShareUserListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/and/share/user/ShareUserListAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/and/share/user/ShareUserListAdapter;Landroid/view/View;)V", "clUser", "Landroid/view/ViewGroup;", "ivUser", "Landroid/widget/ImageView;", "rbSelect", "Landroid/widget/RadioButton;", "tvUser", "Landroid/widget/TextView;", "bind", "", "user", "Lcom/tmall/campus/and/share/user/api/ShareUser;", "position", "", "updateRadioButtonState", "isChecked", "", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nShareUserListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareUserListAdapter.kt\ncom/tmall/campus/and/share/user/ShareUserListAdapter$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final ViewGroup clUser;

        @NotNull
        public final ImageView ivUser;

        @NotNull
        public final RadioButton rbSelect;
        public final /* synthetic */ ShareUserListAdapter this$0;

        @NotNull
        public final TextView tvUser;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ShareUserListAdapter shareUserListAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = shareUserListAdapter;
            View viewFindViewById = this.itemView.findViewById(R$id.cl_user);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.clUser = (ViewGroup) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R$id.iv_user);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.ivUser = (ImageView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R$id.tv_user);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvUser = (TextView) viewFindViewById3;
            View viewFindViewById4 = this.itemView.findViewById(R$id.rb_select);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.rbSelect = (RadioButton) viewFindViewById4;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void bind(@NotNull ShareUser user, final int position) {
            String str;
            Intrinsics.checkNotNullParameter(user, "user");
            String avatar = user.getAvatar();
            String str2 = "";
            if (avatar == null) {
                IUserCenter iUserCenter = this.this$0.userCenterService;
                if (iUserCenter != null) {
                    avatar = iUserCenter.getDefaultAvatar();
                    str = avatar;
                } else {
                    str = "";
                }
            } else {
                if (avatar.length() <= 0) {
                    avatar = null;
                }
                if (avatar != null) {
                    str = avatar;
                }
            }
            ImageViewExtensionsKt.load(this.ivUser, str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            TextView textView = this.tvUser;
            String nickname = user.getNickname();
            if (nickname != null) {
                str2 = nickname;
            } else {
                IUserCenter iUserCenter2 = this.this$0.userCenterService;
                String defaultNickName = iUserCenter2 != null ? iUserCenter2.getDefaultNickName() : null;
                if (defaultNickName != null) {
                    str2 = defaultNickName;
                }
            }
            textView.setText(str2);
            this.rbSelect.setChecked(position == this.this$0.selectedPosition);
            ViewGroup viewGroup = this.clUser;
            final ShareUserListAdapter shareUserListAdapter = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(viewGroup, new Function0<Unit>() { // from class: com.tmall.campus.and.share.user.ShareUserListAdapter$ViewHolder$bind$1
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
                    shareUserListAdapter.selectUser(position);
                }
            });
        }

        public final void updateRadioButtonState(boolean isChecked) {
            this.rbSelect.setChecked(isChecked);
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_share_user, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position, @Nullable ShareUser item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (item != null) {
            holder.bind(item, position);
        }
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, int position, @Nullable ShareUser item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if ((!payloads.isEmpty()) && payloads.contains("payload_radio_button")) {
            holder.updateRadioButtonState(position == this.selectedPosition);
        } else {
            super.onBindViewHolder(holder, position, item, payloads);
        }
    }

    public final void selectUser(int position) {
        Function2<? super ShareUser, ? super Integer, Unit> function2;
        int i = this.selectedPosition;
        if (position == i) {
            return;
        }
        this.selectedPosition = position;
        if (i >= 0) {
            notifyItemChanged(i, "payload_radio_button");
        }
        notifyItemChanged(this.selectedPosition, "payload_radio_button");
        ShareUser shareUser = (ShareUser) CollectionsKt___CollectionsKt.getOrNull(getItems(), this.selectedPosition);
        if (shareUser == null || (function2 = this.onUserSelectedListener) == null) {
            return;
        }
        function2.mo86887invoke(shareUser, Integer.valueOf(this.selectedPosition));
    }

    public final void clearSelection() {
        int i = this.selectedPosition;
        if (i >= 0) {
            notifyItemChanged(i, "payload_radio_button");
            this.selectedPosition = -1;
        }
    }

    public final void setOnUserSelectedListener(@NotNull Function2<? super ShareUser, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onUserSelectedListener = listener;
    }
}
