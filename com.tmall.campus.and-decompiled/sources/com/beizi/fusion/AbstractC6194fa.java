package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.AbstractC6165ea;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.fa */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6194fa {

    /* JADX INFO: renamed from: a */
    protected Context f23977a;

    /* JADX INFO: renamed from: b */
    protected AbstractC6138da f23978b;

    /* JADX INFO: renamed from: c */
    private final AbstractC6165ea f23979c;

    public AbstractC6194fa(Context context, AbstractC6138da abstractC6138da) {
        this.f23977a = context;
        this.f23978b = abstractC6138da;
        this.f23979c = AbstractC6165ea.b.m21032a(mo20450b(), context, abstractC6138da);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC6165ea m21181a() {
        return this.f23979c;
    }

    /* JADX INFO: renamed from: b */
    public abstract EnumC6127d mo20450b();

    /* JADX INFO: renamed from: c */
    public Map m21183c() {
        AbstractC6165ea abstractC6165ea = this.f23979c;
        return abstractC6165ea != null ? abstractC6165ea.m21028d() : Collections.EMPTY_MAP;
    }

    /* JADX INFO: renamed from: a */
    public void m21182a(InterfaceC6222ga interfaceC6222ga) {
        this.f23979c.mo20641a(interfaceC6222ga);
        this.f23979c.m21030h();
    }
}
