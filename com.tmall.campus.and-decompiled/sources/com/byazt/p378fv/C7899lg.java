package com.byazt.p378fv;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.fv.lg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, 68})
public class C7899lg {

    /* JADX INFO: renamed from: a */
    public String f33834a;

    /* JADX INFO: renamed from: dt */
    public String f33835dt;

    /* JADX INFO: renamed from: i */
    public byte[] f33836i;

    /* JADX INFO: renamed from: t */
    public C7892fo f33837t;

    /* JADX INFO: renamed from: vf */
    public String f33838vf;

    /* JADX INFO: renamed from: w */
    public vf f33839w;

    /* JADX INFO: renamed from: com.byazt.fv.lg$vf */
    public enum vf {
        STRING_TYPE,
        BYTE_ARRAY_TYPE,
        FILE_TYPE
    }

    public C7899lg() {
    }

    /* JADX INFO: renamed from: vf */
    public String m34949vf() {
        return this.f33838vf;
    }

    /* JADX INFO: renamed from: a */
    public String m34948a() {
        return this.f33834a;
    }

    public C7899lg(C7892fo c7892fo, String str, vf vfVar) {
        this.f33837t = c7892fo;
        this.f33835dt = str;
        this.f33839w = vfVar;
    }

    public C7899lg(C7892fo c7892fo, byte[] bArr, String str, String str2, vf vfVar) {
        this.f33837t = c7892fo;
        this.f33836i = bArr;
        this.f33834a = str;
        this.f33838vf = str2;
        this.f33839w = vfVar;
    }

    public C7899lg(C7892fo c7892fo, byte[] bArr, vf vfVar) {
        this.f33837t = c7892fo;
        this.f33836i = bArr;
        this.f33839w = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public static C7899lg m34945vf(C7892fo c7892fo, String str) {
        return new C7899lg(c7892fo, str, vf.STRING_TYPE);
    }

    /* JADX INFO: renamed from: vf */
    public static C7899lg m34946vf(C7892fo c7892fo, byte[] bArr) {
        return new C7899lg(c7892fo, bArr, vf.BYTE_ARRAY_TYPE);
    }

    /* JADX INFO: renamed from: vf */
    public static C7899lg m34947vf(C7892fo c7892fo, byte[] bArr, String str, String str2) {
        return new C7899lg(c7892fo, bArr, str, str2, vf.FILE_TYPE);
    }
}
