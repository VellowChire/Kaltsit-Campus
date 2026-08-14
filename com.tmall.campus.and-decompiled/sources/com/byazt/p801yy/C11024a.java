package com.byazt.p801yy;

import android.util.SparseArray;
import com.byazt.p394gp.AbstractC8036vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTC;
import com.bytedance.sdk.openadsdk.TTILog;
import com.bytedance.sdk.openadsdk.TTM;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.yy.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2451, 63})
public class C11024a extends AbstractC8036vf {

    /* JADX INFO: renamed from: a */
    public Object f50506a;

    /* JADX INFO: renamed from: vf */
    public TTILog f50507vf;

    public C11024a(Object obj) {
        if (obj instanceof TTILog) {
            this.f50507vf = (TTILog) obj;
        }
        this.f50506a = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ab A[RETURN] */
    @Override // com.byazt.p394gp.AbstractC8036vf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> T applyFunction(int i, ValueSet valueSet, Class<T> cls) {
        String strStringValue = valueSet.stringValue(-8999920, "");
        String strStringValue2 = valueSet.stringValue(-8999921, "");
        Throwable th = (Throwable) valueSet.objectValue(-8999922, Throwable.class);
        switch (i) {
            case -8999924:
                T t = (T) this.f50506a;
                if (t != null) {
                    return t;
                }
                return null;
            case -8999923:
                Object obj = this.f50506a;
                if (obj != null) {
                    T t2 = (T) m53817vf(obj);
                    if (cls.isInstance(t2)) {
                        return t2;
                    }
                    return null;
                }
                return null;
            default:
                switch (i) {
                    case -8999909:
                        TTM ttm = (TTM) ((Method) valueSet.objectValue(-8999925, Method.class)).getAnnotation(TTM.class);
                        T t3 = ttm == null ? null : (T) Integer.valueOf(ttm.value());
                        if (cls.isInstance(t3)) {
                            return t3;
                        }
                        return null;
                    case -8999908:
                        TTILog tTILog = this.f50507vf;
                        if (tTILog != null) {
                            tTILog.forceLogSharding();
                        }
                        return null;
                    case -8999907:
                        TTILog tTILog2 = this.f50507vf;
                        if (tTILog2 != null) {
                            tTILog2.flush();
                        }
                        return null;
                    case -8999906:
                        TTILog tTILog3 = this.f50507vf;
                        if (tTILog3 != null) {
                            tTILog3.m55452e(strStringValue, strStringValue2, th);
                        }
                        return null;
                    case -8999905:
                        TTILog tTILog4 = this.f50507vf;
                        if (tTILog4 != null) {
                            tTILog4.m55451e(strStringValue, strStringValue2);
                        }
                        return null;
                    case -8999904:
                        TTILog tTILog5 = this.f50507vf;
                        if (tTILog5 != null) {
                            tTILog5.m55457w(strStringValue, strStringValue2, th);
                        }
                        return null;
                    case -8999903:
                        TTILog tTILog6 = this.f50507vf;
                        if (tTILog6 != null) {
                            tTILog6.m55456w(strStringValue, strStringValue2);
                        }
                        return null;
                    case -8999902:
                        TTILog tTILog7 = this.f50507vf;
                        if (tTILog7 != null) {
                            tTILog7.m55454i(strStringValue, strStringValue2);
                        }
                        return null;
                    case -8999901:
                        TTILog tTILog8 = this.f50507vf;
                        if (tTILog8 != null) {
                            tTILog8.m55450d(strStringValue, strStringValue2);
                        }
                        return null;
                    case -8999900:
                        TTILog tTILog9 = this.f50507vf;
                        if (tTILog9 != null) {
                            tTILog9.m55455v(strStringValue, strStringValue2);
                        }
                        return null;
                }
        }
    }

    @Override // com.byazt.p394gp.AbstractC8036vf
    public SparseArray<Object> get() {
        SparseArray<Object> sparseArray = new SparseArray<>(1);
        sparseArray.put(-99999978, Boolean.TRUE);
        return sparseArray;
    }

    /* JADX INFO: renamed from: vf */
    private static String m53817vf(Object obj) {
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

    public static boolean checkType(Object obj) {
        if (obj != null) {
            try {
                if (((TTC) obj.getClass().getAnnotation(TTC.class)) != null) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
