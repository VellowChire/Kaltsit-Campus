package p007cj.mobile.p010ad.supply.reward;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class RewardSkipDialog extends Dialog {
    public SkipListener listener;
    public int time;
    public TextView tvDesc;

    public RewardSkipDialog(@NonNull Context context, SkipListener skipListener, int i) {
        super(context, C1244R.style.CJStyle_Dialog);
        this.listener = skipListener;
        this.time = i;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_reward_skip_dialog);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        TextView textView = (TextView) findViewById(C1244R.id.tv_desc);
        this.tvDesc = textView;
        textView.setText("再看" + this.time + "秒，就能获得奖励啦~");
        findViewById(C1244R.id.tv_look).setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.supply.reward.RewardSkipDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RewardSkipDialog.this.listener.look();
                RewardSkipDialog.this.dismiss();
            }
        });
        findViewById(C1244R.id.tv_skip).setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.ad.supply.reward.RewardSkipDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RewardSkipDialog.this.listener.skip();
                RewardSkipDialog.this.dismiss();
            }
        });
    }
}
