package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.beizi.fusion.AbstractC6818zf;
import com.beizi.fusion.InterfaceC6812z9;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.link.LinkModel;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.beizi.fusion.g1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6213g1 extends C6296j1 {

    /* JADX INFO: renamed from: com.beizi.fusion.g1$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b extends AbstractC6308jd {

        /* JADX INFO: renamed from: a */
        private final c f24043a;

        /* JADX INFO: renamed from: b */
        private WeakReference f24044b;

        @Override // com.beizi.fusion.AbstractC6308jd
        /* JADX INFO: renamed from: a */
        public void mo21287a(Activity activity) {
            this.f24044b = new WeakReference(activity);
        }

        @Override // com.beizi.fusion.AbstractC6308jd
        /* JADX INFO: renamed from: b */
        public void mo21288b(Activity activity) {
            C6072b0.m20061a().m20063b().mo19420a(this);
            WeakReference weakReference = this.f24044b;
            if (weakReference == null || weakReference.get() != activity) {
                return;
            }
            this.f24043a.m21296g();
        }

        @Override // com.beizi.fusion.AbstractC6308jd
        /* JADX INFO: renamed from: d */
        public void mo21289d(Activity activity) {
            WeakReference weakReference = this.f24044b;
            if (weakReference == null || weakReference.get() != activity) {
                return;
            }
            this.f24044b = null;
            C6072b0.m20061a().m20063b().mo19420a(this);
            this.f24043a.m21295f();
        }

        private b(c cVar) {
            this.f24043a = cVar;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.g1$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements AbstractC6818zf.a {
        @Override // com.beizi.fusion.AbstractC6818zf.a
        /* JADX INFO: renamed from: a */
        public void mo21290a() {
            C6213g1.this.m21280a(InterfaceC6812z9.a.APP_NOT_INSTALLED);
        }

        @Override // com.beizi.fusion.AbstractC6818zf.a
        /* JADX INFO: renamed from: b */
        public void mo21291b() {
            C6213g1.this.m21280a(InterfaceC6812z9.a.INVOKE_DEEPLINK);
        }

        @Override // com.beizi.fusion.AbstractC6818zf.a
        /* JADX INFO: renamed from: c */
        public void mo21292c() {
            C6213g1.this.m21280a(InterfaceC6812z9.a.DEEPLINK_INVOKE_SUCCESS);
        }

        @Override // com.beizi.fusion.AbstractC6818zf.a
        /* JADX INFO: renamed from: d */
        public void mo21293d() {
            C6213g1.this.m21280a(InterfaceC6812z9.a.APP_INSTALLED);
        }

        @Override // com.beizi.fusion.AbstractC6818zf.a
        /* JADX INFO: renamed from: e */
        public void mo21294e() {
            C6213g1.this.m21280a(InterfaceC6812z9.a.DEEPLINK_INVOKE_FAILED);
        }

        /* JADX INFO: renamed from: f */
        public void m21295f() {
            C6213g1.this.m21280a(InterfaceC6812z9.a.DEEPLINK_INVOKE_ASSUME_SUCCESS);
        }

        /* JADX INFO: renamed from: g */
        public void m21296g() {
            C6213g1.this.m21280a(InterfaceC6812z9.a.DEEPLINK_INVOKE_ASSUME_REFUSE);
            if (C6213g1.this.f23358b == null || C6213g1.this.f23358b.getLink() == null) {
                return;
            }
            C6213g1 c6213g1 = C6213g1.this;
            c6213g1.m22197a(c6213g1.f23359c, C6213g1.this.f23358b.getLink());
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m21286b(Context context, String str) {
        m21285a(context, str);
    }

    @Override // com.beizi.fusion.C6296j1, com.beizi.fusion.AbstractC6305ja
    /* JADX INFO: renamed from: a */
    public void mo21284a(LinkModel linkModel, View view, int i) {
        if (linkModel == null || view == null) {
            return;
        }
        String deeplink = linkModel.getDeeplink();
        if (TextUtils.isEmpty(deeplink) || !m21285a(view.getContext(), deeplink)) {
            super.mo21284a(linkModel, view, i);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m21285a(Context context, String str) {
        c cVar = new c();
        C6072b0.m20061a().m20063b().mo19422b(new b(cVar));
        return AbstractC6818zf.m26318a(context, str, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m21280a(InterfaceC6812z9.a aVar) {
        this.f23357a.mo23767a(aVar, null, null);
    }
}
