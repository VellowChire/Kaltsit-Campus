package com.byazt.p581pe;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.pe.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TypedValues.PositionType.TYPE_PERCENT_Y, 63})
public class C9447a {

    /* JADX INFO: renamed from: vf */
    public Map<EnumC9451t, List<InterfaceC9452vf>> f42122vf = new HashMap();

    /* JADX INFO: renamed from: a */
    public Map<String, String> f42117a = new HashMap();

    /* JADX INFO: renamed from: t */
    public final List<Object> f42121t = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: dt */
    public final List<Object> f42118dt = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: i */
    public final List<Object> f42119i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: w */
    public final List<Object> f42123w = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: mj */
    public InterfaceC9453w f42120mj = null;

    @Nullable
    /* JADX INFO: renamed from: vf */
    public List<InterfaceC9452vf> m45103vf(EnumC9451t enumC9451t) {
        return this.f42122vf.get(enumC9451t);
    }

    /* JADX INFO: renamed from: vf */
    public void m45106vf(Map<? extends String, ? extends String> map) {
        this.f42117a.putAll(map);
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, String> m45104vf() {
        return this.f42117a;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public List<Object> m45100a() {
        return this.f42118dt;
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public List<Object> m45102t() {
        return this.f42123w;
    }

    /* JADX INFO: renamed from: vf */
    public void m45105vf(InterfaceC9453w interfaceC9453w) {
        this.f42120mj = interfaceC9453w;
    }

    @Nullable
    /* JADX INFO: renamed from: dt */
    public InterfaceC9453w m45101dt() {
        return this.f42120mj;
    }
}
