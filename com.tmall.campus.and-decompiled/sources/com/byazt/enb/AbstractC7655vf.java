package com.byazt.enb;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import com.byazt.abx.InterfaceC6959vf;
import com.byazt.opg.UpieVideoView;
import com.byazt.p271az.C7088k;
import com.byazt.p289bu.C7279dt;
import com.byazt.p289bu.C7281vf;
import com.byazt.p386gf.C7966vf;
import com.byazt.p399gv.C8070l;
import com.byazt.p399gv.C8076z;
import com.byazt.p427hz.C8193i;
import com.byazt.p427hz.C8196w;
import com.byazt.p427hz.InterfaceC8191a;
import com.byazt.p465jp.InterfaceC8550a;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p575oy.C9390c;
import com.byazt.p611qp.InterfaceC9638i;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p716vd.InterfaceC10317a;
import com.byazt.p716vd.SSRenderTextureView;
import com.byazt.p749wp.C10498w;
import com.byazt.p749wp.InterfaceC10492a;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.p818zo.C11152cz;
import com.byazt.wwl.C10582vf;
import com.byazt.yvs.C11009t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.enb.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1553, 16})
public abstract class AbstractC7655vf implements InterfaceC8551t, InterfaceC9804fj.vf, C7966vf.vf, InterfaceC10492a {

    /* JADX INFO: renamed from: a */
    public SurfaceHolder f32595a;

    /* JADX INFO: renamed from: cp */
    public C8196w f32597cp;

    /* JADX INFO: renamed from: dt */
    public InterfaceC9641mj f32599dt;

    /* JADX INFO: renamed from: e */
    public volatile String f32600e;

    /* JADX INFO: renamed from: g */
    public WeakReference<Context> f32602g;

    /* JADX INFO: renamed from: i */
    public C10498w f32604i;

    /* JADX INFO: renamed from: p */
    public vf f32611p;

    /* JADX INFO: renamed from: pw */
    public InterfaceC8191a f32612pw;

    /* JADX INFO: renamed from: qa */
    public long f32613qa;

    /* JADX INFO: renamed from: t */
    public SurfaceTexture f32614t;

    /* JADX INFO: renamed from: w */
    public C7088k f32618w;

    /* JADX INFO: renamed from: z */
    public List<Runnable> f32621z;

    /* JADX INFO: renamed from: vf */
    public final HandlerC8813gn f32617vf = new HandlerC8813gn(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: mj */
    public long f32609mj = 0;

    /* JADX INFO: renamed from: y */
    public long f32620y = 0;

    /* JADX INFO: renamed from: fo */
    public boolean f32601fo = false;

    /* JADX INFO: renamed from: l */
    public boolean f32607l = true;

    /* JADX INFO: renamed from: ju */
    public long f32606ju = 0;

    /* JADX INFO: renamed from: h */
    public boolean f32603h = false;

    /* JADX INFO: renamed from: lg */
    public boolean f32608lg = false;

    /* JADX INFO: renamed from: cz */
    public boolean f32598cz = false;

    /* JADX INFO: renamed from: jq */
    public volatile boolean f32605jq = false;

    /* JADX INFO: renamed from: tn */
    public boolean f32616tn = false;

    /* JADX INFO: renamed from: c */
    public boolean f32596c = false;

    /* JADX INFO: renamed from: ot */
    public C7281vf f32610ot = new C7281vf();

    /* JADX INFO: renamed from: ww */
    public Runnable f32619ww = new Runnable() { // from class: com.byazt.enb.vf.1
        @Override // java.lang.Runnable
        public void run() {
            C8826qa.m41138vf("BaseController", "resumeVideo: run ", Boolean.valueOf(AbstractC7655vf.this.f32601fo));
            AbstractC7655vf.this.m33195n();
        }
    };

    /* JADX INFO: renamed from: td */
    public final AtomicBoolean f32615td = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.byazt.enb.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo33220vf(long j, long j2);
    }

