package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.AsyncTask;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.expression.event.DXCheckBoxEvent;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXDrawableTools;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class DXCheckBoxWidgetNode extends DXWidgetNode {
    private boolean asyncImageLoad;
    private String checkImg;
    private int checked;
    private String disCheckImg;
    private String disUnCheckImg;
    private String uncheckImg;
    public static final int ALREADY_INT_CHECK_IMG = C19660R.id.already_int_check_img;
    public static final int NEED_INT_CHECK_IMG = C19660R.id.need_int_check_img;
    public static final int ALREADY_INT_UNCHECK_IMG = C19660R.id.already_int_uncheck_img;
    public static final int NEED_INT_UNCHECK_IMG = C19660R.id.need_int_uncheck_img;
    public static final int ALREADY_INT_DIS_CHECK_IMG = C19660R.id.already_int_dis_check_img;
    public static final int NEED_INT_DIS_CHECK_IMG = C19660R.id.need_int_dis_check_img;
    public static final int ALREADY_INT_DIS_UNCHECK_IMG = C19660R.id.already_int_dis_uncheck_img;
    public static final int NEED_INT_DIS_UNCHECK_IMG = C19660R.id.need_int_dis_uncheck_img;
    private boolean isInitCheckState = false;
    boolean disableDefaultStyle = false;

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean extraHandleDark() {
        return true;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int reusePoolMaxSize() {
        return 3;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new DXCheckBoxWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new DXCheckBoxWidgetNode();
    }

    public DXCheckBoxWidgetNode() {
        setAccessibility(1);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        int mode = DXWidgetNode.DXMeasureSpec.getMode(i);
        int mode2 = DXWidgetNode.DXMeasureSpec.getMode(i2);
        setMeasuredDimension(mode == 1073741824 ? DXWidgetNode.DXMeasureSpec.getSize(i) : 0, mode2 == 1073741824 ? DXWidgetNode.DXMeasureSpec.getSize(i2) : 0);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXCheckBoxWidgetNode) {
            DXCheckBoxWidgetNode dXCheckBoxWidgetNode = (DXCheckBoxWidgetNode) dXWidgetNode;
            this.checked = dXCheckBoxWidgetNode.checked;
            setEnabled(dXCheckBoxWidgetNode.getEnabled());
            this.checkImg = dXCheckBoxWidgetNode.checkImg;
            this.uncheckImg = dXCheckBoxWidgetNode.uncheckImg;
            this.disCheckImg = dXCheckBoxWidgetNode.disCheckImg;
            this.disUnCheckImg = dXCheckBoxWidgetNode.disUnCheckImg;
            this.isInitCheckState = dXCheckBoxWidgetNode.isInitCheckState;
            this.asyncImageLoad = dXCheckBoxWidgetNode.asyncImageLoad;
            this.disableDefaultStyle = dXCheckBoxWidgetNode.disableDefaultStyle;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (DXHashConstant.DX_CHECKBOX_CHECKED == j) {
            this.checked = i;
        }
        if (-273786109416499313L == j) {
            this.asyncImageLoad = i != 0;
        } else if (j == DXHashConstant.DX_CHECKBOX_DISABLEDEFAULTSTYLE) {
            this.disableDefaultStyle = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (-273786109416499313L == j) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (DXHashConstant.DX_CHECKBOX_CHECKIMG == j) {
            this.checkImg = str;
            return;
        }
        if (DXHashConstant.DX_CHECKBOX_UNCHECKIMG == j) {
            this.uncheckImg = str;
            return;
        }
        if (DXHashConstant.DX_CHECKBOX_DISCHECKIMG == j) {
            this.disCheckImg = str;
        } else if (DXHashConstant.DX_CHECKBOX_DISUNCHKIMG == j) {
            this.disUnCheckImg = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        return this.disableDefaultStyle ? new AppCompatCheckBox(context, null, -1) : new AppCompatCheckBox(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        if (view == null || !(view instanceof AppCompatCheckBox)) {
            return;
        }
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) view;
        appCompatCheckBox.setClickable(true);
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            setCheckDrawable(appCompatCheckBox, getMeasuredWidth(), getMeasuredHeight());
        } else {
            appCompatCheckBox.setButtonDrawable((Drawable) null);
        }
        setChecked(appCompatCheckBox, this.checked == 1);
    }

    public void setChecked(AppCompatCheckBox appCompatCheckBox, boolean z) {
        if (appCompatCheckBox != null) {
            this.isInitCheckState = true;
            appCompatCheckBox.setChecked(z);
            this.isInitCheckState = false;
        }
    }

    public void setCheckDrawable(AppCompatCheckBox appCompatCheckBox, int i, int i2) {
        String str = this.checkImg;
        int i3 = ALREADY_INT_CHECK_IMG;
        String str2 = (String) appCompatCheckBox.getTag(i3);
        if (str == null) {
            str = "dinamicx_checked";
        }
        String str3 = this.uncheckImg;
        int i4 = ALREADY_INT_UNCHECK_IMG;
        String str4 = (String) appCompatCheckBox.getTag(i4);
        if (str3 == null) {
            str3 = "dinamicx_uncheck";
        }
        String str5 = this.disCheckImg;
        int i5 = ALREADY_INT_DIS_CHECK_IMG;
        String str6 = (String) appCompatCheckBox.getTag(i5);
        if (str5 == null) {
            str5 = "dinamicx_discheck";
        }
        String str7 = this.disUnCheckImg;
        int i6 = ALREADY_INT_DIS_UNCHECK_IMG;
        String str8 = (String) appCompatCheckBox.getTag(i6);
        if (str7 == null) {
            str7 = "dinamicx_disunchk";
        }
        if (needHandleDark(getDXRuntimeContext())) {
            str = "dark_" + str;
            str3 = "dark_" + str3;
            str5 = "dark_" + str5;
            str7 = "dark_" + str7;
        }
        String str9 = str;
        String str10 = str3;
        String str11 = str7;
        String str12 = str5;
        if (str2 == null && str4 == null && str6 == null && str8 == null) {
            appCompatCheckBox.setButtonDrawable((Drawable) null);
        }
        if (str9.equals(str2) && str10.equals(str4) && str12.equals(str6) && str11.equals(str8)) {
            return;
        }
        LoadDrawableTask loadDrawableTask = new LoadDrawableTask(appCompatCheckBox, str9, str10, str12, str11, i, i2, needHandleDark(getDXRuntimeContext()));
        if (this.asyncImageLoad) {
            appCompatCheckBox.setTag(NEED_INT_CHECK_IMG, str9);
            appCompatCheckBox.setTag(NEED_INT_UNCHECK_IMG, str10);
            appCompatCheckBox.setTag(NEED_INT_DIS_CHECK_IMG, str12);
            appCompatCheckBox.setTag(NEED_INT_DIS_UNCHECK_IMG, str11);
            DXRunnableManager.scheduledAsyncTask(loadDrawableTask, new Void[0]);
            return;
        }
        Drawable[] drawableArrLoadDrawables = loadDrawableTask.loadDrawables();
        loadDrawableTask.updateInternalStatus(appCompatCheckBox, drawableArrLoadDrawables[0], drawableArrLoadDrawables[1], drawableArrLoadDrawables[2], drawableArrLoadDrawables[3]);
        appCompatCheckBox.setTag(i3, str9);
        appCompatCheckBox.setTag(i4, str10);
        appCompatCheckBox.setTag(i5, str12);
        appCompatCheckBox.setTag(i6, str11);
    }

    public static class LoadDrawableTask extends AsyncTask<Void, Void, Drawable[]> {
        private WeakReference<AppCompatCheckBox> checkBoxRef;
        private Context context;
        int height;
        private boolean isDark;
        String newCheckedImage;
        String newDisCheckImage;
        String newDisUncheckImage;
        String newUncheckedImage;
        int width;

        public LoadDrawableTask(AppCompatCheckBox appCompatCheckBox, String str, String str2, String str3, String str4, int i, int i2, boolean z) {
            this.newCheckedImage = null;
            this.newUncheckedImage = null;
            this.newDisCheckImage = null;
            this.newDisUncheckImage = null;
            this.context = appCompatCheckBox.getContext().getApplicationContext();
            this.newCheckedImage = str;
            this.newUncheckedImage = str2;
            this.newDisCheckImage = str3;
            this.newDisUncheckImage = str4;
            this.width = i;
            this.height = i2;
            this.checkBoxRef = new WeakReference<>(appCompatCheckBox);
            this.isDark = z;
        }

        @Override // android.os.AsyncTask
        public Drawable[] doInBackground(Void... voidArr) {
            return loadDrawables();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        public Drawable[] loadDrawables() {
            Drawable drawable = getDrawable(this.context, this.newCheckedImage);
            if (drawable == null) {
                if (this.isDark) {
                    drawable = getDefaultDrawable(this.context, C19660R.drawable.dark_dinamicx_checked);
                } else {
                    drawable = getDefaultDrawable(this.context, C19660R.drawable.dinamicx_checked);
                }
            }
            Drawable drawableUpdateDrawableSize = updateDrawableSize(drawable, this.context, this.width, this.height);
            Drawable drawable2 = getDrawable(this.context, this.newUncheckedImage);
            if (drawable2 == null) {
                if (this.isDark) {
                    drawable2 = getDefaultDrawable(this.context, C19660R.drawable.dark_dinamicx_uncheck);
                } else {
                    drawable2 = getDefaultDrawable(this.context, C19660R.drawable.dinamicx_uncheck);
                }
            }
            Drawable drawableUpdateDrawableSize2 = updateDrawableSize(drawable2, this.context, this.width, this.height);
            Drawable drawable3 = getDrawable(this.context, this.newDisCheckImage);
            if (drawable3 == null) {
                if (this.isDark) {
                    drawable3 = getDefaultDrawable(this.context, C19660R.drawable.dark_dinamicx_discheck);
                } else {
                    drawable3 = getDefaultDrawable(this.context, C19660R.drawable.dinamicx_discheck);
                }
            }
            Drawable drawableUpdateDrawableSize3 = updateDrawableSize(drawable3, this.context, this.width, this.height);
            Drawable drawable4 = getDrawable(this.context, this.newDisUncheckImage);
            if (drawable4 == null) {
                if (this.isDark) {
                    drawable4 = getDefaultDrawable(this.context, C19660R.drawable.dark_dinamicx_disunchk);
                } else {
                    drawable4 = getDefaultDrawable(this.context, C19660R.drawable.dinamicx_disunchk);
                }
            }
            return new Drawable[]{drawableUpdateDrawableSize, drawableUpdateDrawableSize2, drawableUpdateDrawableSize3, updateDrawableSize(drawable4, this.context, this.width, this.height)};
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Drawable[] drawableArr) {
            AppCompatCheckBox appCompatCheckBox = this.checkBoxRef.get();
            if (appCompatCheckBox == null) {
                return;
            }
            String str = (String) appCompatCheckBox.getTag(DXCheckBoxWidgetNode.NEED_INT_CHECK_IMG);
            String str2 = (String) appCompatCheckBox.getTag(DXCheckBoxWidgetNode.NEED_INT_UNCHECK_IMG);
            String str3 = (String) appCompatCheckBox.getTag(DXCheckBoxWidgetNode.NEED_INT_DIS_CHECK_IMG);
            String str4 = (String) appCompatCheckBox.getTag(DXCheckBoxWidgetNode.NEED_INT_DIS_UNCHECK_IMG);
            if (str.equals(this.newCheckedImage) && str2.equals(this.newUncheckedImage) && str3.equals(this.newDisCheckImage) && str4.equals(this.newDisUncheckImage)) {
                updateInternalStatus(appCompatCheckBox, drawableArr[0], drawableArr[1], drawableArr[2], drawableArr[3]);
                appCompatCheckBox.setTag(DXCheckBoxWidgetNode.ALREADY_INT_CHECK_IMG, str);
                appCompatCheckBox.setTag(DXCheckBoxWidgetNode.ALREADY_INT_UNCHECK_IMG, str2);
                appCompatCheckBox.setTag(DXCheckBoxWidgetNode.ALREADY_INT_DIS_CHECK_IMG, str3);
                appCompatCheckBox.setTag(DXCheckBoxWidgetNode.ALREADY_INT_DIS_UNCHECK_IMG, str4);
            }
        }

        private Drawable updateDrawableSize(Drawable drawable, Context context, int i, int i2) {
            if (!(drawable instanceof BitmapDrawable)) {
                return null;
            }
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), Bitmap.createScaledBitmap(bitmap, i, i2, true));
            bitmapDrawable.setTargetDensity(bitmap.getDensity());
            return bitmapDrawable;
        }

        public void updateInternalStatus(AppCompatCheckBox appCompatCheckBox, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            if (appCompatCheckBox != null) {
                appCompatCheckBox.setButtonDrawable(getSelector(drawable, drawable2, drawable3, drawable4));
            }
        }

        private Drawable getDrawable(Context context, String str) {
            try {
                return context.getResources().getDrawable(context.getResources().getIdentifier(str, "drawable", context.getPackageName()));
            } catch (Throwable unused) {
                return null;
            }
        }

        private Drawable getDefaultDrawable(Context context, int i) {
            return context.getResources().getDrawable(i);
        }

        private StateListDrawable getSelector(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            return DXDrawableTools.getCheckBoxSelector(drawable, drawable2, drawable3, drawable4);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(Context context, View view, long j) {
        if (view != null && (view instanceof AppCompatCheckBox) && j == 5288679823228297259L) {
            ((AppCompatCheckBox) view).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.taobao.android.dinamicx.widget.DXCheckBoxWidgetNode.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (DXCheckBoxWidgetNode.this.isInitCheckState) {
                        return;
                    }
                    DXCheckBoxEvent dXCheckBoxEvent = new DXCheckBoxEvent(5288679823228297259L);
                    dXCheckBoxEvent.setChecked(z);
                    DXCheckBoxWidgetNode.this.postEvent(dXCheckBoxEvent);
                }
            });
        }
    }

    public int getChecked() {
        return this.checked;
    }

    public String getCheckImg() {
        return this.checkImg;
    }

    public String getUncheckImg() {
        return this.uncheckImg;
    }

    public String getDisCheckImg() {
        return this.disCheckImg;
    }

    public String getDisUnchkImg() {
        return this.disUnCheckImg;
    }

    public void setChecked(int i) {
        this.checked = i;
    }

    public void setCheckImg(String str) {
        this.checkImg = str;
    }

    public void setUncheckImg(String str) {
        this.uncheckImg = str;
    }

    public void setDisCheckImg(String str) {
        this.disCheckImg = str;
    }

    public void setDisUnCheckImg(String str) {
        this.disUnCheckImg = str;
    }

    public boolean isAsyncImageLoad() {
        return this.asyncImageLoad;
    }

    public void setAsyncImageLoad(boolean z) {
        this.asyncImageLoad = z;
    }

    public boolean isInitCheckState() {
        return this.isInitCheckState;
    }

    public void setInitCheckState(boolean z) {
        this.isInitCheckState = z;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean supportReuse() {
        return getClass() == DXCheckBoxWidgetNode.class;
    }
}
