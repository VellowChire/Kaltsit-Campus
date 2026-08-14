package com.byazt.aka;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p575oy.C9421yz;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.aka.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 524, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C7008z implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public C7001i f28482a = new C7001i();

    /* JADX INFO: renamed from: t */
    public C7007y f28483t;

    /* JADX INFO: renamed from: vf */
    public C9421yz f28484vf;

    public C7008z(C9421yz c9421yz) {
        this.f28484vf = c9421yz;
        this.f28483t = new C7007y(this.f28484vf);
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        if (iIntValue == -99999986) {
            C9421yz c9421yz = this.f28484vf;
            if (c9421yz != null) {
                return c9421yz.values();
            }
        } else if (iIntValue != -999800) {
            if (iIntValue == 8303 || iIntValue == 999801) {
                if (iIntValue == 8303) {
                    C8651a.m40000a("TMe", "initRequestCondition getBridge");
                    return this.f28482a;
                }
                if (this.f28484vf != null) {
                    return this.f28483t;
                }
            }
        } else if (this.f28484vf != null) {
            Context context = (Context) pluginValueSetM33673a.objectValue(-998000, Context.class);
            return new C7003mj(context, this.f28484vf.createLoader(context));
        }
        return null;
    }
}
