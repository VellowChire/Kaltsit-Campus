package com.byazt.p562oh;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;

/* JADX INFO: renamed from: com.byazt.oh.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1166, 63})
public class C9288a {

    /* JADX INFO: renamed from: a */
    public int f41210a;

    /* JADX INFO: renamed from: dt */
    public PluginValueSet f41211dt;

    /* JADX INFO: renamed from: t */
    public String f41212t;

    /* JADX INFO: renamed from: vf */
    public boolean f41213vf;

    public C9288a(SparseArray<Object> sparseArray) {
        if (sparseArray != null) {
            PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
            this.f41213vf = pluginValueSetM33673a.booleanValue(-999903);
            this.f41210a = pluginValueSetM33673a.intValue(-999900);
            this.f41212t = pluginValueSetM33673a.stringValue(-999901);
            this.f41211dt = C7715vf.m33671vf((SparseArray<Object>) pluginValueSetM33673a.objectValue(-999902, SparseArray.class)).m33673a();
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m43884vf() {
        return this.f41213vf;
    }

    /* JADX INFO: renamed from: a */
    public int m43881a() {
        return this.f41210a;
    }

    /* JADX INFO: renamed from: t */
    public String m43883t() {
        return this.f41212t;
    }

    /* JADX INFO: renamed from: dt */
    public PluginValueSet m43882dt() {
        return this.f41211dt;
    }
}
