package com.beizi.fusion;

import com.beizi.fusion.C6214g2;

/* JADX INFO: renamed from: com.beizi.fusion.e */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6154e implements C6214g2.a {
    ASNP_AES("@/.D>XVX5zhOdwj8", "\u007f}{y<usqomkigeca");


    /* JADX INFO: renamed from: a */
    private final String f23711a;

    /* JADX INFO: renamed from: b */
    private final String f23712b;

    EnumC6154e(String str, String str2) {
        this.f23711a = str;
        this.f23712b = str2;
    }

    @Override // com.beizi.fusion.C6214g2.a
    /* JADX INFO: renamed from: a */
    public String mo20792a() {
        return m20790a(this.f23712b);
    }

    @Override // com.beizi.fusion.C6214g2.a
    /* JADX INFO: renamed from: b */
    public String mo20793b() {
        return m20790a(this.f23711a);
    }

    /* JADX INFO: renamed from: a */
    private String m20790a(String str) {
        try {
            StringBuilder sb = new StringBuilder(str);
            sb.reverse();
            for (int i = 0; i < sb.length(); i++) {
                sb.setCharAt(i, (char) (sb.charAt(i) - i));
            }
            return sb.toString();
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return "";
        }
    }
}
