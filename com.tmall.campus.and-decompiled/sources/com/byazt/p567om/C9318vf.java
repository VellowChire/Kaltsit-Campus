package com.byazt.p567om;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.byazt.aka.C7006w;
import com.byazt.p380fy.C7916a;
import com.byazt.p380fy.C7919vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p590po.C9508vf;
import com.byazt.p622rc.C9716vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p689tx.C10176vf;
import com.byazt.p689tx.InterfaceC10175a;
import com.byazt.p783ya.C10875vf;
import com.byazt.vog.C10350t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.om.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD, 16})
public class C9318vf {

    /* JADX INFO: renamed from: dt */
    public static final C10176vf f41279dt = new C10176vf();

    /* JADX INFO: renamed from: i */
    public static Map<String, Pair<Boolean, String>> f41280i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: y */
    public static final Map<String, Boolean> f41281y = new ConcurrentHashMap();

    /* JADX INFO: renamed from: mj */
    public boolean f41283mj;

    /* JADX INFO: renamed from: t */
    public InterfaceC10175a f41284t;

    /* JADX INFO: renamed from: w */
    public boolean f41286w;

    /* JADX INFO: renamed from: vf */
    public final AtomicBoolean f41285vf = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f41282a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public static void m44028vf(String str, Pair<Boolean, String> pair) {
        f41280i.put(str, pair);
    }

    /* JADX INFO: renamed from: vf */
    public static int m44025vf() {
        return f41280i.size();
    }

    /* JADX INFO: renamed from: a */
    public static C9318vf m44018a() {
        return new C9318vf();
    }

    /* JADX INFO: renamed from: t */
    public static synchronized void m44023t() {
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.om.vf.1
            @Override // java.lang.Runnable
            public void run() {
                C8651a.m40000a("TTMediationSDK_SDK_Init", "------------------ GroMore 支持ADN初始化信息 start ---------------------");
                for (Map.Entry entry : C9318vf.f41280i.entrySet()) {
                    if (entry.getValue() != null) {
                        if (!((Boolean) ((Pair) entry.getValue()).first).booleanValue()) {
                            C8651a.m40003dt("TTMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + " 初始化失败 " + ((String) ((Pair) entry.getValue()).second));
                        } else if (C8155a.m36855a().m41512t((String) entry.getKey())) {
                            C8651a.m40003dt("TTMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + " 自定义ADN调用初始化方法成功，请开发者确保接入的自定义ADN初始化结果");
                        } else {
                            C8651a.m40000a("TTMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + " 初始化成功");
                        }
                    }
                }
                C8651a.m40000a("TTMediationSDK_SDK_Init", "------------------ GroMore 支持ADN初始化信息 end ---------------------");
            }
        });
    }

    /* JADX INFO: renamed from: dt */
    public static C10176vf m44021dt() {
        return f41279dt;
    }

    /* JADX INFO: renamed from: vf */
    public static String m44027vf(Map<String, Object> map, String str) {
        return f41279dt.m49665vf(C8155a.getContext(), map, str);
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, Object> m44019a(Map<String, Object> map, String str) {
        return f41279dt.m49663a(C8155a.getContext(), map, str);
    }

    /* JADX INFO: renamed from: vf */
    public static C9508vf m44026vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f41279dt.m49664vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m44035vf(Map<String, C9716vf> map) {
        C9716vf c9716vfRemove;
        if (map == null || (c9716vfRemove = map.remove("gdt")) == null) {
            return;
        }
        new C10875vf(c9716vfRemove).m53052dt();
    }

    /* JADX INFO: renamed from: a */
    public void m44030a(Map<String, C9716vf> map) {
        if (map == null) {
            return;
        }
        C9716vf c9716vfRemove = map.remove(MediationConstant.ADN_MINTEGRAL);
        final ArrayList arrayList = new ArrayList();
        if (c9716vfRemove != null) {
            arrayList.add(c9716vfRemove);
        }
        Runnable runnable = new Runnable() { // from class: com.byazt.om.vf.2
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    new C10875vf((C9716vf) it.next()).m53052dt();
                }
                C9318vf.this.f41285vf.set(true);
                C9318vf.this.m44036w();
            }
        };
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            C8653i.m40024t(runnable);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44032vf(final Context context, Map<String, C9716vf> map) {
        if (map == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        Iterator<Map.Entry<String, C9716vf>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            C9716vf value = it.next().getValue();
            if (value != null) {
                if (value.m46779i()) {
                    arrayList.add(value);
                } else {
                    arrayList2.add(value);
                }
            }
        }
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.om.vf.3
            @Override // java.lang.Runnable
            public void run() {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    new C10875vf((C9716vf) it2.next()).m53052dt();
                }
                C7916a.m35059vf(context, (List<C9716vf>) arrayList);
                C9318vf.this.f41282a.set(true);
                C9318vf.this.m44036w();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m44034vf(Context context, boolean z, boolean z2, JSONObject jSONObject, InterfaceC10175a interfaceC10175a) {
        this.f41284t = interfaceC10175a;
        this.f41285vf.set(false);
        this.f41282a.set(false);
        this.f41286w = z;
        this.f41283mj = z2;
        m44033vf(context, jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m44033vf(Context context, JSONObject jSONObject) {
        Map<String, C9716vf> mapM50568t = C10350t.m50560vf().m50568t();
        if (C8155a.m36855a().m41511t()) {
            m44031i();
            m44035vf(mapM50568t);
            C7006w.m26945vf(jSONObject, "s-gdt");
        } else {
            m44035vf(mapM50568t);
            C7006w.m26945vf(jSONObject, "s-gdt");
            m44031i();
        }
        m44030a(mapM50568t);
        m44032vf(context, mapM50568t);
    }

    /* JADX INFO: renamed from: i */
    public void m44031i() {
        if (C8155a.m36855a().m41511t()) {
            InterfaceC10175a interfaceC10175a = this.f41284t;
            if (interfaceC10175a != null) {
                interfaceC10175a.mo35115vf();
                return;
            }
            return;
        }
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.om.vf.4
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC10175a interfaceC10175a2 = C9318vf.this.f41284t;
                if (interfaceC10175a2 != null) {
                    interfaceC10175a2.mo35115vf();
                }
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public void m44036w() {
        if (!this.f41286w && this.f41283mj && this.f41285vf.get() && this.f41282a.get()) {
            C7919vf.m35121vf();
            m44023t();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m44029vf(String str, boolean z) {
        C9716vf c9716vfM41519vf;
        if (TextUtils.isEmpty(str) || TextUtils.equals(MediationConstant.ADN_PANGLE, str) || m44024t(str, z) || (c9716vfM41519vf = C8155a.m36855a().m41519vf(str)) == null) {
            return;
        }
        final C10875vf c10875vf = new C10875vf(c9716vfM41519vf);
        if ((TextUtils.equals(MediationConstant.ADN_MINTEGRAL, str) || TextUtils.equals(MediationConstant.ADN_KLEVIN, str)) && !C8653i.m40022i()) {
            C8653i.m40017a(new Runnable() { // from class: com.byazt.om.vf.5
                @Override // java.lang.Runnable
                public void run() {
                    c10875vf.m53052dt();
                }
            });
        } else {
            c10875vf.m53052dt();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final synchronized void m44020a(String str, boolean z) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (z) {
                    str = str + "_pl";
                }
                f41281y.put(str, Boolean.TRUE);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    public static final synchronized boolean m44024t(String str, boolean z) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (z) {
                    str = str + "_pl";
                }
                Boolean bool = f41281y.get(str);
                if (bool != null) {
                    return bool.booleanValue();
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }
}
