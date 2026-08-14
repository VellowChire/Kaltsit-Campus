package com.tmall.campus.community.post.adapter;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.entity.LocalMedia;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.community.p1487ui.PostMediaDetailFragment;
import com.tmall.campus.community.post.PublishType;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.community.CommunityUIUtils;
import com.tmall.campus.photoselector.MediaFile;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.video.VideoUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: SelectPicAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\f\u0018\u0000 O2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003POQB\u001f\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010,\u001a\u00020\n\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\bM\u0010NJ\u001d\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\bJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u000b\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010%R\u0017\u0010(\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010,\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010\fR\u0017\u0010/\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\"\u00103\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u00107R>\u00109\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040F8\u0006¢\u0006\f\n\u0004\b\u0005\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u00104R\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020\n0F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010GR\u0014\u0010L\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u00104¨\u0006R"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/SelectPicAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lcom/tmall/campus/photoselector/MediaFile;", "data", "", "addData", "(Ljava/util/List;)V", "setData", "", "isPicWHInvalid", "()Z", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemViewType", "(I)I", "getItemCount", "()I", "", FileProvider.ATTR_PATH, "(Ljava/lang/String;)Z", "isMaxDefaultSize", "Landroidx/cardview/widget/CardView;", "cardView", "setRootLayoutParams", "(Landroidx/cardview/widget/CardView;)V", "mediaFile", "isImageFile", "(Lcom/tmall/campus/photoselector/MediaFile;)Z", "isVideoFile", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "isNormalPost", "Z", "Lcom/tmall/campus/community/post/PublishType;", "publishType", "Lcom/tmall/campus/community/post/PublishType;", "getPublishType", "()Lcom/tmall/campus/community/post/PublishType;", "videoNum", "I", "getVideoNum", "setVideoNum", "(I)V", "Lkotlin/Function2;", "onItemSizeChanged", "Lkotlin/jvm/functions/Function2;", "getOnItemSizeChanged", "()Lkotlin/jvm/functions/Function2;", "setOnItemSizeChanged", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function0;", "onAddItemClicked", "Lkotlin/jvm/functions/Function0;", "getOnAddItemClicked", "()Lkotlin/jvm/functions/Function0;", "setOnAddItemClicked", "(Lkotlin/jvm/functions/Function0;)V", "", "Ljava/util/List;", "getData", "()Ljava/util/List;", "maxSize", "invalidList", "maxVideoNum", "<init>", "(Landroid/content/Context;ZLcom/tmall/campus/community/post/PublishType;)V", "Companion", "AddViewHolder", "PicViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectPicAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectPicAdapter.kt\ncom/tmall/campus/community/post/adapter/SelectPicAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,265:1\n1855#2,2:266\n1855#2,2:268\n*S KotlinDebug\n*F\n+ 1 SelectPicAdapter.kt\ncom/tmall/campus/community/post/adapter/SelectPicAdapter\n*L\n54#1:266,2\n76#1:268,2\n*E\n"})
public final class SelectPicAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    @NotNull
    public final Context context;

    @NotNull
    public final List<MediaFile> data;

    @NotNull
    public List<Boolean> invalidList;
    public final boolean isNormalPost;
    public int maxSize;
    public final int maxVideoNum;

    @Nullable
    public Function0<Unit> onAddItemClicked;

    @Nullable
    public Function2<? super Integer, ? super List<MediaFile>, Unit> onItemSizeChanged;

    @NotNull
    public final PublishType publishType;
    public int videoNum;

    /* JADX INFO: compiled from: SelectPicAdapter.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PublishType.values().length];
            try {
                iArr[PublishType.SECOND_HAND_TRADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SelectPicAdapter(@NotNull Context context, boolean z, @NotNull PublishType publishType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishType, "publishType");
        this.context = context;
        this.isNormalPost = z;
        this.publishType = publishType;
        this.data = new ArrayList();
        this.maxSize = 9;
        this.invalidList = new ArrayList();
        this.maxVideoNum = ConfigUtils.readIntConfig("post_max_video_num", 3);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final PublishType getPublishType() {
        return this.publishType;
    }

    /* JADX INFO: renamed from: isNormalPost, reason: from getter */
    public final boolean getIsNormalPost() {
        return this.isNormalPost;
    }

    public final int getVideoNum() {
        return this.videoNum;
    }

    public final void setVideoNum(int i) {
        this.videoNum = i;
    }

    @Nullable
    public final Function2<Integer, List<MediaFile>, Unit> getOnItemSizeChanged() {
        return this.onItemSizeChanged;
    }

    public final void setOnItemSizeChanged(@Nullable Function2<? super Integer, ? super List<MediaFile>, Unit> function2) {
        this.onItemSizeChanged = function2;
    }

    @Nullable
    public final Function0<Unit> getOnAddItemClicked() {
        return this.onAddItemClicked;
    }

    public final void setOnAddItemClicked(@Nullable Function0<Unit> function0) {
        this.onAddItemClicked = function0;
    }

    @NotNull
    public final List<MediaFile> getData() {
        return this.data;
    }

    public final void addData(@Nullable List<MediaFile> data) {
        if (data == null) {
            return;
        }
        int size = this.data.size();
        int i = 0;
        for (MediaFile mediaFile : data) {
            if (Intrinsics.areEqual(mediaFile.getMimeType(), "video")) {
                int i2 = this.videoNum;
                int i3 = this.maxVideoNum;
                if (i2 >= i3) {
                    ToastUtils.showToast$default(Resource.getString(R$string.publish_max_video_num_tip, String.valueOf(i3)), 0, 2, null);
                } else {
                    this.videoNum = i2 + 1;
                    i++;
                    this.data.add(mediaFile);
                }
            } else {
                i++;
                this.data.add(mediaFile);
            }
        }
        notifyItemRangeChanged(size, i);
        if (isMaxDefaultSize()) {
            notifyDataSetChanged();
        }
    }

    public final void setData(@Nullable List<MediaFile> data) {
        if (data == null) {
            return;
        }
        this.data.clear();
        this.invalidList.clear();
        for (MediaFile mediaFile : data) {
            if (Intrinsics.areEqual(mediaFile.getMimeType(), "video")) {
                int i = this.videoNum;
                int i2 = this.maxVideoNum;
                if (i >= i2) {
                    ToastUtils.showToast$default(Resource.getString(R$string.publish_max_video_num_tip, String.valueOf(i2)), 0, 2, null);
                } else {
                    this.videoNum = i + 1;
                    this.data.add(mediaFile);
                }
            } else {
                this.data.add(mediaFile);
            }
        }
        notifyDataSetChanged();
    }

    public final boolean isPicWHInvalid() {
        return this.invalidList.contains(Boolean.TRUE);
    }

    /* JADX INFO: compiled from: SelectPicAdapter.kt */
    @Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u001a\u0010\u0016\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0007*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0007*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/SelectPicAdapter$PicViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/adapter/SelectPicAdapter;Landroid/view/View;)V", "clDelete", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kotlin.jvm.PlatformType", "cvPic", "Landroidx/cardview/widget/CardView;", "groupVideo", "Landroidx/constraintlayout/widget/Group;", "groupWarning", "ivBgDelete", "Landroid/widget/ImageView;", "ivPic", "tvVideoDuration", "Landroid/widget/TextView;", "bindView", "", "position", "", "checkWHValid", "mediaFile", "Lcom/tmall/campus/photoselector/MediaFile;", "showPic", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nSelectPicAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectPicAdapter.kt\ncom/tmall/campus/community/post/adapter/SelectPicAdapter$PicViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,265:1\n1#2:266\n*E\n"})
    public final class PicViewHolder extends RecyclerView.ViewHolder {
        public final ConstraintLayout clDelete;
        public final CardView cvPic;
        public final Group groupVideo;
        public final Group groupWarning;
        public final ImageView ivBgDelete;
        public final ImageView ivPic;
        public final /* synthetic */ SelectPicAdapter this$0;
        public final TextView tvVideoDuration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PicViewHolder(@NotNull final SelectPicAdapter selectPicAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = selectPicAdapter;
            this.cvPic = (CardView) itemView.findViewById(R$id.cv_pic);
            this.ivPic = (ImageView) itemView.findViewById(R$id.iv_pic);
            ImageView ivBgDelete = (ImageView) itemView.findViewById(R$id.iv_bg_delete);
            this.ivBgDelete = ivBgDelete;
            this.clDelete = (ConstraintLayout) itemView.findViewById(R$id.cl_delete);
            this.groupWarning = (Group) itemView.findViewById(R$id.group_warning);
            this.tvVideoDuration = (TextView) itemView.findViewById(R$id.tv_video_duration);
            this.groupVideo = (Group) itemView.findViewById(R$id.group_video);
            ViewExtensionsKt.setOnThrottleClickListener(itemView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.SelectPicAdapter.PicViewHolder.1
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
                    int bindingAdapterPosition = PicViewHolder.this.getBindingAdapterPosition();
                    ArrayList<LocalMedia> arrayList = new ArrayList<>();
                    for (MediaFile mediaFile : selectPicAdapter.getData()) {
                        if (Intrinsics.areEqual(mediaFile.getMimeType(), "video")) {
                            LocalMedia localMedia = new LocalMedia();
                            localMedia.setMimeType("video/mp4");
                            localMedia.setPath(mediaFile.getFilePath());
                            arrayList.add(localMedia);
                        } else {
                            LocalMedia localMedia2 = new LocalMedia();
                            localMedia2.setMimeType("image/jpeg");
                            localMedia2.setPath(mediaFile.getFilePath());
                            arrayList.add(localMedia2);
                        }
                    }
                    PostMediaDetailFragment.INSTANCE.newInstance(selectPicAdapter.getContext(), bindingAdapterPosition, arrayList, null);
                }
            });
            Intrinsics.checkNotNullExpressionValue(ivBgDelete, "ivBgDelete");
            ViewExtensionsKt.setOnThrottleClickListener(ivBgDelete, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.SelectPicAdapter.PicViewHolder.2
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
                    int bindingAdapterPosition = PicViewHolder.this.getBindingAdapterPosition();
                    if (Intrinsics.areEqual(selectPicAdapter.getData().get(bindingAdapterPosition).getMimeType(), "video")) {
                        selectPicAdapter.setVideoNum(r1.getVideoNum() - 1);
                    }
                    selectPicAdapter.getData().remove(bindingAdapterPosition);
                    if (selectPicAdapter.invalidList.size() > bindingAdapterPosition) {
                        selectPicAdapter.invalidList.remove(bindingAdapterPosition);
                    }
                    Function2<Integer, List<MediaFile>, Unit> onItemSizeChanged = selectPicAdapter.getOnItemSizeChanged();
                    if (onItemSizeChanged != null) {
                        onItemSizeChanged.mo86887invoke(Integer.valueOf(selectPicAdapter.getData().size()), selectPicAdapter.getData());
                    }
                    selectPicAdapter.notifyDataSetChanged();
                }
            });
        }

        public final void bindView(int position) {
            SelectPicAdapter selectPicAdapter = this.this$0;
            CardView cvPic = this.cvPic;
            Intrinsics.checkNotNullExpressionValue(cvPic, "cvPic");
            selectPicAdapter.setRootLayoutParams(cvPic);
            this.cvPic.setCardBackgroundColor(Resource.INSTANCE.getColor(this.this$0.getIsNormalPost() ? R$color.color_F4F4F4 : com.tmall.campus.community.R$color.white));
            ConstraintLayout clDelete = this.clDelete;
            Intrinsics.checkNotNullExpressionValue(clDelete, "clDelete");
            ViewExtensionsKt.visible(clDelete);
            showPic(this.this$0.getData().get(position), position);
        }

        public final void showPic(MediaFile mediaFile, int position) {
            File videoCoverFile;
            SelectPicAdapter selectPicAdapter = this.this$0;
            checkWHValid(mediaFile, position);
            if (!selectPicAdapter.isImageFile(mediaFile)) {
                if (selectPicAdapter.isVideoFile(mediaFile)) {
                    String filePath = mediaFile.getFilePath();
                    String absolutePath = (filePath == null || (videoCoverFile = VideoUtil.INSTANCE.getVideoCoverFile(filePath)) == null) ? null : videoCoverFile.getAbsolutePath();
                    if (absolutePath == null || StringsKt__StringsJVMKt.isBlank(absolutePath)) {
                        Group groupVideo = this.groupVideo;
                        Intrinsics.checkNotNullExpressionValue(groupVideo, "groupVideo");
                        ViewExtensionsKt.gone(groupVideo);
                        return;
                    }
                    Group groupVideo2 = this.groupVideo;
                    Intrinsics.checkNotNullExpressionValue(groupVideo2, "groupVideo");
                    ViewExtensionsKt.visible(groupVideo2);
                    this.ivPic.setImageBitmap(BitmapFactory.decodeFile(absolutePath));
                    if (VideoUtil.INSTANCE.getVideoDuration(mediaFile.getFilePath()) != null) {
                        this.tvVideoDuration.setText(CommunityUIUtils.INSTANCE.formatDuration(String.valueOf(r3.intValue() / 1000.0f)));
                        return;
                    }
                    return;
                }
                return;
            }
            Group groupVideo3 = this.groupVideo;
            Intrinsics.checkNotNullExpressionValue(groupVideo3, "groupVideo");
            ViewExtensionsKt.gone(groupVideo3);
            this.ivPic.setImageBitmap(BitmapFactory.decodeFile(mediaFile.getFilePath()));
        }

        public final void checkWHValid(MediaFile mediaFile, int position) {
            if (mediaFile == null) {
                return;
            }
            String mimeType = mediaFile.getMimeType();
            if (mimeType != null && StringsKt__StringsKt.contains$default((CharSequence) mimeType, (CharSequence) "image", false, 2, (Object) null) && !this.this$0.isPicWHInvalid(mediaFile.getFilePath())) {
                Group groupWarning = this.groupWarning;
                Intrinsics.checkNotNullExpressionValue(groupWarning, "groupWarning");
                ViewExtensionsKt.visible(groupWarning);
                if (this.this$0.invalidList.size() > position) {
                    this.this$0.invalidList.set(position, Boolean.TRUE);
                    return;
                } else {
                    this.this$0.invalidList.add(position, Boolean.TRUE);
                    return;
                }
            }
            Group groupWarning2 = this.groupWarning;
            Intrinsics.checkNotNullExpressionValue(groupWarning2, "groupWarning");
            ViewExtensionsKt.gone(groupWarning2);
            if (this.this$0.invalidList.size() > position) {
                this.this$0.invalidList.set(position, Boolean.FALSE);
            } else {
                this.this$0.invalidList.add(position, Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: compiled from: SelectPicAdapter.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/SelectPicAdapter$AddViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/adapter/SelectPicAdapter;Landroid/view/View;)V", "cvAdd", "Landroidx/cardview/widget/CardView;", "kotlin.jvm.PlatformType", "tvAddTip", "Landroid/widget/TextView;", "bindView", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class AddViewHolder extends RecyclerView.ViewHolder {
        public final CardView cvAdd;
        public final /* synthetic */ SelectPicAdapter this$0;
        public final TextView tvAddTip;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddViewHolder(@NotNull final SelectPicAdapter selectPicAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = selectPicAdapter;
            CardView cvAdd = (CardView) itemView.findViewById(R$id.cv_add);
            this.cvAdd = cvAdd;
            this.tvAddTip = (TextView) itemView.findViewById(R$id.tv_add_tip);
            Intrinsics.checkNotNullExpressionValue(cvAdd, "cvAdd");
            ViewExtensionsKt.setOnThrottleClickListener(cvAdd, new Function0<Unit>() { // from class: com.tmall.campus.community.post.adapter.SelectPicAdapter.AddViewHolder.1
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
                    Function0<Unit> onAddItemClicked = selectPicAdapter.getOnAddItemClicked();
                    if (onAddItemClicked != null) {
                        onAddItemClicked.invoke();
                    }
                }
            });
        }

        public final void bindView() {
            SelectPicAdapter selectPicAdapter = this.this$0;
            CardView cvAdd = this.cvAdd;
            Intrinsics.checkNotNullExpressionValue(cvAdd, "cvAdd");
            selectPicAdapter.setRootLayoutParams(cvAdd);
            if (this.this$0.getPublishType() != PublishType.SECOND_HAND_TRADE || this.this$0.getData().size() >= 3) {
                TextView tvAddTip = this.tvAddTip;
                Intrinsics.checkNotNullExpressionValue(tvAddTip, "tvAddTip");
                ViewExtensionsKt.gone(tvAddTip);
            } else {
                TextView tvAddTip2 = this.tvAddTip;
                Intrinsics.checkNotNullExpressionValue(tvAddTip2, "tvAddTip");
                ViewExtensionsKt.visible(tvAddTip2);
            }
        }
    }

    public final boolean isPicWHInvalid(String path) {
        if (path == null) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(path, options);
        float f = options.outWidth;
        int i = options.outHeight;
        return i != 0 && f / ((float) i) <= 6.25f;
    }

    public final boolean isMaxDefaultSize() {
        return this.data.size() == this.maxSize;
    }

    public final void setRootLayoutParams(CardView cardView) {
        float screenW;
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        if (WhenMappings.$EnumSwitchMapping$0[this.publishType.ordinal()] != 1 || this.data.size() < 3) {
            int screenW2 = DeviceUtils.INSTANCE.getScreenW();
            int margin32 = DimensionExtensionsKt.getMargin32();
            screenW = (screenW2 - margin32) / 3.0f;
            layoutParams.height = (int) screenW;
            cardView.setLayoutParams(layoutParams);
        }
        screenW = (DeviceUtils.INSTANCE.getScreenW() - DimensionExtensionsKt.getMargin38()) / 5.0f;
        layoutParams.height = (int) screenW;
        cardView.setLayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == 1) {
            View viewInflate = layoutInflaterFrom.inflate(R$layout.item_input_pic, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new PicViewHolder(this, viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R$layout.item_add_pic, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        return new AddViewHolder(this, viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof PicViewHolder) {
            ((PicViewHolder) viewHolder).bindView(position);
            return;
        }
        AddViewHolder addViewHolder = viewHolder instanceof AddViewHolder ? (AddViewHolder) viewHolder : null;
        if (addViewHolder != null) {
            addViewHolder.bindView();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return (!isMaxDefaultSize() && position == getItemCount() - 1) ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int size = this.data.size();
        int size2 = 9;
        if (size >= 0 && size < 9) {
            size2 = this.data.size() + 1;
        }
        Function2<? super Integer, ? super List<MediaFile>, Unit> function2 = this.onItemSizeChanged;
        if (function2 != null) {
            function2.mo86887invoke(Integer.valueOf(this.data.size()), this.data);
        }
        return size2;
    }

    public final boolean isImageFile(MediaFile mediaFile) {
        String mimeType = mediaFile.getMimeType();
        return mimeType != null && StringsKt__StringsKt.contains$default((CharSequence) mimeType, (CharSequence) "image", false, 2, (Object) null);
    }

    public final boolean isVideoFile(MediaFile mediaFile) {
        String mimeType = mediaFile.getMimeType();
        return mimeType != null && StringsKt__StringsKt.contains$default((CharSequence) mimeType, (CharSequence) "video", false, 2, (Object) null);
    }
}
