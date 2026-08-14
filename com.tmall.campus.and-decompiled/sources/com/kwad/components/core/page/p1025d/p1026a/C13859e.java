package com.kwad.components.core.page.p1025d.p1026a;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.webview.KsAdWebView;

/* JADX INFO: renamed from: com.kwad.components.core.page.d.a.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13859e extends AbstractC13855a {
    private LinearLayout adg;
    private TextView adh;
    private ImageView adi;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.core.page.p1025d.p1026a.AbstractC13855a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        m64248us();
    }

    /* JADX INFO: renamed from: us */
    private void m64248us() {
        this.adg = (LinearLayout) findViewById(C14385R.id.ksad_web_tip_bar);
        if (!TextUtils.isEmpty(this.adZ.mPageTitle)) {
            this.adg.setVisibility(8);
            return;
        }
        this.adh = (TextView) findViewById(C14385R.id.ksad_web_tip_bar_textview);
        ImageView imageView = (ImageView) findViewById(C14385R.id.ksad_web_tip_close_btn);
        this.adi = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.d.a.e.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C13859e.this.adg.setVisibility(8);
            }
        });
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.adZ.mAdTemplate);
        boolean zM68850bF = C15132a.m68850bF(adInfoM69168eO);
        String strM68846bB = C15132a.m68846bB(adInfoM69168eO);
        if (zM68850bF) {
            this.adg.setVisibility(0);
            this.adh.setText(strM68846bB);
            this.adh.setSelected(true);
        } else {
            this.adg.setVisibility(8);
        }
        this.adZ.m64221a(m64249ut());
    }

    @NonNull
    /* JADX INFO: renamed from: ut */
    private KsAdWebView.InterfaceC15222c m64249ut() {
        return new KsAdWebView.InterfaceC15222c() { // from class: com.kwad.components.core.page.d.a.e.2
            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15222c
            /* JADX INFO: renamed from: uu */
            public final void mo64250uu() {
                if (C13859e.this.adZ.m64223tV() && C13859e.this.adg.getVisibility() == 0) {
                    C13859e.this.adg.setVisibility(8);
                }
            }
        };
    }
}
