package com.byazt.p724vo;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p732vy.AbstractC10381vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.vo.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 63})
public class C10345a extends AbstractC10381vf {

    /* JADX INFO: renamed from: vf */
    public AbstractC10288t f46989vf;

    public C10345a(AbstractC10288t abstractC10288t) {
        this.f46989vf = abstractC10288t;
    }

    @Override // com.byazt.p732vy.AbstractC10381vf
    public String getVideoUrl() {
        AbstractC10288t abstractC10288t = this.f46989vf;
        if (abstractC10288t != null) {
            return abstractC10288t.getVideoUrl();
        }
        return "";
    }

    @Override // com.byazt.p732vy.AbstractC10381vf
    public void reportVideoStart() {
        AbstractC10288t abstractC10288t = this.f46989vf;
        if (abstractC10288t == null || abstractC10288t.getGMNativeCustomVideoReporter() == null) {
            return;
        }
        this.f46989vf.getGMNativeCustomVideoReporter().mo32058a();
    }

    @Override // com.byazt.p732vy.AbstractC10381vf
    public void reportVideoPause(long j) {
        AbstractC10288t abstractC10288t = this.f46989vf;
        if (abstractC10288t == null || abstractC10288t.getGMNativeCustomVideoReporter() == null) {
            return;
        }
        this.f46989vf.getGMNativeCustomVideoReporter().mo32063vf(j);
    }

    @Override // com.byazt.p732vy.AbstractC10381vf
    public void reportVideoContinue(long j) {
        AbstractC10288t abstractC10288t = this.f46989vf;
        if (abstractC10288t == null || abstractC10288t.getGMNativeCustomVideoReporter() == null) {
            return;
        }
        this.f46989vf.getGMNativeCustomVideoReporter().mo32059a(j);
    }

    @Override // com.byazt.p732vy.AbstractC10381vf
    public void reportVideoFinish() {
        AbstractC10288t abstractC10288t = this.f46989vf;
        if (abstractC10288t == null || abstractC10288t.getGMNativeCustomVideoReporter() == null) {
            return;
        }
        this.f46989vf.getGMNativeCustomVideoReporter().mo32061vf();
    }

    @Override // com.byazt.p732vy.AbstractC10381vf
    public void reportVideoBreak(long j) {
        AbstractC10288t abstractC10288t = this.f46989vf;
        if (abstractC10288t == null || abstractC10288t.getGMNativeCustomVideoReporter() == null) {
            return;
        }
        this.f46989vf.getGMNativeCustomVideoReporter().mo32060t(j);
    }

    @Override // com.byazt.p732vy.AbstractC10381vf
    public void reportVideoAutoStart() {
        AbstractC10288t abstractC10288t = this.f46989vf;
        if (abstractC10288t == null || abstractC10288t.getGMNativeCustomVideoReporter() == null) {
            return;
        }
        this.f46989vf.getGMNativeCustomVideoReporter().mo32058a();
    }

    @Override // com.byazt.p732vy.AbstractC10381vf
    public void reportVideoStartError(int i, int i2) {
        AbstractC10288t abstractC10288t = this.f46989vf;
        if (abstractC10288t == null || abstractC10288t.getGMNativeCustomVideoReporter() == null) {
            return;
        }
        this.f46989vf.getGMNativeCustomVideoReporter().mo32062vf(i, i2);
    }

    @Override // com.byazt.p732vy.AbstractC10381vf
    public void reportVideoError(long j, int i, int i2) {
        AbstractC10288t abstractC10288t = this.f46989vf;
        if (abstractC10288t == null || abstractC10288t.getGMNativeCustomVideoReporter() == null) {
            return;
        }
        this.f46989vf.getGMNativeCustomVideoReporter().mo32064vf(j, i, i2);
    }
}
