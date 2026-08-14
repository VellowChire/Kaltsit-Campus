package com.byazt.p463jn;

import android.content.Context;
import com.byazt.aka.C6997a;
import com.byazt.aka.DispatchAdSdkInitializerHolder;
import com.byazt.p291bw.C7303vf;
import com.byazt.p332dr.AbstractC7546a;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p575oy.C9404mg;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.jn.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 76, 63})
public abstract class AbstractC8530a extends AbstractC7546a {
    public static final String VERSION_00 = "0.0";

    public AbstractC8530a(InterfaceC8867a interfaceC8867a) {
        super(interfaceC8867a);
    }

    public C9404mg getPluginCSJLoader(Context context) {
        C9404mg csjLoader = DispatchAdSdkInitializerHolder.getCsjLoader(context);
        if (csjLoader == null) {
            notifyLoadFail(new C7303vf("ClassCastException：load ad fail loader is null"));
        }
        return csjLoader;
    }

    @Override // com.byazt.p511lx.InterfaceC8873vf
    public String getSdkVersion(String str) {
        try {
            return C6997a.m26888t();
        } catch (Exception unused) {
            return "0.0";
        }
    }
}
