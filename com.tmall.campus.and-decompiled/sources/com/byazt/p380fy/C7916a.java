package com.byazt.p380fy;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.byazt.p291bw.C7303vf;
import com.byazt.p420hs.C8157vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p540nf.InterfaceC9135t;
import com.byazt.p567om.C9318vf;
import com.byazt.p590po.C9508vf;
import com.byazt.p622rc.C9711fo;
import com.byazt.p622rc.C9716vf;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p740wg.C10440a;
import com.byazt.p791yk.C10923w;
import com.byazt.vog.C10350t;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.fy.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 19, 63})
public class C7916a {

    /* JADX INFO: renamed from: vf */
    public static final Map<String, Boolean> f33941vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static final synchronized void m35060vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f33941vf.put(str, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: a */
    public static final synchronized boolean m35054a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Boolean bool = f33941vf.get(str);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m35059vf(Context context, List<C9716vf> list) {
        if (list != null) {
            for (C9716vf c9716vf : list) {
                final C10440a c10440aM46778dt = c9716vf.m46778dt();
                try {
                    if (!m35054a(c9716vf.m46782w())) {
                        m35056vf(context, c10440aM46778dt, new InterfaceC9135t() { // from class: com.byazt.fy.a.1
                            @Override // com.byazt.p540nf.InterfaceC9135t
                            /* JADX INFO: renamed from: vf */
                            public void mo35061vf() {
                                C9318vf.m44028vf(c10440aM46778dt.m50970a(), (Pair<Boolean, String>) new Pair(Boolean.TRUE, ""));
                            }

                            @Override // com.byazt.p540nf.InterfaceC9135t
                            /* JADX INFO: renamed from: vf */
                            public void mo35062vf(@NonNull C7303vf c7303vf) {
                                if (c7303vf != null) {
                                    C9318vf.m44028vf(c10440aM46778dt.m50970a(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, "errorCode = " + c7303vf.f30746vf + " errorMessage = " + c7303vf.f30742a));
                                }
                            }
                        });
                        m35060vf(c9716vf.m46782w());
                    }
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                    C9318vf.m44028vf(c10440aM46778dt.m50970a(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, e.toString()));
                    C10923w.m53336vf(c10440aM46778dt.m50970a(), (AbstractC10288t) null, (C10105a) null, (C9711fo) null, new C7303vf(49013, e.toString()));
                }
            }
            return;
        }
        C10923w.m53336vf("", (AbstractC10288t) null, (C10105a) null, (C9711fo) null, new C7303vf(49013, "获取的自定义Adapter总配置为null"));
    }

    /* JADX INFO: renamed from: vf */
    private static C9508vf m35055vf(C10440a c10440a, InterfaceC9135t interfaceC9135t) {
        C9508vf c9508vfM49664vf = C9318vf.m44021dt().m49664vf(c10440a.m50970a());
        if (c9508vfM49664vf != null) {
            return c9508vfM49664vf;
        }
        C9508vf c9508vf = new C9508vf();
        C9318vf.m44021dt().m49667vf(c10440a.m50970a(), c9508vf);
        return c9508vf;
    }

    /* JADX INFO: renamed from: vf */
    private static void m35056vf(Context context, C10440a c10440a, InterfaceC9135t interfaceC9135t) throws Exception {
        if (c10440a == null || TextUtils.isEmpty(c10440a.m50972t())) {
            if (c10440a == null) {
                throw new Exception("自定义ADN初始化失败，获取的自定义Adapter单条配置为null");
            }
            throw new Exception("自定义ADN初始化失败，获取的自定义Adapter单条配置初始化类名为空");
        }
        C9508vf c9508vfM35055vf = m35055vf(c10440a, interfaceC9135t);
        if (c9508vfM35055vf != null) {
            if (!c9508vfM35055vf.isInit()) {
                m35057vf(context, c10440a, c9508vfM35055vf);
            }
            interfaceC9135t.mo35061vf();
            return;
        }
        throw new Exception("GMCustomAdapterConfiguration is null");
    }

    /* JADX INFO: renamed from: vf */
    private static void m35057vf(Context context, C10440a c10440a, C9508vf c9508vf) {
        if (context == null) {
            C10923w.m53336vf(c10440a.m50970a(), (AbstractC10288t) null, (C10105a) null, (C9711fo) null, new C7303vf(49013, "context为null"));
            return;
        }
        try {
            c9508vf.initializeInnerADN(context.getApplicationContext(), c10440a, C8157vf.m36867l().m36880e());
        } catch (Exception e) {
            C10923w.m53336vf(c10440a.m50970a(), (AbstractC10288t) null, (C10105a) null, (C9711fo) null, new C7303vf(49013, "调用自定义Adapter初始化方法出现异常 " + e.getClass().getName()));
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m35058vf(Context context, String str) {
        if (!m35054a(str)) {
            m35059vf(context, C10350t.m50560vf().m50564a());
        }
    }
}
