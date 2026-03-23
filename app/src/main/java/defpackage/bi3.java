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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class bi3 extends Fragment implements n61 {
    private static final WeakHashMap q0 = new WeakHashMap();
    private final ug3 p0 = new ug3();

    public static bi3 k2(FragmentActivity fragmentActivity) {
        bi3 bi3Var;
        WeakHashMap weakHashMap = q0;
        WeakReference weakReference = (WeakReference) weakHashMap.get(fragmentActivity);
        if (weakReference != null && (bi3Var = (bi3) weakReference.get()) != null) {
            return bi3Var;
        }
        try {
            bi3 bi3Var2 = (bi3) fragmentActivity.Z().h0("SLifecycleFragmentImpl");
            if (bi3Var2 == null || bi3Var2.E0()) {
                bi3Var2 = new bi3();
                fragmentActivity.Z().n().d(bi3Var2, "SLifecycleFragmentImpl").h();
            }
            weakHashMap.put(fragmentActivity, new WeakReference(bi3Var2));
            return bi3Var2;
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

    @Override // defpackage.n61
    public final void g(String str, l61 l61Var) {
        this.p0.d(str, l61Var);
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

    @Override // defpackage.n61
    public final l61 l(String str, Class cls) {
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

    @Override // defpackage.n61
    public final Activity n() {
        return H();
    }
}
