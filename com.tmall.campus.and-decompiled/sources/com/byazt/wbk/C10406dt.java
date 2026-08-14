package com.byazt.wbk;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.wbk.dt */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 725, 71})
public class C10406dt implements InterfaceC10408t, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10408t f47328a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f47329vf;

    public C10406dt(InterfaceC10408t interfaceC10408t) {
        this.f47328a = interfaceC10408t;
    }

    public C10406dt(Function function) {
        this.f47329vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                return this.f47328a.getInitBridge();
            case 2:
                return this.f47328a.getClassName();
            case 3:
                return this.f47328a.getAdnVersionListKey();
            case 4:
                return this.f47328a.getAdnVersion();
            case 5:
                this.f47328a.saveManager((Function) sparseArray.get(1));
                return null;
            case 6:
                return this.f47328a.getManager();
            case 7:
                this.f47328a.saveUnSupportVersion((String) sparseArray.get(1));
                return null;
            case 8:
                return this.f47328a.getUnSupportVersion();
            case 9:
                return this.f47328a.getAdnName();
            default:
                return null;
        }
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public String getAdnName() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return (String) this.f47329vf.apply(sparseArray);
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public String getAdnVersion() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return (String) this.f47329vf.apply(sparseArray);
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public String getAdnVersionListKey() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return (String) this.f47329vf.apply(sparseArray);
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public String getClassName() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.f47329vf.apply(sparseArray);
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public Function getInitBridge() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (Function) this.f47329vf.apply(sparseArray);
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public Function getManager() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return (Function) this.f47329vf.apply(sparseArray);
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public String getUnSupportVersion() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return (String) this.f47329vf.apply(sparseArray);
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public void saveManager(Function function) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, function);
        this.f47329vf.apply(sparseArray);
    }

    @Override // com.byazt.wbk.InterfaceC10408t
    public void saveUnSupportVersion(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        sparseArray.put(1, str);
        this.f47329vf.apply(sparseArray);
    }
}
