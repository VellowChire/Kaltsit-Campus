package com.byazt.p765xf;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xf.a */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1773, 63})
public class C10695a implements InterfaceC10702vf, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC10702vf f48994a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f48995vf;

    public C10695a(InterfaceC10702vf interfaceC10702vf) {
        this.f48994a = interfaceC10702vf;
    }

    public C10695a(Function function) {
        this.f48995vf = function;
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean alist() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Boolean) this.f48995vf.apply(sparseArray)).booleanValue();
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        switch (((Integer) ((SparseArray) obj).get(0)).intValue()) {
            case 1:
                return Boolean.valueOf(this.f48994a.isCanUseLocation());
            case 2:
                InterfaceC10696dt tTLocation = this.f48994a.getTTLocation();
                return tTLocation != null ? new C10699i(tTLocation) : tTLocation;
            case 3:
                return Boolean.valueOf(this.f48994a.alist());
            case 4:
                return Boolean.valueOf(this.f48994a.isCanUsePhoneState());
            case 5:
                return this.f48994a.getDevImei();
            case 6:
                return Boolean.valueOf(this.f48994a.isCanUseWifiState());
            case 7:
                return this.f48994a.getMacAddress();
            case 8:
                return Boolean.valueOf(this.f48994a.isCanUseWriteExternal());
            case 9:
                return this.f48994a.getDevOaid();
            case 10:
                return Boolean.valueOf(this.f48994a.isCanUseAndroidId());
            case 11:
                InterfaceC10697fo mediationPrivacyConfig = this.f48994a.getMediationPrivacyConfig();
                return mediationPrivacyConfig != null ? new C10705z(mediationPrivacyConfig) : mediationPrivacyConfig;
            case 12:
                return this.f48994a.getAndroidId();
            case 13:
                return Boolean.valueOf(this.f48994a.isCanUsePermissionRecordAudio());
            case 14:
                return this.f48994a.userPrivacyConfig();
            case 15:
                return Boolean.valueOf(this.f48994a.isCanUseMessage());
            default:
                return null;
        }
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public String getAndroidId() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return (String) this.f48995vf.apply(sparseArray);
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public String getDevImei() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (String) this.f48995vf.apply(sparseArray);
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public String getDevOaid() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return (String) this.f48995vf.apply(sparseArray);
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public String getMacAddress() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return (String) this.f48995vf.apply(sparseArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // com.byazt.p765xf.InterfaceC10702vf
    public InterfaceC10697fo getMediationPrivacyConfig() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        ?? Apply = this.f48995vf.apply(sparseArray);
        ?? c10705z = Apply;
        if (Apply != 0) {
            c10705z = new C10705z((Function) Apply);
        }
        return (InterfaceC10697fo) c10705z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // com.byazt.p765xf.InterfaceC10702vf
    public InterfaceC10696dt getTTLocation() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        ?? Apply = this.f48995vf.apply(sparseArray);
        ?? c10699i = Apply;
        if (Apply != 0) {
            c10699i = new C10699i((Function) Apply);
        }
        return (InterfaceC10696dt) c10699i;
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUseAndroidId() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        return ((Boolean) this.f48995vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUseLocation() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Boolean) this.f48995vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUseMessage() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        return ((Boolean) this.f48995vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUsePermissionRecordAudio() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        return ((Boolean) this.f48995vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUsePhoneState() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return ((Boolean) this.f48995vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUseWifiState() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return ((Boolean) this.f48995vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public boolean isCanUseWriteExternal() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return ((Boolean) this.f48995vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p765xf.InterfaceC10702vf
    public Map userPrivacyConfig() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        return (Map) this.f48995vf.apply(sparseArray);
    }
}
