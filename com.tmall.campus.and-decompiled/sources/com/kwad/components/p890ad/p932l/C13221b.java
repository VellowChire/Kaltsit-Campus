package com.kwad.components.p890ad.p932l;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.AbstractC14018c;
import com.kwad.components.core.webview.C14013a;
import com.kwad.components.core.webview.C14017b;
import com.kwad.components.core.webview.jshandler.C14036ac;
import com.kwad.components.core.webview.jshandler.C14044ak;
import com.kwad.components.core.webview.jshandler.C14048ao;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14066bf;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.wrapper.C15668m;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.l.b */
/* JADX INFO: loaded from: classes5.dex */
public class C13221b {

    /* JADX INFO: renamed from: Dl */
    private C14066bf f56208Dl;

    /* JADX INFO: renamed from: NQ */
    protected View f56211NQ;

    /* JADX INFO: renamed from: NS */
    private String f56213NS;

    /* JADX INFO: renamed from: NT */
    private a f56214NT;

    /* JADX INFO: renamed from: NU */
    @Nullable
    private b f56215NU;

    /* JADX INFO: renamed from: ff */
    protected KsAdWebView f56216ff;

    /* JADX INFO: renamed from: fi */
    protected C15229b f56217fi;

    /* JADX INFO: renamed from: fk */
    protected C14059az f56219fk;

    /* JADX INFO: renamed from: fl */
    @Nullable
    private InterfaceC15249a f56220fl;

    /* JADX INFO: renamed from: fu */
    private FrameLayout f56222fu;

    /* JADX INFO: renamed from: gN */
    private AdBaseFrameLayout f56223gN;

    /* JADX INFO: renamed from: jp */
    private C14017b f56224jp;
    protected AdTemplate mAdTemplate;

    @Nullable
    private JSONObject mReportExtData;

    /* JADX INFO: renamed from: NO */
    private List<AdTemplate> f56209NO = new ArrayList();

    /* JADX INFO: renamed from: NP */
    @NonNull
    private List<C13609d> f56210NP = new ArrayList();

    /* JADX INFO: renamed from: fj */
    private int f56218fj = -1;

    /* JADX INFO: renamed from: NR */
    protected boolean f56212NR = false;

