package com.tmall.campus.home.popup;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.core.os.BundleKt;
import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.fastjson.JSON;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.miaozhen.ViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.utils.DeviceUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PopupDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/home/popup/PopupDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "activityIv", "Landroid/widget/ImageView;", "clickView", "Landroid/view/View;", "closeBtn", "popupInfo", "Lcom/tmall/campus/home/popup/PopupInfo;", "showStartTime", "", "getDialogBackground", "Landroid/graphics/drawable/Drawable;", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "navigate", "uriStr", "", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", MessageID.onPause, "onResume", "startWork", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPopupDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopupDialog.kt\ncom/tmall/campus/home/popup/PopupDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
public final class PopupDialog extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public ImageView activityIv;
    public View clickView;
    public View closeBtn;

    @Nullable
    public PopupInfo popupInfo;
    public long showStartTime;

    /* JADX INFO: compiled from: PopupDialog.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/home/popup/PopupDialog$Companion;", "", "()V", "KEY_INFO", "", "PREFIX_HTTP", "WH_RATIO", "", AtomString.ATOM_EXT_create, "Lcom/tmall/campus/home/popup/PopupDialog;", "popupInfo", "Lcom/tmall/campus/home/popup/PopupInfo;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final PopupDialog create(@NotNull PopupInfo popupInfo) {
            Intrinsics.checkNotNullParameter(popupInfo, "popupInfo");
            PopupDialog popupDialog = new PopupDialog();
            popupDialog.setArguments(BundleKt.bundleOf(TuplesKt.m86450to(ApiConstants.ApiField.INFO, popupInfo)));
            return popupDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_main_popup;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
        Bundle arguments = getArguments();
        PopupInfo popupInfo = arguments != null ? (PopupInfo) arguments.getParcelable(ApiConstants.ApiField.INFO) : null;
        this.popupInfo = popupInfo instanceof PopupInfo ? popupInfo : null;
    }

    @Override // androidx.fragment.app.DialogFragment
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return dialogOnCreateDialog;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View viewFindViewById = getRootView().findViewById(R$id.activity_iv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.activityIv = (ImageView) viewFindViewById;
        View viewFindViewById2 = getRootView().findViewById(R$id.click_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.clickView = viewFindViewById2;
        View viewFindViewById3 = getRootView().findViewById(R$id.close_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.closeBtn = viewFindViewById3;
        if (viewFindViewById3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            viewFindViewById3 = null;
        }
        viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.home.popup.PopupDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PopupDialog.initView$lambda$1(this.f$0, view);
            }
        });
    }

    public static final void initView$lambda$1(PopupDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
        Logger logger = Logger.INSTANCE;
        String block = BlockEnum.HOME_POPUP_CLOSE.getBlock();
        PopupInfo popupInfo = this$0.popupInfo;
        logger.viewClick("Page_Popup", block, popupInfo != null ? UTDataUtil.INSTANCE.getArgsData(null, popupInfo) : null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void startWork() {
        ImageView imageView;
        PopupInfo popupInfo = this.popupInfo;
        View view = null;
        String img = popupInfo != null ? popupInfo.getImg() : null;
        if (img == null || img.length() == 0 || !StringsKt__StringsJVMKt.startsWith$default(img, "http", false, 2, null)) {
            dismiss();
            return;
        }
        int screenWidth = DeviceUtils.INSTANCE.getScreenWidth();
        int i = (int) (screenWidth / 0.51f);
        ImageView imageView2 = this.activityIv;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityIv");
            imageView = null;
        } else {
            imageView = imageView2;
        }
        ImageViewExtensionsKt.load(imageView, img, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R.color.transparent, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : screenWidth, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : i, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        PopupInfo popupInfo2 = this.popupInfo;
        final String jumpUrl = popupInfo2 != null ? popupInfo2.getJumpUrl() : null;
        if (jumpUrl == null || jumpUrl.length() == 0) {
            return;
        }
        View view2 = this.clickView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickView");
        } else {
            view = view2;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.home.popup.PopupDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                PopupDialog.startWork$lambda$3(this.f$0, jumpUrl, view3);
            }
        });
    }

    public static final void startWork$lambda$3(PopupDialog this$0, String str, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Logger logger = Logger.INSTANCE;
        String block = BlockEnum.HOME_POPUP.getBlock();
        PopupInfo popupInfo = this$0.popupInfo;
        logger.viewClick("Page_Popup", block, popupInfo != null ? UTDataUtil.INSTANCE.getArgsData(null, popupInfo) : null);
        String jSONString = JSON.toJSONString(this$0.popupInfo);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        PopupInfo popupInfo2 = this$0.popupInfo;
        String miaozhenActivityId = popupInfo2 != null ? popupInfo2.getMiaozhenActivityId() : null;
        PopupInfo popupInfo3 = this$0.popupInfo;
        String miaozhenSpid = popupInfo3 != null ? popupInfo3.getMiaozhenSpid() : null;
        PopupInfo popupInfo4 = this$0.popupInfo;
        ViewExtensionsKt.reportMiaoZhenClick(3307, jSONString, miaozhenActivityId, miaozhenSpid, popupInfo4 != null ? popupInfo4.getMiaozhenStatistics() : null);
        this$0.navigate(str);
    }

    public final void navigate(String uriStr) {
        try {
            Uri uri = Uri.parse(uriStr);
            INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
            if (iNavigator != null) {
                Context context = getContext();
                Intrinsics.checkNotNull(uri);
                iNavigator.openPage(context, uri);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.showStartTime = SystemClock.uptimeMillis();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        PopupInfo popupInfo = this.popupInfo;
        Map<String, String> mutableMap = popupInfo != null ? MapsKt__MapsKt.toMutableMap(BeanUtils.INSTANCE.beanToMap(popupInfo)) : null;
        if (mutableMap != null) {
            mutableMap.put("duration", String.valueOf(SystemClock.uptimeMillis() - this.showStartTime));
        }
        Logger.INSTANCE.customExposure("Page_Popup", "Page_Popup_" + BlockEnum.HOME_POPUP.getBlock(), "0", mutableMap);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    @NotNull
    public Drawable getDialogBackground() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        return new ColorDrawable(Resource.INSTANCE.getColor(R$color.translate_black_70));
    }
}
