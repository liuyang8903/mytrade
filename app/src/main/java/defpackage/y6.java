package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.b;
import defpackage.f2;
import defpackage.n91;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class y6 extends u40 implements i6 {
    private b p;
    private final n91.a q;

    public y6(Context context, int i) {
        super(context, j(context, i));
        this.q = new n91.a() { // from class: x6
            @Override // n91.a
            public final boolean x(KeyEvent keyEvent) {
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
        context.getTheme().resolveAttribute(n92.y, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // defpackage.u40, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        i().e(view, layoutParams);
    }

    @Override // defpackage.i6
    public f2 d(f2.a aVar) {
        return null;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        i().z();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return n91.e(this.q, getWindow().getDecorView(), this, keyEvent);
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

    @Override // defpackage.u40, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        i().u();
        super.onCreate(bundle);
        i().y(bundle);
    }

    @Override // defpackage.u40, android.app.Dialog
    protected void onStop() {
        super.onStop();
        i().E();
    }

    @Override // defpackage.u40, android.app.Dialog
    public void setContentView(int i) {
        e();
        i().I(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        i().O(charSequence);
    }

    @Override // defpackage.u40, android.app.Dialog
    public void setContentView(View view) {
        e();
        i().J(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        i().O(getContext().getString(i));
    }

    @Override // defpackage.u40, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        i().K(view, layoutParams);
    }

    @Override // defpackage.i6
    public void g(f2 f2Var) {
    }

    @Override // defpackage.i6
    public void h(f2 f2Var) {
    }
}
