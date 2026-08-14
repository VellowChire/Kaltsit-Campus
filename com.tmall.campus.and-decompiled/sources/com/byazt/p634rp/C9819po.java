package com.byazt.p634rp;

import android.os.Message;
import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.po */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, 1459})
public class C9819po implements InterfaceC9804fj.vf, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9804fj.vf f44092a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44093vf;

    public C9819po(InterfaceC9804fj.vf vfVar) {
        this.f44092a = vfVar;
    }

    public C9819po(Function function) {
        this.f44093vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        this.f44092a.handleMsg((Message) sparseArray.get(1));
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, message);
        this.f44093vf.apply(sparseArray);
    }
}
