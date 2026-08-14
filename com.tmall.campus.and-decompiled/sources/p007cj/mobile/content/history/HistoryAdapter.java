package p007cj.mobile.content.history;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class HistoryAdapter extends BaseAdapter {
    public Context context;
    public List<HistoryBean> data;

    public HistoryAdapter(Context context, List<HistoryBean> list) {
        this.context = context;
        this.data = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.data.size();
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
        View viewInflate = LayoutInflater.from(this.context).inflate(C1244R.layout.ly_item_history, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(C1244R.id.tv_date);
        TextView textView2 = (TextView) viewInflate.findViewById(C1244R.id.tv_history);
        textView.setText(this.data.get(i).getDate());
        String str = "";
        for (int i2 = 0; i2 < this.data.get(i).getList().size(); i2++) {
            str = i2 == 0 ? str + "    " + (i2 + 1) + "." + this.data.get(i).getList().get(i2).getTitle() : str + "\n    " + (i2 + 1) + "." + this.data.get(i).getList().get(i2).getTitle();
        }
        textView2.setText(str);
        return viewInflate;
    }
}
