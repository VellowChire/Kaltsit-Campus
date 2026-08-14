package p007cj.mobile.p012fw.activity;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import p007cj.mobile.C1522_f;
import p007cj.mobile._fg;
import p007cj.mobile._fi;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.p012fw.activity.PtgInteractionPortraitActivity;

/* JADX INFO: renamed from: cj.mobile.fw.activity._a */
/* JADX INFO: loaded from: classes.dex */
public final class C2068_a implements PtgInteractionPortraitActivity.InterfaceC2063_c {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Activity f2758_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ C1522_f f2759_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ AdSlot f2760_c;

    public C2068_a(Activity activity, C1522_f c1522_f, AdSlot adSlot) {
        this.f2758_a = activity;
        this.f2759_b = c1522_f;
        this.f2760_c = adSlot;
    }

    /* JADX INFO: renamed from: _a */
    public final void m1245_a() {
        C1522_f c1522_f;
        if (this.f2758_a == null || (c1522_f = this.f2759_b) == null || this.f2760_c == null) {
            return;
        }
        _fi _fiVar = c1522_f.f874_F;
        _fg _fgVarM667_a = _fg.m667_a();
        String strValueOf = String.valueOf(this.f2759_b.hashCode());
        C1522_f c1522_f2 = this.f2759_b;
        AdSlot adSlot = this.f2760_c;
        _fgVarM667_a.getClass();
        if (!TextUtils.isEmpty(strValueOf)) {
            if (_fiVar != null) {
                _fgVarM667_a.f987_a.putIfAbsent(strValueOf, _fiVar);
            }
            _fgVarM667_a.f988_b.putIfAbsent(strValueOf, c1522_f2);
            _fgVarM667_a.f989_c.putIfAbsent(strValueOf, adSlot);
        }
        Intent intent = new Intent(this.f2758_a, (Class<?>) PtgInteractionPortraitActivity.class);
        if (_fiVar != null && _fiVar.f993_a == 1) {
            intent = new Intent(this.f2758_a, (Class<?>) PtgInteractionLandscapeActivity.class);
        }
        intent.setFlags(268435456);
        intent.putExtra("advert_hash_code_key", String.valueOf(this.f2759_b.hashCode()));
        this.f2758_a.startActivity(intent);
    }
}
