package com.ubixnow.ooooo;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.ubixnow.core.C23485R;
import com.ubixnow.utils.BaseUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: FeedBackDialogEdtView.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O000o0 extends RelativeLayout {
    private HashMap<String, String> OooO00o;
    private View.OnClickListener OooO0O0;
    private EditText OooO0OO;
    private TextView OooO0Oo;
    private TextView OooO0o0;

    /* JADX INFO: compiled from: FeedBackDialogEdtView.java */
    public class OooO00o implements View.OnClickListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            oO00o00O.OooO0O0("------feedback", "dialog_close");
            if (o0O000o0.this.OooO0O0 != null) {
                o0O000o0.this.OooO0O0.onClick(view);
            }
        }
    }

    /* JADX INFO: compiled from: FeedBackDialogEdtView.java */
    public class OooO0O0 implements View.OnClickListener {
        public OooO0O0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (TextUtils.isEmpty(o0O000o0.this.OooO0OO.getText().toString().trim())) {
                    return;
                }
                String str = (String) o0O000o0.this.OooO00o.get(o0O0o.o000OOo0);
                if (o0O000Oo.OooO00o.contains(str)) {
                    o0O00O.OooO00o("您已成功提交反馈，请勿重复提交哦！");
                    Toast.makeText(BaseUtils.getContext(), "您已成功提交反馈，请勿重复提交哦！", 0).show();
                } else {
                    String str2 = (String) o0O000o0.this.OooO00o.get(o0O0o.o000oo);
                    if (!TextUtils.isEmpty(str2)) {
                        JSONObject jSONObject = new JSONObject(str2);
                        jSONObject.put("mubix_dislike_type", "9");
                        jSONObject.put("mubix_dislike_msg", o0O000o0.this.OooO0OO.getText().toString());
                        o0O000o0.this.OooO00o.put(o0O0o.o000oo, jSONObject.toString());
                    }
                    o0oOOo.OooO00o(o0O0o.o000O0o0, o0O000o0.this.OooO00o);
                    oO0O00O.OooOoO().flush();
                    o0O00O.OooO00o("感谢您的反馈，我们会尽快处理您的意见，提高您的使用体验。");
                    o0O000Oo.OooO00o.add(str);
                }
                o0O000o0.this.OooO0O0.onClick(view);
                o0O000o0 o0o000o0 = o0O000o0.this;
                o0o000o0.OooO00o(o0o000o0.OooO0OO);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: compiled from: FeedBackDialogEdtView.java */
    public class OooO0OO implements TextWatcher {
        public OooO0OO() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            int length = editable.toString().trim().length();
            o0O000o0.this.OooO0Oo.setText(length + "/200");
            if (length == 0) {
                o0O000o0.this.OooO0o0.setTextColor(855638016);
            } else {
                o0O000o0.this.OooO0o0.setTextColor(-654311424);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: compiled from: FeedBackDialogEdtView.java */
    public class OooO0o implements Runnable {
        public OooO0o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InputMethodManager) o0O000o0.this.getContext().getSystemService("input_method")).toggleSoftInput(0, 2);
        }
    }

    public o0O000o0(Context context) {
        this(context, null);
    }

    public void setClickListener(View.OnClickListener onClickListener) {
        this.OooO0O0 = onClickListener;
    }

    public void setTrackingInfo(HashMap<String, String> map) {
        this.OooO00o = map;
    }

    public o0O000o0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void OooO00o() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C23485R.layout.ubixnow_feedback_dialog_edt_layout, this);
        viewInflate.findViewById(C23485R.id.dialog_close).setOnClickListener(new OooO00o());
        TextView textView = (TextView) viewInflate.findViewById(C23485R.id.dialog_submit);
        this.OooO0o0 = textView;
        textView.setOnClickListener(new OooO0O0());
        this.OooO0OO = (EditText) findViewById(C23485R.id.report_edt);
        this.OooO0Oo = (TextView) findViewById(C23485R.id.report_text_nub);
        this.OooO0o0.setTextColor(855638016);
        this.OooO0OO.addTextChangedListener(new OooO0OO());
        OooO0O0();
        this.OooO0OO.requestFocus();
    }

    private void OooO0O0() {
        this.OooO0OO.requestFocus();
        new Handler(Looper.getMainLooper()).postDelayed(new OooO0o(), 200L);
    }

    public o0O000o0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        try {
            OooO00o();
        } catch (Exception unused) {
        }
    }

    public void OooO00o(EditText editText) {
        Context context = getContext();
        getContext();
        ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        editText.clearFocus();
    }
}
