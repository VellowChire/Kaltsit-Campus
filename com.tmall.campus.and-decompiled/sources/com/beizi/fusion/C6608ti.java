package com.beizi.fusion;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.OptimizeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.par.ClickAreaParams;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.par.SlideParams;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt.AreaOptimizeFrame;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt.BaseOptimizeFrame;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt.SlideOptimizeFrame;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.opt.TouchOptimizeFrame;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.beizi.fusion.ti */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6608ti {

    /* JADX INFO: renamed from: a */
    private final OptimizeModel f26495a;

    /* JADX INFO: renamed from: b */
    private final Context f26496b;

    /* JADX INFO: renamed from: c */
    private InterfaceC6196fc f26497c;

    /* JADX INFO: renamed from: d */
    private WeakReference f26498d;

    /* JADX INFO: renamed from: e */
    private BaseOptimizeFrame f26499e;

    /* JADX INFO: renamed from: f */
    private BaseOptimizeFrame f26500f;

    /* JADX INFO: renamed from: g */
    private BaseOptimizeFrame f26501g;

    /* JADX INFO: renamed from: h */
    private BaseOptimizeFrame f26502h;

    /* JADX INFO: renamed from: i */
    private InterfaceC6197fd f26503i;

    /* JADX INFO: renamed from: j */
    private final Handler f26504j;

    /* JADX INFO: renamed from: com.beizi.fusion.ti$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f26505a;

        public a(View view) {
            this.f26505a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.f26505a.getContext();
            if (context == null || !(this.f26505a instanceof ViewGroup)) {
                return;
            }
            C6608ti c6608ti = C6608ti.this;
            c6608ti.f26500f = c6608ti.m24659b(context);
            if (C6608ti.this.f26500f != null) {
                C6608ti c6608ti2 = C6608ti.this;
                c6608ti2.m24647a("opt", c6608ti2.f26500f);
                C6608ti.this.f26500f.addToWindow();
            }
            C6608ti c6608ti3 = C6608ti.this;
            c6608ti3.f26499e = c6608ti3.m24660c(context);
            if (C6608ti.this.f26499e != null) {
                C6608ti c6608ti4 = C6608ti.this;
                c6608ti4.m24647a("opts", c6608ti4.f26499e);
                C6608ti.this.f26499e.linkedTo(this.f26505a);
                C6608ti.this.f26499e.addToWindow();
            }
            C6608ti c6608ti5 = C6608ti.this;
            c6608ti5.f26502h = c6608ti5.m24658b();
            if (C6608ti.this.f26502h != null) {
                C6608ti c6608ti6 = C6608ti.this;
                c6608ti6.m24647a("optt", c6608ti6.f26502h);
                C6608ti.this.f26502h.linkedTo(this.f26505a);
                C6608ti.this.f26502h.addToWindow();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ti$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f26507a;

        public b(View view) {
            this.f26507a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.f26507a.getContext();
            if (context != null) {
                C6608ti c6608ti = C6608ti.this;
                c6608ti.f26501g = c6608ti.m24654a(context);
                if (C6608ti.this.f26501g != null) {
                    C6608ti c6608ti2 = C6608ti.this;
                    c6608ti2.m24647a("opt", c6608ti2.f26501g);
                    C6608ti.this.f26501g.linkedTo(this.f26507a);
                    C6608ti.this.f26501g.addToWindow();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ti$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6608ti.this.f26499e != null) {
                C6608ti.this.f26499e.removeFromParent();
            }
            if (C6608ti.this.f26501g != null) {
                C6608ti.this.f26501g.removeFromParent();
            }
            if (C6608ti.this.f26500f != null) {
                C6608ti.this.f26500f.removeFromParent();
            }
            if (C6608ti.this.f26502h != null) {
                C6608ti.this.f26502h.removeFromParent();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ti$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6608ti.this.f26501g != null) {
                C6608ti.this.f26501g.onViewHide();
            }
            if (C6608ti.this.f26499e != null) {
                C6608ti.this.f26499e.onViewHide();
            }
        }
    }

    public C6608ti(Context context, OptimizeModel optimizeModel) {
        this.f26496b = context.getApplicationContext();
        this.f26495a = optimizeModel;
        this.f26504j = new Handler(context.getMainLooper());
    }

    /* JADX INFO: renamed from: e */
    public void m24663e() {
        this.f26504j.post(new c());
    }

    /* JADX INFO: renamed from: b */
    public BaseOptimizeFrame m24658b() {
        boolean zM23798a = AbstractC6500pl.m23798a(this.f26495a.getTouchDownNum());
        boolean zM23798a2 = AbstractC6500pl.m23798a(this.f26495a.getHoldSlideNum());
        if (zM23798a || zM23798a2) {
            return new TouchOptimizeFrame(this.f26496b, this.f26495a, zM23798a, zM23798a2);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public BaseOptimizeFrame m24660c(Context context) {
        SlideParams slide = this.f26495a.getSlide();
        if (slide == null || !AbstractC6500pl.m23798a(slide.getRandomNum())) {
            return null;
        }
        return new SlideOptimizeFrame(context, this.f26495a);
    }

    /* JADX INFO: renamed from: d */
    public void m24662d() {
        BaseOptimizeFrame baseOptimizeFrame = this.f26499e;
        if (baseOptimizeFrame != null) {
            baseOptimizeFrame.onViewReappear();
        }
    }

    /* JADX INFO: renamed from: a */
    public BaseOptimizeFrame m24654a(Context context) {
        ClickAreaParams clickArea = this.f26495a.getClickArea();
        if (clickArea == null || !AbstractC6500pl.m23798a(clickArea.getRandomNum())) {
            return null;
        }
        return new AreaOptimizeFrame(context, this.f26495a);
    }

    /* JADX INFO: renamed from: b */
    public BaseOptimizeFrame m24659b(Context context) {
        if (!AbstractC6500pl.m23798a(this.f26495a.getCloseClickNum())) {
            return null;
        }
        BaseOptimizeFrame baseOptimizeFrame = new BaseOptimizeFrame(context, this.f26495a);
        WeakReference weakReference = this.f26498d;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        baseOptimizeFrame.linkedTo((View) this.f26498d.get());
        return baseOptimizeFrame;
    }

    /* JADX INFO: renamed from: c */
    public void m24661c() {
        this.f26504j.post(new d());
    }

    /* JADX INFO: renamed from: a */
    public void m24656a(InterfaceC6196fc interfaceC6196fc, Object obj) {
        if (interfaceC6196fc instanceof AbstractC6305ja) {
            this.f26497c = interfaceC6196fc;
        }
        if ((interfaceC6196fc instanceof C6129d1) && (obj instanceof View)) {
            this.f26498d = new WeakReference((View) obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24655a(View view) {
        this.f26504j.post(new a(view));
        this.f26504j.postDelayed(new b(view), m24643a());
    }

    /* JADX INFO: renamed from: a */
    private long m24643a() {
        OptimizeModel optimizeModel = this.f26495a;
        if (optimizeModel == null || optimizeModel.getClickArea() == null) {
            return 0L;
        }
        return this.f26495a.getClickArea().getNeedTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m24647a(String str, BaseOptimizeFrame baseOptimizeFrame) {
        InterfaceC6815zc interfaceC6815zcM19520a = AbstractC6003ag.m19520a(this.f26496b, str, false);
        if (interfaceC6815zcM19520a != null) {
            interfaceC6815zcM19520a.mo24075a(this.f26495a);
            interfaceC6815zcM19520a.mo21101a(baseOptimizeFrame, null);
            interfaceC6815zcM19520a.mo21062a(this.f26497c);
            if (interfaceC6815zcM19520a instanceof InterfaceC6785ya) {
                ((InterfaceC6785ya) interfaceC6815zcM19520a).mo20438d().mo21045a(this.f26503i);
            }
            baseOptimizeFrame.bindInteractionForm(interfaceC6815zcM19520a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24657a(InterfaceC6197fd interfaceC6197fd) {
        this.f26503i = interfaceC6197fd;
    }
}
