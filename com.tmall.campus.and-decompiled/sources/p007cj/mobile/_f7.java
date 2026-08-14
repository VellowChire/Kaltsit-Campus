package p007cj.mobile;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class _f7 implements _fo {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ String f960_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _f5 f961_b;

    public _f7(_f5 _f5Var, String str) {
        this.f961_b = _f5Var;
        this.f960_a = str;
    }

    @Override // p007cj.mobile._fo
    /* JADX INFO: renamed from: _a */
    public final void mo418_a() {
        InterfaceC1443_4 interfaceC1443_4 = this.f961_b.f937_a;
        if (interfaceC1443_4 != null) {
            StringBuilder sbM779_a = _ib.m779_a("资源下载异常: ");
            sbM779_a.append(this.f960_a);
            ((_fe) interfaceC1443_4).m666_a(sbM779_a.toString());
        }
    }

    @Override // p007cj.mobile._fo
    /* JADX INFO: renamed from: _a */
    public final void mo419_a(Bitmap bitmap) {
        InterfaceC1443_4 interfaceC1443_4;
        String str;
        try {
            this.f961_b.setVisibility(0);
            if (bitmap != null) {
                _f5 _f5Var = this.f961_b;
                ImageView imageView = _f5Var.f946_j;
                if (imageView != null) {
                    imageView.setImageBitmap(bitmap);
                    _f5 _f5Var2 = this.f961_b;
                    InterfaceC1443_4 interfaceC1443_42 = _f5Var2.f937_a;
                    if (interfaceC1443_42 != null) {
                        View view = _f5Var2.f942_f;
                        _fe _feVar = (_fe) interfaceC1443_42;
                        C1522_f c1522_f = _feVar.f984_c.f969_d;
                        if (c1522_f != null) {
                            c1522_f.f879_K = System.currentTimeMillis();
                        }
                        view.post(new _fd(_feVar, view));
                        return;
                    }
                    return;
                }
                interfaceC1443_4 = _f5Var.f937_a;
                if (interfaceC1443_4 == null) {
                    return;
                } else {
                    str = "页面被销毁或布局丢失！";
                }
            } else {
                interfaceC1443_4 = this.f961_b.f937_a;
                if (interfaceC1443_4 == null) {
                    return;
                } else {
                    str = "资源下载异常,Bitmap异常！";
                }
            }
            ((_fe) interfaceC1443_4).m666_a(str);
        } catch (Exception e) {
            InterfaceC1443_4 interfaceC1443_43 = this.f961_b.f937_a;
            if (interfaceC1443_43 != null) {
                StringBuilder sbM779_a = _ib.m779_a("渲染失败：");
                sbM779_a.append(e.getMessage());
                ((_fe) interfaceC1443_43).m666_a(sbM779_a.toString());
            }
        }
    }
}
