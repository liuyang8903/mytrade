package androidx.fragment.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import defpackage.p61;
import defpackage.ty2;
import defpackage.vy2;
import defpackage.w30;
import defpackage.wy2;
import defpackage.yp0;
import defpackage.yp1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class f extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    private Dialog A0;
    private boolean B0;
    private boolean C0;
    private boolean D0;
    private Handler p0;
    private boolean y0;
    private Runnable q0 = new a();
    private DialogInterface.OnCancelListener r0 = new b();
    private DialogInterface.OnDismissListener s0 = new c();
    private int t0 = 0;
    private int u0 = 0;
    private boolean v0 = true;
    private boolean w0 = true;
    private int x0 = -1;
    private yp1 z0 = new d();
    private boolean E0 = false;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.s0.onDismiss(f.this.A0);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (f.this.A0 != null) {
                f fVar = f.this;
                fVar.onCancel(fVar.A0);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (f.this.A0 != null) {
                f fVar = f.this;
                fVar.onDismiss(fVar.A0);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements yp1 {
        d() {
        }

        @Override // defpackage.yp1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void d(p61 p61Var) {
            if (p61Var == null || !f.this.w0) {
                return;
            }
            View S1 = f.this.S1();
            if (S1.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (f.this.A0 != null) {
                if (FragmentManager.J0(3)) {
                    Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + f.this.A0);
                }
                f.this.A0.setContentView(S1);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class e extends yp0 {
        final /* synthetic */ yp0 m;

        e(yp0 yp0Var) {
            this.m = yp0Var;
        }

        @Override // defpackage.yp0
        public View d(int i) {
            return this.m.e() ? this.m.d(i) : f.this.t2(i);
        }

        @Override // defpackage.yp0
        public boolean e() {
            return this.m.e() || f.this.u2();
        }
    }

    private void p2(boolean z, boolean z2, boolean z3) {
        if (this.C0) {
            return;
        }
        this.C0 = true;
        this.D0 = false;
        Dialog dialog = this.A0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.A0.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.p0.getLooper()) {
                    onDismiss(this.A0);
                } else {
                    this.p0.post(this.q0);
                }
            }
        }
        this.B0 = true;
        if (this.x0 >= 0) {
            if (z3) {
                c0().Z0(this.x0, 1);
            } else {
                c0().W0(this.x0, 1, z);
            }
            this.x0 = -1;
            return;
        }
        q n = c0().n();
        n.r(true);
        n.m(this);
        if (z3) {
            n.i();
        } else if (z) {
            n.h();
        } else {
            n.g();
        }
    }

    private void v2(Bundle bundle) {
        if (this.w0 && !this.E0) {
            try {
                this.y0 = true;
                Dialog s2 = s2(bundle);
                this.A0 = s2;
                if (this.w0) {
                    A2(s2, this.t0);
                    Context N = N();
                    if (N instanceof Activity) {
                        this.A0.setOwnerActivity((Activity) N);
                    }
                    this.A0.setCancelable(this.v0);
                    this.A0.setOnCancelListener(this.r0);
                    this.A0.setOnDismissListener(this.s0);
                    this.E0 = true;
                } else {
                    this.A0 = null;
                }
                this.y0 = false;
            } catch (Throwable th) {
                this.y0 = false;
                throw th;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    yp0 A() {
        return new e(super.A());
    }

    public void A2(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void B2(FragmentManager fragmentManager, String str) {
        this.C0 = false;
        this.D0 = true;
        q n = fragmentManager.n();
        n.r(true);
        n.d(this, str);
        n.g();
    }

    @Override // androidx.fragment.app.Fragment
    public void I0(Bundle bundle) {
        super.I0(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void L0(Context context) {
        super.L0(context);
        u0().k(this.z0);
        if (this.D0) {
            return;
        }
        this.C0 = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        this.p0 = new Handler();
        this.w0 = this.K == 0;
        if (bundle != null) {
            this.t0 = bundle.getInt("android:style", 0);
            this.u0 = bundle.getInt("android:theme", 0);
            this.v0 = bundle.getBoolean("android:cancelable", true);
            this.w0 = bundle.getBoolean("android:showsDialog", this.w0);
            this.x0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        Dialog dialog = this.A0;
        if (dialog != null) {
            this.B0 = true;
            dialog.setOnDismissListener(null);
            this.A0.dismiss();
            if (!this.C0) {
                onDismiss(this.A0);
            }
            this.A0 = null;
            this.E0 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void W0() {
        super.W0();
        if (!this.D0 && !this.C0) {
            this.C0 = true;
        }
        u0().o(this.z0);
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater X0(Bundle bundle) {
        LayoutInflater X0 = super.X0(bundle);
        if (this.w0 && !this.y0) {
            v2(bundle);
            if (FragmentManager.J0(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.A0;
            if (dialog != null) {
                return X0.cloneInContext(dialog.getContext());
            }
        } else if (FragmentManager.J0(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.w0) {
                Log.d("FragmentManager", "mShowsDialog = false: " + str);
                return X0;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: " + str);
        }
        return X0;
    }

    @Override // androidx.fragment.app.Fragment
    public void k1(Bundle bundle) {
        super.k1(bundle);
        Dialog dialog = this.A0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i = this.t0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.u0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.v0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.w0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.x0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        Dialog dialog = this.A0;
        if (dialog != null) {
            this.B0 = false;
            dialog.show();
            View decorView = this.A0.getWindow().getDecorView();
            ty2.b(decorView, this);
            wy2.a(decorView, this);
            vy2.a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Dialog dialog = this.A0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public void n2() {
        p2(false, false, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void o1(Bundle bundle) {
        Bundle bundle2;
        super.o1(bundle);
        if (this.A0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.A0.onRestoreInstanceState(bundle2);
    }

    public void o2() {
        p2(true, false, false);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.B0) {
            return;
        }
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        p2(true, true, false);
    }

    public Dialog q2() {
        return this.A0;
    }

    public int r2() {
        return this.u0;
    }

    public Dialog s2(Bundle bundle) {
        if (FragmentManager.J0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new w30(R1(), r2());
    }

    View t2(int i) {
        Dialog dialog = this.A0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    boolean u2() {
        return this.E0;
    }

    @Override // androidx.fragment.app.Fragment
    void v1(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.v1(layoutInflater, viewGroup, bundle);
        if (this.U != null || this.A0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.A0.onRestoreInstanceState(bundle2);
    }

    public final Dialog w2() {
        Dialog q2 = q2();
        if (q2 != null) {
            return q2;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void x2(boolean z) {
        this.v0 = z;
        Dialog dialog = this.A0;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
    }

    public void y2(boolean z) {
        this.w0 = z;
    }

    public void z2(int i, int i2) {
        if (FragmentManager.J0(2)) {
            Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to " + i + ", " + i2);
        }
        this.t0 = i;
        if (i == 2 || i == 3) {
            this.u0 = R.style.Theme.Panel;
        }
        if (i2 != 0) {
            this.u0 = i2;
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }
}
