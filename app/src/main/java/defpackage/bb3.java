package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class bb3 extends Fragment implements n61 {
    private static final WeakHashMap n = new WeakHashMap();
    private final ug3 m = new ug3();

    public static bb3 a(Activity activity) {
        bb3 bb3Var;
        WeakHashMap weakHashMap = n;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (bb3Var = (bb3) weakReference.get()) != null) {
            return bb3Var;
        }
        try {
            bb3 bb3Var2 = (bb3) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (bb3Var2 == null || bb3Var2.isRemoving()) {
                bb3Var2 = new bb3();
                activity.getFragmentManager().beginTransaction().add(bb3Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new WeakReference(bb3Var2));
            return bb3Var2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
        }
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.m.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // defpackage.n61
    public final void g(String str, l61 l61Var) {
        this.m.d(str, l61Var);
    }

    @Override // defpackage.n61
    public final l61 l(String str, Class cls) {
        return this.m.c(str, cls);
    }

    @Override // defpackage.n61
    public final Activity n() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.m.f(i, i2, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.m.g(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.m.h();
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.m.i();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.m.j(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.m.k();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.m.l();
    }
}
