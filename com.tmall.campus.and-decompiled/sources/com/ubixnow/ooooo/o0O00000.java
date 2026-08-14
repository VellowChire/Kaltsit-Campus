package com.ubixnow.ooooo;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.ubixnow.core.C23485R;
import com.ubixnow.ooooo.o0O000Oo;
import java.util.HashMap;

/* JADX INFO: compiled from: CustomDialog.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O00000 extends Dialog {
    public int OooO00o;
    private HashMap<String, String> OooO0O0;
    private Context OooO0OO;

    /* JADX INFO: compiled from: CustomDialog.java */
    public class OooO00o implements o0O000Oo.OooOO0 {
        public OooO00o() {
        }

        @Override // com.ubixnow.ooooo.o0O000Oo.OooOO0
        public void OooO00o(Activity activity) {
            if (o0O00000.this.OooO0OO != null && (o0O00000.this.OooO0OO instanceof Activity) && ((Activity) o0O00000.this.OooO0OO).equals(activity)) {
                oO00o00O.OooO0O0("------FeedBackDialogEdtView", "----- onDestroy dialogType " + o0O00000.this.OooO00o);
                o0O00000.super.dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: CustomDialog.java */
    public static class OooO0O0 {
        private Context OooO00o;

        /* JADX INFO: compiled from: CustomDialog.java */
        public class OooO00o implements o0OoO00O {
            public final /* synthetic */ o0O00000 OooO00o;

            public OooO00o(o0O00000 o0o00000) {
                this.OooO00o = o0o00000;
            }

            @Override // com.ubixnow.ooooo.o0OoO00O
            public void OooO00o() {
                o0O00000 o0o00000 = this.OooO00o;
                if (o0o00000 != null) {
                    o0o00000.dismiss();
                }
            }

            @Override // com.ubixnow.ooooo.o0OoO00O
            public void OooO00o(int i, String str) {
            }
        }

        /* JADX INFO: renamed from: com.ubixnow.ooooo.o0O00000$OooO0O0$OooO0O0, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CustomDialog.java */
        public class ViewOnClickListenerC26320OooO0O0 implements View.OnClickListener {
            public final /* synthetic */ o0O00000 OooO00o;

            public ViewOnClickListenerC26320OooO0O0(o0O00000 o0o00000) {
                this.OooO00o = o0o00000;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (this.OooO00o != null) {
                    if (view.getId() == C23485R.id.dialog_submit) {
                        this.OooO00o.OooO00o(1);
                    }
                    this.OooO00o.dismiss();
                }
            }
        }

        public OooO0O0(Context context) {
            this.OooO00o = context;
        }

        public o0O00000 OooO00o(int i, HashMap<String, String> map) {
            View view;
            try {
                o0O00000 o0o00000 = new o0O00000(this.OooO00o, C23485R.style.Ubix_DialogTheme);
                if (i == 1) {
                    o0O00 o0o00 = new o0O00(this.OooO00o);
                    o0o00000.OooO00o(i, map);
                    o0o00.setTrackingInfo(map);
                    o0o00.setDislikeCallback(new OooO00o(o0o00000));
                    view = o0o00;
                } else if (i == 2) {
                    o0O000o0 o0o000o0 = new o0O000o0(this.OooO00o);
                    o0o000o0.setTrackingInfo(map);
                    o0o00000.OooO00o(i, map);
                    o0o000o0.setClickListener(new ViewOnClickListenerC26320OooO0O0(o0o00000));
                    view = o0o000o0;
                } else {
                    view = null;
                }
                if (view != null) {
                    o0o00000.setContentView(view);
                }
                return o0o00000;
            } catch (Throwable th) {
                oO00o00O.OooO0O0("------Throwable", "----e " + th.getMessage());
                th.printStackTrace();
                return null;
            }
        }
    }

    public o0O00000(Context context) {
        super(context);
        this.OooO00o = 1;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            oO00o00O.OooO0O0("------FeedBackDialogEdtView", "----- dismiss dialogType " + this.OooO00o);
            if (this.OooO00o == 2) {
                o0O00000 o0o00000OooO00o = new OooO0O0(this.OooO0OO).OooO00o(1, this.OooO0O0);
                oO00o00O.OooO0O0("------FeedBackDialogEdtView", "----- trackMap" + this.OooO0O0.size());
                o0o00000OooO00o.show();
            }
        } catch (Exception unused) {
        }
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        o00OOOO0 o00oooo0 = o00OOOOo.OooO00o;
        if (o00oooo0 != null) {
            o00oooo0.OooO00o(new OooO00o());
        }
    }

    public void OooO00o(int i, HashMap<String, String> map) {
        this.OooO00o = i;
        this.OooO0O0 = map;
    }

    public o0O00000(Context context, int i) {
        super(context, i);
        this.OooO00o = 1;
        this.OooO0OO = context;
    }

    public void OooO00o(int i) {
        this.OooO00o = i;
    }
}
