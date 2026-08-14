package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rp.mj */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 120})
public class C9815mj implements InterfaceC9809i.a, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9809i.a f44090a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44091vf;

    public C9815mj(InterfaceC9809i.a aVar) {
        this.f44090a = aVar;
    }

    public C9815mj(Function function) {
        this.f44091vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == 1) {
            this.f44090a.setCryptInitStatus(((Long) sparseArray.get(1)).longValue(), ((Boolean) sparseArray.get(2)).booleanValue());
            return null;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return null;
            }
            return Long.valueOf(this.f44090a.getArmorFlags());
        }
        this.f44090a.reportSoftDecData((String) sparseArray.get(1), (JSONObject) sparseArray.get(2));
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9809i.a
    public long getArmorFlags() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Long) this.f44091vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9809i.a
    public void reportSoftDecData(String str, JSONObject jSONObject) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        sparseArray.put(2, jSONObject);
        this.f44091vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9809i.a
    public void setCryptInitStatus(long j, boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, Long.valueOf(j));
        sparseArray.put(2, Boolean.valueOf(z));
        this.f44091vf.apply(sparseArray);
    }
}
