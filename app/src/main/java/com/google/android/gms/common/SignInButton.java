package com.google.android.gms.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zaaa;
import defpackage.b42;
import defpackage.i22;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {
    private int m;
    private int n;
    private View o;
    private View.OnClickListener p;

    public SignInButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private final void b(Context context) {
        View view = this.o;
        if (view != null) {
            removeView(view);
        }
        try {
            this.o = com.google.android.gms.common.internal.l.c(context, this.m, this.n);
        } catch (b42.a unused) {
            Log.w("SignInButton", "Sign in button not found, using placeholder instead");
            int i = this.m;
            int i2 = this.n;
            zaaa zaaaVar = new zaaa(context, null);
            zaaaVar.a(context.getResources(), i, i2);
            this.o = zaaaVar;
        }
        addView(this.o);
        this.o.setEnabled(isEnabled());
        this.o.setOnClickListener(this);
    }

    public void a(int i, int i2) {
        this.m = i;
        this.n = i2;
        b(getContext());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.p;
        if (onClickListener == null || view != this.o) {
            return;
        }
        onClickListener.onClick(this);
    }

    public void setColorScheme(int i) {
        a(this.m, i);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.o.setEnabled(z);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.p = onClickListener;
        View view = this.o;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Deprecated
    public void setScopes(Scope[] scopeArr) {
        a(this.m, this.n);
    }

    public void setSize(int i) {
        a(i, this.n);
    }

    public SignInButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = null;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, i22.b, 0, 0);
        try {
            this.m = obtainStyledAttributes.getInt(i22.c, 0);
            this.n = obtainStyledAttributes.getInt(i22.d, 2);
            obtainStyledAttributes.recycle();
            a(this.m, this.n);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
