package com.smartdigimkt.dlopt.activity;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.smartdigimkt.p1314e.C17735g;
import com.smartdigimkt.p1314e.ViewOnClickListenerC17732d;
import com.smartdigimkt.p1314e.ViewOnClickListenerC17734f;
import com.smartdigimkt.p1314e.ViewOnClickListenerC17736h;
import com.smartdigimkt.p1314e.ViewOnClickListenerC17737i;
import com.smartdigimkt.p1314e.ViewOnClickListenerC17738j;
import com.smartdigimkt.p1314e.ViewOnClickListenerC17740l;
import com.smartdigimkt.p1314e.ViewOnClickListenerC17742n;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1379o3.InterfaceC18411a;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: loaded from: classes6.dex */
public class ApkConfirmDialogActivity extends Activity {

    /* JADX INFO: renamed from: c */
    public static AbstractC18074c f65615c;

    /* JADX INFO: renamed from: d */
    public static InterfaceC18411a f65616d;

    /* JADX INFO: renamed from: a */
    public Dialog f65617a;

    /* JADX INFO: renamed from: b */
    public boolean f65618b = false;

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        View view;
        TextView textView;
        TextView textView2;
        TextView textView3;
        View view2;
        super.onCreate(bundle);
        if (f65615c == null) {
            finish();
            return;
        }
        this.f65618b = getIntent().getBooleanExtra("flag_apk_exists", false);
        if (TextUtils.isEmpty(f65615c.f66769c)) {
            AbstractC18074c abstractC18074c = f65615c;
            if ((abstractC18074c instanceof AbstractC18079h) && !TextUtils.isEmpty(((AbstractC18079h) abstractC18074c).f67005j0)) {
                if (!TextUtils.isEmpty(f65615c.f66787s) && !TextUtils.isEmpty(f65615c.f66786r) && !TextUtils.isEmpty(f65615c.f66788t) && !TextUtils.isEmpty(f65615c.f66789u)) {
                    try {
                        AbstractC18074c abstractC18074c2 = f65615c;
                        View viewInflate = LayoutInflater.from(this).inflate(AbstractC19247k.m78322a(this, "confirm", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null, false);
                        RoundImageView roundImageView = (RoundImageView) viewInflate.findViewById(AbstractC19247k.m78322a(this, "confirm_dialog_icon", "id"));
                        TextView textView4 = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(this, "confirm_dialog_title", "id"));
                        TextView textView5 = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(this, "confirm_dialog_version_name", "id"));
                        TextView textView6 = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(this, "confirm_dialog_publisher_name", "id"));
                        TextView textView7 = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(this, "confirm_dialog_permission_manage", "id"));
                        TextView textView8 = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(this, "confirm_dialog_privacy_agreement", "id"));
                        TextView textView9 = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(this, "confirm_dialog_desc", "id"));
                        View viewFindViewById = viewInflate.findViewById(AbstractC19247k.m78322a(this, "confirm_dialog_center_line2", "id"));
                        TextView textView10 = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(this, "confirm_dialog_download_now", "id"));
                        TextView textView11 = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(this, "confirm_dialog_give_up", "id"));
                        if (this.f65618b) {
                            if (textView10 != null) {
                                view = viewInflate;
                                textView10.setText(getResources().getString(AbstractC19247k.m78322a(this, "cta_download_finished", "string")));
                            } else {
                                view = viewInflate;
                            }
                            if (textView11 != null) {
                                textView11.setText(getResources().getString(AbstractC19247k.m78322a(this, "confirm_dialog_install_give_up", "string")));
                            }
                        } else {
                            view = viewInflate;
                        }
                        String str = abstractC18074c2.f66773e;
                        if (TextUtils.isEmpty(str)) {
                            textView = textView10;
                            textView2 = textView9;
                            textView3 = textView11;
                            view2 = viewFindViewById;
                            ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
                            layoutParams.width = 0;
                            layoutParams.height = 0;
                            roundImageView.setLayoutParams(layoutParams);
                        } else {
                            roundImageView.setNeedRadiu(true);
                            roundImageView.setRadiusInDip(4);
                            ViewGroup.LayoutParams layoutParams2 = roundImageView.getLayoutParams();
                            textView3 = textView11;
                            textView = textView10;
                            view2 = viewFindViewById;
                            textView2 = textView9;
                            C18478m.m77456a(this).m77460a(new C18480o(1, str), layoutParams2.width, layoutParams2.height, new C17735g(str, roundImageView));
                        }
                        String str2 = abstractC18074c2 instanceof AbstractC18079h ? ((AbstractC18079h) abstractC18074c2).f67005j0 : "";
                        if (TextUtils.isEmpty(str2)) {
                            str2 = abstractC18074c2.f66769c;
                        }
                        textView4.setText(str2);
                        textView5.setText(getResources().getString(AbstractC19247k.m78322a(this, "confirm_dialog_version", "string"), abstractC18074c2.f66787s));
                        textView6.setText(getResources().getString(AbstractC19247k.m78322a(this, "confirm_dialog_publisher", "string"), abstractC18074c2.f66786r));
                        String string = getResources().getString(AbstractC19247k.m78322a(this, "confirm_dialog_privacy_agreement", "string"));
                        String string2 = getResources().getString(AbstractC19247k.m78322a(this, "confirm_dialog_application_permission", "string"));
                        int length = string.length();
                        int length2 = string2.length();
                        if (length != length2) {
                            int iAbs = Math.abs(length2 - length);
                            StringBuilder sb = new StringBuilder(string);
                            for (int i = 0; i < iAbs; i++) {
                                sb.append(TextNode.PADDING_TEXT);
                            }
                            string = sb.toString();
                        }
                        textView8.setText(string);
                        textView7.setOnClickListener(new ViewOnClickListenerC17736h(this, abstractC18074c2));
                        textView8.setOnClickListener(new ViewOnClickListenerC17737i(this, abstractC18074c2));
                        if (!TextUtils.isEmpty(abstractC18074c2.f66790v)) {
                            TextView textView12 = textView2;
                            textView12.setVisibility(0);
                            view2.setVisibility(0);
                            textView12.setOnClickListener(new ViewOnClickListenerC17738j(this, abstractC18074c2));
                        }
                        textView.setOnClickListener(new ViewOnClickListenerC17740l(this));
                        textView3.setOnClickListener(new ViewOnClickListenerC17742n(this));
                        Dialog dialog = new Dialog(this, AbstractC19247k.m78322a(this, "style_full_screen_translucent_dialog", "style"));
                        this.f65617a = dialog;
                        dialog.setContentView(view);
                        this.f65617a.setCancelable(false);
                        Window window = this.f65617a.getWindow();
                        if (window != null) {
                            int dimensionPixelSize = getResources().getDimensionPixelSize(AbstractC19247k.m78322a(this, "confirm_dialog_margin", "dimen"));
                            int i2 = getResources().getDisplayMetrics().widthPixels;
                            int i3 = getResources().getDisplayMetrics().heightPixels;
                            if (i2 > i3) {
                                window.setLayout((int) Math.ceil(r4 * 0.98859316f), i3 - (dimensionPixelSize * 2));
                            } else {
                                window.setLayout(i2 - (dimensionPixelSize * 2), (int) Math.ceil(r3 / 0.98859316f));
                            }
                        }
                        this.f65617a.show();
                        return;
                    } catch (Throwable unused) {
                        finish();
                        return;
                    }
                }
            }
        }
        try {
            AbstractC18074c abstractC18074c3 = f65615c;
            String str3 = abstractC18074c3 instanceof AbstractC18079h ? ((AbstractC18079h) abstractC18074c3).f67005j0 : "";
            if (TextUtils.isEmpty(str3)) {
                str3 = f65615c.f66769c;
            }
            View viewInflate2 = LayoutInflater.from(this).inflate(AbstractC19247k.m78322a(this, "myoffer_confirm_dialog", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null, false);
            TextView textView13 = (TextView) viewInflate2.findViewById(AbstractC19247k.m78322a(this, "myoffer_confirm_msg", "id"));
            TextView textView14 = (TextView) viewInflate2.findViewById(AbstractC19247k.m78322a(this, "myoffer_confirm_give_up", "id"));
            TextView textView15 = (TextView) viewInflate2.findViewById(AbstractC19247k.m78322a(this, "myoffer_confirm_continue", "id"));
            String string3 = getResources().getString(AbstractC19247k.m78322a(this, "sample_dialog_download_app", "string"), str3);
            if (this.f65618b) {
                string3 = getResources().getString(AbstractC19247k.m78322a(this, "sample_dialog_install_app", "string"), str3);
            }
            textView13.setText(string3);
            textView14.setText(getResources().getString(AbstractC19247k.m78322a(this, "sample_dialog_give_up", "string")));
            textView15.setText(getResources().getString(AbstractC19247k.m78322a(this, "sample_dialog_confirm", "string")));
            textView14.setOnClickListener(new ViewOnClickListenerC17732d(this));
            textView15.setOnClickListener(new ViewOnClickListenerC17734f(this));
            Dialog dialog2 = new Dialog(this, AbstractC19247k.m78322a(this, "style_full_screen_translucent_dialog", "style"));
            this.f65617a = dialog2;
            dialog2.setContentView(viewInflate2);
            this.f65617a.setCancelable(false);
            this.f65617a.show();
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        AbstractC19107d.f70386a = false;
        Dialog dialog = this.f65617a;
        if (dialog != null) {
            dialog.dismiss();
            this.f65617a = null;
        }
        f65615c = null;
        f65616d = null;
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (4 == i) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        AbstractC19107d.f70386a = true;
    }
}
