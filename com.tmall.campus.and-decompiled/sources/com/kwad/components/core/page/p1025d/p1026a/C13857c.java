package com.kwad.components.core.page.p1025d.p1026a;

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.components.p890ad.p892b.InterfaceC13036h;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.page.d.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13857c extends AbstractC13855a {
    private LinearLayout aej;
    private TextView aek;
    private TextView ael;
    private TextView aem;
    private TextView aen;
    private int aeo;
    private boolean aep = false;
    private boolean aeq = false;
    private Runnable aer = new Runnable() { // from class: com.kwad.components.core.page.d.a.c.1
        @Override // java.lang.Runnable
        public final void run() {
            if (!C13857c.this.aep) {
                if (C13857c.this.aeo <= 0) {
                    C13857c.this.aek.setText("任务已完成");
                    C13857c.this.ael.setVisibility(8);
                    C13857c.this.aem.setVisibility(8);
                    C13857c.this.aen.setVisibility(8);
                    InterfaceC13036h interfaceC13036h = (InterfaceC13036h) C14513d.m67002f(InterfaceC13036h.class);
                    if (interfaceC13036h != null && !C13857c.this.aeq) {
                        interfaceC13036h.notifyRewardVerify();
                    }
                } else {
                    C13857c.this.m64239uo();
                    C15599by.runOnUiThreadDelay(this, 1000L);
                }
                C13857c.m64237i(C13857c.this);
                return;
            }
            C15599by.runOnUiThreadDelay(this, 500L);
        }
    };

    /* JADX INFO: renamed from: Bq */
    private final InterfaceC14963c f59348Bq = new AbstractC14964d() { // from class: com.kwad.components.core.page.d.a.c.2
        @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
        /* JADX INFO: renamed from: onActivityResumed */
        public final void mo60123d(Activity activity) {
            super.mo60123d(activity);
            C13857c.this.aep = false;
        }

        @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
        /* JADX INFO: renamed from: onActivityPaused */
        public final void mo60122c(Activity activity) {
            super.mo60122c(activity);
            C13857c.this.aep = true;
        }
    };

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m64237i(C13857c c13857c) {
        int i = c13857c.aeo;
        c13857c.aeo = i - 1;
        return i;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.aej = (LinearLayout) findViewById(C14385R.id.ksad_reward_land_page_open_tip);
        this.aek = (TextView) findViewById(C14385R.id.ksad_reward_land_page_open_desc);
        this.ael = (TextView) findViewById(C14385R.id.ksad_reward_land_page_open_minute);
        this.aem = (TextView) findViewById(C14385R.id.ksad_reward_land_page_open_colon);
        this.aen = (TextView) findViewById(C14385R.id.ksad_reward_land_page_open_second);
    }

    @Override // com.kwad.components.core.page.p1025d.p1026a.AbstractC13855a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C14962b.m68046LW();
        C14962b.m68049a(this.f59348Bq);
        this.aeo = C14969e.m68130JY();
        m64238un();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C14962b.m68046LW();
        C14962b.m68050b(this.f59348Bq);
        C15599by.m71278b(this.aer);
    }

    /* JADX INFO: renamed from: un */
    private void m64238un() {
        this.aej.setVisibility(0);
        if (this.adZ.mAdTemplate.mRewardVerifyCalled) {
            this.aek.setText("任务已完成");
            this.ael.setVisibility(8);
            this.aem.setVisibility(8);
            this.aen.setVisibility(8);
            return;
        }
        m64239uo();
        C15599by.runOnUiThreadDelay(this.aer, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: uo */
    public void m64239uo() {
        this.ael.setText(m64240up());
        this.aen.setText(m64241uq());
    }

    /* JADX INFO: renamed from: up */
    private String m64240up() {
        int i = this.aeo / 60;
        if (i >= 10) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            return sb.toString();
        }
        return "0" + i;
    }

    /* JADX INFO: renamed from: uq */
    private String m64241uq() {
        int i = this.aeo % 60;
        if (i >= 10) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            return sb.toString();
        }
        return "0" + i;
    }
}
