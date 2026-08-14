package com.byazt.p370fm;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p334dt.C7555a;
import com.byazt.p386gf.C7966vf;
import com.byazt.p419hr.C8154vf;
import com.byazt.p427hz.C8192dt;
import com.byazt.p505ln.C8816jq;
import com.byazt.p575oy.C9390c;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p702um.InterfaceC10234vf;
import com.byazt.p702um.ThemeStatusBroadcastReceiver;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p806zc.C11054vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.sto.C10008a;
import com.byazt.sto.C10012vf;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 2134})
public abstract class BackupView extends FrameLayout implements InterfaceC10234vf {

    /* JADX INFO: renamed from: a */
    public C7088k f33282a;

    /* JADX INFO: renamed from: dt */
    public Dialog f33283dt;

    /* JADX INFO: renamed from: fo */
    public boolean f33284fo;

    /* JADX INFO: renamed from: g */
    public boolean f33285g;

    /* JADX INFO: renamed from: i */
    public String f33286i;

    /* JADX INFO: renamed from: ju */
    public NativeVideoTsView f33287ju;

    /* JADX INFO: renamed from: l */
    public C7966vf f33288l;

    /* JADX INFO: renamed from: mj */
    public int f33289mj;

    /* JADX INFO: renamed from: t */
    public C7555a f33290t;

    /* JADX INFO: renamed from: vf */
    public Context f33291vf;

    /* JADX INFO: renamed from: w */
    public int f33292w;

    /* JADX INFO: renamed from: y */
    public int f33293y;

    /* JADX INFO: renamed from: z */
    public String f33294z;

    @Override // com.byazt.p702um.InterfaceC10234vf
    /* JADX INFO: renamed from: b_ */
    public void mo34347b_(int i) {
    }

    /* JADX INFO: renamed from: vf */
    public abstract void mo34352vf(View view, int i, C7072e c7072e);

    public BackupView(Context context) {
        super(context);
        this.f33286i = C7555a.AD_TAG_FEED;
        this.f33285g = true;
        this.f33284fo = true;
        this.f33288l = new C7966vf();
        m34342a();
    }

    /* JADX INFO: renamed from: a */
    private void m34342a() {
        setTag("tt_express_backup_fl_tag_26");
    }

    public C7088k getMeta() {
        return this.f33282a;
    }

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public void setDislikeInner(AbstractC9904mj abstractC9904mj) {
        if (abstractC9904mj instanceof C7555a) {
            this.f33290t = (C7555a) abstractC9904mj;
        }
    }

    public void setDislikeOuter(Dialog dialog) {
        this.f33283dt = dialog;
    }

    /* JADX INFO: renamed from: vf */
    public void m34350vf() {
        Dialog dialog = this.f33283dt;
        if (dialog != null) {
            dialog.show();
            return;
        }
        C7555a c7555a = this.f33290t;
        if (c7555a != null) {
            c7555a.showDislikeDialog();
        } else {
            TTDelegateActivity.m55485vf(getContext(), this.f33282a);
        }
    }

    public String getNameOrSource() {
        C7088k c7088k = this.f33282a;
        if (c7088k == null) {
            return "";
        }
        if (c7088k.mo28284lg() == null || TextUtils.isEmpty(this.f33282a.mo28284lg().m28041t())) {
            return !TextUtils.isEmpty(this.f33282a.m28340pe()) ? this.f33282a.m28340pe() : "";
        }
        return this.f33282a.mo28284lg().m28041t();
    }

    public String getTitle() {
        if (this.f33282a.mo28284lg() != null && !TextUtils.isEmpty(this.f33282a.mo28284lg().m28041t())) {
            return this.f33282a.mo28284lg().m28041t();
        }
        if (!TextUtils.isEmpty(this.f33282a.m28340pe())) {
            return this.f33282a.m28340pe();
        }
        if (!TextUtils.isEmpty(this.f33282a.mo28422v_())) {
            return this.f33282a.mo28422v_();
        }
        return "";
    }

    public String getDescription() {
        if (!TextUtils.isEmpty(this.f33282a.mo28422v_())) {
            return this.f33282a.mo28422v_();
        }
        if (!TextUtils.isEmpty(this.f33282a.m28345pr())) {
            return this.f33282a.m28345pr();
        }
        return "";
    }

    public float getRealWidth() {
        return C11112ab.m54235dt(this.f33291vf, this.f33292w);
    }

    public float getRealHeight() {
        return C11112ab.m54235dt(this.f33291vf, this.f33289mj);
    }

    /* JADX INFO: renamed from: vf */
    public void mo34353vf(View view, boolean z) {
        final C10008a c10008a;
        if (view == null) {
            return;
        }
        if (z) {
            Context context = this.f33291vf;
            C7088k c7088k = this.f33282a;
            String str = this.f33286i;
            c10008a = new C10012vf(context, c7088k, str, C11136po.m54487dt(str));
        } else {
            Context context2 = this.f33291vf;
            C7088k c7088k2 = this.f33282a;
            String str2 = this.f33286i;
            c10008a = new C10008a(context2, c7088k2, str2, C11136po.m54487dt(str2));
        }
        view.setOnTouchListener(c10008a);
        view.setOnClickListener(c10008a);
        InterfaceC7838t interfaceC7838t = new InterfaceC7838t() { // from class: com.byazt.fm.BackupView.1
            @Override // com.byazt.p370fm.InterfaceC7838t
            /* JADX INFO: renamed from: vf */
            public void mo34354vf(View view2, int i, C7072e c7072e) {
                try {
                    c7072e.m27781vf().put("click_extra_map", (Object) ((C8154vf) c10008a.m48344vf(C8154vf.class)).m36847i());
                } catch (JSONException unused) {
                }
                BackupView.this.mo34352vf(view2, i, c7072e);
            }
        };
        C11054vf c11054vf = (C11054vf) c10008a.m48344vf(C11054vf.class);
        if (c11054vf != null) {
            c11054vf.m53970vf(interfaceC7838t);
            c11054vf.m53969vf(z ? 2 : 1);
        }
    }

