package com.byazt.p466jq;

import android.util.SparseArray;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.jq.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 181, 16})
public abstract class AbstractC8555vf implements InterfaceC8553a {

    /* JADX INFO: renamed from: a */
    public Object f37709a;

    /* JADX INFO: renamed from: vf */
    public SparseArray<Method> f37710vf = new SparseArray<>();

    /* JADX INFO: renamed from: vf */
    public abstract String mo39441vf();

    @Override // com.byazt.p466jq.InterfaceC8553a
    public <T> T call(int i, Object... objArr) {
        Object obj;
        Method method = this.f37710vf.get(i);
        if (method == null || (obj = this.f37709a) == null) {
            C8826qa.m41121a(mo39441vf(), "call method " + i + " failed for null ");
            return null;
        }
        try {
            if (obj instanceof Class) {
                return (T) method.invoke(null, objArr);
            }
            return (T) method.invoke(obj, objArr);
        } catch (Throwable th) {
            C8826qa.m41121a(mo39441vf(), "call method " + i + " failed: " + th.getMessage());
            return null;
        }
    }

    @Override // com.byazt.p466jq.InterfaceC8553a
    /* JADX INFO: renamed from: vf */
    public void mo39436vf(int i, Method method) {
        this.f37710vf.put(i, method);
    }

    @Override // com.byazt.p466jq.InterfaceC8553a
    /* JADX INFO: renamed from: vf */
    public void mo39437vf(Object obj) {
        this.f37709a = obj;
    }
}
