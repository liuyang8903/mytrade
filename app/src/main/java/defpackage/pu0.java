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
import defpackage.qp1;
import defpackage.rr1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class pu0 implements jg2, u2, v2 {
    private final Context e;
    private final Handler d = new Handler();
    private Bundle f = null;
    private Bundle g = null;
    private int h = 0;
    private final ArrayList i = new ArrayList();
    private final qp1.c j = new qp1.c() { // from class: ou0
        @Override // qp1.c
        public final void a(qp1 qp1Var, ar1 ar1Var, Bundle bundle) {
            pu0.this.u(qp1Var, ar1Var, bundle);
        }
    };
    private WeakReference a = new WeakReference(null);
    private WeakReference b = new WeakReference(null);
    private WeakReference c = new WeakReference(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        void c(int i, int i2);
    }

    public pu0(Context context) {
        this.e = context;
    }

    private void n(qp1 qp1Var, ar1 ar1Var) {
        try {
            if (xe0.i(R.id.content, ar1Var.r())) {
                v7 v7Var = new v7((List) qp1Var.B().getValue());
                while (v7Var.size() > 2) {
                    int size = v7Var.size() - 2;
                    qp1Var.k(((cp1) v7Var.get(size)).e().r());
                    v7Var.f(size);
                }
                qp1Var.x().W(ar1Var.r());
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

    private qp1 p(int i) {
        Fragment g0;
        FragmentManager r = r();
        if (r != null && (g0 = r.g0(i)) != null) {
            return NavHostFragment.o2(g0);
        }
        throw new RuntimeException("NavController not found: " + i);
    }

    private int q() {
        return ml1.j() ? R.id.nav_tablet_quotes : R.id.nav_quotes;
    }

    private FragmentManager r() {
        WeakReference weakReference = this.a;
        FragmentActivity fragmentActivity = weakReference == null ? null : (FragmentActivity) weakReference.get();
        if (fragmentActivity != null) {
            return fragmentActivity.b0();
        }
        return null;
    }

    private qp1 s(int i) {
        if (i == R.id.content) {
            return (qp1) this.b.get();
        }
        if (i == R.id.content_dialog) {
            return (qp1) this.c.get();
        }
        return null;
    }

    private int t() {
        String str = null;
        String i = Settings.i("UI.DefaultFragmentKey", null);
        if ((ml1.j() || !xe0.h(i)) && (!ml1.j() || !xe0.g(i))) {
            str = i;
        }
        Integer a2 = xe0.a(str);
        return a2 != null ? a2.intValue() : q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(qp1 qp1Var, ar1 ar1Var, Bundle bundle) {
        n(qp1Var, ar1Var);
        v(R.id.content, ar1Var.r());
    }

    private void v(int i, int i2) {
        ky1 ky1Var = (FragmentActivity) this.a.get();
        if (ky1Var instanceof a) {
            ((a) ky1Var).c(i, i2);
        }
    }

    private void x(FragmentActivity fragmentActivity) {
        qp1 p = p(R.id.content);
        p.W(this.j);
        p.i(this.j);
        yf1 yf1Var = yf1.a;
        hr1 a2 = yf1Var.a(p.z());
        int t = t();
        y(t);
        if (a2.M(t) == null || !xe0.i(R.id.content, t)) {
            int q = q();
            a2.W(q);
            String b = xe0.b(q);
            if (b != null) {
                Settings.r("UI.DefaultFragmentKey", b);
            }
        } else {
            a2.W(t);
        }
        p.b0(a2);
        this.b = new WeakReference(p);
        Bundle bundle = this.f;
        if (bundle != null) {
            p.X(bundle);
        }
        qp1 p2 = p(R.id.content_dialog);
        hr1 a3 = yf1Var.a(p2.z());
        a3.W(R.id.nav_stub);
        p2.b0(a3);
        this.c = new WeakReference(p2);
        Bundle bundle2 = this.g;
        if (bundle2 != null) {
            p2.X(bundle2);
        }
    }

    private void y(int i) {
        try {
            ExceptionHandler.setScreenInfo(this.e.getResources().getResourceEntryName(i) + " (" + (ep2.a() ? "Tablet" : "Phone") + ")");
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.jg2
    public ar1 a(int i) {
        qp1 s = s(i);
        if (s == null) {
            return null;
        }
        return s.v();
    }

    @Override // defpackage.jg2
    public void b(int i, int i2, Bundle bundle, rr1 rr1Var) {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((js1) obj).a(i, i2, bundle, rr1Var)) {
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
                qp1 qp1Var = (qp1) this.c.get();
                if (qp1Var == null || this.h == i2) {
                    return;
                }
                this.h = i2;
                qp1Var.L(R.id.nav_jetpack_dialog, bundle, rr1Var);
                return;
            }
            return;
        }
        qp1 qp1Var2 = (qp1) this.b.get();
        if (qp1Var2 != null) {
            ar1 v = qp1Var2.v();
            if (v != null && v.r() == i2 && bundle == null) {
                return;
            }
            if (xe0.i(i, i2)) {
                try {
                    qp1Var2.R(R.id.mt4, false);
                    String b = xe0.b(i2);
                    if (b != null) {
                        Settings.r("UI.DefaultFragmentKey", b);
                    }
                } catch (Exception e) {
                    ExceptionHandler.d(e);
                }
            }
            qp1Var2.L(i2, bundle, rr1Var);
        }
    }

    @Override // defpackage.jg2
    public void c(Fragment fragment) {
        NavHostFragment.o2(o(fragment)).P();
    }

    @Override // defpackage.jg2
    public void d(int i, int i2, Bundle bundle) {
        b(i, i2, bundle, null);
    }

    @Override // defpackage.v2
    public void e(Intent intent) {
        Activity activity = (Activity) this.a.get();
        if (activity != null) {
            activity.startActivity(intent);
        }
    }

    @Override // defpackage.u2
    public void f(Activity activity) {
        if (!(activity instanceof FragmentActivity)) {
            this.a = null;
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        if (fragmentActivity != this.a.get()) {
            this.a = new WeakReference(fragmentActivity);
            qp1 qp1Var = (qp1) this.b.get();
            if (qp1Var != null) {
                this.f = qp1Var.Y();
            }
            qp1 qp1Var2 = (qp1) this.c.get();
            if (qp1Var2 != null) {
                this.g = qp1Var2.Y();
            }
            this.b = new WeakReference(null);
            this.c = new WeakReference(null);
        }
    }

    @Override // defpackage.jg2
    public boolean g(Object obj) {
        qp1 qp1Var = (qp1) this.b.get();
        if (qp1Var != null) {
            return qp1Var.P();
        }
        return true;
    }

    @Override // defpackage.jg2
    public void h(js1 js1Var) {
        if (js1Var != null) {
            this.i.remove(js1Var);
        }
    }

    @Override // defpackage.jg2
    public boolean i(int i, boolean z) {
        qp1 qp1Var = (qp1) this.b.get();
        if (qp1Var != null) {
            return qp1Var.R(i, z);
        }
        return false;
    }

    @Override // defpackage.jg2
    public void j() {
        this.h = 0;
    }

    @Override // defpackage.jg2
    public void k(js1 js1Var) {
        if (js1Var != null) {
            this.i.add(js1Var);
        }
    }

    @Override // defpackage.jg2
    public boolean l() {
        qp1 qp1Var = (qp1) this.b.get();
        if (qp1Var != null) {
            List list = (List) qp1Var.B().getValue();
            cp1 cp1Var = !list.isEmpty() ? (cp1) list.get(0) : null;
            if (cp1Var != null) {
                ar1 e = cp1Var.e();
                rr1.a aVar = new rr1.a();
                aVar.g(e.r(), true);
                qp1Var.L(e.r(), cp1Var.c(), aVar.a());
                return true;
            }
        }
        return false;
    }

    public void w() {
        if (((qp1) this.b.get()) == null) {
            x((FragmentActivity) this.a.get());
        }
    }
}
