package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.i;
import defpackage.a70;
import defpackage.dd1;
import defpackage.ey1;
import defpackage.fj2;
import defpackage.gy1;
import defpackage.kj2;
import defpackage.ky1;
import defpackage.l2;
import defpackage.mj1;
import defpackage.mu0;
import defpackage.n3;
import defpackage.ny1;
import defpackage.o3;
import defpackage.sj1;
import defpackage.sy1;
import defpackage.ty1;
import defpackage.xb3;
import defpackage.yb3;
import defpackage.zy1;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements l2.d {
    boolean J;
    boolean K;
    final h H = h.b(new a());
    final androidx.lifecycle.n I = new androidx.lifecycle.n(this);
    boolean L = true;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends j implements ky1, zy1, sy1, ty1, yb3, gy1, o3, kj2, mu0, mj1 {
        public a() {
            super(FragmentActivity.this);
        }

        @Override // defpackage.ky1
        public void A(a70 a70Var) {
            FragmentActivity.this.A(a70Var);
        }

        @Override // defpackage.ty1
        public void D(a70 a70Var) {
            FragmentActivity.this.D(a70Var);
        }

        @Override // defpackage.sy1
        public void E(a70 a70Var) {
            FragmentActivity.this.E(a70Var);
        }

        @Override // defpackage.ob1
        public androidx.lifecycle.i G() {
            return FragmentActivity.this.I;
        }

        @Override // defpackage.mu0
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            FragmentActivity.this.g0(fragment);
        }

        @Override // defpackage.gy1
        public ey1 b() {
            return FragmentActivity.this.b();
        }

        @Override // defpackage.wt0
        public View d(int i) {
            return FragmentActivity.this.findViewById(i);
        }

        @Override // defpackage.wt0
        public boolean e() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // defpackage.mj1
        public void f(sj1 sj1Var) {
            FragmentActivity.this.f(sj1Var);
        }

        @Override // androidx.fragment.app.j
        public void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // defpackage.ty1
        public void k(a70 a70Var) {
            FragmentActivity.this.k(a70Var);
        }

        @Override // defpackage.sy1
        public void l(a70 a70Var) {
            FragmentActivity.this.l(a70Var);
        }

        @Override // defpackage.zy1
        public void m(a70 a70Var) {
            FragmentActivity.this.m(a70Var);
        }

        @Override // defpackage.o3
        public n3 n() {
            return FragmentActivity.this.n();
        }

        @Override // defpackage.zy1
        public void o(a70 a70Var) {
            FragmentActivity.this.o(a70Var);
        }

        @Override // androidx.fragment.app.j
        public LayoutInflater q() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override // defpackage.yb3
        public xb3 r() {
            return FragmentActivity.this.r();
        }

        @Override // androidx.fragment.app.j
        public boolean s(String str) {
            return l2.r(FragmentActivity.this, str);
        }

        @Override // defpackage.kj2
        public fj2 u() {
            return FragmentActivity.this.u();
        }

        @Override // androidx.fragment.app.j
        public void v() {
            w();
        }

        public void w() {
            FragmentActivity.this.T();
        }

        @Override // androidx.fragment.app.j
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public FragmentActivity p() {
            return FragmentActivity.this;
        }

        @Override // defpackage.mj1
        public void y(sj1 sj1Var) {
            FragmentActivity.this.y(sj1Var);
        }

        @Override // defpackage.ky1
        public void z(a70 a70Var) {
            FragmentActivity.this.z(a70Var);
        }
    }

    public FragmentActivity() {
        d0();
    }

    public static /* synthetic */ Bundle Y(FragmentActivity fragmentActivity) {
        fragmentActivity.e0();
        fragmentActivity.I.i(i.a.ON_STOP);
        return new Bundle();
    }

    private void d0() {
        u().c("android:support:lifecycle", new fj2.b() { // from class: nt0
            @Override // fj2.b
            public final Bundle a() {
                return FragmentActivity.Y(FragmentActivity.this);
            }
        });
        z(new a70() { // from class: ot0
            @Override // defpackage.a70
            public final void accept(Object obj) {
                FragmentActivity.this.H.m();
            }
        });
        P(new a70() { // from class: pt0
            @Override // defpackage.a70
            public final void accept(Object obj) {
                FragmentActivity.this.H.m();
            }
        });
        O(new ny1() { // from class: qt0
            @Override // defpackage.ny1
            public final void a(Context context) {
                FragmentActivity.this.H.a(null);
            }
        });
    }

    private static boolean f0(FragmentManager fragmentManager, i.b bVar) {
        boolean z = false;
        for (Fragment fragment : fragmentManager.v0()) {
            if (fragment != null) {
                if (fragment.V() != null) {
                    z |= f0(fragment.M(), bVar);
                }
                u uVar = fragment.g0;
                if (uVar != null && uVar.G().b().e(i.b.p)) {
                    fragment.g0.g(bVar);
                    z = true;
                }
                if (fragment.f0.b().e(i.b.p)) {
                    fragment.f0.n(bVar);
                    z = true;
                }
            }
        }
        return z;
    }

    final View a0(View view, String str, Context context, AttributeSet attributeSet) {
        return this.H.n(view, str, context, attributeSet);
    }

    public FragmentManager b0() {
        return this.H.l();
    }

    public dd1 c0() {
        return dd1.b(this);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (H(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.J);
            printWriter.print(" mResumed=");
            printWriter.print(this.K);
            printWriter.print(" mStopped=");
            printWriter.print(this.L);
            if (getApplication() != null) {
                dd1.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.H.l().V(str, fileDescriptor, printWriter, strArr);
        }
    }

    void e0() {
        while (f0(b0(), i.b.o)) {
        }
    }

    protected void h0() {
        this.I.i(i.a.ON_RESUME);
        this.H.h();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        this.H.m();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.I.i(i.a.ON_CREATE);
        this.H.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View a0 = a0(view, str, context, attributeSet);
        return a0 == null ? super.onCreateView(view, str, context, attributeSet) : a0;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.H.f();
        this.I.i(i.a.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.H.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.K = false;
        this.H.g();
        this.I.i(i.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        h0();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.H.m();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.H.m();
        super.onResume();
        this.K = true;
        this.H.k();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.H.m();
        super.onStart();
        this.L = false;
        if (!this.J) {
            this.J = true;
            this.H.c();
        }
        this.H.k();
        this.I.i(i.a.ON_START);
        this.H.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.H.m();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.L = true;
        e0();
        this.H.j();
        this.I.i(i.a.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View a0 = a0(null, str, context, attributeSet);
        return a0 == null ? super.onCreateView(str, context, attributeSet) : a0;
    }

    @Override // l2.d
    public final void a(int i) {
    }

    public void g0(Fragment fragment) {
    }
}
