package p007cj.mobile.content.news;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class NewsTypeAdapter extends RecyclerView.Adapter<ViewHolder> {
    public Context context;
    public List<String> data;
    public Handler handler = new Handler() { // from class: cj.mobile.content.news.NewsTypeAdapter.2
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            NewsTypeAdapter.this.notifyDataSetChanged();
        }
    };
    public int index;
    public RecycleItemListener itemClick;

    public class ViewHolder extends RecyclerView.ViewHolder {
        public TextView tvName;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.tvName = (TextView) view.findViewById(C1244R.id.tv_name);
        }
    }

    public NewsTypeAdapter(Context context, List<String> list, RecycleItemListener recycleItemListener) {
        this.context = context;
        this.data = list;
        this.itemClick = recycleItemListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.data;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setData() {
        this.handler.sendEmptyMessage(1);
    }

    public void setIndex(int i) {
        this.index = i;
        setData();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, final int i) {
        viewHolder.tvName.setText(this.data.get(i));
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: cj.mobile.content.news.NewsTypeAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NewsTypeAdapter.this.itemClick.onItemClick(i);
            }
        });
        if (i == this.index) {
            viewHolder.tvName.setTextColor(this.context.getResources().getColor(C1244R.color.cj_content_text_select));
            viewHolder.tvName.getPaint().setFakeBoldText(true);
        } else {
            viewHolder.tvName.setTextColor(this.context.getResources().getColor(C1244R.color.cj_content_text_unselect));
            viewHolder.tvName.getPaint().setFakeBoldText(false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(this.context).inflate(C1244R.layout.ly_news_type_item, (ViewGroup) null));
    }
}
