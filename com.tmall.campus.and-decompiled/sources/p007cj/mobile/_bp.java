package p007cj.mobile;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import p007cj.mobile._fm;
import p007cj.mobile._lv;
import p007cj.mobile._p1;
import p007cj.mobile.adsdk.lib.doodle.AbstractC1940_c;
import p007cj.mobile.adsdk.lib.doodle.C1938_a;
import p007cj.mobile.adsdk.lib.doodle.C1939_b;
import p007cj.mobile.adsdk.lib.doodle.C1941_d;
import p007cj.mobile.adsdk.lib.doodle.C1942_e;
import p007cj.mobile.adsdk.lib.doodle.C1943_f;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _bp {

    /* JADX INFO: renamed from: _a */
    public static volatile boolean f402_a = false;

    /* JADX INFO: renamed from: _b */
    public static final LinkedHashMap<View, _lv> f403_b = new LinkedHashMap<>();

    /* JADX INFO: renamed from: _c */
    public static final ViewOnAttachStateChangeListenerC1471_a f404_c = new ViewOnAttachStateChangeListenerC1471_a();

    /* JADX INFO: renamed from: cj.mobile._bp$_a */
    public static class ViewOnAttachStateChangeListenerC1471_a implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            _bp.m466_a(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            _bp.m471_c(view);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m466_a(View view) {
        Animatable animatable;
        Object obj;
        try {
            if (view instanceof ImageView) {
                Drawable drawable = ((ImageView) view).getDrawable();
                if (drawable instanceof Animatable) {
                    obj = drawable;
                }
            } else {
                boolean z = view instanceof Animatable;
                obj = view;
                animatable = z ? (Animatable) obj : null;
            }
            if (animatable == null || animatable.isRunning()) {
                return;
            }
            animatable.start();
        } catch (Throwable th) {
            _fq.m687_a("Controller", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: _a */
    public static void m467_a(View view, Drawable drawable) {
        if (drawable != null) {
            if (view instanceof ImageView) {
                ((ImageView) view).setImageDrawable(drawable);
            } else if (view instanceof _bv) {
                ((_bv) view).m473_b();
            }
        }
    }

    /* JADX INFO: renamed from: _b */
    public static void m470_b(View view) {
        Object tag = view.getTag(C1244R.id.fw_doodle_view_tag);
        if (tag instanceof _lv) {
            _lv _lvVar = (_lv) tag;
            WeakReference<C1943_f> weakReference = _lvVar.f1832_p;
            if (weakReference != null) {
                _lvVar.f1832_p = null;
                C1943_f c1943_f = weakReference.get();
                if (c1943_f != null && !c1943_f.f2516_d.get()) {
                    c1943_f.f2516_d.set(true);
                    try {
                        c1943_f.f2513_a.cancel(true);
                    } catch (Throwable unused) {
                    }
                }
            }
            view.setTag(C1244R.id.fw_doodle_view_tag, null);
        }
    }

    /* JADX INFO: renamed from: _c */
    public static void m471_c(View view) {
        Animatable animatable;
        Object obj;
        try {
            if (view instanceof ImageView) {
                Drawable drawable = ((ImageView) view).getDrawable();
                if (drawable instanceof Animatable) {
                    obj = drawable;
                }
            } else {
                boolean z = view instanceof Animatable;
                obj = view;
                animatable = z ? (Animatable) obj : null;
            }
            if (animatable == null || !animatable.isRunning()) {
                return;
            }
            animatable.stop();
        } catch (Throwable th) {
            _fq.m687_a("Controller", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002e  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m469_a(_lv _lvVar, View view, Object obj, boolean z) {
        Activity activity;
        Animatable animatable;
        if (_lvVar.f1829_m != null) {
            return;
        }
        _nc _ncVar = _lvVar.f1830_n;
        if (_ncVar != null) {
            _ncVar.mo632_a(obj);
            return;
        }
        if (view == 0) {
            return;
        }
        Context context = view.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else if (context instanceof ContextWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() instanceof Activity) {
                context = contextWrapper.getBaseContext();
            } else {
                context = view.getRootView().getContext();
                if (!(context instanceof Activity)) {
                    activity = null;
                }
            }
            activity = (Activity) context;
        }
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || obj == null) {
            return;
        }
        if (obj instanceof Bitmap) {
            Bitmap bitmap = (Bitmap) obj;
            if (view instanceof ImageView) {
                ((ImageView) view).setImageBitmap(bitmap);
                return;
            } else {
                if (view instanceof _bv) {
                    new BitmapDrawable(_ov.f2299_a.getResources(), bitmap);
                    ((_bv) view).m473_b();
                    return;
                }
                return;
            }
        }
        if (obj instanceof Drawable) {
            m467_a(view, (Drawable) obj);
            if (!(obj instanceof Animatable)) {
                return;
            } else {
                animatable = (Animatable) obj;
            }
        } else {
            if (!(view instanceof _bv)) {
                return;
            }
            ((_bv) view).m472_a();
            if (!(view instanceof Animatable)) {
                return;
            } else {
                animatable = (Animatable) view;
            }
        }
        animatable.start();
        view.addOnAttachStateChangeListener(f404_c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x01cb, code lost:
    
        r5.f1026_a.add(new java.lang.ref.WeakReference<>(r2));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c5  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m468_a(_lv _lvVar) {
        ?? r0;
        Object obj;
        boolean z;
        Activity activity;
        WeakReference<View> weakReference = _lvVar.f1831_o;
        Object objM474_c = null;
        if (weakReference != null) {
            View view = weakReference.get();
            r0 = view;
            if (view != 0) {
                Context context = view.getContext();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    if (activity != null) {
                    }
                } else if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext() instanceof Activity) {
                        context = contextWrapper.getBaseContext();
                    } else {
                        context = view.getRootView().getContext();
                        if (!(context instanceof Activity)) {
                            activity = null;
                        }
                        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                            if (_lvVar.f1828_l == 0) {
                                _lvVar.f1828_l = System.identityHashCode(activity);
                            }
                            Object tag = view.getTag(C1244R.id.fw_doodle_view_tag);
                            if (tag instanceof _lv) {
                                _lv _lvVar2 = (_lv) tag;
                                if (!_lvVar.m912_a().equals(_lvVar2.m912_a())) {
                                    WeakReference<View> weakReference2 = _lvVar2.f1831_o;
                                    if (weakReference2 != null) {
                                        m471_c(weakReference2.get());
                                        _lvVar2.f1831_o = null;
                                    }
                                    WeakReference<C1943_f> weakReference3 = _lvVar2.f1832_p;
                                    if (weakReference3 != null) {
                                        _lvVar2.f1832_p = null;
                                        C1943_f c1943_f = weakReference3.get();
                                        if (c1943_f != null && !c1943_f.f2516_d.get()) {
                                            c1943_f.f2516_d.set(true);
                                            try {
                                                c1943_f.f2513_a.cancel(true);
                                            } catch (Throwable unused) {
                                            }
                                        }
                                    }
                                }
                            } else if (tag != null) {
                                throw new IllegalArgumentException("Invalid tag type");
                            }
                            if (view instanceof ImageView) {
                                ((ImageView) view).setImageDrawable(null);
                            } else if (view instanceof _bv) {
                                ((_bv) view).m473_b();
                            }
                            view.setTag(C1244R.id.fw_doodle_view_tag, null);
                            r0 = view;
                        } else {
                            _fq.m687_a("Controller", new Exception("Activity not available"));
                        }
                        r0 = 0;
                    }
                    activity = (Activity) context;
                    if (activity != null) {
                        _fq.m687_a("Controller", new Exception("Activity not available"));
                        r0 = 0;
                    }
                }
            }
            if (r0 == 0) {
                return;
            }
        } else {
            r0 = 0;
        }
        if (TextUtils.isEmpty(_lvVar.f1818_b)) {
            _nc _ncVar = _lvVar.f1830_n;
            if (_ncVar != null) {
                _ncVar.mo632_a(null);
                return;
            }
            return;
        }
        Bitmap bitmapM696_a = _g1.m696_a(_lvVar.m912_a());
        _lv.C1642_a c1642_a = _lvVar.f1829_m;
        if (c1642_a != null && (bitmapM696_a != null || c1642_a.f1834_b == 0)) {
            c1642_a.f1833_a = bitmapM696_a;
            return;
        }
        if (bitmapM696_a == null) {
            _p1 _p1Var = _g1.f1049_d;
            _b0 _b0VarM912_a = _lvVar.m912_a();
            synchronized (_p1Var) {
                _p1Var.m1081_a();
                _p1.C1688_a c1688_a = (_p1.C1688_a) _p1Var.f2330_a.get(_b0VarM912_a);
                obj = c1688_a != null ? c1688_a.get() : null;
            }
            if (obj != null) {
                m469_a(_lvVar, r0, obj, true);
                return;
            }
            if (r0 != 0) {
                if (r0 instanceof ImageView) {
                    objM474_c = ((ImageView) r0).getDrawable();
                } else if (r0 instanceof _bv) {
                    objM474_c = ((_bv) r0).m474_c();
                }
                if ((objM474_c instanceof Animatable) && !f402_a) {
                    ((Animatable) objM474_c).start();
                    r0.addOnAttachStateChangeListener(f404_c);
                }
            }
            if (r0 != 0 && f402_a) {
                synchronized (_bp.class) {
                    f403_b.put((View) r0, _lvVar);
                }
                return;
            }
            boolean z2 = false;
            if (_lvVar.f1818_b.startsWith("http")) {
                _b0 _b0VarM912_a2 = _lvVar.m912_a();
                C1938_a c1938_a = C1939_b.f2511_a;
                synchronized (c1938_a) {
                    HashMap map = c1938_a.f2503_h;
                    if (map != null) {
                        z = map.containsKey(_b0VarM912_a2);
                    }
                }
                if (!z) {
                    z2 = true;
                }
            }
            C1943_f c1943_f2 = new C1943_f(_lvVar, r0, z2);
            int i = _lvVar.f1828_l;
            if (c1943_f2.f2515_c == 1) {
                if (i != 0) {
                    synchronized (_fm.class) {
                        try {
                            SparseArray<_fm.C1532_a> sparseArray = _fm.f1025_a;
                            _fm.C1532_a c1532_a = sparseArray.get(i);
                            if (c1532_a == null) {
                                c1532_a = new _fm.C1532_a();
                                sparseArray.put(i, c1532_a);
                            }
                            Iterator<WeakReference<AbstractC1940_c>> it = c1532_a.f1026_a.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                } else if (it.next().get() == c1943_f2) {
                                    break;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                c1943_f2.f2518_f = i;
                c1943_f2.f2515_c = 2;
                C1941_d._b _bVar = C1941_d.f2523_c;
                _b0 _b0VarM1190_d = c1943_f2.m1190_d();
                AbstractC1940_c._a _aVar = c1943_f2.f2513_a;
                boolean z3 = c1943_f2.f2519_g;
                synchronized (_bVar) {
                    if (_aVar != null) {
                        try {
                            C1942_e c1942_e = new C1942_e(_bVar, _aVar, z3, _b0VarM1190_d);
                            HashSet hashSet = C1941_d._b.f2531_a;
                            if (!hashSet.contains(_b0VarM1190_d)) {
                                hashSet.add(_b0VarM1190_d);
                                (z3 ? C1941_d.f2522_b : C1941_d.f2521_a).execute(c1942_e);
                            } else {
                                HashMap map2 = C1941_d._b.f2532_b;
                                LinkedList linkedList = (LinkedList) map2.get(_b0VarM1190_d);
                                if (linkedList == null) {
                                    linkedList = new LinkedList();
                                    map2.put(_b0VarM1190_d, linkedList);
                                }
                                linkedList.offer(c1942_e);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            if (c1642_a == null || c1943_f2.f2514_b || c1943_f2.f2516_d.get()) {
                return;
            }
            try {
                c1642_a.f1833_a = (Bitmap) c1943_f2.f2513_a.get(c1642_a.f1834_b, TimeUnit.MILLISECONDS);
            } catch (Throwable th3) {
                _fq.m687_a("Controller", th3);
            }
            if (c1943_f2.f2514_b) {
                return;
            }
            c1943_f2.f2516_d.set(true);
            try {
                c1943_f2.f2513_a.cancel(true);
                return;
            } catch (Throwable unused2) {
                return;
            }
        }
        m469_a(_lvVar, r0, bitmapM696_a, true);
    }
}
