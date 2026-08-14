package p007cj.mobile;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ProgressBar;
import org.json.JSONObject;
import p007cj.mobile._lh;
import p007cj.mobile._mm;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.model.AppInfo;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _lg implements _p4 {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _lh f1777_a;

    public _lg(_lh _lhVar) {
        this.f1777_a = _lhVar;
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _a */
    public final void mo876_a() {
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1777_a.f1783_f;
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _b */
    public final void mo880_b() {
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1777_a.f1783_f;
        if (interfaceC1639_c != null) {
            _mm.C1665_e c1665_e = (_mm.C1665_e) interfaceC1639_c;
            boolean zM493_a = _mm.this.f1971_b.f894_c != null ? _c9.m493_a(PtgAdSdk.getContext(), _mm.this.f1971_b.f894_c.getPackage_name()) : false;
            _mm _mmVar = _mm.this;
            Object[][] objArr = {new Object[]{"isInstalled", Boolean.valueOf(zM493_a)}};
            _mmVar.getClass();
            _mmVar.m964_a("onAppInstalledCallback", _mm.m958_a(objArr));
        }
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _c */
    public final void mo882_c() {
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1777_a.f1783_f;
        if (interfaceC1639_c != null) {
            _mm.this.m965_e();
        }
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _d */
    public final void mo883_d() {
        _lh _lhVar;
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1777_a.f1783_f;
        if (interfaceC1639_c == null || (_lhVar = _mm.this.f1970_a) == null) {
            return;
        }
        _lhVar.f1785_h = true;
        NiceVideoPlayer niceVideoPlayer = _lhVar.f1778_a;
        if (niceVideoPlayer != null) {
            if (niceVideoPlayer.f2806_i == 4) {
                NiceVideoPlayer.m1256_a(new _he(niceVideoPlayer));
            } else {
                niceVideoPlayer.m1260_d();
            }
        }
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _e */
    public final void mo884_e() {
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1777_a.f1783_f;
        if (interfaceC1639_c != null) {
            _mm.C1665_e c1665_e = (_mm.C1665_e) interfaceC1639_c;
            boolean zM556_a = false;
            if (_mm.this.f1971_b != null) {
                Context context = PtgAdSdk.getContext();
                C1522_f c1522_f = _mm.this.f1971_b;
                if (context != null && c1522_f != null) {
                    try {
                        AppInfo appInfo = c1522_f.f894_c;
                        zM556_a = _d6.m556_a(_d6.m553_a(context, _d6.m555_a((appInfo == null || TextUtils.isEmpty(appInfo.getName())) ? "应用" : c1522_f.f894_c.getName(), ".apk")));
                    } catch (Exception unused) {
                    }
                }
            }
            _mm _mmVar = _mm.this;
            Object[][] objArr = {new Object[]{"isDownloaded", Boolean.valueOf(zM556_a)}};
            _mmVar.getClass();
            _mmVar.m964_a("onAppDownloadCallback", _mm.m958_a(objArr));
        }
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _g */
    public final void mo885_g() {
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1777_a.f1783_f;
        if (interfaceC1639_c != null) {
            _mm.C1665_e c1665_e = (_mm.C1665_e) interfaceC1639_c;
            _mm _mmVar = _mm.this;
            _mmVar.f1986_q = true;
            ProgressBar progressBar = _mmVar.f1984_o;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            _mm _mmVar2 = _mm.this;
            if (!_mmVar2.f1975_f || (_mmVar2.f1987_r && _mmVar2.f1986_q)) {
                _mmVar2.m964_a("startTime", null);
            }
            _mm.m961_b(_mm.this);
        }
    }

    @Override // p007cj.mobile._p4
    public final void pauseVideo() {
        _lh _lhVar;
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1777_a.f1783_f;
        if (interfaceC1639_c == null || (_lhVar = _mm.this.f1970_a) == null) {
            return;
        }
        NiceVideoPlayer niceVideoPlayer = _lhVar.f1778_a;
        niceVideoPlayer.getClass();
        NiceVideoPlayer.m1256_a(new _hd(niceVideoPlayer));
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _a */
    public final void mo878_a(int i, JSONObject jSONObject) {
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1777_a.f1783_f;
        if (interfaceC1639_c != null) {
            _mm.m960_a(_mm.this, i, jSONObject);
        }
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _a */
    public final void mo877_a(int i) {
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1777_a.f1783_f;
        if (interfaceC1639_c != null) {
            _mm.C1665_e c1665_e = (_mm.C1665_e) interfaceC1639_c;
            _mm _mmVar = _mm.this;
            _mmVar.f1985_p = i;
            if (_mmVar.f1971_b == null) {
                return;
            }
            if (i >= 0) {
                _m1.m922_a().m923_a(r1.f1971_b.m641_e(), _mm.this.f1971_b.m641_e() - i, _mm.this.f1974_e);
            }
            _mm _mmVar2 = _mm.this;
            _ky _kyVar = _mmVar2.f1993_x;
            if (_kyVar != null) {
                if (i != -1 && i != 0) {
                    C1522_f c1522_f = _mmVar2.f1971_b;
                    _kyVar.m869_a(c1522_f, ((long) (c1522_f.m641_e() - i)) * 1000);
                } else {
                    _kyVar.m869_a(_mmVar2.f1971_b, -1L);
                }
            }
        }
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _b */
    public final void mo881_b(String str) {
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1777_a.f1783_f;
        if (interfaceC1639_c != null) {
            _mm.m959_a(_mm.this);
        }
    }

    @Override // p007cj.mobile._p4
    /* JADX INFO: renamed from: _a */
    public final void mo879_a(boolean z) {
        _lh _lhVar;
        _lh.InterfaceC1639_c interfaceC1639_c = this.f1777_a.f1783_f;
        if (interfaceC1639_c == null || (_lhVar = _mm.this.f1970_a) == null) {
            return;
        }
        _lhVar.setMute(z);
    }
}
