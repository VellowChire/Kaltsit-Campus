package com.byazt.p764xe;

import android.view.animation.Interpolator;
import com.amap.api.services.core.AMapException;
import com.byazt.p297cd.C7332t;
import com.byazt.p297cd.C7333vf;
import com.byazt.p433if.C8306i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xe.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 16})
public abstract class AbstractC10688vf<K, A> {

    /* JADX INFO: renamed from: i */
    public final t<K> f48975i;

    /* JADX INFO: renamed from: t */
    public C7332t<A> f48977t;

    /* JADX INFO: renamed from: vf */
    public final List<vf> f48978vf = new ArrayList(1);

    /* JADX INFO: renamed from: dt */
    public boolean f48974dt = false;

    /* JADX INFO: renamed from: a */
    public float f48973a = 0.0f;

    /* JADX INFO: renamed from: w */
    public A f48979w = null;

    /* JADX INFO: renamed from: mj */
    public float f48976mj = -1.0f;

    /* JADX INFO: renamed from: y */
    public float f48980y = -1.0f;

    /* JADX INFO: renamed from: com.byazt.xe.vf$t */
    public interface t<T> {
        /* JADX INFO: renamed from: a */
        C7333vf<T> mo52484a();

        /* JADX INFO: renamed from: a */
        boolean mo52485a(float f);

        /* JADX INFO: renamed from: dt */
        float mo52486dt();

        /* JADX INFO: renamed from: t */
        float mo52487t();

        /* JADX INFO: renamed from: vf */
        boolean mo52488vf();

        /* JADX INFO: renamed from: vf */
        boolean mo52489vf(float f);
    }

    /* JADX INFO: renamed from: com.byazt.xe.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo31970vf();
    }

    /* JADX INFO: renamed from: vf */
    public abstract A mo52447vf(C7333vf<K> c7333vf, float f);

    public AbstractC10688vf(List<? extends C7333vf<K>> list) {
        this.f48975i = m52476vf(list);
    }

    /* JADX INFO: renamed from: vf */
    public void m52481vf() {
        this.f48974dt = true;
    }

    /* JADX INFO: renamed from: vf */
    public void m52482vf(vf vfVar) {
        this.f48978vf.add(vfVar);
    }

