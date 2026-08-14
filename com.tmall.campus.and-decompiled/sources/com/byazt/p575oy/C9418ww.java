package com.byazt.p575oy;

import android.os.Bundle;
import android.util.SparseArray;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9806g;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.oy.ww */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 30})
public class C9418ww implements Function {

    /* JADX INFO: renamed from: vf */
    public static volatile C9418ww f42010vf;

    private C9418ww() {
    }

    public static C9418ww instance() {
        if (f42010vf == null) {
            synchronized (C9418ww.class) {
                try {
                    if (f42010vf == null) {
                        f42010vf = new C9418ww();
                    }
                } finally {
                }
            }
        }
        return f42010vf;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        if (!(obj instanceof SparseArray)) {
            return null;
        }
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(-99999987)).intValue() != 1) {
            return null;
        }
        Bundle bundle = (Bundle) sparseArray.get(0);
        InterfaceC9806g interfaceC9806g = (InterfaceC9806g) C9619dt.getService("boost");
        if (interfaceC9806g != null) {
            return interfaceC9806g.getInitialInstance(bundle);
        }
        return null;
    }
}
