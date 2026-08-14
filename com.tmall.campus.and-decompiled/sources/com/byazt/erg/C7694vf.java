package com.byazt.erg;

import com.byazt.p575oy.C9414td;
import com.byazt.p610qo.C9619dt;
import com.byazt.p610qo.C9620fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.erg.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 972, 16})
public class C7694vf {
    public C7694vf(PluginValueSet pluginValueSet) {
        if (C9414td.f41934t) {
            C9619dt.getInstance().setListener(C9620fo.f43219vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, Object> m33338vf() {
        if (C9414td.f41929dt >= 7500) {
            return null;
        }
        return C9620fo.f43219vf.m46085vf();
    }
}
