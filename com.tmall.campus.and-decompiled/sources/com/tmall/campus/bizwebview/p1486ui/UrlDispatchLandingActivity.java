package com.tmall.campus.bizwebview.p1486ui;

import android.view.View;
import android.widget.TextView;
import com.didi.drouter.annotation.Router;
import com.tmall.campus.bizwebview.R$id;
import com.tmall.campus.bizwebview.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.StatusBarUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UrlDispatchLandingActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/jumpLanding/updateGuide")
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/ui/UrlDispatchLandingActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "tvUpdate", "Landroid/widget/TextView;", "getLayoutId", "", "getTrackPageName", "", "initView", "", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UrlDispatchLandingActivity extends BaseActivity {
    public TextView tvUpdate;

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    public String getTrackPageName() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        View viewFindViewById = findViewById(R$id.tv_update);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        this.tvUpdate = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUpdate");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.bizwebview.ui.UrlDispatchLandingActivity.initView.1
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
                DeviceUtils.goToAppMarket$default(DeviceUtils.INSTANCE, UrlDispatchLandingActivity.this, null, 2, null);
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_url_dispatch_landing;
    }
}
