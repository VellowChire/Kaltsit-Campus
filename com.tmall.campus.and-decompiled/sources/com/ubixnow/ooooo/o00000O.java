package com.ubixnow.ooooo;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.ubixnow.ooooo.o0O000Oo;

/* JADX INFO: compiled from: SplashControl.java */
/* JADX INFO: loaded from: classes8.dex */
public class o00000O extends oo0o0O0 {
    private final o00O0O0 OooOo00;

    public o00000O(Context context) {
        super(context);
        this.OooOo00 = new o00O0O0O();
    }

    private void OooO0OO(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            o0OoOoOo o0oooooo = new o0OoOoOo();
            o0oooooo.OooOO0O = this.OooOo00.OooO0OO();
            o0oooooo.OooOOO = str;
            o0O000Oo.OooO oooO = o0O000Oo.OooO.LARGE;
            o0oooooo.OooOO0o = oooO;
            o0oooooo.OooOOO0 = 1;
            o000O00O o000o00o = this.OooOO0O.OooOO0O;
            o0oooooo.OooOOOO = o0oOOo.OooO00o(o000o00o, o000o00o.feedbackImgUrl);
            o0oooooo.OooOO0o = oooO;
            new o0O000Oo().OooO00o(o0oooooo, (Activity) null);
        } catch (Exception unused) {
        }
    }

    public o00O0O0 OooO00o(ViewGroup viewGroup, String str) {
        if (viewGroup == null) {
            return null;
        }
        this.OooOo00.OooO00o(viewGroup, null);
        if (viewGroup.getContext() != null) {
            this.OooOo00.OooO0OO(viewGroup.getContext());
        } else {
            this.OooOo00.OooO0OO(this.OooO0o.get());
        }
        OooO0OO(str);
        return this.OooOo00;
    }
}
