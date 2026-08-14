package com.tmall.campus.community.community.p1487ui;

import android.content.Context;
import android.view.View;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseDialogFragment;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: SwitchTabGuideDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/SwitchTabGuideDialog;", "Lcom/tmall/campus/ui/base/BaseDialogFragment;", "()V", "pagGuide", "Lorg/libpag/PAGView;", "showJob", "Lkotlinx/coroutines/Job;", "canCancelableOutside", "", "dismiss", "", "getDialogLayoutId", "", "initView", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SwitchTabGuideDialog extends BaseDialogFragment {
    public PAGView pagGuide;

    @Nullable
    public Job showJob;

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public boolean canCancelableOutside() {
        return true;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public void initView() {
        View rootView = getRootView();
        View viewFindViewById = rootView.findViewById(R$id.pag_guide);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        PAGView pAGView = (PAGView) viewFindViewById;
        this.pagGuide = pAGView;
        if (pAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagGuide");
            pAGView = null;
        }
        pAGView.setPath("assets://pag/community_switch_tab_guide.pag");
        PAGView pAGView2 = this.pagGuide;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagGuide");
            pAGView2 = null;
        }
        pAGView2.setRepeatCount(0);
        PAGView pAGView3 = this.pagGuide;
        if (pAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagGuide");
            pAGView3 = null;
        }
        PAGViewExtensionsKt.safePlay(pAGView3);
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.showJob = CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new SwitchTabGuideDialog$initView$1$1(this, null), 2, (Object) null);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment
    public int getDialogLayoutId() {
        return R$layout.dialog_switch_tab_guide;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        Job job = this.showJob;
        PAGView pAGView = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.showJob = null;
        PAGView pAGView2 = this.pagGuide;
        if (pAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagGuide");
        } else {
            pAGView = pAGView2;
        }
        PAGViewExtensionsKt.stopAndReset(pAGView);
        KVPreferences.INSTANCE.put("show_switch_tab_guide", Boolean.TRUE);
        super.dismiss();
    }
}
