package p007cj.mobile.content.mbti;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import p007cj.mobile.CJNativeExpress;
import p007cj.mobile.listener.CJNativeExpressListener;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class CJMBTIQuestionFragment extends Fragment {
    public Activity activity;
    public MBTIQuestionBean bean;
    public CJNativeExpress cwNativeExpress = new CJNativeExpress();
    public FrameLayout flNativeExpress;
    public QuestionListener listener;
    public String nativeExpressId;
    public RadioButton rbOptionA;
    public RadioButton rbOptionB;
    public int rewardInterval;
    public RadioGroup rgOption;
    public TextView tvNext;
    public TextView tvQuestion;

    public void initView(View view) {
        this.rgOption = (RadioGroup) view.findViewById(C1244R.id.rg_option);
        this.rbOptionA = (RadioButton) view.findViewById(C1244R.id.rb_optionA);
        this.rbOptionB = (RadioButton) view.findViewById(C1244R.id.rb_optionB);
        this.tvNext = (TextView) view.findViewById(C1244R.id.tv_next);
        this.tvQuestion = (TextView) view.findViewById(C1244R.id.tv_question);
        this.flNativeExpress = (FrameLayout) view.findViewById(C1244R.id.fl_native_express);
        if (this.bean.getIndex() == this.bean.getAll()) {
            if ((this.bean.getIndex() + 1) % this.rewardInterval == 0) {
                this.tvNext.setText("观看视频查结果");
            } else {
                this.tvNext.setText("查看结果");
            }
        } else if ((this.bean.getIndex() + 1) % this.rewardInterval == 0) {
            this.tvNext.setText("观看视频下一题");
        } else {
            this.tvNext.setText("下一题");
        }
        this.tvQuestion.setText((this.bean.getIndex() + 1) + "/" + (this.bean.getAll() + 1) + ". " + this.bean.getQ());
        this.rbOptionA.setText(this.bean.getA());
        this.rbOptionB.setText(this.bean.getB());
        this.tvNext.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.content.mbti.CJMBTIQuestionFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (CJMBTIQuestionFragment.this.rgOption.getCheckedRadioButtonId() == C1244R.id.rb_optionA) {
                    if (CJMBTIQuestionFragment.this.tvNext.getText().toString().startsWith("观看视频")) {
                        CJMBTIQuestionFragment.this.listener.reward(CJMBTIQuestionFragment.this.bean.getIndex(), CJMBTIQuestionFragment.this.bean.getIa());
                        return;
                    } else {
                        CJMBTIQuestionFragment.this.listener.next(CJMBTIQuestionFragment.this.bean.getIndex(), CJMBTIQuestionFragment.this.bean.getIa());
                        return;
                    }
                }
                if (CJMBTIQuestionFragment.this.rgOption.getCheckedRadioButtonId() != C1244R.id.rb_optionB) {
                    Toast.makeText(CJMBTIQuestionFragment.this.activity, "选中选项后才能看下一题", 0).show();
                } else if (CJMBTIQuestionFragment.this.tvNext.getText().toString().startsWith("观看视频")) {
                    CJMBTIQuestionFragment.this.listener.reward(CJMBTIQuestionFragment.this.bean.getIndex(), CJMBTIQuestionFragment.this.bean.getIb());
                } else {
                    CJMBTIQuestionFragment.this.listener.next(CJMBTIQuestionFragment.this.bean.getIndex(), CJMBTIQuestionFragment.this.bean.getIb());
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = LayoutInflater.from(this.activity).inflate(C1244R.layout.ly_fragment_mbti_question, (ViewGroup) null);
        initView(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.flNativeExpress.getWidth() == 0) {
            this.flNativeExpress.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: cj.mobile.content.mbti.CJMBTIQuestionFragment.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    CJMBTIQuestionFragment.this.showAd();
                    CJMBTIQuestionFragment.this.flNativeExpress.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
        } else {
            showAd();
        }
    }

    public CJMBTIQuestionFragment setData(Activity activity, String str, MBTIQuestionBean mBTIQuestionBean, int i, QuestionListener questionListener) {
        this.activity = activity;
        this.bean = mBTIQuestionBean;
        this.listener = questionListener;
        this.nativeExpressId = str;
        this.rewardInterval = i;
        return this;
    }

    public void showAd() {
        this.cwNativeExpress.loadAd(this.activity, this.flNativeExpress.getWidth(), 0, this.nativeExpressId, new CJNativeExpressListener() { // from class: cj.mobile.content.mbti.CJMBTIQuestionFragment.2
            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void loadSuccess(View view) {
                CJMBTIQuestionFragment.this.flNativeExpress.addView(view);
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onClick(View view) {
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onClose(View view) {
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onError(String str, String str2) {
            }

            @Override // p007cj.mobile.listener.CJNativeExpressListener
            public void onShow(View view) {
            }
        });
    }
}
