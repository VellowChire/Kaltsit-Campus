package com.p1274qq.p1275e.comm.adevent;

import com.p1274qq.p1275e.comm.util.GDTLogger;

/* JADX INFO: loaded from: classes6.dex */
public class ADEvent {

    /* JADX INFO: renamed from: a */
    public final int f64780a;

    /* JADX INFO: renamed from: b */
    public final Object[] f64781b;

    public ADEvent(int i, Object... objArr) {
        this.f64780a = i;
        this.f64781b = objArr;
        if (i < 100) {
            m76209a("EventId 错误" + i);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76209a(String str) {
        GDTLogger.m76282e(str);
    }

    public <T> T getParam(int i, Class<T> cls) {
        Object[] objArr;
        if (cls == null || (objArr = this.f64781b) == null || objArr.length <= i) {
            return null;
        }
        T t = (T) objArr[i];
        if (t != null) {
            if (cls.isInstance(t)) {
                return t;
            }
            return null;
        }
        GDTLogger.m76282e("ADEvent 参数为空,type:" + this.f64780a);
        return null;
    }

    public int getType() {
        return this.f64780a;
    }

    public <T> T getParam(Class<T> cls) {
        return (T) getParam(0, cls);
    }
}
