package com.bytedance.sdk.openadsdk.mediation.bridge.init;

import android.util.SparseArray;
import com.byazt.p335du.C7565w;
import com.byazt.p394gp.AbstractC8036vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.bytedance.sdk.openadsdk.mediation.bridge.valueset.MediationInitConfig;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 309, 98, 1047})
public class MediationInitCLassLoader extends AbstractC8036vf {
    @Override // com.byazt.p394gp.AbstractC8036vf
    public SparseArray<Object> get() {
        return null;
    }

    @Override // com.byazt.p394gp.AbstractC8036vf
    public <T> T applyFunction(int i, ValueSet valueSet, Class<T> cls) {
        if (i == 8100) {
            return (T) Boolean.valueOf(m55656vf(valueSet));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0087  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <T> boolean m55656vf(ValueSet valueSet) {
        boolean z;
        Class<?> cls;
        boolean z2;
        MediationInitConfig mediationInitConfigCreate = MediationInitConfig.create(valueSet);
        try {
            try {
                z = true;
                if (mediationInitConfigCreate.isCustom() && mediationInitConfigCreate.getCustomInitConfigValueSet() != null) {
                    try {
                        cls = Class.forName(mediationInitConfigCreate.getCustomInitConfigValueSet().stringValue(8536));
                        z2 = true;
                    } catch (ClassNotFoundException e) {
                        e = e;
                        C7565w.m32366vf(e);
                        if (!z) {
                            C7565w.m32355i(MediationConstant.TAG, "当前接入的ADN-Adapter版本可能不适配，68版本起SDK和所有Adapter都需要升级，请检查接入的版本是否正确");
                        }
                        return false;
                    } catch (NoClassDefFoundError e2) {
                        e = e2;
                        C7565w.m32366vf(e);
                        if (!z) {
                        }
                        return false;
                    }
                } else {
                    String adapterManagerClassName = mediationInitConfigCreate.getAdapterManagerClassName();
                    String aDNName = mediationInitConfigCreate.getADNName();
                    Function<SparseArray<Object>, Object> adapterManager = (adapterManagerClassName == null || aDNName == null || !AdnManagerConfig.initAdnManager(adapterManagerClassName, aDNName)) ? null : AdnManagerConfig.getAdapterManager(aDNName);
                    if (adapterManager != null) {
                        SparseArray<Object> sparseArray = new SparseArray<>();
                        sparseArray.put(-99999987, 10000);
                        sparseArray.put(-99999985, Object.class);
                        m55655vf(adapterManager.apply(sparseArray), valueSet);
                        return true;
                    }
                    cls = Class.forName(mediationInitConfigCreate.getClassName());
                    z2 = false;
                }
            } catch (Throwable th) {
                C7565w.m32366vf(th);
                return false;
            }
            try {
                m55655vf(cls.newInstance(), valueSet);
                return true;
            } catch (ClassNotFoundException | NoClassDefFoundError e3) {
                e = e3;
                z = z2;
                C7565w.m32366vf(e);
                if (!z) {
                }
                return false;
            }
        } catch (ClassNotFoundException | NoClassDefFoundError e4) {
            e = e4;
            z = false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m55655vf(Object obj, ValueSet valueSet) {
        if (obj instanceof Function) {
            Function function = (Function) obj;
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, TTAppContextHolder.getContext());
            sparseArray.put(8424, valueSet == null ? null : valueSet.sparseArray());
            sparseArray.put(-99999987, 8240);
            sparseArray.put(-99999985, Void.class);
            function.apply(sparseArray);
        }
    }
}
