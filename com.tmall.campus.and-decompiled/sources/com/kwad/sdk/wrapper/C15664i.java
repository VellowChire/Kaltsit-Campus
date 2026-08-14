package com.kwad.sdk.wrapper;

import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.sdk.core.p1107d.C14994c;
import java.io.IOException;
import java.io.InputStream;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.kwad.sdk.wrapper.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C15664i extends Resources {
    private final Resources aDN;

    public C15664i(Resources resources, Resources resources2) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.aDN = resources2;
    }

    /* JADX INFO: renamed from: gr */
    private static boolean m71555gr(int i) {
        StringBuilder sb = new StringBuilder("0x");
        sb.append(Integer.toHexString(i));
        return !sb.toString().startsWith("0x60");
    }

    /* JADX INFO: renamed from: aF */
    private static boolean m71554aF(String str, String str2) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !str.startsWith("ksad_") || !"com.kwad.dy.sdk".equals(str2);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final CharSequence getText(int i) {
        C14994c.m68247d("KSDY/KSResource", "getText id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getText(i);
        }
        return super.getText(i);
    }

    @Override // android.content.res.Resources
    @NonNull
    @RequiresApi(api = 26)
    public final Typeface getFont(int i) {
        C14994c.m68247d("KSDY/KSResource", "getFont id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getFont(i);
        }
        return super.getFont(i);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final CharSequence getQuantityText(int i, int i2) {
        C14994c.m68247d("KSDY/KSResource", "getQuantityText id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getQuantityText(i, i2);
        }
        return super.getQuantityText(i, i2);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final String getString(int i) {
        C14994c.m68247d("KSDY/KSResource", "getString id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getString(i);
        }
        return super.getString(i);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final String getString(int i, Object... objArr) {
        C14994c.m68247d("KSDY/KSResource", "getString id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getString(i, objArr);
        }
        return super.getString(i, objArr);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final String getQuantityString(int i, int i2) {
        C14994c.m68247d("KSDY/KSResource", "getQuantityString id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getQuantityString(i, i2);
        }
        return super.getQuantityString(i, i2);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final String getQuantityString(int i, int i2, Object... objArr) {
        C14994c.m68247d("KSDY/KSResource", "getQuantityString id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getQuantityString(i, i2, objArr);
        }
        return super.getQuantityString(i, i2, objArr);
    }

    @Override // android.content.res.Resources
    public final CharSequence getText(int i, CharSequence charSequence) {
        C14994c.m68247d("KSDY/KSResource", "getText id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getText(i, charSequence);
        }
        return super.getText(i, charSequence);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final CharSequence[] getTextArray(int i) {
        C14994c.m68247d("KSDY/KSResource", "getTextArray id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getTextArray(i);
        }
        return super.getTextArray(i);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final String[] getStringArray(int i) {
        C14994c.m68247d("KSDY/KSResource", "getStringArray id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getStringArray(i);
        }
        return super.getStringArray(i);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final int[] getIntArray(int i) {
        C14994c.m68247d("KSDY/KSResource", "getIntArray id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getIntArray(i);
        }
        return super.getIntArray(i);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final TypedArray obtainTypedArray(int i) {
        C14994c.m68247d("KSDY/KSResource", "obtainTypedArray id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.obtainTypedArray(i);
        }
        return super.obtainTypedArray(i);
    }

    @Override // android.content.res.Resources
    public final float getDimension(int i) {
        C14994c.m68247d("KSDY/KSResource", "getDimension id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getDimension(i);
        }
        return super.getDimension(i);
    }

    @Override // android.content.res.Resources
    public final int getDimensionPixelOffset(int i) {
        C14994c.m68247d("KSDY/KSResource", "getDimensionPixelOffset id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getDimensionPixelOffset(i);
        }
        return super.getDimensionPixelOffset(i);
    }

    @Override // android.content.res.Resources
    public final int getDimensionPixelSize(int i) {
        C14994c.m68247d("KSDY/KSResource", "getDimensionPixelSize id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getDimensionPixelSize(i);
        }
        return super.getDimensionPixelSize(i);
    }

    @Override // android.content.res.Resources
    public final float getFraction(int i, int i2, int i3) {
        C14994c.m68247d("KSDY/KSResource", "getFraction id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getFraction(i, i2, i3);
        }
        return super.getFraction(i, i2, i3);
    }

    @Override // android.content.res.Resources
    @Deprecated
    public final Drawable getDrawable(int i) {
        C14994c.m68247d("KSDY/KSResource", "getDrawable id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getDrawable(i);
        }
        return super.getDrawable(i);
    }

    @Override // android.content.res.Resources
    public final Drawable getDrawable(int i, @Nullable Resources.Theme theme) {
        C14994c.m68247d("KSDY/KSResource", "getDrawable id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getDrawable(i);
        }
        return super.getDrawable(i, theme);
    }

    @Override // android.content.res.Resources
    @Nullable
    @Deprecated
    public final Drawable getDrawableForDensity(int i, int i2) {
        C14994c.m68247d("KSDY/KSResource", "getDrawableForDensity id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getDrawableForDensity(i, i2);
        }
        return super.getDrawableForDensity(i, i2);
    }

    @Override // android.content.res.Resources
    @Nullable
    @RequiresApi(api = 21)
    public final Drawable getDrawableForDensity(int i, int i2, @Nullable Resources.Theme theme) {
        C14994c.m68247d("KSDY/KSResource", "getDrawable id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getDrawableForDensity(i, i2, theme);
        }
        return super.getDrawableForDensity(i, i2, theme);
    }

    @Override // android.content.res.Resources
    @Deprecated
    public final Movie getMovie(int i) {
        C14994c.m68247d("KSDY/KSResource", "getMovie id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getMovie(i);
        }
        return super.getMovie(i);
    }

    @Override // android.content.res.Resources
    @Deprecated
    public final int getColor(int i) {
        C14994c.m68247d("KSDY/KSResource", "getColor id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getColor(i);
        }
        return super.getColor(i);
    }

    @Override // android.content.res.Resources
    @RequiresApi(api = 23)
    public final int getColor(int i, @Nullable Resources.Theme theme) {
        C14994c.m68247d("KSDY/KSResource", "getMovie id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getColor(i, theme);
        }
        return super.getColor(i, theme);
    }

    @Override // android.content.res.Resources
    public final boolean getBoolean(int i) {
        C14994c.m68247d("KSDY/KSResource", "getBoolean id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getBoolean(i);
        }
        return super.getBoolean(i);
    }

    @Override // android.content.res.Resources
    public final int getInteger(int i) {
        C14994c.m68247d("KSDY/KSResource", "getInteger id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getInteger(i);
        }
        return super.getInteger(i);
    }

    @Override // android.content.res.Resources
    @RequiresApi(api = 29)
    public final float getFloat(int i) {
        C14994c.m68247d("KSDY/KSResource", "getFloat id: #0x" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getFloat(i);
        }
        return super.getFloat(i);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final XmlResourceParser getLayout(int i) {
        C14994c.m68247d("KSDY/KSResource", "getLayout id: 0x#" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getLayout(i);
        }
        return super.getLayout(i);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final XmlResourceParser getAnimation(int i) {
        C14994c.m68247d("KSDY/KSResource", "getAnimation id: 0x#" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getAnimation(i);
        }
        return super.getAnimation(i);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final XmlResourceParser getXml(int i) {
        C14994c.m68247d("KSDY/KSResource", "getXml id: 0x#" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getXml(i);
        }
        return super.getXml(i);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final InputStream openRawResource(int i) {
        C14994c.m68247d("KSDY/KSResource", "openRawResource id: 0x#" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.openRawResource(i);
        }
        return super.openRawResource(i);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final InputStream openRawResource(int i, TypedValue typedValue) {
        C14994c.m68247d("KSDY/KSResource", "openRawResource id: 0x#" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.openRawResource(i, typedValue);
        }
        return super.openRawResource(i, typedValue);
    }

    @Override // android.content.res.Resources
    public final AssetFileDescriptor openRawResourceFd(int i) {
        C14994c.m68247d("KSDY/KSResource", "openRawResourceFd id: 0x#" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.openRawResourceFd(i);
        }
        return super.openRawResourceFd(i);
    }

    @Override // android.content.res.Resources
    public final void getValue(int i, TypedValue typedValue, boolean z) {
        C14994c.m68247d("KSDY/KSResource", "getValue id: 0x#" + Integer.toHexString(i));
        if (m71555gr(i)) {
            this.aDN.getValue(i, typedValue, z);
        } else {
            super.getValue(i, typedValue, z);
        }
    }

    @Override // android.content.res.Resources
    public final void getValueForDensity(int i, int i2, TypedValue typedValue, boolean z) {
        C14994c.m68247d("KSDY/KSResource", "getValueForDensity id: 0x#" + Integer.toHexString(i));
        if (m71555gr(i)) {
            this.aDN.getValueForDensity(i, i2, typedValue, z);
        } else {
            super.getValueForDensity(i, i2, typedValue, z);
        }
    }

    @Override // android.content.res.Resources
    public final void getValue(String str, TypedValue typedValue, boolean z) {
        int identifier = getIdentifier(str, "string", null);
        C14994c.m68247d("KSDY/KSResource", "getValue id: 0x#" + Integer.toHexString(identifier));
        if (m71555gr(identifier)) {
            this.aDN.getValue(str, typedValue, z);
        } else {
            super.getValue(str, typedValue, z);
        }
    }

    @Override // android.content.res.Resources
    public final TypedArray obtainAttributes(AttributeSet attributeSet, int[] iArr) {
        return super.obtainAttributes(attributeSet, iArr);
    }

    @Override // android.content.res.Resources
    public final void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        super.updateConfiguration(configuration, displayMetrics);
    }

    @Override // android.content.res.Resources
    public final DisplayMetrics getDisplayMetrics() {
        return super.getDisplayMetrics();
    }

    @Override // android.content.res.Resources
    public final int getIdentifier(String str, String str2, String str3) {
        C14994c.m68247d("KSDY/KSResource", "getIdentifier id: 0x# name:" + str + " :defPackage" + str3);
        if (m71554aF(str, str3)) {
            return this.aDN.getIdentifier(str, str2, str3);
        }
        return super.getIdentifier(str, str2, str3);
    }

    @Override // android.content.res.Resources
    public final String getResourceName(int i) {
        C14994c.m68247d("KSDY/KSResource", "getResourceName id: 0x#" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getResourceName(i);
        }
        return super.getResourceName(i);
    }

    @Override // android.content.res.Resources
    public final String getResourcePackageName(int i) {
        C14994c.m68247d("KSDY/KSResource", "getResourcePackageName id: 0x#" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getResourcePackageName(i);
        }
        return super.getResourcePackageName(i);
    }

    @Override // android.content.res.Resources
    public final String getResourceTypeName(int i) {
        C14994c.m68247d("KSDY/KSResource", "getResourceTypeName id: 0x#" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getResourceTypeName(i);
        }
        return super.getResourceTypeName(i);
    }

    @Override // android.content.res.Resources
    @NonNull
    @RequiresApi(api = 23)
    public final ColorStateList getColorStateList(int i, @Nullable Resources.Theme theme) {
        try {
            C14994c.m68247d("KSDY/KSResource", "getColorStateList: 0x#" + Integer.toHexString(i));
        } catch (Exception e) {
            C14994c.m68249e("KSDY/KSResource", Log.getStackTraceString(e));
        }
        if (m71555gr(i)) {
            return this.aDN.getColorStateList(i, theme);
        }
        return super.getColorStateList(i, theme);
    }

    @Override // android.content.res.Resources
    @NonNull
    public final ColorStateList getColorStateList(int i) {
        try {
            C14994c.m68247d("KSDY/KSResource", "getColorStateList: 0x#" + Integer.toHexString(i));
        } catch (Exception e) {
            C14994c.m68249e("KSDY/KSResource", Log.getStackTraceString(e));
        }
        if (m71555gr(i)) {
            return this.aDN.getColorStateList(i);
        }
        return super.getColorStateList(i);
    }

    @Override // android.content.res.Resources
    public final String getResourceEntryName(int i) {
        C14994c.m68247d("KSDY/KSResource", "getResourceEntryName id: 0x#" + Integer.toHexString(i));
        if (m71555gr(i)) {
            return this.aDN.getResourceEntryName(i);
        }
        return super.getResourceEntryName(i);
    }

    @Override // android.content.res.Resources
    public final void parseBundleExtras(XmlResourceParser xmlResourceParser, Bundle bundle) throws XmlPullParserException, IOException {
        super.parseBundleExtras(xmlResourceParser, bundle);
    }

    @Override // android.content.res.Resources
    public final void parseBundleExtra(String str, AttributeSet attributeSet, Bundle bundle) throws XmlPullParserException {
        super.parseBundleExtra(str, attributeSet, bundle);
    }
}
