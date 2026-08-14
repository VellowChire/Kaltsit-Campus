package com.byazt.p664sv;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.byazt.p563oi.C9302mj;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.sv.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 15})
public class C10055t extends AbstractC10059z {

    /* JADX INFO: renamed from: g */
    public static TimeInterpolator f45402g;

    /* JADX INFO: renamed from: fo */
    public ArrayList<RecyclerView.AbstractC10038p> f45405fo = new ArrayList<>();

    /* JADX INFO: renamed from: z */
    public ArrayList<RecyclerView.AbstractC10038p> f45413z = new ArrayList<>();

    /* JADX INFO: renamed from: l */
    public ArrayList<a> f45408l = new ArrayList<>();

    /* JADX INFO: renamed from: ju */
    public ArrayList<vf> f45407ju = new ArrayList<>();

    /* JADX INFO: renamed from: vf */
    public ArrayList<ArrayList<RecyclerView.AbstractC10038p>> f45411vf = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public ArrayList<ArrayList<a>> f45403a = new ArrayList<>();

    /* JADX INFO: renamed from: t */
    public ArrayList<ArrayList<vf>> f45410t = new ArrayList<>();

    /* JADX INFO: renamed from: dt */
    public ArrayList<RecyclerView.AbstractC10038p> f45404dt = new ArrayList<>();

    /* JADX INFO: renamed from: i */
    public ArrayList<RecyclerView.AbstractC10038p> f45406i = new ArrayList<>();

    /* JADX INFO: renamed from: w */
    public ArrayList<RecyclerView.AbstractC10038p> f45412w = new ArrayList<>();

