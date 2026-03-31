package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import defpackage.db3;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class vt0 implements yw0 {
    private volatile Object m;
    private final Object n = new Object();
    private final Fragment o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
        ut0 f();
    }

    public vt0(Fragment fragment) {
        this.o = fragment;
    }

    private Object a() {
        z42.c(this.o.V(), "Hilt Fragments must be attached before creating the component.");
        z42.d(this.o.V() instanceof zw0, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s", this.o.V().getClass());
        f(this.o);
        return ((a) il0.a(this.o.V(), a.class)).f().a(this.o).build();
    }

    public static ContextWrapper b(Context context, Fragment fragment) {
        return new db3.a(context, fragment);
    }

    public static ContextWrapper c(LayoutInflater layoutInflater, Fragment fragment) {
        return new db3.a(layoutInflater, fragment);
    }

    public static final Context d(Context context) {
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    @Override // defpackage.yw0
    public Object e() {
        if (this.m == null) {
            synchronized (this.n) {
                try {
                    if (this.m == null) {
                        this.m = a();
                    }
                } finally {
                }
            }
        }
        return this.m;
    }

    protected void f(Fragment fragment) {
    }
}
