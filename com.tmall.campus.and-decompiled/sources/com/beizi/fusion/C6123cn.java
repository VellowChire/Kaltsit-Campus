package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.beizi.fusion.InterfaceC6254he;
import com.beizi.fusion.InterfaceC6282ie;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.InterfaceC6544ra;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeInteractionTagView;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeLogoView;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.beizi.fusion.cn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6123cn implements InterfaceC6169ee, InterfaceC6785ya {

    /* JADX INFO: renamed from: a */
    private InterfaceC6544ra f23368a;

    /* JADX INFO: renamed from: b */
    private final C6226ge f23369b = new C6226ge();

    /* JADX INFO: renamed from: c */
    private final Context f23370c;

    /* JADX INFO: renamed from: d */
    private final AbstractC6138da f23371d;

    /* JADX INFO: renamed from: e */
    private final C6562s0 f23372e;

    /* JADX INFO: renamed from: f */
    private ScopeExpressContainer f23373f;

    /* JADX INFO: renamed from: g */
    private AtomicInteger f23374g;

    /* JADX INFO: renamed from: h */
    private String f23375h;

    /* JADX INFO: renamed from: i */
    private b f23376i;

    /* JADX INFO: renamed from: com.beizi.fusion.cn$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6544ra.a {
        public a() {
        }

        @Override // com.beizi.fusion.InterfaceC6544ra.a
        /* JADX INFO: renamed from: a */
        public List mo20496a(String str) {
            return C6123cn.this.f23372e.m24344a(C6123cn.this.f23371d.m20682b(), str);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.cn$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b extends AbstractC6482p3 {
        public /* synthetic */ b(int i, a aVar) {
            this(i);
        }

        private b(int i) {
            super(i);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.cn$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements InterfaceC6282ie.a {
        private c() {
        }

        @Override // com.beizi.fusion.InterfaceC6282ie.a
        /* JADX INFO: renamed from: a */
        public void mo20497a(InterfaceC6111cb interfaceC6111cb) {
            if (C6123cn.this.f23368a != null) {
                C6123cn.this.f23368a.mo24121c();
                C6123cn.this.mo20495c();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6282ie.a
        /* JADX INFO: renamed from: b */
        public void mo20498b(InterfaceC6111cb interfaceC6111cb) {
            C6123cn.this.m20488c(interfaceC6111cb);
        }

        public /* synthetic */ c(C6123cn c6123cn, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.cn$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements InterfaceC6309je.a {
        private d() {
        }

        @Override // com.beizi.fusion.InterfaceC6309je.a
        /* JADX INFO: renamed from: a */
        public void mo20499a(String str) {
            if (C6123cn.this.f23368a != null) {
                C6123cn.this.m20480a(C6123cn.this.f23368a.mo24119a(str));
            }
        }

        @Override // com.beizi.fusion.InterfaceC6309je.a
        /* JADX INFO: renamed from: b */
        public void mo20500b(String str) {
            if (C6123cn.this.f23368a != null) {
                C6123cn.this.f23369b.m21486a(InterfaceC6254he.a.SINGLE_VIEW_RENDERED, null, C6123cn.this.f23368a.mo24119a(str));
            }
            if (C6123cn.this.f23374g == null || C6123cn.this.f23374g.decrementAndGet() != 0) {
                return;
            }
            String strMo24122d = C6123cn.this.f23368a != null ? C6123cn.this.f23368a.mo24122d() : "";
            if (!TextUtils.isEmpty(C6123cn.this.f23375h) && !TextUtils.isEmpty(strMo24122d)) {
                C6123cn.this.f23372e.m24345a(C6123cn.this.f23371d.m20682b(), C6123cn.this.f23375h, strMo24122d);
            }
            C6123cn.this.f23369b.m21486a(InterfaceC6254he.a.RENDER_SUCCESS, null, null);
        }

        public /* synthetic */ d(C6123cn c6123cn, a aVar) {
            this();
        }
    }

    public C6123cn(Context context, AbstractC6138da abstractC6138da) {
        this.f23370c = context;
        this.f23371d = abstractC6138da;
        this.f23372e = (C6562s0) C6590t0.m24550a().m25701b(context);
    }

    @Override // com.beizi.fusion.InterfaceC6169ee
    /* JADX INFO: renamed from: c */
    public void mo20495c() {
        InterfaceC6544ra interfaceC6544ra = this.f23368a;
        if (interfaceC6544ra == null || !interfaceC6544ra.mo24123e()) {
            m20480a((InterfaceC6111cb) null);
        } else {
            this.f23369b.mo21044a();
            m20482a(this.f23368a);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6785ya
    /* JADX INFO: renamed from: d */
    public InterfaceC6757xa mo20438d() {
        return this.f23369b;
    }

    @Override // com.beizi.fusion.InterfaceC6169ee
    /* JADX INFO: renamed from: a */
    public boolean mo20493a(AdItemModel adItemModel) {
        if (adItemModel == null) {
            return false;
        }
        this.f23369b.m21487a((Object) null);
        this.f23368a = C6304j9.m22406a().m22408b(this.f23370c, adItemModel, new a());
        this.f23374g = new AtomicInteger(this.f23368a.mo24125g());
        this.f23376i = new b(this.f23368a.mo24125g(), null);
        this.f23373f = new ScopeExpressContainer(this.f23370c);
        InterfaceC6544ra interfaceC6544ra = this.f23368a;
        if (interfaceC6544ra == null || !interfaceC6544ra.mo24123e()) {
            return false;
        }
        NativeModel nativeModel = adItemModel.getNativeModel();
        if (nativeModel == null) {
            return true;
        }
        this.f23375h = nativeModel.getRenderId();
        return true;
    }

    @Override // com.beizi.fusion.InterfaceC6169ee
    /* JADX INFO: renamed from: b */
    public void mo20494b() {
        InterfaceC6544ra interfaceC6544ra = this.f23368a;
        if (interfaceC6544ra != null) {
            interfaceC6544ra.mo24120b();
            this.f23368a = null;
        }
        C6226ge c6226ge = this.f23369b;
        if (c6226ge != null) {
            c6226ge.m21488b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m20488c(InterfaceC6111cb interfaceC6111cb) {
        this.f23376i.m23567a(interfaceC6111cb.mo19555f(), interfaceC6111cb);
        if (this.f23376i.m23568a()) {
            for (int i = 0; i < this.f23376i.m23569b(); i++) {
                m20485b((InterfaceC6111cb) this.f23376i.m23566a(i));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004c A[PHI: r6
  0x004c: PHI (r6v6 int) = (r6v4 int), (r6v8 int) binds: [B:27:0x0049, B:22:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m20485b(InterfaceC6111cb interfaceC6111cb) {
        ViewGroup viewGroup;
        if (interfaceC6111cb == null) {
            m20480a(interfaceC6111cb);
            return;
        }
        InterfaceC6309je interfaceC6309jeMo19553d = interfaceC6111cb.mo19553d();
        if (interfaceC6309jeMo19553d != 0) {
            View view = (View) interfaceC6309jeMo19553d;
            if (interfaceC6111cb.mo19554e() == null) {
                viewGroup = this.f23373f;
                float[] fArrM20483a = m20483a(this.f23371d);
                int i = (int) fArrM20483a[0];
                int i2 = (int) fArrM20483a[1];
                RelativeLayout.LayoutParams layoutParamsMo20266i = interfaceC6111cb.mo19546a().mo20266i();
                if (layoutParamsMo20266i != null) {
                    if (i == 0 && (i = ((ViewGroup.LayoutParams) layoutParamsMo20266i).width) <= 0) {
                        i = -2;
                    }
                    if ((i2 == 0 || i2 <= ((ViewGroup.LayoutParams) layoutParamsMo20266i).height) && (i2 = ((ViewGroup.LayoutParams) layoutParamsMo20266i).height) <= 0) {
                        i2 = -2;
                    }
                    viewGroup.setLayoutParams(new RelativeLayout.LayoutParams(i, i2));
                } else {
                    if (i == 0) {
                        i = -2;
                    }
                    if (i2 == 0) {
                    }
                    viewGroup.setLayoutParams(new RelativeLayout.LayoutParams(i, i2));
                }
            } else {
                Object objMo19553d = interfaceC6111cb.mo19554e().mo19553d();
                if (objMo19553d instanceof ViewGroup) {
                    viewGroup = (ViewGroup) objMo19553d;
                } else {
                    viewGroup = this.f23373f;
                }
            }
            RelativeLayout.LayoutParams layoutParamsMo20266i2 = interfaceC6111cb.mo19546a().mo20266i();
            interfaceC6309jeMo19553d.setExpressRoot(this.f23373f);
            if (viewGroup != null && layoutParamsMo20266i2 != null) {
                if ((view instanceof ScopeLogoView) || (view instanceof ScopeInteractionTagView)) {
                    ((ViewGroup.LayoutParams) layoutParamsMo20266i2).width = -2;
                }
                view.setLayoutParams(layoutParamsMo20266i2);
                if (interfaceC6309jeMo19553d.getLayer() != 1) {
                    viewGroup.getChildCount();
                }
                viewGroup.addView(view);
                interfaceC6309jeMo19553d.fillContent(new d(this, null));
            } else {
                m20480a(interfaceC6111cb);
            }
            this.f23373f.requestLayout();
            return;
        }
        m20480a(interfaceC6111cb);
    }

    @Override // com.beizi.fusion.InterfaceC6169ee
    /* JADX INFO: renamed from: a */
    public View mo20492a() {
        return this.f23373f;
    }

    /* JADX INFO: renamed from: a */
    private void m20482a(InterfaceC6544ra interfaceC6544ra) {
        InterfaceC6111cb interfaceC6111cbMo24124f = interfaceC6544ra.mo24124f();
        a aVar = null;
        if (interfaceC6111cbMo24124f.mo19546a() != null) {
            float[] fArrM20483a = m20483a(this.f23371d);
            AbstractC6556rm.m24197d(DXMonitorConstant.DX_MONITOR_RENDER, "广告展示大小 " + fArrM20483a[0] + TextNode.PADDING_TEXT + fArrM20483a[1]);
            if (fArrM20483a.length == 2) {
                int i = (int) fArrM20483a[0];
                int i2 = (int) fArrM20483a[1];
                interfaceC6111cbMo24124f.mo19546a().mo20258b(i);
                interfaceC6111cbMo24124f.mo19546a().mo20260c(i2);
                interfaceC6111cbMo24124f.mo19546a().mo20256a(new c(this, aVar));
                interfaceC6111cbMo24124f.mo19546a().mo20259c();
                return;
            }
        }
        m20480a((InterfaceC6111cb) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m20480a(InterfaceC6111cb interfaceC6111cb) {
        this.f23369b.m21486a(InterfaceC6254he.a.RENDER_FAILED, null, interfaceC6111cb);
    }

    /* JADX INFO: renamed from: a */
    private float[] m20483a(AbstractC6138da abstractC6138da) {
        float[] fArrM20684d = abstractC6138da.m20684d();
        if (abstractC6138da.m20682b() == EnumC6127d.SPLASH) {
            if (fArrM20684d[0] <= 0.0f) {
                fArrM20684d[0] = AbstractC6318jn.m22447f(this.f23370c);
            }
            if (fArrM20684d[1] <= 0.0f) {
                fArrM20684d[1] = AbstractC6318jn.m22445d(this.f23370c);
            }
        }
        return fArrM20684d;
    }
}
