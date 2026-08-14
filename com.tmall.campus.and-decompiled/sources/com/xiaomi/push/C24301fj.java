package com.xiaomi.push;

import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.AbstractC24303fl;
import com.xiaomi.push.service.C24462aw;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblv;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.fj */
/* JADX INFO: loaded from: classes8.dex */
public class C24301fj implements InterfaceC24315fx {

    /* JADX INFO: renamed from: a */
    public static boolean f76659a = false;

    /* JADX INFO: renamed from: a */
    public AbstractC24303fl f76661a;

    /* JADX INFO: renamed from: a */
    public SimpleDateFormat f76664a = new SimpleDateFormat("hh:mm:ss aaa");

    /* JADX INFO: renamed from: a */
    public a f76660a = null;

    /* JADX INFO: renamed from: b */
    public a f76665b = null;

    /* JADX INFO: renamed from: a */
    public InterfaceC24306fo f76662a = null;

    /* JADX INFO: renamed from: a */
    public final String f76663a = "[Slim] ";

    /* JADX INFO: renamed from: com.xiaomi.push.fj$a */
    public class a implements InterfaceC24308fq, InterfaceC24316fy {

        /* JADX INFO: renamed from: a */
        public String f76667a;

        /* JADX INFO: renamed from: a */
        public boolean f76668a;

        public a(boolean z) {
            this.f76668a = z;
            this.f76667a = z ? " RCV " : " Sent ";
        }

        @Override // com.xiaomi.push.InterfaceC24308fq
        /* JADX INFO: renamed from: a */
        public void mo84884a(C24292fa c24292fa) {
            StringBuilder sb;
            String string;
            if (C24301fj.f76659a) {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(C24301fj.this.f76664a.format(new Date()));
                sb.append(this.f76667a);
                string = c24292fa.toString();
            } else {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(C24301fj.this.f76664a.format(new Date()));
                sb.append(this.f76667a);
                sb.append(" Blob [");
                sb.append(c24292fa.m84821a());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
                sb.append(c24292fa.m84820a());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
                sb.append(c24292fa.m84839e());
                string = "]";
            }
            sb.append(string);
            AbstractC24090b.m83717c(sb.toString());
            if (c24292fa == null || c24292fa.m84820a() != 99999) {
                return;
            }
            String strM84821a = c24292fa.m84821a();
            C24292fa c24292fa2 = null;
            if (!this.f76668a) {
                if ("BIND".equals(strM84821a)) {
                    AbstractC24090b.m83710a("build binded result for loopback.");
                    du$d du_d = new du$d();
                    du_d.m84548a(true);
                    du_d.m84554c("login success.");
                    du_d.m84551b("success");
                    du_d.m84547a("success");
                    C24292fa c24292fa3 = new C24292fa();
                    c24292fa3.m84829a(du_d.m84675a(), (String) null);
                    c24292fa3.m84828a((short) 2);
                    c24292fa3.m84824a(pblv.COLLECT_MODE_DEFAULT);
                    c24292fa3.m84827a("BIND", (String) null);
                    c24292fa3.m84826a(c24292fa.m84839e());
                    c24292fa3.m84835b(null);
                    c24292fa3.m84838c(c24292fa.m84841g());
                    c24292fa2 = c24292fa3;
                } else if (!"UBND".equals(strM84821a) && "SECMSG".equals(strM84821a)) {
                    C24292fa c24292fa4 = new C24292fa();
                    c24292fa4.m84824a(pblv.COLLECT_MODE_DEFAULT);
                    c24292fa4.m84827a("SECMSG", (String) null);
                    c24292fa4.m84838c(c24292fa.m84841g());
                    c24292fa4.m84826a(c24292fa.m84839e());
                    c24292fa4.m84828a(c24292fa.m84823a());
                    c24292fa4.m84835b(c24292fa.m84840f());
                    c24292fa4.m84829a(c24292fa.m84832a(C24462aw.m86124a().m86126a(String.valueOf(pblv.COLLECT_MODE_DEFAULT), c24292fa.m84841g()).f77964h), (String) null);
                    c24292fa2 = c24292fa4;
                }
            }
            if (c24292fa2 != null) {
                for (Map.Entry<InterfaceC24308fq, AbstractC24303fl.a> entry : C24301fj.this.f76661a.m84896a().entrySet()) {
                    if (C24301fj.this.f76660a != entry.getKey()) {
                        entry.getValue().m84914a(c24292fa2);
                    }
                }
            }
        }

        @Override // com.xiaomi.push.InterfaceC24308fq
        /* JADX INFO: renamed from: a */
        public void mo84885a(AbstractC24321gc abstractC24321gc) {
            StringBuilder sb;
            String strMo84978a;
            if (C24301fj.f76659a) {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(C24301fj.this.f76664a.format(new Date()));
                sb.append(this.f76667a);
                sb.append(" PKT ");
                strMo84978a = abstractC24321gc.mo84978a();
            } else {
                sb = new StringBuilder();
                sb.append("[Slim] ");
                sb.append(C24301fj.this.f76664a.format(new Date()));
                sb.append(this.f76667a);
                sb.append(" PKT [");
                sb.append(abstractC24321gc.m85014k());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
                sb.append(abstractC24321gc.m85013j());
                strMo84978a = "]";
            }
            sb.append(strMo84978a);
            AbstractC24090b.m83717c(sb.toString());
        }

        @Override // com.xiaomi.push.InterfaceC24316fy
        /* JADX INFO: renamed from: a */
        public boolean mo84886a(AbstractC24321gc abstractC24321gc) {
            return true;
        }
    }

    public C24301fj(AbstractC24303fl abstractC24303fl) {
        this.f76661a = abstractC24303fl;
        m84883a();
    }

    /* JADX INFO: renamed from: a */
    public final void m84883a() {
        this.f76660a = new a(true);
        this.f76665b = new a(false);
        AbstractC24303fl abstractC24303fl = this.f76661a;
        a aVar = this.f76660a;
        abstractC24303fl.m84900a(aVar, aVar);
        AbstractC24303fl abstractC24303fl2 = this.f76661a;
        a aVar2 = this.f76665b;
        abstractC24303fl2.m84908b(aVar2, aVar2);
        this.f76662a = new C24302fk(this);
    }
}
