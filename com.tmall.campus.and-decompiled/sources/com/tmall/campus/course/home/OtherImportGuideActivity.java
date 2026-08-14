package com.tmall.campus.course.home;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.event.SuperCourseImportEvent;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OtherImportGuideActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0002J\b\u0010\u001b\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/course/home/OtherImportGuideActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "()V", C3793d.f5693x, "Landroid/widget/ImageView;", "guideImageView", "importButton", "Landroid/widget/TextView;", "scrollView", "Landroid/widget/ScrollView;", "titleText", "getLayoutId", "", "getTrackPageName", "", "handleImportButtonClick", "", "initStatusBar", "initView", "initViewComponents", "loadGuideImage", "onBackPressed", AtomString.ATOM_EXT_onClick, "view", "Landroid/view/View;", "setupClickListeners", "setupUI", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class OtherImportGuideActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public ImageView backButton;
    public ImageView guideImageView;
    public TextView importButton;
    public ScrollView scrollView;
    public TextView titleText;

    /* JADX INFO: compiled from: OtherImportGuideActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/course/home/OtherImportGuideActivity$Companion;", "", "()V", "GUIDE_IMAGE_URL", "", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) OtherImportGuideActivity.class));
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_course_other_import_guide;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        initStatusBar();
        initViewComponents();
        setupClickListeners();
        setupUI();
        loadGuideImage();
    }

    private final void initStatusBar() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_course_other_guide";
    }

    private final void initViewComponents() {
        View viewFindViewById = findViewById(R$id.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.backButton = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.tv_center_title);
        TextView textView = (TextView) viewFindViewById2;
        textView.setVisibility(0);
        textView.setText(getString(R$string.super_course_import_guide_title));
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "apply(...)");
        this.titleText = textView;
        View viewFindViewById3 = findViewById(R$id.nsv_guide_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.scrollView = (ScrollView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.iv_guide_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.guideImageView = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_import_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.importButton = (TextView) viewFindViewById5;
    }

    public final void loadGuideImage() {
        String stringConfig = ConfigUtils.readStringConfig("course_other_guide_image_url", "");
        ImageView imageView = this.guideImageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideImageView");
            imageView = null;
        }
        ImageViewExtensionsKt.load(imageView, stringConfig, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
    }

    private final void setupClickListeners() {
        ImageView imageView = this.backButton;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C3793d.f5693x);
            imageView = null;
        }
        imageView.setOnClickListener(this);
        TextView textView2 = this.importButton;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("importButton");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(this);
    }

    public final void setupUI() {
        TextView textView = this.importButton;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("importButton");
            textView = null;
        }
        textView.setText(getString(R$string.super_course_import_button));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id == R$id.iv_back) {
            finish();
        } else if (id == R$id.tv_import_button) {
            handleImportButtonClick();
        }
    }

    public final void handleImportButtonClick() {
        try {
            LiveEventBus.send$default(LiveEventBus.INSTANCE, new SuperCourseImportEvent(SuperCourseImportEvent.ImportAction.PHOTO_IMPORT, "从其他课表导入入口引冬页面触发拍照导入"), false, false, 4, null);
            finish();
        } catch (Exception unused) {
            String string = getString(R$string.super_course_import_jump_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtils.showToast$default(string, 0, 2, null);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}
