package com.bytedance.sdk.openadsdk.mediation.bridge.valueset;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p394gp.C8035a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 309, 1488, 2110})
public class MediationLoaderConfig {

    /* JADX INFO: renamed from: vf */
    private ValueSet f52394vf;

    private MediationLoaderConfig(ValueSet valueSet) {
        if (valueSet != null) {
            SparseArray sparseArray = (SparseArray) valueSet.objectValue(8424, SparseArray.class);
            ValueSet valueSetM33661a = (sparseArray == null || sparseArray.size() <= 0) ? null : C7714t.m33660vf((SparseArray<Object>) sparseArray).m33661a();
            if (valueSetM33661a != null) {
                this.f52394vf = valueSetM33661a;
            } else {
                this.f52394vf = valueSet;
            }
        }
    }

    public static MediationLoaderConfig create(ValueSet valueSet) {
        return new MediationLoaderConfig(valueSet);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m55662vf() {
        ValueSet valueSet = this.f52394vf;
        return (valueSet == null || valueSet.isEmpty()) ? false : true;
    }

    public int getAdType() {
        if (m55662vf()) {
            return this.f52394vf.intValue(AVMDLDataLoader.KeyIsLiveMaxTrySwitchP2pTimes);
        }
        return 0;
    }

    public String getADNName() {
        return m55662vf() ? this.f52394vf.stringValue(8003) : "";
    }

    public String getClassName() {
        return m55662vf() ? this.f52394vf.stringValue(AVMDLDataLoader.KeyIsLiveMobileUploadAllow) : "";
    }

    public ValueSet getAdSlotValueSet() {
        if (m55662vf()) {
            return C7714t.m33660vf((SparseArray<Object>) this.f52394vf.objectValue(8548, SparseArray.class)).m33661a();
        }
        return null;
    }

    public Context getContext() {
        if (m55662vf()) {
            return (Context) this.f52394vf.objectValue(AVMDLDataLoader.KeyIsLiveWaitP2pReadyThreshold, Context.class);
        }
        return null;
    }

    public ValueSet getMediationCustomServiceConfigValue() {
        if (m55662vf()) {
            return C7714t.m33660vf((SparseArray<Object>) this.f52394vf.objectValue(8546, SparseArray.class)).m33661a();
        }
        return null;
    }

    public Function<SparseArray<Object>, Object> getGMCustomAdLoader() {
        if (m55662vf()) {
            return C8035a.covertToFunction(this.f52394vf.objectValue(AVMDLDataLoader.KeyIsLiveMobileDownloadAllow, Object.class));
        }
        return null;
    }

    public int getManagerLoaderType() {
        if (m55662vf()) {
            return this.f52394vf.intValue(8561);
        }
        return 0;
    }
}
