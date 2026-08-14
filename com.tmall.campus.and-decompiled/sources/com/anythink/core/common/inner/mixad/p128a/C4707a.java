package com.anythink.core.common.inner.mixad.p128a;

import android.content.Context;
import android.view.View;
import com.anythink.core.api.bridge.IATBaseAdAdapter;
import com.anythink.core.common.inner.p136ui.thirdparty.C4805a;
import com.anythink.core.common.inner.p136ui.thirdparty.ThirdPartySplashBannerATView;
import com.anythink.core.common.p145l.p147b.p148a.InterfaceC4825a;
import com.anythink.core.common.p145l.p147b.p148a.InterfaceC4826b;
import com.anythink.core.common.p145l.p147b.p148a.InterfaceC4827c;
import com.anythink.core.common.p145l.p151d.C4834a;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.a.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4707a implements InterfaceC4825a {

    /* JADX INFO: renamed from: a */
    private Context f13948a;

    /* JADX INFO: renamed from: b */
    private InterfaceC4826b f13949b;

    /* JADX INFO: renamed from: c */
    private IATBaseAdAdapter f13950c;

    /* JADX INFO: renamed from: d */
    private int f13951d;

    public C4707a(C4834a c4834a) {
        if (c4834a == null) {
            return;
        }
        this.f13948a = c4834a.m11465a();
        this.f13949b = c4834a.m11474i();
        this.f13950c = c4834a.m11471f();
        this.f13951d = c4834a.m11464a("countdown");
    }

    @Override // com.anythink.core.common.p145l.p147b.p148a.InterfaceC4825a
    /* JADX INFO: renamed from: a */
    public final InterfaceC4827c mo10928a() {
        if (this.f13948a == null) {
            return null;
        }
        IATBaseAdAdapter iATBaseAdAdapter = this.f13950c;
        View mixView = iATBaseAdAdapter != null ? iATBaseAdAdapter.getMixView() : null;
        if (mixView == null) {
            return null;
        }
        ThirdPartySplashBannerATView thirdPartySplashBannerATView = new ThirdPartySplashBannerATView(this.f13948a);
        thirdPartySplashBannerATView.addBannerView(mixView);
        thirdPartySplashBannerATView.addCountDownView(this.f13951d, new AnonymousClass1());
        return thirdPartySplashBannerATView;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC4827c m10926a(View view) {
        ThirdPartySplashBannerATView thirdPartySplashBannerATView = new ThirdPartySplashBannerATView(this.f13948a);
        thirdPartySplashBannerATView.addBannerView(view);
        thirdPartySplashBannerATView.addCountDownView(this.f13951d, new AnonymousClass1());
        return thirdPartySplashBannerATView;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.a.a$1, reason: invalid class name */
    public class AnonymousClass1 implements C4805a.a {
        public AnonymousClass1() {
        }

        @Override // com.anythink.core.common.inner.p136ui.thirdparty.C4805a.a
        /* JADX INFO: renamed from: a */
        public final void mo10929a(int i) {
            if (C4707a.this.f13949b != null) {
                C4707a.this.f13949b.mo11453a(i);
                C4707a.this.f13949b = null;
            }
            if (C4707a.this.f13950c != null) {
                C4707a.this.f13950c.destory();
            }
        }
    }
}
