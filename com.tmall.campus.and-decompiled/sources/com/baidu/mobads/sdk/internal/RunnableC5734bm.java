package com.baidu.mobads.sdk.internal;

import android.text.TextUtils;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.internal.AbstractC5731bj;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bm */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC5734bm implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ IOAdEvent f21288a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ AbstractC5731bj.a f21289b;

    public RunnableC5734bm(AbstractC5731bj.a aVar, IOAdEvent iOAdEvent) {
        this.f21289b = aVar;
        this.f21288a = iOAdEvent;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2;
        IOAdEvent iOAdEvent = this.f21288a;
        if (iOAdEvent == null || TextUtils.isEmpty(iOAdEvent.getType())) {
            return;
        }
        String type = this.f21288a.getType();
        if (C5823z.f21822J.equals(type)) {
            AbstractC5731bj.this.mo17928a(this.f21288a);
            return;
        }
        if (C5823z.f21825M.equals(type)) {
            AbstractC5731bj.this.f21281p = this.f21288a.getMessage();
            AbstractC5731bj.this.mo18226q();
            return;
        }
        if (C5823z.f21826N.equals(type)) {
            AbstractC5731bj.this.mo18204e(this.f21288a);
            return;
        }
        if (C5823z.f21827O.equals(type)) {
            AbstractC5731bj.this.mo18206f(this.f21288a);
            return;
        }
        if (C5823z.f21835W.equals(type)) {
            AbstractC5731bj.this.mo18208g(this.f21288a);
            return;
        }
        String str3 = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        if (C5823z.f21899r.equals(type)) {
            HashMap map = (HashMap) this.f21288a.getData();
            if (map != null) {
                str3 = (String) map.get("error_message");
                Object obj = map.get("error_code");
                Object obj2 = obj;
                if (obj == null) {
                    obj2 = 0;
                }
                iIntValue = ((Integer) obj2).intValue();
                AbstractC5731bj.this.f21275j = (String) map.get(AbstractC5731bj.f21270e);
                str2 = AbstractC5731bj.this.f21275j;
            } else {
                str2 = "";
            }
            AbstractC5731bj.this.mo17931a(str3, iIntValue, str2);
            return;
        }
        if (C5823z.f21824L.equals(type)) {
            HashMap map2 = (HashMap) this.f21288a.getData();
            if (map2 != null) {
                str3 = (String) map2.get("error_message");
                Object obj3 = map2.get("error_code");
                Object obj4 = obj3;
                if (obj3 == null) {
                    obj4 = 0;
                }
                iIntValue2 = ((Integer) obj4).intValue();
                AbstractC5731bj.this.f21275j = (String) map2.get(AbstractC5731bj.f21270e);
                str = AbstractC5731bj.this.f21275j;
            } else {
                str = "";
            }
            AbstractC5731bj.this.mo17926a(iIntValue2, str3, str);
            return;
        }
        if (C5823z.f21820H.equals(type)) {
            AbstractC5731bj.this.mo18211h(this.f21288a);
            return;
        }
        if (C5823z.f21836X.equals(type)) {
            AbstractC5731bj.this.mo17936d();
            return;
        }
        if (C5823z.f21837Y.equals(type)) {
            AbstractC5731bj.this.mo17937d(this.f21288a);
            return;
        }
        if (C5823z.f21857aa.equals(type)) {
            AbstractC5731bj.this.mo18228s();
            return;
        }
        if (C5823z.f21858ab.equals(type)) {
            Map<String, Object> data = this.f21288a.getData();
            AbstractC5731bj.this.mo18194a(data != null ? "1".equals((String) data.get("serverVerify")) : false, data);
            return;
        }
        if (C5823z.f21859ac.equals(type)) {
            AbstractC5731bj.this.mo17932b();
            return;
        }
        if (C5823z.f21860ad.equals(type)) {
            AbstractC5731bj.this.mo17934c();
            return;
        }
        if (C5823z.f21861ae.equals(type)) {
            AbstractC5731bj.this.mo17934c();
            return;
        }
        if (C5823z.f21823K.equals(type)) {
            AbstractC5731bj.this.mo17933b(this.f21288a);
            return;
        }
        if (C5823z.f21862af.equals(type)) {
            AbstractC5731bj.this.mo18188a(this.f21288a.getMessage(), 1 == this.f21288a.getCode());
            return;
        }
        if (C5823z.f21863ag.equals(type)) {
            AbstractC5731bj.this.mo18205e(this.f21288a.getMessage());
            return;
        }
        if (C5823z.f21864ah.equals(type)) {
            AbstractC5731bj.this.mo18207f(this.f21288a.getMessage());
            return;
        }
        if (C5823z.f21865ai.equals(type)) {
            AbstractC5731bj.this.mo18203d(this.f21288a.getMessage());
            return;
        }
        if (C5823z.f21816D.equals(type)) {
            AbstractC5731bj.this.mo18209g(this.f21288a.getMessage());
            return;
        }
        if (C5823z.f21838Z.equals(type)) {
            AbstractC5731bj.this.mo18229t();
            return;
        }
        if (C5823z.f21866aj.equals(type)) {
            AbstractC5731bj.this.mo18200b(this.f21288a.getMessage(), 1 == this.f21288a.getCode());
            return;
        }
        if (C5823z.f21869am.equals(type)) {
            AbstractC5731bj.this.mo17935c(this.f21288a);
            return;
        }
        if (C5823z.f21867ak.equals(type)) {
            AbstractC5731bj.this.mo18230u();
            return;
        }
        if (C5823z.f21868al.equals(type)) {
            AbstractC5731bj.this.mo18231v();
            return;
        }
        if (C5823z.f21871ao.equals(type)) {
            AbstractC5731bj.this.mo18215i(this.f21288a);
            return;
        }
        if (C5823z.f21872ap.equals(type)) {
            AbstractC5731bj.this.mo18217j(this.f21288a);
        } else if (C5823z.f21870an.equals(type)) {
            AbstractC5731bj.this.mo18219k(this.f21288a);
        } else if (C5823z.f21873aq.equals(type)) {
            AbstractC5731bj.this.mo18221l(this.f21288a);
        }
    }
}
