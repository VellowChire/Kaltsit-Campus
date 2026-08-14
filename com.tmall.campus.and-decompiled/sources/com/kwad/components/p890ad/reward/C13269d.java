package com.kwad.components.p890ad.reward;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.C14013a;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14094y;
import com.kwad.components.p890ad.p932l.C13221b;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.C15229b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13269d extends C13221b {

    /* JADX INFO: renamed from: sq */
    private List<AdTemplate> f56564sq;

    /* JADX INFO: renamed from: sr */
    private boolean f56565sr;

    /* JADX INFO: renamed from: ss */
    private List<C13609d> f56566ss;

    /* JADX INFO: renamed from: st */
    private C14094y.b f56567st;

    @Override // com.kwad.components.p890ad.p932l.C13221b
    /* JADX INFO: renamed from: gF */
    public final boolean mo60608gF() {
        return false;
    }

    public C13269d(List<AdTemplate> list, @Nullable JSONObject jSONObject, C14094y.b bVar) {
        super(jSONObject, null);
        this.f56565sr = false;
        this.f56566ss = new ArrayList();
        this.f56564sq = list;
        this.f56567st = bVar;
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<AdTemplate> it = this.f56564sq.iterator();
        while (it.hasNext()) {
            this.f56566ss.add(new C13609d(it.next()));
        }
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    /* JADX INFO: renamed from: a */
    public final void mo60597a(FrameLayout frameLayout, AdBaseFrameLayout adBaseFrameLayout, AdTemplate adTemplate, C13609d c13609d, int i) {
        super.m60598a(frameLayout, adBaseFrameLayout, this.f56564sq, this.f56566ss);
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: gE */
    public final void mo60607gE() {
        super.mo60607gE();
        this.f56216ff.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.ad.reward.d.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return motionEvent.getAction() == 2;
            }
        });
    }

    /* JADX INFO: renamed from: gG */
    public final void m60971gG() {
        C14059az c14059az = this.f56219fk;
        if (c14059az != null) {
            c14059az.m65093yy();
        }
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    public final String getName() {
        return "MiddlePlayEndCard";
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    /* JADX INFO: renamed from: O */
    public final String mo60595O(AdTemplate adTemplate) {
        List<AdTemplate> list = this.f56564sq;
        if (list == null || list.size() < 2) {
            return super.mo60595O(adTemplate);
        }
        return C15133b.m69002cZ(this.f56564sq.get(1));
    }

    public final void setShowLandingPage(boolean z) {
        this.f56565sr = z;
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    /* JADX INFO: renamed from: b */
    public final void mo60604b(C15229b c15229b) {
        c15229b.setAdTemplateList(this.f56564sq);
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    /* JADX INFO: renamed from: a */
    public final void mo60601a(C14013a c14013a) {
        super.mo60601a(c14013a);
        List<AdTemplate> list = this.f56564sq;
        C14094y c14094y = new C14094y(new ArrayList(list.subList(1, list.size() - 1)));
        c14094y.m65139a(this.f56567st);
        c14013a.m64923a(c14094y);
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    /* JADX INFO: renamed from: gH */
    public final void mo60609gH() {
        C13350d.m61335a(this.mAdTemplate, true, "middle_play_end_card");
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    /* JADX INFO: renamed from: gI */
    public final void mo60610gI() {
        AdTemplate adTemplate = this.mAdTemplate;
        C13350d.m61336a(adTemplate, true, "middle_play_end_card", mo60595O(adTemplate));
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    /* JADX INFO: renamed from: gJ */
    public final void mo60611gJ() {
        AdTemplate adTemplate = this.mAdTemplate;
        C13350d.m61337a(adTemplate, true, "middle_play_end_card", mo60595O(adTemplate), System.currentTimeMillis() - getLoadTime());
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    /* JADX INFO: renamed from: cN */
    public final boolean mo60606cN() {
        if (this.f56565sr) {
            return this.f56212NR;
        }
        return super.mo60606cN();
    }
}
