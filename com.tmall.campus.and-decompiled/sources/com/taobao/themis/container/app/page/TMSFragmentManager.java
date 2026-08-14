package com.taobao.themis.container.app.page;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.themis.container.R$anim;
import com.taobao.themis.container.R$id;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSFragmentManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B#\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0018"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/TMSFragmentManager;", "Lcom/taobao/themis/container/app/page/TMSBaseFragmentManager;", "Lcom/taobao/themis/container/app/page/TMSBaseFragment;", "createFragment", "()Lcom/taobao/themis/container/app/page/TMSBaseFragment;", "Lcom/taobao/themis/kernel/page/ITMSPage;", UTDataCollectorNodeColumn.PAGE, IAKPopRender.RenderType.FRAGMENT, "", "useTranslateAnim", "", "pushPage", "(Lcom/taobao/themis/kernel/page/ITMSPage;Lcom/taobao/themis/container/app/page/TMSBaseFragment;Z)V", "exitPage", "(Lcom/taobao/themis/kernel/page/ITMSPage;Z)Z", "Landroidx/fragment/app/FragmentActivity;", "mActivity", "", "containerId", "Landroidx/fragment/app/FragmentManager;", "mFragmentManager", "<init>", "(Landroid/support/v4/app/FragmentActivity;ILandroid/support/v4/app/FragmentManager;)V", "Companion", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public class TMSFragmentManager extends TMSBaseFragmentManager {
    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TMSFragmentManager(FragmentActivity fragmentActivity, int i, FragmentManager fragmentManager, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        i = (i2 & 2) != 0 ? R$id.tms_fragment_container : i;
        if ((i2 & 4) != 0) {
            fragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(fragmentManager, "<init>");
        }
        this(fragmentActivity, i, fragmentManager);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMSFragmentManager(@NotNull FragmentActivity mActivity, int i, @NotNull FragmentManager mFragmentManager) {
        super(mActivity, i, mFragmentManager);
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(mFragmentManager, "mFragmentManager");
    }

    @Override // com.taobao.themis.container.app.page.TMSBaseFragmentManager
    @NotNull
    public TMSBaseFragment createFragment() {
        return new TMSFragment();
    }

    public void pushPage(@NotNull ITMSPage page, @NotNull TMSBaseFragment fragment, boolean useTranslateAnim) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (getMFragmentStack().contains(fragment) || getMActivity().isFinishing()) {
            return;
        }
        page.getPageParams().getExtraParams().put("isPushPage", Boolean.TRUE);
        FragmentTransaction fragmentTransactionBeginTransaction = getMFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "mFragmentManager.beginTransaction()");
        getMPageFragmentMap().put(page, fragment);
        TMSBaseFragment tMSBaseFragmentPeek = getMFragmentStack().peek();
        getMFragmentStack().push(fragment);
        if (useTranslateAnim) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R$anim.tms_fragment_translate_in_left, R$anim.tms_fragment_translate_out_left);
        }
        if (fragment.isAdded() || fragment.getAlreadyScheduleAdded()) {
            fragmentTransactionBeginTransaction.show(fragment);
        } else {
            fragmentTransactionBeginTransaction.add(getContainerId(), fragment);
        }
        if (tMSBaseFragmentPeek != null && !tMSBaseFragmentPeek.isHidden()) {
            fragmentTransactionBeginTransaction.detach(tMSBaseFragmentPeek);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public boolean exitPage(@NotNull ITMSPage page, boolean useTranslateAnim) {
        TMSBaseFragment tMSBaseFragmentRemove;
        Intrinsics.checkNotNullParameter(page, "page");
        if (getMFragmentManager().isDestroyed() || getMActivity().isFinishing() || (tMSBaseFragmentRemove = getMPageFragmentMap().remove(page)) == null) {
            return false;
        }
        if (tMSBaseFragmentRemove.getActivity() != null && tMSBaseFragmentRemove.getActivity().isFinishing()) {
            return true;
        }
        getMFragmentStack().remove(tMSBaseFragmentRemove);
        FragmentTransaction fragmentTransactionBeginTransaction = getMFragmentManager().beginTransaction();
        if (useTranslateAnim) {
            fragmentTransactionBeginTransaction.setCustomAnimations(0, R$anim.tms_fragment_translate_out_right);
        }
        fragmentTransactionBeginTransaction.remove(tMSBaseFragmentRemove);
        if (getMFragmentStack().size() > 0) {
            fragmentTransactionBeginTransaction.attach(getMFragmentStack().peek());
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return true;
    }
}
