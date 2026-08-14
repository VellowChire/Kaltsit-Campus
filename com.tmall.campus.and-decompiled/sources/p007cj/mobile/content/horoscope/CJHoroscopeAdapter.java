package p007cj.mobile.content.horoscope;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class CJHoroscopeAdapter extends BaseAdapter {
    public Activity context;
    public List<CJHoroscopeBean> data;

    public CJHoroscopeAdapter(Activity activity, List<CJHoroscopeBean> list) {
        this.data = list;
        this.context = activity;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<CJHoroscopeBean> list = this.data;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.context).inflate(C1244R.layout.ly_item_constellatory, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(C1244R.id.iv_img);
        TextView textView = (TextView) viewInflate.findViewById(C1244R.id.tv_name);
        imageView.setImageResource(this.data.get(i).getResImg());
        textView.setText(this.data.get(i).getName());
        return viewInflate;
    }
}
