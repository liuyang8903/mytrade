package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fr3 extends Fragment implements mb1 {
    private static final WeakHashMap n = new WeakHashMap();
    private final yw3 m = new yw3();

    public static fr3 a(Activity activity) {
        fr3 fr3Var;
        WeakHashMap weakHashMap = n;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (fr3Var = (fr3) weakReference.get()) != null) {
            return fr3Var;
        }
        try {
            fr3 fr3Var2 = (fr3) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (fr3Var2 == null || fr3Var2.isRemoving()) {
                fr3Var2 = new fr3();
                activity.getFragmentManager().beginTransaction().add(fr3Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new WeakReference(fr3Var2));
            return fr3Var2;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
        }
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.m.e(str, fileDescriptor, printWriter, strArr);
    }

    @Override // defpackage.mb1
    public final void g(String str, kb1 kb1Var) {
        this.m.d(str, kb1Var);
    }

    @Override // defpackage.mb1
    public final kb1 l(String str, Class cls) {
        return this.m.c(str, cls);
    }

    @Override // defpackage.mb1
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
