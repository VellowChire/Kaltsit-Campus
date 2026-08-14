package com.byazt.p664sv;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sv.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public abstract class AbstractC10058y {

    /* JADX INFO: renamed from: a */
    public final Rect f45471a;

    /* JADX INFO: renamed from: t */
    public int f45472t;

    /* JADX INFO: renamed from: vf */
    public final RecyclerView.AbstractC10029g f45473vf;

    /* JADX INFO: renamed from: a */
    public abstract int mo48998a(View view);

    /* JADX INFO: renamed from: dt */
    public abstract int mo48999dt();

    /* JADX INFO: renamed from: dt */
    public abstract int mo49000dt(View view);

    /* JADX INFO: renamed from: i */
    public abstract int mo49001i();

    /* JADX INFO: renamed from: i */
    public abstract int mo49002i(View view);

    /* JADX INFO: renamed from: mj */
    public abstract int mo49003mj();

    /* JADX INFO: renamed from: t */
    public abstract int mo49004t();

    /* JADX INFO: renamed from: t */
    public abstract int mo49005t(View view);

    /* JADX INFO: renamed from: vf */
    public abstract int mo49006vf(View view);

    /* JADX INFO: renamed from: vf */
    public abstract void mo49008vf(int i);

    /* JADX INFO: renamed from: w */
    public abstract int mo49009w();

    /* JADX INFO: renamed from: w */
    public abstract int mo49010w(View view);

    /* JADX INFO: renamed from: y */
    public abstract int mo49011y();

    private AbstractC10058y(RecyclerView.AbstractC10029g abstractC10029g) {
        this.f45472t = Integer.MIN_VALUE;
        this.f45471a = new Rect();
        this.f45473vf = abstractC10029g;
    }

    /* JADX INFO: renamed from: vf */
    public void m49007vf() {
        this.f45472t = mo49009w();
    }

    /* JADX INFO: renamed from: a */
    public int m48997a() {
        if (Integer.MIN_VALUE == this.f45472t) {
            return 0;
        }
        return mo49009w() - this.f45472t;
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC10058y m48996vf(RecyclerView.AbstractC10029g abstractC10029g, int i) {
        if (i == 0) {
            return m48995vf(abstractC10029g);
        }
        if (i == 1) {
            return m48994a(abstractC10029g);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC10058y m48995vf(RecyclerView.AbstractC10029g abstractC10029g) {
        return new AbstractC10058y(abstractC10029g) { // from class: com.byazt.sv.y.1
            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: dt */
            public int mo48999dt() {
                return this.f45473vf.m48549cp() - this.f45473vf.m48628ww();
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: i */
            public int mo49001i() {
                return this.f45473vf.m48549cp();
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: vf */
            public void mo49008vf(int i) {
                this.f45473vf.m48562g(i);
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: t */
            public int mo49004t() {
                return this.f45473vf.m48558e();
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: i */
            public int mo49002i(View view) {
                RecyclerView.C10028fo c10028fo = (RecyclerView.C10028fo) view.getLayoutParams();
                return this.f45473vf.m48567i(view) + ((ViewGroup.MarginLayoutParams) c10028fo).leftMargin + ((ViewGroup.MarginLayoutParams) c10028fo).rightMargin;
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: w */
            public int mo49010w(View view) {
                RecyclerView.C10028fo c10028fo = (RecyclerView.C10028fo) view.getLayoutParams();
                return this.f45473vf.m48625w(view) + ((ViewGroup.MarginLayoutParams) c10028fo).topMargin + ((ViewGroup.MarginLayoutParams) c10028fo).bottomMargin;
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: a */
            public int mo48998a(View view) {
                return this.f45473vf.m48561g(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C10028fo) view.getLayoutParams())).rightMargin;
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: vf */
            public int mo49006vf(View view) {
                return this.f45473vf.m48577mj(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C10028fo) view.getLayoutParams())).leftMargin;
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: t */
            public int mo49005t(View view) {
                this.f45473vf.m48609vf(view, true, this.f45471a);
                return this.f45471a.right;
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: dt */
            public int mo49000dt(View view) {
                this.f45473vf.m48609vf(view, true, this.f45471a);
                return this.f45471a.left;
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: w */
            public int mo49009w() {
                return (this.f45473vf.m48549cp() - this.f45473vf.m48558e()) - this.f45473vf.m48628ww();
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: mj */
            public int mo49003mj() {
                return this.f45473vf.m48628ww();
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: y */
            public int mo49011y() {
                return this.f45473vf.m48548c();
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC10058y m48994a(RecyclerView.AbstractC10029g abstractC10029g) {
        return new AbstractC10058y(abstractC10029g) { // from class: com.byazt.sv.y.2
            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: dt */
            public int mo48999dt() {
                return this.f45473vf.m48582p() - this.f45473vf.m48593td();
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: i */
            public int mo49001i() {
                return this.f45473vf.m48582p();
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: vf */
            public void mo49008vf(int i) {
                this.f45473vf.m48560fo(i);
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: t */
            public int mo49004t() {
                return this.f45473vf.m48583pw();
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: i */
            public int mo49002i(View view) {
                RecyclerView.C10028fo c10028fo = (RecyclerView.C10028fo) view.getLayoutParams();
                return this.f45473vf.m48625w(view) + ((ViewGroup.MarginLayoutParams) c10028fo).topMargin + ((ViewGroup.MarginLayoutParams) c10028fo).bottomMargin;
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: w */
            public int mo49010w(View view) {
                RecyclerView.C10028fo c10028fo = (RecyclerView.C10028fo) view.getLayoutParams();
                return this.f45473vf.m48567i(view) + ((ViewGroup.MarginLayoutParams) c10028fo).leftMargin + ((ViewGroup.MarginLayoutParams) c10028fo).rightMargin;
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: a */
            public int mo48998a(View view) {
                return this.f45473vf.m48559fo(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C10028fo) view.getLayoutParams())).bottomMargin;
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: vf */
            public int mo49006vf(View view) {
                return this.f45473vf.m48629y(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C10028fo) view.getLayoutParams())).topMargin;
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: t */
            public int mo49005t(View view) {
                this.f45473vf.m48609vf(view, true, this.f45471a);
                return this.f45471a.bottom;
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: dt */
            public int mo49000dt(View view) {
                this.f45473vf.m48609vf(view, true, this.f45471a);
                return this.f45471a.top;
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: w */
            public int mo49009w() {
                return (this.f45473vf.m48582p() - this.f45473vf.m48583pw()) - this.f45473vf.m48593td();
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: mj */
            public int mo49003mj() {
                return this.f45473vf.m48593td();
            }

            @Override // com.byazt.p664sv.AbstractC10058y
            /* JADX INFO: renamed from: y */
            public int mo49011y() {
                return this.f45473vf.m48581ot();
            }
        };
    }
}
