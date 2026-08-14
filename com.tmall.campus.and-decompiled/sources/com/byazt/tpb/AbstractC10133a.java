package com.byazt.tpb;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7117vc;
import com.byazt.p326dk.C7521vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.C9098lg;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p662ss.C10002i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p678tk.EnumC10123a;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p703uo.DialogC10251w;
import com.byazt.p815zl.C11095w;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tpb.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 63})
public abstract class AbstractC10133a {

    /* JADX INFO: renamed from: fo */
    public C9098lg f45816fo;

    /* JADX INFO: renamed from: g */
    public C7117vc f45817g;

    /* JADX INFO: renamed from: h */
    public AtomicBoolean f45818h;

    /* JADX INFO: renamed from: ju */
    public vf f45819ju;

    /* JADX INFO: renamed from: l */
    public String f45820l;

    /* JADX INFO: renamed from: lg */
    public String f45821lg;

    /* JADX INFO: renamed from: mj */
    public C7088k f45822mj;

    /* JADX INFO: renamed from: qa */
    public Map<String, Object> f45823qa;

    /* JADX INFO: renamed from: y */
    public Activity f45824y;

    /* JADX INFO: renamed from: z */
    public String f45825z;

    /* JADX INFO: renamed from: a */
    public boolean mo34068a() {
        return false;
    }

    /* JADX INFO: renamed from: dt */
    public void mo34069dt() {
    }

    /* JADX INFO: renamed from: i */
    public void mo34070i() {
    }

    /* JADX INFO: renamed from: mj */
    public int mo34077mj() {
        return 0;
    }

    /* JADX INFO: renamed from: t */
    public void mo34071t() {
    }

    /* JADX INFO: renamed from: vf */
    public abstract String mo34073vf();

    /* JADX INFO: renamed from: w */
    public boolean mo34078w() {
        return true;
    }

    public AbstractC10133a(Activity activity, C7088k c7088k) {
        this.f45819ju = new vf(false, 0, "");
        this.f45818h = new AtomicBoolean(false);
        this.f45824y = activity;
        this.f45822mj = c7088k;
    }

    public AbstractC10133a(Activity activity, C7088k c7088k, C7117vc c7117vc) {
        this(activity, c7088k);
        this.f45817g = c7117vc;
    }

    /* JADX INFO: renamed from: t */
    public void m49470t(String str) {
        this.f45820l = str;
    }

    /* JADX INFO: renamed from: dt */
    public void m49468dt(String str) {
        this.f45825z = str;
    }

    /* JADX INFO: renamed from: a */
    public vf mo49466a(AbstractC10135fo abstractC10135fo) {
        return new vf(false, 0, "");
    }

    /* JADX INFO: renamed from: vf */
    public vf mo34072vf(AbstractC10135fo abstractC10135fo) {
        return new vf(false, 0, "");
    }

    /* JADX INFO: renamed from: vf */
    public void m49475vf(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        Map<String, Object> map2 = this.f45823qa;
        if (map2 == null) {
            this.f45823qa = map;
        } else {
            map2.putAll(map);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo34076a(String str) {
        this.f45821lg = str;
    }

    /* JADX INFO: renamed from: y */
    public String m49476y() {
        if (!TextUtils.isEmpty(this.f45821lg)) {
            return this.f45821lg;
        }
        return mo34073vf();
    }

    /* JADX INFO: renamed from: t */
    public vf m49469t(final AbstractC10135fo abstractC10135fo) {
        if (!mo34078w()) {
            return new vf(false, 0, "");
        }
        final DialogC10251w dialogC10251w = new DialogC10251w(this.f45824y);
        mo49473vf(dialogC10251w);
        final FrameLayout frameLayout = new FrameLayout(this.f45824y);
        dialogC10251w.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.byazt.tpb.a.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                C9098lg c9098lg = AbstractC10133a.this.f45816fo;
                if (c9098lg != null) {
                    c9098lg.m42669vf((InterfaceC9095jq) null);
                }
            }
        });
        C7521vf c7521vf = new C7521vf();
        c7521vf.m32190vf(this.f45817g.m28908dt());
        c7521vf.m32184a(this.f45817g.m28909i());
        c7521vf.m32187t(this.f45817g.m28908dt());
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C10002i.m48295vf(c7521vf, new C10002i.vf() { // from class: com.byazt.tpb.a.2
            @Override // com.byazt.p662ss.C10002i.vf
            /* JADX INFO: renamed from: vf */
            public void mo48229vf(JSONObject jSONObject) {
                if (AbstractC10133a.this.f45818h.get()) {
                    return;
                }
                if (jSONObject == null) {
                    AbstractC10133a.this.f45819ju = new vf(false, 0, "");
                    countDownLatch.countDown();
                } else {
                    AbstractC10133a.this.m49474vf(dialogC10251w, frameLayout, abstractC10135fo, jSONObject);
                    AbstractC10133a abstractC10133a = AbstractC10133a.this;
                    abstractC10133a.f45819ju = new vf(true, abstractC10133a.mo34077mj(), AbstractC10133a.this.f45817g.m28908dt(), dialogC10251w);
                    countDownLatch.countDown();
                }
            }
        });
        try {
            countDownLatch.await(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            C8826qa.m41139vf(e);
        }
        this.f45818h.set(true);
        return this.f45819ju;
    }

