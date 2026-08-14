package com.tmall.campus.p1499ui.widget.dialog;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: FullScreenLoadingDialogFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\nH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/FullScreenLoadingDialogFragment;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "pagLoading", "Lorg/libpag/PAGView;", "getDialogBackground", "Landroid/graphics/drawable/Drawable;", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", MessageID.onDestroy, "startWork", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FullScreenLoadingDialogFragment extends BaseDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public PAGView pagLoading;

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initData() {
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void startWork() {
    }

    /* JADX INFO: compiled from: FullScreenLoadingDialogFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/FullScreenLoadingDialogFragment$Companion;", "", "()V", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/FullScreenLoadingDialogFragment;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final FullScreenLoadingDialogFragment newInstance() {
            return new FullScreenLoadingDialogFragment();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.view_fullscreen_loading;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        setCancelable(false);
        PAGView pAGView = (PAGView) getRootView().findViewById(R$id.pag_loading);
        this.pagLoading = pAGView;
        if (pAGView != null) {
            pAGView.setRepeatCount(-1);
        }
        PAGView pAGView2 = this.pagLoading;
        if (pAGView2 != null) {
            pAGView2.setPath("assets://pag/loading.pag");
        }
        PAGView pAGView3 = this.pagLoading;
        if (pAGView3 != null) {
            pAGView3.play();
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    @NotNull
    public Drawable getDialogBackground() {
        return new ColorDrawable(Resource.INSTANCE.getColor(R$color.cb_loading_bg));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        PAGView pAGView = this.pagLoading;
        if (pAGView != null) {
            pAGView.stop();
        }
        super.onDestroy();
    }
}
