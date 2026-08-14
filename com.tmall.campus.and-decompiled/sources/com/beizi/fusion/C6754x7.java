package com.beizi.fusion;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.x7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6754x7 implements InterfaceC6237gp, Cloneable {

    /* JADX INFO: renamed from: e */
    public static final C6754x7 f27564e = new C6754x7();

    /* JADX INFO: renamed from: a */
    private int f27565a = MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH;

    /* JADX INFO: renamed from: b */
    private boolean f27566b = true;

    /* JADX INFO: renamed from: c */
    private List f27567c;

    /* JADX INFO: renamed from: d */
    private List f27568d;

    public C6754x7() {
        List list = Collections.EMPTY_LIST;
        this.f27567c = list;
        this.f27568d = list;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public C6754x7 m86991clone() {
        try {
            return (C6754x7) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
