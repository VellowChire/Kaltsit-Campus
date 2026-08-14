package com.beizi.fusion;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.beizi.fusion.InterfaceC6197fd;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.OptimizeModel;

/* JADX INFO: renamed from: com.beizi.fusion.yk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6795yk implements InterfaceC6815zc, InterfaceC6785ya {

    /* JADX INFO: renamed from: a */
    protected final C6168ed f27822a = new C6168ed();

    /* JADX INFO: renamed from: b */
    protected OptimizeModel f27823b;

    /* JADX INFO: renamed from: c */
    private InterfaceC6196fc f27824c;

    /* JADX INFO: renamed from: d */
    protected View f27825d;

    /* JADX INFO: renamed from: e */
    protected b f27826e;

    /* JADX INFO: renamed from: com.beizi.fusion.yk$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            b bVar = C6795yk.this.f27826e;
            if (bVar != null) {
                bVar.mo19664a(view, motionEvent);
            }
            if (motionEvent.getAction() == 1) {
                C6795yk.this.m26176c();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.yk$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo19664a(View view, MotionEvent motionEvent);
    }

    public C6795yk(Context context) {
    }

    @Override // com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: b */
    public void mo21063b() {
    }

    /* JADX INFO: renamed from: c */
    public void m26176c() {
        C6168ed c6168ed = this.f27822a;
        InterfaceC6197fd.a aVar = InterfaceC6197fd.a.OPTIMIZE_INTERACTIVE_TRIGGER;
        c6168ed.m21047a(aVar, this.f27825d, null);
        InterfaceC6196fc interfaceC6196fc = this.f27824c;
        if (interfaceC6196fc != null) {
            interfaceC6196fc.mo20514a(this.f27825d, aVar.getEventCode());
        }
    }

    @Override // com.beizi.fusion.InterfaceC6785ya
    /* JADX INFO: renamed from: d */
    public InterfaceC6757xa mo20438d() {
        return this.f27822a;
    }

    /* JADX INFO: renamed from: e */
    public void m26177e() {
        this.f27825d = null;
        mo21063b();
    }

    /* JADX INFO: renamed from: b */
    public void mo21112b(OptimizeModel optimizeModel) {
        View view = this.f27825d;
        if (view != null) {
            view.setOnTouchListener(new a());
        }
    }

    @Override // com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo21101a(View view, EnumC6127d enumC6127d) {
        this.f27825d = view;
        this.f27822a.m21048a((Object) null);
    }

    @Override // com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public void mo21058a() {
        this.f27822a.mo21044a();
    }

    @Override // com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a */
    public void mo21062a(InterfaceC6196fc interfaceC6196fc) {
        this.f27824c = interfaceC6196fc;
    }

    @Override // com.beizi.fusion.InterfaceC6815zc
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo24075a(OptimizeModel optimizeModel) {
        this.f27823b = optimizeModel;
        mo21112b(optimizeModel);
    }

    /* JADX INFO: renamed from: a */
    public void m26175a(b bVar) {
        this.f27826e = bVar;
    }
}
