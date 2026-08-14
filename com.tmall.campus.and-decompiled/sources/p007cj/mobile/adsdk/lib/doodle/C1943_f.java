package p007cj.mobile.adsdk.lib.doodle;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import android.view.View;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.android.dinamicx.eventchain.DXAtomicFTData;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile._a0;
import p007cj.mobile._b0;
import p007cj.mobile._bn;
import p007cj.mobile._bp;
import p007cj.mobile._bz;
import p007cj.mobile._c2;
import p007cj.mobile._fq;
import p007cj.mobile._g1;
import p007cj.mobile._ib;
import p007cj.mobile._ii;
import p007cj.mobile._lv;
import p007cj.mobile._ov;
import p007cj.mobile._p1;
import p007cj.mobile.adsdk.lib.doodle.C1938_a;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.doodle._f */
/* JADX INFO: loaded from: classes.dex */
public final class C1943_f extends AbstractC1940_c {

    /* JADX INFO: renamed from: _m */
    public static final C1938_a f2537_m = new C1938_a(8192, _bn.f396_b, "/doodle/result/");

    /* JADX INFO: renamed from: _n */
    public static final AtomicInteger f2538_n = new AtomicInteger();

    /* JADX INFO: renamed from: _i */
    public final _lv f2539_i;

    /* JADX INFO: renamed from: _j */
    public boolean f2540_j = false;

    /* JADX INFO: renamed from: _k */
    public boolean f2541_k = false;

    /* JADX INFO: renamed from: _l */
    public long f2542_l;

