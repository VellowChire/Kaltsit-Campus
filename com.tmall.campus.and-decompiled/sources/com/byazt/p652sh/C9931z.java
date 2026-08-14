package com.byazt.p652sh;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTImage;
import com.taobao.android.dinamicx.DXError;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.sh.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_IGNORE_DIRECTLY_BUFFERING, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C9931z extends TTImage {

    /* JADX INFO: renamed from: a */
    public ValueSet f44719a;

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f44720vf;

    public C9931z(Function<SparseArray<Object>, Object> function) {
        this.f44719a = C7714t.f32900vf;
        function = function == null ? C7714t.f32899t : function;
        this.f44720vf = function;
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -99999986);
        sparseArray.put(-99999985, SparseArray.class);
        Object objApply = function.apply(sparseArray);
        if (objApply instanceof SparseArray) {
            this.f44719a = C7714t.m33660vf((SparseArray<Object>) objApply).m33661a();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTImage
    public int getHeight() {
        return this.f44719a.intValue(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_ON_BINDHOLDER);
    }

    @Override // com.bytedance.sdk.openadsdk.TTImage
    public int getWidth() {
        return this.f44719a.intValue(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_ON_BEFORE_DATA);
    }

    @Override // com.bytedance.sdk.openadsdk.TTImage
    public String getImageUrl() {
        return this.f44719a.stringValue(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230003);
    }

    @Override // com.bytedance.sdk.openadsdk.TTImage
    public double getDuration() {
        return this.f44719a.doubleValue(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230004);
    }

    @Override // com.bytedance.sdk.openadsdk.TTImage
    public boolean isValid() {
        return this.f44719a.booleanValue(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230005);
    }
}
