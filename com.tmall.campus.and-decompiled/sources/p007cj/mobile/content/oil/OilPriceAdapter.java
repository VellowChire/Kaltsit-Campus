package p007cj.mobile.content.oil;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class OilPriceAdapter extends BaseAdapter {
    public List<OilPriceBean> data;

    public class ViewHodler {
        public TextView tv0;
        public TextView tv92;
        public TextView tv95;
        public TextView tv98;
        public TextView tvCity;

        public ViewHodler(View view) {
            this.tvCity = (TextView) view.findViewById(C1244R.id.tv_city);
            this.tv92 = (TextView) view.findViewById(C1244R.id.tv_92);
            this.tv95 = (TextView) view.findViewById(C1244R.id.tv_95);
            this.tv98 = (TextView) view.findViewById(C1244R.id.tv_98);
            this.tv0 = (TextView) view.findViewById(C1244R.id.tv_0);
        }
    }

    public OilPriceAdapter(List<OilPriceBean> list) {
        this.data = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<OilPriceBean> list = this.data;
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
        ViewHodler viewHodler;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(C1244R.layout.ly_item_oil_price, (ViewGroup) null);
            viewHodler = new ViewHodler(view);
            view.setTag(viewHodler);
        } else {
            viewHodler = (ViewHodler) view.getTag();
        }
        viewHodler.tvCity.setText(this.data.get(i).getCity());
        viewHodler.tv92.setText(this.data.get(i).getH92());
        viewHodler.tv95.setText(this.data.get(i).getH95());
        viewHodler.tv98.setText(this.data.get(i).getH98());
        viewHodler.tv0.setText(this.data.get(i).getH0());
        return view;
    }
}
