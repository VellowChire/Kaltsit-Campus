package com.byazt.p364fe;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p423hv.C8168a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.fe.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 508, 71})
public class C7763dt {
    public final PluginValueSet pluginValueSet;

    public C7763dt(SparseArray<Object> sparseArray) {
        this.pluginValueSet = C7715vf.m33671vf(sparseArray).m33673a();
    }

    public boolean isCanUseLocation() {
        return this.pluginValueSet.booleanValue(262101);
    }

    public C7764t getTTLocation() {
        SparseArray sparseArray = (SparseArray) this.pluginValueSet.objectValue(262102, SparseArray.class);
        if (sparseArray != null) {
            return new C7764t(sparseArray);
        }
        return null;
    }

    public boolean alist() {
        return this.pluginValueSet.booleanValue(262103);
    }

    public boolean isCanUsePhoneState() {
        return this.pluginValueSet.booleanValue(262104);
    }

    public String getDevImei() {
        return (String) this.pluginValueSet.objectValue(262105, String.class);
    }

    public boolean isCanUseWifiState() {
        return this.pluginValueSet.booleanValue(262106);
    }

    public String getMacAddress() {
        return (String) this.pluginValueSet.objectValue(262107, String.class);
    }

    public boolean isCanUseWriteExternal() {
        return this.pluginValueSet.booleanValue(262108);
    }

    public String getDevOaid() {
        return (String) this.pluginValueSet.objectValue(262109, String.class);
    }

    public boolean isCanUseAndroidId() {
        return this.pluginValueSet.booleanValue(262110);
    }

    public C8168a getMediationPrivacyConfig() {
        SparseArray sparseArray = (SparseArray) this.pluginValueSet.objectValue(262113, SparseArray.class);
        if (sparseArray != null) {
            return new C8168a(sparseArray);
        }
        return null;
    }

    public String getAndroidId() {
        return (String) this.pluginValueSet.objectValue(262112, String.class);
    }

    public boolean isCanUsePermissionRecordAudio() {
        return this.pluginValueSet.booleanValue(262111);
    }

    public Map<String, Object> userPrivacyConfig() {
        return (Map) this.pluginValueSet.objectValue(262119, Map.class);
    }

    public boolean isCanUseMessage() {
        return this.pluginValueSet.booleanValue(262120);
    }

    /* JADX INFO: renamed from: com.byazt.fe.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 508, 111})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public final C7715vf f33153vf = C7715vf.m33669vf();

        /* JADX INFO: renamed from: vf */
        public vf m34156vf(boolean z) {
            this.f33153vf.m33679vf(262101, z);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34154vf(C7764t c7764t) {
            this.f33153vf.m33677vf(262102, c7764t);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m34147a(boolean z) {
            this.f33153vf.m33679vf(262103, z);
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m34153t(boolean z) {
            this.f33153vf.m33679vf(262104, z);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34155vf(String str) {
            this.f33153vf.m33678vf(262105, str);
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m34149dt(boolean z) {
            this.f33153vf.m33679vf(262106, z);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m34146a(String str) {
            this.f33153vf.m33678vf(262107, str);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m34150i(boolean z) {
            this.f33153vf.m33679vf(262108, z);
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m34152t(String str) {
            this.f33153vf.m33678vf(262109, str);
            return this;
        }

        /* JADX INFO: renamed from: w */
        public vf m34158w(boolean z) {
            this.f33153vf.m33679vf(262110, z);
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m34148dt(String str) {
            this.f33153vf.m33678vf(262112, str);
            return this;
        }

        /* JADX INFO: renamed from: mj */
        public vf m34151mj(boolean z) {
            this.f33153vf.m33679vf(262111, z);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C7763dt m34157vf() {
            return new C7763dt(this.f33153vf.m33673a().sparseArray());
        }
    }

    public boolean isDefaultController() {
        return this.pluginValueSet.booleanValue(262121);
    }
}
