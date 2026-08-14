package com.byazt.p611qp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qp.a */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1059, 63})
public class C9633a implements InterfaceC9643vf, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9643vf f43271a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f43272vf;

    public C9633a(InterfaceC9643vf interfaceC9643vf) {
        this.f43271a = interfaceC9643vf;
    }

    public C9633a(Function function) {
        this.f43272vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                this.f43271a.setRootDir((String) sparseArray.get(1));
                return null;
            case 2:
                return this.f43271a.getRewardFullCacheDir();
            case 3:
                return this.f43271a.getBrandCacheDir();
            case 4:
                return this.f43271a.getSplashCacheDir();
            case 5:
                return this.f43271a.getOtherCacheDir();
            case 6:
                this.f43271a.clearCache();
                return null;
            case 7:
                Object c9637h = sparseArray.get(1);
                if (c9637h != null) {
                    c9637h = new C9637h((Function) c9637h);
                }
                return Boolean.valueOf(this.f43271a.isVideoCached((InterfaceC9639ju) c9637h));
            case 8:
                Object c9637h2 = sparseArray.get(1);
                if (c9637h2 != null) {
                    c9637h2 = new C9637h((Function) c9637h2);
                }
                return Long.valueOf(this.f43271a.getCachedSize((InterfaceC9639ju) c9637h2));
            default:
                return null;
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public void clearCache() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        this.f43272vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public String getBrandCacheDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return (String) this.f43272vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public long getCachedSize(InterfaceC9639ju interfaceC9639ju) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        if (interfaceC9639ju != null) {
            interfaceC9639ju = new C9637h(interfaceC9639ju);
        }
        sparseArray.put(1, interfaceC9639ju);
        return ((Long) this.f43272vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public String getOtherCacheDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (String) this.f43272vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public String getRewardFullCacheDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.f43272vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public String getSplashCacheDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return (String) this.f43272vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public boolean isVideoCached(InterfaceC9639ju interfaceC9639ju) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        if (interfaceC9639ju != null) {
            interfaceC9639ju = new C9637h(interfaceC9639ju);
        }
        sparseArray.put(1, interfaceC9639ju);
        return ((Boolean) this.f43272vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public void setRootDir(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        this.f43272vf.apply(sparseArray);
    }
}
