package com.kwad.components.p890ad.reward.p950l;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.utils.C15548ac;
import java.util.Observable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.l.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13333b extends Observable implements InterfaceC13335c, InterfaceC14555b {

    /* JADX INFO: renamed from: Ct */
    private boolean f56795Ct = false;

    /* JADX INFO: renamed from: Cu */
    protected String f56796Cu;

    /* JADX INFO: renamed from: Cv */
    protected String f56797Cv;

    /* JADX INFO: renamed from: kY */
    public final void m61237kY() {
        if (this.f56795Ct) {
            return;
        }
        this.f56795Ct = true;
        m61236ld();
    }

    /* JADX INFO: renamed from: kZ */
    public final void m61238kZ() {
        if (this.f56795Ct) {
            this.f56795Ct = false;
            m61236ld();
        }
    }

    @Override // com.kwad.components.p890ad.reward.p950l.InterfaceC13335c
    /* JADX INFO: renamed from: la */
    public final String mo61239la() {
        return this.f56796Cu;
    }

    @Override // com.kwad.components.p890ad.reward.p950l.InterfaceC13335c
    /* JADX INFO: renamed from: lb */
    public final String mo61240lb() {
        return this.f56797Cv;
    }

    public boolean isCompleted() {
        return m61235lc();
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "selfCompleted", this.f56795Ct);
        return jSONObject;
    }

    public void parseJson(@Nullable JSONObject jSONObject) {
        try {
            this.f56795Ct = jSONObject.optBoolean("selfCompleted");
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: lc */
    private boolean m61235lc() {
        return this.f56795Ct;
    }

    /* JADX INFO: renamed from: ld */
    private void m61236ld() {
        setChanged();
        notifyObservers(Boolean.valueOf(this.f56795Ct));
    }
}
