package p007cj.mobile.content.horoscope;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.HttpCallback;
import p007cj.mobile.utils.HttpCommon;
import p007cj.mobile.utils.HttpUtils;
import p007cj.mobile.utils.LogUtils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class CJHoroscopeDetailsActivity extends Activity {
    public Activity activity;
    public CJHoroscopeBean constellatoryBean;
    public int drawable;
    public Handler handler = new Handler() { // from class: cj.mobile.content.horoscope.CJHoroscopeDetailsActivity.4
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            Toast.makeText(CJHoroscopeDetailsActivity.this.activity, message.obj.toString(), 0).show();
        }
    };
    public Handler handlerBean = new Handler() { // from class: cj.mobile.content.horoscope.CJHoroscopeDetailsActivity.5
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            CJHoroscopeDetailsActivity.this.setData();
        }
    };
    public ImageView iv_constellatory;
    public String name;
    public TextView tv_color;
    public TextView tv_name;
    public TextView tv_num_all;
    public TextView tv_num_love;
    public TextView tv_num_money;
    public TextView tv_num_work;
    public TextView tv_number;
    public TextView tv_summary;
    public View v_progress_all;
    public View v_progress_all_bg;
    public View v_progress_love;
    public View v_progress_money;
    public View v_progress_work;

    private void getData() {
        HashMap map = new HashMap();
        map.put("cons", this.name);
        map.put("appKey", Common.appKey);
        HttpUtils.httpPost(this, HttpCommon.Cons, map, new HttpCallback() { // from class: cj.mobile.content.horoscope.CJHoroscopeDetailsActivity.3
            @Override // p007cj.mobile.utils.HttpCallback
            public void onError(IOException iOException) {
            }

            @Override // p007cj.mobile.utils.HttpCallback
            public void onSuccess(String str) {
                LogUtils.logV("cons", str);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    CJHoroscopeDetailsActivity.this.constellatoryBean = new CJHoroscopeBean();
                    CJHoroscopeDetailsActivity.this.constellatoryBean.setAll(jSONObject.optString("all"));
                    CJHoroscopeDetailsActivity.this.constellatoryBean.setColor(jSONObject.optString("color"));
                    CJHoroscopeDetailsActivity.this.constellatoryBean.setLove(jSONObject.optString("love"));
                    CJHoroscopeDetailsActivity.this.constellatoryBean.setWork(jSONObject.optString("work"));
                    CJHoroscopeDetailsActivity.this.constellatoryBean.setMoney(jSONObject.optString("money"));
                    CJHoroscopeDetailsActivity.this.constellatoryBean.setName(jSONObject.optString("name"));
                    CJHoroscopeDetailsActivity.this.constellatoryBean.setResImg(CJHoroscopeDetailsActivity.this.drawable);
                    CJHoroscopeDetailsActivity.this.constellatoryBean.setNumber(jSONObject.optInt("number"));
                    CJHoroscopeDetailsActivity.this.constellatoryBean.setSummary(jSONObject.optString("summary"));
                    CJHoroscopeDetailsActivity.this.handlerBean.sendEmptyMessage(1);
                } catch (Exception unused) {
                }
            }
        });
    }

    private double getDoubleForString(String str) {
        try {
            return Double.parseDouble(str);
        } catch (Exception unused) {
            return 100.0d;
        }
    }

    private void initView() {
        this.iv_constellatory = (ImageView) findViewById(C1244R.id.iv_constellatory);
        this.tv_name = (TextView) findViewById(C1244R.id.tv_name);
        this.v_progress_all_bg = findViewById(C1244R.id.v_progress_all_bg);
        this.v_progress_all = findViewById(C1244R.id.v_progress_all);
        this.v_progress_work = findViewById(C1244R.id.v_progress_work);
        this.v_progress_money = findViewById(C1244R.id.v_progress_money);
        this.v_progress_love = findViewById(C1244R.id.v_progress_love);
        this.tv_num_all = (TextView) findViewById(C1244R.id.tv_num_all);
        this.tv_num_work = (TextView) findViewById(C1244R.id.tv_num_work);
        this.tv_num_money = (TextView) findViewById(C1244R.id.tv_num_money);
        this.tv_num_love = (TextView) findViewById(C1244R.id.tv_num_love);
        this.tv_color = (TextView) findViewById(C1244R.id.tv_color);
        this.tv_summary = (TextView) findViewById(C1244R.id.tv_summary);
        this.tv_number = (TextView) findViewById(C1244R.id.tv_number);
        findViewById(C1244R.id.oset_iv_back).setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.content.horoscope.CJHoroscopeDetailsActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CJHoroscopeDetailsActivity.this.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setData() {
        this.iv_constellatory.setImageResource(this.drawable);
        this.tv_name.setText(this.name);
        this.tv_num_all.setText(this.constellatoryBean.getAll());
        this.tv_num_work.setText(this.constellatoryBean.getWork());
        this.tv_num_money.setText(this.constellatoryBean.getMoney());
        this.tv_num_love.setText(this.constellatoryBean.getLove());
        this.tv_color.setText(this.constellatoryBean.getColor());
        this.tv_summary.setText(this.constellatoryBean.getSummary());
        this.tv_number.setText(this.constellatoryBean.getNumber() + "");
        if (this.v_progress_all_bg.getWidth() == 0) {
            this.v_progress_all_bg.post(new Runnable() { // from class: cj.mobile.content.horoscope.CJHoroscopeDetailsActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    CJHoroscopeDetailsActivity.this.setProgress();
                }
            });
        } else {
            setProgress();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProgress() {
        double width = ((double) this.v_progress_all_bg.getWidth()) / 100.0d;
        setProgressView(this.v_progress_all, (int) (getDoubleForString(this.constellatoryBean.getAll()) * width));
        setProgressView(this.v_progress_love, (int) (getDoubleForString(this.constellatoryBean.getLove()) * width));
        setProgressView(this.v_progress_money, (int) (getDoubleForString(this.constellatoryBean.getMoney()) * width));
        setProgressView(this.v_progress_work, (int) (width * getDoubleForString(this.constellatoryBean.getWork())));
    }

    private void setProgressView(View view, int i) {
        view.getLayoutParams().width = i;
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1244R.layout.ly_activity_constellatory_details);
        this.activity = this;
        this.name = getIntent().getStringExtra("name");
        this.drawable = getIntent().getIntExtra("drawable", C1244R.mipmap.ly_constellatory_baiyang);
        initView();
        getData();
    }
}
