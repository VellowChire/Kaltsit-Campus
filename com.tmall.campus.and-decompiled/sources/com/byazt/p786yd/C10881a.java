package com.byazt.p786yd;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.fim.C7773a;
import com.byazt.fim.C7776t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p801yy.C11025t;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.yd.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1375, 63})
public class C10881a {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f49479vf;

    public C10881a(Function<SparseArray<Object>, Object> function) {
        this.f49479vf = function == null ? C7715vf.f32906a : function;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m53092vf() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266001);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.f49479vf.apply(sparseArray)).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public boolean m53081a() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266002);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.f49479vf.apply(sparseArray)).booleanValue();
    }

    /* JADX INFO: renamed from: t */
    public boolean m53091t() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266003);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.f49479vf.apply(sparseArray)).booleanValue();
    }

    /* JADX INFO: renamed from: dt */
    public float m53082dt() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266004);
        sparseArray.put(-99999985, Float.TYPE);
        return ((Float) this.f49479vf.apply(sparseArray)).floatValue();
    }

    /* JADX INFO: renamed from: i */
    public boolean m53086i() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266005);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.f49479vf.apply(sparseArray)).booleanValue();
    }

    /* JADX INFO: renamed from: w */
    public Map<String, Object> m53093w() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266006);
        sparseArray.put(-99999985, Map.class);
        return (Map) this.f49479vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: mj */
    public boolean m53090mj() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266007);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.f49479vf.apply(sparseArray)).booleanValue();
    }

    /* JADX INFO: renamed from: y */
    public String m53094y() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266008);
        sparseArray.put(-99999985, String.class);
        return (String) this.f49479vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: g */
    public boolean m53084g() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266009);
        sparseArray.put(-99999985, Boolean.TYPE);
        return ((Boolean) this.f49479vf.apply(sparseArray)).booleanValue();
    }

    /* JADX INFO: renamed from: fo */
    public C7773a m53083fo() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266101);
        sparseArray.put(-99999985, Object.class);
        Object objApply = this.f49479vf.apply(sparseArray);
        if (objApply instanceof Function) {
            return new C7773a((Function) objApply);
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public float m53095z() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266010);
        sparseArray.put(-99999985, Float.TYPE);
        return ((Float) this.f49479vf.apply(sparseArray)).floatValue();
    }

    /* JADX INFO: renamed from: l */
    public float m53088l() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266011);
        sparseArray.put(-99999985, Float.TYPE);
        return ((Float) this.f49479vf.apply(sparseArray)).floatValue();
    }

    /* JADX INFO: renamed from: ju */
    public C7776t m53087ju() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266102);
        sparseArray.put(-99999985, Object.class);
        return new C7776t(C11025t.m53818vf(this.f49479vf.apply(sparseArray)));
    }

    /* JADX INFO: renamed from: h */
    public String m53085h() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266103);
        sparseArray.put(-99999985, String.class);
        return (String) this.f49479vf.apply(sparseArray);
    }

    /* JADX INFO: renamed from: lg */
    public int m53089lg() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 266104);
        sparseArray.put(-99999985, Integer.TYPE);
        return ((Integer) this.f49479vf.apply(sparseArray)).intValue();
    }
}
