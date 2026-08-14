package com.byazt.p609ql;

import com.amap.api.services.core.AMapException;
import com.byazt.p295cb.C7321l;
import com.byazt.p432ie.C8273i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p712v.C10300vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ql.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 791, 73})
public class C9612i implements C10300vf.vf {

    /* JADX INFO: renamed from: vf */
    public long f43189vf;

    @Override // com.byazt.p712v.C10300vf.vf
    /* JADX INFO: renamed from: t */
    public void mo32769t() {
    }

    /* JADX INFO: renamed from: com.byazt.ql.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 791, 304})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C9612i f43193vf = new C9612i();
    }

    /* JADX INFO: renamed from: vf */
    public static C9612i m46050vf() {
        return vf.f43193vf;
    }

    private C9612i() {
        this.f43189vf = 0L;
        C10300vf.m50370vf().m50379vf(this);
    }

    @Override // com.byazt.p712v.C10300vf.vf
    /* JADX INFO: renamed from: a */
    public void mo32766a() {
        this.f43189vf = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: vf */
    public void m46053vf(final InterfaceC9609dt interfaceC9609dt, final long j) {
        if (interfaceC9609dt == null) {
            return;
        }
        C8273i.m37763vf().m37772vf(new Runnable() { // from class: com.byazt.ql.i.1
            @Override // java.lang.Runnable
            public void run() {
                if (!C10300vf.m50370vf().m50376t() || System.currentTimeMillis() - C9612i.this.f43189vf <= j) {
                    interfaceC9609dt.mo30851vf(true);
                } else {
                    interfaceC9609dt.mo30851vf(false);
                }
            }
        }, j);
    }

    /* JADX INFO: renamed from: vf */
    public void m46052vf(InterfaceC9609dt interfaceC9609dt) {
        m46053vf(interfaceC9609dt, 5000L);
    }

    /* JADX INFO: renamed from: a */
    public void m46051a(InterfaceC9609dt interfaceC9609dt) {
        if (interfaceC9609dt == null) {
            return;
        }
        JSONObject jSONObjectM30801g = C7321l.m30801g();
        int i = AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS;
        int iOptInt = jSONObjectM30801g.optInt("check_an_result_delay", AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS);
        if (iOptInt > 0) {
            i = iOptInt;
        }
        m46053vf(interfaceC9609dt, i);
    }
}
