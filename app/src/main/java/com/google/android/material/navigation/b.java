package com.google.android.material.navigation;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.g;
import defpackage.gs1;
import defpackage.ya2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class b extends FrameLayout implements gs1 {
    private boolean m;
    boolean n;
    private boolean o;

    b(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(ya2.m, (ViewGroup) this, true);
        a();
    }

    public void a() {
        setVisibility((!this.o || (!this.m && this.n)) ? 8 : 0);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void d(g gVar, int i) {
        a();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setDividersEnabled(boolean z) {
        this.o = z;
        a();
    }

    @Override // defpackage.gs1
    public void setExpanded(boolean z) {
        this.m = z;
        a();
    }

    @Override // defpackage.gs1
    public void setOnlyShowWhenExpanded(boolean z) {
        this.n = z;
        a();
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setIcon(Drawable drawable) {
    }

    public void setTitle(CharSequence charSequence) {
    }
}
