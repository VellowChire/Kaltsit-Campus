package com.tmall.campus.bizwebview.p1486ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.luck.picture.lib.C15747R;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.bizwebview.R$id;
import com.tmall.campus.bizwebview.R$layout;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.utils.ActivityLifecycleCallbacks;
import com.tmall.campus.utils.AppInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LoadingActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0014R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/ui/LoadingActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "getTitleBar", "()Lcom/tmall/campus/ui/widget/CampusTitleBar;", "titleBar$delegate", "Lkotlin/Lazy;", "getLayoutId", "", "getTrackPageName", "", "initView", "", MessageID.onDestroy, "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LoadingActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: titleBar$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy titleBar = LazyKt__LazyJVMKt.lazy(new Function0<CampusTitleBar>() { // from class: com.tmall.campus.bizwebview.ui.LoadingActivity$titleBar$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CampusTitleBar invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.title_bar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (CampusTitleBar) viewFindViewById;
        }
    });

    @Nullable
    /* JADX INFO: renamed from: getTrackPageName, reason: collision with other method in class */
    public Void m87250getTrackPageName() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    public /* bridge */ /* synthetic */ String getTrackPageName() {
        return (String) m87250getTrackPageName();
    }

    /* JADX INFO: compiled from: LoadingActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/ui/LoadingActivity$Companion;", "", "()V", DXRecyclerLayout.LOAD_MORE_LOADING_STRING, "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "cancelCallback", "Lkotlin/Function0;", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void loading(@NotNull Context context, @Nullable final Function0<Unit> cancelCallback) {
            Intrinsics.checkNotNullParameter(context, "context");
            AppInfo.INSTANCE.getApplication().registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() { // from class: com.tmall.campus.bizwebview.ui.LoadingActivity$Companion$loading$1
                @Override // com.tmall.campus.utils.ActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(@NotNull Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    super.onActivityDestroyed(activity);
                    if (Intrinsics.areEqual(activity.getClass().getName(), LoadingActivity.class.getName())) {
                        AppInfo.INSTANCE.getApplication().unregisterActivityLifecycleCallbacks(this);
                        Function0<Unit> function0 = cancelCallback;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                }
            });
            context.startActivity(new Intent(context, (Class<?>) LoadingActivity.class));
        }
    }

    private final CampusTitleBar getTitleBar() {
        return (CampusTitleBar) this.titleBar.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        getTitleBar().disableBackBtn();
        getTitleBar().enableCloseBtn();
        setLoadingBgColor(C15747R.color.ps_color_transparent);
        showLoading();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        hideLoading();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_loading;
    }
}
