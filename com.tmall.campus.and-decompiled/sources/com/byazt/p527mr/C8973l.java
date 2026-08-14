package com.byazt.p527mr;

import android.annotation.TargetApi;
import android.graphics.Path;
import com.byazt.p448iu.C8433g;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: com.byazt.mr.l */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(19)
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C8973l implements InterfaceC8967fo, InterfaceC8972ju {

    /* JADX INFO: renamed from: dt */
    public final String f39860dt;

    /* JADX INFO: renamed from: w */
    public final C8433g f39864w;

    /* JADX INFO: renamed from: vf */
    public final Path f39863vf = new Path();

    /* JADX INFO: renamed from: a */
    public final Path f39859a = new Path();

    /* JADX INFO: renamed from: t */
    public final Path f39862t = new Path();

    /* JADX INFO: renamed from: i */
    public final List<InterfaceC8972ju> f39861i = new ArrayList();

    public C8973l(C8433g c8433g) {
        this.f39860dt = c8433g.m38543vf();
        this.f39864w = c8433g;
    }

    @Override // com.byazt.p527mr.InterfaceC8967fo
    /* JADX INFO: renamed from: vf */
    public void mo41999vf(ListIterator<InterfaceC8978t> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC8978t interfaceC8978tPrevious = listIterator.previous();
            if (interfaceC8978tPrevious instanceof InterfaceC8972ju) {
                this.f39861i.add((InterfaceC8972ju) interfaceC8978tPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // com.byazt.p527mr.InterfaceC8978t
    /* JADX INFO: renamed from: vf */
    public void mo31976vf(List<InterfaceC8978t> list, List<InterfaceC8978t> list2) {
        for (int i = 0; i < this.f39861i.size(); i++) {
            this.f39861i.get(i).mo31976vf(list, list2);
        }
    }

    @Override // com.byazt.p527mr.InterfaceC8972ju
    /* JADX INFO: renamed from: dt */
    public Path mo41997dt() {
        this.f39862t.reset();
        if (this.f39864w.m38542t()) {
            return this.f39862t;
        }
        int i = AnonymousClass1.f39865vf[this.f39864w.m38541a().ordinal()];
        if (i == 1) {
            m42008vf();
        } else if (i == 2) {
            m42009vf(Path.Op.UNION);
        } else if (i == 3) {
            m42009vf(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            m42009vf(Path.Op.INTERSECT);
        } else if (i == 5) {
            m42009vf(Path.Op.XOR);
        }
        return this.f39862t;
    }

    /* JADX INFO: renamed from: com.byazt.mr.l$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPTS_DIFF_LIST, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_SIZE})
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f39865vf;

        static {
            int[] iArr = new int[C8433g.vf.values().length];
            f39865vf = iArr;
            try {
                iArr[C8433g.vf.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39865vf[C8433g.vf.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39865vf[C8433g.vf.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39865vf[C8433g.vf.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f39865vf[C8433g.vf.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m42008vf() {
        for (int i = 0; i < this.f39861i.size(); i++) {
            this.f39862t.addPath(this.f39861i.get(i).mo41997dt());
        }
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: vf */
    private void m42009vf(Path.Op op) {
        this.f39859a.reset();
        this.f39863vf.reset();
        for (int size = this.f39861i.size() - 1; size > 0; size--) {
            InterfaceC8972ju interfaceC8972ju = this.f39861i.get(size);
            if (interfaceC8972ju instanceof C8966dt) {
                C8966dt c8966dt = (C8966dt) interfaceC8972ju;
                List<InterfaceC8972ju> listM41996a = c8966dt.m41996a();
                for (int size2 = listM41996a.size() - 1; size2 >= 0; size2--) {
                    Path pathMo41997dt = listM41996a.get(size2).mo41997dt();
                    pathMo41997dt.transform(c8966dt.m41998t());
                    this.f39859a.addPath(pathMo41997dt);
                }
            } else {
                this.f39859a.addPath(interfaceC8972ju.mo41997dt());
            }
        }
        InterfaceC8972ju interfaceC8972ju2 = this.f39861i.get(0);
        if (interfaceC8972ju2 instanceof C8966dt) {
            C8966dt c8966dt2 = (C8966dt) interfaceC8972ju2;
            List<InterfaceC8972ju> listM41996a2 = c8966dt2.m41996a();
            for (int i = 0; i < listM41996a2.size(); i++) {
                Path pathMo41997dt2 = listM41996a2.get(i).mo41997dt();
                pathMo41997dt2.transform(c8966dt2.m41998t());
                this.f39863vf.addPath(pathMo41997dt2);
            }
        } else {
            this.f39863vf.set(interfaceC8972ju2.mo41997dt());
        }
        this.f39862t.op(this.f39863vf, this.f39859a, op);
    }
}
