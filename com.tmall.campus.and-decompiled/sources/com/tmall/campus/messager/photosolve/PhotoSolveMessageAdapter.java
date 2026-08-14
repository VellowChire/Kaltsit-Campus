package com.tmall.campus.messager.photosolve;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.messager.R$drawable;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.R$string;
import com.tmall.campus.messager.photosolve.bean.MessageStatus;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveMessage;
import com.tmall.campus.messager.photosolve.bean.Role;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.LatexParseView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoSolveMessageAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0005\u001c\u001d\u001e\u001f B\u0005¢\u0006\u0002\u0010\u0004J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014J\"\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0014J \u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000fH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/PhotoSolveMessageAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "()V", "aiName", "", "avatarUrl", "sampleList", "", "getSampleList", "()Ljava/util/List;", "setSampleList", "(Ljava/util/List;)V", "getItemViewType", "", "position", "list", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "AnswerViewHolder", "Companion", "EmptyViewHolder", "ImageViewHolder", "QuestionViewHolder", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PhotoSolveMessageAdapter extends BaseQuickAdapter<PhotoSolveMessage, RecyclerView.ViewHolder> {

    @NotNull
    public final String aiName;

    @NotNull
    public final String avatarUrl;

    @NotNull
    public List<String> sampleList;

    public PhotoSolveMessageAdapter() {
        super(null, 1, null);
        this.avatarUrl = ConfigUtils.readStringConfig("ai_answer_avatar", "");
        this.aiName = ConfigUtils.readStringConfig("ai_answer_name", Resource.getString(R$string.ai_name));
        this.sampleList = CollectionsKt__CollectionsKt.emptyList();
    }

    @NotNull
    public final List<String> getSampleList() {
        return this.sampleList;
    }

    public final void setSampleList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sampleList = list;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_photo_solve_empty, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new EmptyViewHolder(viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_photo_solve_image, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new ImageViewHolder(viewInflate2);
        }
        if (viewType == 2) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_photo_solve_question, parent, false);
            Intrinsics.checkNotNull(viewInflate3);
            return new QuestionViewHolder(viewInflate3);
        }
        View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_photo_solve_answer, parent, false);
        Intrinsics.checkNotNull(viewInflate4);
        return new AnswerViewHolder(this, viewInflate4);
    }

    /* JADX INFO: compiled from: PhotoSolveMessageAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/PhotoSolveMessageAdapter$EmptyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class EmptyViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmptyViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    /* JADX INFO: compiled from: PhotoSolveMessageAdapter.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/PhotoSolveMessageAdapter$ImageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "iv", "Landroid/widget/ImageView;", "getIv", "()Landroid/widget/ImageView;", "iv$delegate", "Lkotlin/Lazy;", "maxImageSide", "", "minSquareImageSide", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class ImageViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: iv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy iv;
        public final float maxImageSide;
        public final float minSquareImageSide;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.maxImageSide = Resource.getDimens(R$dimen.dp_250);
            this.minSquareImageSide = Resource.getDimens(R$dimen.dp_45);
            this.iv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveMessageAdapter$ImageViewHolder$iv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.f71501iv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
        }

        private final ImageView getIv() {
            return (ImageView) this.iv.getValue();
        }

        public final void refresh(@NotNull PhotoSolveMessage itemInfo) {
            float f;
            BitmapTransformation centerCrop;
            float f2;
            String str;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            try {
                float fIntValue = itemInfo.getWidth() != null ? r0.intValue() : this.maxImageSide;
                float fIntValue2 = itemInfo.getHeight() != null ? r1.intValue() : this.minSquareImageSide;
                if (fIntValue <= fIntValue2 || fIntValue2 <= 0.0f) {
                    if (fIntValue > fIntValue2 || fIntValue > 0.0f) {
                        f = this.maxImageSide;
                        centerCrop = new CenterCrop();
                    } else {
                        f = this.maxImageSide;
                        centerCrop = new CenterCrop();
                    }
                    f2 = f;
                } else {
                    float f3 = fIntValue2 / fIntValue;
                    f = this.maxImageSide;
                    f2 = f3 * f;
                    centerCrop = new CenterInside();
                }
                BitmapTransformation bitmapTransformation = centerCrop;
                ViewGroup.LayoutParams layoutParams = getIv().getLayoutParams();
                layoutParams.width = (int) f;
                layoutParams.height = (int) f2;
                getIv().setLayoutParams(layoutParams);
                ImageView iv = getIv();
                String localImagePath = itemInfo.getLocalImagePath();
                if (localImagePath == null) {
                    String image = itemInfo.getImage();
                    if (image == null) {
                        return;
                    } else {
                        str = image;
                    }
                } else {
                    str = localImagePath;
                }
                ImageViewExtensionsKt.load(iv, str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : bitmapTransformation, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: PhotoSolveMessageAdapter.kt */
    @Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0016\u0010\u0013R\u001b\u0010\u0018\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/PhotoSolveMessageAdapter$AnswerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/photosolve/PhotoSolveMessageAdapter;Landroid/view/View;)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "ivAvatar$delegate", "Lkotlin/Lazy;", "parseView", "Lcom/tmall/campus/ui/widget/LatexParseView;", "getParseView", "()Lcom/tmall/campus/ui/widget/LatexParseView;", "parseView$delegate", "tvReAsk", "Landroid/widget/TextView;", "getTvReAsk", "()Landroid/widget/TextView;", "tvReAsk$delegate", "tvThink", "getTvThink", "tvThink$delegate", "tvThinking", "getTvThinking", "tvThinking$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class AnswerViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: ivAvatar$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivAvatar;

        /* JADX INFO: renamed from: parseView$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy parseView;
        public final /* synthetic */ PhotoSolveMessageAdapter this$0;

        /* JADX INFO: renamed from: tvReAsk$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvReAsk;

        /* JADX INFO: renamed from: tvThink$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvThink;

        /* JADX INFO: renamed from: tvThinking$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvThinking;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnswerViewHolder(@NotNull PhotoSolveMessageAdapter photoSolveMessageAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = photoSolveMessageAdapter;
            this.parseView = LazyKt__LazyJVMKt.lazy(new Function0<LatexParseView>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveMessageAdapter$AnswerViewHolder$parseView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final LatexParseView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.parse_view);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (LatexParseView) viewFindViewById;
                }
            });
            this.tvReAsk = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveMessageAdapter$AnswerViewHolder$tvReAsk$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_re_ask);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvThinking = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveMessageAdapter$AnswerViewHolder$tvThinking$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_thinking);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvThink = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveMessageAdapter$AnswerViewHolder$tvThink$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_think);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.ivAvatar = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveMessageAdapter$AnswerViewHolder$ivAvatar$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_avatar);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
        }

        public final LatexParseView getParseView() {
            return (LatexParseView) this.parseView.getValue();
        }

        public final TextView getTvReAsk() {
            return (TextView) this.tvReAsk.getValue();
        }

        public final TextView getTvThinking() {
            return (TextView) this.tvThinking.getValue();
        }

        public final TextView getTvThink() {
            return (TextView) this.tvThink.getValue();
        }

        private final ImageView getIvAvatar() {
            return (ImageView) this.ivAvatar.getValue();
        }

        public final void refresh(@NotNull PhotoSolveMessage itemInfo) {
            String content;
            String content2;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            if (this.this$0.avatarUrl.length() > 0) {
                ImageViewExtensionsKt.load(getIvAvatar(), this.this$0.avatarUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } else {
                getIvAvatar().setImageResource(R$drawable.ic_deepseek);
            }
            getTvThink().setText(this.this$0.aiName);
            String content3 = itemInfo.getContent();
            if (content3 == null || StringsKt__StringsJVMKt.isBlank(content3)) {
                ViewExtensionsKt.gone(getParseView());
                ViewExtensionsKt.visible(getTvThinking());
                if (itemInfo.getStatus() == MessageStatus.FAIL) {
                    getTvThinking().setText(Resource.getString(R$string.solve_fail, this.this$0.aiName));
                } else {
                    getTvThinking().setText(Resource.getString(R$string.solve_in_thinking));
                }
            } else {
                ViewExtensionsKt.visible(getParseView());
                ViewExtensionsKt.gone(getTvThinking());
            }
            LatexParseView parseView = getParseView();
            String content4 = itemInfo.getContent();
            if (content4 == null) {
                return;
            }
            parseView.parse(content4);
            if ((itemInfo.getStatus() == MessageStatus.DONE || itemInfo.getStatus() == MessageStatus.FAIL) && (content = itemInfo.getContent()) != null && !StringsKt__StringsJVMKt.isBlank(content) && (content2 = itemInfo.getContent()) != null && !StringsKt__StringsJVMKt.startsWith$default(content2, Resource.getString(R$string.cant_save_prefix), false, 2, null) && (!this.this$0.getSampleList().isEmpty())) {
                ViewExtensionsKt.visible(getTvReAsk());
                getTvReAsk().setText((CharSequence) CollectionsKt___CollectionsKt.random(this.this$0.getSampleList(), Random.INSTANCE));
            } else {
                ViewExtensionsKt.gone(getTvReAsk());
            }
        }
    }

    /* JADX INFO: compiled from: PhotoSolveMessageAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/PhotoSolveMessageAdapter$QuestionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "tv", "Landroid/widget/TextView;", "getTv", "()Landroid/widget/TextView;", "tv$delegate", "Lkotlin/Lazy;", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class QuestionViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: tv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QuestionViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.tv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveMessageAdapter$QuestionViewHolder$tv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.f71503tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
        }

        private final TextView getTv() {
            return (TextView) this.tv.getValue();
        }

        public final void refresh(@NotNull PhotoSolveMessage itemInfo) {
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            getTv().setText(itemInfo.getContent());
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position, @Nullable PhotoSolveMessage item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        PhotoSolveMessage item2 = getItem(position);
        if (item2 == null) {
            return;
        }
        if (holder instanceof ImageViewHolder) {
            ((ImageViewHolder) holder).refresh(item2);
        } else if (holder instanceof AnswerViewHolder) {
            ((AnswerViewHolder) holder).refresh(item2);
        } else if (holder instanceof QuestionViewHolder) {
            ((QuestionViewHolder) holder).refresh(item2);
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public int getItemViewType(int position, @NotNull List<? extends PhotoSolveMessage> list) {
        String content;
        String localImagePath;
        String image;
        Integer width;
        Integer height;
        Intrinsics.checkNotNullParameter(list, "list");
        PhotoSolveMessage item = getItem(position);
        if (Intrinsics.areEqual(item != null ? item.getRole() : null, Role.EMPTY.getValue())) {
            return 0;
        }
        if (item != null && item.isQuestion() && ((((localImagePath = item.getLocalImagePath()) != null && localImagePath.length() > 0) || ((image = item.getImage()) != null && image.length() > 0)) && (width = item.getWidth()) != null && width.intValue() > 0 && (height = item.getHeight()) != null && height.intValue() > 0)) {
            return 1;
        }
        if ((item == null || !item.isQuestion() || (content = item.getContent()) == null || content.length() <= 0) && item != null && item.isAnswer()) {
            return position + 3;
        }
        return 2;
    }
}
