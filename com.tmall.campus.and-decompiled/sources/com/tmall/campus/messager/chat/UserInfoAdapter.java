package com.tmall.campus.messager.chat;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.init.MediationConfigUserInfoForSegment;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.R$string;
import com.tmall.campus.messager.chat.UserInfoAdapter;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseSingleItemAdapter;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.community.PersonalTagView;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.ToastUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserInfoAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00182\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0018\u0019B\u0005¢\u0006\u0002\u0010\u0004J\u001e\u0010\f\u001a\u00020\r2\n\u0010\u000e\u001a\u00060\u0003R\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010\u0010\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0014J\u0012\u0010\u0017\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0002R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/UserInfoAdapter;", "Lcom/tmall/campus/ui/adapter/BaseSingleItemAdapter;", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "Lcom/tmall/campus/messager/chat/UserInfoAdapter$VH;", "()V", "commonLabelList", "", "", "getCommonLabelList", "()Ljava/util/List;", "setCommonLabelList", "(Ljava/util/List;)V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "toUserPage", "Companion", "VH", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UserInfoAdapter extends BaseSingleItemAdapter<ExtUserInfo, C22542VH> {

    @Nullable
    public List<String> commonLabelList;

    public UserInfoAdapter() {
        super(null, 1, null);
    }

    @Nullable
    public final List<String> getCommonLabelList() {
        return this.commonLabelList;
    }

    public final void setCommonLabelList(@Nullable List<String> list) {
        this.commonLabelList = list;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public C22542VH onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_chat_user_info, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new C22542VH(this, viewInflate);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.UserInfoAdapter$VH */
    /* JADX INFO: compiled from: UserInfoAdapter.kt */
    @Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u001b\u0010\u000e\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001d\u0010\u0010R\u001b\u0010\u001f\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\n\u001a\u0004\b \u0010\u0015R\u001b\u0010\"\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\n\u001a\u0004\b#\u0010\b¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/UserInfoAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/chat/UserInfoAdapter;Landroid/view/View;)V", "avatarIv", "Landroid/widget/ImageView;", "getAvatarIv", "()Landroid/widget/ImageView;", "avatarIv$delegate", "Lkotlin/Lazy;", "bgIv", "getBgIv", "bgIv$delegate", "commonLabelContainer", "getCommonLabelContainer", "()Landroid/view/View;", "commonLabelContainer$delegate", "commonLabelsView", "Lcom/tmall/campus/ui/widget/community/PersonalTagView;", "getCommonLabelsView", "()Lcom/tmall/campus/ui/widget/community/PersonalTagView;", "commonLabelsView$delegate", "otherIntroTv", "Landroid/widget/TextView;", "getOtherIntroTv", "()Landroid/widget/TextView;", "otherIntroTv$delegate", "otherLabelContainer", "getOtherLabelContainer", "otherLabelContainer$delegate", "otherLabelsView", "getOtherLabelsView", "otherLabelsView$delegate", "sexIv", "getSexIv", "sexIv$delegate", "bind", "", "item", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nUserInfoAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserInfoAdapter.kt\ncom/tmall/campus/messager/chat/UserInfoAdapter$VH\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n1#2:104\n1549#3:105\n1620#3,3:106\n*S KotlinDebug\n*F\n+ 1 UserInfoAdapter.kt\ncom/tmall/campus/messager/chat/UserInfoAdapter$VH\n*L\n70#1:105\n70#1:106,3\n*E\n"})
    public final class C22542VH extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: avatarIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy avatarIv;

        /* JADX INFO: renamed from: bgIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy bgIv;

        /* JADX INFO: renamed from: commonLabelContainer$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy commonLabelContainer;

        /* JADX INFO: renamed from: commonLabelsView$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy commonLabelsView;

        /* JADX INFO: renamed from: otherIntroTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy otherIntroTv;

        /* JADX INFO: renamed from: otherLabelContainer$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy otherLabelContainer;

        /* JADX INFO: renamed from: otherLabelsView$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy otherLabelsView;

        /* JADX INFO: renamed from: sexIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy sexIv;
        public final /* synthetic */ UserInfoAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22542VH(@NotNull UserInfoAdapter userInfoAdapter, final View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = userInfoAdapter;
            this.avatarIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.UserInfoAdapter$VH$avatarIv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = view.findViewById(R$id.avatar_iv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.bgIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.UserInfoAdapter$VH$bgIv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = view.findViewById(R$id.bg_iv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.otherIntroTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.UserInfoAdapter$VH$otherIntroTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = view.findViewById(R$id.other_intro_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.otherLabelContainer = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.UserInfoAdapter$VH$otherLabelContainer$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final View invoke() {
                    View viewFindViewById = view.findViewById(R$id.other_labels_container);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return viewFindViewById;
                }
            });
            this.commonLabelContainer = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.UserInfoAdapter$VH$commonLabelContainer$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final View invoke() {
                    View viewFindViewById = view.findViewById(R$id.common_labels_container);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return viewFindViewById;
                }
            });
            this.otherLabelsView = LazyKt__LazyJVMKt.lazy(new Function0<PersonalTagView>() { // from class: com.tmall.campus.messager.chat.UserInfoAdapter$VH$otherLabelsView$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final PersonalTagView invoke() {
                    View viewFindViewById = view.findViewById(R$id.other_labels_view);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (PersonalTagView) viewFindViewById;
                }
            });
            this.commonLabelsView = LazyKt__LazyJVMKt.lazy(new Function0<PersonalTagView>() { // from class: com.tmall.campus.messager.chat.UserInfoAdapter$VH$commonLabelsView$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final PersonalTagView invoke() {
                    View viewFindViewById = view.findViewById(R$id.common_labels_view);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (PersonalTagView) viewFindViewById;
                }
            });
            this.sexIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.UserInfoAdapter$VH$sexIv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = view.findViewById(R$id.sex_iv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
        }

        private final ImageView getAvatarIv() {
            return (ImageView) this.avatarIv.getValue();
        }

        public final ImageView getBgIv() {
            return (ImageView) this.bgIv.getValue();
        }

        public final TextView getOtherIntroTv() {
            return (TextView) this.otherIntroTv.getValue();
        }

        public final View getOtherLabelContainer() {
            return (View) this.otherLabelContainer.getValue();
        }

        public final View getCommonLabelContainer() {
            return (View) this.commonLabelContainer.getValue();
        }

        public final PersonalTagView getOtherLabelsView() {
            return (PersonalTagView) this.otherLabelsView.getValue();
        }

        public final PersonalTagView getCommonLabelsView() {
            return (PersonalTagView) this.commonLabelsView.getValue();
        }

        private final ImageView getSexIv() {
            return (ImageView) this.sexIv.getValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void bind(@Nullable final ExtUserInfo item) {
            if (item == null) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ViewExtensionsKt.gone(itemView);
                return;
            }
            String avatar = item.getAvatar();
            Unit unit = null;
            if (avatar == null) {
                avatar = UserCenter.INSTANCE.getDefaultAvatar();
            } else {
                if (avatar.length() <= 0) {
                    avatar = null;
                }
                if (avatar == null) {
                }
            }
            ImageViewExtensionsKt.load(getAvatarIv(), avatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            ImageView avatarIv = getAvatarIv();
            final UserInfoAdapter userInfoAdapter = this.this$0;
            avatarIv.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.chat.UserInfoAdapter$VH$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UserInfoAdapter.C22542VH.bind$lambda$1(userInfoAdapter, item, view);
                }
            });
            String introduction = item.getIntroduction();
            if (introduction == null || introduction.length() == 0) {
                getOtherIntroTv().setText(this.this$0.getContext().getString(R$string.chat_user_intro_default));
            } else {
                getOtherIntroTv().setText(introduction);
            }
            List<String> labels = item.getLabels();
            List<String> list = labels;
            if (list == null || list.isEmpty()) {
                ViewExtensionsKt.gone(getOtherLabelContainer());
                ViewExtensionsKt.gone(getCommonLabelContainer());
            } else {
                ViewExtensionsKt.visible(getOtherLabelContainer());
                List<String> list2 = labels;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (String str : list2) {
                    if (str == null) {
                        str = "";
                    }
                    arrayList.add(str);
                }
                getOtherLabelsView().setData(arrayList);
            }
            List<String> commonLabelList = this.this$0.getCommonLabelList();
            if (commonLabelList != null) {
                if (!(!commonLabelList.isEmpty())) {
                    commonLabelList = null;
                }
                if (commonLabelList != null) {
                    getCommonLabelsView().setData(commonLabelList);
                    ViewExtensionsKt.visible(getCommonLabelContainer());
                    unit = Unit.INSTANCE;
                }
            }
            if (unit == null) {
                ViewExtensionsKt.gone(getCommonLabelContainer());
            }
            ImageViewExtensionsKt.load(getBgIv(), "https://gw.alicdn.com/imgextra/i3/O1CN01wpNpxN25akRcpX9xr_!!6000000007543-1-tps-702-184.gif", (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new FitCenter(), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            String sex = item.getSex();
            if (Intrinsics.areEqual(sex, MediationConfigUserInfoForSegment.GENDER_MALE)) {
                getSexIv().setImageResource(R$drawable.ic_male);
            } else if (Intrinsics.areEqual(sex, MediationConfigUserInfoForSegment.GENDER_FEMALE)) {
                getSexIv().setImageResource(R$drawable.ic_female);
            } else {
                ViewExtensionsKt.gone(getSexIv());
            }
        }

        public static final void bind$lambda$1(UserInfoAdapter this$0, ExtUserInfo extUserInfo, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.toUserPage(extUserInfo);
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseSingleItemAdapter
    public void onBindViewHolder(@NotNull C22542VH holder, @Nullable ExtUserInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(item);
    }

    public final void toUserPage(ExtUserInfo item) {
        String strEncryptUserId;
        if (item != null) {
            try {
                String uid = item.getUid();
                if (uid != null && (strEncryptUserId = DecryptUtil.INSTANCE.encryptUserId(uid)) != null) {
                    ((Request) ((Request) DRouter.build("/user/profile").putExtra("uid", strEncryptUserId)).putExtra("postScene", "CHAT")).start(getContext());
                    return;
                }
            } catch (Exception unused) {
                ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
                return;
            }
        }
        ToastUtils.showToast$default(Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), 0, 2, null);
    }
}
