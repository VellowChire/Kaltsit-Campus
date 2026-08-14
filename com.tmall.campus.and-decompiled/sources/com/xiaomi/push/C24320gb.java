package com.xiaomi.push;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.xiaomi.push.gb */
/* JADX INFO: loaded from: classes8.dex */
public class C24320gb extends AbstractC24321gc {

    /* JADX INFO: renamed from: a */
    public boolean f76741a;

    /* JADX INFO: renamed from: b */
    public String f76742b;

    /* JADX INFO: renamed from: b */
    public boolean f76743b;

    /* JADX INFO: renamed from: c */
    public String f76744c;

    /* JADX INFO: renamed from: d */
    public String f76745d;

    /* JADX INFO: renamed from: e */
    public String f76746e;

    /* JADX INFO: renamed from: f */
    public String f76747f;

    /* JADX INFO: renamed from: g */
    public String f76748g;

    /* JADX INFO: renamed from: h */
    public String f76749h;

    /* JADX INFO: renamed from: i */
    public String f76750i;

    /* JADX INFO: renamed from: j */
    public String f76751j;

    /* JADX INFO: renamed from: k */
    public String f76752k;

    /* JADX INFO: renamed from: l */
    public String f76753l;

    public C24320gb() {
        this.f76742b = null;
        this.f76744c = null;
        this.f76741a = false;
        this.f76750i = "";
        this.f76751j = "";
        this.f76752k = "";
        this.f76753l = "";
        this.f76743b = false;
    }

    public C24320gb(Bundle bundle) {
        super(bundle);
        this.f76742b = null;
        this.f76744c = null;
        this.f76741a = false;
        this.f76750i = "";
        this.f76751j = "";
        this.f76752k = "";
        this.f76753l = "";
        this.f76743b = false;
        this.f76742b = bundle.getString("ext_msg_type");
        this.f76745d = bundle.getString("ext_msg_lang");
        this.f76744c = bundle.getString("ext_msg_thread");
        this.f76746e = bundle.getString("ext_msg_sub");
        this.f76747f = bundle.getString("ext_msg_body");
        this.f76748g = bundle.getString("ext_body_encode");
        this.f76749h = bundle.getString("ext_msg_appid");
        this.f76741a = bundle.getBoolean("ext_msg_trans", false);
        this.f76743b = bundle.getBoolean("ext_msg_encrypt", false);
        this.f76750i = bundle.getString("ext_msg_seq");
        this.f76751j = bundle.getString("ext_msg_mseq");
        this.f76752k = bundle.getString("ext_msg_fseq");
        this.f76753l = bundle.getString("ext_msg_status");
    }

    @Override // com.xiaomi.push.AbstractC24321gc
    /* JADX INFO: renamed from: a */
    public Bundle mo84976a() {
        Bundle bundleMo84976a = super.mo84976a();
        if (!TextUtils.isEmpty(this.f76742b)) {
            bundleMo84976a.putString("ext_msg_type", this.f76742b);
        }
        String str = this.f76745d;
        if (str != null) {
            bundleMo84976a.putString("ext_msg_lang", str);
        }
        String str2 = this.f76746e;
        if (str2 != null) {
            bundleMo84976a.putString("ext_msg_sub", str2);
        }
        String str3 = this.f76747f;
        if (str3 != null) {
            bundleMo84976a.putString("ext_msg_body", str3);
        }
        if (!TextUtils.isEmpty(this.f76748g)) {
            bundleMo84976a.putString("ext_body_encode", this.f76748g);
        }
        String str4 = this.f76744c;
        if (str4 != null) {
            bundleMo84976a.putString("ext_msg_thread", str4);
        }
        String str5 = this.f76749h;
        if (str5 != null) {
            bundleMo84976a.putString("ext_msg_appid", str5);
        }
        if (this.f76741a) {
            bundleMo84976a.putBoolean("ext_msg_trans", true);
        }
        if (!TextUtils.isEmpty(this.f76750i)) {
            bundleMo84976a.putString("ext_msg_seq", this.f76750i);
        }
        if (!TextUtils.isEmpty(this.f76751j)) {
            bundleMo84976a.putString("ext_msg_mseq", this.f76751j);
        }
        if (!TextUtils.isEmpty(this.f76752k)) {
            bundleMo84976a.putString("ext_msg_fseq", this.f76752k);
        }
        if (this.f76743b) {
            bundleMo84976a.putBoolean("ext_msg_encrypt", true);
        }
        if (!TextUtils.isEmpty(this.f76753l)) {
            bundleMo84976a.putString("ext_msg_status", this.f76753l);
        }
        return bundleMo84976a;
    }

