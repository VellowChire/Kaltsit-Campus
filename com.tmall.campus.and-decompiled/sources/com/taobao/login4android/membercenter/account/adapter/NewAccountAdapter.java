package com.taobao.login4android.membercenter.account.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.rpc.login.model.SessionModel;
import com.ali.user.mobile.utils.LoadImageTask;
import com.ali.user.mobile.utils.StringUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class NewAccountAdapter extends BaseAdapter {
    private boolean isDeleteMode = false;
    private Context mContext;
    private OnDeleteClickListener mDeleteClickListener;
    private List<SessionModel> mListAccounts;
    private ListView mListView;

    public interface OnDeleteClickListener {
        void click(View view, int i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public NewAccountAdapter(Context context, ListView listView, List<SessionModel> list) {
        this.mContext = context;
        this.mListView = listView;
        this.mListAccounts = new ArrayList(list);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<SessionModel> list = this.mListAccounts;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void setOnDeleteClickListener(OnDeleteClickListener onDeleteClickListener) {
        this.mDeleteClickListener = onDeleteClickListener;
    }

    public void setDeleteMode(boolean z) {
        this.isDeleteMode = z;
    }

    public boolean isDeleteMode() {
        return this.isDeleteMode;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        List<SessionModel> list = this.mListAccounts;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return this.mListAccounts.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            view = LayoutInflater.from(this.mContext).inflate(C2956R.layout.aliuser_multiaccount_list_item_layout, (ViewGroup) null);
            viewHolder = new ViewHolder(view);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        try {
            SessionModel sessionModel = this.mListAccounts.get(i);
            viewHolder.userInputTV.setText(StringUtil.dataMasking(getAccount(sessionModel)));
            if (!TextUtils.isEmpty(sessionModel.headPicLink)) {
                viewHolder.avatarIV.setTag(sessionModel.headPicLink);
                new LoadImageTask(DataProviderFactory.getApplicationContext(), this.mListView, "HeadImages", 160, true).execute(sessionModel.headPicLink);
            } else {
                viewHolder.avatarIV.setImageResource(C2956R.drawable.aliuser_placeholder);
            }
            if (AccountHelper.isCurrentLoginUser(sessionModel)) {
                viewHolder.selectedUserTV.setVisibility(0);
            } else {
                viewHolder.selectedUserTV.setVisibility(4);
            }
            if (this.isDeleteMode) {
                viewHolder.deleteBtn.setVisibility(0);
                if (this.mDeleteClickListener != null) {
                    viewHolder.deleteBtn.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.login4android.membercenter.account.adapter.NewAccountAdapter.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            NewAccountAdapter.this.mDeleteClickListener.click(view2, i);
                        }
                    });
                }
            } else {
                viewHolder.deleteBtn.setVisibility(8);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return view;
    }

    public String getAccount(SessionModel sessionModel) {
        String str = sessionModel.showLoginId;
        return TextUtils.isEmpty(str) ? sessionModel.nick : str;
    }

    public final class ViewHolder {
        public ImageView avatarIV;
        public Button deleteBtn;
        public TextView selectedUserTV;
        public TextView userInputTV;

        public ViewHolder(View view) {
            this.avatarIV = (ImageView) view.findViewById(C2956R.id.aliuser_account_item_avatar);
            this.userInputTV = (TextView) view.findViewById(C2956R.id.aliuser_account_item_userinput);
            this.selectedUserTV = (TextView) view.findViewById(C2956R.id.aliuser_account_item_selected);
            this.deleteBtn = (Button) view.findViewById(C2956R.id.aliuser_account_item_delete_btn);
        }
    }
}
