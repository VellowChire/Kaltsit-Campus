package com.smartdigimkt.p1396r1;

import android.text.TextUtils;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1359l1.AbstractC18182s;
import com.smartdigimkt.p1372n2.C18333o;
import com.smartdigimkt.p1415u1.InterfaceC19011k;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.p1439y1.C19222e;
import com.smartdigimkt.sdk.basead.p1406ui.BaseATActivity;
import com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView;
import com.smartdigimkt.sdk.basead.p1406ui.CountDownView;
import com.smartdigimkt.sdk.basead.p1406ui.MuteImageView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebProgressBarView;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.r1.t0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18721t0 implements InterfaceC19011k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseScreenATView f68714a;

    public C18721t0(BaseScreenATView baseScreenATView) {
        this.f68714a = baseScreenATView;
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77556a() {
        BaseScreenATView baseScreenATView;
        C18333o c18333o;
        AbstractC18182s abstractC18182s = this.f68714a.f69123s0;
        if (abstractC18182s != null) {
            abstractC18182s.mo77016c();
        }
        if (this.f68714a.getATViewType() != 100) {
            this.f68714a.mo77767t();
        }
        BaseScreenATView baseScreenATView2 = this.f68714a;
        if (baseScreenATView2.f69038b.f66605r.f66804D != 1) {
            if (baseScreenATView2.getCloseView() != null && (c18333o = (baseScreenATView = this.f68714a).f69055s) != null) {
                c18333o.m77350a(baseScreenATView.getCloseView());
            }
            this.f68714a.mo77757c(2);
            return;
        }
        baseScreenATView2.f69048l = true;
        if (baseScreenATView2.f69102U) {
            baseScreenATView2.mo77773z();
        } else {
            baseScreenATView2.mo77747E();
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77557a(int i) {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: b */
    public final void mo77560b() {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: b */
    public final void mo77561b(long j) {
        if (this.f68714a.f69043g) {
            return;
        }
        this.f68714a.mo77752a(j);
        this.f68714a.mo77755b(j);
        BaseScreenATView baseScreenATView = this.f68714a;
        if (!baseScreenATView.f69125u0) {
            baseScreenATView.mo77758d(0);
            BaseScreenATView baseScreenATView2 = this.f68714a;
            MuteImageView muteImageView = baseScreenATView2.f69117m0;
            if (muteImageView != null && muteImageView.getVisibility() != 0) {
                baseScreenATView2.f69117m0.setVisibility(0);
            }
            this.f68714a.f69125u0 = true;
        }
        BaseScreenATView baseScreenATView3 = this.f68714a;
        int i = baseScreenATView3.f69090I;
        if (i >= 0 && j >= i) {
            baseScreenATView3.m77746D();
        }
        if (this.f68714a.getATViewType() != 100) {
            BaseScreenATView baseScreenATView4 = this.f68714a;
            if (j >= baseScreenATView4.f69100S) {
                baseScreenATView4.mo77767t();
            }
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: c */
    public final void mo77562c() {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: d */
    public final void mo77563d() {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: e */
    public final void mo77564e() {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: f */
    public final void mo77565f() {
        if (this.f68714a.f69051o != null) {
            HashMap map = new HashMap();
            BasePlayerView basePlayerView = this.f68714a.f69050n.f70819h;
            map.put("video_length", Long.valueOf(basePlayerView != null ? basePlayerView.getVideoLength() : 0L));
            this.f68714a.f69051o.m76932a(map);
        }
        this.f68714a.mo77750H();
        this.f68714a.m77738j();
        AbstractC18182s abstractC18182s = this.f68714a.f69123s0;
        if (abstractC18182s != null) {
            abstractC18182s.mo77017d();
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: g */
    public final void mo77566g() {
        BaseScreenATView baseScreenATView = this.f68714a;
        C19221d c19221d = baseScreenATView.f69050n;
        if (c19221d != null) {
            long jM78198a = c19221d.m78198a();
            if (baseScreenATView.f69094M && baseScreenATView.f69091J == -1) {
                long j = baseScreenATView.f69092K;
                if (j != 0) {
                    baseScreenATView.f69091J = jM78198a;
                    if (j > 0) {
                        baseScreenATView.f69093L = jM78198a + j;
                    }
                    baseScreenATView.mo77748F();
                }
            }
        }
        BaseScreenATView baseScreenATView2 = this.f68714a;
        AbstractC18075d abstractC18075d = baseScreenATView2.f69038b.f66605r;
        if ((abstractC18075d == null || abstractC18075d.f66874b != 1) && !baseScreenATView2.m77766s()) {
            return;
        }
        this.f68714a.mo77723a(1, 3);
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77559a(C17633f c17633f) {
        BaseScreenATView baseScreenATView = this.f68714a;
        baseScreenATView.f69048l = true;
        AbstractC18182s abstractC18182s = baseScreenATView.f69123s0;
        if (abstractC18182s != null) {
            C18699q c18699q = (C18699q) abstractC18182s;
            if (TextUtils.equals(c18699q.f68680d, "1")) {
                c18699q.f68680d = "3";
                BaseATActivity baseATActivity = c18699q.f68681e;
                baseATActivity.m77718a("6-".concat(baseATActivity.f69033w - baseATActivity.f69034x <= 0 ? "2" : "1"), 0L);
            }
        }
        this.f68714a.m77753a(c17633f);
        if (this.f68714a.getATViewType() != 100) {
            BaseScreenATView baseScreenATView2 = this.f68714a;
            if (baseScreenATView2.f69038b.f66605r.f66943y == 1) {
                baseScreenATView2.mo77767t();
            }
        }
        C19222e c19222e = this.f68714a.f69121q0;
        if (c19222e != null) {
            CountDownView countDownView = c19222e.f70832b;
            if (countDownView != null) {
                countDownView.refreshToEnd();
            }
            WebProgressBarView webProgressBarView = c19222e.f70833c;
            if (webProgressBarView != null) {
                webProgressBarView.setProgress(100);
            }
        }
        BaseScreenATView baseScreenATView3 = this.f68714a;
        if (!baseScreenATView3.f69102U) {
            baseScreenATView3.m77738j();
            this.f68714a.mo77747E();
        } else {
            baseScreenATView3.mo77773z();
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19011k
    /* JADX INFO: renamed from: a */
    public final void mo77558a(long j) {
        BaseScreenATView baseScreenATView = this.f68714a;
        baseScreenATView.f69099R = j;
        AbstractC18182s abstractC18182s = baseScreenATView.f69123s0;
        if (abstractC18182s != null) {
            C18699q c18699q = (C18699q) abstractC18182s;
            if (TextUtils.equals(c18699q.f68680d, "1")) {
                c18699q.f68680d = "2";
            }
            BaseATActivity baseATActivity = c18699q.f68681e;
            baseATActivity.m77718a("5-".concat(baseATActivity.f69033w - baseATActivity.f69034x <= 0 ? "2" : "1"), 0L);
        }
        this.f68714a.setCountDownDuration(j);
    }
}
