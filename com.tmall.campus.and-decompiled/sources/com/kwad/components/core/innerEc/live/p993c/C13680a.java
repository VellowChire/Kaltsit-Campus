package com.kwad.components.core.innerEc.live.p993c;

import android.app.Activity;
import android.text.TextUtils;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.live.C13659b;
import com.kwad.components.core.innerEc.live.InterfaceC13642a;
import com.kwad.components.core.innerEc.live.end.LiveAudienceEndReason;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13662b;
import com.kwad.components.core.innerEc.live.p999i.C13714a;
import com.kwad.components.core.innerEc.live.video.p1000a.C13725b;
import com.kwad.components.core.innerEc.live.video.p1000a.InterfaceC13724a;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PBHelper;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ServerException;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15550ae;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.c.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13680a {

    /* JADX INFO: renamed from: UI */
    private final C13725b f59074UI;

    /* JADX INFO: renamed from: Ub */
    private final C13662b f59075Ub;

    /* JADX INFO: renamed from: Xb */
    private boolean f59076Xb;

    /* JADX INFO: renamed from: Xc */
    private boolean f59077Xc;

    /* JADX INFO: renamed from: Xd */
    private Runnable f59078Xd;

    /* JADX INFO: renamed from: Xe */
    private boolean f59079Xe;

    /* JADX INFO: renamed from: Xf */
    private final InterfaceC13724a f59080Xf = new InterfaceC13724a() { // from class: com.kwad.components.core.innerEc.live.c.a.1
        @Override // com.kwad.components.offline.api.core.adInnerEc.fullAdLive.listener.IHostLivePlayerCompleteListener
        public final void onLiveComplete() {
            C13680a.m63687a(C13680a.this, true);
            C13680a.this.m63695sF();
        }
    };
    private final Activity mActivity;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m63687a(C13680a c13680a, boolean z) {
        c13680a.f59079Xe = true;
        return true;
    }

    public C13680a(Activity activity, C13662b c13662b) {
        this.mActivity = activity;
        this.f59075Ub = c13662b;
        this.f59074UI = c13662b.f58894UI;
        init();
    }

    private void init() {
        this.f59075Ub.f58894UI.m63781a(this.f59080Xf);
        this.f59079Xe = false;
    }

    public final void destroy() {
        C15599by.m71283t(this);
        this.f59075Ub.f58894UI.m63783b(this.f59080Xf);
    }

    /* JADX INFO: renamed from: h */
    public final void m63694h(Throwable th) {
        m63689i(th);
    }

    /* JADX INFO: renamed from: sE */
    private boolean m63691sE() {
        return this.f59076Xb;
    }

    /* JADX INFO: renamed from: i */
    private void m63689i(Throwable th) {
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        m63690j(th);
    }

    /* JADX INFO: renamed from: j */
    private void m63690j(Throwable th) {
        ServerException serverExceptionM63753l = C13714a.m63753l(th);
        int i = serverExceptionM63753l.errorCode;
        C14994c.m68254i("LiveExceptionService", "handleServerException errorCode: " + i + ", subCode" + serverExceptionM63753l.subCode);
        PBHelper pBHelperM63462ri = C13637f.m63462ri();
        if (i == 601) {
            if (serverExceptionM63753l.subCode == 611) {
                C14994c.m68247d("LiveExceptionService", "LIVE_NEW_ONE_OPENED");
                return;
            }
            this.f59076Xb = true;
            C14994c.m68254i("LiveExceptionService", "LIVE_AUDIENCE_END handleServerException");
            m63695sF();
            return;
        }
        if (i == 603) {
            this.f59076Xb = true;
            if (this.f59075Ub.f58888UC.isAdded()) {
                this.f59075Ub.f58894UI.setPlayerReleaseReason(pBHelperM63462ri.getPbClientStat().getLiveEndByAdmin());
                this.f59075Ub.f58896UK.mo63742a(LiveAudienceEndReason.LIVE_BANNED);
                return;
            }
            return;
        }
        if (i == 607) {
            this.f59077Xc = true;
            C14994c.m68254i("LiveExceptionService", "LIVE_KICKED_OUT_ROOM" + serverExceptionM63753l.errorMessage);
            this.f59074UI.setPlayerReleaseReason(pBHelperM63462ri.getPbClientStat().getBannedByAnchor());
            m63688aM(serverExceptionM63753l.errorMessage);
            return;
        }
        if (i == 80216) {
            C14994c.m68254i("LiveExceptionService", "LIVE_START_PLAY_OVER_LOAD" + serverExceptionM63753l.errorMessage);
            m63688aM(serverExceptionM63753l.errorMessage);
            return;
        }
        if (i < 600 || i == 608 || TextUtils.isEmpty(serverExceptionM63753l.errorMessage)) {
            return;
        }
        C14994c.m68254i("LiveExceptionService", "LIVE_START_PLAY_OVER_LOAD" + serverExceptionM63753l.errorMessage);
    }

    /* JADX INFO: renamed from: sF */
    public final void m63695sF() {
        if (this.f59075Ub.f58888UC.isAdded() && this.f59075Ub.f58895UJ.m63691sE()) {
            if (this.f59079Xe || this.f59074UI.isBuffering() || !this.f59074UI.isPlaying()) {
                m63693sH();
                this.f59074UI.setPlayerReleaseReason(C13637f.m63462ri().getPbClientStat().getLiveEndByAnchor());
                this.f59075Ub.f58896UK.mo63742a(LiveAudienceEndReason.ANCHOR_CLOSE);
                return;
            }
            m63692sG();
        }
    }

    /* JADX INFO: renamed from: sG */
    private void m63692sG() {
        if (this.f59078Xd == null) {
            AbstractRunnableC15583bi abstractRunnableC15583bi = new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.c.a.2
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13680a.m63687a(C13680a.this, true);
                    C13680a.this.m63695sF();
                }
            };
            this.f59078Xd = abstractRunnableC15583bi;
            C15599by.m71276a(abstractRunnableC15583bi, this, 5000L);
        }
    }

    /* JADX INFO: renamed from: sH */
    private void m63693sH() {
        Runnable runnable = this.f59078Xd;
        if (runnable != null) {
            C15599by.m71278b(runnable);
            this.f59078Xd = null;
        }
    }

    /* JADX INFO: renamed from: aM */
    private void m63688aM(final String str) {
        InterfaceC13642a interfaceC13642a = C13659b.f58877Tr;
        if (interfaceC13642a != null) {
            interfaceC13642a.mo63483rt();
        }
        C15599by.runOnUiThread(new Runnable() { // from class: com.kwad.components.core.innerEc.live.c.a.3
            @Override // java.lang.Runnable
            public final void run() {
                C15550ae.m70825V(C13680a.this.mActivity, str);
                C13680a.this.mActivity.finish();
            }
        });
    }
}
