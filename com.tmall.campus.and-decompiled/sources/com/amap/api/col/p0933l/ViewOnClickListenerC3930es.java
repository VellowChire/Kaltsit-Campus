package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.internal.view.SupportMenu;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.offlinemap.DownloadProgressView;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.tmall.campus.and.R;

/* JADX INFO: renamed from: com.amap.api.col.3l.es */
/* JADX INFO: compiled from: OfflineChild.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3930es implements View.OnClickListener {

    /* JADX INFO: renamed from: b */
    public Context f6545b;

    /* JADX INFO: renamed from: c */
    public TextView f6546c;

    /* JADX INFO: renamed from: d */
    public TextView f6547d;

    /* JADX INFO: renamed from: e */
    public ImageView f6548e;

    /* JADX INFO: renamed from: f */
    public TextView f6549f;

    /* JADX INFO: renamed from: g */
    public OfflineMapManager f6550g;

    /* JADX INFO: renamed from: h */
    public OfflineMapCity f6551h;

    /* JADX INFO: renamed from: k */
    public View f6554k;

    /* JADX INFO: renamed from: l */
    public DownloadProgressView f6555l;

    /* JADX INFO: renamed from: a */
    public int f6544a = 0;

    /* JADX INFO: renamed from: i */
    public boolean f6552i = false;

    /* JADX INFO: renamed from: j */
    public Handler f6553j = new Handler() { // from class: com.amap.api.col.3l.es.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                ViewOnClickListenerC3930es.this.m4178a(message.arg1, message.arg2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    /* JADX INFO: renamed from: a */
    public final void m4178a(int i, int i2) throws Exception {
        if (this.f6544a == 2 && i2 > 3 && i2 < 100) {
            this.f6555l.setVisibility(0);
            this.f6555l.setProgress(i2);
        } else {
            this.f6555l.setVisibility(8);
        }
        if (i == -1) {
            m4185f();
            return;
        }
        if (i == 0) {
            if (this.f6544a == 1) {
                this.f6548e.setVisibility(8);
                this.f6549f.setText("下载中");
                this.f6549f.setTextColor(Color.parseColor("#4287ff"));
                return;
            }
            m4189j();
            return;
        }
        if (i == 1) {
            m4188i();
            return;
        }
        if (i == 2) {
            m4184e();
            return;
        }
        if (i == 3) {
            m4186g();
            return;
        }
        if (i == 4) {
            m4187h();
            return;
        }
        if (i == 6) {
            m4182c();
        } else {
            if (i != 7) {
                switch (i) {
                    case 101:
                    case 102:
                    case 103:
                        m4185f();
                        break;
                }
                return;
            }
            m4183d();
        }
    }

    public ViewOnClickListenerC3930es(Context context, OfflineMapManager offlineMapManager) {
        this.f6545b = context;
        m4180b();
        this.f6550g = offlineMapManager;
    }

    /* JADX INFO: renamed from: a */
    public final void m4177a(int i) {
        this.f6544a = i;
    }

    /* JADX INFO: renamed from: a */
    public final View m4176a() {
        return this.f6554k;
    }

    /* JADX INFO: renamed from: b */
    public final void m4180b() {
        View viewM4213a = C3934ew.m4213a(this.f6545b, R.array.exo_controls_playback_speeds);
        this.f6554k = viewM4213a;
        this.f6555l = (DownloadProgressView) viewM4213a.findViewById(R.dimen.abc_alert_dialog_button_bar_height);
        this.f6546c = (TextView) this.f6554k.findViewById(R.dimen.abc_action_bar_subtitle_bottom_margin_material);
        this.f6547d = (TextView) this.f6554k.findViewById(R.dimen.abc_action_button_min_width_overflow_material);
        this.f6548e = (ImageView) this.f6554k.findViewById(R.dimen.abc_action_button_min_width_material);
        this.f6549f = (TextView) this.f6554k.findViewById(R.dimen.abc_action_button_min_height_material);
        this.f6548e.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m4179a(OfflineMapCity offlineMapCity) {
        if (offlineMapCity != null) {
            this.f6551h = offlineMapCity;
            this.f6546c.setText(offlineMapCity.getCity());
            double size = ((double) ((int) (((offlineMapCity.getSize() / 1024.0d) / 1024.0d) * 100.0d))) / 100.0d;
            this.f6547d.setText(String.valueOf(size) + " M");
            m4181b(this.f6551h.getState(), this.f6551h.getcompleteCode());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4181b(int i, int i2) {
        OfflineMapCity offlineMapCity = this.f6551h;
        if (offlineMapCity != null) {
            offlineMapCity.setState(i);
            this.f6551h.setCompleteCode(i2);
        }
        Message message = new Message();
        message.arg1 = i;
        message.arg2 = i2;
        this.f6553j.sendMessage(message);
    }

    /* JADX INFO: renamed from: c */
    public final void m4182c() {
        this.f6549f.setVisibility(8);
        this.f6548e.setVisibility(0);
        this.f6548e.setImageResource(R.animator.design_fab_show_motion_spec);
    }

    /* JADX INFO: renamed from: d */
    public final void m4183d() {
        this.f6549f.setVisibility(0);
        this.f6548e.setVisibility(0);
        this.f6548e.setImageResource(R.animator.design_fab_show_motion_spec);
        this.f6549f.setText("已下载-有更新");
    }

    /* JADX INFO: renamed from: e */
    public final void m4184e() {
        if (this.f6544a == 1) {
            this.f6548e.setVisibility(8);
            this.f6549f.setVisibility(0);
            this.f6549f.setText("等待中");
            this.f6549f.setTextColor(Color.parseColor("#4287ff"));
            return;
        }
        this.f6549f.setVisibility(0);
        this.f6548e.setVisibility(8);
        this.f6549f.setTextColor(Color.parseColor("#4287ff"));
        this.f6549f.setText("等待中");
    }

    /* JADX INFO: renamed from: f */
    public final void m4185f() {
        this.f6549f.setVisibility(0);
        this.f6548e.setVisibility(8);
        this.f6549f.setTextColor(SupportMenu.CATEGORY_MASK);
        this.f6549f.setText("下载出现异常");
    }

    /* JADX INFO: renamed from: g */
    public final void m4186g() {
        this.f6549f.setVisibility(0);
        this.f6548e.setVisibility(8);
        this.f6549f.setTextColor(-7829368);
        this.f6549f.setText("暂停");
    }

    /* JADX INFO: renamed from: h */
    public final void m4187h() {
        this.f6549f.setVisibility(0);
        this.f6548e.setVisibility(8);
        this.f6549f.setText("已下载");
        this.f6549f.setTextColor(Color.parseColor("#898989"));
    }

    /* JADX INFO: renamed from: i */
    public final void m4188i() {
        if (this.f6544a == 1) {
            return;
        }
        this.f6549f.setVisibility(0);
        this.f6548e.setVisibility(8);
        this.f6549f.setText("解压中");
        this.f6549f.setTextColor(Color.parseColor("#898989"));
    }

    /* JADX INFO: renamed from: j */
    public final void m4189j() {
        if (this.f6551h == null) {
            return;
        }
        this.f6549f.setVisibility(0);
        this.f6549f.setText("下载中");
        this.f6548e.setVisibility(8);
        this.f6549f.setTextColor(Color.parseColor("#4287ff"));
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m4190k() {
        this.f6550g.pause();
        this.f6550g.restart();
    }

    /* JADX INFO: renamed from: l */
    public final synchronized boolean m4191l() {
        try {
            this.f6550g.downloadByCityName(this.f6551h.getCity());
        } catch (AMapException e) {
            e.printStackTrace();
            Toast.makeText(this.f6545b, e.getErrorMessage(), 0).show();
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            if (!C3908dx.m3982d(this.f6545b)) {
                Toast.makeText(this.f6545b, "无网络连接", 0).show();
                return;
            }
            OfflineMapCity offlineMapCity = this.f6551h;
            if (offlineMapCity != null) {
                int state = offlineMapCity.getState();
                this.f6551h.getcompleteCode();
                if (state == 0) {
                    m4190k();
                    m4186g();
                } else {
                    if (state == 1 || state == 4) {
                        return;
                    }
                    if (m4191l()) {
                        m4184e();
                    } else {
                        m4185f();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
