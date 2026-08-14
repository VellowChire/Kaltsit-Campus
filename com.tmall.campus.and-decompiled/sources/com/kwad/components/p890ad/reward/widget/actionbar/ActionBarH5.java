package com.kwad.components.p890ad.reward.widget.actionbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class ActionBarH5 extends FrameLayout implements InterfaceC15645d {

    /* JADX INFO: renamed from: FS */
    private TextView f57783FS;

    /* JADX INFO: renamed from: FT */
    private InterfaceC13475a f57784FT;

    /* JADX INFO: renamed from: FU */
    private View f57785FU;

    /* JADX INFO: renamed from: gX */
    private TextView f57786gX;
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.widget.actionbar.ActionBarH5$a */
    public interface InterfaceC13475a {
        /* JADX INFO: renamed from: P */
        void mo61995P(boolean z);
    }

    public ActionBarH5(Context context) {
        super(context);
        m62213B(context);
    }

    public ActionBarH5(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m62213B(context);
    }

    public ActionBarH5(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m62213B(context);
    }

    /* JADX INFO: renamed from: B */
    private void m62213B(Context context) {
        C15668m.inflate(context, C14385R.layout.ksad_video_actionbar_h5, this);
        this.f57783FS = (TextView) findViewById(C14385R.id.ksad_h5_ad_desc);
        this.f57786gX = (TextView) findViewById(C14385R.id.ksad_h5_open_btn);
        this.f57785FU = findViewById(C14385R.id.ksad_download_bar_cover);
    }

    /* JADX INFO: renamed from: a */
    public final void m62216a(@NonNull AdTemplate adTemplate, InterfaceC13475a interfaceC13475a) {
        this.mAdTemplate = adTemplate;
        this.f57784FT = interfaceC13475a;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.f57783FS.setText(C15132a.m68791aA(adInfoM69168eO));
        this.f57786gX.setText(C15132a.m68801aK(adInfoM69168eO));
        setClickable(true);
        this.f57785FU.setClickable(true);
        new GestureDetectorOnGestureListenerC15649h(this.f57785FU, this);
        new GestureDetectorOnGestureListenerC15649h(this, this);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        m62215d(view, true);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.mAdTemplate, f, f2, f3, f4)) {
            m62215d(view, false);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m62215d(View view, final boolean z) {
        C13606a.m63178a(new C13606a.a(view.getContext()).m63206aJ(this.mAdTemplate).m63210aN(view == this.f57785FU ? 1 : 2).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.reward.widget.actionbar.ActionBarH5.1
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                if (ActionBarH5.this.f57784FT != null) {
                    ActionBarH5.this.f57784FT.mo61995P(z);
                }
            }
        }));
    }
}
