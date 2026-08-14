package com.didi.drouter.router;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.didi.drouter.router.RouterCallback;
import com.didi.drouter.utils.RouterLogger;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ActivityCompat2 {
    public final Active active;
    public int cur;
    public static final AtomicInteger sCount = new AtomicInteger(0);
    public static final SparseArray<Pair<WeakReference<Activity>, RouterCallback.ActivityCallback>> sCallbackMap = new SparseArray<>();

    public interface Active {
        void attach(Activity activity, Intent intent, int requestCode);

        ActivityCompat2 getCompat();

        void remove();

        void startActivity();
    }

    public final void onDestroy() {
    }

    public ActivityCompat2(Active active) {
        this.active = active;
    }

    public static void startActivityForResult(@NonNull final Activity activity, @NonNull final Intent intent, final int requestCode, RouterCallback.ActivityCallback callback) {
        Active holderFragment;
        int iIncrementAndGet = sCount.incrementAndGet();
        sCallbackMap.put(iIncrementAndGet, new Pair<>(new WeakReference(activity), callback));
        if (activity instanceof FragmentActivity) {
            holderFragment = new HolderFragmentV4();
        } else {
            holderFragment = new HolderFragment();
        }
        RouterLogger.getCoreLogger().m55696d("HoldFragment start, put %s callback and page | isV4: %s", Integer.valueOf(iIncrementAndGet), Boolean.valueOf(holderFragment instanceof HolderFragmentV4));
        holderFragment.getCompat().cur = iIncrementAndGet;
        holderFragment.attach(activity, intent, requestCode);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            this.cur = savedInstanceState.getInt("router_cb_tag");
        }
        this.active.startActivity();
    }

    public final void onActivityResult(Activity activity, int resultCode, Intent data) {
        Object obj;
        RouterCallback.ActivityCallback activityCallback;
        SparseArray<Pair<WeakReference<Activity>, RouterCallback.ActivityCallback>> sparseArray = sCallbackMap;
        Pair<WeakReference<Activity>, RouterCallback.ActivityCallback> pair = sparseArray.get(this.cur);
        if (pair != null && (activityCallback = (RouterCallback.ActivityCallback) pair.second) != null) {
            RouterLogger.getCoreLogger().m55696d("HoldFragment ActivityResult callback success", new Object[0]);
            activityCallback.onActivityResult(resultCode, data);
        }
        if (pair == null || (obj = pair.first) == null || ((WeakReference) obj).get() != activity) {
            RouterLogger.getCoreLogger().m55697e("HoldFragment onActivityResult warn, for host activity changed, but still callback last host", new Object[0]);
        }
        RouterLogger.getCoreLogger().m55696d("HoldFragment remove %s callback and page", Integer.valueOf(this.cur));
        sparseArray.remove(this.cur);
        this.active.remove();
    }

    public final void onSaveInstanceState(Bundle outState) {
        outState.putInt("router_cb_tag", this.cur);
    }

    public static class HolderFragmentV4 extends Fragment implements Active {
        public final ActivityCompat2 activityCompat2 = new ActivityCompat2(this);
        public Intent intent;
        public int requestCode;

        @Override // com.didi.drouter.router.ActivityCompat2.Active
        public void startActivity() {
            Intent intent = this.intent;
            if (intent == null) {
                return;
            }
            startActivityForResult(intent, this.requestCode, intent.getBundleExtra("router_start_activity_options"));
        }

        @Override // com.didi.drouter.router.ActivityCompat2.Active
        public ActivityCompat2 getCompat() {
            return this.activityCompat2;
        }

        @Override // com.didi.drouter.router.ActivityCompat2.Active
        public void attach(Activity activity, Intent intent, int requestCode) {
            this.intent = intent;
            this.requestCode = requestCode;
            FragmentTransaction fragmentTransactionBeginTransaction = ((FragmentActivity) activity).getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(this, "DRouterEmptyFragment");
            fragmentTransactionBeginTransaction.commit();
        }

        @Override // com.didi.drouter.router.ActivityCompat2.Active
        public void remove() {
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(this);
                fragmentTransactionBeginTransaction.commit();
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onCreate(@Nullable Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            this.activityCompat2.onCreate(savedInstanceState);
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityResult(int requestCode, int resultCode, Intent data) {
            super.onActivityResult(requestCode, resultCode, data);
            this.activityCompat2.onActivityResult(getActivity(), resultCode, data);
        }

        @Override // androidx.fragment.app.Fragment
        public void onSaveInstanceState(@NonNull Bundle outState) {
            super.onSaveInstanceState(outState);
            this.activityCompat2.onSaveInstanceState(outState);
        }

        @Override // androidx.fragment.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            this.activityCompat2.onDestroy();
        }
    }

    public static class HolderFragment extends android.app.Fragment implements Active {
        public final ActivityCompat2 activityCompat2 = new ActivityCompat2(this);
        public Intent intent;
        public int requestCode;

        @Override // com.didi.drouter.router.ActivityCompat2.Active
        public void startActivity() {
            Intent intent = this.intent;
            if (intent == null) {
                return;
            }
            startActivityForResult(intent, this.requestCode, intent.getBundleExtra("router_start_activity_options"));
        }

        @Override // com.didi.drouter.router.ActivityCompat2.Active
        public ActivityCompat2 getCompat() {
            return this.activityCompat2;
        }

        @Override // com.didi.drouter.router.ActivityCompat2.Active
        public void attach(Activity activity, Intent intent, int requestCode) {
            this.intent = intent;
            this.requestCode = requestCode;
            android.app.FragmentTransaction fragmentTransactionBeginTransaction = activity.getFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(this, "DRouterEmptyFragment");
            fragmentTransactionBeginTransaction.commit();
        }

        @Override // com.didi.drouter.router.ActivityCompat2.Active
        public void remove() {
            android.app.FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager != null) {
                android.app.FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(this);
                fragmentTransactionBeginTransaction.commit();
            }
        }

        @Override // android.app.Fragment
        public void onCreate(@Nullable Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            this.activityCompat2.onCreate(savedInstanceState);
        }

        @Override // android.app.Fragment
        public void onActivityResult(int requestCode, int resultCode, Intent data) {
            super.onActivityResult(requestCode, resultCode, data);
            this.activityCompat2.onActivityResult(getActivity(), resultCode, data);
        }

        @Override // android.app.Fragment
        public void onSaveInstanceState(Bundle outState) {
            super.onSaveInstanceState(outState);
            this.activityCompat2.onSaveInstanceState(outState);
        }

        @Override // android.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            this.activityCompat2.onDestroy();
        }
    }
}
