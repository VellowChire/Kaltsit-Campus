package com.baidu.mobads.sdk.internal.concrete;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.internal.p231a.C5693e;
import com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentV4Delegate extends Fragment implements InterfaceC5689a {

    /* JADX INFO: renamed from: a */
    private C5693e f21463a;

    /* JADX INFO: renamed from: b */
    private IAdInterListener f21464b;

    @Override // com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a
    public Object handleEvent(String str, String str2, Object[] objArr) {
        return null;
    }

    public FragmentV4Delegate setDispatcher(IAdInterListener iAdInterListener) {
        this.f21464b = iAdInterListener;
        return this;
    }

    public void setProxy(@NonNull C5693e c5693e) {
        this.f21463a = c5693e;
        c5693e.m17882a(this.f21464b);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            c5693e.m17880a(context);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            c5693e.m17881a(bundle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, Bundle bundle) {
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            return c5693e.m17878a(layoutInflater, viewGroup, bundle);
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            c5693e.m17884b(bundle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            c5693e.m17879a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            c5693e.m17883b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            c5693e.m17885c();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            c5693e.m17886d();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            c5693e.m17887e();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            c5693e.m17888f();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            c5693e.m17889g();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a
    public IAdInterListener getDelegator() {
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            return c5693e.getDelegator();
        }
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public void setTarget(Object obj) {
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            c5693e.setTarget(obj);
        }
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Object getTarget() {
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            return c5693e.getTarget();
        }
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getType() {
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            return c5693e.getType();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public int getCode() {
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            return c5693e.getCode();
        }
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getMessage() {
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            return c5693e.getMessage();
        }
        return "";
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Map<String, Object> getData() {
        C5693e c5693e = this.f21463a;
        if (c5693e != null) {
            return c5693e.getData();
        }
        return null;
    }
}
