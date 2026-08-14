package com.tmall.campus.p1499ui.widget.community;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.ali.user.mobile.app.constant.UTConstant;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.export.media.CommandID;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.enums.CommunitySourceType;
import com.tmall.campus.p1499ui.util.PostImageUrlUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.player.VideoPlayerView;
import com.tmall.campus.utils.DeviceUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostPhotoAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u001a\u0018\u0000 U2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002UVB\u0007¢\u0006\u0004\bS\u0010TJ\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\u00020\u00102\n\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\u00102\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b)\u0010(J\u001d\u0010*\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b*\u0010(J\u001b\u0010+\u001a\u00020\u00102\n\u0010\u0018\u001a\u00060\u0002R\u00020\u0000H\u0016¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u00020\u00102\n\u0010\u0018\u001a\u00060\u0002R\u00020\u0000H\u0016¢\u0006\u0004\b-\u0010,J\u0017\u00100\u001a\u00020\u00032\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u00102\u0006\u0010/\u001a\u00020.2\u0006\u00102\u001a\u00020#H\u0002¢\u0006\u0004\b3\u00104J'\u00108\u001a\u00020\u00102\u0006\u0010/\u001a\u00020.2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020#H\u0002¢\u0006\u0004\b8\u00109J\u001b\u0010:\u001a\u00020\u00102\n\u0010\u0018\u001a\u00060\u0002R\u00020\u0000H\u0002¢\u0006\u0004\b:\u0010,J\u0017\u0010;\u001a\u00020\u00072\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b;\u0010<R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010>R0\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010 R\u0014\u0010D\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010F\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010ER\u0014\u0010G\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010ER\u0014\u0010H\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010ER\u0014\u0010I\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010ER\u0014\u0010J\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010ER\u0014\u0010K\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010ER\u0014\u0010L\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010ER\u0014\u0010M\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010ER\u0014\u0010N\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010ER\u0014\u0010O\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010ER\u0014\u0010P\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010ER\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010QR\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010R¨\u0006W"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/PostPhotoAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/ui/widget/community/PostPhotoAdapter$ViewHolder;", "", "position", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "getVideoPlayerVisibleRatioAtPosition", "(ILandroidx/recyclerview/widget/RecyclerView;)F", "Landroid/graphics/Rect;", "getVideoPlayerRectAtPosition", "(ILandroidx/recyclerview/widget/RecyclerView;)Landroid/graphics/Rect;", "", "Lcom/tmall/campus/ui/bean/PostInfo$MediaInfo;", "data", "", "setData", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/tmall/campus/ui/widget/community/PostPhotoAdapter$ViewHolder;", "holder", "onBindViewHolder", "(Lcom/tmall/campus/ui/widget/community/PostPhotoAdapter$ViewHolder;I)V", "getItemCount", "()I", "Lkotlin/Function1;", "listener", "setOnItemPreviewPhotoClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/tmall/campus/ui/widget/community/FindPartnerSource;", "dataSource", "", "isSystemPost", CommandID.setDataSource, "(Lcom/tmall/campus/ui/widget/community/FindPartnerSource;Ljava/lang/Boolean;)V", "playVideoAtPosition", "(ILandroidx/recyclerview/widget/RecyclerView;)V", "pauseVideoAtPosition", "releaseVideoAtPosition", "onViewDetachedFromWindow", "(Lcom/tmall/campus/ui/widget/community/PostPhotoAdapter$ViewHolder;)V", "onViewRecycled", "Landroid/view/View;", "view", "calculateViewVisibleArea", "(Landroid/view/View;)I", "isLarge", "updatePlayViewWH", "(Landroid/view/View;Z)V", "", "url", "isSingleImage", "setViewWH", "(Landroid/view/View;Ljava/lang/String;Z)V", "itemClickEvent", "getAspectRatio", "(Ljava/lang/String;)F", "", "Ljava/util/List;", "onItemPreviewClickListener", "Lkotlin/jvm/functions/Function1;", "getOnItemPreviewClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemPreviewClickListener", "margin21", UTConstant.Args.UT_SUCCESS_F, "margin16", "margin33", "margin25", "margin24", "margin4", "margin58", "margin120", "margin150", "margin200", "margin213", "margin2000", "Lcom/tmall/campus/ui/widget/community/FindPartnerSource;", "Ljava/lang/Boolean;", "<init>", "()V", "Companion", "ViewHolder", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PostPhotoAdapter extends RecyclerView.Adapter<ViewHolder> {

    @Nullable
    public FindPartnerSource dataSource;

    @Nullable
    public Boolean isSystemPost;

    @Nullable
    public Function1<? super Integer, Unit> onItemPreviewClickListener;

    @NotNull
    public final List<PostInfo.MediaInfo> data = new ArrayList();
    public final float margin21 = Resource.getDimens(R$dimen.dp_21);
    public final float margin16 = Resource.getDimens(R$dimen.dp_16);
    public final float margin33 = Resource.getDimens(R$dimen.dp_33);
    public final float margin25 = Resource.getDimens(R$dimen.dp_25);
    public final float margin24 = Resource.getDimens(R$dimen.dp_24);
    public final float margin4 = Resource.getDimens(R$dimen.dp_4);
    public final float margin58 = Resource.getDimens(R$dimen.dp_58);
    public final float margin120 = Resource.getDimens(R$dimen.dp_120);
    public final float margin150 = Resource.getDimens(R$dimen.dp_150);
    public final float margin200 = Resource.getDimens(R$dimen.dp_200);
    public final float margin213 = Resource.getDimens(R$dimen.dp_213);
    public final float margin2000 = Resource.getDimens(R$dimen.dp_500) * 4;

    /* JADX INFO: compiled from: PostPhotoAdapter.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FindPartnerSource.values().length];
            try {
                iArr[FindPartnerSource.POST_DETAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: PostPhotoAdapter.kt */
    @Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u001b\u001a\u00020\u001cR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/PostPhotoAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/ui/widget/community/PostPhotoAdapter;Landroid/view/View;)V", "cardView", "Landroidx/cardview/widget/CardView;", "getCardView", "()Landroidx/cardview/widget/CardView;", "flPlayMark", "Landroid/widget/FrameLayout;", "getFlPlayMark", "()Landroid/widget/FrameLayout;", "ivPhoto", "Landroid/widget/ImageView;", "getIvPhoto", "()Landroid/widget/ImageView;", "ivPlay", "getIvPlay", "tvTime", "Landroid/widget/TextView;", "getTvTime", "()Landroid/widget/TextView;", "videoPlayer", "Lcom/tmall/campus/player/VideoPlayerView;", "getVideoPlayer", "()Lcom/tmall/campus/player/VideoPlayerView;", "getVideoPlayerVisibleRatio", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final CardView cardView;

        @NotNull
        public final FrameLayout flPlayMark;

        @NotNull
        public final ImageView ivPhoto;

        @NotNull
        public final ImageView ivPlay;
        public final /* synthetic */ PostPhotoAdapter this$0;

        @NotNull
        public final TextView tvTime;

        @NotNull
        public final VideoPlayerView videoPlayer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PostPhotoAdapter postPhotoAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = postPhotoAdapter;
            View viewFindViewById = itemView.findViewById(R$id.card_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.cardView = (CardView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.iv_photo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.ivPhoto = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.video_player);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            VideoPlayerView videoPlayerView = (VideoPlayerView) viewFindViewById3;
            this.videoPlayer = videoPlayerView;
            View viewFindViewById4 = itemView.findViewById(R$id.fl_play_mark);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.flPlayMark = (FrameLayout) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.iv_play);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.ivPlay = (ImageView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R$id.tv_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.tvTime = (TextView) viewFindViewById6;
            videoPlayerView.setCenterCropMode();
        }

        @NotNull
        public final CardView getCardView() {
            return this.cardView;
        }

        @NotNull
        public final ImageView getIvPhoto() {
            return this.ivPhoto;
        }

        @NotNull
        public final VideoPlayerView getVideoPlayer() {
            return this.videoPlayer;
        }

        @NotNull
        public final FrameLayout getFlPlayMark() {
            return this.flPlayMark;
        }

        @NotNull
        public final ImageView getIvPlay() {
            return this.ivPlay;
        }

        @NotNull
        public final TextView getTvTime() {
            return this.tvTime;
        }

        public final float getVideoPlayerVisibleRatio() {
            int width;
            if (this.videoPlayer.getVisibility() == 0 && (width = this.videoPlayer.getWidth() * this.videoPlayer.getHeight()) > 0) {
                return this.this$0.calculateViewVisibleArea(this.videoPlayer) / width;
            }
            return 0.0f;
        }
    }

    public final int calculateViewVisibleArea(View view) {
        if (!view.isShown()) {
            return 0;
        }
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            return rect.width() * rect.height();
        }
        return 0;
    }

    public final float getVideoPlayerVisibleRatioAtPosition(int position, @NotNull RecyclerView recyclerView) {
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(position)) == null) {
            return 0.0f;
        }
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder(viewFindViewByPosition);
        ViewHolder viewHolder = viewHolderFindContainingViewHolder instanceof ViewHolder ? (ViewHolder) viewHolderFindContainingViewHolder : null;
        if (viewHolder == null) {
            return 0.0f;
        }
        return viewHolder.getVideoPlayerVisibleRatio();
    }

    @Nullable
    public final Rect getVideoPlayerRectAtPosition(int position, @NotNull RecyclerView recyclerView) {
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(position)) == null) {
            return null;
        }
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder(viewFindViewByPosition);
        ViewHolder viewHolder = viewHolderFindContainingViewHolder instanceof ViewHolder ? (ViewHolder) viewHolderFindContainingViewHolder : null;
        if (viewHolder == null || viewHolder.getVideoPlayer().getVisibility() != 0) {
            return null;
        }
        Rect rect = new Rect();
        if (viewHolder.getVideoPlayer().getGlobalVisibleRect(rect)) {
            return rect;
        }
        return null;
    }

    public final void setData(@NotNull List<PostInfo.MediaInfo> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.clear();
        this.data.addAll(data);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_post_photo, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        ViewHolder viewHolder = new ViewHolder(this, viewInflate);
        itemClickEvent(viewHolder);
        return viewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, @SuppressLint({"RecyclerView"}) int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        PostInfo.MediaInfo mediaInfo = this.data.get(position);
        String imgUrl = this.dataSource == FindPartnerSource.POST_DETAIL ? mediaInfo.getImgUrl() : mediaInfo.getResizeImgUrl();
        if (imgUrl == null) {
            imgUrl = "";
        }
        if (getItemCount() == 1) {
            ViewExtensionsKt.visible(holder.getIvPhoto());
            setViewWH(holder.getCardView(), imgUrl, true);
            setViewWH(holder.getIvPhoto(), imgUrl, true);
            if (Intrinsics.areEqual(mediaInfo.getType(), CommunitySourceType.VID.getType())) {
                ViewExtensionsKt.visible(holder.getVideoPlayer());
            }
            updatePlayViewWH(holder.getIvPlay(), true);
        } else {
            ViewExtensionsKt.visible(holder.getIvPhoto());
            ViewExtensionsKt.gone(holder.getVideoPlayer());
            setViewWH(holder.getCardView(), imgUrl, false);
            setViewWH(holder.getIvPhoto(), imgUrl, false);
            updatePlayViewWH(holder.getIvPlay(), false);
        }
        String strRemoveQueryParameters = PostImageUrlUtils.INSTANCE.removeQueryParameters(imgUrl);
        if (!StringsKt__StringsJVMKt.isBlank(strRemoveQueryParameters)) {
            ImageViewExtensionsKt.load(holder.getIvPhoto(), strRemoveQueryParameters, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.bg_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            String type = mediaInfo.getType();
            if (Intrinsics.areEqual(type, CommunitySourceType.IMG.getType()) || Intrinsics.areEqual(type, CommunitySourceType.LIVE.getType())) {
                ViewExtensionsKt.gone(holder.getFlPlayMark());
                return;
            }
            if (Intrinsics.areEqual(type, CommunitySourceType.VID.getType())) {
                ViewExtensionsKt.visible(holder.getFlPlayMark());
                TextView tvTime = holder.getTvTime();
                CommunityUIUtils communityUIUtils = CommunityUIUtils.INSTANCE;
                PostInfo.VidInfo vidInfo = mediaInfo.getVidInfo();
                tvTime.setText(communityUIUtils.formatDuration(vidInfo != null ? vidInfo.getDuration() : null));
            }
        }
    }

    public final void updatePlayViewWH(View view, boolean isLarge) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) (isLarge ? this.margin25 : this.margin16);
        layoutParams.height = (int) (isLarge ? this.margin33 : this.margin21);
        view.setLayoutParams(layoutParams);
    }

    public final void setViewWH(View view, String url, boolean isSingleImage) {
        float f;
        float f2;
        if (isSingleImage) {
            if (Intrinsics.areEqual(this.isSystemPost, Boolean.TRUE)) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int screenW = (int) ((((this.dataSource == FindPartnerSource.POST_DETAIL ? DeviceUtils.INSTANCE.getScreenW() : DeviceUtils.INSTANCE.getScreenW() - this.margin58) - this.margin24) - (this.margin4 * 2)) / 3);
                layoutParams.width = screenW;
                layoutParams.height = screenW;
                view.setLayoutParams(layoutParams);
                return;
            }
            float aspectRatio = getAspectRatio(url);
            FindPartnerSource findPartnerSource = this.dataSource;
            if (findPartnerSource != null && WhenMappings.$EnumSwitchMapping$0[findPartnerSource.ordinal()] == 1) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                int screenW2 = (int) (DeviceUtils.INSTANCE.getScreenW() - this.margin24);
                float f3 = screenW2 / aspectRatio;
                layoutParams2.width = screenW2;
                float f4 = this.margin2000;
                layoutParams2.height = f3 > f4 ? (int) f4 : (int) f3;
                view.setLayoutParams(layoutParams2);
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            float f5 = this.margin200;
            if (aspectRatio > 1.0f) {
                f2 = this.margin150;
            } else if (aspectRatio <= 0.5625f) {
                f5 = this.margin120;
                f2 = this.margin213;
            } else {
                f2 = f5;
            }
            layoutParams3.width = (int) f5;
            layoutParams3.height = (int) f2;
            view.setLayoutParams(layoutParams3);
            return;
        }
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        float screenW3 = (this.dataSource == FindPartnerSource.POST_DETAIL ? DeviceUtils.INSTANCE.getScreenW() : DeviceUtils.INSTANCE.getScreenW() - this.margin58) - this.margin24;
        float f6 = 2;
        float itemCount = 3;
        float f7 = (screenW3 - (this.margin4 * f6)) / itemCount;
        try {
            if (getItemCount() == 2) {
                f = screenW3 - this.margin4;
                itemCount = getItemCount();
            } else {
                f = screenW3 - (this.margin4 * f6);
            }
            f7 = f / itemCount;
        } catch (Exception unused) {
        }
        int i = (int) f7;
        layoutParams4.width = i;
        layoutParams4.height = i;
        view.setLayoutParams(layoutParams4);
    }

    public final void itemClickEvent(final ViewHolder holder) {
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.community.PostPhotoAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PostPhotoAdapter.itemClickEvent$lambda$0(this.f$0, holder, view);
            }
        });
    }

    public static final void itemClickEvent$lambda$0(PostPhotoAdapter this$0, ViewHolder holder, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(holder, "$holder");
        Function1<? super Integer, Unit> function1 = this$0.onItemPreviewClickListener;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(holder.getAdapterPosition()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public final void setOnItemPreviewPhotoClickListener(@Nullable Function1<? super Integer, Unit> listener) {
        this.onItemPreviewClickListener = listener;
    }

    public final void setDataSource(@NotNull FindPartnerSource dataSource, @Nullable Boolean isSystemPost) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.dataSource = dataSource;
        if (isSystemPost == null) {
            isSystemPost = Boolean.FALSE;
        }
        this.isSystemPost = isSystemPost;
    }

    public final float getAspectRatio(String url) {
        try {
            Uri uri = Uri.parse(url);
            String queryParameter = uri.getQueryParameter("tmxy_width");
            Float floatOrNull = queryParameter != null ? StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(queryParameter) : null;
            String queryParameter2 = uri.getQueryParameter("tmxy_height");
            Float floatOrNull2 = queryParameter2 != null ? StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(queryParameter2) : null;
            if (floatOrNull != null && floatOrNull2 != null && !Intrinsics.areEqual(floatOrNull2, 0.0f)) {
                return floatOrNull.floatValue() / floatOrNull2.floatValue();
            }
            return 1.0f;
        } catch (Exception e) {
            e.printStackTrace();
            return 1.0f;
        }
    }

    public final void playVideoAtPosition(int position, @NotNull RecyclerView recyclerView) {
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(position)) == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder(viewFindViewByPosition);
        final ViewHolder viewHolder = viewHolderFindContainingViewHolder instanceof ViewHolder ? (ViewHolder) viewHolderFindContainingViewHolder : null;
        if (viewHolder == null || viewHolder.getVideoPlayer().isPlaying() || viewHolder.getVideoPlayer().getVisibility() != 0) {
            return;
        }
        viewHolder.getVideoPlayer().startPlay(this.data.get(position).getVidUrl(), true, true, false, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.community.PostPhotoAdapter.playVideoAtPosition.1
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
                ViewExtensionsKt.gone(viewHolder.getIvPhoto());
                ViewExtensionsKt.gone(viewHolder.getFlPlayMark());
            }
        });
    }

    public final void pauseVideoAtPosition(int position, @NotNull RecyclerView recyclerView) {
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(position)) == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder(viewFindViewByPosition);
        ViewHolder viewHolder = viewHolderFindContainingViewHolder instanceof ViewHolder ? (ViewHolder) viewHolderFindContainingViewHolder : null;
        if (viewHolder != null && viewHolder.getVideoPlayer().getVisibility() == 0) {
            viewHolder.getVideoPlayer().pause();
            ViewExtensionsKt.visible(viewHolder.getIvPhoto());
            ViewExtensionsKt.visible(viewHolder.getFlPlayMark());
        }
    }

    public final void releaseVideoAtPosition(int position, @NotNull RecyclerView recyclerView) {
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(position)) == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder = recyclerView.findContainingViewHolder(viewFindViewByPosition);
        ViewHolder viewHolder = viewHolderFindContainingViewHolder instanceof ViewHolder ? (ViewHolder) viewHolderFindContainingViewHolder : null;
        if (viewHolder != null && viewHolder.getVideoPlayer().getVisibility() == 0) {
            viewHolder.getVideoPlayer().detach();
            ViewExtensionsKt.visible(viewHolder.getIvPhoto());
            ViewExtensionsKt.visible(viewHolder.getFlPlayMark());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NotNull ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.getVideoPlayer().detach();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NotNull ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.getVideoPlayer().detach();
    }
}
