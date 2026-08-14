package com.byazt.p790yj;

import android.graphics.Bitmap;
import com.byazt.p333ds.C7551t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10795n;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.yj.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUX_NONBLOCK_READ, 63})
public class C10910a implements InterfaceC10795n {

    /* JADX INFO: renamed from: a */
    public int f49510a;

    /* JADX INFO: renamed from: t */
    public C7551t<String, Bitmap> f49511t;

    /* JADX INFO: renamed from: vf */
    public int f49512vf;

    public C10910a(int i, int i2) {
        this.f49510a = i;
        this.f49512vf = i2;
        this.f49511t = new C7551t<String, Bitmap>(i) { // from class: com.byazt.yj.a.1
            @Override // com.byazt.p333ds.C7551t
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public int mo32235a(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return C10910a.m53224vf(bitmap);
            }
        };
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo41684vf(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.f49511t.m32238vf(str, bitmap);
        return true;
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Bitmap mo41681vf(String str) {
        return this.f49511t.m32237vf(str);
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf */
    public void mo41682vf() {
        mo41683vf(0.0d);
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo41678a(String str) {
        return this.f49511t.m32237vf(str) != null;
    }

    @Override // com.byazt.p772xn.InterfaceC10806vf
    /* JADX INFO: renamed from: vf */
    public void mo41683vf(double d) {
        this.f49511t.m32240vf((int) (((double) this.f49510a) * d));
    }

    /* JADX INFO: renamed from: vf */
    public static int m53224vf(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
