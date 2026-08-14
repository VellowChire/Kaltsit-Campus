package com.byazt.p394gp;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.Bridge;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.gp.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1156, 63})
public class C8035a extends AbstractC8036vf {

    /* JADX INFO: renamed from: vf */
    private final Bridge f34739vf;

    public C8035a(Bridge bridge) {
        this.f34739vf = bridge == null ? C7714t.f32898a : bridge;
    }

    public Bridge getBridge() {
        return this.f34739vf;
    }

    @Override // com.byazt.p394gp.AbstractC8036vf
    public <T> T applyFunction(int i, ValueSet valueSet, Class<T> cls) {
        return (T) this.f34739vf.call(i, valueSet, cls);
    }

    public static Function<SparseArray<Object>, Object> covertToFunction(Object obj) {
        if (obj instanceof Function) {
            return (Function) obj;
        }
        if (obj instanceof Bridge) {
            return new C8035a((Bridge) obj);
        }
        return null;
    }

    @Override // com.byazt.p394gp.AbstractC8036vf
    public SparseArray<Object> get() {
        if (this.f34739vf.values() == null) {
            return null;
        }
        SparseArray<Object> sparseArray = this.f34739vf.values().sparseArray();
        return sparseArray == null ? new SparseArray<>() : sparseArray;
    }
}
