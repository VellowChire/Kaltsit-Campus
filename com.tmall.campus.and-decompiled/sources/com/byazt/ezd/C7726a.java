package com.byazt.ezd;

import android.graphics.Bitmap;
import com.byazt.p505ln.C8809dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ezd.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT, 63})
public class C7726a {

    /* JADX INFO: renamed from: a */
    public byte[] f32973a;

    /* JADX INFO: renamed from: dt */
    public List<Object> f32974dt;

    /* JADX INFO: renamed from: i */
    public Map<String, String> f32975i;

    /* JADX INFO: renamed from: t */
    public Bitmap f32976t;

    /* JADX INFO: renamed from: vf */
    public int f32977vf;

    public C7726a(byte[] bArr, int i) {
        this.f32976t = null;
        this.f32974dt = null;
        this.f32975i = null;
        this.f32973a = bArr;
        this.f32977vf = i;
    }

    public C7726a(Bitmap bitmap, int i) {
        this.f32973a = null;
        this.f32974dt = null;
        this.f32975i = null;
        this.f32976t = bitmap;
        this.f32977vf = i;
    }

    /* JADX INFO: renamed from: vf */
    public Bitmap m33747vf() {
        return this.f32976t;
    }

    /* JADX INFO: renamed from: a */
    public int m33743a() {
        return this.f32977vf;
    }

    /* JADX INFO: renamed from: t */
    public byte[] m33746t() {
        try {
            if (this.f32973a == null) {
                this.f32973a = C8809dt.m40985a(this.f32976t);
            }
        } catch (OutOfMemoryError e) {
            C8826qa.m41139vf(e);
        }
        return this.f32973a;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m33744dt() {
        if (this.f32976t != null) {
            return true;
        }
        byte[] bArr = this.f32973a;
        return bArr != null && bArr.length > 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m33745i() {
        byte[] bArr = this.f32973a;
        return bArr != null && bArr.length >= 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70;
    }
}
