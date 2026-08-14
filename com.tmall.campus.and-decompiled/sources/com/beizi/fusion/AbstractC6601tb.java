package com.beizi.fusion;

import android.content.Context;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.tb */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6601tb extends AbstractC6194fa implements InterfaceC6462ob {

    /* JADX INFO: renamed from: d */
    protected final AbstractC6134d6 f26490d;

    public AbstractC6601tb(Context context, AbstractC6138da abstractC6138da) {
        super(context, abstractC6138da);
        this.f26490d = (AbstractC6134d6) super.m21181a();
    }

    /* JADX INFO: renamed from: a */
    public void mo24632a(Context context) {
        if (context == null || !this.f26490d.m21029f()) {
            return;
        }
        this.f26490d.m20639a(true);
        this.f26490d.m20646b(context);
    }

    @Override // com.beizi.fusion.InterfaceC6462ob
    /* JADX INFO: renamed from: b */
    public void mo23498b(Map map) {
        AbstractC6134d6 abstractC6134d6 = this.f26490d;
        if (abstractC6134d6 != null) {
            abstractC6134d6.m20644a(map);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m24633d() {
        AbstractC6134d6 abstractC6134d6 = this.f26490d;
        if (abstractC6134d6 != null) {
            abstractC6134d6.mo20651k();
        }
    }

    /* JADX INFO: renamed from: e */
    public Map m24634e() {
        AbstractC6134d6 abstractC6134d6 = this.f26490d;
        return abstractC6134d6 != null ? abstractC6134d6.m20652l() : Collections.EMPTY_MAP;
    }

    /* JADX INFO: renamed from: f */
    public boolean m24635f() {
        AbstractC6134d6 abstractC6134d6 = this.f26490d;
        return abstractC6134d6 != null && abstractC6134d6.m20654n();
    }

    @Override // com.beizi.fusion.InterfaceC6462ob
    public int getECPM() {
        AbstractC6134d6 abstractC6134d6 = this.f26490d;
        if (abstractC6134d6 != null) {
            return abstractC6134d6.m20653m();
        }
        return 0;
    }

    @Override // com.beizi.fusion.InterfaceC6462ob
    /* JADX INFO: renamed from: a */
    public void mo23497a(Map map) {
        AbstractC6134d6 abstractC6134d6 = this.f26490d;
        if (abstractC6134d6 != null) {
            abstractC6134d6.m20648b(map);
        }
    }
}
