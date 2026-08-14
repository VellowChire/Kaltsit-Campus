package com.taobao.android.weex_ability.page;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Base64;
import com.taobao.android.weex_ability.C20363R;
import com.taobao.android.weex_ability.page.IMUSNavigationAdapter;
import com.taobao.android.weex_ability.utils.MSUtil;
import com.taobao.android.weex_framework.util.MUSLog;

/* JADX INFO: loaded from: classes6.dex */
public class MSActionBarMenuItem {
    public IMUSNavigationAdapter.OnItemClickListener itemClickListener;
    public int iconResId = -1;
    public int iconFontId = -1;
    public Bitmap iconBitmap = null;
    public String title = "";
    public String href = "";
    public Intent data = null;
    public boolean stretch = false;

    public boolean setIconBitmap(String str, float f) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strReplace = str.replace(' ', '+');
        try {
            byte[] bArrDecode = Base64.decode(strReplace, 0);
            Bitmap bitmapResizeBitmap = MSUtil.resizeBitmap(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length), (int) (f / 2.0f));
            this.iconBitmap = bitmapResizeBitmap;
            if (bitmapResizeBitmap == null) {
                MUSLog.m78525e("MSActionBarMenuItem", strReplace + "is not a base64 bitmap data");
            }
        } catch (IllegalArgumentException unused) {
            MUSLog.m78525e("MSActionBarMenuItem", "base64 to byteArr decode fail");
        }
        return this.iconBitmap != null;
    }

    public int setIconResId(String str) {
        int i = "tb_icon_navibar_default_right".equals(str) ? C20363R.drawable.tb_icon_navibar_default_right : -1;
        this.iconResId = i;
        return i;
    }

    public int setIconFontId(Context context, String str) {
        int iconFontId = MSUtil.getIconFontId(context, str);
        this.iconFontId = iconFontId;
        return iconFontId;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