    /* JADX INFO: renamed from: vf */
    public void m49474vf(final DialogC10251w dialogC10251w, final ViewGroup viewGroup, final AbstractC10135fo abstractC10135fo, final JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            jSONObject2 = new JSONObject(m49476y());
        } catch (JSONException unused) {
            jSONObject2 = new JSONObject();
        }
        final View viewM49471vf = m49471vf(jSONObject, jSONObject2, new InterfaceC9095jq() { // from class: com.byazt.tpb.a.3
            @Override // com.byazt.p537nb.InterfaceC9095jq
            /* JADX INFO: renamed from: vf */
            public void mo27536vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
            }

            @Override // com.byazt.p537nb.InterfaceC9095jq
            /* JADX INFO: renamed from: vf */
            public void mo27537vf(C9101qa c9101qa, InterfaceC9095jq.a aVar, InterfaceC9095jq.vf vfVar) {
                JSONObject jSONObjectM42687t = c9101qa.m42687t();
                if (jSONObjectM42687t == null) {
                    return;
                }
                String strOptString = jSONObjectM42687t.optString("type");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("event_template");
                boolean zOptBoolean = jSONObjectM42687t.optBoolean("uchain", false);
                if (jSONObjectOptJSONObject != null && zOptBoolean && AbstractC10133a.this.f45822mj != null) {
                    dialogC10251w.dismiss();
                    C11136po.m54585yz();
                    EnumC10123a.INSTANCE.m49304vf(jSONObjectOptJSONObject);
                    HashMap map = new HashMap();
                    map.put("reward_dialog_callback", abstractC10135fo);
                    C10556t.m51584vf(strOptString, AbstractC10133a.this.f45822mj.m28288ll(), map);
                    return;
                }
                strOptString.hashCode();
                if (!strOptString.equals("exit_watch")) {
                    if (strOptString.equals("continue_watch")) {
                        dialogC10251w.dismiss();
                        AbstractC10133a.this.mo49467dt(abstractC10135fo);
                        return;
                    }
                    return;
                }
                dialogC10251w.dismiss();
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30359a();
                }
            }
        });
        if (viewM49471vf == null) {
            return;
        }
        this.f45824y.getWindow().getDecorView().post(new Runnable() { // from class: com.byazt.tpb.a.4
            @Override // java.lang.Runnable
            public void run() {
                AbstractC10133a.this.m49472vf(dialogC10251w, viewM49471vf, viewGroup);
                viewGroup.addView(viewM49471vf);
                dialogC10251w.m50121vf(viewGroup);
                dialogC10251w.show();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void mo49473vf(DialogC10251w dialogC10251w) {
        dialogC10251w.getWindow().setBackgroundDrawable(new ColorDrawable(0));
    }

    /* JADX INFO: renamed from: dt */
    public void mo49467dt(AbstractC10135fo abstractC10135fo) {
        if (abstractC10135fo != null) {
            abstractC10135fo.mo30361vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    public View m49471vf(JSONObject jSONObject, JSONObject jSONObject2, InterfaceC9095jq interfaceC9095jq) {
        C9098lg c9098lg = new C9098lg(this.f45824y);
        this.f45816fo = c9098lg;
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137tM42662vf = c9098lg.m42662vf(jSONObject);
        this.f45816fo.m42669vf(interfaceC9095jq);
        this.f45816fo.m42657a(jSONObject2);
        if (abstractViewOnTouchListenerC8137tM42662vf == null) {
            return null;
        }
        return abstractViewOnTouchListenerC8137tM42662vf.m36677g();
    }

    /* JADX INFO: renamed from: vf */
    public void m49472vf(Dialog dialog, final View view, final View view2) {
        if (dialog == null || view == null) {
            return;
        }
        if (this.f45822mj.m28362qw() == 1) {
            WindowManager.LayoutParams attributes = dialog.getWindow().getAttributes();
            attributes.y = C11112ab.m54256t(this.f45824y, -20.0f);
            dialog.getWindow().setAttributes(attributes);
        }
        if (this.f45822mj.m28362qw() == 2) {
            view.measure(0, 0);
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, view.getMeasuredHeight()));
            view.setVisibility(4);
            view.post(new AbstractRunnableC10183mj("scaleView") { // from class: com.byazt.tpb.a.5
                @Override // java.lang.Runnable
                public void run() {
                    view.setVisibility(0);
                    View view3 = view2;
                    if (view3 != null) {
                        float height = view3.getHeight();
                        if (view.getHeight() > height) {
                            float height2 = height / view.getHeight();
                            view.setScaleY(height2);
                            view.setScaleX(height2);
                            view.setPivotY(0.0f);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.byazt.tpb.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public int f45843a;

        /* JADX INFO: renamed from: dt */
        public Dialog f45844dt;

        /* JADX INFO: renamed from: t */
        public String f45845t;

        /* JADX INFO: renamed from: vf */
        public boolean f45846vf;

        public vf(boolean z, int i, String str, Dialog dialog) {
            this.f45846vf = z;
            this.f45843a = i;
            this.f45845t = str;
            this.f45844dt = dialog;
        }

        public vf(boolean z, int i, String str) {
            this(z, i, str, null);
        }

        /* JADX INFO: renamed from: vf */
        public int m49481vf() {
            return this.f45843a;
        }

        /* JADX INFO: renamed from: a */
        public String m49477a() {
            return this.f45845t;
        }

        /* JADX INFO: renamed from: t */
        public boolean m49480t() {
            return this.f45846vf;
        }

        /* JADX INFO: renamed from: dt */
        public boolean m49478dt() {
            Dialog dialog = this.f45844dt;
            if (dialog == null) {
                return false;
            }
            return dialog.isShowing();
        }

        /* JADX INFO: renamed from: i */
        public void m49479i() {
            Dialog dialog = this.f45844dt;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }
}
