package com.ubixnow.ooooo;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ubixnow.core.C23485R;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: FeedBackView.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O00O0o extends RelativeLayout {
    private o0OoO00O OooO00o;
    private HashMap<String, String> OooO0O0;
    private RadioGroup OooO0OO;
    private RadioGroup OooO0Oo;
    private RadioButton OooO0o;
    private EditText OooO0o0;
    private TextView OooO0oO;
    private int OooO0oo;

    /* JADX INFO: compiled from: FeedBackView.java */
    public class OooO00o implements View.OnClickListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (o0O00O0o.this.OooO00o != null) {
                o0O00O0o.this.OooO00o.OooO00o();
            }
        }
    }

    /* JADX INFO: compiled from: FeedBackView.java */
    public class OooO0O0 implements TextWatcher {
        public OooO0O0() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            o0O00O0o.this.OooO00o(false);
            int length = editable.toString().trim().length();
            o0O00O0o.this.OooO0oO.setText(length + "/200");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: compiled from: FeedBackView.java */
    public class OooO0OO implements View.OnClickListener {
        public OooO0OO() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (o0O00O0o.this.OooO0o.isChecked()) {
                if (o0O00O0o.this.OooO0oo == 0) {
                    o0O00O0o.this.OooO0oo = o0OoOoOo.OooO;
                }
                o0O00O0o.this.OooO0O0();
                if (o0O00O0o.this.OooO00o != null) {
                    o0O00O0o.this.OooO00o.OooO00o();
                }
            }
        }
    }

    /* JADX INFO: compiled from: FeedBackView.java */
    public class OooO0o implements View.OnClickListener {
        public final /* synthetic */ RadioGroup OooO00o;
        public final /* synthetic */ int OooO0O0;

        public OooO0o(RadioGroup radioGroup, int i) {
            this.OooO00o = radioGroup;
            this.OooO0O0 = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.OooO00o.getId() == C23485R.id.report_quality_rg) {
                o0O00O0o.this.OooO0OO.clearCheck();
                o0O00O0o.this.OooO0OO.setTag(null);
                o0O00O0o.this.OooO00o(0);
            } else {
                o0O00O0o.this.OooO0Oo.clearCheck();
                o0O00O0o.this.OooO0Oo.setTag(null);
                o0O00O0o.this.OooO00o(0);
            }
            Integer num = (Integer) this.OooO00o.getTag();
            if (num == null) {
                this.OooO00o.clearCheck();
                this.OooO00o.check(view.getId());
                this.OooO00o.setTag(Integer.valueOf(this.OooO0O0));
                o0O00O0o.this.OooO00o(true);
                o0O00O0o.this.OooO00o(view.getId());
                return;
            }
            if (num.intValue() == this.OooO0O0) {
                this.OooO00o.clearCheck();
                this.OooO00o.setTag(null);
                o0O00O0o.this.OooO00o(false);
                o0O00O0o.this.OooO00o(0);
                return;
            }
            this.OooO00o.check(view.getId());
            this.OooO00o.setTag(Integer.valueOf(this.OooO0O0));
            o0O00O0o.this.OooO00o(true);
            o0O00O0o.this.OooO00o(view.getId());
        }
    }

    public o0O00O0o(Context context) {
        this(context, null);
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

    public o0O00O0o(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public o0O00O0o(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        OooO00o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO0O0() {
        HashMap<String, String> map = this.OooO0O0;
        if (map != null) {
            try {
                String str = map.get(o0O0o.o000OOo0);
                String str2 = this.OooO0O0.get(o0O0o.o000oo);
                if (!TextUtils.isEmpty(str2)) {
                    JSONObject jSONObject = new JSONObject(str2);
                    jSONObject.put("mubix_dislike_type", this.OooO0oo + "");
                    if (!TextUtils.isEmpty(this.OooO0o0.getText().toString().trim())) {
                        jSONObject.put("mubix_dislike_msg", this.OooO0o0.getText().toString().trim() + "");
                    }
                    this.OooO0O0.put(o0O0o.o000oo, jSONObject.toString());
                }
                o0oOOo.OooO00o(o0O0o.o000O0o0, this.OooO0O0);
                oO0O00O.OooOoO().flush();
                o0O00O.OooO00o("感谢您的反馈，我们会尽快处理您的意见，提高您的使用体验。");
                o0O000Oo.OooO00o.add(str);
                OooO00o(this.OooO0o0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void OooO00o() {
        LayoutInflater.from(getContext()).inflate(C23485R.layout.ubixnow_feedback_layout, this);
        findViewById(C23485R.id.iv_finish).setOnClickListener(new OooO00o());
        RadioGroup radioGroup = (RadioGroup) findViewById(C23485R.id.report_quality_rg);
        this.OooO0Oo = radioGroup;
        OooO00o(radioGroup);
        RadioGroup radioGroup2 = (RadioGroup) findViewById(C23485R.id.report_rg);
        this.OooO0OO = radioGroup2;
        OooO00o(radioGroup2);
        this.OooO0o0 = (EditText) findViewById(C23485R.id.report_edt);
        this.OooO0oO = (TextView) findViewById(C23485R.id.inputNum);
        this.OooO0o0.addTextChangedListener(new OooO0O0());
        RadioButton radioButton = (RadioButton) findViewById(C23485R.id.feedback_submit);
        this.OooO0o = radioButton;
        radioButton.setOnClickListener(new OooO0OO());
        this.OooO0o.setEnabled(false);
    }

    public void OooO00o(EditText editText) {
        Context context = getContext();
        getContext();
        ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        editText.clearFocus();
    }

    private void OooO00o(RadioGroup radioGroup) {
        for (int i = 0; i < radioGroup.getChildCount(); i++) {
            radioGroup.getChildAt(i).setOnClickListener(new OooO0o(radioGroup, i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o(int i) {
        if (i == 0) {
            this.OooO0oo = 0;
            return;
        }
        if (i == C23485R.id.show_error) {
            this.OooO0oo = o0OoOoOo.OooO00o;
            return;
        }
        if (i == C23485R.id.not_close) {
            this.OooO0oo = o0OoOoOo.OooO0O0;
            return;
        }
        if (i == C23485R.id.no_interest) {
            this.OooO0oo = o0OoOoOo.OooO0OO;
            return;
        }
        if (i == C23485R.id.click_exception) {
            this.OooO0oo = o0OoOoOo.OooO0Oo;
            return;
        }
        if (i == C23485R.id.attractive_rb) {
            this.OooO0oo = o0OoOoOo.OooO0o0;
            return;
        }
        if (i == C23485R.id.vulgar_rb) {
            this.OooO0oo = o0OoOoOo.OooO0o;
            return;
        }
        if (i == C23485R.id.illegality_rb) {
            this.OooO0oo = o0OoOoOo.OooO0oO;
            return;
        }
        if (i == C23485R.id.copy_rb) {
            this.OooO0oo = o0OoOoOo.OooO0oo;
        } else if (i == C23485R.id.not_for_children) {
            this.OooO0oo = o0OoOoOo.OooOO0;
        } else {
            this.OooO0oo = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OooO00o(boolean z) {
        boolean z2 = !TextUtils.isEmpty(this.OooO0o0.getText().toString().trim()) || z;
        this.OooO0o.setChecked(z2);
        this.OooO0o.setEnabled(z2);
    }
}