    public C1943_f(_lv _lvVar, View view, boolean z) {
        this.f2539_i = _lvVar;
        this.f2519_g = z;
        if (_fq.m688_a()) {
            StringBuilder sbM779_a = _ib.m779_a("Loading start, count:");
            sbM779_a.append(f2538_n.incrementAndGet());
            Log.d("Worker", sbM779_a.toString());
        }
        if (view != null) {
            _lvVar.f1832_p = new WeakReference<>(this);
            view.setTag(C1244R.id.fw_doodle_view_tag, _lvVar);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static Object m1186_a(_c2 _c2Var) {
        Iterator it = _bn.f398_d.iterator();
        while (it.hasNext()) {
            Object objMo372_a = ((_a0) it.next()).mo372_a(_c2Var);
            if (objMo372_a != null) {
                return objMo372_a instanceof BitmapDrawable ? ((BitmapDrawable) objMo372_a).getBitmap() : objMo372_a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: _a */
    public static void m1188_a(_lv _lvVar, final Bitmap bitmap, _bz _bzVar) {
        final _b0 _b0VarM912_a = _lvVar.m912_a();
        int iM476_c = 1;
        final boolean z = _lvVar.f1823_g == 2;
        if (!z && _bzVar != null) {
            try {
                iM476_c = _bzVar.m476_c();
            } catch (Throwable unused) {
            }
        }
        final Bitmap.CompressFormat compressFormat = (z || iM476_c == 7 || iM476_c == 9 || iM476_c == 11 || iM476_c == 13 || iM476_c == 2 || iM476_c == 3 || iM476_c == 4 || iM476_c == 5) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG;
        C1941_d.f2524_d.execute(new Runnable() { // from class: cj.mobile.adsdk.lib.doodle._f$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1943_f.m1187_a(_b0VarM912_a, bitmap, compressFormat, z);
            }
        });
    }

    /* JADX INFO: renamed from: _a */
    public final Bitmap m1189_a(C1938_a._a _aVar) {
        Bitmap bitmapDecodeFile;
        try {
            bitmapDecodeFile = Decoder.decodeFile(_aVar.f2505_a, _aVar.f2506_b ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888);
        } catch (Throwable th) {
            _fq.m687_a("Worker", th);
            bitmapDecodeFile = null;
        }
        if (bitmapDecodeFile == null) {
            this.f2541_k = false;
            f2537_m.m1163_a(this.f2539_i.m912_a());
        }
        return bitmapDecodeFile;
    }

    /* JADX WARN: Not initialized variable reg: 9, insn: 0x01bf: IF  (r9 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:135:0x01c6, block:B:133:0x01bf */
    @Override // p007cj.mobile.adsdk.lib.doodle.AbstractC1940_c
    /* JADX INFO: renamed from: _a */
    public final Object mo1178_a() {
        _c2 _c2Var;
        _c2 _c2Var2;
        Object obj;
        boolean z;
        Object objM1186_a;
        long jNanoTime = System.nanoTime();
        _b0 _b0VarM912_a = this.f2539_i.m912_a();
        try {
            try {
                WeakReference<View> weakReference = this.f2539_i.f1831_o;
                if (weakReference != null) {
                    View view = weakReference.get();
                    if (view == null || view.getTag(C1244R.id.fw_doodle_view_tag) != this.f2539_i) {
                        view = null;
                    }
                    if (view == null) {
                        this.f2542_l = (System.nanoTime() - jNanoTime) / C11367C.MICROS_PER_SECOND;
                        return null;
                    }
                }
                Bitmap bitmapM696_a = _g1.m696_a(_b0VarM912_a);
                boolean z2 = true;
                if (bitmapM696_a != null) {
                    this.f2540_j = true;
                    this.f2542_l = (System.nanoTime() - jNanoTime) / C11367C.MICROS_PER_SECOND;
                    return bitmapM696_a;
                }
                _p1 _p1Var = _g1.f1049_d;
                synchronized (_p1Var) {
                    _p1Var.m1081_a();
                    _p1.C1688_a c1688_a = (_p1.C1688_a) _p1Var.f2330_a.get(_b0VarM912_a);
                    obj = c1688_a != null ? c1688_a.get() : null;
                }
                if (obj != null) {
                    this.f2540_j = true;
                    this.f2542_l = (System.nanoTime() - jNanoTime) / C11367C.MICROS_PER_SECOND;
                    return obj;
                }
                _g1.m697_a();
                C1938_a._a _aVarM1168_b = f2537_m.m1168_b(_b0VarM912_a);
                boolean z3 = _aVarM1168_b != null;
                this.f2541_k = z3;
                if (z3) {
                    bitmapM696_a = m1189_a(_aVarM1168_b);
                }
                if (bitmapM696_a == null) {
                    _c2Var = new _c2(this.f2539_i);
                    try {
                        this.f2539_i.getClass();
                        if (bitmapM696_a == null && this.f2539_i.f1824_h && _bn.f398_d != null && (objM1186_a = m1186_a(_c2Var)) != null) {
                            if (!(objM1186_a instanceof Bitmap)) {
                                if (this.f2539_i.f1826_j != 1) {
                                    synchronized (_p1Var) {
                                        try {
                                            _p1Var.m1081_a();
                                            _p1.C1688_a c1688_a2 = (_p1.C1688_a) _p1Var.f2330_a.get(_b0VarM912_a);
                                            if (c1688_a2 == null || c1688_a2.get() != objM1186_a) {
                                                _p1Var.f2330_a.put(_b0VarM912_a, new _p1.C1688_a(_b0VarM912_a, objM1186_a, _p1Var.f2331_b));
                                            }
                                        } finally {
                                        }
                                    }
                                }
                                _ov.m1068_a(_c2Var.f441_d);
                                this.f2542_l = (System.nanoTime() - jNanoTime) / C11367C.MICROS_PER_SECOND;
                                return objM1186_a;
                            }
                            bitmapM696_a = Decoder.handleScaleAndCrop((Bitmap) objM1186_a, this.f2539_i);
                        }
                        if (bitmapM696_a == null) {
                            String str = _bn.f395_a;
                        }
                        if (bitmapM696_a == null) {
                            bitmapM696_a = Decoder.decode(_c2Var.m487_a(), this.f2539_i);
                        }
                    } catch (InterruptedIOException e) {
                        e = e;
                    } catch (Throwable th) {
                        th = th;
                        _bz _bzVar = _c2Var != null ? _c2Var.f441_d : null;
                        if (_bzVar != null && _bzVar.f422_c) {
                            C1939_b.f2511_a.m1163_a(_b0VarM912_a);
                        }
                        _fq.m687_a("Worker", new Exception("Load bitmap failed, path: " + this.f2539_i.f1818_b, th));
                        if (_c2Var != null) {
                            _ov.m1068_a(_c2Var.f441_d);
                        }
                        this.f2542_l = (System.nanoTime() - jNanoTime) / C11367C.MICROS_PER_SECOND;
                        return null;
                    }
                } else {
                    _c2Var = null;
                }
                if (bitmapM696_a != null && !(z = this.f2541_k)) {
                    _lv _lvVar = this.f2539_i;
                    if (!z) {
                        _lvVar.getClass();
                    }
                }
                if (bitmapM696_a != null) {
                    int i = this.f2539_i.f1826_j;
                    if (i != 1) {
                        if (i != 2) {
                            z2 = false;
                        }
                        _g1.m698_a(_b0VarM912_a, bitmapM696_a, z2);
                    }
                    if (!this.f2541_k) {
                        int i2 = this.f2539_i.f1827_k;
                        _ii.m787_a(i2);
                        if (i2 == 4 || i2 == 3) {
                            m1188_a(this.f2539_i, bitmapM696_a, _c2Var != null ? _c2Var.f441_d : null);
                        }
                    }
                }
                if (_c2Var != null) {
                    _ov.m1068_a(_c2Var.f441_d);
                }
                this.f2542_l = (System.nanoTime() - jNanoTime) / C11367C.MICROS_PER_SECOND;
                return bitmapM696_a;
            } catch (Throwable th2) {
                if (_c2Var2 != null) {
                    _ov.m1068_a(_c2Var2.f441_d);
                }
                this.f2542_l = (System.nanoTime() - jNanoTime) / C11367C.MICROS_PER_SECOND;
                throw th2;
            }
        } catch (InterruptedIOException e2) {
            e = e2;
            _c2Var = null;
        } catch (Throwable th3) {
            th = th3;
            _c2Var = null;
        }
        if (_fq.m688_a()) {
            Log.d("Worker", "Interrupted reason: " + e.getClass().getSimpleName());
        }
        if (_c2Var != null) {
            _ov.m1068_a(_c2Var.f441_d);
        }
        this.f2542_l = (System.nanoTime() - jNanoTime) / C11367C.MICROS_PER_SECOND;
        return null;
    }

    @Override // p007cj.mobile.adsdk.lib.doodle.AbstractC1940_c
    /* JADX INFO: renamed from: _b */
    public final void mo1179_b(Object obj) {
        View view;
        if (_fq.m688_a()) {
            Log.d("Worker", "Loading " + DXAtomicFTData.FT_ACTION_FINISH + ", path:" + this.f2539_i.f1818_b + ", time:" + this.f2542_l + "ms, remain:" + f2538_n.decrementAndGet());
        }
        WeakReference<View> weakReference = this.f2539_i.f1831_o;
        if (weakReference == null || (view = weakReference.get()) == null || view.getTag(C1244R.id.fw_doodle_view_tag) != this.f2539_i) {
            view = null;
        }
        if (view != null) {
            view.setTag(C1244R.id.fw_doodle_view_tag, null);
            _bp.m471_c(view);
        }
        try {
            _bp.m469_a(this.f2539_i, view, obj, this.f2540_j);
        } catch (Throwable th) {
            _fq.m687_a("Worker", th);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.doodle.AbstractC1940_c
    /* JADX INFO: renamed from: _c */
    public final void mo1180_c() {
        View view;
        if (_fq.m688_a()) {
            Log.d("Worker", "Loading " + EventBusEnum.ResultType.RESULT_CANCEL + ", path:" + this.f2539_i.f1818_b + ", time:" + this.f2542_l + "ms, remain:" + f2538_n.decrementAndGet());
        }
        WeakReference<View> weakReference = this.f2539_i.f1831_o;
        if (weakReference == null || (view = weakReference.get()) == null || view.getTag(C1244R.id.fw_doodle_view_tag) != this.f2539_i) {
            view = null;
        }
        if (view != null) {
            view.setTag(C1244R.id.fw_doodle_view_tag, null);
            _bp.m471_c(view);
        }
        _lv _lvVar = this.f2539_i;
        _lvVar.f1830_n = null;
        _lvVar.f1831_o = null;
        _lvVar.f1832_p = null;
    }

    /* JADX INFO: renamed from: _d */
    public final _b0 m1190_d() {
        return this.f2539_i.f1818_b.startsWith("http") ? new _b0(this.f2539_i.f1818_b) : this.f2539_i.m912_a();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m1187_a(_b0 _b0Var, Bitmap bitmap, Bitmap.CompressFormat compressFormat, boolean z) {
        boolean z2;
        try {
            C1938_a c1938_a = f2537_m;
            synchronized (c1938_a) {
                if (c1938_a.m1167_a()) {
                    z2 = !c1938_a.f2503_h.containsKey(_b0Var);
                }
            }
            if (z2) {
                String strM1170_c = c1938_a.m1170_c(_b0Var);
                File file = new File(strM1170_c + ".tmp");
                if (!file.isFile()) {
                    File parentFile = file.getParentFile();
                    if (parentFile == null) {
                        return;
                    }
                    if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                        return;
                    }
                    if (!file.createNewFile()) {
                        return;
                    }
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                try {
                    bitmap.compress(compressFormat, compressFormat == Bitmap.CompressFormat.WEBP ? 100 : 95, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    _ov.m1068_a(bufferedOutputStream);
                    File file2 = new File(strM1170_c);
                    if (file2.exists()) {
                        _ov.m1069_a(file2);
                    }
                    if (file.renameTo(file2)) {
                        c1938_a.m1165_a(_b0Var, file2, z);
                    }
                } catch (Throwable th) {
                    _ov.m1068_a(bufferedOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            _fq.m687_a("Worker", th2);
        }
    }
}
