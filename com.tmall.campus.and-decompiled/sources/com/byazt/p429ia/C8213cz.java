package com.byazt.p429ia;

import com.byazt.p429ia.AbstractC8214dt;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.AnyThread;
import com.bytedance.component.sdk.annotation.UiThread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ia.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C8213cz {

    /* JADX INFO: renamed from: vf */
    public static C8212cp f35873vf;

    /* JADX INFO: renamed from: a */
    public final AbstractC8231vf f35874a;

    /* JADX INFO: renamed from: dt */
    public final C8216fo f35875dt;

    /* JADX INFO: renamed from: i */
    public final List<InterfaceC8218h> f35876i;

    /* JADX INFO: renamed from: t */
    public final InterfaceC9139dt f35877t;

    /* JADX INFO: renamed from: w */
    public volatile boolean f35878w;

    /* JADX INFO: renamed from: vf */
    public static C8216fo m37274vf(InterfaceC9139dt interfaceC9139dt) {
        return new C8216fo(interfaceC9139dt);
    }

    @AnyThread
    /* JADX INFO: renamed from: vf */
    public <T> void m37280vf(String str, T t) {
        m37273a();
        this.f35874a.m37374vf(str, t);
    }

    /* JADX INFO: renamed from: vf */
    public C8213cz m37276vf(String str, AbstractC8219i<?, ?> abstractC8219i) {
        return m37278vf(str, (String) null, abstractC8219i);
    }

    @UiThread
    /* JADX INFO: renamed from: vf */
    public C8213cz m37278vf(String str, String str2, AbstractC8219i<?, ?> abstractC8219i) {
        m37273a();
        this.f35874a.f35967w.m37330vf(str, abstractC8219i);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C8213cz m37275vf(String str, AbstractC8214dt.a aVar) {
        return m37277vf(str, (String) null, aVar);
    }

    @UiThread
    /* JADX INFO: renamed from: vf */
    public C8213cz m37277vf(String str, String str2, AbstractC8214dt.a aVar) {
        m37273a();
        this.f35874a.f35967w.m37329vf(str, aVar);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m37281vf(String str) {
        C8224mj c8224mj;
        AbstractC8231vf abstractC8231vf = this.f35874a;
        if (abstractC8231vf == null || (c8224mj = abstractC8231vf.f35967w) == null) {
            return false;
        }
        return c8224mj.m37331vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m37279vf() {
        if (this.f35878w) {
            return;
        }
        this.f35874a.mo37343t();
        this.f35878w = true;
        Iterator<InterfaceC8218h> it = this.f35876i.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    public C8213cz(C8216fo c8216fo) {
        C8212cp c8212cp;
        ArrayList arrayList = new ArrayList();
        this.f35876i = arrayList;
        this.f35878w = false;
        this.f35875dt = c8216fo;
        C8225ot c8225otM37271vf = (!c8216fo.f35898y || (c8212cp = f35873vf) == null) ? null : c8212cp.m37271vf(c8216fo.f35899z);
        if (c8216fo.f35896vf != null) {
            AbstractC8231vf abstractC8231vf = c8216fo.f35883a;
            if (abstractC8231vf == null) {
                this.f35874a = new C8227pw();
            } else {
                this.f35874a = abstractC8231vf;
            }
        } else {
            this.f35874a = c8216fo.f35883a;
        }
        this.f35874a.m37371vf(c8216fo.m37301t());
        this.f35874a.m37372vf(c8216fo, c8225otM37271vf);
        this.f35877t = c8216fo.f35896vf;
        arrayList.add(c8216fo.f35886fo);
        C8217g.m37312vf(c8216fo.f35897w);
        C8215e.m37297vf(c8216fo.f35893mj);
    }

    /* JADX INFO: renamed from: a */
    private void m37273a() {
        if (this.f35878w) {
            C8217g.m37309vf(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }
}