    /* JADX INFO: renamed from: vf */
    public void mo52450vf(float f) {
        if (this.f48975i.mo52488vf()) {
            return;
        }
        if (f < m52475g()) {
            f = m52475g();
        } else if (f > mo52451w()) {
            f = mo52451w();
        }
        if (f == this.f48973a) {
            return;
        }
        this.f48973a = f;
        if (this.f48975i.mo52489vf(f)) {
            mo52448a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo52448a() {
        for (int i2 = 0; i2 < this.f48978vf.size(); i2++) {
            this.f48978vf.get(i2).mo31970vf();
        }
    }

    /* JADX INFO: renamed from: t */
    public C7333vf<K> m52479t() {
        C8306i.m37978vf("BaseKeyframeAnimation#getCurrentKeyframe");
        C7333vf<K> c7333vfMo52484a = this.f48975i.mo52484a();
        C8306i.m37975a("BaseKeyframeAnimation#getCurrentKeyframe");
        return c7333vfMo52484a;
    }

    /* JADX INFO: renamed from: dt */
    public float m52477dt() {
        if (this.f48974dt) {
            return 0.0f;
        }
        C7333vf<K> c7333vfM52479t = m52479t();
        if (c7333vfM52479t.m30954i()) {
            return 0.0f;
        }
        return (this.f48973a - c7333vfM52479t.m30956t()) / (c7333vfM52479t.m30952dt() - c7333vfM52479t.m30956t());
    }

    /* JADX INFO: renamed from: i */
    public float m52478i() {
        C7333vf<K> c7333vfM52479t = m52479t();
        if (c7333vfM52479t == null || c7333vfM52479t.m30954i()) {
            return 0.0f;
        }
        return c7333vfM52479t.f31001t.getInterpolation(m52477dt());
    }

    /* JADX INFO: renamed from: g */
    private float m52475g() {
        if (this.f48976mj == -1.0f) {
            this.f48976mj = this.f48975i.mo52487t();
        }
        return this.f48976mj;
    }

    /* JADX INFO: renamed from: w */
    public float mo52451w() {
        if (this.f48980y == -1.0f) {
            this.f48980y = this.f48975i.mo52486dt();
        }
        return this.f48980y;
    }

    /* JADX INFO: renamed from: mj */
    public A mo52449mj() {
        A aMo52447vf;
        float fM52477dt = m52477dt();
        if (this.f48977t == null && this.f48975i.mo52485a(fM52477dt)) {
            return this.f48979w;
        }
        C7333vf<K> c7333vfM52479t = m52479t();
        Interpolator interpolator = c7333vfM52479t.f30991dt;
        if (interpolator != null && c7333vfM52479t.f30995i != null) {
            aMo52447vf = mo52480vf(c7333vfM52479t, fM52477dt, interpolator.getInterpolation(fM52477dt), c7333vfM52479t.f30995i.getInterpolation(fM52477dt));
        } else {
            aMo52447vf = mo52447vf(c7333vfM52479t, m52478i());
        }
        this.f48979w = aMo52447vf;
        return aMo52447vf;
    }

    /* JADX INFO: renamed from: y */
    public float m52483y() {
        return this.f48973a;
    }

    /* JADX INFO: renamed from: vf */
    public A mo52480vf(C7333vf<K> c7333vf, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* JADX INFO: renamed from: vf */
    private static <T> t<T> m52476vf(List<? extends C7333vf<T>> list) {
        if (list.isEmpty()) {
            return new a();
        }
        if (list.size() == 1) {
            return new i(list);
        }
        return new dt(list);
    }

    /* JADX INFO: renamed from: com.byazt.xe.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static final class a<T> implements t<T> {
        private a() {
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: dt */
        public float mo52486dt() {
            return 1.0f;
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: t */
        public float mo52487t() {
            return 0.0f;
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: vf */
        public boolean mo52488vf() {
            return true;
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: vf */
        public boolean mo52489vf(float f) {
            return false;
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: a */
        public C7333vf<T> mo52484a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: a */
        public boolean mo52485a(float f) {
            throw new IllegalStateException("not implemented");
        }
    }

    /* JADX INFO: renamed from: com.byazt.xe.vf$i */
    @InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 128})
    public static final class i<T> implements t<T> {

        /* JADX INFO: renamed from: a */
        public float f48985a = -1.0f;

        /* JADX INFO: renamed from: vf */
        public final C7333vf<T> f48986vf;

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: vf */
        public boolean mo52488vf() {
            return false;
        }

        public i(List<? extends C7333vf<T>> list) {
            this.f48986vf = list.get(0);
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: vf */
        public boolean mo52489vf(float f) {
            return !this.f48986vf.m30954i();
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: a */
        public C7333vf<T> mo52484a() {
            return this.f48986vf;
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: t */
        public float mo52487t() {
            return this.f48986vf.m30956t();
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: dt */
        public float mo52486dt() {
            return this.f48986vf.m30952dt();
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: a */
        public boolean mo52485a(float f) {
            if (this.f48985a == f) {
                return true;
            }
            this.f48985a = f;
            return false;
        }
    }

    /* JADX INFO: renamed from: com.byazt.xe.vf$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 1292})
    public static final class dt<T> implements t<T> {

        /* JADX INFO: renamed from: vf */
        public final List<? extends C7333vf<T>> f48984vf;

        /* JADX INFO: renamed from: t */
        public C7333vf<T> f48983t = null;

        /* JADX INFO: renamed from: dt */
        public float f48982dt = -1.0f;

        /* JADX INFO: renamed from: a */
        public C7333vf<T> f48981a = m52490t(0.0f);

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: vf */
        public boolean mo52488vf() {
            return false;
        }

        public dt(List<? extends C7333vf<T>> list) {
            this.f48984vf = list;
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: vf */
        public boolean mo52489vf(float f) {
            if (this.f48981a.m30958vf(f)) {
                return !this.f48981a.m30954i();
            }
            this.f48981a = m52490t(f);
            return true;
        }

        /* JADX INFO: renamed from: t */
        private C7333vf<T> m52490t(float f) {
            C7333vf<T> c7333vf = this.f48984vf.get(r0.size() - 1);
            if (f >= c7333vf.m30956t()) {
                return c7333vf;
            }
            for (int size = this.f48984vf.size() - 2; size > 0; size--) {
                C7333vf<T> c7333vf2 = this.f48984vf.get(size);
                if (this.f48981a != c7333vf2 && c7333vf2.m30958vf(f)) {
                    return c7333vf2;
                }
            }
            return this.f48984vf.get(0);
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: a */
        public C7333vf<T> mo52484a() {
            return this.f48981a;
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: t */
        public float mo52487t() {
            return this.f48984vf.get(0).m30956t();
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: dt */
        public float mo52486dt() {
            return this.f48984vf.get(r0.size() - 1).m30952dt();
        }

        @Override // com.byazt.p764xe.AbstractC10688vf.t
        /* JADX INFO: renamed from: a */
        public boolean mo52485a(float f) {
            C7333vf<T> c7333vf = this.f48983t;
            C7333vf<T> c7333vf2 = this.f48981a;
            if (c7333vf == c7333vf2 && this.f48982dt == f) {
                return true;
            }
            this.f48983t = c7333vf2;
            this.f48982dt = f;
            return false;
        }
    }
}
