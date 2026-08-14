package com.byazt.p467jr;

import android.util.SparseArray;
import com.byazt.p523mj.AbstractC8949a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.jr.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 509, 15})
public abstract class AbstractC8562t extends AbstractC10288t {

    /* JADX INFO: renamed from: g */
    public Function<SparseArray<Object>, Object> f37719g;

    /* JADX INFO: renamed from: y */
    public AbstractC8949a f37720y;

    @Override // com.byazt.p709ux.AbstractC10288t
    public boolean hasDestroyed() {
        return false;
    }

    public AbstractC8562t(AbstractC8949a abstractC8949a, Function<SparseArray<Object>, Object> function) {
        this.f37720y = abstractC8949a;
        this.f37719g = function;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public Integer isReadyStatus() {
        AbstractC8949a abstractC8949a = this.f37720y;
        if (abstractC8949a != null) {
            return abstractC8949a.isReadyStatus();
        }
        return super.isReadyStatus();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void onResume() {
        super.onResume();
        AbstractC8949a abstractC8949a = this.f37720y;
        if (abstractC8949a != null) {
            abstractC8949a.onResume();
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void onPause() {
        super.onPause();
        AbstractC8949a abstractC8949a = this.f37720y;
        if (abstractC8949a != null) {
            abstractC8949a.onPause();
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void onDestroy() {
        super.onDestroy();
        AbstractC8949a abstractC8949a = this.f37720y;
        if (abstractC8949a != null) {
            abstractC8949a.onDestroy();
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void bidLoseNotify(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        int i = 10001;
        try {
            Object obj = map.get("bidding_lose_reason_NUM");
            int iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
            if (iIntValue > 0) {
                i = iIntValue;
            }
        } catch (Exception unused) {
        }
        receiveBidResult(false, -1.0d, i, null);
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void bidWinNotify(Map<String, Object> map) {
        receiveBidResult(true, getCpm(), -1, null);
    }

    public void receiveBidResult(boolean z, double d, int i, Map<String, Object> map) {
        AbstractC8949a abstractC8949a = this.f37720y;
        if (abstractC8949a != null) {
            abstractC8949a.receiveBidResult(z, d, i, map);
        }
    }
}
