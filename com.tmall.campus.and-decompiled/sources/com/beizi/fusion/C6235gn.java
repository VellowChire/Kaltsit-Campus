package com.beizi.fusion;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.beizi.fusion.InterfaceC6254he;
import com.beizi.fusion.InterfaceC6282ie;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeInteractionTagView;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeLogoView;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;

/* JADX INFO: renamed from: com.beizi.fusion.gn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6235gn implements InterfaceC6169ee, InterfaceC6785ya {

    /* JADX INFO: renamed from: a */
    private final Context f24256a;

    /* JADX INFO: renamed from: b */
    private ScopeExpressContainer f24257b;

    /* JADX INFO: renamed from: c */
    private InterfaceC6544ra f24258c;

    /* JADX INFO: renamed from: d */
    private final C6226ge f24259d = new C6226ge();

    /* JADX INFO: renamed from: com.beizi.fusion.gn$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6235gn.this.f24259d.mo21044a();
            C6235gn.this.f24257b.measure(0, 0);
            int measuredHeight = C6235gn.this.f24257b.getMeasuredHeight();
            int measuredWidth = C6235gn.this.f24257b.getMeasuredWidth();
            C6235gn c6235gn = C6235gn.this;
            c6235gn.m21578a(c6235gn.f24258c, new int[]{measuredWidth, measuredHeight});
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gn$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6282ie.a {
        private b() {
        }

        @Override // com.beizi.fusion.InterfaceC6282ie.a
        /* JADX INFO: renamed from: a */
        public void mo20497a(InterfaceC6111cb interfaceC6111cb) {
        }

        @Override // com.beizi.fusion.InterfaceC6282ie.a
        /* JADX INFO: renamed from: b */
        public void mo20498b(InterfaceC6111cb interfaceC6111cb) {
            C6235gn.this.m21575a(interfaceC6111cb);
        }

        public /* synthetic */ b(C6235gn c6235gn, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.gn$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements InterfaceC6309je.a {
        private c() {
        }

        @Override // com.beizi.fusion.InterfaceC6309je.a
        /* JADX INFO: renamed from: a */
        public void mo20499a(String str) {
            if (C6235gn.this.f24258c != null) {
                Object objMo19553d = C6235gn.this.f24258c.mo24119a(str).mo19553d();
                if (objMo19553d instanceof View) {
                    C6235gn.this.f24257b.removeView((View) objMo19553d);
                }
            }
        }

        @Override // com.beizi.fusion.InterfaceC6309je.a
        /* JADX INFO: renamed from: b */
        public void mo20500b(String str) {
        }

        public /* synthetic */ c(C6235gn c6235gn, a aVar) {
            this();
        }
    }

    public C6235gn(Context context, AbstractC6138da abstractC6138da) {
        this.f24256a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6169ee
    /* JADX INFO: renamed from: a */
    public View mo20492a() {
        return null;
    }

    @Override // com.beizi.fusion.InterfaceC6785ya
    /* JADX INFO: renamed from: d */
    public InterfaceC6757xa mo20438d() {
        return this.f24259d;
    }

    @Override // com.beizi.fusion.InterfaceC6169ee
    /* JADX INFO: renamed from: b */
    public void mo20494b() {
        this.f24259d.m21488b();
    }

    @Override // com.beizi.fusion.InterfaceC6169ee
    /* JADX INFO: renamed from: c */
    public void mo20495c() {
        InterfaceC6544ra interfaceC6544ra = this.f24258c;
        if (interfaceC6544ra == null || !interfaceC6544ra.mo24123e()) {
            return;
        }
        this.f24257b.post(new a());
    }

    /* JADX INFO: renamed from: a */
    public void m21581a(ScopeExpressContainer scopeExpressContainer) {
        this.f24257b = scopeExpressContainer;
    }

    @Override // com.beizi.fusion.InterfaceC6169ee
    /* JADX INFO: renamed from: a */
    public boolean mo20493a(AdItemModel adItemModel) {
        this.f24259d.m21487a((Object) null);
        if (adItemModel == null) {
            return false;
        }
        this.f24258c = C6304j9.m22406a().m22408b(this.f24256a, adItemModel, null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m21578a(InterfaceC6544ra interfaceC6544ra, int[] iArr) {
        InterfaceC6111cb interfaceC6111cbMo24124f = interfaceC6544ra.mo24124f();
        if (interfaceC6111cbMo24124f.mo19546a() == null || iArr.length != 2) {
            return;
        }
        int i = iArr[0];
        int i2 = iArr[1];
        interfaceC6111cbMo24124f.mo19546a().mo20258b(i);
        interfaceC6111cbMo24124f.mo19546a().mo20260c(i2);
        interfaceC6111cbMo24124f.mo19546a().mo20256a(new b(this, null));
        interfaceC6111cbMo24124f.mo19546a().mo20259c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m21575a(InterfaceC6111cb interfaceC6111cb) {
        ViewGroup viewGroup;
        InterfaceC6309je interfaceC6309jeMo19553d = interfaceC6111cb.mo19553d();
        if (interfaceC6309jeMo19553d != 0) {
            View view = (View) interfaceC6309jeMo19553d;
            if (interfaceC6111cb.mo19554e() == null) {
                viewGroup = this.f24257b;
            } else {
                Object objMo19553d = interfaceC6111cb.mo19554e().mo19553d();
                if (objMo19553d instanceof ViewGroup) {
                    viewGroup = (ViewGroup) objMo19553d;
                } else {
                    viewGroup = this.f24257b;
                }
            }
            RelativeLayout.LayoutParams layoutParamsMo20266i = interfaceC6111cb.mo19546a().mo20266i();
            if (viewGroup != null && layoutParamsMo20266i != null) {
                if ((view instanceof ScopeLogoView) || (view instanceof ScopeInteractionTagView)) {
                    ((ViewGroup.LayoutParams) layoutParamsMo20266i).width = -2;
                }
                view.setLayoutParams(layoutParamsMo20266i);
                this.f24259d.m21486a(InterfaceC6254he.a.SINGLE_VIEW_RENDERED, view, interfaceC6111cb);
                int childCount = interfaceC6309jeMo19553d.getLayer() == 1 ? 0 : viewGroup.getChildCount();
                if (viewGroup == this.f24257b && viewGroup.getChildCount() > 0) {
                    viewGroup.addView(view, 1);
                } else {
                    viewGroup.addView(view, childCount);
                }
                interfaceC6309jeMo19553d.fillContent(new c(this, null));
            }
            interfaceC6309jeMo19553d.setExpressRoot(this.f24257b);
            this.f24257b.requestLayout();
        }
    }
}
