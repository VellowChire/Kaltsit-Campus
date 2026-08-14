package com.kwad.components.p890ad.splashscreen.p970e;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.p890ad.splashscreen.C13492d;
import com.kwad.components.p890ad.splashscreen.InterfaceC13494e;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.e.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13496b implements InterfaceC15645d {

    /* JADX INFO: renamed from: HV */
    private AbstractC13495a f57880HV;

    /* JADX INFO: renamed from: KS */
    private ViewStub f57881KS;

    /* JADX INFO: renamed from: KT */
    private ViewGroup f57882KT;

    /* JADX INFO: renamed from: KU */
    private View f57883KU;

    /* JADX INFO: renamed from: KV */
    private TextView f57884KV;

    /* JADX INFO: renamed from: KW */
    private boolean f57885KW;

    /* JADX INFO: renamed from: KX */
    @Nullable
    private InterfaceC13494e f57886KX;

    /* JADX INFO: renamed from: KY */
    private GestureDetectorOnGestureListenerC15649h f57887KY;

    @Nullable
    private AdInfo mAdInfo;

    @Nullable
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;

    @NonNull
    private ViewGroup mRootContainer;

    public C13496b(@NonNull ViewGroup viewGroup, ViewStub viewStub, boolean z, C13609d c13609d) {
        this.mRootContainer = viewGroup;
        this.f57881KS = viewStub;
        this.mApkDownloadHelper = c13609d;
        this.f57885KW = z;
    }

    /* JADX INFO: renamed from: a */
    public final void m62312a(@Nullable InterfaceC13494e interfaceC13494e) {
        this.f57886KX = interfaceC13494e;
    }

    /* JADX INFO: renamed from: ng */
    public final void m62314ng() {
        C14994c.m68247d("SplashActionBarNativeHelper", "rollBackToNative mRootViewStub: " + this.f57881KS);
        if (this.f57882KT == null) {
            ViewStub viewStub = this.f57881KS;
            if (viewStub != null && viewStub.getParent() != null) {
                this.f57882KT = (ViewGroup) this.f57881KS.inflate();
            } else {
                this.f57882KT = (ViewGroup) this.mRootContainer.findViewById(C14385R.id.ksad_splash_actionbar_native_root);
            }
            m62310i(this.f57882KT);
        }
        ViewGroup viewGroup = this.f57882KT;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m62310i(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        this.f57883KU = viewGroup.findViewById(C14385R.id.ksad_splash_actionbar_native);
        this.f57884KV = (TextView) viewGroup.findViewById(C14385R.id.ksad_splash_actionbar_text);
        this.f57887KY = new GestureDetectorOnGestureListenerC15649h(this.f57883KU.getContext(), this.f57883KU, this);
        m62307a(C13492d.m62287a(this.mAdTemplate, this.mAdInfo, this.mApkDownloadHelper, 4));
    }

    /* JADX INFO: renamed from: a */
    private void m62307a(C13492d c13492d) {
        if (c13492d == null) {
            return;
        }
        m62309af(c13492d.m62293lW());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: af */
    public void m62309af(String str) {
        TextView textView = this.f57884KV;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: j */
    private void m62311j(boolean z, boolean z2) {
        InterfaceC13494e interfaceC13494e = this.f57886KX;
        if (interfaceC13494e != null) {
            interfaceC13494e.mo62304i(z, z2);
        }
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        m62311j(true, view.equals(this.f57883KU));
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.mAdTemplate, f, f2, f3, f4)) {
            m62311j(false, view.equals(this.f57883KU));
        }
    }

    /* JADX INFO: renamed from: az */
    public final void m62313az(AdTemplate adTemplate) {
        AbstractC13495a abstractC13495a;
        this.mAdTemplate = adTemplate;
        AbstractC13495a abstractC13495a2 = this.f57880HV;
        if (abstractC13495a2 == null) {
            this.f57880HV = new AbstractC13495a(this.mRootContainer.getContext(), this.mAdTemplate) { // from class: com.kwad.components.ad.splashscreen.e.b.1
                {
                    super(adTemplate);
                }

                @Override // com.kwad.components.p890ad.splashscreen.p970e.AbstractC13495a
                /* JADX INFO: renamed from: k */
                public final void mo62306k(int i, String str) {
                    C13496b.this.m62309af(str);
                }
            };
        } else {
            abstractC13495a2.setAdTemplate(adTemplate);
        }
        if (adTemplate != null) {
            this.mAdInfo = C15136e.m69168eO(adTemplate);
        }
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d == null || (abstractC13495a = this.f57880HV) == null) {
            return;
        }
        c13609d.m63299b(abstractC13495a);
    }

    public final void onUnbind() {
        AbstractC13495a abstractC13495a;
        C13609d c13609d = this.mApkDownloadHelper;
        if (c13609d == null || (abstractC13495a = this.f57880HV) == null) {
            return;
        }
        c13609d.m63302c(abstractC13495a);
    }
}
