package p007cj.mobile;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import p007cj.mobile.content.shortvideo.ShortVideoFragment;
import p007cj.mobile.listener.CJShortVideoListener;

/* JADX INFO: loaded from: classes.dex */
public class CJShortVideo {
    public Fragment getFragment(Activity activity, String str, CJShortVideoListener cJShortVideoListener) {
        ShortVideoFragment shortVideoFragment = new ShortVideoFragment();
        shortVideoFragment.setActivity(activity).setPosId(str).setListener(cJShortVideoListener);
        return shortVideoFragment;
    }
}
