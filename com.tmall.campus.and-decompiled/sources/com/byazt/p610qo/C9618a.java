package com.byazt.p610qo;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.ckr.C7388vf;
import com.byazt.cxp.C7463t;
import com.byazt.p364fe.C7765vf;
import com.byazt.p423hv.C8170vf;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p765xf.C10695a;
import com.byazt.p765xf.C10698g;
import com.byazt.p765xf.InterfaceC10702vf;
import com.byazt.p765xf.InterfaceC10703w;
import com.byazt.p817zn.C11136po;
import com.byazt.vwf.C10376a;
import com.byazt.vwf.C10379vf;
import java.util.Collections;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qo.a */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1422, 63})
public class C9618a<T> implements InterfaceC9827vf<T>, Function<Object, Object> {

    /* JADX INFO: renamed from: a */
    public String f43211a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC10703w f43212dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC10702vf f43213i;
    public String mAppId;

    /* JADX INFO: renamed from: t */
    public volatile C7765vf f43214t;

    /* JADX INFO: renamed from: vf */
    public volatile SparseArray f43215vf;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -3) {
            ats_setAtsField((SparseArray) sparseArray.get(1));
            return null;
        }
        if (iIntValue == -2) {
            return ats_getAtsField();
        }
        switch (iIntValue) {
            case 2:
                return getAppId();
            case 3:
                return Boolean.valueOf(isSupportMultiProcess());
            case 4:
                return getExtra((String) sparseArray.get(1));
            case 5:
                return getAppName();
            case 6:
                return Boolean.valueOf(isPaid());
            case 7:
                return getKeywords();
            case 8:
                return getData();
            case 9:
                return Integer.valueOf(getTitleBarTheme());
            case 10:
                return Boolean.valueOf(isAllowShowNotify());
            case 11:
                return Boolean.valueOf(isDebug());
            case 12:
                return getDirectDownloadNetworkType();
            case 13:
                InterfaceC10702vf customController = getCustomController();
                return customController != null ? new C10695a(customController) : customController;
            case 14:
                return Integer.valueOf(getPluginUpdateConfig());
            case 15:
                return Integer.valueOf(getAgeGroup());
            case 16:
                return Integer.valueOf(getThemeStatus());
            case 17:
                InterfaceC10703w mediationConfig = getMediationConfig();
                return mediationConfig != null ? new C10698g(mediationConfig) : mediationConfig;
            case 18:
                return Boolean.valueOf(isUseMediation());
            case 19:
                return getInitExtra();
            case 20:
                updateInitParams((SparseArray) sparseArray.get(1));
                return null;
            case 21:
                return getAppVersion();
            case 22:
                return getPackageName();
            case 23:
                return getVersionCode();
            case 24:
                return getSdkApiVersion();
            case 25:
                return Boolean.valueOf(isPlugin());
            case 26:
                return getAppChannel();
            case 27:
                return getService((String) sparseArray.get(1));
            default:
                return null;
        }
    }

    public SparseArray ats_getAtsField() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(1, this.f43215vf);
        sparseArray.put(2, this.f43211a);
        return sparseArray;
    }

    public void ats_setAtsField(SparseArray sparseArray) {
        Object obj = sparseArray.get(1);
        if (obj != null) {
            this.f43215vf = (SparseArray) obj;
        }
        Object obj2 = sparseArray.get(2);
        if (obj2 != null) {
            this.f43211a = (String) obj2;
        }
    }

    public C9618a(String str) {
        this.mAppId = str;
    }

    /* JADX INFO: renamed from: vf */
    private C7765vf m46083vf() {
        if (this.f43214t == null && this.f43215vf != null) {
            this.f43214t = new C7765vf(this.f43215vf);
        }
        return this.f43214t;
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getAppId() {
        return this.mAppId;
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public boolean isSupportMultiProcess() {
        return C7463t.m31802vf().m31809a();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public Object getExtra(String str) {
        Map<String, Object> mapM34165cz;
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null || (mapM34165cz = c7765vfM46083vf.m34165cz()) == null) {
            return null;
        }
        return mapM34165cz.get(str);
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getAppName() {
        String str = this.f43211a;
        if (str != null) {
            return str;
        }
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null) {
            return "";
        }
        String strM34164a = c7765vfM46083vf.m34164a();
        this.f43211a = strM34164a;
        if (TextUtils.isEmpty(strM34164a)) {
            this.f43211a = C7388vf.m31146fo();
        }
        return this.f43211a;
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public boolean isPaid() {
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null) {
            return false;
        }
        return c7765vfM46083vf.m34177t();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getKeywords() {
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null) {
            return "";
        }
        return c7765vfM46083vf.m34166dt();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getData() {
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null) {
            return "";
        }
        return c7765vfM46083vf.m34170i();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public int getTitleBarTheme() {
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null) {
            return 0;
        }
        return c7765vfM46083vf.m34179w();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public boolean isAllowShowNotify() {
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null) {
            return false;
        }
        return c7765vfM46083vf.m34175mj();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public boolean isDebug() {
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null) {
            return false;
        }
        return c7765vfM46083vf.m34180y();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public int[] getDirectDownloadNetworkType() {
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null) {
            return new int[0];
        }
        return c7765vfM46083vf.m34168g();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public InterfaceC10702vf getCustomController() {
        InterfaceC10702vf interfaceC10702vf = this.f43213i;
        if (interfaceC10702vf != null) {
            return interfaceC10702vf;
        }
        m46081a();
        return this.f43213i;
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public int getPluginUpdateConfig() {
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null) {
            return 0;
        }
        return c7765vfM46083vf.m34173l();
    }

    /* JADX INFO: renamed from: a */
    private void m46081a() {
        if (m46083vf() == null) {
            return;
        }
        this.f43213i = new C10379vf(C9420y.m44864qa().m44880cz());
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public int getAgeGroup() {
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null) {
            return 0;
        }
        return c7765vfM46083vf.m34172ju();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public int getThemeStatus() {
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null) {
            return 0;
        }
        return c7765vfM46083vf.m34169h();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public InterfaceC10703w getMediationConfig() {
        InterfaceC10703w interfaceC10703w = this.f43212dt;
        if (interfaceC10703w != null) {
            return interfaceC10703w;
        }
        m46082t();
        return this.f43212dt;
    }

    /* JADX INFO: renamed from: t */
    private void m46082t() {
        C8170vf c8170vfM34174lg;
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null || (c8170vfM34174lg = c7765vfM46083vf.m34174lg()) == null) {
            return;
        }
        this.f43212dt = new C10376a(c8170vfM34174lg);
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public boolean isUseMediation() {
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null) {
            return false;
        }
        return c7765vfM46083vf.m34176qa();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public Map<String, Object> getInitExtra() {
        C7765vf c7765vfM46083vf = m46083vf();
        if (c7765vfM46083vf == null) {
            return Collections.emptyMap();
        }
        return c7765vfM46083vf.m34165cz();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public void updateInitParams(SparseArray sparseArray) {
        if (this.f43215vf == sparseArray) {
            return;
        }
        this.f43215vf = sparseArray;
        this.f43214t = new C7765vf(sparseArray);
        if (this.f43212dt != null) {
            m46082t();
        }
        if (this.f43213i != null) {
            m46081a();
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getAppVersion() {
        return C7388vf.m31148i();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getPackageName() {
        return C11136po.m54582y();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getVersionCode() {
        return C11136po.m54497g();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getSdkApiVersion() {
        return C9414td.f41932i;
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public boolean isPlugin() {
        return C9414td.m44760vf();
    }

    @Override // com.byazt.p634rp.InterfaceC9827vf
    public String getAppChannel() {
        return C7388vf.m31147g();
    }

    public T getService(String str) {
        return (T) C9619dt.getService(str, this);
    }
}
