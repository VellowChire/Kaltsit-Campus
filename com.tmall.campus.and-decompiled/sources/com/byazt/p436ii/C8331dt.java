package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p297cd.C7333vf;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7349dt;
import com.byazt.p302ci.C7350fo;
import com.byazt.p302ci.C7356mj;
import com.byazt.p302ci.C7357t;
import com.byazt.p302ci.C7358vf;
import com.byazt.p302ci.C7359w;
import com.byazt.p302ci.C7360y;
import com.byazt.p401gx.C8084fo;
import com.byazt.p433if.C8317w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ii.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 71})
public class C8331dt {
    /* JADX INFO: renamed from: vf */
    public static C7348a m38230vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        return m38231vf(jsonReader, c8317w, true);
    }

    /* JADX INFO: renamed from: vf */
    public static C7348a m38231vf(JsonReader jsonReader, C8317w c8317w, boolean z) throws IOException {
        return new C7348a(m38233vf(jsonReader, z ? C8084fo.m36265vf() : 1.0f, c8317w, C8342l.f36807vf));
    }

    /* JADX INFO: renamed from: a */
    public static C7349dt m38225a(JsonReader jsonReader, C8317w c8317w) throws IOException {
        return new C7349dt(m38234vf(jsonReader, c8317w, C8340jq.f36806vf));
    }

    /* JADX INFO: renamed from: t */
    public static C7359w m38229t(JsonReader jsonReader, C8317w c8317w) throws IOException {
        return new C7359w(C8349ot.m38263vf(jsonReader, c8317w, C8084fo.m36265vf(), C8364yz.f36814vf, true));
    }

    /* JADX INFO: renamed from: dt */
    public static C7356mj m38226dt(JsonReader jsonReader, C8317w c8317w) throws IOException {
        return new C7356mj(m38234vf(jsonReader, c8317w, C8355s.f36810vf));
    }

    /* JADX INFO: renamed from: i */
    public static C7360y m38227i(JsonReader jsonReader, C8317w c8317w) throws IOException {
        return new C7360y(m38233vf(jsonReader, C8084fo.m36265vf(), c8317w, C8362xj.f36813vf));
    }

    /* JADX INFO: renamed from: w */
    public static C7350fo m38235w(JsonReader jsonReader, C8317w c8317w) throws IOException {
        return new C7350fo(m38233vf(jsonReader, C8084fo.m36265vf(), c8317w, C8336g.f36805vf));
    }

    /* JADX INFO: renamed from: mj */
    public static C7358vf m38228mj(JsonReader jsonReader, C8317w c8317w) throws IOException {
        return new C7358vf(m38234vf(jsonReader, c8317w, C8346mj.f36809vf));
    }

    /* JADX INFO: renamed from: vf */
    public static C7357t m38232vf(JsonReader jsonReader, C8317w c8317w, int i) throws IOException {
        return new C7357t(m38234vf(jsonReader, c8317w, new C8343lg(i)));
    }

    /* JADX INFO: renamed from: vf */
    private static <T> List<C7333vf<T>> m38234vf(JsonReader jsonReader, C8317w c8317w, InterfaceC8344m<T> interfaceC8344m) throws IOException {
        return C8349ot.m38263vf(jsonReader, c8317w, 1.0f, interfaceC8344m, false);
    }

    /* JADX INFO: renamed from: vf */
    private static <T> List<C7333vf<T>> m38233vf(JsonReader jsonReader, float f, C8317w c8317w, InterfaceC8344m<T> interfaceC8344m) throws IOException {
        return C8349ot.m38263vf(jsonReader, c8317w, f, interfaceC8344m, false);
    }
}