    /* JADX INFO: renamed from: mj */
    public ArrayList<RecyclerView.AbstractC10038p> f45409mj = new ArrayList<>();

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10043w
    /* JADX INFO: renamed from: vf */
    public void mo48778vf() {
        boolean z = !this.f45405fo.isEmpty();
        boolean z2 = !this.f45408l.isEmpty();
        boolean z3 = !this.f45407ju.isEmpty();
        boolean z4 = !this.f45413z.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<RecyclerView.AbstractC10038p> it = this.f45405fo.iterator();
            while (it.hasNext()) {
                m48954z(it.next());
            }
            this.f45405fo.clear();
            if (z2) {
                final ArrayList<a> arrayList = new ArrayList<>();
                arrayList.addAll(this.f45408l);
                this.f45403a.add(arrayList);
                this.f45408l.clear();
                Runnable runnable = new Runnable() { // from class: com.byazt.sv.t.1
                    @Override // java.lang.Runnable
                    public void run() {
                        for (a aVar : arrayList) {
                            C10055t.this.m48955a(aVar.f45446vf, aVar.f45442a, aVar.f45445t, aVar.f45443dt, aVar.f45444i);
                        }
                        arrayList.clear();
                        C10055t.this.f45403a.remove(arrayList);
                    }
                };
                if (z) {
                    C9302mj.m43964vf(arrayList.get(0).f45446vf.f45280vf, runnable, m48773mj());
                } else {
                    runnable.run();
                }
            }
            if (z3) {
                final ArrayList<vf> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.f45407ju);
                this.f45410t.add(arrayList2);
                this.f45407ju.clear();
                Runnable runnable2 = new Runnable() { // from class: com.byazt.sv.t.2
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            C10055t.this.m48959vf((vf) it2.next());
                        }
                        arrayList2.clear();
                        C10055t.this.f45410t.remove(arrayList2);
                    }
                };
                if (z) {
                    C9302mj.m43964vf(arrayList2.get(0).f45451vf.f45280vf, runnable2, m48773mj());
                } else {
                    runnable2.run();
                }
            }
            if (z4) {
                final ArrayList<RecyclerView.AbstractC10038p> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.f45413z);
                this.f45411vf.add(arrayList3);
                this.f45413z.clear();
                Runnable runnable3 = new Runnable() { // from class: com.byazt.sv.t.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            C10055t.this.m48958t((RecyclerView.AbstractC10038p) it2.next());
                        }
                        arrayList3.clear();
                        C10055t.this.f45411vf.remove(arrayList3);
                    }
                };
                if (!z && !z2 && !z3) {
                    runnable3.run();
                } else {
                    C9302mj.m43964vf(arrayList3.get(0).f45280vf, runnable3, (z ? m48773mj() : 0L) + Math.max(z2 ? m48772i() : 0L, z3 ? m48785y() : 0L));
                }
            }
        }
    }

    @Override // com.byazt.p664sv.AbstractC10059z
    /* JADX INFO: renamed from: vf */
    public boolean mo48961vf(RecyclerView.AbstractC10038p abstractC10038p) {
        m48951l(abstractC10038p);
        this.f45405fo.add(abstractC10038p);
        return true;
    }

    /* JADX INFO: renamed from: z */
    private void m48954z(final RecyclerView.AbstractC10038p abstractC10038p) {
        final View view = abstractC10038p.f45280vf;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f45412w.add(abstractC10038p);
        viewPropertyAnimatorAnimate.setDuration(m48773mj()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.byazt.sv.t.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                view.setAlpha(1.0f);
                C10055t.this.m49015y(abstractC10038p);
                C10055t.this.f45412w.remove(abstractC10038p);
                C10055t.this.m48957t();
            }
        }).start();
    }

    @Override // com.byazt.p664sv.AbstractC10059z
    /* JADX INFO: renamed from: a */
    public boolean mo48956a(RecyclerView.AbstractC10038p abstractC10038p) {
        m48951l(abstractC10038p);
        abstractC10038p.f45280vf.setAlpha(0.0f);
        this.f45413z.add(abstractC10038p);
        return true;
    }

    /* JADX INFO: renamed from: t */
    public void m48958t(final RecyclerView.AbstractC10038p abstractC10038p) {
        final View view = abstractC10038p.f45280vf;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f45404dt.add(abstractC10038p);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(m48783w()).setListener(new AnimatorListenerAdapter() { // from class: com.byazt.sv.t.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                view.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                C10055t.this.m49012fo(abstractC10038p);
                C10055t.this.f45404dt.remove(abstractC10038p);
                C10055t.this.m48957t();
            }
        }).start();
    }

    @Override // com.byazt.p664sv.AbstractC10059z
    /* JADX INFO: renamed from: vf */
    public boolean mo48962vf(RecyclerView.AbstractC10038p abstractC10038p, int i, int i2, int i3, int i4) {
        View view = abstractC10038p.f45280vf;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) abstractC10038p.f45280vf.getTranslationY());
        m48951l(abstractC10038p);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            m49013g(abstractC10038p);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.f45408l.add(new a(abstractC10038p, translationX, translationY, i3, i4));
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m48955a(final RecyclerView.AbstractC10038p abstractC10038p, int i, int i2, int i3, int i4) {
        final View view = abstractC10038p.f45280vf;
        final int i5 = i3 - i;
        final int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f45406i.add(abstractC10038p);
        viewPropertyAnimatorAnimate.setDuration(m48772i()).setListener(new AnimatorListenerAdapter() { // from class: com.byazt.sv.t.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (i5 != 0) {
                    view.setTranslationX(0.0f);
                }
                if (i6 != 0) {
                    view.setTranslationY(0.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewPropertyAnimatorAnimate.setListener(null);
                C10055t.this.m49013g(abstractC10038p);
                C10055t.this.f45406i.remove(abstractC10038p);
                C10055t.this.m48957t();
            }
        }).start();
    }

    @Override // com.byazt.p664sv.AbstractC10059z
    /* JADX INFO: renamed from: vf */
    public boolean mo48963vf(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10038p abstractC10038p2, int i, int i2, int i3, int i4) {
        if (abstractC10038p == abstractC10038p2) {
            return mo48962vf(abstractC10038p, i, i2, i3, i4);
        }
        float translationX = abstractC10038p.f45280vf.getTranslationX();
        float translationY = abstractC10038p.f45280vf.getTranslationY();
        float alpha = abstractC10038p.f45280vf.getAlpha();
        m48951l(abstractC10038p);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        abstractC10038p.f45280vf.setTranslationX(translationX);
        abstractC10038p.f45280vf.setTranslationY(translationY);
        abstractC10038p.f45280vf.setAlpha(alpha);
        if (abstractC10038p2 != null) {
            m48951l(abstractC10038p2);
            abstractC10038p2.f45280vf.setTranslationX(-i5);
            abstractC10038p2.f45280vf.setTranslationY(-i6);
            abstractC10038p2.f45280vf.setAlpha(0.0f);
        }
        this.f45407ju.add(new vf(abstractC10038p, abstractC10038p2, i, i2, i3, i4));
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m48959vf(final vf vfVar) {
        RecyclerView.AbstractC10038p abstractC10038p = vfVar.f45451vf;
        final View view = abstractC10038p == null ? null : abstractC10038p.f45280vf;
        RecyclerView.AbstractC10038p abstractC10038p2 = vfVar.f45447a;
        final View view2 = abstractC10038p2 != null ? abstractC10038p2.f45280vf : null;
        if (view != null) {
            final ViewPropertyAnimator duration = view.animate().setDuration(m48785y());
            this.f45409mj.add(vfVar.f45451vf);
            duration.translationX(vfVar.f45449i - vfVar.f45450t);
            duration.translationY(vfVar.f45452w - vfVar.f45448dt);
            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.byazt.sv.t.7
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    duration.setListener(null);
                    view.setAlpha(1.0f);
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    C10055t.this.m49014vf(vfVar.f45451vf, true);
                    C10055t.this.f45409mj.remove(vfVar.f45451vf);
                    C10055t.this.m48957t();
                }
            }).start();
        }
        if (view2 != null) {
            final ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f45409mj.add(vfVar.f45447a);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m48785y()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: com.byazt.sv.t.8
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorAnimate.setListener(null);
                    view2.setAlpha(1.0f);
                    view2.setTranslationX(0.0f);
                    view2.setTranslationY(0.0f);
                    C10055t.this.m49014vf(vfVar.f45447a, false);
                    C10055t.this.f45409mj.remove(vfVar.f45447a);
                    C10055t.this.m48957t();
                }
            }).start();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m48952vf(List<vf> list, RecyclerView.AbstractC10038p abstractC10038p) {
        for (int size = list.size() - 1; size >= 0; size--) {
            vf vfVar = list.get(size);
            if (m48953vf(vfVar, abstractC10038p) && vfVar.f45451vf == null && vfVar.f45447a == null) {
                list.remove(vfVar);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48950a(vf vfVar) {
        RecyclerView.AbstractC10038p abstractC10038p = vfVar.f45451vf;
        if (abstractC10038p != null) {
            m48953vf(vfVar, abstractC10038p);
        }
        RecyclerView.AbstractC10038p abstractC10038p2 = vfVar.f45447a;
        if (abstractC10038p2 != null) {
            m48953vf(vfVar, abstractC10038p2);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m48953vf(vf vfVar, RecyclerView.AbstractC10038p abstractC10038p) {
        boolean z = false;
        if (vfVar.f45447a == abstractC10038p) {
            vfVar.f45447a = null;
        } else {
            if (vfVar.f45451vf != abstractC10038p) {
                return false;
            }
            vfVar.f45451vf = null;
            z = true;
        }
        abstractC10038p.f45280vf.setAlpha(1.0f);
        abstractC10038p.f45280vf.setTranslationX(0.0f);
        abstractC10038p.f45280vf.setTranslationY(0.0f);
        m49014vf(abstractC10038p, z);
        return true;
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10043w
    /* JADX INFO: renamed from: dt */
    public void mo48769dt(RecyclerView.AbstractC10038p abstractC10038p) {
        View view = abstractC10038p.f45280vf;
        view.animate().cancel();
        int size = this.f45408l.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.f45408l.get(size).f45446vf == abstractC10038p) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m49013g(abstractC10038p);
                this.f45408l.remove(size);
            }
        }
        m48952vf(this.f45407ju, abstractC10038p);
        if (this.f45405fo.remove(abstractC10038p)) {
            view.setAlpha(1.0f);
            m49015y(abstractC10038p);
        }
        if (this.f45413z.remove(abstractC10038p)) {
            view.setAlpha(1.0f);
            m49012fo(abstractC10038p);
        }
        for (int size2 = this.f45410t.size() - 1; size2 >= 0; size2--) {
            ArrayList<vf> arrayList = this.f45410t.get(size2);
            m48952vf(arrayList, abstractC10038p);
            if (arrayList.isEmpty()) {
                this.f45410t.remove(size2);
            }
        }
        for (int size3 = this.f45403a.size() - 1; size3 >= 0; size3--) {
            ArrayList<a> arrayList2 = this.f45403a.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).f45446vf == abstractC10038p) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m49013g(abstractC10038p);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f45403a.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f45411vf.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC10038p> arrayList3 = this.f45411vf.get(size5);
            if (arrayList3.remove(abstractC10038p)) {
                view.setAlpha(1.0f);
                m49012fo(abstractC10038p);
                if (arrayList3.isEmpty()) {
                    this.f45411vf.remove(size5);
                }
            }
        }
        this.f45412w.remove(abstractC10038p);
        this.f45404dt.remove(abstractC10038p);
        this.f45409mj.remove(abstractC10038p);
        this.f45406i.remove(abstractC10038p);
        m48957t();
    }

    /* JADX INFO: renamed from: l */
    private void m48951l(RecyclerView.AbstractC10038p abstractC10038p) {
        if (f45402g == null) {
            f45402g = new ValueAnimator().getInterpolator();
        }
        abstractC10038p.f45280vf.animate().setInterpolator(f45402g);
        mo48769dt(abstractC10038p);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10043w
    /* JADX INFO: renamed from: a */
    public boolean mo48766a() {
        return (this.f45413z.isEmpty() && this.f45407ju.isEmpty() && this.f45408l.isEmpty() && this.f45405fo.isEmpty() && this.f45406i.isEmpty() && this.f45412w.isEmpty() && this.f45404dt.isEmpty() && this.f45409mj.isEmpty() && this.f45403a.isEmpty() && this.f45411vf.isEmpty() && this.f45410t.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: t */
    public void m48957t() {
        if (mo48766a()) {
            return;
        }
        m48771g();
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10043w
    /* JADX INFO: renamed from: dt */
    public void mo48768dt() {
        int size = this.f45408l.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            a aVar = this.f45408l.get(size);
            View view = aVar.f45446vf.f45280vf;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m49013g(aVar.f45446vf);
            this.f45408l.remove(size);
        }
        for (int size2 = this.f45405fo.size() - 1; size2 >= 0; size2--) {
            m49015y(this.f45405fo.get(size2));
            this.f45405fo.remove(size2);
        }
        int size3 = this.f45413z.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC10038p abstractC10038p = this.f45413z.get(size3);
            abstractC10038p.f45280vf.setAlpha(1.0f);
            m49012fo(abstractC10038p);
            this.f45413z.remove(size3);
        }
        for (int size4 = this.f45407ju.size() - 1; size4 >= 0; size4--) {
            m48950a(this.f45407ju.get(size4));
        }
        this.f45407ju.clear();
        if (mo48766a()) {
            for (int size5 = this.f45403a.size() - 1; size5 >= 0; size5--) {
                ArrayList<a> arrayList = this.f45403a.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    a aVar2 = arrayList.get(size6);
                    View view2 = aVar2.f45446vf.f45280vf;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m49013g(aVar2.f45446vf);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f45403a.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f45411vf.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.AbstractC10038p> arrayList2 = this.f45411vf.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC10038p abstractC10038p2 = arrayList2.get(size8);
                    abstractC10038p2.f45280vf.setAlpha(1.0f);
                    m49012fo(abstractC10038p2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f45411vf.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f45410t.size() - 1; size9 >= 0; size9--) {
                ArrayList<vf> arrayList3 = this.f45410t.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m48950a(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f45410t.remove(arrayList3);
                    }
                }
            }
            m48960vf(this.f45412w);
            m48960vf(this.f45406i);
            m48960vf(this.f45404dt);
            m48960vf(this.f45409mj);
            m48771g();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48960vf(List<RecyclerView.AbstractC10038p> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).f45280vf.animate().cancel();
        }
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10043w
    /* JADX INFO: renamed from: vf */
    public boolean mo48782vf(RecyclerView.AbstractC10038p abstractC10038p, List<Object> list) {
        return !list.isEmpty() || super.mo48782vf(abstractC10038p, list);
    }

    /* JADX INFO: renamed from: com.byazt.sv.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 77})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC10038p f45447a;

        /* JADX INFO: renamed from: dt */
        public int f45448dt;

        /* JADX INFO: renamed from: i */
        public int f45449i;

        /* JADX INFO: renamed from: t */
        public int f45450t;

        /* JADX INFO: renamed from: vf */
        public RecyclerView.AbstractC10038p f45451vf;

        /* JADX INFO: renamed from: w */
        public int f45452w;

        private vf(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10038p abstractC10038p2) {
            this.f45451vf = abstractC10038p;
            this.f45447a = abstractC10038p2;
        }

        public vf(RecyclerView.AbstractC10038p abstractC10038p, RecyclerView.AbstractC10038p abstractC10038p2, int i, int i2, int i3, int i4) {
            this(abstractC10038p, abstractC10038p2);
            this.f45450t = i;
            this.f45448dt = i2;
            this.f45449i = i3;
            this.f45452w = i4;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f45451vf + ", newHolder=" + this.f45447a + ", fromX=" + this.f45450t + ", fromY=" + this.f45448dt + ", toX=" + this.f45449i + ", toY=" + this.f45452w + DinamicTokenizer.TokenRBR;
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.t$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 228})
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f45442a;

        /* JADX INFO: renamed from: dt */
        public int f45443dt;

        /* JADX INFO: renamed from: i */
        public int f45444i;

        /* JADX INFO: renamed from: t */
        public int f45445t;

        /* JADX INFO: renamed from: vf */
        public RecyclerView.AbstractC10038p f45446vf;

        public a(RecyclerView.AbstractC10038p abstractC10038p, int i, int i2, int i3, int i4) {
            this.f45446vf = abstractC10038p;
            this.f45442a = i;
            this.f45445t = i2;
            this.f45443dt = i3;
            this.f45444i = i4;
        }
    }
}
