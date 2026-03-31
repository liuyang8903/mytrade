package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.g;
import defpackage.gs1;
import defpackage.la2;
import defpackage.v03;
import defpackage.ya2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class f extends FrameLayout implements gs1 {
    private final TextView m;
    private boolean n;
    boolean o;
    private g p;
    private ColorStateList q;

    f(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(ya2.n, (ViewGroup) this, true);
        this.m = (TextView) findViewById(la2.U);
    }

    private void a() {
        g gVar = this.p;
        if (gVar != null) {
            setVisibility((!gVar.isVisible() || (!this.n && this.o)) ? 8 : 0);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void d(g gVar, int i) {
        this.p = gVar;
        gVar.setCheckable(false);
        this.m.setText(gVar.getTitle());
        a();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public g getItemData() {
        return this.p;
    }

    @Override // defpackage.gs1
    public void setExpanded(boolean z) {
        this.n = z;
        a();
    }

    @Override // defpackage.gs1
    public void setOnlyShowWhenExpanded(boolean z) {
        this.o = z;
        a();
    }

    public void setTextAppearance(int i) {
        v03.o(this.m, i);
        ColorStateList colorStateList = this.q;
        if (colorStateList != null) {
            this.m.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.q = colorStateList;
        if (colorStateList != null) {
            this.m.setTextColor(colorStateList);
        }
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
