package com.byazt.p378fv;

import android.os.Bundle;
import com.byazt.p506lp.InterfaceC8845vf;
import com.byazt.p621rb.C9701fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p773xp.C10813vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.fv.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7898l extends AbstractC7905y implements Cloneable {

    /* JADX INFO: renamed from: y */
    public static final List<EnumC7897ju> f33812y = C9701fo.m46534vf(EnumC7897ju.HTTP_2, EnumC7897ju.HTTP_1_1);

    /* JADX INFO: renamed from: a */
    public long f33813a;

    /* JADX INFO: renamed from: dt */
    public long f33814dt;

    /* JADX INFO: renamed from: fo */
    public Set<String> f33815fo;

    /* JADX INFO: renamed from: g */
    public List<EnumC7897ju> f33816g;

    /* JADX INFO: renamed from: i */
    public TimeUnit f33817i;

    /* JADX INFO: renamed from: mj */
    public TimeUnit f33818mj;

    /* JADX INFO: renamed from: t */
    public TimeUnit f33819t;

    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7893g> f33820vf;

    /* JADX INFO: renamed from: w */
    public long f33821w;

    /* JADX INFO: renamed from: z */
    public InterfaceC8845vf f33822z;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7889a mo34934vf(AbstractC7894h abstractC7894h) {
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC7891dt mo34935vf() {
        return null;
    }

    public C7898l() {
        this(new vf());
    }

    public C7898l(vf vfVar) {
        this.f33813a = vfVar.f33829t;
        this.f33814dt = vfVar.f33827i;
        this.f33821w = vfVar.f33828mj;
        this.f33819t = vfVar.f33824dt;
        this.f33817i = vfVar.f33831w;
        this.f33818mj = vfVar.f33832y;
        this.f33820vf = vfVar.f33830vf;
        this.f33816g = vfVar.f33826g;
        this.f33815fo = vfVar.f33825fo;
        this.f33822z = vfVar.f33823a;
    }

    /* JADX INFO: renamed from: com.byazt.fv.l$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, 846})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public InterfaceC8845vf f33823a;

        /* JADX INFO: renamed from: dt */
        public TimeUnit f33824dt;

        /* JADX INFO: renamed from: fo */
        public Set<String> f33825fo;

        /* JADX INFO: renamed from: g */
        public List<EnumC7897ju> f33826g;

        /* JADX INFO: renamed from: i */
        public long f33827i;

        /* JADX INFO: renamed from: mj */
        public long f33828mj;

        /* JADX INFO: renamed from: t */
        public long f33829t;

        /* JADX INFO: renamed from: vf */
        public final List<InterfaceC7893g> f33830vf;

        /* JADX INFO: renamed from: w */
        public TimeUnit f33831w;

        /* JADX INFO: renamed from: y */
        public TimeUnit f33832y;

        /* JADX INFO: renamed from: z */
        public Bundle f33833z;

        public vf() {
            this.f33830vf = new ArrayList();
            this.f33829t = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f33824dt = timeUnit;
            this.f33827i = 10000L;
            this.f33831w = timeUnit;
            this.f33828mj = 10000L;
            this.f33832y = timeUnit;
        }

        public vf(String str) {
            this.f33830vf = new ArrayList();
            this.f33829t = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f33824dt = timeUnit;
            this.f33827i = 10000L;
            this.f33831w = timeUnit;
            this.f33828mj = 10000L;
            this.f33832y = timeUnit;
            this.f33826g = C7898l.f33812y;
        }

        public vf(C7898l c7898l) {
            this.f33830vf = new ArrayList();
            this.f33829t = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f33824dt = timeUnit;
            this.f33827i = 10000L;
            this.f33831w = timeUnit;
            this.f33828mj = 10000L;
            this.f33832y = timeUnit;
            this.f33829t = c7898l.f33813a;
            this.f33824dt = c7898l.f33819t;
            this.f33827i = c7898l.f33814dt;
            this.f33831w = c7898l.f33817i;
            this.f33828mj = c7898l.f33821w;
            this.f33832y = c7898l.f33818mj;
            this.f33826g = c7898l.f33816g;
            this.f33825fo = c7898l.f33815fo;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34938vf(long j, TimeUnit timeUnit) {
            this.f33829t = j;
            this.f33824dt = timeUnit;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m34936a(long j, TimeUnit timeUnit) {
            this.f33827i = j;
            this.f33831w = timeUnit;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m34937t(long j, TimeUnit timeUnit) {
            this.f33828mj = j;
            this.f33832y = timeUnit;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34941vf(InterfaceC8845vf interfaceC8845vf) {
            this.f33823a = interfaceC8845vf;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34940vf(InterfaceC7893g interfaceC7893g) {
            this.f33830vf.add(interfaceC7893g);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34943vf(Set<String> set) {
            this.f33825fo = set;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34942vf(List<EnumC7897ju> list) {
            ArrayList arrayList = new ArrayList(list);
            if (!arrayList.contains(EnumC7897ju.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols doesn't contain http/1.1: ".concat(String.valueOf(arrayList)));
            }
            if (arrayList.contains(EnumC7897ju.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: ".concat(String.valueOf(arrayList)));
            }
            if (arrayList.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            arrayList.remove(EnumC7897ju.SPDY_3);
            this.f33826g = Collections.unmodifiableList(arrayList);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34939vf(Bundle bundle) {
            this.f33833z = bundle;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C7898l m34944vf() {
            if (C10813vf.m52863vf().m52864a()) {
                return C10813vf.m52861a(this);
            }
            return C10813vf.m52862vf(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public vf m34933a() {
        return new vf(this);
    }
}
