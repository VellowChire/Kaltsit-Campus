package com.byazt.p575oy;

import android.util.SparseArray;
import com.byazt.p271az.C7058a;
import com.byazt.p271az.C7071dt;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7101oi;
import com.byazt.p271az.C7118vf;
import com.byazt.p271az.C7120wh;
import com.byazt.p364fe.C7762a;
import com.byazt.p397gs.C8057vf;
import com.byazt.p568on.C9321a;
import com.byazt.p575oy.C9394e;
import com.byazt.p649se.C9907w;
import com.byazt.p809zf.C11065a;
import com.byazt.zmq.InterfaceC11101a;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oy.p */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9408p<T> {

    /* JADX INFO: renamed from: com.byazt.oy.p$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo38803vf(int i, String str, C7058a c7058a);

        /* JADX INFO: renamed from: vf */
        void mo38804vf(C7118vf c7118vf, C7058a c7058a);
    }

    /* JADX INFO: renamed from: com.byazt.oy.p$dt */
    public interface dt {
        /* JADX INFO: renamed from: vf */
        void mo30513vf(int i, String str);

        /* JADX INFO: renamed from: vf */
        void mo30514vf(C9394e.t tVar);
    }

    /* JADX INFO: renamed from: com.byazt.oy.p$i */
    public interface i {
        /* JADX INFO: renamed from: vf */
        void mo44701vf(int i, String str);

        /* JADX INFO: renamed from: vf */
        void mo44702vf(C9394e.dt dtVar);
    }

    /* JADX INFO: renamed from: com.byazt.oy.p$t */
    public interface t<T> {
        /* JADX INFO: renamed from: vf */
        void mo44703vf(int i, String str);

        /* JADX INFO: renamed from: vf */
        void mo44704vf(T t);
    }

    /* JADX INFO: renamed from: com.byazt.oy.p$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo40324vf(boolean z, long j, long j2);
    }

    /* JADX INFO: renamed from: a */
    void mo44446a(C7762a c7762a, C7101oi c7101oi, int i2, a aVar);

    /* JADX INFO: renamed from: t */
    void mo44449t(C7762a c7762a, C7101oi c7101oi, int i2, a aVar);

    /* JADX INFO: renamed from: vf */
    C7071dt mo44450vf(C7088k c7088k, String str);

    /* JADX INFO: renamed from: vf */
    C8057vf mo44451vf(int i2);

    /* JADX INFO: renamed from: vf */
    String mo44453vf(C7762a c7762a);

    /* JADX INFO: renamed from: vf */
    String mo44454vf(C7762a c7762a, boolean z, int i2);

    /* JADX INFO: renamed from: vf */
    void mo44457vf(C7120wh c7120wh, String str, String str2, t tVar, int i2, long j);

    /* JADX INFO: renamed from: vf */
    void mo44458vf(C7762a c7762a, C7101oi c7101oi, int i2, a aVar);

    /* JADX INFO: renamed from: vf */
    void mo44459vf(C9321a c9321a, List<C9907w> list);

    /* JADX INFO: renamed from: vf */
    void mo44460vf(String str);

    /* JADX INFO: renamed from: vf */
    void mo44461vf(String str, String str2, vf vfVar);

    /* JADX INFO: renamed from: vf */
    void mo44462vf(Map<String, Object> map, Function<SparseArray<Object>, Object> function);

    /* JADX INFO: renamed from: vf */
    void mo44463vf(Function<SparseArray<Object>, Object> function);

    /* JADX INFO: renamed from: vf */
    void mo44464vf(JSONObject jSONObject, dt dtVar);

    /* JADX INFO: renamed from: vf */
    void mo44465vf(JSONObject jSONObject, i iVar);

    /* JADX INFO: renamed from: vf */
    void mo44466vf(JSONObject jSONObject, t<C11065a> tVar);

    /* JADX INFO: renamed from: vf */
    void mo44467vf(JSONObject jSONObject, InterfaceC11101a interfaceC11101a);
}
