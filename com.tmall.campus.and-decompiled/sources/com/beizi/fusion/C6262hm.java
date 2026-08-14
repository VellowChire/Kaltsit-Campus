package com.beizi.fusion;

import android.content.Context;
import android.view.View;
import com.beizi.fusion.AbstractC6134d6;
import com.beizi.fusion.C6285ii;
import com.beizi.fusion.InterfaceC6307jc;
import com.beizi.fusion.InterfaceC6576se;
import com.beizi.fusion.InterfaceC6604te;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.RewardPropModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.ctrl.EndCardPageModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.ctrl.PrimarySkipCtrlModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.ctrl.PrivilegePageModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.ctrl.RetainPageModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.reward.ctrl.RewardConditionModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.beizi.fusion.hm */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6262hm extends C6285ii {

    /* JADX INFO: renamed from: A */
    private final Map f24460A;

    /* JADX INFO: renamed from: B */
    private c f24461B;

    /* JADX INFO: renamed from: com.beizi.fusion.hm$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b extends C6285ii.b implements InterfaceC6658vc {
        private b() {
            super();
        }

        @Override // com.beizi.fusion.C6285ii.b, com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6687wd
        /* JADX INFO: renamed from: f */
        public void mo20661f() {
            super.mo20661f();
        }

        @Override // com.beizi.fusion.InterfaceC6658vc
        /* JADX INFO: renamed from: h */
        public void mo21874h() {
        }

        @Override // com.beizi.fusion.InterfaceC6658vc
        /* JADX INFO: renamed from: i */
        public void mo21875i() {
            C6262hm.this.m21867u();
        }

        @Override // com.beizi.fusion.InterfaceC6658vc
        /* JADX INFO: renamed from: j */
        public void mo21876j() {
        }

        @Override // com.beizi.fusion.InterfaceC6658vc
        /* JADX INFO: renamed from: k */
        public void mo21877k() {
        }

        @Override // com.beizi.fusion.C6285ii.b, com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6659vd
        public void onAdClicked() {
            super.onAdClicked();
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21942v();
                C6262hm.this.f24461B.m21892a(InterfaceC6604te.a.SELECTED);
            }
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6631ud
        public void onAdClosed() {
            super.onAdClosed();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hm$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class c {

        /* JADX INFO: renamed from: a */
        private final RewardPropModel f24463a;

        /* JADX INFO: renamed from: b */
        private int f24464b;

        /* JADX INFO: renamed from: c */
        private int f24465c;

        /* JADX INFO: renamed from: d */
        private final Map f24466d;

        /* JADX INFO: renamed from: e */
        private final List f24467e;

        /* JADX INFO: renamed from: f */
        private ScopeExpressContainer f24468f;

        /* JADX INFO: renamed from: g */
        private long f24469g;

        /* JADX INFO: renamed from: h */
        private long f24470h;

        /* JADX INFO: renamed from: i */
        private final C6548re f24471i;

        /* JADX INFO: renamed from: j */
        private AbstractC6093bl f24472j;

        /* JADX INFO: renamed from: k */
        private final int f24473k;

        /* JADX INFO: renamed from: l */
        private boolean f24474l;

        /* JADX INFO: renamed from: m */
        private boolean f24475m;

        /* JADX INFO: renamed from: n */
        private boolean f24476n;

        /* JADX INFO: renamed from: o */
        private String f24477o;

        /* JADX INFO: renamed from: p */
        private final CopyOnWriteArraySet f24478p;

        /* JADX INFO: renamed from: com.beizi.fusion.hm$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends AbstractC6093bl {

            /* JADX INFO: renamed from: j */
            final /* synthetic */ long f24479j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, long j2, long j3) {
                super(j, j2);
                this.f24479j = j3;
            }

            @Override // com.beizi.fusion.AbstractC6093bl
            /* JADX INFO: renamed from: a */
            public void mo19589a(long j) {
                InterfaceC6547rd interfaceC6547rd = (InterfaceC6547rd) c.this.f24466d.get("PRIVILEGE");
                if (interfaceC6547rd != null) {
                    Iterator it = ScopeExpressContainer.C6040d.m19760d((ScopeExpressContainer) interfaceC6547rd.mo24126a()).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC6227gf) it.next()).updateTextWithTimer("__AUTO_CLOSE__", ((this.f24479j - j) / 1000) + "");
                    }
                }
            }

            @Override // com.beizi.fusion.AbstractC6093bl
            /* JADX INFO: renamed from: c */
            public void mo19590c() {
            }

            @Override // com.beizi.fusion.AbstractC6093bl
            /* JADX INFO: renamed from: d */
            public void mo19591d() {
                c.this.m21911e();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public void m21939s() {
            ScopeExpressContainer scopeExpressContainer;
            View viewMo24126a;
            ScopeExpressContainer scopeExpressContainer2;
            if ("ENDCARD".equalsIgnoreCase(this.f24477o)) {
                return;
            }
            InterfaceC6547rd interfaceC6547rdM21879a = m21879a("ENDCARD");
            if (interfaceC6547rdM21879a != null && interfaceC6547rdM21879a.mo19427j() && (viewMo24126a = interfaceC6547rdM21879a.mo24126a()) != null && (scopeExpressContainer2 = this.f24468f) != null) {
                scopeExpressContainer2.addView(viewMo24126a);
            }
            RewardPropModel rewardPropModel = this.f24463a;
            if (rewardPropModel == null || rewardPropModel.getEndCardType() != 1 || (scopeExpressContainer = this.f24468f) == null) {
                return;
            }
            scopeExpressContainer.onActivityPause();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public void m21940t() {
            Map map = this.f24466d;
            if (map == null || !map.containsKey("ENDCARD")) {
                return;
            }
            InterfaceC6547rd interfaceC6547rd = (InterfaceC6547rd) this.f24466d.get("ENDCARD");
            if (this.f24463a.getEndCardType() == 2 && (interfaceC6547rd instanceof C6289im)) {
                ((C6289im) interfaceC6547rd).m22151m();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public void m21941u() {
            InterfaceC6547rd interfaceC6547rdM21879a;
            View viewMo24126a;
            ScopeExpressContainer scopeExpressContainer;
            if ("RETAIN".equalsIgnoreCase(this.f24477o) || (interfaceC6547rdM21879a = m21879a("RETAIN")) == null || !interfaceC6547rdM21879a.mo19427j() || (viewMo24126a = interfaceC6547rdM21879a.mo24126a()) == null || (scopeExpressContainer = this.f24468f) == null) {
                return;
            }
            scopeExpressContainer.addView(viewMo24126a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public void m21942v() {
            this.f24464b++;
            m21943w();
            m21896b();
        }

        /* JADX INFO: renamed from: w */
        private void m21943w() {
            InterfaceC6547rd interfaceC6547rd = (InterfaceC6547rd) this.f24466d.get("PRIVILEGE");
            if (interfaceC6547rd != null) {
                Iterator it = ScopeExpressContainer.C6040d.m19760d((ScopeExpressContainer) interfaceC6547rd.mo24126a()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC6227gf) it.next()).updateTextWithTimer("__CLICK_COUNT__", this.f24464b + "/" + this.f24473k);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: x */
        public boolean m21944x() {
            return this.f24475m;
        }

        private c(RewardPropModel rewardPropModel) {
            RewardConditionModel conditionModel;
            int count = 0;
            this.f24464b = 0;
            this.f24465c = 0;
            this.f24474l = true;
            this.f24475m = true;
            this.f24476n = false;
            this.f24478p = new CopyOnWriteArraySet();
            this.f24463a = rewardPropModel;
            if (rewardPropModel != null && (conditionModel = rewardPropModel.getConditionModel()) != null) {
                count = conditionModel.getCount();
            }
            this.f24473k = count;
            this.f24466d = new HashMap(4);
            this.f24467e = new ArrayList(4);
            this.f24471i = new C6548re();
        }

        /* JADX INFO: renamed from: d */
        private boolean m21910d() {
            RewardConditionModel conditionModel = this.f24463a.getConditionModel();
            if (conditionModel == null) {
                return false;
            }
            int i = this.f24473k;
            return (i > 0 && this.f24464b >= i) || (!this.f24476n && conditionModel.getPeriod() > 0 && this.f24465c >= conditionModel.getPeriod()) || (conditionModel.getBrowse() > 0 && (this.f24470h > ((long) conditionModel.getBrowse()) ? 1 : (this.f24470h == ((long) conditionModel.getBrowse()) ? 0 : -1)) >= 0) || (conditionModel.getCount() > 0 && this.f24464b >= conditionModel.getCount());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public void m21911e() {
            InterfaceC6547rd interfaceC6547rdM21879a;
            View viewMo24126a;
            if (this.f24468f == null || (interfaceC6547rdM21879a = m21879a("PRIVILEGE")) == null || (viewMo24126a = interfaceC6547rdM21879a.mo24126a()) == null) {
                return;
            }
            this.f24478p.remove("PRIVILEGE");
            this.f24468f.removeView(viewMo24126a);
        }

        /* JADX INFO: renamed from: f */
        private InterfaceC6307jc.a m21913f() {
            EndCardPageModel endCardModel = this.f24463a.getEndCardModel();
            if (endCardModel != null) {
                return new InterfaceC6307jc.a(endCardModel.getAction(), endCardModel.getProbability(), this.f24463a.getForceEndCard() == 1, false);
            }
            return InterfaceC6307jc.a.f24784f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public InterfaceC6307jc.a m21915g() {
            PrimarySkipCtrlModel primarySkipCtrlModel = this.f24463a.getPrimarySkipCtrlModel();
            if (primarySkipCtrlModel != null) {
                return new InterfaceC6307jc.a(primarySkipCtrlModel.getAction(), primarySkipCtrlModel.getProbability(), this.f24463a.getForceEndCard() == 1, true);
            }
            return InterfaceC6307jc.a.f24785g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public int m21917h() {
            if (this.f24463a.getPrimarySkipCtrlModel() != null) {
                return this.f24463a.getPrimarySkipCtrlModel().getDelay();
            }
            return 0;
        }

        /* JADX INFO: renamed from: i */
        private InterfaceC6307jc.a m21919i() {
            PrivilegePageModel privilegePageModel = this.f24463a.getPrivilegePageModel();
            if (privilegePageModel != null) {
                return new InterfaceC6307jc.a(privilegePageModel.getAction(), privilegePageModel.getProbability(), this.f24463a.getForceEndCard() == 1, false);
            }
            return InterfaceC6307jc.a.f24784f;
        }

        /* JADX INFO: renamed from: j */
        private InterfaceC6307jc.a m21921j() {
            RetainPageModel retainPageModel = this.f24463a.getRetainPageModel();
            if (retainPageModel != null) {
                return new InterfaceC6307jc.a(retainPageModel.getAction(), retainPageModel.getProbability(), this.f24463a.getForceEndCard() == 1, false);
            }
            return InterfaceC6307jc.a.f24784f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public void m21923k() {
            ScopeExpressContainer scopeExpressContainer = this.f24468f;
            if (scopeExpressContainer == null || this.f24463a == null) {
                return;
            }
            List<InterfaceC6227gf> listM19760d = ScopeExpressContainer.C6040d.m19760d(scopeExpressContainer);
            int period = this.f24463a.getConditionModel() != null ? this.f24463a.getConditionModel().getPeriod() : 0;
            int privilegeTime = this.f24463a.getPrivilegeType() == 1 ? this.f24463a.getPrivilegeTime() : 0;
            for (InterfaceC6227gf interfaceC6227gf : listM19760d) {
                interfaceC6227gf.updateTextWithTimer("__PERIOD_TIME__", (period / 1000) + "");
                interfaceC6227gf.updateTextWithTimer("__CLICK_TIME__", (privilegeTime / 1000) + "秒后");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public boolean m21926l() {
            return "PRIMARY".equalsIgnoreCase(this.f24477o) || this.f24478p.isEmpty();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public void m21927m() {
            AbstractC6093bl abstractC6093bl = this.f24472j;
            if (abstractC6093bl != null) {
                abstractC6093bl.m20236e();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public synchronized void m21930n() {
            this.f24466d.clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public void m21931o() {
            this.f24476n = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public void m21934p() {
            RewardPropModel rewardPropModel = this.f24463a;
            if (rewardPropModel == null || rewardPropModel.getPrivilegePageModel() == null) {
                return;
            }
            long remain = this.f24463a.getPrivilegePageModel().getRemain();
            if (remain > 0) {
                a aVar = new a(remain, 1000L, remain);
                this.f24472j = aVar;
                aVar.m20238g();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public void m21935q() {
            AbstractC6093bl abstractC6093bl = this.f24472j;
            if (abstractC6093bl != null) {
                abstractC6093bl.m20237f();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public void m21937r() {
            this.f24469g = System.currentTimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m21903c() {
            AbstractC6093bl abstractC6093bl = this.f24472j;
            if (abstractC6093bl != null) {
                abstractC6093bl.m20234a();
                this.f24472j = null;
            }
        }

        /* JADX INFO: renamed from: b */
        private void m21896b() {
            if (m21910d() && m21944x()) {
                m21892a(InterfaceC6604te.a.FINALLY);
                this.f24475m = false;
                this.f24471i.m24129a(InterfaceC6576se.a.REWARD_CLAIM_EVENT, null, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m21904c(long j) {
            RewardConditionModel conditionModel;
            int browse;
            RewardPropModel rewardPropModel = this.f24463a;
            if (rewardPropModel == null || (conditionModel = rewardPropModel.getConditionModel()) == null || (browse = conditionModel.getBrowse()) <= 0) {
                return;
            }
            int i = browse - ((int) j);
            InterfaceC6547rd interfaceC6547rd = (InterfaceC6547rd) this.f24466d.get("PRIVILEGE");
            if (interfaceC6547rd != null) {
                Iterator it = ScopeExpressContainer.C6040d.m19760d((ScopeExpressContainer) interfaceC6547rd.mo24126a()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC6227gf) it.next()).updateTextWithTimer("__BROWSE__TIME__", (i / 1000) + "");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m21897b(int i) {
            if (!this.f24476n) {
                this.f24465c = i;
            }
            long j = i;
            m21881a(j);
            m21907d(j);
            m21896b();
        }

        /* JADX INFO: renamed from: d */
        private void m21907d(long j) {
            ScopeExpressContainer scopeExpressContainer;
            RewardPropModel rewardPropModel;
            InterfaceC6547rd interfaceC6547rdM21879a = m21879a("RETAIN");
            if (interfaceC6547rdM21879a == null || interfaceC6547rdM21879a.mo24126a() == null || (scopeExpressContainer = (ScopeExpressContainer) interfaceC6547rdM21879a.mo24126a()) == null || (rewardPropModel = this.f24463a) == null) {
                return;
            }
            int period = rewardPropModel.getConditionModel() != null ? this.f24463a.getConditionModel().getPeriod() : 0;
            for (InterfaceC6227gf interfaceC6227gf : ScopeExpressContainer.C6040d.m19760d(scopeExpressContainer)) {
                long j2 = (((long) period) - j) / 1000;
                if (((int) j2) >= 0) {
                    interfaceC6227gf.updateTextWithTimer("__RETAIN_TIME__", j2 + "");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m21882a(ScopeExpressContainer scopeExpressContainer) {
            this.f24468f = scopeExpressContainer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m21892a(InterfaceC6604te.a aVar) {
            List listM19759c;
            if (!this.f24467e.isEmpty() && InterfaceC6604te.a.FINALLY == aVar) {
                Iterator it = this.f24467e.iterator();
                while (it.hasNext()) {
                    ((InterfaceC6307jc.b) it.next()).mo22413a(1);
                }
            }
            ArrayList arrayList = new ArrayList();
            for (InterfaceC6547rd interfaceC6547rd : this.f24466d.values()) {
                if (interfaceC6547rd != null && (listM19759c = ScopeExpressContainer.C6040d.m19759c((ScopeExpressContainer) interfaceC6547rd.mo24126a())) != null) {
                    arrayList.addAll(listM19759c);
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((InterfaceC6604te) obj).updateTextWithStatus(aVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public InterfaceC6307jc.a m21895b(String str) {
            if ("PRIVILEGE".equalsIgnoreCase(str)) {
                return m21919i();
            }
            if ("RETAIN".equalsIgnoreCase(str)) {
                return m21921j();
            }
            if ("ENDCARD".equalsIgnoreCase(str)) {
                return m21913f();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m21906c(String str) {
            this.f24477o = str;
            if ("PRIMARY".equalsIgnoreCase(str)) {
                return;
            }
            this.f24478p.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m21909d(String str) {
            this.f24478p.remove(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m21898b(long j) {
            this.f24470h += j;
            m21910d();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m21894a(boolean z) {
            if (z) {
                m21880a();
                return;
            }
            RewardPropModel rewardPropModel = this.f24463a;
            if (rewardPropModel == null || rewardPropModel.getPrivilegeType() != 1 || System.currentTimeMillis() - this.f24469g <= this.f24463a.getPrivilegeTime()) {
                return;
            }
            m21880a();
        }

        /* JADX INFO: renamed from: a */
        public void m21945a(int i) {
            RewardPropModel rewardPropModel = this.f24463a;
            if (rewardPropModel == null || rewardPropModel.getPrivilegeType() != 2 || i <= this.f24463a.getPrivilegeTime() || !this.f24474l) {
                return;
            }
            this.f24474l = false;
            m21880a();
        }

        /* JADX INFO: renamed from: a */
        private void m21880a() {
            InterfaceC6547rd interfaceC6547rdM21879a;
            ScopeExpressContainer scopeExpressContainer;
            if ("PRIVILEGE".equalsIgnoreCase(this.f24477o) || !m21944x() || (interfaceC6547rdM21879a = m21879a("PRIVILEGE")) == null || !interfaceC6547rdM21879a.mo19427j()) {
                return;
            }
            View viewMo24126a = interfaceC6547rdM21879a.mo24126a();
            m21943w();
            if (viewMo24126a == null || (scopeExpressContainer = this.f24468f) == null) {
                return;
            }
            scopeExpressContainer.addView(viewMo24126a);
        }

        /* JADX INFO: renamed from: a */
        private synchronized InterfaceC6547rd m21879a(String str) {
            return (InterfaceC6547rd) this.f24466d.get(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public synchronized void m21893a(String str, InterfaceC6547rd interfaceC6547rd) {
            try {
                if ("PRIMARY".equals(str) && (interfaceC6547rd instanceof C6289im)) {
                    this.f24471i.mo21045a(((C6289im) interfaceC6547rd).m22152n());
                }
                this.f24466d.put(str, interfaceC6547rd);
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m21891a(InterfaceC6307jc.b bVar) {
            this.f24467e.add(bVar);
        }

        /* JADX INFO: renamed from: a */
        private void m21881a(long j) {
            RewardPropModel rewardPropModel;
            if (this.f24468f == null || (rewardPropModel = this.f24463a) == null) {
                return;
            }
            int period = rewardPropModel.getConditionModel() != null ? this.f24463a.getConditionModel().getPeriod() : 0;
            int privilegeTime = this.f24463a.getPrivilegeType() == 1 ? this.f24463a.getPrivilegeTime() : 0;
            for (InterfaceC6227gf interfaceC6227gf : ScopeExpressContainer.C6040d.m19760d(this.f24468f)) {
                int i = (int) ((((long) period) - j) / 1000);
                if (i > 0) {
                    interfaceC6227gf.updateTextWithTimer("__PERIOD_TIME__", i + "");
                }
                int i2 = (int) ((((long) privilegeTime) - j) / 1000);
                if (i2 > 0) {
                    interfaceC6227gf.updateTextWithTimer("__CLICK_TIME__", i2 + "秒后");
                } else {
                    interfaceC6227gf.updateTextWithTimer("__CLICK_TIME__", "");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hm$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d extends C6285ii.d implements InterfaceC6658vc {

        /* JADX INFO: renamed from: com.beizi.fusion.hm$d$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends AbstractC6308jd {
            public a() {
            }

            @Override // com.beizi.fusion.AbstractC6308jd
            /* JADX INFO: renamed from: a */
            public void mo21946a() {
                if (C6262hm.this.f24461B != null) {
                    C6262hm.this.f24461B.m21927m();
                }
            }

            @Override // com.beizi.fusion.AbstractC6308jd
            /* JADX INFO: renamed from: b */
            public void mo21947b() {
                if (C6262hm.this.f24461B != null) {
                    C6262hm.this.f24461B.m21935q();
                }
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.hm$d$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements InterfaceC6082ba {
            public b() {
            }

            @Override // com.beizi.fusion.InterfaceC6082ba
            /* JADX INFO: renamed from: a */
            public void mo20127a(long j) {
                if (C6262hm.this.f24461B != null) {
                    C6262hm.this.f24461B.m21898b(j);
                    C6262hm.this.f24461B.m21904c(j);
                }
                C6072b0.m20061a().m20063b().mo19421b(this);
            }
        }

        public d(String str) {
            super(str);
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6687wd
        /* JADX INFO: renamed from: a */
        public void mo20657a(View view) {
            super.mo20657a(view);
            view.setClickable(true);
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6631ud
        /* JADX INFO: renamed from: b */
        public void mo20658b() {
            super.mo20658b();
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21906c(this.f24607d);
            }
            if ("PRIVILEGE".equalsIgnoreCase(this.f24607d) && C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21934p();
                C6262hm.this.f24461B.m21904c(0L);
                C6072b0.m20061a().m20063b().mo19422b(new a());
            }
            if ("ENDCARD".equalsIgnoreCase(this.f24607d)) {
                if (C6262hm.this.f24461B != null) {
                    C6262hm.this.f24461B.m21931o();
                    C6262hm.this.f24461B.m21940t();
                    return;
                }
                return;
            }
            View view = C6262hm.this.f23507q;
            if (view instanceof ScopeExpressContainer) {
                ((ScopeExpressContainer) view).onActivityPause();
                ScopeExpressContainer.C6040d.m19764h((ScopeExpressContainer) C6262hm.this.f23507q);
            }
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6687wd
        /* JADX INFO: renamed from: f */
        public void mo20661f() {
            super.mo20661f();
            if (C6262hm.this.f24460A != null) {
                C6262hm.this.f24460A.remove(this.f24607d);
            }
        }

        @Override // com.beizi.fusion.InterfaceC6658vc
        /* JADX INFO: renamed from: h */
        public void mo21874h() {
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21941u();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6658vc
        /* JADX INFO: renamed from: i */
        public void mo21875i() {
            C6262hm.this.m21867u();
        }

        @Override // com.beizi.fusion.InterfaceC6658vc
        /* JADX INFO: renamed from: j */
        public void mo21876j() {
            if (C6262hm.this.f24461B == null || !C6262hm.this.f24461B.m21944x()) {
                return;
            }
            C6262hm.this.f24461B.m21894a(true);
        }

        @Override // com.beizi.fusion.InterfaceC6658vc
        /* JADX INFO: renamed from: k */
        public void mo21877k() {
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21939s();
            }
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6659vd
        public void onAdClicked() {
            super.onAdClicked();
            if ("PRIVILEGE".equalsIgnoreCase(this.f24607d)) {
                C6072b0.m20061a().m20063b().mo19419a(new b());
            }
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21942v();
                C6262hm.this.f24461B.m21892a(InterfaceC6604te.a.SELECTED);
                C6262hm.this.f24461B.m21903c();
            }
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6631ud
        public void onAdClosed() {
            super.onAdClosed();
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21909d(this.f24607d);
                C6262hm c6262hm = C6262hm.this;
                if (c6262hm.f23507q == null || !c6262hm.f24461B.m21926l()) {
                    return;
                }
                ((ScopeExpressContainer) C6262hm.this.f23507q).onActivityResume();
                ScopeExpressContainer.C6040d.m19765i((ScopeExpressContainer) C6262hm.this.f23507q);
            }
        }
    }

    public C6262hm(Context context, AbstractC6138da abstractC6138da, EnumC6127d enumC6127d) {
        super(context, abstractC6138da, enumC6127d);
        this.f24460A = new HashMap(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m21867u() {
        InterfaceC6362lb interfaceC6362lb = this.f23508r;
        if (interfaceC6362lb instanceof AbstractC5988a1) {
            ((AbstractC5988a1) interfaceC6362lb).m19428k();
        }
    }

    @Override // com.beizi.fusion.C6285ii
    /* JADX INFO: renamed from: d */
    public C6827zo mo21871d(InterfaceC6603td interfaceC6603td) {
        return new C6289im(interfaceC6603td);
    }

    @Override // com.beizi.fusion.C6285ii, com.beizi.fusion.AbstractC6134d6
    /* JADX INFO: renamed from: j */
    public AbstractC6134d6.b mo20650j() {
        return new e();
    }

    @Override // com.beizi.fusion.C6285ii, com.beizi.fusion.AbstractC6134d6
    /* JADX INFO: renamed from: k */
    public void mo20651k() {
        super.mo20651k();
        c cVar = this.f24461B;
        if (cVar != null) {
            cVar.m21930n();
        }
        this.f24460A.clear();
    }

    @Override // com.beizi.fusion.C6285ii
    /* JADX INFO: renamed from: q */
    public AbstractC6134d6.b mo21872q() {
        return new b();
    }

    @Override // com.beizi.fusion.C6285ii
    /* JADX INFO: renamed from: t */
    public void mo21873t() {
        super.mo21873t();
        Map map = this.f24460A;
        if (map == null || map.isEmpty()) {
            return;
        }
        for (InterfaceC6547rd interfaceC6547rd : this.f24460A.values()) {
            if (interfaceC6547rd != null) {
                interfaceC6547rd.mo24127a((InterfaceC6687wd) this.f24600w.get(Integer.valueOf(interfaceC6547rd.hashCode())));
            }
        }
    }

    @Override // com.beizi.fusion.C6285ii
    /* JADX INFO: renamed from: a */
    public void mo21869a(InterfaceC6603td interfaceC6603td, AdItemModel adItemModel) {
        super.mo21869a(interfaceC6603td, adItemModel);
        String[] strArr = {"PRIVILEGE", "RETAIN", "ENDCARD"};
        for (int i = 0; i < 3; i++) {
            String str = strArr[i];
            if (str.equals(adItemModel.getCategory())) {
                InterfaceC6547rd interfaceC6547rdMo21868a = mo21868a(interfaceC6603td, adItemModel, new d(str));
                if (interfaceC6547rdMo21868a instanceof C6289im) {
                    this.f24460A.put(str, interfaceC6547rdMo21868a);
                    c cVar = this.f24461B;
                    if (cVar != null) {
                        InterfaceC6307jc.a aVarM21895b = cVar.m21895b(str);
                        ((C6289im) interfaceC6547rdMo21868a).m22147a(aVarM21895b);
                        this.f24461B.m21893a(str, interfaceC6547rdMo21868a);
                        this.f24461B.m21891a(aVarM21895b);
                    }
                }
            }
        }
    }

    @Override // com.beizi.fusion.C6285ii, com.beizi.fusion.AbstractC6134d6
    /* JADX INFO: renamed from: b */
    public InterfaceC6547rd mo20645b(InterfaceC6603td interfaceC6603td) {
        RewardPropModel rewardPropModel;
        AdItemModel adItemModelMo24014c = interfaceC6603td.mo24014c();
        if (adItemModelMo24014c != null && (rewardPropModel = adItemModelMo24014c.getRewardPropModel()) != null) {
            this.f24461B = new c(rewardPropModel);
        }
        InterfaceC6547rd interfaceC6547rdMo20645b = super.mo20645b(interfaceC6603td);
        if (interfaceC6547rdMo20645b instanceof C6289im) {
            InterfaceC6687wd interfaceC6687wd = this.f23506p;
            if (interfaceC6687wd instanceof InterfaceC6658vc) {
                C6289im c6289im = (C6289im) interfaceC6547rdMo20645b;
                c6289im.m22148a((InterfaceC6658vc) interfaceC6687wd);
                c cVar = this.f24461B;
                if (cVar != null) {
                    InterfaceC6307jc.a aVarM21915g = cVar.m21915g();
                    c6289im.m22147a(aVarM21915g);
                    this.f24461B.m21893a("PRIMARY", interfaceC6547rdMo20645b);
                    this.f24461B.m21891a(aVarM21915g);
                }
            }
            if (m21865b(this.f23506p)) {
                ((C6289im) interfaceC6547rdMo20645b).m22149a((InterfaceC6686wc) this.f23506p);
            }
        }
        return interfaceC6547rdMo20645b;
    }

    @Override // com.beizi.fusion.C6285ii
    /* JADX INFO: renamed from: c */
    public C6827zo mo21870c(InterfaceC6603td interfaceC6603td) {
        return new C6289im(interfaceC6603td);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.hm$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e extends C6285ii.h implements InterfaceC6658vc, InterfaceC6686wc {
        private e() {
            super();
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6687wd
        /* JADX INFO: renamed from: a */
        public void mo20657a(View view) {
            InterfaceC6685wb interfaceC6685wbM19758b;
            super.mo20657a(view);
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21882a((ScopeExpressContainer) C6262hm.this.f23507q);
                C6262hm.this.f24461B.m21923k();
                if (C6262hm.this.f24461B.m21917h() >= 0 || (interfaceC6685wbM19758b = ScopeExpressContainer.C6040d.m19758b((ScopeExpressContainer) C6262hm.this.f23507q)) == null) {
                    return;
                }
                interfaceC6685wbM19758b.delayExposure(C6262hm.this.f24461B.m21917h());
            }
        }

        @Override // com.beizi.fusion.C6285ii.h, com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6631ud
        /* JADX INFO: renamed from: b */
        public void mo20658b() {
            InterfaceC6685wb interfaceC6685wbM19758b;
            super.mo20658b();
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21906c("PRIMARY");
                C6262hm.this.f24461B.m21937r();
                if (C6262hm.this.f24461B.m21917h() <= 0 || (interfaceC6685wbM19758b = ScopeExpressContainer.C6040d.m19758b((ScopeExpressContainer) C6262hm.this.f23507q)) == null) {
                    return;
                }
                interfaceC6685wbM19758b.delayExposure(C6262hm.this.f24461B.m21917h());
            }
        }

        @Override // com.beizi.fusion.InterfaceC6686wc
        /* JADX INFO: renamed from: c */
        public void mo21948c() {
            InterfaceC5997aa interfaceC5997aa = (InterfaceC5997aa) C6262hm.this.m21027c();
            if (interfaceC5997aa instanceof InterfaceC6660ve) {
                ((InterfaceC6660ve) interfaceC5997aa).mo24991c();
            }
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6760xd
        /* JADX INFO: renamed from: d */
        public void mo20659d() {
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21939s();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6658vc
        /* JADX INFO: renamed from: h */
        public void mo21874h() {
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21941u();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6658vc
        /* JADX INFO: renamed from: i */
        public void mo21875i() {
            C6262hm.this.m21867u();
        }

        @Override // com.beizi.fusion.InterfaceC6658vc
        /* JADX INFO: renamed from: j */
        public void mo21876j() {
            if (C6262hm.this.f24461B == null || !C6262hm.this.f24461B.m21944x()) {
                return;
            }
            C6262hm.this.f24461B.m21894a(true);
        }

        @Override // com.beizi.fusion.InterfaceC6658vc
        /* JADX INFO: renamed from: k */
        public void mo21877k() {
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21939s();
            }
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6659vd
        public void onAdClicked() {
            super.onAdClicked();
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21892a(InterfaceC6604te.a.SELECTED);
            }
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21894a(false);
            }
        }

        @Override // com.beizi.fusion.C6285ii.h, com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6631ud
        public void onAdClosed() {
            super.onAdClosed();
        }

        @Override // com.beizi.fusion.AbstractC6134d6.b, com.beizi.fusion.InterfaceC6760xd
        /* JADX INFO: renamed from: a */
        public void mo20656a(int i) {
            if (C6262hm.this.f24461B != null) {
                C6262hm.this.f24461B.m21897b(i);
                C6262hm.this.f24461B.m21945a(i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.beizi.fusion.C6285ii
    /* JADX INFO: renamed from: a */
    public InterfaceC6547rd mo21868a(InterfaceC6603td interfaceC6603td, AdItemModel adItemModel, AbstractC6134d6.b bVar) {
        InterfaceC6547rd interfaceC6547rdMo21868a = super.mo21868a(interfaceC6603td, adItemModel, bVar);
        if ((interfaceC6547rdMo21868a instanceof C6289im) && (bVar instanceof InterfaceC6658vc)) {
            ((C6289im) interfaceC6547rdMo21868a).m22148a((InterfaceC6658vc) bVar);
        }
        return interfaceC6547rdMo21868a;
    }

    /* JADX INFO: renamed from: b */
    private boolean m21865b(AbstractC6134d6.b bVar) {
        if (bVar != null) {
            return e.class.isAssignableFrom(bVar.getClass());
        }
        return false;
    }
}
