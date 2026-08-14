package com.xiaomi.push;

import android.os.Bundle;

/* JADX INFO: renamed from: com.xiaomi.push.ge */
/* JADX INFO: loaded from: classes8.dex */
public class C24323ge extends AbstractC24321gc {

    /* JADX INFO: renamed from: a */
    public int f76768a;

    /* JADX INFO: renamed from: a */
    public a f76769a;

    /* JADX INFO: renamed from: a */
    public b f76770a;

    /* JADX INFO: renamed from: b */
    public String f76771b;

    /* JADX INFO: renamed from: com.xiaomi.push.ge$a */
    public enum a {
        chat,
        available,
        away,
        xa,
        dnd
    }

    /* JADX INFO: renamed from: com.xiaomi.push.ge$b */
    public enum b {
        available,
        unavailable,
        subscribe,
        subscribed,
        unsubscribe,
        unsubscribed,
        error,
        probe
    }

    public C24323ge(Bundle bundle) {
        super(bundle);
        this.f76770a = b.available;
        this.f76771b = null;
        this.f76768a = Integer.MIN_VALUE;
        this.f76769a = null;
        if (bundle.containsKey("ext_pres_type")) {
            this.f76770a = b.valueOf(bundle.getString("ext_pres_type"));
        }
        if (bundle.containsKey("ext_pres_status")) {
            this.f76771b = bundle.getString("ext_pres_status");
        }
        if (bundle.containsKey("ext_pres_prio")) {
            this.f76768a = bundle.getInt("ext_pres_prio");
        }
        if (bundle.containsKey("ext_pres_mode")) {
            this.f76769a = a.valueOf(bundle.getString("ext_pres_mode"));
        }
    }

    public C24323ge(b bVar) {
        this.f76770a = b.available;
        this.f76771b = null;
        this.f76768a = Integer.MIN_VALUE;
        this.f76769a = null;
        m85027a(bVar);
    }

    @Override // com.xiaomi.push.AbstractC24321gc
    /* JADX INFO: renamed from: a */
    public Bundle mo84976a() {
        Bundle bundleMo84976a = super.mo84976a();
        b bVar = this.f76770a;
        if (bVar != null) {
            bundleMo84976a.putString("ext_pres_type", bVar.toString());
        }
        String str = this.f76771b;
        if (str != null) {
            bundleMo84976a.putString("ext_pres_status", str);
        }
        int i = this.f76768a;
        if (i != Integer.MIN_VALUE) {
            bundleMo84976a.putInt("ext_pres_prio", i);
        }
        a aVar = this.f76769a;
        if (aVar != null && aVar != a.available) {
            bundleMo84976a.putString("ext_pres_mode", aVar.toString());
        }
        return bundleMo84976a;
    }

    @Override // com.xiaomi.push.AbstractC24321gc
    /* JADX INFO: renamed from: a */
    public String mo84978a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<presence");
        if (m85024p() != null) {
            sb.append(" xmlns=\"");
            sb.append(m85024p());
            sb.append("\"");
        }
        if (m85013j() != null) {
            sb.append(" id=\"");
            sb.append(m85013j());
            sb.append("\"");
        }
        if (m85016l() != null) {
            sb.append(" to=\"");
            sb.append(C24332gn.m85050a(m85016l()));
            sb.append("\"");
        }
        if (m85018m() != null) {
            sb.append(" from=\"");
            sb.append(C24332gn.m85050a(m85018m()));
            sb.append("\"");
        }
        if (m85014k() != null) {
            sb.append(" chid=\"");
            sb.append(C24332gn.m85050a(m85014k()));
            sb.append("\"");
        }
        if (this.f76770a != null) {
            sb.append(" type=\"");
            sb.append(this.f76770a);
            sb.append("\"");
        }
        sb.append(">");
        if (this.f76771b != null) {
            sb.append("<status>");
            sb.append(C24332gn.m85050a(this.f76771b));
            sb.append("</status>");
        }
        if (this.f76768a != Integer.MIN_VALUE) {
            sb.append("<priority>");
            sb.append(this.f76768a);
            sb.append("</priority>");
        }
        a aVar = this.f76769a;
        if (aVar != null && aVar != a.available) {
            sb.append("<show>");
            sb.append(this.f76769a);
            sb.append("</show>");
        }
        sb.append(m85022o());
        C24325gg c24325ggM85007a = m85007a();
        if (c24325ggM85007a != null) {
            sb.append(c24325ggM85007a.m85030a());
        }
        sb.append("</presence>");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m85025a(int i) {
        if (i >= -128 && i <= 128) {
            this.f76768a = i;
            return;
        }
        throw new IllegalArgumentException("Priority value " + i + " is not valid. Valid range is -128 through 128.");
    }

    /* JADX INFO: renamed from: a */
    public void m85026a(a aVar) {
        this.f76769a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m85027a(b bVar) {
        if (bVar == null) {
            throw new NullPointerException("Type cannot be null");
        }
        this.f76770a = bVar;
    }

    /* JADX INFO: renamed from: a */
    public void m85028a(String str) {
        this.f76771b = str;
    }
}
