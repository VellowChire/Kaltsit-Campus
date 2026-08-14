package com.byazt.p664sv;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.sv.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 73})
public class C10051i extends RecyclerView.AbstractC10029g implements RecyclerView.AbstractC10041tn.a {

    /* JADX INFO: renamed from: a */
    public AbstractC10058y f45349a;

    /* JADX INFO: renamed from: c */
    public boolean f45350c;

    /* JADX INFO: renamed from: cp */
    public boolean f45351cp;

    /* JADX INFO: renamed from: dt */
    public int f45352dt;

    /* JADX INFO: renamed from: e */
    public final a f45353e;

    /* JADX INFO: renamed from: i */
    public int f45354i;

    /* JADX INFO: renamed from: jq */
    public t f45355jq;

    /* JADX INFO: renamed from: mj */
    public final vf f45356mj;

    /* JADX INFO: renamed from: ot */
    public boolean f45357ot;

    /* JADX INFO: renamed from: p */
    public boolean f45358p;

    /* JADX INFO: renamed from: pw */
    public int f45359pw;

    /* JADX INFO: renamed from: t */
    public boolean f45360t;

    /* JADX INFO: renamed from: tn */
    public boolean f45361tn;

    /* JADX INFO: renamed from: vf */
    public int f45362vf;

    /* JADX INFO: renamed from: w */
    public dt f45363w;

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: vf */
    public boolean mo48617vf() {
        return true;
    }

    public C10051i(Context context) {
        this(context, 1, false);
    }

