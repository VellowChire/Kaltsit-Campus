package com.tmall.campus.course.semester;

import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.p1499ui.base.BaseActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterCreateActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0007¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/course/semester/SemesterCreateActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "", "getLayoutId", "()I", "", "initView", "()V", "", "getTrackPageName", "()Ljava/lang/String;", WeexContainerFragment.KEY_INIT_DATA, "<init>", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class SemesterCreateActivity extends BaseActivity {
    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_create_semester;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    public String getTrackPageName() {
        return "page_semester_create";
    }
}
