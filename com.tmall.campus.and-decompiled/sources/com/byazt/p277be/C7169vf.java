package com.byazt.p277be;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.byazt.kuh.C8700a;
import com.byazt.kuh.C8701vf;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p537nb.C9098lg;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ykw.C10931a;
import com.byazt.ykw.C10932dt;
import com.byazt.ykw.C10933t;
import com.byazt.ykw.C10934vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.be.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT, 16})
public class C7169vf implements InterfaceC9804fj.vf {

    /* JADX INFO: renamed from: a */
    public C9098lg f29911a;

    /* JADX INFO: renamed from: c */
    public int f29912c;

    /* JADX INFO: renamed from: cp */
    public int f29913cp;

    /* JADX INFO: renamed from: cz */
    public int f29914cz;

    /* JADX INFO: renamed from: dt */
    public AbstractViewOnTouchListenerC8137t f29915dt;

    /* JADX INFO: renamed from: e */
    public boolean f29916e;

    /* JADX INFO: renamed from: fo */
    public AbstractViewOnTouchListenerC8137t f29917fo;

    /* JADX INFO: renamed from: g */
    public AbstractViewOnTouchListenerC8137t f29918g;

    /* JADX INFO: renamed from: h */
    public int f29919h;

    /* JADX INFO: renamed from: i */
    public AbstractViewOnTouchListenerC8137t f29920i;

    /* JADX INFO: renamed from: ju */
    public int f29922ju;

    /* JADX INFO: renamed from: l */
    public int f29923l;

    /* JADX INFO: renamed from: lg */
    public int f29924lg;

    /* JADX INFO: renamed from: mj */
    public AbstractViewOnTouchListenerC8137t f29925mj;

    /* JADX INFO: renamed from: ot */
    public int f29926ot;

    /* JADX INFO: renamed from: p */
    public boolean f29927p;

    /* JADX INFO: renamed from: pw */
    public boolean f29928pw;

    /* JADX INFO: renamed from: qa */
    public int f29929qa;

    /* JADX INFO: renamed from: t */
    public AbstractViewOnTouchListenerC8137t f29930t;

    /* JADX INFO: renamed from: td */
    public int f29931td;

    /* JADX INFO: renamed from: tn */
    public boolean f29932tn;

    /* JADX INFO: renamed from: w */
    public AbstractViewOnTouchListenerC8137t f29934w;

    /* JADX INFO: renamed from: ww */
    public int f29935ww;

    /* JADX INFO: renamed from: y */
    public AbstractViewOnTouchListenerC8137t f29936y;

    /* JADX INFO: renamed from: yz */
    public boolean f29937yz;

    /* JADX INFO: renamed from: z */
    public AbstractViewOnTouchListenerC8137t f29938z;

