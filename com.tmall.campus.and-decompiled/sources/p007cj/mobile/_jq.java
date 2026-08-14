package p007cj.mobile;

import android.content.Context;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Random;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _jq {

    /* JADX INFO: renamed from: _a */
    public final ArrayList f1534_a = new ArrayList();

    /* JADX INFO: renamed from: _b */
    public int f1535_b;

    /* JADX INFO: renamed from: _c */
    public int f1536_c;

    public _jq(int i, int i2) {
        this.f1535_b = i;
        if (i == 0) {
            this.f1535_b = 1;
        }
        this.f1536_c = i2;
    }

    /* JADX INFO: renamed from: _a */
    public static void m822_a(int i, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Random random = new Random();
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    synchronized (arrayList) {
                        Collections.sort(arrayList, new _jo());
                    }
                    return;
                } else {
                    if (i != 4) {
                        return;
                    }
                    synchronized (arrayList) {
                        Collections.sort(arrayList, new _jp());
                    }
                    return;
                }
            }
            synchronized (arrayList) {
                arrayList2.addAll(arrayList);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                arrayList3.add((_n0) arrayList2.remove(random.nextInt(arrayList2.size())));
            }
            synchronized (arrayList) {
                arrayList.clear();
                arrayList.addAll(arrayList3);
            }
            return;
        }
        synchronized (arrayList) {
            Collections.sort(arrayList, new _jn());
        }
        synchronized (arrayList) {
            arrayList2.addAll(arrayList);
        }
        Iterator it = arrayList2.iterator();
        int iMo994_f = 0;
        while (it.hasNext()) {
            iMo994_f += ((_n0) it.next()).mo994_f();
        }
        int iMo994_f2 = iMo994_f > 0 ? iMo994_f : 1;
        int size = arrayList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            int iNextInt = random.nextInt(iMo994_f2);
            Iterator it2 = arrayList2.iterator();
            int iMo994_f3 = 0;
            while (true) {
                if (it2.hasNext()) {
                    _n0 _n0Var = (_n0) it2.next();
                    iMo994_f3 += _n0Var.mo994_f();
                    if (iNextInt <= iMo994_f3) {
                        iMo994_f2 -= _n0Var.mo994_f();
                        arrayList3.add(_n0Var);
                        it2.remove();
                        break;
                    }
                }
            }
        }
        synchronized (arrayList) {
            arrayList.clear();
            arrayList.addAll(arrayList3);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m823_a(AdSlot adSlot, _ch _chVar, _ci _ciVar) {
        if (_chVar == null || _ciVar == null) {
            return true;
        }
        int i = _ciVar.f531_e;
        int i2 = _chVar.f506_e;
        return ((i2 == 2 || i2 == 1) && i == 0) ? false : true;
    }

    /* JADX INFO: renamed from: _a */
    public final void m824_a(_n0 _n0Var) {
        synchronized (this.f1534_a) {
            this.f1534_a.add(_n0Var);
            Logger.m1203d("PtgDispatchProviderSerialHolder", "add serial request : " + _n0Var.mo991_c());
        }
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m826_a() {
        boolean z;
        synchronized (this.f1534_a) {
            z = !this.f1534_a.isEmpty();
        }
        return z;
    }

    /* JADX INFO: renamed from: _b */
    public final void m828_b(_n0 _n0Var) {
        StringBuilder sbM779_a = _ib.m779_a("doOnLoad : ");
        sbM779_a.append(_n0Var.mo991_c());
        Logger.m1203d("PtgDispatchProviderSerialHolder", sbM779_a.toString());
        if (_n0Var.mo995_g()) {
            _n0Var.mo988_a();
        } else {
            m825_a(_n0Var, new AdErrorImpl(10001, "request no ad", (Object) null));
        }
    }

    /* JADX INFO: renamed from: _c */
    public final _n0 m829_c() {
        if (m826_a()) {
            synchronized (this.f1534_a) {
                try {
                    _n0Var = this.f1534_a.size() > 0 ? (_n0) this.f1534_a.remove(0) : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (_n0Var != null) {
                _n0Var.mo990_b();
                Logger.m1203d("PtgDispatchProviderSerialHolder", "doRequest : " + _n0Var.mo991_c());
            }
        }
        return _n0Var;
    }

    /* JADX INFO: renamed from: _a */
    public static AdSlot m821_a(Context context, AdSlot adSlot, _ci _ciVar) {
        AdSlot adSlotMo1113_b = adSlot.mo1113_b(_ciVar);
        ViewGroup viewGroupMo1104_a = adSlotMo1113_b.mo1104_a();
        if (viewGroupMo1104_a != null) {
            ViewGroup.LayoutParams layoutParams = viewGroupMo1104_a.getLayoutParams();
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(layoutParams));
            adSlotMo1113_b.mo1108_a(frameLayout);
        }
        return adSlotMo1113_b;
    }

    /* JADX INFO: renamed from: _a */
    public final void m825_a(_n0 _n0Var, AdError adError) {
        StringBuilder sbM779_a = _ib.m779_a("doOnError : ");
        sbM779_a.append(_n0Var.mo991_c());
        sbM779_a.append(" code: ");
        sbM779_a.append(adError.getErrorCode());
        sbM779_a.append(" msg: ");
        sbM779_a.append(adError.getMessage());
        Logger.m1206e("PtgDispatchProviderSerialHolder", sbM779_a.toString());
        if (m829_c() == null) {
            _n0Var.mo989_a(new AdErrorImpl(10001, adError.getMessage(), (Object) null));
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m827_b() {
        int i = this.f1536_c;
        if (i != 0) {
            int i2 = this.f1535_b;
            ArrayList<_n0> arrayList = this.f1534_a;
            synchronized (arrayList) {
                try {
                    ArrayList<Pair> arrayList2 = new ArrayList();
                    if (i == 2) {
                        for (_n0 _n0Var : arrayList) {
                            _n0Var.mo993_e();
                            arrayList2.add(new Pair(0, _n0Var));
                        }
                    } else if (i == 3) {
                        for (_n0 _n0Var2 : arrayList) {
                            _n0Var2.mo993_e();
                            arrayList2.add(new Pair(0, _n0Var2));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        m822_a(this.f1535_b, this.f1534_a);
                    } else {
                        Collections.sort(arrayList2, new _jm());
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        int iIntValue = -1;
                        for (Pair pair : arrayList2) {
                            if (iIntValue < 0) {
                                iIntValue = ((Integer) pair.first).intValue();
                            } else if (iIntValue != ((Integer) pair.first).intValue()) {
                                m822_a(i2, arrayList3);
                                arrayList4.addAll(arrayList3);
                                arrayList3.clear();
                                iIntValue = ((Integer) pair.first).intValue();
                            }
                            arrayList3.add((_n0) pair.second);
                        }
                        if (!arrayList3.isEmpty()) {
                            m822_a(i2, arrayList3);
                            arrayList4.addAll(arrayList3);
                            arrayList3.clear();
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList4);
                    }
                } finally {
                }
            }
        } else {
            m822_a(this.f1535_b, this.f1534_a);
        }
        m829_c();
    }
}
