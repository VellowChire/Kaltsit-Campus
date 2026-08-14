package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rp.w */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 80})
public class C9828w implements InterfaceC9809i.vf, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9809i.vf f44098a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44099vf;

    public C9828w(InterfaceC9809i.vf vfVar) {
        this.f44098a = vfVar;
    }

    public C9828w(Function function) {
        this.f44099vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        this.f44098a.reportSensorData((JSONObject) sparseArray.get(1));
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9809i.vf
    public void reportSensorData(JSONObject jSONObject) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, jSONObject);
        this.f44099vf.apply(sparseArray);
    }
}
