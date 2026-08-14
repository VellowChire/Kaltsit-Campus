package com.byazt.p700uj;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.byazt.p254ad.C6962t;
import com.byazt.p254ad.C6963vf;
import com.byazt.p324dh.C7506vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p589pn.C9501vf;
import com.byazt.p629rj.AbstractC9768vf;
import com.byazt.p629rj.C9764a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p728vu.C10363a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.uj.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1985, 63})
public abstract class AbstractC10220a extends AbstractC9768vf implements InterfaceC10224t {

    /* JADX INFO: renamed from: a */
    public final Context f46210a;

    /* JADX INFO: renamed from: dt */
    public C9501vf f46211dt;

    /* JADX INFO: renamed from: t */
    public InterfaceC7877i f46213t;

    /* JADX INFO: renamed from: vf */
    public final List<InterfaceC7873a> f46214vf = new ArrayList();

    /* JADX INFO: renamed from: i */
    public boolean f46212i = false;

    /* JADX INFO: renamed from: w */
    public final Runnable f46215w = new Runnable() { // from class: com.byazt.uj.a.1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (AbstractC10220a.this) {
                try {
                    if (AbstractC10220a.this.f46214vf.isEmpty()) {
                        AbstractC10220a.this.f46212i = false;
                        return;
                    }
                    ArrayList arrayList = new ArrayList(AbstractC10220a.this.f46214vf);
                    AbstractC10220a.this.f46214vf.clear();
                    AbstractC10220a.this.f46212i = false;
                    AbstractC10220a.this.m49892a(arrayList);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* JADX INFO: renamed from: dt */
    public abstract InterfaceC7877i mo49893dt();

    /* JADX INFO: renamed from: vf */
    public abstract String mo49896vf();

    public AbstractC10220a(Context context, InterfaceC7877i interfaceC7877i, C9501vf c9501vf) {
        this.f46210a = context;
        this.f46213t = interfaceC7877i;
        this.f46211dt = c9501vf;
    }

    /* JADX INFO: renamed from: a */
    private void m49888a() {
        if (this.f46212i) {
            return;
        }
        C7506vf.m32105vf(mo49893dt()).m32107vf().postDelayed(this.f46215w, r0.m32106a());
        this.f46212i = true;
    }

    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7873a> m49897vf(int i, int i2, InterfaceC7873a interfaceC7873a, boolean z) {
        int iM45438a;
        if (this.f46211dt == null || interfaceC7873a == null || !C6963vf.m26575vf(i) || !mo38743vf(interfaceC7873a) || (iM45438a = this.f46211dt.m45438a()) <= i2) {
            return null;
        }
        return mo49912vf(iM45438a - i2, "_id", i, z);
    }

    /* JADX INFO: renamed from: vf */
    public C9764a m49895vf(int i, List<InterfaceC7873a> list) {
        C9764a c9764a = new C9764a();
        if (list != null && list.size() != 0 && list.get(0) != null && mo38743vf(list.get(0))) {
            if (i == 200 || i == -1 || i == -3) {
                c9764a.m47075vf(delete(list));
            } else {
                c9764a.m47075vf("code:".concat(String.valueOf(i)));
            }
            c9764a.m47076vf(true);
            return c9764a;
        }
        c9764a.m47076vf(false);
        return c9764a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002a A[EXC_TOP_SPLITTER, PHI: r0 r1
  0x002a: PHI (r0v3 android.database.Cursor) = (r0v2 android.database.Cursor), (r0v4 android.database.Cursor) binds: [B:15:0x0034, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE]
  0x002a: PHI (r1v3 int) = (r1v0 int), (r1v5 int) binds: [B:15:0x0034, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m49894i() {
        Cursor cursorQuery = null;
        int i = 0;
        try {
            cursorQuery = C10363a.query(getContext(), mo49896vf(), new String[]{"count(1)"}, null, null, null, null, null, this.f46213t);
            if (cursorQuery != null) {
                cursorQuery.moveToFirst();
                i = cursorQuery.getInt(0);
            }
        } catch (Exception unused) {
            if (cursorQuery != null) {
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (Exception unused3) {
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: vf */
    public void m49898vf(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            Iterator<InterfaceC7873a> it = this.f46214vf.iterator();
            while (it.hasNext()) {
                InterfaceC7873a next = it.next();
                if (next != null) {
                    String strMo34750t = next.mo34750t();
                    if (!TextUtils.isEmpty(strMo34750t) && list.contains(strMo34750t)) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            C6962t.m26530vf("DBInsertMemRepo", mo49896vf() + "deleteMemList: " + th.getMessage(), this.f46213t.mo34788i());
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m49891a(InterfaceC7873a interfaceC7873a) {
        if (mo38743vf(interfaceC7873a) && interfaceC7873a.mo34749mj() != null && !TextUtils.isEmpty(interfaceC7873a.mo34750t())) {
            this.f46214vf.add(interfaceC7873a);
            m49888a();
        }
    }

    public Context getContext() {
        return this.f46210a;
    }

    /* JADX INFO: renamed from: a */
    public void m49892a(List<InterfaceC7873a> list) {
        C10363a.insert(getContext(), mo49896vf(), list, this.f46213t);
        Iterator<InterfaceC7873a> it = list.iterator();
        while (it.hasNext()) {
            C6963vf.m26566vf(it.next(), this.f46213t, "_db");
        }
    }

    @Override // com.byazt.p629rj.AbstractC9768vf
    /* JADX INFO: renamed from: a */
    public List<InterfaceC7873a> mo38745a(int i, InterfaceC7873a interfaceC7873a, boolean z, List<String> list, String str) {
        List<InterfaceC7873a> listMo49913vf = mo49913vf("_id", i, z);
        if (!m49890vf(listMo49913vf, list)) {
            return null;
        }
        mo49896vf();
        listMo49913vf.size();
        return listMo49913vf;
    }

    @Override // com.byazt.p629rj.AbstractC9768vf
    /* JADX INFO: renamed from: vf */
    public boolean mo38750vf(String str) {
        if (this.f46211dt == null) {
            return false;
        }
        int iM49894i = m49894i();
        C6962t.m26528vf("check flush db " + mo49896vf() + " count:" + iM49894i, this.f46213t);
        return iM49894i > 0;
    }

    @Override // com.byazt.p629rj.AbstractC9768vf
    /* JADX INFO: renamed from: a */
    public boolean mo38747a(int i, String str, InterfaceC7873a interfaceC7873a) {
        if (this.f46211dt == null) {
            return false;
        }
        int iM49894i = m49894i();
        int iM45439vf = this.f46211dt.m45439vf();
        C6962t.m26528vf("check db " + mo49896vf() + " count:" + iM49894i + " MaxCacheCount:" + iM45439vf + " message:" + C6963vf.m26535a(i), this.f46213t);
        return iM49894i >= iM45439vf;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m49890vf(List<InterfaceC7873a> list, List<String> list2) {
        if (list != null && !list.isEmpty() && list2 != null && !list2.isEmpty()) {
            try {
                Iterator<InterfaceC7873a> it = list.iterator();
                while (it.hasNext()) {
                    InterfaceC7873a next = it.next();
                    if (next != null) {
                        String strMo34750t = next.mo34750t();
                        if (!TextUtils.isEmpty(strMo34750t) && list2.contains(strMo34750t)) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                C6962t.m26529vf("DBInsertMemRepo", "deleteMemList: " + th.getMessage(), this.f46213t);
            }
        }
        return (list == null || list.isEmpty()) ? false : true;
    }
}
