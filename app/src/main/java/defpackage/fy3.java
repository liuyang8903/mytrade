package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fy3 extends Fragment implements mb1 {
    private static final WeakHashMap q0 = new WeakHashMap();
    private final yw3 p0 = new yw3();

    public static fy3 k2(FragmentActivity fragmentActivity) {
        fy3 fy3Var;
        WeakHashMap weakHashMap = q0;
        WeakReference weakReference = (WeakReference) weakHashMap.get(fragmentActivity);
        if (weakReference != null && (fy3Var = (fy3) weakReference.get()) != null) {
            return fy3Var;
        }
        try {
            fy3 fy3Var2 = (fy3) fragmentActivity.b0().h0("SLifecycleFragmentImpl");
            if (fy3Var2 == null || fy3Var2.E0()) {
                fy3Var2 = new fy3();
                fragmentActivity.b0().n().d(fy3Var2, "SLifecycleFragmentImpl").h();
            }
            weakHashMap.put(fragmentActivity, new WeakReference(fy3Var2));
            return fy3Var2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void B(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.B(str, fileDescriptor, printWriter, strArr);
        this.p0.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.fragment.app.Fragment
    public final void J0(int i, int i2, Intent intent) {
        super.J0(i, i2, intent);
        this.p0.f(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void O0(Bundle bundle) {
        super.O0(bundle);
        this.p0.g(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void T0() {
        super.T0();
        this.p0.h();
    }

    @Override // defpackage.mb1
    public final void g(String str, kb1 kb1Var) {
        this.p0.d(str, kb1Var);
    }

    @Override // androidx.fragment.app.Fragment
    public final void j1() {
        super.j1();
        this.p0.i();
    }

    @Override // androidx.fragment.app.Fragment
    public final void k1(Bundle bundle) {
        super.k1(bundle);
        this.p0.j(bundle);
    }

    @Override // defpackage.mb1
    public final kb1 l(String str, Class cls) {
        return this.p0.c(str, cls);
    }

    @Override // androidx.fragment.app.Fragment
    public final void l1() {
        super.l1();
        this.p0.k();
    }

    @Override // androidx.fragment.app.Fragment
    public final void m1() {
        super.m1();
        this.p0.l();
    }

    @Override // defpackage.mb1
    public final Activity n() {
        return H();
    }
}
