package p007cj.mobile;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._gq;
import p007cj.mobile.adsdk.lib.interf.PtgNativeExpressAd;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: loaded from: classes.dex */
public final class _dm {

    /* JADX INFO: renamed from: _a */
    public PtgNativeExpressAd.AdInteractionListener f724_a;

    /* JADX INFO: renamed from: _b */
    public AdSlot f725_b;

    /* JADX INFO: renamed from: _c */
    public C1522_f f726_c;

    /* JADX INFO: renamed from: _d */
    public ViewGroup f727_d;

    /* JADX INFO: renamed from: _e */
    public List<View> f728_e;

    /* JADX INFO: renamed from: _f */
    public List<View> f729_f;

    /* JADX INFO: renamed from: _g */
    public View f730_g;

    /* JADX INFO: renamed from: _h */
    public _en f731_h;

    /* JADX INFO: renamed from: _i */
    public _gq f732_i;

    /* JADX INFO: renamed from: _j */
    public AtomicBoolean f733_j = new AtomicBoolean(false);

    public _dm(Context context, C1522_f c1522_f, AdSlot adSlot) {
        this.f725_b = adSlot;
        this.f726_c = c1522_f;
        this.f732_i = new _gq(context, c1522_f, adSlot);
        this.f731_h = this.f726_c.m656_t() ? new _gl() : new _gh();
        this.f731_h.mo618_a(context, c1522_f, this.f733_j);
    }

    /* JADX INFO: renamed from: _a */
    public final void m568_a() {
        _gq.RunnableC1566_a runnableC1566_a;
        try {
            _gq _gqVar = this.f732_i;
            if (_gqVar != null) {
                if (_il.m795_a(_gqVar.f1213_d)) {
                    Handler handler = _gqVar.f1232_w;
                    if (handler != null && (runnableC1566_a = _gqVar.f1233_x) != null) {
                        handler.removeCallbacks(runnableC1566_a);
                    }
                    String str = _gqVar.f1213_d;
                    if (!TextUtils.isEmpty(str)) {
                        _il.f1406_a.remove(str);
                    }
                    _n8.m999_a(_gqVar.f1213_d);
                }
                if (_gqVar.f1214_e != null) {
                    _gqVar.f1214_e = null;
                }
                ViewGroup viewGroup = _gqVar.f1216_g;
                if (viewGroup != null) {
                    viewGroup.setOnTouchListener(null);
                }
                List<View> list = _gqVar.f1217_h;
                if (list != null && !list.isEmpty()) {
                    Iterator<View> it = _gqVar.f1217_h.iterator();
                    while (it.hasNext()) {
                        it.next().setOnTouchListener(null);
                    }
                }
                this.f732_i = null;
            }
            _en _enVar = this.f731_h;
            if (_enVar != null) {
                _enVar.mo617_a();
                this.f731_h = null;
            }
            if (this.f724_a != null) {
                this.f724_a = null;
            }
            List<View> list2 = this.f728_e;
            if (list2 != null) {
                list2.clear();
            }
            List<View> list3 = this.f729_f;
            if (list3 != null) {
                list3.clear();
            }
        } catch (Exception unused) {
        }
    }
}
