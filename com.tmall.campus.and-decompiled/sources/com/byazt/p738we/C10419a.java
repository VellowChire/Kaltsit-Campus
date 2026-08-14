package com.byazt.p738we;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.aka.C7006w;
import com.byazt.p261am.C7012a;
import com.byazt.p261am.C7013dt;
import com.byazt.p261am.C7014i;
import com.byazt.p261am.C7015mj;
import com.byazt.p261am.C7016t;
import com.byazt.p261am.C7018w;
import com.byazt.p291bw.C7299a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p329dn.C7541i;
import com.byazt.p329dn.InterfaceC7543vf;
import com.byazt.p329dn.RunnableC7539a;
import com.byazt.p342ec.C7618dt;
import com.byazt.p342ec.InterfaceC7620vf;
import com.byazt.p362fc.C7749a;
import com.byazt.p362fc.C7751i;
import com.byazt.p362fc.C7752t;
import com.byazt.p362fc.C7754w;
import com.byazt.p362fc.InterfaceC7750dt;
import com.byazt.p416ho.C8141vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p457je.C8511mj;
import com.byazt.p457je.C8513vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p514ma.InterfaceC8889vf;
import com.byazt.p515mb.C8894a;
import com.byazt.p517md.C8907a;
import com.byazt.p517md.C8908t;
import com.byazt.p551nt.C9232jq;
import com.byazt.p551nt.C9236mg;
import com.byazt.p551nt.C9244td;
import com.byazt.p559ob.C9274vf;
import com.byazt.p576oz.C9423a;
import com.byazt.p576oz.C9424dt;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p647sb.C9885a;
import com.byazt.p671tb.C10097vf;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p680tm.C10128vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10289vf;
import com.byazt.p738we.InterfaceC10428vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.byazt.p822zs.C11182dt;
import com.byazt.p822zs.C11184mj;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.dinamicx.DXError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.we.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 692, 63})
public class C10419a implements InterfaceC8889vf, InterfaceC10428vf {

    /* JADX INFO: renamed from: a */
    public C10128vf f47406a;

    /* JADX INFO: renamed from: dt */
    public C10127a f47407dt;

    /* JADX INFO: renamed from: fo */
    public InterfaceC7543vf f47408fo;

    /* JADX INFO: renamed from: g */
    public Handler f47409g;

    /* JADX INFO: renamed from: i */
    public C9709a f47410i;

    /* JADX INFO: renamed from: mj */
    public C10105a f47411mj;

    /* JADX INFO: renamed from: vf */
    public Map<Integer, List<C9711fo>> f47413vf;

    /* JADX INFO: renamed from: w */
    public String f47414w;

    /* JADX INFO: renamed from: y */
    public List<Integer> f47415y;

    /* JADX INFO: renamed from: t */
    public final List<C9711fo> f47412t = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: z */
    public boolean f47416z = false;

