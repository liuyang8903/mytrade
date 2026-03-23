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
import defpackage.a81;
import defpackage.ce1;
import defpackage.dq1;
import defpackage.fq1;
import defpackage.fy2;
import defpackage.gy2;
import defpackage.jq1;
import defpackage.mq1;
import defpackage.oq0;
import defpackage.p82;
import defpackage.rq1;
import defpackage.s2;
import defpackage.sq1;
import defpackage.t50;
import defpackage.u3;
import defpackage.u82;
import defpackage.v3;
import defpackage.wd1;
import defpackage.yq1;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements s2.e, s2.f {
    boolean J;
    boolean K;
    final h H = h.b(new a());
    final androidx.lifecycle.n I = new androidx.lifecycle.n(this);
    boolean L = true;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends j implements jq1, yq1, rq1, sq1, gy2, fq1, v3, u82, oq0, wd1 {
        public a() {
            super(FragmentActivity.this);
        }

        @Override // androidx.fragment.app.j
        /* renamed from: A, reason: merged with bridge method [inline-methods] */
        public FragmentActivity p() {
            return FragmentActivity.this;
        }

        @Override // defpackage.sq1
        public void B(t50 t50Var) {
            FragmentActivity.this.B(t50Var);
        }

        @Override // defpackage.rq1
        public void C(t50 t50Var) {
            FragmentActivity.this.C(t50Var);
        }

        @Override // defpackage.p61
        public androidx.lifecycle.i E() {
            return FragmentActivity.this.I;
        }

        @Override // defpackage.oq0
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            FragmentActivity.this.e0(fragment);
        }

        @Override // defpackage.fq1
        public dq1 b() {
            return FragmentActivity.this.b();
        }

        @Override // defpackage.yp0
        public View d(int i) {
            return FragmentActivity.this.findViewById(i);
        }

        @Override // defpackage.yp0
        public boolean e() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // defpackage.wd1
        public void f(ce1 ce1Var) {
            FragmentActivity.this.f(ce1Var);
        }

        @Override // androidx.fragment.app.j
        public void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // defpackage.sq1
        public void k(t50 t50Var) {
            FragmentActivity.this.k(t50Var);
        }

        @Override // defpackage.rq1
        public void l(t50 t50Var) {
            FragmentActivity.this.l(t50Var);
        }

        @Override // defpackage.yq1
        public void m(t50 t50Var) {
            FragmentActivity.this.m(t50Var);
        }

        @Override // defpackage.v3
        public u3 n() {
            return FragmentActivity.this.n();
        }

        @Override // defpackage.yq1
        public void o(t50 t50Var) {
            FragmentActivity.this.o(t50Var);
        }

        @Override // androidx.fragment.app.j
        public LayoutInflater q() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        @Override // defpackage.gy2
        public fy2 r() {
            return FragmentActivity.this.r();
        }

        @Override // androidx.fragment.app.j
        public boolean s(String str) {
            return s2.t(FragmentActivity.this, str);
        }

        @Override // defpackage.u82
        public p82 u() {
            return FragmentActivity.this.u();
        }

        @Override // androidx.fragment.app.j
        public void v() {
            w();
        }

        public void w() {
            FragmentActivity.this.R();
        }

        @Override // defpackage.wd1
        public void x(ce1 ce1Var) {
            FragmentActivity.this.x(ce1Var);
        }

        @Override // defpackage.jq1
        public void y(t50 t50Var) {
            FragmentActivity.this.y(t50Var);
        }

        @Override // defpackage.jq1
        public void z(t50 t50Var) {
            FragmentActivity.this.z(t50Var);
        }
    }

    public FragmentActivity() {
        b0();
    }

    public static /* synthetic */ Bundle W(FragmentActivity fragmentActivity) {
        fragmentActivity.c0();
        fragmentActivity.I.i(i.a.ON_STOP);
        return new Bundle();
    }

    private void b0() {
        u().c("android:support:lifecycle", new p82.b() { // from class: pp0
            @Override // p82.b
            public final Bundle a() {
                return FragmentActivity.W(FragmentActivity.this);
            }
        });
        y(new t50() { // from class: qp0
            @Override // defpackage.t50
            public final void accept(Object obj) {
                FragmentActivity.this.H.m();
            }
        });
        N(new t50() { // from class: rp0
            @Override // defpackage.t50
            public final void accept(Object obj) {
                FragmentActivity.this.H.m();
            }
        });
        M(new mq1() { // from class: sp0
            @Override // defpackage.mq1
            public final void a(Context context) {
                FragmentActivity.this.H.a(null);
            }
        });
    }

    private static boolean d0(FragmentManager fragmentManager, i.b bVar) {
        boolean z = false;
        for (Fragment fragment : fragmentManager.v0()) {
            if (fragment != null) {
                if (fragment.V() != null) {
                    z |= d0(fragment.M(), bVar);
                }
                u uVar = fragment.g0;
                if (uVar != null && uVar.E().b().b(i.b.p)) {
                    fragment.g0.g(bVar);
                    z = true;
                }
                if (fragment.f0.b().b(i.b.p)) {
                    fragment.f0.n(bVar);
                    z = true;
                }
            }
        }
        return z;
    }

    final View Y(View view, String str, Context context, AttributeSet attributeSet) {
        return this.H.n(view, str, context, attributeSet);
    }

    public FragmentManager Z() {
        return this.H.l();
    }

    public a81 a0() {
        return a81.b(this);
    }

    void c0() {
        while (d0(Z(), i.b.o)) {
        }
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (F(strArr)) {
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
                a81.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.H.l().V(str, fileDescriptor, printWriter, strArr);
        }
    }

    protected void f0() {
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
        View Y = Y(view, str, context, attributeSet);
        return Y == null ? super.onCreateView(view, str, context, attributeSet) : Y;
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
        f0();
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
        c0();
        this.H.j();
        this.I.i(i.a.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View Y = Y(null, str, context, attributeSet);
        return Y == null ? super.onCreateView(str, context, attributeSet) : Y;
    }

    @Override // s2.f
    public final void a(int i) {
    }

    public void e0(Fragment fragment) {
    }
}
