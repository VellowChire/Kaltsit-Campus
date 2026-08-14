package com.byazt.p548no;

import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.InterfaceC7893g;
import com.byazt.p430ib.C8263ww;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.no.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2234, 71})
public class C9193dt {

    /* JADX INFO: renamed from: vf */
    public static Map<String, Object> f40876vf;

    /* JADX INFO: renamed from: vf */
    public static void m43269vf(Map map) {
        f40876vf = map;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43270vf() {
        return C9420y.m44864qa().m44931sh();
    }

    /* JADX INFO: renamed from: com.byazt.no.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 2234, 111})
    public static class vf implements InterfaceC7893g {
        @Override // com.byazt.p378fv.InterfaceC7893g
        /* JADX INFO: renamed from: vf */
        public AbstractC7901qa mo29013vf(InterfaceC7893g.vf vfVar) throws IOException {
            AbstractC7894h abstractC7894hMo34909vf = vfVar.mo34909vf();
            String string = abstractC7894hMo34909vf.mo34911a().toString();
            if (string.contains("/api/ad/union/mediation/config") || string.contains("/api/ad/union/mediation/exchange")) {
                abstractC7894hMo34909vf = m43271a(vfVar);
            }
            return vfVar.mo34910vf(abstractC7894hMo34909vf);
        }

        /* JADX INFO: renamed from: a */
        private AbstractC7894h m43271a(InterfaceC7893g.vf vfVar) {
            try {
                Field field = vfVar.getClass().getDeclaredFields()[0];
                field.setAccessible(true);
                Object obj = field.get(vfVar);
                Field declaredField = obj.getClass().getDeclaredField("request");
                declaredField.setAccessible(true);
                C8263ww c8263ww = (C8263ww) declaredField.get(obj);
                declaredField.set(obj, c8263ww.m37663w().m37671vf(String.valueOf(vfVar.mo34909vf().mo34911a().m34966mj().m34981a("b4oil169.fn.bytedance.net").m34987vf("http").m34982a())).m37666a("case-id", (String) C9193dt.f40876vf.get("case_id")).m37675vf());
                return vfVar.mo34909vf();
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                return vfVar.mo34909vf();
            }
        }
    }
}
