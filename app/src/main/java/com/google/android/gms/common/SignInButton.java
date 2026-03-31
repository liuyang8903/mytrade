package com.google.android.gms.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zaaa;
import defpackage.sb2;
import defpackage.ud2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        } catch (ud2.a unused) {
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
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, sb2.b, 0, 0);
        try {
            this.m = obtainStyledAttributes.getInt(sb2.c, 0);
            this.n = obtainStyledAttributes.getInt(sb2.d, 2);
            obtainStyledAttributes.recycle();
            a(this.m, this.n);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
