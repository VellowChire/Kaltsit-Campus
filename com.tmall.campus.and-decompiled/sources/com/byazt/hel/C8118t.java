package com.byazt.hel;

import android.util.SparseArray;
import com.byazt.p466jq.C8554t;
import com.byazt.p466jq.InterfaceC8553a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.wft.C10436a;
import com.bytedance.sdk.openadsdk.TTC;
import com.bytedance.sdk.openadsdk.TTILog;
import com.bytedance.sdk.openadsdk.TTM;
import java.lang.reflect.Method;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.hel.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 161, 15})
public class C8118t {

    /* JADX INFO: renamed from: com.byazt.hel.t$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo36506a(String str, String str2);

        /* JADX INFO: renamed from: a */
        void mo36507a(String str, String str2, Throwable th);

        /* JADX INFO: renamed from: dt */
        void mo36508dt(String str, String str2);

        /* JADX INFO: renamed from: i */
        void mo36509i(String str, String str2);

        /* JADX INFO: renamed from: t */
        void mo36510t(String str, String str2);

        /* JADX INFO: renamed from: vf */
        void mo36511vf();

        /* JADX INFO: renamed from: vf */
        void mo36512vf(String str, String str2);

        /* JADX INFO: renamed from: vf */
        void mo36513vf(String str, String str2, Throwable th);

