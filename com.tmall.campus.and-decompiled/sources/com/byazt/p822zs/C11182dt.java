package com.byazt.p822zs;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.byazt.p291bw.C7303vf;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p576oz.C9425i;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10165ju;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p711uz.C10294vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.p791yk.C10923w;
import com.byazt.vog.C10349dt;
import com.byazt.xlh.InterfaceC10749i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zs.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD, 71})
public class C11182dt extends C10294vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C11182dt f51252vf;

    /* JADX INFO: renamed from: ju */
    public int f51258ju;

    /* JADX INFO: renamed from: l */
    public int f51259l;

    /* JADX INFO: renamed from: z */
    public List<String> f51264z;

    /* JADX INFO: renamed from: a */
    public final Map<String, Integer> f51253a = new HashMap();

    /* JADX INFO: renamed from: t */
    public final Map<String, Long> f51261t = new HashMap();

    /* JADX INFO: renamed from: dt */
    public final Map<String, C10105a> f51254dt = new HashMap();

    /* JADX INFO: renamed from: i */
    public final Map<String, ConcurrentHashMap<String, List<C11184mj>>> f51257i = new HashMap();

    /* JADX INFO: renamed from: w */
    public final Map<String, Map<String, C7303vf>> f51262w = new HashMap();

    /* JADX INFO: renamed from: mj */
    public final Map<String, Boolean> f51260mj = new HashMap();

    /* JADX INFO: renamed from: y */
    public final Map<String, InterfaceC11181a> f51263y = new HashMap();

    /* JADX INFO: renamed from: g */
    public boolean f51256g = false;

    /* JADX INFO: renamed from: fo */
    public int f51255fo = 20;

    /* JADX INFO: renamed from: com.byazt.zs.dt$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo54895vf(boolean z);
    }

    /* JADX INFO: renamed from: com.byazt.zs.dt$t */
    public interface t {
        /* JADX INFO: renamed from: vf */
        void mo50943vf(String str, boolean z, int i, List<AbstractC10288t> list);
    }

    private C11182dt() {
    }

    /* JADX INFO: renamed from: vf */
    public static C11182dt m54866vf() {
        if (f51252vf == null) {
            synchronized (C11182dt.class) {
                try {
                    if (f51252vf == null) {
                        f51252vf = new C11182dt();
                    }
                } finally {
                }
            }
        }
        return f51252vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m54890vf(String str, int i) {
        this.f51253a.put(str, Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public int m54876a(String str, int i) {
        Integer num;
        if (i == 2 || (num = this.f51253a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: t */
    public boolean m54884t(String str, int i) {
        int iM54876a = m54876a(str, i);
        return iM54876a == 2 || iM54876a == 3 || iM54876a == 4;
    }

    /* JADX INFO: renamed from: vf */
    public void m54891vf(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f51261t.put(str, Long.valueOf(j));
    }

    /* JADX INFO: renamed from: vf */
    public Long m54885vf(String str) {
        return this.f51261t.get(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m54892vf(String str, C10105a c10105a) {
        if (c10105a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f51254dt.put(str, c10105a);
    }

    /* JADX INFO: renamed from: a */
    public C10105a m54877a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f51254dt.get(str);
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC11181a m54883t(String str) {
        return this.f51263y.get(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m54893vf(String str, C11184mj c11184mj) {
        if (m54885vf(str) == null || m54885vf(str).longValue() == c11184mj.m54911vf()) {
            ConcurrentHashMap<String, List<C11184mj>> concurrentHashMap = this.f51257i.get(str);
            String adNetworkSlotId = c11184mj.f51292vf.getAdNetworkSlotId();
            if (TextUtils.isEmpty(adNetworkSlotId)) {
                return;
            }
            if (concurrentHashMap == null) {
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                copyOnWriteArrayList.add(c11184mj);
                ConcurrentHashMap<String, List<C11184mj>> concurrentHashMap2 = new ConcurrentHashMap<>();
                concurrentHashMap2.put(adNetworkSlotId, copyOnWriteArrayList);
                this.f51257i.put(str, concurrentHashMap2);
                return;
            }
            List<C11184mj> list = concurrentHashMap.get(adNetworkSlotId);
            if (list == null) {
                CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
                copyOnWriteArrayList2.add(c11184mj);
                concurrentHashMap.put(adNetworkSlotId, copyOnWriteArrayList2);
                return;
            }
            list.add(c11184mj);
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m54894vf(String str, C10105a c10105a, String str2) {
        boolean z;
        this.f51260mj.put(str, Boolean.FALSE);
        InterfaceC11181a interfaceC11181a = this.f51263y.get(str);
        if (interfaceC11181a == null) {
            return false;
        }
        List<C9711fo> listM54858a = interfaceC11181a.m54858a();
        if (C8651a.m40002a()) {
            for (C9711fo c9711fo : listM54858a) {
                C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(str) + "waterfall: " + c9711fo.m46702lg() + ", loadSort: " + c9711fo.m46732ww() + ", showSort: " + c9711fo.m46719td() + ", eCpm: " + c9711fo.m46684e());
            }
        }
        boolean[] zArr = {true};
        String strM54867vf = m54867vf(listM54858a, str, c10105a, interfaceC11181a, zArr);
        m54862a(str, c10105a);
        ConcurrentHashMap<String, List<C11184mj>> concurrentHashMap = this.f51257i.get(str);
        if (concurrentHashMap != null) {
            for (int i = 0; i < listM54858a.size(); i++) {
                List<C11184mj> list = concurrentHashMap.get(listM54858a.get(i).m46698jq());
                if (list != null && list.size() > 0) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (strM54867vf != null) {
            if (z) {
                C10923w.m53312vf(this.f51254dt.get(str), strM54867vf);
            } else {
                c10105a.mo49173a(3);
                if (zArr[0]) {
                    c10105a.mo49173a(1);
                }
                C10923w.m53312vf(c10105a, strM54867vf);
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: vf */
    private String m54867vf(List<C9711fo> list, String str, C10105a c10105a, InterfaceC11181a interfaceC11181a, boolean[] zArr) {
        List<C11184mj> list2;
        if (list.size() <= 0) {
            return null;
        }
        ConcurrentHashMap<String, List<C11184mj>> concurrentHashMap = this.f51257i.get(str);
        if (concurrentHashMap != null && (list2 = concurrentHashMap.get(list.get(0).m46698jq())) != null && list2.size() > 0 && list2.get(0) != null) {
            C11184mj c11184mj = list2.get(0);
            if (m50340vf(c11184mj, c11184mj.m54906dt(), c10105a, "聚合预请求") == -1) {
                C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(str) + "--==-- 命中最优广告： " + c11184mj.f51292vf.getAdNetWorkName() + ", loadSort: " + c11184mj.f51292vf.getLoadSort() + ", showSort: " + c11184mj.f51292vf.getShowSort());
                return null;
            }
        }
        List<C11186vf> listM54870vf = m54870vf(list, str, concurrentHashMap, c10105a, interfaceC11181a, zArr);
        if (listM54870vf.size() > 0) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < listM54870vf.size(); i++) {
                sb.append(listM54870vf.get(i).m54919vf());
                if (i == listM54870vf.size() - 1) {
                    sb.append("]");
                } else {
                    sb.append(SymbolExpUtil.SYMBOL_COMMA);
                }
            }
            try {
                String string = new JSONArray(sb.toString()).toString();
                C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(str) + "adCannotUseInfo: " + string);
                return string;
            } catch (JSONException e) {
                C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(str) + "adCannotUseInfo json err: " + e.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m54862a(String str, C10105a c10105a) {
        ConcurrentHashMap<String, List<C11184mj>> concurrentHashMap = this.f51257i.get(str);
        if (concurrentHashMap != null) {
            for (String str2 : concurrentHashMap.keySet()) {
                List<C11184mj> list = concurrentHashMap.get(str2);
                if (list != null && list.size() > 0 && list.get(0) != null) {
                    C11184mj c11184mj = list.get(0);
                    if (m50340vf(c11184mj, c11184mj.m54906dt(), c10105a, "聚合预缓存") != -1) {
                        concurrentHashMap.remove(str2);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private List<C11186vf> m54870vf(List<C9711fo> list, String str, Map<String, List<C11184mj>> map, C10105a c10105a, InterfaceC11181a interfaceC11181a, boolean[] zArr) {
        AbstractC10288t abstractC10288t;
        List<C11184mj> list2;
        ArrayList arrayList = new ArrayList();
        int iMo31550vf = interfaceC11181a.mo31550vf();
        for (int i = 0; i < list.size() && i < iMo31550vf; i++) {
            String strM46698jq = list.get(i).m46698jq();
            C11186vf c11186vf = new C11186vf();
            c11186vf.m54915a(strM46698jq);
            c11186vf.m54917i(list.get(i).m46719td());
            c11186vf.m54916dt(list.get(i).m46732ww());
            C11184mj c11184mj = (map == null || (list2 = map.get(strM46698jq)) == null || list2.size() <= 0) ? null : list2.get(0);
            if (c11184mj == null || (abstractC10288t = c11184mj.f51292vf) == null) {
                Map<String, C7303vf> map2 = this.f51262w.get(str);
                C7303vf c7303vf = map2 != null ? map2.get(strM46698jq) : null;
                if (c7303vf != null) {
                    c11186vf.m54914a(3);
                    c11186vf.m54918t(c7303vf.f30745t);
                    c11186vf.m54921vf(c7303vf.f30743dt);
                } else {
                    c11186vf.m54914a(4);
                }
                arrayList.add(c11186vf);
            } else {
                c11186vf.m54920vf(abstractC10288t.isHasShown() ? 1 : 0);
                zArr[0] = false;
                int iM50340vf = m50340vf(c11184mj, this.f51254dt.get(str), c10105a, "预缓存");
                if (iM50340vf != -1) {
                    c11186vf.m54914a(iM50340vf);
                    arrayList.add(c11186vf);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: dt */
    public List<C11184mj> m54881dt(String str) {
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap<String, List<C11184mj>> concurrentHashMap = this.f51257i.get(str);
        if (concurrentHashMap != null) {
            Iterator<String> it = concurrentHashMap.keySet().iterator();
            while (it.hasNext()) {
                List<C11184mj> list = concurrentHashMap.get(it.next());
                if (list != null && list.size() > 0) {
                    arrayList.addAll(list);
                }
            }
        }
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
        Map<String, C7303vf> map = this.f51262w.get(str);
        if (map != null) {
            map.clear();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public void m54888vf(final Context context, final String str, final int i) {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.zs.dt.1
            @Override // java.lang.Runnable
            public void run() {
                C11182dt.this.m54871vf(context, str, 2, i, (t) null);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m54879a(final Context context, final String str, final int i) {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.zs.dt.2
            @Override // java.lang.Runnable
            public void run() {
                C11182dt.this.m54871vf(context, str, 4, i, (t) null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m54871vf(Context context, String str, int i, int i2, t tVar) {
        int iM54876a = m54876a(str, i2);
        if (!m54884t(str, i2)) {
            C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(str) + "--==-- 配置未开启预加载缓存，req_type: " + iM54876a);
            if (tVar != null) {
                tVar.mo50943vf(str, false, 0, null);
                return;
            }
            return;
        }
        Boolean bool = this.f51260mj.get(str);
        if (bool != null && bool.booleanValue()) {
            C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(str) + "--==-- 已发起过预缓存，还未使用掉，此次不发起");
            if (tVar != null) {
                tVar.mo50943vf(str, true, 0, null);
                return;
            }
            return;
        }
        C10105a c10105a = this.f51254dt.get(str);
        if (c10105a == null) {
            C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(str) + "--==-- 预缓存取消，adslot为null，rit：" + str);
            return;
        }
        C10105a c10105a2 = new C10105a(c10105a);
        C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(str) + "--==-- 预缓存开始请求, req_type: " + iM54876a);
        InterfaceC11181a interfaceC11181aM54903vf = C11183i.m54903vf(context, str, c10105a2.mo49221tn());
        this.f51263y.put(str, interfaceC11181aM54903vf);
        this.f51260mj.put(str, Boolean.TRUE);
        c10105a2.mo49183dt(str);
        c10105a2.mo49173a(i);
        c10105a2.mo49193i(3);
        interfaceC11181aM54903vf.mo31551vf(context, c10105a2, tVar);
        m54875w(str);
    }

    /* JADX INFO: renamed from: w */
    private static void m54875w(String str) {
        JSONObject jSONObject;
        InterfaceC10749i interfaceC10749iM52705a = C10726dt.m52705a(C8157vf.m36867l().m36892ju(), "gm_tt_ad_mediation_sdk_sp");
        String string = interfaceC10749iM52705a.getString("preload_rit_ts", "");
        try {
            if (TextUtils.isEmpty(string)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(string);
            }
            jSONObject.put(str, System.currentTimeMillis());
            interfaceC10749iM52705a.put("preload_rit_ts", jSONObject.toString());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: i */
    public static long m54863i(String str) {
        String string = C10726dt.m52705a(C8157vf.m36867l().m36892ju(), "gm_tt_ad_mediation_sdk_sp").getString("preload_rit_ts", "");
        try {
            if (!TextUtils.isEmpty(string)) {
                return new JSONObject(string).optLong(str, -1L);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    public List<String> m54878a() {
        return this.f51264z;
    }

    /* JADX INFO: renamed from: t */
    public int m54882t() {
        return this.f51259l;
    }

    /* JADX INFO: renamed from: dt */
    public int m54880dt() {
        return this.f51258ju;
    }

    /* JADX INFO: renamed from: vf */
    public void m54886vf(int i) {
        this.f51255fo = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m54887vf(final Activity activity, final List<C10165ju> list, final int i, final int i2) {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.zs.dt.3
            @Override // java.lang.Runnable
            public void run() {
                if (C11182dt.this.f51256g) {
                    C8651a.m40009vf(MediationConstant.TAG, "注意：预加载preload只能调用一次");
                    return;
                }
                if (activity == null) {
                    C8651a.m40009vf(MediationConstant.TAG, "预加载preload传入的activity不能是null");
                    return;
                }
                List list2 = list;
                if (list2 != null && list2.size() > 0) {
                    C11182dt.this.f51256g = true;
                    C11182dt.this.f51259l = i;
                    C11182dt.this.f51258ju = i2;
                    C11182dt.this.f51264z = new ArrayList();
                    for (C10165ju c10165ju : list) {
                        if (c10165ju != null && c10165ju.m49558a() != null) {
                            C11182dt.this.f51264z.addAll(c10165ju.m49558a());
                        }
                    }
                    int i3 = i;
                    int i4 = (i3 <= 0 || i3 > 20) ? 2 : i3;
                    int i5 = i2;
                    int i6 = (i5 <= 0 || i5 > 10) ? 2 : i5;
                    List listM54869vf = C11182dt.this.m54869vf((List<C10165ju>) list);
                    if (listM54869vf.isEmpty()) {
                        return;
                    }
                    C11182dt.this.new vf(activity, listM54869vf, i4, i6, new a() { // from class: com.byazt.zs.dt.3.1
                        @Override // com.byazt.p822zs.C11182dt.a
                        /* JADX INFO: renamed from: vf */
                        public void mo54895vf(boolean z) {
                            if (z) {
                                return;
                            }
                            C9425i.m45003dt().m45011vf(C11182dt.this.f51257i);
                        }
                    }).m54900vf();
                    return;
                }
                C8651a.m40009vf(MediationConstant.TAG, "预加载preload传入的requestInfos不能是null或者size为0");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public List<C10165ju> m54869vf(List<C10165ju> list) {
        ArrayList arrayList = new ArrayList();
        int i = this.f51255fo;
        HashSet hashSet = new HashSet();
        for (C10165ju c10165ju : list) {
            if (arrayList.size() >= i) {
                break;
            }
            if (c10165ju != null && c10165ju.m49558a() != null) {
                for (String str : c10165ju.m49558a()) {
                    if (arrayList.size() < i) {
                        if (!TextUtils.isEmpty(str) && !hashSet.contains(str)) {
                            hashSet.add(str);
                            ArrayList arrayList2 = new ArrayList(1);
                            arrayList2.add(str);
                            arrayList.add(new C10165ju(c10165ju.m49559vf(), arrayList2));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.byazt.zs.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD, 111})
    public class vf {

        /* JADX INFO: renamed from: a */
        public final Activity f51279a;

        /* JADX INFO: renamed from: dt */
        public final int f51280dt;

        /* JADX INFO: renamed from: i */
        public final List<C10165ju> f51281i;

        /* JADX INFO: renamed from: mj */
        public int f51282mj;

        /* JADX INFO: renamed from: t */
        public final int f51283t;

        /* JADX INFO: renamed from: w */
        public final a f51285w;

        /* JADX INFO: renamed from: y */
        public int f51286y;

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ int m54896a(vf vfVar) {
            int i = vfVar.f51282mj;
            vfVar.f51282mj = i - 1;
            return i;
        }

        /* JADX INFO: renamed from: t */
        public static /* synthetic */ int m54899t(vf vfVar) {
            int i = vfVar.f51286y;
            vfVar.f51286y = i - 1;
            return i;
        }

        public vf(Activity activity, List<C10165ju> list, int i, int i2, a aVar) {
            this.f51279a = activity;
            this.f51281i = list;
            this.f51283t = i;
            this.f51280dt = i2;
            this.f51285w = aVar;
            this.f51282mj = list.size();
            this.f51286y = list.size();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public void m54900vf() {
            C10165ju c10165juRemove;
            for (int i = 0; i < this.f51283t; i++) {
                if (this.f51281i.size() > 0 && (c10165juRemove = this.f51281i.remove(0)) != null) {
                    C10105a c10105aM49559vf = c10165juRemove.m49559vf();
                    String str = c10165juRemove.m49558a().get(0);
                    if (c10105aM49559vf == null) {
                        C8651a.m40009vf(MediationConstant.TAG, "预加载preload传入的GMAdSlotBase为空，广告位：".concat(String.valueOf(str)));
                    } else if (c10105aM49559vf.mo49221tn() == 1) {
                        C8651a.m40009vf(MediationConstant.TAG, "预加载preload传入的GMAdSlotBase为banner类型，不支持该类型预加载，广告位: ".concat(String.valueOf(str)));
                    } else if (c10105aM49559vf.mo49221tn() == 2) {
                        C8651a.m40009vf(MediationConstant.TAG, "预加载preload传入的GMAdSlotBase为插屏类型，不支持该类型预加载，广告位: ".concat(String.valueOf(str)));
                    } else if (c10105aM49559vf.mo49221tn() == 9) {
                        C8651a.m40009vf(MediationConstant.TAG, "预加载preload传入的GMAdSlotBase为Draw类型，不支持该类型预加载，广告位: ".concat(String.valueOf(str)));
                    } else {
                        C11182dt.this.m54892vf(str, c10105aM49559vf);
                        c10105aM49559vf.mo49183dt(str);
                        C9709a c9709aM50554vf = C10349dt.m50545vf().m50554vf(str, 0, 101);
                        if (c9709aM50554vf != null) {
                            c10105aM49559vf.mo49203mj(c9709aM50554vf.m46577ab());
                        } else if (c10105aM49559vf.mo49221tn() == 8) {
                            c10105aM49559vf.mo49203mj(10);
                        }
                        C11182dt.this.m54871vf(this.f51279a, str, 5, 0, new t() { // from class: com.byazt.zs.dt.vf.1
                            @Override // com.byazt.p822zs.C11182dt.t
                            /* JADX INFO: renamed from: vf */
                            public void mo50943vf(String str2, boolean z, int i2, List<AbstractC10288t> list) {
                                vf.m54896a(vf.this);
                                if (!z) {
                                    vf.m54899t(vf.this);
                                }
                                C8651a.m40009vf(MediationConstant.TAG, "--==-- pendingLoadNum: " + vf.this.f51282mj);
                                if (vf.this.f51282mj > 0 || vf.this.f51285w == null) {
                                    return;
                                }
                                vf.this.f51285w.mo54895vf(vf.this.f51286y <= 0);
                            }
                        });
                    }
                }
            }
            if (this.f51281i.size() > 0) {
                C8653i.m40031vf(new Runnable() { // from class: com.byazt.zs.dt.vf.2
                    @Override // java.lang.Runnable
                    public void run() {
                        vf.this.m54900vf();
                    }
                }, ((long) this.f51280dt) * 1000);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m54889vf(Context context, String str, int i, C10105a c10105a, AbstractC10288t abstractC10288t, t tVar) {
        InterfaceC11185t interfaceC11185tM54922vf = C11187w.m54922vf(i, context, str, c10105a == null ? 0 : c10105a.mo49221tn());
        if (interfaceC11185tM54922vf != null) {
            C8651a.m40009vf(MediationConstant.TAG, "--==-- 预缓存补充请求发起 reqType: " + i);
            interfaceC11185tM54922vf.mo31474vf(c10105a, abstractC10288t, tVar);
        }
    }
}
