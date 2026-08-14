package p007cj.mobile;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import p007cj.mobile._ja;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _jb implements View.OnTouchListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Context f1490_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _ja f1491_b;

    /* JADX INFO: renamed from: cj.mobile._jb$_a */
    public class RunnableC1603_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ View f1492_a;

        public RunnableC1603_a(View view) {
            this.f1492_a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _ja.InterfaceC1602_b interfaceC1602_b = _jb.this.f1491_b.f1481_o;
            if (interfaceC1602_b != null) {
                interfaceC1602_b.mo665_b(this.f1492_a, 2, null);
            }
        }
    }

    public _jb(_ja _jaVar, Activity activity) {
        this.f1491_b = _jaVar;
        this.f1490_a = activity;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        _oc _ocVar;
        if (this.f1490_a != null) {
            _ja _jaVar = this.f1491_b;
            if (_il.m795_a(_jaVar.f1468_b) && _jaVar.f1476_j && !_jaVar.f1483_q.get() && _jaVar.f1479_m) {
                this.f1491_b.getClass();
                if (_ox.m1073_a(view) != 6 && motionEvent.getAction() == 0) {
                    this.f1491_b.f1483_q.set(true);
                    if (view != null) {
                        _ja _jaVar2 = this.f1491_b;
                        int rawX = (int) motionEvent.getRawX();
                        int rawY = (int) motionEvent.getRawY();
                        View view2 = _jaVar2.f1469_c;
                        if (view2 != null) {
                            int[] iArr = new int[2];
                            view2.getLocationOnScreen(iArr);
                            _ocVar = new _oc(rawX - iArr[0], rawY - iArr[1], System.currentTimeMillis());
                        } else {
                            _ocVar = new _oc(-999, -999, 0L);
                        }
                        this.f1491_b.getClass();
                        long jNextInt = C1973_a.f2665_d.nextInt(31) + 50;
                        int i = _ocVar.f2242_g;
                        if (i <= 0 && (i = _ocVar.f2236_a) == 0) {
                            i = -999;
                        }
                        _ocVar.f2239_d = i;
                        int i2 = _ocVar.f2243_h;
                        _ocVar.f2240_e = (i2 > 0 || (i2 = _ocVar.f2237_b) != 0) ? i2 : -999;
                        _ocVar.f2241_f = _ocVar.f2238_c + jNextInt;
                        view.setTag(C1244R.id.fw_native_view_tag, _ocVar);
                        view.postDelayed(new RunnableC1603_a(view), jNextInt);
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