    /* JADX INFO: renamed from: jq */
    private AbstractC14018c f56225jq = new AbstractC14018c() { // from class: com.kwad.components.ad.l.b.1
        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo59851a(C14013a c14013a, C15229b c15229b) {
            C13221b c13221b = C13221b.this;
            c13221b.f56217fi = c15229b;
            c13221b.mo60604b(c15229b);
            C13221b.this.mo60601a(c14013a);
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo60614a(WebCloseStatus webCloseStatus) {
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.l.b.1.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (C13221b.this.f56214NT != null) {
                        C13221b.this.f56214NT.mo60615jX();
                    }
                }
            });
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo59853a(C14052as.a aVar) {
            C13221b.this.f56218fj = aVar.status;
            C14994c.m68254i("PlayEndWebCard", C13221b.this.getName() + "updatePageStatus mPageState: " + aVar + "，targetUrl: " + C13221b.this.f56213NS);
            if (!aVar.isSuccess() || C13221b.this.f56215NU == null) {
                return;
            }
            C13221b.this.f56215NU.mo60616jg();
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo59854a(C14059az c14059az) {
            C13221b.this.f56219fk = c14059az;
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        /* JADX INFO: renamed from: a */
        public final void mo59855a(C15252a c15252a) {
            if (C13221b.this.f56220fl != null) {
                C13221b.this.f56220fl.mo59194a(c15252a);
            }
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        public final void onReceivedHttpError(int i, String str, String str2) {
            C13221b.this.f56212NR = false;
        }

        @Override // com.kwad.components.core.webview.AbstractC14018c
        public final void onPageFinished() {
            C13221b c13221b = C13221b.this;
            c13221b.f56212NR = true;
            c13221b.mo60611gJ();
        }
    };

    /* JADX INFO: renamed from: fn */
    private C14044ak.b f56221fn = new C14044ak.b() { // from class: com.kwad.components.ad.l.b.2
        @Override // com.kwad.components.core.webview.jshandler.C14044ak.b
        /* JADX INFO: renamed from: a */
        public final void mo59365a(C14044ak.a aVar) {
            C13221b.this.m60613os();
        }
    };

    /* JADX INFO: renamed from: com.kwad.components.ad.l.b$a */
    public interface a {
        /* JADX INFO: renamed from: jX */
        void mo60615jX();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.l.b$b */
    public interface b {
        /* JADX INFO: renamed from: jg */
        void mo60616jg();
    }

    /* JADX INFO: renamed from: gF */
    public boolean mo60608gF() {
        return true;
    }

    /* JADX INFO: renamed from: gH */
    public void mo60609gH() {
    }

    /* JADX INFO: renamed from: gI */
    public void mo60610gI() {
    }

    /* JADX INFO: renamed from: gJ */
    public void mo60611gJ() {
    }

    public C13221b() {
    }

    public C13221b(@Nullable JSONObject jSONObject, @Nullable String str) {
        this.mReportExtData = jSONObject;
        this.f56213NS = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m60602a(InterfaceC15249a interfaceC15249a) {
        this.f56220fl = interfaceC15249a;
    }

    /* JADX INFO: renamed from: a */
    public final void m60596a(FrameLayout frameLayout, AdBaseFrameLayout adBaseFrameLayout, AdTemplate adTemplate, @Nullable C13609d c13609d) {
        mo60597a(frameLayout, adBaseFrameLayout, adTemplate, c13609d, 0);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public void mo60597a(FrameLayout frameLayout, AdBaseFrameLayout adBaseFrameLayout, AdTemplate adTemplate, C13609d c13609d, int i) {
        this.f56210NP.add(c13609d);
        this.f56223gN = adBaseFrameLayout;
        this.f56222fu = frameLayout;
        this.mAdTemplate = adTemplate;
        mo60607gE();
    }

    /* JADX INFO: renamed from: a */
    public final void m60598a(FrameLayout frameLayout, AdBaseFrameLayout adBaseFrameLayout, List<AdTemplate> list, List<C13609d> list2) {
        this.f56210NP = list2;
        this.f56223gN = adBaseFrameLayout;
        this.f56222fu = frameLayout;
        if (list != null && list.size() > 0) {
            this.f56209NO = list;
            this.mAdTemplate = list.get(0);
        }
        mo60607gE();
    }

    private static int getLayoutId() {
        return C14385R.layout.ksad_ad_web_card_layout;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: gE */
    public void mo60607gE() {
        this.f56222fu.removeAllViews();
        this.f56222fu.setVisibility(4);
        this.f56211NQ = C15668m.inflate(this.f56222fu.getContext(), getLayoutId(), this.f56222fu);
        KsAdWebView ksAdWebView = (KsAdWebView) this.f56222fu.findViewById(C14385R.id.ksad_web_card_webView);
        this.f56216ff = ksAdWebView;
        if (ksAdWebView != null) {
            boolean z = false;
            ksAdWebView.setBackgroundColor(0);
            this.f56216ff.getBackground().setAlpha(0);
            this.f56224jp = new C14017b();
            C14017b.a aVarM64970f = new C14017b.a().m64967bi(this.mAdTemplate).m64969bu(mo60595O(this.mAdTemplate)).m64971f(this.f56216ff).m64972f(this.mReportExtData).m64974m(this.f56223gN).m64970f(this.f56210NP.get(0));
            if (this.f56210NP.size() > 1 && this.f56209NO.size() > 1) {
                z = true;
            }
            this.f56224jp.m64956a(aVarM64970f.m64968bj(z).m64964a(this.f56225jq));
            this.f56216ff.loadUrl(mo60595O(this.mAdTemplate));
            mo60609gH();
        }
    }

    /* JADX INFO: renamed from: aj */
    public final void m60603aj(boolean z) {
        this.f56208Dl.m65106aj(true);
    }

    /* JADX INFO: renamed from: b */
    public void mo60604b(C15229b c15229b) {
        c15229b.setAdTemplate(this.mAdTemplate);
    }

    /* JADX INFO: renamed from: a */
    public final void m60600a(@Nullable b bVar) {
        this.f56215NU = bVar;
        this.f56222fu.setVisibility(4);
        this.f56218fj = -1;
        String strMo60595O = mo60595O(this.mAdTemplate);
        C14994c.m68247d("PlayEndWebCard", "startPreloadWebView url : " + strMo60595O);
        if (TextUtils.isEmpty(strMo60595O) || this.f56216ff == null) {
            return;
        }
        mo60610gI();
        this.f56216ff.loadUrl(strMo60595O);
    }

    public final long getLoadTime() {
        KsAdWebView ksAdWebView = this.f56216ff;
        if (ksAdWebView != null) {
            return ksAdWebView.getLoadTime();
        }
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    public final void m60599a(a aVar) {
        this.f56214NT = aVar;
    }

    public String getName() {
        return "PlayEndWebCard";
    }

    /* JADX INFO: renamed from: O */
    public String mo60595O(AdTemplate adTemplate) {
        String str = this.f56213NS;
        return str == null ? C15133b.m69056dj(this.mAdTemplate) : str;
    }

    /* JADX INFO: renamed from: a */
    public void mo60601a(C14013a c14013a) {
        if (this.f56210NP.size() > 1 && this.f56209NO.size() > 1) {
            c14013a.m64923a(new C14036ac(this.f56217fi, this.f56210NP.get(0), this.f56220fl, (byte) 0));
            c14013a.m64923a(new C14095z(this.f56217fi, this.f56210NP, this.f56220fl));
            c14013a.m64923a(new C14048ao(this.f56209NO, this.f56210NP));
        }
        C14066bf c14066bf = new C14066bf();
        this.f56208Dl = c14066bf;
        c14013a.m64923a(c14066bf);
        c14013a.m64923a(new C14044ak(this.f56221fn));
    }

    /* JADX INFO: renamed from: cN */
    public boolean mo60606cN() {
        return this.f56218fj == 1;
    }

    /* JADX INFO: renamed from: bc */
    public final boolean m60605bc() {
        if (mo60606cN()) {
            C14059az c14059az = this.f56219fk;
            if (c14059az != null) {
                c14059az.m65092yx();
            }
            FrameLayout frameLayout = this.f56222fu;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            if (this.f56219fk == null || !mo60608gF()) {
                return true;
            }
            this.f56219fk.m65093yy();
            return true;
        }
        FrameLayout frameLayout2 = this.f56222fu;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(4);
        }
        m60592bs();
        return false;
    }

    /* JADX INFO: renamed from: os */
    public final void m60613os() {
        if (C15609cb.m71318a(this.f56216ff, 50, false)) {
            C14059az c14059az = this.f56219fk;
            if (c14059az != null) {
                c14059az.m65094yz();
            }
            this.f56222fu.setVisibility(4);
            C14059az c14059az2 = this.f56219fk;
            if (c14059az2 != null) {
                c14059az2.m65089yA();
            }
        }
    }

    /* JADX INFO: renamed from: bs */
    private void m60592bs() {
        String str;
        int i = this.f56218fj;
        if (i == -1) {
            str = "timeout";
        } else if (i != 1) {
            str = "h5error";
        } else {
            str = "others";
        }
        C14994c.m68256w("PlayEndWebCard", "show webCard fail, reason: " + str);
    }

    public final void release() {
        this.f56215NU = null;
    }

    /* JADX INFO: renamed from: oe */
    public final void m60612oe() {
        C14017b c14017b = this.f56224jp;
        if (c14017b != null) {
            c14017b.m64958kV();
        }
    }
}
