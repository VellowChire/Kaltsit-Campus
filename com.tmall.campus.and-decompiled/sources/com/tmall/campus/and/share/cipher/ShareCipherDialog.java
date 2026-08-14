package com.tmall.campus.and.share.cipher;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.p1574uc.webview.export.media.MessageID;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.and.share.R$id;
import com.tmall.campus.and.share.R$layout;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.expression.ExpressionManagerKt;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareCipherDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\u0012\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0016J\b\u0010\u001d\u001a\u00020\u0014H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/and/share/cipher/ShareCipherDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "Landroid/view/View$OnClickListener;", "()V", "actionBtn", "Landroid/widget/TextView;", "cipherInfo", "Lcom/tmall/campus/and/share/cipher/ShareCipherInfo;", "closeBtn", "Landroid/widget/ImageView;", "shareContentTv", "shareImageView", "shareTitleTv", "startTime", "", "userAvatarIv", "userNickTv", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", AtomString.ATOM_EXT_onClick, "v", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", MessageID.onDestroy, "startWork", "Companion", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nShareCipherDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareCipherDialog.kt\ncom/tmall/campus/and/share/cipher/ShareCipherDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,101:1\n1#2:102\n*E\n"})
public final class ShareCipherDialog extends BaseDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public TextView actionBtn;

    @Nullable
    public ShareCipherInfo cipherInfo;
    public ImageView closeBtn;
    public TextView shareContentTv;
    public ImageView shareImageView;
    public TextView shareTitleTv;
    public long startTime;
    public ImageView userAvatarIv;
    public TextView userNickTv;

    /* JADX INFO: compiled from: ShareCipherDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/and/share/cipher/ShareCipherDialog$Companion;", "", "()V", "KEY_DATA", "", AtomString.ATOM_EXT_create, "Lcom/tmall/campus/and/share/cipher/ShareCipherDialog;", "cipherInfo", "Lcom/tmall/campus/and/share/cipher/ShareCipherInfo;", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final ShareCipherDialog create(@NotNull ShareCipherInfo cipherInfo) {
            Intrinsics.checkNotNullParameter(cipherInfo, "cipherInfo");
            ShareCipherDialog shareCipherDialog = new ShareCipherDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("data", cipherInfo);
            shareCipherDialog.setArguments(bundle);
            return shareCipherDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.share_cipher_dialog;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        Bundle arguments = getArguments();
        ShareCipherInfo shareCipherInfo = arguments != null ? (ShareCipherInfo) arguments.getParcelable("data") : null;
        this.cipherInfo = shareCipherInfo instanceof ShareCipherInfo ? shareCipherInfo : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.startTime = SystemClock.uptimeMillis();
        UTAnalytics.getInstance().getDefaultTracker().pageAppearDonotSkip(this, "Page_Cipher");
        Logger.info(UTDataCollectorNodeColumn.PAGE, "enter", "Page_Cipher");
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View viewFindViewById = getRootView().findViewById(R$id.close_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.closeBtn = (ImageView) viewFindViewById;
        View viewFindViewById2 = getRootView().findViewById(R$id.user_avatar_iv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.userAvatarIv = (ImageView) viewFindViewById2;
        View viewFindViewById3 = getRootView().findViewById(R$id.user_nick_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.userNickTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = getRootView().findViewById(R$id.share_title_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.shareTitleTv = (TextView) viewFindViewById4;
        View viewFindViewById5 = getRootView().findViewById(R$id.share_image_iv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.shareImageView = (ImageView) viewFindViewById5;
        View viewFindViewById6 = getRootView().findViewById(R$id.share_content_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.shareContentTv = (TextView) viewFindViewById6;
        View viewFindViewById7 = getRootView().findViewById(R$id.action_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.actionBtn = (TextView) viewFindViewById7;
        ImageView imageView = this.closeBtn;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            imageView = null;
        }
        imageView.setOnClickListener(this);
        TextView textView2 = this.actionBtn;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionBtn");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(this);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void startWork() {
        Unit unit;
        ImageView imageView;
        ShareCipherInfo shareCipherInfo = this.cipherInfo;
        if (shareCipherInfo != null) {
            String avatar = shareCipherInfo.getAvatar();
            TextView textView = null;
            if (avatar != null) {
                ImageView imageView2 = this.userAvatarIv;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userAvatarIv");
                    imageView2 = null;
                }
                ImageViewExtensionsKt.load(imageView2, avatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : true, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                ImageView imageView3 = this.userAvatarIv;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userAvatarIv");
                    imageView3 = null;
                }
                imageView3.setImageResource(R$drawable.ic_avatar);
            }
            TextView textView2 = this.userNickTv;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userNickTv");
                textView2 = null;
            }
            textView2.setText(shareCipherInfo.getUserNick());
            TextView textView3 = this.shareTitleTv;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareTitleTv");
                textView3 = null;
            }
            ExpressionManagerKt.setExpressionText(textView3, shareCipherInfo.getActionText());
            String shareLinkImage = shareCipherInfo.getShareLinkImage();
            if (shareLinkImage != null) {
                ImageView imageView4 = this.shareImageView;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareImageView");
                    imageView = null;
                } else {
                    imageView = imageView4;
                }
                ImageViewExtensionsKt.load(imageView, shareLinkImage, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? (int) UnitExtensionsKt.getDp(8.0f) : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new CenterCrop(), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            TextView textView4 = this.actionBtn;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionBtn");
                textView4 = null;
            }
            textView4.setText(shareCipherInfo.getButtonText());
            TextView textView5 = this.shareContentTv;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareContentTv");
            } else {
                textView = textView5;
            }
            ExpressionManagerKt.setExpressionText(textView, shareCipherInfo.getShareLinkDesc());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        TextView textView = this.actionBtn;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionBtn");
            textView = null;
        }
        if (Intrinsics.areEqual(v, textView)) {
            INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
            ShareCipherInfo shareCipherInfo = this.cipherInfo;
            Uri uri = Uri.parse(shareCipherInfo != null ? shareCipherInfo.getShareLinkUrl() : null);
            FragmentActivity activity = getActivity();
            if (activity != null && iNavigator != null) {
                Intrinsics.checkNotNull(uri);
                iNavigator.openPage(activity, uri);
            }
            String[] strArr = new String[1];
            strArr[0] = String.valueOf(uri != null ? uri.toString() : null);
            Logger.info("cipher", "buttonAction", strArr);
        }
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        long jUptimeMillis = SystemClock.uptimeMillis() - this.startTime;
        UTAnalytics.getInstance().getDefaultTracker().pageDisAppear(this);
        Logger.info(UTDataCollectorNodeColumn.PAGE, "leave", "Page_Cipher", String.valueOf(jUptimeMillis));
    }
}
