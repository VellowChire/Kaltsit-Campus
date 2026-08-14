package com.tmall.campus.messager.session;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMMsgSendStatus;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.messager.R$color;
import com.tmall.campus.messager.R$drawable;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.R$string;
import com.tmall.campus.messager.service.api.CombineSessionInfo;
import com.tmall.campus.messager.session.bean.SessionExtensionsKt;
import com.tmall.campus.messager.session.bean.SessionInfo;
import com.tmall.campus.messager.system.SystemUserInfo;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.expression.ExpressionManagerKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.user.UserCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SessionAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001f !B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014J\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0014J \u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\nH\u0014J\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0018\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\nH\u0002R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/messager/session/SessionAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/messager/session/bean/SessionInfo;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "from", "", "(Ljava/lang/String;)V", "aiName", "avatarUrl", "getItemViewType", "", "position", "list", "", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "setDraft", "textView", "Landroid/widget/TextView;", "draft", "setUnreadTv", "unreadTv", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "Companion", "SessionViewHolder", "ThreeRoundSessionViewHolder", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SessionAdapter extends BaseQuickAdapter<SessionInfo, RecyclerView.ViewHolder> {

    @NotNull
    public final String aiName;

    @NotNull
    public final String avatarUrl;

    @Nullable
    public final String from;

    public SessionAdapter(@Nullable String str) {
        super(null, 1, null);
        this.from = str;
        this.avatarUrl = ConfigUtils.readStringConfig("ai_answer_avatar", "");
        this.aiName = ConfigUtils.readStringConfig("ai_answer_name", Resource.getString(R$string.ai_name));
    }

    /* JADX INFO: compiled from: SessionAdapter.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u001b\u0010\u000e\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u000f\u0010\bR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0017\u0010\u0014R\u001b\u0010\u0019\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001a\u0010\bR\u001b\u0010\u001c\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001d\u0010\bR\u001b\u0010\u001f\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\n\u001a\u0004\b \u0010\u0014R\u001b\u0010\"\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\n\u001a\u0004\b#\u0010\u0014¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/messager/session/SessionAdapter$SessionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/session/SessionAdapter;Landroid/view/View;)V", "avatarIv", "Landroid/widget/ImageView;", "getAvatarIv", "()Landroid/widget/ImageView;", "avatarIv$delegate", "Lkotlin/Lazy;", "ivRedPont", "getIvRedPont", "ivRedPont$delegate", "ivRightArrow", "getIvRightArrow", "ivRightArrow$delegate", "messageTv", "Landroid/widget/TextView;", "getMessageTv", "()Landroid/widget/TextView;", "messageTv$delegate", "nicknameTv", "getNicknameTv", "nicknameTv$delegate", "sendFailedIv", "getSendFailedIv", "sendFailedIv$delegate", "sendingIv", "getSendingIv", "sendingIv$delegate", "timeTv", "getTimeTv", "timeTv$delegate", "unreadTv", "getUnreadTv", "unreadTv$delegate", "bind", "", "item", "Lcom/tmall/campus/messager/session/bean/SessionInfo;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nSessionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionAdapter.kt\ncom/tmall/campus/messager/session/SessionAdapter$SessionViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,211:1\n1#2:212\n1855#3,2:213\n*S KotlinDebug\n*F\n+ 1 SessionAdapter.kt\ncom/tmall/campus/messager/session/SessionAdapter$SessionViewHolder\n*L\n95#1:213,2\n*E\n"})
    public final class SessionViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: avatarIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy avatarIv;

        /* JADX INFO: renamed from: ivRedPont$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivRedPont;

        /* JADX INFO: renamed from: ivRightArrow$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivRightArrow;

        /* JADX INFO: renamed from: messageTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy messageTv;

        /* JADX INFO: renamed from: nicknameTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy nicknameTv;

        /* JADX INFO: renamed from: sendFailedIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy sendFailedIv;

        /* JADX INFO: renamed from: sendingIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy sendingIv;
        public final /* synthetic */ SessionAdapter this$0;

        /* JADX INFO: renamed from: timeTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy timeTv;

        /* JADX INFO: renamed from: unreadTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy unreadTv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SessionViewHolder(@NotNull SessionAdapter sessionAdapter, final View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = sessionAdapter;
            this.avatarIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.session.SessionAdapter$SessionViewHolder$avatarIv$2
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
            this.nicknameTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.session.SessionAdapter$SessionViewHolder$nicknameTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = view.findViewById(R$id.nick_name_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.messageTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.session.SessionAdapter$SessionViewHolder$messageTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = view.findViewById(R$id.message_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.timeTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.session.SessionAdapter$SessionViewHolder$timeTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = view.findViewById(R$id.time_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.unreadTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.session.SessionAdapter$SessionViewHolder$unreadTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = view.findViewById(R$id.unread_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.sendFailedIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.session.SessionAdapter$SessionViewHolder$sendFailedIv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = view.findViewById(R$id.send_failed_iv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.sendingIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.session.SessionAdapter$SessionViewHolder$sendingIv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = view.findViewById(R$id.sending_iv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.ivRedPont = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.session.SessionAdapter$SessionViewHolder$ivRedPont$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = view.findViewById(R$id.iv_red_point);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.ivRightArrow = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.session.SessionAdapter$SessionViewHolder$ivRightArrow$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = view.findViewById(R$id.iv_right_arrow);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
        }

        private final ImageView getAvatarIv() {
            return (ImageView) this.avatarIv.getValue();
        }

        private final TextView getNicknameTv() {
            return (TextView) this.nicknameTv.getValue();
        }

        public final TextView getMessageTv() {
            return (TextView) this.messageTv.getValue();
        }

        private final TextView getTimeTv() {
            return (TextView) this.timeTv.getValue();
        }

        public final TextView getUnreadTv() {
            return (TextView) this.unreadTv.getValue();
        }

        public final ImageView getSendFailedIv() {
            return (ImageView) this.sendFailedIv.getValue();
        }

        public final ImageView getSendingIv() {
            return (ImageView) this.sendingIv.getValue();
        }

        public final ImageView getIvRedPont() {
            return (ImageView) this.ivRedPont.getValue();
        }

        public final ImageView getIvRightArrow() {
            return (ImageView) this.ivRightArrow.getValue();
        }

        public final void bind(@NotNull SessionInfo item) {
            String avatar;
            String defaultNick;
            String defaultAvatar;
            String defaultNick2;
            Intrinsics.checkNotNullParameter(item, "item");
            if (SessionExtensionsKt.isSystem(item.getOrigin()) || SessionExtensionsKt.isPraise(item.getOrigin()) || SessionExtensionsKt.isComment(item.getOrigin())) {
                SystemUserInfo systemUserInfo = item.getSystemUserInfo();
                if (systemUserInfo != null && (avatar = systemUserInfo.getAvatar()) != null) {
                    String str = avatar.length() > 0 ? avatar : null;
                    if (str != null) {
                        ImageViewExtensionsKt.load(getAvatarIv(), str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    }
                }
                getNicknameTv().setText(systemUserInfo != null ? systemUserInfo.getNickname() : null);
            } else if (SessionExtensionsKt.isService(item.getOrigin()) && (item instanceof CombineSessionInfo)) {
                getNicknameTv().setText(this.this$0.getContext().getString(R$string.server_message));
                ImageViewExtensionsKt.load(getAvatarIv(), ConfigUtils.readStringConfig("customer_service_avatar", ""), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } else if (SessionExtensionsKt.isDeepSeek(item.getOrigin())) {
                getNicknameTv().setText(this.this$0.aiName);
                if (this.this$0.avatarUrl.length() <= 0) {
                    getAvatarIv().setImageResource(R$drawable.ic_deepseek);
                } else {
                    ImageViewExtensionsKt.load(getAvatarIv(), this.this$0.avatarUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
            } else {
                ExtUserInfo otherUserInfo = item.getOtherUserInfo();
                ImageView avatarIv = getAvatarIv();
                if (otherUserInfo == null || (defaultAvatar = otherUserInfo.getAvatar()) == null) {
                    defaultAvatar = UserCenter.INSTANCE.getDefaultAvatar();
                }
                ImageViewExtensionsKt.load(avatarIv, defaultAvatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                TextView nicknameTv = getNicknameTv();
                if (otherUserInfo == null || (defaultNick2 = otherUserInfo.getNickname()) == null) {
                    defaultNick2 = UserCenter.INSTANCE.getDefaultNick();
                }
                nicknameTv.setText(defaultNick2);
            }
            if (SessionExtensionsKt.isService(item.getOrigin()) && (item instanceof CombineSessionInfo)) {
                TextView messageTv = getMessageTv();
                StringBuilder sb = new StringBuilder();
                ExtUserInfo otherUserInfo2 = item.getOtherUserInfo();
                if (otherUserInfo2 == null || (defaultNick = otherUserInfo2.getNickname()) == null) {
                    defaultNick = UserCenter.INSTANCE.getDefaultNick();
                }
                sb.append(defaultNick);
                sb.append((char) 65306);
                CharSequence lastMsg = item.getLastMsg();
                sb.append((Object) (lastMsg != null ? lastMsg : ""));
                ExpressionManagerKt.setExpressionText(messageTv, sb.toString());
            } else {
                String draft = item.getDraft();
                if (draft != null && draft.length() != 0) {
                    this.this$0.setDraft(getMessageTv(), draft);
                } else {
                    ExpressionManagerKt.setExpressionText(getMessageTv(), item.getLastMsg());
                }
            }
            getTimeTv().setText(item.getTimeStr());
            if (SessionExtensionsKt.isService(item.getOrigin()) && (item instanceof CombineSessionInfo)) {
                ViewExtensionsKt.gone(getUnreadTv());
                Iterator<T> it = ((CombineSessionInfo) item).getSessionInfoList().iterator();
                int redCount = 0;
                while (it.hasNext()) {
                    redCount += ((SessionInfo) it.next()).getRedCount();
                }
                ViewExtensionsKt.gone(getIvRedPont());
                this.this$0.setUnreadTv(getUnreadTv(), redCount);
            } else {
                ViewExtensionsKt.gone(getIvRedPont());
                this.this$0.setUnreadTv(getUnreadTv(), item.getRedCount());
            }
            AIMMessage aIMMessage = item.getOrigin().lastMsg;
            AIMMsgSendStatus aIMMsgSendStatus = aIMMessage != null ? aIMMessage.status : null;
            if (aIMMsgSendStatus == AIMMsgSendStatus.SEND_STATUS_SEND_FAIL) {
                ViewExtensionsKt.visible(getSendFailedIv());
            } else {
                ViewExtensionsKt.gone(getSendFailedIv());
            }
            if (aIMMsgSendStatus == AIMMsgSendStatus.SEND_STATUS_SENDING) {
                ViewExtensionsKt.visible(getSendingIv());
            } else {
                ViewExtensionsKt.gone(getSendingIv());
            }
            if (SessionExtensionsKt.isDeepSeek(item.getOrigin())) {
                ViewExtensionsKt.visible(getIvRightArrow());
            } else {
                ViewExtensionsKt.gone(getIvRightArrow());
            }
        }
    }

    public final void setUnreadTv(TextView unreadTv, int count) {
        if (count <= 0) {
            ViewExtensionsKt.gone(unreadTv);
        } else if (count > 99) {
            unreadTv.setText("99+");
            ViewExtensionsKt.visible(unreadTv);
        } else {
            unreadTv.setText(String.valueOf(count));
            ViewExtensionsKt.visible(unreadTv);
        }
    }

    /* JADX INFO: compiled from: SessionAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u001b\u0010\u000e\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u000f\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/messager/session/SessionAdapter$ThreeRoundSessionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/session/SessionAdapter;Landroid/view/View;)V", "tvCommentUnread", "Landroid/widget/TextView;", "getTvCommentUnread", "()Landroid/widget/TextView;", "tvCommentUnread$delegate", "Lkotlin/Lazy;", "tvFollowUnread", "getTvFollowUnread", "tvFollowUnread$delegate", "tvPraiseUnread", "getTvPraiseUnread", "tvPraiseUnread$delegate", "bind", "", "item", "Lcom/tmall/campus/messager/session/bean/SessionInfo;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nSessionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionAdapter.kt\ncom/tmall/campus/messager/session/SessionAdapter$ThreeRoundSessionViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,211:1\n1855#2,2:212\n*S KotlinDebug\n*F\n+ 1 SessionAdapter.kt\ncom/tmall/campus/messager/session/SessionAdapter$ThreeRoundSessionViewHolder\n*L\n149#1:212,2\n*E\n"})
    public final class ThreeRoundSessionViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ SessionAdapter this$0;

        /* JADX INFO: renamed from: tvCommentUnread$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvCommentUnread;

        /* JADX INFO: renamed from: tvFollowUnread$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvFollowUnread;

        /* JADX INFO: renamed from: tvPraiseUnread$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvPraiseUnread;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThreeRoundSessionViewHolder(@NotNull SessionAdapter sessionAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = sessionAdapter;
            this.tvPraiseUnread = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.session.SessionAdapter$ThreeRoundSessionViewHolder$tvPraiseUnread$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_praise_unread);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvFollowUnread = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.session.SessionAdapter$ThreeRoundSessionViewHolder$tvFollowUnread$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_follow_unread);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvCommentUnread = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.session.SessionAdapter$ThreeRoundSessionViewHolder$tvCommentUnread$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_comment_unread);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
        }

        public final TextView getTvPraiseUnread() {
            return (TextView) this.tvPraiseUnread.getValue();
        }

        public final TextView getTvFollowUnread() {
            return (TextView) this.tvFollowUnread.getValue();
        }

        public final TextView getTvCommentUnread() {
            return (TextView) this.tvCommentUnread.getValue();
        }

        public final void bind(@NotNull SessionInfo item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item instanceof CombineSessionInfo) {
                ArrayList<SessionInfo> sessionInfoList = ((CombineSessionInfo) item).getSessionInfoList();
                SessionAdapter sessionAdapter = this.this$0;
                for (SessionInfo sessionInfo : sessionInfoList) {
                    if (SessionExtensionsKt.isPraise(sessionInfo.getOrigin())) {
                        sessionAdapter.setUnreadTv(getTvPraiseUnread(), sessionInfo.getRedCount());
                    } else if (SessionExtensionsKt.isFollow(sessionInfo.getOrigin())) {
                        sessionAdapter.setUnreadTv(getTvFollowUnread(), sessionInfo.getRedCount());
                    } else if (SessionExtensionsKt.isComment(sessionInfo.getOrigin())) {
                        sessionAdapter.setUnreadTv(getTvCommentUnread(), sessionInfo.getRedCount());
                    }
                }
            }
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_three_round_session, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new ThreeRoundSessionViewHolder(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_session, parent, false);
        Intrinsics.checkNotNull(viewInflate2);
        return new SessionViewHolder(this, viewInflate2);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @Nullable SessionInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof SessionViewHolder) {
            if (item != null) {
                ((SessionViewHolder) holder).bind(item);
            }
        } else {
            if (!(holder instanceof ThreeRoundSessionViewHolder) || item == null) {
                return;
            }
            ((ThreeRoundSessionViewHolder) holder).bind(item);
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public int getItemViewType(int position, @NotNull List<? extends SessionInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return (position == 0 && (CollectionsKt___CollectionsKt.getOrNull(list, 0) instanceof CombineSessionInfo)) ? 0 : 1;
    }

    public final void setDraft(TextView textView, String draft) {
        String string = textView.getContext().getString(R$string.session_draft);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(textView.getContext(), R$color.color_draft)), 0, spannableString.length(), 17);
        spannableStringBuilder.append((CharSequence) spannableString);
        spannableStringBuilder.append((CharSequence) draft);
        ExpressionManagerKt.setExpressionText(textView, spannableStringBuilder);
    }
}
