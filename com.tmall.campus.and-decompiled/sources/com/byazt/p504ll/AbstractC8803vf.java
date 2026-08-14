package com.byazt.p504ll;

import android.content.Context;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.byazt.p298ce.C7335vf;
import com.byazt.p444iq.AbstractC8394vf;
import com.byazt.p444iq.C8392a;
import com.byazt.p444iq.CallableC8393t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p694uc.C10200vf;
import com.byazt.p735wa.C10399vf;
import com.byazt.p775xr.C10823vf;
import com.byazt.p779xw.C10853a;
import com.byazt.p779xw.C10854vf;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ll.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, GLMapStaticValue.AM_PARAMETERNAME_MAPMODESTATE, 16})
public abstract class AbstractC8803vf {

    /* JADX INFO: renamed from: a */
    public final Context f39060a;

    /* JADX INFO: renamed from: dt */
    public final C8392a f39061dt;

    /* JADX INFO: renamed from: t */
    public final C10200vf f39062t;

    /* JADX INFO: renamed from: vf */
    public final List<Future<C10399vf>> f39063vf = new ArrayList();

    /* JADX INFO: renamed from: vf */
    public abstract List<String> mo36485vf();

    /* JADX INFO: renamed from: vf */
    public boolean m40972vf(JSONObject jSONObject) {
        return false;
    }

    public AbstractC8803vf(Context context, C8392a c8392a, C10200vf c10200vf) {
        this.f39061dt = c8392a;
        this.f39062t = c10200vf;
        this.f39060a = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m40970vf(AbstractC8394vf abstractC8394vf, Long l) {
        this.f39063vf.add(C7335vf.m30976vf(new CallableC8393t(abstractC8394vf, l)));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:6:0x001a, B:9:0x0029, B:30:0x0075, B:26:0x0056, B:28:0x0065, B:14:0x0039, B:19:0x0045), top: B:34:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0008 A[SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m40971vf(Map<String, JSONObject> map, long j) {
        byte b;
        AbstractC8394vf c10854vf;
        AbstractC8394vf abstractC8394vf;
        for (Map.Entry<String, JSONObject> entry : map.entrySet()) {
            String key = entry.getKey();
            try {
                if (mo36485vf().contains(entry.getKey())) {
                    int iHashCode = key.hashCode();
                    if (iHashCode != 3073450) {
                        b = (iHashCode == 3073698 && key.equals("d_i0")) ? (byte) 1 : (byte) -1;
                        if (b != 0) {
                            c10854vf = new C10854vf(this.f39060a, entry.getValue());
                        } else if (b != 1) {
                            abstractC8394vf = null;
                            if (abstractC8394vf != null) {
                                m40970vf(abstractC8394vf, Long.valueOf(j));
                            }
                        } else {
                            c10854vf = new C10853a(this.f39060a, entry.getValue());
                        }
                        abstractC8394vf = c10854vf;
                        if (abstractC8394vf != null) {
                        }
                    } else {
                        if (key.equals("d_a0")) {
                            b = 0;
                        }
                        if (b != 0) {
                        }
                        abstractC8394vf = c10854vf;
                        if (abstractC8394vf != null) {
                        }
                    }
                }
            } catch (Exception e) {
                C10823vf.m52890dt("__kite", "error " + e.getMessage());
            }
        }
    }
}
