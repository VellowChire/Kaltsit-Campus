package com.kwad.components.core.page.p1025d.p1026a;

import android.view.View;
import android.widget.TextView;
import com.kwad.components.core.p1033r.C13935a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.page.d.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13858d extends AbstractC13855a {
    private View aet;
    private TextView aeu;
    private int aev;
    private Runnable aew = new Runnable() { // from class: com.kwad.components.core.page.d.a.d.1
        @Override // java.lang.Runnable
        public final void run() {
            if (!C13935a.m64598wm().m64607wp()) {
                if (C13858d.this.aev > 0) {
                    C13858d.this.aeu.setText(String.format("倒计时%d秒", Integer.valueOf(C13858d.this.aev)));
                    C13858d.m64244c(C13858d.this);
                    C13935a.m64598wm().m64601bW(C13858d.this.aev);
                    C15599by.runOnUiThreadDelay(this, 1000L);
                    return;
                }
                C13858d.this.aeu.setText("已获得权益");
                C15599by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.core.page.d.a.d.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C13858d.this.aet.setVisibility(8);
                    }
                }, 500L);
                C13935a.m64598wm().m64602ba(true);
                return;
            }
            C15599by.runOnUiThreadDelay(this, 500L);
        }
    };

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m64244c(C13858d c13858d) {
        int i = c13858d.aev;
        c13858d.aev = i - 1;
        return i;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.aet = findViewById(C14385R.id.ksad_web_reward_task_layout);
        this.aeu = (TextView) findViewById(C14385R.id.ksad_web_reward_task_text);
    }

    @Override // com.kwad.components.core.page.p1025d.p1026a.AbstractC13855a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.aev = C15132a.m68809aS(C15136e.m69168eO(this.adZ.mAdTemplate));
        C13935a.m64598wm().m64601bW(this.aev);
        m64246ur();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C15599by.m71278b(this.aew);
    }

    /* JADX INFO: renamed from: ur */
    private void m64246ur() {
        TextView textView;
        if (this.aet == null || (textView = this.aeu) == null) {
            return;
        }
        textView.setText(String.format("倒计时%d秒", Integer.valueOf(this.aev)));
        this.aet.setVisibility(0);
        C15599by.runOnUiThreadDelay(this.aew, 1000L);
    }
}
