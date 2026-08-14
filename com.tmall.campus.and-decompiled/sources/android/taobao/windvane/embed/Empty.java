package android.taobao.windvane.embed;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;

/* JADX INFO: loaded from: classes.dex */
public class Empty extends BaseEmbedView {
    @Override // android.taobao.windvane.embed.BaseEmbedView
    public String getViewType() {
        return DXRecyclerLayout.LOAD_MORE_EMPTY;
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView
    public View generateView(Context context) {
        TextView textView = new TextView(context);
        textView.setBackgroundColor(0);
        textView.setGravity(17);
        return textView;
    }
}