    public C10419a() {
        Looper looperM40016a = C8653i.m40016a();
        if (looperM40016a != null) {
            this.f47409g = new Handler(looperM40016a) { // from class: com.byazt.we.a.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    C10419a.this.m50898vf(message);
                }
            };
        } else {
            C8653i.m40029vf();
            this.f47409g = new Handler(C8653i.m40016a()) { // from class: com.byazt.we.a.2
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    C10419a.this.m50898vf(message);
                }
            };
        }
    }

    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: vf */
    public void mo50914vf(InterfaceC10428vf.vf vfVar) {
        C10127a c10127aMo50934vf = vfVar.mo50934vf();
        this.f47407dt = c10127aMo50934vf;
        c10127aMo50934vf.m49397vf(this.f47409g);
        this.f47406a = this.f47407dt.m49355cz();
        this.f47410i = this.f47407dt.m49381qa();
        C10105a c10105aM49378p = this.f47407dt.m49378p();
        this.f47411mj = c10105aM49378p;
        this.f47414w = c10105aM49378p.mo49178c();
        this.f47413vf = this.f47410i.m46664yz();
        ArrayList arrayList = new ArrayList();
        this.f47415y = arrayList;
        arrayList.addAll(this.f47413vf.keySet());
        C8907a.m41587vf(this.f47415y);
        this.f47406a.m49431vf(this.f47415y);
        this.f47406a.m49423mj(this.f47410i.m46630pw());
        List<C9711fo> listM39007vf = C8511mj.m39007vf(this.f47410i.m46663yq());
        List<C9711fo> listM39001a = C8511mj.m39001a(this.f47410i.m46663yq());
        this.f47406a.m49435y(listM39007vf == null ? 0 : listM39007vf.size());
        this.f47406a.m49418g(listM39001a == null ? 0 : listM39001a.size());
        Handler handler = this.f47409g;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(6, this.f47410i.m46618m());
        }
        if (!this.f47407dt.m49380pw()) {
            C10923w.m53313vf(this.f47411mj, this.f47410i.m46592em(), !this.f47407dt.m49408ww(), this.f47407dt.m49352ab().f43696vf, 0, (Map<String, Object>) null);
        }
        if (this.f47410i.m46617lg()) {
            vfVar.mo50935vf(vfVar.mo50934vf());
        } else {
            if (C8651a.m40002a()) {
                C8651a.m40000a(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "开始加载广告 num:" + this.f47410i.m46630pw());
            }
            m50893t(0);
        }
        C8894a.m41370vf(C8155a.m36855a()).m41393vf(1);
    }

    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: a */
    public void mo50904a(InterfaceC10428vf.vf vfVar) {
        InterfaceC7750dt interfaceC7750dtM34056vf = C7751i.m34056vf();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        ((C7754w) interfaceC7750dtM34056vf).m34065vf(this.f47407dt.m49375mp(), jElapsedRealtime, this.f47411mj, this.f47410i, new InterfaceC7750dt.vf() { // from class: com.byazt.we.a.3
            @Override // com.byazt.p362fc.InterfaceC7750dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo34055vf(C7749a c7749a) {
                Map<Integer, List<C9711fo>> map = C10419a.this.f47413vf;
                List<C9711fo> list = map != null ? map.get(0) : null;
                C10419a c10419a = C10419a.this;
                c10419a.m50899vf(c10419a.f47411mj, list, c7749a, jElapsedRealtime);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m50893t(int i) {
        if (i < 0) {
            return;
        }
        if (C8511mj.m39010vf(i, this.f47415y)) {
            int iM46610jr = this.f47410i.m46610jr();
            C8651a.m40000a(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "the " + i + " level is first level normal ad and ParallelNum:" + iM46610jr);
            for (int i2 = 0; i2 < iM46610jr; i2++) {
                m50892dt(i + i2);
            }
            return;
        }
        m50892dt(i);
    }

    /* JADX INFO: renamed from: dt */
    private void m50892dt(int i) {
        if (this.f47407dt.m49359dt() || m50908i()) {
            C8651a.m40000a(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "已经触发过成功、失败回调...");
            return;
        }
        if (this.f47407dt.m49363fo()) {
            C8651a.m40000a(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "已经触发过destroy操作...");
            return;
        }
        if (m50905a()) {
            return;
        }
        if (i >= this.f47415y.size()) {
            C8651a.m40000a(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "第 " + i + " 层没有广告可以请求...");
            return;
        }
        Integer num = this.f47415y.get(i);
        int iIntValue = num.intValue();
        if (this.f47406a.m49426t(iIntValue)) {
            m50893t(i + 1);
            return;
        }
        if (C8511mj.m39002a(iIntValue) && this.f47406a.m49413a() == -1) {
            C8651a.m40000a(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "开启serverBidding exchange 请求....");
            m50916vf(this.f47413vf.get(num));
            m50910vf(i);
            return;
        }
        this.f47406a.m49414a(iIntValue);
        m50897vf(iIntValue, i);
        if (C8511mj.m39004t(iIntValue) || C8511mj.m39002a(iIntValue)) {
            C8651a.m40000a(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "第 " + i + "层 ClientBidding,ServerBidding 广告，levelSort：" + iIntValue + "，同时请求下一层广告...");
            m50893t(i + 1);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50897vf(int i, int i2) {
        long jM46593f;
        Handler handler;
        Map<Integer, List<C9711fo>> map = this.f47413vf;
        if (map == null) {
            return;
        }
        final List<C9711fo> list = map.get(Integer.valueOf(i));
        StringBuilder sb = new StringBuilder();
        sb.append(C8652dt.m40013vf(this.f47410i));
        sb.append("loadLevelWaterFall start...执行当前加载层级 ：");
        sb.append(i2);
        sb.append(" levelSort:");
        sb.append(i);
        sb.append("  waterFallConfig.size:");
        sb.append(list == null ? 0 : list.size());
        C8651a.m40000a(MediationConstant.TAG, sb.toString());
        if (C9244td.m43603vf(list)) {
            return;
        }
        this.f47406a.m49429vf(i, list.size());
        if (C8511mj.m39004t(i)) {
            jM46593f = this.f47410i.m46628p();
        } else {
            jM46593f = this.f47410i.m46593f();
        }
        Message messageObtain = Message.obtain();
        if (C8511mj.m39009vf(i)) {
            messageObtain.what = 1;
        } else if (C8511mj.m39004t(i)) {
            messageObtain.what = 2;
        } else if (C8511mj.m39002a(i)) {
            messageObtain.what = 3;
        } else {
            messageObtain.what = 4;
            messageObtain.obj = C9232jq.m43527vf(i);
        }
        messageObtain.arg1 = i;
        Handler handler2 = this.f47409g;
        if (handler2 != null) {
            handler2.sendMessageDelayed(messageObtain, jM46593f);
        }
        long jM46623mp = this.f47410i.m46623mp();
        if (jM46623mp != 0 && (handler = this.f47409g) != null) {
            handler.removeMessages(5);
            this.f47409g.sendEmptyMessageDelayed(5, jM46623mp);
        }
        for (final int i3 = 0; i3 < list.size(); i3++) {
            try {
                C8653i.m40019dt(new Runnable() { // from class: com.byazt.we.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C10419a.this.m50913vf((C9711fo) list.get(i3), list.size());
                    }
                });
                if (this.f47407dt.m49408ww()) {
                    this.f47407dt.m49365gn();
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50913vf(C9711fo c9711fo, int i) {
        if (c9711fo != null && this.f47411mj != null) {
            m50915vf(c9711fo.m46698jq(), c9711fo.m46702lg(), c9711fo.m46713qa(), C10289vf.m50331vf(this.f47411mj.mo49221tn(), c9711fo.m46729w()), 0, "广告请求中");
        }
        C8651a.m40000a(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "开始 某一层级的waterFallConfig请求 WaterFallConfig:" + c9711fo.toString());
        C9885a c9885aM47745vf = C9885a.m47745vf(c9711fo, this);
        c9885aM47745vf.m47777t(1);
        c9885aM47745vf.m47747a(1);
        c9885aM47745vf.m47780vf(i);
        c9885aM47745vf.m47785vf(!this.f47407dt.m49408ww());
        c9885aM47745vf.m47781vf(SystemClock.elapsedRealtime());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C7012a());
        arrayList.add(new C7015mj());
        arrayList.add(new C7013dt());
        arrayList.add(new C7018w());
        arrayList.add(new C7016t());
        new C7014i(arrayList).m26962vf(this.f47407dt, c9885aM47745vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m50916vf(final List<C9711fo> list) {
        final Context context = this.f47407dt.getContext();
        if (context != null) {
            C8653i.m40019dt(new Runnable() { // from class: com.byazt.we.a.5
                @Override // java.lang.Runnable
                public void run() {
                    C10419a c10419a = C10419a.this;
                    c10419a.m50911vf(context, c10419a.f47411mj, list, !C10419a.this.f47407dt.m49408ww());
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50910vf(final int i) {
        InterfaceC7543vf interfaceC7543vfM32222vf = C7541i.m32222vf(this.f47410i);
        this.f47408fo = interfaceC7543vfM32222vf;
        Handler handler = this.f47409g;
        C9709a c9709a = this.f47410i;
        interfaceC7543vfM32222vf.mo32221vf(handler, c9709a, new RunnableC7539a(c9709a, new Runnable() { // from class: com.byazt.we.a.6
            @Override // java.lang.Runnable
            public void run() {
                C10419a.this.m50893t(i + 1);
            }
        }));
    }

    /* JADX INFO: renamed from: a */
    public boolean m50905a() {
        return mo50906a(null, 3);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo50906a(C9711fo c9711fo, int i) {
        if (this.f47407dt.m49359dt() || m50908i()) {
            return true;
        }
        if (this.f47406a.m49420i()) {
            C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "触发总超时或全部代码位响应结束.....totalTimeout：" + this.f47406a.m49420i() + "  allWtfFinish:" + this.f47406a.m49436y());
            if (!C9244td.m43603vf(this.f47407dt.m49412z()) || !C9244td.m43603vf(this.f47407dt.m49371l()) || !C9244td.m43603vf(this.f47407dt.m49366h())) {
                m50909t();
            } else {
                if (C8141vf.m36746a(this.f47410i)) {
                    C8651a.m40000a(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "总加载时间超时.......isCallback:true");
                    if (C8141vf.m36750vf(this.f47407dt, this.f47415y, this.f47413vf)) {
                        m50909t();
                        return true;
                    }
                }
                this.f47416z = true;
                m50912vf(new C7303vf(10003, C7303vf.m30599vf(10003)));
            }
            return true;
        }
        if (this.f47406a.m49436y()) {
            C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "全部广告完成响应...");
            if (!C9244td.m43603vf(this.f47407dt.m49412z()) || !C9244td.m43603vf(this.f47407dt.m49371l()) || !C9244td.m43603vf(this.f47407dt.m49366h())) {
                m50909t();
            } else {
                m50912vf(new C7303vf(DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION, C7303vf.m30599vf(DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION)));
            }
            return true;
        }
        if (this.f47407dt.m49369jq()) {
            C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "p层广告已经满足返回条件...");
            m50909t();
            return true;
        }
        if (!(this.f47410i.m46633r() && this.f47406a.m49425t()) && this.f47410i.m46633r()) {
            return false;
        }
        if (c9711fo == null) {
            if (this.f47407dt.m49390tn() && this.f47407dt.m49377ot()) {
                C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "p层&普通层广告 已经满足返回条件 V1 .........");
                m50909t();
                return true;
            }
            if (!this.f47407dt.m49353c() || !this.f47406a.m49419g() || !this.f47406a.m49417fo() || !this.f47407dt.m49354cp()) {
                return false;
            }
            C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "p层&普通&Bidding层广告 已经满足返回条件 V2 .........");
            m50909t();
            return true;
        }
        if (this.f47407dt.m49390tn() && this.f47407dt.m49377ot()) {
            for (AbstractC10288t abstractC10288t : this.f47407dt.m49371l()) {
                InterfaceC7620vf interfaceC7620vfM32998vf = C7618dt.m32998vf(this.f47410i);
                C10127a c10127a = this.f47407dt;
                Map<Integer, List<C9711fo>> map = this.f47413vf;
                if (interfaceC7620vfM32998vf.mo32996vf(c10127a, abstractC10288t, map == null ? null : map.get(Integer.valueOf(C8511mj.m39006vf(this.f47410i, abstractC10288t))))) {
                    C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "p层&普通层广告 已经满足返回条件 V3 .........");
                    m50909t();
                    return true;
                }
            }
            return false;
        }
        if (!this.f47407dt.m49353c() || !this.f47406a.m49419g() || !this.f47406a.m49417fo() || !this.f47407dt.m49354cp()) {
            return false;
        }
        C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "p层&普通&Bidding层广告 已经满足返回条件 V4 .........");
        m50909t();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50898vf(Message message) {
        int i = message.arg1;
        switch (message.what) {
            case 1:
            case 4:
                StringBuilder sb = new StringBuilder();
                sb.append(C8652dt.m40013vf(this.f47410i));
                sb.append(message.what == 1 ? "P层" : "普通层");
                sb.append("广告触发层超时.........levelSort:");
                sb.append(i);
                C8651a.m40003dt(MediationConstant.TAG, sb.toString());
                C10127a c10127a = this.f47407dt;
                if (c10127a != null) {
                    C7006w.m26946vf(c10127a.m49386t(), "t_out_" + this.f47407dt.m49394vf().incrementAndGet(), this.f47407dt.m49409xj());
                }
                this.f47406a.m49416dt(i);
                if (m50905a()) {
                    return;
                }
                m50893t(m50903a(i));
                return;
            case 2:
                C10127a c10127a2 = this.f47407dt;
                if (c10127a2 != null) {
                    C7006w.m26946vf(c10127a2.m49386t(), "cb_t_out" + this.f47407dt.m49394vf().incrementAndGet(), this.f47407dt.m49409xj());
                }
                break;
            case 3:
                break;
            case 5:
                C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "触发最小层超时.........levelSort:" + i);
                m50905a();
                return;
            case 6:
                C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "触发总超时.........");
                C10127a c10127a3 = this.f47407dt;
                if (c10127a3 != null) {
                    C7006w.m26946vf(c10127a3.m49386t(), "total_t_out" + this.f47407dt.m49394vf().incrementAndGet(), this.f47407dt.m49409xj());
                }
                this.f47406a.m49415dt();
                this.f47407dt.m49352ab().f43697w = true;
                m50905a();
                return;
            default:
                return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C8652dt.m40013vf(this.f47410i));
        sb2.append(message.what == 2 ? "ClientBidding层" : "ServerBidding层层");
        sb2.append("广告触发层超时.........levelSort:");
        sb2.append(i);
        C8651a.m40003dt(MediationConstant.TAG, sb2.toString());
        this.f47406a.m49416dt(i);
        m50905a();
    }

    @Override // com.byazt.p514ma.InterfaceC8889vf
    /* JADX INFO: renamed from: vf */
    public void mo41304vf(List<AbstractC10288t> list, C9711fo c9711fo) {
        if (C9244td.m43603vf(list) || c9711fo == null) {
            return;
        }
        m50918vf(list, this.f47410i);
        m50915vf(c9711fo.m46698jq(), c9711fo.m46702lg(), c9711fo.m46713qa(), C10289vf.m50331vf(c9711fo.m46699ju(), c9711fo.m46729w()), 0, "广告加载成功");
        C8908t.m41600vf(this.f47414w, c9711fo, !C9244td.m43602a(list) ? list.get(0) : null);
        m50891a(list);
        int iM39005vf = C8511mj.m39005vf(this.f47410i, c9711fo);
        if (c9711fo.m46677ab() && C10097vf.m49120vf(this.f47406a, this.f47412t, c9711fo.m46698jq())) {
            C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "返回的普通广告被server Bidding过滤了......slotId:" + c9711fo.m46698jq());
            this.f47407dt.m49370ju().addAll(list);
            return;
        }
        C8513vf.m39017vf(this.f47407dt, list, false);
        this.f47406a.m49430vf(iM39005vf, c9711fo.m46698jq());
        if (this.f47407dt.m49408ww()) {
            m50895t(list);
        }
        if (this.f47406a.m49420i()) {
            m50917vf((List<AbstractC10288t>) null, new C7303vf(10012, "load ad timeout !!!"));
        } else {
            m50917vf(list, (C7303vf) null);
        }
        this.f47407dt.m49350a(list);
        if (this.f47407dt.m49374mj() && !this.f47407dt.m49408ww() && !this.f47407dt.m49380pw()) {
            this.f47407dt.m49356dt(c9711fo);
        }
        if (mo50906a(c9711fo, 1) || this.f47406a.m49433w(iM39005vf) != 0 || c9711fo.m46711po()) {
            return;
        }
        int iM50903a = m50903a(iM39005vf);
        m50894t(c9711fo, iM39005vf);
        C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "onAdLoaded levelSort: " + iM39005vf + " 广告全部响应结束&不满足返回条件，直接请求下一层广告 nextIdx：" + iM50903a);
        m50893t(iM50903a);
    }

    @Override // com.byazt.p514ma.InterfaceC8889vf
    /* JADX INFO: renamed from: vf */
    public void mo41303vf(C7303vf c7303vf, C9711fo c9711fo) {
        if (c9711fo == null) {
            return;
        }
        m50917vf((List<AbstractC10288t>) null, c7303vf);
        if (c7303vf != null) {
            m50915vf(c9711fo.m46698jq(), c9711fo.m46680cz(), c9711fo.m46713qa(), C10289vf.m50331vf(c9711fo.m46699ju(), c9711fo.m46729w()), c7303vf.f30745t, c7303vf.f30743dt);
        }
        C8908t.m41599vf(c7303vf, c9711fo);
        if (c9711fo.m46677ab() && C10097vf.m49120vf(this.f47406a, this.f47412t, c9711fo.m46698jq())) {
            return;
        }
        int iM39005vf = C8511mj.m39005vf(this.f47410i, c9711fo);
        this.f47406a.m49430vf(iM39005vf, c9711fo.m46698jq());
        if (mo50906a(c9711fo, 2) || this.f47406a.m49421i(iM39005vf) || this.f47406a.m49433w(iM39005vf) != 0 || c9711fo.m46711po()) {
            return;
        }
        int iM50903a = m50903a(iM39005vf);
        m50894t(c9711fo, iM39005vf);
        C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "onAdFailed levelSort " + iM39005vf + " 广告全部响应结束&不满足返回条件，直接请求下一层广告 nextIdx：" + iM50903a);
        m50893t(iM50903a);
    }

    /* JADX INFO: renamed from: t */
    private void m50894t(C9711fo c9711fo, int i) {
        int i2;
        if (c9711fo == null || this.f47409g == null) {
            return;
        }
        if (c9711fo.m46733xj()) {
            i2 = 1;
        } else if (c9711fo.m46715s() || c9711fo.m46686fj()) {
            i2 = 2;
        } else {
            i2 = c9711fo.m46714r() ? 3 : 4;
        }
        if (c9711fo.m46677ab()) {
            this.f47409g.removeMessages(i2, C9232jq.m43527vf(i));
        } else {
            this.f47409g.removeMessages(i2);
        }
    }

    @Override // com.byazt.p514ma.InterfaceC8889vf
    /* JADX INFO: renamed from: vf */
    public void mo41302vf() {
        C8651a.m40000a(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "onAdVideoCache.....");
        m50907dt();
    }

    /* JADX INFO: renamed from: t */
    public void m50909t() {
        this.f47416z = false;
        this.f47407dt.m49410y();
    }

    /* JADX INFO: renamed from: vf */
    public void m50912vf(C7303vf c7303vf) {
        this.f47407dt.m49398vf(c7303vf);
    }

    /* JADX INFO: renamed from: dt */
    public void m50907dt() {
        this.f47407dt.m49364g();
    }

    /* JADX INFO: renamed from: vf */
    public void m50917vf(List<AbstractC10288t> list, C7303vf c7303vf) {
        this.f47407dt.m49405vf(list, c7303vf);
    }

    /* JADX INFO: renamed from: a */
    public int m50903a(int i) {
        int iIndexOf;
        List<Integer> list = this.f47415y;
        if (list == null || (iIndexOf = list.indexOf(Integer.valueOf(i))) == -1) {
            return -1;
        }
        return iIndexOf + 1;
    }

    /* JADX INFO: renamed from: vf */
    public void m50911vf(Context context, final C10105a c10105a, final List<C9711fo> list, boolean z) {
        InterfaceC7750dt interfaceC7750dtM34056vf = C7751i.m34056vf();
        if (interfaceC7750dtM34056vf != null) {
            this.f47406a.m49428vf(0);
            this.f47407dt.m49352ab().f43693dt = true;
            final C7752t c7752t = new C7752t();
            c7752t.f33122vf = c10105a;
            c7752t.f33117a = list;
            c7752t.f33118dt = this.f47410i;
            c7752t.f33123w = z;
            c7752t.f33120mj = SystemClock.elapsedRealtime();
            c7752t.f33124y = this.f47407dt;
            c7752t.f33119i = c10105a != null ? c10105a.mo49217t() : 1;
            interfaceC7750dtM34056vf.mo34054vf(this.f47407dt.m49360e(), context, c7752t, new InterfaceC7750dt.vf() { // from class: com.byazt.we.a.7
                @Override // com.byazt.p362fc.InterfaceC7750dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo34055vf(C7749a c7749a) {
                    C10419a.this.m50899vf(c10105a, (List<C9711fo>) list, c7749a, c7752t.f33120mj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m50899vf(C10105a c10105a, List<C9711fo> list, C7749a c7749a, long j) {
        InterfaceC7543vf interfaceC7543vf;
        if (this.f47407dt != null && c7749a != null && !TextUtils.isEmpty(c7749a.f33104dt)) {
            this.f47407dt.m49352ab().f43696vf = c7749a.f33104dt;
        }
        C9709a c9709a = this.f47410i;
        if (c9709a != null && c7749a != null) {
            c9709a.m46660y().put("price_source", Integer.valueOf(c7749a.f33109ju));
        }
        if (c7749a != null) {
            C10923w.m53308vf(c10105a, c7749a, this.f47406a.m49420i() ? 1 : 0);
            C10127a c10127a = this.f47407dt;
            if (c10127a != null) {
                C7006w.m26946vf(c10127a.m49386t(), "ret_sb", this.f47407dt.m49409xj());
            }
        }
        if (c7749a != null && !C9244td.m43603vf(c7749a.f33103a)) {
            this.f47406a.m49428vf(1);
            if (this.f47407dt.m49359dt() || this.f47407dt.m49368i()) {
                return;
            }
            this.f47412t.clear();
            this.f47412t.addAll(c7749a.f33103a);
            Handler handler = this.f47409g;
            if (handler != null) {
                handler.removeMessages(1);
                this.f47409g.removeMessages(4);
                this.f47409g.removeMessages(5);
            }
            C9236mg.m43544vf(c7749a.f33103a);
            this.f47413vf = C8511mj.m39008vf(c7749a.f33103a, this.f47410i.m46601h());
            ArrayList arrayList = new ArrayList();
            this.f47415y = arrayList;
            arrayList.addAll(this.f47413vf.keySet());
            C8907a.m41587vf(this.f47415y);
            this.f47406a.m49431vf(this.f47415y);
            this.f47406a.m49432vf(c7749a.f33103a, C8511mj.m39007vf(this.f47410i.m46663yq()), C8511mj.m39003t(this.f47410i.m46663yq()));
            C10097vf.m49119vf(this.f47410i, this.f47407dt, c7749a.f33103a);
            C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "serverBidding响应回来..........开始从头开始请求waterFallConfig  代码位总数量：" + c7749a.f33103a.size());
            m50893t(0);
            m50905a();
        } else {
            this.f47406a.m49428vf(2);
            if (this.f47407dt.m49359dt() || this.f47407dt.m49368i()) {
                return;
            }
            C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47410i) + "serverBidding响应失败了.......... ");
            this.f47406a.m49414a(0);
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    C9711fo c9711fo = list.get(i);
                    this.f47406a.m49430vf(C8511mj.m39005vf(this.f47410i, c9711fo), c9711fo.m46698jq());
                }
            }
            if (!m50905a() && (interfaceC7543vf = this.f47408fo) != null) {
                interfaceC7543vf.mo32220vf();
            }
        }
        if (c7749a != null) {
            C7006w.m26946vf(c7749a.f33116z, "0-req", j);
        }
        if (this.f47410i != null && c7749a != null) {
            C9423a.m44984dt().m45034vf(c7749a.f33110l, c7749a.f33107h, this.f47410i.m46629po(), this.f47410i.m46659xj());
        }
        if (c7749a == null || !c7749a.f33112t) {
            return;
        }
        C8894a.m41370vf(C8155a.m36855a()).m41392vf().m41393vf(1);
    }

    /* JADX INFO: renamed from: i */
    public boolean m50908i() {
        if (this.f47407dt.m49368i()) {
            return (this.f47416z && C8141vf.m36749vf(this.f47410i)) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public void m50918vf(List<AbstractC10288t> list, C9709a c9709a) {
        C9424dt.m44999vf(list, c9709a);
        C9274vf.m43832vf(list, c9709a);
    }

    /* JADX INFO: renamed from: vf */
    public void m50915vf(String str, String str2, String str3, String str4, int i, String str5) {
        C7299a c7299a = this.f47407dt.m49389td().get(str);
        if (c7299a == null) {
            c7299a = new C7299a();
        }
        c7299a.m30544a(str).m30550t(str2).m30546dt(str3).m30552vf(i).m30549i(str5).m30553vf(str4);
        this.f47407dt.m49389td().put(str, c7299a);
    }

    /* JADX INFO: renamed from: a */
    private void m50891a(List<AbstractC10288t> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        String adNetworkSlotId = list.get(0).getAdNetworkSlotId();
        if (list.get(0).canAdReuse() && C10954vf.m53508vf().m53519i(this.f47414w, adNetworkSlotId, this.f47411mj.mo49192i()) == 1) {
            ArrayList arrayList = new ArrayList();
            for (AbstractC10288t abstractC10288t : list) {
                if (abstractC10288t != null) {
                    arrayList.add(new C11184mj(abstractC10288t, 0L, this.f47411mj));
                }
            }
            if (arrayList.size() > 0) {
                AbstractC10288t abstractC10288t2 = ((C11184mj) arrayList.get(0)).f51292vf;
                C8651a.m40000a(MediationConstant.TAG, "--==-- 广告复用:广告缓存成功 -------" + abstractC10288t2.getAdNetWorkName() + ", adType: " + C10289vf.m50331vf(abstractC10288t2.getAdType(), abstractC10288t2.getSubAdType()) + ", adnSlotId: " + abstractC10288t2.getAdNetworkSlotId() + ", ad个数: " + arrayList.size());
                C10954vf.m53508vf().m53529vf(adNetworkSlotId, (List<C11184mj>) arrayList, false);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m50895t(List<AbstractC10288t> list) {
        if (list == null) {
            return;
        }
        for (AbstractC10288t abstractC10288t : list) {
            if (abstractC10288t != null) {
                C11182dt.m54866vf().m54893vf(this.f47414w, new C11184mj(abstractC10288t, this.f47407dt.m49376n(), this.f47411mj));
            }
        }
    }
}
