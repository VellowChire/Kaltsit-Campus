package com.byazt.p481ki;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ki.dt */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, 71})
public class C8617dt implements InterfaceC8624t, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC8624t f38231a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f38232vf;

    public C8617dt(InterfaceC8624t interfaceC8624t) {
        this.f38231a = interfaceC8624t;
    }

    public C8617dt(Function function) {
        this.f38232vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f38231a != null ? this.f38231a : this.f38232vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f38231a = null;
            this.f38232vf = function;
        }
        return null;
    }

    @Override // com.byazt.p481ki.InterfaceC8624t
    public void init(Context context, Function function) {
        if (this.f38231a != null) {
            this.f38231a.init(context, function);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, context);
        sparseArray.put(2, function);
        this.f38232vf.apply(sparseArray);
    }

    @Override // com.byazt.p481ki.InterfaceC8624t
    public boolean isPitayaEnvAvailable() {
        if (this.f38231a != null) {
            return this.f38231a.isPitayaEnvAvailable();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Boolean) this.f38232vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p481ki.InterfaceC8624t
    public boolean isPitayaInitSuccess() {
        if (this.f38231a != null) {
            return this.f38231a.isPitayaInitSuccess();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Boolean) this.f38232vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p481ki.InterfaceC8624t
    public void onAppLogEvent(String str, JSONObject jSONObject) {
        if (this.f38231a != null) {
            this.f38231a.onAppLogEvent(str, jSONObject);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, str);
        sparseArray.put(2, jSONObject);
        this.f38232vf.apply(sparseArray);
    }

    @Override // com.byazt.p481ki.InterfaceC8624t
    public void queryPackage(String str, Function function) {
        if (this.f38231a != null) {
            this.f38231a.queryPackage(str, function);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, str);
        sparseArray.put(2, function);
        this.f38232vf.apply(sparseArray);
    }

    @Override // com.byazt.p481ki.InterfaceC8624t
    public void runTask(String str, JSONObject jSONObject, Function function) {
        if (this.f38231a != null) {
            this.f38231a.runTask(str, jSONObject, function);
            return;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, str);
        sparseArray.put(2, jSONObject);
        sparseArray.put(3, function);
        this.f38232vf.apply(sparseArray);
    }
}
