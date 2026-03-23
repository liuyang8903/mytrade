package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.b;
import defpackage.m2;
import defpackage.p41;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class y6 extends w30 implements i6 {
    private b p;
    private final p41.a q;

    public y6(Context context, int i) {
        super(context, j(context, i));
        this.q = new p41.a() { // from class: x6
            @Override // p41.a
            public final boolean w(KeyEvent keyEvent) {
                return y6.this.k(keyEvent);
            }
        };
        b i2 = i();
        i2.N(j(context, i));
        i2.y(null);
    }

    private static int j(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(d02.x, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // defpackage.w30, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        i().e(view, layoutParams);
    }

    @Override // defpackage.i6
    public m2 d(m2.a aVar) {
        return null;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        i().z();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return p41.e(this.q, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public View findViewById(int i) {
        return i().l(i);
    }

    public b i() {
        if (this.p == null) {
            this.p = b.k(this, this);
        }
        return this.p;
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        i().v();
    }

    boolean k(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean l(int i) {
        return i().H(i);
    }

    @Override // defpackage.w30, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        i().u();
        super.onCreate(bundle);
        i().y(bundle);
    }

    @Override // defpackage.w30, android.app.Dialog
    protected void onStop() {
        super.onStop();
        i().E();
    }

    @Override // defpackage.w30, android.app.Dialog
    public void setContentView(int i) {
        e();
        i().I(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        i().O(charSequence);
    }

    @Override // defpackage.w30, android.app.Dialog
    public void setContentView(View view) {
        e();
        i().J(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        i().O(getContext().getString(i));
    }

    @Override // defpackage.w30, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        i().K(view, layoutParams);
    }

    @Override // defpackage.i6
    public void g(m2 m2Var) {
    }

    @Override // defpackage.i6
    public void h(m2 m2Var) {
    }
}
