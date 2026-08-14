package com.byazt.p652sh;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.CSJAdError;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.sh.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_IGNORE_DIRECTLY_BUFFERING, 16})
public class C9928vf extends CSJAdError {

    /* JADX INFO: renamed from: a */
    public ValueSet f44713a;

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f44714vf;

    public C9928vf(Function<SparseArray<Object>, Object> function) {
        this.f44713a = C7714t.f32900vf;
        function = function == null ? C7714t.f32899t : function;
        this.f44714vf = function;
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -99999986);
        sparseArray.put(-99999985, SparseArray.class);
        Object objApply = function.apply(sparseArray);
        if (objApply instanceof SparseArray) {
            this.f44713a = C7714t.m33660vf((SparseArray<Object>) objApply).m33661a();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.CSJAdError
    public int getCode() {
        return this.f44713a.intValue(263001);
    }

    @Override // com.bytedance.sdk.openadsdk.CSJAdError
    public String getMsg() {
        return this.f44713a.stringValue(263002);
    }
}
