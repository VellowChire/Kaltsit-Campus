package com.kwad.framework.filedownloader.p1064b;

import android.util.SparseArray;
import com.kwad.framework.filedownloader.p1064b.InterfaceC14261a;
import com.kwad.framework.filedownloader.p1066d.C14270a;
import com.kwad.framework.filedownloader.p1066d.C14272c;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14262b implements InterfaceC14261a {
    final SparseArray<C14272c> aAv = new SparseArray<>();
    final SparseArray<List<C14270a>> aAw = new SparseArray<>();

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65625a(int i, long j, String str, String str2) {
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65626a(int i, String str, long j, long j2, int i2) {
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65627a(int i, Throwable th) {
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65628a(int i, Throwable th, long j) {
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: b */
    public final void mo65630b(int i, long j) {
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cB */
    public final void mo65633cB(int i) {
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cG */
    public final void mo65638cG(int i) {
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: d */
    public final void mo65639d(int i, long j) {
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: w */
    public final void mo65640w(int i, int i2) {
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cC */
    public final C14272c mo65634cC(int i) {
        C14272c c14272c;
        synchronized (this.aAv) {
            c14272c = this.aAv.get(i);
        }
        return c14272c;
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cD */
    public final List<C14270a> mo65635cD(int i) {
        List<C14270a> list;
        try {
            ArrayList arrayList = new ArrayList();
            synchronized (this.aAw) {
                list = this.aAw.get(i);
            }
            if (list != null) {
                arrayList.addAll(list);
            }
            return arrayList;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cE */
    public final void mo65636cE(int i) {
        try {
            synchronized (this.aAw) {
                this.aAw.remove(i);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65629a(C14270a c14270a) {
        List<C14270a> arrayList;
        try {
            int id = c14270a.getId();
            synchronized (this.aAw) {
                try {
                    arrayList = this.aAw.get(id);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        this.aAw.put(id, arrayList);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            arrayList.add(c14270a);
        } catch (Exception unused) {
        }
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: a */
    public final void mo65624a(int i, int i2, long j) {
        List<C14270a> list;
        synchronized (this.aAw) {
            list = this.aAw.get(i);
        }
        if (list == null) {
            return;
        }
        for (C14270a c14270a : list) {
            if (c14270a.getIndex() == i2) {
                c14270a.m65708ad(j);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m65644d(C14272c c14272c) {
        synchronized (this.aAv) {
            this.aAv.put(c14272c.getId(), c14272c);
        }
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: b */
    public final void mo65631b(C14272c c14272c) {
        if (c14272c == null) {
            C14292d.m65881d(this, "update but model == null!", new Object[0]);
            return;
        }
        if (mo65634cC(c14272c.getId()) != null) {
            synchronized (this.aAv) {
                this.aAv.remove(c14272c.getId());
                this.aAv.put(c14272c.getId(), c14272c);
            }
            return;
        }
        m65644d(c14272c);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: cF */
    public final boolean mo65637cF(int i) {
        synchronized (this.aAv) {
            this.aAv.remove(i);
        }
        return true;
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    public final void clear() {
        synchronized (this.aAv) {
            this.aAv.clear();
        }
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: c */
    public final void mo65632c(int i, long j) {
        mo65637cF(i);
    }

    @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a
    /* JADX INFO: renamed from: BR */
    public final InterfaceC14261a.a mo65623BR() {
        return new a();
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.b.b$a */
    public class a implements InterfaceC14261a.a {
        @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a.a
        /* JADX INFO: renamed from: BS */
        public final void mo65641BS() {
        }

        @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a.a
        /* JADX INFO: renamed from: a */
        public final void mo65642a(int i, C14272c c14272c) {
        }

        @Override // com.kwad.framework.filedownloader.p1064b.InterfaceC14261a.a
        /* JADX INFO: renamed from: c */
        public final void mo65643c(C14272c c14272c) {
        }

        public a() {
        }

        @Override // java.lang.Iterable
        public final Iterator<C14272c> iterator() {
            return C14262b.this.new b();
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.b.b$b */
    public class b implements Iterator<C14272c> {
        @Override // java.util.Iterator
        public final boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public final /* bridge */ /* synthetic */ C14272c next() {
            return null;
        }

        @Override // java.util.Iterator
        public final void remove() {
        }

        public b() {
        }
    }
}