    public C10051i(Context context, int i, boolean z) {
        this.f45362vf = 1;
        this.f45350c = false;
        this.f45360t = false;
        this.f45357ot = false;
        this.f45351cp = true;
        this.f45352dt = -1;
        this.f45354i = Integer.MIN_VALUE;
        this.f45363w = null;
        this.f45356mj = new vf();
        this.f45353e = new a();
        this.f45359pw = 2;
        m48907vf(i);
        m48910vf(z);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: a */
    public RecyclerView.C10028fo mo48539a() {
        return new RecyclerView.C10028fo(-2, -2);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: vf */
    public void mo43758vf(RecyclerView recyclerView, RecyclerView.C10039qa c10039qa) {
        super.mo43758vf(recyclerView, c10039qa);
        if (this.f45358p) {
            m48591t(c10039qa);
            c10039qa.m48722vf();
        }
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: t */
    public boolean mo48592t() {
        return this.f45362vf == 0;
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: dt */
    public boolean mo48557dt() {
        return this.f45362vf == 1;
    }

    /* JADX INFO: renamed from: vf */
    public void m48907vf(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:".concat(String.valueOf(i)));
        }
        mo48616vf((String) null);
        if (i != this.f45362vf || this.f45349a == null) {
            AbstractC10058y abstractC10058yM48996vf = AbstractC10058y.m48996vf(this, i);
            this.f45349a = abstractC10058yM48996vf;
            this.f45356mj.f45387vf = abstractC10058yM48996vf;
            this.f45362vf = i;
            m48572ju();
        }
    }

    /* JADX INFO: renamed from: xj */
    private void m48894xj() {
        if (this.f45362vf != 1 && m48899i()) {
            this.f45360t = !this.f45350c;
        } else {
            this.f45360t = this.f45350c;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m48910vf(boolean z) {
        mo48616vf((String) null);
        if (z != this.f45350c) {
            this.f45350c = z;
            m48572ju();
        }
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: a */
    public View mo48538a(int i) {
        int iM48594tn = m48594tn();
        if (iM48594tn == 0) {
            return null;
        }
        int iM48551dt = i - m48551dt(m48631y(0));
        if (iM48551dt >= 0 && iM48551dt < iM48594tn) {
            View viewM48631y = m48631y(iM48551dt);
            if (m48551dt(viewM48631y) == i) {
                return viewM48631y;
            }
        }
        return super.mo48538a(i);
    }

    /* JADX INFO: renamed from: vf */
    public int m48902vf(RecyclerView.C10024c c10024c) {
        if (c10024c.m48509t()) {
            return this.f45349a.mo49009w();
        }
        return 0;
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: vf */
    public void mo48615vf(RecyclerView recyclerView, RecyclerView.C10024c c10024c, int i) {
        C10057w c10057w = new C10057w(recyclerView.getContext());
        c10057w.m48741t(i);
        m48613vf(c10057w);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10041tn.a
    /* JADX INFO: renamed from: t */
    public PointF mo48751t(int i) {
        if (m48594tn() == 0) {
            return null;
        }
        int i2 = (i < m48551dt(m48631y(0))) != this.f45360t ? -1 : 1;
        return this.f45362vf == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: vf */
    public void mo48611vf(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iM48883vf;
        int i6;
        View viewMo48538a;
        int iMo49006vf;
        int iMo48999dt;
        if ((this.f45363w != null || this.f45352dt != -1) && c10024c.m48508dt() == 0) {
            m48591t(c10039qa);
            return;
        }
        dt dtVar = this.f45363w;
        if (dtVar != null && dtVar.m48916vf()) {
            this.f45352dt = this.f45363w.f45370vf;
        }
        m48911w();
        this.f45355jq.f45379vf = false;
        m48894xj();
        View viewM48632yz = m48632yz();
        vf vfVar = this.f45356mj;
        if (vfVar.f45385i && this.f45352dt == -1 && this.f45363w == null) {
            if (viewM48632yz != null && (this.f45349a.mo49006vf(viewM48632yz) >= this.f45349a.mo48999dt() || this.f45349a.mo48998a(viewM48632yz) <= this.f45349a.mo49004t())) {
                this.f45356mj.m48928vf(viewM48632yz, m48551dt(viewM48632yz));
            }
        } else {
            vfVar.m48927vf();
            vf vfVar2 = this.f45356mj;
            vfVar2.f45384dt = this.f45360t ^ this.f45357ot;
            m48888vf(c10039qa, c10024c, vfVar2);
            this.f45356mj.f45385i = true;
        }
        int iM48902vf = m48902vf(c10024c);
        if (this.f45355jq.f45373fo >= 0) {
            i = iM48902vf;
            iM48902vf = 0;
        } else {
            i = 0;
        }
        int iMo49004t = iM48902vf + this.f45349a.mo49004t();
        int iMo49003mj = i + this.f45349a.mo49003mj();
        if (c10024c.m48512vf() && (i6 = this.f45352dt) != -1 && this.f45354i != Integer.MIN_VALUE && (viewMo48538a = mo48538a(i6)) != null) {
            if (this.f45360t) {
                iMo48999dt = this.f45349a.mo48999dt() - this.f45349a.mo48998a(viewMo48538a);
                iMo49006vf = this.f45354i;
            } else {
                iMo49006vf = this.f45349a.mo49006vf(viewMo48538a) - this.f45349a.mo49004t();
                iMo48999dt = this.f45354i;
            }
            int i7 = iMo48999dt - iMo49006vf;
            if (i7 > 0) {
                iMo49004t += i7;
            } else {
                iMo49003mj -= i7;
            }
        }
        m48610vf(c10039qa);
        this.f45355jq.f45376l = m48912y();
        this.f45355jq.f45374g = c10024c.m48512vf();
        vf vfVar3 = this.f45356mj;
        if (vfVar3.f45384dt) {
            m48871a(vfVar3);
            t tVar = this.f45355jq;
            tVar.f45381y = iMo49004t;
            m48903vf(c10039qa, tVar, c10024c, false);
            t tVar2 = this.f45355jq;
            i3 = tVar2.f45371a;
            int i8 = tVar2.f45372dt;
            int i9 = tVar2.f45378t;
            if (i9 > 0) {
                iMo49003mj += i9;
            }
            m48890vf(this.f45356mj);
            t tVar3 = this.f45355jq;
            tVar3.f45381y = iMo49003mj;
            tVar3.f45372dt += tVar3.f45375i;
            m48903vf(c10039qa, tVar3, c10024c, false);
            t tVar4 = this.f45355jq;
            i2 = tVar4.f45371a;
            int i10 = tVar4.f45378t;
            if (i10 > 0) {
                m48880mj(i8, i3);
                t tVar5 = this.f45355jq;
                tVar5.f45381y = i10;
                m48903vf(c10039qa, tVar5, c10024c, false);
                i3 = this.f45355jq.f45371a;
            }
        } else {
            m48890vf(vfVar3);
            t tVar6 = this.f45355jq;
            tVar6.f45381y = iMo49003mj;
            m48903vf(c10039qa, tVar6, c10024c, false);
            t tVar7 = this.f45355jq;
            i2 = tVar7.f45371a;
            int i11 = tVar7.f45372dt;
            int i12 = tVar7.f45378t;
            if (i12 > 0) {
                iMo49004t += i12;
            }
            m48871a(this.f45356mj);
            t tVar8 = this.f45355jq;
            tVar8.f45381y = iMo49004t;
            tVar8.f45372dt += tVar8.f45375i;
            m48903vf(c10039qa, tVar8, c10024c, false);
            t tVar9 = this.f45355jq;
            i3 = tVar9.f45371a;
            int i13 = tVar9.f45378t;
            if (i13 > 0) {
                m48893w(i11, i2);
                t tVar10 = this.f45355jq;
                tVar10.f45381y = i13;
                m48903vf(c10039qa, tVar10, c10024c, false);
                i2 = this.f45355jq.f45371a;
            }
        }
        if (m48594tn() > 0) {
            if (this.f45360t ^ this.f45357ot) {
                int iM48883vf2 = m48883vf(i2, c10039qa, c10024c, true);
                i4 = i3 + iM48883vf2;
                i5 = i2 + iM48883vf2;
                iM48883vf = m48866a(i4, c10039qa, c10024c, false);
            } else {
                int iM48866a = m48866a(i3, c10039qa, c10024c, true);
                i4 = i3 + iM48866a;
                i5 = i2 + iM48866a;
                iM48883vf = m48883vf(i5, c10039qa, c10024c, false);
            }
            i3 = i4 + iM48883vf;
            i2 = i5 + iM48883vf;
        }
        m48870a(c10039qa, c10024c, i3, i2);
        if (!c10024c.m48512vf()) {
            this.f45349a.m49007vf();
        } else {
            this.f45356mj.m48927vf();
        }
        this.f45361tn = this.f45357ot;
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: a */
    public void mo48543a(RecyclerView.C10024c c10024c) {
        super.mo48543a(c10024c);
        this.f45363w = null;
        this.f45352dt = -1;
        this.f45354i = Integer.MIN_VALUE;
        this.f45356mj.m48927vf();
    }

    /* JADX INFO: renamed from: a */
    private void m48870a(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c, int i, int i2) {
        if (!c10024c.m48507a() || m48594tn() == 0 || c10024c.m48512vf() || !mo48574l()) {
            return;
        }
        List<RecyclerView.AbstractC10038p> listM48714t = c10039qa.m48714t();
        int size = listM48714t.size();
        int iM48551dt = m48551dt(m48631y(0));
        int iMo49002i = 0;
        int iMo49002i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView.AbstractC10038p abstractC10038p = listM48714t.get(i3);
            if (!abstractC10038p.m48667cz()) {
                if ((abstractC10038p.m48668dt() < iM48551dt) != this.f45360t) {
                    iMo49002i += this.f45349a.mo49002i(abstractC10038p.f45280vf);
                } else {
                    iMo49002i2 += this.f45349a.mo49002i(abstractC10038p.f45280vf);
                }
            }
        }
        this.f45355jq.f45382z = listM48714t;
        if (iMo49002i > 0) {
            m48880mj(m48551dt(m48874fj()), i);
            t tVar = this.f45355jq;
            tVar.f45381y = iMo49002i;
            tVar.f45378t = 0;
            tVar.m48922vf();
            m48903vf(c10039qa, this.f45355jq, c10024c, false);
        }
        if (iMo49002i2 > 0) {
            m48893w(m48551dt(m48881po()), i2);
            t tVar2 = this.f45355jq;
            tVar2.f45381y = iMo49002i2;
            tVar2.f45378t = 0;
            tVar2.m48922vf();
            m48903vf(c10039qa, this.f45355jq, c10024c, false);
        }
        this.f45355jq.f45382z = null;
    }

    /* JADX INFO: renamed from: vf */
    private void m48888vf(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c, vf vfVar) {
        if (m48891vf(c10024c, vfVar) || m48872a(c10039qa, c10024c, vfVar)) {
            return;
        }
        vfVar.m48925a();
        vfVar.f45383a = this.f45357ot ? c10024c.m48508dt() - 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    private boolean m48872a(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c, vf vfVar) {
        if (m48594tn() == 0) {
            return false;
        }
        View viewM48632yz = m48632yz();
        if (viewM48632yz != null && vfVar.m48929vf(viewM48632yz, c10024c)) {
            vfVar.m48928vf(viewM48632yz, m48551dt(viewM48632yz));
            return true;
        }
        if (this.f45361tn != this.f45357ot) {
            return false;
        }
        View viewM48867a = vfVar.f45384dt ? m48867a(c10039qa, c10024c) : m48882t(c10039qa, c10024c);
        if (viewM48867a == null) {
            return false;
        }
        vfVar.m48926a(viewM48867a, m48551dt(viewM48867a));
        if (!c10024c.m48512vf() && mo48574l() && (this.f45349a.mo49006vf(viewM48867a) >= this.f45349a.mo48999dt() || this.f45349a.mo48998a(viewM48867a) < this.f45349a.mo49004t())) {
            vfVar.f45386t = vfVar.f45384dt ? this.f45349a.mo48999dt() : this.f45349a.mo49004t();
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m48891vf(RecyclerView.C10024c c10024c, vf vfVar) {
        int i;
        if (!c10024c.m48512vf() && (i = this.f45352dt) != -1) {
            if (i >= 0 && i < c10024c.m48508dt()) {
                vfVar.f45383a = this.f45352dt;
                dt dtVar = this.f45363w;
                if (dtVar != null && dtVar.m48916vf()) {
                    boolean z = this.f45363w.f45369t;
                    vfVar.f45384dt = z;
                    if (z) {
                        vfVar.f45386t = this.f45349a.mo48999dt() - this.f45363w.f45368a;
                    } else {
                        vfVar.f45386t = this.f45349a.mo49004t() + this.f45363w.f45368a;
                    }
                    return true;
                }
                if (this.f45354i == Integer.MIN_VALUE) {
                    View viewMo48538a = mo48538a(this.f45352dt);
                    if (viewMo48538a != null) {
                        if (this.f45349a.mo49002i(viewMo48538a) > this.f45349a.mo49009w()) {
                            vfVar.m48925a();
                            return true;
                        }
                        if (this.f45349a.mo49006vf(viewMo48538a) - this.f45349a.mo49004t() < 0) {
                            vfVar.f45386t = this.f45349a.mo49004t();
                            vfVar.f45384dt = false;
                            return true;
                        }
                        if (this.f45349a.mo48999dt() - this.f45349a.mo48998a(viewMo48538a) < 0) {
                            vfVar.f45386t = this.f45349a.mo48999dt();
                            vfVar.f45384dt = true;
                            return true;
                        }
                        vfVar.f45386t = vfVar.f45384dt ? this.f45349a.mo48998a(viewMo48538a) + this.f45349a.m48997a() : this.f45349a.mo49006vf(viewMo48538a);
                    } else {
                        if (m48594tn() > 0) {
                            vfVar.f45384dt = (this.f45352dt < m48551dt(m48631y(0))) == this.f45360t;
                        }
                        vfVar.m48925a();
                    }
                    return true;
                }
                boolean z2 = this.f45360t;
                vfVar.f45384dt = z2;
                if (z2) {
                    vfVar.f45386t = this.f45349a.mo48999dt() - this.f45354i;
                } else {
                    vfVar.f45386t = this.f45349a.mo49004t() + this.f45354i;
                }
                return true;
            }
            this.f45352dt = -1;
            this.f45354i = Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private int m48883vf(int i, RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c, boolean z) {
        int iMo48999dt;
        int iMo48999dt2 = this.f45349a.mo48999dt() - i;
        if (iMo48999dt2 <= 0) {
            return 0;
        }
        int i2 = -m48901t(-iMo48999dt2, c10039qa, c10024c);
        int i3 = i + i2;
        if (!z || (iMo48999dt = this.f45349a.mo48999dt() - i3) <= 0) {
            return i2;
        }
        this.f45349a.mo49008vf(iMo48999dt);
        return iMo48999dt + i2;
    }

    /* JADX INFO: renamed from: a */
    private int m48866a(int i, RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c, boolean z) {
        int iMo49004t;
        int iMo49004t2 = i - this.f45349a.mo49004t();
        if (iMo49004t2 <= 0) {
            return 0;
        }
        int i2 = -m48901t(iMo49004t2, c10039qa, c10024c);
        int i3 = i + i2;
        if (!z || (iMo49004t = i3 - this.f45349a.mo49004t()) <= 0) {
            return i2;
        }
        this.f45349a.mo49008vf(-iMo49004t);
        return i2 - iMo49004t;
    }

    /* JADX INFO: renamed from: vf */
    private void m48890vf(vf vfVar) {
        m48893w(vfVar.f45383a, vfVar.f45386t);
    }

    /* JADX INFO: renamed from: w */
    private void m48893w(int i, int i2) {
        this.f45355jq.f45378t = this.f45349a.mo48999dt() - i2;
        t tVar = this.f45355jq;
        tVar.f45375i = this.f45360t ? -1 : 1;
        tVar.f45372dt = i;
        tVar.f45380w = 1;
        tVar.f45371a = i2;
        tVar.f45377mj = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: a */
    private void m48871a(vf vfVar) {
        m48880mj(vfVar.f45383a, vfVar.f45386t);
    }

    /* JADX INFO: renamed from: mj */
    private void m48880mj(int i, int i2) {
        this.f45355jq.f45378t = i2 - this.f45349a.mo49004t();
        t tVar = this.f45355jq;
        tVar.f45372dt = i;
        tVar.f45375i = this.f45360t ? 1 : -1;
        tVar.f45380w = -1;
        tVar.f45371a = i2;
        tVar.f45377mj = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: i */
    public boolean m48899i() {
        return m48550cz() == 1;
    }

    /* JADX INFO: renamed from: w */
    public void m48911w() {
        if (this.f45355jq == null) {
            this.f45355jq = m48900mj();
        }
    }

    /* JADX INFO: renamed from: mj */
    public t m48900mj() {
        return new t();
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: dt */
    public void mo48554dt(int i) {
        this.f45352dt = i;
        this.f45354i = Integer.MIN_VALUE;
        dt dtVar = this.f45363w;
        if (dtVar != null) {
            dtVar.m48915a();
        }
        m48572ju();
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: vf */
    public int mo43756vf(int i, RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        if (this.f45362vf == 1) {
            return 0;
        }
        return m48901t(i, c10039qa, c10024c);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: a */
    public int mo43753a(int i, RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        if (this.f45362vf == 0) {
            return 0;
        }
        return m48901t(i, c10039qa, c10024c);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: t */
    public int mo48587t(RecyclerView.C10024c c10024c) {
        return m48876g(c10024c);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: dt */
    public int mo48552dt(RecyclerView.C10024c c10024c) {
        return m48876g(c10024c);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: i */
    public int mo48568i(RecyclerView.C10024c c10024c) {
        return m48875fo(c10024c);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: w */
    public int mo48626w(RecyclerView.C10024c c10024c) {
        return m48875fo(c10024c);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: mj */
    public int mo48578mj(RecyclerView.C10024c c10024c) {
        return m48896z(c10024c);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: y */
    public int mo48630y(RecyclerView.C10024c c10024c) {
        return m48896z(c10024c);
    }

    /* JADX INFO: renamed from: g */
    private int m48876g(RecyclerView.C10024c c10024c) {
        if (m48594tn() == 0) {
            return 0;
        }
        m48911w();
        return C10048fo.m48834vf(c10024c, this.f45349a, m48884vf(!this.f45351cp, true), m48868a(!this.f45351cp, true), this, this.f45351cp, this.f45360t);
    }

    /* JADX INFO: renamed from: fo */
    private int m48875fo(RecyclerView.C10024c c10024c) {
        if (m48594tn() == 0) {
            return 0;
        }
        m48911w();
        return C10048fo.m48833vf(c10024c, this.f45349a, m48884vf(!this.f45351cp, true), m48868a(!this.f45351cp, true), this, this.f45351cp);
    }

    /* JADX INFO: renamed from: z */
    private int m48896z(RecyclerView.C10024c c10024c) {
        if (m48594tn() == 0) {
            return 0;
        }
        m48911w();
        return C10048fo.m48832a(c10024c, this.f45349a, m48884vf(!this.f45351cp, true), m48868a(!this.f45351cp, true), this, this.f45351cp);
    }

    /* JADX INFO: renamed from: vf */
    private void m48885vf(int i, int i2, boolean z, RecyclerView.C10024c c10024c) {
        int iMo49004t;
        this.f45355jq.f45376l = m48912y();
        this.f45355jq.f45381y = m48902vf(c10024c);
        t tVar = this.f45355jq;
        tVar.f45380w = i;
        if (i == 1) {
            tVar.f45381y += this.f45349a.mo49003mj();
            View viewM48881po = m48881po();
            t tVar2 = this.f45355jq;
            tVar2.f45375i = this.f45360t ? -1 : 1;
            int iM48551dt = m48551dt(viewM48881po);
            t tVar3 = this.f45355jq;
            tVar2.f45372dt = iM48551dt + tVar3.f45375i;
            tVar3.f45371a = this.f45349a.mo48998a(viewM48881po);
            iMo49004t = this.f45349a.mo48998a(viewM48881po) - this.f45349a.mo48999dt();
        } else {
            View viewM48874fj = m48874fj();
            this.f45355jq.f45381y += this.f45349a.mo49004t();
            t tVar4 = this.f45355jq;
            tVar4.f45375i = this.f45360t ? 1 : -1;
            int iM48551dt2 = m48551dt(viewM48874fj);
            t tVar5 = this.f45355jq;
            tVar4.f45372dt = iM48551dt2 + tVar5.f45375i;
            tVar5.f45371a = this.f45349a.mo49006vf(viewM48874fj);
            iMo49004t = (-this.f45349a.mo49006vf(viewM48874fj)) + this.f45349a.mo49004t();
        }
        t tVar6 = this.f45355jq;
        tVar6.f45378t = i2;
        if (z) {
            tVar6.f45378t = i2 - iMo49004t;
        }
        tVar6.f45377mj = iMo49004t;
    }

    /* JADX INFO: renamed from: y */
    public boolean m48912y() {
        return this.f45349a.mo49011y() == 0 && this.f45349a.mo49001i() == 0;
    }

    /* JADX INFO: renamed from: vf */
    public void m48908vf(RecyclerView.C10024c c10024c, t tVar, RecyclerView.AbstractC10029g.vf vfVar) {
        int i = tVar.f45372dt;
        if (i < 0 || i >= c10024c.m48508dt()) {
            return;
        }
        vfVar.mo48639a(i, Math.max(0, tVar.f45377mj));
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: vf */
    public void mo48599vf(int i, RecyclerView.AbstractC10029g.vf vfVar) {
        boolean z;
        int i2;
        dt dtVar = this.f45363w;
        if (dtVar != null && dtVar.m48916vf()) {
            dt dtVar2 = this.f45363w;
            z = dtVar2.f45369t;
            i2 = dtVar2.f45370vf;
        } else {
            m48894xj();
            z = this.f45360t;
            i2 = this.f45352dt;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.f45359pw && i2 >= 0 && i2 < i; i4++) {
            vfVar.mo48639a(i2, 0);
            i2 += i3;
        }
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: vf */
    public void mo48598vf(int i, int i2, RecyclerView.C10024c c10024c, RecyclerView.AbstractC10029g.vf vfVar) {
        if (this.f45362vf != 0) {
            i = i2;
        }
        if (m48594tn() == 0 || i == 0) {
            return;
        }
        m48911w();
        m48885vf(i > 0 ? 1 : -1, Math.abs(i), true, c10024c);
        m48908vf(c10024c, this.f45355jq, vfVar);
    }

    /* JADX INFO: renamed from: t */
    public int m48901t(int i, RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        if (m48594tn() == 0 || i == 0) {
            return 0;
        }
        this.f45355jq.f45379vf = true;
        m48911w();
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        m48885vf(i2, iAbs, true, c10024c);
        t tVar = this.f45355jq;
        int iM48903vf = tVar.f45377mj + m48903vf(c10039qa, tVar, c10024c, false);
        if (iM48903vf < 0) {
            return 0;
        }
        if (iAbs > iM48903vf) {
            i = i2 * iM48903vf;
        }
        this.f45349a.mo49008vf(-i);
        this.f45355jq.f45373fo = i;
        return i;
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: vf */
    public void mo48616vf(String str) {
        if (this.f45363w == null) {
            super.mo48616vf(str);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m48887vf(RecyclerView.C10039qa c10039qa, int i, int i2) {
        if (i != i2) {
            if (i2 <= i) {
                while (i > i2) {
                    m48600vf(i, c10039qa);
                    i--;
                }
            } else {
                for (int i3 = i2 - 1; i3 >= i; i3--) {
                    m48600vf(i3, c10039qa);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m48886vf(RecyclerView.C10039qa c10039qa, int i) {
        if (i >= 0) {
            int iM48594tn = m48594tn();
            if (!this.f45360t) {
                for (int i2 = 0; i2 < iM48594tn; i2++) {
                    View viewM48631y = m48631y(i2);
                    if (this.f45349a.mo48998a(viewM48631y) > i || this.f45349a.mo49005t(viewM48631y) > i) {
                        m48887vf(c10039qa, 0, i2);
                        return;
                    }
                }
                return;
            }
            int i3 = iM48594tn - 1;
            for (int i4 = i3; i4 >= 0; i4--) {
                View viewM48631y2 = m48631y(i4);
                if (this.f45349a.mo48998a(viewM48631y2) > i || this.f45349a.mo49005t(viewM48631y2) > i) {
                    m48887vf(c10039qa, i3, i4);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48869a(RecyclerView.C10039qa c10039qa, int i) {
        int iM48594tn = m48594tn();
        if (i >= 0) {
            int iMo49001i = this.f45349a.mo49001i() - i;
            if (this.f45360t) {
                for (int i2 = 0; i2 < iM48594tn; i2++) {
                    View viewM48631y = m48631y(i2);
                    if (this.f45349a.mo49006vf(viewM48631y) < iMo49001i || this.f45349a.mo49000dt(viewM48631y) < iMo49001i) {
                        m48887vf(c10039qa, 0, i2);
                        return;
                    }
                }
                return;
            }
            int i3 = iM48594tn - 1;
            for (int i4 = i3; i4 >= 0; i4--) {
                View viewM48631y2 = m48631y(i4);
                if (this.f45349a.mo49006vf(viewM48631y2) < iMo49001i || this.f45349a.mo49000dt(viewM48631y2) < iMo49001i) {
                    m48887vf(c10039qa, i3, i4);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m48889vf(RecyclerView.C10039qa c10039qa, t tVar) {
        if (!tVar.f45379vf || tVar.f45376l) {
            return;
        }
        if (tVar.f45380w == -1) {
            m48869a(c10039qa, tVar.f45377mj);
        } else {
            m48886vf(c10039qa, tVar.f45377mj);
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m48903vf(RecyclerView.C10039qa c10039qa, t tVar, RecyclerView.C10024c c10024c, boolean z) {
        int i = tVar.f45378t;
        int i2 = tVar.f45377mj;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                tVar.f45377mj = i2 + i;
            }
            m48889vf(c10039qa, tVar);
        }
        int i3 = tVar.f45378t + tVar.f45381y;
        a aVar = this.f45353e;
        while (true) {
            if ((!tVar.f45376l && i3 <= 0) || !tVar.m48924vf(c10024c)) {
                break;
            }
            aVar.m48914vf();
            m48909vf(c10039qa, c10024c, tVar, aVar);
            if (!aVar.f45364a) {
                tVar.f45371a += aVar.f45367vf * tVar.f45380w;
                if (!aVar.f45366t || this.f45355jq.f45382z != null || !c10024c.m48512vf()) {
                    int i4 = tVar.f45378t;
                    int i5 = aVar.f45367vf;
                    tVar.f45378t = i4 - i5;
                    i3 -= i5;
                }
                int i6 = tVar.f45377mj;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + aVar.f45367vf;
                    tVar.f45377mj = i7;
                    int i8 = tVar.f45378t;
                    if (i8 < 0) {
                        tVar.f45377mj = i7 + i8;
                    }
                    m48889vf(c10039qa, tVar);
                }
                if (z && aVar.f45365dt) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - tVar.f45378t;
    }

    /* JADX INFO: renamed from: vf */
    public void m48909vf(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c, t tVar, a aVar) {
        int i;
        int i2;
        int i3;
        int iM48558e;
        int iMo49010w;
        View viewM48921vf = tVar.m48921vf(c10039qa);
        if (viewM48921vf == null) {
            aVar.f45364a = true;
            return;
        }
        RecyclerView.C10028fo c10028fo = (RecyclerView.C10028fo) viewM48921vf.getLayoutParams();
        if (tVar.f45382z == null) {
            if (this.f45360t == (tVar.f45380w == -1)) {
                m48541a(viewM48921vf);
            } else {
                m48542a(viewM48921vf, 0);
            }
        } else {
            if (this.f45360t == (tVar.f45380w == -1)) {
                m48602vf(viewM48921vf);
            } else {
                m48603vf(viewM48921vf, 0);
            }
        }
        m48604vf(viewM48921vf, 0, 0);
        aVar.f45367vf = this.f45349a.mo49002i(viewM48921vf);
        if (this.f45362vf == 1) {
            if (m48899i()) {
                iMo49010w = m48549cp() - m48628ww();
                iM48558e = iMo49010w - this.f45349a.mo49010w(viewM48921vf);
            } else {
                iM48558e = m48558e();
                iMo49010w = this.f45349a.mo49010w(viewM48921vf) + iM48558e;
            }
            if (tVar.f45380w == -1) {
                int i4 = tVar.f45371a;
                i3 = i4;
                i2 = iMo49010w;
                i = i4 - aVar.f45367vf;
            } else {
                int i5 = tVar.f45371a;
                i = i5;
                i2 = iMo49010w;
                i3 = aVar.f45367vf + i5;
            }
        } else {
            int iM48583pw = m48583pw();
            int iMo49010w2 = this.f45349a.mo49010w(viewM48921vf) + iM48583pw;
            if (tVar.f45380w == -1) {
                int i6 = tVar.f45371a;
                i2 = i6;
                i = iM48583pw;
                i3 = iMo49010w2;
                iM48558e = i6 - aVar.f45367vf;
            } else {
                int i7 = tVar.f45371a;
                i = iM48583pw;
                i2 = aVar.f45367vf + i7;
                i3 = iMo49010w2;
                iM48558e = i7;
            }
        }
        m48605vf(viewM48921vf, iM48558e, i, i2, i3);
        if (c10028fo.m48526a() || c10028fo.m48528t()) {
            aVar.f45366t = true;
        }
        aVar.f45365dt = viewM48921vf.hasFocusable();
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: g */
    public boolean mo48563g() {
        return (m48581ot() == 1073741824 || m48548c() == 1073741824 || !m48586s()) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public int m48898i(int i) {
        return i != 1 ? i != 2 ? i != 17 ? i != 33 ? i != 66 ? (i == 130 && this.f45362vf == 1) ? 1 : Integer.MIN_VALUE : this.f45362vf == 0 ? 1 : Integer.MIN_VALUE : this.f45362vf == 1 ? -1 : Integer.MIN_VALUE : this.f45362vf == 0 ? -1 : Integer.MIN_VALUE : (this.f45362vf != 1 && m48899i()) ? -1 : 1 : (this.f45362vf != 1 && m48899i()) ? 1 : -1;
    }

    /* JADX INFO: renamed from: fj */
    private View m48874fj() {
        return m48631y(this.f45360t ? m48594tn() - 1 : 0);
    }

    /* JADX INFO: renamed from: po */
    private View m48881po() {
        return m48631y(this.f45360t ? 0 : m48594tn() - 1);
    }

    /* JADX INFO: renamed from: vf */
    private View m48884vf(boolean z, boolean z2) {
        int iM48594tn;
        int iM48594tn2;
        if (this.f45360t) {
            iM48594tn = m48594tn() - 1;
            iM48594tn2 = -1;
        } else {
            iM48594tn = 0;
            iM48594tn2 = m48594tn();
        }
        return m48905vf(iM48594tn, iM48594tn2, z, z2);
    }

    /* JADX INFO: renamed from: a */
    private View m48868a(boolean z, boolean z2) {
        int iM48594tn;
        int iM48594tn2;
        if (this.f45360t) {
            iM48594tn = 0;
            iM48594tn2 = m48594tn();
        } else {
            iM48594tn = m48594tn() - 1;
            iM48594tn2 = -1;
        }
        return m48905vf(iM48594tn, iM48594tn2, z, z2);
    }

    /* JADX INFO: renamed from: a */
    private View m48867a(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        return this.f45360t ? m48873dt(c10039qa, c10024c) : m48878i(c10039qa, c10024c);
    }

    /* JADX INFO: renamed from: t */
    private View m48882t(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        return this.f45360t ? m48878i(c10039qa, c10024c) : m48873dt(c10039qa, c10024c);
    }

    /* JADX INFO: renamed from: dt */
    private View m48873dt(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        return m48906vf(c10039qa, c10024c, 0, m48594tn(), c10024c.m48508dt());
    }

    /* JADX INFO: renamed from: i */
    private View m48878i(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        return m48906vf(c10039qa, c10024c, m48594tn() - 1, -1, c10024c.m48508dt());
    }

    /* JADX INFO: renamed from: vf */
    public View m48906vf(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c, int i, int i2, int i3) {
        m48911w();
        int iMo49004t = this.f45349a.mo49004t();
        int iMo48999dt = this.f45349a.mo48999dt();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View viewM48631y = m48631y(i);
            int iM48551dt = m48551dt(viewM48631y);
            if (iM48551dt >= 0 && iM48551dt < i3) {
                if (((RecyclerView.C10028fo) viewM48631y.getLayoutParams()).m48526a()) {
                    if (view2 == null) {
                        view2 = viewM48631y;
                    }
                } else {
                    if (this.f45349a.mo49006vf(viewM48631y) < iMo48999dt && this.f45349a.mo48998a(viewM48631y) >= iMo49004t) {
                        return viewM48631y;
                    }
                    if (view == null) {
                        view = viewM48631y;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    /* JADX INFO: renamed from: w */
    private View m48892w(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        return this.f45360t ? m48895y(c10039qa, c10024c) : m48877g(c10039qa, c10024c);
    }

    /* JADX INFO: renamed from: mj */
    private View m48879mj(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        return this.f45360t ? m48877g(c10039qa, c10024c) : m48895y(c10039qa, c10024c);
    }

    /* JADX INFO: renamed from: y */
    private View m48895y(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        return m48904vf(0, m48594tn());
    }

    /* JADX INFO: renamed from: g */
    private View m48877g(RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        return m48904vf(m48594tn() - 1, -1);
    }

    /* JADX INFO: renamed from: fo */
    public int m48897fo() {
        View viewM48905vf = m48905vf(0, m48594tn(), false, true);
        if (viewM48905vf == null) {
            return -1;
        }
        return m48551dt(viewM48905vf);
    }

    /* JADX INFO: renamed from: z */
    public int m48913z() {
        View viewM48905vf = m48905vf(m48594tn() - 1, -1, false, true);
        if (viewM48905vf == null) {
            return -1;
        }
        return m48551dt(viewM48905vf);
    }

    /* JADX INFO: renamed from: vf */
    public View m48905vf(int i, int i2, boolean z, boolean z2) {
        m48911w();
        return (this.f45362vf == 0 ? this.f45240fo : this.f45254z).m48930vf(i, i2, z ? 24579 : 320, z2 ? 320 : 0);
    }

    /* JADX INFO: renamed from: vf */
    public View m48904vf(int i, int i2) {
        int i3;
        int i4;
        m48911w();
        if (i2 <= i && i2 >= i) {
            return m48631y(i);
        }
        if (this.f45349a.mo49006vf(m48631y(i)) < this.f45349a.mo49004t()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
        }
        return (this.f45362vf == 0 ? this.f45240fo : this.f45254z).m48930vf(i, i2, i3, i4);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: vf */
    public View mo48595vf(View view, int i, RecyclerView.C10039qa c10039qa, RecyclerView.C10024c c10024c) {
        int iM48898i;
        View viewM48892w;
        View viewM48881po;
        m48894xj();
        if (m48594tn() == 0 || (iM48898i = m48898i(i)) == Integer.MIN_VALUE) {
            return null;
        }
        m48911w();
        m48911w();
        m48885vf(iM48898i, (int) (this.f45349a.mo49009w() * 0.33333334f), false, c10024c);
        t tVar = this.f45355jq;
        tVar.f45377mj = Integer.MIN_VALUE;
        tVar.f45379vf = false;
        m48903vf(c10039qa, tVar, c10024c, true);
        if (iM48898i == -1) {
            viewM48892w = m48879mj(c10039qa, c10024c);
        } else {
            viewM48892w = m48892w(c10039qa, c10024c);
        }
        if (iM48898i == -1) {
            viewM48881po = m48874fj();
        } else {
            viewM48881po = m48881po();
        }
        if (!viewM48881po.hasFocusable()) {
            return viewM48892w;
        }
        if (viewM48892w == null) {
            return null;
        }
        return viewM48881po;
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10029g
    /* JADX INFO: renamed from: l */
    public boolean mo48574l() {
        return this.f45363w == null && this.f45361tn == this.f45357ot;
    }

    /* JADX INFO: renamed from: com.byazt.sv.i$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 842})
    public static class a {

        /* JADX INFO: renamed from: a */
        public boolean f45364a;

        /* JADX INFO: renamed from: dt */
        public boolean f45365dt;

        /* JADX INFO: renamed from: t */
        public boolean f45366t;

        /* JADX INFO: renamed from: vf */
        public int f45367vf;

        /* JADX INFO: renamed from: vf */
        public void m48914vf() {
            this.f45367vf = 0;
            this.f45364a = false;
            this.f45366t = false;
            this.f45365dt = false;
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 304})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public int f45383a;

        /* JADX INFO: renamed from: dt */
        public boolean f45384dt;

        /* JADX INFO: renamed from: i */
        public boolean f45385i;

        /* JADX INFO: renamed from: t */
        public int f45386t;

        /* JADX INFO: renamed from: vf */
        public AbstractC10058y f45387vf;

        public vf() {
            m48927vf();
        }

        /* JADX INFO: renamed from: vf */
        public void m48927vf() {
            this.f45383a = -1;
            this.f45386t = Integer.MIN_VALUE;
            this.f45384dt = false;
            this.f45385i = false;
        }

        /* JADX INFO: renamed from: a */
        public void m48925a() {
            this.f45386t = this.f45384dt ? this.f45387vf.mo48999dt() : this.f45387vf.mo49004t();
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f45383a + ", mCoordinate=" + this.f45386t + ", mLayoutFromEnd=" + this.f45384dt + ", mValid=" + this.f45385i + DinamicTokenizer.TokenRBR;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48929vf(View view, RecyclerView.C10024c c10024c) {
            RecyclerView.C10028fo c10028fo = (RecyclerView.C10028fo) view.getLayoutParams();
            return !c10028fo.m48526a() && c10028fo.m48527dt() >= 0 && c10028fo.m48527dt() < c10024c.m48508dt();
        }

        /* JADX INFO: renamed from: vf */
        public void m48928vf(View view, int i) {
            int iM48997a = this.f45387vf.m48997a();
            if (iM48997a >= 0) {
                m48926a(view, i);
                return;
            }
            this.f45383a = i;
            if (this.f45384dt) {
                int iMo48999dt = (this.f45387vf.mo48999dt() - iM48997a) - this.f45387vf.mo48998a(view);
                this.f45386t = this.f45387vf.mo48999dt() - iMo48999dt;
                if (iMo48999dt > 0) {
                    int iMo49002i = this.f45386t - this.f45387vf.mo49002i(view);
                    int iMo49004t = this.f45387vf.mo49004t();
                    int iMin = iMo49002i - (iMo49004t + Math.min(this.f45387vf.mo49006vf(view) - iMo49004t, 0));
                    if (iMin < 0) {
                        this.f45386t += Math.min(iMo48999dt, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iMo49006vf = this.f45387vf.mo49006vf(view);
            int iMo49004t2 = iMo49006vf - this.f45387vf.mo49004t();
            this.f45386t = iMo49006vf;
            if (iMo49004t2 > 0) {
                int iMo48999dt2 = (this.f45387vf.mo48999dt() - Math.min(0, (this.f45387vf.mo48999dt() - iM48997a) - this.f45387vf.mo48998a(view))) - (iMo49006vf + this.f45387vf.mo49002i(view));
                if (iMo48999dt2 < 0) {
                    this.f45386t -= Math.min(iMo49004t2, -iMo48999dt2);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m48926a(View view, int i) {
            if (this.f45384dt) {
                this.f45386t = this.f45387vf.mo48998a(view) + this.f45387vf.m48997a();
            } else {
                this.f45386t = this.f45387vf.mo49006vf(view);
            }
            this.f45383a = i;
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.i$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1554})
    public static class dt implements Parcelable {
        public static final Parcelable.Creator<dt> CREATOR = new Parcelable.Creator<dt>() { // from class: com.byazt.sv.i.dt.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public dt createFromParcel(Parcel parcel) {
                return new dt(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public dt[] newArray(int i) {
                return new dt[i];
            }
        };

        /* JADX INFO: renamed from: a */
        public int f45368a;

        /* JADX INFO: renamed from: t */
        public boolean f45369t;

        /* JADX INFO: renamed from: vf */
        public int f45370vf;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public dt() {
        }

        public dt(Parcel parcel) {
            this.f45370vf = parcel.readInt();
            this.f45368a = parcel.readInt();
            this.f45369t = parcel.readInt() == 1;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m48916vf() {
            return this.f45370vf >= 0;
        }

        /* JADX INFO: renamed from: a */
        public void m48915a() {
            this.f45370vf = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f45370vf);
            parcel.writeInt(this.f45368a);
            parcel.writeInt(this.f45369t ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: com.byazt.sv.i$t */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS, 1329})
    public static class t {

        /* JADX INFO: renamed from: a */
        public int f45371a;

        /* JADX INFO: renamed from: dt */
        public int f45372dt;

        /* JADX INFO: renamed from: fo */
        public int f45373fo;

        /* JADX INFO: renamed from: i */
        public int f45375i;

        /* JADX INFO: renamed from: l */
        public boolean f45376l;

        /* JADX INFO: renamed from: mj */
        public int f45377mj;

        /* JADX INFO: renamed from: t */
        public int f45378t;

        /* JADX INFO: renamed from: w */
        public int f45380w;

        /* JADX INFO: renamed from: vf */
        public boolean f45379vf = true;

        /* JADX INFO: renamed from: y */
        public int f45381y = 0;

        /* JADX INFO: renamed from: g */
        public boolean f45374g = false;

        /* JADX INFO: renamed from: z */
        public List<RecyclerView.AbstractC10038p> f45382z = null;

        /* JADX INFO: renamed from: vf */
        public boolean m48924vf(RecyclerView.C10024c c10024c) {
            int i = this.f45372dt;
            return i >= 0 && i < c10024c.m48508dt();
        }

        /* JADX INFO: renamed from: vf */
        public View m48921vf(RecyclerView.C10039qa c10039qa) {
            if (this.f45382z != null) {
                return m48919a();
            }
            View viewM48700a = c10039qa.m48700a(this.f45372dt);
            this.f45372dt += this.f45375i;
            return viewM48700a;
        }

        /* JADX INFO: renamed from: a */
        private View m48919a() {
            int size = this.f45382z.size();
            for (int i = 0; i < size; i++) {
                View view = this.f45382z.get(i).f45280vf;
                RecyclerView.C10028fo c10028fo = (RecyclerView.C10028fo) view.getLayoutParams();
                if (!c10028fo.m48526a() && this.f45372dt == c10028fo.m48527dt()) {
                    m48923vf(view);
                    return view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: vf */
        public void m48922vf() {
            m48923vf((View) null);
        }

        /* JADX INFO: renamed from: vf */
        public void m48923vf(View view) {
            View viewM48920a = m48920a(view);
            if (viewM48920a == null) {
                this.f45372dt = -1;
            } else {
                this.f45372dt = ((RecyclerView.C10028fo) viewM48920a.getLayoutParams()).m48527dt();
            }
        }

        /* JADX INFO: renamed from: a */
        public View m48920a(View view) {
            int iM48527dt;
            int size = this.f45382z.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.f45382z.get(i2).f45280vf;
                RecyclerView.C10028fo c10028fo = (RecyclerView.C10028fo) view3.getLayoutParams();
                if (view3 != view && !c10028fo.m48526a() && (iM48527dt = (c10028fo.m48527dt() - this.f45372dt) * this.f45375i) >= 0 && iM48527dt < i) {
                    view2 = view3;
                    if (iM48527dt == 0) {
                        break;
                    }
                    i = iM48527dt;
                }
            }
            return view2;
        }
    }
}
