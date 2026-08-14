package com.tmall.common.community;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.layout.LayoutModel;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.enums.CenterLineType;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.DeviceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: VideoAutoPlayManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\rR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/common/community/VideoAutoPlayManager;", "", "()V", "screenCenter", "", "getScreenCenter", "()F", "screenCenter$delegate", "Lkotlin/Lazy;", "calculateVideoComponentDistanceToCenter", "videoRect", "Landroid/graphics/Rect;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", LayoutModel.MODEL_KEY_CENTER_Y, "centerLineType", "Lcom/tmall/campus/ui/enums/CenterLineType;", "getScreenCenterY", "manageAllVideoPlayback", "", "pauseAllVideos", "releaseAllVideos", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nVideoAutoPlayManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoAutoPlayManager.kt\ncom/tmall/common/community/VideoAutoPlayManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n2333#2,14:184\n1855#2,2:198\n*S KotlinDebug\n*F\n+ 1 VideoAutoPlayManager.kt\ncom/tmall/common/community/VideoAutoPlayManager\n*L\n76#1:184,14\n79#1:198,2\n*E\n"})
public final class VideoAutoPlayManager {

    /* JADX INFO: renamed from: screenCenter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy screenCenter = LazyKt__LazyJVMKt.lazy(new Function0<Float>() { // from class: com.tmall.common.community.VideoAutoPlayManager$screenCenter$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(this.this$0.getScreenCenterY());
        }
    });

    /* JADX INFO: compiled from: VideoAutoPlayManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CenterLineType.values().length];
            try {
                iArr[CenterLineType.RECYCLER_VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CenterLineType.SCREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final float getScreenCenter() {
        return ((Number) this.screenCenter.getValue()).floatValue();
    }

    public static /* synthetic */ void manageAllVideoPlayback$default(VideoAutoPlayManager videoAutoPlayManager, RecyclerView recyclerView, CenterLineType centerLineType, int i, Object obj) {
        if ((i & 2) != 0) {
            centerLineType = CenterLineType.RECYCLER_VIEW;
        }
        videoAutoPlayManager.manageAllVideoPlayback(recyclerView, centerLineType);
    }

    public final void manageAllVideoPlayback(@NotNull RecyclerView recyclerView, @NotNull CenterLineType centerLineType) {
        float height;
        Object next;
        Rect videoComponentRect;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(centerLineType, "centerLineType");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[centerLineType.ordinal()];
        if (i == 1) {
            height = recyclerView.getHeight() / 2.0f;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            height = getScreenCenter();
        }
        ArrayList arrayList = new ArrayList();
        if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
            while (true) {
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                if (viewFindViewByPosition != null) {
                    Object objFindContainingViewHolder = recyclerView.findContainingViewHolder(viewFindViewByPosition);
                    VideoViewHolder videoViewHolder = objFindContainingViewHolder instanceof VideoViewHolder ? (VideoViewHolder) objFindContainingViewHolder : null;
                    FindPartnerView videoView = videoViewHolder != null ? videoViewHolder.getVideoView() : null;
                    if (videoView != null && videoView.getVideoVisibilityRatio() > 0.0f && (videoComponentRect = videoView.getVideoComponentRect()) != null) {
                        arrayList.add(new Pair(videoView, Float.valueOf(calculateVideoComponentDistanceToCenter(videoComponentRect, recyclerView, height, centerLineType))));
                    }
                }
                if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                    break;
                } else {
                    iFindFirstVisibleItemPosition++;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float fFloatValue = ((Number) ((Pair) next).getSecond()).floatValue();
                do {
                    Object next2 = it.next();
                    float fFloatValue2 = ((Number) ((Pair) next2).getSecond()).floatValue();
                    if (Float.compare(fFloatValue, fFloatValue2) > 0) {
                        next = next2;
                        fFloatValue = fFloatValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Pair pair = (Pair) next;
        FindPartnerView findPartnerView = pair != null ? (FindPartnerView) pair.getFirst() : null;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            FindPartnerView findPartnerView2 = (FindPartnerView) ((Pair) it2.next()).component1();
            if (Intrinsics.areEqual(findPartnerView2, findPartnerView)) {
                findPartnerView2.playVideo();
            } else {
                findPartnerView2.pauseVideo();
            }
        }
    }

    public final void pauseAllVideos(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1 || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null) {
                Object objFindContainingViewHolder = recyclerView.findContainingViewHolder(viewFindViewByPosition);
                VideoViewHolder videoViewHolder = objFindContainingViewHolder instanceof VideoViewHolder ? (VideoViewHolder) objFindContainingViewHolder : null;
                FindPartnerView videoView = videoViewHolder != null ? videoViewHolder.getVideoView() : null;
                if (videoView != null && videoView.getVideoVisibilityRatio() > 0.0f) {
                    videoView.pauseVideo();
                }
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                return;
            } else {
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    public final void releaseAllVideos(@NotNull RecyclerView recyclerView) {
        FindPartnerView videoView;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1 || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null) {
                Object objFindContainingViewHolder = recyclerView.findContainingViewHolder(viewFindViewByPosition);
                VideoViewHolder videoViewHolder = objFindContainingViewHolder instanceof VideoViewHolder ? (VideoViewHolder) objFindContainingViewHolder : null;
                if (videoViewHolder != null && (videoView = videoViewHolder.getVideoView()) != null) {
                    videoView.releaseVideo();
                }
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                return;
            } else {
                iFindFirstVisibleItemPosition++;
            }
        }
    }

    public final float getScreenCenterY() {
        return (DeviceUtils.INSTANCE.getScreenHeight() / 2) + Resource.getDimens(R$dimen.dp_44);
    }

    public final float calculateVideoComponentDistanceToCenter(Rect videoRect, RecyclerView recyclerView, float centerY, CenterLineType centerLineType) {
        float f;
        int i = WhenMappings.$EnumSwitchMapping$0[centerLineType.ordinal()];
        if (i == 1) {
            recyclerView.getGlobalVisibleRect(new Rect());
            f = ((videoRect.top + videoRect.bottom) / 2.0f) - r6.top;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            f = (videoRect.top + videoRect.bottom) / 2.0f;
        }
        return Math.abs(f - centerY);
    }
}
