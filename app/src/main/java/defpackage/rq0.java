package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.ij1;
import defpackage.jl1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class rq0 implements e62, b3, c3 {
    private final Context e;
    private final Handler d = new Handler();
    private Bundle f = null;
    private Bundle g = null;
    private int h = 0;
    private final ArrayList i = new ArrayList();
    private final ij1.c j = new ij1.c() { // from class: qq0
        @Override // ij1.c
        public final void a(ij1 ij1Var, sk1 sk1Var, Bundle bundle) {
            rq0.this.u(ij1Var, sk1Var, bundle);
        }
    };
    private WeakReference a = new WeakReference(null);
    private WeakReference b = new WeakReference(null);
    private WeakReference c = new WeakReference(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        void c(int i, int i2);
    }

    public rq0(Context context) {
        this.e = context;
    }

    private void n(ij1 ij1Var, sk1 sk1Var) {
        try {
            if (xc0.g(R.id.content, sk1Var.s())) {
                y7 y7Var = new y7((List) ij1Var.B().getValue());
                while (y7Var.size() > 2) {
                    int size = y7Var.size() - 2;
                    ij1Var.k(((ui1) y7Var.get(size)).e().s());
                    y7Var.h(size);
                }
                ij1Var.x().V(sk1Var.s());
            }
        } catch (Throwable th) {
            ExceptionHandler.d(new Exception("Can't clear back stack", th));
        }
    }

    private Fragment o(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        while (true) {
            Fragment b0 = fragment.b0();
            if (b0 == null) {
                return fragment;
            }
            fragment = b0;
        }
    }

    private ij1 p(int i) {
        Fragment g0;
        FragmentManager r = r();
        if (r != null && (g0 = r.g0(i)) != null) {
            return NavHostFragment.o2(g0);
        }
        throw new RuntimeException("NavController not found: " + i);
    }

    private int q() {
        return of1.j() ? R.id.nav_tablet_quotes : R.id.nav_quotes;
    }

    private FragmentManager r() {
        WeakReference weakReference = this.a;
        FragmentActivity fragmentActivity = weakReference == null ? null : (FragmentActivity) weakReference.get();
        if (fragmentActivity != null) {
            return fragmentActivity.Z();
        }
        return null;
    }

    private ij1 s(int i) {
        if (i == R.id.content) {
            return (ij1) this.b.get();
        }
        if (i == R.id.content_dialog) {
            return (ij1) this.c.get();
        }
        return null;
    }

    private int t() {
        Integer a2 = xc0.a(Settings.i("UI.DefaultFragmentKey", null));
        return a2 != null ? a2.intValue() : q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(ij1 ij1Var, sk1 sk1Var, Bundle bundle) {
        n(ij1Var, sk1Var);
        v(R.id.content, sk1Var.s());
    }

    private void v(int i, int i2) {
        gy2 gy2Var = (FragmentActivity) this.a.get();
        if (gy2Var instanceof a) {
            ((a) gy2Var).c(i, i2);
        }
    }

    private void x(FragmentActivity fragmentActivity) {
        ij1 p = p(R.id.content);
        p.W(this.j);
        p.i(this.j);
        wa1 wa1Var = wa1.a;
        zk1 a2 = wa1Var.a(p.z());
        int t = t();
        y(t);
        if (a2.K(t) == null || !xc0.g(R.id.content, t)) {
            int q = q();
            a2.V(q);
            String b = xc0.b(q);
            if (b != null) {
                Settings.r("UI.DefaultFragmentKey", b);
            }
        } else {
            a2.V(t);
        }
        p.b0(a2);
        this.b = new WeakReference(p);
        Bundle bundle = this.f;
        if (bundle != null) {
            p.X(bundle);
        }
        ij1 p2 = p(R.id.content_dialog);
        zk1 a3 = wa1Var.a(p2.z());
        a3.V(R.id.nav_stub);
        p2.b0(a3);
        this.c = new WeakReference(p2);
        Bundle bundle2 = this.g;
        if (bundle2 != null) {
            p2.X(bundle2);
        }
    }

    private void y(int i) {
        try {
            ExceptionHandler.setScreenInfo(this.e.getResources().getResourceEntryName(i) + " (" + (ce2.a() ? "Tablet" : "Phone") + ")");
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.e62
    public sk1 a(int i) {
        ij1 s = s(i);
        if (s == null) {
            return null;
        }
        return s.v();
    }

    @Override // defpackage.e62
    public void b(int i, int i2, Bundle bundle, jl1 jl1Var) {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((yl1) obj).a(i, i2, bundle, jl1Var)) {
                return;
            }
        }
        if (i != R.id.content) {
            if (i == R.id.content_dialog) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                if (!bundle.containsKey("NAV_GRAPH")) {
                    bundle.putInt("NAV_GRAPH", R.navigation.mt4);
                }
                bundle.putInt("NAV_START_DESTINATION", i2);
                ij1 ij1Var = (ij1) this.c.get();
                if (ij1Var == null || this.h == i2) {
                    return;
                }
                this.h = i2;
                ij1Var.L(R.id.nav_jetpack_dialog, bundle, jl1Var);
                return;
            }
            return;
        }
        ij1 ij1Var2 = (ij1) this.b.get();
        if (ij1Var2 != null) {
            sk1 v = ij1Var2.v();
            if (v != null && v.s() == i2 && bundle == null) {
                return;
            }
            if (xc0.g(i, i2)) {
                try {
                    ij1Var2.R(R.id.mt4, false);
                    String b = xc0.b(i2);
                    if (b != null) {
                        Settings.r("UI.DefaultFragmentKey", b);
                    }
                } catch (Exception e) {
                    ExceptionHandler.d(e);
                }
            }
            ij1Var2.L(i2, bundle, jl1Var);
        }
    }

    @Override // defpackage.e62
    public void c(Fragment fragment) {
        NavHostFragment.o2(o(fragment)).P();
    }

    @Override // defpackage.e62
    public void d(int i, int i2, Bundle bundle) {
        b(i, i2, bundle, null);
    }

    @Override // defpackage.c3
    public void e(Intent intent) {
        Activity activity = (Activity) this.a.get();
        if (activity != null) {
            activity.startActivity(intent);
        }
    }

    @Override // defpackage.b3
    public void f(Activity activity) {
        if (!(activity instanceof FragmentActivity)) {
            this.a = null;
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        if (fragmentActivity != this.a.get()) {
            this.a = new WeakReference(fragmentActivity);
            ij1 ij1Var = (ij1) this.b.get();
            if (ij1Var != null) {
                this.f = ij1Var.Y();
            }
            ij1 ij1Var2 = (ij1) this.c.get();
            if (ij1Var2 != null) {
                this.g = ij1Var2.Y();
            }
            this.b = new WeakReference(null);
            this.c = new WeakReference(null);
        }
    }

    @Override // defpackage.e62
    public boolean g(Object obj) {
        ij1 ij1Var = (ij1) this.b.get();
        if (ij1Var != null) {
            return ij1Var.P();
        }
        return true;
    }

    @Override // defpackage.e62
    public void h(yl1 yl1Var) {
        if (yl1Var != null) {
            this.i.remove(yl1Var);
        }
    }

    @Override // defpackage.e62
    public boolean i(int i, boolean z) {
        ij1 ij1Var = (ij1) this.b.get();
        if (ij1Var != null) {
            return ij1Var.R(i, z);
        }
        return false;
    }

    @Override // defpackage.e62
    public void j() {
        this.h = 0;
    }

    @Override // defpackage.e62
    public void k(yl1 yl1Var) {
        if (yl1Var != null) {
            this.i.add(yl1Var);
        }
    }

    @Override // defpackage.e62
    public boolean l() {
        ij1 ij1Var = (ij1) this.b.get();
        if (ij1Var != null) {
            List list = (List) ij1Var.B().getValue();
            ui1 ui1Var = !list.isEmpty() ? (ui1) list.get(0) : null;
            if (ui1Var != null) {
                sk1 e = ui1Var.e();
                jl1.a aVar = new jl1.a();
                aVar.g(e.s(), true);
                ij1Var.L(e.s(), ui1Var.c(), aVar.a());
                return true;
            }
        }
        return false;
    }

    public void w() {
        if (((ij1) this.b.get()) == null) {
            x((FragmentActivity) this.a.get());
        }
    }
}
