package com.ubixnow.ooooo;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import com.ubixnow.core.C23485R;
import com.ubixnow.ooooo.o0O00000;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: FeedBackDialogView.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O00 extends RelativeLayout {
    private o0OoO00O OooO00o;
    private HashMap<String, String> OooO0O0;
    private RadioGroup OooO0OO;
    private RadioGroup OooO0Oo;
    private Context OooO0o;
    private int OooO0o0;

    /* JADX INFO: compiled from: FeedBackDialogView.java */
    public class OooO00o implements View.OnClickListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                o0O00.this.OooO00o.OooO00o();
                o0O00000 o0o00000OooO00o = new o0O00000.OooO0O0(o0O00.this.OooO0o).OooO00o(2, o0O00.this.OooO0O0);
                Window window = o0o00000OooO00o.getWindow();
                window.setGravity(16);
                window.setLayout(-1, -2);
                window.setGravity(80);
                o0o00000OooO00o.show();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: compiled from: FeedBackDialogView.java */
    public class OooO0O0 implements View.OnClickListener {
        public final /* synthetic */ RadioGroup OooO00o;

        public OooO0O0(RadioGroup radioGroup) {
            this.OooO00o = radioGroup;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o0O00.this.OooO0O0(view.getId());
            if (this.OooO00o.getId() == C23485R.id.report_quality_rg) {
                o0O00.this.OooO0OO.clearCheck();
                o0O00.this.OooO0OO.setTag(null);
            } else {
                o0O00.this.OooO0Oo.clearCheck();
                o0O00.this.OooO0Oo.setTag(null);
            }
            o0O00.this.OooO00o.OooO00o();
        }
    }

    /* JADX INFO: compiled from: FeedBackDialogView.java */
    public class OooO0OO implements View.OnClickListener {
        public OooO0OO() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o0O00.this.OooO0O0(view.getId());
            o0O00.this.OooO00o.OooO00o();
        }
    }

    public o0O00(Context context) {
        this(context, null);
        this.OooO0o = context;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void setDislikeCallback(o0OoO00O o0ooo00o) {
        this.OooO00o = o0ooo00o;
    }

    public void setTrackingInfo(HashMap<String, String> map) {
        this.OooO0O0 = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO0O0(int i) {
        try {
            OooO00o(i);
            String str = this.OooO0O0.get(o0O0o.o000OOo0);
            String str2 = this.OooO0O0.get(o0O0o.o000oo);
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject(str2);
                jSONObject.put("mubix_dislike_type", this.OooO0o0 + "");
                this.OooO0O0.put(o0O0o.o000oo, jSONObject.toString());
            }
            o0oOOo.OooO00o(o0O0o.o000O0o0, this.OooO0O0);
            oO0O00O.OooOoO().flush();
            o0O00O.OooO00o("感谢您的反馈，我们会尽快处理您的意见，提高您的使用体验。");
            o0O000Oo.OooO00o.add(str);
        } catch (Throwable unused) {
        }
    }

    public o0O00(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.OooO0o = context;
    }

    private void OooO00o() {
        LayoutInflater.from(getContext()).inflate(C23485R.layout.ubixnow_feedback_dialog_layout, this);
        RadioGroup radioGroup = (RadioGroup) findViewById(C23485R.id.report_quality_rg);
        this.OooO0Oo = radioGroup;
        OooO00o(radioGroup);
        RadioGroup radioGroup2 = (RadioGroup) findViewById(C23485R.id.report_rg);
        this.OooO0OO = radioGroup2;
        OooO00o(radioGroup2);
        findViewById(C23485R.id.report_edt).setOnClickListener(new OooO00o());
    }

    public o0O00(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooO0o0 = 0;
        this.OooO0o = context;
        OooO00o();
    }

    private void OooO00o(RadioGroup radioGroup) {
        for (int i = 0; i < radioGroup.getChildCount(); i++) {
            radioGroup.getChildAt(i).setOnClickListener(new OooO0O0(radioGroup));
        }
        findViewById(C23485R.id.copy_rb).setOnClickListener(new OooO0OO());
    }

    private void OooO00o(int i) {
        if (i == C23485R.id.show_error) {
            this.OooO0o0 = o0OoOoOo.OooO00o;
            return;
        }
        if (i == C23485R.id.not_close) {
            this.OooO0o0 = o0OoOoOo.OooO0O0;
            return;
        }
        if (i == C23485R.id.no_interest) {
            this.OooO0o0 = o0OoOoOo.OooO0OO;
            return;
        }
        if (i == C23485R.id.click_exception) {
            this.OooO0o0 = o0OoOoOo.OooO0Oo;
            return;
        }
        if (i == C23485R.id.attractive_rb) {
            this.OooO0o0 = o0OoOoOo.OooO0o0;
            return;
        }
        if (i == C23485R.id.vulgar_rb) {
            this.OooO0o0 = o0OoOoOo.OooO0o;
            return;
        }
        if (i == C23485R.id.illegality_rb) {
            this.OooO0o0 = o0OoOoOo.OooO0oO;
        } else if (i == C23485R.id.copy_rb) {
            this.OooO0o0 = o0OoOoOo.OooO0oo;
        } else if (i == C23485R.id.not_for_children) {
            this.OooO0o0 = o0OoOoOo.OooOO0;
        }
    }
}
