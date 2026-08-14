package com.tmall.campus.messager.system;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.dingpaas.aim.AIMMsgContent;
import com.alibaba.dingpaas.aim.AIMMsgCustomContent;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.system.SystemMessageAdapter;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.utils.DeviceUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SystemMessageAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0004\u0014\u0015\u0016\u0017B\u0005¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014J&\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010\u000e\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0014¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/messager/system/SystemMessageAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/messager/system/SystemMessageInfo;", "Lcom/tmall/campus/messager/system/SystemMessageAdapter$BaseChatViewHolder;", "()V", "getItemViewType", "", "position", "list", "", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "BaseChatViewHolder", "Companion", "SystemHolder", "UnknownViewHolder", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SystemMessageAdapter extends BaseQuickAdapter<SystemMessageInfo, BaseChatViewHolder> {
    public SystemMessageAdapter() {
        super(null, 1, null);
    }

    /* JADX INFO: compiled from: SystemMessageAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0096\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/messager/system/SystemMessageAdapter$BaseChatViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/messager/system/SystemMessageAdapter;Landroid/view/View;)V", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/system/SystemMessageInfo;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public class BaseChatViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ SystemMessageAdapter this$0;

        public void refresh(@NotNull SystemMessageInfo itemInfo) {
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseChatViewHolder(@NotNull SystemMessageAdapter systemMessageAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = systemMessageAdapter;
        }
    }

    /* JADX INFO: compiled from: SystemMessageAdapter.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\tR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0015\u0010\tR\u001b\u0010\u0017\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001c\u0010\u0012R\u001b\u0010\u001e\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u000b\u001a\u0004\b\u001f\u0010\t¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/messager/system/SystemMessageAdapter$SystemHolder;", "Lcom/tmall/campus/messager/system/SystemMessageAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/system/SystemMessageAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/system/SystemMessageAdapter;Landroid/view/View;)V", "actionTv", "Landroid/widget/TextView;", "getActionTv", "()Landroid/widget/TextView;", "actionTv$delegate", "Lkotlin/Lazy;", "chatTimeTv", "getChatTimeTv", "chatTimeTv$delegate", "contentIv", "Landroid/widget/ImageView;", "getContentIv", "()Landroid/widget/ImageView;", "contentIv$delegate", "contentTv", "getContentTv", "contentTv$delegate", "divider", "getDivider", "()Landroid/view/View;", "divider$delegate", "ivHeader", "getIvHeader", "ivHeader$delegate", "tvHeader", "getTvHeader", "tvHeader$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/system/SystemMessageInfo;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nSystemMessageAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemMessageAdapter.kt\ncom/tmall/campus/messager/system/SystemMessageAdapter$SystemHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
    public final class SystemHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: actionTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy actionTv;

        /* JADX INFO: renamed from: chatTimeTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy chatTimeTv;

        /* JADX INFO: renamed from: contentIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy contentIv;

        /* JADX INFO: renamed from: contentTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy contentTv;

        /* JADX INFO: renamed from: divider$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy divider;

        /* JADX INFO: renamed from: ivHeader$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivHeader;
        public final /* synthetic */ SystemMessageAdapter this$0;

        /* JADX INFO: renamed from: tvHeader$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvHeader;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SystemHolder(@NotNull SystemMessageAdapter systemMessageAdapter, View view) {
            super(systemMessageAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = systemMessageAdapter;
            this.chatTimeTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.system.SystemMessageAdapter$SystemHolder$chatTimeTv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.chat_time_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.contentTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.system.SystemMessageAdapter$SystemHolder$contentTv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.content_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.contentIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.system.SystemMessageAdapter$SystemHolder$contentIv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.content_iv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.actionTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.system.SystemMessageAdapter$SystemHolder$actionTv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.action_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.ivHeader = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.system.SystemMessageAdapter$SystemHolder$ivHeader$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_header);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.tvHeader = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.system.SystemMessageAdapter$SystemHolder$tvHeader$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_header);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.divider = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.system.SystemMessageAdapter$SystemHolder$divider$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final View invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.divider);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return viewFindViewById;
                }
            });
        }

        private final TextView getChatTimeTv() {
            return (TextView) this.chatTimeTv.getValue();
        }

        private final TextView getContentTv() {
            return (TextView) this.contentTv.getValue();
        }

        private final ImageView getContentIv() {
            return (ImageView) this.contentIv.getValue();
        }

        public final TextView getActionTv() {
            return (TextView) this.actionTv.getValue();
        }

        private final ImageView getIvHeader() {
            return (ImageView) this.ivHeader.getValue();
        }

        public final TextView getTvHeader() {
            return (TextView) this.tvHeader.getValue();
        }

        private final View getDivider() {
            return (View) this.divider.getValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00e4  */
        @Override // com.tmall.campus.messager.system.SystemMessageAdapter.BaseChatViewHolder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void refresh(@NotNull final SystemMessageInfo itemInfo) {
            Unit unit;
            Unit unit2;
            Unit unit3;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            getContentTv().setText(itemInfo.getMessage());
            String imageUrl = itemInfo.getImageUrl();
            Unit unit4 = null;
            if (imageUrl == null) {
                unit = null;
            } else {
                String str = imageUrl.length() > 0 ? imageUrl : null;
                if (str != null) {
                    ImageViewExtensionsKt.load(getContentIv(), str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    ViewExtensionsKt.visible(getContentIv());
                    unit = Unit.INSTANCE;
                }
            }
            if (unit == null) {
                ViewExtensionsKt.gone(getContentIv());
            }
            String timeStr = itemInfo.getTimeStr();
            if (timeStr == null) {
                unit2 = null;
            } else {
                if (timeStr.length() <= 0) {
                    timeStr = null;
                }
                if (timeStr != null) {
                    getChatTimeTv().setText(itemInfo.getTimeStr());
                    ViewExtensionsKt.visible(getChatTimeTv());
                    unit2 = Unit.INSTANCE;
                }
            }
            if (unit2 == null) {
                ViewExtensionsKt.gone(getChatTimeTv());
            }
            String actionText = itemInfo.getActionText();
            if (actionText == null) {
                ViewExtensionsKt.gone(getActionTv());
                ViewExtensionsKt.invisible(getDivider());
            } else {
                if (actionText.length() <= 0) {
                    actionText = null;
                }
                if (actionText != null) {
                    final SystemMessageAdapter systemMessageAdapter = this.this$0;
                    getActionTv().setText(actionText);
                    ViewExtensionsKt.visible(getActionTv());
                    ViewExtensionsKt.visible(getDivider());
                    getActionTv().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.system.SystemMessageAdapter$SystemHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            SystemMessageAdapter.SystemHolder.refresh$lambda$8$lambda$7(itemInfo, systemMessageAdapter, view);
                        }
                    });
                }
            }
            String icon = itemInfo.getIcon();
            if (icon == null) {
                unit3 = null;
            } else {
                String str2 = icon.length() > 0 ? icon : null;
                if (str2 != null) {
                    ImageViewExtensionsKt.load(getIvHeader(), str2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    ViewExtensionsKt.visible(getIvHeader());
                    unit3 = Unit.INSTANCE;
                }
            }
            if (unit3 == null) {
                ViewExtensionsKt.gone(getIvHeader());
            }
            String title = itemInfo.getTitle();
            if (title != null) {
                if (title.length() <= 0) {
                    title = null;
                }
                if (title != null) {
                    getTvHeader().setText(title);
                    ViewExtensionsKt.visible(getTvHeader());
                    unit4 = Unit.INSTANCE;
                }
            }
            if (unit4 == null) {
                ViewExtensionsKt.gone(getTvHeader());
            }
        }

        public static final void refresh$lambda$8$lambda$7(SystemMessageInfo itemInfo, SystemMessageAdapter this$0, View view) {
            Intrinsics.checkNotNullParameter(itemInfo, "$itemInfo");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            String actionUrl = itemInfo.getActionUrl();
            if (actionUrl != null) {
                if (actionUrl.length() <= 0) {
                    actionUrl = null;
                }
                if (actionUrl != null) {
                    INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                    if (iNavigator != null) {
                        Context context = this$0.getContext();
                        Uri uri = Uri.parse(actionUrl);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        iNavigator.openPage(context, uri);
                    }
                    Logger.INSTANCE.viewClick("Page_zdzmessage_notice", BlockEnum.SYSTEM_MESSAGE_OPEN.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, itemInfo));
                }
            }
        }
    }

    /* JADX INFO: compiled from: SystemMessageAdapter.kt */
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/messager/system/SystemMessageAdapter$UnknownViewHolder;", "Lcom/tmall/campus/messager/system/SystemMessageAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/system/SystemMessageAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/system/SystemMessageAdapter;Landroid/view/View;)V", "chatTimeTv", "Landroid/widget/TextView;", "getChatTimeTv", "()Landroid/widget/TextView;", "chatTimeTv$delegate", "Lkotlin/Lazy;", "contentContainer", "getContentContainer", "()Landroid/view/View;", "contentContainer$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/system/SystemMessageInfo;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nSystemMessageAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemMessageAdapter.kt\ncom/tmall/campus/messager/system/SystemMessageAdapter$UnknownViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
    public final class UnknownViewHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: chatTimeTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy chatTimeTv;

        /* JADX INFO: renamed from: contentContainer$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy contentContainer;
        public final /* synthetic */ SystemMessageAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownViewHolder(@NotNull SystemMessageAdapter systemMessageAdapter, View view) {
            super(systemMessageAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = systemMessageAdapter;
            this.chatTimeTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.system.SystemMessageAdapter$UnknownViewHolder$chatTimeTv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.chat_time_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.contentContainer = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.system.SystemMessageAdapter$UnknownViewHolder$contentContainer$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final View invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.content_container);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return viewFindViewById;
                }
            });
        }

        private final TextView getChatTimeTv() {
            return (TextView) this.chatTimeTv.getValue();
        }

        private final View getContentContainer() {
            return (View) this.contentContainer.getValue();
        }

        @Override // com.tmall.campus.messager.system.SystemMessageAdapter.BaseChatViewHolder
        public void refresh(@NotNull SystemMessageInfo itemInfo) {
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo);
            String timeStr = itemInfo.getTimeStr();
            Unit unit = null;
            if (timeStr != null) {
                if (timeStr.length() <= 0) {
                    timeStr = null;
                }
                if (timeStr != null) {
                    getChatTimeTv().setText(itemInfo.getTimeStr());
                    ViewExtensionsKt.visible(getChatTimeTv());
                    unit = Unit.INSTANCE;
                }
            }
            if (unit == null) {
                ViewExtensionsKt.gone(getChatTimeTv());
            }
            getContentContainer().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.system.SystemMessageAdapter$UnknownViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SystemMessageAdapter.UnknownViewHolder.refresh$lambda$2(view);
                }
            });
        }

        public static final void refresh$lambda$2(View view) {
            DeviceUtils.goToAppMarket$default(DeviceUtils.INSTANCE, null, null, 3, null);
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public int getItemViewType(int position, @NotNull List<? extends SystemMessageInfo> list) {
        AIMMsgCustomContent aIMMsgCustomContent;
        Intrinsics.checkNotNullParameter(list, "list");
        SystemMessageInfo item = getItem(position);
        if (item == null) {
            return 0;
        }
        AIMMsgContent aIMMsgContent = item.getOrigin().content;
        Integer numValueOf = (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null) ? null : Integer.valueOf(aIMMsgCustomContent.type);
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public BaseChatViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 101) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_message_system, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new SystemHolder(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_message_system_unkown, parent, false);
        Intrinsics.checkNotNull(viewInflate2);
        return new UnknownViewHolder(this, viewInflate2);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull BaseChatViewHolder holder, int position, @Nullable SystemMessageInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SystemMessageInfo item2 = getItem(position);
        if (item2 == null) {
            return;
        }
        holder.refresh(item2);
    }
}
