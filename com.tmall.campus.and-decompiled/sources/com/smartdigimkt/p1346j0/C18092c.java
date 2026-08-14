package com.smartdigimkt.p1346j0;

import com.smartdigimkt.p1352k0.C18132m;
import com.smartdigimkt.p1352k0.C18135p;
import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: com.smartdigimkt.j0.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18092c implements InterfaceC18095f {

    /* JADX INFO: renamed from: a */
    public static final Constructor f67119a;

    static {
        Constructor constructor = null;
        try {
            constructor = Class.forName("com.smartdigimkt.sdk.basead.exoplayer.ext.flac.FlacExtractor").asSubclass(InterfaceC18093d.class).getConstructor(null);
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        f67119a = constructor;
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18095f
    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceC18093d[] mo77187a() {
        InterfaceC18093d[] interfaceC18093dArr;
        Constructor constructor = f67119a;
        interfaceC18093dArr = new InterfaceC18093d[constructor == null ? 2 : 3];
        interfaceC18093dArr[0] = new C18132m();
        interfaceC18093dArr[1] = new C18135p();
        if (constructor != null) {
            try {
                interfaceC18093dArr[2] = (InterfaceC18093d) constructor.newInstance(null);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
            }
        }
        return interfaceC18093dArr;
    }
}