    /* JADX INFO: renamed from: vf */
    public final HandlerC8813gn f29933vf = new HandlerC8813gn(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: jq */
    public int f29921jq = Integer.MIN_VALUE;

    public C7169vf(JSONObject jSONObject) {
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("xCreative");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("xSetting");
            String strOptString = jSONObject.optString("dynamic_configs", "");
            if (jSONObjectOptJSONObject != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("video");
                if (jSONObjectOptJSONObject3 != null) {
                    this.f29922ju = jSONObjectOptJSONObject3.optInt("video_duration");
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("reward_full_time_type", 0);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("reward_full_play_time", 0);
                if (iOptInt == 1) {
                    this.f29919h = iOptInt2;
                    this.f29932tn = true;
                }
            }
            if (jSONObjectOptJSONObject2 != null) {
                if (jSONObjectOptJSONObject2.optInt("ad_slot_type", 0) == 8) {
                    this.f29923l = jSONObjectOptJSONObject2.optInt("iv_skip_time", 0);
                } else {
                    this.f29923l = jSONObjectOptJSONObject2.optInt("rv_skip_time", 0);
                }
            }
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            try {
                if (new JSONObject(strOptString).optBoolean("is_show_video_duration", false)) {
                    this.f29932tn = false;
                }
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m29361vf(C9098lg c9098lg, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        this.f29911a = c9098lg;
        this.f29930t = abstractViewOnTouchListenerC8137t;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36681i = abstractViewOnTouchListenerC8137t.m36681i("RVCountdown");
        this.f29915dt = abstractViewOnTouchListenerC8137tM36681i;
        if (abstractViewOnTouchListenerC8137tM36681i == null) {
            this.f29915dt = this.f29930t.m36681i("FVCountdown");
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137tM36681i2 = this.f29930t.m36681i("RVSkip");
        this.f29934w = abstractViewOnTouchListenerC8137tM36681i2;
        if (abstractViewOnTouchListenerC8137tM36681i2 == null) {
            this.f29934w = this.f29930t.m36681i("FVSkip");
        }
        this.f29920i = this.f29930t.m36681i("CycleCountDownView");
        this.f29925mj = this.f29930t.m36681i("RewardClickCountdown");
        this.f29936y = this.f29930t.m36681i("CycleSkip");
        this.f29917fo = this.f29930t.m36681i("CsjRefreshTip");
        this.f29918g = this.f29930t.m36670dt("CsjRefreshTipContainer");
        this.f29938z = this.f29930t.m36670dt("CsjRefreshTipCancel");
    }

    /* JADX INFO: renamed from: t */
    private void m29355t() {
        int i;
        int i2;
        int i3;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t;
        if (this.f29932tn) {
            i = this.f29919h;
            i2 = this.f29929qa;
        } else {
            i = this.f29922ju;
            i2 = this.f29924lg;
        }
        C9098lg c9098lg = this.f29911a;
        if (c9098lg != null && (abstractViewOnTouchListenerC8137t = this.f29930t) != null) {
            c9098lg.m42665vf(abstractViewOnTouchListenerC8137t, "videoProgress", Integer.valueOf(i2));
        }
        int i4 = i2 + this.f29914cz;
        int iMax = Math.max(0, i - i4);
        boolean z = i4 >= this.f29923l || iMax == 0 || this.f29921jq <= 0;
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t2 = this.f29915dt;
        if ((abstractViewOnTouchListenerC8137t2 instanceof C10934vf) && this.f29921jq != Integer.MIN_VALUE) {
            abstractViewOnTouchListenerC8137t2.m36660a(0);
            ((C10934vf) this.f29915dt).mo53370vf(iMax, i4, this.f29921jq);
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t3 = this.f29934w;
        if (abstractViewOnTouchListenerC8137t3 instanceof C8700a) {
            ((C8700a) abstractViewOnTouchListenerC8137t3).m40336dt(z);
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t4 = this.f29925mj;
        if ((abstractViewOnTouchListenerC8137t4 instanceof C10932dt) && (i3 = this.f29921jq) != Integer.MIN_VALUE) {
            ((C10932dt) abstractViewOnTouchListenerC8137t4).mo53370vf(iMax, i4, i3);
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t5 = this.f29920i;
        if (abstractViewOnTouchListenerC8137t5 instanceof C10931a) {
            ((C10931a) abstractViewOnTouchListenerC8137t5).m53369vf(i, i4, iMax, z);
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t6 = this.f29936y;
        if (abstractViewOnTouchListenerC8137t6 instanceof C8701vf) {
            ((C8701vf) abstractViewOnTouchListenerC8137t6).m40337a(this.f29912c, this.f29926ot);
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t7 = this.f29918g;
        if (abstractViewOnTouchListenerC8137t7 != null) {
            abstractViewOnTouchListenerC8137t7.m36660a(this.f29927p ? 0 : 8);
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t8 = this.f29938z;
        if (abstractViewOnTouchListenerC8137t8 != null) {
            abstractViewOnTouchListenerC8137t8.m36660a(this.f29928pw ? 0 : 8);
        }
        AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t9 = this.f29917fo;
        if (abstractViewOnTouchListenerC8137t9 instanceof C10933t) {
            ((C10933t) abstractViewOnTouchListenerC8137t9).m53371vf(this.f29913cp, this.f29935ww, this.f29931td, this.f29916e, this.f29937yz);
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what != 100) {
            return;
        }
        this.f29933vf.sendEmptyMessageDelayed(100, 200L);
        m29355t();
    }

    /* JADX INFO: renamed from: vf */
    public void m29357vf() {
        if (m29354dt()) {
            this.f29933vf.sendEmptyMessage(100);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29356a() {
        this.f29933vf.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: dt */
    private boolean m29354dt() {
        return (this.f29915dt == null && this.f29934w == null && this.f29920i == null && this.f29936y == null && this.f29917fo == null) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public void m29359vf(int i, int i2, int i3, int i4) {
        this.f29924lg = i;
        this.f29929qa = i2;
        this.f29914cz = i3;
        this.f29921jq = i4;
    }

    /* JADX INFO: renamed from: vf */
    public void m29358vf(int i, int i2) {
        this.f29912c = i;
        this.f29926ot = i2;
    }

    /* JADX INFO: renamed from: vf */
    public void m29360vf(int i, boolean z, int i2, int i3, boolean z2, boolean z3, boolean z4) {
        this.f29913cp = i;
        this.f29935ww = i2;
        this.f29931td = i3;
        this.f29927p = z2;
        this.f29916e = z3;
        this.f29928pw = z4;
        this.f29937yz = z;
    }
}