        /* JADX INFO: renamed from: vf */
        void mo36514vf(String str, Throwable th);
    }

    /* JADX INFO: renamed from: vf */
    public static void m36502vf(Object obj) {
        try {
            if (!m36498a(obj)) {
                if (obj != null) {
                    m36503vf(null, obj, m36499dt(obj), false);
                    return;
                }
                return;
            }
            Function function = (Function) obj;
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, -8999924);
            sparseArray.put(-99999985, Object.class);
            Object objApply = function.apply(sparseArray);
            if (objApply != null) {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(-99999987, -8999923);
                sparseArray2.put(-99999985, String.class);
                m36503vf(function, objApply, (String) function.apply(sparseArray2), true);
            }
        } catch (Throwable th) {
            C8826qa.m41121a("HookObject", "register object  " + obj + " failed for: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: dt */
    private static String m36499dt(Object obj) {
        TTC ttc;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Class) {
            ttc = (TTC) ((Class) obj).getAnnotation(TTC.class);
        } else {
            ttc = (TTC) obj.getClass().getAnnotation(TTC.class);
        }
        if (ttc == null) {
            return "";
        }
        return ttc.value();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m36498a(Object obj) {
        Boolean bool;
        if (obj == null || !(obj instanceof Function)) {
            return false;
        }
        try {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, -99999986);
            sparseArray.put(-99999985, SparseArray.class);
            SparseArray sparseArray2 = (SparseArray) ((Function) obj).apply(sparseArray);
            if (sparseArray2 != null && (bool = (Boolean) sparseArray2.get(-99999978)) != null) {
                if (bool.booleanValue()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static void m36503vf(Function<SparseArray<Object>, Object> function, Object obj, String str, boolean z) {
        if (obj == null) {
            return;
        }
        str.hashCode();
        if (str.equals("log")) {
            m36504vf(function, obj, z);
        } else if (str.equals("net")) {
            m36497a(function, obj, z);
        }
        C8826qa.m41121a("HookObject", "register object  " + obj + " successed~ ");
    }

    /* JADX INFO: renamed from: vf */
    private static void m36504vf(Function<SparseArray<Object>, Object> function, Object obj, boolean z) {
        try {
            if (z) {
                C10436a.m50945vf((vf) new a(function), true);
            } else if (obj instanceof TTILog) {
                C10436a.m50945vf((vf) new a(obj), true);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m36497a(Function<SparseArray<Object>, Object> function, Object obj, boolean z) {
        if (C8826qa.m41130t()) {
            C8554t c8554t = new C8554t();
            C8554t.f37708vf = c8554t;
            try {
                for (Method method : obj.getClass().getDeclaredMethods()) {
                    if (z) {
                        SparseArray<Object> sparseArray = new SparseArray<>();
                        sparseArray.put(-99999987, -8999909);
                        sparseArray.put(-99999985, Integer.class);
                        sparseArray.put(-8999925, method);
                        Integer num = (Integer) function.apply(sparseArray);
                        if (num != null) {
                            method.setAccessible(true);
                            c8554t.mo39436vf(num.intValue(), method);
                        }
                    } else {
                        TTM ttm = (TTM) method.getAnnotation(TTM.class);
                        if (ttm != null) {
                            method.setAccessible(true);
                            c8554t.mo39436vf(ttm.value(), method);
                        }
                    }
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
            c8554t.mo39437vf(obj);
        }
    }

    /* JADX INFO: renamed from: com.byazt.hel.t$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 161, 228})
    public static class a implements vf {

        /* JADX INFO: renamed from: a */
        public Function f35094a;

        /* JADX INFO: renamed from: vf */
        public Object f35095vf;

        public a(Object obj) {
            this.f35095vf = obj;
        }

        public a(Function<SparseArray<Object>, Object> function) {
            this.f35094a = function;
        }

        @Override // com.byazt.hel.C8118t.vf
        /* JADX INFO: renamed from: vf */
        public void mo36512vf(String str, String str2) {
            if (this.f35094a != null) {
                m36505vf(-8999900, str, str2, null);
            }
            Object obj = this.f35095vf;
            if (obj != null) {
                ((TTILog) obj).m55455v(str, str2);
            }
        }

        @Override // com.byazt.hel.C8118t.vf
        /* JADX INFO: renamed from: a */
        public void mo36506a(String str, String str2) {
            if (this.f35094a != null) {
                m36505vf(-8999901, str, str2, null);
            }
            Object obj = this.f35095vf;
            if (obj != null) {
                ((TTILog) obj).m55450d(str, str2);
            }
        }

        @Override // com.byazt.hel.C8118t.vf
        /* JADX INFO: renamed from: t */
        public void mo36510t(String str, String str2) {
            if (this.f35094a != null) {
                m36505vf(-8999902, str, str2, null);
            }
            Object obj = this.f35095vf;
            if (obj != null) {
                ((TTILog) obj).m55454i(str, str2);
            }
        }

        @Override // com.byazt.hel.C8118t.vf
        /* JADX INFO: renamed from: dt */
        public void mo36508dt(String str, String str2) {
            if (this.f35094a != null) {
                m36505vf(-8999903, str, str2, null);
            }
            Object obj = this.f35095vf;
            if (obj != null) {
                ((TTILog) obj).m55456w(str, str2);
            }
        }

        @Override // com.byazt.hel.C8118t.vf
        /* JADX INFO: renamed from: vf */
        public void mo36513vf(String str, String str2, Throwable th) {
            if (this.f35094a != null) {
                m36505vf(-8999903, str, str2, th);
            }
            Object obj = this.f35095vf;
            if (obj != null) {
                ((TTILog) obj).m55457w(str, str2, th);
            }
        }

        @Override // com.byazt.hel.C8118t.vf
        /* JADX INFO: renamed from: i */
        public void mo36509i(String str, String str2) {
            if (this.f35094a != null) {
                m36505vf(-8999905, str, str2, null);
            }
            Object obj = this.f35095vf;
            if (obj != null) {
                ((TTILog) obj).m55451e(str, str2);
            }
        }

        @Override // com.byazt.hel.C8118t.vf
        /* JADX INFO: renamed from: a */
        public void mo36507a(String str, String str2, Throwable th) {
            if (this.f35094a != null) {
                m36505vf(-8999905, str, str2, th);
            }
            Object obj = this.f35095vf;
            if (obj != null) {
                ((TTILog) obj).m55452e(str, str2, th);
            }
        }

        @Override // com.byazt.hel.C8118t.vf
        /* JADX INFO: renamed from: vf */
        public void mo36514vf(String str, Throwable th) {
            if (this.f35094a != null) {
                m36505vf(-8999905, str, null, th);
            }
            Object obj = this.f35095vf;
            if (obj != null) {
                ((TTILog) obj).m55453e(str, th);
            }
        }

        @Override // com.byazt.hel.C8118t.vf
        /* JADX INFO: renamed from: vf */
        public void mo36511vf() {
            if (this.f35094a != null) {
                SparseArray sparseArray = new SparseArray();
                sparseArray.put(-99999987, -8999907);
                sparseArray.put(-99999985, Void.class);
                this.f35094a.apply(sparseArray);
            }
            Object obj = this.f35095vf;
            if (obj != null) {
                ((TTILog) obj).flush();
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m36505vf(int i, String str, String str2, Throwable th) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, Integer.valueOf(i));
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(-8999920, str);
            sparseArray.put(-8999921, str2);
            sparseArray.put(-8999922, th);
            this.f35094a.apply(sparseArray);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m36500t(Object obj) {
        String strM36499dt = "";
        try {
            if (m36498a(obj)) {
                SparseArray sparseArray = new SparseArray();
                sparseArray.put(-99999987, -8999923);
                sparseArray.put(-99999985, String.class);
                strM36499dt = (String) ((Function) obj).apply(sparseArray);
            } else {
                TTC ttc = (TTC) obj.getClass().getAnnotation(TTC.class);
                if (ttc != null) {
                    strM36499dt = m36499dt(ttc);
                }
            }
        } catch (Throwable unused) {
        }
        strM36499dt.hashCode();
        if (strM36499dt.equals("net")) {
            C8554t.f37708vf = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8553a m36501vf(String str) {
        str.hashCode();
        if (str.equals("net")) {
            return C8554t.f37708vf;
        }
        return null;
    }
}
