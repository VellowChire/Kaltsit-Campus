package com.beizi.fusion;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ali.user.mobile.rpc.ApiConstants;
import com.beizi.fusion.AbstractC6134d6;
import com.beizi.fusion.InterfaceC6603td;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.anim.RenderAnimModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.notify.NotifyPropModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.beizi.fusion.ii */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6285ii extends AbstractC6134d6 {

    /* JADX INFO: renamed from: t */
    protected final Map f24597t;

    /* JADX INFO: renamed from: u */
    protected final Map f24598u;

    /* JADX INFO: renamed from: v */
    protected final List f24599v;

    /* JADX INFO: renamed from: w */
    protected final Map f24600w;

    /* JADX INFO: renamed from: x */
    protected final AtomicInteger f24601x;

    /* JADX INFO: renamed from: y */
    private boolean f24602y;

    /* JADX INFO: renamed from: z */
    private final c f24603z;

    /* JADX INFO: renamed from: com.beizi.fusion.ii$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b extends d {
        public b() {
            super("CAROUSEL");
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6687wd
        /* JADX INFO: renamed from: a */
        public void mo20657a(View view) {
            super.mo20657a(view);
            View view2 = C6285ii.this.f23507q;
            if (view2 instanceof ScopeExpressContainer) {
                ScopeExpressContainer.C6040d.m19749a((ScopeExpressContainer) view2, view);
            }
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6687wd
        /* JADX INFO: renamed from: f */
        public void mo20661f() {
            super.mo20661f();
            if (C6285ii.this.f24601x.decrementAndGet() == 0) {
                C6285ii.this.f23506p.mo20662g();
            }
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6659vd
        public void onAdClicked() {
            super.onAdClicked();
            View view = C6285ii.this.f23507q;
            if (view instanceof ScopeExpressContainer) {
                ScopeExpressContainer.C6040d.m19766j((ScopeExpressContainer) view);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ii$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class c extends AbstractHandlerC6377lq {
        public c(Context context) {
            super(context.getApplicationContext());
        }

        /* JADX INFO: renamed from: b */
        private void m22120b(Message message) {
            if (message != null) {
                Object obj = message.obj;
                if (obj instanceof g) {
                    if (message.what == g.f24615a) {
                        ((g) obj).mo22134g();
                    }
                    if (message.what == g.f24616b) {
                        ((g) message.obj).mo22132e();
                    }
                }
            }
        }

        @Override // com.beizi.fusion.AbstractHandlerC6377lq
        /* JADX INFO: renamed from: a */
        public void mo22121a(Message message) {
            m22120b(message);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m22119b() {
            if (hasMessages(g.f24615a)) {
                removeMessages(g.f24615a);
            }
            if (hasMessages(g.f24616b)) {
                removeMessages(g.f24616b);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ii$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d extends AbstractC6134d6.b {

        /* JADX INFO: renamed from: b */
        protected String f24605b;

        /* JADX INFO: renamed from: c */
        protected String f24606c;

        /* JADX INFO: renamed from: d */
        protected final String f24607d;

        public d(String str) {
            super();
            this.f24607d = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m22123b(String str) {
            this.f24606c = str;
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b
        /* JADX INFO: renamed from: l */
        public boolean mo20663l() {
            return "PRIMARY".equals(this.f24607d);
        }

        /* JADX INFO: renamed from: a */
        public void m22124a(String str) {
            this.f24605b = str;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ii$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e extends d {
        public e() {
            super(ApiConstants.ResultActionType.NOTIFY);
        }

        /* JADX INFO: renamed from: c */
        private void m22125c(String str) {
            g gVar;
            if (m22126m() == null || (gVar = (g) C6285ii.this.f24598u.get(this.f24606c)) == null) {
                return;
            }
            gVar.mo22128a(str);
        }

        /* JADX INFO: renamed from: m */
        private InterfaceC6547rd m22126m() {
            return (InterfaceC6547rd) C6285ii.this.f24597t.get(this.f24605b);
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6687wd
        /* JADX INFO: renamed from: a */
        public void mo20657a(View view) {
            g gVar;
            m22125c("ready");
            if (!C6285ii.this.f24602y || C6285ii.this.f24598u == null || m22126m() == null || (gVar = (g) C6285ii.this.f24598u.get(this.f24606c)) == null) {
                return;
            }
            gVar.mo22133f();
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6631ud
        /* JADX INFO: renamed from: b */
        public void mo20658b() {
            g gVar;
            super.mo20658b();
            if (C6285ii.this.f24598u == null || m22126m() == null || (gVar = (g) C6285ii.this.f24598u.get(this.f24606c)) == null) {
                return;
            }
            gVar.mo22131d();
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6687wd
        /* JADX INFO: renamed from: f */
        public void mo20661f() {
            m22125c("error");
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6659vd
        public void onAdClicked() {
            g gVar;
            super.onAdClicked();
            if (C6285ii.this.f24598u == null || m22126m() == null || (gVar = (g) C6285ii.this.f24598u.get(this.f24606c)) == null) {
                return;
            }
            gVar.mo22127a();
            gVar.mo22132e();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ii$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f extends g {

        /* JADX INFO: renamed from: c */
        private final NotifyPropModel f24610c;

        /* JADX INFO: renamed from: d */
        private final RenderAnimModel f24611d;

        /* JADX INFO: renamed from: e */
        private String f24612e;

        /* JADX INFO: renamed from: f */
        private View f24613f;

        @Override // com.beizi.fusion.C6285ii.g
        /* JADX INFO: renamed from: a */
        public void mo22127a() {
            if (C6285ii.this.f24603z == null || !C6285ii.this.f24603z.hasMessages(g.f24616b)) {
                return;
            }
            C6285ii.this.f24603z.removeMessages(g.f24616b);
        }

        @Override // com.beizi.fusion.C6285ii.g
        /* JADX INFO: renamed from: b */
        public String mo22129b() {
            return this.f24612e;
        }

        @Override // com.beizi.fusion.C6285ii.g
        /* JADX INFO: renamed from: c */
        public void mo22130c() {
            this.f24612e = "";
        }

        @Override // com.beizi.fusion.C6285ii.g
        /* JADX INFO: renamed from: d */
        public void mo22131d() {
            if (C6285ii.this.f24603z != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = g.f24616b;
                messageObtain.obj = this;
                C6285ii.this.f24603z.sendMessageDelayed(messageObtain, this.f24610c.getRemain());
            }
        }

        @Override // com.beizi.fusion.C6285ii.g
        /* JADX INFO: renamed from: e */
        public void mo22132e() {
            View view = this.f24613f;
            if (view != null) {
                RenderAnimModel renderAnimModel = this.f24611d;
                int direction = renderAnimModel != null ? renderAnimModel.getDirection() : 0;
                RenderAnimModel renderAnimModel2 = this.f24611d;
                AbstractC6126cq.m20508b(view, direction, renderAnimModel2 != null ? renderAnimModel2.getDuration() : 0L);
            }
        }

        @Override // com.beizi.fusion.C6285ii.g
        /* JADX INFO: renamed from: f */
        public void mo22133f() {
            if (C6285ii.this.f24603z != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = g.f24615a;
                messageObtain.obj = this;
                C6285ii.this.f24603z.sendMessageDelayed(messageObtain, this.f24610c.getDelay());
            }
        }

        @Override // com.beizi.fusion.C6285ii.g
        /* JADX INFO: renamed from: g */
        public void mo22134g() {
            InterfaceC6547rd interfaceC6547rd = (InterfaceC6547rd) C6285ii.this.f24597t.get(this.f24610c.getBindId());
            if (interfaceC6547rd != null) {
                View viewMo24126a = interfaceC6547rd.mo24126a();
                this.f24613f = viewMo24126a;
                if (C6285ii.this.f23507q instanceof ViewGroup) {
                    viewMo24126a.setVisibility(4);
                    View view = this.f24613f;
                    ViewGroup viewGroup = (ViewGroup) C6285ii.this.f23507q;
                    RenderAnimModel renderAnimModel = this.f24611d;
                    int direction = renderAnimModel != null ? renderAnimModel.getDirection() : 0;
                    RenderAnimModel renderAnimModel2 = this.f24611d;
                    AbstractC6126cq.m20505a(view, viewGroup, direction, renderAnimModel2 != null ? renderAnimModel2.getDuration() : 0L);
                }
            }
        }

        private f(NotifyPropModel notifyPropModel) {
            this.f24612e = "idle";
            this.f24610c = notifyPropModel;
            this.f24611d = notifyPropModel.getAnim();
        }

        @Override // com.beizi.fusion.C6285ii.g
        /* JADX INFO: renamed from: a */
        public void mo22128a(String str) {
            this.f24612e = str;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ii$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static abstract class g {

        /* JADX INFO: renamed from: a */
        static int f24615a = 17;

        /* JADX INFO: renamed from: b */
        static int f24616b = 18;

        /* JADX INFO: renamed from: a */
        public abstract void mo22127a();

        /* JADX INFO: renamed from: a */
        public abstract void mo22128a(String str);

        /* JADX INFO: renamed from: b */
        public abstract String mo22129b();

        /* JADX INFO: renamed from: c */
        public abstract void mo22130c();

        /* JADX INFO: renamed from: d */
        public abstract void mo22131d();

        /* JADX INFO: renamed from: e */
        public abstract void mo22132e();

        /* JADX INFO: renamed from: f */
        public abstract void mo22133f();

        /* JADX INFO: renamed from: g */
        public abstract void mo22134g();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ii$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class h extends d {
        public h() {
            super("PRIMARY");
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6631ud
        /* JADX INFO: renamed from: b */
        public void mo20658b() {
            g gVar;
            C6285ii.this.f24602y = true;
            if (C6285ii.this.f24599v.isEmpty()) {
                super.mo20658b();
            }
            Map map = C6285ii.this.f24598u;
            if (map != null && (gVar = (g) map.get(this.f24606c)) != null && "ready".equals(gVar.mo22129b())) {
                gVar.mo22133f();
            }
            ScopeExpressContainer.C6040d.m19765i((ScopeExpressContainer) C6285ii.this.f23507q);
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6631ud
        public void onAdClosed() {
            super.onAdClosed();
            C6285ii.this.f24602y = false;
        }
    }

    public C6285ii(Context context, AbstractC6138da abstractC6138da, EnumC6127d enumC6127d) {
        super(context, abstractC6138da, enumC6127d);
        this.f24602y = false;
        this.f24597t = new HashMap();
        this.f24599v = new ArrayList();
        this.f24600w = new HashMap();
        this.f24598u = new HashMap();
        this.f24603z = new c(this.f23816b.getApplicationContext());
        this.f24601x = new AtomicInteger();
    }

    /* JADX INFO: renamed from: p */
    private List m22112p() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f24597t.values());
        arrayList.addAll(this.f24599v);
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    private void m22113r() {
        List list = this.f24599v;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC6547rd) it.next()).mo19424b();
            }
            this.f24599v.clear();
        }
    }

    /* JADX INFO: renamed from: s */
    private void m22114s() {
        Map map = this.f24597t;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((InterfaceC6547rd) it.next()).mo19424b();
            }
            this.f24597t.clear();
        }
        Map map2 = this.f24598u;
        if (map2 != null) {
            Iterator it2 = map2.values().iterator();
            while (it2.hasNext()) {
                ((g) it2.next()).mo22130c();
            }
            this.f24598u.clear();
        }
    }

    /* JADX INFO: renamed from: c */
    public C6827zo mo21870c(InterfaceC6603td interfaceC6603td) {
        return new C6827zo(interfaceC6603td);
    }

    /* JADX INFO: renamed from: d */
    public C6827zo mo21871d(InterfaceC6603td interfaceC6603td) {
        return new C6827zo(interfaceC6603td);
    }

    @Override // com.beizi.fusion.AbstractC6134d6
    /* JADX INFO: renamed from: j */
    public AbstractC6134d6.b mo20650j() {
        return new h();
    }

    @Override // com.beizi.fusion.AbstractC6134d6
    /* JADX INFO: renamed from: k */
    public void mo20651k() {
        super.mo20651k();
        m22114s();
        m22113r();
        c cVar = this.f24603z;
        if (cVar != null) {
            cVar.m22119b();
        }
    }

    /* JADX INFO: renamed from: q */
    public AbstractC6134d6.b mo21872q() {
        return new b();
    }

    /* JADX INFO: renamed from: t */
    public void mo21873t() {
        InterfaceC6547rd interfaceC6547rd = this.f23508r;
        if (interfaceC6547rd != null) {
            interfaceC6547rd.mo24127a((InterfaceC6687wd) this.f23506p);
        }
        for (InterfaceC6547rd interfaceC6547rd2 : m22112p()) {
            interfaceC6547rd2.mo24127a((InterfaceC6687wd) this.f24600w.get(Integer.valueOf(interfaceC6547rd2.hashCode())));
        }
    }

    @Override // com.beizi.fusion.AbstractC6134d6
    /* JADX INFO: renamed from: b */
    public InterfaceC6547rd mo20645b(InterfaceC6603td interfaceC6603td) {
        C6827zo c6827zoMo21871d = mo21871d(interfaceC6603td);
        AdItemModel adItemModelMo24014c = interfaceC6603td.mo24014c();
        if (adItemModelMo24014c != null) {
            if (m22117a(this.f23506p)) {
                ((d) this.f23506p).m22124a(adItemModelMo24014c.getBindId());
            }
            NotifyPropModel notifyProp = adItemModelMo24014c.getNotifyProp();
            if (notifyProp != null) {
                f fVarM22107a = m22107a(adItemModelMo24014c.getNotifyProp());
                String bindId = notifyProp.getBindId();
                if (m22117a(this.f23506p)) {
                    ((d) this.f23506p).m22123b(bindId);
                }
                if (fVarM22107a != null && !TextUtils.isEmpty(bindId)) {
                    this.f24598u.put(bindId, fVarM22107a);
                }
            }
        }
        c6827zoMo21871d.mo22723a((InterfaceC6659vd) this.f23506p);
        c6827zoMo21871d.mo22722a((InterfaceC6631ud) this.f23506p);
        c6827zoMo21871d.mo22724a((InterfaceC6760xd) this.f23506p);
        return c6827zoMo21871d;
    }

    /* JADX INFO: renamed from: a */
    private f m22107a(NotifyPropModel notifyPropModel) {
        if (notifyPropModel != null) {
            return new f(notifyPropModel);
        }
        return null;
    }

    @Override // com.beizi.fusion.AbstractC6134d6
    /* JADX INFO: renamed from: a */
    public void mo20642a(InterfaceC6603td interfaceC6603td) {
        AdItemModel adItemModelMo24014c;
        if (interfaceC6603td == null || (adItemModelMo24014c = interfaceC6603td.mo24014c()) == null) {
            return;
        }
        List listM22108a = m22108a(adItemModelMo24014c);
        if (listM22108a != null && !listM22108a.isEmpty()) {
            m22116a(interfaceC6603td, listM22108a);
            mo21873t();
        } else {
            super.mo20642a(interfaceC6603td);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22116a(InterfaceC6603td interfaceC6603td, List list) {
        this.f24597t.clear();
        this.f24600w.clear();
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AdItemModel adItemModel = (AdItemModel) it.next();
            if (adItemModel != null) {
                mo21869a(interfaceC6603td, adItemModel);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo21869a(InterfaceC6603td interfaceC6603td, AdItemModel adItemModel) {
        if (ApiConstants.ResultActionType.NOTIFY.equals(adItemModel.getCategory())) {
            InterfaceC6547rd interfaceC6547rdMo21868a = mo21868a(interfaceC6603td, adItemModel, new e());
            if (interfaceC6547rdMo21868a != null) {
                this.f24597t.put(adItemModel.getBindId(), interfaceC6547rdMo21868a);
                return;
            }
            return;
        }
        if ("CAROUSEL".equals(adItemModel.getCategory())) {
            this.f24601x.incrementAndGet();
            this.f24599v.add(mo21868a(interfaceC6603td, adItemModel, mo21872q()));
        }
    }

    /* JADX INFO: renamed from: a */
    private List m22108a(AdItemModel adItemModel) {
        if (adItemModel != null) {
            return adItemModel.getChildAds();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m22117a(AbstractC6134d6.b bVar) {
        if (bVar != null) {
            return d.class.isAssignableFrom(this.f23506p.getClass());
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC6547rd mo21868a(InterfaceC6603td interfaceC6603td, AdItemModel adItemModel, AbstractC6134d6.b bVar) {
        AdItemModel adItemModelMo24014c = interfaceC6603td.mo24014c();
        AdItemModel adItemModelM22115a = m22115a(adItemModelMo24014c, adItemModel);
        if (adItemModelM22115a == null) {
            return null;
        }
        Context context = this.f23816b;
        AbstractC6138da abstractC6138daMo24013b = interfaceC6603td.mo24013b();
        boolean zIsIndependentAd = adItemModelM22115a.isIndependentAd();
        AdTraceModel adTraceModelMo24012a = interfaceC6603td.mo24012a();
        if (!zIsIndependentAd) {
            adTraceModelMo24012a = adTraceModelMo24012a.m86978deepCopy();
        }
        C6827zo c6827zoMo21870c = mo21870c(InterfaceC6603td.a.m24636a(context, adItemModelM22115a, abstractC6138daMo24013b, adTraceModelMo24012a));
        if (m22117a(bVar)) {
            ((d) bVar).m22124a(adItemModelM22115a.getBindId());
        }
        c6827zoMo21870c.mo22723a((InterfaceC6659vd) bVar);
        c6827zoMo21870c.mo22722a((InterfaceC6631ud) bVar);
        c6827zoMo21870c.mo22724a((InterfaceC6760xd) bVar);
        this.f24600w.put(Integer.valueOf(c6827zoMo21870c.hashCode()), bVar);
        NotifyPropModel notifyProp = adItemModelMo24014c.getNotifyProp();
        if (notifyProp != null) {
            f fVarM22107a = m22107a(adItemModelMo24014c.getNotifyProp());
            String bindId = notifyProp.getBindId();
            if (m22117a(bVar)) {
                ((d) bVar).m22123b(bindId);
            }
            if (fVarM22107a != null && !TextUtils.isEmpty(bindId)) {
                this.f24598u.put(bindId, fVarM22107a);
            }
        }
        return c6827zoMo21870c;
    }

    /* JADX INFO: renamed from: a */
    public final AdItemModel m22115a(AdItemModel adItemModel, AdItemModel adItemModel2) {
        if (adItemModel2 == null) {
            return null;
        }
        if (adItemModel2.isIndependentAd()) {
            return adItemModel2;
        }
        if (adItemModel == null) {
            return null;
        }
        AdItemModel.AdItemModelWrapper adItemModelWrapper = new AdItemModel.AdItemModelWrapper(adItemModel.asJsonObject());
        adItemModelWrapper.recoverMonitor(adItemModel.getEventModels());
        NativeModel.NativeModelWrapper nativeModelWrapper = new NativeModel.NativeModelWrapper(adItemModel.getNativeModel().asJsonObject());
        NativeModel nativeModel = adItemModel2.getNativeModel();
        if (nativeModel != null) {
            nativeModelWrapper.updateWrapperScheme(nativeModel.getRender());
        }
        adItemModelWrapper.updateWrapperBasicInfo(adItemModel2.getBindId(), adItemModel2.getCategory());
        adItemModelWrapper.updateWrapperNotify(adItemModel2.getNotifyProp());
        adItemModelWrapper.updateWrapperNative(nativeModelWrapper);
        return adItemModelWrapper;
    }
}