    /* JADX INFO: renamed from: vf */
    public View m34348vf(final NativeExpressView nativeExpressView) {
        NativeVideoTsView nativeVideoTsView;
        NativeVideoTsView nativeVideoTsView2 = this.f33287ju;
        if (nativeVideoTsView2 != null) {
            return nativeVideoTsView2;
        }
        if (this.f33282a != null && this.f33291vf != null) {
            if (m34345t()) {
                try {
                    NativeVideoTsView nativeVideoTsViewMo34349vf = mo34349vf(this.f33291vf, this.f33282a, this.f33286i, true, false);
                    this.f33287ju = nativeVideoTsViewMo34349vf;
                    nativeVideoTsViewMo34349vf.setAdCreativeClickListener(new NativeVideoTsView.InterfaceC10491vf() { // from class: com.byazt.fm.BackupView.2
                        @Override // com.byazt.p749wp.NativeVideoTsView.InterfaceC10491vf
                        /* JADX INFO: renamed from: vf */
                        public void mo32407vf(View view, int i) {
                            AbstractC7841vf expressInteractionListener = nativeExpressView.getExpressInteractionListener();
                            if (expressInteractionListener == null) {
                                return;
                            }
                            expressInteractionListener.mo30497vf(view, i);
                        }
                    });
                    this.f33287ju.setVideoCacheUrl(this.f33294z);
                    this.f33287ju.setControllerStatusCallBack(new NativeVideoTsView.InterfaceC10489dt() { // from class: com.byazt.fm.BackupView.3
                        @Override // com.byazt.p749wp.NativeVideoTsView.InterfaceC10489dt
                        /* JADX INFO: renamed from: vf */
                        public void mo32408vf(boolean z, long j, long j2, long j3, boolean z2, boolean z3) {
                            C7966vf c7966vf = BackupView.this.f33288l;
                            c7966vf.f34340vf = z;
                            c7966vf.f34337i = j;
                            c7966vf.f34341w = j2;
                            c7966vf.f34338mj = j3;
                            c7966vf.f34336dt = z2;
                            c7966vf.f34342y = z3;
                        }
                    });
                    this.f33287ju.setIsAutoPlay(this.f33285g);
                    this.f33287ju.setIsQuiet(this.f33284fo);
                } catch (Throwable unused) {
                    this.f33287ju = null;
                }
            }
            if (m34345t() && (nativeVideoTsView = this.f33287ju) != null && nativeVideoTsView.mo50405vf(0L, true, false)) {
                return this.f33287ju;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public NativeVideoTsView mo34349vf(Context context, C7088k c7088k, String str, boolean z, boolean z2) {
        return new NativeVideoTsView(context, c7088k, str, z, z2);
    }

    /* JADX INFO: renamed from: t */
    private boolean m34345t() {
        if (m34344i()) {
            return m34343dt();
        }
        C7088k c7088k = this.f33282a;
        return c7088k != null && C7088k.m28108t(c7088k);
    }

    /* JADX INFO: renamed from: dt */
    private boolean m34343dt() {
        C8192dt c8192dtM28719lg;
        C7088k c7088k = this.f33282a;
        return (c7088k == null || c7088k.m28479vi() == 1 || (c8192dtM28719lg = C7104ox.m28719lg(this.f33282a)) == null || TextUtils.isEmpty(c8192dtM28719lg.getVideo_url())) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    private boolean m34344i() {
        return TextUtils.equals(this.f33286i, "splash_ad") || TextUtils.equals(this.f33286i, "cache_splash_ad");
    }

    /* JADX INFO: renamed from: a */
    public void m34346a(int i) {
        this.f33284fo = this.f33282a.m28388sz() == 1;
        int iM52411w = C9390c.m44357a().m52411w(i);
        if (3 == iM52411w) {
            this.f33285g = false;
            return;
        }
        if (1 != iM52411w || !C8816jq.m41017dt(this.f33291vf)) {
            if (2 == iM52411w) {
                if (C8816jq.m41018i(this.f33291vf) || C8816jq.m41017dt(this.f33291vf) || C8816jq.m41023w(this.f33291vf)) {
                    this.f33285g = true;
                    return;
                }
                return;
            }
            if (5 != iM52411w) {
                return;
            }
            if (!C8816jq.m41017dt(this.f33291vf) && !C8816jq.m41023w(this.f33291vf)) {
                return;
            }
        }
        this.f33285g = true;
    }

    /* JADX INFO: renamed from: vf */
    public void m34351vf(View view) {
        if (C7104ox.m28719lg(this.f33282a) == null || view == null) {
            return;
        }
        mo34353vf(view, this.f33282a.m28198fk() == 1 && this.f33285g);
    }

    public void setThemeChangeReceiver(ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        if (themeStatusBroadcastReceiver == null) {
            return;
        }
        themeStatusBroadcastReceiver.m49934vf(this);
    }

    public C7966vf getVideoModel() {
        return this.f33288l;
    }
}
