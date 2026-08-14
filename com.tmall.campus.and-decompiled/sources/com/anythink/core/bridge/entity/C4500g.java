package com.anythink.core.bridge.entity;

import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4591p;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p157m.C4902f;

/* JADX INFO: renamed from: com.anythink.core.bridge.entity.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4500g extends AbstractC4495b {

    /* JADX INFO: renamed from: a */
    @DataField("placement_id")
    public String f10640a;

    /* JADX INFO: renamed from: b */
    @DataField("format")
    public int f10641b;

    /* JADX INFO: renamed from: c */
    @DataField("traffic_group_id")
    public int f10642c;

    /* JADX INFO: renamed from: d */
    @DataField("group_id")
    public int f10643d;

    /* JADX INFO: renamed from: e */
    @DataField("adsource_id")
    public String f10644e;

    /* JADX INFO: renamed from: f */
    @DataField("request_id")
    public String f10645f;

    /* JADX INFO: renamed from: g */
    @DataField("origin_request_id")
    public String f10646g;

    /* JADX INFO: renamed from: h */
    @DataField("x_c")
    public String f10647h;

    /* JADX INFO: renamed from: i */
    @DataField(C4591p.a.f12161c)
    public String f10648i;

    /* JADX INFO: renamed from: j */
    @DataField("network_firm_id")
    public int f10649j;

    /* JADX INFO: renamed from: k */
    @DataField("network_name")
    public String f10650k;

    /* JADX INFO: renamed from: l */
    @DataField("tp_bid_id")
    public String f10651l;

    /* JADX INFO: renamed from: m */
    @DataField(C4902f.f15179bB)
    public int f10652m;

    /* JADX INFO: renamed from: n */
    @DataField("mtg_mix_format")
    public int f10653n;

    /* JADX INFO: renamed from: o */
    @DataField("unit_group_content")
    public String f10654o;

    /* JADX INFO: renamed from: p */
    @DataField("bid_result_out_date_time")
    public long f10655p;

    /* JADX INFO: renamed from: q */
    @DataField("request_url")
    public String f10656q;

    /* JADX INFO: renamed from: r */
    @DataField("max_install_id_size")
    public int f10657r;

    /* JADX INFO: renamed from: s */
    @DataField("max_exclude_id_size")
    public int f10658s;

    public C4500g(C4682x c4682x) {
        this.f10652m = C4569s.m8182b().m8230G();
        this.f10653n = -1;
        if (c4682x != null) {
            this.f10640a = c4682x.f13642a;
            this.f10641b = c4682x.f13643b;
            this.f10642c = c4682x.f13644c;
            this.f10643d = c4682x.f13645d;
            this.f10644e = c4682x.f13646e;
            this.f10645f = c4682x.f13647f;
            this.f10646g = c4682x.f13648g;
            this.f10647h = c4682x.f13649h;
            this.f10648i = c4682x.f13650i;
            this.f10649j = c4682x.f13651j;
            this.f10650k = c4682x.f13652k;
            this.f10651l = c4682x.f13653l;
            this.f10652m = c4682x.f13654m;
            this.f10653n = c4682x.f13655n;
            this.f10654o = c4682x.f13656o;
            this.f10655p = c4682x.f13657p;
            this.f10656q = c4682x.f13658q;
            this.f10657r = c4682x.f13659r;
            this.f10658s = c4682x.f13660s;
        }
    }
}
