package com.byazt.p546nm;

import com.byazt.ajc.C6993w;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7904w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.nm.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_AUDIO_QUEUE_SIZE, 80})
public class C9167w extends AbstractC9166vf {

    /* JADX INFO: renamed from: t */
    public AbstractC7901qa f40665t;

    public C9167w(AbstractC7901qa abstractC7901qa, C9164i c9164i) {
        C7904w c7904wMo34992mj;
        this.f40665t = abstractC7901qa;
        this.f40664vf = new ArrayList();
        if (abstractC7901qa != null && (c7904wMo34992mj = abstractC7901qa.mo34992mj()) != null) {
            for (int i = 0; i < c7904wMo34992mj.m35003vf(); i++) {
                this.f40664vf.add(new C6993w.a(c7904wMo34992mj.m35004vf(i), c7904wMo34992mj.m35001a(i)));
            }
        }
        this.f40663a = c9164i;
    }

    @Override // com.byazt.p546nm.AbstractC9166vf
    /* JADX INFO: renamed from: vf */
    public int mo43091vf() {
        return this.f40665t.mo34993t();
    }

    @Override // com.byazt.p546nm.AbstractC9166vf
    /* JADX INFO: renamed from: a */
    public boolean mo43087a() {
        return this.f40665t.mo34993t() >= 200 && this.f40665t.mo34993t() < 300;
    }

    @Override // com.byazt.p546nm.AbstractC9166vf
    /* JADX INFO: renamed from: vf */
    public String mo43093vf(String str, String str2) {
        return m43092vf(str) != null ? m43092vf(str).f28381a : str2;
    }

    @Override // com.byazt.p546nm.AbstractC9166vf
    /* JADX INFO: renamed from: t */
    public List<C6993w.a> mo43090t() {
        return this.f40664vf;
    }

    @Override // com.byazt.p546nm.AbstractC9166vf
    /* JADX INFO: renamed from: dt */
    public InputStream mo43088dt() {
        return this.f40665t.mo34997w().mo34898t();
    }
}
