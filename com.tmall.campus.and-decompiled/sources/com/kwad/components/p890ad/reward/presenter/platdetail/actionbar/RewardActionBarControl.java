package com.kwad.components.p890ad.reward.presenter.platdetail.actionbar;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class RewardActionBarControl {
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private Context mContext;

    /* JADX INFO: renamed from: uj */
    private C13290g f57452uj;

    /* JADX INFO: renamed from: yW */
    private InterfaceC13434b f57453yW;

    /* JADX INFO: renamed from: za */
    @Nullable
    private InterfaceC13436d f57454za;

    /* JADX INFO: renamed from: zb */
    @Nullable
    private InterfaceC13435c f57455zb;

    /* JADX INFO: renamed from: zd */
    private final long f57457zd;

    /* JADX INFO: renamed from: zc */
    @NonNull
    private C13433a f57456zc = new C13433a(0);

    /* JADX INFO: renamed from: jk */
    private Handler f57451jk = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ze */
    private boolean f57458ze = false;

    /* JADX INFO: renamed from: zf */
    private boolean f57459zf = false;

    public enum ShowActionBarResult {
        SHOW_NATIVE_DEFAULT,
        SHOW_H5_SUCCESS,
        SHOW_H5_FAILURE,
        SHOW_ORDER,
        SHOW_NATIVE_ORDER,
        SHOW_NATIVE_JINNIU,
        SHOW_NATIVE_PLAYABLE_PORTRAIT,
        SHOW_NATIVE_LIVE_SUBSCRIBE,
        SHOW_NATIVE_ORIGIN_LIVE
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl$b */
    public interface InterfaceC13434b {
        /* JADX INFO: renamed from: a */
        void mo61959a(boolean z, InterfaceC13437a interfaceC13437a);
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl$c */
    public interface InterfaceC13435c {
        /* JADX INFO: renamed from: e */
        void mo61960e(InterfaceC13437a interfaceC13437a);
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl$d */
    public interface InterfaceC13436d {
        /* JADX INFO: renamed from: f */
        boolean mo61961f(InterfaceC13437a interfaceC13437a);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m61941a(RewardActionBarControl rewardActionBarControl, boolean z) {
        rewardActionBarControl.f57458ze = true;
        return true;
    }

    public RewardActionBarControl(C13290g c13290g, Context context, AdTemplate adTemplate) {
        this.f57452uj = c13290g;
        this.mContext = context;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        long jM68999cW = C15133b.m68999cW(adTemplate) > 0 ? C15133b.m68999cW(adTemplate) : 1000L;
        this.f57457zd = jM68999cW > 0 ? jM68999cW : 1000L;
    }

    /* JADX INFO: renamed from: Q */
    public final void m61948Q(boolean z) {
        ShowActionBarResult showActionBarResultM61937R = m61937R(z);
        C14994c.m68247d("ActionBarControl", "showActionBarOnVideoStart result: " + showActionBarResultM61937R);
        if (showActionBarResultM61937R != ShowActionBarResult.SHOW_H5_FAILURE) {
            return;
        }
        this.f57451jk.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                RewardActionBarControl.m61941a(RewardActionBarControl.this, true);
                C14994c.m68247d("ActionBarControl", "mHasOutTime");
                if (RewardActionBarControl.this.f57454za != null && !RewardActionBarControl.this.f57459zf && RewardActionBarControl.this.f57454za.mo61961f(RewardActionBarControl.this.f57456zc)) {
                    C14994c.m68247d("ActionBarControl", "showWebActionBar success on " + RewardActionBarControl.this.f57457zd);
                } else {
                    C14994c.m68247d("ActionBarControl", "showWebActionBar out " + RewardActionBarControl.this.f57457zd);
                    C13823a.m64115vL().m64140j(RewardActionBarControl.this.mAdTemplate, RewardActionBarControl.this.f57457zd);
                    C13350d.m61338a(RewardActionBarControl.this.f57452uj.mAdTemplate, RewardActionBarControl.this.f57452uj.f56619sO, "play_card", C15133b.m68998cV(RewardActionBarControl.this.f57452uj.mAdTemplate), RewardActionBarControl.this.f57457zd, 1);
                    RewardActionBarControl.this.m61938S(true);
                }
            }
        }, this.f57457zd);
    }

    /* JADX INFO: renamed from: jC */
    public final void m61954jC() {
        if (this.f57458ze) {
            C14994c.m68254i("ActionBarControl", "showWebActionBar time out on pageStatus");
        } else {
            this.f57451jk.removeCallbacksAndMessages(null);
            m61937R(true);
        }
    }

    /* JADX INFO: renamed from: R */
    private ShowActionBarResult m61937R(boolean z) {
        InterfaceC13435c interfaceC13435c;
        if (C13256b.m60911j(this.mAdInfo) && (interfaceC13435c = this.f57455zb) != null) {
            interfaceC13435c.mo61960e(this.f57456zc);
            return ShowActionBarResult.SHOW_ORDER;
        }
        if (!C15133b.m69000cX(this.mAdTemplate) || C15132a.m68880bj(this.mAdInfo) || this.f57454za == null) {
            m61938S(z);
            return ShowActionBarResult.SHOW_NATIVE_DEFAULT;
        }
        C14994c.m68247d("ActionBarControl", "showWebActionBar success in " + this.f57457zd);
        if (this.f57454za.mo61961f(this.f57456zc)) {
            return ShowActionBarResult.SHOW_H5_SUCCESS;
        }
        return ShowActionBarResult.SHOW_H5_FAILURE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public void m61938S(boolean z) {
        if (this.f57453yW != null) {
            C14994c.m68247d("ActionBarControl", "showNativeActionBar");
            this.f57459zf = true;
            this.f57453yW.mo61959a(z, this.f57456zc);
        }
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m61949a(InterfaceC13434b interfaceC13434b) {
        this.f57453yW = interfaceC13434b;
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m61951a(InterfaceC13436d interfaceC13436d) {
        this.f57454za = interfaceC13436d;
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m61950a(@Nullable InterfaceC13435c interfaceC13435c) {
        this.f57455zb = interfaceC13435c;
    }

    /* JADX INFO: renamed from: a */
    public final void m61952a(InterfaceC13437a interfaceC13437a) {
        this.f57456zc.m61957c(interfaceC13437a);
    }

    /* JADX INFO: renamed from: b */
    public final void m61953b(InterfaceC13437a interfaceC13437a) {
        this.f57456zc.m61958d(interfaceC13437a);
    }

    @Nullable
    /* JADX INFO: renamed from: jD */
    public final ShowActionBarResult m61955jD() {
        return this.f57456zc.f57465zl;
    }

    /* JADX INFO: renamed from: a */
    public static void m61940a(final InterfaceC13437a interfaceC13437a, final View view, final ShowActionBarResult showActionBarResult) {
        if (interfaceC13437a != null) {
            view.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.2
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    interfaceC13437a.mo61576a(showActionBarResult, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl$a */
    public static class C13433a implements InterfaceC13437a {

        /* JADX INFO: renamed from: zk */
        private List<InterfaceC13437a> f57464zk;

        /* JADX INFO: renamed from: zl */
        private ShowActionBarResult f57465zl;

        private C13433a() {
            this.f57464zk = new CopyOnWriteArrayList();
        }

        public /* synthetic */ C13433a(byte b) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public final void m61957c(InterfaceC13437a interfaceC13437a) {
            this.f57464zk.add(interfaceC13437a);
        }

        /* JADX INFO: renamed from: d */
        public final void m61958d(InterfaceC13437a interfaceC13437a) {
            this.f57464zk.remove(interfaceC13437a);
        }

        @Override // com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.InterfaceC13437a
        /* JADX INFO: renamed from: a */
        public final void mo61576a(ShowActionBarResult showActionBarResult, View view) {
            C14994c.m68247d("ActionBarControl", "onActionBarShown result: " + showActionBarResult);
            this.f57465zl = showActionBarResult;
            Iterator<InterfaceC13437a> it = this.f57464zk.iterator();
            while (it.hasNext()) {
                it.next().mo61576a(showActionBarResult, view);
            }
        }
    }
}
