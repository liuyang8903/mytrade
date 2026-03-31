package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.lifecycle.f0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class p01 extends lg implements zw0 {
    private ContextWrapper H0;
    private volatile vt0 J0;
    private boolean I0 = false;
    private final Object K0 = new Object();
    private boolean L0 = false;

    p01() {
    }

    private void V2() {
        if (this.H0 == null) {
            this.H0 = vt0.b(super.N(), this);
            this.I0 = xt0.a(super.N());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void K0(Activity activity) {
        super.K0(activity);
        ContextWrapper contextWrapper = this.H0;
        z42.d(contextWrapper == null || vt0.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        V2();
        W2();
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        V2();
        W2();
    }

    @Override // androidx.fragment.app.Fragment
    public Context N() {
        if (super.N() == null && !this.I0) {
            return null;
        }
        V2();
        return this.H0;
    }

    public final vt0 T2() {
        if (this.J0 == null) {
            synchronized (this.K0) {
                try {
                    if (this.J0 == null) {
                        this.J0 = U2();
                    }
                } finally {
                }
            }
        }
        return this.J0;
    }

    protected vt0 U2() {
        return new vt0(this);
    }

    protected void W2() {
        if (this.L0) {
            return;
        }
        this.L0 = true;
        ((fa1) e()).z((ea1) l83.a(this));
    }

    @Override // androidx.fragment.app.f, androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        return X0.cloneInContext(vt0.c(X0, this));
    }

    @Override // defpackage.yw0
    public final Object e() {
        return T2().e();
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.g
    public f0.c i() {
        return sd0.b(this, super.i());
    }
}
