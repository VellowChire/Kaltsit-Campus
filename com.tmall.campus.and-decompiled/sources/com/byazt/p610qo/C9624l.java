package com.byazt.p610qo;

import android.util.Pair;
import android.util.SparseArray;
import com.byazt.p520mg.C8931t;
import com.byazt.p634rp.InterfaceC9823s;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qo.l */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1422, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C9624l implements InterfaceC9823s, Function {

    /* JADX INFO: renamed from: vf */
    public HashMap<String, AtomicReference<Object>> f43231vf = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public InterfaceC9823s f43230a = new C8931t();

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -3) {
            ats_setAtsField((SparseArray) sparseArray.get(1));
            return null;
        }
        if (iIntValue == -2) {
            return ats_getAtsField();
        }
        if (iIntValue == 1) {
            return get((String) sparseArray.get(1));
        }
        if (iIntValue == 2) {
            return Integer.valueOf(getInt((String) sparseArray.get(1)));
        }
        if (iIntValue == 3) {
            return Long.valueOf(getLong((String) sparseArray.get(1)));
        }
        if (iIntValue == 4) {
            return Boolean.valueOf(getBoolean((String) sparseArray.get(1)));
        }
        if (iIntValue != 5) {
            return null;
        }
        set((String) sparseArray.get(1), (String) sparseArray.get(2));
        return null;
    }

    public SparseArray ats_getAtsField() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(1, this.f43231vf);
        return sparseArray;
    }

    public void ats_setAtsField(SparseArray sparseArray) {
        Object obj = sparseArray.get(1);
        if (obj != null) {
            this.f43231vf = (HashMap) obj;
        }
    }

    public void release() {
    }

    /* JADX INFO: renamed from: vf */
    private Pair<AtomicReference<Object>, Boolean> m46093vf(String str) {
        AtomicReference<Object> atomicReference = this.f43231vf.get(str);
        if (atomicReference == null) {
            AtomicReference<Object> atomicReference2 = new AtomicReference<>();
            this.f43231vf.put(str, atomicReference2);
            return new Pair<>(atomicReference2, Boolean.TRUE);
        }
        return new Pair<>(atomicReference, Boolean.FALSE);
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public String get(String str) {
        Pair<AtomicReference<Object>, Boolean> pairM46093vf = m46093vf(str);
        if (((Boolean) pairM46093vf.second).booleanValue()) {
            ((AtomicReference) pairM46093vf.first).set(this.f43230a.get(str));
        }
        Object obj = ((AtomicReference) pairM46093vf.first).get();
        if (obj != null) {
            return obj.toString();
        }
        return "";
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public int getInt(String str) {
        Pair<AtomicReference<Object>, Boolean> pairM46093vf = m46093vf(str);
        if (((Boolean) pairM46093vf.second).booleanValue()) {
            ((AtomicReference) pairM46093vf.first).set(Integer.valueOf(this.f43230a.getInt(str)));
        }
        Object obj = ((AtomicReference) pairM46093vf.first).get();
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public long getLong(String str) {
        Pair<AtomicReference<Object>, Boolean> pairM46093vf = m46093vf(str);
        if (((Boolean) pairM46093vf.second).booleanValue()) {
            ((AtomicReference) pairM46093vf.first).set(Long.valueOf(this.f43230a.getLong(str)));
        }
        Object obj = ((AtomicReference) pairM46093vf.first).get();
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        return 0L;
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public boolean getBoolean(String str) {
        Pair<AtomicReference<Object>, Boolean> pairM46093vf = m46093vf(str);
        if (((Boolean) pairM46093vf.second).booleanValue()) {
            ((AtomicReference) pairM46093vf.first).set(Boolean.valueOf(this.f43230a.getBoolean(str)));
        }
        Object obj = ((AtomicReference) pairM46093vf.first).get();
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public void set(String str, String str2) {
        this.f43230a.set(str, str2);
    }
}
