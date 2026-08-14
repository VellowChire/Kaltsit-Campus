package com.tmall.campus.community.community.p1487ui;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.util.GlideCircleBorderTransform;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.ScreenshotUtils;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.TimeUtils;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareAuthInfoDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u000eH\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\b\u0010\u001b\u001a\u00020\u0010H\u0016J\b\u0010\u001c\u001a\u00020\u0010H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R0\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/ShareAuthInfoDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "bgResList", "", "", "clShotArea", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ivAvatar", "Landroid/widget/ImageView;", "ivBg", "ivClose", "onDismissListener", "Lkotlin/Function2;", "", "", "", "getOnDismissListener", "()Lkotlin/jvm/functions/Function2;", "setOnDismissListener", "(Lkotlin/jvm/functions/Function2;)V", "tvNickName", "Landroid/widget/TextView;", "tvShare", "tvTime", "canCancelableOutside", "getDialogLayoutId", "initView", "updateUI", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ShareAuthInfoDialog extends BaseDialogFragment {

    @NotNull
    public final List<Integer> bgResList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$drawable.ic_bg_share_auth_1), Integer.valueOf(R$drawable.ic_bg_share_auth_2), Integer.valueOf(R$drawable.ic_bg_share_auth_3)});
    public ConstraintLayout clShotArea;
    public ImageView ivAvatar;
    public ImageView ivBg;
    public ImageView ivClose;

    @Nullable
    public Function2<? super Boolean, ? super String, Unit> onDismissListener;
    public TextView tvNickName;
    public TextView tvShare;
    public TextView tvTime;

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public boolean canCancelableOutside() {
        return true;
    }

    @Nullable
    public final Function2<Boolean, String, Unit> getOnDismissListener() {
        return this.onDismissListener;
    }

    public final void setOnDismissListener(@Nullable Function2<? super Boolean, ? super String, Unit> function2) {
        this.onDismissListener = function2;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.tv_share);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvShare = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivAvatar = (ImageView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R$id.tv_nick_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvNickName = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R$id.tv_auth_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvTime = (TextView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R$id.iv_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.ivBg = (ImageView) viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById6;
        View viewFindViewById7 = rootView.findViewById(R$id.cl_shot_area);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.clShotArea = (ConstraintLayout) viewFindViewById7;
        updateUI();
        TextView textView = this.tvShare;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvShare");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.ShareAuthInfoDialog$initView$1$1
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
                ScreenshotUtils screenshotUtils = ScreenshotUtils.INSTANCE;
                ConstraintLayout constraintLayout = this.this$0.clShotArea;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clShotArea");
                    constraintLayout = null;
                }
                Bitmap viewBitmap = screenshotUtils.getViewBitmap(constraintLayout);
                File fileSaveBitmapToCacheFile = FileUtils.INSTANCE.saveBitmapToCacheFile(viewBitmap, "viewShot_" + TimeUtils.INSTANCE.formatTimestamp(System.currentTimeMillis(), "yyyyMMddHHmmss"));
                if (fileSaveBitmapToCacheFile != null) {
                    Function2<Boolean, String, Unit> onDismissListener = this.this$0.getOnDismissListener();
                    if (onDismissListener != null) {
                        onDismissListener.mo86887invoke(Boolean.TRUE, fileSaveBitmapToCacheFile.getAbsolutePath());
                    }
                } else {
                    Function2<Boolean, String, Unit> onDismissListener2 = this.this$0.getOnDismissListener();
                    if (onDismissListener2 != null) {
                        onDismissListener2.mo86887invoke(Boolean.TRUE, null);
                    }
                }
                this.this$0.dismiss();
            }
        });
        ImageView imageView2 = this.ivClose;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
        } else {
            imageView = imageView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.community.community.ui.ShareAuthInfoDialog$initView$1$2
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
                this.this$0.dismiss();
            }
        });
    }

    public final void updateUI() {
        Resource resource;
        int i;
        UserCenter userCenter = UserCenter.INSTANCE;
        String avatarUrl = userCenter.getAvatarUrl();
        String defaultAvatar = (avatarUrl == null || StringsKt__StringsJVMKt.isBlank(avatarUrl)) ? userCenter.getDefaultAvatar() : userCenter.getAvatarUrl();
        TextView textView = null;
        if (defaultAvatar != null) {
            ImageView imageView = this.ivAvatar;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
                imageView = null;
            }
            ImageViewExtensionsKt.load(imageView, defaultAvatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.p1499ui.R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new GlideCircleBorderTransform(Resource.getDimens(R$dimen.dp_1), -1, 0.0f, 4, null), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        TextView textView2 = this.tvNickName;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNickName");
            textView2 = null;
        }
        textView2.setText(userCenter.getNickName());
        int iRandom = RangesKt___RangesKt.random(CollectionsKt__CollectionsKt.getIndices(this.bgResList), Random.INSTANCE);
        ImageView imageView2 = this.ivBg;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBg");
            imageView2 = null;
        }
        imageView2.setImageResource(this.bgResList.get(iRandom).intValue());
        TextView textView3 = this.tvNickName;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNickName");
            textView3 = null;
        }
        if (iRandom == 0) {
            resource = Resource.INSTANCE;
            i = R$color.white;
        } else {
            resource = Resource.INSTANCE;
            i = com.tmall.campus.p1499ui.R$color.color_191919;
        }
        textView3.setTextColor(resource.getColor(i));
        TextView textView4 = this.tvTime;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTime");
        } else {
            textView = textView4;
        }
        textView.setText(TimeUtils.INSTANCE.formatTimestamp(System.currentTimeMillis(), "yyyy.MM.dd"));
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_share_auth_info;
    }
}
