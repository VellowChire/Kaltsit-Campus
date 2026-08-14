package com.byazt.p362fc;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.aka.C7006w;
import com.byazt.p291bw.C7303vf;
import com.byazt.p362fc.InterfaceC7750dt;
import com.byazt.p434ig.C8321vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p511lx.InterfaceC8873vf;
import com.byazt.p551nt.C9244td;
import com.byazt.p576oz.C9426t;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p622rc.C9714mj;
import com.byazt.p622rc.C9718y;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p791yk.C10923w;
import com.byazt.vog.C10349dt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fc.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 963, 80})
public class C7754w implements InterfaceC7750dt {
    @Override // com.byazt.p362fc.InterfaceC7750dt
    /* JADX INFO: renamed from: vf */
    public void mo34054vf(Map<String, InterfaceC8873vf> map, Context context, final C7752t c7752t, @NonNull final InterfaceC7750dt.vf vfVar) {
        if (c7752t == null || c7752t.f33122vf == null || c7752t.f33118dt == null || C9244td.m43603vf(c7752t.f33117a)) {
            vfVar.mo34055vf(null);
            return;
        }
        C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(c7752t.f33122vf.mo49178c()) + "开启server bidding网络请求......：");
        C10923w.m53314vf(c7752t.f33122vf, (JSONObject) null);
        C10127a c10127a = c7752t.f33124y;
        if (c10127a != null) {
            C7006w.m26946vf(c10127a.m49386t(), "st_sb", c10127a.m49409xj());
        }
        final long j = c7752t.f33120mj;
        final int[] iArr = {4};
        C8321vf.m38172vf().m38191vf(map, context, c7752t, new C8321vf.vf() { // from class: com.byazt.fc.w.1
            @Override // com.byazt.p434ig.C8321vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo34067vf(C9714mj c9714mj) {
                C7754w c7754w = C7754w.this;
                long j2 = j;
                C7752t c7752t2 = c7752t;
                c7754w.m34062vf(j2, c7752t2.f33122vf, c7752t2.f33118dt, iArr[0], c9714mj, vfVar);
            }

            @Override // com.byazt.p434ig.C8321vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo34066vf(C7303vf c7303vf) {
                C7754w.this.m34061vf(j, iArr[0], c7303vf, c7752t.f33122vf, vfVar);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m34065vf(String str, final long j, final C10105a c10105a, final C9709a c9709a, @NonNull final InterfaceC7750dt.vf vfVar) {
        C8321vf.m38172vf().m38190vf(str, new C8321vf.vf() { // from class: com.byazt.fc.w.2
            @Override // com.byazt.p434ig.C8321vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo34067vf(C9714mj c9714mj) {
                C7754w.this.m34062vf(j, c10105a, c9709a, 4, c9714mj, vfVar);
            }

            @Override // com.byazt.p434ig.C8321vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo34066vf(C7303vf c7303vf) {
                C7754w.this.m34061vf(j, 4, c7303vf, c10105a, vfVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m34062vf(long j, C10105a c10105a, C9709a c9709a, int i, C9714mj c9714mj, InterfaceC7750dt.vf vfVar) {
        int i2;
        C7749a c7749a;
        int i3;
        C9711fo c9711foM46655w;
        if (c9714mj != null) {
            C7006w.m26946vf(c9714mj.m46753mj(), "0-thread", j);
        }
        C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(c10105a.mo49178c()) + "server bidding网络请求响返回.............");
        if (c9709a != null && c9714mj != null && !C9244td.m43603vf(c9714mj.m46748dt())) {
            List<C9718y> listM46748dt = c9714mj.m46748dt();
            c7749a = new C7749a();
            c7749a.f33110l = c9714mj.m46756vf();
            c7749a.f33109ju = c9714mj.m46745a();
            c7749a.f33107h = c9714mj.m46754t();
            c7749a.f33116z = c9714mj.m46753mj();
            c7749a.f33106g = listM46748dt.size();
            c7749a.f33113vf = c9714mj.m46750g();
            c7749a.f33105fo = c9709a.m46597g();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            sb.append("winners : {");
            for (C9718y c9718y : listM46748dt) {
                if (c9718y != null && (c9711foM46655w = c9709a.m46655w(c9718y.m46800mj())) != null) {
                    C9711fo c9711foM46695i = c9711foM46655w.m46695i();
                    sb.append(" [ AdnName:" + c9711foM46695i.m46702lg() + ",slotId:" + c9711foM46695i.m46698jq() + ",loadSort:" + c9711foM46695i.m46732ww() + ",showSort:" + c9711foM46695i.m46719td() + "] ");
                    c9711foM46695i.m46726vf(c9718y);
                    arrayList.add(c9711foM46695i);
                }
            }
            sb.append(C3781i.f5608d);
            if (C9244td.m43603vf(arrayList)) {
                i2 = C9244td.m43603vf(c9714mj.m46750g()) ? i : 2;
                C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(c10105a.mo49178c()) + "server bidding网络请求响应失败......：数据有返回，但没有返回winner数据......");
            } else {
                C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(c10105a.mo49178c()) + "server bidding网络请求响应成功......：" + sb.toString());
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                copyOnWriteArrayList.addAll(arrayList);
                List<C9711fo> listM34060vf = m34060vf(c9714mj.m46750g(), c9709a, c7749a);
                if (listM34060vf != null && listM34060vf.size() > 0) {
                    C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(c10105a.mo49178c()) + "server bidding网络请求响应成功......waterfall+server bidding物料......");
                    copyOnWriteArrayList.addAll(listM34060vf);
                    i3 = 1;
                } else {
                    C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(c10105a.mo49178c()) + "server bidding网络请求响应成功......server bidding物料......");
                    i3 = 3;
                }
                c7749a.f33103a = copyOnWriteArrayList;
                i2 = i3;
            }
        } else {
            i2 = (c9714mj == null || C9244td.m43603vf(c9714mj.m46750g())) ? i : 2;
            C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(c10105a.mo49178c()) + "server bidding网络请求响应失败......没有返回serverBiddingModel相关数据");
            c7749a = null;
        }
        if (c9714mj != null) {
            String strM46763w = c9714mj.m46763w();
            if (!TextUtils.isEmpty(strM46763w)) {
                if (c7749a == null) {
                    c7749a = new C7749a();
                }
                c7749a.f33104dt = strM46763w;
            }
            if (c9714mj.m46764y()) {
                C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(c10105a.mo49178c()) + "server bidding发现config过期了，需要重新拉取配置......：");
                if (c7749a == null) {
                    c7749a = new C7749a();
                }
                c7749a.f33112t = true;
            }
            if (!C9244td.m43603vf(c9714mj.m46751i())) {
                if (c7749a == null) {
                    c7749a = new C7749a();
                }
                c7749a.f33108i = c9714mj.m46751i();
            }
        }
        if (c7749a == null) {
            c7749a = new C7749a();
        }
        c7749a.f33114w = i2;
        c7749a.f33111mj = SystemClock.elapsedRealtime() - j;
        C7006w.m26946vf(c7749a.f33116z, "0-handle_wtf", j);
        if (vfVar != null) {
            vfVar.mo34055vf(c7749a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m34061vf(long j, int i, C7303vf c7303vf, C10105a c10105a, InterfaceC7750dt.vf vfVar) {
        int i2 = (c7303vf == null || c7303vf.f30746vf != -1) ? 5 : 4;
        C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40014vf(c10105a.mo49178c()) + "server bidding网络请求响应失败......onFail  result:" + i2);
        C7749a c7749a = new C7749a();
        c7749a.f33114w = i2;
        c7749a.f33111mj = SystemClock.elapsedRealtime() - j;
        c7749a.f33115y = c7303vf;
        if (vfVar != null) {
            vfVar.mo34055vf(c7749a);
        }
    }

    /* JADX INFO: renamed from: vf */
    private List<C9711fo> m34060vf(List<C9711fo> list, C9709a c9709a, C7749a c7749a) {
        List<C9711fo> listM46663yq;
        if (list == null || list.size() == 0 || c9709a == null) {
            return null;
        }
        boolean zBooleanValue = c9709a.m46660y().get("serverBidding_timeout") instanceof Boolean ? ((Boolean) c9709a.m46660y().get("serverBidding_timeout")).booleanValue() : false;
        if (c9709a.m46597g() == 4 && !zBooleanValue) {
            C9709a c9709aM50554vf = C10349dt.m50545vf().m50554vf(c9709a.m46629po(), c9709a.m46577ab(), 102);
            if (c9709aM50554vf == null) {
                return null;
            }
            listM46663yq = C9426t.m45017vf(c9709aM50554vf, c9709aM50554vf.m46629po(), c7749a == null ? 0.0d : c7749a.f33110l, c7749a != null ? c7749a.f33107h : 0.0d);
            c9709a.m46660y().putAll(c9709aM50554vf.m46660y());
        } else {
            listM46663yq = c9709a.m46663yq();
        }
        if (listM46663yq != null && listM46663yq.size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (C9711fo c9711fo : listM46663yq) {
                Iterator<C9711fo> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        C9711fo next = it.next();
                        if (c9711fo != null && next != null && c9711fo.m46720tn() == 0 && !TextUtils.isEmpty(c9711fo.m46698jq()) && c9711fo.m46698jq().equals(next.m46698jq())) {
                            arrayList.add(c9711fo);
                            break;
                        }
                    }
                }
            }
            return arrayList;
        }
        return null;
    }
}