    /* JADX INFO: renamed from: ab */
    public Map<String, Object> mo33181ab() {
        return null;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: dt */
    public boolean mo33185dt() {
        return false;
    }

    @Override // com.byazt.p386gf.C7966vf.vf
    public boolean getHasUseCustomizeVideo() {
        return false;
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: i */
    public boolean mo33191i() {
        return false;
    }

    /* JADX INFO: renamed from: td */
    public boolean mo33205td() {
        return true;
    }

    /* JADX INFO: renamed from: ww */
    public void m33215ww() {
        if (this.f32599dt == null) {
            return;
        }
        if (m33170p()) {
            SurfaceTexture surfaceTexture = this.f32614t;
            if (surfaceTexture == null || surfaceTexture == this.f32599dt.getSurfaceTexture()) {
                return;
            }
            this.f32599dt.setSurface(this.f32614t);
            return;
        }
        SurfaceHolder surfaceHolder = this.f32595a;
        if (surfaceHolder == null || surfaceHolder == this.f32599dt.getSurfaceHolder()) {
            return;
        }
        this.f32599dt.setDisplay(this.f32595a);
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC8191a m33207vf(String str) {
        C7088k c7088k;
        if (!C9390c.m44357a().m52234cp() || (c7088k = this.f32618w) == null) {
            return null;
        }
        long cachedSize = C8076z.m36216vf(c7088k.m28133ay()).getCachedSize(this.f32597cp);
        int iM30240vf = C7279dt.m30240vf(this.f32618w, this.f32597cp, cachedSize);
        InterfaceC9638i currentVideoInfo = this.f32597cp.getCurrentVideoInfo();
        double video_duration = currentVideoInfo != null ? currentVideoInfo.getVideo_duration() : -1.0d;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("video_source", str);
        } catch (JSONException unused) {
        }
        return new C8193i.vf().m37213vf("video_life").m37211vf(C11136po.m54586z(this.f32618w)).m37207dt(C11136po.m54554vf(this.f32618w, "")).m37209t(this.f32618w.mo28151cp()).m37205a(this.f32618w.mo28171dt()).m37204a(this.f32618w.m28133ay()).m37208t(iM30240vf).m37212vf(cachedSize).m37210vf(video_duration).m37206dt(this.f32618w.m28383sm()).m37214vf(jSONObject).m37215vf();
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8191a m33171vf(C7088k c7088k) {
        if (!C9390c.m44357a().m52234cp() || c7088k == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("video_source", "assist");
        } catch (JSONException unused) {
        }
        return new C8193i.vf().m37213vf("video_life").m37211vf(C11136po.m54586z(c7088k)).m37207dt(C11136po.m54554vf(c7088k, "")).m37209t(c7088k.mo28151cp()).m37205a(c7088k.mo28171dt()).m37204a(c7088k.m28133ay()).m37208t(-1).m37212vf(-1L).m37210vf(-1.0d).m37206dt(c7088k.m28383sm()).m37214vf(jSONObject).m37215vf();
    }

    /* JADX INFO: renamed from: p */
    private boolean m33170p() {
        C10498w c10498w = this.f32604i;
        if (c10498w == null) {
            return false;
        }
        InterfaceC10317a interfaceC10317aM51378cz = c10498w.m51378cz();
        return (interfaceC10317aM51378cz instanceof SSRenderTextureView) || (interfaceC10317aM51378cz instanceof UpieVideoView);
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: z */
    public long mo33219z() {
        return this.f32609mj;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: a */
    public void mo33175a(long j) {
        this.f32609mj = j;
        long j2 = this.f32620y;
        if (j2 > j) {
            j = j2;
        }
        this.f32620y = j;
    }

    /* JADX INFO: renamed from: yz */
    public boolean m33218yz() {
        WeakReference<Context> weakReference = this.f32602g;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public void m33213vf(Runnable runnable) {
        if (runnable == null || this.f32618w == null) {
            return;
        }
        if ((this.f32604i.mo51331ju() && this.f32601fo) || C8070l.m36175vf(this.f32618w) || C10582vf.m51629a(this.f32618w)) {
            runnable.run();
        } else {
            m33178a(runnable);
        }
    }

    /* JADX INFO: renamed from: mg */
    public boolean m33194mg() {
        if ((this.f32604i.mo51331ju() && this.f32601fo) || C8070l.m36175vf(this.f32618w) || C10582vf.m51629a(this.f32618w)) {
            m33217y(false);
            m33189gn();
            return true;
        }
        m33179a("not exec pending");
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m33178a(Runnable runnable) {
        if (this.f32621z == null) {
            this.f32621z = new ArrayList();
        }
        this.f32621z.add(runnable);
    }

    /* JADX INFO: renamed from: gn */
    public void m33189gn() {
        C8826qa.m41136vf("BaseController", "execPendingActions: before ");
        List<Runnable> list = this.f32621z;
        if (list == null || list.isEmpty() || this.f32605jq) {
            return;
        }
        C8826qa.m41136vf("BaseController", "execPendingActions:  exec");
        C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.enb.vf.2
            @Override // java.lang.Runnable
            public void run() {
                AbstractC7655vf.this.m33169e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m33169e() {
        Iterator it = new ArrayList(this.f32621z).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f32621z.clear();
    }

    /* JADX INFO: renamed from: y */
    public void m33217y(boolean z) {
        this.f32605jq = z;
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: vf */
    public void mo33212vf(InterfaceC8550a interfaceC8550a, SurfaceTexture surfaceTexture) {
        this.f32601fo = true;
        this.f32614t = surfaceTexture;
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            interfaceC9641mj.setSurface(surfaceTexture);
            this.f32599dt.setSurfaceValid(this.f32601fo);
        }
        C8826qa.m41136vf("BaseController", "surfaceTextureCreated: ");
        m33189gn();
    }

    @Override // com.byazt.p465jp.InterfaceC8552vf
    /* JADX INFO: renamed from: a */
    public void mo33177a(InterfaceC8550a interfaceC8550a, SurfaceTexture surfaceTexture) {
        this.f32601fo = false;
        C8826qa.m41136vf("BaseController", "surfaceTextureDestroyed: ");
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            interfaceC9641mj.setSurfaceValid(false);
        }
        this.f32614t = null;
        m33189gn();
    }

    /* JADX INFO: renamed from: n */
    public void m33195n() {
        this.f32617vf.postAtFrontOfQueue(new Runnable() { // from class: com.byazt.enb.vf.3
            @Override // java.lang.Runnable
            public void run() {
                AbstractC7655vf abstractC7655vf = AbstractC7655vf.this;
                if (abstractC7655vf.f32599dt != null) {
                    C8826qa.m41138vf("BaseController", "resumeVideo: execResumePlay", Boolean.valueOf(abstractC7655vf.f32601fo));
                    AbstractC7655vf.this.f32599dt.play();
                }
            }
        });
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: cz */
    public InterfaceC9641mj mo33183cz() {
        return this.f32599dt;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C10498w mo33192jq() {
        return this.f32604i;
    }

    /* JADX INFO: renamed from: s */
    public boolean m33199s() {
        return this.f32607l;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: vf */
    public void mo33214vf(boolean z) {
        this.f32607l = z;
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            c10498w.m51379dt(z);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: t */
    public void mo33201t(long j) {
        this.f32606ju = j;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: qa */
    public boolean mo33197qa() {
        return this.f32608lg;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: dt */
    public void mo33184dt(long j) {
        this.f32613qa = j;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: l */
    public long mo33193l() {
        if (mo33183cz() == null) {
            return 0L;
        }
        return mo33183cz().getTotalBufferTime();
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: tn */
    public boolean mo33206tn() {
        return this.f32598cz;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: a */
    public void mo33180a(boolean z) {
        this.f32598cz = z;
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            interfaceC9641mj.setQuietPlay(z);
        }
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: h */
    public long mo33190h() {
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj == null) {
            return 0L;
        }
        return interfaceC9641mj.getVideoDuration();
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: c */
    public boolean mo33182c() {
        return this.f32616tn;
    }

    @Override // com.byazt.p465jp.InterfaceC8551t
    /* JADX INFO: renamed from: t */
    public void mo33204t(boolean z) {
        this.f32616tn = z;
    }

    /* JADX INFO: renamed from: g */
    public void m33188g(boolean z) {
        this.f32596c = z;
    }

    /* JADX INFO: renamed from: a */
    public void m33179a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("error", str);
        } catch (JSONException unused) {
        }
        C10944h.m53426vf().m53489vf("video", jSONObject, (Throwable) null);
    }

    /* JADX INFO: renamed from: vf */
    public void m33208vf(int i, int i2, String str, JSONArray jSONArray) {
        if (this.f32602g == null) {
            return;
        }
        C11152cz.vf vfVar = new C11152cz.vf();
        vfVar.m54737a(mo33193l());
        vfVar.m54753t(mo33190h());
        vfVar.m54757vf(mo33219z());
        vfVar.m54756vf(i);
        vfVar.m54736a(i2);
        vfVar.m54759vf(jSONArray);
        if (this.f32610ot.m30263vf(256)) {
            return;
        }
        this.f32610ot.m30261t(256);
        C7279dt.m30248vf(mo33192jq(), vfVar, str, !this.f32610ot.m30263vf(2) ? 1 : 0, this.f32610ot.m30263vf(128));
    }

    /* JADX INFO: renamed from: xj */
    public void m33216xj() {
        C11152cz.vf vfVar = new C11152cz.vf();
        vfVar.m54757vf(mo33219z());
        vfVar.m54753t(mo33190h());
        vfVar.m54737a(mo33193l());
        vfVar.m54762w(mo34016ju());
        C8196w c8196wM30223a = C7279dt.m30223a(this.f32604i);
        if (c8196wM30223a != null) {
            c8196wM30223a.putExtra("EXTRA_PLAY_ACTION", mo33181ab());
        }
        C7279dt.m30233dt(this.f32604i, vfVar);
    }

    /* JADX INFO: renamed from: a */
    public void m33174a(int i) {
        if (this.f32610ot.m30260dt(1)) {
            if (!this.f32607l) {
                i *= 10;
            }
            m33208vf(-900001, i, "only play start", (JSONArray) null);
        }
        JSONArray jSONArray = new JSONArray();
        if (this.f32610ot.m30263vf(1)) {
            return;
        }
        String strM54473a = C11136po.m54473a(this.f32618w);
        JSONObject jSONObjectM33172vf = m33172vf(4, strM54473a);
        if (jSONObjectM33172vf != null) {
            jSONArray.put(jSONObjectM33172vf);
        }
        JSONObject jSONObjectM33172vf2 = m33172vf(2, strM54473a);
        if (jSONObjectM33172vf2 != null) {
            jSONArray.put(jSONObjectM33172vf2);
        }
        JSONObject jSONObjectM33172vf3 = m33172vf(8, strM54473a);
        if (jSONObjectM33172vf3 != null) {
            jSONArray.put(jSONObjectM33172vf3);
        }
        JSONObject jSONObjectM33172vf4 = m33172vf(32, strM54473a);
        if (jSONObjectM33172vf4 != null) {
            jSONArray.put(jSONObjectM33172vf4);
        }
        JSONObject jSONObjectM33172vf5 = m33172vf(64, strM54473a);
        if (jSONObjectM33172vf5 != null) {
            jSONArray.put(jSONObjectM33172vf5);
        }
        JSONObject jSONObjectM33172vf6 = m33172vf(128, strM54473a);
        if (jSONObjectM33172vf6 != null) {
            jSONArray.put(jSONObjectM33172vf6);
        }
        m33208vf(-900002, -701, "lack play start", jSONArray);
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m33172vf(int i, String str) {
        String str2;
        try {
            if (this.f32610ot.m30263vf(128)) {
                str2 = "endcard_skip";
            } else if (this.f32610ot.m30263vf(8)) {
                str2 = "feed_continue";
            } else if (this.f32610ot.m30263vf(4)) {
                str2 = "feed_pause";
            } else if (this.f32610ot.m30263vf(2)) {
                str2 = "feed_play";
            } else if (this.f32610ot.m30263vf(64)) {
                str2 = "feed_over";
            } else {
                str2 = this.f32610ot.m30263vf(32) ? "feed_break" : null;
            }
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("tag", str);
                jSONObject.putOpt("label", str2);
                jSONObject.putOpt("time", this.f32610ot.m30259a(i));
                return jSONObject;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public void m33203t(Map<String, Object> map) {
        C11152cz.vf vfVar = new C11152cz.vf();
        vfVar.m54757vf(mo33219z());
        vfVar.m54753t(mo33190h());
        vfVar.m54737a(mo33193l());
        C8196w c8196wM30223a = C7279dt.m30223a(this.f32604i);
        if (c8196wM30223a != null) {
            c8196wM30223a.putExtra("EXTRA_PLAY_ACTION", mo33181ab());
        }
        if (map != null) {
            vfVar.m54758vf(map);
        }
        m33210vf(this.f32604i, vfVar);
    }

    /* JADX INFO: renamed from: vf */
    public void m33210vf(InterfaceC6959vf interfaceC6959vf, C11152cz.vf vfVar) {
        this.f32610ot.m30261t(4);
        C7279dt.m30247vf(this.f32604i, vfVar, !this.f32610ot.m30263vf(2) ? 1 : 0);
    }

    /* JADX INFO: renamed from: fj */
    public void m33186fj() {
        C11152cz.vf vfVar = new C11152cz.vf();
        vfVar.m54757vf(mo33219z());
        vfVar.m54753t(mo33190h());
        vfVar.m54737a(mo33193l());
        C8196w c8196wM30223a = C7279dt.m30223a(this.f32604i);
        if (c8196wM30223a != null) {
            c8196wM30223a.putExtra("EXTRA_PLAY_ACTION", mo33181ab());
        }
        m33176a(mo33192jq(), vfVar);
    }

    /* JADX INFO: renamed from: a */
    public void m33176a(InterfaceC6959vf interfaceC6959vf, C11152cz.vf vfVar) {
        this.f32610ot.m30261t(8);
        C7279dt.m30227a(mo33192jq(), vfVar);
    }

    /* JADX INFO: renamed from: fo */
    public void m33187fo(boolean z) {
        C11152cz.vf vfVar = new C11152cz.vf();
        vfVar.m54738a(true);
        vfVar.m54754t(z);
        C8196w c8196wM30223a = C7279dt.m30223a(this.f32604i);
        if (c8196wM30223a != null) {
            c8196wM30223a.putExtra("EXTRA_PLAY_START", mo33181ab());
        }
        m33202t(this.f32604i, vfVar);
    }

    /* JADX INFO: renamed from: t */
    public void m33202t(InterfaceC6959vf interfaceC6959vf, C11152cz.vf vfVar) {
        this.f32610ot.m30261t(2);
        C7279dt.m30246vf(interfaceC6959vf, vfVar);
    }

    /* JADX INFO: renamed from: po */
    public void mo33196po() {
        if (this.f32597cp == null) {
            return;
        }
        this.f32600e = C7279dt.m30242vf();
        InterfaceC8191a interfaceC8191a = this.f32612pw;
        if (interfaceC8191a != null) {
            interfaceC8191a.mo37185a(this.f32600e);
        }
        this.f32610ot.m30261t(1);
        this.f32597cp.putExtra("EXTRA_PLAY_START", mo33181ab());
        C7279dt.m30250vf(this.f32618w, (InterfaceC6959vf) this.f32604i, this.f32597cp, true, this.f32600e);
    }

    /* JADX INFO: renamed from: t */
    public void m33200t(int i) {
        InterfaceC9641mj interfaceC9641mj = this.f32599dt;
        if (interfaceC9641mj != null) {
            interfaceC9641mj.setUpdateProgressInterval(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m33211vf(vf vfVar) {
        this.f32611p = vfVar;
    }

    @Override // com.byazt.p386gf.C7966vf.vf
    public C7966vf getVideoModel() {
        C7966vf c7966vf = new C7966vf();
        c7966vf.f34338mj = this.f32609mj;
        c7966vf.f34340vf = mo33182c();
        c7966vf.f34342y = mo33206tn();
        c7966vf.f34336dt = mo34023ot();
        return c7966vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m33209vf(long j, long j2) {
        if (!this.f32615td.get() && C9390c.m44357a().m52272gb() && (j * 1.0d) / j2 > 0.3d) {
            this.f32615td.set(true);
            C11009t.m53743t().m53759vf("videoPercent30", this.f32618w);
        }
    }
}
