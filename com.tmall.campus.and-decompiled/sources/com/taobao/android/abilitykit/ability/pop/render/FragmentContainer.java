package com.taobao.android.abilitykit.ability.pop.render;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.taobao.android.abilitykit.C19606R;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentContainer extends Fragment {
    private Fragment childFragment;
    private View.OnClickListener listener;
    private String title;

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(C19606R.layout.std_pop_fragment_container, viewGroup, false);
        if (this.title != null) {
            ((ViewGroup) viewInflate.findViewById(C19606R.id.std_pop_title_bar)).setVisibility(0);
            ((TextView) viewInflate.findViewById(C19606R.id.std_pop_title)).setText(this.title);
            viewInflate.findViewById(C19606R.id.std_pop_title_bar_close).setOnClickListener(this.listener);
        }
        if (bundle == null && this.childFragment != null) {
            getChildFragmentManager().beginTransaction().replace(C19606R.id.std_pop_fragment_container, this.childFragment).commit();
        }
        return viewInflate;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setChildFragment(Fragment fragment) {
        this.childFragment = fragment;
    }

    public void setDismissClickListener(View.OnClickListener onClickListener) {
        this.listener = onClickListener;
    }
}
