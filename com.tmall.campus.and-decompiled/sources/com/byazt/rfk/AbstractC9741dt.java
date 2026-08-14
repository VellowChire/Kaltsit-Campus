package com.byazt.rfk;

import android.text.TextUtils;
import com.byazt.p505ln.C8811fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.InterfaceC9740a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.rfk.dt */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 89, 71})
public abstract class AbstractC9741dt<T, F extends InterfaceC9740a> {

    /* JADX INFO: renamed from: vf */
    public final Map<String, AbstractC9744t<T, F>> f43814vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final List<Object> f43812a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: t */
    public Map<String, String> f43813t = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.byazt.rfk.dt$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo26597vf(InterfaceC9740a interfaceC9740a);
    }

    /* JADX INFO: renamed from: vf */
    public void m46970vf(String str, vf vfVar) {
        AbstractC9744t<T, F> abstractC9744t;
        if (vfVar == null || str == null || (abstractC9744t = this.f43814vf.get(str)) == null) {
            return;
        }
        vfVar.mo26597vf(abstractC9744t.getContext());
    }

    public InterfaceC9740a getContext(String str) {
        AbstractC9744t<T, F> abstractC9744t;
        if (str == null || (abstractC9744t = this.f43814vf.get(str)) == null) {
            return null;
        }
        return abstractC9744t.getContext();
    }

    /* JADX INFO: renamed from: vf */
    public final void m46972vf(String str, InterfaceC9746w<? extends InterfaceC9740a> interfaceC9746w) {
        AbstractC9744t<T, F> abstractC9744t;
        if (str == null || (abstractC9744t = this.f43814vf.get(str)) == null) {
            return;
        }
        abstractC9744t.m46977vf(interfaceC9746w);
    }

    /* JADX INFO: renamed from: vf */
    private void m46967vf(final AbstractC9744t<?, ?> abstractC9744t) {
        if (abstractC9744t == null) {
            return;
        }
        C8811fo.m40999t().post(new Runnable() { // from class: com.byazt.rfk.dt.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = AbstractC9741dt.this.f43812a.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m46971vf(String str, AbstractC9744t<T, F> abstractC9744t) {
        if (str != null && abstractC9744t != null) {
            this.f43814vf.put(str, abstractC9744t);
        }
        m46967vf((AbstractC9744t<?, ?>) abstractC9744t);
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC9744t<T, F> m46969vf(String str) {
        if (str != null) {
            return this.f43814vf.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m46973vf(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f43813t.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public String m46968a(String str) {
        String str2;
        String str3 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<String> it = this.f43813t.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                str2 = null;
                break;
            }
            String next = it.next();
            if (!TextUtils.isEmpty(next) && str.contains(next)) {
                str2 = this.f43813t.get(next);
                str3 = next;
                break;
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            this.f43813t.remove(str3);
        }
        return str2;
    }
}
