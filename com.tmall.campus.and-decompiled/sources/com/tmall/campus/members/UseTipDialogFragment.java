package com.tmall.campus.members;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.DeviceUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UseTipDialogFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0017J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/members/UseTipDialogFragment;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "flCancel", "Landroid/widget/FrameLayout;", "imgUrl", "", "ivContent", "Landroid/widget/ImageView;", "tvTitle", "Landroid/widget/TextView;", "canCancelableOutside", "", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "onStart", "startWork", "updateGuideImage", "Companion", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UseTipDialogFragment extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public FrameLayout flCancel;

    @Nullable
    public String imgUrl;
    public ImageView ivContent;
    public TextView tvTitle;

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public boolean canCancelableOutside() {
        return true;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void startWork() {
    }

    /* JADX INFO: compiled from: UseTipDialogFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/members/UseTipDialogFragment$Companion;", "", "()V", "KEY_IMAGE_URL", "", "newInstance", "Lcom/tmall/campus/members/UseTipDialogFragment;", "imgUrl", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public static /* synthetic */ UseTipDialogFragment newInstance$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.newInstance(str);
        }

        @NotNull
        public final UseTipDialogFragment newInstance(@Nullable String imgUrl) {
            UseTipDialogFragment useTipDialogFragment = new UseTipDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("imgUrl", imgUrl);
            useTipDialogFragment.setArguments(bundle);
            return useTipDialogFragment;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_use_tip;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.imgUrl = arguments.getString("imgUrl");
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    @SuppressLint({"SetTextI18n"})
    public void initView() {
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R$id.iv_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivContent = (ImageView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R$id.fl_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.flCancel = (FrameLayout) viewFindViewById3;
        TextView textView = this.tvTitle;
        FrameLayout frameLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        textView.setText(Resource.getString(R$string.member_code_use_tip) + '?');
        updateGuideImage();
        FrameLayout frameLayout2 = this.flCancel;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flCancel");
        } else {
            frameLayout = frameLayout2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.members.UseTipDialogFragment$initView$1$1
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

    public final void updateGuideImage() {
        int screenWidth = (int) (((double) DeviceUtils.INSTANCE.getScreenWidth()) / 0.5934d);
        ImageView imageView = this.ivContent;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivContent");
            imageView = null;
        }
        imageView.getLayoutParams().height = screenWidth;
        ImageView imageView3 = this.ivContent;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivContent");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setImageResource(R$drawable.member_code_guide);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(com.tmall.campus.p1499ui.R$style.pw_bottom_anim_style);
    }
}