    @Override // com.xiaomi.push.AbstractC24321gc
    /* JADX INFO: renamed from: a */
    public String mo84978a() {
        C24325gg c24325ggM85007a;
        StringBuilder sb = new StringBuilder();
        sb.append("<message");
        if (m85024p() != null) {
            sb.append(" xmlns=\"");
            sb.append(m85024p());
            sb.append("\"");
        }
        if (this.f76745d != null) {
            sb.append(" xml:lang=\"");
            sb.append(m84999h());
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
        if (!TextUtils.isEmpty(m84991d())) {
            sb.append(" seq=\"");
            sb.append(m84991d());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(m84993e())) {
            sb.append(" mseq=\"");
            sb.append(m84993e());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(m84995f())) {
            sb.append(" fseq=\"");
            sb.append(m84995f());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(m84997g())) {
            sb.append(" status=\"");
            sb.append(m84997g());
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
        if (this.f76741a) {
            sb.append(" transient=\"true\"");
        }
        if (!TextUtils.isEmpty(this.f76749h)) {
            sb.append(" appid=\"");
            sb.append(m84989c());
            sb.append("\"");
        }
        if (!TextUtils.isEmpty(this.f76742b)) {
            sb.append(" type=\"");
            sb.append(this.f76742b);
            sb.append("\"");
        }
        if (this.f76743b) {
            sb.append(" s=\"1\"");
        }
        sb.append(">");
        if (this.f76746e != null) {
            sb.append("<subject>");
            sb.append(C24332gn.m85050a(this.f76746e));
            sb.append("</subject>");
        }
        if (this.f76747f != null) {
            sb.append("<body");
            if (!TextUtils.isEmpty(this.f76748g)) {
                sb.append(" encode=\"");
                sb.append(this.f76748g);
                sb.append("\"");
            }
            sb.append(">");
            sb.append(C24332gn.m85050a(this.f76747f));
            sb.append("</body>");
        }
        if (this.f76744c != null) {
            sb.append("<thread>");
            sb.append(this.f76744c);
            sb.append("</thread>");
        }
        if ("error".equalsIgnoreCase(this.f76742b) && (c24325ggM85007a = m85007a()) != null) {
            sb.append(c24325ggM85007a.m85030a());
        }
        sb.append(m85022o());
        sb.append("</message>");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m84983a(String str) {
        this.f76749h = str;
    }

    /* JADX INFO: renamed from: a */
    public void m84984a(String str, String str2) {
        this.f76747f = str;
        this.f76748g = str2;
    }

    /* JADX INFO: renamed from: a */
    public void m84985a(boolean z) {
        this.f76741a = z;
    }

    /* JADX INFO: renamed from: b */
    public String m84986b() {
        return this.f76742b;
    }

    /* JADX INFO: renamed from: b */
    public void m84987b(String str) {
        this.f76750i = str;
    }

    /* JADX INFO: renamed from: b */
    public void m84988b(boolean z) {
        this.f76743b = z;
    }

    /* JADX INFO: renamed from: c */
    public String m84989c() {
        return this.f76749h;
    }

    /* JADX INFO: renamed from: c */
    public void m84990c(String str) {
        this.f76751j = str;
    }

    /* JADX INFO: renamed from: d */
    public String m84991d() {
        return this.f76750i;
    }

    /* JADX INFO: renamed from: d */
    public void m84992d(String str) {
        this.f76752k = str;
    }

    /* JADX INFO: renamed from: e */
    public String m84993e() {
        return this.f76751j;
    }

    /* JADX INFO: renamed from: e */
    public void m84994e(String str) {
        this.f76753l = str;
    }

    @Override // com.xiaomi.push.AbstractC24321gc
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C24320gb c24320gb = (C24320gb) obj;
        if (!super.equals(c24320gb)) {
            return false;
        }
        String str = this.f76747f;
        if (str == null ? c24320gb.f76747f != null : !str.equals(c24320gb.f76747f)) {
            return false;
        }
        String str2 = this.f76745d;
        if (str2 == null ? c24320gb.f76745d != null : !str2.equals(c24320gb.f76745d)) {
            return false;
        }
        String str3 = this.f76746e;
        if (str3 == null ? c24320gb.f76746e != null : !str3.equals(c24320gb.f76746e)) {
            return false;
        }
        String str4 = this.f76744c;
        if (str4 == null ? c24320gb.f76744c == null : str4.equals(c24320gb.f76744c)) {
            return this.f76742b == c24320gb.f76742b;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public String m84995f() {
        return this.f76752k;
    }

    /* JADX INFO: renamed from: f */
    public void m84996f(String str) {
        this.f76742b = str;
    }

    /* JADX INFO: renamed from: g */
    public String m84997g() {
        return this.f76753l;
    }

    /* JADX INFO: renamed from: g */
    public void m84998g(String str) {
        this.f76746e = str;
    }

    /* JADX INFO: renamed from: h */
    public String m84999h() {
        return this.f76745d;
    }

    /* JADX INFO: renamed from: h */
    public void m85000h(String str) {
        this.f76747f = str;
    }

    @Override // com.xiaomi.push.AbstractC24321gc
    public int hashCode() {
        String str = this.f76742b;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f76747f;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f76744c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f76745d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f76746e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public void m85001i(String str) {
        this.f76744c = str;
    }

    /* JADX INFO: renamed from: j */
    public void m85002j(String str) {
        this.f76745d = str;
    }
}
