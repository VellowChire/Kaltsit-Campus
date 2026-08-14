package com.tmall.campus.course.preview;

import android.os.Bundle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.course.base.utils.CourseToast;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.utils.StatusBarUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CoursePreviewActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/course/preview")
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0006\u0010\t\u001a\u00020\u0004J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\r\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/course/preview/CoursePreviewActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "viewModel", "Lcom/tmall/campus/course/preview/CoursePreviewViewModel;", "getLayoutId", "", "getTrackPageName", "", "getViewModel", "handleApplySuccess", "", "initStatusBar", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setupObservers", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CoursePreviewActivity extends BaseActivity {
    public CoursePreviewViewModel viewModel;

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initStatusBar();
        this.viewModel = (CoursePreviewViewModel) new ViewModelProvider(this, new CoursePreviewViewModelFactory(getIntent().getStringExtra("shareHavanaId"), getIntent().getStringExtra("shareSemesterId"))).get(CoursePreviewViewModel.class);
        setupObservers();
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R$id.fragment_container, CoursePreviewFragment.INSTANCE.newInstance(true)).commit();
        }
    }

    private final void initStatusBar() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
    }

    public final void setupObservers() {
        CoursePreviewViewModel coursePreviewViewModel = this.viewModel;
        CoursePreviewViewModel coursePreviewViewModel2 = null;
        if (coursePreviewViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            coursePreviewViewModel = null;
        }
        coursePreviewViewModel.getApplyResult().observe(this, new Observer() { // from class: com.tmall.campus.course.preview.CoursePreviewActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CoursePreviewActivity.setupObservers$lambda$0(this.f$0, (Boolean) obj);
            }
        });
        CoursePreviewViewModel coursePreviewViewModel3 = this.viewModel;
        if (coursePreviewViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            coursePreviewViewModel2 = coursePreviewViewModel3;
        }
        coursePreviewViewModel2.getErrorMessage().observe(this, new Observer() { // from class: com.tmall.campus.course.preview.CoursePreviewActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CoursePreviewActivity.setupObservers$lambda$1((String) obj);
            }
        });
    }

    public static final void setupObservers$lambda$0(CoursePreviewActivity this$0, Boolean bool) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            this$0.handleApplySuccess();
        }
    }

    public static final void setupObservers$lambda$1(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        Intrinsics.checkNotNull(str);
        CourseToast.showToast(str);
    }

    public final void handleApplySuccess() {
        CourseToast.showToast("导入成功");
        ((Request) DRouter.build("/course/home").putExtra("router_start_activity_flags", TTAdConstant.KEY_CLICK_AREA)).start(this);
        finish();
    }

    @NotNull
    public final CoursePreviewViewModel getViewModel() {
        CoursePreviewViewModel coursePreviewViewModel = this.viewModel;
        if (coursePreviewViewModel != null) {
            return coursePreviewViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_course_preview;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_course_preview";
    }
}
